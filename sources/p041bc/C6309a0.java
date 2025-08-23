package p041bc;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.launch.profilecompleteness.ProfileCompletenessDataTransformerKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import lc.C43412c;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.C47949g7;
import md0.C48157h7;
import md0.C51867z6;
import md0.EnumC50053qc;
import md0.bl0;
import md0.ef1;
import md0.sq4;
import md0.ye1;
import org.jetbrains.annotations.NotNull;
import p288he.C31943t;

/* compiled from: AffiliatesNavigationBarFragmentsSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0012\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0007\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lbc/a0;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__leadingButton", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__action", "d", "__button", "e", "__trailingButtons", PhoneLaunchActivity.TAG, "__navigationLogo", "g", "__navigationAvatar", "h", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: bc.a0 */
/* loaded from: classes12.dex */
public final class C6309a0 {

    /* renamed from: a */
    @NotNull
    public static final C6309a0 f32876a = new C6309a0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __leadingButton;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __action;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __button;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __trailingButtons;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __navigationLogo;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __navigationAvatar;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: i */
    public static final int f32884i;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("AffiliatesButton", C41062e.m123518e("AffiliatesButton")).m146496c(C43412c.f173525a.m136816a()).m146494a());
        __leadingButton = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("AffiliatesButtonAction", C41063f.m123530q("AffiliatesAddOrRemoveCollectionItemAction", "AffiliatesAddToCollectionAction", "AffiliatesBackAction", "AffiliatesCancelAction", "AffiliatesCloseAction", "AffiliatesCloseToolbarAction", "AffiliatesCollectionDeleteAction", "AffiliatesCollectionEditAction", "AffiliatesCollectionItemDeleteAction", "AffiliatesCollectionItemEditAction", "AffiliatesCollectionVisibilityEditAction", "AffiliatesCopyLinkAction", "AffiliatesCreateCollectionWithItemAction", "AffiliatesCreateLinkAction", "AffiliatesCreateTagSaveAction", "AffiliatesCustomLinkSaveAction", "AffiliatesDeleteAction", "AffiliatesDownloadImageAction", "AffiliatesEditAction", "AffiliatesInwardLinkAction", "AffiliatesLinkAccountAction", "AffiliatesNavigateAction", "AffiliatesOpenCloseToolbarDialogAction", "AffiliatesOpenMapAction", "AffiliatesOpenMenuAction", "AffiliatesOpenNativeSettingsAction", "AffiliatesOpenPartnerDetailsAction", "AffiliatesOpenToolboxAction", "AffiliatesOutwardLinkAction", "AffiliatesSaveAction", "AffiliatesSelectVideoAction", "AffiliatesShareLinkAction", "AffiliatesShowCollectionFormAction", "AffiliatesShowCollectionItemFormAction", "AffiliatesShowConfirmationDialogAction", "AffiliatesShowDialogAction", "AffiliatesShowDownloadImagesGalleryFormAction", "AffiliatesShowHighlightedReviewsInfoAction", "AffiliatesShowInitiateAddOrRemoveCollectionItemAction", "AffiliatesSignInFirstAction", "AffiliatesSubmitAction", "AffiliatesVanityLinkSaveAction", "AffiliatesViewCollectionAction", "AffiliatesViewStatsAction")).m146496c(C6329k0.f32976a.m27691a()).m146494a());
        __action = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSButton", C41063f.m123530q("EGDSOverlayButton", "EGDSSearchFormButton", "FlightsActionButton", "FlightsDialogTrigger", "FlightsExperienceActionButton", "FlightsSmartShoppingActionButton", "InsurTechExperienceDialogTrigger", "PackageUIActionDialogFooterButton", "PackageUIHideSearchFormAction", "PackageUITravelGuideButton", "SupplyCancelWaiverActionButton", "SupplyContentLinkStyleButton", ProfileCompletenessDataTransformerKt.PRIMARY_BUTTON_TYPE, "UISecondaryButton", ProfileCompletenessDataTransformerKt.SECONDARY_BUTTON_TYPE)).m146496c(C31943t.f120053a.m94630a()).m146494a());
        __button = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("action", C46503v.m146498b(C48157h7.INSTANCE.m150932a())).m146486e(listM123530q2).m146484c(), new C46499t.a("iconPlacement", EnumC50053qc.INSTANCE.m156130a()).m146484c(), new C46499t.a("showActionProgress", ye1.INSTANCE.m162790a()).m146484c(), new C46499t.a("button", C46503v.m146498b(bl0.INSTANCE.m147853a())).m146486e(listM123530q3).m146484c());
        __trailingButtons = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Mark", C41062e.m123518e("Mark")).m146496c(C6335n0.f33009a.m27697a()).m146494a());
        __navigationLogo = listM123530q5;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("AffiliatesAvatar", C41062e.m123518e("AffiliatesAvatar")).m146496c(C6314d.f32903a.m27676a()).m146494a());
        __navigationAvatar = listM123530q6;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C47949g7.Companion companion2 = C47949g7.INSTANCE;
        __root = C41063f.m123530q(c46499tM146484c, new C46499t.a("leadingButton", companion2.m150370a()).m146486e(listM123530q).m146484c(), new C46499t.a("navigationTitle", companion.m149368a()).m146484c(), new C46499t.a("trailingButtons", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(companion2.m150370a())))).m146486e(listM123530q4).m146484c(), new C46499t.a("navigationLogo", sq4.INSTANCE.m158149a()).m146486e(listM123530q5).m146484c(), new C46499t.a("navigationAvatar", C51867z6.INSTANCE.m163242a()).m146486e(listM123530q6).m146484c());
        f32884i = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m27671a() {
        return __root;
    }
}
