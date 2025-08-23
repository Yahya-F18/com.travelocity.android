package se;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ImageElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.ef1;
import md0.hz1;
import md0.th1;
import org.jetbrains.annotations.NotNull;
import p288he.C31897h1;
import p288he.C31924o0;
import p288he.C31960x1;
import p405le.C43680x;

/* compiled from: ComparePhraseFragmentSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0007\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Lse/y3;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__icon", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__onShoppingActionableIcon", "d", "__phraseParts", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "shopping-compare_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: se.y3 */
/* loaded from: classes13.dex */
public final class C68581y3 {

    /* renamed from: a */
    @NotNull
    public static final C68581y3 f274862a = new C68581y3();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __icon;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onShoppingActionableIcon;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __phraseParts;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: f */
    public static final int f274867f;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Icon", C41062e.m123518e("Icon")).m146496c(C43680x.f174892a.m137116a()).m146494a());
        __icon = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a(IconElement.JSON_PROPERTY_ICON, C46503v.m146498b(th1.INSTANCE.m158586a())).m146486e(listM123530q).m146484c(), new C46499t.a("actionId", C46503v.m146498b(companion.m149368a())).m146484c());
        __onShoppingActionableIcon = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSIconRating", C41062e.m123518e("EGDSIconRating")).m146496c(C31924o0.f119984a.m94611a()).m146494a(), new C46501u.a("EGDSStylizedText", C41062e.m123518e("EGDSStylizedText")).m146496c(C31960x1.f120128a.m94647a()).m146494a(), new C46501u.a("EGDSPlainText", C41062e.m123518e("EGDSPlainText")).m146496c(C31897h1.f119900a.m94584a()).m146494a(), new C46501u.a("ShoppingActionableIcon", C41062e.m123518e("ShoppingActionableIcon")).m146496c(listM123530q2).m146494a());
        __phraseParts = listM123530q3;
        __root = C41063f.m123530q(new C46499t.a(ImageElement.JSON_PROPERTY_ACCESSIBILITY_LABEL, C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("phraseParts", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(hz1.INSTANCE.m151338a())))).m146486e(listM123530q3).m146484c());
        f274867f = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m214489a() {
        return __root;
    }
}
