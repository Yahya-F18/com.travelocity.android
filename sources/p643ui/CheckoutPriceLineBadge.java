package p643ui;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import ge.EgdsLoyaltyBadge;
import ke.Mark;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import p587rx.APIIcon;

/* compiled from: CheckoutPriceLineBadge.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001:\u0003\u0015\u001b\u0019B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, m122960d2 = {"Lui/e;", "Lma/m0;", "Lui/e$a;", "badge", "Lui/e$c;", "loyaltyBadge", "<init>", "(Lui/e$a;Lui/e$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lui/e$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lui/e$a;", "e", "Lui/e$c;", "b", "()Lui/e$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ui.e, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class CheckoutPriceLineBadge implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final Badge badge;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final LoyaltyBadge loyaltyBadge;

    /* compiled from: CheckoutPriceLineBadge.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u000eR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0017\u001a\u0004\b\u0016\u0010\u000eR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u0019\u0010\u000eR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0017\u001a\u0004\b\u001b\u0010\u000eR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0017\u001a\u0004\b\u001c\u0010\u000eR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0017\u001a\u0004\b\u001d\u0010\u000eR\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001e\u001a\u0004\b\u001a\u0010\u001f¨\u0006 "}, m122960d2 = {"Lui/e$a;", "", "", "__typename", Constants.HOTEL_FILTER_ACCESSIBILITY, "egdsElementId", "size", TextNodeElement.JSON_PROPERTY_TEXT, "theme", "Lui/e$b;", "graphic", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lui/e$b;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "g", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "e", PhoneLaunchActivity.TAG, "Lui/e$b;", "()Lui/e$b;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ui.e$a, reason: from toString */
    public static final /* data */ class Badge {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String accessibility;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String egdsElementId;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final String size;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final String text;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final String theme;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        public final Graphic graphic;

        public Badge(@NotNull String __typename, String str, String str2, String str3, String str4, String str5, Graphic graphic) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.accessibility = str;
            this.egdsElementId = str2;
            this.size = str3;
            this.text = str4;
            this.theme = str5;
            this.graphic = graphic;
        }

        /* renamed from: a, reason: from getter */
        public final String getAccessibility() {
            return this.accessibility;
        }

        /* renamed from: b, reason: from getter */
        public final String getEgdsElementId() {
            return this.egdsElementId;
        }

        /* renamed from: c, reason: from getter */
        public final Graphic getGraphic() {
            return this.graphic;
        }

        /* renamed from: d, reason: from getter */
        public final String getSize() {
            return this.size;
        }

        /* renamed from: e, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Badge)) {
                return false;
            }
            Badge badge = (Badge) other;
            return Intrinsics.m123810e(this.__typename, badge.__typename) && Intrinsics.m123810e(this.accessibility, badge.accessibility) && Intrinsics.m123810e(this.egdsElementId, badge.egdsElementId) && Intrinsics.m123810e(this.size, badge.size) && Intrinsics.m123810e(this.text, badge.text) && Intrinsics.m123810e(this.theme, badge.theme) && Intrinsics.m123810e(this.graphic, badge.graphic);
        }

        /* renamed from: f, reason: from getter */
        public final String getTheme() {
            return this.theme;
        }

        @NotNull
        /* renamed from: g, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            String str = this.accessibility;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.egdsElementId;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.size;
            int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.text;
            int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.theme;
            int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
            Graphic graphic = this.graphic;
            return iHashCode6 + (graphic != null ? graphic.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Badge(__typename=" + this.__typename + ", accessibility=" + this.accessibility + ", egdsElementId=" + this.egdsElementId + ", size=" + this.size + ", text=" + this.text + ", theme=" + this.theme + ", graphic=" + this.graphic + ")";
        }
    }

    /* compiled from: CheckoutPriceLineBadge.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0016\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lui/e$b;", "", "", "__typename", "Lrx/d0;", "aPIIcon", "Lke/n2;", "mark", "<init>", "(Ljava/lang/String;Lrx/d0;Lke/n2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lrx/d0;", "()Lrx/d0;", "Lke/n2;", "()Lke/n2;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ui.e$b, reason: from toString */
    public static final /* data */ class Graphic {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final APIIcon aPIIcon;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final Mark mark;

        public Graphic(@NotNull String __typename, APIIcon aPIIcon, Mark mark) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.aPIIcon = aPIIcon;
            this.mark = mark;
        }

        /* renamed from: a, reason: from getter */
        public final APIIcon getAPIIcon() {
            return this.aPIIcon;
        }

        /* renamed from: b, reason: from getter */
        public final Mark getMark() {
            return this.mark;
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
            if (!(other instanceof Graphic)) {
                return false;
            }
            Graphic graphic = (Graphic) other;
            return Intrinsics.m123810e(this.__typename, graphic.__typename) && Intrinsics.m123810e(this.aPIIcon, graphic.aPIIcon) && Intrinsics.m123810e(this.mark, graphic.mark);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            APIIcon aPIIcon = this.aPIIcon;
            int iHashCode2 = (iHashCode + (aPIIcon == null ? 0 : aPIIcon.hashCode())) * 31;
            Mark mark = this.mark;
            return iHashCode2 + (mark != null ? mark.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Graphic(__typename=" + this.__typename + ", aPIIcon=" + this.aPIIcon + ", mark=" + this.mark + ")";
        }
    }

    /* compiled from: CheckoutPriceLineBadge.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lui/e$c;", "", "", "__typename", "Lge/d5;", "egdsLoyaltyBadge", "<init>", "(Ljava/lang/String;Lge/d5;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/d5;", "()Lge/d5;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ui.e$c, reason: from toString */
    public static final /* data */ class LoyaltyBadge {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsLoyaltyBadge egdsLoyaltyBadge;

        public LoyaltyBadge(@NotNull String __typename, @NotNull EgdsLoyaltyBadge egdsLoyaltyBadge) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsLoyaltyBadge, "egdsLoyaltyBadge");
            this.__typename = __typename;
            this.egdsLoyaltyBadge = egdsLoyaltyBadge;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsLoyaltyBadge getEgdsLoyaltyBadge() {
            return this.egdsLoyaltyBadge;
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
            if (!(other instanceof LoyaltyBadge)) {
                return false;
            }
            LoyaltyBadge loyaltyBadge = (LoyaltyBadge) other;
            return Intrinsics.m123810e(this.__typename, loyaltyBadge.__typename) && Intrinsics.m123810e(this.egdsLoyaltyBadge, loyaltyBadge.egdsLoyaltyBadge);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsLoyaltyBadge.hashCode();
        }

        @NotNull
        public String toString() {
            return "LoyaltyBadge(__typename=" + this.__typename + ", egdsLoyaltyBadge=" + this.egdsLoyaltyBadge + ")";
        }
    }

    public CheckoutPriceLineBadge(Badge badge, LoyaltyBadge loyaltyBadge) {
        this.badge = badge;
        this.loyaltyBadge = loyaltyBadge;
    }

    /* renamed from: a, reason: from getter */
    public final Badge getBadge() {
        return this.badge;
    }

    /* renamed from: b, reason: from getter */
    public final LoyaltyBadge getLoyaltyBadge() {
        return this.loyaltyBadge;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CheckoutPriceLineBadge)) {
            return false;
        }
        CheckoutPriceLineBadge checkoutPriceLineBadge = (CheckoutPriceLineBadge) other;
        return Intrinsics.m123810e(this.badge, checkoutPriceLineBadge.badge) && Intrinsics.m123810e(this.loyaltyBadge, checkoutPriceLineBadge.loyaltyBadge);
    }

    public int hashCode() {
        Badge badge = this.badge;
        int iHashCode = (badge == null ? 0 : badge.hashCode()) * 31;
        LoyaltyBadge loyaltyBadge = this.loyaltyBadge;
        return iHashCode + (loyaltyBadge != null ? loyaltyBadge.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CheckoutPriceLineBadge(badge=" + this.badge + ", loyaltyBadge=" + this.loyaltyBadge + ")";
    }
}
