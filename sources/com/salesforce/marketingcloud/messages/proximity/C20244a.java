package com.salesforce.marketingcloud.messages.proximity;

import android.annotation.SuppressLint;
import androidx.annotation.NonNull;
import com.salesforce.marketingcloud.C20144g;
import com.salesforce.marketingcloud.MarketingCloudConfig;
import com.salesforce.marketingcloud.MarketingCloudSdk;
import com.salesforce.marketingcloud.http.C20147b;
import com.salesforce.marketingcloud.http.C20148c;
import com.salesforce.marketingcloud.http.C20149d;
import com.salesforce.marketingcloud.http.EnumC20146a;
import com.salesforce.marketingcloud.internal.AbstractRunnableC20158g;
import com.salesforce.marketingcloud.internal.C20161j;
import com.salesforce.marketingcloud.internal.C20163l;
import com.salesforce.marketingcloud.location.LatLon;
import com.salesforce.marketingcloud.messages.C20211b;
import com.salesforce.marketingcloud.messages.InterfaceC20212c;
import com.salesforce.marketingcloud.messages.Message;
import com.salesforce.marketingcloud.messages.Region;
import com.salesforce.marketingcloud.proximity.AbstractC20257e;
import com.salesforce.marketingcloud.proximity.C20255c;
import com.salesforce.marketingcloud.storage.C20335h;
import com.salesforce.marketingcloud.storage.InterfaceC20336i;
import com.salesforce.marketingcloud.storage.InterfaceC20337j;
import com.salesforce.marketingcloud.util.Crypto;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

@SuppressLint({"UnknownNullness"})
/* renamed from: com.salesforce.marketingcloud.messages.proximity.a */
/* loaded from: classes11.dex */
public final class C20244a implements InterfaceC20212c, AbstractC20257e.a, C20148c.c {

    /* renamed from: j */
    static final String f69223j = C20144g.m57918a("ProximityMessageManager");

    /* renamed from: d */
    final C20335h f69224d;

    /* renamed from: e */
    final AbstractC20257e f69225e;

    /* renamed from: f */
    final InterfaceC20212c.a f69226f;

    /* renamed from: g */
    final C20148c f69227g;

    /* renamed from: h */
    private final C20163l f69228h;

    /* renamed from: i */
    private InterfaceC20212c.b f69229i;

    /* renamed from: com.salesforce.marketingcloud.messages.proximity.a$a */
    public class a implements MarketingCloudSdk.WhenReadyListener {

        /* renamed from: a */
        final /* synthetic */ MarketingCloudConfig f69230a;

        /* renamed from: b */
        final /* synthetic */ String f69231b;

        /* renamed from: c */
        final /* synthetic */ LatLon f69232c;

        public a(MarketingCloudConfig marketingCloudConfig, String str, LatLon latLon) {
            this.f69230a = marketingCloudConfig;
            this.f69231b = str;
            this.f69232c = latLon;
        }

        @Override // com.salesforce.marketingcloud.MarketingCloudSdk.WhenReadyListener
        public void ready(@NonNull MarketingCloudSdk marketingCloudSdk) {
            C20244a c20244a = C20244a.this;
            c20244a.f69227g.m58019a(EnumC20146a.f68700n.m57973a(this.f69230a, c20244a.f69224d.mo58976c(), EnumC20146a.m57966a(this.f69230a.applicationId(), this.f69231b, this.f69232c)));
        }
    }

    /* renamed from: com.salesforce.marketingcloud.messages.proximity.a$b */
    public class b extends AbstractRunnableC20158g {
        public b(String str, Object... objArr) {
            super(str, objArr);
        }

        @Override // com.salesforce.marketingcloud.internal.AbstractRunnableC20158g
        /* renamed from: a */
        public void mo57602a() {
            C20244a.this.f69224d.m58987o().mo58884f(3);
        }
    }

    /* renamed from: com.salesforce.marketingcloud.messages.proximity.a$c */
    public class c extends AbstractRunnableC20158g {

        /* renamed from: b */
        final /* synthetic */ C20255c f69235b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str, Object[] objArr, C20255c c20255c) {
            super(str, objArr);
            this.f69235b = c20255c;
        }

        @Override // com.salesforce.marketingcloud.internal.AbstractRunnableC20158g
        /* renamed from: a */
        public void mo57602a() {
            try {
                InterfaceC20337j interfaceC20337jM58987o = C20244a.this.f69224d.m58987o();
                Region regionMo58878a = interfaceC20337jM58987o.mo58878a(this.f69235b.m58632f(), C20244a.this.f69224d.mo58975b());
                if (regionMo58878a == null) {
                    C20144g.m57923a(C20244a.f69223j, "BeaconRegion [%s] did not have matching Region in storage.", this.f69235b);
                    return;
                }
                if (C20161j.m58109a(regionMo58878a)) {
                    C20144g.m57923a(C20244a.f69223j, "Ignoring entry event.  Already inside Region [%s]", regionMo58878a);
                    return;
                }
                C20144g.m57934d(C20244a.f69223j, "Region [%s] was entered.  Will attempt to show associated message.", regionMo58878a.m58355id());
                C20161j.m58108a(regionMo58878a, true);
                interfaceC20337jM58987o.mo58881a(regionMo58878a.m58355id(), true);
                C20244a.this.f69226f.mo58373b(regionMo58878a);
                List<String> listMo58882c = interfaceC20337jM58987o.mo58882c(regionMo58878a.m58355id(), 5);
                if (listMo58882c.isEmpty()) {
                    return;
                }
                InterfaceC20336i interfaceC20336iM58986n = C20244a.this.f69224d.m58986n();
                Crypto cryptoMo58975b = C20244a.this.f69224d.mo58975b();
                for (String str : listMo58882c) {
                    Message messageMo58864a = interfaceC20336iM58986n.mo58864a(str, cryptoMo58975b);
                    if (messageMo58864a != null) {
                        C20244a.this.f69226f.mo58372a(regionMo58878a, messageMo58864a);
                    } else {
                        C20144g.m57923a(C20244a.f69223j, "Message with id [%s] not found", str);
                    }
                }
            } catch (Exception e14) {
                C20144g.m57928b(C20244a.f69223j, e14, "Proximity region (%s) was entered, but failed to check for associated message", this.f69235b.m58632f());
            }
        }
    }

    /* renamed from: com.salesforce.marketingcloud.messages.proximity.a$d */
    public class d implements Runnable {

        /* renamed from: a */
        final /* synthetic */ C20255c f69237a;

        public d(C20255c c20255c) {
            this.f69237a = c20255c;
        }

        @Override // java.lang.Runnable
        public void run() {
            InterfaceC20337j interfaceC20337jM58987o = C20244a.this.f69224d.m58987o();
            Region regionMo58878a = interfaceC20337jM58987o.mo58878a(this.f69237a.m58632f(), C20244a.this.f69224d.mo58975b());
            if (regionMo58878a == null) {
                C20144g.m57923a(C20244a.f69223j, "BeaconRegion [%s] did not have matching Region in storage.", this.f69237a);
            } else {
                if (!C20161j.m58109a(regionMo58878a)) {
                    C20144g.m57923a(C20244a.f69223j, "Ignoring exit event.  Was not inside BeaconRegion [%s]", this.f69237a);
                    return;
                }
                C20161j.m58108a(regionMo58878a, false);
                C20244a.this.f69226f.mo58371a(regionMo58878a);
                interfaceC20337jM58987o.mo58881a(regionMo58878a.m58355id(), false);
            }
        }
    }

    /* renamed from: com.salesforce.marketingcloud.messages.proximity.a$e */
    public class e extends AbstractRunnableC20158g {

        /* renamed from: b */
        final /* synthetic */ ProximityMessageResponse f69239b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(String str, Object[] objArr, ProximityMessageResponse proximityMessageResponse) {
            super(str, objArr);
            this.f69239b = proximityMessageResponse;
        }

        @Override // com.salesforce.marketingcloud.internal.AbstractRunnableC20158g
        /* renamed from: a */
        public void mo57602a() {
            Crypto cryptoMo58975b = C20244a.this.f69224d.mo58975b();
            InterfaceC20337j interfaceC20337jM58987o = C20244a.this.f69224d.m58987o();
            List<Region> listMo58879a = interfaceC20337jM58987o.mo58879a(3, C20244a.this.f69224d.mo58975b());
            if (!listMo58879a.isEmpty()) {
                Collections.sort(listMo58879a);
            }
            interfaceC20337jM58987o.mo58884f(3);
            InterfaceC20336i interfaceC20336iM58986n = C20244a.this.f69224d.m58986n();
            if (!this.f69239b.beacons().isEmpty()) {
                ArrayList arrayList = new ArrayList();
                for (Region region : this.f69239b.beacons()) {
                    try {
                        boolean z14 = false;
                        for (Message message : region.messages()) {
                            C20211b.m58363a(message, interfaceC20336iM58986n, cryptoMo58975b);
                            interfaceC20336iM58986n.mo58866a(message, cryptoMo58975b);
                            z14 = true;
                        }
                        if (z14) {
                            int iBinarySearch = Collections.binarySearch(listMo58879a, region);
                            if (iBinarySearch >= 0) {
                                C20161j.m58108a(region, C20161j.m58109a(listMo58879a.remove(iBinarySearch)));
                            }
                            interfaceC20337jM58987o.mo58880a(region, cryptoMo58975b);
                            arrayList.add(new C20255c(region));
                        }
                    } catch (Exception e14) {
                        C20144g.m57928b(C20244a.f69223j, e14, "Unable to start monitoring proximity region: %s", region.m58355id());
                    }
                }
                C20144g.m57923a(C20244a.f69223j, "Monitoring beacons from request [%s]", arrayList);
                C20244a.this.f69225e.mo58619a(arrayList);
            }
            if (listMo58879a.isEmpty()) {
                return;
            }
            ArrayList arrayList2 = new ArrayList(listMo58879a.size());
            Iterator<Region> it = listMo58879a.iterator();
            while (it.hasNext()) {
                arrayList2.add(new C20255c(it.next()));
            }
            C20144g.m57923a(C20244a.f69223j, "Unmonitoring beacons [%s]", arrayList2);
            C20244a.this.f69225e.mo58622b(arrayList2);
        }
    }

    public C20244a(@NonNull C20335h c20335h, @NonNull AbstractC20257e abstractC20257e, @NonNull C20148c c20148c, @NonNull C20163l c20163l, @NonNull InterfaceC20212c.a aVar) {
        this.f69224d = c20335h;
        this.f69225e = abstractC20257e;
        this.f69227g = c20148c;
        this.f69228h = c20163l;
        this.f69226f = aVar;
        c20148c.m58018a(EnumC20146a.f68700n, this);
    }

    @Override // com.salesforce.marketingcloud.messages.InterfaceC20212c
    /* renamed from: a */
    public void mo58367a() {
        this.f69225e.mo58618a(this);
        this.f69227g.m58018a(EnumC20146a.f68700n, this);
    }

    @Override // com.salesforce.marketingcloud.messages.InterfaceC20212c
    /* renamed from: b */
    public void mo58369b() {
        this.f69225e.mo58624c();
        this.f69225e.mo58621b(this);
        this.f69227g.m58017a(EnumC20146a.f68700n);
        this.f69228h.m58122b().execute(new b("disable_beacon_tracking", new Object[0]));
    }

    @Override // com.salesforce.marketingcloud.messages.InterfaceC20212c
    /* renamed from: c */
    public void mo58370c() {
        C20144g.m57931c(f69223j, "monitorStoredRegions", new Object[0]);
        try {
            List<Region> listMo58879a = this.f69224d.m58987o().mo58879a(3, this.f69224d.mo58975b());
            if (listMo58879a.isEmpty()) {
                return;
            }
            ArrayList arrayList = new ArrayList(listMo58879a.size());
            Iterator<Region> it = listMo58879a.iterator();
            while (it.hasNext()) {
                arrayList.add(new C20255c(it.next()));
            }
            C20144g.m57923a(f69223j, "Monitoring beacons [%s]", arrayList);
            this.f69225e.mo58619a(arrayList);
        } catch (Exception unused) {
            C20144g.m57927b(f69223j, "Unable to monitor stored proximity regions.", new Object[0]);
        }
    }

    /* renamed from: d */
    public boolean m58547d() {
        return this.f69225e.mo58623b();
    }

    /* renamed from: a */
    public void m58544a(ProximityMessageResponse proximityMessageResponse) {
        C20144g.m57931c(f69223j, "Proximity message request contained %d regions", Integer.valueOf(proximityMessageResponse.beacons().size()));
        InterfaceC20212c.b bVar = this.f69229i;
        if (bVar != null) {
            bVar.mo58374a(proximityMessageResponse);
        }
        this.f69228h.m58122b().execute(new e("beacon_response", new Object[0], proximityMessageResponse));
    }

    @Override // com.salesforce.marketingcloud.proximity.AbstractC20257e.a
    /* renamed from: b */
    public void mo58546b(@NonNull C20255c c20255c) {
        C20144g.m57934d(f69223j, "Proximity region (%s) entered.", c20255c.m58632f());
        this.f69228h.m58122b().execute(new c("", new Object[0], c20255c));
    }

    @Override // com.salesforce.marketingcloud.http.C20148c.c
    /* renamed from: a */
    public void mo57652a(C20147b c20147b, C20149d c20149d) {
        if (!c20149d.m58028g()) {
            C20144g.m57931c(f69223j, "Request failed: %d - %s", Integer.valueOf(c20149d.m58023b()), c20149d.m58026e());
            return;
        }
        try {
            m58544a(new ProximityMessageResponse(new JSONObject(c20149d.m58022a())));
        } catch (Exception e14) {
            C20144g.m57928b(f69223j, e14, "Error parsing response.", new Object[0]);
        }
    }

    @Override // com.salesforce.marketingcloud.proximity.AbstractC20257e.a
    /* renamed from: a */
    public void mo58545a(@NonNull C20255c c20255c) {
        C20144g.m57934d(f69223j, "Proximity region (%s) exited.", c20255c.m58632f());
        this.f69228h.m58122b().execute(new d(c20255c));
    }

    /* renamed from: a */
    public static void m58543a(C20335h c20335h, AbstractC20257e abstractC20257e, C20148c c20148c, boolean z14) {
        abstractC20257e.mo58624c();
        if (z14) {
            c20335h.m58987o().mo58884f(3);
            c20335h.m58986n().mo58868e(5);
        }
        c20148c.m58017a(EnumC20146a.f68700n);
    }

    @Override // com.salesforce.marketingcloud.messages.InterfaceC20212c
    /* renamed from: a */
    public void mo58368a(LatLon latLon, String str, MarketingCloudConfig marketingCloudConfig, InterfaceC20212c.b bVar) {
        this.f69229i = bVar;
        try {
            MarketingCloudSdk.requestSdk(new a(marketingCloudConfig, str, latLon));
        } catch (Exception e14) {
            C20144g.m57928b(f69223j, e14, "Failed to update proximity messages", new Object[0]);
        }
    }
}
