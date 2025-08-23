package com.expedia.bookings.androidcommon.socialshare.utils;

import android.content.Context;
import android.content.Intent;
import com.expedia.bookings.androidcommon.socialshare.ShareParams;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: IShareUtils.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u0000 \n2\u00020\u0001:\u0001\nJ&\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tH&¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/socialshare/utils/IShareUtils;", "", "getGrowthShareIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "shareParams", "Lcom/expedia/bookings/androidcommon/socialshare/ShareParams;", "lob", "", "Companion", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface IShareUtils {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    @NotNull
    public static final String HAS_SCREENSHOT = "HAS_SCREENSHOT";

    @NotNull
    public static final String LINE_OF_BUSINESS = "LOB";

    /* compiled from: IShareUtils.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/socialshare/utils/IShareUtils$Companion;", "", "<init>", "()V", "HAS_SCREENSHOT", "", "LINE_OF_BUSINESS", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        @NotNull
        public static final String HAS_SCREENSHOT = "HAS_SCREENSHOT";

        @NotNull
        public static final String LINE_OF_BUSINESS = "LOB";

        private Companion() {
        }
    }

    /* compiled from: IShareUtils.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ Intent getGrowthShareIntent$default(IShareUtils iShareUtils, Context context, ShareParams shareParams, String str, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getGrowthShareIntent");
            }
            if ((i14 & 4) != 0) {
                str = null;
            }
            return iShareUtils.getGrowthShareIntent(context, shareParams, str);
        }
    }

    Intent getGrowthShareIntent(@NotNull Context context, @NotNull ShareParams shareParams, String lob);
}
