package vi;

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
import md0.gv2;
import org.jetbrains.annotations.NotNull;

/* compiled from: CheckOutPricePresentationLineItemSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m122960d2 = {"Lvi/a;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__name", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__enrichedValue", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: vi.a */
/* loaded from: classes13.dex */
public final class C77810a {

    /* renamed from: a */
    @NotNull
    public static final C77810a f318773a = new C77810a();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __name;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __enrichedValue;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: e */
    public static final int f318777e;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("PricePresentationLineItemEntry", C41062e.m123518e("PricePresentationLineItemEntry"));
        C77813d c77813d = C77813d.f318788a;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c77813d.m244693a()).m146494a());
        __name = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("PricePresentationLineItemEntry", C41062e.m123518e("PricePresentationLineItemEntry")).m146496c(c77813d.m244693a()).m146494a());
        __enrichedValue = listM123530q2;
        gv2.Companion companion2 = gv2.INSTANCE;
        __root = C41063f.m123530q(new C46499t.a("name", C46503v.m146498b(companion2.m150741a())).m146486e(listM123530q).m146484c(), new C46499t.a("enrichedValue", companion2.m150741a()).m146486e(listM123530q2).m146484c());
        f318777e = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m244690a() {
        return __root;
    }
}
