package com.salesforce.marketingcloud.analytics.etanalytics;

import androidx.annotation.NonNull;
import com.salesforce.marketingcloud.C20144g;
import com.salesforce.marketingcloud.analytics.AbstractC20086i;
import com.salesforce.marketingcloud.analytics.AnalyticsManager;
import com.salesforce.marketingcloud.analytics.C20074a;
import com.salesforce.marketingcloud.analytics.C20075b;
import com.salesforce.marketingcloud.internal.AbstractRunnableC20158g;
import com.salesforce.marketingcloud.internal.C20153b;
import com.salesforce.marketingcloud.internal.C20163l;
import com.salesforce.marketingcloud.messages.Region;
import com.salesforce.marketingcloud.messages.inbox.InboxMessage;
import com.salesforce.marketingcloud.notifications.NotificationMessage;
import com.salesforce.marketingcloud.storage.C20335h;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* renamed from: com.salesforce.marketingcloud.analytics.etanalytics.b */
/* loaded from: classes11.dex */
public class C20080b extends AbstractC20086i {

    /* renamed from: f */
    private static final int f68276f = 0;

    /* renamed from: d */
    final C20335h f68277d;

    /* renamed from: e */
    private final C20163l f68278e;

    /* renamed from: com.salesforce.marketingcloud.analytics.etanalytics.b$a */
    public class a extends AbstractRunnableC20158g {

        /* renamed from: b */
        final /* synthetic */ C20335h f68279b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, Object[] objArr, C20335h c20335h) {
            super(str, objArr);
            this.f68279b = c20335h;
        }

        @Override // com.salesforce.marketingcloud.internal.AbstractRunnableC20158g
        /* renamed from: a */
        public void mo57602a() {
            this.f68279b.m58980h().mo58718a(0);
        }
    }

    /* renamed from: com.salesforce.marketingcloud.analytics.etanalytics.b$b */
    public class b extends AbstractRunnableC20158g {

        /* renamed from: b */
        final /* synthetic */ long f68280b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, Object[] objArr, long j14) {
            super(str, objArr);
            this.f68280b = j14;
        }

        @Override // com.salesforce.marketingcloud.internal.AbstractRunnableC20158g
        /* renamed from: a */
        public void mo57602a() {
            if (C20080b.this.f68277d.m58980h().mo58725c(0)) {
                return;
            }
            try {
                C20080b.this.f68277d.m58980h().mo58720a(C20075b.m57603a(new Date(this.f68280b), 0, 4), C20080b.this.f68277d.mo58975b());
            } catch (Exception e14) {
                C20144g.m57928b(AnalyticsManager.TAG, e14, "Failed to create our EtAnalyticItem for TimeInApp.", new Object[0]);
            }
        }
    }

    /* renamed from: com.salesforce.marketingcloud.analytics.etanalytics.b$c */
    public class c extends AbstractRunnableC20158g {

        /* renamed from: b */
        final /* synthetic */ long f68282b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str, Object[] objArr, long j14) {
            super(str, objArr);
            this.f68282b = j14;
        }

        @Override // com.salesforce.marketingcloud.internal.AbstractRunnableC20158g
        /* renamed from: a */
        public void mo57602a() {
            try {
                List<C20075b> listMo58729g = C20080b.this.f68277d.m58980h().mo58729g(C20080b.this.f68277d.mo58975b());
                if (listMo58729g.isEmpty()) {
                    return;
                }
                for (C20075b c20075b : listMo58729g) {
                    int seconds = (int) TimeUnit.MILLISECONDS.toSeconds(this.f68282b - c20075b.m57611b().getTime());
                    if (seconds > 0) {
                        c20075b.m57612b(seconds);
                        c20075b.m57610a(true);
                        C20080b.this.f68277d.m58980h().mo58722b(c20075b, C20080b.this.f68277d.mo58975b());
                    }
                }
            } catch (Exception e14) {
                C20144g.m57928b(AnalyticsManager.TAG, e14, "Failed to update our EtAnalytic TimeInApp.", new Object[0]);
            }
        }
    }

    /* renamed from: com.salesforce.marketingcloud.analytics.etanalytics.b$d */
    public class d extends AbstractRunnableC20158g {

        /* renamed from: b */
        final /* synthetic */ long f68284b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str, Object[] objArr, long j14) {
            super(str, objArr);
            this.f68284b = j14;
        }

        @Override // com.salesforce.marketingcloud.internal.AbstractRunnableC20158g
        /* renamed from: a */
        public void mo57602a() {
            try {
                List<C20075b> listMo58730h = C20080b.this.f68277d.m58980h().mo58730h(C20080b.this.f68277d.mo58975b());
                if (listMo58730h.isEmpty()) {
                    return;
                }
                for (C20075b c20075b : listMo58730h) {
                    int seconds = (int) TimeUnit.MILLISECONDS.toSeconds(this.f68284b - c20075b.m57611b().getTime());
                    if (seconds > 0) {
                        c20075b.m57612b(seconds);
                        c20075b.m57610a(true);
                        C20080b.this.f68277d.m58980h().mo58722b(c20075b, C20080b.this.f68277d.mo58975b());
                    }
                }
            } catch (Exception e14) {
                C20144g.m57928b(AnalyticsManager.TAG, e14, "Failed to update local storage for stopTimeInAllRegions.", new Object[0]);
            }
        }
    }

    /* renamed from: com.salesforce.marketingcloud.analytics.etanalytics.b$e */
    public class e extends AbstractRunnableC20158g {

        /* renamed from: b */
        final /* synthetic */ Region f68286b;

        /* renamed from: c */
        final /* synthetic */ Date f68287c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(String str, Object[] objArr, Region region, Date date) {
            super(str, objArr);
            this.f68286b = region;
            this.f68287c = date;
        }

        @Override // com.salesforce.marketingcloud.internal.AbstractRunnableC20158g
        /* renamed from: a */
        public void mo57602a() {
            try {
                List<C20075b> listMo58723b = C20080b.this.f68277d.m58980h().mo58723b(this.f68286b, C20080b.this.f68277d.mo58975b());
                if (listMo58723b.isEmpty()) {
                    return;
                }
                for (C20075b c20075b : listMo58723b) {
                    int seconds = (int) TimeUnit.MILLISECONDS.toSeconds(this.f68287c.getTime() - c20075b.m57611b().getTime());
                    if (seconds > 0) {
                        c20075b.m57612b(seconds);
                        c20075b.m57610a(true);
                        C20080b.this.f68277d.m58980h().mo58722b(c20075b, C20080b.this.f68277d.mo58975b());
                    }
                }
            } catch (Exception e14) {
                C20144g.m57928b(AnalyticsManager.TAG, e14, "Failed to record EtAnalyticItem for stopTimeInRegion.", new Object[0]);
            }
        }
    }

    public C20080b(@NonNull C20335h c20335h, @NonNull C20163l c20163l) {
        this.f68277d = c20335h;
        this.f68278e = c20163l;
    }

    /* renamed from: a */
    private static void m57640a(C20163l c20163l, C20335h c20335h) {
        c20163l.m58122b().execute(new a("delete_analytics", new Object[0], c20335h));
    }

    @Override // com.salesforce.marketingcloud.analytics.AbstractC20086i, com.salesforce.marketingcloud.analytics.InterfaceC20088k
    /* renamed from: b */
    public void mo57648b(@NonNull Region region) {
        Date date = new Date();
        m57643b(region, date);
        if (region.regionType() == 3) {
            return;
        }
        this.f68278e.m58122b().execute(new C20074a(this.f68277d.m58980h(), this.f68277d.mo58975b(), C20075b.m57606a(date, 0, 7, (List<String>) Collections.singletonList(region.m58355id()), true)));
    }

    @Override // com.salesforce.marketingcloud.analytics.AbstractC20086i
    /* renamed from: c */
    public void mo57649c(long j14) {
        this.f68278e.m58122b().execute(new d("end_region_counter", new Object[0], j14));
    }

    @Override // com.salesforce.marketingcloud.analytics.AbstractC20086i, com.salesforce.marketingcloud.analytics.AnalyticsManager
    public void trackInboxOpenEvent(@NonNull InboxMessage inboxMessage) {
        if (inboxMessage == null) {
            C20144g.m57937e(AnalyticsManager.TAG, "InboxMessage was null. Call to trackInboxOpenEvent() ignored.", new Object[0]);
        } else {
            this.f68278e.m58122b().execute(new C20074a(this.f68277d.m58980h(), this.f68277d.mo58975b(), C20075b.m57605a(new Date(), 0, 15, Collections.singletonList(inboxMessage.m58519id()), C20153b.m58053b(inboxMessage), true)));
        }
    }

    @Override // com.salesforce.marketingcloud.analytics.AbstractC20086i
    /* renamed from: a */
    public void mo57644a(long j14) {
        this.f68278e.m58122b().execute(new c("end_app_counter", new Object[0], j14));
    }

    @Override // com.salesforce.marketingcloud.analytics.AbstractC20086i
    /* renamed from: b */
    public void mo57647b(long j14) {
        this.f68278e.m58122b().execute(new b("start_app_counter", new Object[0], j14));
    }

    /* renamed from: b */
    private void m57643b(@NonNull Region region, @NonNull Date date) {
        this.f68278e.m58122b().execute(new e("end_region_counter", new Object[0], region, date));
    }

    @Override // com.salesforce.marketingcloud.analytics.AbstractC20086i, com.salesforce.marketingcloud.analytics.InterfaceC20087j
    /* renamed from: a */
    public void mo57646a(@NonNull NotificationMessage notificationMessage) {
        mo57644a(System.currentTimeMillis());
        this.f68278e.m58122b().execute(new C20074a(this.f68277d.m58980h(), this.f68277d.mo58975b(), C20075b.m57604a(new Date(), 0, 5, notificationMessage, false)));
    }

    @Override // com.salesforce.marketingcloud.analytics.AbstractC20086i, com.salesforce.marketingcloud.analytics.InterfaceC20088k
    /* renamed from: a */
    public void mo57645a(@NonNull Region region) {
        Date date = new Date();
        m57641a(region, date);
        this.f68278e.m58122b().execute(new C20074a(this.f68277d.m58980h(), this.f68277d.mo58975b(), C20075b.m57606a(date, 0, region.regionType() == 1 ? 6 : 12, (List<String>) Collections.singletonList(region.m58355id()), true)));
    }

    /* renamed from: a */
    public static void m57642a(@NonNull C20335h c20335h, @NonNull C20163l c20163l, boolean z14) {
        if (z14) {
            m57640a(c20163l, c20335h);
        }
    }

    /* renamed from: a */
    private void m57641a(@NonNull Region region, Date date) {
        this.f68278e.m58122b().execute(new C20074a(this.f68277d.m58980h(), this.f68277d.mo58975b(), C20075b.m57606a(date, 0, region.regionType() == 1 ? 11 : 13, (List<String>) Collections.singletonList(region.m58355id()), false)));
    }

    @Override // com.salesforce.marketingcloud.analytics.AbstractC20086i
    /* renamed from: a */
    public void mo57638a(boolean z14) {
        if (z14) {
            m57640a(this.f68278e, this.f68277d);
        }
    }
}
