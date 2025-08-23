package com.expedia.bookings.apollographql.fragment;

import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: OfferDataFragment.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001:\u0003#$%B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ0\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001f\u001a\u0004\b \u0010\rR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010!\u001a\u0004\b\"\u0010\u000f¨\u0006&"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/OfferDataFragment;", "Lma/m0;", "Lcom/expedia/bookings/apollographql/fragment/OfferDataFragment$Price;", AppsFlyerConstants.PRICE, "Lcom/expedia/bookings/apollographql/fragment/OfferDataFragment$StrikeThroughPrice;", "strikeThroughPrice", "Lcom/expedia/bookings/apollographql/fragment/OfferDataFragment$ActionLink;", "actionLink", "<init>", "(Lcom/expedia/bookings/apollographql/fragment/OfferDataFragment$Price;Lcom/expedia/bookings/apollographql/fragment/OfferDataFragment$StrikeThroughPrice;Lcom/expedia/bookings/apollographql/fragment/OfferDataFragment$ActionLink;)V", "component1", "()Lcom/expedia/bookings/apollographql/fragment/OfferDataFragment$Price;", "component2", "()Lcom/expedia/bookings/apollographql/fragment/OfferDataFragment$StrikeThroughPrice;", "component3", "()Lcom/expedia/bookings/apollographql/fragment/OfferDataFragment$ActionLink;", "copy", "(Lcom/expedia/bookings/apollographql/fragment/OfferDataFragment$Price;Lcom/expedia/bookings/apollographql/fragment/OfferDataFragment$StrikeThroughPrice;Lcom/expedia/bookings/apollographql/fragment/OfferDataFragment$ActionLink;)Lcom/expedia/bookings/apollographql/fragment/OfferDataFragment;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/expedia/bookings/apollographql/fragment/OfferDataFragment$Price;", "getPrice", "Lcom/expedia/bookings/apollographql/fragment/OfferDataFragment$StrikeThroughPrice;", "getStrikeThroughPrice", "Lcom/expedia/bookings/apollographql/fragment/OfferDataFragment$ActionLink;", "getActionLink", "Price", "StrikeThroughPrice", "ActionLink", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class OfferDataFragment implements InterfaceC46486m0 {

    @NotNull
    private final ActionLink actionLink;

    @NotNull
    private final Price price;
    private final StrikeThroughPrice strikeThroughPrice;

    /* compiled from: OfferDataFragment.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/OfferDataFragment$ActionLink;", "", "__typename", "", "destinationActionLinkFragment", "Lcom/expedia/bookings/apollographql/fragment/DestinationActionLinkFragment;", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/apollographql/fragment/DestinationActionLinkFragment;)V", "get__typename", "()Ljava/lang/String;", "getDestinationActionLinkFragment", "()Lcom/expedia/bookings/apollographql/fragment/DestinationActionLinkFragment;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class ActionLink {

        @NotNull
        private final String __typename;

        @NotNull
        private final DestinationActionLinkFragment destinationActionLinkFragment;

        public ActionLink(@NotNull String __typename, @NotNull DestinationActionLinkFragment destinationActionLinkFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(destinationActionLinkFragment, "destinationActionLinkFragment");
            this.__typename = __typename;
            this.destinationActionLinkFragment = destinationActionLinkFragment;
        }

        public static /* synthetic */ ActionLink copy$default(ActionLink actionLink, String str, DestinationActionLinkFragment destinationActionLinkFragment, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = actionLink.__typename;
            }
            if ((i14 & 2) != 0) {
                destinationActionLinkFragment = actionLink.destinationActionLinkFragment;
            }
            return actionLink.copy(str, destinationActionLinkFragment);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final DestinationActionLinkFragment getDestinationActionLinkFragment() {
            return this.destinationActionLinkFragment;
        }

        @NotNull
        public final ActionLink copy(@NotNull String __typename, @NotNull DestinationActionLinkFragment destinationActionLinkFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(destinationActionLinkFragment, "destinationActionLinkFragment");
            return new ActionLink(__typename, destinationActionLinkFragment);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ActionLink)) {
                return false;
            }
            ActionLink actionLink = (ActionLink) other;
            return Intrinsics.m123810e(this.__typename, actionLink.__typename) && Intrinsics.m123810e(this.destinationActionLinkFragment, actionLink.destinationActionLinkFragment);
        }

        @NotNull
        public final DestinationActionLinkFragment getDestinationActionLinkFragment() {
            return this.destinationActionLinkFragment;
        }

        @NotNull
        public final String get__typename() {
            return this.__typename;
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.destinationActionLinkFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "ActionLink(__typename=" + this.__typename + ", destinationActionLinkFragment=" + this.destinationActionLinkFragment + ")";
        }
    }

    /* compiled from: OfferDataFragment.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/OfferDataFragment$Price;", "", "__typename", "", "offerPriceFragment", "Lcom/expedia/bookings/apollographql/fragment/OfferPriceFragment;", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/apollographql/fragment/OfferPriceFragment;)V", "get__typename", "()Ljava/lang/String;", "getOfferPriceFragment", "()Lcom/expedia/bookings/apollographql/fragment/OfferPriceFragment;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Price {

        @NotNull
        private final String __typename;

        @NotNull
        private final OfferPriceFragment offerPriceFragment;

        public Price(@NotNull String __typename, @NotNull OfferPriceFragment offerPriceFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(offerPriceFragment, "offerPriceFragment");
            this.__typename = __typename;
            this.offerPriceFragment = offerPriceFragment;
        }

        public static /* synthetic */ Price copy$default(Price price, String str, OfferPriceFragment offerPriceFragment, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = price.__typename;
            }
            if ((i14 & 2) != 0) {
                offerPriceFragment = price.offerPriceFragment;
            }
            return price.copy(str, offerPriceFragment);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final OfferPriceFragment getOfferPriceFragment() {
            return this.offerPriceFragment;
        }

        @NotNull
        public final Price copy(@NotNull String __typename, @NotNull OfferPriceFragment offerPriceFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(offerPriceFragment, "offerPriceFragment");
            return new Price(__typename, offerPriceFragment);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Price)) {
                return false;
            }
            Price price = (Price) other;
            return Intrinsics.m123810e(this.__typename, price.__typename) && Intrinsics.m123810e(this.offerPriceFragment, price.offerPriceFragment);
        }

        @NotNull
        public final OfferPriceFragment getOfferPriceFragment() {
            return this.offerPriceFragment;
        }

        @NotNull
        public final String get__typename() {
            return this.__typename;
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.offerPriceFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Price(__typename=" + this.__typename + ", offerPriceFragment=" + this.offerPriceFragment + ")";
        }
    }

    /* compiled from: OfferDataFragment.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/OfferDataFragment$StrikeThroughPrice;", "", "__typename", "", "offerPriceFragment", "Lcom/expedia/bookings/apollographql/fragment/OfferPriceFragment;", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/apollographql/fragment/OfferPriceFragment;)V", "get__typename", "()Ljava/lang/String;", "getOfferPriceFragment", "()Lcom/expedia/bookings/apollographql/fragment/OfferPriceFragment;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class StrikeThroughPrice {

        @NotNull
        private final String __typename;

        @NotNull
        private final OfferPriceFragment offerPriceFragment;

        public StrikeThroughPrice(@NotNull String __typename, @NotNull OfferPriceFragment offerPriceFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(offerPriceFragment, "offerPriceFragment");
            this.__typename = __typename;
            this.offerPriceFragment = offerPriceFragment;
        }

        public static /* synthetic */ StrikeThroughPrice copy$default(StrikeThroughPrice strikeThroughPrice, String str, OfferPriceFragment offerPriceFragment, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = strikeThroughPrice.__typename;
            }
            if ((i14 & 2) != 0) {
                offerPriceFragment = strikeThroughPrice.offerPriceFragment;
            }
            return strikeThroughPrice.copy(str, offerPriceFragment);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final OfferPriceFragment getOfferPriceFragment() {
            return this.offerPriceFragment;
        }

        @NotNull
        public final StrikeThroughPrice copy(@NotNull String __typename, @NotNull OfferPriceFragment offerPriceFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(offerPriceFragment, "offerPriceFragment");
            return new StrikeThroughPrice(__typename, offerPriceFragment);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof StrikeThroughPrice)) {
                return false;
            }
            StrikeThroughPrice strikeThroughPrice = (StrikeThroughPrice) other;
            return Intrinsics.m123810e(this.__typename, strikeThroughPrice.__typename) && Intrinsics.m123810e(this.offerPriceFragment, strikeThroughPrice.offerPriceFragment);
        }

        @NotNull
        public final OfferPriceFragment getOfferPriceFragment() {
            return this.offerPriceFragment;
        }

        @NotNull
        public final String get__typename() {
            return this.__typename;
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.offerPriceFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "StrikeThroughPrice(__typename=" + this.__typename + ", offerPriceFragment=" + this.offerPriceFragment + ")";
        }
    }

    public OfferDataFragment(@NotNull Price price, StrikeThroughPrice strikeThroughPrice, @NotNull ActionLink actionLink) {
        Intrinsics.checkNotNullParameter(price, "price");
        Intrinsics.checkNotNullParameter(actionLink, "actionLink");
        this.price = price;
        this.strikeThroughPrice = strikeThroughPrice;
        this.actionLink = actionLink;
    }

    public static /* synthetic */ OfferDataFragment copy$default(OfferDataFragment offerDataFragment, Price price, StrikeThroughPrice strikeThroughPrice, ActionLink actionLink, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            price = offerDataFragment.price;
        }
        if ((i14 & 2) != 0) {
            strikeThroughPrice = offerDataFragment.strikeThroughPrice;
        }
        if ((i14 & 4) != 0) {
            actionLink = offerDataFragment.actionLink;
        }
        return offerDataFragment.copy(price, strikeThroughPrice, actionLink);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final Price getPrice() {
        return this.price;
    }

    /* renamed from: component2, reason: from getter */
    public final StrikeThroughPrice getStrikeThroughPrice() {
        return this.strikeThroughPrice;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final ActionLink getActionLink() {
        return this.actionLink;
    }

    @NotNull
    public final OfferDataFragment copy(@NotNull Price price, StrikeThroughPrice strikeThroughPrice, @NotNull ActionLink actionLink) {
        Intrinsics.checkNotNullParameter(price, "price");
        Intrinsics.checkNotNullParameter(actionLink, "actionLink");
        return new OfferDataFragment(price, strikeThroughPrice, actionLink);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OfferDataFragment)) {
            return false;
        }
        OfferDataFragment offerDataFragment = (OfferDataFragment) other;
        return Intrinsics.m123810e(this.price, offerDataFragment.price) && Intrinsics.m123810e(this.strikeThroughPrice, offerDataFragment.strikeThroughPrice) && Intrinsics.m123810e(this.actionLink, offerDataFragment.actionLink);
    }

    @NotNull
    public final ActionLink getActionLink() {
        return this.actionLink;
    }

    @NotNull
    public final Price getPrice() {
        return this.price;
    }

    public final StrikeThroughPrice getStrikeThroughPrice() {
        return this.strikeThroughPrice;
    }

    public int hashCode() {
        int iHashCode = this.price.hashCode() * 31;
        StrikeThroughPrice strikeThroughPrice = this.strikeThroughPrice;
        return ((iHashCode + (strikeThroughPrice == null ? 0 : strikeThroughPrice.hashCode())) * 31) + this.actionLink.hashCode();
    }

    @NotNull
    public String toString() {
        return "OfferDataFragment(price=" + this.price + ", strikeThroughPrice=" + this.strikeThroughPrice + ", actionLink=" + this.actionLink + ")";
    }
}
