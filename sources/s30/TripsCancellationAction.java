package s30;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.it3;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsCancellationAction.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001:\u0002\u0017\u001fB#\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006!"}, m122960d2 = {"Ls30/w3;", "Lma/m0;", "Ls30/w3$a;", "cancellationAttributes", "Ls30/w3$b;", "itemToCancel", "Lmd0/it3;", "cancellationType", "<init>", "(Ls30/w3$a;Ls30/w3$b;Lmd0/it3;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ls30/w3$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ls30/w3$a;", "e", "Ls30/w3$b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ls30/w3$b;", PhoneLaunchActivity.TAG, "Lmd0/it3;", "b", "()Lmd0/it3;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: s30.w3, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class TripsCancellationAction implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final CancellationAttributes cancellationAttributes;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final ItemToCancel itemToCancel;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final it3 cancellationType;

    /* compiled from: TripsCancellationAction.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u000bR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0017\u001a\u0004\b\u0018\u0010\u000bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0017\u001a\u0004\b\u0019\u0010\u000b¨\u0006\u001a"}, m122960d2 = {"Ls30/w3$a;", "", "", "", "nullableOrderLineNumbers", CancelUrlParams.orderNumber, "penaltyAmount", "refundAmount", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: s30.w3$a, reason: from toString */
    public static final /* data */ class CancellationAttributes {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final List<String> nullableOrderLineNumbers;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String orderNumber;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String penaltyAmount;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final String refundAmount;

        public CancellationAttributes(List<String> list, String str, String str2, String str3) {
            this.nullableOrderLineNumbers = list;
            this.orderNumber = str;
            this.penaltyAmount = str2;
            this.refundAmount = str3;
        }

        /* renamed from: a */
        public final List<String> m212797a() {
            return this.nullableOrderLineNumbers;
        }

        /* renamed from: b, reason: from getter */
        public final String getOrderNumber() {
            return this.orderNumber;
        }

        /* renamed from: c, reason: from getter */
        public final String getPenaltyAmount() {
            return this.penaltyAmount;
        }

        /* renamed from: d, reason: from getter */
        public final String getRefundAmount() {
            return this.refundAmount;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CancellationAttributes)) {
                return false;
            }
            CancellationAttributes cancellationAttributes = (CancellationAttributes) other;
            return Intrinsics.m123810e(this.nullableOrderLineNumbers, cancellationAttributes.nullableOrderLineNumbers) && Intrinsics.m123810e(this.orderNumber, cancellationAttributes.orderNumber) && Intrinsics.m123810e(this.penaltyAmount, cancellationAttributes.penaltyAmount) && Intrinsics.m123810e(this.refundAmount, cancellationAttributes.refundAmount);
        }

        public int hashCode() {
            List<String> list = this.nullableOrderLineNumbers;
            int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
            String str = this.orderNumber;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.penaltyAmount;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.refundAmount;
            return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "CancellationAttributes(nullableOrderLineNumbers=" + this.nullableOrderLineNumbers + ", orderNumber=" + this.orderNumber + ", penaltyAmount=" + this.penaltyAmount + ", refundAmount=" + this.refundAmount + ")";
        }
    }

    /* compiled from: TripsCancellationAction.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0014\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0011\u0010\t¨\u0006\u0015"}, m122960d2 = {"Ls30/w3$b;", "", "", "tripItemId", "tripViewId", "filter", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: s30.w3$b, reason: from toString */
    public static final /* data */ class ItemToCancel {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String tripItemId;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String tripViewId;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String filter;

        public ItemToCancel(@NotNull String tripItemId, @NotNull String tripViewId, String str) {
            Intrinsics.checkNotNullParameter(tripItemId, "tripItemId");
            Intrinsics.checkNotNullParameter(tripViewId, "tripViewId");
            this.tripItemId = tripItemId;
            this.tripViewId = tripViewId;
            this.filter = str;
        }

        /* renamed from: a, reason: from getter */
        public final String getFilter() {
            return this.filter;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getTripItemId() {
            return this.tripItemId;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getTripViewId() {
            return this.tripViewId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ItemToCancel)) {
                return false;
            }
            ItemToCancel itemToCancel = (ItemToCancel) other;
            return Intrinsics.m123810e(this.tripItemId, itemToCancel.tripItemId) && Intrinsics.m123810e(this.tripViewId, itemToCancel.tripViewId) && Intrinsics.m123810e(this.filter, itemToCancel.filter);
        }

        public int hashCode() {
            int iHashCode = ((this.tripItemId.hashCode() * 31) + this.tripViewId.hashCode()) * 31;
            String str = this.filter;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return "ItemToCancel(tripItemId=" + this.tripItemId + ", tripViewId=" + this.tripViewId + ", filter=" + this.filter + ")";
        }
    }

    public TripsCancellationAction(CancellationAttributes cancellationAttributes, ItemToCancel itemToCancel, @NotNull it3 cancellationType) {
        Intrinsics.checkNotNullParameter(cancellationType, "cancellationType");
        this.cancellationAttributes = cancellationAttributes;
        this.itemToCancel = itemToCancel;
        this.cancellationType = cancellationType;
    }

    /* renamed from: a, reason: from getter */
    public final CancellationAttributes getCancellationAttributes() {
        return this.cancellationAttributes;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final it3 getCancellationType() {
        return this.cancellationType;
    }

    /* renamed from: c, reason: from getter */
    public final ItemToCancel getItemToCancel() {
        return this.itemToCancel;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsCancellationAction)) {
            return false;
        }
        TripsCancellationAction tripsCancellationAction = (TripsCancellationAction) other;
        return Intrinsics.m123810e(this.cancellationAttributes, tripsCancellationAction.cancellationAttributes) && Intrinsics.m123810e(this.itemToCancel, tripsCancellationAction.itemToCancel) && this.cancellationType == tripsCancellationAction.cancellationType;
    }

    public int hashCode() {
        CancellationAttributes cancellationAttributes = this.cancellationAttributes;
        int iHashCode = (cancellationAttributes == null ? 0 : cancellationAttributes.hashCode()) * 31;
        ItemToCancel itemToCancel = this.itemToCancel;
        return ((iHashCode + (itemToCancel != null ? itemToCancel.hashCode() : 0)) * 31) + this.cancellationType.hashCode();
    }

    @NotNull
    public String toString() {
        return "TripsCancellationAction(cancellationAttributes=" + this.cancellationAttributes + ", itemToCancel=" + this.itemToCancel + ", cancellationType=" + this.cancellationType + ")";
    }
}
