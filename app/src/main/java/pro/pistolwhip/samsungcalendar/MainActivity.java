package pro.pistolwhip.samsungcalendar;

import android.Manifest;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.ContentUris;
import android.content.ContentValues;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.provider.CalendarContract;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.TimeZone;

public class MainActivity extends Activity {
    private static final int REQ = 42;
    private static final String TITLE = "PW SAFETY LAB TEST SERIES";
    private static final String PREF = "safety_lab_state";
    private TextView status;
    private LinearLayout root;
    private long calendarId=-1, parentId=-1, first=-1, middle=-1, last=-1;
    private String calendarLabel="Not selected";

    static class Cal {
        long id; String label; String accountType; String accountName;
        Cal(long i,String l,String t,String n){id=i;label=l;accountType=t;accountName=n;}
    }

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        root=new LinearLayout(this); root.setOrientation(LinearLayout.VERTICAL); root.setPadding(24,24,24,24);
        ScrollView sc=new ScrollView(this); sc.addView(root); setContentView(sc);
        addText("📅 Samsung Calendar Pistolwhip'd — Safety Lab 0.1.2\n\nChoose the exact writable calendar before creating anything. Select the Samsung account's Samsung Calendar—not My phone. The app remembers the chosen calendar and test series even after you leave or reopen it.\n\nOnly the uniquely titled disposable test series is used. Existing personal events are never searched as deletion targets or modified.");
        addButton("1. Grant calendar access",v->requestAccess());
        addButton("2. Choose destination calendar",v->chooseCalendar());
        addButton("3. Create test series (only if none exists)",v->createSeries());
        addButton("Delete FIRST occurrence",v->confirmDelete(0));
        addButton("Delete MIDDLE occurrence",v->confirmDelete(1));
        addButton("Delete FINAL occurrence",v->confirmDelete(2));
        addButton("Refresh / restore test state",v->restoreAndVerify());
        addText("After deleting an occurrence, it should disappear from Samsung Calendar while the other two dates remain. Android represents this as an internal recurrence-exception deletion marker so the rest of the series can survive. This app calls the action Delete, not Cancel.");
        status=new TextView(this); status.setTextSize(14); status.setPadding(0,20,0,10); root.addView(status);
        loadState();
        report("Ready. "+(parentId>=0?"Restored saved test series.":"Choose the destination calendar."));
    }
    private void addText(String s){TextView t=new TextView(this);t.setText(s);t.setTextSize(16);t.setPadding(0,0,0,18);root.addView(t);}
    private void addButton(String s,View.OnClickListener l){Button b=new Button(this);b.setText(s);b.setOnClickListener(l);root.addView(b);}
    private void report(String s){status.setText("Destination: "+calendarLabel+"\nTest series ID: "+(parentId<0?"none":parentId)+"\n\n"+s);}
    private boolean allowed(){
        if(checkSelfPermission(Manifest.permission.READ_CALENDAR)!=PackageManager.PERMISSION_GRANTED ||
           checkSelfPermission(Manifest.permission.WRITE_CALENDAR)!=PackageManager.PERMISSION_GRANTED){
            report("Grant both calendar permissions first.");return false;
        } return true;
    }
    private void requestAccess(){
        if(checkSelfPermission(Manifest.permission.READ_CALENDAR)!=PackageManager.PERMISSION_GRANTED ||
           checkSelfPermission(Manifest.permission.WRITE_CALENDAR)!=PackageManager.PERMISSION_GRANTED)
            requestPermissions(new String[]{Manifest.permission.READ_CALENDAR,Manifest.permission.WRITE_CALENDAR},REQ);
        else report("Calendar permissions granted.");
    }
    @Override public void onRequestPermissionsResult(int r,String[] p,int[] g){
        super.onRequestPermissionsResult(r,p,g);
        if(r==REQ) report(g.length>1&&g[0]==0&&g[1]==0?"Calendar permissions granted.":"Permission denied. No calendar changes made.");
    }
    private List<Cal> calendars(){
        List<Cal> out=new ArrayList<>();
        String[] cols={CalendarContract.Calendars._ID,CalendarContract.Calendars.CALENDAR_DISPLAY_NAME,
            CalendarContract.Calendars.ACCOUNT_TYPE,CalendarContract.Calendars.ACCOUNT_NAME,
            CalendarContract.Calendars.CALENDAR_ACCESS_LEVEL,CalendarContract.Calendars.VISIBLE};
        try(Cursor c=getContentResolver().query(CalendarContract.Calendars.CONTENT_URI,cols,
            CalendarContract.Calendars.CALENDAR_ACCESS_LEVEL+" >= ? AND "+CalendarContract.Calendars.VISIBLE+"=1",
            new String[]{Integer.toString(CalendarContract.Calendars.CAL_ACCESS_CONTRIBUTOR)},
            CalendarContract.Calendars.CALENDAR_DISPLAY_NAME+" ASC")){
            if(c!=null) while(c.moveToNext()){
                String name=c.getString(1), type=c.getString(2), account=c.getString(3);
                String label=(name==null?"Calendar":name)+"  •  "+(type==null?"local":type);
                if(account!=null&&!account.isEmpty()) label+="  •  "+mask(account);
                out.add(new Cal(c.getLong(0),label,type,account));
            }
        }catch(Exception e){report("Unable to list calendars: "+e);}
        return out;
    }
    private String mask(String s){
        int at=s.indexOf('@'); if(at>1)return s.substring(0,1)+"•••"+s.substring(at);
        return s.length()>5?s.substring(0,2)+"•••"+s.substring(s.length()-2):s;
    }
    private void chooseCalendar(){
        if(!allowed())return;
        List<Cal> list=calendars();
        if(list.isEmpty()){report("No visible writable calendars found.");return;}
        String[] labels=new String[list.size()];
        for(int i=0;i<list.size();i++)labels[i]=list.get(i).label;
        new AlertDialog.Builder(this).setTitle("Choose destination calendar")
            .setItems(labels,(d,w)->{
                Cal chosen=list.get(w);
                if (calendarId != chosen.id) {
                    // Never carry a parent event ID across calendars.
                    calendarId=chosen.id; parentId=-1; first=-1; middle=-1; last=-1;
                }
                calendarLabel=chosen.label;
                saveState();
                if (!findExistingOnSelectedCalendar()) {
                    report("Could not safely inspect the selected calendar. No series will be created until this check succeeds.");
                    return;
                }
                report("Selected calendar saved. Check that this is the Samsung account's Samsung Calendar before creating the test series.");
            }).setNegativeButton("Back",null).show();
    }
    private boolean findExistingOnSelectedCalendar(){
        String[] cols={CalendarContract.Events._ID,CalendarContract.Events.DTSTART,CalendarContract.Events.RRULE};
        try(Cursor c=getContentResolver().query(CalendarContract.Events.CONTENT_URI,cols,
            CalendarContract.Events.CALENDAR_ID+"=? AND "+CalendarContract.Events.TITLE+"=? AND "+CalendarContract.Events.RRULE+" IS NOT NULL",
            new String[]{Long.toString(calendarId),TITLE},CalendarContract.Events._ID+" DESC")){
            if(c==null) return false;
            // Clear any previously loaded parent before adopting the selected calendar's result.
            parentId=-1; first=-1; middle=-1; last=-1;
            if(c.moveToFirst()){
                parentId=c.getLong(0); first=c.getLong(1);
                middle=addDays(first,1); last=addDays(first,2);
            }
            saveState();
            if(parentId>=0) report("Found the existing disposable series in this calendar and restored it. No duplicate created.");
            return true;
        }catch(Exception e){
            report("Could not check the selected calendar: "+e);
            return false;
        }
    }
    private long addDays(long time,int days){
        Calendar c=Calendar.getInstance();c.setTimeInMillis(time);c.add(Calendar.DAY_OF_YEAR,days);return c.getTimeInMillis();
    }
    private String findExistingElsewhere(){
        String[] cols={CalendarContract.Events._ID,CalendarContract.Events.CALENDAR_ID};
        try(Cursor c=getContentResolver().query(CalendarContract.Events.CONTENT_URI,cols,
            CalendarContract.Events.TITLE+"=? AND "+CalendarContract.Events.RRULE+" IS NOT NULL",
            new String[]{TITLE},CalendarContract.Events._ID+" DESC")){
            if(c!=null&&c.moveToFirst()){
                long foundCal=c.getLong(1);
                if(foundCal==calendarId)return null;
                for(Cal cal:calendars())if(cal.id==foundCal)return cal.label;
                return "calendar ID "+foundCal;
            }
        }catch(Exception e){return "Could not check other calendars: "+e.getMessage();}
        return null;
    }
    private void createSeries(){
        if(!allowed())return;
        if(calendarId<0){report("Choose a destination calendar first. No calendar is selected automatically.");return;}
        if(!findExistingOnSelectedCalendar()){
            report("Could not safely inspect the selected calendar. No test series created.");
            return;
        }
        if(parentId>=0){report("A test series already exists in the selected calendar. Reusing it; no duplicate created.");return;}
        String other=findExistingElsewhere();
        if(other!=null){report("A previous Safety Lab test series still exists in another calendar: "+other+". No new series was created. Remove the old disposable test series in Samsung Calendar first, then retry.");return;}
        Calendar c=Calendar.getInstance();c.add(Calendar.DAY_OF_YEAR,1);c.set(Calendar.HOUR_OF_DAY,9);c.set(Calendar.MINUTE,0);c.set(Calendar.SECOND,0);c.set(Calendar.MILLISECOND,0);
        first=c.getTimeInMillis();middle=addDays(first,1);last=addDays(first,2);
        ContentValues v=new ContentValues();
        v.put(CalendarContract.Events.DTSTART,first);v.put(CalendarContract.Events.DTEND,first+3600000L);
        v.put(CalendarContract.Events.TITLE,TITLE);
        v.put(CalendarContract.Events.DESCRIPTION,"Disposable test series created by Samsung Calendar Pistolwhip'd Safety Lab 0.1.2.");
        v.put(CalendarContract.Events.CALENDAR_ID,calendarId);v.put(CalendarContract.Events.EVENT_TIMEZONE,TimeZone.getDefault().getID());
        v.put(CalendarContract.Events.RRULE,"FREQ=DAILY;COUNT=3");v.put(CalendarContract.Events.HAS_ALARM,0);
        try{
            Uri uri=getContentResolver().insert(CalendarContract.Events.CONTENT_URI,v);
            if(uri==null)throw new Exception("Calendar provider returned no event ID");
            parentId=ContentUris.parseId(uri);saveState();
            report("Created test series in the selected calendar. Dates: "+fmt(first)+", "+fmt(middle)+", "+fmt(last)+". Leave/reopen the app now if you want to confirm state is remembered.");
        }catch(Exception e){report("Creation failed; no test series confirmed: "+e);}
    }
    private void confirmDelete(int which){
        if(!allowed())return;
        if(parentId<0){report("No test series loaded. Choose a calendar, then create or restore the existing test series.");return;}
        long target=which==0?first:which==1?middle:last;
        new AlertDialog.Builder(this).setTitle("Delete this occurrence?")
            .setMessage("Delete only "+fmt(target)+" from the disposable recurring test series in "+calendarLabel+"? The other dates and parent series must remain.")
            .setNegativeButton("Keep it",null).setPositiveButton("Delete occurrence",(d,w)->deleteOccurrence(target)).show();
    }
    private boolean occurrenceExists(long target){
        Uri.Builder b=CalendarContract.Instances.CONTENT_URI.buildUpon();
        ContentUris.appendId(b,target-86400000L);ContentUris.appendId(b,target+86400000L);
        try(Cursor c=getContentResolver().query(b.build(),
            new String[]{CalendarContract.Instances.BEGIN,CalendarContract.Instances.EVENT_ID,CalendarContract.Instances.CALENDAR_ID},
            CalendarContract.Instances.EVENT_ID+"=?",new String[]{Long.toString(parentId)},null)){
            if(c!=null)while(c.moveToNext())if(c.getLong(0)==target&&c.getLong(2)==calendarId)return true;
        }return false;
    }
    private boolean exceptionExists(long target){
        String[] cols={CalendarContract.Events._ID,CalendarContract.Events.STATUS,CalendarContract.Events.ORIGINAL_INSTANCE_TIME};
        try(Cursor c=getContentResolver().query(CalendarContract.Events.CONTENT_URI,cols,
            CalendarContract.Events.ORIGINAL_ID+"=? AND "+CalendarContract.Events.ORIGINAL_INSTANCE_TIME+"=?",
            new String[]{Long.toString(parentId),Long.toString(target)},null)){
            if(c!=null&&c.moveToFirst())return c.getInt(1)==CalendarContract.Events.STATUS_CANCELED;
        }return false;
    }
    private void deleteOccurrence(long target){
        try{
            if(!parentExists()){report("FAIL CLOSED: parent recurring series no longer exists. No write performed.");return;}
            if(exceptionExists(target)){
                report("This occurrence already has a deletion marker. Refresh Samsung Calendar; no duplicate marker was inserted.");return;
            }
            if(!occurrenceExists(target)){report("FAIL CLOSED: exact target occurrence is not present in the selected calendar. No write performed.");return;}
            Uri ex=ContentUris.withAppendedId(CalendarContract.Events.CONTENT_EXCEPTION_URI,parentId);
            ContentValues v=new ContentValues();
            v.put(CalendarContract.Events.ORIGINAL_INSTANCE_TIME,target);
            v.put(CalendarContract.Events.STATUS,CalendarContract.Events.STATUS_CANCELED);
            Uri result=getContentResolver().insert(ex,v);
            if(result==null)throw new Exception("Provider rejected the occurrence exception.");
            boolean gone=!occurrenceExists(target);
            int remain=0;for(long t:new long[]{first,middle,last})if(occurrenceExists(t))remain++;
            if(gone)report("LOCAL PROVIDER PASS: the selected occurrence is now absent. Remaining original dates: "+remain+" of 3. Exception record: "+result+". Now verify the visible Samsung Calendar event and repeat after account sync.");
            else report("FAIL: provider accepted a write but the target occurrence is still present. Do not treat this as deleted. No further writes attempted.");
        }catch(Exception e){report("FAIL CLOSED: deletion could not be verified: "+e);}
    }
    private boolean parentExists(){
        try(Cursor c=getContentResolver().query(ContentUris.withAppendedId(CalendarContract.Events.CONTENT_URI,parentId),
            new String[]{CalendarContract.Events._ID,CalendarContract.Events.CALENDAR_ID,CalendarContract.Events.RRULE},null,null,null)){
            return c!=null&&c.moveToFirst()&&c.getLong(1)==calendarId&&c.getString(2)!=null;
        }
    }
    private void restoreAndVerify(){
        if(!allowed())return;
        if(parentId<0){report("No saved series. Choose the destination calendar or create the test series.");return;}
        if(!parentExists()){report("Saved test series could not be found in its original calendar. State retained; no new series created.");return;}
        int remain=0;StringBuilder b=new StringBuilder("Occurrence verification:\n");
        for(long t:new long[]{first,middle,last}){
            boolean present=occurrenceExists(t);if(present)remain++;
            b.append(fmt(t)).append(": ").append(present?"PRESENT":"ABSENT / DELETED").append("\n");
        }
        report(b+"Present: "+remain+" / 3. Check Samsung Calendar and account sync separately.");
    }
    private String fmt(long t){return android.text.format.DateFormat.format("EEE, MMM d yyyy h:mm a",t).toString();}
    private void saveState(){
        getSharedPreferences(PREF,MODE_PRIVATE).edit().putLong("calendarId",calendarId)
            .putLong("parentId",parentId).putLong("first",first).putLong("middle",middle).putLong("last",last)
            .putString("calendarLabel",calendarLabel).apply();
    }
    private void loadState(){
        android.content.SharedPreferences p=getSharedPreferences(PREF,MODE_PRIVATE);
        calendarId=p.getLong("calendarId",-1);parentId=p.getLong("parentId",-1);
        first=p.getLong("first",-1);middle=p.getLong("middle",-1);last=p.getLong("last",-1);
        calendarLabel=p.getString("calendarLabel","Not selected");
    }
}
