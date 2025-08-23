package lc;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.launch.profilecompleteness.ProfileCompletenessDataTransformerKt;
import com.expedia.cars.utils.CarsTestingTags;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.DialogElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.C47949g7;
import md0.C48157h7;
import md0.C48208hg;
import md0.C50639t7;
import md0.C50869uc;
import md0.bl0;
import md0.ef1;
import md0.th1;
import md0.ye1;
import org.jetbrains.annotations.NotNull;
import p405le.C43680x;
import se.C68408k6;

/* compiled from: AffiliatesInitiateAccountLinkConnectionExistsResponseSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0018\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0007R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0007R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0007R\u001d\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0007\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, m122960d2 = {"Llc/p2;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__onAffiliatesState", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__affiliatesState", "d", "__closeAction", "e", "__button", PhoneLaunchActivity.TAG, "__onAffiliatesButton", "g", "__action", "h", "__continueButton", "i", "__icon", "j", "__impressionAnalytics", "k", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lc.p2 */
/* loaded from: classes12.dex */
public final class C43524p2 {

    /* renamed from: a */
    @NotNull
    public static final C43524p2 f174150a = new C43524p2();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onAffiliatesState;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __affiliatesState;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __closeAction;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __button;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onAffiliatesButton;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __action;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __continueButton;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __icon;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __impressionAnalytics;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: l */
    public static final int f174161l;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a("token", C46503v.m146498b(companion.m149368a())).m146484c());
        __onAffiliatesState = listM123518e;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("AffiliatesState", C41062e.m123518e("AffiliatesState")).m146496c(listM123518e).m146494a());
        __affiliatesState = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("AffiliatesCloseAction", C41062e.m123518e("AffiliatesCloseAction")).m146496c(C43449g0.f173719a.m136853a()).m146494a());
        __closeAction = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSButton", C41063f.m123530q("EGDSOverlayButton", "EGDSSearchFormButton", "FlightsActionButton", "FlightsDialogTrigger", "FlightsExperienceActionButton", "FlightsSmartShoppingActionButton", "InsurTechExperienceDialogTrigger", "PackageUIActionDialogFooterButton", "PackageUIHideSearchFormAction", "PackageUITravelGuideButton", "SupplyCancelWaiverActionButton", "SupplyContentLinkStyleButton", ProfileCompletenessDataTransformerKt.PRIMARY_BUTTON_TYPE, "UISecondaryButton", ProfileCompletenessDataTransformerKt.SECONDARY_BUTTON_TYPE)).m146496c(C68408k6.f273984a.m214316a()).m146494a());
        __button = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("button", C46503v.m146498b(bl0.INSTANCE.m147853a())).m146486e(listM123530q3).m146484c(), new C46499t.a("showActionProgress", ye1.INSTANCE.m162790a()).m146484c());
        __onAffiliatesButton = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("AffiliatesButtonAction", C41063f.m123530q("AffiliatesAddOrRemoveCollectionItemAction", "AffiliatesAddToCollectionAction", "AffiliatesBackAction", "AffiliatesCancelAction", "AffiliatesCloseAction", "AffiliatesCloseToolbarAction", "AffiliatesCollectionDeleteAction", "AffiliatesCollectionEditAction", "AffiliatesCollectionItemDeleteAction", "AffiliatesCollectionItemEditAction", "AffiliatesCollectionVisibilityEditAction", "AffiliatesCopyLinkAction", "AffiliatesCreateCollectionWithItemAction", "AffiliatesCreateLinkAction", "AffiliatesCreateTagSaveAction", "AffiliatesCustomLinkSaveAction", "AffiliatesDeleteAction", "AffiliatesDownloadImageAction", "AffiliatesEditAction", "AffiliatesInwardLinkAction", "AffiliatesLinkAccountAction", "AffiliatesNavigateAction", "AffiliatesOpenCloseToolbarDialogAction", "AffiliatesOpenMapAction", "AffiliatesOpenMenuAction", "AffiliatesOpenNativeSettingsAction", "AffiliatesOpenPartnerDetailsAction", "AffiliatesOpenToolboxAction", "AffiliatesOutwardLinkAction", "AffiliatesSaveAction", "AffiliatesSelectVideoAction", "AffiliatesShareLinkAction", "AffiliatesShowCollectionFormAction", "AffiliatesShowCollectionItemFormAction", "AffiliatesShowConfirmationDialogAction", "AffiliatesShowDialogAction", "AffiliatesShowDownloadImagesGalleryFormAction", "AffiliatesShowHighlightedReviewsInfoAction", "AffiliatesShowInitiateAddOrRemoveCollectionItemAction", "AffiliatesSignInFirstAction", "AffiliatesSubmitAction", "AffiliatesVanityLinkSaveAction", "AffiliatesViewCollectionAction", "AffiliatesViewStatsAction")).m146496c(C43593y.f174559a.m136997a()).m146494a());
        __action = listM123530q5;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("AffiliatesButton", C41062e.m123518e("AffiliatesButton")).m146496c(listM123530q4).m146494a(), new C46499t.a("action", C46503v.m146498b(C48157h7.INSTANCE.m150932a())).m146486e(listM123530q5).m146484c());
        __continueButton = listM123530q6;
        List<AbstractC46511z> listM123530q7 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Icon", C41062e.m123518e("Icon")).m146496c(C43680x.f174892a.m137116a()).m146494a());
        __icon = listM123530q7;
        List<AbstractC46511z> listM123530q8 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("AffiliatesImpressionAnalyticEvent", C41062e.m123518e("AffiliatesImpressionAnalyticEvent")).m146496c(C43508n2.f174054a.m136912a()).m146494a());
        __impressionAnalytics = listM123530q8;
        __root = C41063f.m123530q(new C46499t.a("affiliatesState", C46503v.m146498b(C48208hg.INSTANCE.m151045a())).m146486e(listM123530q).m146484c(), new C46499t.a(DialogElement.JSON_PROPERTY_CLOSE_ACTION, C46503v.m146498b(C50639t7.INSTANCE.m158428a())).m146486e(listM123530q2).m146484c(), new C46499t.a(CarsTestingTags.CONTINUE_BUTTON, C46503v.m146498b(C47949g7.INSTANCE.m150370a())).m146486e(listM123530q6).m146484c(), new C46499t.a("heading", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a(IconElement.JSON_PROPERTY_ICON, C46503v.m146498b(th1.INSTANCE.m158586a())).m146486e(listM123530q7).m146484c(), new C46499t.a(GrowthMobileProviderImpl.MESSAGE, C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("impressionAnalytics", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(C50869uc.INSTANCE.m159077a())))).m146486e(listM123530q8).m146484c());
        f174161l = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m136928a() {
        return __root;
    }
}
