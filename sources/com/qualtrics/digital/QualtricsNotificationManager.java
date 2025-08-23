package com.qualtrics.digital;

import android.app.AlarmManager;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import androidx.core.app.C3743m;
import androidx.core.app.C3747q;
import com.qualtrics.C19851R;
import java.util.UUID;

/* loaded from: classes11.dex */
public class QualtricsNotificationManager extends BroadcastReceiver {
    private static final String CHANNEL_ID = "qualtrics_notification_channel";

    public final class IntentKeys {
        static final String ACTIONSETID = "actionSetID";
        static final String AUTO_CLOSE_AT_END_OF_SURVEY = "autoCloseAtEndOfSurvey";
        static final String CREATIVEID = "creativeID";
        private static final String DESCRIPTION = "description";
        static final String INTERCEPTID = "interceptID";
        static final String TARGET_URL = "targetURL";
        private static final String TITLE = "title";

        public IntentKeys() {
        }
    }

    public static void createChannel(Context context) throws Resources.NotFoundException {
        String string = context.getResources().getString(C19851R.string.qualtrics_channel_name);
        String string2 = context.getResources().getString(C19851R.string.qualtrics_channel_description);
        NotificationChannel notificationChannel = new NotificationChannel(CHANNEL_ID, string, 3);
        notificationChannel.setDescription(string2);
        ((NotificationManager) context.getSystemService(NotificationManager.class)).createNotificationChannel(notificationChannel);
    }

    private static void display(Context context, String str, String str2, String str3, String str4, String str5, String str6, boolean z14) {
        String string = UUID.randomUUID().toString();
        int i14 = C19851R.drawable.default_notification_icon;
        int notificationIconAsset = Properties.instance(context).getNotificationIconAsset();
        if (notificationIconAsset != 0) {
            i14 = notificationIconAsset;
        }
        Intent flags = new Intent(context, (Class<?>) QualtricsSurveyActivity.class).putExtra("targetURL", str3).putExtra("interceptID", str4).putExtra("creativeID", str5).putExtra("actionSetID", str6).setData(Uri.parse(string)).setFlags(874512384);
        flags.putExtra("autoCloseAtEndOfSurvey", z14);
        PendingIntent activity = PendingIntent.getActivity(context, 0, flags, 67108864);
        C3743m.e eVarM16318e = new C3743m.e(context, CHANNEL_ID).m16338y(i14).m16325l(str).m16324k(str2).m16335v(0).m16329p(string).m16318e(true);
        if (str3 != null) {
            eVarM16318e.m16323j(activity);
        }
        C3747q.m16418c(context).m16423e(string, 0, eVarM16318e.m16316b());
    }

    public static void schedule(Context context, NotificationOptions notificationOptions, String str, String str2, String str3, String str4, boolean z14) {
        NotificationDisplayOptions notificationDisplayOptions = notificationOptions.Notification;
        if (notificationDisplayOptions.Delay == 0) {
            display(context, notificationDisplayOptions.Title, notificationDisplayOptions.Description, str, str2, str3, str4, z14);
            return;
        }
        String string = UUID.randomUUID().toString();
        Bundle bundle = new Bundle();
        bundle.putString("targetURL", str);
        bundle.putString("description", notificationOptions.Notification.Description);
        bundle.putString("title", notificationOptions.Notification.Title);
        bundle.putString("interceptID", str2);
        bundle.putString("creativeID", str3);
        bundle.putString("actionSetID", str4);
        bundle.putBoolean("autoCloseAtEndOfSurvey", z14);
        ((AlarmManager) context.getSystemService("alarm")).set(2, SystemClock.elapsedRealtime() + (notificationOptions.Notification.Delay * 1000), PendingIntent.getBroadcast(context, 0, new Intent(context, (Class<?>) QualtricsNotificationManager.class).putExtras(bundle).setFlags(874512384).setData(Uri.parse(string)), 67108864));
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        try {
            Bundle extras = intent.getExtras();
            display(context, extras.getString("title"), extras.getString("description"), extras.getString("targetURL"), extras.getString("interceptID"), extras.getString("creativeID"), extras.getString("actionSetID"), extras.getBoolean("autoCloseAtEndOfSurvey"));
        } catch (Throwable th4) {
            CrashReporter.logCrash(th4);
        }
    }
}
