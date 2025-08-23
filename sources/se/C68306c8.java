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
import md0.l42;
import md0.th1;
import org.jetbrains.annotations.NotNull;
import p016ak.C1224s;
import p405le.C43680x;

/* compiled from: LoyaltyAnchoredCurrencySectionSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0007\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Lse/c8;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__anchoredBalance", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__posaBalance", "d", "__transferIcon", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: se.c8 */
/* loaded from: classes13.dex */
public final class C68306c8 {

    /* renamed from: a */
    @NotNull
    public static final C68306c8 f273425a = new C68306c8();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __anchoredBalance;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __posaBalance;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __transferIcon;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: f */
    public static final int f273430f;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("LoyaltyAnchoredCurrencyDescription", C41062e.m123518e("LoyaltyAnchoredCurrencyDescription"));
        C1224s c1224s = C1224s.f6231a;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c1224s.m3769a()).m146494a());
        __anchoredBalance = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("LoyaltyAnchoredCurrencyDescription", C41062e.m123518e("LoyaltyAnchoredCurrencyDescription")).m146496c(c1224s.m3769a()).m146494a());
        __posaBalance = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Icon", C41062e.m123518e("Icon")).m146496c(C43680x.f174892a.m137116a()).m146494a());
        __transferIcon = listM123530q3;
        l42.Companion companion2 = l42.INSTANCE;
        __root = C41063f.m123530q(new C46499t.a("anchoredBalance", C46503v.m146498b(companion2.m153093a())).m146486e(listM123530q).m146484c(), new C46499t.a("posaBalance", C46503v.m146498b(companion2.m153093a())).m146486e(listM123530q2).m146484c(), new C46499t.a("transferIcon", C46503v.m146498b(th1.INSTANCE.m158586a())).m146486e(listM123530q3).m146484c());
        f273430f = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m214214a() {
        return __root;
    }
}
