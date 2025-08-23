package r70;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import k50.TripsUIClickstreamAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripCancellationPolicySuccessResponse.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0087\b\u0018\u00002\u00020\u0001:\u0005\u001b\u001f#\u0019\u001dB3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b\u0019\u0010'R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b\u001d\u0010*¨\u0006+"}, m122960d2 = {"Lr70/e;", "Lma/m0;", "Lr70/e$a;", "content", "Lr70/e$b;", "impressionAnalytics", "Lr70/e$c;", "manageBookingButton", "Lr70/e$d;", "trackRefundButton", "Lr70/e$e;", "viewPolicyDetailsButton", "<init>", "(Lr70/e$a;Lr70/e$b;Lr70/e$c;Lr70/e$d;Lr70/e$e;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lr70/e$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lr70/e$a;", "e", "Lr70/e$b;", "b", "()Lr70/e$b;", PhoneLaunchActivity.TAG, "Lr70/e$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lr70/e$c;", "g", "Lr70/e$d;", "()Lr70/e$d;", "h", "Lr70/e$e;", "()Lr70/e$e;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: r70.e, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class TripCancellationPolicySuccessResponse implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final Content content;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final ImpressionAnalytics impressionAnalytics;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final ManageBookingButton manageBookingButton;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final TrackRefundButton trackRefundButton;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final ViewPolicyDetailsButton viewPolicyDetailsButton;

    /* compiled from: TripCancellationPolicySuccessResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lr70/e$a;", "", "", "__typename", "Lr70/l;", "tripsUICancellationPolicyContent", "<init>", "(Ljava/lang/String;Lr70/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lr70/l;", "()Lr70/l;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: r70.e$a, reason: from toString */
    public static final /* data */ class Content {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsUICancellationPolicyContent tripsUICancellationPolicyContent;

        public Content(@NotNull String __typename, @NotNull TripsUICancellationPolicyContent tripsUICancellationPolicyContent) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsUICancellationPolicyContent, "tripsUICancellationPolicyContent");
            this.__typename = __typename;
            this.tripsUICancellationPolicyContent = tripsUICancellationPolicyContent;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsUICancellationPolicyContent getTripsUICancellationPolicyContent() {
            return this.tripsUICancellationPolicyContent;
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
            if (!(other instanceof Content)) {
                return false;
            }
            Content content = (Content) other;
            return Intrinsics.m123810e(this.__typename, content.__typename) && Intrinsics.m123810e(this.tripsUICancellationPolicyContent, content.tripsUICancellationPolicyContent);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsUICancellationPolicyContent.hashCode();
        }

        @NotNull
        public String toString() {
            return "Content(__typename=" + this.__typename + ", tripsUICancellationPolicyContent=" + this.tripsUICancellationPolicyContent + ")";
        }
    }

    /* compiled from: TripCancellationPolicySuccessResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lr70/e$b;", "", "", "__typename", "Lk50/c;", "tripsUIClickstreamAnalytics", "<init>", "(Ljava/lang/String;Lk50/c;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lk50/c;", "()Lk50/c;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: r70.e$b, reason: from toString */
    public static final /* data */ class ImpressionAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics;

        public ImpressionAnalytics(@NotNull String __typename, @NotNull TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsUIClickstreamAnalytics, "tripsUIClickstreamAnalytics");
            this.__typename = __typename;
            this.tripsUIClickstreamAnalytics = tripsUIClickstreamAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsUIClickstreamAnalytics getTripsUIClickstreamAnalytics() {
            return this.tripsUIClickstreamAnalytics;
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
            return Intrinsics.m123810e(this.__typename, impressionAnalytics.__typename) && Intrinsics.m123810e(this.tripsUIClickstreamAnalytics, impressionAnalytics.tripsUIClickstreamAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsUIClickstreamAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "ImpressionAnalytics(__typename=" + this.__typename + ", tripsUIClickstreamAnalytics=" + this.tripsUIClickstreamAnalytics + ")";
        }
    }

    /* compiled from: TripCancellationPolicySuccessResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lr70/e$c;", "", "", "__typename", "Lr70/z;", "tripsUIManageBookingButton", "<init>", "(Ljava/lang/String;Lr70/z;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lr70/z;", "()Lr70/z;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: r70.e$c, reason: from toString */
    public static final /* data */ class ManageBookingButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsUIManageBookingButton tripsUIManageBookingButton;

        public ManageBookingButton(@NotNull String __typename, @NotNull TripsUIManageBookingButton tripsUIManageBookingButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsUIManageBookingButton, "tripsUIManageBookingButton");
            this.__typename = __typename;
            this.tripsUIManageBookingButton = tripsUIManageBookingButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsUIManageBookingButton getTripsUIManageBookingButton() {
            return this.tripsUIManageBookingButton;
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
            if (!(other instanceof ManageBookingButton)) {
                return false;
            }
            ManageBookingButton manageBookingButton = (ManageBookingButton) other;
            return Intrinsics.m123810e(this.__typename, manageBookingButton.__typename) && Intrinsics.m123810e(this.tripsUIManageBookingButton, manageBookingButton.tripsUIManageBookingButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsUIManageBookingButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "ManageBookingButton(__typename=" + this.__typename + ", tripsUIManageBookingButton=" + this.tripsUIManageBookingButton + ")";
        }
    }

    /* compiled from: TripCancellationPolicySuccessResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lr70/e$d;", "", "", "__typename", "Lr70/u0;", "tripsUITrackRefundButton", "<init>", "(Ljava/lang/String;Lr70/u0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lr70/u0;", "()Lr70/u0;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: r70.e$d, reason: from toString */
    public static final /* data */ class TrackRefundButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsUITrackRefundButton tripsUITrackRefundButton;

        public TrackRefundButton(@NotNull String __typename, @NotNull TripsUITrackRefundButton tripsUITrackRefundButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsUITrackRefundButton, "tripsUITrackRefundButton");
            this.__typename = __typename;
            this.tripsUITrackRefundButton = tripsUITrackRefundButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsUITrackRefundButton getTripsUITrackRefundButton() {
            return this.tripsUITrackRefundButton;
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
            if (!(other instanceof TrackRefundButton)) {
                return false;
            }
            TrackRefundButton trackRefundButton = (TrackRefundButton) other;
            return Intrinsics.m123810e(this.__typename, trackRefundButton.__typename) && Intrinsics.m123810e(this.tripsUITrackRefundButton, trackRefundButton.tripsUITrackRefundButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsUITrackRefundButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "TrackRefundButton(__typename=" + this.__typename + ", tripsUITrackRefundButton=" + this.tripsUITrackRefundButton + ")";
        }
    }

    /* compiled from: TripCancellationPolicySuccessResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lr70/e$e;", "", "", "__typename", "Lr70/q;", "tripsUICancellationPolicyDetailsButton", "<init>", "(Ljava/lang/String;Lr70/q;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lr70/q;", "()Lr70/q;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: r70.e$e, reason: from toString */
    public static final /* data */ class ViewPolicyDetailsButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsUICancellationPolicyDetailsButton tripsUICancellationPolicyDetailsButton;

        public ViewPolicyDetailsButton(@NotNull String __typename, @NotNull TripsUICancellationPolicyDetailsButton tripsUICancellationPolicyDetailsButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsUICancellationPolicyDetailsButton, "tripsUICancellationPolicyDetailsButton");
            this.__typename = __typename;
            this.tripsUICancellationPolicyDetailsButton = tripsUICancellationPolicyDetailsButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsUICancellationPolicyDetailsButton getTripsUICancellationPolicyDetailsButton() {
            return this.tripsUICancellationPolicyDetailsButton;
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
            if (!(other instanceof ViewPolicyDetailsButton)) {
                return false;
            }
            ViewPolicyDetailsButton viewPolicyDetailsButton = (ViewPolicyDetailsButton) other;
            return Intrinsics.m123810e(this.__typename, viewPolicyDetailsButton.__typename) && Intrinsics.m123810e(this.tripsUICancellationPolicyDetailsButton, viewPolicyDetailsButton.tripsUICancellationPolicyDetailsButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsUICancellationPolicyDetailsButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "ViewPolicyDetailsButton(__typename=" + this.__typename + ", tripsUICancellationPolicyDetailsButton=" + this.tripsUICancellationPolicyDetailsButton + ")";
        }
    }

    public TripCancellationPolicySuccessResponse(@NotNull Content content, @NotNull ImpressionAnalytics impressionAnalytics, ManageBookingButton manageBookingButton, TrackRefundButton trackRefundButton, @NotNull ViewPolicyDetailsButton viewPolicyDetailsButton) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(impressionAnalytics, "impressionAnalytics");
        Intrinsics.checkNotNullParameter(viewPolicyDetailsButton, "viewPolicyDetailsButton");
        this.content = content;
        this.impressionAnalytics = impressionAnalytics;
        this.manageBookingButton = manageBookingButton;
        this.trackRefundButton = trackRefundButton;
        this.viewPolicyDetailsButton = viewPolicyDetailsButton;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final Content getContent() {
        return this.content;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final ImpressionAnalytics getImpressionAnalytics() {
        return this.impressionAnalytics;
    }

    /* renamed from: c, reason: from getter */
    public final ManageBookingButton getManageBookingButton() {
        return this.manageBookingButton;
    }

    /* renamed from: d, reason: from getter */
    public final TrackRefundButton getTrackRefundButton() {
        return this.trackRefundButton;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final ViewPolicyDetailsButton getViewPolicyDetailsButton() {
        return this.viewPolicyDetailsButton;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripCancellationPolicySuccessResponse)) {
            return false;
        }
        TripCancellationPolicySuccessResponse tripCancellationPolicySuccessResponse = (TripCancellationPolicySuccessResponse) other;
        return Intrinsics.m123810e(this.content, tripCancellationPolicySuccessResponse.content) && Intrinsics.m123810e(this.impressionAnalytics, tripCancellationPolicySuccessResponse.impressionAnalytics) && Intrinsics.m123810e(this.manageBookingButton, tripCancellationPolicySuccessResponse.manageBookingButton) && Intrinsics.m123810e(this.trackRefundButton, tripCancellationPolicySuccessResponse.trackRefundButton) && Intrinsics.m123810e(this.viewPolicyDetailsButton, tripCancellationPolicySuccessResponse.viewPolicyDetailsButton);
    }

    public int hashCode() {
        int iHashCode = ((this.content.hashCode() * 31) + this.impressionAnalytics.hashCode()) * 31;
        ManageBookingButton manageBookingButton = this.manageBookingButton;
        int iHashCode2 = (iHashCode + (manageBookingButton == null ? 0 : manageBookingButton.hashCode())) * 31;
        TrackRefundButton trackRefundButton = this.trackRefundButton;
        return ((iHashCode2 + (trackRefundButton != null ? trackRefundButton.hashCode() : 0)) * 31) + this.viewPolicyDetailsButton.hashCode();
    }

    @NotNull
    public String toString() {
        return "TripCancellationPolicySuccessResponse(content=" + this.content + ", impressionAnalytics=" + this.impressionAnalytics + ", manageBookingButton=" + this.manageBookingButton + ", trackRefundButton=" + this.trackRefundButton + ", viewPolicyDetailsButton=" + this.viewPolicyDetailsButton + ")";
    }
}
