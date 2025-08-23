package p645ul;

import com.expedia.bookings.universallogin.UniversalLoginWebViewClientViewModel;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46503v;
import md0.ef1;
import md0.gb0;
import md0.ze1;
import org.jetbrains.annotations.NotNull;

/* compiled from: DetailMoneySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0007\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, m122960d2 = {"Lul/m0;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__currencyInfo", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ul.m0 */
/* loaded from: classes14.dex */
public final class C75910m0 {

    /* renamed from: a */
    @NotNull
    public static final C75910m0 f307519a = new C75910m0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __currencyInfo;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: d */
    public static final int f307522d;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a(UniversalLoginWebViewClientViewModel.PARAM_KEY_CODE, C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("name", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("symbol", C46503v.m146498b(companion.m149368a())).m146484c());
        __currencyInfo = listM123530q;
        __root = C41063f.m123530q(new C46499t.a("amount", C46503v.m146498b(ze1.INSTANCE.m163346a())).m146484c(), new C46499t.a("formatted", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("currencyInfo", gb0.INSTANCE.m150430a()).m146486e(listM123530q).m146484c());
        f307522d = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m237900a() {
        return __root;
    }
}
