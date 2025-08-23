package re;

import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import sy.HotelOfferNaturalKey;
import sy.LodgingPrepareCheckoutAction;

/* compiled from: LodgingPrepareCheckout.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001:\u0003\u0015\u0019\u001bB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, m122960d2 = {"Lre/yy;", "Lma/m0;", "Lre/yy$b;", "checkoutButton", "Lre/yy$a;", "action", "<init>", "(Lre/yy$b;Lre/yy$a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lre/yy$b;", "b", "()Lre/yy$b;", "e", "Lre/yy$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lre/yy$a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "inquiry_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: re.yy, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class LodgingPrepareCheckout implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final CheckoutButton checkoutButton;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final Action action;

    /* compiled from: LodgingPrepareCheckout.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\fR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u001a\u001a\u0004\b\u0014\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Lre/yy$a;", "", "", "__typename", "", "Lre/yy$c;", "propertyNaturalKeys", "Lsy/b8;", "lodgingPrepareCheckoutAction", "<init>", "(Ljava/lang/String;Ljava/util/List;Lsy/b8;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Ljava/util/List;", "()Ljava/util/List;", "Lsy/b8;", "()Lsy/b8;", "inquiry_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.yy$a, reason: from toString */
    public static final /* data */ class Action {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<PropertyNaturalKey> propertyNaturalKeys;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final LodgingPrepareCheckoutAction lodgingPrepareCheckoutAction;

        public Action(@NotNull String __typename, @NotNull List<PropertyNaturalKey> propertyNaturalKeys, @NotNull LodgingPrepareCheckoutAction lodgingPrepareCheckoutAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(propertyNaturalKeys, "propertyNaturalKeys");
            Intrinsics.checkNotNullParameter(lodgingPrepareCheckoutAction, "lodgingPrepareCheckoutAction");
            this.__typename = __typename;
            this.propertyNaturalKeys = propertyNaturalKeys;
            this.lodgingPrepareCheckoutAction = lodgingPrepareCheckoutAction;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final LodgingPrepareCheckoutAction getLodgingPrepareCheckoutAction() {
            return this.lodgingPrepareCheckoutAction;
        }

        @NotNull
        /* renamed from: b */
        public final List<PropertyNaturalKey> m204082b() {
            return this.propertyNaturalKeys;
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
            if (!(other instanceof Action)) {
                return false;
            }
            Action action = (Action) other;
            return Intrinsics.m123810e(this.__typename, action.__typename) && Intrinsics.m123810e(this.propertyNaturalKeys, action.propertyNaturalKeys) && Intrinsics.m123810e(this.lodgingPrepareCheckoutAction, action.lodgingPrepareCheckoutAction);
        }

        public int hashCode() {
            return (((this.__typename.hashCode() * 31) + this.propertyNaturalKeys.hashCode()) * 31) + this.lodgingPrepareCheckoutAction.hashCode();
        }

        @NotNull
        public String toString() {
            return "Action(__typename=" + this.__typename + ", propertyNaturalKeys=" + this.propertyNaturalKeys + ", lodgingPrepareCheckoutAction=" + this.lodgingPrepareCheckoutAction + ")";
        }
    }

    /* compiled from: LodgingPrepareCheckout.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u000bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0016\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0012\u0010\u000bR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0017\u001a\u0004\b\u0015\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lre/yy$b;", "", "", "primary", "egdsElementId", Constants.HOTEL_FILTER_ACCESSIBILITY, "", "disabled", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "d", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Z", "()Z", "inquiry_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.yy$b, reason: from toString */
    public static final /* data */ class CheckoutButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String primary;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String egdsElementId;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String accessibility;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final boolean disabled;

        public CheckoutButton(String str, String str2, String str3, boolean z14) {
            this.primary = str;
            this.egdsElementId = str2;
            this.accessibility = str3;
            this.disabled = z14;
        }

        /* renamed from: a, reason: from getter */
        public final String getAccessibility() {
            return this.accessibility;
        }

        /* renamed from: b, reason: from getter */
        public final boolean getDisabled() {
            return this.disabled;
        }

        /* renamed from: c, reason: from getter */
        public final String getEgdsElementId() {
            return this.egdsElementId;
        }

        /* renamed from: d, reason: from getter */
        public final String getPrimary() {
            return this.primary;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CheckoutButton)) {
                return false;
            }
            CheckoutButton checkoutButton = (CheckoutButton) other;
            return Intrinsics.m123810e(this.primary, checkoutButton.primary) && Intrinsics.m123810e(this.egdsElementId, checkoutButton.egdsElementId) && Intrinsics.m123810e(this.accessibility, checkoutButton.accessibility) && this.disabled == checkoutButton.disabled;
        }

        public int hashCode() {
            String str = this.primary;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.egdsElementId;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.accessibility;
            return ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + Boolean.hashCode(this.disabled);
        }

        @NotNull
        public String toString() {
            return "CheckoutButton(primary=" + this.primary + ", egdsElementId=" + this.egdsElementId + ", accessibility=" + this.accessibility + ", disabled=" + this.disabled + ")";
        }
    }

    /* compiled from: LodgingPrepareCheckout.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/yy$c;", "", "", "__typename", "Lsy/p3;", "hotelOfferNaturalKey", "<init>", "(Ljava/lang/String;Lsy/p3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lsy/p3;", "()Lsy/p3;", "inquiry_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.yy$c, reason: from toString */
    public static final /* data */ class PropertyNaturalKey {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final HotelOfferNaturalKey hotelOfferNaturalKey;

        public PropertyNaturalKey(@NotNull String __typename, @NotNull HotelOfferNaturalKey hotelOfferNaturalKey) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(hotelOfferNaturalKey, "hotelOfferNaturalKey");
            this.__typename = __typename;
            this.hotelOfferNaturalKey = hotelOfferNaturalKey;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final HotelOfferNaturalKey getHotelOfferNaturalKey() {
            return this.hotelOfferNaturalKey;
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
            if (!(other instanceof PropertyNaturalKey)) {
                return false;
            }
            PropertyNaturalKey propertyNaturalKey = (PropertyNaturalKey) other;
            return Intrinsics.m123810e(this.__typename, propertyNaturalKey.__typename) && Intrinsics.m123810e(this.hotelOfferNaturalKey, propertyNaturalKey.hotelOfferNaturalKey);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.hotelOfferNaturalKey.hashCode();
        }

        @NotNull
        public String toString() {
            return "PropertyNaturalKey(__typename=" + this.__typename + ", hotelOfferNaturalKey=" + this.hotelOfferNaturalKey + ")";
        }
    }

    public LodgingPrepareCheckout(@NotNull CheckoutButton checkoutButton, @NotNull Action action) {
        Intrinsics.checkNotNullParameter(checkoutButton, "checkoutButton");
        Intrinsics.checkNotNullParameter(action, "action");
        this.checkoutButton = checkoutButton;
        this.action = action;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final Action getAction() {
        return this.action;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final CheckoutButton getCheckoutButton() {
        return this.checkoutButton;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LodgingPrepareCheckout)) {
            return false;
        }
        LodgingPrepareCheckout lodgingPrepareCheckout = (LodgingPrepareCheckout) other;
        return Intrinsics.m123810e(this.checkoutButton, lodgingPrepareCheckout.checkoutButton) && Intrinsics.m123810e(this.action, lodgingPrepareCheckout.action);
    }

    public int hashCode() {
        return (this.checkoutButton.hashCode() * 31) + this.action.hashCode();
    }

    @NotNull
    public String toString() {
        return "LodgingPrepareCheckout(checkoutButton=" + this.checkoutButton + ", action=" + this.action + ")";
    }
}
