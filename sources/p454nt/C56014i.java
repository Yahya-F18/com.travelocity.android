package p454nt;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.launch.profilecompleteness.ProfileCompletenessDataTransformerKt;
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
import md0.ah1;
import md0.cq3;
import md0.ef1;
import md0.kr4;
import md0.tg1;
import md0.v33;
import mt.C53130a0;
import mt.C53141l;
import org.jetbrains.annotations.NotNull;
import se.C68361gb;

/* compiled from: HelpCenterBookingViewQuerySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0007\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m122960d2 = {"Lnt/i;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__goToTrips", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__tripBookings", "d", "__helpCenterBookingView", "e", "__helpCenterPersonalization", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "help-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: nt.i */
/* loaded from: classes14.dex */
public final class C56014i {

    /* renamed from: a */
    @NotNull
    public static final C56014i f222375a = new C56014i();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __goToTrips;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __tripBookings;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __helpCenterBookingView;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __helpCenterPersonalization;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: g */
    public static final int f222381g;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a(ProfileCompletenessDataTransformerKt.SECONDARY_BUTTON_TYPE, C41062e.m123518e(ProfileCompletenessDataTransformerKt.SECONDARY_BUTTON_TYPE)).m146496c(C68361gb.f273731a.m214269a()).m146494a());
        __goToTrips = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("BookingDetail", C41062e.m123518e("BookingDetail")).m146496c(C53141l.f213078a.m166780a()).m146494a(), new C46501u.a("UnSupportedBooking", C41062e.m123518e("UnSupportedBooking")).m146496c(C53130a0.f213027a.m166769a()).m146494a());
        __tripBookings = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("header", companion.m149368a()).m146484c(), new C46499t.a("timePeriod", companion.m149368a()).m146484c(), new C46499t.a("goToTrips", kr4.INSTANCE.m152872a()).m146486e(listM123530q).m146484c(), new C46499t.a("tripBookings", C46503v.m146497a(C46503v.m146498b(cq3.INSTANCE.m148457a()))).m146486e(listM123530q2).m146484c());
        __helpCenterBookingView = listM123530q3;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a("helpCenterBookingView", ah1.INSTANCE.m147249a()).m146486e(listM123530q3).m146484c());
        __helpCenterPersonalization = listM123518e;
        C46499t.a aVar = new C46499t.a("helpCenterPersonalization", C46503v.m146498b(tg1.INSTANCE.m158574a()));
        v33.Companion companion2 = v33.INSTANCE;
        __root = C41062e.m123518e(aVar.m146483b(C41063f.m123530q(new C46491p.a(companion2.m160722h4()).m146463b(new C46464b0("context")).m146462a(), new C46491p.a(companion2.m160736i4()).m146463b(new C46464b0("tripId")).m146462a())).m146486e(listM123518e).m146484c());
        f222381g = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m174804a() {
        return __root;
    }
}
