package lc;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.launch.profilecompleteness.ProfileCompletenessDataTransformerKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.DialogElement;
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
import md0.C50639t7;
import md0.C50869uc;
import md0.C51671y8;
import md0.bl0;
import md0.ef1;
import md0.th1;
import md0.u82;
import md0.ye1;
import org.jetbrains.annotations.NotNull;
import p405le.C43644d0;
import p405le.C43680x;
import se.C68408k6;

/* compiled from: AffiliatesInitiateAccountLinkSuccessResponseSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b$\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0007R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0007R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0007R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0007R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0007R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0007R\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0007R\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u0007R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u0007R\u001d\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b%\u0010\u0007\u001a\u0004\b&\u0010'¨\u0006)"}, m122960d2 = {"Llc/s2;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__onAffiliatesConnectionInfo", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__affiliatesConnectionInfo", "d", "__affiliatesLogo", "e", "__brandLogo", PhoneLaunchActivity.TAG, "__action", "g", "__button", "h", "__onAffiliatesButton", "i", "__cancelButton", "j", "__closeAction", "k", "__action1", "l", "__button1", "m", "__onAffiliatesButton1", "n", "__connectButton", "o", "__impressionAnalytics", "p", "__linkingIcon", "q", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lc.s2 */
/* loaded from: classes12.dex */
public final class C43548s2 {

    /* renamed from: a */
    @NotNull
    public static final C43548s2 f174309a = new C43548s2();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onAffiliatesConnectionInfo;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __affiliatesConnectionInfo;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __affiliatesLogo;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __brandLogo;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __action;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __button;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onAffiliatesButton;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __cancelButton;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __closeAction;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __action1;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __button1;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onAffiliatesButton1;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __connectButton;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __impressionAnalytics;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __linkingIcon;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: r */
    public static final int f174326r;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("companyName", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("companyNameLabel", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("emailAddress", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("emailAddressLabel", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("title", C46503v.m146498b(companion.m149368a())).m146484c());
        __onAffiliatesConnectionInfo = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("AffiliatesConnectionInfo", C41062e.m123518e("AffiliatesConnectionInfo")).m146496c(listM123530q).m146494a());
        __affiliatesConnectionInfo = listM123530q2;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("Mark", C41062e.m123518e("Mark"));
        C43644d0 c43644d0 = C43644d0.f174770a;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c43644d0.m137080a()).m146494a());
        __affiliatesLogo = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Mark", C41062e.m123518e("Mark")).m146496c(c43644d0.m137080a()).m146494a());
        __brandLogo = listM123530q4;
        C46499t c46499tM146484c2 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar2 = new C46501u.a("AffiliatesButtonAction", C41063f.m123530q("AffiliatesAddOrRemoveCollectionItemAction", "AffiliatesAddToCollectionAction", "AffiliatesBackAction", "AffiliatesCancelAction", "AffiliatesCloseAction", "AffiliatesCloseToolbarAction", "AffiliatesCollectionDeleteAction", "AffiliatesCollectionEditAction", "AffiliatesCollectionItemDeleteAction", "AffiliatesCollectionItemEditAction", "AffiliatesCollectionVisibilityEditAction", "AffiliatesCopyLinkAction", "AffiliatesCreateCollectionWithItemAction", "AffiliatesCreateLinkAction", "AffiliatesCreateTagSaveAction", "AffiliatesCustomLinkSaveAction", "AffiliatesDeleteAction", "AffiliatesDownloadImageAction", "AffiliatesEditAction", "AffiliatesInwardLinkAction", "AffiliatesLinkAccountAction", "AffiliatesNavigateAction", "AffiliatesOpenCloseToolbarDialogAction", "AffiliatesOpenMapAction", "AffiliatesOpenMenuAction", "AffiliatesOpenNativeSettingsAction", "AffiliatesOpenPartnerDetailsAction", "AffiliatesOpenToolboxAction", "AffiliatesOutwardLinkAction", "AffiliatesSaveAction", "AffiliatesSelectVideoAction", "AffiliatesShareLinkAction", "AffiliatesShowCollectionFormAction", "AffiliatesShowCollectionItemFormAction", "AffiliatesShowConfirmationDialogAction", "AffiliatesShowDialogAction", "AffiliatesShowDownloadImagesGalleryFormAction", "AffiliatesShowHighlightedReviewsInfoAction", "AffiliatesShowInitiateAddOrRemoveCollectionItemAction", "AffiliatesSignInFirstAction", "AffiliatesSubmitAction", "AffiliatesVanityLinkSaveAction", "AffiliatesViewCollectionAction", "AffiliatesViewStatsAction"));
        C43593y c43593y = C43593y.f174559a;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(c46499tM146484c2, aVar2.m146496c(c43593y.m136997a()).m146494a());
        __action = listM123530q5;
        C46499t c46499tM146484c3 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar3 = new C46501u.a("EGDSButton", C41063f.m123530q("EGDSOverlayButton", "EGDSSearchFormButton", "FlightsActionButton", "FlightsDialogTrigger", "FlightsExperienceActionButton", "FlightsSmartShoppingActionButton", "InsurTechExperienceDialogTrigger", "PackageUIActionDialogFooterButton", "PackageUIHideSearchFormAction", "PackageUITravelGuideButton", "SupplyCancelWaiverActionButton", "SupplyContentLinkStyleButton", ProfileCompletenessDataTransformerKt.PRIMARY_BUTTON_TYPE, "UISecondaryButton", ProfileCompletenessDataTransformerKt.SECONDARY_BUTTON_TYPE));
        C68408k6 c68408k6 = C68408k6.f273984a;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(c46499tM146484c3, aVar3.m146496c(c68408k6.m214316a()).m146494a());
        __button = listM123530q6;
        C48157h7.Companion companion2 = C48157h7.INSTANCE;
        C46499t c46499tM146484c4 = new C46499t.a("action", C46503v.m146498b(companion2.m150932a())).m146486e(listM123530q5).m146484c();
        bl0.Companion companion3 = bl0.INSTANCE;
        C46499t c46499tM146484c5 = new C46499t.a("button", C46503v.m146498b(companion3.m147853a())).m146486e(listM123530q6).m146484c();
        ye1.Companion companion4 = ye1.INSTANCE;
        List<AbstractC46511z> listM123530q7 = C41063f.m123530q(c46499tM146484c4, c46499tM146484c5, new C46499t.a("showActionProgress", companion4.m162790a()).m146484c());
        __onAffiliatesButton = listM123530q7;
        List<AbstractC46511z> listM123530q8 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("AffiliatesButton", C41062e.m123518e("AffiliatesButton")).m146496c(listM123530q7).m146494a());
        __cancelButton = listM123530q8;
        List<AbstractC46511z> listM123530q9 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("AffiliatesCloseAction", C41062e.m123518e("AffiliatesCloseAction")).m146496c(C43449g0.f173719a.m136853a()).m146494a());
        __closeAction = listM123530q9;
        List<AbstractC46511z> listM123530q10 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("AffiliatesButtonAction", C41063f.m123530q("AffiliatesAddOrRemoveCollectionItemAction", "AffiliatesAddToCollectionAction", "AffiliatesBackAction", "AffiliatesCancelAction", "AffiliatesCloseAction", "AffiliatesCloseToolbarAction", "AffiliatesCollectionDeleteAction", "AffiliatesCollectionEditAction", "AffiliatesCollectionItemDeleteAction", "AffiliatesCollectionItemEditAction", "AffiliatesCollectionVisibilityEditAction", "AffiliatesCopyLinkAction", "AffiliatesCreateCollectionWithItemAction", "AffiliatesCreateLinkAction", "AffiliatesCreateTagSaveAction", "AffiliatesCustomLinkSaveAction", "AffiliatesDeleteAction", "AffiliatesDownloadImageAction", "AffiliatesEditAction", "AffiliatesInwardLinkAction", "AffiliatesLinkAccountAction", "AffiliatesNavigateAction", "AffiliatesOpenCloseToolbarDialogAction", "AffiliatesOpenMapAction", "AffiliatesOpenMenuAction", "AffiliatesOpenNativeSettingsAction", "AffiliatesOpenPartnerDetailsAction", "AffiliatesOpenToolboxAction", "AffiliatesOutwardLinkAction", "AffiliatesSaveAction", "AffiliatesSelectVideoAction", "AffiliatesShareLinkAction", "AffiliatesShowCollectionFormAction", "AffiliatesShowCollectionItemFormAction", "AffiliatesShowConfirmationDialogAction", "AffiliatesShowDialogAction", "AffiliatesShowDownloadImagesGalleryFormAction", "AffiliatesShowHighlightedReviewsInfoAction", "AffiliatesShowInitiateAddOrRemoveCollectionItemAction", "AffiliatesSignInFirstAction", "AffiliatesSubmitAction", "AffiliatesVanityLinkSaveAction", "AffiliatesViewCollectionAction", "AffiliatesViewStatsAction")).m146496c(c43593y.m136997a()).m146494a());
        __action1 = listM123530q10;
        List<AbstractC46511z> listM123530q11 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSButton", C41063f.m123530q("EGDSOverlayButton", "EGDSSearchFormButton", "FlightsActionButton", "FlightsDialogTrigger", "FlightsExperienceActionButton", "FlightsSmartShoppingActionButton", "InsurTechExperienceDialogTrigger", "PackageUIActionDialogFooterButton", "PackageUIHideSearchFormAction", "PackageUITravelGuideButton", "SupplyCancelWaiverActionButton", "SupplyContentLinkStyleButton", ProfileCompletenessDataTransformerKt.PRIMARY_BUTTON_TYPE, "UISecondaryButton", ProfileCompletenessDataTransformerKt.SECONDARY_BUTTON_TYPE)).m146496c(c68408k6.m214316a()).m146494a());
        __button1 = listM123530q11;
        List<AbstractC46511z> listM123530q12 = C41063f.m123530q(new C46499t.a("action", C46503v.m146498b(companion2.m150932a())).m146486e(listM123530q10).m146484c(), new C46499t.a("button", C46503v.m146498b(companion3.m147853a())).m146486e(listM123530q11).m146484c(), new C46499t.a("showActionProgress", companion4.m162790a()).m146484c());
        __onAffiliatesButton1 = listM123530q12;
        List<AbstractC46511z> listM123530q13 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("AffiliatesButton", C41062e.m123518e("AffiliatesButton")).m146496c(listM123530q12).m146494a());
        __connectButton = listM123530q13;
        List<AbstractC46511z> listM123530q14 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("AffiliatesImpressionAnalyticEvent", C41062e.m123518e("AffiliatesImpressionAnalyticEvent")).m146496c(C43508n2.f174054a.m136912a()).m146494a());
        __impressionAnalytics = listM123530q14;
        List<AbstractC46511z> listM123530q15 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Icon", C41062e.m123518e("Icon")).m146496c(C43680x.f174892a.m137116a()).m146494a());
        __linkingIcon = listM123530q15;
        C46499t c46499tM146484c6 = new C46499t.a("affiliatesConnectionInfo", C46503v.m146498b(C51671y8.INSTANCE.m162702a())).m146486e(listM123530q2).m146484c();
        u82.Companion companion5 = u82.INSTANCE;
        C46499t c46499tM146484c7 = new C46499t.a("affiliatesLogo", C46503v.m146498b(companion5.m159029a())).m146486e(listM123530q3).m146484c();
        C46499t c46499tM146484c8 = new C46499t.a("brandLogo", C46503v.m146498b(companion5.m159029a())).m146486e(listM123530q4).m146484c();
        C47949g7.Companion companion6 = C47949g7.INSTANCE;
        __root = C41063f.m123530q(c46499tM146484c6, c46499tM146484c7, c46499tM146484c8, new C46499t.a("cancelButton", C46503v.m146498b(companion6.m150370a())).m146486e(listM123530q8).m146484c(), new C46499t.a(DialogElement.JSON_PROPERTY_CLOSE_ACTION, C46503v.m146498b(C50639t7.INSTANCE.m158428a())).m146486e(listM123530q9).m146484c(), new C46499t.a("connectButton", C46503v.m146498b(companion6.m150370a())).m146486e(listM123530q13).m146484c(), new C46499t.a("heading", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("impressionAnalytics", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(C50869uc.INSTANCE.m159077a())))).m146486e(listM123530q14).m146484c(), new C46499t.a("linkingIcon", C46503v.m146498b(th1.INSTANCE.m158586a())).m146486e(listM123530q15).m146484c(), new C46499t.a(GrowthMobileProviderImpl.MESSAGE, C46503v.m146498b(companion.m149368a())).m146484c());
        f174326r = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m136952a() {
        return __root;
    }
}
