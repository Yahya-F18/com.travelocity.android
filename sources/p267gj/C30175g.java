package p267gj;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import fj.C27333d;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46464b0;
import ma.C46491p;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.C46807aq;
import md0.C47020bq;
import md0.C47026br;
import md0.C51129vn;
import md0.C51980zq;
import md0.ef1;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import se.C68286b1;

/* compiled from: BookingServicingBookingDetailsQuerySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0007\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Lgj/g;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__bookingDetails1", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__bookingPriceSummary", "d", "__detailsAndPriceSummaryView1", "e", "__detailsAndPriceSummaryView", PhoneLaunchActivity.TAG, "__bookingDetails", "g", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: gj.g */
/* loaded from: classes13.dex */
public final class C30175g {

    /* renamed from: a */
    @NotNull
    public static final C30175g f112740a = new C30175g();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __bookingDetails1;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __bookingPriceSummary;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __detailsAndPriceSummaryView1;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __detailsAndPriceSummaryView;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __bookingDetails;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: h */
    public static final int f112747h;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("BookingServicingFlightsTripSummaryCard", C41062e.m123518e("BookingServicingFlightsTripSummaryCard")).m146496c(C68286b1.f273328a.m214194a()).m146494a());
        __bookingDetails1 = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("BookingServicingFlightsPriceSummaryCard", C41062e.m123518e("BookingServicingFlightsPriceSummaryCard")).m146496c(C27333d.f100489a.m81252a()).m146494a());
        __bookingPriceSummary = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("bookingDetails", C47026br.INSTANCE.m147948a()).m146486e(listM123530q).m146484c(), new C46499t.a("bookingPriceSummary", C51980zq.INSTANCE.m163530a()).m146486e(listM123530q2).m146484c());
        __detailsAndPriceSummaryView1 = listM123530q3;
        C46499t.a aVar = new C46499t.a("detailsAndPriceSummaryView", C46807aq.INSTANCE.m147398a());
        C47020bq.Companion companion2 = C47020bq.INSTANCE;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(aVar.m146483b(C41063f.m123530q(new C46491p.a(companion2.m147933b()).m146463b(new C46464b0("criteriaInput")).m146462a(), new C46491p.a(companion2.m147934c()).m146463b(new C46464b0("strategy")).m146462a())).m146486e(listM123530q3).m146484c());
        __detailsAndPriceSummaryView = listM123518e;
        List<AbstractC46511z> listM123518e2 = C41062e.m123518e(new C46499t.a("detailsAndPriceSummaryView", C46503v.m146498b(companion2.m147932a())).m146486e(listM123518e).m146484c());
        __bookingDetails = listM123518e2;
        __root = C41062e.m123518e(new C46499t.a("bookingDetails", C46503v.m146498b(C51129vn.INSTANCE.m161268a())).m146483b(C41062e.m123518e(new C46491p.a(v33.INSTANCE.m160956y0()).m146463b(new C46464b0("context")).m146462a())).m146486e(listM123518e2).m146484c());
        f112747h = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m90064a() {
        return __root;
    }
}
