package md0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: PrimaryFlightCriteriaInput.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B=\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0002\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u001f\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001dR\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0019\u001a\u0004\b\u001e\u0010\u001aR\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001f\u0010!¨\u0006\""}, m122960d2 = {"Lmd0/dw2;", "", "", "Lmd0/j51;", "journeyCriterias", "Lma/w0;", "Lmd0/v91;", "searchPreferences", "Lmd0/dp3;", "travelers", "Lmd0/ud1;", "tripType", "<init>", "(Ljava/util/List;Lma/w0;Ljava/util/List;Lmd0/ud1;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "b", "Lma/w0;", "()Lma/w0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "Lmd0/ud1;", "()Lmd0/ud1;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.dw2, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class PrimaryFlightCriteriaInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<FlightsJourneyCriteriaInput> journeyCriterias;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<FlightsSearchPreferencesInput> searchPreferences;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<TravelerDetailsInput> travelers;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final ud1 tripType;

    public PrimaryFlightCriteriaInput(@NotNull List<FlightsJourneyCriteriaInput> journeyCriterias, @NotNull AbstractC46506w0<FlightsSearchPreferencesInput> searchPreferences, @NotNull List<TravelerDetailsInput> travelers, @NotNull ud1 tripType) {
        Intrinsics.checkNotNullParameter(journeyCriterias, "journeyCriterias");
        Intrinsics.checkNotNullParameter(searchPreferences, "searchPreferences");
        Intrinsics.checkNotNullParameter(travelers, "travelers");
        Intrinsics.checkNotNullParameter(tripType, "tripType");
        this.journeyCriterias = journeyCriterias;
        this.searchPreferences = searchPreferences;
        this.travelers = travelers;
        this.tripType = tripType;
    }

    @NotNull
    /* renamed from: a */
    public final List<FlightsJourneyCriteriaInput> m149097a() {
        return this.journeyCriterias;
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<FlightsSearchPreferencesInput> m149098b() {
        return this.searchPreferences;
    }

    @NotNull
    /* renamed from: c */
    public final List<TravelerDetailsInput> m149099c() {
        return this.travelers;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final ud1 getTripType() {
        return this.tripType;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PrimaryFlightCriteriaInput)) {
            return false;
        }
        PrimaryFlightCriteriaInput primaryFlightCriteriaInput = (PrimaryFlightCriteriaInput) other;
        return Intrinsics.m123810e(this.journeyCriterias, primaryFlightCriteriaInput.journeyCriterias) && Intrinsics.m123810e(this.searchPreferences, primaryFlightCriteriaInput.searchPreferences) && Intrinsics.m123810e(this.travelers, primaryFlightCriteriaInput.travelers) && this.tripType == primaryFlightCriteriaInput.tripType;
    }

    public int hashCode() {
        return (((((this.journeyCriterias.hashCode() * 31) + this.searchPreferences.hashCode()) * 31) + this.travelers.hashCode()) * 31) + this.tripType.hashCode();
    }

    @NotNull
    public String toString() {
        return "PrimaryFlightCriteriaInput(journeyCriterias=" + this.journeyCriterias + ", searchPreferences=" + this.searchPreferences + ", travelers=" + this.travelers + ", tripType=" + this.tripType + ")";
    }

    public /* synthetic */ PrimaryFlightCriteriaInput(List list, AbstractC46506w0 abstractC46506w0, List list2, ud1 ud1Var, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, (i14 & 2) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, list2, ud1Var);
    }
}
