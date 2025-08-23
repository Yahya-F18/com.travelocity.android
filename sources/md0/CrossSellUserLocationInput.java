package md0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.libraries.places.api.model.PlaceTypes;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CrossSellUserLocationInput.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u0004R\u0017\u0010\u0010\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\r\u001a\u0004\b\u000f\u0010\u0004R\u0017\u0010\u0012\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\r\u001a\u0004\b\u0011\u0010\u0004R\u0017\u0010\u0014\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\r\u001a\u0004\b\u0013\u0010\u0004¨\u0006\u0015"}, m122960d2 = {"Lmd0/cb0;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "city", "b", PlaceTypes.CONTINENT, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "country", "d", "region", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.cb0, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class CrossSellUserLocationInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String city;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String continent;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String country;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String region;

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getCity() {
        return this.city;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getContinent() {
        return this.continent;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getCountry() {
        return this.country;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getRegion() {
        return this.region;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CrossSellUserLocationInput)) {
            return false;
        }
        CrossSellUserLocationInput crossSellUserLocationInput = (CrossSellUserLocationInput) other;
        return Intrinsics.m123810e(this.city, crossSellUserLocationInput.city) && Intrinsics.m123810e(this.continent, crossSellUserLocationInput.continent) && Intrinsics.m123810e(this.country, crossSellUserLocationInput.country) && Intrinsics.m123810e(this.region, crossSellUserLocationInput.region);
    }

    public int hashCode() {
        return (((((this.city.hashCode() * 31) + this.continent.hashCode()) * 31) + this.country.hashCode()) * 31) + this.region.hashCode();
    }

    @NotNull
    public String toString() {
        return "CrossSellUserLocationInput(city=" + this.city + ", continent=" + this.continent + ", country=" + this.country + ", region=" + this.region + ")";
    }
}
