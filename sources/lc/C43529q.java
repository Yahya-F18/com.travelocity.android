package lc;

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
import md0.C48157h7;
import md0.bl0;
import md0.ef1;
import md0.ye1;
import org.jetbrains.annotations.NotNull;
import p288he.C31943t;

/* compiled from: AffiliatesActionButtonSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m122960d2 = {"Llc/q;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__button", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__action", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lc.q */
/* loaded from: classes12.dex */
public final class C43529q {

    /* renamed from: a */
    @NotNull
    public static final C43529q f174188a = new C43529q();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __button;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __action;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: e */
    public static final int f174192e;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSButton", C41063f.m123530q("EGDSOverlayButton", "EGDSSearchFormButton", "FlightsActionButton", "FlightsDialogTrigger", "FlightsExperienceActionButton", "FlightsSmartShoppingActionButton", "InsurTechExperienceDialogTrigger", "PackageUIActionDialogFooterButton", "PackageUIHideSearchFormAction", "PackageUITravelGuideButton", "SupplyCancelWaiverActionButton", "SupplyContentLinkStyleButton", ProfileCompletenessDataTransformerKt.PRIMARY_BUTTON_TYPE, "UISecondaryButton", ProfileCompletenessDataTransformerKt.SECONDARY_BUTTON_TYPE)).m146496c(C31943t.f120053a.m94630a()).m146494a());
        __button = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("AffiliatesBackAction", C41062e.m123518e("AffiliatesBackAction")).m146496c(C43445f5.f173700a.m136849a()).m146494a(), new C46501u.a("AffiliatesCancelAction", C41062e.m123518e("AffiliatesCancelAction")).m146496c(C43454g5.f173745a.m136858a()).m146494a(), new C46501u.a("AffiliatesCloseAction", C41062e.m123518e("AffiliatesCloseAction")).m146496c(C43449g0.f173719a.m136853a()).m146494a(), new C46501u.a("AffiliatesCloseToolbarAction", C41062e.m123518e("AffiliatesCloseToolbarAction")).m146496c(C43458h0.f173778a.m136862a()).m146494a(), new C46501u.a("AffiliatesCopyLinkAction", C41062e.m123518e("AffiliatesCopyLinkAction")).m146496c(C43602z0.f174599a.m137006a()).m146494a(), new C46501u.a("AffiliatesCreateLinkAction", C41062e.m123518e("AffiliatesCreateLinkAction")).m146496c(C43459h1.f173783a.m136863a()).m146494a(), new C46501u.a("AffiliatesCreateTagSaveAction", C41062e.m123518e("AffiliatesCreateTagSaveAction")).m146496c(C43483k1.f173905a.m136887a()).m146494a(), new C46501u.a("AffiliatesDeleteAction", C41062e.m123518e("AffiliatesDeleteAction")).m146496c(C43499m1.f174012a.m136903a()).m146494a(), new C46501u.a("AffiliatesDownloadImageAction", C41062e.m123518e("AffiliatesDownloadImageAction")).m146496c(C43539r1.f174252a.m136943a()).m146494a(), new C46501u.a("AffiliatesLinkAccountAction", C41062e.m123518e("AffiliatesLinkAccountAction")).m146496c(C43398a3.f173459a.m136802a()).m146494a(), new C46501u.a("AffiliatesNavigateAction", C41062e.m123518e("AffiliatesNavigateAction")).m146496c(C43477j3.f173878a.m136881a()).m146494a(), new C46501u.a("AffiliatesOpenMenuAction", C41062e.m123518e("AffiliatesOpenMenuAction")).m146496c(C43525p3.f174162a.m136929a()).m146494a(), new C46501u.a("AffiliatesOpenCloseToolbarDialogAction", C41062e.m123518e("AffiliatesOpenCloseToolbarDialogAction")).m146496c(C43501m3.f174021a.m136905a()).m146494a(), new C46501u.a("AffiliatesOpenPartnerDetailsAction", C41062e.m123518e("AffiliatesOpenPartnerDetailsAction")).m146496c(C43541r3.f174272a.m136945a()).m146494a(), new C46501u.a("AffiliatesOpenToolboxAction", C41062e.m123518e("AffiliatesOpenToolboxAction")).m146496c(C43549s3.f174327a.m136953a()).m146494a(), new C46501u.a("AffiliatesOutwardLinkAction", C41062e.m123518e("AffiliatesOutwardLinkAction")).m146496c(C43557t3.f174363a.m136961a()).m146494a(), new C46501u.a("AffiliatesSaveAction", C41062e.m123518e("AffiliatesSaveAction")).m146496c(C43444f4.f173696a.m136848a()).m146494a(), new C46501u.a("AffiliatesShareLinkAction", C41062e.m123518e("AffiliatesShareLinkAction")).m146496c(C43470i4.f173839a.m136874a()).m146494a(), new C46501u.a("AffiliatesShowCollectionFormAction", C41062e.m123518e("AffiliatesShowCollectionFormAction")).m146496c(C43494l4.f173979a.m136898a()).m146494a(), new C46501u.a("AffiliatesShowCollectionItemFormAction", C41062e.m123518e("AffiliatesShowCollectionItemFormAction")).m146496c(C43502m4.f174025a.m136906a()).m146494a(), new C46501u.a("AffiliatesShowDownloadImagesGalleryFormAction", C41062e.m123518e("AffiliatesShowDownloadImagesGalleryFormAction")).m146496c(C43558t4.f174367a.m136962a()).m146494a(), new C46501u.a("AffiliatesShowHighlightedReviewsInfoAction", C41062e.m123518e("AffiliatesShowHighlightedReviewsInfoAction")).m146496c(C43566u4.f174402a.m136970a()).m146494a(), new C46501u.a("AffiliatesSignInFirstAction", C41062e.m123518e("AffiliatesSignInFirstAction")).m146496c(C43590x4.f174547a.m136994a()).m146494a(), new C46501u.a("AffiliatesVanityLinkSaveAction", C41062e.m123518e("AffiliatesVanityLinkSaveAction")).m146496c(C43455g6.f173749a.m136859a()).m146494a(), new C46501u.a("AffiliatesViewStatsAction", C41062e.m123518e("AffiliatesViewStatsAction")).m146496c(C43552s6.f174339a.m136956a()).m146494a(), new C46501u.a("AffiliatesBackAction", C41062e.m123518e("AffiliatesBackAction")).m146496c(C43577w.f174486a.m136981a()).m146494a());
        __action = listM123530q2;
        __root = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("button", C46503v.m146498b(bl0.INSTANCE.m147853a())).m146486e(listM123530q).m146484c(), new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("showActionProgress", ye1.INSTANCE.m162790a()).m146484c(), new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("action", C46503v.m146498b(C48157h7.INSTANCE.m150932a())).m146486e(listM123530q2).m146484c());
        f174192e = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m136933a() {
        return __root;
    }
}
