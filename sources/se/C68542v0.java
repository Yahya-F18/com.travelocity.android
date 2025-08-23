package se;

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
import md0.sp0;
import org.jetbrains.annotations.NotNull;
import p288he.C31933q1;

/* compiled from: BookingServicingFlightsDetailedCardDescriptionFragmentSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m122960d2 = {"Lse/v0;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__description", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__travelReferenceNumbers", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: se.v0 */
/* loaded from: classes13.dex */
public final class C68542v0 {

    /* renamed from: a */
    @NotNull
    public static final C68542v0 f274670a = new C68542v0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __description;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __travelReferenceNumbers;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: e */
    public static final int f274674e;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("EGDSSpannableText", C41062e.m123518e("EGDSSpannableText"));
        C31933q1 c31933q1 = C31933q1.f120015a;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c31933q1.m94620a()).m146494a());
        __description = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSSpannableText", C41062e.m123518e("EGDSSpannableText")).m146496c(c31933q1.m94620a()).m146494a());
        __travelReferenceNumbers = listM123530q2;
        C46499t c46499tM146484c2 = new C46499t.a("heading", C46503v.m146498b(companion.m149368a())).m146484c();
        sp0.Companion companion2 = sp0.INSTANCE;
        __root = C41063f.m123530q(c46499tM146484c2, new C46499t.a("description", C46503v.m146497a(C46503v.m146498b(companion2.m158128a()))).m146486e(listM123530q).m146484c(), new C46499t.a("travelReferenceNumbers", C46503v.m146497a(C46503v.m146498b(companion2.m158128a()))).m146486e(listM123530q2).m146484c());
        f274674e = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m214450a() {
        return __root;
    }
}
