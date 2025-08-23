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
import md0.C48271hr;
import md0.C48475ir;
import md0.C50730tn;
import md0.C50964ut;
import md0.C51135vo;
import md0.C51344wo;
import md0.ef1;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import se.C68288b3;
import se.C68338f1;

/* compiled from: BookingServicingCancelHeadsUpQuerySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0012\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0007\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lgj/i;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__content", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__toolbar", "d", "__presentation", "e", "__headsUpLoaded", PhoneLaunchActivity.TAG, "__headsUpPresentation", "g", "__bookingServicingCancel", "h", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: gj.i */
/* loaded from: classes13.dex */
public final class C30177i {

    /* renamed from: a */
    @NotNull
    public static final C30177i f112754a = new C30177i();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __content;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __toolbar;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __presentation;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __headsUpLoaded;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __headsUpPresentation;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __bookingServicingCancel;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: i */
    public static final int f112762i;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("BookingServicingHeadsUpContent", C41063f.m123530q("BookingServicingActionableFailure", "BookingServicingError", "BookingServicingHeadsUpSuccess")).m146496c(C68338f1.f273603a.m214246a()).m146494a());
        __content = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("BookingServicingToolbar", C41062e.m123518e("BookingServicingToolbar")).m146496c(C68288b3.f273340a.m214196a()).m146494a());
        __toolbar = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("content", C46503v.m146498b(C48475ir.INSTANCE.m151749a())).m146486e(listM123530q).m146484c(), new C46499t.a("toolbar", C50964ut.INSTANCE.m159361a()).m146486e(listM123530q2).m146484c());
        __presentation = listM123530q3;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a("presentation", C48271hr.INSTANCE.m151204a()).m146486e(listM123530q3).m146484c());
        __headsUpLoaded = listM123518e;
        C46499t.a aVar = new C46499t.a("headsUpLoaded", C46503v.m146498b(C51344wo.INSTANCE.m161831a()));
        C51135vo.Companion companion2 = C51135vo.INSTANCE;
        List<AbstractC46511z> listM123518e2 = C41062e.m123518e(aVar.m146483b(C41062e.m123518e(new C46491p.a(companion2.m161296b()).m146463b(new C46464b0("criteriaInput")).m146462a())).m146486e(listM123518e).m146484c());
        __headsUpPresentation = listM123518e2;
        List<AbstractC46511z> listM123518e3 = C41062e.m123518e(new C46499t.a("headsUpPresentation", C46503v.m146498b(companion2.m161295a())).m146486e(listM123518e2).m146484c());
        __bookingServicingCancel = listM123518e3;
        __root = C41062e.m123518e(new C46499t.a("bookingServicingCancel", C46503v.m146498b(C50730tn.INSTANCE.m158673a())).m146483b(C41062e.m123518e(new C46491p.a(v33.INSTANCE.m160273B0()).m146463b(new C46464b0("context")).m146462a())).m146486e(listM123518e3).m146484c());
        f112762i = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m90066a() {
        return __root;
    }
}
