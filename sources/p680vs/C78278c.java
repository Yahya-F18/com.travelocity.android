package p680vs;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.launch.profilecompleteness.ProfileCompletenessDataTransformerKt;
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
import md0.bl0;
import md0.ef1;
import md0.fq0;
import md0.jh1;
import md0.lh1;
import md0.mh1;
import md0.oh1;
import md0.ph1;
import md0.tq4;
import md0.vp0;
import md0.xm1;
import org.jetbrains.annotations.NotNull;
import p288he.C31898h2;
import p288he.C31906j2;
import p288he.C31941s1;
import p405le.C43643d;
import p405le.C43664n0;
import p405le.C43682z;

/* compiled from: HomeCardSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b$\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0007R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0007R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0007R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0007R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0007R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0007R\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0007R\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u0007R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u0007R\u001d\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b%\u0010\u0007\u001a\u0004\b&\u0010'¨\u0006)"}, m122960d2 = {"Lvs/c;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__action", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__buttons", "d", "__buttonContents", "e", "__dismissAction", PhoneLaunchActivity.TAG, "__image", "g", "__images", "h", "__impressionTracking", "i", "__links", "j", "__secondaries", "k", "__secondaryContents", "l", "__supportingMessageContents", "m", "__clickAction", "n", "__productRatingSummary", "o", "__nextButton", "p", "__prevButton", "q", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: vs.c */
/* loaded from: classes14.dex */
public final class C78278c {

    /* renamed from: a */
    @NotNull
    public static final C78278c f320619a = new C78278c();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __action;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __buttons;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __buttonContents;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __dismissAction;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __image;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __images;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __impressionTracking;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __links;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __secondaries;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __secondaryContents;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __supportingMessageContents;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __clickAction;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __productRatingSummary;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __nextButton;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __prevButton;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("HomePrepareCheckoutAction", C41062e.m123518e("HomePrepareCheckoutAction")).m146496c(C78281f.f320645a.m245938a()).m146494a());
        __action = listM123530q;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("UISecondaryButton", C41062e.m123518e("UISecondaryButton"));
        C78285j c78285j = C78285j.f320664a;
        C46501u c46501uM146494a = aVar.m146496c(c78285j.m245942a()).m146494a();
        C46501u.a aVar2 = new C46501u.a(ProfileCompletenessDataTransformerKt.PRIMARY_BUTTON_TYPE, C41062e.m123518e(ProfileCompletenessDataTransformerKt.PRIMARY_BUTTON_TYPE));
        C78284i c78284i = C78284i.f320659a;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(c46499tM146484c, c46501uM146494a, aVar2.m146496c(c78284i.m245941a()).m146494a());
        __buttons = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a(ProfileCompletenessDataTransformerKt.PRIMARY_BUTTON_TYPE, C41062e.m123518e(ProfileCompletenessDataTransformerKt.PRIMARY_BUTTON_TYPE)).m146496c(c78284i.m245941a()).m146494a(), new C46501u.a("UISecondaryButton", C41062e.m123518e("UISecondaryButton")).m146496c(c78285j.m245942a()).m146494a());
        __buttonContents = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("HomeCardDismissAction", C41062e.m123518e("HomeCardDismissAction")).m146496c(C78279d.f320636a.m245936a()).m146494a());
        __dismissAction = listM123530q4;
        C46499t c46499tM146484c2 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar3 = new C46501u.a("Image", C41062e.m123518e("Image"));
        C43682z c43682z = C43682z.f174896a;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(c46499tM146484c2, aVar3.m146496c(c43682z.m137118a()).m146494a());
        __image = listM123530q5;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Image", C41062e.m123518e("Image")).m146496c(c43682z.m137118a()).m146494a());
        __images = listM123530q6;
        List<AbstractC46511z> listM123530q7 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics")).m146496c(C43643d.f174768a.m137079a()).m146494a());
        __impressionTracking = listM123530q7;
        List<AbstractC46511z> listM123530q8 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSStandardLink", C41062e.m123518e("EGDSStandardLink")).m146496c(C31941s1.f120045a.m94628a()).m146494a());
        __links = listM123530q8;
        List<AbstractC46511z> listM123530q9 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSText", C41063f.m123530q("EGDSBasicLocalizedText", "EGDSCardinalLocalizedText", "EGDSCompositeLocalizedText", "EGDSGraphicText", "EGDSHeading", "EGDSIconText", "EGDSInlineLink", "EGDSLocalizedTextTemplate", "EGDSParagraph", "EGDSPlainText", "EGDSSpannableText", "EGDSStandardLink", "EGDSStylizedText", "EGDSTextIconLinkListItem", "EGDSTextIconListItem", "EGDSTextStandardListItem", "EGDSTextWithMarkListItem")).m146496c(C31898h2.f119902a.m94585a()).m146494a());
        __secondaries = listM123530q9;
        C46499t c46499tM146484c3 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar4 = new C46501u.a("EGDSText", C41063f.m123530q("EGDSBasicLocalizedText", "EGDSCardinalLocalizedText", "EGDSCompositeLocalizedText", "EGDSGraphicText", "EGDSHeading", "EGDSIconText", "EGDSInlineLink", "EGDSLocalizedTextTemplate", "EGDSParagraph", "EGDSPlainText", "EGDSSpannableText", "EGDSStandardLink", "EGDSStylizedText", "EGDSTextIconLinkListItem", "EGDSTextIconListItem", "EGDSTextStandardListItem", "EGDSTextWithMarkListItem"));
        C31906j2 c31906j2 = C31906j2.f119926a;
        List<AbstractC46511z> listM123530q10 = C41063f.m123530q(c46499tM146484c3, aVar4.m146496c(c31906j2.m94593a()).m146494a());
        __secondaryContents = listM123530q10;
        List<AbstractC46511z> listM123530q11 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSText", C41063f.m123530q("EGDSBasicLocalizedText", "EGDSCardinalLocalizedText", "EGDSCompositeLocalizedText", "EGDSGraphicText", "EGDSHeading", "EGDSIconText", "EGDSInlineLink", "EGDSLocalizedTextTemplate", "EGDSParagraph", "EGDSPlainText", "EGDSSpannableText", "EGDSStandardLink", "EGDSStylizedText", "EGDSTextIconLinkListItem", "EGDSTextIconListItem", "EGDSTextStandardListItem", "EGDSTextWithMarkListItem")).m146496c(c31906j2.m94593a()).m146494a());
        __supportingMessageContents = listM123530q11;
        List<AbstractC46511z> listM123530q12 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("UILinkAction", C41062e.m123518e("UILinkAction")).m146496c(C43664n0.f174841a.m137100a()).m146494a());
        __clickAction = listM123530q12;
        List<AbstractC46511z> listM123530q13 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("HomeProductRatingSummary", C41062e.m123518e("HomeProductRatingSummary")).m146496c(C78282g.f320652a.m245939a()).m146494a());
        __productRatingSummary = listM123530q13;
        C46499t c46499tM146484c4 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar5 = new C46501u.a("EGDSOverlayButton", C41062e.m123518e("EGDSOverlayButton"));
        C78280e c78280e = C78280e.f320640a;
        List<AbstractC46511z> listM123530q14 = C41063f.m123530q(c46499tM146484c4, aVar5.m146496c(c78280e.m245937a()).m146494a());
        __nextButton = listM123530q14;
        List<AbstractC46511z> listM123530q15 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSOverlayButton", C41062e.m123518e("EGDSOverlayButton")).m146496c(c78280e.m245937a()).m146494a());
        __prevButton = listM123530q15;
        C46499t c46499tM146484c5 = new C46499t.a("action", lh1.INSTANCE.m153275a()).m146486e(listM123530q).m146484c();
        C46499t c46499tM146484c6 = new C46499t.a(OTUXParamsKeys.OT_UX_BUTTONS, C46503v.m146497a(C46503v.m146498b(bl0.INSTANCE.m147853a()))).m146486e(listM123530q2).m146484c();
        jh1.Companion companion2 = jh1.INSTANCE;
        C46499t c46499tM146484c7 = new C46499t.a("buttonContents", C46503v.m146497a(C46503v.m146498b(companion2.m152161a()))).m146486e(listM123530q3).m146484c();
        C46499t c46499tM146484c8 = new C46499t.a("dismissAction", mh1.INSTANCE.m153854a()).m146486e(listM123530q4).m146484c();
        C46499t c46499tM146484c9 = new C46499t.a("heading", companion.m149368a()).m146484c();
        xm1.Companion companion3 = xm1.INSTANCE;
        C46499t c46499tM146484c10 = new C46499t.a(ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, companion3.m162376a()).m146486e(listM123530q5).m146484c();
        C46499t c46499tM146484c11 = new C46499t.a("images", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(companion3.m162376a())))).m146486e(listM123530q6).m146484c();
        C46499t c46499tM146484c12 = new C46499t.a("impressionTracking", a10.INSTANCE.m147017a()).m146486e(listM123530q7).m146484c();
        C46499t c46499tM146484c13 = new C46499t.a(OTUXParamsKeys.OT_UX_LINKS, C46503v.m146497a(C46503v.m146498b(vp0.INSTANCE.m161314a()))).m146486e(listM123530q8).m146484c();
        C46499t c46499tM146484c14 = new C46499t.a("secondaries", C46503v.m146497a(C46503v.m146498b(fq0.INSTANCE.m150115a()))).m146486e(listM123530q9).m146484c();
        ph1.Companion companion4 = ph1.INSTANCE;
        __root = C41063f.m123530q(c46499tM146484c5, c46499tM146484c6, c46499tM146484c7, c46499tM146484c8, c46499tM146484c9, c46499tM146484c10, c46499tM146484c11, c46499tM146484c12, c46499tM146484c13, c46499tM146484c14, new C46499t.a("secondaryContents", C46503v.m146497a(C46503v.m146498b(companion4.m155647a()))).m146486e(listM123530q10).m146484c(), new C46499t.a("subheading", companion.m149368a()).m146484c(), new C46499t.a("supportingMessageContents", C46503v.m146497a(C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(companion4.m155647a()))))).m146486e(listM123530q11).m146484c(), new C46499t.a("urgencyMessage", companion.m149368a()).m146484c(), new C46499t.a("clickAction", tq4.INSTANCE.m158733a()).m146486e(listM123530q12).m146484c(), new C46499t.a("productRatingSummary", oh1.INSTANCE.m155040a()).m146486e(listM123530q13).m146484c(), new C46499t.a("nextButton", companion2.m152161a()).m146486e(listM123530q14).m146484c(), new C46499t.a("prevButton", companion2.m152161a()).m146486e(listM123530q15).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m245935a() {
        return __root;
    }
}
