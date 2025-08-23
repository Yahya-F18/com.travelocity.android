package com.expedia.bookings.sdui.lodgingupgrades;

import android.view.View;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import md0.LodgingPrepareChangeCheckoutInput;
import md0.PrepareChangeCheckoutOptionInput;
import org.jetbrains.annotations.NotNull;

/* compiled from: LodgingUpgradesAction.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0014\u0010\t\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00070\u0006\u0012\u000e\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0006¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u001e\u0010\u0012\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00070\u0006HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0018\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0006HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0013JN\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0016\b\u0002\u0010\t\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00070\u00062\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0006HÆ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0011J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010 \u001a\u0004\b!\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\"\u001a\u0004\b#\u0010\u0011R%\u0010\t\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00070\u00068\u0006¢\u0006\f\n\u0004\b\t\u0010$\u001a\u0004\b%\u0010\u0013R\u001f\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00068\u0006¢\u0006\f\n\u0004\b\u000b\u0010$\u001a\u0004\b&\u0010\u0013¨\u0006'"}, m122960d2 = {"Lcom/expedia/bookings/sdui/lodgingupgrades/LodgingBreakfastUpgradeAction;", "Lcom/expedia/bookings/sdui/lodgingupgrades/LodgingUpgradesAction;", "Landroid/view/View;", "view", "", "tripId", "Lma/w0;", "", "Lmd0/es2;", UrlParamsAndKeys.optionsParam, "Lmd0/i22;", "lodgingInput", "<init>", "(Landroid/view/View;Ljava/lang/String;Lma/w0;Lma/w0;)V", "component1", "()Landroid/view/View;", "component2", "()Ljava/lang/String;", "component3", "()Lma/w0;", "component4", "copy", "(Landroid/view/View;Ljava/lang/String;Lma/w0;Lma/w0;)Lcom/expedia/bookings/sdui/lodgingupgrades/LodgingBreakfastUpgradeAction;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Landroid/view/View;", "getView", "Ljava/lang/String;", "getTripId", "Lma/w0;", "getOptions", "getLodgingInput", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class LodgingBreakfastUpgradeAction implements LodgingUpgradesAction {
    public static final int $stable = 8;

    @NotNull
    private final AbstractC46506w0<LodgingPrepareChangeCheckoutInput> lodgingInput;

    @NotNull
    private final AbstractC46506w0<List<PrepareChangeCheckoutOptionInput>> options;

    @NotNull
    private final String tripId;

    @NotNull
    private final View view;

    /* JADX WARN: Multi-variable type inference failed */
    public LodgingBreakfastUpgradeAction(@NotNull View view, @NotNull String tripId, @NotNull AbstractC46506w0<? extends List<PrepareChangeCheckoutOptionInput>> options, @NotNull AbstractC46506w0<LodgingPrepareChangeCheckoutInput> lodgingInput) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(tripId, "tripId");
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(lodgingInput, "lodgingInput");
        this.view = view;
        this.tripId = tripId;
        this.options = options;
        this.lodgingInput = lodgingInput;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LodgingBreakfastUpgradeAction copy$default(LodgingBreakfastUpgradeAction lodgingBreakfastUpgradeAction, View view, String str, AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            view = lodgingBreakfastUpgradeAction.view;
        }
        if ((i14 & 2) != 0) {
            str = lodgingBreakfastUpgradeAction.tripId;
        }
        if ((i14 & 4) != 0) {
            abstractC46506w0 = lodgingBreakfastUpgradeAction.options;
        }
        if ((i14 & 8) != 0) {
            abstractC46506w02 = lodgingBreakfastUpgradeAction.lodgingInput;
        }
        return lodgingBreakfastUpgradeAction.copy(view, str, abstractC46506w0, abstractC46506w02);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final View getView() {
        return this.view;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getTripId() {
        return this.tripId;
    }

    @NotNull
    public final AbstractC46506w0<List<PrepareChangeCheckoutOptionInput>> component3() {
        return this.options;
    }

    @NotNull
    public final AbstractC46506w0<LodgingPrepareChangeCheckoutInput> component4() {
        return this.lodgingInput;
    }

    @NotNull
    public final LodgingBreakfastUpgradeAction copy(@NotNull View view, @NotNull String tripId, @NotNull AbstractC46506w0<? extends List<PrepareChangeCheckoutOptionInput>> options, @NotNull AbstractC46506w0<LodgingPrepareChangeCheckoutInput> lodgingInput) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(tripId, "tripId");
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(lodgingInput, "lodgingInput");
        return new LodgingBreakfastUpgradeAction(view, tripId, options, lodgingInput);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LodgingBreakfastUpgradeAction)) {
            return false;
        }
        LodgingBreakfastUpgradeAction lodgingBreakfastUpgradeAction = (LodgingBreakfastUpgradeAction) other;
        return Intrinsics.m123810e(this.view, lodgingBreakfastUpgradeAction.view) && Intrinsics.m123810e(this.tripId, lodgingBreakfastUpgradeAction.tripId) && Intrinsics.m123810e(this.options, lodgingBreakfastUpgradeAction.options) && Intrinsics.m123810e(this.lodgingInput, lodgingBreakfastUpgradeAction.lodgingInput);
    }

    @NotNull
    public final AbstractC46506w0<LodgingPrepareChangeCheckoutInput> getLodgingInput() {
        return this.lodgingInput;
    }

    @NotNull
    public final AbstractC46506w0<List<PrepareChangeCheckoutOptionInput>> getOptions() {
        return this.options;
    }

    @NotNull
    public final String getTripId() {
        return this.tripId;
    }

    @NotNull
    public final View getView() {
        return this.view;
    }

    public int hashCode() {
        return (((((this.view.hashCode() * 31) + this.tripId.hashCode()) * 31) + this.options.hashCode()) * 31) + this.lodgingInput.hashCode();
    }

    @NotNull
    public String toString() {
        return "LodgingBreakfastUpgradeAction(view=" + this.view + ", tripId=" + this.tripId + ", options=" + this.options + ", lodgingInput=" + this.lodgingInput + ")";
    }
}
