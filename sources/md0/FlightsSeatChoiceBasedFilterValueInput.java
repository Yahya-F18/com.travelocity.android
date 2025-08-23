package md0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsSeatChoiceBasedFilterValueInput.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u001f\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000fR\u0017\u0010\u0015\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014¨\u0006\u0016"}, m122960d2 = {"Lmd0/qa1;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lma/w0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lma/w0;", "()Lma/w0;", "displayToast", "Lmd0/z83;", "b", "Lmd0/z83;", "()Lmd0/z83;", "seatChoice", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.qa1, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class FlightsSeatChoiceBasedFilterValueInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<Boolean> displayToast;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final z83 seatChoice;

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<Boolean> m156106a() {
        return this.displayToast;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final z83 getSeatChoice() {
        return this.seatChoice;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsSeatChoiceBasedFilterValueInput)) {
            return false;
        }
        FlightsSeatChoiceBasedFilterValueInput flightsSeatChoiceBasedFilterValueInput = (FlightsSeatChoiceBasedFilterValueInput) other;
        return Intrinsics.m123810e(this.displayToast, flightsSeatChoiceBasedFilterValueInput.displayToast) && this.seatChoice == flightsSeatChoiceBasedFilterValueInput.seatChoice;
    }

    public int hashCode() {
        return (this.displayToast.hashCode() * 31) + this.seatChoice.hashCode();
    }

    @NotNull
    public String toString() {
        return "FlightsSeatChoiceBasedFilterValueInput(displayToast=" + this.displayToast + ", seatChoice=" + this.seatChoice + ")";
    }
}
