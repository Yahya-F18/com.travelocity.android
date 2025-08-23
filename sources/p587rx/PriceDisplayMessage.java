package p587rx;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import p497oy.LodgingEnrichedMessage;

/* compiled from: PriceDisplayMessage.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0007B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J \u0010\u0007\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lrx/ha;", "Lma/m0;", "", "Lrx/ha$a;", "lineItems", "<init>", "(Ljava/util/List;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/List;)Lrx/ha;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/util/List;", "b", "()Ljava/util/List;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: rx.ha, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class PriceDisplayMessage implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<LineItem> lineItems;

    /* compiled from: PriceDisplayMessage.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0016\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lrx/ha$a;", "", "", "__typename", "Lrx/b8;", "displayPrice", "Loy/n7;", "lodgingEnrichedMessage", "<init>", "(Ljava/lang/String;Lrx/b8;Loy/n7;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lrx/b8;", "()Lrx/b8;", "Loy/n7;", "()Loy/n7;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rx.ha$a, reason: from toString */
    public static final /* data */ class LineItem {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final DisplayPrice displayPrice;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final LodgingEnrichedMessage lodgingEnrichedMessage;

        public LineItem(@NotNull String __typename, DisplayPrice displayPrice, LodgingEnrichedMessage lodgingEnrichedMessage) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.displayPrice = displayPrice;
            this.lodgingEnrichedMessage = lodgingEnrichedMessage;
        }

        /* renamed from: a, reason: from getter */
        public final DisplayPrice getDisplayPrice() {
            return this.displayPrice;
        }

        /* renamed from: b, reason: from getter */
        public final LodgingEnrichedMessage getLodgingEnrichedMessage() {
            return this.lodgingEnrichedMessage;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LineItem)) {
                return false;
            }
            LineItem lineItem = (LineItem) other;
            return Intrinsics.m123810e(this.__typename, lineItem.__typename) && Intrinsics.m123810e(this.displayPrice, lineItem.displayPrice) && Intrinsics.m123810e(this.lodgingEnrichedMessage, lineItem.lodgingEnrichedMessage);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            DisplayPrice displayPrice = this.displayPrice;
            int iHashCode2 = (iHashCode + (displayPrice == null ? 0 : displayPrice.hashCode())) * 31;
            LodgingEnrichedMessage lodgingEnrichedMessage = this.lodgingEnrichedMessage;
            return iHashCode2 + (lodgingEnrichedMessage != null ? lodgingEnrichedMessage.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "LineItem(__typename=" + this.__typename + ", displayPrice=" + this.displayPrice + ", lodgingEnrichedMessage=" + this.lodgingEnrichedMessage + ")";
        }
    }

    public PriceDisplayMessage(@NotNull List<LineItem> lineItems) {
        Intrinsics.checkNotNullParameter(lineItems, "lineItems");
        this.lineItems = lineItems;
    }

    @NotNull
    /* renamed from: a */
    public final PriceDisplayMessage m208340a(@NotNull List<LineItem> lineItems) {
        Intrinsics.checkNotNullParameter(lineItems, "lineItems");
        return new PriceDisplayMessage(lineItems);
    }

    @NotNull
    /* renamed from: b */
    public final List<LineItem> m208341b() {
        return this.lineItems;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof PriceDisplayMessage) && Intrinsics.m123810e(this.lineItems, ((PriceDisplayMessage) other).lineItems);
    }

    public int hashCode() {
        return this.lineItems.hashCode();
    }

    @NotNull
    public String toString() {
        return "PriceDisplayMessage(lineItems=" + this.lineItems + ")";
    }
}
