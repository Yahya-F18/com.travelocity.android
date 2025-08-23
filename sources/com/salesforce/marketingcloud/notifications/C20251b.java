package com.salesforce.marketingcloud.notifications;

import android.annotation.SuppressLint;
import android.app.NotificationChannel;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.core.app.C3743m;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import com.salesforce.marketingcloud.C20059R;
import com.salesforce.marketingcloud.C20144g;
import com.salesforce.marketingcloud.notifications.NotificationManager;
import com.salesforce.marketingcloud.notifications.NotificationMessage;
import com.salesforce.marketingcloud.util.C20354j;
import io.ably.lib.util.AgentHeaderCreator;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;

/* renamed from: com.salesforce.marketingcloud.notifications.b */
/* loaded from: classes11.dex */
class C20251b implements NotificationManager.NotificationBuilder {

    /* renamed from: a */
    private final NotificationManager.NotificationLaunchIntentProvider f69295a;

    /* renamed from: b */
    private final NotificationManager.NotificationBuilder f69296b;

    /* renamed from: c */
    private final NotificationManager.NotificationChannelIdProvider f69297c;

    /* renamed from: d */
    final int f69298d;

    /* renamed from: com.salesforce.marketingcloud.notifications.b$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        static final /* synthetic */ int[] f69299a;

        static {
            int[] iArr = new int[NotificationMessage.Sound.values().length];
            f69299a = iArr;
            try {
                iArr[NotificationMessage.Sound.CUSTOM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f69299a[NotificationMessage.Sound.DEFAULT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f69299a[NotificationMessage.Sound.NONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public C20251b(int i14, NotificationManager.NotificationLaunchIntentProvider notificationLaunchIntentProvider, NotificationManager.NotificationBuilder notificationBuilder, NotificationManager.NotificationChannelIdProvider notificationChannelIdProvider) {
        this.f69295a = notificationLaunchIntentProvider;
        this.f69296b = notificationBuilder;
        this.f69297c = notificationChannelIdProvider;
        this.f69298d = i14;
    }

    /* renamed from: a */
    public static String m58589a(Context context, boolean z14) {
        android.app.NotificationManager notificationManager;
        if (C20354j.m59084c() && (notificationManager = (android.app.NotificationManager) context.getSystemService("notification")) != null && (notificationManager.getNotificationChannel(NotificationManager.DEFAULT_FOREGROUND_CHANNEL_ID) == null || z14)) {
            NotificationChannel notificationChannel = new NotificationChannel(NotificationManager.DEFAULT_FOREGROUND_CHANNEL_ID, context.getString(C20059R.string.mcsdk_foreground_notification_channel_name), 3);
            notificationChannel.enableLights(false);
            notificationChannel.enableVibration(false);
            notificationChannel.setShowBadge(false);
            notificationChannel.setSound(null, null);
            notificationChannel.setLockscreenVisibility(0);
            notificationManager.createNotificationChannel(notificationChannel);
        }
        return NotificationManager.DEFAULT_FOREGROUND_CHANNEL_ID;
    }

    /* renamed from: b */
    public static String m58590b(Context context, boolean z14) {
        android.app.NotificationManager notificationManager;
        if (C20354j.m59084c() && (notificationManager = (android.app.NotificationManager) context.getSystemService("notification")) != null && (notificationManager.getNotificationChannel(NotificationManager.DEFAULT_CHANNEL_ID) == null || z14)) {
            NotificationChannel notificationChannel = new NotificationChannel(NotificationManager.DEFAULT_CHANNEL_ID, context.getString(C20059R.string.mcsdk_default_notification_channel_name), 3);
            notificationChannel.enableLights(false);
            notificationChannel.enableVibration(false);
            notificationChannel.setShowBadge(true);
            notificationChannel.setLockscreenVisibility(0);
            notificationManager.createNotificationChannel(notificationChannel);
        }
        return NotificationManager.DEFAULT_CHANNEL_ID;
    }

    /* renamed from: c */
    public PendingIntent m58594c(Context context, @NonNull NotificationMessage notificationMessage) {
        try {
            NotificationManager.NotificationLaunchIntentProvider notificationLaunchIntentProvider = this.f69295a;
            if (notificationLaunchIntentProvider != null) {
                return notificationLaunchIntentProvider.getNotificationPendingIntent(context, notificationMessage);
            }
        } catch (IllegalArgumentException e14) {
            C20144g.m57928b(NotificationManager.f69268d, e14, "Missing FLAG_IMMUTABLE or FLAG_MUTABLE flag in PendingIntent", new Object[0]);
        }
        int iM59068a = C20354j.m59068a(134217728);
        Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(context.getPackageName());
        if (launchIntentForPackage == null) {
            return null;
        }
        Intent intentM58569a = NotificationManager.m58569a(launchIntentForPackage, notificationMessage);
        intentM58569a.addFlags(134217728);
        return PendingIntent.getActivity(context, notificationMessage.notificationId(), intentM58569a, iM59068a);
    }

    @Override // com.salesforce.marketingcloud.notifications.NotificationManager.NotificationBuilder
    @NonNull
    public C3743m.e setupNotificationBuilder(@NonNull Context context, @NonNull NotificationMessage notificationMessage) {
        C3743m.e eVarM58588a;
        NotificationManager.NotificationBuilder notificationBuilder = this.f69296b;
        if (notificationBuilder != null) {
            try {
                eVarM58588a = notificationBuilder.setupNotificationBuilder(context, notificationMessage);
            } catch (Exception e14) {
                C20144g.m57928b(NotificationManager.f69268d, e14, "Custom notification builder threw an exception.  Using default notification builder.", new Object[0]);
            }
        } else {
            eVarM58588a = null;
        }
        if (eVarM58588a == null) {
            eVarM58588a = m58588a(context, notificationMessage, m58593b(context, notificationMessage), this.f69298d);
            PendingIntent pendingIntentM58594c = m58594c(context, notificationMessage);
            if (pendingIntentM58594c != null) {
                eVarM58588a.m16323j(NotificationManager.redirectIntentForAnalytics(context, pendingIntentM58594c, notificationMessage, true));
            }
        }
        return eVarM58588a;
    }

    /* renamed from: a */
    private static Bitmap m58586a(String str) throws IOException {
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(new URL(str).openConnection()));
            httpURLConnection.setDoInput(true);
            httpURLConnection.setReadTimeout(30000);
            httpURLConnection.setConnectTimeout(30000);
            httpURLConnection.connect();
            return BitmapFactory.decodeStream(httpURLConnection.getInputStream());
        } catch (Exception e14) {
            C20144g.m57928b(NotificationManager.f69268d, e14, "Unable to download image %s", str);
            return null;
        }
    }

    @SuppressLint({"NewApi"})
    /* renamed from: b */
    public String m58593b(Context context, NotificationMessage notificationMessage) {
        String notificationChannelId;
        NotificationManager.NotificationChannelIdProvider notificationChannelIdProvider = this.f69297c;
        if (notificationChannelIdProvider != null) {
            try {
                notificationChannelId = notificationChannelIdProvider.getNotificationChannelId(context, notificationMessage);
            } catch (Exception e14) {
                C20144g.m57928b(NotificationManager.f69268d, e14, "Exception thrown while app determined channel id for notification message.", new Object[0]);
            }
        } else {
            notificationChannelId = null;
        }
        if (notificationChannelId != null) {
            return notificationChannelId;
        }
        m58590b(context, false);
        return NotificationManager.DEFAULT_CHANNEL_ID;
    }

    /* renamed from: a */
    private static Uri m58587a(Context context, String str, Uri uri) {
        int identifier = context.getResources().getIdentifier(m58591b(str), "raw", context.getPackageName());
        if (identifier <= 0) {
            return uri;
        }
        return Uri.parse("android.resource://" + context.getPackageName() + AgentHeaderCreator.AGENT_DIVIDER + identifier);
    }

    /* renamed from: b */
    private static String m58591b(String str) {
        return (str == null || str.lastIndexOf(46) <= 0) ? str : str.substring(0, str.lastIndexOf(46));
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x005e  */
    @androidx.annotation.NonNull
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static androidx.core.app.C3743m.e m58588a(android.content.Context r5, com.salesforce.marketingcloud.notifications.NotificationMessage r6, java.lang.String r7, int r8) {
        /*
            androidx.core.app.m$e r0 = new androidx.core.app.m$e
            r0.<init>(r5, r7)
            android.content.pm.ApplicationInfo r7 = r5.getApplicationInfo()
            int r7 = r7.icon
            if (r7 <= 0) goto L18
            android.content.res.Resources r1 = r5.getResources()
            android.graphics.Bitmap r7 = android.graphics.BitmapFactory.decodeResource(r1, r7)
            r0.m16330q(r7)
        L18:
            r0.m16338y(r8)
            java.lang.String r7 = r6.title()
            r0.m16325l(r7)
            java.lang.String r7 = r6.mediaUrl()
            boolean r7 = android.text.TextUtils.isEmpty(r7)
            r8 = 1
            r1 = 0
            if (r7 != 0) goto L5e
            java.lang.String r7 = r6.mediaUrl()     // Catch: java.lang.Exception -> L4e
            android.graphics.Bitmap r7 = m58586a(r7)     // Catch: java.lang.Exception -> L4e
            if (r7 == 0) goto L5e
            androidx.core.app.m$b r2 = new androidx.core.app.m$b     // Catch: java.lang.Exception -> L4e
            r2.<init>()     // Catch: java.lang.Exception -> L4e
            androidx.core.app.m$b r7 = r2.m16299i(r7)     // Catch: java.lang.Exception -> L4e
            java.lang.String r2 = r6.alert()     // Catch: java.lang.Exception -> L4e
            androidx.core.app.m$b r7 = r7.m16300j(r2)     // Catch: java.lang.Exception -> L4e
            r0.m16310A(r7)     // Catch: java.lang.Exception -> L4e
            r7 = r8
            goto L5f
        L4e:
            r7 = move-exception
            java.lang.String r2 = com.salesforce.marketingcloud.notifications.NotificationManager.f69268d
            java.lang.String r3 = r6.mediaUrl()
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            java.lang.String r4 = "Unable to load notification image %s"
            com.salesforce.marketingcloud.C20144g.m57928b(r2, r7, r4, r3)
        L5e:
            r7 = r1
        L5f:
            if (r7 != 0) goto L70
            java.lang.String r2 = r6.mediaAltText()
            boolean r2 = android.text.TextUtils.isEmpty(r2)
            if (r2 != 0) goto L70
            java.lang.String r2 = r6.mediaAltText()
            goto L74
        L70:
            java.lang.String r2 = r6.alert()
        L74:
            r0.m16324k(r2)
            r0.m16311B(r2)
            if (r7 != 0) goto L90
            androidx.core.app.m$c r7 = new androidx.core.app.m$c
            r7.<init>()
            androidx.core.app.m$c r7 = r7.m16306h(r2)
            java.lang.String r2 = r6.title()
            androidx.core.app.m$c r7 = r7.m16307i(r2)
            r0.m16310A(r7)
        L90:
            int[] r7 = com.salesforce.marketingcloud.notifications.C20251b.a.f69299a
            com.salesforce.marketingcloud.notifications.NotificationMessage$Sound r2 = r6.sound()
            int r2 = r2.ordinal()
            r7 = r7[r2]
            if (r7 == r8) goto Lb5
            r5 = 2
            if (r7 == r5) goto Laf
            r5 = 3
            if (r7 == r5) goto La5
            goto Lc0
        La5:
            java.lang.String r5 = com.salesforce.marketingcloud.notifications.NotificationManager.f69268d
            java.lang.Object[] r6 = new java.lang.Object[r1]
            java.lang.String r7 = "No sound was set for notification."
            com.salesforce.marketingcloud.C20144g.m57923a(r5, r7, r6)
            goto Lc0
        Laf:
            android.net.Uri r5 = android.provider.Settings.System.DEFAULT_NOTIFICATION_URI
        Lb1:
            r0.m16339z(r5)
            goto Lc0
        Lb5:
            java.lang.String r6 = r6.soundName()
            android.net.Uri r7 = android.provider.Settings.System.DEFAULT_NOTIFICATION_URI
            android.net.Uri r5 = m58587a(r5, r6, r7)
            goto Lb1
        Lc0:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.salesforce.marketingcloud.notifications.C20251b.m58588a(android.content.Context, com.salesforce.marketingcloud.notifications.NotificationMessage, java.lang.String, int):androidx.core.app.m$e");
    }

    @SuppressLint({"NewApi"})
    /* renamed from: a */
    public String m58592a(Context context, NotificationMessage notificationMessage) {
        String notificationChannelId;
        NotificationManager.NotificationChannelIdProvider notificationChannelIdProvider = this.f69297c;
        if (notificationChannelIdProvider != null) {
            try {
                notificationChannelId = notificationChannelIdProvider.getNotificationChannelId(context, notificationMessage);
            } catch (Exception e14) {
                C20144g.m57928b(NotificationManager.f69268d, e14, "Exception thrown while app determined channel id for notification message.", new Object[0]);
            }
        } else {
            notificationChannelId = null;
        }
        if (notificationChannelId != null) {
            return notificationChannelId;
        }
        m58589a(context, false);
        return NotificationManager.DEFAULT_FOREGROUND_CHANNEL_ID;
    }
}
