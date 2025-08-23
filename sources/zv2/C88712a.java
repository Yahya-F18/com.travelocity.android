package zv2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import f90.TripAssistGoalFailureResponse;
import f90.TripAssistGoalMessagingCard;
import f90.TripAssistGoalMessagingCardAction;
import java.util.List;
import ke.ClientSideAnalytics;
import ke.ClientSideImpressionEventAnalytics;
import ke.UisPrimeClientSideAnalytics;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import md0.EnumC51754ym;
import org.jetbrains.annotations.NotNull;
import re.IconFragment;
import sb3.EnumC68177b;
import sb3.EnumC68178c;
import t50.TripsMessagingCard;
import y40.TripsUILinkActionWithUisPrimeAnalytics;
import y40.TripsUITextLinkAction;

/* compiled from: TripAssistDataHelper.kt */
@Metadata(m122959d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0005\u001a\u00020\u0004*\u00020\u0001H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\"\u0018\u0010\u000b\u001a\u00020\b*\u00020\u00078@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\n\"\u001a\u0010\u000f\u001a\u0004\u0018\u00010\f*\u00020\u00078@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e\"\u0018\u0010\u0013\u001a\u00020\u0010*\u00020\u00078@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012\"\u0018\u0010\u0016\u001a\u00020\u0001*\u00020\u00078@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015\"\u001a\u0010\u001a\u001a\u0004\u0018\u00010\u0017*\u00020\u00078@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019\"\u001a\u0010\u001c\u001a\u0004\u0018\u00010\u0017*\u00020\u00078@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0019\"\u001a\u0010\u001e\u001a\u0004\u0018\u00010\f*\u00020\u00078@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u000e\"\u0018\u0010\"\u001a\u00020\u001f*\u00020\f8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b \u0010!\"\u0018\u0010%\u001a\u00020\u0010*\u00020\u001f8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b#\u0010$\"\u001a\u0010%\u001a\u0004\u0018\u00010\u0010*\u00020\u00078@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b&\u0010\u0012\"\u001a\u0010*\u001a\u0004\u0018\u00010'*\u00020\u00078@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b(\u0010)\"\u0018\u0010*\u001a\u00020'*\u00020\f8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b+\u0010,\"\u0018\u00101\u001a\u00020.*\u00020-8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b/\u00100\"\u0018\u00106\u001a\u000203*\u0002028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b4\u00105¨\u00067"}, m122960d2 = {"Lmd0/ym;", "Lsb3/b;", "p", "(Lmd0/ym;)Lsb3/b;", "Lsb3/c;", "o", "(Lsb3/b;)Lsb3/c;", "Lf90/e;", "Lt50/b0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lf90/e;)Lt50/b0;", "tripAssistGoalMessagingCard", "Ly40/d0;", "e", "(Lf90/e;)Ly40/d0;", "tripAssistGoalMessagingCardAction", "", "d", "(Lf90/e;)Ljava/lang/String;", "tripAssistGoalMessagingCardAccessibility", PhoneLaunchActivity.TAG, "(Lf90/e;)Lsb3/b;", "tripAssistGoalMessagingCardBackground", "Lre/kx;", "g", "(Lf90/e;)Lre/kx;", "tripAssistGoalMessagingCardFrontIcon", "h", "tripAssistGoalMessagingCardTrailingIcon", "j", "tripsUILinkAction", "Ly40/s;", "i", "(Ly40/d0;)Ly40/s;", "tripUILinkActionWithUisPrimeAnalytics", "n", "(Ly40/s;)Ljava/lang/String;", "uriValue", "m", "Lke/m4;", "k", "(Lf90/e;)Lke/m4;", "uisPrimeClientSideAnalytics", "l", "(Ly40/d0;)Lke/m4;", "Lf90/a;", "Lke/n;", "b", "(Lf90/a;)Lke/n;", "clientSideImpressionEventAnalytics", "Lf90/a$b;", "Lke/l;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lf90/a$b;)Lke/l;", "clientSideAnalytics", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: zv2.a */
/* loaded from: classes2.dex */
public final class C88712a {

    /* compiled from: TripAssistDataHelper.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zv2.a$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f366922a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f366923b;

        static {
            int[] iArr = new int[EnumC51754ym.values().length];
            try {
                iArr[EnumC51754ym.f206848i.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC51754ym.f206846g.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC51754ym.f206847h.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f366922a = iArr;
            int[] iArr2 = new int[EnumC68177b.values().length];
            try {
                iArr2[EnumC68177b.f272714f.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            f366923b = iArr2;
        }
    }

    @NotNull
    /* renamed from: a */
    public static final ClientSideAnalytics m278678a(@NotNull TripAssistGoalFailureResponse.RefreshButton refreshButton) {
        Intrinsics.checkNotNullParameter(refreshButton, "<this>");
        return refreshButton.getTripsUIRefreshAction().getAnalytics().getClientSideAnalytics();
    }

    @NotNull
    /* renamed from: b */
    public static final ClientSideImpressionEventAnalytics m278679b(@NotNull TripAssistGoalFailureResponse tripAssistGoalFailureResponse) {
        Intrinsics.checkNotNullParameter(tripAssistGoalFailureResponse, "<this>");
        return tripAssistGoalFailureResponse.getImpressionAnalytics().getClientSideImpressionEventAnalytics();
    }

    @NotNull
    /* renamed from: c */
    public static final TripsMessagingCard m278680c(@NotNull TripAssistGoalMessagingCard tripAssistGoalMessagingCard) {
        Intrinsics.checkNotNullParameter(tripAssistGoalMessagingCard, "<this>");
        return tripAssistGoalMessagingCard.getCard().getTripsMessagingCard();
    }

    @NotNull
    /* renamed from: d */
    public static final String m278681d(@NotNull TripAssistGoalMessagingCard tripAssistGoalMessagingCard) {
        Intrinsics.checkNotNullParameter(tripAssistGoalMessagingCard, "<this>");
        return m278680c(tripAssistGoalMessagingCard).getAccessibility();
    }

    /* renamed from: e */
    public static final TripsUITextLinkAction m278682e(@NotNull TripAssistGoalMessagingCard tripAssistGoalMessagingCard) {
        TripAssistGoalMessagingCard.Action action;
        TripAssistGoalMessagingCardAction tripAssistGoalMessagingCardAction;
        Intrinsics.checkNotNullParameter(tripAssistGoalMessagingCard, "<this>");
        List<TripAssistGoalMessagingCard.Action> listM78938a = tripAssistGoalMessagingCard.m78938a();
        if (listM78938a == null || (action = (TripAssistGoalMessagingCard.Action) CollectionsKt.m123365x0(listM78938a, 0)) == null || (tripAssistGoalMessagingCardAction = action.getTripAssistGoalMessagingCardAction()) == null) {
            return null;
        }
        return tripAssistGoalMessagingCardAction.getTripsUITextLinkAction();
    }

    @NotNull
    /* renamed from: f */
    public static final EnumC68177b m278683f(@NotNull TripAssistGoalMessagingCard tripAssistGoalMessagingCard) {
        EnumC68177b enumC68177bM278693p;
        Intrinsics.checkNotNullParameter(tripAssistGoalMessagingCard, "<this>");
        EnumC51754ym background = m278680c(tripAssistGoalMessagingCard).getBackground();
        return (background == null || (enumC68177bM278693p = m278693p(background)) == null) ? EnumC68177b.f272713e : enumC68177bM278693p;
    }

    /* renamed from: g */
    public static final IconFragment m278684g(@NotNull TripAssistGoalMessagingCard tripAssistGoalMessagingCard) {
        Intrinsics.checkNotNullParameter(tripAssistGoalMessagingCard, "<this>");
        TripsMessagingCard.OnIcon onIcon = m278680c(tripAssistGoalMessagingCard).getGraphic().getOnIcon();
        if (onIcon != null) {
            return onIcon.getIconFragment();
        }
        return null;
    }

    /* renamed from: h */
    public static final IconFragment m278685h(@NotNull TripAssistGoalMessagingCard tripAssistGoalMessagingCard) {
        TripsMessagingCard.OnIcon1 onIcon;
        Intrinsics.checkNotNullParameter(tripAssistGoalMessagingCard, "<this>");
        TripsMessagingCard.TrailingGraphic trailingGraphic = m278680c(tripAssistGoalMessagingCard).getTrailingGraphic();
        if (trailingGraphic == null || (onIcon = trailingGraphic.getOnIcon()) == null) {
            return null;
        }
        return onIcon.getIconFragment();
    }

    @NotNull
    /* renamed from: i */
    public static final TripsUILinkActionWithUisPrimeAnalytics m278686i(@NotNull TripsUITextLinkAction tripsUITextLinkAction) {
        Intrinsics.checkNotNullParameter(tripsUITextLinkAction, "<this>");
        return tripsUITextLinkAction.getAction().getTripsUILinkActionWithUisPrimeAnalytics();
    }

    /* renamed from: j */
    public static final TripsUITextLinkAction m278687j(@NotNull TripAssistGoalMessagingCard tripAssistGoalMessagingCard) {
        TripAssistGoalMessagingCard.Action action;
        TripAssistGoalMessagingCardAction tripAssistGoalMessagingCardAction;
        Intrinsics.checkNotNullParameter(tripAssistGoalMessagingCard, "<this>");
        List<TripAssistGoalMessagingCard.Action> listM78938a = tripAssistGoalMessagingCard.m78938a();
        if (listM78938a == null || (action = (TripAssistGoalMessagingCard.Action) CollectionsKt.m123365x0(listM78938a, 0)) == null || (tripAssistGoalMessagingCardAction = action.getTripAssistGoalMessagingCardAction()) == null) {
            return null;
        }
        return tripAssistGoalMessagingCardAction.getTripsUITextLinkAction();
    }

    /* renamed from: k */
    public static final UisPrimeClientSideAnalytics m278688k(@NotNull TripAssistGoalMessagingCard tripAssistGoalMessagingCard) {
        Intrinsics.checkNotNullParameter(tripAssistGoalMessagingCard, "<this>");
        TripsMessagingCard.Analytics analytics = tripAssistGoalMessagingCard.getCard().getTripsMessagingCard().getAnalytics();
        if (analytics != null) {
            return analytics.getUisPrimeClientSideAnalytics();
        }
        return null;
    }

    @NotNull
    /* renamed from: l */
    public static final UisPrimeClientSideAnalytics m278689l(@NotNull TripsUITextLinkAction tripsUITextLinkAction) {
        Intrinsics.checkNotNullParameter(tripsUITextLinkAction, "<this>");
        return tripsUITextLinkAction.getAction().getTripsUILinkActionWithUisPrimeAnalytics().getAnalytics().getUisPrimeClientSideAnalytics();
    }

    /* renamed from: m */
    public static final String m278690m(@NotNull TripAssistGoalMessagingCard tripAssistGoalMessagingCard) {
        TripsUILinkActionWithUisPrimeAnalytics tripsUILinkActionWithUisPrimeAnalyticsM278686i;
        Intrinsics.checkNotNullParameter(tripAssistGoalMessagingCard, "<this>");
        TripsUITextLinkAction tripsUITextLinkActionM278687j = m278687j(tripAssistGoalMessagingCard);
        if (tripsUITextLinkActionM278687j == null || (tripsUILinkActionWithUisPrimeAnalyticsM278686i = m278686i(tripsUITextLinkActionM278687j)) == null) {
            return null;
        }
        return m278691n(tripsUILinkActionWithUisPrimeAnalyticsM278686i);
    }

    @NotNull
    /* renamed from: n */
    public static final String m278691n(@NotNull TripsUILinkActionWithUisPrimeAnalytics tripsUILinkActionWithUisPrimeAnalytics) {
        Intrinsics.checkNotNullParameter(tripsUILinkActionWithUisPrimeAnalytics, "<this>");
        return tripsUILinkActionWithUisPrimeAnalytics.getResource().getUri().getValue();
    }

    @NotNull
    /* renamed from: o */
    public static final EnumC68178c m278692o(@NotNull EnumC68177b enumC68177b) {
        Intrinsics.checkNotNullParameter(enumC68177b, "<this>");
        return a.f366923b[enumC68177b.ordinal()] == 1 ? EnumC68178c.f272727d : EnumC68178c.f272728e;
    }

    @NotNull
    /* renamed from: p */
    public static final EnumC68177b m278693p(@NotNull EnumC51754ym enumC51754ym) {
        Intrinsics.checkNotNullParameter(enumC51754ym, "<this>");
        int i14 = a.f366922a[enumC51754ym.ordinal()];
        return (i14 == 1 || i14 == 2) ? EnumC68177b.f272713e : i14 != 3 ? EnumC68177b.f272713e : EnumC68177b.f272714f;
    }
}
