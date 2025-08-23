package k42;

import c52.FlightsJourneySummaryHeadingData;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.FlightsDetailComponentsCriteriaInput;
import md0.FlightsDetailCriteriaInput;
import md0.InsuranceCriteriaInput;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightDetailsStepInputData.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001B_\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0002\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0002\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u001f\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001f\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u001d\u001a\u0004\b!\u0010\u001fR\u001f\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001d\u001a\u0004\b\"\u0010\u001fR\u001f\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t8\u0006¢\u0006\f\n\u0004\b!\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\"\u0010&\u001a\u0004\b\u001c\u0010'R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b$\u0010(\u001a\u0004\b \u0010)¨\u0006*"}, m122960d2 = {"Lk42/f;", "", "Lma/w0;", "Lmd0/v21;", "flightsDetailComponentsCriteria", "Lmd0/x21;", "flightsDetailCriteria", "Lmd0/hq1;", "insuranceCriteria", "", "Lc52/d;", "preloadedCache", "Lmd0/u40;", "contextInput", "Lk42/a;", "flightDetailsStepFlags", "<init>", "(Lma/w0;Lma/w0;Lma/w0;Ljava/util/List;Lmd0/u40;Lk42/a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lma/w0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lma/w0;", "b", "d", "e", "Ljava/util/List;", PhoneLaunchActivity.TAG, "()Ljava/util/List;", "Lmd0/u40;", "()Lmd0/u40;", "Lk42/a;", "()Lk42/a;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: k42.f, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class FlightInfoSiteDetailsStepInputParams {

    /* renamed from: g */
    public static final int f149615g = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<FlightsDetailComponentsCriteriaInput> flightsDetailComponentsCriteria;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<FlightsDetailCriteriaInput> flightsDetailCriteria;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<InsuranceCriteriaInput> insuranceCriteria;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<FlightsJourneySummaryHeadingData> preloadedCache;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput contextInput;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final FlightDetailsStepFlags flightDetailsStepFlags;

    public FlightInfoSiteDetailsStepInputParams(@NotNull AbstractC46506w0<FlightsDetailComponentsCriteriaInput> flightsDetailComponentsCriteria, @NotNull AbstractC46506w0<FlightsDetailCriteriaInput> flightsDetailCriteria, @NotNull AbstractC46506w0<InsuranceCriteriaInput> insuranceCriteria, @NotNull List<FlightsJourneySummaryHeadingData> preloadedCache, @NotNull ContextInput contextInput, @NotNull FlightDetailsStepFlags flightDetailsStepFlags) {
        Intrinsics.checkNotNullParameter(flightsDetailComponentsCriteria, "flightsDetailComponentsCriteria");
        Intrinsics.checkNotNullParameter(flightsDetailCriteria, "flightsDetailCriteria");
        Intrinsics.checkNotNullParameter(insuranceCriteria, "insuranceCriteria");
        Intrinsics.checkNotNullParameter(preloadedCache, "preloadedCache");
        Intrinsics.checkNotNullParameter(contextInput, "contextInput");
        Intrinsics.checkNotNullParameter(flightDetailsStepFlags, "flightDetailsStepFlags");
        this.flightsDetailComponentsCriteria = flightsDetailComponentsCriteria;
        this.flightsDetailCriteria = flightsDetailCriteria;
        this.insuranceCriteria = insuranceCriteria;
        this.preloadedCache = preloadedCache;
        this.contextInput = contextInput;
        this.flightDetailsStepFlags = flightDetailsStepFlags;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContextInput() {
        return this.contextInput;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final FlightDetailsStepFlags getFlightDetailsStepFlags() {
        return this.flightDetailsStepFlags;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<FlightsDetailComponentsCriteriaInput> m115665c() {
        return this.flightsDetailComponentsCriteria;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC46506w0<FlightsDetailCriteriaInput> m115666d() {
        return this.flightsDetailCriteria;
    }

    @NotNull
    /* renamed from: e */
    public final AbstractC46506w0<InsuranceCriteriaInput> m115667e() {
        return this.insuranceCriteria;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightInfoSiteDetailsStepInputParams)) {
            return false;
        }
        FlightInfoSiteDetailsStepInputParams flightInfoSiteDetailsStepInputParams = (FlightInfoSiteDetailsStepInputParams) other;
        return Intrinsics.m123810e(this.flightsDetailComponentsCriteria, flightInfoSiteDetailsStepInputParams.flightsDetailComponentsCriteria) && Intrinsics.m123810e(this.flightsDetailCriteria, flightInfoSiteDetailsStepInputParams.flightsDetailCriteria) && Intrinsics.m123810e(this.insuranceCriteria, flightInfoSiteDetailsStepInputParams.insuranceCriteria) && Intrinsics.m123810e(this.preloadedCache, flightInfoSiteDetailsStepInputParams.preloadedCache) && Intrinsics.m123810e(this.contextInput, flightInfoSiteDetailsStepInputParams.contextInput) && Intrinsics.m123810e(this.flightDetailsStepFlags, flightInfoSiteDetailsStepInputParams.flightDetailsStepFlags);
    }

    @NotNull
    /* renamed from: f */
    public final List<FlightsJourneySummaryHeadingData> m115668f() {
        return this.preloadedCache;
    }

    public int hashCode() {
        return (((((((((this.flightsDetailComponentsCriteria.hashCode() * 31) + this.flightsDetailCriteria.hashCode()) * 31) + this.insuranceCriteria.hashCode()) * 31) + this.preloadedCache.hashCode()) * 31) + this.contextInput.hashCode()) * 31) + this.flightDetailsStepFlags.hashCode();
    }

    @NotNull
    public String toString() {
        return "FlightInfoSiteDetailsStepInputParams(flightsDetailComponentsCriteria=" + this.flightsDetailComponentsCriteria + ", flightsDetailCriteria=" + this.flightsDetailCriteria + ", insuranceCriteria=" + this.insuranceCriteria + ", preloadedCache=" + this.preloadedCache + ", contextInput=" + this.contextInput + ", flightDetailsStepFlags=" + this.flightDetailsStepFlags + ")";
    }
}
