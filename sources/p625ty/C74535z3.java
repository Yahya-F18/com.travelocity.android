package p625ty;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ImageElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.salesforce.marketingcloud.storage.p158db.C20312i;
import io.ably.lib.transport.Defaults;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.C51324wk;
import md0.EnumC46996bm;
import md0.a10;
import md0.a12;
import md0.bm0;
import md0.c63;
import md0.dy1;
import md0.ef1;
import md0.i10;
import md0.k23;
import md0.l23;
import md0.m23;
import md0.n23;
import md0.o02;
import md0.p23;
import md0.q82;
import md0.qr4;
import md0.sp0;
import md0.th1;
import md0.tp0;
import md0.u53;
import md0.u82;
import md0.xm1;
import md0.y02;
import org.jetbrains.annotations.NotNull;
import p288he.C31898h2;
import p405le.C43643d;
import p405le.C43645e;
import p405le.C43680x;

/* compiled from: ReviewItemSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b:\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0007R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0007R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0007R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0007R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0007R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0007R\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0007R\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u0007R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u0007R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010\u0007R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010\u0007R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010\u0007R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010\u0007R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010\u0007R\u001a\u00100\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010\u0007R\u001a\u00102\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010\u0007R\u001a\u00104\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010\u0007R\u001a\u00106\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u0010\u0007R\u001a\u00108\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u0010\u0007R\u001a\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010\u0007R\u001d\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b;\u0010\u0007\u001a\u0004\b<\u0010=¨\u0006?"}, m122960d2 = {"Lty/z3;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__reviewScoreWithDescription", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__reviewAuthorAttribution", "d", "__icon", "e", "__themes", PhoneLaunchActivity.TAG, "__exitAnalytics", "g", "__intersectionAnalytics", "h", "__imageClickAnalytics", "i", "__navClickAnalytics", "j", "__photoSection", "k", "__thumbnailClickAnalytics", "l", "__photos", "m", "__text2", "n", "__messages", "o", "__reviewFooter", "p", "__icon1", "q", "__feedbackAnalytics", "r", "__reviewInteractionSections", "s", "__header", "t", "__managementResponses", "u", "__translatedBy", Defaults.ABLY_VERSION_PARAM, "__translationInfo", "w", "__onEGDSStylizedText", "x", "__onEGDSPlainText", "y", "__inlineContent", "z", "__highlightedText", "A", "__impressionAnalytics", "B", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ty.z3 */
/* loaded from: classes15.dex */
public final class C74535z3 {

    /* renamed from: A, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __impressionAnalytics;

    /* renamed from: B, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: C */
    public static final int f301486C;

    /* renamed from: a */
    @NotNull
    public static final C74535z3 f301487a = new C74535z3();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __reviewScoreWithDescription;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __reviewAuthorAttribution;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __icon;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __themes;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __exitAnalytics;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __intersectionAnalytics;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __imageClickAnalytics;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __navClickAnalytics;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __photoSection;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __thumbnailClickAnalytics;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __photos;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __text2;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __messages;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __reviewFooter;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __icon1;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __feedbackAnalytics;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __reviewInteractionSections;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __header;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __managementResponses;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __translatedBy;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __translationInfo;

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onEGDSStylizedText;

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onEGDSPlainText;

    /* renamed from: y, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __inlineContent;

    /* renamed from: z, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __highlightedText;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a(ImageElement.JSON_PROPERTY_ACCESSIBILITY_LABEL, companion.m149368a()).m146484c(), new C46499t.a("value", C46503v.m146498b(companion.m149368a())).m146484c());
        __reviewScoreWithDescription = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a(ImageElement.JSON_PROPERTY_ACCESSIBILITY_LABEL, companion.m149368a()).m146484c(), new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, companion.m149368a()).m146484c());
        __reviewAuthorAttribution = listM123530q2;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("Icon", C41062e.m123518e("Icon"));
        C43680x c43680x = C43680x.f174892a;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c43680x.m137116a()).m146494a());
        __icon = listM123530q3;
        C46499t c46499tM146484c2 = new C46499t.a(PillElement.JSON_PROPERTY_LABEL, companion.m149368a()).m146484c();
        th1.Companion companion2 = th1.INSTANCE;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(c46499tM146484c2, new C46499t.a(IconElement.JSON_PROPERTY_ICON, companion2.m158586a()).m146486e(listM123530q3).m146484c());
        __themes = listM123530q4;
        C46499t c46499tM146484c3 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar2 = new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics"));
        C43643d c43643d = C43643d.f174768a;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(c46499tM146484c3, aVar2.m146496c(c43643d.m137079a()).m146494a());
        __exitAnalytics = listM123530q5;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics")).m146496c(c43643d.m137079a()).m146494a());
        __intersectionAnalytics = listM123530q6;
        List<AbstractC46511z> listM123530q7 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics")).m146496c(c43643d.m137079a()).m146494a());
        __imageClickAnalytics = listM123530q7;
        List<AbstractC46511z> listM123530q8 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics")).m146496c(c43643d.m137079a()).m146494a());
        __navClickAnalytics = listM123530q8;
        a10.Companion companion3 = a10.INSTANCE;
        List<AbstractC46511z> listM123530q9 = C41063f.m123530q(new C46499t.a("exitAnalytics", companion3.m147017a()).m146486e(listM123530q5).m146484c(), new C46499t.a("intersectionAnalytics", companion3.m147017a()).m146486e(listM123530q6).m146484c(), new C46499t.a("imageClickAnalytics", companion3.m147017a()).m146486e(listM123530q7).m146484c(), new C46499t.a("navClickAnalytics", companion3.m147017a()).m146486e(listM123530q8).m146484c());
        __photoSection = listM123530q9;
        List<AbstractC46511z> listM123530q10 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics")).m146496c(c43643d.m137079a()).m146494a());
        __thumbnailClickAnalytics = listM123530q10;
        List<AbstractC46511z> listM123530q11 = C41063f.m123530q(new C46499t.a("description", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a(ImageElement.JSON_PROPERTY_ASPECT_RATIO, EnumC46996bm.INSTANCE.m147866a()).m146484c(), new C46499t.a("url", C46503v.m146498b(qr4.INSTANCE.m156363a())).m146484c(), new C46499t.a("thumbnailClickAnalytics", companion3.m147017a()).m146486e(listM123530q10).m146484c());
        __photos = listM123530q11;
        List<AbstractC46511z> listM123530q12 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSText", C41063f.m123530q("EGDSBasicLocalizedText", "EGDSCardinalLocalizedText", "EGDSCompositeLocalizedText", "EGDSGraphicText", "EGDSHeading", "EGDSIconText", "EGDSInlineLink", "EGDSLocalizedTextTemplate", "EGDSParagraph", "EGDSPlainText", "EGDSSpannableText", "EGDSStandardLink", "EGDSStylizedText", "EGDSTextIconLinkListItem", "EGDSTextIconListItem", "EGDSTextStandardListItem", "EGDSTextWithMarkListItem")).m146496c(C31898h2.f119902a.m94585a()).m146494a());
        __text2 = listM123530q12;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, C46503v.m146498b(l23.INSTANCE.m153043a())).m146486e(listM123530q12).m146484c());
        __messages = listM123518e;
        List<AbstractC46511z> listM123518e2 = C41062e.m123518e(new C46499t.a(C20312i.f69494e, C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(k23.INSTANCE.m152502a())))).m146486e(listM123518e).m146484c());
        __reviewFooter = listM123518e2;
        List<AbstractC46511z> listM123530q13 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Icon", C41062e.m123518e("Icon")).m146496c(c43680x.m137116a()).m146494a());
        __icon1 = listM123530q13;
        List<AbstractC46511z> listM123530q14 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics")).m146496c(c43643d.m137079a()).m146494a());
        __feedbackAnalytics = listM123530q14;
        List<AbstractC46511z> listM123530q15 = C41063f.m123530q(new C46499t.a("primaryDisplayString", companion.m149368a()).m146484c(), new C46499t.a(ImageElement.JSON_PROPERTY_ACCESSIBILITY_LABEL, companion.m149368a()).m146484c(), new C46499t.a("reviewInteractionType", C46503v.m146498b(u53.INSTANCE.m158994a())).m146484c(), new C46499t.a(IconElement.JSON_PROPERTY_ICON, companion2.m158586a()).m146486e(listM123530q13).m146484c(), new C46499t.a("feedbackAnalytics", companion3.m147017a()).m146486e(listM123530q14).m146484c());
        __reviewInteractionSections = listM123530q15;
        List<AbstractC46511z> listM123518e3 = C41062e.m123518e(new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, companion.m149368a()).m146484c());
        __header = listM123518e3;
        a12.Companion companion4 = a12.INSTANCE;
        List<AbstractC46511z> listM123530q16 = C41063f.m123530q(new C46499t.a("header", companion4.m147021a()).m146486e(listM123518e3).m146484c(), new C46499t.a(ReqResponseLog.KEY_RESPONSE, companion.m149368a()).m146484c());
        __managementResponses = listM123530q16;
        List<AbstractC46511z> listM123518e4 = C41062e.m123518e(new C46499t.a("description", C46503v.m146498b(companion.m149368a())).m146484c());
        __translatedBy = listM123518e4;
        List<AbstractC46511z> listM123530q17 = C41063f.m123530q(new C46499t.a("loadingTranslationText", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("originalReviewLocale", C46503v.m146498b(dy1.INSTANCE.m149125a())).m146484c(), new C46499t.a("seeOriginalText", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("translationCallToActionLabel", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("translatedBy", C46503v.m146498b(u82.INSTANCE.m159029a())).m146486e(listM123518e4).m146484c());
        __translationInfo = listM123530q17;
        List<AbstractC46511z> listM123530q18 = C41063f.m123530q(new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("decorative", bm0.INSTANCE.m147872a()).m146484c());
        __onEGDSStylizedText = listM123530q18;
        List<AbstractC46511z> listM123518e5 = C41062e.m123518e(new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, C46503v.m146498b(companion.m149368a())).m146484c());
        __onEGDSPlainText = listM123518e5;
        List<AbstractC46511z> listM123530q19 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSStylizedText", C41062e.m123518e("EGDSStylizedText")).m146496c(listM123530q18).m146494a(), new C46501u.a("EGDSPlainText", C41062e.m123518e("EGDSPlainText")).m146496c(listM123518e5).m146494a());
        __inlineContent = listM123530q19;
        List<AbstractC46511z> listM123518e6 = C41062e.m123518e(new C46499t.a("inlineContent", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(tp0.INSTANCE.m158710a())))).m146486e(listM123530q19).m146484c());
        __highlightedText = listM123518e6;
        List<AbstractC46511z> listM123530q20 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientSideImpressionEventAnalytics", C41062e.m123518e("ClientSideImpressionEventAnalytics")).m146496c(C43645e.f174773a.m137081a()).m146494a());
        __impressionAnalytics = listM123530q20;
        __root = C41063f.m123530q(new C46499t.a("id", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("brandType", companion.m149368a()).m146484c(), new C46499t.a("disclaimer", companion.m149368a()).m146484c(), new C46499t.a("reviewScoreWithDescription", o02.INSTANCE.m154764a()).m146486e(listM123530q).m146484c(), new C46499t.a("reviewAnalytics", C51324wk.INSTANCE.m161773a()).m146484c(), new C46499t.a("reviewAuthorAttribution", companion4.m147021a()).m146486e(listM123530q2).m146484c(), new C46499t.a("travelers", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(companion.m149368a())))).m146484c(), new C46499t.a("submissionTimeLocalized", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("themes", C46503v.m146497a(C46503v.m146498b(c63.INSTANCE.m148158a()))).m146486e(listM123530q4).m146484c(), new C46499t.a("title", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("photoSection", y02.INSTANCE.m162592a()).m146486e(listM123530q9).m146484c(), new C46499t.a("photos", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(xm1.INSTANCE.m162376a())))).m146486e(listM123530q11).m146484c(), new C46499t.a("reviewFooter", m23.INSTANCE.m153621a()).m146486e(listM123518e2).m146484c(), new C46499t.a("reviewInteractionSections", C46503v.m146497a(C46503v.m146498b(n23.INSTANCE.m154203a()))).m146486e(listM123530q15).m146484c(), new C46499t.a("managementResponses", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(q82.INSTANCE.m156065a())))).m146486e(listM123530q16).m146484c(), new C46499t.a("translationInfo", p23.INSTANCE.m155370a()).m146486e(listM123530q17).m146484c(), new C46499t.a("highlightedText", sp0.INSTANCE.m158128a()).m146486e(listM123518e6).m146484c(), new C46499t.a("impressionAnalytics", i10.INSTANCE.m151380a()).m146486e(listM123530q20).m146484c());
        f301486C = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m234586a() {
        return __root;
    }
}
