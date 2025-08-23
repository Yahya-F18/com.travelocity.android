package com.expedia.packages.toolbar;

import com.expedia.bookings.data.packages.PackageSearchParams;
import com.expedia.flights.shared.ToolbarData;
import com.expedia.packages.shared.PkgScreen;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackageToolbarDataProvider.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&¨\u0006\b"}, m122960d2 = {"Lcom/expedia/packages/toolbar/PackageToolbarDataProvider;", "", "getToolbarData", "Lcom/expedia/flights/shared/ToolbarData;", "screen", "Lcom/expedia/packages/shared/PkgScreen;", "searchParams", "Lcom/expedia/bookings/data/packages/PackageSearchParams;", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public interface PackageToolbarDataProvider {
    @NotNull
    ToolbarData getToolbarData(@NotNull PkgScreen screen, PackageSearchParams searchParams);
}
