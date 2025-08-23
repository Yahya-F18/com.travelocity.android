package md0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsJourneyCriteriaInput.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001Bg\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0002\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0002\u0012\u0006\u0010\f\u001a\u00020\u0006\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u001f\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001bR\u0017\u0010\u0005\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u001eR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001f\u0010\u0011R\u001f\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u001a\u001a\u0004\b!\u0010\u001bR\u001f\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\u001a\u001a\u0004\b\"\u0010\u001bR\u0017\u0010\f\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b#\u0010 \u001a\u0004\b#\u0010\u0011R\u001f\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00028\u0006¢\u0006\f\n\u0004\b$\u0010\u001a\u001a\u0004\b$\u0010\u001b¨\u0006%"}, m122960d2 = {"Lmd0/j51;", "", "Lma/w0;", "Lmd0/fc0;", "arrivalDate", "departureDate", "", "destination", "Lmd0/jk;", "destinationAirportLocationType", "Lmd0/t11;", "flightsCabinClass", "origin", "originAirportLocationType", "<init>", "(Lma/w0;Lmd0/fc0;Ljava/lang/String;Lma/w0;Lma/w0;Ljava/lang/String;Lma/w0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lma/w0;", "()Lma/w0;", "b", "Lmd0/fc0;", "()Lmd0/fc0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/String;", "d", "e", PhoneLaunchActivity.TAG, "g", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.j51, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class FlightsJourneyCriteriaInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<DateInput> arrivalDate;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final DateInput departureDate;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String destination;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<EnumC48645jk> destinationAirportLocationType;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<t11> flightsCabinClass;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String origin;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<EnumC48645jk> originAirportLocationType;

    /* JADX WARN: Multi-variable type inference failed */
    public FlightsJourneyCriteriaInput(@NotNull AbstractC46506w0<DateInput> arrivalDate, @NotNull DateInput departureDate, @NotNull String destination, @NotNull AbstractC46506w0<? extends EnumC48645jk> destinationAirportLocationType, @NotNull AbstractC46506w0<? extends t11> flightsCabinClass, @NotNull String origin, @NotNull AbstractC46506w0<? extends EnumC48645jk> originAirportLocationType) {
        Intrinsics.checkNotNullParameter(arrivalDate, "arrivalDate");
        Intrinsics.checkNotNullParameter(departureDate, "departureDate");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(destinationAirportLocationType, "destinationAirportLocationType");
        Intrinsics.checkNotNullParameter(flightsCabinClass, "flightsCabinClass");
        Intrinsics.checkNotNullParameter(origin, "origin");
        Intrinsics.checkNotNullParameter(originAirportLocationType, "originAirportLocationType");
        this.arrivalDate = arrivalDate;
        this.departureDate = departureDate;
        this.destination = destination;
        this.destinationAirportLocationType = destinationAirportLocationType;
        this.flightsCabinClass = flightsCabinClass;
        this.origin = origin;
        this.originAirportLocationType = originAirportLocationType;
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<DateInput> m151980a() {
        return this.arrivalDate;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final DateInput getDepartureDate() {
        return this.departureDate;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getDestination() {
        return this.destination;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC46506w0<EnumC48645jk> m151983d() {
        return this.destinationAirportLocationType;
    }

    @NotNull
    /* renamed from: e */
    public final AbstractC46506w0<t11> m151984e() {
        return this.flightsCabinClass;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsJourneyCriteriaInput)) {
            return false;
        }
        FlightsJourneyCriteriaInput flightsJourneyCriteriaInput = (FlightsJourneyCriteriaInput) other;
        return Intrinsics.m123810e(this.arrivalDate, flightsJourneyCriteriaInput.arrivalDate) && Intrinsics.m123810e(this.departureDate, flightsJourneyCriteriaInput.departureDate) && Intrinsics.m123810e(this.destination, flightsJourneyCriteriaInput.destination) && Intrinsics.m123810e(this.destinationAirportLocationType, flightsJourneyCriteriaInput.destinationAirportLocationType) && Intrinsics.m123810e(this.flightsCabinClass, flightsJourneyCriteriaInput.flightsCabinClass) && Intrinsics.m123810e(this.origin, flightsJourneyCriteriaInput.origin) && Intrinsics.m123810e(this.originAirportLocationType, flightsJourneyCriteriaInput.originAirportLocationType);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final String getOrigin() {
        return this.origin;
    }

    @NotNull
    /* renamed from: g */
    public final AbstractC46506w0<EnumC48645jk> m151986g() {
        return this.originAirportLocationType;
    }

    public int hashCode() {
        return (((((((((((this.arrivalDate.hashCode() * 31) + this.departureDate.hashCode()) * 31) + this.destination.hashCode()) * 31) + this.destinationAirportLocationType.hashCode()) * 31) + this.flightsCabinClass.hashCode()) * 31) + this.origin.hashCode()) * 31) + this.originAirportLocationType.hashCode();
    }

    @NotNull
    public String toString() {
        return "FlightsJourneyCriteriaInput(arrivalDate=" + this.arrivalDate + ", departureDate=" + this.departureDate + ", destination=" + this.destination + ", destinationAirportLocationType=" + this.destinationAirportLocationType + ", flightsCabinClass=" + this.flightsCabinClass + ", origin=" + this.origin + ", originAirportLocationType=" + this.originAirportLocationType + ")";
    }

    public /* synthetic */ FlightsJourneyCriteriaInput(AbstractC46506w0 abstractC46506w0, DateInput dateInput, String str, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, String str2, AbstractC46506w0 abstractC46506w04, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, dateInput, str, (i14 & 8) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w02, (i14 & 16) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w03, str2, (i14 & 64) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w04);
    }
}
