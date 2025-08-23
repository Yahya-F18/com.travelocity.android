package com.expedia.legacy.tracking;

import com.expedia.bookings.data.packages.PackageSearchParams;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackagesSearchTracking.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&J\b\u0010\t\u001a\u00020\u0003H&J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\fH&J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u000fH&J\u0018\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000fH&J\u0018\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000fH&J\u0010\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\fH&J\u0010\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\bH&¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/legacy/tracking/PackagesSearchTracking;", "Lcom/expedia/legacy/tracking/FlightCabinClassTracking;", "trackPackageSearchBasedOnPackageType", "", "packageType", "Lcom/expedia/bookings/data/packages/PackageSearchParams$PackageType;", "trackSearchValidationError", "errorTag", "", "trackDriverAgeCheckboxUnChecked", "trackPackagesPartialHotelDatesSelection", "isChecked", "", "trackRecentSearchDisplayed", "count", "", "trackRecentSearchItemClicked", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "trackFCRecentSearchItemClicked", "trackRoomAddOrRemove", "isAdded", "trackSearchTravelerPickerChooserClick", TextNodeElement.JSON_PROPERTY_TEXT, "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface PackagesSearchTracking extends FlightCabinClassTracking {
    void trackDriverAgeCheckboxUnChecked();

    void trackFCRecentSearchItemClicked(int index, int count);

    void trackPackageSearchBasedOnPackageType(@NotNull PackageSearchParams.PackageType packageType);

    void trackPackagesPartialHotelDatesSelection(boolean isChecked);

    void trackRecentSearchDisplayed(int count);

    void trackRecentSearchItemClicked(int index, int count);

    void trackRoomAddOrRemove(boolean isAdded);

    void trackSearchTravelerPickerChooserClick(@NotNull String text);

    void trackSearchValidationError(@NotNull String errorTag);
}
