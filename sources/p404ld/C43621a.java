package p404ld;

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
import md0.c40;
import md0.d40;
import md0.ef1;
import md0.v33;
import md0.xq2;
import org.jetbrains.annotations.NotNull;
import p379kd.C40112b;
import ye.C85300h;
import ye.C85308p;
import ye.C85310r;
import ye.C85311s;

/* compiled from: PaymentConflictingSheetQuerySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0007\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m122960d2 = {"Lld/a;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__conflictingPaymentsList", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__content", "d", "__footer", "e", "__paymentConflictingSheet", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ld.a */
/* loaded from: classes12.dex */
public final class C43621a {

    /* renamed from: a */
    @NotNull
    public static final C43621a f174692a = new C43621a();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __conflictingPaymentsList;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __content;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __footer;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __paymentConflictingSheet;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: g */
    public static final int f174698g;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ConflictingPaymentsList", C41062e.m123518e("ConflictingPaymentsList")).m146496c(C40112b.f156058a.m120443a()).m146494a());
        __conflictingPaymentsList = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("PaymentHeading", C41062e.m123518e("PaymentHeading")).m146496c(C85300h.f352014a.m268086a()).m146494a(), new C46501u.a("PaymentText", C41062e.m123518e("PaymentText")).m146496c(C85311s.f352062a.m268097a()).m146494a());
        __content = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("PaymentPrimaryButton", C41062e.m123518e("PaymentPrimaryButton")).m146496c(C85308p.f352047a.m268094a()).m146494a(), new C46501u.a("PaymentTertiaryButton", C41062e.m123518e("PaymentTertiaryButton")).m146496c(C85310r.f352058a.m268096a()).m146494a());
        __footer = listM123530q3;
        C46499t c46499tM146484c = new C46499t.a("conflictingPaymentsList", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(c40.INSTANCE.m148126a())))).m146486e(listM123530q).m146484c();
        xq2.Companion c51567a = xq2.INSTANCE;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(c46499tM146484c, new C46499t.a("content", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(c51567a.m162437a())))).m146486e(listM123530q2).m146484c(), new C46499t.a("footer", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(c51567a.m162437a())))).m146486e(listM123530q3).m146484c());
        __paymentConflictingSheet = listM123530q4;
        C46499t.a aVar = new C46499t.a("paymentConflictingSheet", C46503v.m146498b(d40.INSTANCE.m148672a()));
        v33.Companion companion2 = v33.INSTANCE;
        __root = C41062e.m123518e(aVar.m146483b(C41063f.m123530q(new C46491p.a(companion2.m160503R6()).m146463b(new C46464b0("context")).m146462a(), new C46491p.a(companion2.m160517S6()).m146463b(new C46464b0("sessionId")).m146462a())).m146486e(listM123530q4).m146484c());
        f174698g = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m137048a() {
        return __root;
    }
}
