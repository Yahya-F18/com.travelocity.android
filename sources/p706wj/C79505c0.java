package p706wj;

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
import md0.sp0;
import md0.t90;
import md0.v33;
import md0.xm1;
import org.jetbrains.annotations.NotNull;
import p288he.C31933q1;
import p405le.C43682z;

/* compiled from: CreditCardOneKeyCashSectionQuerySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0007\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m122960d2 = {"Lwj/c0;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__backgroundImage", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__cardImage", "d", "__spendDescription", "e", "__creditCardOneKeyCashSection", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wj.c0 */
/* loaded from: classes13.dex */
public final class C79505c0 {

    /* renamed from: a */
    @NotNull
    public static final C79505c0 f327841a = new C79505c0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __backgroundImage;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __cardImage;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __spendDescription;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __creditCardOneKeyCashSection;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: g */
    public static final int f327847g;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("Image", C41062e.m123518e("Image"));
        C43682z c43682z = C43682z.f174896a;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c43682z.m137118a()).m146494a());
        __backgroundImage = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Image", C41062e.m123518e("Image")).m146496c(c43682z.m137118a()).m146494a());
        __cardImage = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSSpannableText", C41062e.m123518e("EGDSSpannableText")).m146496c(C31933q1.f120015a.m94620a()).m146494a());
        __spendDescription = listM123530q3;
        xm1.Companion companion2 = xm1.INSTANCE;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("backgroundImage", C46503v.m146498b(companion2.m162376a())).m146486e(listM123530q).m146484c(), new C46499t.a("cardImage", C46503v.m146498b(companion2.m162376a())).m146486e(listM123530q2).m146484c(), new C46499t.a("title", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("spendDescription", C46503v.m146497a(C46503v.m146498b(sp0.INSTANCE.m158128a()))).m146486e(listM123530q3).m146484c(), new C46499t.a("footnote", C46503v.m146498b(companion.m149368a())).m146484c());
        __creditCardOneKeyCashSection = listM123530q4;
        __root = C41062e.m123518e(new C46499t.a("creditCardOneKeyCashSection", t90.INSTANCE.m158474a()).m146483b(C41062e.m123518e(new C46491p.a(v33.INSTANCE.m160916v2()).m146463b(new C46464b0("context")).m146462a())).m146486e(listM123530q4).m146484c());
        f327847g = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m250681a() {
        return __root;
    }
}
