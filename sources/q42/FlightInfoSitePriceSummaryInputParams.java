package q42;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.FlightsDetailComponentsCriteriaInput;
import md0.FlightsDetailCriteriaInput;
import md0.InsuranceCriteriaInput;
import md0.mc1;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightInfoSitePriceSummaryInputParams.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0087\b\u0018\u00002\u00020\u0001B_\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0002\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u001f\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001f\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u001d\u001a\u0004\b!\u0010\u001fR\u001f\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\u001d\u001a\u0004\b#\u0010\u001fR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b!\u0010$\u001a\u0004\b\"\u0010%R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b#\u0010&\u001a\u0004\b'\u0010(R\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,¨\u0006-"}, m122960d2 = {"Lq42/b;", "", "Lma/w0;", "Lmd0/v21;", "flightsDetailComponentsCriteria", "Lmd0/x21;", "flightsDetailCriteria", "Lmd0/hq1;", "insuranceCriteria", "Lmd0/mc1;", "currentStep", "Lmd0/u40;", "contextInput", "Lkotlin/Function0;", "", "errorCallback", "<init>", "(Lma/w0;Lma/w0;Lma/w0;Lmd0/mc1;Lmd0/u40;Lkotlin/jvm/functions/Function0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lma/w0;", "getFlightsDetailComponentsCriteria", "()Lma/w0;", "b", "d", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", "Lmd0/mc1;", "()Lmd0/mc1;", "Lmd0/u40;", "getContextInput", "()Lmd0/u40;", PhoneLaunchActivity.TAG, "Lkotlin/jvm/functions/Function0;", "getErrorCallback", "()Lkotlin/jvm/functions/Function0;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: q42.b, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class FlightInfoSitePriceSummaryInputParams {

    /* renamed from: g */
    public static final int f246261g = 8;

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
    public final mc1 currentStep;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput contextInput;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final Function0<Unit> errorCallback;

    public FlightInfoSitePriceSummaryInputParams(@NotNull AbstractC46506w0<FlightsDetailComponentsCriteriaInput> flightsDetailComponentsCriteria, @NotNull AbstractC46506w0<FlightsDetailCriteriaInput> flightsDetailCriteria, @NotNull AbstractC46506w0<InsuranceCriteriaInput> insuranceCriteria, @NotNull mc1 currentStep, @NotNull ContextInput contextInput, @NotNull Function0<Unit> errorCallback) {
        Intrinsics.checkNotNullParameter(flightsDetailComponentsCriteria, "flightsDetailComponentsCriteria");
        Intrinsics.checkNotNullParameter(flightsDetailCriteria, "flightsDetailCriteria");
        Intrinsics.checkNotNullParameter(insuranceCriteria, "insuranceCriteria");
        Intrinsics.checkNotNullParameter(currentStep, "currentStep");
        Intrinsics.checkNotNullParameter(contextInput, "contextInput");
        Intrinsics.checkNotNullParameter(errorCallback, "errorCallback");
        this.flightsDetailComponentsCriteria = flightsDetailComponentsCriteria;
        this.flightsDetailCriteria = flightsDetailCriteria;
        this.insuranceCriteria = insuranceCriteria;
        this.currentStep = currentStep;
        this.contextInput = contextInput;
        this.errorCallback = errorCallback;
    }

    /* renamed from: b */
    public static final Unit m193181b() {
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final mc1 getCurrentStep() {
        return this.currentStep;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC46506w0<FlightsDetailCriteriaInput> m193183d() {
        return this.flightsDetailCriteria;
    }

    @NotNull
    /* renamed from: e */
    public final AbstractC46506w0<InsuranceCriteriaInput> m193184e() {
        return this.insuranceCriteria;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightInfoSitePriceSummaryInputParams)) {
            return false;
        }
        FlightInfoSitePriceSummaryInputParams flightInfoSitePriceSummaryInputParams = (FlightInfoSitePriceSummaryInputParams) other;
        return Intrinsics.m123810e(this.flightsDetailComponentsCriteria, flightInfoSitePriceSummaryInputParams.flightsDetailComponentsCriteria) && Intrinsics.m123810e(this.flightsDetailCriteria, flightInfoSitePriceSummaryInputParams.flightsDetailCriteria) && Intrinsics.m123810e(this.insuranceCriteria, flightInfoSitePriceSummaryInputParams.insuranceCriteria) && this.currentStep == flightInfoSitePriceSummaryInputParams.currentStep && Intrinsics.m123810e(this.contextInput, flightInfoSitePriceSummaryInputParams.contextInput) && Intrinsics.m123810e(this.errorCallback, flightInfoSitePriceSummaryInputParams.errorCallback);
    }

    public int hashCode() {
        return (((((((((this.flightsDetailComponentsCriteria.hashCode() * 31) + this.flightsDetailCriteria.hashCode()) * 31) + this.insuranceCriteria.hashCode()) * 31) + this.currentStep.hashCode()) * 31) + this.contextInput.hashCode()) * 31) + this.errorCallback.hashCode();
    }

    @NotNull
    public String toString() {
        return "FlightInfoSitePriceSummaryInputParams(flightsDetailComponentsCriteria=" + this.flightsDetailComponentsCriteria + ", flightsDetailCriteria=" + this.flightsDetailCriteria + ", insuranceCriteria=" + this.insuranceCriteria + ", currentStep=" + this.currentStep + ", contextInput=" + this.contextInput + ", errorCallback=" + this.errorCallback + ")";
    }

    public /* synthetic */ FlightInfoSitePriceSummaryInputParams(AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, mc1 mc1Var, ContextInput contextInput, Function0 function0, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? AbstractC46506w0.INSTANCE.m146517a() : abstractC46506w0, (i14 & 2) != 0 ? AbstractC46506w0.INSTANCE.m146517a() : abstractC46506w02, (i14 & 4) != 0 ? AbstractC46506w0.INSTANCE.m146517a() : abstractC46506w03, (i14 & 8) != 0 ? mc1.f195658i : mc1Var, contextInput, (i14 & 32) != 0 ? new Function0() { // from class: q42.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FlightInfoSitePriceSummaryInputParams.m193181b();
            }
        } : function0);
    }
}
