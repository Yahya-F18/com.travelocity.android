package fi;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: CreditCardBookingBreakdown.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001:\u0002\u0017\u001aB%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\fR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006 "}, m122960d2 = {"Lfi/a;", "Lma/m0;", "", Constants.HOTEL_FILTER_ACCESSIBILITY, "", "Lfi/a$a;", "bookingBreakdownLineItems", "Lfi/a$b;", "total", "<init>", "(Ljava/lang/String;Ljava/util/List;Lfi/a$b;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", "Ljava/util/List;", "b", "()Ljava/util/List;", PhoneLaunchActivity.TAG, "Lfi/a$b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lfi/a$b;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fi.a, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class CreditCardBookingBreakdown implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String accessibility;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<BookingBreakdownLineItem> bookingBreakdownLineItems;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final Total total;

    /* compiled from: CreditCardBookingBreakdown.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lfi/a$a;", "", "", "__typename", "Lfi/e;", "creditCardBookingBreakdownLineItem", "<init>", "(Ljava/lang/String;Lfi/e;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lfi/e;", "()Lfi/e;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fi.a$a, reason: from toString */
    public static final /* data */ class BookingBreakdownLineItem {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CreditCardBookingBreakdownLineItem creditCardBookingBreakdownLineItem;

        public BookingBreakdownLineItem(@NotNull String __typename, @NotNull CreditCardBookingBreakdownLineItem creditCardBookingBreakdownLineItem) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(creditCardBookingBreakdownLineItem, "creditCardBookingBreakdownLineItem");
            this.__typename = __typename;
            this.creditCardBookingBreakdownLineItem = creditCardBookingBreakdownLineItem;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CreditCardBookingBreakdownLineItem getCreditCardBookingBreakdownLineItem() {
            return this.creditCardBookingBreakdownLineItem;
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
            if (!(other instanceof BookingBreakdownLineItem)) {
                return false;
            }
            BookingBreakdownLineItem bookingBreakdownLineItem = (BookingBreakdownLineItem) other;
            return Intrinsics.m123810e(this.__typename, bookingBreakdownLineItem.__typename) && Intrinsics.m123810e(this.creditCardBookingBreakdownLineItem, bookingBreakdownLineItem.creditCardBookingBreakdownLineItem);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.creditCardBookingBreakdownLineItem.hashCode();
        }

        @NotNull
        public String toString() {
            return "BookingBreakdownLineItem(__typename=" + this.__typename + ", creditCardBookingBreakdownLineItem=" + this.creditCardBookingBreakdownLineItem + ")";
        }
    }

    /* compiled from: CreditCardBookingBreakdown.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lfi/a$b;", "", "", "__typename", "Lfi/e;", "creditCardBookingBreakdownLineItem", "<init>", "(Ljava/lang/String;Lfi/e;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lfi/e;", "()Lfi/e;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fi.a$b, reason: from toString */
    public static final /* data */ class Total {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CreditCardBookingBreakdownLineItem creditCardBookingBreakdownLineItem;

        public Total(@NotNull String __typename, @NotNull CreditCardBookingBreakdownLineItem creditCardBookingBreakdownLineItem) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(creditCardBookingBreakdownLineItem, "creditCardBookingBreakdownLineItem");
            this.__typename = __typename;
            this.creditCardBookingBreakdownLineItem = creditCardBookingBreakdownLineItem;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CreditCardBookingBreakdownLineItem getCreditCardBookingBreakdownLineItem() {
            return this.creditCardBookingBreakdownLineItem;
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
            if (!(other instanceof Total)) {
                return false;
            }
            Total total = (Total) other;
            return Intrinsics.m123810e(this.__typename, total.__typename) && Intrinsics.m123810e(this.creditCardBookingBreakdownLineItem, total.creditCardBookingBreakdownLineItem);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.creditCardBookingBreakdownLineItem.hashCode();
        }

        @NotNull
        public String toString() {
            return "Total(__typename=" + this.__typename + ", creditCardBookingBreakdownLineItem=" + this.creditCardBookingBreakdownLineItem + ")";
        }
    }

    public CreditCardBookingBreakdown(@NotNull String accessibility, @NotNull List<BookingBreakdownLineItem> bookingBreakdownLineItems, @NotNull Total total) {
        Intrinsics.checkNotNullParameter(accessibility, "accessibility");
        Intrinsics.checkNotNullParameter(bookingBreakdownLineItems, "bookingBreakdownLineItems");
        Intrinsics.checkNotNullParameter(total, "total");
        this.accessibility = accessibility;
        this.bookingBreakdownLineItems = bookingBreakdownLineItems;
        this.total = total;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getAccessibility() {
        return this.accessibility;
    }

    @NotNull
    /* renamed from: b */
    public final List<BookingBreakdownLineItem> m81174b() {
        return this.bookingBreakdownLineItems;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final Total getTotal() {
        return this.total;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CreditCardBookingBreakdown)) {
            return false;
        }
        CreditCardBookingBreakdown creditCardBookingBreakdown = (CreditCardBookingBreakdown) other;
        return Intrinsics.m123810e(this.accessibility, creditCardBookingBreakdown.accessibility) && Intrinsics.m123810e(this.bookingBreakdownLineItems, creditCardBookingBreakdown.bookingBreakdownLineItems) && Intrinsics.m123810e(this.total, creditCardBookingBreakdown.total);
    }

    public int hashCode() {
        return (((this.accessibility.hashCode() * 31) + this.bookingBreakdownLineItems.hashCode()) * 31) + this.total.hashCode();
    }

    @NotNull
    public String toString() {
        return "CreditCardBookingBreakdown(accessibility=" + this.accessibility + ", bookingBreakdownLineItems=" + this.bookingBreakdownLineItems + ", total=" + this.total + ")";
    }
}
