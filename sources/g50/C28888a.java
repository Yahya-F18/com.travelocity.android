package g50;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import d60.C21287a;
import j50.C36150d;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.ef1;
import md0.nm4;
import md0.q34;
import org.jetbrains.annotations.NotNull;
import u50.C74807a0;

/* compiled from: TripsUIBabyQuipCarouselButtonSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0007\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m122960d2 = {"Lg50/a;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__consentSheet", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__onTripsUIMessagingLinkActionCard", "d", "__onTripsUILinkActionButton", "e", "__action", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: g50.a */
/* loaded from: classes16.dex */
public final class C28888a {

    /* renamed from: a */
    @NotNull
    public static final C28888a f107169a = new C28888a();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __consentSheet;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onTripsUIMessagingLinkActionCard;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onTripsUILinkActionButton;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __action;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: g */
    public static final int f107175g;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("TripsUIThirdPartyConsentSheet", C41062e.m123518e("TripsUIThirdPartyConsentSheet")).m146496c(C21287a.f73388a.m62521a()).m146494a());
        __consentSheet = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("TripsUIMessagingLinkActionCard", C41062e.m123518e("TripsUIMessagingLinkActionCard")).m146496c(C36150d.f138712a.m108217a()).m146494a());
        __onTripsUIMessagingLinkActionCard = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("TripsUILinkActionButton", C41062e.m123518e("TripsUILinkActionButton")).m146496c(C74807a0.f302431a.m235082a()).m146494a());
        __onTripsUILinkActionButton = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("TripsUIMessagingLinkActionCard", C41062e.m123518e("TripsUIMessagingLinkActionCard")).m146496c(listM123530q2).m146494a(), new C46501u.a("TripsUILinkActionButton", C41062e.m123518e("TripsUILinkActionButton")).m146496c(listM123530q3).m146494a());
        __action = listM123530q4;
        __root = C41063f.m123530q(new C46499t.a("consentSheet", C46503v.m146498b(nm4.INSTANCE.m154496a())).m146486e(listM123530q).m146484c(), new C46499t.a("action", C46503v.m146498b(q34.INSTANCE.m155998a())).m146486e(listM123530q4).m146484c());
        f107175g = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m86044a() {
        return __root;
    }
}
