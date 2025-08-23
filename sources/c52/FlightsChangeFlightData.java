package c52;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p415lq.FlightsAction;
import p517pq.ChangeFlightDialogFragment;

/* compiled from: FlightsJourneySummaryLoadedData.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lc52/c;", "", "Llq/p1;", "action", "Lpq/e;", "changeFlightDialog", "<init>", "(Llq/p1;Lpq/e;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Llq/p1;", "()Llq/p1;", "b", "Lpq/e;", "getChangeFlightDialog", "()Lpq/e;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: c52.c, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class FlightsChangeFlightData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final FlightsAction action;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final ChangeFlightDialogFragment changeFlightDialog;

    public FlightsChangeFlightData(FlightsAction flightsAction, ChangeFlightDialogFragment changeFlightDialogFragment) {
        this.action = flightsAction;
        this.changeFlightDialog = changeFlightDialogFragment;
    }

    /* renamed from: a, reason: from getter */
    public final FlightsAction getAction() {
        return this.action;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsChangeFlightData)) {
            return false;
        }
        FlightsChangeFlightData flightsChangeFlightData = (FlightsChangeFlightData) other;
        return Intrinsics.m123810e(this.action, flightsChangeFlightData.action) && Intrinsics.m123810e(this.changeFlightDialog, flightsChangeFlightData.changeFlightDialog);
    }

    public int hashCode() {
        FlightsAction flightsAction = this.action;
        int iHashCode = (flightsAction == null ? 0 : flightsAction.hashCode()) * 31;
        ChangeFlightDialogFragment changeFlightDialogFragment = this.changeFlightDialog;
        return iHashCode + (changeFlightDialogFragment != null ? changeFlightDialogFragment.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "FlightsChangeFlightData(action=" + this.action + ", changeFlightDialog=" + this.changeFlightDialog + ")";
    }
}
