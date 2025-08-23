package com.salesforce.marketingcloud.analytics.piwama;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.salesforce.marketingcloud.C20144g;
import com.salesforce.marketingcloud.MarketingCloudConfig;
import com.salesforce.marketingcloud.MarketingCloudSdk;
import com.salesforce.marketingcloud.analytics.AbstractC20086i;
import com.salesforce.marketingcloud.analytics.C20074a;
import com.salesforce.marketingcloud.analytics.C20075b;
import com.salesforce.marketingcloud.analytics.C20076c;
import com.salesforce.marketingcloud.analytics.C20077d;
import com.salesforce.marketingcloud.analytics.PiCart;
import com.salesforce.marketingcloud.analytics.PiOrder;
import com.salesforce.marketingcloud.http.C20147b;
import com.salesforce.marketingcloud.http.C20148c;
import com.salesforce.marketingcloud.http.C20149d;
import com.salesforce.marketingcloud.http.EnumC20146a;
import com.salesforce.marketingcloud.internal.AbstractRunnableC20158g;
import com.salesforce.marketingcloud.internal.C20163l;
import com.salesforce.marketingcloud.messages.Region;
import com.salesforce.marketingcloud.notifications.NotificationMessage;
import com.salesforce.marketingcloud.registration.C20262d;
import com.salesforce.marketingcloud.storage.C20335h;
import com.salesforce.marketingcloud.storage.InterfaceC20300a;
import com.salesforce.marketingcloud.storage.InterfaceC20301b;
import com.salesforce.marketingcloud.util.C20351g;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

@SuppressLint({"UnknownNullness"})
/* renamed from: com.salesforce.marketingcloud.analytics.piwama.i */
/* loaded from: classes11.dex */
public class C20100i extends AbstractC20086i implements C20148c.c {

    /* renamed from: h */
    static final String f68336h = "user_id";

    /* renamed from: i */
    static final String f68337i = "session_id";

    /* renamed from: j */
    static final int f68338j = 100;

    /* renamed from: k */
    private static final int f68339k = 30;

    /* renamed from: l */
    private static final String f68340l = "et_background_time_cache";

    /* renamed from: m */
    static final String f68341m = C20144g.m57918a("PiWamaAnalytic");

    /* renamed from: n */
    private static final int f68342n = 1;

    /* renamed from: o */
    private static AbstractC20101j f68343o;

    /* renamed from: d */
    final C20335h f68344d;

    /* renamed from: e */
    final C20148c f68345e;

    /* renamed from: f */
    private final MarketingCloudConfig f68346f;

    /* renamed from: g */
    final C20163l f68347g;

    /* renamed from: com.salesforce.marketingcloud.analytics.piwama.i$a */
    public class a extends AbstractRunnableC20158g {

        /* renamed from: b */
        final /* synthetic */ C20335h f68348b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, Object[] objArr, C20335h c20335h) {
            super(str, objArr);
            this.f68348b = c20335h;
        }

        @Override // com.salesforce.marketingcloud.internal.AbstractRunnableC20158g
        /* renamed from: a */
        public void mo57602a() {
            this.f68348b.m58980h().mo58728g(1);
        }
    }

    /* renamed from: com.salesforce.marketingcloud.analytics.piwama.i$b */
    public class b implements Comparator<C20075b> {
        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(C20075b c20075b, C20075b c20075b2) {
            if (c20075b.m57619f() == null) {
                return c20075b2.m57619f() == null ? 0 : -1;
            }
            if (c20075b2.m57619f() == null) {
                return 1;
            }
            return c20075b.m57619f().compareTo(c20075b2.m57619f());
        }
    }

    /* renamed from: com.salesforce.marketingcloud.analytics.piwama.i$c */
    public class c extends AbstractRunnableC20158g {

        /* renamed from: b */
        final /* synthetic */ long f68349b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str, Object[] objArr, long j14) {
            super(str, objArr);
            this.f68349b = j14;
        }

        @Override // com.salesforce.marketingcloud.internal.AbstractRunnableC20158g
        /* renamed from: a */
        public void mo57602a() {
            try {
                InterfaceC20300a interfaceC20300aM58980h = C20100i.this.f68344d.m58980h();
                for (C20075b c20075b : interfaceC20300aM58980h.mo58731i(C20100i.this.f68344d.mo58975b())) {
                    int seconds = (int) TimeUnit.MILLISECONDS.toSeconds(this.f68349b - c20075b.m57611b().getTime());
                    if (seconds > 0) {
                        c20075b.m57612b(seconds);
                        c20075b.m57610a(true);
                        c20075b.m57617d(C20100i.this.m57694a());
                        interfaceC20300aM58980h.mo58722b(c20075b, C20100i.this.f68344d.mo58975b());
                    }
                }
                C20075b c20075bM57603a = C20075b.m57603a(new Date(this.f68349b), 1, 2);
                c20075bM57603a.m57617d(C20100i.this.m57694a());
                c20075bM57603a.m57610a(true);
                c20075bM57603a.m57615c(new C20093b(new Date(this.f68349b)).mo57676c().toString());
                interfaceC20300aM58980h.mo58720a(c20075bM57603a, C20100i.this.f68344d.mo58975b());
            } catch (Exception e14) {
                C20144g.m57928b(C20100i.f68341m, e14, "Failed to update our PiWama TimeInApp.", new Object[0]);
            }
        }
    }

    /* renamed from: com.salesforce.marketingcloud.analytics.piwama.i$d */
    public class d extends AbstractRunnableC20158g {

        /* renamed from: b */
        final /* synthetic */ NotificationMessage f68351b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str, Object[] objArr, NotificationMessage notificationMessage) {
            super(str, objArr);
            this.f68351b = notificationMessage;
        }

        @Override // com.salesforce.marketingcloud.internal.AbstractRunnableC20158g
        /* renamed from: a */
        public void mo57602a() {
            if (C20100i.this.f68344d.m58980h().mo58725c(1)) {
                C20100i.this.mo57644a(System.currentTimeMillis());
            }
            Date date = new Date();
            ArrayList arrayList = new ArrayList();
            arrayList.add(this.f68351b.m58570id());
            Region region = this.f68351b.region();
            if (region != null) {
                arrayList.add(region.m58355id());
            }
            C20075b c20075bM57606a = C20075b.m57606a(date, 1, 5, (List<String>) arrayList, false);
            c20075bM57606a.m57617d(C20100i.this.m57694a());
            c20075bM57606a.m57615c(new C20096e(date, true, c20075bM57606a.m57622i()).mo57676c().toString());
            C20100i.this.f68347g.m58122b().execute(new C20074a(C20100i.this.f68344d.m58980h(), C20100i.this.f68344d.mo58975b(), c20075bM57606a));
        }
    }

    /* renamed from: com.salesforce.marketingcloud.analytics.piwama.i$e */
    public class e extends AbstractRunnableC20158g {
        public e(String str, Object... objArr) {
            super(str, objArr);
        }

        @Override // com.salesforce.marketingcloud.internal.AbstractRunnableC20158g
        /* renamed from: a */
        public void mo57602a() {
            C20100i c20100i = C20100i.this;
            C20100i.m57687a(c20100i.f68345e, c20100i.f68344d.m58980h().mo58732o(C20100i.this.f68344d.mo58975b()));
        }
    }

    public C20100i(@NonNull MarketingCloudConfig marketingCloudConfig, @NonNull C20335h c20335h, @NonNull C20148c c20148c, @NonNull C20163l c20163l) {
        C20351g.m59061a(marketingCloudConfig, "MarketingCloudConfig may not be null.");
        this.f68344d = (C20335h) C20351g.m59061a(c20335h, "MCStorage may not be null.");
        this.f68345e = (C20148c) C20351g.m59061a(c20148c, "RequestManager may not be null.");
        this.f68346f = marketingCloudConfig;
        f68343o = m57691a(marketingCloudConfig) ? new C20102k(marketingCloudConfig, c20335h) : new C20092a(marketingCloudConfig, c20335h);
        c20148c.m58018a(EnumC20146a.f68695i, this);
        this.f68347g = c20163l;
    }

    /* renamed from: a */
    private void m57686a(@NonNull InterfaceC20094c interfaceC20094c, long j14) throws IllegalArgumentException {
        JSONObject jSONObjectMo57676c = interfaceC20094c.mo57676c();
        if (jSONObjectMo57676c == null) {
            throw new IllegalArgumentException("Failed to convert your input type to a JSON Object.");
        }
        try {
            C20075b c20075bM57603a = C20075b.m57603a(new Date(j14), 1, interfaceC20094c.mo57675b());
            c20075bM57603a.m57617d(m57694a());
            c20075bM57603a.m57615c(jSONObjectMo57676c.toString());
            c20075bM57603a.m57610a(true);
            if (TextUtils.isEmpty(c20075bM57603a.m57618e())) {
                return;
            }
            this.f68347g.m58122b().execute(new C20074a(this.f68344d.m58980h(), this.f68344d.mo58975b(), c20075bM57603a));
        } catch (Exception e14) {
            C20144g.m57928b(f68341m, e14, "Failed to record PiWamaItem in local storage.", new Object[0]);
            throw new IllegalArgumentException("Failed to record PiWamaItem in local storage.");
        }
    }

    /* renamed from: b */
    private void m57693b() {
        long j14 = this.f68344d.mo58978e().getLong(f68340l, -1L);
        if (j14 != -1) {
            this.f68344d.mo58978e().edit().remove(f68340l).apply();
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(j14);
            Calendar calendar2 = Calendar.getInstance();
            calendar2.add(12, -30);
            if (calendar.before(calendar2)) {
                this.f68344d.mo58976c().mo58656a(InterfaceC20301b.f69431f);
            }
        }
    }

    /* renamed from: c */
    public void m57695c() {
        this.f68347g.m58122b().execute(new e("send_pi_analytics", new Object[0]));
    }

    @Override // com.salesforce.marketingcloud.analytics.AbstractC20086i, com.salesforce.marketingcloud.analytics.AnalyticsManager
    public String getPiIdentifier() {
        return this.f68344d.mo58976c().mo58658b("predictive_intelligence_identifier", null);
    }

    @Override // com.salesforce.marketingcloud.analytics.AbstractC20086i, com.salesforce.marketingcloud.analytics.AnalyticsManager
    public void setPiIdentifier(String str) {
        InterfaceC20301b interfaceC20301bMo58976c = this.f68344d.mo58976c();
        if (str == null) {
            interfaceC20301bMo58976c.mo58656a("predictive_intelligence_identifier");
        } else {
            interfaceC20301bMo58976c.mo58657a("predictive_intelligence_identifier", str.trim());
        }
    }

    @Override // com.salesforce.marketingcloud.analytics.AbstractC20086i, com.salesforce.marketingcloud.analytics.AnalyticsManager
    public void trackCartContents(@NonNull PiCart piCart) {
        if (piCart != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            try {
                m57686a(new C20097f(piCart, new Date(jCurrentTimeMillis)), jCurrentTimeMillis);
            } catch (Exception e14) {
                C20144g.m57928b(f68341m, e14, "Failed to add PiWamaAnalytic for trackCartContents.  See LogCat for details.", new Object[0]);
            }
        }
    }

    @Override // com.salesforce.marketingcloud.analytics.AbstractC20086i, com.salesforce.marketingcloud.analytics.AnalyticsManager
    public void trackCartConversion(@NonNull PiOrder piOrder) {
        if (piOrder != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            try {
                m57686a(new C20098g(piOrder, new Date(jCurrentTimeMillis)), jCurrentTimeMillis);
            } catch (IllegalArgumentException e14) {
                C20144g.m57928b(f68341m, e14, "Failed to add PiWamaAnalytic for trackCartConversion.  See LogCat for details.", new Object[0]);
            }
        }
    }

    @Override // com.salesforce.marketingcloud.analytics.AbstractC20086i, com.salesforce.marketingcloud.analytics.AnalyticsManager
    public void trackPageView(@NonNull String str, String str2, String str3, String str4) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            m57686a(new C20099h(str, str2, str3, str4, new Date(jCurrentTimeMillis)), jCurrentTimeMillis);
        } catch (IllegalArgumentException e14) {
            C20144g.m57928b(f68341m, e14, "Failed to record PiWamaItem for trackPageView.", new Object[0]);
        }
    }

    /* renamed from: a */
    private static void m57689a(C20335h c20335h, C20163l c20163l) {
        c20163l.m58122b().execute(new a("deleting_pi_analytics", new Object[0], c20335h));
    }

    /* renamed from: b */
    public static List<List<C20075b>> m57692b(List<C20075b> list) {
        int size = list.size();
        ArrayList arrayList = new ArrayList();
        int i14 = 0;
        for (int i15 = size; i15 > 0; i15 -= 100) {
            int i16 = i14 * 100;
            i14++;
            int i17 = i14 * 100;
            if (i17 > size) {
                i17 = i15 + i16;
            }
            arrayList.add(new ArrayList(list.subList(i16, i17)));
        }
        return arrayList;
    }

    @Override // com.salesforce.marketingcloud.analytics.AbstractC20086i
    /* renamed from: a */
    public void mo57644a(long j14) {
        this.f68344d.mo58978e().edit().putLong(f68340l, j14).apply();
        this.f68347g.m58122b().execute(new c("end_time_in_app", new Object[0], j14));
    }

    @Override // com.salesforce.marketingcloud.analytics.AbstractC20086i
    /* renamed from: b */
    public void mo57647b(long j14) {
        Date date = new Date(j14);
        m57693b();
        if (this.f68344d.m58980h().mo58725c(1)) {
            return;
        }
        try {
            C20075b c20075bM57603a = C20075b.m57603a(date, 1, 5);
            c20075bM57603a.m57615c(new C20096e(date, false, Collections.EMPTY_LIST).mo57676c().toString());
            this.f68347g.m58122b().execute(new C20074a(this.f68344d.m58980h(), this.f68344d.mo58975b(), c20075bM57603a));
        } catch (Exception e14) {
            C20144g.m57928b(f68341m, e14, "Failed to create WamaItem for TimeInApp.", new Object[0]);
        }
    }

    /* renamed from: a */
    public String m57694a() {
        String piIdentifier = getPiIdentifier();
        return (piIdentifier == null && this.f68346f.useLegacyPiIdentifier()) ? C20262d.m58651a(this.f68344d) : piIdentifier;
    }

    /* renamed from: a */
    private boolean m57691a(@NonNull MarketingCloudConfig marketingCloudConfig) {
        String strTrim = marketingCloudConfig.predictiveIntelligenceServerUrl().toLowerCase(Locale.ENGLISH).trim();
        return (strTrim.startsWith("https://stage.app.igodigital.com/api/v1/collect/qa/qa1s1/process_batch") || strTrim.startsWith("https://stage.app.igodigital.com/api/v1/collect/qa/qa3s1/process_batch") || strTrim.startsWith("https://app.igodigital.com/api/v1/collect/process_batch")) ? false : true;
    }

    @Override // com.salesforce.marketingcloud.http.C20148c.c
    /* renamed from: a */
    public void mo57652a(C20147b c20147b, C20149d c20149d) {
        if (!c20149d.m58028g()) {
            C20144g.m57931c(f68341m, "Request failed: %d - %s", Integer.valueOf(c20149d.m58023b()), c20149d.m58026e());
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(c20149d.m58022a());
            m57690a(C20076c.m57626a(c20147b.m58000q() != null ? c20147b.m58000q() : ""), jSONObject.getString(f68336h), jSONObject.getString(f68337i));
        } catch (Exception e14) {
            C20144g.m57928b(f68341m, e14, "Error parsing response.", new Object[0]);
        }
    }

    /* renamed from: a */
    private void m57690a(String[] strArr, String str, String str2) {
        this.f68344d.mo58976c().mo58657a(InterfaceC20301b.f69432g, str);
        this.f68344d.mo58976c().mo58657a(InterfaceC20301b.f69431f, str2);
        if (strArr != null) {
            this.f68347g.m58122b().execute(new C20077d(this.f68344d.m58980h(), strArr));
        }
    }

    @Override // com.salesforce.marketingcloud.analytics.AbstractC20086i, com.salesforce.marketingcloud.analytics.InterfaceC20087j
    /* renamed from: a */
    public void mo57646a(@NonNull NotificationMessage notificationMessage) {
        try {
            this.f68347g.m58122b().execute(new d("notification_opened", new Object[0], notificationMessage));
        } catch (Exception e14) {
            C20144g.m57928b(f68341m, e14, "Failed to store our WamaItem for message opened.", new Object[0]);
        }
    }

    /* renamed from: a */
    public static List<List<C20075b>> m57685a(List<C20075b> list) {
        ArrayList arrayList = new ArrayList();
        Collections.sort(list, new b());
        ArrayList arrayList2 = new ArrayList();
        String strM57619f = null;
        for (C20075b c20075b : list) {
            if ((strM57619f == null || !strM57619f.equals(c20075b.m57619f())) && c20075b.m57619f() != null) {
                if (!arrayList2.isEmpty()) {
                    arrayList.add(arrayList2);
                }
                strM57619f = c20075b.m57619f();
                arrayList2 = new ArrayList();
            }
            arrayList2.add(c20075b);
        }
        arrayList.add(arrayList2);
        return arrayList;
    }

    /* renamed from: a */
    public static void m57687a(C20148c c20148c, List<C20075b> list) {
        MarketingCloudSdk marketingCloudSdk;
        if ((!MarketingCloudSdk.isReady() && !MarketingCloudSdk.isInitializing()) || (marketingCloudSdk = MarketingCloudSdk.getInstance()) == null || list.isEmpty()) {
            return;
        }
        Iterator<List<C20075b>> it = m57685a(list).iterator();
        while (it.hasNext()) {
            for (List<C20075b> list2 : m57692b(it.next())) {
                C20147b c20147bM57697a = f68343o.m57697a(marketingCloudSdk.getRegistrationManager(), marketingCloudSdk.getPushMessageManager(), marketingCloudSdk.getRegionMessageManager(), list2);
                c20147bM57697a.m57985a(C20076c.m57625a(list2));
                c20148c.m58019a(c20147bM57697a);
            }
        }
    }

    /* renamed from: a */
    public static void m57688a(C20335h c20335h, C20148c c20148c, C20163l c20163l, boolean z14) {
        if (z14) {
            m57689a(c20335h, c20163l);
            c20335h.mo58976c().mo58656a("predictive_intelligence_identifier");
        }
        c20148c.m58017a(EnumC20146a.f68695i);
    }

    @Override // com.salesforce.marketingcloud.analytics.AbstractC20086i
    /* renamed from: a */
    public void mo57638a(boolean z14) {
        if (z14) {
            m57689a(this.f68344d, this.f68347g);
        }
        C20148c c20148c = this.f68345e;
        if (c20148c != null) {
            c20148c.m58017a(EnumC20146a.f68695i);
        }
    }
}
