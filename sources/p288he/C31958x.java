package p288he;

import com.expedia.bookings.launch.profilecompleteness.ProfileCompletenessDataTransformerKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.bl0;
import md0.ef1;
import md0.il0;
import org.jetbrains.annotations.NotNull;
import p680vs.C78289n;

/* compiled from: EgdsCarouselSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0007\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Lhe/x;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__items", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__previousButton", "d", "__nextButton", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: he.x */
/* loaded from: classes12.dex */
public final class C31958x {

    /* renamed from: a */
    @NotNull
    public static final C31958x f120120a = new C31958x();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __items;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __previousButton;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __nextButton;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSCardCarouselItem", C41062e.m123518e("EGDSCardCarouselItem")).m146496c(C31947u.f120083a.m94634a()).m146494a(), new C46501u.a("EGDSMediaCarouselItem", C41062e.m123518e("EGDSMediaCarouselItem")).m146496c(C31956w0.f120112a.m94643a()).m146494a(), new C46501u.a("CarouselButton", C41062e.m123518e("CarouselButton")).m146496c(C31871b.f119812a.m94558a()).m146494a(), new C46501u.a("DiscoverMoreItem", C41062e.m123518e("DiscoverMoreItem")).m146496c(C31879d.f119836a.m94566a()).m146494a(), new C46501u.a("ValuePropBannerCardItem", C41062e.m123518e("ValuePropBannerCardItem")).m146496c(C78289n.f320686a.m245946a()).m146494a(), new C46501u.a("HomeCarouselItem", C41062e.m123518e("HomeCarouselItem")).m146496c(C31942s2.f120049a.m94629a()).m146494a());
        __items = listM123530q;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("EGDSButton", C41063f.m123530q("EGDSOverlayButton", "EGDSSearchFormButton", "FlightsActionButton", "FlightsDialogTrigger", "FlightsExperienceActionButton", "FlightsSmartShoppingActionButton", "InsurTechExperienceDialogTrigger", "PackageUIActionDialogFooterButton", "PackageUIHideSearchFormAction", "PackageUITravelGuideButton", "SupplyCancelWaiverActionButton", "SupplyContentLinkStyleButton", ProfileCompletenessDataTransformerKt.PRIMARY_BUTTON_TYPE, "UISecondaryButton", ProfileCompletenessDataTransformerKt.SECONDARY_BUTTON_TYPE));
        C31943t c31943t = C31943t.f120053a;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c31943t.m94630a()).m146494a());
        __previousButton = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSButton", C41063f.m123530q("EGDSOverlayButton", "EGDSSearchFormButton", "FlightsActionButton", "FlightsDialogTrigger", "FlightsExperienceActionButton", "FlightsSmartShoppingActionButton", "InsurTechExperienceDialogTrigger", "PackageUIActionDialogFooterButton", "PackageUIHideSearchFormAction", "PackageUITravelGuideButton", "SupplyCancelWaiverActionButton", "SupplyContentLinkStyleButton", ProfileCompletenessDataTransformerKt.PRIMARY_BUTTON_TYPE, "UISecondaryButton", ProfileCompletenessDataTransformerKt.SECONDARY_BUTTON_TYPE)).m146496c(c31943t.m94630a()).m146494a());
        __nextButton = listM123530q3;
        C46499t c46499tM146484c2 = new C46499t.a("carouselId", companion.m149368a()).m146484c();
        C46499t c46499tM146484c3 = new C46499t.a("items", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(il0.INSTANCE.m151671a())))).m146486e(listM123530q).m146484c();
        bl0.Companion companion2 = bl0.INSTANCE;
        __root = C41063f.m123530q(c46499tM146484c2, c46499tM146484c3, new C46499t.a("previousButton", companion2.m147853a()).m146486e(listM123530q2).m146484c(), new C46499t.a("nextButton", companion2.m147853a()).m146486e(listM123530q3).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m94645a() {
        return __root;
    }
}
