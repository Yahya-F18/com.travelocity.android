package p743xk;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.launch.profilecompleteness.ProfileCompletenessDataTransformerKt;
import com.expedia.communications.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import io.ably.lib.transport.Defaults;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.C47713f3;
import md0.C47923g3;
import md0.C48132h3;
import md0.C48326i1;
import md0.C48338i3;
import md0.C48531j1;
import md0.C48559j5;
import md0.C50615t3;
import md0.C51414x0;
import md0.C51426x2;
import md0.a10;
import md0.bl0;
import md0.ef1;
import md0.ho0;
import md0.io0;
import md0.lq0;
import md0.lr0;
import md0.no0;
import md0.nq0;
import md0.qm0;
import md0.sk0;
import md0.sm0;
import md0.tm0;
import md0.up0;
import md0.xq4;
import org.jetbrains.annotations.NotNull;
import p288he.C31874b2;
import p288he.C31897h1;
import p288he.C31901i1;
import p288he.C31908k0;
import p288he.C31909k1;
import p288he.C31916m0;
import p288he.C31920n0;
import p288he.C31937r1;
import p288he.C31943t;
import p288he.C31957w1;
import p405le.C43643d;

/* compiled from: OffersSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\bB\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0007R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0007R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0007R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0007R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0007R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0007R\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0007R\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u0007R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u0007R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010\u0007R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010\u0007R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010\u0007R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010\u0007R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010\u0007R\u001a\u00100\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010\u0007R\u001a\u00102\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010\u0007R\u001a\u00104\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010\u0007R\u001a\u00106\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u0010\u0007R\u001a\u00108\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u0010\u0007R\u001a\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010\u0007R\u001a\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010\u0007R\u001a\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010\u0007R\u001a\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010\u0007R\u001a\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010\u0007R\u001d\u0010F\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\bC\u0010\u0007\u001a\u0004\bD\u0010E¨\u0006G"}, m122960d2 = {"Lxk/g1;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__bookButton", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__clientSideAnalytics", "d", "__createTripAction", "e", "__description", PhoneLaunchActivity.TAG, "__listItems", "g", "__list", "h", "__features", "i", "__dialog", "j", "__doneButton", "k", "__heading1", "l", "__ticketsStepInput", "m", "__trigger", "n", "__onActivityTravelerSelectorDialog", "o", "__dialog1", "p", "__doneButton1", "q", "__heading2", "r", "__radioGroup", "s", "__trigger1", "t", "__onActivityRadioGroupDialog", "u", "__graphicText", Defaults.ABLY_VERSION_PARAM, "__onActivityOfferSelectionGraphicText", "w", "__selections", "x", "__badge", "y", "__footer", "z", "__lineItems", "A", "__disclaimer", "B", "__priceLockup", "C", "__priceDisplay", "D", "__priceDetails", "E", "__tripUpdateButtons", "F", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xk.g1 */
/* loaded from: classes13.dex */
public final class C83087g1 {

    /* renamed from: A, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __disclaimer;

    /* renamed from: B, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __priceLockup;

    /* renamed from: C, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __priceDisplay;

    /* renamed from: D, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __priceDetails;

    /* renamed from: E, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __tripUpdateButtons;

    /* renamed from: F, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: a */
    @NotNull
    public static final C83087g1 f342919a = new C83087g1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __bookButton;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __clientSideAnalytics;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __createTripAction;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __description;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __listItems;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __list;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __features;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __dialog;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __doneButton;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __heading1;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __ticketsStepInput;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __trigger;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onActivityTravelerSelectorDialog;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __dialog1;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __doneButton1;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __heading2;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __radioGroup;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __trigger1;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onActivityRadioGroupDialog;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __graphicText;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onActivityOfferSelectionGraphicText;

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __selections;

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __badge;

    /* renamed from: y, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __footer;

    /* renamed from: z, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __lineItems;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("EGDSButton", C41063f.m123530q("EGDSOverlayButton", "EGDSSearchFormButton", "FlightsActionButton", "FlightsDialogTrigger", "FlightsExperienceActionButton", "FlightsSmartShoppingActionButton", "InsurTechExperienceDialogTrigger", "PackageUIActionDialogFooterButton", "PackageUIHideSearchFormAction", "PackageUITravelGuideButton", "SupplyCancelWaiverActionButton", "SupplyContentLinkStyleButton", ProfileCompletenessDataTransformerKt.PRIMARY_BUTTON_TYPE, "UISecondaryButton", ProfileCompletenessDataTransformerKt.SECONDARY_BUTTON_TYPE));
        C31943t c31943t = C31943t.f120053a;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c31943t.m94630a()).m146494a());
        __bookButton = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics")).m146496c(C43643d.f174768a.m137079a()).m146494a());
        __clientSideAnalytics = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("clientSideAnalytics", C46503v.m146498b(a10.INSTANCE.m147017a())).m146486e(listM123530q2).m146484c(), new C46499t.a("createTripRequestBody", C46503v.m146498b(companion.m149368a())).m146484c());
        __createTripAction = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("style", C46503v.m146498b(io0.INSTANCE.m151714a())).m146484c(), new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, C46503v.m146498b(companion.m149368a())).m146484c());
        __description = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSTextIconListItem", C41062e.m123518e("EGDSTextIconListItem")).m146496c(C31874b2.f119821a.m94561a()).m146494a());
        __listItems = listM123530q5;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a("listItems", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(nq0.INSTANCE.m154551a())))).m146486e(listM123530q5).m146484c());
        __list = listM123518e;
        List<AbstractC46511z> listM123518e2 = C41062e.m123518e(new C46499t.a("list", C46503v.m146498b(lq0.INSTANCE.m153406a())).m146486e(listM123518e).m146484c());
        __features = listM123518e2;
        C46499t c46499tM146484c2 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar2 = new C46501u.a("EGDSFullScreenDialog", C41062e.m123518e("EGDSFullScreenDialog"));
        C31908k0 c31908k0 = C31908k0.f119931a;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(c46499tM146484c2, aVar2.m146496c(c31908k0.m94595a()).m146494a());
        __dialog = listM123530q6;
        List<AbstractC46511z> listM123530q7 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSButton", C41063f.m123530q("EGDSOverlayButton", "EGDSSearchFormButton", "FlightsActionButton", "FlightsDialogTrigger", "FlightsExperienceActionButton", "FlightsSmartShoppingActionButton", "InsurTechExperienceDialogTrigger", "PackageUIActionDialogFooterButton", "PackageUIHideSearchFormAction", "PackageUITravelGuideButton", "SupplyCancelWaiverActionButton", "SupplyContentLinkStyleButton", ProfileCompletenessDataTransformerKt.PRIMARY_BUTTON_TYPE, "UISecondaryButton", ProfileCompletenessDataTransformerKt.SECONDARY_BUTTON_TYPE)).m146496c(c31943t.m94630a()).m146494a());
        __doneButton = listM123530q7;
        C46499t c46499tM146484c3 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar3 = new C46501u.a("EGDSHeading", C41062e.m123518e("EGDSHeading"));
        C31920n0 c31920n0 = C31920n0.f119972a;
        List<AbstractC46511z> listM123530q8 = C41063f.m123530q(c46499tM146484c3, aVar3.m146496c(c31920n0.m94607a()).m146494a());
        __heading1 = listM123530q8;
        List<AbstractC46511z> listM123530q9 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSStepInput", C41063f.m123530q("EGDSBasicStepInput", "EGDSTravelerStepInput")).m146496c(C31957w1.f120118a.m94644a()).m146494a());
        __ticketsStepInput = listM123530q9;
        C46499t c46499tM146484c4 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar4 = new C46501u.a("ActivityFakeInputDialogTrigger", C41062e.m123518e("ActivityFakeInputDialogTrigger"));
        C83105p c83105p = C83105p.f343033a;
        List<AbstractC46511z> listM123530q10 = C41063f.m123530q(c46499tM146484c4, aVar4.m146496c(c83105p.m262314a()).m146494a());
        __trigger = listM123530q10;
        qm0.Companion companion2 = qm0.INSTANCE;
        C46499t c46499tM146484c5 = new C46499t.a("dialog", C46503v.m146498b(companion2.m156272a())).m146486e(listM123530q6).m146484c();
        xq4.Companion companion3 = xq4.INSTANCE;
        C46499t c46499tM146484c6 = new C46499t.a("doneButton", C46503v.m146498b(companion3.m162441a())).m146486e(listM123530q7).m146484c();
        tm0.Companion companion4 = tm0.INSTANCE;
        C46499t c46499tM146484c7 = new C46499t.a("heading", companion4.m158659a()).m146486e(listM123530q8).m146484c();
        C46499t c46499tM146484c8 = new C46499t.a("ticketsStepInput", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(lr0.INSTANCE.m153422a())))).m146486e(listM123530q9).m146484c();
        C48326i1.Companion companion5 = C48326i1.INSTANCE;
        List<AbstractC46511z> listM123530q11 = C41063f.m123530q(c46499tM146484c5, c46499tM146484c6, c46499tM146484c7, c46499tM146484c8, new C46499t.a("trigger", C46503v.m146498b(companion5.m151378a())).m146486e(listM123530q10).m146484c());
        __onActivityTravelerSelectorDialog = listM123530q11;
        List<AbstractC46511z> listM123530q12 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSFullScreenDialog", C41062e.m123518e("EGDSFullScreenDialog")).m146496c(c31908k0.m94595a()).m146494a());
        __dialog1 = listM123530q12;
        List<AbstractC46511z> listM123530q13 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSButton", C41063f.m123530q("EGDSOverlayButton", "EGDSSearchFormButton", "FlightsActionButton", "FlightsDialogTrigger", "FlightsExperienceActionButton", "FlightsSmartShoppingActionButton", "InsurTechExperienceDialogTrigger", "PackageUIActionDialogFooterButton", "PackageUIHideSearchFormAction", "PackageUITravelGuideButton", "SupplyCancelWaiverActionButton", "SupplyContentLinkStyleButton", ProfileCompletenessDataTransformerKt.PRIMARY_BUTTON_TYPE, "UISecondaryButton", ProfileCompletenessDataTransformerKt.SECONDARY_BUTTON_TYPE)).m146496c(c31943t.m94630a()).m146494a());
        __doneButton1 = listM123530q13;
        List<AbstractC46511z> listM123530q14 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSHeading", C41062e.m123518e("EGDSHeading")).m146496c(c31920n0.m94607a()).m146494a());
        __heading2 = listM123530q14;
        List<AbstractC46511z> listM123530q15 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSRadioGroup", C41063f.m123530q("DirectFeedbackRadioGroup", "EGDSBasicRadioGroup", "EGDSTravelerInfantSeatSelection", "FlightsBaggageRadioButtonGroup", "FlightSelectableAncillary", "FlightSelectableBaggageAncillary", "ProfileRadioButtonGroup")).m146496c(C31909k1.f119935a.m94596a()).m146494a());
        __radioGroup = listM123530q15;
        List<AbstractC46511z> listM123530q16 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ActivityFakeInputDialogTrigger", C41062e.m123518e("ActivityFakeInputDialogTrigger")).m146496c(c83105p.m262314a()).m146494a());
        __trigger1 = listM123530q16;
        List<AbstractC46511z> listM123530q17 = C41063f.m123530q(new C46499t.a("dialog", C46503v.m146498b(companion2.m156272a())).m146486e(listM123530q12).m146484c(), new C46499t.a("doneButton", C46503v.m146498b(companion3.m162441a())).m146486e(listM123530q13).m146484c(), new C46499t.a("heading", companion4.m158659a()).m146486e(listM123530q14).m146484c(), new C46499t.a("radioGroup", C46503v.m146498b(sk0.INSTANCE.m158042a())).m146486e(listM123530q15).m146484c(), new C46499t.a("trigger", C46503v.m146498b(companion5.m151378a())).m146486e(listM123530q16).m146484c());
        __onActivityRadioGroupDialog = listM123530q17;
        List<AbstractC46511z> listM123530q18 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSGraphicText", C41062e.m123518e("EGDSGraphicText")).m146496c(C31916m0.f119956a.m94603a()).m146494a());
        __graphicText = listM123530q18;
        List<AbstractC46511z> listM123518e3 = C41062e.m123518e(new C46499t.a("graphicText", C46503v.m146498b(sm0.INSTANCE.m158074a())).m146486e(listM123530q18).m146484c());
        __onActivityOfferSelectionGraphicText = listM123518e3;
        List<AbstractC46511z> listM123530q19 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ActivityTravelerSelectorDialog", C41062e.m123518e("ActivityTravelerSelectorDialog")).m146496c(listM123530q11).m146494a(), new C46501u.a("ActivityRadioGroupDialog", C41062e.m123518e("ActivityRadioGroupDialog")).m146496c(listM123530q17).m146494a(), new C46501u.a("ActivityOfferSelectionGraphicText", C41062e.m123518e("ActivityOfferSelectionGraphicText")).m146496c(listM123518e3).m146494a());
        __selections = listM123530q19;
        List<AbstractC46511z> listM123530q20 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSStandardBadge", C41062e.m123518e("EGDSStandardBadge")).m146496c(C31937r1.f120029a.m94624a()).m146494a());
        __badge = listM123530q20;
        C46499t c46499tM146484c9 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar5 = new C46501u.a("ActivityDisclaimerDialog", C41062e.m123518e("ActivityDisclaimerDialog"));
        C83099m c83099m = C83099m.f343002a;
        List<AbstractC46511z> listM123530q21 = C41063f.m123530q(c46499tM146484c9, aVar5.m146496c(c83099m.m262308a()).m146494a(), new C46501u.a("EGDSPlainText", C41062e.m123518e("EGDSPlainText")).m146496c(C31897h1.f119900a.m94584a()).m146494a());
        __footer = listM123530q21;
        List<AbstractC46511z> listM123530q22 = C41063f.m123530q(new C46499t.a("lockupPrice", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("priceBreakdown", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("strikeThroughPrice", companion.m149368a()).m146484c());
        __lineItems = listM123530q22;
        List<AbstractC46511z> listM123530q23 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ActivityDisclaimerDialog", C41062e.m123518e("ActivityDisclaimerDialog")).m146496c(c83099m.m262308a()).m146494a());
        __disclaimer = listM123530q23;
        List<AbstractC46511z> listM123530q24 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSPriceLockup", C41062e.m123518e("EGDSPriceLockup")).m146496c(C31901i1.f119911a.m94588a()).m146494a());
        __priceLockup = listM123530q24;
        List<AbstractC46511z> listM123530q25 = C41063f.m123530q(new C46499t.a("disclaimer", C48531j1.INSTANCE.m151903a()).m146486e(listM123530q23).m146484c(), new C46499t.a("priceLockup", no0.INSTANCE.m154523a()).m146486e(listM123530q24).m146484c());
        __priceDisplay = listM123530q25;
        List<AbstractC46511z> listM123530q26 = C41063f.m123530q(new C46499t.a("badge", up0.INSTANCE.m159273a()).m146486e(listM123530q20).m146484c(), new C46499t.a(Constants.INBOX_DETAILS_TITLE, C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("footer", C46503v.m146497a(C46503v.m146498b(C47923g3.INSTANCE.m150294a()))).m146486e(listM123530q21).m146484c(), new C46499t.a("lineItems", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(C48132h3.INSTANCE.m150870a())))).m146486e(listM123530q22).m146484c(), new C46499t.a("priceDisplay", C46503v.m146498b(C50615t3.INSTANCE.m158370a())).m146486e(listM123530q25).m146484c(), new C46499t.a("totalTitle", C46503v.m146498b(companion.m149368a())).m146484c());
        __priceDetails = listM123530q26;
        List<AbstractC46511z> listM123530q27 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ActivityTripUpdateButtons", C41062e.m123518e("ActivityTripUpdateButtons")).m146496c(C83081e1.f342877a.m262290a()).m146494a());
        __tripUpdateButtons = listM123530q27;
        __root = C41063f.m123530q(new C46499t.a("bookButton", C46503v.m146498b(bl0.INSTANCE.m147853a())).m146486e(listM123530q).m146484c(), new C46499t.a("createTripAction", C46503v.m146498b(C51426x2.INSTANCE.m162034a())).m146486e(listM123530q3).m146484c(), new C46499t.a("description", ho0.INSTANCE.m151166a()).m146486e(listM123530q4).m146484c(), new C46499t.a("elementId", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("features", C51414x0.INSTANCE.m162005a()).m146486e(listM123518e2).m146484c(), new C46499t.a("heading", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("selections", C46503v.m146497a(C46503v.m146498b(C48338i3.INSTANCE.m151408a()))).m146486e(listM123530q19).m146484c(), new C46499t.a("priceDetails", C46503v.m146498b(C47713f3.INSTANCE.m149745a())).m146486e(listM123530q26).m146484c(), new C46499t.a("tripUpdateButtons", C48559j5.INSTANCE.m151977a()).m146486e(listM123530q27).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m262296a() {
        return __root;
    }
}
