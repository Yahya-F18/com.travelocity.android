package re;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsSpannableText;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: BookingServicingFlightRefundSummaryCardFragment.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001:\u0004\u001b\u001e#\u0019BC\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001a\u001a\u0004\b\u001e\u0010\u001cR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u0019\u0010\u0010R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b\u001d\u0010'¨\u0006("}, m122960d2 = {"Lre/t5;", "Lma/m0;", "", "Lre/t5$a;", "descriptionMessages", "Lre/t5$c;", "refundSummaryAnalytics", "", "refundSummaryHeading", "Lre/t5$b;", "refundDetails", "Lre/t5$d;", "totalRefundAmount", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/lang/String;Lre/t5$b;Lre/t5$d;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PhoneLaunchActivity.TAG, "Ljava/lang/String;", "g", "Lre/t5$b;", "b", "()Lre/t5$b;", "h", "Lre/t5$d;", "()Lre/t5$d;", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: re.t5, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class BookingServicingFlightRefundSummaryCardFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final List<DescriptionMessage> descriptionMessages;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final List<RefundSummaryAnalytic> refundSummaryAnalytics;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String refundSummaryHeading;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final RefundDetails refundDetails;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final TotalRefundAmount totalRefundAmount;

    /* compiled from: BookingServicingFlightRefundSummaryCardFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/t5$a;", "", "", "__typename", "Lge/n7;", "egdsSpannableText", "<init>", "(Ljava/lang/String;Lge/n7;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/n7;", "()Lge/n7;", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.t5$a, reason: from toString */
    public static final /* data */ class DescriptionMessage {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsSpannableText egdsSpannableText;

        public DescriptionMessage(@NotNull String __typename, @NotNull EgdsSpannableText egdsSpannableText) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsSpannableText, "egdsSpannableText");
            this.__typename = __typename;
            this.egdsSpannableText = egdsSpannableText;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsSpannableText getEgdsSpannableText() {
            return this.egdsSpannableText;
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
            if (!(other instanceof DescriptionMessage)) {
                return false;
            }
            DescriptionMessage descriptionMessage = (DescriptionMessage) other;
            return Intrinsics.m123810e(this.__typename, descriptionMessage.__typename) && Intrinsics.m123810e(this.egdsSpannableText, descriptionMessage.egdsSpannableText);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsSpannableText.hashCode();
        }

        @NotNull
        public String toString() {
            return "DescriptionMessage(__typename=" + this.__typename + ", egdsSpannableText=" + this.egdsSpannableText + ")";
        }
    }

    /* compiled from: BookingServicingFlightRefundSummaryCardFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/t5$b;", "", "", "__typename", "Lre/z9;", "bookingServicingPriceDetailsFragment", "<init>", "(Ljava/lang/String;Lre/z9;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/z9;", "()Lre/z9;", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.t5$b, reason: from toString */
    public static final /* data */ class RefundDetails {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final BookingServicingPriceDetailsFragment bookingServicingPriceDetailsFragment;

        public RefundDetails(@NotNull String __typename, @NotNull BookingServicingPriceDetailsFragment bookingServicingPriceDetailsFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(bookingServicingPriceDetailsFragment, "bookingServicingPriceDetailsFragment");
            this.__typename = __typename;
            this.bookingServicingPriceDetailsFragment = bookingServicingPriceDetailsFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final BookingServicingPriceDetailsFragment getBookingServicingPriceDetailsFragment() {
            return this.bookingServicingPriceDetailsFragment;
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
            if (!(other instanceof RefundDetails)) {
                return false;
            }
            RefundDetails refundDetails = (RefundDetails) other;
            return Intrinsics.m123810e(this.__typename, refundDetails.__typename) && Intrinsics.m123810e(this.bookingServicingPriceDetailsFragment, refundDetails.bookingServicingPriceDetailsFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.bookingServicingPriceDetailsFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "RefundDetails(__typename=" + this.__typename + ", bookingServicingPriceDetailsFragment=" + this.bookingServicingPriceDetailsFragment + ")";
        }
    }

    /* compiled from: BookingServicingFlightRefundSummaryCardFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/t5$c;", "", "", "__typename", "Lke/l;", "clientSideAnalytics", "<init>", "(Ljava/lang/String;Lke/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/l;", "()Lke/l;", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.t5$c, reason: from toString */
    public static final /* data */ class RefundSummaryAnalytic {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideAnalytics clientSideAnalytics;

        public RefundSummaryAnalytic(@NotNull String __typename, @NotNull ClientSideAnalytics clientSideAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(clientSideAnalytics, "clientSideAnalytics");
            this.__typename = __typename;
            this.clientSideAnalytics = clientSideAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ClientSideAnalytics getClientSideAnalytics() {
            return this.clientSideAnalytics;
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
            if (!(other instanceof RefundSummaryAnalytic)) {
                return false;
            }
            RefundSummaryAnalytic refundSummaryAnalytic = (RefundSummaryAnalytic) other;
            return Intrinsics.m123810e(this.__typename, refundSummaryAnalytic.__typename) && Intrinsics.m123810e(this.clientSideAnalytics, refundSummaryAnalytic.clientSideAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clientSideAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "RefundSummaryAnalytic(__typename=" + this.__typename + ", clientSideAnalytics=" + this.clientSideAnalytics + ")";
        }
    }

    /* compiled from: BookingServicingFlightRefundSummaryCardFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/t5$d;", "", "", "__typename", "Lre/u0;", "bookingServicingBreakdownItemFragment", "<init>", "(Ljava/lang/String;Lre/u0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/u0;", "()Lre/u0;", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.t5$d, reason: from toString */
    public static final /* data */ class TotalRefundAmount {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final BookingServicingBreakdownItemFragment bookingServicingBreakdownItemFragment;

        public TotalRefundAmount(@NotNull String __typename, @NotNull BookingServicingBreakdownItemFragment bookingServicingBreakdownItemFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(bookingServicingBreakdownItemFragment, "bookingServicingBreakdownItemFragment");
            this.__typename = __typename;
            this.bookingServicingBreakdownItemFragment = bookingServicingBreakdownItemFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final BookingServicingBreakdownItemFragment getBookingServicingBreakdownItemFragment() {
            return this.bookingServicingBreakdownItemFragment;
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
            if (!(other instanceof TotalRefundAmount)) {
                return false;
            }
            TotalRefundAmount totalRefundAmount = (TotalRefundAmount) other;
            return Intrinsics.m123810e(this.__typename, totalRefundAmount.__typename) && Intrinsics.m123810e(this.bookingServicingBreakdownItemFragment, totalRefundAmount.bookingServicingBreakdownItemFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.bookingServicingBreakdownItemFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "TotalRefundAmount(__typename=" + this.__typename + ", bookingServicingBreakdownItemFragment=" + this.bookingServicingBreakdownItemFragment + ")";
        }
    }

    public BookingServicingFlightRefundSummaryCardFragment(List<DescriptionMessage> list, List<RefundSummaryAnalytic> list2, @NotNull String refundSummaryHeading, RefundDetails refundDetails, TotalRefundAmount totalRefundAmount) {
        Intrinsics.checkNotNullParameter(refundSummaryHeading, "refundSummaryHeading");
        this.descriptionMessages = list;
        this.refundSummaryAnalytics = list2;
        this.refundSummaryHeading = refundSummaryHeading;
        this.refundDetails = refundDetails;
        this.totalRefundAmount = totalRefundAmount;
    }

    /* renamed from: a */
    public final List<DescriptionMessage> m202987a() {
        return this.descriptionMessages;
    }

    /* renamed from: b, reason: from getter */
    public final RefundDetails getRefundDetails() {
        return this.refundDetails;
    }

    /* renamed from: c */
    public final List<RefundSummaryAnalytic> m202989c() {
        return this.refundSummaryAnalytics;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getRefundSummaryHeading() {
        return this.refundSummaryHeading;
    }

    /* renamed from: e, reason: from getter */
    public final TotalRefundAmount getTotalRefundAmount() {
        return this.totalRefundAmount;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BookingServicingFlightRefundSummaryCardFragment)) {
            return false;
        }
        BookingServicingFlightRefundSummaryCardFragment bookingServicingFlightRefundSummaryCardFragment = (BookingServicingFlightRefundSummaryCardFragment) other;
        return Intrinsics.m123810e(this.descriptionMessages, bookingServicingFlightRefundSummaryCardFragment.descriptionMessages) && Intrinsics.m123810e(this.refundSummaryAnalytics, bookingServicingFlightRefundSummaryCardFragment.refundSummaryAnalytics) && Intrinsics.m123810e(this.refundSummaryHeading, bookingServicingFlightRefundSummaryCardFragment.refundSummaryHeading) && Intrinsics.m123810e(this.refundDetails, bookingServicingFlightRefundSummaryCardFragment.refundDetails) && Intrinsics.m123810e(this.totalRefundAmount, bookingServicingFlightRefundSummaryCardFragment.totalRefundAmount);
    }

    public int hashCode() {
        List<DescriptionMessage> list = this.descriptionMessages;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<RefundSummaryAnalytic> list2 = this.refundSummaryAnalytics;
        int iHashCode2 = (((iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31) + this.refundSummaryHeading.hashCode()) * 31;
        RefundDetails refundDetails = this.refundDetails;
        int iHashCode3 = (iHashCode2 + (refundDetails == null ? 0 : refundDetails.hashCode())) * 31;
        TotalRefundAmount totalRefundAmount = this.totalRefundAmount;
        return iHashCode3 + (totalRefundAmount != null ? totalRefundAmount.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "BookingServicingFlightRefundSummaryCardFragment(descriptionMessages=" + this.descriptionMessages + ", refundSummaryAnalytics=" + this.refundSummaryAnalytics + ", refundSummaryHeading=" + this.refundSummaryHeading + ", refundDetails=" + this.refundDetails + ", totalRefundAmount=" + this.totalRefundAmount + ")";
    }
}
