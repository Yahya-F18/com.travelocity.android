package md0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import io.ably.lib.transport.Defaults;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.C46474g0;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: EventType.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\bN\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\bj\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.j\u0002\b/j\u0002\b0j\u0002\b1j\u0002\b2j\u0002\b3j\u0002\b4j\u0002\b5j\u0002\b6j\u0002\b7j\u0002\b8j\u0002\b9j\u0002\b:j\u0002\b;j\u0002\b<j\u0002\b=j\u0002\b>j\u0002\b?j\u0002\b@j\u0002\bAj\u0002\bBj\u0002\bCj\u0002\bDj\u0002\bEj\u0002\bFj\u0002\bGj\u0002\bHj\u0002\bIj\u0002\bJj\u0002\bKj\u0002\bLj\u0002\bMj\u0002\bNj\u0002\bO¨\u0006P"}, m122960d2 = {"Lmd0/jt0;", "", "", "rawValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "h", "i", "j", "k", "m", "n", "o", "p", "q", "r", "s", "t", "u", Defaults.ABLY_VERSION_PARAM, "w", "x", "y", "z", "A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R", "S", "T", "U", "V", "W", "X", "Y", "Z", "u0", "v0", "w0", "x0", "y0", "z0", "A0", "B0", "C0", "D0", "E0", "F0", "G0", "H0", "I0", "J0", "K0", "L0", "M0", "N0", "O0", "P0", "Q0", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class jt0 {

    /* renamed from: R0 */
    public static final /* synthetic */ jt0[] f193872R0;

    /* renamed from: S0 */
    public static final /* synthetic */ EnumEntries f193874S0;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: f */
    @NotNull
    public static final C46474g0 f193883f;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String rawValue;

    /* renamed from: g */
    public static final jt0 f193884g = new jt0("CancelledTripsItemDetailViewed", 0, "CancelledTripsItemDetailViewed");

    /* renamed from: h */
    public static final jt0 f193885h = new jt0("DeleteTripAlertPresented", 1, "DeleteTripAlertPresented");

    /* renamed from: i */
    public static final jt0 f193886i = new jt0("DeleteTripDialogPresented", 2, "DeleteTripDialogPresented");

    /* renamed from: j */
    public static final jt0 f193887j = new jt0("DeleteTripErrorToastPresented", 3, "DeleteTripErrorToastPresented");

    /* renamed from: k */
    public static final jt0 f193888k = new jt0("DeleteTripFailed", 4, "DeleteTripFailed");

    /* renamed from: l */
    public static final jt0 f193889l = new jt0("DeleteTripSucceeded", 5, "DeleteTripSucceeded");

    /* renamed from: m */
    public static final jt0 f193890m = new jt0("DeleteTripSuccessToastPresented", 6, "DeleteTripSuccessToastPresented");

    /* renamed from: n */
    public static final jt0 f193891n = new jt0("HeroModuleCampaign", 7, "HeroModuleCampaign");

    /* renamed from: o */
    public static final jt0 f193892o = new jt0("HeroModuleColdStart", 8, "HeroModuleColdStart");

    /* renamed from: p */
    public static final jt0 f193893p = new jt0("ItinActiveCar", 9, "ItinActiveCar");

    /* renamed from: q */
    public static final jt0 f193894q = new jt0("ItinActiveCruise", 10, "ItinActiveCruise");

    /* renamed from: r */
    public static final jt0 f193895r = new jt0("ItinActiveFlight", 11, "ItinActiveFlight");

    /* renamed from: s */
    public static final jt0 f193896s = new jt0("ItinActiveGT", 12, "ItinActiveGT");

    /* renamed from: t */
    public static final jt0 f193897t = new jt0("ItinActiveHotel", 13, "ItinActiveHotel");

    /* renamed from: u */
    public static final jt0 f193898u = new jt0("ItinActiveLX", 14, "ItinActiveLX");

    /* renamed from: v */
    public static final jt0 f193900v = new jt0("ItinActivePackageFH", 15, "ItinActivePackageFH");

    /* renamed from: w */
    public static final jt0 f193902w = new jt0("ItinActiveRail", 16, "ItinActiveRail");

    /* renamed from: x */
    public static final jt0 f193904x = new jt0("ItinCancellation", 17, "ItinCancellation");

    /* renamed from: y */
    public static final jt0 f193906y = new jt0("MoveItemDrawerPresented", 18, "MoveItemDrawerPresented");

    /* renamed from: z */
    public static final jt0 f193908z = new jt0("MoveItemErrorToastPresented", 19, "MoveItemErrorToastPresented");

    /* renamed from: A */
    public static final jt0 f193837A = new jt0("MoveItemSubmitted", 20, "MoveItemSubmitted");

    /* renamed from: B */
    public static final jt0 f193839B = new jt0("MoveItemSuccessToastPresented", 21, "MoveItemSuccessToastPresented");

    /* renamed from: C */
    public static final jt0 f193841C = new jt0("MoveItemSuceeded", 22, "MoveItemSuceeded");

    /* renamed from: D */
    public static final jt0 f193843D = new jt0("MoveLinkedItemsDialogPresented", 23, "MoveLinkedItemsDialogPresented");

    /* renamed from: E */
    public static final jt0 f193845E = new jt0("RemoveItemDialogPresented", 24, "RemoveItemDialogPresented");

    /* renamed from: F */
    public static final jt0 f193847F = new jt0("TripItemMenuPresented", 25, "TripItemMenuPresented");

    /* renamed from: G */
    public static final jt0 f193849G = new jt0("TripSignInDialogPresented", 26, "TripSignInDialogPresented");

    /* renamed from: H */
    public static final jt0 f193851H = new jt0("TripsCancelledItemDetailViewed", 27, "TripsCancelledItemDetailViewed");

    /* renamed from: I */
    public static final jt0 f193853I = new jt0("TripsCollabInviteConfirmationViewed", 28, "TripsCollabInviteConfirmationViewed");

    /* renamed from: J */
    public static final jt0 f193855J = new jt0("TripsCollabInviteFailureViewed", 29, "TripsCollabInviteFailureViewed");

    /* renamed from: K */
    public static final jt0 f193857K = new jt0("TripsCollabInviteSucceeded", 30, "TripsCollabInviteSucceeded");

    /* renamed from: L */
    public static final jt0 f193859L = new jt0("TripsCollabJoinGroupFailed", 31, "TripsCollabJoinGroupFailed");

    /* renamed from: M */
    public static final jt0 f193861M = new jt0("TripsCollabJoinGroupSucceeded", 32, "TripsCollabJoinGroupSucceeded");

    /* renamed from: N */
    public static final jt0 f193863N = new jt0("TripsCollabJoinTripConfirmationViewed", 33, "TripsCollabJoinTripConfirmationViewed");

    /* renamed from: O */
    public static final jt0 f193865O = new jt0("TripsCollabJoinTripErrorToastPresented", 34, "TripsCollabJoinTripErrorToastPresented");

    /* renamed from: P */
    public static final jt0 f193867P = new jt0("TripsCollabLandingScreenRedirectToTripOverView", 35, "TripsCollabLandingScreenRedirectToTripOverView");

    /* renamed from: Q */
    public static final jt0 f193869Q = new jt0("TripsCollabLandingScreenViewed", 36, "TripsCollabLandingScreenViewed");

    /* renamed from: R */
    public static final jt0 f193871R = new jt0("TripsCollabManageGroupViewed", 37, "TripsCollabManageGroupViewed");

    /* renamed from: S */
    public static final jt0 f193873S = new jt0("TripsCollabViewPresentedActivities", 38, "TripsCollabViewPresentedActivities");

    /* renamed from: T */
    public static final jt0 f193875T = new jt0("TripsCollabViewPresentedCars", 39, "TripsCollabViewPresentedCars");

    /* renamed from: U */
    public static final jt0 f193876U = new jt0("TripsCollabViewPresentedCruise", 40, "TripsCollabViewPresentedCruise");

    /* renamed from: V */
    public static final jt0 f193877V = new jt0("TripsCollabViewPresentedFlight", 41, "TripsCollabViewPresentedFlight");

    /* renamed from: W */
    public static final jt0 f193878W = new jt0("TripsCollabViewPresentedHotel", 42, "TripsCollabViewPresentedHotel");

    /* renamed from: X */
    public static final jt0 f193879X = new jt0("TripsCollabViewPresentedVacationRental", 43, "TripsCollabViewPresentedVacationRental");

    /* renamed from: Y */
    public static final jt0 f193880Y = new jt0("TripsEditItemSucceeded", 44, "TripsEditItemSucceeded");

    /* renamed from: Z */
    public static final jt0 f193881Z = new jt0("TripsEditTripErrorToastPresented", 45, "TripsEditTripErrorToastPresented");

    /* renamed from: u0 */
    public static final jt0 f193899u0 = new jt0("TripsEditTripPresented", 46, "TripsEditTripPresented");

    /* renamed from: v0 */
    public static final jt0 f193901v0 = new jt0("TripsEditTripSubmitted", 47, "TripsEditTripSubmitted");

    /* renamed from: w0 */
    public static final jt0 f193903w0 = new jt0("TripsEditTripSuccessToastPresented", 48, "TripsEditTripSuccessToastPresented");

    /* renamed from: x0 */
    public static final jt0 f193905x0 = new jt0("TripsFlightScheduleChangeBannerDisplayed", 49, "TripsFlightScheduleChangeBannerDisplayed");

    /* renamed from: y0 */
    public static final jt0 f193907y0 = new jt0("TripsHeroModuleCurrentTrip", 50, "TripsHeroModuleCurrentTrip");

    /* renamed from: z0 */
    public static final jt0 f193909z0 = new jt0("TripsHeroModulePossibleActivityTrip", 51, "TripsHeroModulePossibleActivityTrip");

    /* renamed from: A0 */
    public static final jt0 f193838A0 = new jt0("TripsHeroModulePossibleAirTrip", 52, "TripsHeroModulePossibleAirTrip");

    /* renamed from: B0 */
    public static final jt0 f193840B0 = new jt0("TripsHeroModulePossibleCarTrip", 53, "TripsHeroModulePossibleCarTrip");

    /* renamed from: C0 */
    public static final jt0 f193842C0 = new jt0("TripsHeroModulePossibleHotelTrip", 54, "TripsHeroModulePossibleHotelTrip");

    /* renamed from: D0 */
    public static final jt0 f193844D0 = new jt0("TripsHeroModulePossiblePackageHFTrip", 55, "TripsHeroModulePossiblePackageHFTrip");

    /* renamed from: E0 */
    public static final jt0 f193846E0 = new jt0("TripsHeroModulePossibleTrip", 56, "TripsHeroModulePossibleTrip");

    /* renamed from: F0 */
    public static final jt0 f193848F0 = new jt0("TripsHeroModulePotentialTrip", 57, "TripsHeroModulePotentialTrip");

    /* renamed from: G0 */
    public static final jt0 f193850G0 = new jt0("TripsHeroModuleUpcomingTrip", 58, "TripsHeroModuleUpcomingTrip");

    /* renamed from: H0 */
    public static final jt0 f193852H0 = new jt0("TripsItemDetailViewed", 59, "TripsItemDetailViewed");

    /* renamed from: I0 */
    public static final jt0 f193854I0 = new jt0("TripsListViewed", 60, "TripsListViewed");

    /* renamed from: J0 */
    public static final jt0 f193856J0 = new jt0("TripsModuleDestinationGuide", 61, "TripsModuleDestinationGuide");

    /* renamed from: K0 */
    public static final jt0 f193858K0 = new jt0("TripsModuleRecommendedActivity", 62, "TripsModuleRecommendedActivity");

    /* renamed from: L0 */
    public static final jt0 f193860L0 = new jt0("TripsModuleRecommendedCar", 63, "TripsModuleRecommendedCar");

    /* renamed from: M0 */
    public static final jt0 f193862M0 = new jt0("TripsModuleRecommendedHotel", 64, "TripsModuleRecommendedHotel");

    /* renamed from: N0 */
    public static final jt0 f193864N0 = new jt0("TripsOverviewViewed", 65, "TripsOverviewViewed");

    /* renamed from: O0 */
    public static final jt0 f193866O0 = new jt0("TripsTravelPlannerItinNumberPresent", 66, "TripsTravelPlannerItinNumberPresent");

    /* renamed from: P0 */
    public static final jt0 f193868P0 = new jt0("Unknown", 67, "Unknown");

    /* renamed from: Q0 */
    public static final jt0 f193870Q0 = new jt0("UNKNOWN__", 68, "UNKNOWN__");

    /* compiled from: EventType.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/jt0$a;", "", "<init>", "()V", "", "rawValue", "Lmd0/jt0;", "b", "(Ljava/lang/String;)Lmd0/jt0;", "Lma/g0;", "type", "Lma/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/g0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: md0.jt0$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C46474g0 m152327a() {
            return jt0.f193883f;
        }

        @NotNull
        /* renamed from: b */
        public final jt0 m152328b(@NotNull String rawValue) {
            jt0 next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<jt0> it = jt0.m152325i().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (Intrinsics.m123810e(next.getRawValue(), rawValue)) {
                    break;
                }
            }
            jt0 jt0Var = next;
            return jt0Var == null ? jt0.f193870Q0 : jt0Var;
        }

        public Companion() {
        }
    }

    static {
        jt0[] jt0VarArrM152323a = m152323a();
        f193872R0 = jt0VarArrM152323a;
        f193874S0 = EnumEntriesKt.m123683a(jt0VarArrM152323a);
        INSTANCE = new Companion(null);
        f193883f = new C46474g0("EventType", C41063f.m123530q("CancelledTripsItemDetailViewed", "DeleteTripAlertPresented", "DeleteTripDialogPresented", "DeleteTripErrorToastPresented", "DeleteTripFailed", "DeleteTripSucceeded", "DeleteTripSuccessToastPresented", "HeroModuleCampaign", "HeroModuleColdStart", "ItinActiveCar", "ItinActiveCruise", "ItinActiveFlight", "ItinActiveGT", "ItinActiveHotel", "ItinActiveLX", "ItinActivePackageFH", "ItinActiveRail", "ItinCancellation", "MoveItemDrawerPresented", "MoveItemErrorToastPresented", "MoveItemSubmitted", "MoveItemSuccessToastPresented", "MoveItemSuceeded", "MoveLinkedItemsDialogPresented", "RemoveItemDialogPresented", "TripItemMenuPresented", "TripSignInDialogPresented", "TripsCancelledItemDetailViewed", "TripsCollabInviteConfirmationViewed", "TripsCollabInviteFailureViewed", "TripsCollabInviteSucceeded", "TripsCollabJoinGroupFailed", "TripsCollabJoinGroupSucceeded", "TripsCollabJoinTripConfirmationViewed", "TripsCollabJoinTripErrorToastPresented", "TripsCollabLandingScreenRedirectToTripOverView", "TripsCollabLandingScreenViewed", "TripsCollabManageGroupViewed", "TripsCollabViewPresentedActivities", "TripsCollabViewPresentedCars", "TripsCollabViewPresentedCruise", "TripsCollabViewPresentedFlight", "TripsCollabViewPresentedHotel", "TripsCollabViewPresentedVacationRental", "TripsEditItemSucceeded", "TripsEditTripErrorToastPresented", "TripsEditTripPresented", "TripsEditTripSubmitted", "TripsEditTripSuccessToastPresented", "TripsFlightScheduleChangeBannerDisplayed", "TripsHeroModuleCurrentTrip", "TripsHeroModulePossibleActivityTrip", "TripsHeroModulePossibleAirTrip", "TripsHeroModulePossibleCarTrip", "TripsHeroModulePossibleHotelTrip", "TripsHeroModulePossiblePackageHFTrip", "TripsHeroModulePossibleTrip", "TripsHeroModulePotentialTrip", "TripsHeroModuleUpcomingTrip", "TripsItemDetailViewed", "TripsListViewed", "TripsModuleDestinationGuide", "TripsModuleRecommendedActivity", "TripsModuleRecommendedCar", "TripsModuleRecommendedHotel", "TripsOverviewViewed", "TripsTravelPlannerItinNumberPresent", "Unknown"));
    }

    public jt0(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ jt0[] m152323a() {
        return new jt0[]{f193884g, f193885h, f193886i, f193887j, f193888k, f193889l, f193890m, f193891n, f193892o, f193893p, f193894q, f193895r, f193896s, f193897t, f193898u, f193900v, f193902w, f193904x, f193906y, f193908z, f193837A, f193839B, f193841C, f193843D, f193845E, f193847F, f193849G, f193851H, f193853I, f193855J, f193857K, f193859L, f193861M, f193863N, f193865O, f193867P, f193869Q, f193871R, f193873S, f193875T, f193876U, f193877V, f193878W, f193879X, f193880Y, f193881Z, f193899u0, f193901v0, f193903w0, f193905x0, f193907y0, f193909z0, f193838A0, f193840B0, f193842C0, f193844D0, f193846E0, f193848F0, f193850G0, f193852H0, f193854I0, f193856J0, f193858K0, f193860L0, f193862M0, f193864N0, f193866O0, f193868P0, f193870Q0};
    }

    @NotNull
    /* renamed from: i */
    public static EnumEntries<jt0> m152325i() {
        return f193874S0;
    }

    public static jt0 valueOf(String str) {
        return (jt0) Enum.valueOf(jt0.class, str);
    }

    public static jt0[] values() {
        return (jt0[]) f193872R0.clone();
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getRawValue() {
        return this.rawValue;
    }
}
