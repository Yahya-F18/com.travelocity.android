package com.expedia.legacy.tracking;

import com.expedia.bookings.data.packages.PackageSearchParams;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackageSearchClickStreamTracking.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H&J\u0018\u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0018\u0010\n\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/legacy/tracking/PackageSearchClickStreamTracking;", "", "trackPackageSearchFormInteractionTypeahead", "", "packageType", "Lcom/expedia/bookings/data/packages/PackageSearchParams$PackageType;", "field", "", "dest", "trackPackageSearchFormFocusedTypeahead", "trackPackageSearchFormBlurredTypeahead", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface PackageSearchClickStreamTracking {
    void trackPackageSearchFormBlurredTypeahead(@NotNull PackageSearchParams.PackageType packageType, @NotNull String field);

    void trackPackageSearchFormFocusedTypeahead(@NotNull PackageSearchParams.PackageType packageType, @NotNull String field);

    void trackPackageSearchFormInteractionTypeahead(@NotNull PackageSearchParams.PackageType packageType, @NotNull String field, @NotNull String dest);
}
