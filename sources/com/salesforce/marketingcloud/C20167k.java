package com.salesforce.marketingcloud;

import android.annotation.SuppressLint;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.collection.C1737a;
import com.salesforce.marketingcloud.C20109b;
import com.salesforce.marketingcloud.InitializationStatus;
import com.salesforce.marketingcloud.MarketingCloudSdk;
import com.salesforce.marketingcloud.alarms.AbstractC20062a;
import com.salesforce.marketingcloud.alarms.C20063b;
import com.salesforce.marketingcloud.analytics.InterfaceC20089l;
import com.salesforce.marketingcloud.behaviors.C20112c;
import com.salesforce.marketingcloud.behaviors.EnumC20110a;
import com.salesforce.marketingcloud.behaviors.InterfaceC20111b;
import com.salesforce.marketingcloud.config.C20116a;
import com.salesforce.marketingcloud.http.C20147b;
import com.salesforce.marketingcloud.http.C20148c;
import com.salesforce.marketingcloud.http.C20149d;
import com.salesforce.marketingcloud.http.EnumC20146a;
import com.salesforce.marketingcloud.internal.AbstractRunnableC20158g;
import com.salesforce.marketingcloud.internal.C20163l;
import com.salesforce.marketingcloud.storage.C20335h;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@SuppressLint({"UnknownNullness"})
/* renamed from: com.salesforce.marketingcloud.k */
/* loaded from: classes11.dex */
public class C20167k implements InterfaceC20120e, InterfaceC20111b, C20148c.c, C20063b.b {

    /* renamed from: n */
    private static final String f68817n = C20144g.m57918a("SyncRouteComponent");

    /* renamed from: o */
    private static final int f68818o = 202;

    /* renamed from: d */
    protected final MarketingCloudConfig f68819d;

    /* renamed from: e */
    protected final C20148c f68820e;

    /* renamed from: f */
    protected final C20335h f68821f;

    /* renamed from: g */
    protected final String f68822g;

    /* renamed from: h */
    private final C20163l f68823h;

    /* renamed from: i */
    private final C20112c f68824i;

    /* renamed from: j */
    private final C20063b f68825j;

    /* renamed from: k */
    private final InterfaceC20089l f68826k;

    /* renamed from: l */
    protected Map<d, e> f68827l = new C1737a(d.values().length);

    /* renamed from: m */
    private boolean f68828m;

    /* renamed from: com.salesforce.marketingcloud.k$a */
    public class a implements MarketingCloudSdk.WhenReadyListener {
        public a() {
        }

        @Override // com.salesforce.marketingcloud.MarketingCloudSdk.WhenReadyListener
        public void ready(@NonNull MarketingCloudSdk marketingCloudSdk) {
            C20167k c20167k = C20167k.this;
            c20167k.f68820e.m58019a(EnumC20146a.f68702p.m57974a(c20167k.f68819d, c20167k.f68821f.mo58976c(), EnumC20146a.m57969c(C20167k.this.f68819d.applicationId(), C20167k.this.f68822g), "{}"));
        }
    }

    /* renamed from: com.salesforce.marketingcloud.k$b */
    public class b extends AbstractRunnableC20158g {

        /* renamed from: b */
        final /* synthetic */ d f68830b;

        /* renamed from: c */
        final /* synthetic */ JSONObject f68831c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, Object[] objArr, d dVar, JSONObject jSONObject) {
            super(str, objArr);
            this.f68830b = dVar;
            this.f68831c = jSONObject;
        }

        @Override // com.salesforce.marketingcloud.internal.AbstractRunnableC20158g
        /* renamed from: a */
        public void mo57602a() {
            e eVar = C20167k.this.f68827l.get(this.f68830b);
            if (eVar != null) {
                eVar.onSyncReceived(this.f68830b, this.f68831c);
            }
        }
    }

    /* renamed from: com.salesforce.marketingcloud.k$c */
    public static /* synthetic */ class c {

        /* renamed from: a */
        static final /* synthetic */ int[] f68833a;

        static {
            int[] iArr = new int[EnumC20110a.values().length];
            f68833a = iArr;
            try {
                iArr[EnumC20110a.BEHAVIOR_APP_FOREGROUNDED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f68833a[EnumC20110a.BEHAVIOR_SDK_PUSH_RECEIVED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* renamed from: com.salesforce.marketingcloud.k$d */
    public enum d {
        blocked,
        inAppMessages,
        triggers,
        pushFeaturesInUse,
        appConfig
    }

    /* renamed from: com.salesforce.marketingcloud.k$e */
    public interface e {
        void onSyncReceived(@NonNull d dVar, @NonNull JSONObject jSONObject);
    }

    public C20167k(String str, MarketingCloudConfig marketingCloudConfig, C20335h c20335h, C20148c c20148c, C20112c c20112c, C20063b c20063b, C20163l c20163l, InterfaceC20089l interfaceC20089l) {
        this.f68822g = str;
        this.f68819d = marketingCloudConfig;
        this.f68821f = c20335h;
        this.f68824i = c20112c;
        this.f68820e = c20148c;
        this.f68825j = c20063b;
        this.f68823h = c20163l;
        this.f68826k = interfaceC20089l;
    }

    /* renamed from: a */
    private void m58162a() {
        if (m58168c()) {
            MarketingCloudSdk.requestSdk(m58171b());
        }
    }

    /* renamed from: c */
    private boolean m58168c() {
        return !this.f68828m;
    }

    /* renamed from: b */
    public MarketingCloudSdk.WhenReadyListener m58171b() {
        return new a();
    }

    @Override // com.salesforce.marketingcloud.InterfaceC20119d
    @NonNull
    public String componentName() {
        return "SyncRoute";
    }

    @Override // com.salesforce.marketingcloud.InterfaceC20119d
    public JSONObject componentState() {
        return null;
    }

    @Override // com.salesforce.marketingcloud.InterfaceC20120e
    public void controlChannelInit(int i14) {
        if (C20109b.m57744a(i14, C20109b.c.RTBF.f68448a)) {
            this.f68824i.m57755a(this);
            this.f68820e.m58017a(EnumC20146a.f68702p);
            C20063b c20063b = this.f68825j;
            AbstractC20062a.a aVar = AbstractC20062a.a.f68199g;
            c20063b.m57588e(aVar);
            this.f68825j.m57587d(aVar);
            this.f68828m = true;
        }
    }

    @Override // com.salesforce.marketingcloud.InterfaceC20120e
    public void init(@NonNull InitializationStatus.C20051a c20051a, int i14) {
        if (C20109b.m57744a(i14, C20109b.c.RTBF.f68448a)) {
            this.f68828m = true;
            return;
        }
        this.f68820e.m58018a(EnumC20146a.f68702p, this);
        this.f68824i.m57756a(this, EnumSet.of(EnumC20110a.BEHAVIOR_APP_FOREGROUNDED, EnumC20110a.BEHAVIOR_SDK_PUSH_RECEIVED));
        this.f68825j.m57580a(this, AbstractC20062a.a.f68199g);
    }

    @Override // com.salesforce.marketingcloud.behaviors.InterfaceC20111b
    public void onBehavior(@NonNull EnumC20110a enumC20110a, @NonNull Bundle bundle) {
        int i14 = c.f68833a[enumC20110a.ordinal()];
        if (i14 != 1) {
            if (i14 != 2) {
                return;
            }
            if (!bundle.containsKey("_sync")) {
                if (bundle.containsKey("_nodes")) {
                    m58164a(bundle.getString("_nodes"));
                    return;
                }
                return;
            }
        }
        m58162a();
    }

    @Override // com.salesforce.marketingcloud.InterfaceC20119d
    public void tearDown(boolean z14) {
        this.f68824i.m57755a(this);
        this.f68820e.m58017a(EnumC20146a.f68702p);
        C20063b c20063b = this.f68825j;
        AbstractC20062a.a aVar = AbstractC20062a.a.f68199g;
        c20063b.m57588e(aVar);
        if (z14) {
            this.f68825j.m57587d(aVar);
        }
    }

    /* renamed from: a */
    private void m58164a(String str) {
        if (str != null) {
            try {
                m58165a(new JSONArray(str));
            } catch (Exception e14) {
                C20144g.m57928b(f68817n, e14, "Failed to parse sync push message", new Object[0]);
            }
        }
    }

    /* renamed from: a */
    private void m58165a(@NonNull JSONArray jSONArray) throws JSONException {
        m58166a(jSONArray, 202);
    }

    /* renamed from: a */
    private void m58166a(@NonNull JSONArray jSONArray, int i14) throws JSONException {
        C20167k c20167k;
        String strOptString;
        int length = jSONArray.length();
        int i15 = 0;
        while (i15 < length) {
            JSONObject jSONObject = jSONArray.getJSONObject(i15);
            try {
                strOptString = jSONObject.optString("name");
                try {
                    d dVarValueOf = d.valueOf(strOptString);
                    if (i14 != 202 || dVarValueOf == d.appConfig || dVarValueOf == d.blocked) {
                        c20167k = this;
                        try {
                            this.f68823h.m58121a().execute(c20167k.new b(strOptString + "-sync_node_process", new Object[0], dVarValueOf, jSONObject));
                        } catch (Exception unused) {
                            C20144g.m57923a(f68817n, "Failed to process node %s sync route", strOptString);
                            i15++;
                            this = c20167k;
                        }
                    } else {
                        c20167k = this;
                    }
                } catch (Exception unused2) {
                    c20167k = this;
                }
            } catch (Exception unused3) {
                c20167k = this;
                strOptString = null;
            }
            i15++;
            this = c20167k;
        }
    }

    /* renamed from: a */
    public static boolean m58167a(@NonNull Map<String, String> map) {
        return map.containsKey("_sync") || map.containsKey("_nodes");
    }

    @Override // com.salesforce.marketingcloud.alarms.C20063b.b
    /* renamed from: a */
    public void mo57589a(@NonNull AbstractC20062a.a aVar) {
        if (aVar == AbstractC20062a.a.f68199g) {
            m58162a();
        }
    }

    @Override // com.salesforce.marketingcloud.http.C20148c.c
    /* renamed from: a */
    public void mo57652a(C20147b c20147b, C20149d c20149d) throws JSONException {
        if (!c20149d.m58028g()) {
            this.f68825j.m57584b(AbstractC20062a.a.f68199g);
            C20144g.m57927b(f68817n, "Sync route request failed with message: %s", c20149d.m58026e());
            return;
        }
        this.f68825j.m57587d(AbstractC20062a.a.f68199g);
        EnumC20146a.m57962a(c20149d.m58025d(), this.f68821f.mo58976c());
        m58163a(c20149d.m58029h());
        try {
            JSONArray jSONArray = new JSONObject(c20149d.m58022a()).getJSONArray("nodes");
            if (jSONArray != null) {
                m58166a(jSONArray, c20149d.m58023b());
            }
        } catch (Exception e14) {
            C20144g.m57928b(f68817n, e14, "Failed to parse /sync route response", new Object[0]);
        }
    }

    /* renamed from: a */
    public void m58169a(d dVar, e eVar) {
        e eVar2 = this.f68827l.get(dVar);
        if (eVar2 == null || eVar == null || eVar2 == eVar) {
            this.f68827l.put(dVar, eVar);
        } else {
            C20144g.m57937e(f68817n, "Node %s already assigned to listener %s.  %s was not added for the Node.", dVar, eVar2, eVar);
        }
    }

    /* renamed from: a */
    public void m58170a(@NonNull EnumSet<d> enumSet, e eVar) {
        Iterator<d> it = enumSet.iterator();
        while (it.hasNext()) {
            m58169a(it.next(), eVar);
        }
    }

    /* renamed from: a */
    private void m58163a(long j14) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            InterfaceC20089l.a aVar = InterfaceC20089l.a.SYNC_API;
            jSONObject.put(aVar.m57671b(), j14);
            if (C20116a.m57787e() == null || !C20116a.m57787e().m57799l()) {
                return;
            }
            this.f68826k.mo57665a(aVar, jSONObject);
        } catch (JSONException e14) {
            C20144g.m57928b(f68817n, e14, "Failed to log TelemetryEvent for Sync Route", new Object[0]);
        }
    }
}
