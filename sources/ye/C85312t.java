package ye;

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
import md0.lo2;
import md0.nq2;
import org.jetbrains.annotations.NotNull;

/* compiled from: PaymentToolbarSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0007\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Lye/t;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__title", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__leftIcon", "d", "__rightIcon", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ye.t */
/* loaded from: classes13.dex */
public final class C85312t {

    /* renamed from: a */
    @NotNull
    public static final C85312t f352066a = new C85312t();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __title;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __leftIcon;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __rightIcon;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: f */
    public static final int f352071f;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("PaymentText", C41062e.m123518e("PaymentText")).m146496c(C85311s.f352062a.m268097a()).m146494a());
        __title = listM123530q;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("PaymentIcon", C41062e.m123518e("PaymentIcon"));
        C85302j c85302j = C85302j.f352021a;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c85302j.m268088a()).m146494a());
        __leftIcon = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("PaymentIcon", C41062e.m123518e("PaymentIcon")).m146496c(c85302j.m268088a()).m146494a());
        __rightIcon = listM123530q3;
        C46499t c46499tM146484c2 = new C46499t.a("title", nq2.INSTANCE.m154555a()).m146486e(listM123530q).m146484c();
        lo2.Companion companion2 = lo2.INSTANCE;
        __root = C41063f.m123530q(c46499tM146484c2, new C46499t.a("leftIcon", companion2.m153378a()).m146486e(listM123530q2).m146484c(), new C46499t.a("rightIcon", companion2.m153378a()).m146486e(listM123530q3).m146484c());
        f352071f = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m268098a() {
        return __root;
    }
}
