package md0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import io.ably.lib.transport.Defaults;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsSearchFilterValuesInput.kt */
@Metadata(m122959d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u001c\b\u0086\b\u0018\u00002\u00020\u0001B¥\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0002\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0002\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0002\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0002\u0012\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u0002\u0012\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u0002\u0012\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0002\u0012\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0002\u0012\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0002\u0012\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u0002\u0012\u0010\b\u0002\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u0002\u0012\u0010\b\u0002\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0002\u0012\u0010\b\u0002\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0002\u0012\u0010\b\u0002\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u0002\u0012\u0010\b\u0002\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\u0002\u0012\u0010\b\u0002\u0010\u001f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\u0002\u0012\u0010\b\u0002\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010 0\u0002\u0012\u0010\b\u0002\u0010#\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\"0\u0002\u0012\u0010\b\u0002\u0010$\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0002\u0012\u0010\b\u0002\u0010&\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010%0\u0002\u0012\u0010\b\u0002\u0010(\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010'0\u0002\u0012\u0010\b\u0002\u0010)\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0002¢\u0006\u0004\b*\u0010+J\u0010\u0010-\u001a\u00020,HÖ\u0001¢\u0006\u0004\b-\u0010.J\u0010\u00100\u001a\u00020/HÖ\u0001¢\u0006\u0004\b0\u00101J\u001a\u00104\u001a\u0002032\b\u00102\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b4\u00105R\u001f\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b6\u00108R\u001f\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00028\u0006¢\u0006\f\n\u0004\b9\u00107\u001a\u0004\b9\u00108R\u001f\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00028\u0006¢\u0006\f\n\u0004\b:\u00107\u001a\u0004\b:\u00108R\u001f\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00028\u0006¢\u0006\f\n\u0004\b;\u00107\u001a\u0004\b;\u00108R\u001f\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u00028\u0006¢\u0006\f\n\u0004\b<\u00107\u001a\u0004\b<\u00108R\u001f\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u00028\u0006¢\u0006\f\n\u0004\b=\u00107\u001a\u0004\b=\u00108R\u001f\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u00028\u0006¢\u0006\f\n\u0004\b>\u00107\u001a\u0004\b>\u00108R\u001f\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00028\u0006¢\u0006\f\n\u0004\b?\u00107\u001a\u0004\b?\u00108R\u001f\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00028\u0006¢\u0006\f\n\u0004\b@\u00107\u001a\u0004\b@\u00108R\u001f\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00028\u0006¢\u0006\f\n\u0004\bA\u00107\u001a\u0004\bA\u00108R\u001f\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u00028\u0006¢\u0006\f\n\u0004\bB\u00107\u001a\u0004\bB\u00108R\u001f\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u00028\u0006¢\u0006\f\n\u0004\bC\u00107\u001a\u0004\bC\u00108R\u001f\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00028\u0006¢\u0006\f\n\u0004\bD\u00107\u001a\u0004\bD\u00108R\u001f\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00028\u0006¢\u0006\f\n\u0004\bE\u00107\u001a\u0004\bE\u00108R\u001f\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u00028\u0006¢\u0006\f\n\u0004\bF\u00107\u001a\u0004\bF\u00108R\u001f\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\u00028\u0006¢\u0006\f\n\u0004\bG\u00107\u001a\u0004\bG\u00108R\u001f\u0010\u001f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\u00028\u0006¢\u0006\f\n\u0004\bH\u00107\u001a\u0004\bH\u00108R\u001f\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010 0\u00028\u0006¢\u0006\f\n\u0004\bI\u00107\u001a\u0004\bI\u00108R\u001f\u0010#\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\"0\u00028\u0006¢\u0006\f\n\u0004\bJ\u00107\u001a\u0004\bJ\u00108R\u001f\u0010$\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00028\u0006¢\u0006\f\n\u0004\bK\u00107\u001a\u0004\bK\u00108R\u001f\u0010&\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010%0\u00028\u0006¢\u0006\f\n\u0004\bL\u00107\u001a\u0004\bL\u00108R\u001f\u0010(\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010'0\u00028\u0006¢\u0006\f\n\u0004\bM\u00107\u001a\u0004\bM\u00108R\u001f\u0010)\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00028\u0006¢\u0006\f\n\u0004\bN\u00107\u001a\u0004\bN\u00108¨\u0006O"}, m122960d2 = {"Lmd0/r91;", "", "Lma/w0;", "Lmd0/tz0;", "additionalAmenityFilterValue", "Lmd0/xz0;", "arrivalAirportCodeFilterValue", "Lmd0/jd1;", "arrivalTimeFilterValue", "Lmd0/bc1;", "arrivalTimeSliderFilterValue", "Lmd0/w11;", "carryOnBagBasedFilterValue", "Lmd0/e21;", "checkedBagBasedFilterValue", "Lmd0/n21;", "creditEligibleFilterValue", "departureAirportCodeFilterValue", "departureTimeFilterValue", "departureTimeSliderFilterValue", "Lmd0/o31;", "durationFilterValue", "Lmd0/e41;", "flexibleChangePolicyBasedFilterValue", "layoverAirportCodeFilterValue", "layoverDurationFilterValue", "Lmd0/q71;", "noCancelFeeBasedFilterValue", "Lmd0/r71;", "noChangeFeeBasedFilterValue", "Lmd0/vc1;", "numOfStopFilterValue", "Lmd0/p81;", "preferredAirlineFilterValue", "Lmd0/u11;", "preferredCabinFilterValue", "priceFilterValue", "Lmd0/qa1;", "seatChoiceBasedFilterValue", "Lmd0/od1;", "travelAndBaggageBasedFilterValue", "travelTimeSliderFilterValue", "<init>", "(Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lma/w0;", "()Lma/w0;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "m", "n", "o", "p", "q", "r", "s", "t", "u", Defaults.ABLY_VERSION_PARAM, "w", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.r91, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class FlightsSearchFilterValuesInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<FlightsAdditionalAmenitiesFilterValueInput> additionalAmenityFilterValue;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<FlightsAirportCodeFilterValueInput> arrivalAirportCodeFilterValue;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<FlightsTimeBasedFilterValueInput> arrivalTimeFilterValue;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<FlightsSliderFilterValueInput> arrivalTimeSliderFilterValue;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<FlightsCarryOnBagBasedFilterValueInput> carryOnBagBasedFilterValue;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<FlightsCheckedBagBasedFilterValueInput> checkedBagBasedFilterValue;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<FlightsCreditEligibleFilterValueInput> creditEligibleFilterValue;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<FlightsAirportCodeFilterValueInput> departureAirportCodeFilterValue;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<FlightsTimeBasedFilterValueInput> departureTimeFilterValue;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<FlightsSliderFilterValueInput> departureTimeSliderFilterValue;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<FlightsDurationBasedFilterValueInput> durationFilterValue;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<FlightsFlexibleChangePolicyBasedFilterValueInput> flexibleChangePolicyBasedFilterValue;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<FlightsAirportCodeFilterValueInput> layoverAirportCodeFilterValue;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<FlightsSliderFilterValueInput> layoverDurationFilterValue;

    /* renamed from: o, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<FlightsNoCancelFeeBasedFilterValueInput> noCancelFeeBasedFilterValue;

    /* renamed from: p, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<FlightsNoChangeFeeBasedFilterValueInput> noChangeFeeBasedFilterValue;

    /* renamed from: q, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<FlightsStopBasedFilterValueInput> numOfStopFilterValue;

    /* renamed from: r, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<FlightsPreferredAirlineFilterValueInput> preferredAirlineFilterValue;

    /* renamed from: s, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<FlightsCabinClassFilterValueInput> preferredCabinFilterValue;

    /* renamed from: t, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<FlightsSliderFilterValueInput> priceFilterValue;

    /* renamed from: u, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<FlightsSeatChoiceBasedFilterValueInput> seatChoiceBasedFilterValue;

    /* renamed from: v, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<FlightsTravelAndBaggageBasedFilterValueInput> travelAndBaggageBasedFilterValue;

    /* renamed from: w, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<FlightsSliderFilterValueInput> travelTimeSliderFilterValue;

    public FlightsSearchFilterValuesInput() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 8388607, null);
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<FlightsAdditionalAmenitiesFilterValueInput> m156648a() {
        return this.additionalAmenityFilterValue;
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<FlightsAirportCodeFilterValueInput> m156649b() {
        return this.arrivalAirportCodeFilterValue;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<FlightsTimeBasedFilterValueInput> m156650c() {
        return this.arrivalTimeFilterValue;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC46506w0<FlightsSliderFilterValueInput> m156651d() {
        return this.arrivalTimeSliderFilterValue;
    }

    @NotNull
    /* renamed from: e */
    public final AbstractC46506w0<FlightsCarryOnBagBasedFilterValueInput> m156652e() {
        return this.carryOnBagBasedFilterValue;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsSearchFilterValuesInput)) {
            return false;
        }
        FlightsSearchFilterValuesInput flightsSearchFilterValuesInput = (FlightsSearchFilterValuesInput) other;
        return Intrinsics.m123810e(this.additionalAmenityFilterValue, flightsSearchFilterValuesInput.additionalAmenityFilterValue) && Intrinsics.m123810e(this.arrivalAirportCodeFilterValue, flightsSearchFilterValuesInput.arrivalAirportCodeFilterValue) && Intrinsics.m123810e(this.arrivalTimeFilterValue, flightsSearchFilterValuesInput.arrivalTimeFilterValue) && Intrinsics.m123810e(this.arrivalTimeSliderFilterValue, flightsSearchFilterValuesInput.arrivalTimeSliderFilterValue) && Intrinsics.m123810e(this.carryOnBagBasedFilterValue, flightsSearchFilterValuesInput.carryOnBagBasedFilterValue) && Intrinsics.m123810e(this.checkedBagBasedFilterValue, flightsSearchFilterValuesInput.checkedBagBasedFilterValue) && Intrinsics.m123810e(this.creditEligibleFilterValue, flightsSearchFilterValuesInput.creditEligibleFilterValue) && Intrinsics.m123810e(this.departureAirportCodeFilterValue, flightsSearchFilterValuesInput.departureAirportCodeFilterValue) && Intrinsics.m123810e(this.departureTimeFilterValue, flightsSearchFilterValuesInput.departureTimeFilterValue) && Intrinsics.m123810e(this.departureTimeSliderFilterValue, flightsSearchFilterValuesInput.departureTimeSliderFilterValue) && Intrinsics.m123810e(this.durationFilterValue, flightsSearchFilterValuesInput.durationFilterValue) && Intrinsics.m123810e(this.flexibleChangePolicyBasedFilterValue, flightsSearchFilterValuesInput.flexibleChangePolicyBasedFilterValue) && Intrinsics.m123810e(this.layoverAirportCodeFilterValue, flightsSearchFilterValuesInput.layoverAirportCodeFilterValue) && Intrinsics.m123810e(this.layoverDurationFilterValue, flightsSearchFilterValuesInput.layoverDurationFilterValue) && Intrinsics.m123810e(this.noCancelFeeBasedFilterValue, flightsSearchFilterValuesInput.noCancelFeeBasedFilterValue) && Intrinsics.m123810e(this.noChangeFeeBasedFilterValue, flightsSearchFilterValuesInput.noChangeFeeBasedFilterValue) && Intrinsics.m123810e(this.numOfStopFilterValue, flightsSearchFilterValuesInput.numOfStopFilterValue) && Intrinsics.m123810e(this.preferredAirlineFilterValue, flightsSearchFilterValuesInput.preferredAirlineFilterValue) && Intrinsics.m123810e(this.preferredCabinFilterValue, flightsSearchFilterValuesInput.preferredCabinFilterValue) && Intrinsics.m123810e(this.priceFilterValue, flightsSearchFilterValuesInput.priceFilterValue) && Intrinsics.m123810e(this.seatChoiceBasedFilterValue, flightsSearchFilterValuesInput.seatChoiceBasedFilterValue) && Intrinsics.m123810e(this.travelAndBaggageBasedFilterValue, flightsSearchFilterValuesInput.travelAndBaggageBasedFilterValue) && Intrinsics.m123810e(this.travelTimeSliderFilterValue, flightsSearchFilterValuesInput.travelTimeSliderFilterValue);
    }

    @NotNull
    /* renamed from: f */
    public final AbstractC46506w0<FlightsCheckedBagBasedFilterValueInput> m156653f() {
        return this.checkedBagBasedFilterValue;
    }

    @NotNull
    /* renamed from: g */
    public final AbstractC46506w0<FlightsCreditEligibleFilterValueInput> m156654g() {
        return this.creditEligibleFilterValue;
    }

    @NotNull
    /* renamed from: h */
    public final AbstractC46506w0<FlightsAirportCodeFilterValueInput> m156655h() {
        return this.departureAirportCodeFilterValue;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((((((((((((((this.additionalAmenityFilterValue.hashCode() * 31) + this.arrivalAirportCodeFilterValue.hashCode()) * 31) + this.arrivalTimeFilterValue.hashCode()) * 31) + this.arrivalTimeSliderFilterValue.hashCode()) * 31) + this.carryOnBagBasedFilterValue.hashCode()) * 31) + this.checkedBagBasedFilterValue.hashCode()) * 31) + this.creditEligibleFilterValue.hashCode()) * 31) + this.departureAirportCodeFilterValue.hashCode()) * 31) + this.departureTimeFilterValue.hashCode()) * 31) + this.departureTimeSliderFilterValue.hashCode()) * 31) + this.durationFilterValue.hashCode()) * 31) + this.flexibleChangePolicyBasedFilterValue.hashCode()) * 31) + this.layoverAirportCodeFilterValue.hashCode()) * 31) + this.layoverDurationFilterValue.hashCode()) * 31) + this.noCancelFeeBasedFilterValue.hashCode()) * 31) + this.noChangeFeeBasedFilterValue.hashCode()) * 31) + this.numOfStopFilterValue.hashCode()) * 31) + this.preferredAirlineFilterValue.hashCode()) * 31) + this.preferredCabinFilterValue.hashCode()) * 31) + this.priceFilterValue.hashCode()) * 31) + this.seatChoiceBasedFilterValue.hashCode()) * 31) + this.travelAndBaggageBasedFilterValue.hashCode()) * 31) + this.travelTimeSliderFilterValue.hashCode();
    }

    @NotNull
    /* renamed from: i */
    public final AbstractC46506w0<FlightsTimeBasedFilterValueInput> m156656i() {
        return this.departureTimeFilterValue;
    }

    @NotNull
    /* renamed from: j */
    public final AbstractC46506w0<FlightsSliderFilterValueInput> m156657j() {
        return this.departureTimeSliderFilterValue;
    }

    @NotNull
    /* renamed from: k */
    public final AbstractC46506w0<FlightsDurationBasedFilterValueInput> m156658k() {
        return this.durationFilterValue;
    }

    @NotNull
    /* renamed from: l */
    public final AbstractC46506w0<FlightsFlexibleChangePolicyBasedFilterValueInput> m156659l() {
        return this.flexibleChangePolicyBasedFilterValue;
    }

    @NotNull
    /* renamed from: m */
    public final AbstractC46506w0<FlightsAirportCodeFilterValueInput> m156660m() {
        return this.layoverAirportCodeFilterValue;
    }

    @NotNull
    /* renamed from: n */
    public final AbstractC46506w0<FlightsSliderFilterValueInput> m156661n() {
        return this.layoverDurationFilterValue;
    }

    @NotNull
    /* renamed from: o */
    public final AbstractC46506w0<FlightsNoCancelFeeBasedFilterValueInput> m156662o() {
        return this.noCancelFeeBasedFilterValue;
    }

    @NotNull
    /* renamed from: p */
    public final AbstractC46506w0<FlightsNoChangeFeeBasedFilterValueInput> m156663p() {
        return this.noChangeFeeBasedFilterValue;
    }

    @NotNull
    /* renamed from: q */
    public final AbstractC46506w0<FlightsStopBasedFilterValueInput> m156664q() {
        return this.numOfStopFilterValue;
    }

    @NotNull
    /* renamed from: r */
    public final AbstractC46506w0<FlightsPreferredAirlineFilterValueInput> m156665r() {
        return this.preferredAirlineFilterValue;
    }

    @NotNull
    /* renamed from: s */
    public final AbstractC46506w0<FlightsCabinClassFilterValueInput> m156666s() {
        return this.preferredCabinFilterValue;
    }

    @NotNull
    /* renamed from: t */
    public final AbstractC46506w0<FlightsSliderFilterValueInput> m156667t() {
        return this.priceFilterValue;
    }

    @NotNull
    public String toString() {
        return "FlightsSearchFilterValuesInput(additionalAmenityFilterValue=" + this.additionalAmenityFilterValue + ", arrivalAirportCodeFilterValue=" + this.arrivalAirportCodeFilterValue + ", arrivalTimeFilterValue=" + this.arrivalTimeFilterValue + ", arrivalTimeSliderFilterValue=" + this.arrivalTimeSliderFilterValue + ", carryOnBagBasedFilterValue=" + this.carryOnBagBasedFilterValue + ", checkedBagBasedFilterValue=" + this.checkedBagBasedFilterValue + ", creditEligibleFilterValue=" + this.creditEligibleFilterValue + ", departureAirportCodeFilterValue=" + this.departureAirportCodeFilterValue + ", departureTimeFilterValue=" + this.departureTimeFilterValue + ", departureTimeSliderFilterValue=" + this.departureTimeSliderFilterValue + ", durationFilterValue=" + this.durationFilterValue + ", flexibleChangePolicyBasedFilterValue=" + this.flexibleChangePolicyBasedFilterValue + ", layoverAirportCodeFilterValue=" + this.layoverAirportCodeFilterValue + ", layoverDurationFilterValue=" + this.layoverDurationFilterValue + ", noCancelFeeBasedFilterValue=" + this.noCancelFeeBasedFilterValue + ", noChangeFeeBasedFilterValue=" + this.noChangeFeeBasedFilterValue + ", numOfStopFilterValue=" + this.numOfStopFilterValue + ", preferredAirlineFilterValue=" + this.preferredAirlineFilterValue + ", preferredCabinFilterValue=" + this.preferredCabinFilterValue + ", priceFilterValue=" + this.priceFilterValue + ", seatChoiceBasedFilterValue=" + this.seatChoiceBasedFilterValue + ", travelAndBaggageBasedFilterValue=" + this.travelAndBaggageBasedFilterValue + ", travelTimeSliderFilterValue=" + this.travelTimeSliderFilterValue + ")";
    }

    @NotNull
    /* renamed from: u */
    public final AbstractC46506w0<FlightsSeatChoiceBasedFilterValueInput> m156668u() {
        return this.seatChoiceBasedFilterValue;
    }

    @NotNull
    /* renamed from: v */
    public final AbstractC46506w0<FlightsTravelAndBaggageBasedFilterValueInput> m156669v() {
        return this.travelAndBaggageBasedFilterValue;
    }

    @NotNull
    /* renamed from: w */
    public final AbstractC46506w0<FlightsSliderFilterValueInput> m156670w() {
        return this.travelTimeSliderFilterValue;
    }

    public FlightsSearchFilterValuesInput(@NotNull AbstractC46506w0<FlightsAdditionalAmenitiesFilterValueInput> additionalAmenityFilterValue, @NotNull AbstractC46506w0<FlightsAirportCodeFilterValueInput> arrivalAirportCodeFilterValue, @NotNull AbstractC46506w0<FlightsTimeBasedFilterValueInput> arrivalTimeFilterValue, @NotNull AbstractC46506w0<FlightsSliderFilterValueInput> arrivalTimeSliderFilterValue, @NotNull AbstractC46506w0<FlightsCarryOnBagBasedFilterValueInput> carryOnBagBasedFilterValue, @NotNull AbstractC46506w0<FlightsCheckedBagBasedFilterValueInput> checkedBagBasedFilterValue, @NotNull AbstractC46506w0<FlightsCreditEligibleFilterValueInput> creditEligibleFilterValue, @NotNull AbstractC46506w0<FlightsAirportCodeFilterValueInput> departureAirportCodeFilterValue, @NotNull AbstractC46506w0<FlightsTimeBasedFilterValueInput> departureTimeFilterValue, @NotNull AbstractC46506w0<FlightsSliderFilterValueInput> departureTimeSliderFilterValue, @NotNull AbstractC46506w0<FlightsDurationBasedFilterValueInput> durationFilterValue, @NotNull AbstractC46506w0<FlightsFlexibleChangePolicyBasedFilterValueInput> flexibleChangePolicyBasedFilterValue, @NotNull AbstractC46506w0<FlightsAirportCodeFilterValueInput> layoverAirportCodeFilterValue, @NotNull AbstractC46506w0<FlightsSliderFilterValueInput> layoverDurationFilterValue, @NotNull AbstractC46506w0<FlightsNoCancelFeeBasedFilterValueInput> noCancelFeeBasedFilterValue, @NotNull AbstractC46506w0<FlightsNoChangeFeeBasedFilterValueInput> noChangeFeeBasedFilterValue, @NotNull AbstractC46506w0<FlightsStopBasedFilterValueInput> numOfStopFilterValue, @NotNull AbstractC46506w0<FlightsPreferredAirlineFilterValueInput> preferredAirlineFilterValue, @NotNull AbstractC46506w0<FlightsCabinClassFilterValueInput> preferredCabinFilterValue, @NotNull AbstractC46506w0<FlightsSliderFilterValueInput> priceFilterValue, @NotNull AbstractC46506w0<FlightsSeatChoiceBasedFilterValueInput> seatChoiceBasedFilterValue, @NotNull AbstractC46506w0<FlightsTravelAndBaggageBasedFilterValueInput> travelAndBaggageBasedFilterValue, @NotNull AbstractC46506w0<FlightsSliderFilterValueInput> travelTimeSliderFilterValue) {
        Intrinsics.checkNotNullParameter(additionalAmenityFilterValue, "additionalAmenityFilterValue");
        Intrinsics.checkNotNullParameter(arrivalAirportCodeFilterValue, "arrivalAirportCodeFilterValue");
        Intrinsics.checkNotNullParameter(arrivalTimeFilterValue, "arrivalTimeFilterValue");
        Intrinsics.checkNotNullParameter(arrivalTimeSliderFilterValue, "arrivalTimeSliderFilterValue");
        Intrinsics.checkNotNullParameter(carryOnBagBasedFilterValue, "carryOnBagBasedFilterValue");
        Intrinsics.checkNotNullParameter(checkedBagBasedFilterValue, "checkedBagBasedFilterValue");
        Intrinsics.checkNotNullParameter(creditEligibleFilterValue, "creditEligibleFilterValue");
        Intrinsics.checkNotNullParameter(departureAirportCodeFilterValue, "departureAirportCodeFilterValue");
        Intrinsics.checkNotNullParameter(departureTimeFilterValue, "departureTimeFilterValue");
        Intrinsics.checkNotNullParameter(departureTimeSliderFilterValue, "departureTimeSliderFilterValue");
        Intrinsics.checkNotNullParameter(durationFilterValue, "durationFilterValue");
        Intrinsics.checkNotNullParameter(flexibleChangePolicyBasedFilterValue, "flexibleChangePolicyBasedFilterValue");
        Intrinsics.checkNotNullParameter(layoverAirportCodeFilterValue, "layoverAirportCodeFilterValue");
        Intrinsics.checkNotNullParameter(layoverDurationFilterValue, "layoverDurationFilterValue");
        Intrinsics.checkNotNullParameter(noCancelFeeBasedFilterValue, "noCancelFeeBasedFilterValue");
        Intrinsics.checkNotNullParameter(noChangeFeeBasedFilterValue, "noChangeFeeBasedFilterValue");
        Intrinsics.checkNotNullParameter(numOfStopFilterValue, "numOfStopFilterValue");
        Intrinsics.checkNotNullParameter(preferredAirlineFilterValue, "preferredAirlineFilterValue");
        Intrinsics.checkNotNullParameter(preferredCabinFilterValue, "preferredCabinFilterValue");
        Intrinsics.checkNotNullParameter(priceFilterValue, "priceFilterValue");
        Intrinsics.checkNotNullParameter(seatChoiceBasedFilterValue, "seatChoiceBasedFilterValue");
        Intrinsics.checkNotNullParameter(travelAndBaggageBasedFilterValue, "travelAndBaggageBasedFilterValue");
        Intrinsics.checkNotNullParameter(travelTimeSliderFilterValue, "travelTimeSliderFilterValue");
        this.additionalAmenityFilterValue = additionalAmenityFilterValue;
        this.arrivalAirportCodeFilterValue = arrivalAirportCodeFilterValue;
        this.arrivalTimeFilterValue = arrivalTimeFilterValue;
        this.arrivalTimeSliderFilterValue = arrivalTimeSliderFilterValue;
        this.carryOnBagBasedFilterValue = carryOnBagBasedFilterValue;
        this.checkedBagBasedFilterValue = checkedBagBasedFilterValue;
        this.creditEligibleFilterValue = creditEligibleFilterValue;
        this.departureAirportCodeFilterValue = departureAirportCodeFilterValue;
        this.departureTimeFilterValue = departureTimeFilterValue;
        this.departureTimeSliderFilterValue = departureTimeSliderFilterValue;
        this.durationFilterValue = durationFilterValue;
        this.flexibleChangePolicyBasedFilterValue = flexibleChangePolicyBasedFilterValue;
        this.layoverAirportCodeFilterValue = layoverAirportCodeFilterValue;
        this.layoverDurationFilterValue = layoverDurationFilterValue;
        this.noCancelFeeBasedFilterValue = noCancelFeeBasedFilterValue;
        this.noChangeFeeBasedFilterValue = noChangeFeeBasedFilterValue;
        this.numOfStopFilterValue = numOfStopFilterValue;
        this.preferredAirlineFilterValue = preferredAirlineFilterValue;
        this.preferredCabinFilterValue = preferredCabinFilterValue;
        this.priceFilterValue = priceFilterValue;
        this.seatChoiceBasedFilterValue = seatChoiceBasedFilterValue;
        this.travelAndBaggageBasedFilterValue = travelAndBaggageBasedFilterValue;
        this.travelTimeSliderFilterValue = travelTimeSliderFilterValue;
    }

    public /* synthetic */ FlightsSearchFilterValuesInput(AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, AbstractC46506w0 abstractC46506w04, AbstractC46506w0 abstractC46506w05, AbstractC46506w0 abstractC46506w06, AbstractC46506w0 abstractC46506w07, AbstractC46506w0 abstractC46506w08, AbstractC46506w0 abstractC46506w09, AbstractC46506w0 abstractC46506w010, AbstractC46506w0 abstractC46506w011, AbstractC46506w0 abstractC46506w012, AbstractC46506w0 abstractC46506w013, AbstractC46506w0 abstractC46506w014, AbstractC46506w0 abstractC46506w015, AbstractC46506w0 abstractC46506w016, AbstractC46506w0 abstractC46506w017, AbstractC46506w0 abstractC46506w018, AbstractC46506w0 abstractC46506w019, AbstractC46506w0 abstractC46506w020, AbstractC46506w0 abstractC46506w021, AbstractC46506w0 abstractC46506w022, AbstractC46506w0 abstractC46506w023, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, (i14 & 2) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w02, (i14 & 4) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w03, (i14 & 8) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w04, (i14 & 16) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w05, (i14 & 32) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w06, (i14 & 64) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w07, (i14 & 128) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w08, (i14 & 256) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w09, (i14 & 512) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w010, (i14 & 1024) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w011, (i14 & 2048) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w012, (i14 & 4096) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w013, (i14 & Segment.SIZE) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w014, (i14 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w015, (i14 & 32768) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w016, (i14 & 65536) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w017, (i14 & 131072) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w018, (i14 & 262144) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w019, (i14 & 524288) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w020, (i14 & Constants.DEFAULT_MAX_CACHE_SIZE) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w021, (i14 & 2097152) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w022, (i14 & 4194304) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w023);
    }
}
