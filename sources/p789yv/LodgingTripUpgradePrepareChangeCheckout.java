package p789yv;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: LodgingTripUpgradePrepareChangeCheckout.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001:\u0003\u001a\u001e\u0017B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\fR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006 "}, m122960d2 = {"Lyv/s;", "Lma/m0;", "", "tripId", "", "Lyv/s$b;", UrlParamsAndKeys.optionsParam, "Lyv/s$a;", "lodgingInput", "<init>", "(Ljava/lang/String;Ljava/util/List;Lyv/s$a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", "Ljava/util/List;", "b", "()Ljava/util/List;", PhoneLaunchActivity.TAG, "Lyv/s$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lyv/s$a;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: yv.s, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class LodgingTripUpgradePrepareChangeCheckout implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String tripId;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Option> options;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final LodgingInput lodgingInput;

    /* compiled from: LodgingTripUpgradePrepareChangeCheckout.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0012\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lyv/s$a;", "", "", CancelUrlParams.orderNumber, CancelUrlParams.orderLineGuid, "Lyv/s$c;", "propertyNaturalKey", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lyv/s$c;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lyv/s$c;", "()Lyv/s$c;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: yv.s$a, reason: from toString */
    public static final /* data */ class LodgingInput {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String orderNumber;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String orderLineGuid;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final PropertyNaturalKey propertyNaturalKey;

        public LodgingInput(@NotNull String orderNumber, @NotNull String orderLineGuid, @NotNull PropertyNaturalKey propertyNaturalKey) {
            Intrinsics.checkNotNullParameter(orderNumber, "orderNumber");
            Intrinsics.checkNotNullParameter(orderLineGuid, "orderLineGuid");
            Intrinsics.checkNotNullParameter(propertyNaturalKey, "propertyNaturalKey");
            this.orderNumber = orderNumber;
            this.orderLineGuid = orderLineGuid;
            this.propertyNaturalKey = propertyNaturalKey;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getOrderLineGuid() {
            return this.orderLineGuid;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getOrderNumber() {
            return this.orderNumber;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final PropertyNaturalKey getPropertyNaturalKey() {
            return this.propertyNaturalKey;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LodgingInput)) {
                return false;
            }
            LodgingInput lodgingInput = (LodgingInput) other;
            return Intrinsics.m123810e(this.orderNumber, lodgingInput.orderNumber) && Intrinsics.m123810e(this.orderLineGuid, lodgingInput.orderLineGuid) && Intrinsics.m123810e(this.propertyNaturalKey, lodgingInput.propertyNaturalKey);
        }

        public int hashCode() {
            return (((this.orderNumber.hashCode() * 31) + this.orderLineGuid.hashCode()) * 31) + this.propertyNaturalKey.hashCode();
        }

        @NotNull
        public String toString() {
            return "LodgingInput(orderNumber=" + this.orderNumber + ", orderLineGuid=" + this.orderLineGuid + ", propertyNaturalKey=" + this.propertyNaturalKey + ")";
        }
    }

    /* compiled from: LodgingTripUpgradePrepareChangeCheckout.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lyv/s$b;", "", "", "type", "value", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: yv.s$b, reason: from toString */
    public static final /* data */ class Option {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String type;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String value;

        public Option(@NotNull String type, @NotNull String value) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(value, "value");
            this.type = type;
            this.value = value;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getType() {
            return this.type;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getValue() {
            return this.value;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Option)) {
                return false;
            }
            Option option = (Option) other;
            return Intrinsics.m123810e(this.type, option.type) && Intrinsics.m123810e(this.value, option.value);
        }

        public int hashCode() {
            return (this.type.hashCode() * 31) + this.value.hashCode();
        }

        @NotNull
        public String toString() {
            return "Option(type=" + this.type + ", value=" + this.value + ")";
        }
    }

    /* compiled from: LodgingTripUpgradePrepareChangeCheckout.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lyv/s$c;", "", "", "__typename", "Lxw/y2;", "propertyNaturalKey", "<init>", "(Ljava/lang/String;Lxw/y2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lxw/y2;", "()Lxw/y2;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: yv.s$c, reason: from toString */
    public static final /* data */ class PropertyNaturalKey {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final p755xw.PropertyNaturalKey propertyNaturalKey;

        public PropertyNaturalKey(@NotNull String __typename, @NotNull p755xw.PropertyNaturalKey propertyNaturalKey) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(propertyNaturalKey, "propertyNaturalKey");
            this.__typename = __typename;
            this.propertyNaturalKey = propertyNaturalKey;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final p755xw.PropertyNaturalKey getPropertyNaturalKey() {
            return this.propertyNaturalKey;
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
            return Intrinsics.m123810e(this.__typename, propertyNaturalKey.__typename) && Intrinsics.m123810e(this.propertyNaturalKey, propertyNaturalKey.propertyNaturalKey);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.propertyNaturalKey.hashCode();
        }

        @NotNull
        public String toString() {
            return "PropertyNaturalKey(__typename=" + this.__typename + ", propertyNaturalKey=" + this.propertyNaturalKey + ")";
        }
    }

    public LodgingTripUpgradePrepareChangeCheckout(@NotNull String tripId, @NotNull List<Option> options, @NotNull LodgingInput lodgingInput) {
        Intrinsics.checkNotNullParameter(tripId, "tripId");
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(lodgingInput, "lodgingInput");
        this.tripId = tripId;
        this.options = options;
        this.lodgingInput = lodgingInput;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final LodgingInput getLodgingInput() {
        return this.lodgingInput;
    }

    @NotNull
    /* renamed from: b */
    public final List<Option> m270498b() {
        return this.options;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getTripId() {
        return this.tripId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LodgingTripUpgradePrepareChangeCheckout)) {
            return false;
        }
        LodgingTripUpgradePrepareChangeCheckout lodgingTripUpgradePrepareChangeCheckout = (LodgingTripUpgradePrepareChangeCheckout) other;
        return Intrinsics.m123810e(this.tripId, lodgingTripUpgradePrepareChangeCheckout.tripId) && Intrinsics.m123810e(this.options, lodgingTripUpgradePrepareChangeCheckout.options) && Intrinsics.m123810e(this.lodgingInput, lodgingTripUpgradePrepareChangeCheckout.lodgingInput);
    }

    public int hashCode() {
        return (((this.tripId.hashCode() * 31) + this.options.hashCode()) * 31) + this.lodgingInput.hashCode();
    }

    @NotNull
    public String toString() {
        return "LodgingTripUpgradePrepareChangeCheckout(tripId=" + this.tripId + ", options=" + this.options + ", lodgingInput=" + this.lodgingInput + ")";
    }
}
