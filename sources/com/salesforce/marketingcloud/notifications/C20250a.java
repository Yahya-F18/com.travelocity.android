package com.salesforce.marketingcloud.notifications;

import android.annotation.SuppressLint;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.collection.C1740b;
import androidx.core.app.C3743m;
import androidx.core.app.C3747q;
import com.salesforce.marketingcloud.C20144g;
import com.salesforce.marketingcloud.InitializationStatus;
import com.salesforce.marketingcloud.InterfaceC20120e;
import com.salesforce.marketingcloud.analytics.InterfaceC20087j;
import com.salesforce.marketingcloud.behaviors.C20112c;
import com.salesforce.marketingcloud.behaviors.EnumC20110a;
import com.salesforce.marketingcloud.notifications.NotificationManager;
import com.salesforce.marketingcloud.storage.C20335h;
import com.salesforce.marketingcloud.util.C20351g;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;
import p005a3.C0149a;

@SuppressLint({"UnknownNullness"})
/* renamed from: com.salesforce.marketingcloud.notifications.a */
/* loaded from: classes11.dex */
public class C20250a extends NotificationManager implements InterfaceC20120e {

    /* renamed from: n */
    public static final String f69274n = "com.salesforce.marketingcloud.notifications.OPENED";

    /* renamed from: o */
    public static final String f69275o = "com.salesforce.marketingcloud.notifications.open.RECEIVED";

    /* renamed from: p */
    public static final String f69276p = "com.salesforce.marketingcloud.notifications.MESSAGE";

    /* renamed from: q */
    static final String f69277q = "com.salesforce.marketingcloud.notifications.EXTRA_OPEN_INTENT";

    /* renamed from: r */
    static final String f69278r = "com.salesforce.marketingcloud.notifications.EXTRA_AUTO_CANCEL";

    /* renamed from: s */
    public static final int f69279s = -1;

    /* renamed from: t */
    static final String f69280t = "com.marketingcloud.salesforce.notifications.TAG";

    /* renamed from: u */
    static final String f69281u = "com.marketingcloud.salesforce.notifications.ENABLED";

    /* renamed from: v */
    static final String f69282v = "notification_id_key";

    /* renamed from: f */
    final C20251b f69283f;

    /* renamed from: g */
    final Context f69284g;

    /* renamed from: h */
    private final C20335h f69285h;

    /* renamed from: j */
    private final InterfaceC20087j f69287j;

    /* renamed from: k */
    private NotificationManager.ShouldShowNotificationListener f69288k;

    /* renamed from: l */
    private BroadcastReceiver f69289l;

    /* renamed from: m */
    private boolean f69290m = true;

    /* renamed from: i */
    private final Set<NotificationManager.NotificationMessageDisplayedListener> f69286i = new C1740b();

    /* renamed from: com.salesforce.marketingcloud.notifications.a$a */
    public class a extends Thread {

        /* renamed from: a */
        final /* synthetic */ NotificationMessage f69291a;

        /* renamed from: b */
        final /* synthetic */ b f69292b;

        public a(NotificationMessage notificationMessage, b bVar) {
            this.f69291a = notificationMessage;
            this.f69292b = bVar;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        @SuppressLint({"NewApi"})
        public void run() {
            int iNotificationId;
            android.app.NotificationManager notificationManager;
            C20250a c20250a = C20250a.this;
            C3743m.e eVar = c20250a.f69283f.setupNotificationBuilder(c20250a.f69284g, this.f69291a);
            try {
                notificationManager = (android.app.NotificationManager) C20250a.this.f69284g.getSystemService("notification");
            } catch (Exception e14) {
                C20144g.m57928b(NotificationManager.f69268d, e14, "Unable to show notification due to an exception thrown by Android.", new Object[0]);
            }
            if (notificationManager != null) {
                notificationManager.notify(C20250a.f69280t, this.f69291a.notificationId(), eVar.m16316b());
                C20250a.this.m58584a(this.f69291a);
                iNotificationId = this.f69291a.notificationId();
            } else {
                iNotificationId = -1;
            }
            b bVar = this.f69292b;
            if (bVar != null) {
                bVar.mo58400a(iNotificationId);
            }
        }
    }

    /* renamed from: com.salesforce.marketingcloud.notifications.a$b */
    public interface b {
        /* renamed from: a */
        void mo58400a(int i14);
    }

    /* renamed from: com.salesforce.marketingcloud.notifications.a$c */
    public class c extends BroadcastReceiver {
        public c() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) throws PendingIntent.CanceledException {
            if (intent == null) {
                C20144g.m57923a(NotificationManager.f69268d, "Received null intent", new Object[0]);
                return;
            }
            context.sendBroadcast(new Intent(C20250a.f69275o).setPackage(context.getPackageName()));
            String action = intent.getAction();
            if (action == null) {
                C20144g.m57923a(NotificationManager.f69268d, "Received null action", new Object[0]);
            } else if (C20250a.f69274n.equals(action)) {
                C20250a.this.m58583a(context, NotificationManager.extractMessage(intent), (PendingIntent) intent.getParcelableExtra(C20250a.f69277q), intent.getBooleanExtra(C20250a.f69278r, true));
            } else {
                C20144g.m57923a(NotificationManager.f69268d, "Received unknown action: %s", action);
            }
        }
    }

    public C20250a(Context context, C20335h c20335h, C20251b c20251b, InterfaceC20087j interfaceC20087j) {
        this.f69284g = context;
        this.f69285h = c20335h;
        this.f69283f = c20251b;
        this.f69287j = (InterfaceC20087j) C20351g.m59061a(interfaceC20087j, "MessageAnalyticEventListener is null.");
    }

    /* renamed from: a */
    private void m58582a(@NonNull Context context) {
        if (this.f69285h == null) {
            return;
        }
        C3747q c3747qM16418c = C3747q.m16418c(context);
        int i14 = this.f69285h.mo58978e().getInt(f69282v, -1);
        for (int i15 = 0; i14 >= 0 && i15 < 100; i15++) {
            c3747qM16418c.m16422b(f69280t, i14);
            i14--;
        }
    }

    @Override // com.salesforce.marketingcloud.notifications.NotificationManager
    public final synchronized boolean areNotificationsEnabled() {
        return this.f69290m;
    }

    @Override // com.salesforce.marketingcloud.InterfaceC20119d
    @NonNull
    public final String componentName() {
        return "NotificationManager";
    }

    @Override // com.salesforce.marketingcloud.InterfaceC20119d
    public final JSONObject componentState() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("notificationsEnabled", areNotificationsEnabled());
            NotificationManager.ShouldShowNotificationListener shouldShowNotificationListener = this.f69288k;
            if (shouldShowNotificationListener == null) {
                return jSONObject;
            }
            jSONObject.put("shouldShowNotificationListener", shouldShowNotificationListener.getClass().getName());
            return jSONObject;
        } catch (JSONException e14) {
            C20144g.m57928b(NotificationManager.f69268d, e14, "Unable to create component state for %s", componentName());
            return jSONObject;
        }
    }

    @Override // com.salesforce.marketingcloud.notifications.NotificationManager
    public final synchronized void disableNotifications() {
        if (this.f69290m) {
            this.f69290m = false;
            m58581a();
        }
    }

    @Override // com.salesforce.marketingcloud.notifications.NotificationManager
    public final synchronized void enableNotifications() {
        if (this.f69290m) {
            return;
        }
        this.f69290m = true;
        m58581a();
    }

    @Override // com.salesforce.marketingcloud.InterfaceC20120e
    public final void init(@NonNull InitializationStatus.C20051a c20051a, int i14) {
        this.f69290m = this.f69285h.mo58978e().getBoolean(f69281u, true);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(f69274n);
        c cVar = new c();
        this.f69289l = cVar;
        C0149a.registerReceiver(this.f69284g, cVar, intentFilter, 4);
    }

    @Override // com.salesforce.marketingcloud.notifications.NotificationManager
    public final void registerNotificationMessageDisplayedListener(@NonNull NotificationManager.NotificationMessageDisplayedListener notificationMessageDisplayedListener) {
        if (notificationMessageDisplayedListener == null) {
            return;
        }
        synchronized (this.f69286i) {
            this.f69286i.add(notificationMessageDisplayedListener);
        }
    }

    @Override // com.salesforce.marketingcloud.notifications.NotificationManager
    public void setShouldShowNotificationListener(NotificationManager.ShouldShowNotificationListener shouldShowNotificationListener) {
        this.f69288k = shouldShowNotificationListener;
    }

    @Override // com.salesforce.marketingcloud.InterfaceC20119d
    public final void tearDown(boolean z14) {
        if (z14) {
            m58582a(this.f69284g);
        }
        Context context = this.f69284g;
        if (context != null) {
            context.unregisterReceiver(this.f69289l);
        }
    }

    @Override // com.salesforce.marketingcloud.notifications.NotificationManager
    public final void unregisterNotificationMessageDisplayedListener(@NonNull NotificationManager.NotificationMessageDisplayedListener notificationMessageDisplayedListener) {
        synchronized (this.f69286i) {
            this.f69286i.remove(notificationMessageDisplayedListener);
        }
    }

    @SuppressLint({"LambdaLast"})
    /* renamed from: a */
    public static C20250a m58580a(@NonNull Context context, @NonNull C20335h c20335h, @NonNull NotificationCustomizationOptions notificationCustomizationOptions, @NonNull InterfaceC20087j interfaceC20087j) {
        return new C20250a(context, c20335h, new C20251b(notificationCustomizationOptions.smallIconResId, notificationCustomizationOptions.launchIntentProvider, notificationCustomizationOptions.notificationBuilder, notificationCustomizationOptions.channelIdProvider), interfaceC20087j);
    }

    /* renamed from: a */
    public void m58584a(NotificationMessage notificationMessage) {
        synchronized (this.f69286i) {
            if (!this.f69286i.isEmpty()) {
                for (NotificationManager.NotificationMessageDisplayedListener notificationMessageDisplayedListener : this.f69286i) {
                    if (notificationMessageDisplayedListener != null) {
                        try {
                            notificationMessageDisplayedListener.onNotificationMessageDisplayed(notificationMessage);
                        } catch (Exception e14) {
                            C20144g.m57928b(NotificationManager.f69268d, e14, "%s threw an exception while processing notification message (%s)", notificationMessageDisplayedListener.getClass().getName(), notificationMessage.m58570id());
                        }
                    }
                }
            }
        }
        try {
            this.f69287j.mo57639b(notificationMessage);
        } catch (Exception e15) {
            C20144g.m57928b(NotificationManager.f69268d, e15, "Failed to log analytics for message displayed.", new Object[0]);
        }
    }

    /* renamed from: a */
    public void m58583a(Context context, NotificationMessage notificationMessage, PendingIntent pendingIntent, boolean z14) throws PendingIntent.CanceledException {
        C20144g.m57923a(NotificationManager.f69268d, "Notification open Event Logged for id : (%s)", notificationMessage.m58570id());
        this.f69287j.mo57646a(notificationMessage);
        if (pendingIntent != null) {
            try {
                pendingIntent.send();
            } catch (PendingIntent.CanceledException e14) {
                C20144g.m57928b(NotificationManager.f69268d, e14, "Failed to send notification's open action PendingIntent.", new Object[0]);
            }
        }
        if (z14) {
            NotificationManager.cancelNotificationMessage(context, notificationMessage);
        }
        if (Build.VERSION.SDK_INT <= 30) {
            context.sendBroadcast(new Intent("android.intent.action.CLOSE_SYSTEM_DIALOGS"));
        }
        Bundle bundle = new Bundle();
        bundle.putParcelable(f69276p, notificationMessage);
        C20112c.m57754a(context, EnumC20110a.BEHAVIOR_SDK_NOTIFICATION_OPENED, bundle);
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00c5 A[Catch: all -> 0x001d, TryCatch #2 {, blocks: (B:3:0x0001, B:5:0x0008, B:7:0x0019, B:13:0x0022, B:15:0x002d, B:17:0x0038, B:20:0x003d, B:23:0x0045, B:26:0x004a, B:29:0x004f, B:34:0x006f, B:40:0x0088, B:42:0x00a3, B:37:0x0076, B:43:0x00a7, B:45:0x00c5, B:46:0x00ca, B:32:0x0055), top: B:55:0x0001, inners: #0, #1 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized void m58585a(@androidx.annotation.NonNull com.salesforce.marketingcloud.notifications.NotificationMessage r9, com.salesforce.marketingcloud.notifications.C20250a.b r10) {
        /*
            r8 = this;
            monitor-enter(r8)
            boolean r0 = r8.areNotificationsEnabled()     // Catch: java.lang.Throwable -> L1d
            r1 = -1
            if (r0 != 0) goto L22
            java.lang.String r0 = com.salesforce.marketingcloud.notifications.NotificationManager.f69268d     // Catch: java.lang.Throwable -> L1d
            java.lang.String r9 = r9.m58570id()     // Catch: java.lang.Throwable -> L1d
            java.lang.Object[] r9 = new java.lang.Object[]{r9}     // Catch: java.lang.Throwable -> L1d
            java.lang.String r2 = "Notifications are not enabled.  Message %s will not be displayed"
            com.salesforce.marketingcloud.C20144g.m57923a(r0, r2, r9)     // Catch: java.lang.Throwable -> L1d
            if (r10 == 0) goto L20
            r10.mo58400a(r1)     // Catch: java.lang.Throwable -> L1d
            goto L20
        L1d:
            r9 = move-exception
            goto Ldb
        L20:
            monitor-exit(r8)
            return
        L22:
            java.lang.String r0 = r9.alert()     // Catch: java.lang.Throwable -> L1d
            int r0 = android.text.TextUtils.getTrimmedLength(r0)     // Catch: java.lang.Throwable -> L1d
            r2 = 0
            if (r0 != 0) goto L3d
            java.lang.String r9 = com.salesforce.marketingcloud.notifications.NotificationManager.f69268d     // Catch: java.lang.Throwable -> L1d
            java.lang.Object[] r0 = new java.lang.Object[r2]     // Catch: java.lang.Throwable -> L1d
            java.lang.String r2 = "Notifications with no alert message are not shown."
            com.salesforce.marketingcloud.C20144g.m57923a(r9, r2, r0)     // Catch: java.lang.Throwable -> L1d
            if (r10 == 0) goto L3b
            r10.mo58400a(r1)     // Catch: java.lang.Throwable -> L1d
        L3b:
            monitor-exit(r8)
            return
        L3d:
            int r0 = r9.notificationId()     // Catch: java.lang.Throwable -> L1d
            if (r0 < 0) goto L4a
            if (r10 == 0) goto L48
            r10.mo58400a(r1)     // Catch: java.lang.Throwable -> L1d
        L48:
            monitor-exit(r8)
            return
        L4a:
            com.salesforce.marketingcloud.notifications.NotificationManager$ShouldShowNotificationListener r0 = r8.f69288k     // Catch: java.lang.Throwable -> L1d
            r3 = 1
            if (r0 == 0) goto La7
            boolean r0 = r0.shouldShowNotification(r9)     // Catch: java.lang.Throwable -> L1d java.lang.Exception -> L54
            goto L6f
        L54:
            r0 = move-exception
            java.lang.String r4 = com.salesforce.marketingcloud.notifications.NotificationManager.f69268d     // Catch: java.lang.Throwable -> L1d
            com.salesforce.marketingcloud.notifications.NotificationManager$ShouldShowNotificationListener r5 = r8.f69288k     // Catch: java.lang.Throwable -> L1d
            java.lang.Class r5 = r5.getClass()     // Catch: java.lang.Throwable -> L1d
            java.lang.String r5 = r5.getName()     // Catch: java.lang.Throwable -> L1d
            java.lang.String r6 = r9.m58570id()     // Catch: java.lang.Throwable -> L1d
            java.lang.Object[] r5 = new java.lang.Object[]{r5, r6}     // Catch: java.lang.Throwable -> L1d
            java.lang.String r6 = "%s threw an exception while processing shouldShowNotification() for messageId: %s"
            com.salesforce.marketingcloud.C20144g.m57928b(r4, r0, r6, r5)     // Catch: java.lang.Throwable -> L1d
            r0 = r3
        L6f:
            com.salesforce.marketingcloud.analytics.j r4 = r8.f69287j     // Catch: java.lang.Throwable -> L1d java.lang.Exception -> L75
            r4.mo57637a(r9, r0)     // Catch: java.lang.Throwable -> L1d java.lang.Exception -> L75
            goto L85
        L75:
            r4 = move-exception
            java.lang.String r5 = com.salesforce.marketingcloud.notifications.NotificationManager.f69268d     // Catch: java.lang.Throwable -> L1d
            java.lang.String r6 = r9.m58570id()     // Catch: java.lang.Throwable -> L1d
            java.lang.Object[] r6 = new java.lang.Object[]{r6}     // Catch: java.lang.Throwable -> L1d
            java.lang.String r7 = "Failed to log Should Show Notification analytic for messageId: %s"
            com.salesforce.marketingcloud.C20144g.m57928b(r5, r4, r7, r6)     // Catch: java.lang.Throwable -> L1d
        L85:
            if (r0 == 0) goto L88
            goto La7
        L88:
            java.lang.String r0 = com.salesforce.marketingcloud.notifications.NotificationManager.f69268d     // Catch: java.lang.Throwable -> L1d
            com.salesforce.marketingcloud.notifications.NotificationManager$ShouldShowNotificationListener r2 = r8.f69288k     // Catch: java.lang.Throwable -> L1d
            java.lang.Class r2 = r2.getClass()     // Catch: java.lang.Throwable -> L1d
            java.lang.String r2 = r2.getName()     // Catch: java.lang.Throwable -> L1d
            java.lang.String r9 = r9.m58570id()     // Catch: java.lang.Throwable -> L1d
            java.lang.Object[] r9 = new java.lang.Object[]{r2, r9}     // Catch: java.lang.Throwable -> L1d
            java.lang.String r2 = "%s responded false to shouldShowNotification() for messageId: %s"
            com.salesforce.marketingcloud.C20144g.m57923a(r0, r2, r9)     // Catch: java.lang.Throwable -> L1d
            if (r10 == 0) goto Ld9
            r10.mo58400a(r1)     // Catch: java.lang.Throwable -> L1d
            goto Ld9
        La7:
            com.salesforce.marketingcloud.storage.h r0 = r8.f69285h     // Catch: java.lang.Throwable -> L1d
            android.content.SharedPreferences r0 = r0.mo58978e()     // Catch: java.lang.Throwable -> L1d
            java.lang.String r1 = "notification_id_key"
            int r1 = r0.getInt(r1, r2)     // Catch: java.lang.Throwable -> L1d
            com.salesforce.marketingcloud.internal.C20159h.m58101a(r9, r1)     // Catch: java.lang.Throwable -> L1d
            android.content.SharedPreferences$Editor r0 = r0.edit()     // Catch: java.lang.Throwable -> L1d
            java.lang.String r1 = "notification_id_key"
            int r4 = r9.notificationId()     // Catch: java.lang.Throwable -> L1d
            r5 = 2147483647(0x7fffffff, float:NaN)
            if (r4 >= r5) goto Lca
            int r2 = r9.notificationId()     // Catch: java.lang.Throwable -> L1d
            int r2 = r2 + r3
        Lca:
            android.content.SharedPreferences$Editor r0 = r0.putInt(r1, r2)     // Catch: java.lang.Throwable -> L1d
            r0.apply()     // Catch: java.lang.Throwable -> L1d
            com.salesforce.marketingcloud.notifications.a$a r0 = new com.salesforce.marketingcloud.notifications.a$a     // Catch: java.lang.Throwable -> L1d
            r0.<init>(r9, r10)     // Catch: java.lang.Throwable -> L1d
            r0.start()     // Catch: java.lang.Throwable -> L1d
        Ld9:
            monitor-exit(r8)
            return
        Ldb:
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L1d
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.salesforce.marketingcloud.notifications.C20250a.m58585a(com.salesforce.marketingcloud.notifications.NotificationMessage, com.salesforce.marketingcloud.notifications.a$b):void");
    }

    /* renamed from: a */
    private void m58581a() {
        C20335h c20335h = this.f69285h;
        if (c20335h != null) {
            c20335h.mo58978e().edit().putBoolean(f69281u, this.f69290m).apply();
        }
    }

    @Override // com.salesforce.marketingcloud.InterfaceC20120e
    public void controlChannelInit(int i14) {
    }
}
