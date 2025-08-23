package p384ko;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.presentation.ProductDetailsIdentifiers;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.C51324wk;
import md0.bj0;
import md0.cr0;
import md0.ef1;
import md0.jh0;
import org.jetbrains.annotations.NotNull;

/* compiled from: BundleAndSaveSheetContentFragmentSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0007\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Lko/b;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__button", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__secondaries", "d", "__toolbar", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ko.b */
/* loaded from: classes14.dex */
public final class C40957b {

    /* renamed from: a */
    @NotNull
    public static final C40957b f159504a = new C40957b();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __button;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __secondaries;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __toolbar;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("DiscoveryButton", C41063f.m123530q("DiscoverySecondaryButton", "DiscoveryPrimaryButton", "UILinkAction")).m146496c(C40965d1.f159544a.m122820a()).m146494a());
        __button = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("DiscoveryText", C41063f.m123530q("EGDSParagraph", "EGDSPlainText", "EGDSGraphicText", "EGDSSpannableText")).m146496c(C41012y0.f159767a.m122867a()).m146494a());
        __secondaries = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a(ProductDetailsIdentifiers.TEST_TAG_TOOLBAR, C41062e.m123518e(ProductDetailsIdentifiers.TEST_TAG_TOOLBAR)).m146496c(C40980i1.f159608a.m122835a()).m146494a());
        __toolbar = listM123530q3;
        __root = C41063f.m123530q(new C46499t.a("button", C46503v.m146498b(jh0.INSTANCE.m152159a())).m146486e(listM123530q).m146484c(), new C46499t.a("closeSheetAnalytics", C46503v.m146498b(C51324wk.INSTANCE.m161773a())).m146484c(), new C46499t.a("secondaries", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(bj0.INSTANCE.m147830a())))).m146486e(listM123530q2).m146484c(), new C46499t.a("toolbar", C46503v.m146498b(cr0.INSTANCE.m148467a())).m146486e(listM123530q3).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m122812a() {
        return __root;
    }
}
