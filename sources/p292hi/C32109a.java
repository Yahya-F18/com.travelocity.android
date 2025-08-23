package p292hi;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.launch.profilecompleteness.ProfileCompletenessDataTransformerKt;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import gi.C30142b;
import gi.C30143c;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46464b0;
import ma.C46491p;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.cn0;
import md0.ef1;
import md0.h80;
import md0.j80;
import md0.m90;
import md0.mo0;
import md0.q70;
import md0.th1;
import md0.v33;
import md0.x70;
import md0.xm1;
import org.jetbrains.annotations.NotNull;
import p288he.C31943t;
import p288he.C31944t0;
import p405le.C43680x;
import p405le.C43682z;

/* compiled from: CreditCardApplicationPlacementQuerySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\"\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0007R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0007R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0007R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0007R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0007R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0007R\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0007R\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u0007R\u001d\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b#\u0010\u0007\u001a\u0004\b$\u0010%¨\u0006'"}, m122960d2 = {"Lhi/a;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__onEGDSInlineLink", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__cardFeeLink", "d", "__onImage", "e", "__cardImage", PhoneLaunchActivity.TAG, "__onCreditCardButton", "g", "__button", "h", "__cta", "i", "__onIcon", "j", "__ctaIcon", "k", "__onEGDSPlainText", "l", "__headingClaim", "m", "__subHeadingClaim", "n", "__bookingBreakdown", "o", "__creditCardApplicationPlacement", "p", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hi.a */
/* loaded from: classes13.dex */
public final class C32109a {

    /* renamed from: a */
    @NotNull
    public static final C32109a f120755a = new C32109a();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onEGDSInlineLink;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __cardFeeLink;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onImage;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __cardImage;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onCreditCardButton;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __button;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __cta;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onIcon;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __ctaIcon;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onEGDSPlainText;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __headingClaim;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __subHeadingClaim;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __bookingBreakdown;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __creditCardApplicationPlacement;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: q */
    public static final int f120771q;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSInlineLink", C41062e.m123518e("EGDSInlineLink")).m146496c(C31944t0.f120057a.m94631a()).m146494a());
        __onEGDSInlineLink = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSInlineLink", C41062e.m123518e("EGDSInlineLink")).m146496c(listM123530q).m146494a());
        __cardFeeLink = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Image", C41062e.m123518e("Image")).m146496c(C43682z.f174896a.m137118a()).m146494a());
        __onImage = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Image", C41062e.m123518e("Image")).m146496c(listM123530q3).m146494a());
        __cardImage = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSButton", C41063f.m123530q("EGDSOverlayButton", "EGDSSearchFormButton", "FlightsActionButton", "FlightsDialogTrigger", "FlightsExperienceActionButton", "FlightsSmartShoppingActionButton", "InsurTechExperienceDialogTrigger", "PackageUIActionDialogFooterButton", "PackageUIHideSearchFormAction", "PackageUITravelGuideButton", "SupplyCancelWaiverActionButton", "SupplyContentLinkStyleButton", ProfileCompletenessDataTransformerKt.PRIMARY_BUTTON_TYPE, "UISecondaryButton", ProfileCompletenessDataTransformerKt.SECONDARY_BUTTON_TYPE)).m146496c(C31943t.f120053a.m94630a()).m146494a());
        __onCreditCardButton = listM123530q5;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("CreditCardButton", C41063f.m123530q(ProfileCompletenessDataTransformerKt.PRIMARY_BUTTON_TYPE, "UISecondaryButton", ProfileCompletenessDataTransformerKt.SECONDARY_BUTTON_TYPE)).m146496c(listM123530q5).m146494a());
        __button = listM123530q6;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a("button", C46503v.m146498b(j80.INSTANCE.m152024a())).m146486e(listM123530q6).m146484c());
        __cta = listM123518e;
        List<AbstractC46511z> listM123530q7 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Icon", C41062e.m123518e("Icon")).m146496c(C43680x.f174892a.m137116a()).m146494a());
        __onIcon = listM123530q7;
        List<AbstractC46511z> listM123530q8 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Icon", C41062e.m123518e("Icon")).m146496c(listM123530q7).m146494a());
        __ctaIcon = listM123530q8;
        List<AbstractC46511z> listM123530q9 = C41063f.m123530q(new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a(Constants.HOTEL_FILTER_ACCESSIBILITY, companion.m149368a()).m146484c());
        __onEGDSPlainText = listM123530q9;
        List<AbstractC46511z> listM123530q10 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSPlainText", C41062e.m123518e("EGDSPlainText")).m146496c(listM123530q9).m146494a());
        __headingClaim = listM123530q10;
        List<AbstractC46511z> listM123530q11 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("CreditCardIconText", C41062e.m123518e("CreditCardIconText")).m146496c(C30143c.f112607a.m89935a()).m146494a());
        __subHeadingClaim = listM123530q11;
        List<AbstractC46511z> listM123530q12 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("CreditCardBookingBreakdown", C41062e.m123518e("CreditCardBookingBreakdown")).m146496c(C30142b.f112602a.m89934a()).m146494a());
        __bookingBreakdown = listM123530q12;
        List<AbstractC46511z> listM123530q13 = C41063f.m123530q(new C46499t.a("accessibilityHeading", companion.m149368a()).m146484c(), new C46499t.a("applicationPageUrl", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("termsClaim", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("cardFeeLink", C46503v.m146498b(cn0.INSTANCE.m148408a())).m146486e(listM123530q2).m146484c(), new C46499t.a("cardImage", C46503v.m146498b(xm1.INSTANCE.m162376a())).m146486e(listM123530q4).m146484c(), new C46499t.a("cta", x70.INSTANCE.m162154a()).m146486e(listM123518e).m146484c(), new C46499t.a("ctaIcon", th1.INSTANCE.m158586a()).m146486e(listM123530q8).m146484c(), new C46499t.a("ctaAccessibility", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("ctaMessage", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("featuredHeading", companion.m149368a()).m146484c(), new C46499t.a("headingClaim", C46503v.m146498b(mo0.INSTANCE.m153949a())).m146486e(listM123530q10).m146484c(), new C46499t.a("subHeadingClaim", C46503v.m146498b(m90.INSTANCE.m153744a())).m146486e(listM123530q11).m146484c(), new C46499t.a("termsClaim", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("bookingBreakdown", h80.INSTANCE.m150946a()).m146486e(listM123530q12).m146484c());
        __creditCardApplicationPlacement = listM123530q13;
        C46499t.a aVar = new C46499t.a("creditCardApplicationPlacement", q70.INSTANCE.m156050a());
        v33.Companion companion2 = v33.INSTANCE;
        __root = C41062e.m123518e(aVar.m146483b(C41063f.m123530q(new C46491p.a(companion2.m160734i2()).m146463b(new C46464b0("checkoutSessionId")).m146462a(), new C46491p.a(companion2.m160748j2()).m146463b(new C46464b0("context")).m146462a())).m146486e(listM123530q13).m146484c());
        f120771q = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m95068a() {
        return __root;
    }
}
