package eb0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.a74;
import md0.dl4;
import md0.ef1;
import md0.hl4;
import md0.ml4;
import org.jetbrains.annotations.NotNull;
import q60.C62010a0;

/* compiled from: TripsUIScheduleItemContentSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0007\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Leb0/l;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__buttons", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__card", "d", "__date", "e", "__endTime", PhoneLaunchActivity.TAG, "__startTime", "g", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: eb0.l */
/* loaded from: classes16.dex */
public final class C24414l {

    /* renamed from: a */
    @NotNull
    public static final C24414l f86847a = new C24414l();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __buttons;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __card;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __date;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __endTime;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __startTime;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: h */
    public static final int f86854h;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("TripsUIScheduleItemContentButton", C41063f.m123530q("TripsUILinkActionButton", "TripsUIScheduleItemButton")).m146496c(C24413k.f86844a.m72152a()).m146494a());
        __buttons = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("TripsUIScheduleItemReplayCard", C41062e.m123518e("TripsUIScheduleItemReplayCard")).m146496c(C24418p.f86867a.m72157a()).m146494a());
        __card = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("TripsUIDateSelector", C41062e.m123518e("TripsUIDateSelector")).m146496c(C24405c.f86803a.m72144a()).m146494a());
        __date = listM123530q3;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("TripsUISelect", C41062e.m123518e("TripsUISelect"));
        C62010a0 c62010a0 = C62010a0.f246577a;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c62010a0.m193379a()).m146494a());
        __endTime = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("TripsUISelect", C41062e.m123518e("TripsUISelect")).m146496c(c62010a0.m193379a()).m146494a());
        __startTime = listM123530q5;
        C46499t c46499tM146484c2 = new C46499t.a(OTUXParamsKeys.OT_UX_BUTTONS, C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(dl4.INSTANCE.m148909a())))).m146486e(listM123530q).m146484c();
        C46499t c46499tM146484c3 = new C46499t.a("card", C46503v.m146498b(hl4.INSTANCE.m151126a())).m146486e(listM123530q2).m146484c();
        C46499t c46499tM146484c4 = new C46499t.a("date", C46503v.m146498b(a74.INSTANCE.m147118a())).m146486e(listM123530q3).m146484c();
        ml4.Companion companion2 = ml4.INSTANCE;
        __root = C41063f.m123530q(c46499tM146484c2, c46499tM146484c3, c46499tM146484c4, new C46499t.a("endTime", companion2.m153915a()).m146486e(listM123530q4).m146484c(), new C46499t.a("startTime", C46503v.m146498b(companion2.m153915a())).m146486e(listM123530q5).m146484c());
        f86854h = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m72153a() {
        return __root;
    }
}
