package s50;

import com.expedia.bookings.launch.PhoneLaunchActivity;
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
import md0.ef1;
import md0.ff4;
import md0.gq3;
import md0.ms3;
import md0.os3;
import md0.u84;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import r50.C63680a;
import r50.C63681b;
import u50.C74809b0;

/* compiled from: SharedUIAndroid_EventsRecommendationQuerySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0007\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Ls50/a;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__carousel", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__content", "d", "__albumCarousel", "e", "__seeAllEventsCta", PhoneLaunchActivity.TAG, "__eventsRecommendation", "g", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: s50.a */
/* loaded from: classes16.dex */
public final class C67917a {

    /* renamed from: a */
    @NotNull
    public static final C67917a f271531a = new C67917a();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __carousel;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __content;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __albumCarousel;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __seeAllEventsCta;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __eventsRecommendation;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: h */
    public static final int f271538h;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("TripCarousel", C41062e.m123518e("TripCarousel")).m146496c(C63681b.f254076a.m198257a()).m146494a());
        __carousel = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("TripsAlbumCard", C41062e.m123518e("TripsAlbumCard")).m146496c(C63680a.f254065a.m198256a()).m146494a());
        __content = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("carousel", C46503v.m146498b(gq3.INSTANCE.m150664a())).m146486e(listM123530q).m146484c(), new C46499t.a("content", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(ms3.INSTANCE.m154051a())))).m146486e(listM123530q2).m146484c());
        __albumCarousel = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("TripsUILinkButton", C41062e.m123518e("TripsUILinkButton")).m146496c(C74809b0.f302440a.m235084a()).m146494a());
        __seeAllEventsCta = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("header", companion.m149368a()).m146484c(), new C46499t.a("subHeader", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("body", C46503v.m146497a(C46503v.m146498b(companion.m149368a()))).m146484c(), new C46499t.a("albumCarousel", os3.INSTANCE.m155198a()).m146486e(listM123530q3).m146484c(), new C46499t.a("seeAllEventsCta", C46503v.m146498b(ff4.INSTANCE.m149961a())).m146486e(listM123530q4).m146484c());
        __eventsRecommendation = listM123530q5;
        C46499t.a aVar = new C46499t.a("eventsRecommendation", C46503v.m146498b(u84.INSTANCE.m159035a()));
        v33.Companion companion2 = v33.INSTANCE;
        __root = C41062e.m123518e(aVar.m146483b(C41063f.m123530q(new C46491p.a(companion2.m160665d3()).m146463b(new C46464b0("context")).m146462a(), new C46491p.a(companion2.m160679e3()).m146463b(new C46464b0("eventsRecommendationRequest")).m146462a())).m146486e(listM123530q5).m146484c());
        f271538h = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m213202a() {
        return __root;
    }
}
