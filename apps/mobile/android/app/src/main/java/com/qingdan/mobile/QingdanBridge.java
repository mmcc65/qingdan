package com.qingdan.mobile;

import android.content.Intent;
import android.net.Uri;
import android.provider.Settings;
import android.webkit.JavascriptInterface;

public final class QingdanBridge {
    private final MainActivity activity;

    QingdanBridge(MainActivity activity) {
        this.activity = activity;
    }

    @JavascriptInterface
    public void onStateChanged(String json) {
        StateStore.save(activity, json);
        AlarmScheduler.scheduleAll(activity, json);
        QingdanWidget.updateAll(activity);
    }

    @JavascriptInterface
    public String getState() {
        return StateStore.load(activity);
    }

    @JavascriptInterface
    public void testReminder() {
        NotificationHelper.showTaskReminder(activity, 900001, "测试待办事项");
    }

    @JavascriptInterface
    public boolean hasExactReminderPermission() {
        return AlarmScheduler.canScheduleExact(activity);
    }

    @JavascriptInterface
    public void openExactReminderSettings() {
        Intent intent = new Intent(Settings.ACTION_REQUEST_SCHEDULE_EXACT_ALARM,
                Uri.parse("package:" + activity.getPackageName()))
                .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        try {
            activity.startActivity(intent);
        } catch (RuntimeException ignored) {
            Intent details = new Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS,
                    Uri.parse("package:" + activity.getPackageName()))
                    .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            activity.startActivity(details);
        }
    }

    @JavascriptInterface
    public void checkForUpdate(String manifestUrls, boolean userInitiated) {
        activity.runOnUiThread(() -> activity.checkForUpdate(manifestUrls, userInitiated));
    }

    @JavascriptInterface
    public String getAppVersion() {
        return activity.getAppVersionName();
    }
}
