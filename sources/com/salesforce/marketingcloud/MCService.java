package com.salesforce.marketingcloud;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Bundle;
import android.os.IBinder;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.messaging.FirebaseMessaging;
import com.salesforce.marketingcloud.alarms.C20063b;
import com.salesforce.marketingcloud.behaviors.C20112c;
import com.salesforce.marketingcloud.behaviors.EnumC20110a;
import com.salesforce.marketingcloud.http.C20147b;
import com.salesforce.marketingcloud.http.C20148c;
import com.salesforce.marketingcloud.http.C20149d;
import com.salesforce.marketingcloud.messages.push.C20245a;

@SuppressLint({"UnknownNullness"})
/* loaded from: classes11.dex */
public class MCService extends AbstractServiceC20115c {

    /* renamed from: k */
    static final String f68126k = "com.salesforce.marketingcloud.HTTP_REQUEST";

    /* renamed from: l */
    static final String f68127l = "com.salesforce.marketingcloud.ALARM_WAKE";

    /* renamed from: m */
    static final String f68128m = "com.salesforce.marketingcloud.SYSTEM_BEHAVIOR";

    /* renamed from: n */
    static final String f68129n = "com.salesforce.marketingcloud.TOKEN_REQUEST";

    /* renamed from: o */
    private static final String f68130o = "behavior";

    /* renamed from: p */
    private static final String f68131p = "data";

    /* renamed from: q */
    private static final String f68132q = "alarmName";

    /* renamed from: r */
    private static final String f68133r = "senderId";

    /* renamed from: s */
    private static final int f68134s = 3000;

    /* renamed from: com.salesforce.marketingcloud.MCService$a */
    public class C20053a implements OnCompleteListener<String> {

        /* renamed from: a */
        final /* synthetic */ String[] f68135a;

        /* renamed from: b */
        final /* synthetic */ Context f68136b;

        /* renamed from: c */
        final /* synthetic */ String f68137c;

        public C20053a(String[] strArr, Context context, String str) {
            this.f68135a = strArr;
            this.f68136b = context;
            this.f68137c = str;
        }

        @Override // com.google.android.gms.tasks.OnCompleteListener
        public void onComplete(@NonNull Task<String> task) {
            if (task.isSuccessful()) {
                this.f68135a[0] = task.getResult();
            }
            C20245a.m58553a(this.f68136b, !TextUtils.isEmpty(this.f68135a[0]), this.f68137c, this.f68135a[0]);
        }
    }

    /* renamed from: a */
    public static void m57532a(@NonNull Context context, String str) {
        C20144g.m57934d(AbstractServiceC20115c.f68482h, "enqueueAlarmWake - %s", str);
        Bundle bundle = new Bundle();
        bundle.putString(f68132q, str);
        m57533a(context, f68127l, bundle);
    }

    /* renamed from: b */
    public static void m57537b(@NonNull Context context, @NonNull String str) {
        C20144g.m57934d(AbstractServiceC20115c.f68482h, "enqueueTokenRequest", new Object[0]);
        Bundle bundle = new Bundle();
        bundle.putString(f68133r, str);
        m57533a(context, f68129n, bundle);
    }

    /* renamed from: c */
    private static void m57538c(Context context, String str) {
        if (str == null) {
            C20144g.m57934d(AbstractServiceC20115c.f68482h, "alarm name not provided", new Object[0]);
        } else {
            C20144g.m57934d(AbstractServiceC20115c.f68482h, "handleAlarmWakeup - %s", str);
            context.sendBroadcast(new Intent(C20063b.f68216j).putExtra("com.salesforce.marketingcloud.WAKE_FOR_ALARM", str).setPackage(context.getPackageName()));
        }
    }

    /* renamed from: d */
    public static void m57539d(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            C20144g.m57923a(AbstractServiceC20115c.f68482h, "Unable to refresh system token.  SenderId was invalid", new Object[0]);
            return;
        }
        C20144g.m57934d(AbstractServiceC20115c.f68482h, "handleTokenRequest", new Object[0]);
        try {
            FirebaseMessaging.m53368q().m53383t().addOnCompleteListener(new C20053a(new String[]{null}, context, str));
        } catch (Exception e14) {
            C20144g.m57928b(AbstractServiceC20115c.f68482h, e14, "Failed to retrieve InstanceId from Firebase.", new Object[0]);
        }
    }

    @Override // com.salesforce.marketingcloud.AbstractServiceC20115c, android.app.Service
    public /* bridge */ /* synthetic */ IBinder onBind(@NonNull Intent intent) {
        return super.onBind(intent);
    }

    @Override // com.salesforce.marketingcloud.AbstractServiceC20115c, android.app.Service
    public /* bridge */ /* synthetic */ void onCreate() {
        super.onCreate();
    }

    @Override // com.salesforce.marketingcloud.AbstractServiceC20115c, android.app.Service
    public /* bridge */ /* synthetic */ void onDestroy() {
        super.onDestroy();
    }

    @Override // com.salesforce.marketingcloud.AbstractServiceC20115c, android.app.Service
    public /* bridge */ /* synthetic */ int onStartCommand(Intent intent, int i14, int i15) {
        return super.onStartCommand(intent, i14, i15);
    }

    /* renamed from: a */
    public static void m57531a(@NonNull Context context, @NonNull C20147b c20147b) {
        C20144g.m57934d(AbstractServiceC20115c.f68482h, "handleHttpRequest - %s", c20147b.m58001r());
        m57533a(context, f68126k, c20147b.m58002s());
    }

    /* renamed from: b */
    public static void m57536b(Context context, C20147b c20147b) {
        if (c20147b == null) {
            C20144g.m57934d(AbstractServiceC20115c.f68482h, "request was null", new Object[0]);
        } else {
            C20144g.m57934d(AbstractServiceC20115c.f68482h, "handleHttpRequest - %s", c20147b.m58001r());
            context.sendBroadcast(new Intent(C20148c.f68743j).putExtra(C20148c.f68745l, c20147b.m58002s()).putExtra(C20148c.f68744k, m57534a(context) ? c20147b.m57993j() : C20149d.m58021a("No connectivity", -1)).setPackage(context.getPackageName()));
        }
    }

    @Override // com.salesforce.marketingcloud.AbstractServiceC20115c
    /* renamed from: c */
    public /* bridge */ /* synthetic */ boolean mo57542c() {
        return super.mo57542c();
    }

    @Override // com.salesforce.marketingcloud.AbstractServiceC20115c
    /* renamed from: d */
    public /* bridge */ /* synthetic */ boolean mo57543d() {
        return super.mo57543d();
    }

    /* renamed from: a */
    public static void m57530a(@NonNull Context context, @NonNull EnumC20110a enumC20110a, Bundle bundle) {
        C20144g.m57934d(AbstractServiceC20115c.f68482h, "enqueueSystemBehavior - %s", enumC20110a);
        Bundle bundle2 = new Bundle();
        bundle2.putString(f68130o, enumC20110a.f68463a);
        bundle2.putBundle("data", bundle);
        m57533a(context, f68128m, bundle2);
    }

    /* renamed from: b */
    private static void m57535b(Context context, EnumC20110a enumC20110a, Bundle bundle) {
        if (enumC20110a == null) {
            C20144g.m57934d(AbstractServiceC20115c.f68482h, "Behavior was null", new Object[0]);
        } else {
            C20144g.m57934d(AbstractServiceC20115c.f68482h, "handleSystemBehavior - %s", enumC20110a);
            C20112c.m57754a(context, enumC20110a, bundle);
        }
    }

    /* renamed from: a */
    private static void m57533a(Context context, String str, Bundle bundle) {
        AbstractServiceC20115c.m57760a(context, MCService.class, 3000, new Intent(str).putExtras(bundle));
    }

    @Override // com.salesforce.marketingcloud.AbstractServiceC20115c
    /* renamed from: b */
    public /* bridge */ /* synthetic */ void mo57541b(boolean z14) {
        super.mo57541b(z14);
    }

    /* renamed from: a */
    private static boolean m57534a(Context context) {
        NetworkInfo activeNetworkInfo;
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        return (connectivityManager == null || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null || !activeNetworkInfo.isConnectedOrConnecting()) ? false : true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0025  */
    @Override // com.salesforce.marketingcloud.AbstractServiceC20115c
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void mo57540a(@androidx.annotation.NonNull android.content.Intent r6) {
        /*
            r5 = this;
            java.lang.String r0 = r6.getAction()
            if (r0 != 0) goto L8
            goto L76
        L8:
            android.content.Context r5 = r5.getApplicationContext()
            r1 = 3000(0xbb8, double:1.482E-320)
            r3 = 50
            boolean r1 = com.salesforce.marketingcloud.util.C20354j.m59077a(r1, r3)
            r2 = 0
            if (r1 == 0) goto L8b
            com.salesforce.marketingcloud.MarketingCloudSdk r1 = com.salesforce.marketingcloud.MarketingCloudSdk.getInstance()
            if (r1 == 0) goto L8b
            int r1 = r0.hashCode()
            r3 = -1
            switch(r1) {
                case -1341919505: goto L48;
                case -525195028: goto L3d;
                case 352488053: goto L32;
                case 848031877: goto L27;
                default: goto L25;
            }
        L25:
            r2 = r3
            goto L51
        L27:
            java.lang.String r1 = "com.salesforce.marketingcloud.SYSTEM_BEHAVIOR"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L30
            goto L25
        L30:
            r2 = 3
            goto L51
        L32:
            java.lang.String r1 = "com.salesforce.marketingcloud.HTTP_REQUEST"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L3b
            goto L25
        L3b:
            r2 = 2
            goto L51
        L3d:
            java.lang.String r1 = "com.salesforce.marketingcloud.TOKEN_REQUEST"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L46
            goto L25
        L46:
            r2 = 1
            goto L51
        L48:
            java.lang.String r1 = "com.salesforce.marketingcloud.ALARM_WAKE"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L51
            goto L25
        L51:
            switch(r2) {
                case 0: goto L81;
                case 1: goto L77;
                case 2: goto L69;
                case 3: goto L55;
                default: goto L54;
            }
        L54:
            goto L76
        L55:
            java.lang.String r0 = "behavior"
            java.lang.String r0 = r6.getStringExtra(r0)
            com.salesforce.marketingcloud.behaviors.a r0 = com.salesforce.marketingcloud.behaviors.EnumC20110a.m57752a(r0)
            java.lang.String r1 = "data"
            android.os.Bundle r6 = r6.getBundleExtra(r1)
            m57535b(r5, r0, r6)
            return
        L69:
            android.os.Bundle r6 = r6.getExtras()
            if (r6 == 0) goto L76
            com.salesforce.marketingcloud.http.b r6 = com.salesforce.marketingcloud.http.C20147b.m57979a(r6)
            m57536b(r5, r6)
        L76:
            return
        L77:
            java.lang.String r0 = "senderId"
            java.lang.String r6 = r6.getStringExtra(r0)
            m57539d(r5, r6)
            return
        L81:
            java.lang.String r0 = "alarmName"
            java.lang.String r6 = r6.getStringExtra(r0)
            m57538c(r5, r6)
            return
        L8b:
            java.lang.String r5 = com.salesforce.marketingcloud.AbstractServiceC20115c.f68482h
            java.lang.Object[] r6 = new java.lang.Object[r2]
            java.lang.String r0 = "MarketingCloudSdk#init must be called in your application's onCreate"
            com.salesforce.marketingcloud.C20144g.m57937e(r5, r0, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.salesforce.marketingcloud.MCService.mo57540a(android.content.Intent):void");
    }
}
