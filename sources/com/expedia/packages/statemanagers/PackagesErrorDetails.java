package com.expedia.packages.statemanagers;

import com.expedia.bookings.data.packages.PackagesErrorData;
import com.expedia.packages.shared.PkgScreen;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackagesErrorDetails.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J4\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bH&J\n\u0010\f\u001a\u0004\u0018\u00010\u000bH&J\n\u0010\r\u001a\u0004\u0018\u00010\bH&J\n\u0010\u000e\u001a\u0004\u0018\u00010\bH&¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/packages/statemanagers/PackagesErrorDetails;", "", "getScreenName", "Lcom/expedia/packages/shared/PkgScreen;", "setErrorData", "", "screen", "toolbarTitle", "", "toolbarSubTitle", "errorData", "Lcom/expedia/bookings/data/packages/PackagesErrorData;", "getErrorData", "getToolbarTitle", "getToolbarSubTitle", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public interface PackagesErrorDetails {

    /* compiled from: PackagesErrorDetails.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ void setErrorData$default(PackagesErrorDetails packagesErrorDetails, PkgScreen pkgScreen, String str, String str2, PackagesErrorData packagesErrorData, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setErrorData");
            }
            if ((i14 & 2) != 0) {
                str = "";
            }
            if ((i14 & 4) != 0) {
                str2 = "";
            }
            if ((i14 & 8) != 0) {
                packagesErrorData = null;
            }
            packagesErrorDetails.setErrorData(pkgScreen, str, str2, packagesErrorData);
        }
    }

    PackagesErrorData getErrorData();

    @NotNull
    PkgScreen getScreenName();

    String getToolbarSubTitle();

    String getToolbarTitle();

    void setErrorData(@NotNull PkgScreen screen, String toolbarTitle, String toolbarSubTitle, PackagesErrorData errorData);
}
