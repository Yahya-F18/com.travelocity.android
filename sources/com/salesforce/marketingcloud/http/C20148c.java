package com.salesforce.marketingcloud.http;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import androidx.collection.C1737a;
import com.google.android.gms.security.ProviderInstaller;
import com.salesforce.marketingcloud.AbstractC20143f;
import com.salesforce.marketingcloud.C20144g;
import com.salesforce.marketingcloud.InitializationStatus;
import com.salesforce.marketingcloud.MCService;
import com.salesforce.marketingcloud.internal.AbstractRunnableC20158g;
import com.salesforce.marketingcloud.internal.C20163l;
import com.salesforce.marketingcloud.util.C20351g;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import org.json.JSONObject;
import p005a3.C0149a;

@SuppressLint({"UnknownNullness"})
/* renamed from: com.salesforce.marketingcloud.http.c */
/* loaded from: classes11.dex */
public class C20148c extends AbstractC20143f {

    /* renamed from: j */
    public static final String f68743j = "com.salesforce.marketingcloud.http.RESPONSE";

    /* renamed from: k */
    public static final String f68744k = "http_response";

    /* renamed from: l */
    public static final String f68745l = "http_request";

    /* renamed from: m */
    private static final int f68746m = 10;

    /* renamed from: n */
    static final String f68747n = C20144g.m57918a("RequestManager");

    /* renamed from: f */
    private final Context f68750f;

    /* renamed from: g */
    private final SharedPreferences f68751g;

    /* renamed from: h */
    private C20163l f68752h;

    /* renamed from: i */
    private BroadcastReceiver f68753i;

    /* renamed from: e */
    private final Map<String, String> f68749e = new a();

    /* renamed from: d */
    final Map<EnumC20146a, c> f68748d = new C1737a();

    /* renamed from: com.salesforce.marketingcloud.http.c$a */
    public class a extends LinkedHashMap<String, String> {
        public a() {
        }

        @Override // java.util.LinkedHashMap
        public boolean removeEldestEntry(Map.Entry<String, String> entry) {
            return size() > 10;
        }
    }

    /* renamed from: com.salesforce.marketingcloud.http.c$b */
    public class b extends AbstractRunnableC20158g {

        /* renamed from: b */
        final /* synthetic */ c f68755b;

        /* renamed from: c */
        final /* synthetic */ C20147b f68756c;

        /* renamed from: d */
        final /* synthetic */ C20149d f68757d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, Object[] objArr, c cVar, C20147b c20147b, C20149d c20149d) {
            super(str, objArr);
            this.f68755b = cVar;
            this.f68756c = c20147b;
            this.f68757d = c20149d;
        }

        @Override // com.salesforce.marketingcloud.internal.AbstractRunnableC20158g
        /* renamed from: a */
        public void mo57602a() {
            this.f68755b.mo57652a(this.f68756c, this.f68757d);
        }
    }

    /* renamed from: com.salesforce.marketingcloud.http.c$c */
    public interface c {
        /* renamed from: a */
        void mo57652a(C20147b c20147b, C20149d c20149d);
    }

    /* renamed from: com.salesforce.marketingcloud.http.c$d */
    public class d extends BroadcastReceiver {
        public d() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent == null) {
                C20144g.m57934d(C20148c.f68747n, "Received null intent", new Object[0]);
                return;
            }
            String action = intent.getAction();
            if (action == null) {
                C20144g.m57934d(C20148c.f68747n, "Received null action", new Object[0]);
                return;
            }
            if (!action.equals(C20148c.f68743j)) {
                C20144g.m57923a(C20148c.f68747n, "Received unknown action: %s", action);
                return;
            }
            C20147b c20147bM57979a = C20147b.m57979a(intent.getBundleExtra(C20148c.f68745l));
            C20149d c20149d = (C20149d) intent.getParcelableExtra(C20148c.f68744k);
            if (c20147bM57979a == null || c20149d == null) {
                C20144g.m57934d(C20148c.f68747n, "Received null request/response", new Object[0]);
            } else {
                C20148c.this.m58020a(c20147bM57979a, c20149d);
            }
        }
    }

    public C20148c(Context context, SharedPreferences sharedPreferences, C20163l c20163l) {
        this.f68750f = (Context) C20351g.m59061a(context, "Context is null");
        this.f68751g = (SharedPreferences) C20351g.m59061a(sharedPreferences, "SharedPreferences is null");
        this.f68752h = c20163l;
    }

    /* renamed from: a */
    public void m58017a(@NonNull EnumC20146a enumC20146a) {
        synchronized (this.f68748d) {
            this.f68748d.remove(enumC20146a);
        }
    }

    @Override // com.salesforce.marketingcloud.InterfaceC20119d
    @NonNull
    public final String componentName() {
        return "RequestManager";
    }

    @Override // com.salesforce.marketingcloud.InterfaceC20119d
    public final JSONObject componentState() {
        return new JSONObject(this.f68749e);
    }

    @Override // com.salesforce.marketingcloud.AbstractC20143f, com.salesforce.marketingcloud.InterfaceC20119d
    public final void tearDown(boolean z14) {
        BroadcastReceiver broadcastReceiver;
        synchronized (this.f68748d) {
            this.f68748d.clear();
        }
        Context context = this.f68750f;
        if (context == null || (broadcastReceiver = this.f68753i) == null) {
            return;
        }
        context.unregisterReceiver(broadcastReceiver);
    }

    @Override // com.salesforce.marketingcloud.AbstractC20143f
    /* renamed from: a */
    public final void mo57578a(@NonNull InitializationStatus.C20051a c20051a) {
        try {
            m58016a();
        } catch (Exception e14) {
            c20051a.m57524e(true);
            c20051a.m57517a("Failed to install providers: " + e14.getMessage());
        }
        this.f68753i = new d();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(f68743j);
        C0149a.registerReceiver(this.f68750f, this.f68753i, intentFilter, 4);
    }

    /* renamed from: a */
    private void m58016a() throws Exception {
        ProviderInstaller.installIfNeeded(this.f68750f);
    }

    /* renamed from: a */
    public void m58020a(@NonNull C20147b c20147b, @NonNull C20149d c20149d) {
        EnumC20146a enumC20146aM57999p = c20147b.m57999p();
        C20144g.m57934d(f68747n, "%s request took %dms with code: %d", enumC20146aM57999p.name(), Long.valueOf(c20149d.m58029h()), Integer.valueOf(c20149d.m58023b()));
        enumC20146aM57999p.m57976a(this.f68751g, c20149d);
        try {
            this.f68749e.put(c20147b.m58001r(), String.format(Locale.ENGLISH, "%s - %d", c20149d.m58026e(), Integer.valueOf(c20149d.m58023b())));
        } catch (Exception e14) {
            C20144g.m57928b(f68747n, e14, "Failed to record response.", new Object[0]);
        }
        synchronized (this.f68748d) {
            c cVar = this.f68748d.get(enumC20146aM57999p);
            if (cVar != null) {
                try {
                    this.f68752h.m58121a().execute(new b("onResponse", new Object[0], cVar, c20147b, c20149d));
                } catch (Exception e15) {
                    C20144g.m57928b(f68747n, e15, "Failed to deliver response.", new Object[0]);
                }
            } else {
                C20144g.m57937e(f68747n, "Request %s complete, but no listener was present to handle response %d.", c20147b.m58001r(), Integer.valueOf(c20149d.m58023b()));
            }
        }
    }

    /* renamed from: a */
    public void m58018a(@NonNull EnumC20146a enumC20146a, @NonNull c cVar) {
        synchronized (this.f68748d) {
            try {
                if (this.f68748d.put(enumC20146a, cVar) != null) {
                    C20144g.m57923a(f68747n, "%s replaces previous listener for $s requests", cVar.getClass().getName(), enumC20146a.name());
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* renamed from: a */
    public synchronized void m58019a(@NonNull C20147b c20147b) {
        C20351g.m59061a(c20147b, "request is null");
        try {
            m58016a();
        } catch (Exception unused) {
            C20144g.m57937e(f68747n, "Failed to verify SSL providers via Google Play Services.", new Object[0]);
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jM57978c = c20147b.m57999p().m57978c(this.f68751g);
        long jM57970a = c20147b.m57999p().m57970a(this.f68751g);
        if (jCurrentTimeMillis <= jM57978c || jCurrentTimeMillis <= jM57970a) {
            m58020a(c20147b, C20149d.m58021a("Too Many Requests", 429));
        } else {
            c20147b.m57999p().m57977b(this.f68751g);
            MCService.m57531a(this.f68750f, c20147b);
        }
    }
}
