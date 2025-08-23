package jp2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import n10.SearchLocationFragment;
import n10.TypeaheadInfoFragment;
import org.jetbrains.annotations.NotNull;

/* compiled from: TypeaheadConfigurationV4.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u001c\b\u0081\b\u0018\u00002\u00020\u0001B}\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\u0006\u0012\u0006\u0010\u000b\u001a\u00020\u0006\u0012\u0006\u0010\f\u001a\u00020\u0006\u0012\u0006\u0010\r\u001a\u00020\u0006\u0012\u0006\u0010\u000e\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0011\u001a\u00020\u0006\u0012\u0006\u0010\u0012\u001a\u00020\u0006\u0012\u0006\u0010\u0013\u001a\u00020\u0006¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001d\u001a\u00020\u00062\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b#\u0010%R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b!\u0010&\u001a\u0004\b'\u0010(R\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b'\u0010&\u001a\u0004\b)\u0010(R\u0017\u0010\t\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b*\u0010&\u001a\u0004\b+\u0010(R\u0017\u0010\n\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b,\u0010&\u001a\u0004\b-\u0010(R\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b.\u0010&\u001a\u0004\b\u000b\u0010(R\u0017\u0010\f\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b/\u0010&\u001a\u0004\b,\u0010(R\u0017\u0010\r\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b)\u0010&\u001a\u0004\b\r\u0010(R\u0017\u0010\u000e\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b-\u0010&\u001a\u0004\b*\u0010(R\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b+\u00100\u001a\u0004\b\u001f\u00101R\u0017\u0010\u0011\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b2\u0010&\u001a\u0004\b.\u0010(R\u0017\u0010\u0012\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b3\u0010&\u001a\u0004\b/\u0010(R\u0017\u0010\u0013\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b4\u0010&\u001a\u0004\b2\u0010(¨\u00065"}, m122960d2 = {"Ljp2/b;", "", "Ln10/e0;", "typeaheadInfoFragment", "Ln10/a0;", "searchLocation", "", "isAlternativeDestinationOn", "isFullDetailsRecentSearchesReformatOn", "isPopularDestinationsOn", "isHotelsLob", "isFlightsLob", "isCarsLob", "isExplorePlacesNearYouOn", "isBasicTravelerSelector", "", "debounce", "isDebounceOn", "isDeleteRecentSearchesOn", "isPopularFilterOn", "<init>", "(Ln10/e0;Ln10/a0;ZZZZZZZZJZZZ)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ln10/e0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ln10/e0;", "b", "Ln10/a0;", "()Ln10/a0;", "Z", "d", "()Z", "i", "e", "k", PhoneLaunchActivity.TAG, "j", "g", "h", "J", "()J", "l", "m", "n", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jp2.b, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class TypeaheadConfigurationV4 {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final TypeaheadInfoFragment typeaheadInfoFragment;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final SearchLocationFragment searchLocation;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final boolean isAlternativeDestinationOn;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final boolean isFullDetailsRecentSearchesReformatOn;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final boolean isPopularDestinationsOn;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final boolean isHotelsLob;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final boolean isFlightsLob;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final boolean isCarsLob;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final boolean isExplorePlacesNearYouOn;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final boolean isBasicTravelerSelector;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final long debounce;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final boolean isDebounceOn;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final boolean isDeleteRecentSearchesOn;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    public final boolean isPopularFilterOn;

    public TypeaheadConfigurationV4(@NotNull TypeaheadInfoFragment typeaheadInfoFragment, SearchLocationFragment searchLocationFragment, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, boolean z19, boolean z24, boolean z25, long j14, boolean z26, boolean z27, boolean z28) {
        Intrinsics.checkNotNullParameter(typeaheadInfoFragment, "typeaheadInfoFragment");
        this.typeaheadInfoFragment = typeaheadInfoFragment;
        this.searchLocation = searchLocationFragment;
        this.isAlternativeDestinationOn = z14;
        this.isFullDetailsRecentSearchesReformatOn = z15;
        this.isPopularDestinationsOn = z16;
        this.isHotelsLob = z17;
        this.isFlightsLob = z18;
        this.isCarsLob = z19;
        this.isExplorePlacesNearYouOn = z24;
        this.isBasicTravelerSelector = z25;
        this.debounce = j14;
        this.isDebounceOn = z26;
        this.isDeleteRecentSearchesOn = z27;
        this.isPopularFilterOn = z28;
    }

    /* renamed from: a, reason: from getter */
    public final long getDebounce() {
        return this.debounce;
    }

    /* renamed from: b, reason: from getter */
    public final SearchLocationFragment getSearchLocation() {
        return this.searchLocation;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final TypeaheadInfoFragment getTypeaheadInfoFragment() {
        return this.typeaheadInfoFragment;
    }

    /* renamed from: d, reason: from getter */
    public final boolean getIsAlternativeDestinationOn() {
        return this.isAlternativeDestinationOn;
    }

    /* renamed from: e, reason: from getter */
    public final boolean getIsBasicTravelerSelector() {
        return this.isBasicTravelerSelector;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TypeaheadConfigurationV4)) {
            return false;
        }
        TypeaheadConfigurationV4 typeaheadConfigurationV4 = (TypeaheadConfigurationV4) other;
        return Intrinsics.m123810e(this.typeaheadInfoFragment, typeaheadConfigurationV4.typeaheadInfoFragment) && Intrinsics.m123810e(this.searchLocation, typeaheadConfigurationV4.searchLocation) && this.isAlternativeDestinationOn == typeaheadConfigurationV4.isAlternativeDestinationOn && this.isFullDetailsRecentSearchesReformatOn == typeaheadConfigurationV4.isFullDetailsRecentSearchesReformatOn && this.isPopularDestinationsOn == typeaheadConfigurationV4.isPopularDestinationsOn && this.isHotelsLob == typeaheadConfigurationV4.isHotelsLob && this.isFlightsLob == typeaheadConfigurationV4.isFlightsLob && this.isCarsLob == typeaheadConfigurationV4.isCarsLob && this.isExplorePlacesNearYouOn == typeaheadConfigurationV4.isExplorePlacesNearYouOn && this.isBasicTravelerSelector == typeaheadConfigurationV4.isBasicTravelerSelector && this.debounce == typeaheadConfigurationV4.debounce && this.isDebounceOn == typeaheadConfigurationV4.isDebounceOn && this.isDeleteRecentSearchesOn == typeaheadConfigurationV4.isDeleteRecentSearchesOn && this.isPopularFilterOn == typeaheadConfigurationV4.isPopularFilterOn;
    }

    /* renamed from: f, reason: from getter */
    public final boolean getIsCarsLob() {
        return this.isCarsLob;
    }

    /* renamed from: g, reason: from getter */
    public final boolean getIsDebounceOn() {
        return this.isDebounceOn;
    }

    /* renamed from: h, reason: from getter */
    public final boolean getIsDeleteRecentSearchesOn() {
        return this.isDeleteRecentSearchesOn;
    }

    public int hashCode() {
        int iHashCode = this.typeaheadInfoFragment.hashCode() * 31;
        SearchLocationFragment searchLocationFragment = this.searchLocation;
        return ((((((((((((((((((((((((iHashCode + (searchLocationFragment == null ? 0 : searchLocationFragment.hashCode())) * 31) + Boolean.hashCode(this.isAlternativeDestinationOn)) * 31) + Boolean.hashCode(this.isFullDetailsRecentSearchesReformatOn)) * 31) + Boolean.hashCode(this.isPopularDestinationsOn)) * 31) + Boolean.hashCode(this.isHotelsLob)) * 31) + Boolean.hashCode(this.isFlightsLob)) * 31) + Boolean.hashCode(this.isCarsLob)) * 31) + Boolean.hashCode(this.isExplorePlacesNearYouOn)) * 31) + Boolean.hashCode(this.isBasicTravelerSelector)) * 31) + Long.hashCode(this.debounce)) * 31) + Boolean.hashCode(this.isDebounceOn)) * 31) + Boolean.hashCode(this.isDeleteRecentSearchesOn)) * 31) + Boolean.hashCode(this.isPopularFilterOn);
    }

    /* renamed from: i, reason: from getter */
    public final boolean getIsFullDetailsRecentSearchesReformatOn() {
        return this.isFullDetailsRecentSearchesReformatOn;
    }

    /* renamed from: j, reason: from getter */
    public final boolean getIsHotelsLob() {
        return this.isHotelsLob;
    }

    /* renamed from: k, reason: from getter */
    public final boolean getIsPopularDestinationsOn() {
        return this.isPopularDestinationsOn;
    }

    /* renamed from: l, reason: from getter */
    public final boolean getIsPopularFilterOn() {
        return this.isPopularFilterOn;
    }

    @NotNull
    public String toString() {
        return "TypeaheadConfigurationV4(typeaheadInfoFragment=" + this.typeaheadInfoFragment + ", searchLocation=" + this.searchLocation + ", isAlternativeDestinationOn=" + this.isAlternativeDestinationOn + ", isFullDetailsRecentSearchesReformatOn=" + this.isFullDetailsRecentSearchesReformatOn + ", isPopularDestinationsOn=" + this.isPopularDestinationsOn + ", isHotelsLob=" + this.isHotelsLob + ", isFlightsLob=" + this.isFlightsLob + ", isCarsLob=" + this.isCarsLob + ", isExplorePlacesNearYouOn=" + this.isExplorePlacesNearYouOn + ", isBasicTravelerSelector=" + this.isBasicTravelerSelector + ", debounce=" + this.debounce + ", isDebounceOn=" + this.isDebounceOn + ", isDeleteRecentSearchesOn=" + this.isDeleteRecentSearchesOn + ", isPopularFilterOn=" + this.isPopularFilterOn + ")";
    }
}
