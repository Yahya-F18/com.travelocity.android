package com.expedia.bookings.androidcommon.cookiemanagement;

import com.expedia.bookings.platformfeatures.ForWebviewUseOnly;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.C41081x;
import okhttp3.Cookie;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;

/* compiled from: WebviewToNativeCookieHandler.kt */
@ForWebviewUseOnly
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bg\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bJ\u001e\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H&J\u0016\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00072\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/cookiemanagement/WebviewToNativeCookieHandler;", "", "setCookieHeaders", "", "url", "Lokhttp3/HttpUrl;", "cookieHeaderValues", "", "", "getCookies", "Lokhttp3/Cookie;", "Companion", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface WebviewToNativeCookieHandler {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    /* compiled from: WebviewToNativeCookieHandler.kt */
    @Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\t¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000b¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/cookiemanagement/WebviewToNativeCookieHandler$Companion;", "", "<init>", "()V", "OIP", "", Companion.PDM, "DUAID", "COOKIES_FOR_RETRIEVAL", "", "getCOOKIES_FOR_RETRIEVAL", "()Ljava/util/Set;", "COOKIES_FOR_RETRIEVAL_V2", "getCOOKIES_FOR_RETRIEVAL_V2", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {

        @NotNull
        private static final String DUAID = "DUAID";

        @NotNull
        private static final String OIP = "OIP";
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        @NotNull
        private static final String PDM = "PDM";

        @NotNull
        private static final Set<String> COOKIES_FOR_RETRIEVAL = C41081x.m123634j("OIP", PDM);

        @NotNull
        private static final Set<String> COOKIES_FOR_RETRIEVAL_V2 = C41081x.m123634j("OIP", PDM, "DUAID");

        private Companion() {
        }

        @NotNull
        public final Set<String> getCOOKIES_FOR_RETRIEVAL() {
            return COOKIES_FOR_RETRIEVAL;
        }

        @NotNull
        public final Set<String> getCOOKIES_FOR_RETRIEVAL_V2() {
            return COOKIES_FOR_RETRIEVAL_V2;
        }
    }

    @NotNull
    List<Cookie> getCookies(@NotNull HttpUrl url);

    void setCookieHeaders(@NotNull HttpUrl url, @NotNull List<String> cookieHeaderValues);
}
