package uy;

import com.expedia.flights.shared.FlightsConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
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
import md0.C51324wk;
import md0.ef1;
import md0.ig2;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p625ty.C74389a3;
import p625ty.C74450k4;
import p625ty.C74492r4;
import p625ty.C74494s0;
import p625ty.C74497s3;
import p625ty.C74498s4;
import p625ty.C74504t4;
import p625ty.C74524x2;
import p625ty.C74529y2;
import p625ty.C74534z2;

/* compiled from: PropertyOffersQuerySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0007\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, m122960d2 = {"Luy/j;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__propertyOffers", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: uy.j */
/* loaded from: classes15.dex */
public final class C76798j {

    /* renamed from: a */
    @NotNull
    public static final C76798j f311595a = new C76798j();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __propertyOffers;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: d */
    public static final int f311598d;

    static {
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(ef1.INSTANCE.m149368a())).m146484c(), new C46501u.a("OfferDetails", C41062e.m123518e("OfferDetails")).m146496c(C74498s4.f301247a.m234549a()).m146494a(), new C46501u.a("OfferDetails", C41062e.m123518e("OfferDetails")).m146496c(C74492r4.f301157a.m234543a()).m146494a(), new C46501u.a("OfferDetails", C41062e.m123518e("OfferDetails")).m146496c(C74534z2.f301480a.m234585a()).m146494a(), new C46501u.a("OfferDetails", C41062e.m123518e("OfferDetails")).m146496c(C74524x2.f301426a.m234575a()).m146494a(), new C46501u.a("OfferDetails", C41062e.m123518e("OfferDetails")).m146496c(C74529y2.f301458a.m234580a()).m146494a(), new C46501u.a("OfferDetails", C41062e.m123518e("OfferDetails")).m146496c(C74389a3.f300489a.m234440a()).m146494a(), new C46501u.a("OfferDetails", C41062e.m123518e("OfferDetails")).m146496c(C74450k4.f300898a.m234501a()).m146494a(), new C46501u.a("OfferDetails", C41062e.m123518e("OfferDetails")).m146496c(C74497s3.f301217a.m234548a()).m146494a(), new C46501u.a("OfferDetails", C41062e.m123518e("OfferDetails")).m146496c(C74504t4.f301286a.m234555a()).m146494a(), new C46501u.a("OfferDetails", C41062e.m123518e("OfferDetails")).m146496c(C74494s0.f301165a.m234545a()).m146494a(), new C46499t.a("clickstreamEvents", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(C51324wk.INSTANCE.m161773a())))).m146484c());
        __propertyOffers = listM123530q;
        C46499t.a aVar = new C46499t.a("propertyOffers", ig2.INSTANCE.m151610a());
        v33.Companion companion = v33.INSTANCE;
        __root = C41062e.m123518e(aVar.m146483b(C41063f.m123530q(new C46491p.a(companion.m160546U7()).m146463b(new C46464b0("context")).m146462a(), new C46491p.a(companion.m160560V7()).m146463b(new C46464b0("marketing")).m146462a(), new C46491p.a(companion.m160574W7()).m146463b(new C46464b0("productIdentifier")).m146462a(), new C46491p.a(companion.m160588X7()).m146463b(new C46464b0("propertyId")).m146462a(), new C46491p.a(companion.m160601Y7()).m146463b(new C46464b0("referrer")).m146462a(), new C46491p.a(companion.m160614Z7()).m146463b(new C46464b0("searchCriteria")).m146462a(), new C46491p.a(companion.m160628a8()).m146463b(new C46464b0("searchOffer")).m146462a(), new C46491p.a(companion.m160642b8()).m146463b(new C46464b0(FlightsConstants.SHOPPING_CONTEXT)).m146462a(), new C46491p.a(companion.m160656c8()).m146463b(new C46464b0("travelAdTrackingInfo")).m146462a())).m146486e(listM123530q).m146484c());
        f311598d = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m240596a() {
        return __root;
    }
}
