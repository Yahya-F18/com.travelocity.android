package u90;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import ke.ClientSideImpressionEventAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import p415lq.UIGraphicFragment;
import re.EgdsBasicPillFragment;

/* compiled from: TripsUIItineraryBuilderPreferencesSheet.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001b\b\u0087\b\u0018\u00002\u00020\u0001:\u0006 $(\u001e\"&BW\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\u0006\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b\u001e\u0010\u0015R\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\u00068\u0006¢\u0006\f\n\u0004\b,\u0010'\u001a\u0004\b\"\u0010)R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b&\u0010/R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b*\u00102R\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b,\u00105¨\u00066"}, m122960d2 = {"Lu90/d2;", "Lma/m0;", "Lu90/d2$a;", "graphic", "Lu90/d2$b;", "impressionAnalytics", "", "Lu90/d2$c;", "preferences", "", "primary", "secondaries", "Lu90/d2$d;", "submitButton", "Lu90/d2$e;", "textArea", "Lu90/d2$f;", "toolbar", "<init>", "(Lu90/d2$a;Lu90/d2$b;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Lu90/d2$d;Lu90/d2$e;Lu90/d2$f;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lu90/d2$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lu90/d2$a;", "e", "Lu90/d2$b;", "b", "()Lu90/d2$b;", PhoneLaunchActivity.TAG, "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/util/List;", "g", "Ljava/lang/String;", "h", "i", "Lu90/d2$d;", "()Lu90/d2$d;", "j", "Lu90/d2$e;", "()Lu90/d2$e;", "k", "Lu90/d2$f;", "()Lu90/d2$f;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: u90.d2, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class TripsUIItineraryBuilderPreferencesSheet implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final Graphic graphic;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final ImpressionAnalytics impressionAnalytics;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Preference> preferences;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final String primary;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<String> secondaries;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final SubmitButton submitButton;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final TextArea textArea;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    @NotNull
    public final Toolbar toolbar;

    /* compiled from: TripsUIItineraryBuilderPreferencesSheet.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lu90/d2$a;", "", "", "__typename", "Llq/fi;", "uIGraphicFragment", "<init>", "(Ljava/lang/String;Llq/fi;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llq/fi;", "()Llq/fi;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: u90.d2$a, reason: from toString */
    public static final /* data */ class Graphic {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final UIGraphicFragment uIGraphicFragment;

        public Graphic(@NotNull String __typename, @NotNull UIGraphicFragment uIGraphicFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(uIGraphicFragment, "uIGraphicFragment");
            this.__typename = __typename;
            this.uIGraphicFragment = uIGraphicFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final UIGraphicFragment getUIGraphicFragment() {
            return this.uIGraphicFragment;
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
            if (!(other instanceof Graphic)) {
                return false;
            }
            Graphic graphic = (Graphic) other;
            return Intrinsics.m123810e(this.__typename, graphic.__typename) && Intrinsics.m123810e(this.uIGraphicFragment, graphic.uIGraphicFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.uIGraphicFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Graphic(__typename=" + this.__typename + ", uIGraphicFragment=" + this.uIGraphicFragment + ")";
        }
    }

    /* compiled from: TripsUIItineraryBuilderPreferencesSheet.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lu90/d2$b;", "", "", "__typename", "Lke/n;", "clientSideImpressionEventAnalytics", "<init>", "(Ljava/lang/String;Lke/n;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/n;", "()Lke/n;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: u90.d2$b, reason: from toString */
    public static final /* data */ class ImpressionAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideImpressionEventAnalytics clientSideImpressionEventAnalytics;

        public ImpressionAnalytics(@NotNull String __typename, @NotNull ClientSideImpressionEventAnalytics clientSideImpressionEventAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(clientSideImpressionEventAnalytics, "clientSideImpressionEventAnalytics");
            this.__typename = __typename;
            this.clientSideImpressionEventAnalytics = clientSideImpressionEventAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ClientSideImpressionEventAnalytics getClientSideImpressionEventAnalytics() {
            return this.clientSideImpressionEventAnalytics;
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
            if (!(other instanceof ImpressionAnalytics)) {
                return false;
            }
            ImpressionAnalytics impressionAnalytics = (ImpressionAnalytics) other;
            return Intrinsics.m123810e(this.__typename, impressionAnalytics.__typename) && Intrinsics.m123810e(this.clientSideImpressionEventAnalytics, impressionAnalytics.clientSideImpressionEventAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clientSideImpressionEventAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "ImpressionAnalytics(__typename=" + this.__typename + ", clientSideImpressionEventAnalytics=" + this.clientSideImpressionEventAnalytics + ")";
        }
    }

    /* compiled from: TripsUIItineraryBuilderPreferencesSheet.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lu90/d2$c;", "", "", "__typename", "Lre/hs;", "egdsBasicPillFragment", "<init>", "(Ljava/lang/String;Lre/hs;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/hs;", "()Lre/hs;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: u90.d2$c, reason: from toString */
    public static final /* data */ class Preference {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsBasicPillFragment egdsBasicPillFragment;

        public Preference(@NotNull String __typename, @NotNull EgdsBasicPillFragment egdsBasicPillFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsBasicPillFragment, "egdsBasicPillFragment");
            this.__typename = __typename;
            this.egdsBasicPillFragment = egdsBasicPillFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsBasicPillFragment getEgdsBasicPillFragment() {
            return this.egdsBasicPillFragment;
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
            if (!(other instanceof Preference)) {
                return false;
            }
            Preference preference = (Preference) other;
            return Intrinsics.m123810e(this.__typename, preference.__typename) && Intrinsics.m123810e(this.egdsBasicPillFragment, preference.egdsBasicPillFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsBasicPillFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Preference(__typename=" + this.__typename + ", egdsBasicPillFragment=" + this.egdsBasicPillFragment + ")";
        }
    }

    /* compiled from: TripsUIItineraryBuilderPreferencesSheet.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lu90/d2$d;", "", "", "__typename", "Lu90/p2;", "tripsUIItineraryBuilderPreferencesSubmitButton", "<init>", "(Ljava/lang/String;Lu90/p2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lu90/p2;", "()Lu90/p2;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: u90.d2$d, reason: from toString */
    public static final /* data */ class SubmitButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsUIItineraryBuilderPreferencesSubmitButton tripsUIItineraryBuilderPreferencesSubmitButton;

        public SubmitButton(@NotNull String __typename, @NotNull TripsUIItineraryBuilderPreferencesSubmitButton tripsUIItineraryBuilderPreferencesSubmitButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsUIItineraryBuilderPreferencesSubmitButton, "tripsUIItineraryBuilderPreferencesSubmitButton");
            this.__typename = __typename;
            this.tripsUIItineraryBuilderPreferencesSubmitButton = tripsUIItineraryBuilderPreferencesSubmitButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsUIItineraryBuilderPreferencesSubmitButton getTripsUIItineraryBuilderPreferencesSubmitButton() {
            return this.tripsUIItineraryBuilderPreferencesSubmitButton;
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
            if (!(other instanceof SubmitButton)) {
                return false;
            }
            SubmitButton submitButton = (SubmitButton) other;
            return Intrinsics.m123810e(this.__typename, submitButton.__typename) && Intrinsics.m123810e(this.tripsUIItineraryBuilderPreferencesSubmitButton, submitButton.tripsUIItineraryBuilderPreferencesSubmitButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsUIItineraryBuilderPreferencesSubmitButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "SubmitButton(__typename=" + this.__typename + ", tripsUIItineraryBuilderPreferencesSubmitButton=" + this.tripsUIItineraryBuilderPreferencesSubmitButton + ")";
        }
    }

    /* compiled from: TripsUIItineraryBuilderPreferencesSheet.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lu90/d2$e;", "", "", "__typename", "Lu90/u2;", "tripsUIItineraryBuilderPreferencesTextArea", "<init>", "(Ljava/lang/String;Lu90/u2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lu90/u2;", "()Lu90/u2;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: u90.d2$e, reason: from toString */
    public static final /* data */ class TextArea {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsUIItineraryBuilderPreferencesTextArea tripsUIItineraryBuilderPreferencesTextArea;

        public TextArea(@NotNull String __typename, @NotNull TripsUIItineraryBuilderPreferencesTextArea tripsUIItineraryBuilderPreferencesTextArea) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsUIItineraryBuilderPreferencesTextArea, "tripsUIItineraryBuilderPreferencesTextArea");
            this.__typename = __typename;
            this.tripsUIItineraryBuilderPreferencesTextArea = tripsUIItineraryBuilderPreferencesTextArea;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsUIItineraryBuilderPreferencesTextArea getTripsUIItineraryBuilderPreferencesTextArea() {
            return this.tripsUIItineraryBuilderPreferencesTextArea;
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
            if (!(other instanceof TextArea)) {
                return false;
            }
            TextArea textArea = (TextArea) other;
            return Intrinsics.m123810e(this.__typename, textArea.__typename) && Intrinsics.m123810e(this.tripsUIItineraryBuilderPreferencesTextArea, textArea.tripsUIItineraryBuilderPreferencesTextArea);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsUIItineraryBuilderPreferencesTextArea.hashCode();
        }

        @NotNull
        public String toString() {
            return "TextArea(__typename=" + this.__typename + ", tripsUIItineraryBuilderPreferencesTextArea=" + this.tripsUIItineraryBuilderPreferencesTextArea + ")";
        }
    }

    /* compiled from: TripsUIItineraryBuilderPreferencesSheet.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lu90/d2$f;", "", "", "__typename", "Lu90/l2;", "tripsUIItineraryBuilderPreferencesSheetToolbar", "<init>", "(Ljava/lang/String;Lu90/l2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lu90/l2;", "()Lu90/l2;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: u90.d2$f, reason: from toString */
    public static final /* data */ class Toolbar {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsUIItineraryBuilderPreferencesSheetToolbar tripsUIItineraryBuilderPreferencesSheetToolbar;

        public Toolbar(@NotNull String __typename, @NotNull TripsUIItineraryBuilderPreferencesSheetToolbar tripsUIItineraryBuilderPreferencesSheetToolbar) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsUIItineraryBuilderPreferencesSheetToolbar, "tripsUIItineraryBuilderPreferencesSheetToolbar");
            this.__typename = __typename;
            this.tripsUIItineraryBuilderPreferencesSheetToolbar = tripsUIItineraryBuilderPreferencesSheetToolbar;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsUIItineraryBuilderPreferencesSheetToolbar getTripsUIItineraryBuilderPreferencesSheetToolbar() {
            return this.tripsUIItineraryBuilderPreferencesSheetToolbar;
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
            return Intrinsics.m123810e(this.__typename, toolbar.__typename) && Intrinsics.m123810e(this.tripsUIItineraryBuilderPreferencesSheetToolbar, toolbar.tripsUIItineraryBuilderPreferencesSheetToolbar);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsUIItineraryBuilderPreferencesSheetToolbar.hashCode();
        }

        @NotNull
        public String toString() {
            return "Toolbar(__typename=" + this.__typename + ", tripsUIItineraryBuilderPreferencesSheetToolbar=" + this.tripsUIItineraryBuilderPreferencesSheetToolbar + ")";
        }
    }

    public TripsUIItineraryBuilderPreferencesSheet(Graphic graphic, @NotNull ImpressionAnalytics impressionAnalytics, @NotNull List<Preference> preferences, @NotNull String primary, @NotNull List<String> secondaries, SubmitButton submitButton, @NotNull TextArea textArea, @NotNull Toolbar toolbar) {
        Intrinsics.checkNotNullParameter(impressionAnalytics, "impressionAnalytics");
        Intrinsics.checkNotNullParameter(preferences, "preferences");
        Intrinsics.checkNotNullParameter(primary, "primary");
        Intrinsics.checkNotNullParameter(secondaries, "secondaries");
        Intrinsics.checkNotNullParameter(textArea, "textArea");
        Intrinsics.checkNotNullParameter(toolbar, "toolbar");
        this.graphic = graphic;
        this.impressionAnalytics = impressionAnalytics;
        this.preferences = preferences;
        this.primary = primary;
        this.secondaries = secondaries;
        this.submitButton = submitButton;
        this.textArea = textArea;
        this.toolbar = toolbar;
    }

    /* renamed from: a, reason: from getter */
    public final Graphic getGraphic() {
        return this.graphic;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final ImpressionAnalytics getImpressionAnalytics() {
        return this.impressionAnalytics;
    }

    @NotNull
    /* renamed from: c */
    public final List<Preference> m235469c() {
        return this.preferences;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getPrimary() {
        return this.primary;
    }

    @NotNull
    /* renamed from: e */
    public final List<String> m235471e() {
        return this.secondaries;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsUIItineraryBuilderPreferencesSheet)) {
            return false;
        }
        TripsUIItineraryBuilderPreferencesSheet tripsUIItineraryBuilderPreferencesSheet = (TripsUIItineraryBuilderPreferencesSheet) other;
        return Intrinsics.m123810e(this.graphic, tripsUIItineraryBuilderPreferencesSheet.graphic) && Intrinsics.m123810e(this.impressionAnalytics, tripsUIItineraryBuilderPreferencesSheet.impressionAnalytics) && Intrinsics.m123810e(this.preferences, tripsUIItineraryBuilderPreferencesSheet.preferences) && Intrinsics.m123810e(this.primary, tripsUIItineraryBuilderPreferencesSheet.primary) && Intrinsics.m123810e(this.secondaries, tripsUIItineraryBuilderPreferencesSheet.secondaries) && Intrinsics.m123810e(this.submitButton, tripsUIItineraryBuilderPreferencesSheet.submitButton) && Intrinsics.m123810e(this.textArea, tripsUIItineraryBuilderPreferencesSheet.textArea) && Intrinsics.m123810e(this.toolbar, tripsUIItineraryBuilderPreferencesSheet.toolbar);
    }

    /* renamed from: f, reason: from getter */
    public final SubmitButton getSubmitButton() {
        return this.submitButton;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final TextArea getTextArea() {
        return this.textArea;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final Toolbar getToolbar() {
        return this.toolbar;
    }

    public int hashCode() {
        Graphic graphic = this.graphic;
        int iHashCode = (((((((((graphic == null ? 0 : graphic.hashCode()) * 31) + this.impressionAnalytics.hashCode()) * 31) + this.preferences.hashCode()) * 31) + this.primary.hashCode()) * 31) + this.secondaries.hashCode()) * 31;
        SubmitButton submitButton = this.submitButton;
        return ((((iHashCode + (submitButton != null ? submitButton.hashCode() : 0)) * 31) + this.textArea.hashCode()) * 31) + this.toolbar.hashCode();
    }

    @NotNull
    public String toString() {
        return "TripsUIItineraryBuilderPreferencesSheet(graphic=" + this.graphic + ", impressionAnalytics=" + this.impressionAnalytics + ", preferences=" + this.preferences + ", primary=" + this.primary + ", secondaries=" + this.secondaries + ", submitButton=" + this.submitButton + ", textArea=" + this.textArea + ", toolbar=" + this.toolbar + ")";
    }
}
