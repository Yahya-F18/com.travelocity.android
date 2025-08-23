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
import md0.C47440dr;
import md0.C50147qt;
import md0.ef1;
import org.jetbrains.annotations.NotNull;

/* compiled from: BookingServicingAcceptConfirmationSuccessFragmentSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m122960d2 = {"Lse/k;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__confirmationFooter", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__presentation", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: se.k */
/* loaded from: classes13.dex */
public final class C68401k {

    /* renamed from: a */
    @NotNull
    public static final C68401k f273953a = new C68401k();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __confirmationFooter;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __presentation;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: e */
    public static final int f273957e;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("BookingServicingFooter", C41062e.m123518e("BookingServicingFooter")).m146496c(C68299c1.f273396a.m214207a()).m146494a());
        __confirmationFooter = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("BookingServicingSummaryPresentation", C41062e.m123518e("BookingServicingSummaryPresentation")).m146496c(C68568x2.f274786a.m214476a()).m146494a());
        __presentation = listM123530q2;
        __root = C41063f.m123530q(new C46499t.a("confirmationFooter", C47440dr.INSTANCE.m149020a()).m146486e(listM123530q).m146484c(), new C46499t.a("presentation", C50147qt.INSTANCE.m156377a()).m146486e(listM123530q2).m146484c());
        f273957e = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m214309a() {
        return __root;
    }
}
