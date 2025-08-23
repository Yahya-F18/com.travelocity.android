package p715wt;

import com.expedia.bookings.launch.template.TemplateOrderingUseCase;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.template.domain.ProductTemplateFailureEventKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46503v;
import md0.ef1;
import md0.ye1;
import org.jetbrains.annotations.NotNull;

/* compiled from: ShoppingAdaptExEventSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lwt/c;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wt.c */
/* loaded from: classes14.dex */
public final class C80861c {

    /* renamed from: a */
    @NotNull
    public static final C80861c f334045a = new C80861c();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: c */
    public static final int f334047c;

    static {
        C46499t c46499tM146484c = new C46499t.a("banditDisplayed", ye1.INSTANCE.m162790a()).m146484c();
        ef1.Companion companion = ef1.INSTANCE;
        __root = C41063f.m123530q(c46499tM146484c, new C46499t.a("eventTarget", companion.m149368a()).m146484c(), new C46499t.a(ProductTemplateFailureEventKeys.EVENT_TYPE, companion.m149368a()).m146484c(), new C46499t.a(TemplateOrderingUseCase.CONFIG_PAYLOAD_ID, C46503v.m146498b(companion.m149368a())).m146484c());
        f334047c = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m255852a() {
        return __root;
    }
}
