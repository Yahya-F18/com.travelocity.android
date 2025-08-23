package py;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.ef1;
import md0.oc3;
import md0.va3;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductCardContentSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0007\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Lpy/w0;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__keyValueParams", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__onShoppingLoadSharedUI", "d", "__content", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: py.w0 */
/* loaded from: classes15.dex */
public final class C61636w0 {

    /* renamed from: a */
    @NotNull
    public static final C61636w0 f245150a = new C61636w0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __keyValueParams;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onShoppingLoadSharedUI;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __content;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a(Element.JSON_PROPERTY_KEY, C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("value", C46503v.m146498b(companion.m149368a())).m146484c());
        __keyValueParams = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("componentName", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("keyValueParams", C46503v.m146497a(C46503v.m146498b(va3.INSTANCE.m161086a()))).m146486e(listM123530q).m146484c());
        __onShoppingLoadSharedUI = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ShoppingProductCardSheetListContent", C41062e.m123518e("ShoppingProductCardSheetListContent")).m146496c(C61642y0.f245178a.m192355a()).m146494a(), new C46501u.a("ShoppingProductCardSheetTabularContent", C41062e.m123518e("ShoppingProductCardSheetTabularContent")).m146496c(C61571b1.f244789a.m192284a()).m146494a(), new C46501u.a("ShoppingProductCardSheetTabListContent", C41062e.m123518e("ShoppingProductCardSheetTabListContent")).m146496c(C61567a1.f244754a.m192280a()).m146494a(), new C46501u.a("ShoppingProductCardSheetSectionalContent", C41062e.m123518e("ShoppingProductCardSheetSectionalContent")).m146496c(C61645z0.f245197a.m192358a()).m146494a(), new C46501u.a("ShoppingLoadSharedUI", C41062e.m123518e("ShoppingLoadSharedUI")).m146496c(listM123530q2).m146494a());
        __content = listM123530q3;
        __root = C41063f.m123530q(new C46499t.a("contentId", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("content", C46503v.m146498b(oc3.INSTANCE.m154976a())).m146486e(listM123530q3).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m192349a() {
        return __root;
    }
}
