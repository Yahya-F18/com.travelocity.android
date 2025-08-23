package com.expedia.bookings.androidcommon.cookiemanagement.vac;

import com.expedia.bookings.platformfeatures.ForVirtualAgentCookieCleanupUseOnly;
import java.util.Set;
import kotlin.Metadata;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;

/* compiled from: VirtualAgentCookieHandler.kt */
@ForVirtualAgentCookieCleanupUseOnly
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\bg\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H&¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/cookiemanagement/vac/VirtualAgentCookieHandler;", "", "deleteVirtualAgentCookies", "", "url", "Lokhttp3/HttpUrl;", "cookies", "", "", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface VirtualAgentCookieHandler {
    void deleteVirtualAgentCookies(@NotNull HttpUrl url, @NotNull Set<String> cookies);
}
