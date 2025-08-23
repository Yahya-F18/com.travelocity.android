package com.expedia.bookings.androidcommon.cookiemanagement;

import io.ably.lib.util.AgentHeaderCreator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Cookie;
import org.jetbrains.annotations.NotNull;

/* compiled from: CookieFactory.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J*\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\rH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/cookiemanagement/CookieFactoryImpl;", "Lcom/expedia/bookings/androidcommon/cookiemanagement/CookieFactory;", "logger", "Lcom/expedia/bookings/androidcommon/cookiemanagement/EGCookieManagementLogger;", "<init>", "(Lcom/expedia/bookings/androidcommon/cookiemanagement/EGCookieManagementLogger;)V", "createCookie", "Lokhttp3/Cookie;", CookieManagementEvent.COOKIE_KEY, "", CookieManagementEvent.COOKIE_VALUE, "domain", "expiry", "", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class CookieFactoryImpl implements CookieFactory {
    public static final int $stable = 8;

    @NotNull
    private final EGCookieManagementLogger logger;

    public CookieFactoryImpl(@NotNull EGCookieManagementLogger logger) {
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.logger = logger;
    }

    @Override // com.expedia.bookings.androidcommon.cookiemanagement.CookieFactory
    public Cookie createCookie(@NotNull String cookieKey, @NotNull String cookieValue, @NotNull String domain, long expiry) {
        Intrinsics.checkNotNullParameter(cookieKey, "cookieKey");
        Intrinsics.checkNotNullParameter(cookieValue, "cookieValue");
        Intrinsics.checkNotNullParameter(domain, "domain");
        try {
            return new Cookie.Builder().name(cookieKey).value(cookieValue).expiresAt(expiry).domain(domain).path(AgentHeaderCreator.AGENT_DIVIDER).build();
        } catch (Exception e14) {
            this.logger.logErrorEvent("CREATE_COOKIE", cookieKey, cookieValue, domain, e14);
            return null;
        }
    }
}
