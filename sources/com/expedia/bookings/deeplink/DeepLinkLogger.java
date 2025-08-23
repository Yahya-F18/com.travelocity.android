package com.expedia.bookings.deeplink;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: DeepLinkLogger.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001Ja\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00052\b\u0010\t\u001a\u0004\u0018\u00010\u00052\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0005H&¢\u0006\u0002\u0010\u0010J,\u0010\u0011\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0005H&¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/bookings/deeplink/DeepLinkLogger;", "", "logDeepLink", "", "deeplinkDestinationName", "", "deeplinkUrl", "deeplinkPath", "deeplinkHost", "deeplinkRedirectedUrl", "deeplinkRedirectionDuration", "", "timedOut", "", "deeplinkInterceptor", "deferredDeeplink", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;DZLjava/lang/Boolean;Ljava/lang/String;)V", "logDeepLinkFailure", "deeplinkBundle", "errorMessage", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface DeepLinkLogger {

    /* compiled from: DeepLinkLogger.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ void logDeepLink$default(DeepLinkLogger deepLinkLogger, String str, String str2, String str3, String str4, String str5, double d14, boolean z14, Boolean bool, String str6, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: logDeepLink");
            }
            deepLinkLogger.logDeepLink(str, str2, str3, str4, str5, d14, z14, bool, (i14 & 256) != 0 ? null : str6);
        }

        public static /* synthetic */ void logDeepLinkFailure$default(DeepLinkLogger deepLinkLogger, String str, String str2, String str3, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: logDeepLinkFailure");
            }
            if ((i14 & 1) != 0) {
                str = null;
            }
            if ((i14 & 2) != 0) {
                str2 = null;
            }
            if ((i14 & 4) != 0) {
                str3 = null;
            }
            deepLinkLogger.logDeepLinkFailure(str, str2, str3);
        }
    }

    void logDeepLink(@NotNull String deeplinkDestinationName, @NotNull String deeplinkUrl, String deeplinkPath, String deeplinkHost, String deeplinkRedirectedUrl, double deeplinkRedirectionDuration, boolean timedOut, Boolean deeplinkInterceptor, String deferredDeeplink);

    void logDeepLinkFailure(String deeplinkUrl, String deeplinkBundle, String errorMessage);
}
