package m80;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.ef1;
import md0.l44;
import md0.ly3;
import md0.px3;
import md0.qr4;
import md0.tq4;
import md0.wm1;
import org.jetbrains.annotations.NotNull;
import p405le.C43664n0;
import u50.C74824j;
import u50.C74832n;

/* compiled from: TripsNotAuthorizedViewSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0007\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Lm80/a;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__illustration", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__button", "d", "__action", "e", "__tripsSignInButton", PhoneLaunchActivity.TAG, "__searchForBookingCard", "g", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: m80.a */
/* loaded from: classes16.dex */
public final class C46404a {

    /* renamed from: a */
    @NotNull
    public static final C46404a f186095a = new C46404a();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __illustration;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __button;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __action;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __tripsSignInButton;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __searchForBookingCard;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: h */
    public static final int f186102h;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("description", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("egdsElementId", companion.m149368a()).m146484c(), new C46499t.a("id", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("url", C46503v.m146498b(qr4.INSTANCE.m156363a())).m146484c());
        __illustration = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("TripsUIButton", C41063f.m123530q("TripsUIPrimaryButton", "TripsUISecondaryButton", "TripsUITertiaryButton")).m146496c(C74832n.f302553a.m235107a()).m146494a());
        __button = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("UILinkAction", C41062e.m123518e("UILinkAction")).m146496c(C43664n0.f174841a.m137100a()).m146494a());
        __action = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("button", C46503v.m146498b(l44.INSTANCE.m153097a())).m146486e(listM123530q2).m146484c(), new C46499t.a("action", C46503v.m146498b(tq4.INSTANCE.m158733a())).m146486e(listM123530q3).m146484c());
        __tripsSignInButton = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("TripsMessagingLinkCard", C41062e.m123518e("TripsMessagingLinkCard")).m146496c(C74824j.f302514a.m235099a()).m146494a());
        __searchForBookingCard = listM123530q5;
        __root = C41063f.m123530q(new C46499t.a("header", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("viewTitle", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("illustration", C46503v.m146498b(wm1.INSTANCE.m161807a())).m146486e(listM123530q).m146484c(), new C46499t.a("tripsSignInButton", ly3.INSTANCE.m153548a()).m146486e(listM123530q4).m146484c(), new C46499t.a("searchForBookingCard", C46503v.m146498b(px3.INSTANCE.m155876a())).m146486e(listM123530q5).m146484c());
        f186102h = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m146190a() {
        return __root;
    }
}
