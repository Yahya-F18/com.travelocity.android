package je;

import com.expedia.bookings.growth.utils.ShareLogConstants;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.launch.profilecompleteness.ProfileCompletenessDataTransformerKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.bf1;
import md0.bl0;
import md0.ef1;
import md0.en0;
import md0.ir0;
import md0.kr0;
import md0.nr0;
import org.jetbrains.annotations.NotNull;
import p288he.C31909k1;
import p288he.C31943t;

/* compiled from: EgdsRoomsTravelerSelectorSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0014\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0007R\u001d\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0007\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, m122960d2 = {"Lje/h;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__addAnotherRoomButton", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__doneButton", "d", "__closeButton", "e", "__infantSeatSelection", PhoneLaunchActivity.TAG, "__rooms", "g", "__onEGDSTravelersInputValidation", "h", "__validations", "i", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: je.h */
/* loaded from: classes12.dex */
public final class C36547h {

    /* renamed from: a */
    @NotNull
    public static final C36547h f140167a = new C36547h();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __addAnotherRoomButton;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __doneButton;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __closeButton;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __infantSeatSelection;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __rooms;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onEGDSTravelersInputValidation;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __validations;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("EGDSButton", C41063f.m123530q("EGDSOverlayButton", "EGDSSearchFormButton", "FlightsActionButton", "FlightsDialogTrigger", "FlightsExperienceActionButton", "FlightsSmartShoppingActionButton", "InsurTechExperienceDialogTrigger", "PackageUIActionDialogFooterButton", "PackageUIHideSearchFormAction", "PackageUITravelGuideButton", "SupplyCancelWaiverActionButton", "SupplyContentLinkStyleButton", ProfileCompletenessDataTransformerKt.PRIMARY_BUTTON_TYPE, "UISecondaryButton", ProfileCompletenessDataTransformerKt.SECONDARY_BUTTON_TYPE));
        C31943t c31943t = C31943t.f120053a;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c31943t.m94630a()).m146494a());
        __addAnotherRoomButton = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSButton", C41063f.m123530q("EGDSOverlayButton", "EGDSSearchFormButton", "FlightsActionButton", "FlightsDialogTrigger", "FlightsExperienceActionButton", "FlightsSmartShoppingActionButton", "InsurTechExperienceDialogTrigger", "PackageUIActionDialogFooterButton", "PackageUIHideSearchFormAction", "PackageUITravelGuideButton", "SupplyCancelWaiverActionButton", "SupplyContentLinkStyleButton", ProfileCompletenessDataTransformerKt.PRIMARY_BUTTON_TYPE, "UISecondaryButton", ProfileCompletenessDataTransformerKt.SECONDARY_BUTTON_TYPE)).m146496c(c31943t.m94630a()).m146494a());
        __doneButton = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSButton", C41063f.m123530q("EGDSOverlayButton", "EGDSSearchFormButton", "FlightsActionButton", "FlightsDialogTrigger", "FlightsExperienceActionButton", "FlightsSmartShoppingActionButton", "InsurTechExperienceDialogTrigger", "PackageUIActionDialogFooterButton", "PackageUIHideSearchFormAction", "PackageUITravelGuideButton", "SupplyCancelWaiverActionButton", "SupplyContentLinkStyleButton", ProfileCompletenessDataTransformerKt.PRIMARY_BUTTON_TYPE, "UISecondaryButton", ProfileCompletenessDataTransformerKt.SECONDARY_BUTTON_TYPE)).m146496c(c31943t.m94630a()).m146494a());
        __closeButton = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSTravelerInfantSeatSelection", C41062e.m123518e("EGDSTravelerInfantSeatSelection")).m146496c(C36549j.f140180a.m109184a()).m146494a(), new C46501u.a("EGDSRadioGroup", C41063f.m123530q("DirectFeedbackRadioGroup", "EGDSBasicRadioGroup", "EGDSTravelerInfantSeatSelection", "FlightsBaggageRadioButtonGroup", "FlightSelectableAncillary", "FlightSelectableBaggageAncillary", "ProfileRadioButtonGroup")).m146496c(C31909k1.f119935a.m94596a()).m146494a());
        __infantSeatSelection = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSTravelerSelectorRoom", C41062e.m123518e("EGDSTravelerSelectorRoom")).m146496c(C36550k.f140183a.m109185a()).m146494a());
        __rooms = listM123530q5;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a("type", C46503v.m146498b(nr0.INSTANCE.m154566a())).m146484c());
        __onEGDSTravelersInputValidation = listM123518e;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("errorMessage", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSTravelersInputValidation", C41062e.m123518e("EGDSTravelersInputValidation")).m146496c(listM123518e).m146494a());
        __validations = listM123530q6;
        bl0.Companion companion2 = bl0.INSTANCE;
        __root = C41063f.m123530q(new C46499t.a("addAnotherRoomButton", C46503v.m146498b(companion2.m147853a())).m146486e(listM123530q).m146484c(), new C46499t.a("doneButton", C46503v.m146498b(companion2.m147853a())).m146486e(listM123530q2).m146484c(), new C46499t.a(OTUXParamsKeys.OT_UX_CLOSE_BUTTON, C46503v.m146498b(companion2.m147853a())).m146486e(listM123530q3).m146484c(), new C46499t.a("egdsElementId", companion.m149368a()).m146484c(), new C46499t.a("infantSeatSelection", ir0.INSTANCE.m151751a()).m146486e(listM123530q4).m146484c(), new C46499t.a("maxRoomCount", bf1.INSTANCE.m147782a()).m146484c(), new C46499t.a(ShareLogConstants.ROOMS, C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(kr0.INSTANCE.m152860a())))).m146486e(listM123530q5).m146484c(), new C46499t.a("validations", C46503v.m146497a(C46503v.m146498b(en0.INSTANCE.m149504a()))).m146486e(listM123530q6).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m109182a() {
        return __root;
    }
}
