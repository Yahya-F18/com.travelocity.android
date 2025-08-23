package re;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import p497oy.LodgingEnrichedMessage;

/* compiled from: OffersInquiryFormBookNowMessaging.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001:\u0004\u0019\u001d!\u0017B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b\u0017\u0010%¨\u0006&"}, m122960d2 = {"Lre/z30;", "Lma/m0;", "Lre/z30$a;", "availabilityMessage", "Lre/z30$b;", "availabilityMessageSubText", "Lre/z30$c;", "lodgingPrepareCheckout", "Lre/z30$d;", "reserveSubText", "<init>", "(Lre/z30$a;Lre/z30$b;Lre/z30$c;Lre/z30$d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lre/z30$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lre/z30$a;", "e", "Lre/z30$b;", "b", "()Lre/z30$b;", PhoneLaunchActivity.TAG, "Lre/z30$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lre/z30$c;", "g", "Lre/z30$d;", "()Lre/z30$d;", "inquiry_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: re.z30, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class OffersInquiryFormBookNowMessaging implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AvailabilityMessage availabilityMessage;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final AvailabilityMessageSubText availabilityMessageSubText;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final LodgingPrepareCheckout lodgingPrepareCheckout;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final ReserveSubText reserveSubText;

    /* compiled from: OffersInquiryFormBookNowMessaging.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/z30$a;", "", "", "__typename", "Loy/n7;", "lodgingEnrichedMessage", "<init>", "(Ljava/lang/String;Loy/n7;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Loy/n7;", "()Loy/n7;", "inquiry_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.z30$a, reason: from toString */
    public static final /* data */ class AvailabilityMessage {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final LodgingEnrichedMessage lodgingEnrichedMessage;

        public AvailabilityMessage(@NotNull String __typename, @NotNull LodgingEnrichedMessage lodgingEnrichedMessage) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(lodgingEnrichedMessage, "lodgingEnrichedMessage");
            this.__typename = __typename;
            this.lodgingEnrichedMessage = lodgingEnrichedMessage;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final LodgingEnrichedMessage getLodgingEnrichedMessage() {
            return this.lodgingEnrichedMessage;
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
            if (!(other instanceof AvailabilityMessage)) {
                return false;
            }
            AvailabilityMessage availabilityMessage = (AvailabilityMessage) other;
            return Intrinsics.m123810e(this.__typename, availabilityMessage.__typename) && Intrinsics.m123810e(this.lodgingEnrichedMessage, availabilityMessage.lodgingEnrichedMessage);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.lodgingEnrichedMessage.hashCode();
        }

        @NotNull
        public String toString() {
            return "AvailabilityMessage(__typename=" + this.__typename + ", lodgingEnrichedMessage=" + this.lodgingEnrichedMessage + ")";
        }
    }

    /* compiled from: OffersInquiryFormBookNowMessaging.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/z30$b;", "", "", "__typename", "Loy/n7;", "lodgingEnrichedMessage", "<init>", "(Ljava/lang/String;Loy/n7;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Loy/n7;", "()Loy/n7;", "inquiry_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.z30$b, reason: from toString */
    public static final /* data */ class AvailabilityMessageSubText {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final LodgingEnrichedMessage lodgingEnrichedMessage;

        public AvailabilityMessageSubText(@NotNull String __typename, @NotNull LodgingEnrichedMessage lodgingEnrichedMessage) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(lodgingEnrichedMessage, "lodgingEnrichedMessage");
            this.__typename = __typename;
            this.lodgingEnrichedMessage = lodgingEnrichedMessage;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final LodgingEnrichedMessage getLodgingEnrichedMessage() {
            return this.lodgingEnrichedMessage;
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
            if (!(other instanceof AvailabilityMessageSubText)) {
                return false;
            }
            AvailabilityMessageSubText availabilityMessageSubText = (AvailabilityMessageSubText) other;
            return Intrinsics.m123810e(this.__typename, availabilityMessageSubText.__typename) && Intrinsics.m123810e(this.lodgingEnrichedMessage, availabilityMessageSubText.lodgingEnrichedMessage);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.lodgingEnrichedMessage.hashCode();
        }

        @NotNull
        public String toString() {
            return "AvailabilityMessageSubText(__typename=" + this.__typename + ", lodgingEnrichedMessage=" + this.lodgingEnrichedMessage + ")";
        }
    }

    /* compiled from: OffersInquiryFormBookNowMessaging.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/z30$c;", "", "", "__typename", "Lre/yy;", "lodgingPrepareCheckout", "<init>", "(Ljava/lang/String;Lre/yy;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/yy;", "()Lre/yy;", "inquiry_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.z30$c, reason: from toString */
    public static final /* data */ class LodgingPrepareCheckout {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final re.LodgingPrepareCheckout lodgingPrepareCheckout;

        public LodgingPrepareCheckout(@NotNull String __typename, @NotNull re.LodgingPrepareCheckout lodgingPrepareCheckout) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(lodgingPrepareCheckout, "lodgingPrepareCheckout");
            this.__typename = __typename;
            this.lodgingPrepareCheckout = lodgingPrepareCheckout;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final re.LodgingPrepareCheckout getLodgingPrepareCheckout() {
            return this.lodgingPrepareCheckout;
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
            if (!(other instanceof LodgingPrepareCheckout)) {
                return false;
            }
            LodgingPrepareCheckout lodgingPrepareCheckout = (LodgingPrepareCheckout) other;
            return Intrinsics.m123810e(this.__typename, lodgingPrepareCheckout.__typename) && Intrinsics.m123810e(this.lodgingPrepareCheckout, lodgingPrepareCheckout.lodgingPrepareCheckout);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.lodgingPrepareCheckout.hashCode();
        }

        @NotNull
        public String toString() {
            return "LodgingPrepareCheckout(__typename=" + this.__typename + ", lodgingPrepareCheckout=" + this.lodgingPrepareCheckout + ")";
        }
    }

    /* compiled from: OffersInquiryFormBookNowMessaging.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/z30$d;", "", "", "__typename", "Lre/ty;", "lodgingPolicyPopover", "<init>", "(Ljava/lang/String;Lre/ty;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/ty;", "()Lre/ty;", "inquiry_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.z30$d, reason: from toString */
    public static final /* data */ class ReserveSubText {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final LodgingPolicyPopover lodgingPolicyPopover;

        public ReserveSubText(@NotNull String __typename, LodgingPolicyPopover c65016ty) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.lodgingPolicyPopover = c65016ty;
        }

        /* renamed from: a, reason: from getter */
        public final LodgingPolicyPopover getLodgingPolicyPopover() {
            return this.lodgingPolicyPopover;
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
            if (!(other instanceof ReserveSubText)) {
                return false;
            }
            ReserveSubText reserveSubText = (ReserveSubText) other;
            return Intrinsics.m123810e(this.__typename, reserveSubText.__typename) && Intrinsics.m123810e(this.lodgingPolicyPopover, reserveSubText.lodgingPolicyPopover);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            LodgingPolicyPopover c65016ty = this.lodgingPolicyPopover;
            return iHashCode + (c65016ty == null ? 0 : c65016ty.hashCode());
        }

        @NotNull
        public String toString() {
            return "ReserveSubText(__typename=" + this.__typename + ", lodgingPolicyPopover=" + this.lodgingPolicyPopover + ")";
        }
    }

    public OffersInquiryFormBookNowMessaging(@NotNull AvailabilityMessage availabilityMessage, AvailabilityMessageSubText availabilityMessageSubText, LodgingPrepareCheckout lodgingPrepareCheckout, ReserveSubText reserveSubText) {
        Intrinsics.checkNotNullParameter(availabilityMessage, "availabilityMessage");
        this.availabilityMessage = availabilityMessage;
        this.availabilityMessageSubText = availabilityMessageSubText;
        this.lodgingPrepareCheckout = lodgingPrepareCheckout;
        this.reserveSubText = reserveSubText;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final AvailabilityMessage getAvailabilityMessage() {
        return this.availabilityMessage;
    }

    /* renamed from: b, reason: from getter */
    public final AvailabilityMessageSubText getAvailabilityMessageSubText() {
        return this.availabilityMessageSubText;
    }

    /* renamed from: c, reason: from getter */
    public final LodgingPrepareCheckout getLodgingPrepareCheckout() {
        return this.lodgingPrepareCheckout;
    }

    /* renamed from: d, reason: from getter */
    public final ReserveSubText getReserveSubText() {
        return this.reserveSubText;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OffersInquiryFormBookNowMessaging)) {
            return false;
        }
        OffersInquiryFormBookNowMessaging offersInquiryFormBookNowMessaging = (OffersInquiryFormBookNowMessaging) other;
        return Intrinsics.m123810e(this.availabilityMessage, offersInquiryFormBookNowMessaging.availabilityMessage) && Intrinsics.m123810e(this.availabilityMessageSubText, offersInquiryFormBookNowMessaging.availabilityMessageSubText) && Intrinsics.m123810e(this.lodgingPrepareCheckout, offersInquiryFormBookNowMessaging.lodgingPrepareCheckout) && Intrinsics.m123810e(this.reserveSubText, offersInquiryFormBookNowMessaging.reserveSubText);
    }

    public int hashCode() {
        int iHashCode = this.availabilityMessage.hashCode() * 31;
        AvailabilityMessageSubText availabilityMessageSubText = this.availabilityMessageSubText;
        int iHashCode2 = (iHashCode + (availabilityMessageSubText == null ? 0 : availabilityMessageSubText.hashCode())) * 31;
        LodgingPrepareCheckout lodgingPrepareCheckout = this.lodgingPrepareCheckout;
        int iHashCode3 = (iHashCode2 + (lodgingPrepareCheckout == null ? 0 : lodgingPrepareCheckout.hashCode())) * 31;
        ReserveSubText reserveSubText = this.reserveSubText;
        return iHashCode3 + (reserveSubText != null ? reserveSubText.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "OffersInquiryFormBookNowMessaging(availabilityMessage=" + this.availabilityMessage + ", availabilityMessageSubText=" + this.availabilityMessageSubText + ", lodgingPrepareCheckout=" + this.lodgingPrepareCheckout + ", reserveSubText=" + this.reserveSubText + ")";
    }
}
