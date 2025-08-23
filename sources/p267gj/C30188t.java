package p267gj;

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
import md0.C46801ap;
import md0.C46828au;
import md0.C51129vn;
import md0.C51997zt;
import md0.ef1;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import se.C68565x;

/* compiled from: BookingServicingTravelersPlaybackQuerySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0007\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m122960d2 = {"Lgj/t;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__card", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__travelersPlayback", "d", "__travelersPlaybackView", "e", "__bookingDetails", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: gj.t */
/* loaded from: classes13.dex */
public final class C30188t {

    /* renamed from: a */
    @NotNull
    public static final C30188t f112818a = new C30188t();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __card;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __travelersPlayback;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __travelersPlaybackView;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __bookingDetails;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: g */
    public static final int f112824g;

    static {
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(ef1.INSTANCE.m149368a())).m146484c(), new C46501u.a("BookingServicingCard", C41062e.m123518e("BookingServicingCard")).m146496c(C68565x.f274767a.m214473a()).m146494a());
        __card = listM123530q;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a("card", C46801ap.INSTANCE.m147386a()).m146486e(listM123530q).m146484c());
        __travelersPlayback = listM123518e;
        C46499t.a aVar = new C46499t.a("travelersPlayback", C46503v.m146498b(C51997zt.INSTANCE.m163578a()));
        C46828au.Companion companion = C46828au.INSTANCE;
        List<AbstractC46511z> listM123518e2 = C41062e.m123518e(aVar.m146483b(C41062e.m123518e(new C46491p.a(companion.m147451b()).m146463b(new C46464b0("criteriaInput")).m146462a())).m146486e(listM123518e).m146484c());
        __travelersPlaybackView = listM123518e2;
        List<AbstractC46511z> listM123518e3 = C41062e.m123518e(new C46499t.a("travelersPlaybackView", C46503v.m146498b(companion.m147450a())).m146486e(listM123518e2).m146484c());
        __bookingDetails = listM123518e3;
        __root = C41062e.m123518e(new C46499t.a("bookingDetails", C46503v.m146498b(C51129vn.INSTANCE.m161268a())).m146483b(C41062e.m123518e(new C46491p.a(v33.INSTANCE.m160956y0()).m146463b(new C46464b0("context")).m146462a())).m146486e(listM123518e3).m146484c());
        f112824g = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m90077a() {
        return __root;
    }
}
