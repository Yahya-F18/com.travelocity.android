package p60;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsUITripAISearchBarFailure.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lp60/e4;", "Lma/m0;", "", "showModule", "<init>", "(Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "d", "Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Z", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: p60.e4, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class TripsUITripAISearchBarFailure implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final boolean showModule;

    public TripsUITripAISearchBarFailure(boolean z14) {
        this.showModule = z14;
    }

    /* renamed from: a, reason: from getter */
    public final boolean getShowModule() {
        return this.showModule;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof TripsUITripAISearchBarFailure) && this.showModule == ((TripsUITripAISearchBarFailure) other).showModule;
    }

    public int hashCode() {
        return Boolean.hashCode(this.showModule);
    }

    @NotNull
    public String toString() {
        return "TripsUITripAISearchBarFailure(showModule=" + this.showModule + ")";
    }
}
