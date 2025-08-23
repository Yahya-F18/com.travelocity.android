package tm;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: UniversalProfileDashboard.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0018\b\u0087\b\u0018\u00002\u00020\u0001:\u0006&\u001f\u001d\"$ BS\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b \u0010*R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\b8\u0006¢\u0006\f\n\u0004\b+\u0010)\u001a\u0004\b\u001d\u0010*R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b(\u0010.R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b$\u00101¨\u00062"}, m122960d2 = {"Ltm/a5;", "Lma/m0;", "", "accountUpgradeStatus", "Ltm/a5$b;", "heading", "Ltm/a5$a;", "footer", "", "Ltm/a5$d;", UrlParamsAndKeys.optionsParam, "Ltm/a5$c;", "impression", "Ltm/a5$f;", "signOutLauncher", "Ltm/a5$e;", "signInButton", "<init>", "(Ljava/lang/String;Ltm/a5$b;Ltm/a5$a;Ljava/util/List;Ljava/util/List;Ltm/a5$f;Ltm/a5$e;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", "Ltm/a5$b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ltm/a5$b;", PhoneLaunchActivity.TAG, "Ltm/a5$a;", "b", "()Ltm/a5$a;", "g", "Ljava/util/List;", "()Ljava/util/List;", "h", "i", "Ltm/a5$f;", "()Ltm/a5$f;", "j", "Ltm/a5$e;", "()Ltm/a5$e;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tm.a5, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class UniversalProfileDashboard implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String accountUpgradeStatus;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final Heading heading;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final Footer footer;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Option> options;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Impression> impression;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final SignOutLauncher signOutLauncher;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final SignInButton signInButton;

    /* compiled from: UniversalProfileDashboard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ltm/a5$a;", "", "", "__typename", "Ltm/b5;", "universalProfileDashboardFooter", "<init>", "(Ljava/lang/String;Ltm/b5;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltm/b5;", "()Ltm/b5;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tm.a5$a, reason: from toString */
    public static final /* data */ class Footer {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final UniversalProfileDashboardFooter universalProfileDashboardFooter;

        public Footer(@NotNull String __typename, @NotNull UniversalProfileDashboardFooter universalProfileDashboardFooter) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(universalProfileDashboardFooter, "universalProfileDashboardFooter");
            this.__typename = __typename;
            this.universalProfileDashboardFooter = universalProfileDashboardFooter;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final UniversalProfileDashboardFooter getUniversalProfileDashboardFooter() {
            return this.universalProfileDashboardFooter;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Footer)) {
                return false;
            }
            Footer footer = (Footer) other;
            return Intrinsics.m123810e(this.__typename, footer.__typename) && Intrinsics.m123810e(this.universalProfileDashboardFooter, footer.universalProfileDashboardFooter);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.universalProfileDashboardFooter.hashCode();
        }

        @NotNull
        public String toString() {
            return "Footer(__typename=" + this.__typename + ", universalProfileDashboardFooter=" + this.universalProfileDashboardFooter + ")";
        }
    }

    /* compiled from: UniversalProfileDashboard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ltm/a5$b;", "", "", "__typename", "Ltm/e5;", "universalProfileDashboardHeading", "<init>", "(Ljava/lang/String;Ltm/e5;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltm/e5;", "()Ltm/e5;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tm.a5$b, reason: from toString */
    public static final /* data */ class Heading {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final UniversalProfileDashboardHeading universalProfileDashboardHeading;

        public Heading(@NotNull String __typename, @NotNull UniversalProfileDashboardHeading universalProfileDashboardHeading) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(universalProfileDashboardHeading, "universalProfileDashboardHeading");
            this.__typename = __typename;
            this.universalProfileDashboardHeading = universalProfileDashboardHeading;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final UniversalProfileDashboardHeading getUniversalProfileDashboardHeading() {
            return this.universalProfileDashboardHeading;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Heading)) {
                return false;
            }
            Heading heading = (Heading) other;
            return Intrinsics.m123810e(this.__typename, heading.__typename) && Intrinsics.m123810e(this.universalProfileDashboardHeading, heading.universalProfileDashboardHeading);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.universalProfileDashboardHeading.hashCode();
        }

        @NotNull
        public String toString() {
            return "Heading(__typename=" + this.__typename + ", universalProfileDashboardHeading=" + this.universalProfileDashboardHeading + ")";
        }
    }

    /* compiled from: UniversalProfileDashboard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ltm/a5$c;", "", "", "__typename", "Ltm/u1;", "universalProfileAnalyticEvent", "<init>", "(Ljava/lang/String;Ltm/u1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltm/u1;", "()Ltm/u1;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tm.a5$c, reason: from toString */
    public static final /* data */ class Impression {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final UniversalProfileAnalyticEvent universalProfileAnalyticEvent;

        public Impression(@NotNull String __typename, @NotNull UniversalProfileAnalyticEvent universalProfileAnalyticEvent) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(universalProfileAnalyticEvent, "universalProfileAnalyticEvent");
            this.__typename = __typename;
            this.universalProfileAnalyticEvent = universalProfileAnalyticEvent;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final UniversalProfileAnalyticEvent getUniversalProfileAnalyticEvent() {
            return this.universalProfileAnalyticEvent;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Impression)) {
                return false;
            }
            Impression impression = (Impression) other;
            return Intrinsics.m123810e(this.__typename, impression.__typename) && Intrinsics.m123810e(this.universalProfileAnalyticEvent, impression.universalProfileAnalyticEvent);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.universalProfileAnalyticEvent.hashCode();
        }

        @NotNull
        public String toString() {
            return "Impression(__typename=" + this.__typename + ", universalProfileAnalyticEvent=" + this.universalProfileAnalyticEvent + ")";
        }
    }

    /* compiled from: UniversalProfileDashboard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ltm/a5$d;", "", "", "__typename", "Ltm/o5;", "universalProfileDashboardMessagingCard", "<init>", "(Ljava/lang/String;Ltm/o5;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltm/o5;", "()Ltm/o5;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tm.a5$d, reason: from toString */
    public static final /* data */ class Option {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final UniversalProfileDashboardMessagingCard universalProfileDashboardMessagingCard;

        public Option(@NotNull String __typename, @NotNull UniversalProfileDashboardMessagingCard universalProfileDashboardMessagingCard) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(universalProfileDashboardMessagingCard, "universalProfileDashboardMessagingCard");
            this.__typename = __typename;
            this.universalProfileDashboardMessagingCard = universalProfileDashboardMessagingCard;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final UniversalProfileDashboardMessagingCard getUniversalProfileDashboardMessagingCard() {
            return this.universalProfileDashboardMessagingCard;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Option)) {
                return false;
            }
            Option option = (Option) other;
            return Intrinsics.m123810e(this.__typename, option.__typename) && Intrinsics.m123810e(this.universalProfileDashboardMessagingCard, option.universalProfileDashboardMessagingCard);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.universalProfileDashboardMessagingCard.hashCode();
        }

        @NotNull
        public String toString() {
            return "Option(__typename=" + this.__typename + ", universalProfileDashboardMessagingCard=" + this.universalProfileDashboardMessagingCard + ")";
        }
    }

    /* compiled from: UniversalProfileDashboard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ltm/a5$e;", "", "", "__typename", "Ltm/g3;", "universalProfileButton", "<init>", "(Ljava/lang/String;Ltm/g3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltm/g3;", "()Ltm/g3;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tm.a5$e, reason: from toString */
    public static final /* data */ class SignInButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final UniversalProfileButton universalProfileButton;

        public SignInButton(@NotNull String __typename, @NotNull UniversalProfileButton universalProfileButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(universalProfileButton, "universalProfileButton");
            this.__typename = __typename;
            this.universalProfileButton = universalProfileButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final UniversalProfileButton getUniversalProfileButton() {
            return this.universalProfileButton;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SignInButton)) {
                return false;
            }
            SignInButton signInButton = (SignInButton) other;
            return Intrinsics.m123810e(this.__typename, signInButton.__typename) && Intrinsics.m123810e(this.universalProfileButton, signInButton.universalProfileButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.universalProfileButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "SignInButton(__typename=" + this.__typename + ", universalProfileButton=" + this.universalProfileButton + ")";
        }
    }

    /* compiled from: UniversalProfileDashboard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ltm/a5$f;", "", "", "__typename", "Ltm/wc;", "universalProfileSignOutLauncher", "<init>", "(Ljava/lang/String;Ltm/wc;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltm/wc;", "()Ltm/wc;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tm.a5$f, reason: from toString */
    public static final /* data */ class SignOutLauncher {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final UniversalProfileSignOutLauncher universalProfileSignOutLauncher;

        public SignOutLauncher(@NotNull String __typename, @NotNull UniversalProfileSignOutLauncher universalProfileSignOutLauncher) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(universalProfileSignOutLauncher, "universalProfileSignOutLauncher");
            this.__typename = __typename;
            this.universalProfileSignOutLauncher = universalProfileSignOutLauncher;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final UniversalProfileSignOutLauncher getUniversalProfileSignOutLauncher() {
            return this.universalProfileSignOutLauncher;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SignOutLauncher)) {
                return false;
            }
            SignOutLauncher signOutLauncher = (SignOutLauncher) other;
            return Intrinsics.m123810e(this.__typename, signOutLauncher.__typename) && Intrinsics.m123810e(this.universalProfileSignOutLauncher, signOutLauncher.universalProfileSignOutLauncher);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.universalProfileSignOutLauncher.hashCode();
        }

        @NotNull
        public String toString() {
            return "SignOutLauncher(__typename=" + this.__typename + ", universalProfileSignOutLauncher=" + this.universalProfileSignOutLauncher + ")";
        }
    }

    public UniversalProfileDashboard(String str, @NotNull Heading heading, Footer footer, @NotNull List<Option> options, @NotNull List<Impression> impression, SignOutLauncher signOutLauncher, SignInButton signInButton) {
        Intrinsics.checkNotNullParameter(heading, "heading");
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(impression, "impression");
        this.accountUpgradeStatus = str;
        this.heading = heading;
        this.footer = footer;
        this.options = options;
        this.impression = impression;
        this.signOutLauncher = signOutLauncher;
        this.signInButton = signInButton;
    }

    /* renamed from: a, reason: from getter */
    public final String getAccountUpgradeStatus() {
        return this.accountUpgradeStatus;
    }

    /* renamed from: b, reason: from getter */
    public final Footer getFooter() {
        return this.footer;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final Heading getHeading() {
        return this.heading;
    }

    @NotNull
    /* renamed from: d */
    public final List<Impression> m230889d() {
        return this.impression;
    }

    @NotNull
    /* renamed from: e */
    public final List<Option> m230890e() {
        return this.options;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UniversalProfileDashboard)) {
            return false;
        }
        UniversalProfileDashboard universalProfileDashboard = (UniversalProfileDashboard) other;
        return Intrinsics.m123810e(this.accountUpgradeStatus, universalProfileDashboard.accountUpgradeStatus) && Intrinsics.m123810e(this.heading, universalProfileDashboard.heading) && Intrinsics.m123810e(this.footer, universalProfileDashboard.footer) && Intrinsics.m123810e(this.options, universalProfileDashboard.options) && Intrinsics.m123810e(this.impression, universalProfileDashboard.impression) && Intrinsics.m123810e(this.signOutLauncher, universalProfileDashboard.signOutLauncher) && Intrinsics.m123810e(this.signInButton, universalProfileDashboard.signInButton);
    }

    /* renamed from: f, reason: from getter */
    public final SignInButton getSignInButton() {
        return this.signInButton;
    }

    /* renamed from: g, reason: from getter */
    public final SignOutLauncher getSignOutLauncher() {
        return this.signOutLauncher;
    }

    public int hashCode() {
        String str = this.accountUpgradeStatus;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.heading.hashCode()) * 31;
        Footer footer = this.footer;
        int iHashCode2 = (((((iHashCode + (footer == null ? 0 : footer.hashCode())) * 31) + this.options.hashCode()) * 31) + this.impression.hashCode()) * 31;
        SignOutLauncher signOutLauncher = this.signOutLauncher;
        int iHashCode3 = (iHashCode2 + (signOutLauncher == null ? 0 : signOutLauncher.hashCode())) * 31;
        SignInButton signInButton = this.signInButton;
        return iHashCode3 + (signInButton != null ? signInButton.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "UniversalProfileDashboard(accountUpgradeStatus=" + this.accountUpgradeStatus + ", heading=" + this.heading + ", footer=" + this.footer + ", options=" + this.options + ", impression=" + this.impression + ", signOutLauncher=" + this.signOutLauncher + ", signInButton=" + this.signInButton + ")";
    }
}
