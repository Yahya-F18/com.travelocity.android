package p540qi;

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
import md0.oq2;
import md0.qn2;
import md0.xm2;
import org.jetbrains.annotations.NotNull;

/* compiled from: PaymentHeaderContainerFragmentSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0007\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Lqi/m0;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__paymentTitle", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__paymentConfidenceNotes", "d", "__paymentBackgroundBadge", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: qi.m0 */
/* loaded from: classes13.dex */
public final class C62406m0 {

    /* renamed from: a */
    @NotNull
    public static final C62406m0 f248682a = new C62406m0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __paymentTitle;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __paymentConfidenceNotes;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __paymentBackgroundBadge;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: f */
    public static final int f248687f;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("PaymentTitle", C41062e.m123518e("PaymentTitle")).m146496c(C62379b1.f248579a.m194436a()).m146494a());
        __paymentTitle = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("PaymentConfidenceNotes", C41062e.m123518e("PaymentConfidenceNotes")).m146496c(C62378b0.f248575a.m194435a()).m146494a());
        __paymentConfidenceNotes = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("PaymentBackgroundBadge", C41062e.m123518e("PaymentBackgroundBadge")).m146496c(C62405m.f248677a.m194462a()).m146494a());
        __paymentBackgroundBadge = listM123530q3;
        __root = C41063f.m123530q(new C46499t.a("paymentTitle", C46503v.m146498b(oq2.INSTANCE.m155173a())).m146486e(listM123530q).m146484c(), new C46499t.a("paymentConfidenceNotes", C46503v.m146498b(qn2.INSTANCE.m156297a())).m146486e(listM123530q2).m146484c(), new C46499t.a("paymentBackgroundBadge", C46503v.m146498b(xm2.INSTANCE.m162379a())).m146486e(listM123530q3).m146484c());
        f248687f = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m194463a() {
        return __root;
    }
}
