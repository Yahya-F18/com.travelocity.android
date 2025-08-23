package md0;

import com.expedia.cars.search.suggestion.CarSuggestionAdapterViewModel;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: MultiItemSearchContextInput.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001Ba\u0012\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0002\u0012\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00030\u0002\u0012\u0016\b\u0002\u0010\t\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0002¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R%\u0010\u0005\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR%\u0010\u0007\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0019\u001a\u0004\b\u001b\u0010\u001aR%\u0010\t\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0019\u001a\u0004\b\u001c\u0010\u001aR\u001f\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0019\u001a\u0004\b\u001d\u0010\u001a¨\u0006\u001e"}, m122960d2 = {"Lmd0/nd2;", "", "Lma/w0;", "", "Lmd0/fy;", CarSuggestionAdapterViewModel.LINE_OF_BUSINESS, "Lmd0/uy0;", "flights", "Lmd0/w23;", "properties", "Lmd0/ge3;", "secondary", "<init>", "(Lma/w0;Lma/w0;Lma/w0;Lma/w0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lma/w0;", "()Lma/w0;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.nd2, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class MultiItemSearchContextInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<CarSearchCriteriaInput>> cars;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<FlightSearchCriteriaInput>> flights;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<PropertySearchCriteriaInput>> properties;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<ShoppingSearchCriteriaInput> secondary;

    public MultiItemSearchContextInput() {
        this(null, null, null, null, 15, null);
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<List<CarSearchCriteriaInput>> m154350a() {
        return this.cars;
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<List<FlightSearchCriteriaInput>> m154351b() {
        return this.flights;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<List<PropertySearchCriteriaInput>> m154352c() {
        return this.properties;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC46506w0<ShoppingSearchCriteriaInput> m154353d() {
        return this.secondary;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MultiItemSearchContextInput)) {
            return false;
        }
        MultiItemSearchContextInput multiItemSearchContextInput = (MultiItemSearchContextInput) other;
        return Intrinsics.m123810e(this.cars, multiItemSearchContextInput.cars) && Intrinsics.m123810e(this.flights, multiItemSearchContextInput.flights) && Intrinsics.m123810e(this.properties, multiItemSearchContextInput.properties) && Intrinsics.m123810e(this.secondary, multiItemSearchContextInput.secondary);
    }

    public int hashCode() {
        return (((((this.cars.hashCode() * 31) + this.flights.hashCode()) * 31) + this.properties.hashCode()) * 31) + this.secondary.hashCode();
    }

    @NotNull
    public String toString() {
        return "MultiItemSearchContextInput(cars=" + this.cars + ", flights=" + this.flights + ", properties=" + this.properties + ", secondary=" + this.secondary + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MultiItemSearchContextInput(@NotNull AbstractC46506w0<? extends List<CarSearchCriteriaInput>> cars, @NotNull AbstractC46506w0<? extends List<FlightSearchCriteriaInput>> flights, @NotNull AbstractC46506w0<? extends List<PropertySearchCriteriaInput>> properties, @NotNull AbstractC46506w0<ShoppingSearchCriteriaInput> secondary) {
        Intrinsics.checkNotNullParameter(cars, "cars");
        Intrinsics.checkNotNullParameter(flights, "flights");
        Intrinsics.checkNotNullParameter(properties, "properties");
        Intrinsics.checkNotNullParameter(secondary, "secondary");
        this.cars = cars;
        this.flights = flights;
        this.properties = properties;
        this.secondary = secondary;
    }

    public /* synthetic */ MultiItemSearchContextInput(AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, AbstractC46506w0 abstractC46506w04, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, (i14 & 2) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w02, (i14 & 4) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w03, (i14 & 8) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w04);
    }
}
