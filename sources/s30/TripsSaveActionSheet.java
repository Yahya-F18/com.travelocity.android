package s30;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsSaveActionSheet.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001a\b\u0086\b\u0018\u00002\u00020\u0001:\u0005\u001e\"%\u001c BI\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\u0013R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b\u001c\u0010)R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b \u0010,R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b#\u0010/R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b'\u00102¨\u00063"}, m122960d2 = {"Ls30/fj;", "Lma/m0;", "", "", "description", "heading", "Ls30/fj$a;", "impressionTracking", "Ls30/fj$b;", "primaryCTA", "Ls30/fj$c;", "savedTripSummarySection", "Ls30/fj$d;", "secondaryCTA", "Ls30/fj$e;", "toolbar", "<init>", "(Ljava/util/List;Ljava/lang/String;Ls30/fj$a;Ls30/fj$b;Ls30/fj$c;Ls30/fj$d;Ls30/fj$e;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "e", "Ljava/lang/String;", "b", PhoneLaunchActivity.TAG, "Ls30/fj$a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ls30/fj$a;", "g", "Ls30/fj$b;", "()Ls30/fj$b;", "h", "Ls30/fj$c;", "()Ls30/fj$c;", "i", "Ls30/fj$d;", "()Ls30/fj$d;", "j", "Ls30/fj$e;", "()Ls30/fj$e;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: s30.fj, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class TripsSaveActionSheet implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final List<String> description;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String heading;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final ImpressionTracking impressionTracking;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final PrimaryCTA primaryCTA;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final SavedTripSummarySection savedTripSummarySection;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final SecondaryCTA secondaryCTA;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final Toolbar toolbar;

    /* compiled from: TripsSaveActionSheet.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ls30/fj$a;", "", "", "__typename", "Ls30/h;", "clientSideImpressionAnalytics", "<init>", "(Ljava/lang/String;Ls30/h;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ls30/h;", "()Ls30/h;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: s30.fj$a, reason: from toString */
    public static final /* data */ class ImpressionTracking {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideImpressionAnalytics clientSideImpressionAnalytics;

        public ImpressionTracking(@NotNull String __typename, @NotNull ClientSideImpressionAnalytics clientSideImpressionAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(clientSideImpressionAnalytics, "clientSideImpressionAnalytics");
            this.__typename = __typename;
            this.clientSideImpressionAnalytics = clientSideImpressionAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ClientSideImpressionAnalytics getClientSideImpressionAnalytics() {
            return this.clientSideImpressionAnalytics;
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
            if (!(other instanceof ImpressionTracking)) {
                return false;
            }
            ImpressionTracking impressionTracking = (ImpressionTracking) other;
            return Intrinsics.m123810e(this.__typename, impressionTracking.__typename) && Intrinsics.m123810e(this.clientSideImpressionAnalytics, impressionTracking.clientSideImpressionAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clientSideImpressionAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "ImpressionTracking(__typename=" + this.__typename + ", clientSideImpressionAnalytics=" + this.clientSideImpressionAnalytics + ")";
        }
    }

    /* compiled from: TripsSaveActionSheet.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ls30/fj$b;", "", "", "__typename", "Ls30/d3;", "tripsButton", "<init>", "(Ljava/lang/String;Ls30/d3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ls30/d3;", "()Ls30/d3;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: s30.fj$b, reason: from toString */
    public static final /* data */ class PrimaryCTA {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsButton tripsButton;

        public PrimaryCTA(@NotNull String __typename, @NotNull TripsButton tripsButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsButton, "tripsButton");
            this.__typename = __typename;
            this.tripsButton = tripsButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsButton getTripsButton() {
            return this.tripsButton;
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
            if (!(other instanceof PrimaryCTA)) {
                return false;
            }
            PrimaryCTA primaryCTA = (PrimaryCTA) other;
            return Intrinsics.m123810e(this.__typename, primaryCTA.__typename) && Intrinsics.m123810e(this.tripsButton, primaryCTA.tripsButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "PrimaryCTA(__typename=" + this.__typename + ", tripsButton=" + this.tripsButton + ")";
        }
    }

    /* compiled from: TripsSaveActionSheet.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ls30/fj$c;", "", "", "__typename", "Ls30/p0;", "savedTripSummarySection", "<init>", "(Ljava/lang/String;Ls30/p0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ls30/p0;", "()Ls30/p0;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: s30.fj$c, reason: from toString */
    public static final /* data */ class SavedTripSummarySection {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final s30.SavedTripSummarySection savedTripSummarySection;

        public SavedTripSummarySection(@NotNull String __typename, @NotNull s30.SavedTripSummarySection savedTripSummarySection) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(savedTripSummarySection, "savedTripSummarySection");
            this.__typename = __typename;
            this.savedTripSummarySection = savedTripSummarySection;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final s30.SavedTripSummarySection getSavedTripSummarySection() {
            return this.savedTripSummarySection;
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
            if (!(other instanceof SavedTripSummarySection)) {
                return false;
            }
            SavedTripSummarySection savedTripSummarySection = (SavedTripSummarySection) other;
            return Intrinsics.m123810e(this.__typename, savedTripSummarySection.__typename) && Intrinsics.m123810e(this.savedTripSummarySection, savedTripSummarySection.savedTripSummarySection);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.savedTripSummarySection.hashCode();
        }

        @NotNull
        public String toString() {
            return "SavedTripSummarySection(__typename=" + this.__typename + ", savedTripSummarySection=" + this.savedTripSummarySection + ")";
        }
    }

    /* compiled from: TripsSaveActionSheet.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ls30/fj$d;", "", "", "__typename", "Ls30/d3;", "tripsButton", "<init>", "(Ljava/lang/String;Ls30/d3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ls30/d3;", "()Ls30/d3;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: s30.fj$d, reason: from toString */
    public static final /* data */ class SecondaryCTA {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsButton tripsButton;

        public SecondaryCTA(@NotNull String __typename, @NotNull TripsButton tripsButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsButton, "tripsButton");
            this.__typename = __typename;
            this.tripsButton = tripsButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsButton getTripsButton() {
            return this.tripsButton;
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
            if (!(other instanceof SecondaryCTA)) {
                return false;
            }
            SecondaryCTA secondaryCTA = (SecondaryCTA) other;
            return Intrinsics.m123810e(this.__typename, secondaryCTA.__typename) && Intrinsics.m123810e(this.tripsButton, secondaryCTA.tripsButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "SecondaryCTA(__typename=" + this.__typename + ", tripsButton=" + this.tripsButton + ")";
        }
    }

    /* compiled from: TripsSaveActionSheet.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ls30/fj$e;", "", "", "__typename", "Ls30/io;", "tripsToolbar", "<init>", "(Ljava/lang/String;Ls30/io;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ls30/io;", "()Ls30/io;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: s30.fj$e, reason: from toString */
    public static final /* data */ class Toolbar {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsToolbar tripsToolbar;

        public Toolbar(@NotNull String __typename, @NotNull TripsToolbar tripsToolbar) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsToolbar, "tripsToolbar");
            this.__typename = __typename;
            this.tripsToolbar = tripsToolbar;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsToolbar getTripsToolbar() {
            return this.tripsToolbar;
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
            if (!(other instanceof Toolbar)) {
                return false;
            }
            Toolbar toolbar = (Toolbar) other;
            return Intrinsics.m123810e(this.__typename, toolbar.__typename) && Intrinsics.m123810e(this.tripsToolbar, toolbar.tripsToolbar);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsToolbar.hashCode();
        }

        @NotNull
        public String toString() {
            return "Toolbar(__typename=" + this.__typename + ", tripsToolbar=" + this.tripsToolbar + ")";
        }
    }

    public TripsSaveActionSheet(List<String> list, String str, @NotNull ImpressionTracking impressionTracking, @NotNull PrimaryCTA primaryCTA, @NotNull SavedTripSummarySection savedTripSummarySection, @NotNull SecondaryCTA secondaryCTA, @NotNull Toolbar toolbar) {
        Intrinsics.checkNotNullParameter(impressionTracking, "impressionTracking");
        Intrinsics.checkNotNullParameter(primaryCTA, "primaryCTA");
        Intrinsics.checkNotNullParameter(savedTripSummarySection, "savedTripSummarySection");
        Intrinsics.checkNotNullParameter(secondaryCTA, "secondaryCTA");
        Intrinsics.checkNotNullParameter(toolbar, "toolbar");
        this.description = list;
        this.heading = str;
        this.impressionTracking = impressionTracking;
        this.primaryCTA = primaryCTA;
        this.savedTripSummarySection = savedTripSummarySection;
        this.secondaryCTA = secondaryCTA;
        this.toolbar = toolbar;
    }

    /* renamed from: a */
    public final List<String> m211125a() {
        return this.description;
    }

    /* renamed from: b, reason: from getter */
    public final String getHeading() {
        return this.heading;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final ImpressionTracking getImpressionTracking() {
        return this.impressionTracking;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final PrimaryCTA getPrimaryCTA() {
        return this.primaryCTA;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final SavedTripSummarySection getSavedTripSummarySection() {
        return this.savedTripSummarySection;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsSaveActionSheet)) {
            return false;
        }
        TripsSaveActionSheet tripsSaveActionSheet = (TripsSaveActionSheet) other;
        return Intrinsics.m123810e(this.description, tripsSaveActionSheet.description) && Intrinsics.m123810e(this.heading, tripsSaveActionSheet.heading) && Intrinsics.m123810e(this.impressionTracking, tripsSaveActionSheet.impressionTracking) && Intrinsics.m123810e(this.primaryCTA, tripsSaveActionSheet.primaryCTA) && Intrinsics.m123810e(this.savedTripSummarySection, tripsSaveActionSheet.savedTripSummarySection) && Intrinsics.m123810e(this.secondaryCTA, tripsSaveActionSheet.secondaryCTA) && Intrinsics.m123810e(this.toolbar, tripsSaveActionSheet.toolbar);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final SecondaryCTA getSecondaryCTA() {
        return this.secondaryCTA;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final Toolbar getToolbar() {
        return this.toolbar;
    }

    public int hashCode() {
        List<String> list = this.description;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.heading;
        return ((((((((((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.impressionTracking.hashCode()) * 31) + this.primaryCTA.hashCode()) * 31) + this.savedTripSummarySection.hashCode()) * 31) + this.secondaryCTA.hashCode()) * 31) + this.toolbar.hashCode();
    }

    @NotNull
    public String toString() {
        return "TripsSaveActionSheet(description=" + this.description + ", heading=" + this.heading + ", impressionTracking=" + this.impressionTracking + ", primaryCTA=" + this.primaryCTA + ", savedTripSummarySection=" + this.savedTripSummarySection + ", secondaryCTA=" + this.secondaryCTA + ", toolbar=" + this.toolbar + ")";
    }
}
