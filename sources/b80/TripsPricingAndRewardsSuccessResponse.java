package b80;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TabsElement;
import java.util.List;
import k50.TripsUIClickstreamAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import re.EgdsHeadingFragment;
import re.EgdsStylizedTextFragment;
import t50.TripsUIDivider;

/* compiled from: TripsPricingAndRewardsSuccessResponse.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0087\b\u0018\u00002\u00020\u0001:\u0007 $\u001e\"&)0BY\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\b\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\b\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b\u001e\u0010(R\u001f\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b\"\u0010+R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\b8\u0006¢\u0006\f\n\u0004\b,\u0010*\u001a\u0004\b&\u0010+R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\b8\u0006¢\u0006\f\n\u0004\b-\u0010*\u001a\u0004\b)\u0010+R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101¨\u00062"}, m122960d2 = {"Lb80/e;", "Lma/m0;", "Lb80/e$a;", TabsElement.JSON_PROPERTY_DIVIDER, "Lb80/e$b;", "heading", "Lb80/e$d;", "oneKeyMessageContent", "", "Lb80/e$e;", "paymentDetailMessages", "Lb80/e$f;", "pricingSummaries", "Lb80/e$g;", "pricingSummaryButtons", "Lb80/e$c;", "impressionAnalytics", "<init>", "(Lb80/e$a;Lb80/e$b;Lb80/e$d;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lb80/e$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lb80/e$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lb80/e$a;", "e", "Lb80/e$b;", "b", "()Lb80/e$b;", PhoneLaunchActivity.TAG, "Lb80/e$d;", "()Lb80/e$d;", "g", "Ljava/util/List;", "()Ljava/util/List;", "h", "i", "j", "Lb80/e$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lb80/e$c;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: b80.e, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class TripsPricingAndRewardsSuccessResponse implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final Divider divider;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final Heading heading;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final OneKeyMessageContent oneKeyMessageContent;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final List<PaymentDetailMessage> paymentDetailMessages;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<PricingSummary> pricingSummaries;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<PricingSummaryButton> pricingSummaryButtons;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final ImpressionAnalytics impressionAnalytics;

    /* compiled from: TripsPricingAndRewardsSuccessResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lb80/e$a;", "", "", "__typename", "Lt50/p2;", "tripsUIDivider", "<init>", "(Ljava/lang/String;Lt50/p2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lt50/p2;", "()Lt50/p2;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: b80.e$a, reason: from toString */
    public static final /* data */ class Divider {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsUIDivider tripsUIDivider;

        public Divider(@NotNull String __typename, @NotNull TripsUIDivider tripsUIDivider) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsUIDivider, "tripsUIDivider");
            this.__typename = __typename;
            this.tripsUIDivider = tripsUIDivider;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsUIDivider getTripsUIDivider() {
            return this.tripsUIDivider;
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
            if (!(other instanceof Divider)) {
                return false;
            }
            Divider divider = (Divider) other;
            return Intrinsics.m123810e(this.__typename, divider.__typename) && Intrinsics.m123810e(this.tripsUIDivider, divider.tripsUIDivider);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsUIDivider.hashCode();
        }

        @NotNull
        public String toString() {
            return "Divider(__typename=" + this.__typename + ", tripsUIDivider=" + this.tripsUIDivider + ")";
        }
    }

    /* compiled from: TripsPricingAndRewardsSuccessResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lb80/e$b;", "", "", "__typename", "Lre/nt;", "egdsHeadingFragment", "<init>", "(Ljava/lang/String;Lre/nt;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/nt;", "()Lre/nt;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: b80.e$b, reason: from toString */
    public static final /* data */ class Heading {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsHeadingFragment egdsHeadingFragment;

        public Heading(@NotNull String __typename, @NotNull EgdsHeadingFragment egdsHeadingFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsHeadingFragment, "egdsHeadingFragment");
            this.__typename = __typename;
            this.egdsHeadingFragment = egdsHeadingFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsHeadingFragment getEgdsHeadingFragment() {
            return this.egdsHeadingFragment;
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
            return Intrinsics.m123810e(this.__typename, heading.__typename) && Intrinsics.m123810e(this.egdsHeadingFragment, heading.egdsHeadingFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsHeadingFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Heading(__typename=" + this.__typename + ", egdsHeadingFragment=" + this.egdsHeadingFragment + ")";
        }
    }

    /* compiled from: TripsPricingAndRewardsSuccessResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lb80/e$c;", "", "", "__typename", "Lk50/c;", "tripsUIClickstreamAnalytics", "<init>", "(Ljava/lang/String;Lk50/c;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lk50/c;", "()Lk50/c;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: b80.e$c, reason: from toString */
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

    /* compiled from: TripsPricingAndRewardsSuccessResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lb80/e$d;", "", "", "__typename", "Lb80/n;", "tripsUIOneKeyMessage", "<init>", "(Ljava/lang/String;Lb80/n;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lb80/n;", "()Lb80/n;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: b80.e$d, reason: from toString */
    public static final /* data */ class OneKeyMessageContent {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsUIOneKeyMessage tripsUIOneKeyMessage;

        public OneKeyMessageContent(@NotNull String __typename, @NotNull TripsUIOneKeyMessage tripsUIOneKeyMessage) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsUIOneKeyMessage, "tripsUIOneKeyMessage");
            this.__typename = __typename;
            this.tripsUIOneKeyMessage = tripsUIOneKeyMessage;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsUIOneKeyMessage getTripsUIOneKeyMessage() {
            return this.tripsUIOneKeyMessage;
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
            if (!(other instanceof OneKeyMessageContent)) {
                return false;
            }
            OneKeyMessageContent oneKeyMessageContent = (OneKeyMessageContent) other;
            return Intrinsics.m123810e(this.__typename, oneKeyMessageContent.__typename) && Intrinsics.m123810e(this.tripsUIOneKeyMessage, oneKeyMessageContent.tripsUIOneKeyMessage);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsUIOneKeyMessage.hashCode();
        }

        @NotNull
        public String toString() {
            return "OneKeyMessageContent(__typename=" + this.__typename + ", tripsUIOneKeyMessage=" + this.tripsUIOneKeyMessage + ")";
        }
    }

    /* compiled from: TripsPricingAndRewardsSuccessResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lb80/e$e;", "", "", "__typename", "Lre/fu;", "egdsStylizedTextFragment", "<init>", "(Ljava/lang/String;Lre/fu;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/fu;", "()Lre/fu;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: b80.e$e, reason: from toString */
    public static final /* data */ class PaymentDetailMessage {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsStylizedTextFragment egdsStylizedTextFragment;

        public PaymentDetailMessage(@NotNull String __typename, @NotNull EgdsStylizedTextFragment egdsStylizedTextFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsStylizedTextFragment, "egdsStylizedTextFragment");
            this.__typename = __typename;
            this.egdsStylizedTextFragment = egdsStylizedTextFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsStylizedTextFragment getEgdsStylizedTextFragment() {
            return this.egdsStylizedTextFragment;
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
            if (!(other instanceof PaymentDetailMessage)) {
                return false;
            }
            PaymentDetailMessage paymentDetailMessage = (PaymentDetailMessage) other;
            return Intrinsics.m123810e(this.__typename, paymentDetailMessage.__typename) && Intrinsics.m123810e(this.egdsStylizedTextFragment, paymentDetailMessage.egdsStylizedTextFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsStylizedTextFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "PaymentDetailMessage(__typename=" + this.__typename + ", egdsStylizedTextFragment=" + this.egdsStylizedTextFragment + ")";
        }
    }

    /* compiled from: TripsPricingAndRewardsSuccessResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lb80/e$f;", "", "", "__typename", "Lb80/a;", "pricingSummariesFragment", "<init>", "(Ljava/lang/String;Lb80/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lb80/a;", "()Lb80/a;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: b80.e$f, reason: from toString */
    public static final /* data */ class PricingSummary {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final PricingSummariesFragment pricingSummariesFragment;

        public PricingSummary(@NotNull String __typename, @NotNull PricingSummariesFragment pricingSummariesFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(pricingSummariesFragment, "pricingSummariesFragment");
            this.__typename = __typename;
            this.pricingSummariesFragment = pricingSummariesFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final PricingSummariesFragment getPricingSummariesFragment() {
            return this.pricingSummariesFragment;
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
            if (!(other instanceof PricingSummary)) {
                return false;
            }
            PricingSummary pricingSummary = (PricingSummary) other;
            return Intrinsics.m123810e(this.__typename, pricingSummary.__typename) && Intrinsics.m123810e(this.pricingSummariesFragment, pricingSummary.pricingSummariesFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.pricingSummariesFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "PricingSummary(__typename=" + this.__typename + ", pricingSummariesFragment=" + this.pricingSummariesFragment + ")";
        }
    }

    /* compiled from: TripsPricingAndRewardsSuccessResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lb80/e$g;", "", "", "__typename", "Lb80/y;", "tripsUIPricingSummaryButton", "<init>", "(Ljava/lang/String;Lb80/y;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lb80/y;", "()Lb80/y;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: b80.e$g, reason: from toString */
    public static final /* data */ class PricingSummaryButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsUIPricingSummaryButton tripsUIPricingSummaryButton;

        public PricingSummaryButton(@NotNull String __typename, @NotNull TripsUIPricingSummaryButton tripsUIPricingSummaryButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsUIPricingSummaryButton, "tripsUIPricingSummaryButton");
            this.__typename = __typename;
            this.tripsUIPricingSummaryButton = tripsUIPricingSummaryButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsUIPricingSummaryButton getTripsUIPricingSummaryButton() {
            return this.tripsUIPricingSummaryButton;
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
            if (!(other instanceof PricingSummaryButton)) {
                return false;
            }
            PricingSummaryButton pricingSummaryButton = (PricingSummaryButton) other;
            return Intrinsics.m123810e(this.__typename, pricingSummaryButton.__typename) && Intrinsics.m123810e(this.tripsUIPricingSummaryButton, pricingSummaryButton.tripsUIPricingSummaryButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsUIPricingSummaryButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "PricingSummaryButton(__typename=" + this.__typename + ", tripsUIPricingSummaryButton=" + this.tripsUIPricingSummaryButton + ")";
        }
    }

    public TripsPricingAndRewardsSuccessResponse(Divider divider, @NotNull Heading heading, OneKeyMessageContent oneKeyMessageContent, List<PaymentDetailMessage> list, @NotNull List<PricingSummary> pricingSummaries, @NotNull List<PricingSummaryButton> pricingSummaryButtons, ImpressionAnalytics impressionAnalytics) {
        Intrinsics.checkNotNullParameter(heading, "heading");
        Intrinsics.checkNotNullParameter(pricingSummaries, "pricingSummaries");
        Intrinsics.checkNotNullParameter(pricingSummaryButtons, "pricingSummaryButtons");
        this.divider = divider;
        this.heading = heading;
        this.oneKeyMessageContent = oneKeyMessageContent;
        this.paymentDetailMessages = list;
        this.pricingSummaries = pricingSummaries;
        this.pricingSummaryButtons = pricingSummaryButtons;
        this.impressionAnalytics = impressionAnalytics;
    }

    /* renamed from: a, reason: from getter */
    public final Divider getDivider() {
        return this.divider;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final Heading getHeading() {
        return this.heading;
    }

    /* renamed from: c, reason: from getter */
    public final ImpressionAnalytics getImpressionAnalytics() {
        return this.impressionAnalytics;
    }

    /* renamed from: d, reason: from getter */
    public final OneKeyMessageContent getOneKeyMessageContent() {
        return this.oneKeyMessageContent;
    }

    /* renamed from: e */
    public final List<PaymentDetailMessage> m27255e() {
        return this.paymentDetailMessages;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsPricingAndRewardsSuccessResponse)) {
            return false;
        }
        TripsPricingAndRewardsSuccessResponse tripsPricingAndRewardsSuccessResponse = (TripsPricingAndRewardsSuccessResponse) other;
        return Intrinsics.m123810e(this.divider, tripsPricingAndRewardsSuccessResponse.divider) && Intrinsics.m123810e(this.heading, tripsPricingAndRewardsSuccessResponse.heading) && Intrinsics.m123810e(this.oneKeyMessageContent, tripsPricingAndRewardsSuccessResponse.oneKeyMessageContent) && Intrinsics.m123810e(this.paymentDetailMessages, tripsPricingAndRewardsSuccessResponse.paymentDetailMessages) && Intrinsics.m123810e(this.pricingSummaries, tripsPricingAndRewardsSuccessResponse.pricingSummaries) && Intrinsics.m123810e(this.pricingSummaryButtons, tripsPricingAndRewardsSuccessResponse.pricingSummaryButtons) && Intrinsics.m123810e(this.impressionAnalytics, tripsPricingAndRewardsSuccessResponse.impressionAnalytics);
    }

    @NotNull
    /* renamed from: f */
    public final List<PricingSummary> m27256f() {
        return this.pricingSummaries;
    }

    @NotNull
    /* renamed from: g */
    public final List<PricingSummaryButton> m27257g() {
        return this.pricingSummaryButtons;
    }

    public int hashCode() {
        Divider divider = this.divider;
        int iHashCode = (((divider == null ? 0 : divider.hashCode()) * 31) + this.heading.hashCode()) * 31;
        OneKeyMessageContent oneKeyMessageContent = this.oneKeyMessageContent;
        int iHashCode2 = (iHashCode + (oneKeyMessageContent == null ? 0 : oneKeyMessageContent.hashCode())) * 31;
        List<PaymentDetailMessage> list = this.paymentDetailMessages;
        int iHashCode3 = (((((iHashCode2 + (list == null ? 0 : list.hashCode())) * 31) + this.pricingSummaries.hashCode()) * 31) + this.pricingSummaryButtons.hashCode()) * 31;
        ImpressionAnalytics impressionAnalytics = this.impressionAnalytics;
        return iHashCode3 + (impressionAnalytics != null ? impressionAnalytics.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TripsPricingAndRewardsSuccessResponse(divider=" + this.divider + ", heading=" + this.heading + ", oneKeyMessageContent=" + this.oneKeyMessageContent + ", paymentDetailMessages=" + this.paymentDetailMessages + ", pricingSummaries=" + this.pricingSummaries + ", pricingSummaryButtons=" + this.pricingSummaryButtons + ", impressionAnalytics=" + this.impressionAnalytics + ")";
    }
}
