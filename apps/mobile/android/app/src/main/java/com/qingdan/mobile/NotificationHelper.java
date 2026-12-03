package com.qingdan.mobile;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;

final class NotificationHelper {
    private static final String CHANNEL = "qingdan_reminders";

    private NotificationHelper() {}

    static void createChannel(Context context) {
        if (Build.VERSION.SDK_INT < 26) return;
        NotificationChannel channel = new NotificationChannel(
                CHANNEL, "待办与日程提醒", NotificationManager.IMPORTANCE_HIGH);
        channel.setDescription("用户主动设置的待办、重复任务和日程到时提醒");
        channel.enableVibration(true);
        context.getSystemService(NotificationManager.class).createNotificationChannel(channel);
    }

    static void showTaskReminder(Context context, int id, String taskName) {
        String text = taskName == null || taskName.trim().isEmpty()
                ? "有待办事项需要处理" : taskName.trim();
        createChannel(context);
        Intent open = new Intent(context, MainActivity.class)
                .addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
        PendingIntent content = PendingIntent.getActivity(context, id, open,
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
        Notification notification = new Notification.Builder(context, CHANNEL)
                .setSmallIcon(com.qingdan.mobile.R.drawable.qingdan_icon)
                .setContentTitle("待办提醒：" + text)
                .setContentText(text)
                .setSubText("待办事项")
                .setStyle(new Notification.BigTextStyle().bigText(text))
                .setContentIntent(content)
                .setAutoCancel(true)
                // User-scheduled tasks use REMINDER on every send path.
                .setCategory(Notification.CATEGORY_REMINDER)
                .setVisibility(Notification.VISIBILITY_PUBLIC)
                .build();
        context.getSystemService(NotificationManager.class).notify(id, notification);
    }
}
