package com.salesforce.marketingcloud.analytics;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.salesforce.marketingcloud.C20109b;
import com.salesforce.marketingcloud.C20144g;
import com.salesforce.marketingcloud.InitializationStatus;
import com.salesforce.marketingcloud.InterfaceC20120e;
import com.salesforce.marketingcloud.MarketingCloudConfig;
import com.salesforce.marketingcloud.alarms.AbstractC20062a;
import com.salesforce.marketingcloud.alarms.C20063b;
import com.salesforce.marketingcloud.analytics.InterfaceC20089l;
import com.salesforce.marketingcloud.analytics.etanalytics.C20079a;
import com.salesforce.marketingcloud.analytics.etanalytics.C20080b;
import com.salesforce.marketingcloud.analytics.etanalytics.C20081c;
import com.salesforce.marketingcloud.analytics.piwama.C20100i;
import com.salesforce.marketingcloud.analytics.stats.C20106c;
import com.salesforce.marketingcloud.behaviors.C20112c;
import com.salesforce.marketingcloud.behaviors.EnumC20110a;
import com.salesforce.marketingcloud.behaviors.InterfaceC20111b;
import com.salesforce.marketingcloud.http.C20148c;
import com.salesforce.marketingcloud.internal.AbstractRunnableC20158g;
import com.salesforce.marketingcloud.internal.C20163l;
import com.salesforce.marketingcloud.messages.Region;
import com.salesforce.marketingcloud.messages.RegionMessageManager;
import com.salesforce.marketingcloud.messages.iam.C20236j;
import com.salesforce.marketingcloud.messages.iam.InAppMessage;
import com.salesforce.marketingcloud.messages.inbox.InboxMessage;
import com.salesforce.marketingcloud.notifications.NotificationMessage;
import com.salesforce.marketingcloud.sfmcsdk.components.events.Event;
import com.salesforce.marketingcloud.storage.C20335h;
import com.salesforce.marketingcloud.toggles.EnumC20342a;
import com.salesforce.marketingcloud.util.C20351g;
import java.util.EnumSet;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

@SuppressLint({"UnknownNullness"})
/* renamed from: com.salesforce.marketingcloud.analytics.h */
/* loaded from: classes11.dex */
public final class C20085h implements InterfaceC20120e, InterfaceC20111b, InterfaceC20087j, RegionMessageManager.RegionTransitionEventListener, AnalyticsManager, InterfaceC20084g, InterfaceC20083f, InterfaceC20090m, InterfaceC20091n, InterfaceC20089l {

    /* renamed from: s */
    private static final String f68296s = "ETAnalyticsEnabled";

    /* renamed from: t */
    private static final String f68297t = "PIAnalyticsEnabled";

    /* renamed from: u */
    private static final Object f68298u = new Object();

    /* renamed from: d */
    private final C20112c f68299d;

    /* renamed from: e */
    private final EnumSet<EnumC20110a> f68300e;

    /* renamed from: f */
    final C20335h f68301f;

    /* renamed from: g */
    private final C20148c f68302g;

    /* renamed from: h */
    private final String f68303h;

    /* renamed from: i */
    private final MarketingCloudConfig f68304i;

    /* renamed from: j */
    private final C20063b f68305j;

    /* renamed from: k */
    private C20081c f68306k;

    /* renamed from: l */
    C20080b f68307l;

    /* renamed from: m */
    C20079a f68308m;

    /* renamed from: n */
    C20100i f68309n;

    /* renamed from: o */
    C20106c f68310o;

    /* renamed from: p */
    private C20163l f68311p;

    /* renamed from: q */
    private EnumC20342a f68312q;

    /* renamed from: r */
    private EnumC20342a f68313r;

    /* renamed from: com.salesforce.marketingcloud.analytics.h$a */
    public class a extends AbstractRunnableC20158g {

        /* renamed from: b */
        final /* synthetic */ InboxMessage f68314b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, Object[] objArr, InboxMessage inboxMessage) {
            super(str, objArr);
            this.f68314b = inboxMessage;
        }

        @Override // com.salesforce.marketingcloud.internal.AbstractRunnableC20158g
        /* renamed from: a */
        public void mo57602a() {
            if (this.f68314b == null || !C20085h.this.f68301f.m58984l().mo58842e(this.f68314b.m58519id())) {
                C20144g.m57937e(AnalyticsManager.TAG, "InboxMessage is a Legacy message, null or unknown.  Call to trackInboxOpenEvent() ignored.", new Object[0]);
                return;
            }
            C20079a c20079a = C20085h.this.f68308m;
            if (c20079a != null) {
                c20079a.trackInboxOpenEvent(this.f68314b);
            }
            C20080b c20080b = C20085h.this.f68307l;
            if (c20080b != null) {
                c20080b.trackInboxOpenEvent(this.f68314b);
            }
            C20100i c20100i = C20085h.this.f68309n;
            if (c20100i != null) {
                c20100i.trackInboxOpenEvent(this.f68314b);
            }
            C20106c c20106c = C20085h.this.f68310o;
            if (c20106c != null) {
                c20106c.trackInboxOpenEvent(this.f68314b);
            }
        }
    }

    /* renamed from: com.salesforce.marketingcloud.analytics.h$b */
    public static /* synthetic */ class b {

        /* renamed from: a */
        static final /* synthetic */ int[] f68316a;

        static {
            int[] iArr = new int[EnumC20110a.values().length];
            f68316a = iArr;
            try {
                iArr[EnumC20110a.BEHAVIOR_APP_BACKGROUNDED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f68316a[EnumC20110a.BEHAVIOR_APP_FOREGROUNDED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f68316a[EnumC20110a.BEHAVIOR_DEVICE_SHUTDOWN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f68316a[EnumC20110a.BEHAVIOR_DEVICE_BOOT_COMPLETE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public C20085h(@NonNull MarketingCloudConfig marketingCloudConfig, @NonNull C20335h c20335h, @NonNull String str, @NonNull C20063b c20063b, @NonNull C20112c c20112c, @NonNull C20148c c20148c, C20079a c20079a, C20080b c20080b, C20100i c20100i, C20163l c20163l, C20106c c20106c, C20081c c20081c) {
        this(marketingCloudConfig, c20335h, str, c20063b, c20112c, c20148c, c20163l);
        this.f68308m = c20079a;
        this.f68307l = c20080b;
        this.f68309n = c20100i;
        this.f68310o = c20106c;
        this.f68306k = c20081c;
    }

    /* renamed from: a */
    private void m57660a(Bundle bundle) {
        long j14 = bundle.getLong("timestamp", 0L);
        C20079a c20079a = this.f68308m;
        if (c20079a != null) {
            c20079a.mo57644a(j14);
        }
        C20080b c20080b = this.f68307l;
        if (c20080b != null) {
            c20080b.mo57644a(j14);
        }
        C20100i c20100i = this.f68309n;
        if (c20100i != null) {
            c20100i.mo57644a(j14);
            this.f68309n.m57695c();
        }
        C20106c c20106c = this.f68310o;
        if (c20106c != null) {
            c20106c.mo57644a(j14);
            this.f68310o.m57714a();
        }
        C20081c c20081c = this.f68306k;
        if (c20081c != null) {
            c20081c.m57651a();
        }
    }

    /* renamed from: b */
    private void m57662b(Bundle bundle) {
        long j14 = bundle.getLong("timestamp", System.currentTimeMillis());
        C20081c c20081c = this.f68306k;
        if (c20081c != null) {
            c20081c.m57651a();
        }
        C20079a c20079a = this.f68308m;
        if (c20079a != null) {
            c20079a.mo57647b(j14);
        }
        C20080b c20080b = this.f68307l;
        if (c20080b != null) {
            c20080b.mo57647b(j14);
        }
        C20100i c20100i = this.f68309n;
        if (c20100i != null) {
            c20100i.m57695c();
            this.f68309n.mo57647b(j14);
        }
        C20106c c20106c = this.f68310o;
        if (c20106c != null) {
            c20106c.m57714a();
            this.f68310o.mo57647b(j14);
        }
    }

    /* renamed from: c */
    private void m57663c(Bundle bundle) {
        long j14 = bundle.getLong("timestamp", 0L);
        C20079a c20079a = this.f68308m;
        if (c20079a != null) {
            c20079a.mo57649c(j14);
        }
        C20080b c20080b = this.f68307l;
        if (c20080b != null) {
            c20080b.mo57649c(j14);
        }
        C20100i c20100i = this.f68309n;
        if (c20100i != null) {
            c20100i.mo57649c(j14);
        }
        C20106c c20106c = this.f68310o;
        if (c20106c != null) {
            c20106c.mo57649c(j14);
        }
    }

    @Override // com.salesforce.marketingcloud.analytics.AnalyticsManager
    public boolean areAnalyticsEnabled() {
        if (C20109b.m57744a(C20109b.m57742a(this.f68301f.m58982j()), 256)) {
            return false;
        }
        if (this.f68312q == null) {
            this.f68312q = m57659a(f68296s, (EnumC20342a) null);
        }
        EnumC20342a enumC20342a = this.f68312q;
        if (enumC20342a != EnumC20342a.f69625b) {
            return enumC20342a == EnumC20342a.f69624a && this.f68304i.analyticsEnabled();
        }
        return true;
    }

    @Override // com.salesforce.marketingcloud.analytics.AnalyticsManager
    public boolean arePiAnalyticsEnabled() {
        if (C20109b.m57744a(C20109b.m57742a(this.f68301f.m58982j()), 512)) {
            return false;
        }
        if (this.f68313r == null) {
            this.f68313r = m57659a(f68297t, (EnumC20342a) null);
        }
        EnumC20342a enumC20342a = this.f68313r;
        if (enumC20342a != EnumC20342a.f69625b) {
            return enumC20342a == EnumC20342a.f69624a && this.f68304i.piAnalyticsEnabled();
        }
        return true;
    }

    @Override // com.salesforce.marketingcloud.InterfaceC20119d
    public String componentName() {
        return "AnalyticsManager";
    }

    @Override // com.salesforce.marketingcloud.InterfaceC20119d
    public JSONObject componentState() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("bet_analytics", this.f68308m != null);
            jSONObject.put("et_analytics", this.f68307l != null);
            jSONObject.put("pi_analytics", this.f68309n != null);
            jSONObject.put("device_stats", this.f68310o != null);
            C20100i c20100i = this.f68309n;
            if (c20100i != null) {
                jSONObject.put("predictive_intelligence_identifier", c20100i.getPiIdentifier());
            }
            jSONObject.put("analyticsEnabled", areAnalyticsEnabled());
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    @Override // com.salesforce.marketingcloud.InterfaceC20120e
    public void controlChannelInit(int i14) {
        boolean zM57744a = C20109b.m57744a(i14, 256);
        if (C20109b.m57744a(i14, 2048)) {
            C20079a c20079a = this.f68308m;
            if (c20079a != null) {
                c20079a.mo57638a(false);
                this.f68308m = null;
            }
            C20079a.m57635a(this.f68301f, this.f68311p, C20109b.m57747c(i14, 2048));
            C20106c c20106c = this.f68310o;
            if (c20106c != null) {
                c20106c.mo57638a(false);
                this.f68310o = null;
            }
            C20106c.m57712a(this.f68301f, C20109b.m57747c(i14, 2048));
        } else {
            this.f68308m = new C20079a(this.f68301f, this.f68311p);
            MarketingCloudConfig marketingCloudConfig = this.f68304i;
            this.f68310o = new C20106c(marketingCloudConfig, this.f68303h, marketingCloudConfig.analyticsEnabled() && !zM57744a, this.f68301f, this.f68302g, this.f68305j, this.f68311p);
        }
        if (zM57744a) {
            C20080b c20080b = this.f68307l;
            if (c20080b != null) {
                c20080b.mo57638a(false);
                this.f68307l = null;
            }
            C20080b.m57642a(this.f68301f, this.f68311p, C20109b.m57747c(i14, 256));
        } else if (this.f68307l == null && this.f68304i.analyticsEnabled()) {
            this.f68307l = new C20080b(this.f68301f, this.f68311p);
        }
        if (C20109b.m57744a(i14, 512)) {
            C20100i c20100i = this.f68309n;
            if (c20100i != null) {
                c20100i.mo57638a(false);
                this.f68309n = null;
            }
            C20100i.m57688a(this.f68301f, this.f68302g, this.f68311p, C20109b.m57747c(i14, 512));
        } else if (this.f68309n == null && this.f68304i.piAnalyticsEnabled()) {
            this.f68309n = new C20100i(this.f68304i, this.f68301f, this.f68302g, this.f68311p);
        }
        if (this.f68308m != null || this.f68307l != null) {
            if (this.f68306k == null) {
                this.f68306k = new C20081c(this.f68304i, this.f68303h, this.f68301f, this.f68302g, this.f68305j, this.f68311p);
            }
        } else {
            this.f68305j.m57587d(AbstractC20062a.a.f68195c);
            C20081c c20081c = this.f68306k;
            if (c20081c != null) {
                c20081c.m57653b();
                this.f68306k = null;
            }
        }
    }

    @Override // com.salesforce.marketingcloud.analytics.AnalyticsManager
    public void disableAnalytics() {
        synchronized (f68298u) {
            try {
                this.f68312q = EnumC20342a.f69626c;
                this.f68301f.mo58978e().edit().putString(f68296s, this.f68312q.name()).apply();
                C20080b c20080b = this.f68307l;
                if (c20080b != null) {
                    c20080b.mo57638a(true);
                    this.f68307l = null;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    @Override // com.salesforce.marketingcloud.analytics.AnalyticsManager
    public void disablePiAnalytics() {
        synchronized (f68298u) {
            try {
                this.f68313r = EnumC20342a.f69626c;
                this.f68301f.mo58978e().edit().putString(f68297t, this.f68313r.name()).apply();
                C20144g.m57923a(AnalyticsManager.TAG, "Pi Analytics runtime toggle set to " + this.f68313r.name(), new Object[0]);
                C20100i c20100i = this.f68309n;
                if (c20100i != null) {
                    c20100i.mo57638a(true);
                    this.f68309n = null;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    @Override // com.salesforce.marketingcloud.analytics.AnalyticsManager
    public void enableAnalytics() {
        synchronized (f68298u) {
            try {
                if (!C20109b.m57744a(C20109b.m57742a(this.f68301f.m58982j()), 256)) {
                    this.f68312q = EnumC20342a.f69625b;
                    this.f68301f.mo58978e().edit().putString(f68296s, this.f68312q.name()).apply();
                    this.f68307l = new C20080b(this.f68301f, this.f68311p);
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    @Override // com.salesforce.marketingcloud.analytics.AnalyticsManager
    public void enablePiAnalytics() {
        synchronized (f68298u) {
            try {
                if (!C20109b.m57744a(C20109b.m57742a(this.f68301f.m58982j()), 512)) {
                    this.f68313r = EnumC20342a.f69625b;
                    this.f68301f.mo58978e().edit().putString(f68297t, this.f68313r.name()).apply();
                    C20144g.m57923a(AnalyticsManager.TAG, "Pi Analytics runtime toggle set to " + this.f68313r.name(), new Object[0]);
                    this.f68309n = new C20100i(this.f68304i, this.f68301f, this.f68302g, this.f68311p);
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    @Override // com.salesforce.marketingcloud.analytics.AnalyticsManager
    public String getPiIdentifier() {
        C20100i c20100i = this.f68309n;
        if (c20100i != null) {
            return c20100i.getPiIdentifier();
        }
        return null;
    }

    @Override // com.salesforce.marketingcloud.InterfaceC20120e
    public void init(@NonNull InitializationStatus.C20051a c20051a, int i14) {
        boolean zM57668a = m57668a(i14, m57659a(f68296s, this.f68312q));
        if (C20109b.m57746b(i14, 2048)) {
            this.f68308m = new C20079a(this.f68301f, this.f68311p);
            this.f68310o = new C20106c(this.f68304i, this.f68303h, zM57668a, this.f68301f, this.f68302g, this.f68305j, this.f68311p);
        }
        m57661b(i14, m57659a(f68297t, this.f68313r));
        if (this.f68308m != null || this.f68307l != null) {
            this.f68306k = new C20081c(this.f68304i, this.f68303h, this.f68301f, this.f68302g, this.f68305j, this.f68311p);
        }
        this.f68299d.m57756a(this, this.f68300e);
    }

    @Override // com.salesforce.marketingcloud.behaviors.InterfaceC20111b
    public void onBehavior(@NonNull EnumC20110a enumC20110a, @NonNull Bundle bundle) {
        int i14 = b.f68316a[enumC20110a.ordinal()];
        if (i14 == 1) {
            m57660a(bundle);
            return;
        }
        if (i14 == 2) {
            m57662b(bundle);
        } else if (i14 == 3 || i14 == 4) {
            m57663c(bundle);
        }
    }

    @Override // com.salesforce.marketingcloud.messages.RegionMessageManager.RegionTransitionEventListener
    public void onTransitionEvent(int i14, @NonNull Region region) {
        if (i14 == 1) {
            C20079a c20079a = this.f68308m;
            if (c20079a != null) {
                c20079a.mo57645a(region);
            }
            C20080b c20080b = this.f68307l;
            if (c20080b != null) {
                c20080b.mo57645a(region);
            }
            C20100i c20100i = this.f68309n;
            if (c20100i != null) {
                c20100i.mo57645a(region);
            }
            C20106c c20106c = this.f68310o;
            if (c20106c != null) {
                c20106c.mo57645a(region);
                return;
            }
            return;
        }
        if (i14 != 2) {
            return;
        }
        C20079a c20079a2 = this.f68308m;
        if (c20079a2 != null) {
            c20079a2.mo57648b(region);
        }
        C20080b c20080b2 = this.f68307l;
        if (c20080b2 != null) {
            c20080b2.mo57648b(region);
        }
        C20100i c20100i2 = this.f68309n;
        if (c20100i2 != null) {
            c20100i2.mo57648b(region);
        }
        C20106c c20106c2 = this.f68310o;
        if (c20106c2 != null) {
            c20106c2.mo57648b(region);
        }
    }

    @Override // com.salesforce.marketingcloud.analytics.AnalyticsManager
    public void setPiIdentifier(String str) {
        if (str != null && TextUtils.getTrimmedLength(str) == 0) {
            C20144g.m57937e(AnalyticsManager.TAG, "Call to setPiIdentifier() ignored. Predictive Intelligence Identifier contained only whitespace.", new Object[0]);
            return;
        }
        C20100i c20100i = this.f68309n;
        if (c20100i != null) {
            c20100i.setPiIdentifier(str);
        }
    }

    @Override // com.salesforce.marketingcloud.InterfaceC20119d
    public void tearDown(boolean z14) {
        this.f68299d.m57755a(this);
        C20079a c20079a = this.f68308m;
        if (c20079a != null) {
            c20079a.mo57638a(z14);
            this.f68308m = null;
        }
        C20080b c20080b = this.f68307l;
        if (c20080b != null) {
            c20080b.mo57638a(z14);
            this.f68307l = null;
        }
        C20081c c20081c = this.f68306k;
        if (c20081c != null) {
            c20081c.m57653b();
            this.f68306k = null;
        }
        C20106c c20106c = this.f68310o;
        if (c20106c != null) {
            c20106c.mo57638a(z14);
            this.f68310o = null;
        }
        C20100i c20100i = this.f68309n;
        if (c20100i != null) {
            c20100i.mo57638a(z14);
            this.f68309n = null;
        }
    }

    @Override // com.salesforce.marketingcloud.analytics.AnalyticsManager
    public void trackCartContents(@NonNull PiCart piCart) {
        if (piCart == null) {
            C20144g.m57937e(AnalyticsManager.TAG, "PiCart may not be null.  We could not complete your trackCartContents() request.", new Object[0]);
            return;
        }
        C20079a c20079a = this.f68308m;
        if (c20079a != null) {
            c20079a.trackCartContents(piCart);
        }
        C20080b c20080b = this.f68307l;
        if (c20080b != null) {
            c20080b.trackCartContents(piCart);
        }
        C20100i c20100i = this.f68309n;
        if (c20100i != null) {
            c20100i.trackCartContents(piCart);
        }
        C20106c c20106c = this.f68310o;
        if (c20106c != null) {
            c20106c.trackCartContents(piCart);
        }
    }

    @Override // com.salesforce.marketingcloud.analytics.AnalyticsManager
    public void trackCartConversion(@NonNull PiOrder piOrder) {
        if (piOrder == null) {
            C20144g.m57937e(AnalyticsManager.TAG, "PiOrder may not be null.  We could not complete your trackCartConversion() request.", new Object[0]);
            return;
        }
        C20079a c20079a = this.f68308m;
        if (c20079a != null) {
            c20079a.trackCartConversion(piOrder);
        }
        C20080b c20080b = this.f68307l;
        if (c20080b != null) {
            c20080b.trackCartConversion(piOrder);
        }
        C20100i c20100i = this.f68309n;
        if (c20100i != null) {
            c20100i.trackCartConversion(piOrder);
        }
        C20106c c20106c = this.f68310o;
        if (c20106c != null) {
            c20106c.trackCartConversion(piOrder);
        }
    }

    @Override // com.salesforce.marketingcloud.analytics.AnalyticsManager
    public void trackInboxOpenEvent(@NonNull InboxMessage inboxMessage) {
        this.f68311p.m58122b().execute(new a("track_inbox_open", new Object[0], inboxMessage));
    }

    @Override // com.salesforce.marketingcloud.analytics.AnalyticsManager
    public void trackPageView(@NonNull String str) {
        trackPageView(str, null, null, null);
    }

    public C20085h(@NonNull MarketingCloudConfig marketingCloudConfig, @NonNull C20335h c20335h, @NonNull String str, @NonNull C20063b c20063b, @NonNull C20112c c20112c, @NonNull C20148c c20148c, @NonNull C20163l c20163l) {
        this.f68300e = EnumSet.of(EnumC20110a.BEHAVIOR_APP_BACKGROUNDED, EnumC20110a.BEHAVIOR_APP_FOREGROUNDED, EnumC20110a.BEHAVIOR_DEVICE_SHUTDOWN, EnumC20110a.BEHAVIOR_DEVICE_BOOT_COMPLETE);
        this.f68301f = (C20335h) C20351g.m59061a(c20335h, "MCStorage may not be null.");
        this.f68299d = (C20112c) C20351g.m59061a(c20112c, "BehaviorManager may not be null.");
        this.f68302g = c20148c;
        this.f68303h = str;
        this.f68304i = marketingCloudConfig;
        this.f68305j = c20063b;
        this.f68311p = c20163l;
    }

    /* renamed from: b */
    private void m57661b(int i14, EnumC20342a enumC20342a) {
        if (C20109b.m57744a(i14, 512)) {
            return;
        }
        this.f68313r = enumC20342a;
        if (enumC20342a == EnumC20342a.f69625b || (this.f68304i.piAnalyticsEnabled() && enumC20342a == EnumC20342a.f69624a)) {
            this.f68309n = new C20100i(this.f68304i, this.f68301f, this.f68302g, this.f68311p);
        }
    }

    /* renamed from: a */
    public boolean m57668a(int i14, EnumC20342a enumC20342a) {
        boolean z14 = false;
        if (C20109b.m57744a(i14, 256)) {
            return false;
        }
        this.f68312q = enumC20342a;
        if (enumC20342a == EnumC20342a.f69625b || (this.f68304i.analyticsEnabled() && enumC20342a == EnumC20342a.f69624a)) {
            z14 = true;
        }
        if (z14) {
            this.f68307l = new C20080b(this.f68301f, this.f68311p);
        }
        return z14;
    }

    @Override // com.salesforce.marketingcloud.analytics.AnalyticsManager
    public void trackPageView(@NonNull String str, String str2) {
        trackPageView(str, str2, null, null);
    }

    /* renamed from: a */
    private EnumC20342a m57659a(String str, EnumC20342a enumC20342a) {
        if (enumC20342a != null) {
            return enumC20342a;
        }
        String string = this.f68301f.mo58978e().getString(str, null);
        return string == null ? EnumC20342a.f69624a : EnumC20342a.valueOf(string);
    }

    @Override // com.salesforce.marketingcloud.analytics.InterfaceC20083f
    /* renamed from: b */
    public void mo57658b(@NonNull InAppMessage inAppMessage) {
        if (inAppMessage == null) {
            C20144g.m57937e(AnalyticsManager.TAG, "InAppMessage is null.  Call to onInAppMessageDownloaded() ignored.", new Object[0]);
            return;
        }
        C20079a c20079a = this.f68308m;
        if (c20079a != null) {
            c20079a.mo57658b(inAppMessage);
        }
        C20080b c20080b = this.f68307l;
        if (c20080b != null) {
            c20080b.mo57658b(inAppMessage);
        }
        C20100i c20100i = this.f68309n;
        if (c20100i != null) {
            c20100i.mo57658b(inAppMessage);
        }
        C20106c c20106c = this.f68310o;
        if (c20106c != null) {
            c20106c.mo57658b(inAppMessage);
        }
    }

    @Override // com.salesforce.marketingcloud.analytics.AnalyticsManager
    public void trackPageView(@NonNull String str, String str2, String str3) {
        trackPageView(str, str2, str3, null);
    }

    @Override // com.salesforce.marketingcloud.analytics.InterfaceC20091n
    /* renamed from: a */
    public void mo57664a(@NonNull C20078e c20078e, @NonNull Event... eventArr) {
        C20079a c20079a = this.f68308m;
        if (c20079a != null) {
            c20079a.mo57664a(c20078e, eventArr);
        }
        C20080b c20080b = this.f68307l;
        if (c20080b != null) {
            c20080b.mo57664a(c20078e, eventArr);
        }
        C20100i c20100i = this.f68309n;
        if (c20100i != null) {
            c20100i.mo57664a(c20078e, eventArr);
        }
        C20106c c20106c = this.f68310o;
        if (c20106c != null) {
            c20106c.mo57664a(c20078e, eventArr);
        }
    }

    @Override // com.salesforce.marketingcloud.analytics.InterfaceC20090m
    /* renamed from: b */
    public void mo57669b(@NonNull JSONObject jSONObject) {
        if (jSONObject == null || jSONObject.length() <= 0) {
            C20144g.m57937e(AnalyticsManager.TAG, "Information not valid. Call to onSyncGateTimeOutEvent() ignored", new Object[0]);
            return;
        }
        C20079a c20079a = this.f68308m;
        if (c20079a != null) {
            c20079a.mo57669b(jSONObject);
        }
        C20080b c20080b = this.f68307l;
        if (c20080b != null) {
            c20080b.mo57669b(jSONObject);
        }
        C20100i c20100i = this.f68309n;
        if (c20100i != null) {
            c20100i.mo57669b(jSONObject);
        }
        C20106c c20106c = this.f68310o;
        if (c20106c != null) {
            c20106c.mo57669b(jSONObject);
        }
    }

    @Override // com.salesforce.marketingcloud.analytics.AnalyticsManager
    public void trackPageView(@NonNull String str, String str2, String str3, String str4) {
        if (TextUtils.isEmpty(str)) {
            C20144g.m57937e(AnalyticsManager.TAG, "url may not be null or empty.  We could not complete your trackPageView() request.", new Object[0]);
            return;
        }
        C20079a c20079a = this.f68308m;
        if (c20079a != null) {
            c20079a.trackPageView(str, str2, str3, str4);
        }
        C20080b c20080b = this.f68307l;
        if (c20080b != null) {
            c20080b.trackPageView(str, str2, str3, str4);
        }
        C20100i c20100i = this.f68309n;
        if (c20100i != null) {
            c20100i.trackPageView(str, str2, str3, str4);
        }
        C20106c c20106c = this.f68310o;
        if (c20106c != null) {
            c20106c.trackPageView(str, str2, str3, str4);
        }
    }

    @Override // com.salesforce.marketingcloud.analytics.InterfaceC20083f
    /* renamed from: a */
    public void mo57654a(@NonNull InAppMessage inAppMessage) {
        if (inAppMessage == null) {
            C20144g.m57937e(AnalyticsManager.TAG, "InAppMessage is null.  Call to onIamDisplayed() ignored.", new Object[0]);
            return;
        }
        C20079a c20079a = this.f68308m;
        if (c20079a != null) {
            c20079a.mo57654a(inAppMessage);
        }
        C20080b c20080b = this.f68307l;
        if (c20080b != null) {
            c20080b.mo57654a(inAppMessage);
        }
        C20100i c20100i = this.f68309n;
        if (c20100i != null) {
            c20100i.mo57654a(inAppMessage);
        }
        C20106c c20106c = this.f68310o;
        if (c20106c != null) {
            c20106c.mo57654a(inAppMessage);
        }
    }

    @Override // com.salesforce.marketingcloud.analytics.InterfaceC20087j
    /* renamed from: b */
    public void mo57639b(@NonNull NotificationMessage notificationMessage) {
        C20079a c20079a = this.f68308m;
        if (c20079a != null) {
            c20079a.mo57639b(notificationMessage);
        }
        C20080b c20080b = this.f68307l;
        if (c20080b != null) {
            c20080b.mo57639b(notificationMessage);
        }
        C20100i c20100i = this.f68309n;
        if (c20100i != null) {
            c20100i.mo57639b(notificationMessage);
        }
        C20106c c20106c = this.f68310o;
        if (c20106c != null) {
            c20106c.mo57639b(notificationMessage);
        }
    }

    @Override // com.salesforce.marketingcloud.analytics.InterfaceC20083f
    /* renamed from: a */
    public void mo57655a(@NonNull InAppMessage inAppMessage, @NonNull C20236j c20236j) {
        if (inAppMessage == null || c20236j == null) {
            C20144g.m57937e(AnalyticsManager.TAG, "InAppMessage or MessageCompletedEvent is null.  Call to onInAppMessageCompleted() ignored.", new Object[0]);
            return;
        }
        C20079a c20079a = this.f68308m;
        if (c20079a != null) {
            c20079a.mo57655a(inAppMessage, c20236j);
        }
        C20080b c20080b = this.f68307l;
        if (c20080b != null) {
            c20080b.mo57655a(inAppMessage, c20236j);
        }
        C20100i c20100i = this.f68309n;
        if (c20100i != null) {
            c20100i.mo57655a(inAppMessage, c20236j);
        }
        C20106c c20106c = this.f68310o;
        if (c20106c != null) {
            c20106c.mo57655a(inAppMessage, c20236j);
        }
    }

    @Override // com.salesforce.marketingcloud.analytics.InterfaceC20083f
    /* renamed from: a */
    public void mo57656a(@NonNull InAppMessage inAppMessage, @NonNull JSONObject jSONObject) {
        if (inAppMessage == null || jSONObject == null || jSONObject.length() <= 0) {
            C20144g.m57937e(AnalyticsManager.TAG, "Message and/or Information not valid. Call to onInAppMessageThrottled() ignored", new Object[0]);
            return;
        }
        C20079a c20079a = this.f68308m;
        if (c20079a != null) {
            c20079a.mo57656a(inAppMessage, jSONObject);
        }
        C20080b c20080b = this.f68307l;
        if (c20080b != null) {
            c20080b.mo57656a(inAppMessage, jSONObject);
        }
        C20100i c20100i = this.f68309n;
        if (c20100i != null) {
            c20100i.mo57656a(inAppMessage, jSONObject);
        }
        C20106c c20106c = this.f68310o;
        if (c20106c != null) {
            c20106c.mo57656a(inAppMessage, jSONObject);
        }
    }

    @Override // com.salesforce.marketingcloud.analytics.InterfaceC20083f
    /* renamed from: a */
    public void mo57657a(@NonNull String str, @NonNull String str2, @NonNull List<String> list) {
        if (str == null || str2 == null || list == null || list.isEmpty()) {
            C20144g.m57937e(AnalyticsManager.TAG, "messageId, activityInstanceId or reasons is null.  Call to onInAppMessageValidationError() ignored.", new Object[0]);
            return;
        }
        C20079a c20079a = this.f68308m;
        if (c20079a != null) {
            c20079a.mo57657a(str, str2, list);
        }
        C20080b c20080b = this.f68307l;
        if (c20080b != null) {
            c20080b.mo57657a(str, str2, list);
        }
        C20100i c20100i = this.f68309n;
        if (c20100i != null) {
            c20100i.mo57657a(str, str2, list);
        }
        C20106c c20106c = this.f68310o;
        if (c20106c != null) {
            c20106c.mo57657a(str, str2, list);
        }
    }

    @Override // com.salesforce.marketingcloud.analytics.InterfaceC20090m
    /* renamed from: a */
    public void mo57667a(@NonNull JSONObject jSONObject) {
        if (jSONObject == null || jSONObject.length() <= 0) {
            C20144g.m57937e(AnalyticsManager.TAG, "Information not valid. Call to onInvalidConfigEvent() ignored", new Object[0]);
            return;
        }
        C20079a c20079a = this.f68308m;
        if (c20079a != null) {
            c20079a.mo57667a(jSONObject);
        }
        C20080b c20080b = this.f68307l;
        if (c20080b != null) {
            c20080b.mo57667a(jSONObject);
        }
        C20100i c20100i = this.f68309n;
        if (c20100i != null) {
            c20100i.mo57667a(jSONObject);
        }
        C20106c c20106c = this.f68310o;
        if (c20106c != null) {
            c20106c.mo57667a(jSONObject);
        }
    }

    @Override // com.salesforce.marketingcloud.analytics.InterfaceC20084g
    /* renamed from: a */
    public void mo57636a(@NonNull InboxMessage inboxMessage) {
        if (inboxMessage == null) {
            C20144g.m57937e(AnalyticsManager.TAG, "InboxMessage is null.  Call to onMessageDownloaded() ignored.", new Object[0]);
            return;
        }
        C20079a c20079a = this.f68308m;
        if (c20079a != null) {
            c20079a.mo57636a(inboxMessage);
        }
        C20080b c20080b = this.f68307l;
        if (c20080b != null) {
            c20080b.mo57636a(inboxMessage);
        }
        C20100i c20100i = this.f68309n;
        if (c20100i != null) {
            c20100i.mo57636a(inboxMessage);
        }
        C20106c c20106c = this.f68310o;
        if (c20106c != null) {
            c20106c.mo57636a(inboxMessage);
        }
    }

    @Override // com.salesforce.marketingcloud.analytics.InterfaceC20089l
    /* renamed from: a */
    public void mo57665a(@NonNull InterfaceC20089l.a aVar, @NonNull JSONObject jSONObject) {
        C20079a c20079a = this.f68308m;
        if (c20079a != null) {
            c20079a.mo57665a(aVar, jSONObject);
        }
        C20080b c20080b = this.f68307l;
        if (c20080b != null) {
            c20080b.mo57665a(aVar, jSONObject);
        }
        C20100i c20100i = this.f68309n;
        if (c20100i != null) {
            c20100i.mo57665a(aVar, jSONObject);
        }
        C20106c c20106c = this.f68310o;
        if (c20106c != null) {
            c20106c.mo57665a(aVar, jSONObject);
        }
    }

    @Override // com.salesforce.marketingcloud.analytics.InterfaceC20090m
    /* renamed from: a */
    public void mo57666a(@NonNull String str, @NonNull String str2, @NonNull String str3, String str4) {
        if (str == null || str2 == null || str3 == null) {
            C20144g.m57937e(AnalyticsManager.TAG, "triggerId, outcomeId or outcomeType is null.  Call to onTriggerSuccessEvent() ignored.", new Object[0]);
            return;
        }
        C20079a c20079a = this.f68308m;
        if (c20079a != null) {
            c20079a.mo57666a(str, str2, str3, str4);
        }
        C20080b c20080b = this.f68307l;
        if (c20080b != null) {
            c20080b.mo57666a(str, str2, str3, str4);
        }
        C20100i c20100i = this.f68309n;
        if (c20100i != null) {
            c20100i.mo57666a(str, str2, str3, str4);
        }
        C20106c c20106c = this.f68310o;
        if (c20106c != null) {
            c20106c.mo57666a(str, str2, str3, str4);
        }
    }

    @Override // com.salesforce.marketingcloud.analytics.InterfaceC20087j
    /* renamed from: a */
    public void mo57646a(@NonNull NotificationMessage notificationMessage) {
        C20079a c20079a = this.f68308m;
        if (c20079a != null) {
            c20079a.mo57646a(notificationMessage);
        }
        C20080b c20080b = this.f68307l;
        if (c20080b != null) {
            c20080b.mo57646a(notificationMessage);
        }
        C20100i c20100i = this.f68309n;
        if (c20100i != null) {
            c20100i.mo57646a(notificationMessage);
        }
        C20106c c20106c = this.f68310o;
        if (c20106c != null) {
            c20106c.mo57646a(notificationMessage);
        }
    }

    @Override // com.salesforce.marketingcloud.analytics.InterfaceC20087j
    /* renamed from: a */
    public void mo57637a(@NonNull NotificationMessage notificationMessage, boolean z14) {
        C20079a c20079a = this.f68308m;
        if (c20079a != null) {
            c20079a.mo57637a(notificationMessage, z14);
        }
        C20080b c20080b = this.f68307l;
        if (c20080b != null) {
            c20080b.mo57637a(notificationMessage, z14);
        }
        C20100i c20100i = this.f68309n;
        if (c20100i != null) {
            c20100i.mo57637a(notificationMessage, z14);
        }
    }
}
