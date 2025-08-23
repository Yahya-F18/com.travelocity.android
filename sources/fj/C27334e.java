package fj;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.C48475ir;
import md0.C50964ut;
import md0.ef1;
import org.jetbrains.annotations.NotNull;
import se.C68288b3;
import se.C68338f1;

/* compiled from: BookingServicingHeadsUpFragmentSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m122960d2 = {"Lfj/e;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__content", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__toolbar", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fj.e */
/* loaded from: classes13.dex */
public final class C27334e {

    /* renamed from: a */
    @NotNull
    public static final C27334e f100494a = new C27334e();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __content;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __toolbar;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: e */
    public static final int f100498e;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("BookingServicingHeadsUpContent", C41063f.m123530q("BookingServicingActionableFailure", "BookingServicingError", "BookingServicingHeadsUpSuccess")).m146496c(C68338f1.f273603a.m214246a()).m146494a());
        __content = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("BookingServicingToolbar", C41062e.m123518e("BookingServicingToolbar")).m146496c(C68288b3.f273340a.m214196a()).m146494a());
        __toolbar = listM123530q2;
        __root = C41063f.m123530q(new C46499t.a("content", C46503v.m146498b(C48475ir.INSTANCE.m151749a())).m146486e(listM123530q).m146484c(), new C46499t.a("toolbar", C50964ut.INSTANCE.m159361a()).m146486e(listM123530q2).m146484c());
        f100498e = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m81253a() {
        return __root;
    }
}
