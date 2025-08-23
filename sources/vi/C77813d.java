package vi;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.ef1;
import md0.hv2;
import org.jetbrains.annotations.NotNull;

/* compiled from: CheckoutPricePresentationLineItemEntrySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m122960d2 = {"Lvi/d;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__primaryMessage", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__secondaryMessages", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: vi.d */
/* loaded from: classes13.dex */
public final class C77813d {

    /* renamed from: a */
    @NotNull
    public static final C77813d f318788a = new C77813d();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __primaryMessage;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __secondaryMessages;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: e */
    public static final int f318792e;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("PricePresentationLineItemMessage", C41063f.m123530q("InlinePriceLineText", "PriceLineBadge", "PriceLineHeading", "PriceLineText"));
        C77814e c77814e = C77814e.f318793a;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c77814e.m244694a()).m146494a());
        __primaryMessage = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("PricePresentationLineItemMessage", C41063f.m123530q("InlinePriceLineText", "PriceLineBadge", "PriceLineHeading", "PriceLineText")).m146496c(c77814e.m244694a()).m146494a());
        __secondaryMessages = listM123530q2;
        hv2.Companion companion2 = hv2.INSTANCE;
        __root = C41063f.m123530q(new C46499t.a("primaryMessage", C46503v.m146498b(companion2.m151273a())).m146486e(listM123530q).m146484c(), new C46499t.a("secondaryMessages", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(companion2.m151273a())))).m146486e(listM123530q2).m146484c());
        f318792e = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m244693a() {
        return __root;
    }
}
