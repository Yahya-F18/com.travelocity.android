package lu;

import com.expedia.analytics.appsflyer.AppsFlyerConstants;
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
import md0.ur1;
import md0.vs1;
import md0.yt1;
import org.jetbrains.annotations.NotNull;

/* compiled from: InsurtechSelectionSectionSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0007\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Llu/i1;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__clickableElement", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__price", "d", "__selectedText", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lu.i1 */
/* loaded from: classes15.dex */
public final class C45345i1 {

    /* renamed from: a */
    @NotNull
    public static final C45345i1 f182174a = new C45345i1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __clickableElement;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __price;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __selectedText;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("InsurtechLink", C41062e.m123518e("InsurtechLink")).m146496c(C45342h2.f182161a.m143119a()).m146494a(), new C46501u.a("InsurtechButton", C41063f.m123530q("InsurtechPrimaryButton", "InsurtechSecondaryButton", "InsurtechTertiaryButton")).m146496c(C45360n.f182237a.m143137a()).m146494a());
        __clickableElement = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("InsurtechPricePresentation", C41062e.m123518e("InsurtechPricePresentation")).m146496c(C45319c.f182076a.m143096a()).m146494a());
        __price = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("InsurtechGraphicStylizedText", C41062e.m123518e("InsurtechGraphicStylizedText")).m146496c(C45312a0.f182054a.m143089a()).m146494a());
        __selectedText = listM123530q3;
        __root = C41063f.m123530q(new C46499t.a("clickableElement", C46503v.m146498b(ur1.INSTANCE.m159333a())).m146486e(listM123530q).m146484c(), new C46499t.a(AppsFlyerConstants.PRICE, C46503v.m146498b(yt1.INSTANCE.m163042a())).m146486e(listM123530q2).m146484c(), new C46499t.a("selectedText", vs1.INSTANCE.m161368a()).m146486e(listM123530q3).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m143122a() {
        return __root;
    }
}
