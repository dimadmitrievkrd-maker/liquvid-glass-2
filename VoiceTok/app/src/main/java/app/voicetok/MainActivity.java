package app.voicetok;

import android.Manifest;
import android.app.Activity;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.provider.Settings;
import android.view.Gravity;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {
    private TextView status;
    private int pad;

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        pad = (int) (24 * getResources().getDisplayMetrics().density);
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL); root.setPadding(pad, pad, pad, pad);
        root.setBackgroundColor(Color.rgb(11, 16, 29));
        TextView title = text("VoiceTok", 30, Color.WHITE);
        root.addView(title);
        TextView help = text("Управляй TikTok голосом без рук", 17, Color.rgb(160, 175, 200));
        root.addView(help, full(0));
        status = text("Для старта включи доступы ниже", 15, Color.rgb(98, 242, 203));
        root.addView(status, full(28));
        Button overlay = button("① Разрешить плавающую панель");
        overlay.setOnClickListener(v -> { startActivity(new Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION, Uri.parse("package:" + getPackageName()))); });
        root.addView(overlay, full(10));
        Button accessibility = button("② Включить управление TikTok");
        accessibility.setOnClickListener(v -> startActivity(new Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS)));
        root.addView(accessibility, full(10));
        Button mic = button("③ Разрешить микрофон и запустить");
        mic.setOnClickListener(v -> start()); root.addView(mic, full(24));
        TextView commands = text("Команды:\n«следующее» / «назад»\n«лайк»\n«подписка» — попросит подтверждение\n«репост» — попросит подтверждение\n«стоп» — выключить голосовое управление", 16, Color.WHITE);
        root.addView(commands, full(0));
        setContentView(root);
    }

    private void start() {
        if (android.os.Build.VERSION.SDK_INT >= 23 && checkSelfPermission(Manifest.permission.RECORD_AUDIO) != PackageManager.PERMISSION_GRANTED) {
            requestPermissions(new String[]{Manifest.permission.RECORD_AUDIO}, 10); return;
        }
        if (!Settings.canDrawOverlays(this)) { status.setText("Сначала разреши плавающую панель"); return; }
        startForegroundService(new Intent(this, VoiceService.class));
        status.setText("Запущено. Открой TikTok и говори команды");
    }

    private TextView text(String value, int size, int color) { TextView v = new TextView(this); v.setText(value); v.setTextSize(size); v.setTextColor(color); return v; }
    private Button button(String value) { Button b = new Button(this); b.setText(value); return b; }
    private LinearLayout.LayoutParams full(int top) { LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(-1, -2); p.topMargin = top; return p; }
}
