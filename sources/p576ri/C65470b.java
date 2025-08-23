package p576ri;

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
import md0.ef1;
import md0.nn2;
import md0.np2;
import md0.op2;
import md0.v33;
import md0.xq2;
import org.jetbrains.annotations.NotNull;
import p540qi.C62378b0;
import p540qi.C62379b1;
import p540qi.C62385d1;
import p540qi.C62406m0;
import p540qi.C62422u0;
import p540qi.C62424v0;
import p540qi.C62429y;
import p540qi.C62430y0;
import p540qi.C62431z;

/* compiled from: PaymentModuleQuerySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0007\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m122960d2 = {"Lri/b;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__checkoutIdentifier", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__components", "d", "__metaData", "e", "__paymentModule", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ri.b */
/* loaded from: classes13.dex */
public final class C65470b {

    /* renamed from: a */
    @NotNull
    public static final C65470b f262392a = new C65470b();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __checkoutIdentifier;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __components;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __metaData;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __paymentModule;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: g */
    public static final int f262398g;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("PaymentCheckoutIdentifier", C41062e.m123518e("PaymentCheckoutIdentifier")).m146496c(C62431z.f248785a.m194488a()).m146494a());
        __checkoutIdentifier = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("PaymentTitle", C41062e.m123518e("PaymentTitle")).m146496c(C62379b1.f248579a.m194436a()).m146494a(), new C46501u.a("PaymentConfidenceNotes", C41062e.m123518e("PaymentConfidenceNotes")).m146496c(C62378b0.f248575a.m194435a()).m146494a(), new C46501u.a("PaymentOptionsLogoList", C41062e.m123518e("PaymentOptionsLogoList")).m146496c(C62430y0.f248781a.m194487a()).m146494a(), new C46501u.a("PaymentCheckoutElement", C41062e.m123518e("PaymentCheckoutElement")).m146496c(C62429y.f248777a.m194486a()).m146494a(), new C46501u.a("PaymentNoCPMView", C41062e.m123518e("PaymentNoCPMView")).m146496c(C62424v0.f248760a.m194481a()).m146494a(), new C46501u.a("PaymentTravelerNotification", C41062e.m123518e("PaymentTravelerNotification")).m146496c(C62385d1.f248602a.m194442a()).m146494a(), new C46501u.a("PaymentHeaderContainer", C41062e.m123518e("PaymentHeaderContainer")).m146496c(C62406m0.f248682a.m194463a()).m146494a());
        __components = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("PaymentModuleMetaData", C41062e.m123518e("PaymentModuleMetaData")).m146496c(C62422u0.f248753a.m194479a()).m146494a());
        __metaData = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("checkoutIdentifier", C46503v.m146498b(nn2.INSTANCE.m154515a())).m146486e(listM123530q).m146484c(), new C46499t.a("components", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(xq2.INSTANCE.m162437a())))).m146486e(listM123530q2).m146484c(), new C46499t.a("metaData", C46503v.m146498b(op2.INSTANCE.m155153a())).m146486e(listM123530q3).m146484c());
        __paymentModule = listM123530q4;
        C46499t.a aVar = new C46499t.a("paymentModule", C46503v.m146498b(np2.INSTANCE.m154543a()));
        v33.Companion companion2 = v33.INSTANCE;
        __root = C41062e.m123518e(aVar.m146483b(C41063f.m123530q(new C46491p.a(companion2.m160531T6()).m146463b(new C46464b0("context")).m146462a(), new C46491p.a(companion2.m160545U6()).m146463b(new C46464b0("sessionId")).m146462a())).m146486e(listM123530q4).m146484c());
        f262398g = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m204803a() {
        return __root;
    }
}
