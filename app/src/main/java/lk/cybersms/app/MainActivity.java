package lk.cybersms.app;

import android.app.Activity;
import android.app.AlertDialog;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.Gravity;
import android.view.ViewGroup;
import android.widget.*;

public class MainActivity extends Activity {
    private final int bg = Color.rgb(7, 13, 12), panel = Color.rgb(15, 27, 24), green = Color.rgb(0, 235, 145);
    private EditText phone, message;
    private CheckBox consent;
    private TextView status, history;
    private int template = 0;
    private final String[] templates = {
        "Hello! This is a service update from our business.",
        "Your appointment reminder: please contact us if you need to reschedule.",
        "Your order update is ready. Thank you for choosing us.",
        "A quick reminder about your upcoming appointment.",
        "Thank you for your recent purchase. We appreciate your support.",
        "Your request has been received. Our team will follow up soon.",
        "Staff notice: please check the latest team update.",
        "Your booking has been confirmed. Thank you.",
        "We are checking in regarding your recent inquiry.",
        "Important service information: please contact our team."
    };

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        ScrollView scroll = new ScrollView(this); scroll.setBackgroundColor(bg);
        LinearLayout root = new LinearLayout(this); root.setOrientation(LinearLayout.VERTICAL); root.setPadding(22, 28, 22, 28); scroll.addView(root);
        TextView brand = new TextView(this); brand.setText("CYBER SMS"); brand.setTextColor(green); brand.setTextSize(30); brand.setTypeface(Typeface.DEFAULT_BOLD); brand.setGravity(Gravity.CENTER); root.addView(brand);
        TextView sub = new TextView(this); sub.setText("BUSINESS MESSAGING CONSOLE  •  LK"); sub.setTextColor(Color.LTGRAY); sub.setGravity(Gravity.CENTER); sub.setPadding(0,4,0,24); root.addView(sub);
        addLabel(root,"RECIPIENT PHONE NUMBER"); phone = edit("+94 7X XXX XXXX"); root.addView(phone);
        addLabel(root,"MESSAGE TEMPLATE"); Spinner spinner = new Spinner(this); String[] labels = new String[10]; for(int i=0;i<10;i++) labels[i] = String.format("Template %02d",i+1); spinner.setAdapter(new ArrayAdapter<String>(this, android.R.layout.simple_spinner_dropdown_item, labels)); root.addView(spinner);
        addLabel(root,"MESSAGE PREVIEW"); message = edit("Write or select a message..."); message.setMinLines(4); message.setGravity(Gravity.TOP); root.addView(message);
        spinner.setOnItemSelectedListener(new android.widget.AdapterView.OnItemSelectedListener(){ public void onNothingSelected(android.widget.AdapterView<?> p){} public void onItemSelected(android.widget.AdapterView<?> p, android.view.View v,int pos,long id){ template=pos; message.setText(templates[pos]); }});
        consent = new CheckBox(this); consent.setText("I confirm this recipient has agreed to receive this business message."); consent.setTextColor(Color.WHITE); root.addView(consent);
        Button preview = button("REVIEW MESSAGE"); root.addView(preview);
        status = new TextView(this); status.setText("STATUS: DEMO MODE — no SMS has been sent"); status.setTextColor(green); status.setPadding(0,18,0,12); root.addView(status);
        addLabel(root,"LOCAL SESSION HISTORY"); history = new TextView(this); history.setText("No messages in this session."); history.setTextColor(Color.LTGRAY); history.setPadding(14,14,14,14); history.setBackgroundColor(panel); root.addView(history);
        TextView note = new TextView(this); note.setText("SECURITY NOTE\nText.lk API credentials must never be stored in this APK. Live sending requires a secure backend, verified sender ID, and recipient consent/opt-out controls. This build is a UI prototype only."); note.setTextColor(Color.GRAY); note.setPadding(0,24,0,8); root.addView(note);
        preview.setOnClickListener(v -> review());
        setContentView(scroll);
    }
    private EditText edit(String hint){ EditText e=new EditText(this); e.setSingleLine(false); e.setHint(hint); e.setHintTextColor(Color.GRAY); e.setTextColor(Color.WHITE); e.setPadding(14,10,14,10); e.setBackgroundColor(panel); LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(-1,-2); lp.bottomMargin=12; e.setLayoutParams(lp); return e; }
    private void addLabel(LinearLayout root,String text){ TextView t=new TextView(this); t.setText(text); t.setTextColor(green); t.setTypeface(Typeface.DEFAULT_BOLD); t.setPadding(0,16,0,6); root.addView(t); }
    private Button button(String text){ Button b=new Button(this); b.setText(text); b.setTextColor(Color.BLACK); b.setBackgroundTintList(android.content.res.ColorStateList.valueOf(green)); return b; }
    private void review(){
        String number=phone.getText().toString().trim(), body=message.getText().toString().trim();
        if(number.length()<9 || body.isEmpty()){ status.setText("STATUS: Enter a valid phone number and message."); return; }
        if(!consent.isChecked()){ status.setText("STATUS: Confirm recipient consent before proceeding."); return; }
        new AlertDialog.Builder(this).setTitle("Review business message").setMessage("To: "+number+"\n\n"+body+"\n\nDemo only: this prototype will not send an SMS.").setNegativeButton("CANCEL",(d,w)->{}).setPositiveButton("ADD TO DEMO HISTORY",(d,w)->{ history.setText("To: "+number+"\nTemplate: "+(template+1)+"\n"+body+"\n\nStatus: DEMO — not sent"); status.setText("STATUS: Saved to local demo history — not sent"); }).show();
    }
}