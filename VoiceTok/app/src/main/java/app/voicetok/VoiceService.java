package app.voicetok;

import android.app.*;
import android.content.*;
import android.os.*;
import android.speech.*;
import android.view.*;
import android.graphics.Color;
import android.widget.TextView;
import java.util.*;

public class VoiceService extends Service {
    private static VoiceService current;
    private SpeechRecognizer recognizer;
    private WindowManager wm;
    private View bubble;
    private boolean listening = true;
    private static final int ID = 42;
    @Override public void onCreate() {
        super.onCreate(); current = this;
        createChannel(); startForeground(ID, notification("VoiceTok слушает команды"));
        showBubble(); startListening();
    }
    private void startListening() {
        if (!listening) return;
        if (recognizer != null) recognizer.destroy();
        if (!SpeechRecognizer.isRecognitionAvailable(this)) return;
        recognizer = SpeechRecognizer.createSpeechRecognizer(this);
        recognizer.setRecognitionListener(new RecognitionListener() {
            public void onResults(Bundle b) { handle(b.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION)); if (listening) new Handler().postDelayed(() -> startListening(), 250); }
            public void onError(int e) { if (listening) new Handler().postDelayed(() -> startListening(), 500); }
            public void onReadyForSpeech(Bundle b) {} public void onBeginningOfSpeech() {} public void onRmsChanged(float v) {}
            public void onBufferReceived(byte[] b) {} public void onEndOfSpeech() {} public void onPartialResults(Bundle b) {}
            public void onEvent(int a, Bundle b) {}
        });
        Intent i = new Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).putExtra(RecognizerIntent.EXTRA_LANGUAGE, "ru-RU").putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM).putExtra(RecognizerIntent.EXTRA_PARTIAL_RESULTS, false);
        recognizer.startListening(i);
    }
    private void handle(ArrayList<String> results) { if (results == null) return; for (String s : results) { Commands.Action a = Commands.parse(s); if (a != Commands.Action.NONE) { if (a == Commands.Action.STOP) stopSelf(); else TikTokAccessibility.execute(a); break; } } }
    public static void say(String s) { if (current != null) android.widget.Toast.makeText(current, s, android.widget.Toast.LENGTH_SHORT).show(); }
    private void showBubble() { wm = (WindowManager)getSystemService(WINDOW_SERVICE); TextView t = new TextView(this); t.setText("🎙"); t.setTextSize(24); t.setTextColor(Color.WHITE); t.setGravity(17); t.setBackgroundColor(Color.rgb(25, 45, 65)); t.setOnClickListener(v -> { if (listening) { listening=false; t.setText("⏸"); } else { listening=true; t.setText("🎙"); startListening(); } }); bubble=t; WindowManager.LayoutParams p=new WindowManager.LayoutParams(72,72,WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY, WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE, -3); p.gravity=Gravity.TOP|Gravity.END; p.y=180; wm.addView(t,p); }
    private Notification notification(String text) { return new Notification.Builder(this, "voice").setContentTitle("VoiceTok").setContentText(text).setSmallIcon(app.voicetok.R.drawable.ic_mic).setOngoing(true).build(); }
    private void createChannel() { if (Build.VERSION.SDK_INT >= 26) ((NotificationManager)getSystemService(NOTIFICATION_SERVICE)).createNotificationChannel(new NotificationChannel("voice", "VoiceTok", NotificationManager.IMPORTANCE_LOW)); }
    @Override public int onStartCommand(Intent i,int f,int id){return START_NOT_STICKY;}
    @Override public void onDestroy(){ listening=false; if(recognizer!=null)recognizer.destroy(); if(bubble!=null&&wm!=null)wm.removeView(bubble); current=null; super.onDestroy(); }
    @Override public android.os.IBinder onBind(Intent i){return null;}
}
