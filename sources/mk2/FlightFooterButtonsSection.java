package mk2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p415lq.ChangeFlightDialog;
import p415lq.FlightsAction;

/* compiled from: FlightsCardData.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0015\u001a\u0004\b\u001d\u0010\u0017¨\u0006\u001e"}, m122960d2 = {"Lmk2/c;", "Ljava/io/Serializable;", "Llq/p1;", "changeFlight", "Llq/f;", "changeFlightDialog", "changeFare", "<init>", "(Llq/p1;Llq/f;Llq/p1;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Llq/p1;", "b", "()Llq/p1;", "e", "Llq/f;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Llq/f;", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mk2.c, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class FlightFooterButtonsSection implements Serializable {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final FlightsAction changeFlight;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final ChangeFlightDialog changeFlightDialog;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final FlightsAction changeFare;

    public FlightFooterButtonsSection(@NotNull FlightsAction changeFlight, ChangeFlightDialog changeFlightDialog, FlightsAction flightsAction) {
        Intrinsics.checkNotNullParameter(changeFlight, "changeFlight");
        this.changeFlight = changeFlight;
        this.changeFlightDialog = changeFlightDialog;
        this.changeFare = flightsAction;
    }

    /* renamed from: a, reason: from getter */
    public final FlightsAction getChangeFare() {
        return this.changeFare;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final FlightsAction getChangeFlight() {
        return this.changeFlight;
    }

    /* renamed from: c, reason: from getter */
    public final ChangeFlightDialog getChangeFlightDialog() {
        return this.changeFlightDialog;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightFooterButtonsSection)) {
            return false;
        }
        FlightFooterButtonsSection flightFooterButtonsSection = (FlightFooterButtonsSection) other;
        return Intrinsics.m123810e(this.changeFlight, flightFooterButtonsSection.changeFlight) && Intrinsics.m123810e(this.changeFlightDialog, flightFooterButtonsSection.changeFlightDialog) && Intrinsics.m123810e(this.changeFare, flightFooterButtonsSection.changeFare);
    }

    public int hashCode() {
        int iHashCode = this.changeFlight.hashCode() * 31;
        ChangeFlightDialog changeFlightDialog = this.changeFlightDialog;
        int iHashCode2 = (iHashCode + (changeFlightDialog == null ? 0 : changeFlightDialog.hashCode())) * 31;
        FlightsAction flightsAction = this.changeFare;
        return iHashCode2 + (flightsAction != null ? flightsAction.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "FlightFooterButtonsSection(changeFlight=" + this.changeFlight + ", changeFlightDialog=" + this.changeFlightDialog + ", changeFare=" + this.changeFare + ")";
    }
}
