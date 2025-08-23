package p646um;

import com.expedia.bookings.launch.profilecompleteness.ProfileCompletenessDataTransformerKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.bl0;
import md0.ef1;
import md0.es4;
import md0.os4;
import org.jetbrains.annotations.NotNull;
import p288he.C31943t;

/* compiled from: UniversalProfileButtonSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0007\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Lum/b0;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__analytics", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__action", "d", "__button", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: um.b0 */
/* loaded from: classes14.dex */
public final class C75972b0 {

    /* renamed from: a */
    @NotNull
    public static final C75972b0 f307883a = new C75972b0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __analytics;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __action;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __button;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: f */
    public static final int f307888f;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("UniversalProfileAnalyticEvent", C41063f.m123530q("UniversalProfileCheckboxAnalyticEvent", "UniversalProfileImpressionAnalyticEvent", "UniversalProfileInteractionAnalyticEvent", "UniversalProfileOutcomeAnalyticEvent", "UniversalProfilePageViewAnalyticEvent")).m146496c(C76035r.f308186a.m238108a()).m146494a());
        __analytics = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("analytics", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(os4.INSTANCE.m155200a())))).m146486e(listM123530q).m146484c(), new C46501u.a("UniversalProfileBasicInformationSaveAction", C41062e.m123518e("UniversalProfileBasicInformationSaveAction")).m146496c(C76059x.f308319a.m238132a()).m146494a(), new C46501u.a("UniversalProfileAdditionalTravelerCreateAction", C41062e.m123518e("UniversalProfileAdditionalTravelerCreateAction")).m146496c(C76015m.f308080a.m238088a()).m146494a(), new C46501u.a("UniversalProfileBasicInformationFormAction", C41062e.m123518e("UniversalProfileBasicInformationFormAction")).m146496c(C76047u.f308254a.m238120a()).m146494a(), new C46501u.a("UniversalProfileContactInformationFormAction", C41062e.m123518e("UniversalProfileContactInformationFormAction")).m146496c(C76000i0.f308016a.m238073a()).m146494a(), new C46501u.a("UniversalProfileSignOutAction", C41062e.m123518e("UniversalProfileSignOutAction")).m146496c(C76010k2.f308059a.m238083a()).m146494a(), new C46501u.a("UniversalProfileSignInAction", C41062e.m123518e("UniversalProfileSignInAction")).m146496c(C76002i2.f308025a.m238075a()).m146494a(), new C46501u.a("UniversalProfileRedirectAction", C41062e.m123518e("UniversalProfileRedirectAction")).m146496c(C75990f2.f307968a.m238063a()).m146494a(), new C46501u.a("UniversalProfileSignOutDialogLaunchAction", C41062e.m123518e("UniversalProfileSignOutDialogLaunchAction")).m146496c(C76014l2.f308076a.m238087a()).m146494a());
        __action = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSButton", C41063f.m123530q("EGDSOverlayButton", "EGDSSearchFormButton", "FlightsActionButton", "FlightsDialogTrigger", "FlightsExperienceActionButton", "FlightsSmartShoppingActionButton", "InsurTechExperienceDialogTrigger", "PackageUIActionDialogFooterButton", "PackageUIHideSearchFormAction", "PackageUITravelGuideButton", "SupplyCancelWaiverActionButton", "SupplyContentLinkStyleButton", ProfileCompletenessDataTransformerKt.PRIMARY_BUTTON_TYPE, "UISecondaryButton", ProfileCompletenessDataTransformerKt.SECONDARY_BUTTON_TYPE)).m146496c(C31943t.f120053a.m94630a()).m146494a());
        __button = listM123530q3;
        __root = C41063f.m123530q(new C46499t.a("action", C46503v.m146498b(es4.INSTANCE.m149594a())).m146486e(listM123530q2).m146484c(), new C46499t.a("button", C46503v.m146498b(bl0.INSTANCE.m147853a())).m146486e(listM123530q3).m146484c());
        f307888f = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m238045a() {
        return __root;
    }
}
