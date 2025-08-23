package com.salesforce.marketingcloud.messages;

import android.annotation.SuppressLint;
import android.content.Context;
import android.location.Location;
import android.os.Build;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.collection.C1740b;
import com.salesforce.marketingcloud.C20109b;
import com.salesforce.marketingcloud.C20144g;
import com.salesforce.marketingcloud.InitializationStatus;
import com.salesforce.marketingcloud.InterfaceC20120e;
import com.salesforce.marketingcloud.MarketingCloudConfig;
import com.salesforce.marketingcloud.alarms.AbstractC20062a;
import com.salesforce.marketingcloud.alarms.C20063b;
import com.salesforce.marketingcloud.behaviors.C20112c;
import com.salesforce.marketingcloud.behaviors.EnumC20110a;
import com.salesforce.marketingcloud.behaviors.InterfaceC20111b;
import com.salesforce.marketingcloud.http.C20148c;
import com.salesforce.marketingcloud.internal.AbstractRunnableC20158g;
import com.salesforce.marketingcloud.internal.C20157f;
import com.salesforce.marketingcloud.internal.C20159h;
import com.salesforce.marketingcloud.internal.C20161j;
import com.salesforce.marketingcloud.internal.C20163l;
import com.salesforce.marketingcloud.location.AbstractC20176f;
import com.salesforce.marketingcloud.location.C20172b;
import com.salesforce.marketingcloud.location.InterfaceC20173c;
import com.salesforce.marketingcloud.location.InterfaceC20175e;
import com.salesforce.marketingcloud.location.LatLon;
import com.salesforce.marketingcloud.messages.InterfaceC20212c;
import com.salesforce.marketingcloud.messages.RegionMessageManager;
import com.salesforce.marketingcloud.messages.geofence.C20215a;
import com.salesforce.marketingcloud.messages.geofence.GeofenceMessageResponse;
import com.salesforce.marketingcloud.messages.proximity.C20244a;
import com.salesforce.marketingcloud.messages.proximity.ProximityMessageResponse;
import com.salesforce.marketingcloud.notifications.C20250a;
import com.salesforce.marketingcloud.notifications.NotificationMessage;
import com.salesforce.marketingcloud.proximity.AbstractC20257e;
import com.salesforce.marketingcloud.storage.C20335h;
import com.salesforce.marketingcloud.storage.InterfaceC20337j;
import com.salesforce.marketingcloud.toggles.EnumC20342a;
import com.salesforce.marketingcloud.util.C20346b;
import com.salesforce.marketingcloud.util.C20350f;
import com.salesforce.marketingcloud.util.Crypto;
import java.util.EnumSet;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

@SuppressLint({"UnknownNullness"})
/* renamed from: com.salesforce.marketingcloud.messages.d */
/* loaded from: classes11.dex */
public class C20213d implements InterfaceC20120e, RegionMessageManager, C20063b.b, InterfaceC20175e, InterfaceC20111b, InterfaceC20212c.b, InterfaceC20212c.a, InterfaceC20173c {

    /* renamed from: B */
    private static final float f69027B = 0.8f;

    /* renamed from: w */
    static final String f69029w = "et_geo_enabled_key";

    /* renamed from: x */
    static final String f69030x = "et_region_message_toggled_key";

    /* renamed from: y */
    static final String f69031y = "et_proximity_enabled_key";

    /* renamed from: z */
    static final int f69032z = 5000;

    /* renamed from: d */
    final C20335h f69033d;

    /* renamed from: e */
    private final C20063b f69034e;

    /* renamed from: f */
    private final AbstractC20176f f69035f;

    /* renamed from: g */
    private final AbstractC20257e f69036g;

    /* renamed from: h */
    private final MarketingCloudConfig f69037h;

    /* renamed from: i */
    private final String f69038i;

    /* renamed from: j */
    private final Context f69039j;

    /* renamed from: k */
    private final C20250a f69040k;

    /* renamed from: l */
    private final C20112c f69041l;

    /* renamed from: m */
    private final C20148c f69042m;

    /* renamed from: n */
    private final Set<RegionMessageManager.GeofenceMessageResponseListener> f69043n = new C1740b();

    /* renamed from: o */
    private final Set<RegionMessageManager.ProximityMessageResponseListener> f69044o = new C1740b();

    /* renamed from: p */
    private final Set<RegionMessageManager.RegionTransitionEventListener> f69045p;

    /* renamed from: q */
    private final AtomicBoolean f69046q;

    /* renamed from: r */
    private final C20163l f69047r;

    /* renamed from: s */
    private C20215a f69048s;

    /* renamed from: t */
    private C20244a f69049t;

    /* renamed from: u */
    private EnumC20342a f69050u;

    /* renamed from: v */
    private EnumC20342a f69051v;

    /* renamed from: A */
    private static final String f69026A = "RegionMessageManager";

    /* renamed from: C */
    static final String f69028C = C20144g.m57918a(f69026A);

    /* renamed from: com.salesforce.marketingcloud.messages.d$a */
    public class a extends AbstractRunnableC20158g {
        public a(String str, Object... objArr) {
            super(str, objArr);
        }

        @Override // com.salesforce.marketingcloud.internal.AbstractRunnableC20158g
        /* renamed from: a */
        public void mo57602a() {
            LatLon latLonMo58853f;
            C20335h c20335h = C20213d.this.f69033d;
            if (c20335h == null || (latLonMo58853f = c20335h.m58985m().mo58853f(C20213d.this.f69033d.mo58975b())) == null) {
                return;
            }
            C20213d.this.m58395a(latLonMo58853f);
        }
    }

    /* renamed from: com.salesforce.marketingcloud.messages.d$b */
    public class b extends AbstractRunnableC20158g {
        public b(String str, Object... objArr) {
            super(str, objArr);
        }

        @Override // com.salesforce.marketingcloud.internal.AbstractRunnableC20158g
        /* renamed from: a */
        public void mo57602a() {
            LatLon latLonMo58853f;
            C20335h c20335h = C20213d.this.f69033d;
            if (c20335h == null || (latLonMo58853f = c20335h.m58985m().mo58853f(C20213d.this.f69033d.mo58975b())) == null) {
                return;
            }
            C20213d.this.m58398b(latLonMo58853f);
        }
    }

    /* renamed from: com.salesforce.marketingcloud.messages.d$c */
    public class c extends AbstractRunnableC20158g {
        public c(String str, Object... objArr) {
            super(str, objArr);
        }

        @Override // com.salesforce.marketingcloud.internal.AbstractRunnableC20158g
        /* renamed from: a */
        public void mo57602a() {
            C20213d.this.f69033d.m58987o().mo58885l();
        }
    }

    /* renamed from: com.salesforce.marketingcloud.messages.d$d */
    public class d extends AbstractRunnableC20158g {

        /* renamed from: b */
        final /* synthetic */ LatLon f69055b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str, Object[] objArr, LatLon latLon) {
            super(str, objArr);
            this.f69055b = latLon;
        }

        @Override // com.salesforce.marketingcloud.internal.AbstractRunnableC20158g
        /* renamed from: a */
        public void mo57602a() {
            try {
                C20213d c20213d = C20213d.this;
                boolean zM58397a = c20213d.m58397a(this.f69055b, c20213d.f69033d.m58987o().mo58886m(C20213d.this.f69033d.mo58975b()));
                C20213d.this.f69033d.m58985m().mo58852a(this.f69055b, C20213d.this.f69033d.mo58975b());
                if (zM58397a) {
                    C20213d.this.m58396a(this.f69055b, C20213d.f69032z);
                    C20213d.this.m58395a(this.f69055b);
                    C20213d.this.m58398b(this.f69055b);
                }
            } catch (Exception e14) {
                C20144g.m57928b(C20213d.f69028C, e14, "Unable to store last location", new Object[0]);
            }
        }
    }

    /* renamed from: com.salesforce.marketingcloud.messages.d$e */
    public class e extends AbstractRunnableC20158g {

        /* renamed from: b */
        final /* synthetic */ Region f69057b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(String str, Object[] objArr, Region region) {
            super(str, objArr);
            this.f69057b = region;
        }

        @Override // com.salesforce.marketingcloud.internal.AbstractRunnableC20158g
        /* renamed from: a */
        public void mo57602a() {
            try {
                C20213d.this.f69033d.m58987o().mo58880a(this.f69057b, C20213d.this.f69033d.mo58975b());
            } catch (Exception e14) {
                C20144g.m57928b(C20213d.f69028C, e14, "Unable to set magic region", new Object[0]);
            }
        }
    }

    /* renamed from: com.salesforce.marketingcloud.messages.d$f */
    public class f implements C20250a.b {

        /* renamed from: a */
        final /* synthetic */ Message f69059a;

        public f(Message message) {
            this.f69059a = message;
        }

        @Override // com.salesforce.marketingcloud.notifications.C20250a.b
        /* renamed from: a */
        public void mo58400a(int i14) {
            if (i14 != -1) {
                try {
                    C20157f.m58080a(this.f69059a, i14);
                    C20213d.this.f69033d.m58986n().mo58866a(this.f69059a, C20213d.this.f69033d.mo58975b());
                } catch (Exception e14) {
                    C20144g.m57928b(C20213d.f69028C, e14, "Unable to update message id with notification id.", new Object[0]);
                }
            }
        }
    }

    /* renamed from: com.salesforce.marketingcloud.messages.d$g */
    public static /* synthetic */ class g {

        /* renamed from: a */
        static final /* synthetic */ int[] f69061a;

        /* renamed from: b */
        static final /* synthetic */ int[] f69062b;

        static {
            int[] iArr = new int[EnumC20110a.values().length];
            f69062b = iArr;
            try {
                iArr[EnumC20110a.BEHAVIOR_DEVICE_BOOT_COMPLETE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f69062b[EnumC20110a.BEHAVIOR_APP_PACKAGE_REPLACED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f69062b[EnumC20110a.BEHAVIOR_DEVICE_SHUTDOWN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f69062b[EnumC20110a.BEHAVIOR_APP_FOREGROUNDED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[AbstractC20062a.a.values().length];
            f69061a = iArr2;
            try {
                iArr2[AbstractC20062a.a.f68196d.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public C20213d(@NonNull Context context, @NonNull MarketingCloudConfig marketingCloudConfig, @NonNull C20335h c20335h, @NonNull String str, @NonNull AbstractC20176f abstractC20176f, @NonNull AbstractC20257e abstractC20257e, @NonNull C20112c c20112c, @NonNull C20063b c20063b, @NonNull C20148c c20148c, @NonNull C20250a c20250a, C20163l c20163l, RegionMessageManager.RegionTransitionEventListener regionTransitionEventListener) {
        C1740b c1740b = new C1740b();
        this.f69045p = c1740b;
        this.f69046q = new AtomicBoolean(false);
        this.f69039j = context;
        this.f69033d = c20335h;
        this.f69035f = abstractC20176f;
        this.f69036g = abstractC20257e;
        this.f69040k = c20250a;
        this.f69034e = c20063b;
        this.f69041l = c20112c;
        this.f69042m = c20148c;
        this.f69038i = str;
        this.f69037h = marketingCloudConfig;
        c1740b.add(regionTransitionEventListener);
        this.f69047r = c20163l;
    }

    /* renamed from: a */
    private boolean m58379a(boolean z14) {
        if (C20109b.m57744a(C20109b.m57742a(this.f69033d.m58982j()), 32)) {
            return false;
        }
        if (!z14 && isGeofenceMessagingEnabled()) {
            C20144g.m57923a(f69028C, "Geofence messaging is already enabled", new Object[0]);
            return false;
        }
        C20215a c20215a = this.f69048s;
        if (c20215a != null && !c20215a.m58406d()) {
            C20144g.m57923a(f69028C, "Geofence messaging was not enabled due to device limitation.", new Object[0]);
            return false;
        }
        if (C20350f.m59057b(this.f69039j)) {
            return true;
        }
        m58390f();
        return false;
    }

    /* renamed from: b */
    private boolean m58383b(boolean z14) {
        if (C20109b.m57744a(C20109b.m57742a(this.f69033d.m58982j()), 64)) {
            return false;
        }
        if (!z14 && isProximityMessagingEnabled()) {
            C20144g.m57923a(f69028C, "Proximity messaging is already enabled.", new Object[0]);
            return false;
        }
        if (this.f69049t == null) {
            C20144g.m57923a(f69028C, "Proximity messaging was not enabled while configuring the SDK.  Messaging will not be enabled.", new Object[0]);
            return false;
        }
        if (Build.VERSION.SDK_INT >= 31 && this.f69037h.proximityNotificationCustomizationOptions() == null) {
            C20144g.m57923a(f69028C, "Proximity messaging configuration is not passed while configuring the SDK.  Messaging will not be enabled.", new Object[0]);
            return false;
        }
        if (!this.f69049t.m58547d() || !this.f69035f.mo58218a()) {
            C20144g.m57923a(f69028C, "Proximity messaging was not enabled due to device limitation.", new Object[0]);
            return false;
        }
        if (!C20350f.m59057b(this.f69039j)) {
            m58390f();
            return false;
        }
        if (C20350f.m59059c(this.f69039j)) {
            return true;
        }
        m58389e();
        return false;
    }

    /* renamed from: c */
    private synchronized boolean m58386c(boolean z14) {
        if (!C20346b.m58998b()) {
            C20144g.m57937e(f69028C, "GooglePlayServices Location dependency missing from build.", new Object[0]);
            return false;
        }
        if (!m58379a(z14)) {
            return false;
        }
        C20144g.m57934d(f69028C, "Enabling geofence messaging", new Object[0]);
        if (!z14) {
            this.f69033d.mo58978e().edit().putBoolean(f69029w, true).apply();
            this.f69033d.mo58978e().edit().putBoolean(f69030x, true).apply();
            this.f69050u = EnumC20342a.f69625b;
            Bundle bundle = new Bundle();
            bundle.putBoolean(RegionMessageManager.BUNDLE_KEY_MESSAGING_ENABLED, true);
            C20112c.m57754a(this.f69039j, EnumC20110a.BEHAVIOR_CUSTOMER_FENCE_MESSAGING_TOGGLED, bundle);
        }
        this.f69048s.mo58367a();
        return m58385c();
    }

    /* renamed from: d */
    private boolean m58388d(boolean z14) {
        if (!C20346b.m58997a()) {
            C20144g.m57937e(f69028C, "If you wish to use proximity messenger then you need to add the AltBeacon dependency.", new Object[0]);
            return false;
        }
        if (!m58383b(z14)) {
            return false;
        }
        C20144g.m57934d(f69028C, "Enabling proximity messaging.", new Object[0]);
        if (z14) {
            this.f69049t.mo58370c();
        } else {
            C20335h c20335h = this.f69033d;
            if (c20335h != null) {
                c20335h.mo58978e().edit().putBoolean(f69031y, true).apply();
                this.f69033d.mo58978e().edit().putBoolean(f69030x, true).apply();
            }
            this.f69051v = EnumC20342a.f69625b;
            Bundle bundle = new Bundle();
            bundle.putBoolean(RegionMessageManager.BUNDLE_KEY_MESSAGING_ENABLED, true);
            C20112c.m57754a(this.f69039j, EnumC20110a.BEHAVIOR_CUSTOMER_PROXIMITY_MESSAGING_TOGGLED, bundle);
        }
        this.f69049t.mo58367a();
        return m58385c();
    }

    /* renamed from: e */
    private void m58389e() {
        if (Build.VERSION.SDK_INT >= 31) {
            C20144g.m57923a(f69028C, "Missing %s or %s", "android.permission.BLUETOOTH_SCAN", "android.permission.BLUETOOTH_CONNECT");
        }
    }

    /* renamed from: f */
    private void m58390f() {
        C20144g.m57923a(f69028C, "Missing %s or %s", "android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_BACKGROUND_LOCATION");
    }

    /* renamed from: g */
    private void m58391g() {
        if (isGeofenceMessagingEnabled() && m58379a(true)) {
            this.f69048s.mo58370c();
        }
        if (isProximityMessagingEnabled() && m58383b(true)) {
            this.f69049t.mo58370c();
        }
    }

    /* renamed from: h */
    private void m58392h() {
        this.f69047r.m58122b().execute(new c("reset_flags", new Object[0]));
    }

    /* renamed from: i */
    private void m58393i() {
        if (isGeofenceMessagingEnabled()) {
            this.f69047r.m58122b().execute(new a("update_geofence", new Object[0]));
        }
    }

    /* renamed from: j */
    private void m58394j() {
        if (isProximityMessagingEnabled()) {
            this.f69047r.m58122b().execute(new b("update_proximity", new Object[0]));
        }
    }

    @Override // com.salesforce.marketingcloud.InterfaceC20119d
    @NonNull
    public final String componentName() {
        return f69026A;
    }

    @Override // com.salesforce.marketingcloud.InterfaceC20119d
    public final JSONObject componentState() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("geofenceMessagingEnabled", isGeofenceMessagingEnabled());
            jSONObject.put("proximityMessagingEnabled", isProximityMessagingEnabled());
            InterfaceC20337j interfaceC20337jM58987o = this.f69033d.m58987o();
            Crypto cryptoMo58975b = this.f69033d.mo58975b();
            if (interfaceC20337jM58987o != null) {
                Region regionMo58886m = interfaceC20337jM58987o.mo58886m(cryptoMo58975b);
                if (regionMo58886m != null) {
                    jSONObject.put("magic_fence", regionMo58886m);
                }
                jSONObject.put("geofence_regions", interfaceC20337jM58987o.mo58879a(1, cryptoMo58975b));
                jSONObject.put("geofence_region_messages", this.f69033d.m58986n().mo58865a(cryptoMo58975b));
                jSONObject.put("proximity_regions", interfaceC20337jM58987o.mo58879a(3, cryptoMo58975b));
                jSONObject.put("proximity_region_messages", this.f69033d.m58986n().mo58867b(cryptoMo58975b));
                jSONObject.put("boot_complete_permission", C20350f.m59055a(this.f69039j, "android.permission.RECEIVE_BOOT_COMPLETED"));
            }
            return jSONObject;
        } catch (Exception e14) {
            C20144g.m57924a(f69028C, e14, "Error creating RegionMessageManager state.", new Object[0]);
            return jSONObject;
        }
    }

    @Override // com.salesforce.marketingcloud.InterfaceC20120e
    public final synchronized void controlChannelInit(int i14) {
        try {
            if (C20109b.m57744a(i14, 32)) {
                disableGeofenceMessaging();
                this.f69048s = null;
                C20215a.m58404a(this.f69033d, this.f69035f, this.f69042m, C20109b.m57747c(i14, 32));
            } else if (this.f69048s == null && this.f69037h.geofencingEnabled()) {
                m58378a((InitializationStatus.C20051a) null, i14);
            }
            if (C20109b.m57744a(i14, 64)) {
                disableProximityMessaging();
                this.f69049t = null;
                C20244a.m58543a(this.f69033d, this.f69036g, this.f69042m, C20109b.m57747c(i14, 64));
            } else if (this.f69049t == null && this.f69037h.proximityEnabled()) {
                m58381b(null, i14);
            }
            if (C20109b.m57744a(i14, 96)) {
                this.f69035f.mo58186b((InterfaceC20173c) this);
                this.f69035f.mo58187b((InterfaceC20175e) this);
                this.f69041l.m57755a(this);
                this.f69033d.m58985m().mo58854g();
                C20063b c20063b = this.f69034e;
                AbstractC20062a.a aVar = AbstractC20062a.a.f68196d;
                c20063b.m57588e(aVar);
                this.f69034e.m57587d(aVar);
            } else {
                this.f69041l.m57756a(this, EnumSet.of(EnumC20110a.BEHAVIOR_DEVICE_BOOT_COMPLETE, EnumC20110a.BEHAVIOR_APP_PACKAGE_REPLACED, EnumC20110a.BEHAVIOR_DEVICE_SHUTDOWN, EnumC20110a.BEHAVIOR_APP_FOREGROUNDED));
                this.f69035f.mo58181a((InterfaceC20173c) this);
            }
        } catch (Throwable th4) {
            throw th4;
        }
    }

    @Override // com.salesforce.marketingcloud.messages.RegionMessageManager
    public final synchronized void disableGeofenceMessaging() {
        try {
            C20144g.m57923a(f69028C, "Disabling geofence messaging", new Object[0]);
            if (isGeofenceMessagingEnabled()) {
                C20335h c20335h = this.f69033d;
                if (c20335h != null) {
                    c20335h.mo58978e().edit().putBoolean(f69029w, false).apply();
                }
                this.f69050u = EnumC20342a.f69626c;
                Bundle bundle = new Bundle();
                bundle.putBoolean(RegionMessageManager.BUNDLE_KEY_MESSAGING_ENABLED, false);
                C20112c.m57754a(this.f69039j, EnumC20110a.BEHAVIOR_CUSTOMER_FENCE_MESSAGING_TOGGLED, bundle);
                C20215a c20215a = this.f69048s;
                if (c20215a != null) {
                    c20215a.mo58369b();
                }
            }
            m58376a();
        } catch (Throwable th4) {
            throw th4;
        }
    }

    @Override // com.salesforce.marketingcloud.messages.RegionMessageManager
    public final synchronized void disableProximityMessaging() {
        try {
            C20144g.m57923a(f69028C, "Disabling proximity messaging", new Object[0]);
            if (isProximityMessagingEnabled()) {
                C20335h c20335h = this.f69033d;
                if (c20335h != null) {
                    c20335h.mo58978e().edit().putBoolean(f69031y, false).apply();
                }
                this.f69051v = EnumC20342a.f69626c;
                Bundle bundle = new Bundle();
                bundle.putBoolean(RegionMessageManager.BUNDLE_KEY_MESSAGING_ENABLED, false);
                C20112c.m57754a(this.f69039j, EnumC20110a.BEHAVIOR_CUSTOMER_PROXIMITY_MESSAGING_TOGGLED, bundle);
                C20244a c20244a = this.f69049t;
                if (c20244a != null) {
                    c20244a.mo58369b();
                }
            }
            m58376a();
        } catch (Throwable th4) {
            throw th4;
        }
    }

    @Override // com.salesforce.marketingcloud.messages.RegionMessageManager
    @SuppressLint({"MissingPermission"})
    public final synchronized boolean enableGeofenceMessaging() {
        return m58386c(false);
    }

    @Override // com.salesforce.marketingcloud.messages.RegionMessageManager
    @SuppressLint({"MissingPermission"})
    public final synchronized boolean enableProximityMessaging() {
        return m58388d(false);
    }

    @Override // com.salesforce.marketingcloud.InterfaceC20120e
    public final synchronized void init(@NonNull InitializationStatus.C20051a c20051a, int i14) {
        try {
            m58378a(c20051a, i14);
            m58381b(c20051a, i14);
            if (this.f69048s != null || this.f69049t != null) {
                this.f69041l.m57756a(this, EnumSet.of(EnumC20110a.BEHAVIOR_DEVICE_BOOT_COMPLETE, EnumC20110a.BEHAVIOR_APP_PACKAGE_REPLACED, EnumC20110a.BEHAVIOR_DEVICE_SHUTDOWN, EnumC20110a.BEHAVIOR_APP_FOREGROUNDED));
                this.f69035f.mo58181a((InterfaceC20173c) this);
            }
        } catch (Throwable th4) {
            throw th4;
        }
    }

    @Override // com.salesforce.marketingcloud.messages.RegionMessageManager
    public final boolean isGeofenceMessagingEnabled() {
        if (C20109b.m57744a(C20109b.m57742a(this.f69033d.m58982j()), 32)) {
            return false;
        }
        if (this.f69050u == null) {
            this.f69050u = m58375a(f69029w, (EnumC20342a) null);
        }
        EnumC20342a enumC20342a = this.f69050u;
        if (enumC20342a != EnumC20342a.f69625b) {
            return enumC20342a == EnumC20342a.f69624a && this.f69037h.geofencingEnabled();
        }
        return true;
    }

    @Override // com.salesforce.marketingcloud.messages.RegionMessageManager
    public final boolean isProximityMessagingEnabled() {
        if (C20109b.m57744a(C20109b.m57742a(this.f69033d.m58982j()), 64)) {
            return false;
        }
        if (this.f69051v == null) {
            this.f69051v = m58375a(f69031y, (EnumC20342a) null);
        }
        EnumC20342a enumC20342a = this.f69051v;
        if (enumC20342a != EnumC20342a.f69625b) {
            return enumC20342a == EnumC20342a.f69624a && this.f69037h.proximityEnabled();
        }
        return true;
    }

    @Override // com.salesforce.marketingcloud.behaviors.InterfaceC20111b
    public final void onBehavior(@NonNull EnumC20110a enumC20110a, @NonNull Bundle bundle) {
        if (enumC20110a == null) {
            return;
        }
        int i14 = g.f69062b[enumC20110a.ordinal()];
        if (i14 == 1) {
            m58392h();
        } else if (i14 != 2) {
            if (i14 == 3) {
                m58392h();
                return;
            }
            if (i14 != 4) {
                return;
            }
            m58393i();
            m58394j();
            if (isGeofenceMessagingEnabled() || isProximityMessagingEnabled()) {
                C20063b c20063b = this.f69034e;
                AbstractC20062a.a aVar = AbstractC20062a.a.f68196d;
                c20063b.m57587d(aVar);
                this.f69034e.m57584b(aVar);
                return;
            }
            return;
        }
        m58391g();
    }

    @Override // com.salesforce.marketingcloud.messages.RegionMessageManager
    public final void registerGeofenceMessageResponseListener(@NonNull RegionMessageManager.GeofenceMessageResponseListener geofenceMessageResponseListener) {
        if (geofenceMessageResponseListener != null) {
            synchronized (this.f69043n) {
                this.f69043n.add(geofenceMessageResponseListener);
            }
        }
    }

    @Override // com.salesforce.marketingcloud.messages.RegionMessageManager
    public final void registerProximityMessageResponseListener(@NonNull RegionMessageManager.ProximityMessageResponseListener proximityMessageResponseListener) {
        if (proximityMessageResponseListener != null) {
            synchronized (this.f69044o) {
                this.f69044o.add(proximityMessageResponseListener);
            }
        }
    }

    @Override // com.salesforce.marketingcloud.messages.RegionMessageManager
    public final void registerRegionTransitionEventListener(@NonNull RegionMessageManager.RegionTransitionEventListener regionTransitionEventListener) {
        if (regionTransitionEventListener != null) {
            synchronized (this.f69045p) {
                this.f69045p.add(regionTransitionEventListener);
            }
        }
    }

    @Override // com.salesforce.marketingcloud.messages.RegionMessageManager
    public final void unregisterGeofenceMessageResponseListener(@NonNull RegionMessageManager.GeofenceMessageResponseListener geofenceMessageResponseListener) {
        synchronized (this.f69043n) {
            this.f69043n.remove(geofenceMessageResponseListener);
        }
    }

    @Override // com.salesforce.marketingcloud.messages.RegionMessageManager
    public final void unregisterProximityMessageResponseListener(@NonNull RegionMessageManager.ProximityMessageResponseListener proximityMessageResponseListener) {
        synchronized (this.f69044o) {
            this.f69044o.remove(proximityMessageResponseListener);
        }
    }

    @Override // com.salesforce.marketingcloud.messages.RegionMessageManager
    public final void unregisterRegionTransitionEventListener(@NonNull RegionMessageManager.RegionTransitionEventListener regionTransitionEventListener) {
        synchronized (this.f69045p) {
            this.f69045p.remove(regionTransitionEventListener);
        }
    }

    /* renamed from: a */
    private void m58376a() {
        if (isProximityMessagingEnabled() || isGeofenceMessagingEnabled()) {
            return;
        }
        this.f69034e.m57587d(AbstractC20062a.a.f68196d);
    }

    /* renamed from: b */
    private void m58380b() {
        disableProximityMessaging();
        disableGeofenceMessaging();
    }

    @SuppressLint({"MissingPermission"})
    /* renamed from: c */
    private boolean m58385c() {
        if (this.f69048s == null && this.f69049t == null) {
            return false;
        }
        if (this.f69046q.compareAndSet(false, true)) {
            try {
                this.f69035f.mo58182a((InterfaceC20175e) this);
            } catch (Exception e14) {
                C20144g.m57928b(f69028C, e14, "Unable to request location update", new Object[0]);
                m58380b();
                return false;
            }
        }
        this.f69034e.m57584b(AbstractC20062a.a.f68196d);
        return true;
    }

    /* renamed from: d */
    public boolean m58399d() {
        C20335h c20335h;
        return (isProximityMessagingEnabled() || isGeofenceMessagingEnabled()) && (c20335h = this.f69033d) != null && c20335h.mo58978e().getBoolean(f69030x, false);
    }

    /* renamed from: a */
    private EnumC20342a m58375a(String str, EnumC20342a enumC20342a) {
        return enumC20342a == null ? this.f69033d.mo58978e().getBoolean(str, false) ? EnumC20342a.f69625b : EnumC20342a.f69626c : enumC20342a;
    }

    /* renamed from: b */
    private void m58381b(InitializationStatus.C20051a c20051a, int i14) {
        if (C20109b.m57744a(i14, 64)) {
            return;
        }
        this.f69049t = new C20244a(this.f69033d, this.f69036g, this.f69042m, this.f69047r, this);
        this.f69034e.m57580a(this, AbstractC20062a.a.f68196d);
        if (isProximityMessagingEnabled()) {
            if (!m58388d(true)) {
                disableProximityMessaging();
            }
            if (c20051a != null) {
                c20051a.m57522c(true ^ C20350f.m59057b(this.f69039j));
            }
        }
    }

    @NonNull
    /* renamed from: c */
    private static C20172b m58384c(Region region) {
        return new C20172b(region.m58355id(), region.radius() * f69027B, region.center().latitude(), region.center().longitude(), 2);
    }

    /* renamed from: d */
    private void m58387d(Region region) {
        this.f69047r.m58122b().execute(new e("storing_fence", new Object[0], region));
    }

    /* renamed from: a */
    private void m58378a(InitializationStatus.C20051a c20051a, int i14) {
        if (C20109b.m57744a(i14, 32)) {
            return;
        }
        this.f69048s = new C20215a(this.f69033d, this.f69035f, this.f69042m, this.f69047r, this);
        this.f69034e.m57580a(this, AbstractC20062a.a.f68196d);
        if (isGeofenceMessagingEnabled()) {
            if (!m58386c(true)) {
                disableGeofenceMessaging();
            }
            if (c20051a != null) {
                c20051a.m57522c(true ^ C20350f.m59057b(this.f69039j));
            }
        }
    }

    /* renamed from: b */
    private void m58382b(MessageResponse messageResponse) {
        if (messageResponse instanceof GeofenceMessageResponse) {
            synchronized (this.f69043n) {
                if (!this.f69043n.isEmpty()) {
                    for (RegionMessageManager.GeofenceMessageResponseListener geofenceMessageResponseListener : this.f69043n) {
                        if (geofenceMessageResponseListener != null) {
                            try {
                                geofenceMessageResponseListener.onGeofenceMessageResponse((GeofenceMessageResponse) messageResponse);
                            } catch (Exception e14) {
                                C20144g.m57928b(f69028C, e14, "%s threw an exception while processing the geofence response", geofenceMessageResponseListener.getClass().getName());
                            }
                        }
                    }
                }
            }
            return;
        }
        if (messageResponse instanceof ProximityMessageResponse) {
            synchronized (this.f69044o) {
                if (!this.f69044o.isEmpty()) {
                    for (RegionMessageManager.ProximityMessageResponseListener proximityMessageResponseListener : this.f69044o) {
                        if (proximityMessageResponseListener != null) {
                            try {
                                proximityMessageResponseListener.onProximityMessageResponse((ProximityMessageResponse) messageResponse);
                            } catch (Exception e15) {
                                C20144g.m57928b(f69028C, e15, "%s threw an exception while processing the proximity response", proximityMessageResponseListener.getClass().getName());
                            }
                        }
                    }
                }
            }
        }
    }

    /* renamed from: a */
    private void m58377a(int i14, Region region) {
        synchronized (this.f69045p) {
            if (!this.f69045p.isEmpty()) {
                for (RegionMessageManager.RegionTransitionEventListener regionTransitionEventListener : this.f69045p) {
                    if (regionTransitionEventListener != null) {
                        try {
                            regionTransitionEventListener.onTransitionEvent(i14, region);
                        } catch (Exception e14) {
                            C20144g.m57928b(f69028C, e14, "%s threw an exception while processing the region (%s) transition (%d)", regionTransitionEventListener.getClass().getName(), region.m58355id(), Integer.valueOf(i14));
                        }
                    }
                }
            }
        }
    }

    @Override // com.salesforce.marketingcloud.messages.InterfaceC20212c.a
    /* renamed from: b */
    public void mo58373b(Region region) {
        m58377a(1, region);
    }

    @Override // com.salesforce.marketingcloud.alarms.C20063b.b
    /* renamed from: a */
    public final void mo57589a(@NonNull AbstractC20062a.a aVar) {
        if (g.f69061a[aVar.ordinal()] != 1) {
            return;
        }
        m58393i();
        m58394j();
        if (isGeofenceMessagingEnabled() || isProximityMessagingEnabled()) {
            this.f69034e.m57584b(AbstractC20062a.a.f68196d);
        }
    }

    /* renamed from: b */
    public void m58398b(LatLon latLon) {
        C20244a c20244a;
        if (!isProximityMessagingEnabled() || (c20244a = this.f69049t) == null || latLon == null) {
            C20144g.m57923a(f69028C, "Tried to update proximity messages, but was not enabled.", new Object[0]);
        } else {
            c20244a.mo58368a(latLon, this.f69038i, this.f69037h, this);
        }
    }

    @Override // com.salesforce.marketingcloud.location.InterfaceC20175e
    /* renamed from: a */
    public void mo58210a(Location location) {
        this.f69046q.set(false);
        if (location == null) {
            return;
        }
        try {
            this.f69047r.m58122b().execute(new d("store_latlon", new Object[0], new LatLon(location.getLatitude(), location.getLongitude())));
        } catch (Exception e14) {
            C20144g.m57928b(f69028C, e14, "Unable to make geofence message request after location update", new Object[0]);
        }
    }

    @Override // com.salesforce.marketingcloud.messages.InterfaceC20212c.b
    /* renamed from: a */
    public final void mo58374a(MessageResponse messageResponse) {
        if (messageResponse == null) {
            return;
        }
        m58382b(messageResponse);
        try {
            Region regionM58107a = C20161j.m58107a(messageResponse.getRefreshCenter(), messageResponse.getRefreshRadius());
            m58387d(regionM58107a);
            this.f69035f.mo58184a(m58384c(regionM58107a));
        } catch (Exception e14) {
            C20144g.m57928b(f69028C, e14, "Failed to updated radius for magic region.", new Object[0]);
        }
    }

    @Override // com.salesforce.marketingcloud.location.InterfaceC20173c
    /* renamed from: a */
    public final void mo58200a(int i14, String str) {
        C20144g.m57923a(f69028C, "Region error %d - %s", Integer.valueOf(i14), str);
    }

    @Override // com.salesforce.marketingcloud.location.InterfaceC20173c
    @SuppressLint({"MissingPermission"})
    /* renamed from: a */
    public final void mo58201a(@NonNull String str, int i14, Location location) {
        if (i14 == 2 && Region.MAGIC_REGION_ID.equals(str)) {
            String str2 = f69028C;
            C20144g.m57934d(str2, "MagicRegion exited", new Object[0]);
            if (!C20350f.m59057b(this.f69039j)) {
                C20144g.m57923a(str2, "MagicRegion exited, but was missing location permission.", new Object[0]);
                m58380b();
            } else if (location != null) {
                mo58210a(location);
            } else {
                this.f69035f.mo58182a((InterfaceC20175e) this);
            }
        }
    }

    @Override // com.salesforce.marketingcloud.messages.InterfaceC20212c.a
    /* renamed from: a */
    public void mo58371a(Region region) {
        m58377a(2, region);
    }

    /* renamed from: a */
    public void m58396a(LatLon latLon, int i14) {
        if (C20350f.m59057b(this.f69039j)) {
            Region regionM58107a = C20161j.m58107a(latLon, i14);
            m58387d(regionM58107a);
            this.f69035f.mo58184a(m58384c(regionM58107a));
        }
    }

    /* renamed from: a */
    public boolean m58397a(@NonNull LatLon latLon, Region region) {
        boolean z14 = true;
        if (region != null) {
            try {
                float[] fArr = {0.0f, 0.0f, 0.0f, 0.0f};
                Location.distanceBetween(latLon.latitude(), latLon.longitude(), region.center().latitude(), region.center().longitude(), fArr);
                if (!m58399d()) {
                    if (fArr[0] <= region.radius() * f69027B) {
                        z14 = false;
                    }
                }
            } catch (Exception unused) {
                C20144g.m57927b(f69028C, "An error occurred while calculating distance between last known location and the current location.", new Object[0]);
            }
        }
        C20335h c20335h = this.f69033d;
        if (c20335h != null) {
            c20335h.mo58978e().edit().remove(f69030x).apply();
        }
        return z14;
    }

    @Override // com.salesforce.marketingcloud.messages.InterfaceC20212c.a
    /* renamed from: a */
    public final void mo58372a(Region region, Message message) {
        if (region == null || message == null) {
            return;
        }
        C20144g.m57934d(f69028C, "showMessage(%s, %s)", region.m58355id(), message.m58349id());
        NotificationMessage notificationMessageM58099a = C20159h.m58099a(message, region);
        if (notificationMessageM58099a == null || !C20211b.m58366c(message)) {
            return;
        }
        try {
            C20211b.m58362a(message, this.f69033d);
            this.f69040k.m58585a(notificationMessageM58099a, new f(message));
        } catch (Exception e14) {
            C20144g.m57928b(f69028C, e14, "Failed to show message", new Object[0]);
        }
    }

    /* renamed from: a */
    public void m58395a(LatLon latLon) {
        C20215a c20215a;
        if (!isGeofenceMessagingEnabled() || (c20215a = this.f69048s) == null || latLon == null) {
            C20144g.m57923a(f69028C, "Tried to update geofence messages, but was not enabled.", new Object[0]);
        } else {
            c20215a.mo58368a(latLon, this.f69038i, this.f69037h, this);
        }
    }

    @Override // com.salesforce.marketingcloud.InterfaceC20119d
    public void tearDown(boolean z14) {
    }
}
