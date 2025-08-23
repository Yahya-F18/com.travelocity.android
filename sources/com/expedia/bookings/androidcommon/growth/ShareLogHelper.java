package com.expedia.bookings.androidcommon.growth;

import com.expedia.bookings.androidcommon.socialshare.data.GrowthShareLogData;
import com.expedia.bookings.androidcommon.socialshare.data.ShareData;
import com.expedia.bookings.data.ShareResponse;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: ShareLogHelper.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u001a\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nH&J\u001a\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\t\u001a\u00020\nH&J\u0018\u0010\u000e\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\nH&¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/growth/ShareLogHelper;", "", "logShareResponseGrowthVM", "", "shareResponse", "Lcom/expedia/bookings/data/ShareResponse;", "logShareRequestNewGrowthVM", "screenData", "Lcom/expedia/bookings/androidcommon/socialshare/data/ShareData;", "error", "", "logShareRequestGrowthVM", "growthShareLogData", "Lcom/expedia/bookings/androidcommon/socialshare/data/GrowthShareLogData;", "logBranchError", "errorCode", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface ShareLogHelper {

    /* compiled from: ShareLogHelper.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ void logShareRequestGrowthVM$default(ShareLogHelper shareLogHelper, GrowthShareLogData growthShareLogData, String str, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: logShareRequestGrowthVM");
            }
            if ((i14 & 2) != 0) {
                str = "";
            }
            shareLogHelper.logShareRequestGrowthVM(growthShareLogData, str);
        }

        public static /* synthetic */ void logShareRequestNewGrowthVM$default(ShareLogHelper shareLogHelper, ShareData shareData, String str, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: logShareRequestNewGrowthVM");
            }
            if ((i14 & 2) != 0) {
                str = "";
            }
            shareLogHelper.logShareRequestNewGrowthVM(shareData, str);
        }
    }

    void logBranchError(@NotNull String error, @NotNull String errorCode);

    void logShareRequestGrowthVM(@NotNull GrowthShareLogData growthShareLogData, @NotNull String error);

    void logShareRequestNewGrowthVM(@NotNull ShareData screenData, @NotNull String error);

    void logShareResponseGrowthVM(@NotNull ShareResponse shareResponse);
}
