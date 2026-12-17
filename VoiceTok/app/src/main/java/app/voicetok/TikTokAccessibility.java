package app.voicetok;

import android.accessibilityservice.AccessibilityService;
import android.accessibilityservice.GestureDescription;
import android.graphics.Path;
import android.os.Bundle;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityEvent;
import java.util.Locale;

public class TikTokAccessibility extends AccessibilityService {
    private static TikTokAccessibility instance;
    private Commands.Action pending = Commands.Action.NONE;
    private long expires;
    @Override protected void onServiceConnected() { instance = this; }
    @Override public void onAccessibilityEvent(AccessibilityEvent event) { }
    @Override public void onInterrupt() { instance = null; }

    public static void execute(Commands.Action action) {
        if (instance == null) return;
        AccessibilityNodeInfo root = instance.getRootInActiveWindow();
        String pkg = root == null ? "" : String.valueOf(root.getPackageName());
        if (!pkg.equals("com.zhiliaoapp.musically") && !pkg.equals("com.ss.android.ugc.trill")) {
            instance.pending = Commands.Action.NONE;
            VoiceService.say("Открой TikTok — управление работает только в нём");
            return;
        }
        if (action == Commands.Action.NEXT) instance.swipe(true);
        else if (action == Commands.Action.PREVIOUS) instance.swipe(false);
        else if (action == Commands.Action.LIKE) instance.clickAny("лайк", "like");
        else if (action == Commands.Action.FOLLOW || action == Commands.Action.REPOST) {
            instance.pending = action;
            instance.expires = android.os.SystemClock.elapsedRealtime() + 8000;
            VoiceService.say("Скажи подтверждаю в течение 8 секунд");
        }
        else if (action == Commands.Action.CONFIRM) {
            Commands.Action confirmed = instance.pending;
            instance.pending = Commands.Action.NONE;
            if (android.os.SystemClock.elapsedRealtime() > instance.expires) return;
            if (confirmed == Commands.Action.FOLLOW) instance.clickAny("подписаться", "follow");
            else if (confirmed == Commands.Action.REPOST) instance.clickAny("репост", "repost");
        }
        else if (action == Commands.Action.CANCEL) instance.pending = Commands.Action.NONE;
    }

    private void swipe(boolean next) {
        Path path = new Path(); float x = getResources().getDisplayMetrics().widthPixels / 2f;
        float from = getResources().getDisplayMetrics().heightPixels * (next ? .78f : .25f);
        float to = getResources().getDisplayMetrics().heightPixels * (next ? .25f : .78f);
        path.moveTo(x, from); path.lineTo(x, to);
        dispatchGesture(new GestureDescription.Builder().addStroke(new GestureDescription.StrokeDescription(path, 0, 350)).build(), null, null);
    }

    private void clickAny(String... labels) {
        AccessibilityNodeInfo root = getRootInActiveWindow(); if (root == null) return;
        for (String label : labels) {
            AccessibilityNodeInfo node = root.findAccessibilityNodeInfosByText(label).stream().findFirst().orElse(null);
            if (node != null) { if (!node.performAction(AccessibilityNodeInfo.ACTION_CLICK) && node.getParent() != null) node.getParent().performAction(AccessibilityNodeInfo.ACTION_CLICK); return; }
        }
        // TikTok often has unlabeled icons; text lookup is safer than guessing coordinates.
    }
}
