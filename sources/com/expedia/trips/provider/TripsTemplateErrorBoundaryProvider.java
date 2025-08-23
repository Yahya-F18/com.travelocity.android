package com.expedia.trips.provider;

import com.expedia.bookings.data.template.TemplateComponent;
import com.expedia.cars.utils.CarsTestingTags;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsTemplateErrorBoundaryProvider.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bd\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012M\u0010\u0005\u001aI\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\f\u0012\u0015\u0012\u0013\u0018\u00010\r¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u00040\u0006¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003JP\u0010\u0016\u001aI\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\f\u0012\u0015\u0012\u0013\u0018\u00010\r¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u00040\u0006HÆ\u0003Jj\u0010\u0017\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032O\b\u0002\u0010\u0005\u001aI\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\f\u0012\u0015\u0012\u0013\u0018\u00010\r¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u00040\u0006HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00072\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u000bHÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012RX\u0010\u0005\u001aI\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\f\u0012\u0015\u0012\u0013\u0018\u00010\r¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u00040\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u001d"}, m122960d2 = {"Lcom/expedia/trips/provider/TripsTemplateErrorBoundaryProvider;", "", "resetErrorState", "Lkotlin/Function0;", "", "onError", "Lkotlin/Function3;", "", "Lkotlin/ParameterName;", "name", "required", "", "blockId", "Lcom/expedia/bookings/data/template/TemplateComponent;", CarsTestingTags.CHECKBOX_COMPONENT, "<init>", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;)V", "getResetErrorState", "()Lkotlin/jvm/functions/Function0;", "getOnError", "()Lkotlin/jvm/functions/Function3;", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final /* data */ class TripsTemplateErrorBoundaryProvider {
    public static final int $stable = 0;

    @NotNull
    private final Function3<Boolean, String, TemplateComponent, Unit> onError;

    @NotNull
    private final Function0<Unit> resetErrorState;

    /* JADX WARN: Multi-variable type inference failed */
    public TripsTemplateErrorBoundaryProvider(@NotNull Function0<Unit> resetErrorState, @NotNull Function3<? super Boolean, ? super String, ? super TemplateComponent, Unit> onError) {
        Intrinsics.checkNotNullParameter(resetErrorState, "resetErrorState");
        Intrinsics.checkNotNullParameter(onError, "onError");
        this.resetErrorState = resetErrorState;
        this.onError = onError;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TripsTemplateErrorBoundaryProvider copy$default(TripsTemplateErrorBoundaryProvider tripsTemplateErrorBoundaryProvider, Function0 function0, Function3 function3, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            function0 = tripsTemplateErrorBoundaryProvider.resetErrorState;
        }
        if ((i14 & 2) != 0) {
            function3 = tripsTemplateErrorBoundaryProvider.onError;
        }
        return tripsTemplateErrorBoundaryProvider.copy(function0, function3);
    }

    @NotNull
    public final Function0<Unit> component1() {
        return this.resetErrorState;
    }

    @NotNull
    public final Function3<Boolean, String, TemplateComponent, Unit> component2() {
        return this.onError;
    }

    @NotNull
    public final TripsTemplateErrorBoundaryProvider copy(@NotNull Function0<Unit> resetErrorState, @NotNull Function3<? super Boolean, ? super String, ? super TemplateComponent, Unit> onError) {
        Intrinsics.checkNotNullParameter(resetErrorState, "resetErrorState");
        Intrinsics.checkNotNullParameter(onError, "onError");
        return new TripsTemplateErrorBoundaryProvider(resetErrorState, onError);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsTemplateErrorBoundaryProvider)) {
            return false;
        }
        TripsTemplateErrorBoundaryProvider tripsTemplateErrorBoundaryProvider = (TripsTemplateErrorBoundaryProvider) other;
        return Intrinsics.m123810e(this.resetErrorState, tripsTemplateErrorBoundaryProvider.resetErrorState) && Intrinsics.m123810e(this.onError, tripsTemplateErrorBoundaryProvider.onError);
    }

    @NotNull
    public final Function3<Boolean, String, TemplateComponent, Unit> getOnError() {
        return this.onError;
    }

    @NotNull
    public final Function0<Unit> getResetErrorState() {
        return this.resetErrorState;
    }

    public int hashCode() {
        return (this.resetErrorState.hashCode() * 31) + this.onError.hashCode();
    }

    @NotNull
    public String toString() {
        return "TripsTemplateErrorBoundaryProvider(resetErrorState=" + this.resetErrorState + ", onError=" + this.onError + ")";
    }
}
