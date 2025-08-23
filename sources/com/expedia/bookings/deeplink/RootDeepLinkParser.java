package com.expedia.bookings.deeplink;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import ws3.AbstractC80849q;

/* compiled from: RootDeepLinkParser.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J=\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/deeplink/RootDeepLinkParser;", "", "", "scheme", "uriString", "deferredDeepLink", "", "isFromSEODeepLink", "Lws3/q;", "Lcom/expedia/bookings/deeplink/DeepLink;", "parseDeepLink", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Lws3/q;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface RootDeepLinkParser {

    /* compiled from: RootDeepLinkParser.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ AbstractC80849q parseDeepLink$default(RootDeepLinkParser rootDeepLinkParser, String str, String str2, String str3, boolean z14, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: parseDeepLink");
            }
            if ((i14 & 4) != 0) {
                str3 = null;
            }
            if ((i14 & 8) != 0) {
                z14 = false;
            }
            return rootDeepLinkParser.parseDeepLink(str, str2, str3, z14);
        }
    }

    @NotNull
    AbstractC80849q<DeepLink> parseDeepLink(String scheme, @NotNull String uriString, String deferredDeepLink, boolean isFromSEODeepLink);
}
