package p266gc;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.launch.profilecompleteness.ProfileCompletenessDataTransformerKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import lc.C43449g0;
import lc.C43557t3;
import lc.C43601z;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.C46761ai;
import md0.C46911b7;
import md0.C47949g7;
import md0.C48157h7;
import md0.C49045li;
import md0.C51271wb;
import md0.C51479xb;
import md0.bl0;
import md0.ef1;
import md0.pm0;
import md0.xm1;
import org.jetbrains.annotations.NotNull;
import p288he.C31896h0;
import p288he.C31943t;
import p405le.C43682z;

/* compiled from: AffiliatesTravelerCollectionItemFragmentSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b*\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0007R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0007R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0007R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0007R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0007R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0007R\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0007R\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u0007R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u0007R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010\u0007R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010\u0007R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010\u0007R\u001d\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b+\u0010\u0007\u001a\u0004\b,\u0010-¨\u0006/"}, m122960d2 = {"Lgc/w;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__collectionItemBadges", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__image", "d", "__button", "e", "__action", PhoneLaunchActivity.TAG, "__dismissButton", "g", "__button1", "h", "__action1", "i", "__bookNowButtonV2", "j", "__button2", "k", "__action2", "l", "__bookNowButton", "m", "__shareButton", "n", "__collapseAction", "o", "__expandAction", "p", "__textControl", "q", "__descriptionContent", "r", "__productInfo", "s", "__tripsSaveItem", "t", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: gc.w */
/* loaded from: classes12.dex */
public final class C29320w {

    /* renamed from: a */
    @NotNull
    public static final C29320w f109366a = new C29320w();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __collectionItemBadges;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __image;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __button;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __action;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __dismissButton;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __button1;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __action1;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __bookNowButtonV2;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __button2;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __action2;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __bookNowButton;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __shareButton;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __collapseAction;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __expandAction;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __textControl;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __descriptionContent;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __productInfo;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __tripsSaveItem;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: u */
    public static final int f109386u;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("AffiliatesBadge", C41062e.m123518e("AffiliatesBadge")).m146496c(C29284c.f109154a.m87182a()).m146494a());
        __collectionItemBadges = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Image", C41062e.m123518e("Image")).m146496c(C43682z.f174896a.m137118a()).m146494a());
        __image = listM123530q2;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("EGDSButton", C41063f.m123530q("EGDSOverlayButton", "EGDSSearchFormButton", "FlightsActionButton", "FlightsDialogTrigger", "FlightsExperienceActionButton", "FlightsSmartShoppingActionButton", "InsurTechExperienceDialogTrigger", "PackageUIActionDialogFooterButton", "PackageUIHideSearchFormAction", "PackageUITravelGuideButton", "SupplyCancelWaiverActionButton", "SupplyContentLinkStyleButton", ProfileCompletenessDataTransformerKt.PRIMARY_BUTTON_TYPE, "UISecondaryButton", ProfileCompletenessDataTransformerKt.SECONDARY_BUTTON_TYPE));
        C31943t c31943t = C31943t.f120053a;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c31943t.m94630a()).m146494a());
        __button = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("AffiliatesCloseAction", C41062e.m123518e("AffiliatesCloseAction")).m146496c(C43449g0.f173719a.m136853a()).m146494a());
        __action = listM123530q4;
        bl0.Companion companion2 = bl0.INSTANCE;
        C46499t c46499tM146484c2 = new C46499t.a("button", C46503v.m146498b(companion2.m147853a())).m146486e(listM123530q3).m146484c();
        C48157h7.Companion companion3 = C48157h7.INSTANCE;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(c46499tM146484c2, new C46499t.a("action", C46503v.m146498b(companion3.m150932a())).m146486e(listM123530q4).m146484c());
        __dismissButton = listM123530q5;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSButton", C41063f.m123530q("EGDSOverlayButton", "EGDSSearchFormButton", "FlightsActionButton", "FlightsDialogTrigger", "FlightsExperienceActionButton", "FlightsSmartShoppingActionButton", "InsurTechExperienceDialogTrigger", "PackageUIActionDialogFooterButton", "PackageUIHideSearchFormAction", "PackageUITravelGuideButton", "SupplyCancelWaiverActionButton", "SupplyContentLinkStyleButton", ProfileCompletenessDataTransformerKt.PRIMARY_BUTTON_TYPE, "UISecondaryButton", ProfileCompletenessDataTransformerKt.SECONDARY_BUTTON_TYPE)).m146496c(c31943t.m94630a()).m146494a());
        __button1 = listM123530q6;
        C46499t c46499tM146484c3 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar2 = new C46501u.a("AffiliatesOutwardLinkAction", C41062e.m123518e("AffiliatesOutwardLinkAction"));
        C43557t3 c43557t3 = C43557t3.f174363a;
        List<AbstractC46511z> listM123530q7 = C41063f.m123530q(c46499tM146484c3, aVar2.m146496c(c43557t3.m136961a()).m146494a());
        __action1 = listM123530q7;
        List<AbstractC46511z> listM123530q8 = C41063f.m123530q(new C46499t.a("button", C46503v.m146498b(companion2.m147853a())).m146486e(listM123530q6).m146484c(), new C46499t.a("action", C46503v.m146498b(companion3.m150932a())).m146486e(listM123530q7).m146484c());
        __bookNowButtonV2 = listM123530q8;
        List<AbstractC46511z> listM123530q9 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSButton", C41063f.m123530q("EGDSOverlayButton", "EGDSSearchFormButton", "FlightsActionButton", "FlightsDialogTrigger", "FlightsExperienceActionButton", "FlightsSmartShoppingActionButton", "InsurTechExperienceDialogTrigger", "PackageUIActionDialogFooterButton", "PackageUIHideSearchFormAction", "PackageUITravelGuideButton", "SupplyCancelWaiverActionButton", "SupplyContentLinkStyleButton", ProfileCompletenessDataTransformerKt.PRIMARY_BUTTON_TYPE, "UISecondaryButton", ProfileCompletenessDataTransformerKt.SECONDARY_BUTTON_TYPE)).m146496c(c31943t.m94630a()).m146494a());
        __button2 = listM123530q9;
        List<AbstractC46511z> listM123530q10 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("AffiliatesOutwardLinkAction", C41062e.m123518e("AffiliatesOutwardLinkAction")).m146496c(c43557t3.m136961a()).m146494a());
        __action2 = listM123530q10;
        List<AbstractC46511z> listM123530q11 = C41063f.m123530q(new C46499t.a("button", C46503v.m146498b(companion2.m147853a())).m146486e(listM123530q9).m146484c(), new C46499t.a("action", C46503v.m146498b(companion3.m150932a())).m146486e(listM123530q10).m146484c());
        __bookNowButton = listM123530q11;
        List<AbstractC46511z> listM123530q12 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("AffiliatesButton", C41062e.m123518e("AffiliatesButton")).m146496c(C43601z.f174594a.m137005a()).m146494a());
        __shareButton = listM123530q12;
        C46499t c46499tM146484c4 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar3 = new C46501u.a("AffiliatesExpandoTextAction", C41062e.m123518e("AffiliatesExpandoTextAction"));
        C29296i c29296i = C29296i.f109210a;
        List<AbstractC46511z> listM123530q13 = C41063f.m123530q(c46499tM146484c4, aVar3.m146496c(c29296i.m87194a()).m146494a());
        __collapseAction = listM123530q13;
        List<AbstractC46511z> listM123530q14 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("AffiliatesExpandoTextAction", C41062e.m123518e("AffiliatesExpandoTextAction")).m146496c(c29296i.m87194a()).m146494a());
        __expandAction = listM123530q14;
        List<AbstractC46511z> listM123530q15 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSExpandoPeek", C41062e.m123518e("EGDSExpandoPeek")).m146496c(C31896h0.f119896a.m94583a()).m146494a());
        __textControl = listM123530q15;
        C51271wb.Companion companion4 = C51271wb.INSTANCE;
        List<AbstractC46511z> listM123530q16 = C41063f.m123530q(new C46499t.a("collapseAction", C46503v.m146498b(companion4.m161653a())).m146486e(listM123530q13).m146484c(), new C46499t.a("expandAction", C46503v.m146498b(companion4.m161653a())).m146486e(listM123530q14).m146484c(), new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("textControl", C46503v.m146498b(pm0.INSTANCE.m155710a())).m146486e(listM123530q15).m146484c());
        __descriptionContent = listM123530q16;
        List<AbstractC46511z> listM123530q17 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("AffiliatesTravelerCollectionItemProductInfo", C41062e.m123518e("AffiliatesTravelerCollectionItemLodgingInfo")).m146496c(C29322y.f109393a.m87220a()).m146494a());
        __productInfo = listM123530q17;
        List<AbstractC46511z> listM123530q18 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("AffiliatesTripsSaveItem", C41062e.m123518e("AffiliatesTripsSaveItem")).m146496c(C29283b0.f109148a.m87181a()).m146494a());
        __tripsSaveItem = listM123530q18;
        C46499t c46499tM146484c5 = new C46499t.a("itemId", C46503v.m146498b(companion.m149368a())).m146484c();
        C46499t c46499tM146484c6 = new C46499t.a("collectionItemBadges", C46503v.m146497a(C46503v.m146498b(C46911b7.INSTANCE.m147674a()))).m146486e(listM123530q).m146484c();
        C46499t c46499tM146484c7 = new C46499t.a(ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, xm1.INSTANCE.m162376a()).m146486e(listM123530q2).m146484c();
        C47949g7.Companion companion5 = C47949g7.INSTANCE;
        __root = C41063f.m123530q(c46499tM146484c5, c46499tM146484c6, c46499tM146484c7, new C46499t.a("dismissButton", C46503v.m146498b(companion5.m150370a())).m146486e(listM123530q5).m146484c(), new C46499t.a("bookNowButtonV2", C46503v.m146498b(companion5.m150370a())).m146486e(listM123530q8).m146484c(), new C46499t.a("bookNowButton", C46503v.m146498b(companion5.m150370a())).m146486e(listM123530q11).m146484c(), new C46499t.a("shareButton", C46503v.m146498b(companion5.m150370a())).m146486e(listM123530q12).m146484c(), new C46499t.a("name", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("descriptionContent", C51479xb.INSTANCE.m162210a()).m146486e(listM123530q16).m146484c(), new C46499t.a("positionLabel", companion.m149368a()).m146484c(), new C46499t.a("productInfo", C46761ai.INSTANCE.m147257a()).m146486e(listM123530q17).m146484c(), new C46499t.a("tripsSaveItem", C49045li.INSTANCE.m153283a()).m146486e(listM123530q18).m146484c(), new C46499t.a("visuallyHiddenSummaryHeadingAccessibilityLabel", companion.m149368a()).m146484c(), new C46499t.a("visuallyHiddenSummaryHeadingAccessibilityLabelV2", companion.m149368a()).m146484c(), new C46499t.a("visuallyHiddenCollectionControlHeadingAccessibilityLabel", companion.m149368a()).m146484c(), new C46499t.a("visuallyHiddenPropertyControlsHeadingAccessibilityLabel", companion.m149368a()).m146484c(), new C46499t.a("visuallyHiddenPropertyDescriptionHeadingAccessibilityLabel", companion.m149368a()).m146484c());
        f109386u = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m87218a() {
        return __root;
    }
}
