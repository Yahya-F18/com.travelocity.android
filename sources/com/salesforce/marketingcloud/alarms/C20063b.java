package com.salesforce.marketingcloud.alarms;

import android.annotation.SuppressLint;
import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import androidx.annotation.NonNull;
import com.salesforce.marketingcloud.AbstractC20143f;
import com.salesforce.marketingcloud.C20144g;
import com.salesforce.marketingcloud.InitializationStatus;
import com.salesforce.marketingcloud.MCReceiver;
import com.salesforce.marketingcloud.alarms.AbstractC20062a;
import com.salesforce.marketingcloud.behaviors.C20112c;
import com.salesforce.marketingcloud.behaviors.EnumC20110a;
import com.salesforce.marketingcloud.behaviors.InterfaceC20111b;
import com.salesforce.marketingcloud.storage.C20335h;
import com.salesforce.marketingcloud.util.C20351g;
import com.salesforce.marketingcloud.util.C20354j;
import java.util.Date;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import p005a3.C0149a;

@SuppressLint({"UnknownNullness"})
/* renamed from: com.salesforce.marketingcloud.alarms.b */
/* loaded from: classes11.dex */
public class C20063b extends AbstractC20143f implements InterfaceC20111b {

    /* renamed from: j */
    public static final String f68216j = "com.salesforce.marketingcloud.ACTION_ALARM_WAKE_EVENT";

    /* renamed from: k */
    public static final String f68217k = "com.salesforce.marketingcloud.WAKE_FOR_ALARM";

    /* renamed from: l */
    static final String f68218l = "pending_alarms";

    /* renamed from: m */
    static final String f68219m = C20144g.m57918a("AlarmScheduler");

    /* renamed from: n */
    private static final long f68220n = 0;

    /* renamed from: d */
    private final Map<AbstractC20062a.a, b> f68221d = new HashMap();

    /* renamed from: e */
    private final C20112c f68222e;

    /* renamed from: f */
    BroadcastReceiver f68223f;

    /* renamed from: g */
    private Context f68224g;

    /* renamed from: h */
    private C20335h f68225h;

    /* renamed from: i */
    private SharedPreferences f68226i;

    /* renamed from: com.salesforce.marketingcloud.alarms.b$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        static final /* synthetic */ int[] f68227a;

        static {
            int[] iArr = new int[EnumC20110a.values().length];
            f68227a = iArr;
            try {
                iArr[EnumC20110a.BEHAVIOR_APP_PACKAGE_REPLACED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f68227a[EnumC20110a.BEHAVIOR_DEVICE_BOOT_COMPLETE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* renamed from: com.salesforce.marketingcloud.alarms.b$b */
    public interface b {
        /* renamed from: a */
        void mo57589a(@NonNull AbstractC20062a.a aVar);
    }

    /* renamed from: com.salesforce.marketingcloud.alarms.b$c */
    public class c extends BroadcastReceiver {
        public c() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent == null) {
                C20144g.m57934d(C20063b.f68219m, "Received null intent", new Object[0]);
                return;
            }
            String action = intent.getAction();
            if (action == null) {
                C20144g.m57934d(C20063b.f68219m, "Received null action", new Object[0]);
                return;
            }
            Bundle extras = intent.getExtras();
            if (extras == null) {
                C20144g.m57934d(C20063b.f68219m, "Intent had no extras", new Object[0]);
                return;
            }
            if (!action.equals(C20063b.f68216j)) {
                C20144g.m57923a(C20063b.f68219m, "Received unknown action: %s", action);
                return;
            }
            String string = extras.getString("com.salesforce.marketingcloud.WAKE_FOR_ALARM", null);
            if (string != null) {
                C20144g.m57934d(C20063b.f68219m, "ACTION_ALARM_WAKE_EVENT had extra: %s", string);
                try {
                    C20063b.this.m57579a(AbstractC20062a.a.valueOf(string));
                } catch (IllegalArgumentException unused) {
                    C20144g.m57937e(C20063b.f68219m, "Woke for an unknown alarm: %s", string);
                }
            }
        }
    }

    public C20063b(@NonNull Context context, @NonNull C20335h c20335h, @NonNull C20112c c20112c) {
        this.f68224g = context;
        this.f68225h = c20335h;
        this.f68222e = (C20112c) C20351g.m59061a(c20112c, "BehaviorManager is null");
        this.f68226i = c20335h.mo58978e();
    }

    /* renamed from: a */
    public void m57579a(AbstractC20062a.a aVar) {
        m57581a(aVar);
        b bVar = this.f68221d.get(aVar);
        if (bVar != null) {
            bVar.mo57589a(aVar);
        }
    }

    /* renamed from: b */
    public void m57584b(@NonNull AbstractC20062a.a... aVarArr) {
        for (AbstractC20062a.a aVar : aVarArr) {
            m57576a(aVar, false);
        }
    }

    /* renamed from: c */
    public void m57585c(@NonNull AbstractC20062a.a... aVarArr) {
        for (AbstractC20062a.a aVar : aVarArr) {
            C20144g.m57923a(f68219m, "Resetting %s Alarm Interval.", aVar.name());
            this.f68226i.edit().putLong(aVar.mo57571b().m57564c(), 0L).apply();
        }
    }

    @Override // com.salesforce.marketingcloud.InterfaceC20119d
    @NonNull
    public final String componentName() {
        return "AlarmScheduler";
    }

    @Override // com.salesforce.marketingcloud.InterfaceC20119d
    @NonNull
    public final JSONObject componentState() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            for (AbstractC20062a.a aVar : AbstractC20062a.a.values()) {
                if (m57582a(aVar, jCurrentTimeMillis)) {
                    jSONObject2.put(aVar.name(), C20354j.m59071a(new Date(this.f68226i.getLong(aVar.mo57571b().m57562a(), 0L) + this.f68226i.getLong(aVar.mo57571b().m57564c(), 0L))));
                }
            }
            jSONObject.put(f68218l, jSONObject2);
            return jSONObject;
        } catch (JSONException e14) {
            C20144g.m57928b(f68219m, e14, "Failed to generate Component State JSONObject.", new Object[0]);
            return jSONObject;
        }
    }

    /* renamed from: d */
    public void m57587d(@NonNull AbstractC20062a.a... aVarArr) {
        for (AbstractC20062a.a aVar : aVarArr) {
            m57585c(aVar);
            m57581a(aVar);
            try {
                ((AlarmManager) this.f68224g.getSystemService("alarm")).cancel(m57573a(this.f68224g, aVar.name(), Integer.valueOf(aVar.mo57571b().m57563b())));
                C20144g.m57923a(f68219m, "Reset %s alarm.", aVar.name());
            } catch (Exception e14) {
                C20144g.m57938e(f68219m, e14, "Could not cancel %s alarm.", aVar.name());
            }
        }
    }

    /* renamed from: e */
    public void m57588e(@NonNull AbstractC20062a.a... aVarArr) {
        synchronized (this.f68221d) {
            try {
                for (AbstractC20062a.a aVar : aVarArr) {
                    this.f68221d.remove(aVar);
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    @Override // com.salesforce.marketingcloud.behaviors.InterfaceC20111b
    public final void onBehavior(@NonNull EnumC20110a enumC20110a, @NonNull Bundle bundle) {
        int i14 = a.f68227a[enumC20110a.ordinal()];
        if (i14 == 1 || i14 == 2) {
            m57574a(bundle.getLong("timestamp"));
        }
    }

    @Override // com.salesforce.marketingcloud.AbstractC20143f, com.salesforce.marketingcloud.InterfaceC20119d
    public final void tearDown(boolean z14) {
        if (z14) {
            m57587d(AbstractC20062a.a.values());
        }
        Context context = this.f68224g;
        if (context != null) {
            context.unregisterReceiver(this.f68223f);
        }
        this.f68222e.m57755a(this);
    }

    /* renamed from: a */
    public void m57581a(@NonNull AbstractC20062a.a... aVarArr) {
        for (AbstractC20062a.a aVar : aVarArr) {
            C20144g.m57923a(f68219m, "Resetting %s Alarm Active Flag to FALSE", aVar.name());
            this.f68226i.edit().putLong(aVar.mo57571b().m57562a(), 0L).apply();
        }
    }

    /* renamed from: b */
    public final long m57583b(@NonNull AbstractC20062a.a aVar) {
        long j14 = this.f68226i.getLong(aVar.mo57571b().m57564c(), 0L);
        long jM57565d = j14 == 0 ? aVar.mo57571b().m57565d() : (long) (j14 * aVar.mo57571b().m57566e());
        if (jM57565d <= aVar.mo57571b().m57567f()) {
            return jM57565d;
        }
        long jM57567f = aVar.mo57571b().m57567f();
        C20144g.m57923a(f68219m, "%s MAX INTERVAL exceeded. Setting interval to %s milliseconds.", aVar.name(), Long.valueOf(jM57567f));
        return jM57567f;
    }

    /* renamed from: c */
    public boolean m57586c(@NonNull AbstractC20062a.a aVar) {
        return aVar.mo57571b().m57568g() && m57576a(aVar, true);
    }

    /* renamed from: a */
    private boolean m57576a(@NonNull AbstractC20062a.a aVar, boolean z14) {
        if (!aVar.m57570a(this.f68225h)) {
            C20144g.m57923a(f68219m, "shouldCreateAlarm() for %s Alarm was FALSE.  Aborting alarm creation.", aVar.name());
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jM57583b = m57583b(aVar);
        if (m57582a(aVar, jCurrentTimeMillis)) {
            if (z14) {
                return false;
            }
            C20144g.m57923a(f68219m, "%s Send Pending ... will send at %s", aVar.name(), C20354j.m59071a(new Date(this.f68225h.mo58978e().getLong(aVar.mo57571b().m57562a(), 0L) + jM57583b)));
            return false;
        }
        C20144g.m57923a(f68219m, "No pending %s Alarm. Creating one ...", aVar.name());
        m57575a(aVar, jCurrentTimeMillis, jM57583b);
        Context context = this.f68224g;
        if (z14) {
            jM57583b = 1000;
        }
        m57577a(context, aVar, jM57583b, jCurrentTimeMillis);
        return true;
    }

    @NonNull
    /* renamed from: a */
    private static PendingIntent m57573a(@NonNull Context context, String str, @NonNull Integer num) {
        return PendingIntent.getBroadcast(context, num.intValue(), MCReceiver.m57529a(context, str), C20354j.m59068a(134217728));
    }

    @Override // com.salesforce.marketingcloud.AbstractC20143f
    /* renamed from: a */
    public final void mo57578a(@NonNull InitializationStatus.C20051a c20051a) {
        this.f68222e.m57756a(this, EnumSet.of(EnumC20110a.BEHAVIOR_DEVICE_BOOT_COMPLETE, EnumC20110a.BEHAVIOR_APP_PACKAGE_REPLACED));
        this.f68223f = new c();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(f68216j);
        C0149a.registerReceiver(this.f68224g, this.f68223f, intentFilter, 4);
    }

    /* renamed from: a */
    public final boolean m57582a(@NonNull AbstractC20062a.a aVar, long j14) {
        return this.f68226i.getLong(aVar.mo57571b().m57562a(), 0L) > j14 - this.f68226i.getLong(aVar.mo57571b().m57564c(), 0L);
    }

    /* renamed from: a */
    private void m57574a(long j14) {
        C20063b c20063b;
        AbstractC20062a.a[] aVarArrValues = AbstractC20062a.a.values();
        int length = aVarArrValues.length;
        int i14 = 0;
        while (i14 < length) {
            AbstractC20062a.a aVar = aVarArrValues[i14];
            AbstractC20062a abstractC20062aMo57571b = aVar.mo57571b();
            long j15 = this.f68226i.getLong(abstractC20062aMo57571b.m57562a(), 0L);
            if (j15 <= 0) {
                c20063b = this;
            } else if (this.m57582a(aVar, j14)) {
                long j16 = this.f68226i.getLong(abstractC20062aMo57571b.m57564c(), abstractC20062aMo57571b.m57565d());
                c20063b = this;
                c20063b.m57577a(this.f68224g, aVar, j16, j15);
            } else {
                c20063b = this;
                c20063b.m57579a(aVar);
            }
            i14++;
            this = c20063b;
        }
    }

    @SuppressLint({"LambdaLast"})
    /* renamed from: a */
    public void m57580a(@NonNull b bVar, @NonNull AbstractC20062a.a... aVarArr) {
        synchronized (this.f68221d) {
            try {
                for (AbstractC20062a.a aVar : aVarArr) {
                    this.f68221d.put(aVar, bVar);
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* renamed from: a */
    private void m57575a(@NonNull AbstractC20062a.a aVar, long j14, long j15) {
        C20144g.m57923a(f68219m, "Setting the %s Alarm Flag ...", aVar.name());
        this.f68226i.edit().putLong(aVar.mo57571b().m57562a(), j14).putLong(aVar.mo57571b().m57564c(), j15).apply();
    }

    @SuppressLint({"MissingPermission"})
    /* renamed from: a */
    public void m57577a(@NonNull Context context, @NonNull AbstractC20062a.a aVar, long j14, long j15) {
        PendingIntent pendingIntentM57573a = m57573a(context, aVar.name(), Integer.valueOf(aVar.mo57571b().m57563b()));
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        long j16 = j15 + j14;
        String strM59071a = C20354j.m59071a(new Date(j16));
        try {
            if (Build.VERSION.SDK_INT < 31 || alarmManager.canScheduleExactAlarms()) {
                alarmManager.setExact(0, j16, pendingIntentM57573a);
            } else {
                alarmManager.set(0, j16, pendingIntentM57573a);
            }
            C20144g.m57934d(f68219m, "%s Alarm scheduled to wake at %s.", aVar.name(), strM59071a);
        } catch (Exception e14) {
            C20144g.m57938e(f68219m, e14, "Failed to schedule alarm %s for %s", aVar.name(), strM59071a);
        }
    }
}
