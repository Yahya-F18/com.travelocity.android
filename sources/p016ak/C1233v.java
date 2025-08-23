package p016ak;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.launch.profilecompleteness.ProfileCompletenessDataTransformerKt;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.a10;
import md0.bg0;
import md0.d52;
import md0.ef1;
import md0.f52;
import md0.g52;
import md0.h52;
import md0.j52;
import md0.jq4;
import md0.kr4;
import md0.lp0;
import md0.m62;
import md0.mp0;
import md0.np0;
import md0.q62;
import md0.u82;
import md0.vq0;
import md0.xm1;
import md0.xq4;
import org.jetbrains.annotations.NotNull;
import p288he.C31920n0;
import p288he.C31941s1;
import p288he.C31960x1;
import p405le.C43643d;
import p405le.C43644d0;
import p405le.C43664n0;
import p405le.C43666o0;
import p405le.C43673s;
import p405le.C43682z;

/* compiled from: LoyaltyDialogWithTriggerSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b*\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0007R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0007R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0007R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0007R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0007R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0007R\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0007R\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u0007R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u0007R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010\u0007R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010\u0007R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010\u0007R\u001d\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b+\u0010\u0007\u001a\u0004\b,\u0010-¨\u0006/"}, m122960d2 = {"Lak/v;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__analytics", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__action", "d", "__additionalLink", "e", "__closeButton", PhoneLaunchActivity.TAG, "__dismissDialogButton", "g", "__impressionAnalytics", "h", "__image1", "i", "__image", "j", "__marks", "k", "__onLoyaltyDialogMarkGroup", "l", "__contents", "m", "__themeProvider", "n", "__sections", "o", "__closeAnalytics", "p", "__themeProvider1", "q", "__dialog", "r", "__trigger", "s", "__dialogDisplayTypes", "t", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ak.v */
/* loaded from: classes13.dex */
public final class C1233v {

    /* renamed from: a */
    @NotNull
    public static final C1233v f6282a = new C1233v();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __analytics;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __action;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __additionalLink;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __closeButton;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __dismissDialogButton;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __impressionAnalytics;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __image1;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __image;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __marks;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onLoyaltyDialogMarkGroup;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __contents;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __themeProvider;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __sections;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __closeAnalytics;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __themeProvider1;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __dialog;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __trigger;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __dialogDisplayTypes;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics"));
        C43643d c43643d = C43643d.f174768a;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c43643d.m137079a()).m146494a());
        __analytics = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("UILinkAction", C41062e.m123518e("UILinkAction")).m146496c(C43664n0.f174841a.m137100a()).m146494a());
        __action = listM123530q2;
        C46499t c46499tM146484c2 = new C46499t.a(Constants.HOTEL_FILTER_ACCESSIBILITY, companion.m149368a()).m146484c();
        a10.Companion companion2 = a10.INSTANCE;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(c46499tM146484c2, new C46499t.a("analytics", companion2.m147017a()).m146486e(listM123530q).m146484c(), new C46499t.a("primary", companion.m149368a()).m146484c(), new C46499t.a("action", jq4.INSTANCE.m152290a()).m146486e(listM123530q2).m146484c());
        __additionalLink = listM123530q3;
        C46499t c46499tM146484c3 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar2 = new C46501u.a(ProfileCompletenessDataTransformerKt.PRIMARY_BUTTON_TYPE, C41062e.m123518e(ProfileCompletenessDataTransformerKt.PRIMARY_BUTTON_TYPE));
        C43666o0 c43666o0 = C43666o0.f174847a;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(c46499tM146484c3, aVar2.m146496c(c43666o0.m137102a()).m146494a());
        __closeButton = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a(ProfileCompletenessDataTransformerKt.PRIMARY_BUTTON_TYPE, C41062e.m123518e(ProfileCompletenessDataTransformerKt.PRIMARY_BUTTON_TYPE)).m146496c(c43666o0.m137102a()).m146494a());
        __dismissDialogButton = listM123530q5;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics")).m146496c(c43643d.m137079a()).m146494a());
        __impressionAnalytics = listM123530q6;
        List<AbstractC46511z> listM123530q7 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Image", C41062e.m123518e("Image")).m146496c(C43682z.f174896a.m137118a()).m146494a());
        __image1 = listM123530q7;
        List<AbstractC46511z> listM123530q8 = C41063f.m123530q(new C46499t.a(ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, C46503v.m146498b(xm1.INSTANCE.m162376a())).m146486e(listM123530q7).m146484c(), new C46499t.a("position", C46503v.m146498b(h52.INSTANCE.m150913a())).m146484c());
        __image = listM123530q8;
        List<AbstractC46511z> listM123530q9 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Mark", C41062e.m123518e("Mark")).m146496c(C43644d0.f174770a.m137080a()).m146494a());
        __marks = listM123530q9;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a("marks", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(u82.INSTANCE.m159029a())))).m146486e(listM123530q9).m146484c());
        __onLoyaltyDialogMarkGroup = listM123518e;
        List<AbstractC46511z> listM123530q10 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSHeading", C41062e.m123518e("EGDSHeading")).m146496c(C31920n0.f119972a.m94607a()).m146494a(), new C46501u.a("EGDSLoyaltyBadge", C41062e.m123518e("EGDSLoyaltyBadge")).m146496c(C1227t.f6246a.m3772a()).m146494a(), new C46501u.a("EGDSSpannableList", C41062e.m123518e("EGDSSpannableList")).m146496c(C1182e.f6051a.m3727a()).m146494a(), new C46501u.a("EGDSStylizedText", C41062e.m123518e("EGDSStylizedText")).m146496c(C31960x1.f120128a.m94647a()).m146494a(), new C46501u.a("LoyaltyDialogMarkGroup", C41062e.m123518e("LoyaltyDialogMarkGroup")).m146496c(listM123518e).m146494a(), new C46501u.a("LoyaltyDialogTextWithHeader", C41062e.m123518e("LoyaltyDialogTextWithHeader")).m146496c(C1230u.f6262a.m3775a()).m146494a(), new C46501u.a("LoyaltyExpandoListItem", C41062e.m123518e("LoyaltyExpandoListItem")).m146496c(C1235w.f6308a.m3780a()).m146494a());
        __contents = listM123530q10;
        C46499t c46499tM146484c4 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar3 = new C46501u.a("EGDSThemeProvider", C41062e.m123518e("EGDSThemeProvider"));
        C43673s c43673s = C43673s.f174875a;
        List<AbstractC46511z> listM123530q11 = C41063f.m123530q(c46499tM146484c4, aVar3.m146496c(c43673s.m137109a()).m146494a());
        __themeProvider = listM123530q11;
        C46499t c46499tM146484c5 = new C46499t.a(ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, g52.INSTANCE.m150348a()).m146482a("dialogImage").m146486e(listM123530q8).m146484c();
        C46499t c46499tM146484c6 = new C46499t.a("contents", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(d52.INSTANCE.m148696a())))).m146486e(listM123530q10).m146484c();
        vq0.Companion companion3 = vq0.INSTANCE;
        List<AbstractC46511z> listM123530q12 = C41063f.m123530q(c46499tM146484c5, c46499tM146484c6, new C46499t.a("themeProvider", companion3.m161330a()).m146486e(listM123530q11).m146484c(), new C46499t.a("contentAlignment", bg0.INSTANCE.m147795a()).m146484c());
        __sections = listM123530q12;
        List<AbstractC46511z> listM123530q13 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics")).m146496c(c43643d.m137079a()).m146494a());
        __closeAnalytics = listM123530q13;
        List<AbstractC46511z> listM123530q14 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSThemeProvider", C41062e.m123518e("EGDSThemeProvider")).m146496c(c43673s.m137109a()).m146494a());
        __themeProvider1 = listM123530q14;
        List<AbstractC46511z> listM123530q15 = C41063f.m123530q(new C46499t.a("additionalLink", kr4.INSTANCE.m152872a()).m146486e(listM123530q3).m146484c(), new C46499t.a(OTUXParamsKeys.OT_UX_CLOSE_BUTTON, xq4.INSTANCE.m162441a()).m146486e(listM123530q4).m146484c(), new C46499t.a("dismissDialogButton", m62.INSTANCE.m153702a()).m146486e(listM123530q5).m146484c(), new C46499t.a("impressionAnalytics", companion2.m147017a()).m146482a("dialogImpressionAnalytics").m146486e(listM123530q6).m146484c(), new C46499t.a("sections", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(f52.INSTANCE.m149797a())))).m146486e(listM123530q12).m146484c(), new C46499t.a("closeAnalytics", companion2.m147017a()).m146486e(listM123530q13).m146484c(), new C46499t.a("themeProvider", companion3.m161330a()).m146486e(listM123530q14).m146484c());
        __dialog = listM123530q15;
        List<AbstractC46511z> listM123530q16 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("LoyaltyMoreInfoBadgeTrigger", C41062e.m123518e("LoyaltyMoreInfoBadgeTrigger")).m146496c(C1173b.f5978a.m3718a()).m146494a(), new C46501u.a("EGDSStandardLink", C41062e.m123518e("EGDSStandardLink")).m146496c(C31941s1.f120045a.m94628a()).m146494a());
        __trigger = listM123530q16;
        List<AbstractC46511z> listM123530q17 = C41063f.m123530q(new C46499t.a("sheetType", lp0.INSTANCE.m153389a()).m146484c(), new C46499t.a("viewSize", np0.INSTANCE.m154538a()).m146484c());
        __dialogDisplayTypes = listM123530q17;
        __root = C41063f.m123530q(new C46499t.a("dialog", C46503v.m146498b(q62.INSTANCE.m156042a())).m146482a("dialogBody").m146486e(listM123530q15).m146484c(), new C46499t.a("trigger", C46503v.m146498b(j52.INSTANCE.m151988a())).m146486e(listM123530q16).m146484c(), new C46499t.a("dialogDisplayTypes", C46503v.m146497a(C46503v.m146498b(mp0.INSTANCE.m153965a()))).m146486e(listM123530q17).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m3778a() {
        return __root;
    }
}
