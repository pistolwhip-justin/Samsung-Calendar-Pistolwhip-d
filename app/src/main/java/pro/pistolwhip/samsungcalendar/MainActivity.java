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
import java.util.Calendar;
import java.util.TimeZone;

public class MainActivity extends Activity {
    private static final int REQ = 42;
    private TextView status;
    private long parentId = -1, first = -1, middle = -1, last = -1;
    private long calendarId = -1;
    private final String title = "PW SAFETY LAB TEST SERIES";
    private LinearLayout root;

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        root = new LinearLayout(this); root.setOrientation(LinearLayout.VERTICAL); root.setPadding(24,24,24,24);
        ScrollView scroll = new ScrollView(this); scroll.addView(root); setContentView(scroll);
        addText("📅 Samsung Calendar Pistolwhip'd — Safety Lab\n\nThis test app creates its own clearly named 3-day recurring test event in a writable calendar. It never selects or changes your existing events. You explicitly trigger each occurrence cancellation.\n\nIMPORTANT: test only with a calendar/account you are comfortable using. Local provider behavior can be checked here; sync persistence must be checked in Samsung Calendar after sync.");
        addButton("1. Grant calendar access", v -> request());
        addButton("2. Create disposable 3-day test series", v -> createSeries());
        addButton("Cancel FIRST occurrence", v -> confirmCancel(0));
        addButton("Cancel MIDDLE occurrence", v -> confirmCancel(1));
        addButton("Cancel FINAL occurrence", v -> confirmCancel(2));
        addButton("Refresh / verify current series", v -> verify());
        addText("The test series remains after cancellation. Use Samsung Calendar to inspect it. To remove the disposable test series completely, long-press its uniquely named series in Samsung Calendar and delete the entire series yourself after testing.");
        status = new TextView(this); status.setTextSize(14); status.setPadding(0,20,0,10); root.addView(status);
        report("Ready. Grant access, then create the test series.");
    }
    private void addText(String s) { TextView t=new TextView(this); t.setText(s); t.setTextSize(16); t.setPadding(0,0,0,18); root.addView(t); }
    private void addButton(String s, View.OnClickListener l) { Button b=new Button(this); b.setText(s); b.setOnClickListener(l); root.addView(b); }
    private void report(String s) { status.setText(s); }
    private void request() {
        if (checkSelfPermission(Manifest.permission.READ_CALENDAR)!=PackageManager.PERMISSION_GRANTED ||
            checkSelfPermission(Manifest.permission.WRITE_CALENDAR)!=PackageManager.PERMISSION_GRANTED)
            requestPermissions(new String[]{Manifest.permission.READ_CALENDAR,Manifest.permission.WRITE_CALENDAR},REQ);
        else report("Calendar permissions granted.");
    }
    @Override public void onRequestPermissionsResult(int r,String[] p,int[] g) { super.onRequestPermissionsResult(r,p,g); if(r==REQ) report(g.length>1 && g[0]==0 && g[1]==0 ? "Calendar permissions granted." : "Permission denied. No calendar changes made."); }
    private boolean allowed() { if(checkSelfPermission(Manifest.permission.READ_CALENDAR)!=0 || checkSelfPermission(Manifest.permission.WRITE_CALENDAR)!=0){report("Grant both calendar permissions first.");return false;} return true; }
    private long findWritableCalendar() {
        String[] projection={CalendarContract.Calendars._ID,CalendarContract.Calendars.CALENDAR_DISPLAY_NAME,CalendarContract.Calendars.CALENDAR_ACCESS_LEVEL,CalendarContract.Calendars.VISIBLE};
        try(Cursor c=getContentResolver().query(CalendarContract.Calendars.CONTENT_URI,projection,CalendarContract.Calendars.CALENDAR_ACCESS_LEVEL+" >= ?",new String[]{Integer.toString(CalendarContract.Calendars.CAL_ACCESS_CONTRIBUTOR)},null)){
            if(c!=null && c.moveToFirst()) { String name=c.getString(1); long id=c.getLong(0); report("Using writable calendar: "+name+" (ID "+id+")"); return id; }
        } catch(Exception e){ report("Calendar lookup failed: "+e); }
        return -1;
    }
    private void createSeries() {
        if(!allowed()) return;
        if(parentId!=-1){report("A test series is already loaded in this app session. Verify or remove it before creating another.");return;}
        calendarId=findWritableCalendar(); if(calendarId<0){report("No writable calendar found. Create/select a writable calendar in Samsung Calendar and retry.");return;}
        Calendar c=Calendar.getInstance(); c.add(Calendar.DAY_OF_YEAR,1); c.set(Calendar.HOUR_OF_DAY,9); c.set(Calendar.MINUTE,0); c.set(Calendar.SECOND,0); c.set(Calendar.MILLISECOND,0);
        first=c.getTimeInMillis(); middle=first+86400000L; last=first+172800000L;
        ContentValues v=new ContentValues(); v.put(CalendarContract.Events.DTSTART,first); v.put(CalendarContract.Events.DTEND,first+3600000L);
        v.put(CalendarContract.Events.TITLE,title); v.put(CalendarContract.Events.DESCRIPTION,"Disposable test event created by Samsung Calendar Pistolwhip'd Safety Lab. No real event content.");
        v.put(CalendarContract.Events.CALENDAR_ID,calendarId); v.put(CalendarContract.Events.EVENT_TIMEZONE,TimeZone.getDefault().getID());
        v.put(CalendarContract.Events.RRULE,"FREQ=DAILY;COUNT=3"); v.put(CalendarContract.Events.HAS_ALARM,0);
        try { Uri u=getContentResolver().insert(CalendarContract.Events.CONTENT_URI,v); if(u==null) throw new Exception("Provider returned null URI"); parentId=ContentUris.parseId(u); report("CREATED test series. Parent ID "+parentId+"\nOccurrences: "+fmt(first)+", "+fmt(middle)+", "+fmt(last)+"\nNow cancel each occurrence separately and verify."); }
        catch(Exception e){report("CREATE FAILED; no test available: "+e);}
    }
    private String fmt(long t){return android.text.format.DateFormat.format("EEE, MMM d yyyy h:mm a",t).toString();}
    private void confirmCancel(int index) {
        if(!allowed() || parentId<0){report("Create the disposable test series first.");return;}
        long target=index==0?first:index==1?middle:last;
        new AlertDialog.Builder(this).setTitle("Cancel one test occurrence?")
          .setMessage("This will insert a STATUS_CANCELED single-instance exception for "+fmt(target)+". It will NOT delete the parent series. Continue?")
          .setNegativeButton("No",null).setPositiveButton("Cancel this occurrence",(d,w)->cancelOne(target)).show();
    }
    private boolean exists(long t) {
        Uri.Builder b=CalendarContract.Instances.CONTENT_URI.buildUpon(); ContentUris.appendId(b,t-60000); ContentUris.appendId(b,t+3600000);
        try(Cursor c=getContentResolver().query(b.build(),new String[]{CalendarContract.Instances.BEGIN,CalendarContract.Instances.END,CalendarContract.Instances.EVENT_ID},null,null,null)){
            if(c!=null) while(c.moveToNext()) if(c.getLong(0)==t && c.getLong(2)==parentId) return true;
        } return false;
    }
    private void cancelOne(long target) {
        try {
            if(!exists(target)){report("FAIL CLOSED: target occurrence is not currently present; no write performed.");return;}
            Uri ex=ContentUris.withAppendedId(CalendarContract.Events.CONTENT_EXCEPTION_URI,parentId);
            ContentValues v=new ContentValues(); v.put(CalendarContract.Events.ORIGINAL_INSTANCE_TIME,target); v.put(CalendarContract.Events.STATUS,CalendarContract.Events.STATUS_CANCELED);
            Uri result=getContentResolver().insert(ex,v);
            if(result==null) throw new Exception("Provider returned null exception URI");
            boolean gone=!exists(target); int remaining=0;
            for(long t:new long[]{first,middle,last}) if(exists(t)) remaining++;
            report((gone?"PASS: target occurrence is absent after exception insert.":"FAIL: target still appears after exception insert.")+
                "\nRemaining original occurrences detected: "+remaining+" of 3"+
                "\nParent series ID: "+parentId+"\nException URI: "+result+
                "\n\nThis is local-provider evidence only. Check Samsung Calendar UI and repeat after account sync. Do not treat this as sync validation.");
        } catch(Exception e){report("FAIL CLOSED: exception insert/verification failed. "+e);}
    }
    private void verify() {
        if(parentId<0){report("No test series loaded in this app session.");return;}
        try { int n=0; StringBuilder s=new StringBuilder("Occurrences currently visible for test series:\n");
            for(long t:new long[]{first,middle,last}) { boolean yes=exists(t); if(yes)n++; s.append(fmt(t)).append(": ").append(yes?"PRESENT":"CANCELED / ABSENT").append("\n");}
            report(s+"Visible count: "+n+" / 3.\nParent ID: "+parentId+". This session remembers IDs only until app process is closed.");
        } catch(Exception e){report("Verification query failed: "+e);}
    }
}
