package lq2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.SuggestionV4;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import l10.EGDSSearchFormLocationsFieldFragment;
import l10.EGDSSecondaryButtonSwapperFragment;
import n10.EgdsSearchFormLocationField;
import n10.SearchLocationFragment;
import org.jetbrains.annotations.NotNull;

/* compiled from: LocationState.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u001e\b\u0081\b\u0018\u00002\u00020\u0001B}\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\t\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\f\u0012\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0086\u0001\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\f2\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001e\u001a\u00020\u00072\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010 \u001a\u0004\b!\u0010\"R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b#\u0010 \u001a\u0004\b$\u0010\"R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010\u0019R\u0017\u0010\u000b\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b/\u0010-\u001a\u0004\b(\u0010\u0019R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b!\u00100\u001a\u0004\b1\u00102R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b.\u00100\u001a\u0004\b,\u00102R\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0006¢\u0006\f\n\u0004\b1\u00103\u001a\u0004\b/\u00104R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b5\u00107¨\u00068"}, m122960d2 = {"Llq2/d;", "", "Ln10/a;", "origin", "destination", "Ll10/g1;", "verticalSwapper", "", "showErrorMessage", "", "originErrorMessage", "destinationErrorMessage", "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;", "originSuggestion", "destinationSuggestion", "", "Ll10/j0$d;", "locationsValidation", "Ln10/a0;", "searchLocation", "<init>", "(Ln10/a;Ln10/a;Ll10/g1;ZLjava/lang/String;Ljava/lang/String;Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;Ljava/util/List;Ln10/a0;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ln10/a;Ln10/a;Ll10/g1;ZLjava/lang/String;Ljava/lang/String;Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;Ljava/util/List;Ln10/a0;)Llq2/d;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ln10/a;", "g", "()Ln10/a;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ll10/g1;", "l", "()Ll10/g1;", "d", "Z", "k", "()Z", "e", "Ljava/lang/String;", "h", PhoneLaunchActivity.TAG, "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;", "i", "()Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;", "Ljava/util/List;", "()Ljava/util/List;", "j", "Ln10/a0;", "()Ln10/a0;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lq2.d, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class LocationState {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final EgdsSearchFormLocationField origin;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final EgdsSearchFormLocationField destination;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final EGDSSecondaryButtonSwapperFragment verticalSwapper;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final boolean showErrorMessage;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String originErrorMessage;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String destinationErrorMessage;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final SuggestionV4 originSuggestion;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final SuggestionV4 destinationSuggestion;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<EGDSSearchFormLocationsFieldFragment.Validation> locationsValidation;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final SearchLocationFragment searchLocation;

    public LocationState() {
        this(null, null, null, false, null, null, null, null, null, null, 1023, null);
    }

    /* renamed from: b */
    public static /* synthetic */ LocationState m142188b(LocationState locationState, EgdsSearchFormLocationField egdsSearchFormLocationField, EgdsSearchFormLocationField egdsSearchFormLocationField2, EGDSSecondaryButtonSwapperFragment eGDSSecondaryButtonSwapperFragment, boolean z14, String str, String str2, SuggestionV4 suggestionV4, SuggestionV4 suggestionV42, List list, SearchLocationFragment searchLocationFragment, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            egdsSearchFormLocationField = locationState.origin;
        }
        if ((i14 & 2) != 0) {
            egdsSearchFormLocationField2 = locationState.destination;
        }
        if ((i14 & 4) != 0) {
            eGDSSecondaryButtonSwapperFragment = locationState.verticalSwapper;
        }
        if ((i14 & 8) != 0) {
            z14 = locationState.showErrorMessage;
        }
        if ((i14 & 16) != 0) {
            str = locationState.originErrorMessage;
        }
        if ((i14 & 32) != 0) {
            str2 = locationState.destinationErrorMessage;
        }
        if ((i14 & 64) != 0) {
            suggestionV4 = locationState.originSuggestion;
        }
        if ((i14 & 128) != 0) {
            suggestionV42 = locationState.destinationSuggestion;
        }
        if ((i14 & 256) != 0) {
            list = locationState.locationsValidation;
        }
        if ((i14 & 512) != 0) {
            searchLocationFragment = locationState.searchLocation;
        }
        List list2 = list;
        SearchLocationFragment searchLocationFragment2 = searchLocationFragment;
        SuggestionV4 suggestionV43 = suggestionV4;
        SuggestionV4 suggestionV44 = suggestionV42;
        String str3 = str;
        String str4 = str2;
        return locationState.m142189a(egdsSearchFormLocationField, egdsSearchFormLocationField2, eGDSSecondaryButtonSwapperFragment, z14, str3, str4, suggestionV43, suggestionV44, list2, searchLocationFragment2);
    }

    @NotNull
    /* renamed from: a */
    public final LocationState m142189a(EgdsSearchFormLocationField origin, EgdsSearchFormLocationField destination, EGDSSecondaryButtonSwapperFragment verticalSwapper, boolean showErrorMessage, @NotNull String originErrorMessage, @NotNull String destinationErrorMessage, SuggestionV4 originSuggestion, SuggestionV4 destinationSuggestion, @NotNull List<EGDSSearchFormLocationsFieldFragment.Validation> locationsValidation, SearchLocationFragment searchLocation) {
        Intrinsics.checkNotNullParameter(originErrorMessage, "originErrorMessage");
        Intrinsics.checkNotNullParameter(destinationErrorMessage, "destinationErrorMessage");
        Intrinsics.checkNotNullParameter(locationsValidation, "locationsValidation");
        return new LocationState(origin, destination, verticalSwapper, showErrorMessage, originErrorMessage, destinationErrorMessage, originSuggestion, destinationSuggestion, locationsValidation, searchLocation);
    }

    /* renamed from: c, reason: from getter */
    public final EgdsSearchFormLocationField getDestination() {
        return this.destination;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getDestinationErrorMessage() {
        return this.destinationErrorMessage;
    }

    /* renamed from: e, reason: from getter */
    public final SuggestionV4 getDestinationSuggestion() {
        return this.destinationSuggestion;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LocationState)) {
            return false;
        }
        LocationState locationState = (LocationState) other;
        return Intrinsics.m123810e(this.origin, locationState.origin) && Intrinsics.m123810e(this.destination, locationState.destination) && Intrinsics.m123810e(this.verticalSwapper, locationState.verticalSwapper) && this.showErrorMessage == locationState.showErrorMessage && Intrinsics.m123810e(this.originErrorMessage, locationState.originErrorMessage) && Intrinsics.m123810e(this.destinationErrorMessage, locationState.destinationErrorMessage) && Intrinsics.m123810e(this.originSuggestion, locationState.originSuggestion) && Intrinsics.m123810e(this.destinationSuggestion, locationState.destinationSuggestion) && Intrinsics.m123810e(this.locationsValidation, locationState.locationsValidation) && Intrinsics.m123810e(this.searchLocation, locationState.searchLocation);
    }

    @NotNull
    /* renamed from: f */
    public final List<EGDSSearchFormLocationsFieldFragment.Validation> m142193f() {
        return this.locationsValidation;
    }

    /* renamed from: g, reason: from getter */
    public final EgdsSearchFormLocationField getOrigin() {
        return this.origin;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final String getOriginErrorMessage() {
        return this.originErrorMessage;
    }

    public int hashCode() {
        EgdsSearchFormLocationField egdsSearchFormLocationField = this.origin;
        int iHashCode = (egdsSearchFormLocationField == null ? 0 : egdsSearchFormLocationField.hashCode()) * 31;
        EgdsSearchFormLocationField egdsSearchFormLocationField2 = this.destination;
        int iHashCode2 = (iHashCode + (egdsSearchFormLocationField2 == null ? 0 : egdsSearchFormLocationField2.hashCode())) * 31;
        EGDSSecondaryButtonSwapperFragment eGDSSecondaryButtonSwapperFragment = this.verticalSwapper;
        int iHashCode3 = (((((((iHashCode2 + (eGDSSecondaryButtonSwapperFragment == null ? 0 : eGDSSecondaryButtonSwapperFragment.hashCode())) * 31) + Boolean.hashCode(this.showErrorMessage)) * 31) + this.originErrorMessage.hashCode()) * 31) + this.destinationErrorMessage.hashCode()) * 31;
        SuggestionV4 suggestionV4 = this.originSuggestion;
        int iHashCode4 = (iHashCode3 + (suggestionV4 == null ? 0 : suggestionV4.hashCode())) * 31;
        SuggestionV4 suggestionV42 = this.destinationSuggestion;
        int iHashCode5 = (((iHashCode4 + (suggestionV42 == null ? 0 : suggestionV42.hashCode())) * 31) + this.locationsValidation.hashCode()) * 31;
        SearchLocationFragment searchLocationFragment = this.searchLocation;
        return iHashCode5 + (searchLocationFragment != null ? searchLocationFragment.hashCode() : 0);
    }

    /* renamed from: i, reason: from getter */
    public final SuggestionV4 getOriginSuggestion() {
        return this.originSuggestion;
    }

    /* renamed from: j, reason: from getter */
    public final SearchLocationFragment getSearchLocation() {
        return this.searchLocation;
    }

    /* renamed from: k, reason: from getter */
    public final boolean getShowErrorMessage() {
        return this.showErrorMessage;
    }

    /* renamed from: l, reason: from getter */
    public final EGDSSecondaryButtonSwapperFragment getVerticalSwapper() {
        return this.verticalSwapper;
    }

    @NotNull
    public String toString() {
        return "LocationState(origin=" + this.origin + ", destination=" + this.destination + ", verticalSwapper=" + this.verticalSwapper + ", showErrorMessage=" + this.showErrorMessage + ", originErrorMessage=" + this.originErrorMessage + ", destinationErrorMessage=" + this.destinationErrorMessage + ", originSuggestion=" + this.originSuggestion + ", destinationSuggestion=" + this.destinationSuggestion + ", locationsValidation=" + this.locationsValidation + ", searchLocation=" + this.searchLocation + ")";
    }

    public LocationState(EgdsSearchFormLocationField egdsSearchFormLocationField, EgdsSearchFormLocationField egdsSearchFormLocationField2, EGDSSecondaryButtonSwapperFragment eGDSSecondaryButtonSwapperFragment, boolean z14, @NotNull String originErrorMessage, @NotNull String destinationErrorMessage, SuggestionV4 suggestionV4, SuggestionV4 suggestionV42, @NotNull List<EGDSSearchFormLocationsFieldFragment.Validation> locationsValidation, SearchLocationFragment searchLocationFragment) {
        Intrinsics.checkNotNullParameter(originErrorMessage, "originErrorMessage");
        Intrinsics.checkNotNullParameter(destinationErrorMessage, "destinationErrorMessage");
        Intrinsics.checkNotNullParameter(locationsValidation, "locationsValidation");
        this.origin = egdsSearchFormLocationField;
        this.destination = egdsSearchFormLocationField2;
        this.verticalSwapper = eGDSSecondaryButtonSwapperFragment;
        this.showErrorMessage = z14;
        this.originErrorMessage = originErrorMessage;
        this.destinationErrorMessage = destinationErrorMessage;
        this.originSuggestion = suggestionV4;
        this.destinationSuggestion = suggestionV42;
        this.locationsValidation = locationsValidation;
        this.searchLocation = searchLocationFragment;
    }

    public /* synthetic */ LocationState(EgdsSearchFormLocationField egdsSearchFormLocationField, EgdsSearchFormLocationField egdsSearchFormLocationField2, EGDSSecondaryButtonSwapperFragment eGDSSecondaryButtonSwapperFragment, boolean z14, String str, String str2, SuggestionV4 suggestionV4, SuggestionV4 suggestionV42, List list, SearchLocationFragment searchLocationFragment, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : egdsSearchFormLocationField, (i14 & 2) != 0 ? null : egdsSearchFormLocationField2, (i14 & 4) != 0 ? null : eGDSSecondaryButtonSwapperFragment, (i14 & 8) != 0 ? false : z14, (i14 & 16) != 0 ? "" : str, (i14 & 32) != 0 ? "" : str2, (i14 & 64) != 0 ? null : suggestionV4, (i14 & 128) != 0 ? null : suggestionV42, (i14 & 256) != 0 ? C41063f.m123527n() : list, (i14 & 512) != 0 ? null : searchLocationFragment);
    }
}
