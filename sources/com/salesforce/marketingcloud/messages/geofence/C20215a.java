package com.salesforce.marketingcloud.messages.geofence;

import android.annotation.SuppressLint;
import android.location.Location;
import androidx.annotation.NonNull;
import com.salesforce.marketingcloud.C20144g;
import com.salesforce.marketingcloud.MarketingCloudConfig;
import com.salesforce.marketingcloud.MarketingCloudSdk;
import com.salesforce.marketingcloud.http.C20147b;
import com.salesforce.marketingcloud.http.C20148c;
import com.salesforce.marketingcloud.http.C20149d;
import com.salesforce.marketingcloud.http.EnumC20146a;
import com.salesforce.marketingcloud.internal.AbstractRunnableC20158g;
import com.salesforce.marketingcloud.internal.C20163l;
import com.salesforce.marketingcloud.location.AbstractC20176f;
import com.salesforce.marketingcloud.location.C20172b;
import com.salesforce.marketingcloud.location.InterfaceC20173c;
import com.salesforce.marketingcloud.location.LatLon;
import com.salesforce.marketingcloud.messages.C20211b;
import com.salesforce.marketingcloud.messages.InterfaceC20212c;
import com.salesforce.marketingcloud.messages.Message;
import com.salesforce.marketingcloud.messages.Region;
import com.salesforce.marketingcloud.storage.C20335h;
import com.salesforce.marketingcloud.storage.InterfaceC20336i;
import com.salesforce.marketingcloud.storage.InterfaceC20337j;
import com.salesforce.marketingcloud.util.Crypto;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

@SuppressLint({"UnknownNullness"})
/* renamed from: com.salesforce.marketingcloud.messages.geofence.a */
/* loaded from: classes11.dex */
public final class C20215a implements InterfaceC20212c, InterfaceC20173c, C20148c.c {

    /* renamed from: k */
    static final String f69064k = C20144g.m57918a("GeofenceMessageManager");

    /* renamed from: d */
    final AbstractC20176f f69065d;

    /* renamed from: e */
    final C20335h f69066e;

    /* renamed from: f */
    final InterfaceC20212c.a f69067f;

    /* renamed from: g */
    final C20148c f69068g;

    /* renamed from: h */
    private final C20163l f69069h;

    /* renamed from: i */
    AtomicBoolean f69070i = new AtomicBoolean(false);

    /* renamed from: j */
    private InterfaceC20212c.b f69071j;

    /* renamed from: com.salesforce.marketingcloud.messages.geofence.a$a */
    public class a implements MarketingCloudSdk.WhenReadyListener {

        /* renamed from: a */
        final /* synthetic */ MarketingCloudConfig f69072a;

        /* renamed from: b */
        final /* synthetic */ String f69073b;

        /* renamed from: c */
        final /* synthetic */ LatLon f69074c;

        public a(MarketingCloudConfig marketingCloudConfig, String str, LatLon latLon) {
            this.f69072a = marketingCloudConfig;
            this.f69073b = str;
            this.f69074c = latLon;
        }

        @Override // com.salesforce.marketingcloud.MarketingCloudSdk.WhenReadyListener
        public void ready(@NonNull MarketingCloudSdk marketingCloudSdk) {
            C20215a c20215a = C20215a.this;
            c20215a.f69068g.m58019a(EnumC20146a.f68699m.m57973a(this.f69072a, c20215a.f69066e.mo58976c(), EnumC20146a.m57966a(this.f69072a.applicationId(), this.f69073b, this.f69074c)));
        }
    }

    /* renamed from: com.salesforce.marketingcloud.messages.geofence.a$b */
    public class b extends AbstractRunnableC20158g {

        /* renamed from: b */
        final /* synthetic */ String f69076b;

        /* renamed from: c */
        final /* synthetic */ int f69077c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, Object[] objArr, String str2, int i14) {
            super(str, objArr);
            this.f69076b = str2;
            this.f69077c = i14;
        }

        @Override // com.salesforce.marketingcloud.internal.AbstractRunnableC20158g
        /* renamed from: a */
        public void mo57602a() {
            try {
                InterfaceC20337j interfaceC20337jM58987o = C20215a.this.f69066e.m58987o();
                Region regionMo58878a = interfaceC20337jM58987o.mo58878a(this.f69076b, C20215a.this.f69066e.mo58975b());
                int i14 = 0;
                if (regionMo58878a == null) {
                    C20144g.m57931c(C20215a.f69064k, "Removing stale geofence from being monitored.", new Object[0]);
                    C20215a.this.f69065d.mo58183a(Collections.singletonList(this.f69076b));
                    return;
                }
                int i15 = this.f69077c;
                if (i15 == 1) {
                    C20215a.this.f69067f.mo58373b(regionMo58878a);
                    i14 = 3;
                } else if (i15 == 2) {
                    C20215a.this.f69067f.mo58371a(regionMo58878a);
                    i14 = 4;
                }
                if (i14 != 0) {
                    List<String> listMo58882c = interfaceC20337jM58987o.mo58882c(regionMo58878a.m58355id(), i14);
                    if (listMo58882c.isEmpty()) {
                        return;
                    }
                    InterfaceC20336i interfaceC20336iM58986n = C20215a.this.f69066e.m58986n();
                    Crypto cryptoMo58975b = C20215a.this.f69066e.mo58975b();
                    for (String str : listMo58882c) {
                        Message messageMo58864a = interfaceC20336iM58986n.mo58864a(str, cryptoMo58975b);
                        if (messageMo58864a != null) {
                            C20215a.this.f69067f.mo58372a(regionMo58878a, messageMo58864a);
                        } else {
                            C20144g.m57923a(C20215a.f69064k, "Message with id [%s] not found", str);
                        }
                    }
                }
            } catch (Exception e14) {
                C20144g.m57928b(C20215a.f69064k, e14, "Geofence (%s - %d) was tripped, but failed to check for associated message", this.f69076b, Integer.valueOf(this.f69077c));
            }
        }
    }

    /* renamed from: com.salesforce.marketingcloud.messages.geofence.a$c */
    public class c extends AbstractRunnableC20158g {
        public c(String str, Object... objArr) {
            super(str, objArr);
        }

        @Override // com.salesforce.marketingcloud.internal.AbstractRunnableC20158g
        /* renamed from: a */
        public void mo57602a() {
            List<String> listMo58883d = C20215a.this.f69066e.m58987o().mo58883d(1);
            if (!listMo58883d.isEmpty()) {
                C20215a.this.f69065d.mo58183a(listMo58883d);
            }
            C20215a.this.f69066e.m58987o().mo58884f(1);
        }
    }

    /* renamed from: com.salesforce.marketingcloud.messages.geofence.a$d */
    public class d extends AbstractRunnableC20158g {

        /* renamed from: b */
        final /* synthetic */ GeofenceMessageResponse f69080b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str, Object[] objArr, GeofenceMessageResponse geofenceMessageResponse) {
            super(str, objArr);
            this.f69080b = geofenceMessageResponse;
        }

        @Override // com.salesforce.marketingcloud.internal.AbstractRunnableC20158g
        /* renamed from: a */
        public void mo57602a() {
            InterfaceC20337j interfaceC20337jM58987o = C20215a.this.f69066e.m58987o();
            List<String> listMo58883d = interfaceC20337jM58987o.mo58883d(1);
            interfaceC20337jM58987o.mo58884f(1);
            InterfaceC20336i interfaceC20336iM58986n = C20215a.this.f69066e.m58986n();
            Crypto cryptoMo58975b = C20215a.this.f69066e.mo58975b();
            if (!this.f69080b.fences().isEmpty()) {
                ArrayList arrayList = new ArrayList();
                for (Region region : this.f69080b.fences()) {
                    try {
                        boolean z14 = false;
                        for (Message message : region.messages()) {
                            C20211b.m58363a(message, interfaceC20336iM58986n, cryptoMo58975b);
                            interfaceC20336iM58986n.mo58866a(message, cryptoMo58975b);
                            z14 = true;
                        }
                        if (z14) {
                            if (!listMo58883d.remove(region.m58355id())) {
                                arrayList.add(region);
                            }
                            interfaceC20337jM58987o.mo58880a(region, cryptoMo58975b);
                        }
                    } catch (Exception e14) {
                        C20144g.m57928b(C20215a.f69064k, e14, "Unable to start monitoring geofence region: %s", region.m58355id());
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    C20215a.this.f69065d.mo58184a(C20215a.m58403a((Region) it.next()));
                }
            }
            if (!listMo58883d.isEmpty()) {
                C20215a.this.f69065d.mo58183a(listMo58883d);
            }
            C20215a.this.f69070i.set(true);
        }
    }

    /* renamed from: com.salesforce.marketingcloud.messages.geofence.a$e */
    public class e extends AbstractRunnableC20158g {
        public e(String str, Object... objArr) {
            super(str, objArr);
        }

        @Override // com.salesforce.marketingcloud.internal.AbstractRunnableC20158g
        /* renamed from: a */
        public void mo57602a() {
            if (C20215a.this.f69070i.get()) {
                C20144g.m57934d(C20215a.f69064k, "Attempt to monitor fences from DB ignored, because they're already monitored.", new Object[0]);
            }
            C20144g.m57934d(C20215a.f69064k, "monitorStoredRegions", new Object[0]);
            try {
                List<Region> listMo58879a = C20215a.this.f69066e.m58987o().mo58879a(1, C20215a.this.f69066e.mo58975b());
                if (listMo58879a.isEmpty()) {
                    return;
                }
                Iterator<Region> it = listMo58879a.iterator();
                while (it.hasNext()) {
                    C20215a.this.f69065d.mo58184a(C20215a.m58403a(it.next()));
                }
            } catch (Exception e14) {
                C20144g.m57928b(C20215a.f69064k, e14, "Unable to monitor stored geofence regions.", new Object[0]);
            }
        }
    }

    public C20215a(@NonNull C20335h c20335h, @NonNull AbstractC20176f abstractC20176f, @NonNull C20148c c20148c, C20163l c20163l, @NonNull InterfaceC20212c.a aVar) {
        this.f69066e = c20335h;
        this.f69065d = abstractC20176f;
        this.f69068g = c20148c;
        this.f69067f = aVar;
        this.f69069h = c20163l;
        c20148c.m58018a(EnumC20146a.f68699m, this);
    }

    /* renamed from: a */
    private static int m58402a(int i14) {
        if (i14 < 100) {
            return 100;
        }
        return i14;
    }

    @Override // com.salesforce.marketingcloud.messages.InterfaceC20212c
    /* renamed from: b */
    public void mo58369b() {
        AbstractC20176f abstractC20176f = this.f69065d;
        if (abstractC20176f != null) {
            abstractC20176f.mo58186b(this);
            if (this.f69066e != null) {
                this.f69069h.m58122b().execute(new c("disable_fence_tracking", new Object[0]));
            }
        }
        this.f69068g.m58017a(EnumC20146a.f68699m);
        this.f69070i.set(false);
    }

    @Override // com.salesforce.marketingcloud.messages.InterfaceC20212c
    /* renamed from: c */
    public void mo58370c() {
        this.f69069h.m58122b().execute(new e("monitor_stored_regions", new Object[0]));
    }

    /* renamed from: d */
    public boolean m58406d() {
        return this.f69065d.mo58218a();
    }

    @Override // com.salesforce.marketingcloud.messages.InterfaceC20212c
    /* renamed from: a */
    public void mo58367a() {
        this.f69065d.mo58181a(this);
        this.f69068g.m58018a(EnumC20146a.f68699m, this);
    }

    /* renamed from: a */
    public static C20172b m58403a(Region region) {
        return new C20172b(region.m58355id(), m58402a(region.radius()), region.center().latitude(), region.center().longitude(), 3);
    }

    /* renamed from: a */
    public void m58405a(GeofenceMessageResponse geofenceMessageResponse) {
        C20144g.m57931c(f69064k, "Geofence message request contained %d regions", Integer.valueOf(geofenceMessageResponse.fences().size()));
        InterfaceC20212c.b bVar = this.f69071j;
        if (bVar != null) {
            bVar.mo58374a(geofenceMessageResponse);
        }
        this.f69069h.m58122b().execute(new d("fence_response", new Object[0], geofenceMessageResponse));
    }

    @Override // com.salesforce.marketingcloud.location.InterfaceC20173c
    /* renamed from: a */
    public void mo58200a(int i14, String str) {
        C20144g.m57923a(f69064k, "Region error %d - %s", Integer.valueOf(i14), str);
    }

    @Override // com.salesforce.marketingcloud.location.InterfaceC20173c
    /* renamed from: a */
    public void mo58201a(@NonNull String str, int i14, Location location) {
        String str2 = f69064k;
        C20144g.m57934d(str2, "Geofence (%s - %s) was tripped.", str, Integer.valueOf(i14));
        if (i14 == 4) {
            C20144g.m57934d(str2, "Dwell transition ignore for %s", str);
        } else {
            this.f69069h.m58122b().execute(new b("fence_event", new Object[0], str, i14));
        }
    }

    @Override // com.salesforce.marketingcloud.http.C20148c.c
    /* renamed from: a */
    public void mo57652a(C20147b c20147b, C20149d c20149d) {
        if (!c20149d.m58028g()) {
            C20144g.m57931c(f69064k, "Request failed: %d - %s", Integer.valueOf(c20149d.m58023b()), c20149d.m58026e());
            return;
        }
        try {
            m58405a(new GeofenceMessageResponse(new JSONObject(c20149d.m58022a())));
        } catch (Exception e14) {
            C20144g.m57928b(f69064k, e14, "Error parsing response.", new Object[0]);
        }
    }

    /* renamed from: a */
    public static void m58404a(C20335h c20335h, AbstractC20176f abstractC20176f, C20148c c20148c, boolean z14) {
        List<String> listMo58883d = c20335h.m58987o().mo58883d(1);
        if (!listMo58883d.isEmpty()) {
            abstractC20176f.mo58183a(listMo58883d);
        }
        if (z14) {
            c20335h.m58987o().mo58884f(1);
            InterfaceC20336i interfaceC20336iM58986n = c20335h.m58986n();
            interfaceC20336iM58986n.mo58868e(3);
            interfaceC20336iM58986n.mo58868e(4);
        }
        c20148c.m58017a(EnumC20146a.f68699m);
    }

    @Override // com.salesforce.marketingcloud.messages.InterfaceC20212c
    /* renamed from: a */
    public void mo58368a(LatLon latLon, String str, MarketingCloudConfig marketingCloudConfig, InterfaceC20212c.b bVar) {
        this.f69071j = bVar;
        try {
            MarketingCloudSdk.requestSdk(new a(marketingCloudConfig, str, latLon));
        } catch (Exception e14) {
            C20144g.m57928b(f69064k, e14, "Failed to update geofence messages", new Object[0]);
        }
    }
}
