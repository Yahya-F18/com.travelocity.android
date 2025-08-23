package zf2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.C41081x;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: GTInterceptUiState.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0081\b\u0018\u00002\u00020\u0001B#\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J,\u0010\b\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lzf2/q;", "", "", "Lzf2/a;", "airportList", "selectedAirport", "<init>", "(Ljava/util/Set;Lzf2/a;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/Set;Lzf2/a;)Lzf2/q;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/Set;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/util/Set;", "b", "Lzf2/a;", "d", "()Lzf2/a;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: zf2.q, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class GTInterceptUiState {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final Set<AirportInformation> airportList;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final AirportInformation selectedAirport;

    /* JADX WARN: Multi-variable type inference failed */
    public GTInterceptUiState() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public static /* synthetic */ GTInterceptUiState m273955b(GTInterceptUiState gTInterceptUiState, Set set, AirportInformation airportInformation, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            set = gTInterceptUiState.airportList;
        }
        if ((i14 & 2) != 0) {
            airportInformation = gTInterceptUiState.selectedAirport;
        }
        return gTInterceptUiState.m273956a(set, airportInformation);
    }

    @NotNull
    /* renamed from: a */
    public final GTInterceptUiState m273956a(@NotNull Set<AirportInformation> airportList, AirportInformation selectedAirport) {
        Intrinsics.checkNotNullParameter(airportList, "airportList");
        return new GTInterceptUiState(airportList, selectedAirport);
    }

    @NotNull
    /* renamed from: c */
    public final Set<AirportInformation> m273957c() {
        return this.airportList;
    }

    /* renamed from: d, reason: from getter */
    public final AirportInformation getSelectedAirport() {
        return this.selectedAirport;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GTInterceptUiState)) {
            return false;
        }
        GTInterceptUiState gTInterceptUiState = (GTInterceptUiState) other;
        return Intrinsics.m123810e(this.airportList, gTInterceptUiState.airportList) && Intrinsics.m123810e(this.selectedAirport, gTInterceptUiState.selectedAirport);
    }

    public int hashCode() {
        int iHashCode = this.airportList.hashCode() * 31;
        AirportInformation airportInformation = this.selectedAirport;
        return iHashCode + (airportInformation == null ? 0 : airportInformation.hashCode());
    }

    @NotNull
    public String toString() {
        return "GTInterceptUiState(airportList=" + this.airportList + ", selectedAirport=" + this.selectedAirport + ")";
    }

    public GTInterceptUiState(@NotNull Set<AirportInformation> airportList, AirportInformation airportInformation) {
        Intrinsics.checkNotNullParameter(airportList, "airportList");
        this.airportList = airportList;
        this.selectedAirport = airportInformation;
    }

    public /* synthetic */ GTInterceptUiState(Set set, AirportInformation airportInformation, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? C41081x.m123629e() : set, (i14 & 2) != 0 ? null : airportInformation);
    }
}
