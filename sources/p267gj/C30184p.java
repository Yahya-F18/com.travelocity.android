package p267gj;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import fj.C27338i;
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
import md0.C48458io;
import md0.C49078lo;
import md0.C50339rr;
import md0.C51338wn;
import md0.ef1;
import org.jetbrains.annotations.NotNull;

/* compiled from: BookingServicingPoliciesQuerySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0007\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m122960d2 = {"Lgj/p;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__informationSection", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__additionalInformation", "d", "__additionalInformationView", "e", "__bookingServicingPolicies", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: gj.p */
/* loaded from: classes13.dex */
public final class C30184p {

    /* renamed from: a */
    @NotNull
    public static final C30184p f112796a = new C30184p();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __informationSection;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __additionalInformation;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __additionalInformationView;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __bookingServicingPolicies;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: g */
    public static final int f112802g;

    static {
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(ef1.INSTANCE.m149368a())).m146484c(), new C46501u.a("BookingServicingInformationSection", C41062e.m123518e("BookingServicingInformationSection")).m146496c(C27338i.f100512a.m81257a()).m146494a());
        __informationSection = listM123530q;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a("informationSection", C50339rr.INSTANCE.m156922a()).m146486e(listM123530q).m146484c());
        __additionalInformation = listM123518e;
        C46499t.a aVar = new C46499t.a("additionalInformation", C46503v.m146498b(C48458io.INSTANCE.m151709a()));
        C49078lo.Companion companion = C49078lo.INSTANCE;
        List<AbstractC46511z> listM123518e2 = C41062e.m123518e(aVar.m146483b(C41063f.m123530q(new C46491p.a(companion.m153370b()).m146463b(new C46464b0("context")).m146462a(), new C46491p.a(companion.m153371c()).m146463b(new C46464b0("criteriaInput")).m146462a(), new C46491p.a(companion.m153372d()).m146463b(new C46464b0("strategy")).m146462a())).m146486e(listM123518e).m146484c());
        __additionalInformationView = listM123518e2;
        List<AbstractC46511z> listM123518e3 = C41062e.m123518e(new C46499t.a("additionalInformationView", C46503v.m146498b(companion.m153369a())).m146486e(listM123518e2).m146484c());
        __bookingServicingPolicies = listM123518e3;
        __root = C41062e.m123518e(new C46499t.a("bookingServicingPolicies", C46503v.m146498b(C51338wn.INSTANCE.m161815a())).m146486e(listM123518e3).m146484c());
        f112802g = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m90073a() {
        return __root;
    }
}
