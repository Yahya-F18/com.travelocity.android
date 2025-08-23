package com.expedia.bookings.apollographql.fragment;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: PricePresentationLineItemEntry.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001:\u0002\u001e\u001fB\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ*\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\nR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b\u001d\u0010\f¨\u0006 "}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/PricePresentationLineItemEntry;", "Lma/m0;", "Lcom/expedia/bookings/apollographql/fragment/PricePresentationLineItemEntry$PrimaryMessage;", "primaryMessage", "", "Lcom/expedia/bookings/apollographql/fragment/PricePresentationLineItemEntry$SecondaryMessage;", "secondaryMessages", "<init>", "(Lcom/expedia/bookings/apollographql/fragment/PricePresentationLineItemEntry$PrimaryMessage;Ljava/util/List;)V", "component1", "()Lcom/expedia/bookings/apollographql/fragment/PricePresentationLineItemEntry$PrimaryMessage;", "component2", "()Ljava/util/List;", "copy", "(Lcom/expedia/bookings/apollographql/fragment/PricePresentationLineItemEntry$PrimaryMessage;Ljava/util/List;)Lcom/expedia/bookings/apollographql/fragment/PricePresentationLineItemEntry;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/expedia/bookings/apollographql/fragment/PricePresentationLineItemEntry$PrimaryMessage;", "getPrimaryMessage", "Ljava/util/List;", "getSecondaryMessages", "PrimaryMessage", "SecondaryMessage", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class PricePresentationLineItemEntry implements InterfaceC46486m0 {

    @NotNull
    private final PrimaryMessage primaryMessage;

    @NotNull
    private final List<SecondaryMessage> secondaryMessages;

    /* compiled from: PricePresentationLineItemEntry.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J+\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/PricePresentationLineItemEntry$PrimaryMessage;", "", "__typename", "", "priceLineText", "Lcom/expedia/bookings/apollographql/fragment/PriceLineText;", "priceLineHeading", "Lcom/expedia/bookings/apollographql/fragment/PriceLineHeading;", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/apollographql/fragment/PriceLineText;Lcom/expedia/bookings/apollographql/fragment/PriceLineHeading;)V", "get__typename", "()Ljava/lang/String;", "getPriceLineText", "()Lcom/expedia/bookings/apollographql/fragment/PriceLineText;", "getPriceLineHeading", "()Lcom/expedia/bookings/apollographql/fragment/PriceLineHeading;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class PrimaryMessage {

        @NotNull
        private final String __typename;
        private final PriceLineHeading priceLineHeading;
        private final PriceLineText priceLineText;

        public PrimaryMessage(@NotNull String __typename, PriceLineText priceLineText, PriceLineHeading priceLineHeading) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.priceLineText = priceLineText;
            this.priceLineHeading = priceLineHeading;
        }

        public static /* synthetic */ PrimaryMessage copy$default(PrimaryMessage primaryMessage, String str, PriceLineText priceLineText, PriceLineHeading priceLineHeading, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = primaryMessage.__typename;
            }
            if ((i14 & 2) != 0) {
                priceLineText = primaryMessage.priceLineText;
            }
            if ((i14 & 4) != 0) {
                priceLineHeading = primaryMessage.priceLineHeading;
            }
            return primaryMessage.copy(str, priceLineText, priceLineHeading);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        /* renamed from: component2, reason: from getter */
        public final PriceLineText getPriceLineText() {
            return this.priceLineText;
        }

        /* renamed from: component3, reason: from getter */
        public final PriceLineHeading getPriceLineHeading() {
            return this.priceLineHeading;
        }

        @NotNull
        public final PrimaryMessage copy(@NotNull String __typename, PriceLineText priceLineText, PriceLineHeading priceLineHeading) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            return new PrimaryMessage(__typename, priceLineText, priceLineHeading);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PrimaryMessage)) {
                return false;
            }
            PrimaryMessage primaryMessage = (PrimaryMessage) other;
            return Intrinsics.m123810e(this.__typename, primaryMessage.__typename) && Intrinsics.m123810e(this.priceLineText, primaryMessage.priceLineText) && Intrinsics.m123810e(this.priceLineHeading, primaryMessage.priceLineHeading);
        }

        public final PriceLineHeading getPriceLineHeading() {
            return this.priceLineHeading;
        }

        public final PriceLineText getPriceLineText() {
            return this.priceLineText;
        }

        @NotNull
        public final String get__typename() {
            return this.__typename;
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            PriceLineText priceLineText = this.priceLineText;
            int iHashCode2 = (iHashCode + (priceLineText == null ? 0 : priceLineText.hashCode())) * 31;
            PriceLineHeading priceLineHeading = this.priceLineHeading;
            return iHashCode2 + (priceLineHeading != null ? priceLineHeading.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "PrimaryMessage(__typename=" + this.__typename + ", priceLineText=" + this.priceLineText + ", priceLineHeading=" + this.priceLineHeading + ")";
        }
    }

    /* compiled from: PricePresentationLineItemEntry.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J+\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/PricePresentationLineItemEntry$SecondaryMessage;", "", "__typename", "", "priceLineText", "Lcom/expedia/bookings/apollographql/fragment/PriceLineText;", "priceLineHeading", "Lcom/expedia/bookings/apollographql/fragment/PriceLineHeading;", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/apollographql/fragment/PriceLineText;Lcom/expedia/bookings/apollographql/fragment/PriceLineHeading;)V", "get__typename", "()Ljava/lang/String;", "getPriceLineText", "()Lcom/expedia/bookings/apollographql/fragment/PriceLineText;", "getPriceLineHeading", "()Lcom/expedia/bookings/apollographql/fragment/PriceLineHeading;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class SecondaryMessage {

        @NotNull
        private final String __typename;
        private final PriceLineHeading priceLineHeading;
        private final PriceLineText priceLineText;

        public SecondaryMessage(@NotNull String __typename, PriceLineText priceLineText, PriceLineHeading priceLineHeading) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.priceLineText = priceLineText;
            this.priceLineHeading = priceLineHeading;
        }

        public static /* synthetic */ SecondaryMessage copy$default(SecondaryMessage secondaryMessage, String str, PriceLineText priceLineText, PriceLineHeading priceLineHeading, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = secondaryMessage.__typename;
            }
            if ((i14 & 2) != 0) {
                priceLineText = secondaryMessage.priceLineText;
            }
            if ((i14 & 4) != 0) {
                priceLineHeading = secondaryMessage.priceLineHeading;
            }
            return secondaryMessage.copy(str, priceLineText, priceLineHeading);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        /* renamed from: component2, reason: from getter */
        public final PriceLineText getPriceLineText() {
            return this.priceLineText;
        }

        /* renamed from: component3, reason: from getter */
        public final PriceLineHeading getPriceLineHeading() {
            return this.priceLineHeading;
        }

        @NotNull
        public final SecondaryMessage copy(@NotNull String __typename, PriceLineText priceLineText, PriceLineHeading priceLineHeading) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            return new SecondaryMessage(__typename, priceLineText, priceLineHeading);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SecondaryMessage)) {
                return false;
            }
            SecondaryMessage secondaryMessage = (SecondaryMessage) other;
            return Intrinsics.m123810e(this.__typename, secondaryMessage.__typename) && Intrinsics.m123810e(this.priceLineText, secondaryMessage.priceLineText) && Intrinsics.m123810e(this.priceLineHeading, secondaryMessage.priceLineHeading);
        }

        public final PriceLineHeading getPriceLineHeading() {
            return this.priceLineHeading;
        }

        public final PriceLineText getPriceLineText() {
            return this.priceLineText;
        }

        @NotNull
        public final String get__typename() {
            return this.__typename;
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            PriceLineText priceLineText = this.priceLineText;
            int iHashCode2 = (iHashCode + (priceLineText == null ? 0 : priceLineText.hashCode())) * 31;
            PriceLineHeading priceLineHeading = this.priceLineHeading;
            return iHashCode2 + (priceLineHeading != null ? priceLineHeading.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "SecondaryMessage(__typename=" + this.__typename + ", priceLineText=" + this.priceLineText + ", priceLineHeading=" + this.priceLineHeading + ")";
        }
    }

    public PricePresentationLineItemEntry(@NotNull PrimaryMessage primaryMessage, @NotNull List<SecondaryMessage> secondaryMessages) {
        Intrinsics.checkNotNullParameter(primaryMessage, "primaryMessage");
        Intrinsics.checkNotNullParameter(secondaryMessages, "secondaryMessages");
        this.primaryMessage = primaryMessage;
        this.secondaryMessages = secondaryMessages;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PricePresentationLineItemEntry copy$default(PricePresentationLineItemEntry pricePresentationLineItemEntry, PrimaryMessage primaryMessage, List list, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            primaryMessage = pricePresentationLineItemEntry.primaryMessage;
        }
        if ((i14 & 2) != 0) {
            list = pricePresentationLineItemEntry.secondaryMessages;
        }
        return pricePresentationLineItemEntry.copy(primaryMessage, list);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final PrimaryMessage getPrimaryMessage() {
        return this.primaryMessage;
    }

    @NotNull
    public final List<SecondaryMessage> component2() {
        return this.secondaryMessages;
    }

    @NotNull
    public final PricePresentationLineItemEntry copy(@NotNull PrimaryMessage primaryMessage, @NotNull List<SecondaryMessage> secondaryMessages) {
        Intrinsics.checkNotNullParameter(primaryMessage, "primaryMessage");
        Intrinsics.checkNotNullParameter(secondaryMessages, "secondaryMessages");
        return new PricePresentationLineItemEntry(primaryMessage, secondaryMessages);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PricePresentationLineItemEntry)) {
            return false;
        }
        PricePresentationLineItemEntry pricePresentationLineItemEntry = (PricePresentationLineItemEntry) other;
        return Intrinsics.m123810e(this.primaryMessage, pricePresentationLineItemEntry.primaryMessage) && Intrinsics.m123810e(this.secondaryMessages, pricePresentationLineItemEntry.secondaryMessages);
    }

    @NotNull
    public final PrimaryMessage getPrimaryMessage() {
        return this.primaryMessage;
    }

    @NotNull
    public final List<SecondaryMessage> getSecondaryMessages() {
        return this.secondaryMessages;
    }

    public int hashCode() {
        return (this.primaryMessage.hashCode() * 31) + this.secondaryMessages.hashCode();
    }

    @NotNull
    public String toString() {
        return "PricePresentationLineItemEntry(primaryMessage=" + this.primaryMessage + ", secondaryMessages=" + this.secondaryMessages + ")";
    }
}
