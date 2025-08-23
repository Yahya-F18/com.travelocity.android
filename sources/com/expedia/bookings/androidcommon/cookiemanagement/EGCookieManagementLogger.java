package com.expedia.bookings.androidcommon.cookiemanagement;

import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogLevel;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.C41064g;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import kotlin.text.C41407m;
import mr3.InterfaceC53109a;
import okhttp3.Cookie;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGCookieManagementLogger.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J9\u0010\r\u001a\u001e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\nj\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b`\f2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0002¢\u0006\u0004\b\r\u0010\u000eJE\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u000f\u001a\u00020\u000b2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0016\u0010\u0017J5\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u000f\u001a\u00020\u000b2\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\u00182\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0016\u0010\u001aJ#\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u000f\u001a\u00020\u000b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u001dR\u0014\u0010!\u001a\u00020\u001e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 R\u0014\u0010#\u001a\u00020\u001e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010 ¨\u0006$"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/cookiemanagement/EGCookieManagementLogger;", "", "Lmr3/a;", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "logger", "<init>", "(Lmr3/a;)V", "", "Lokhttp3/Cookie;", "cookies", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "getMapForLog", "(Ljava/util/List;)Ljava/util/HashMap;", "event", "cookieName", CookieManagementEvent.COOKIE_VALUE, "cookieDomain", "", "throwable", "", "logErrorEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V", "", "data", "(Ljava/lang/String;Ljava/util/Map;Ljava/lang/Throwable;)V", "logInfoEvent", "(Ljava/lang/String;Ljava/util/List;)V", "Lmr3/a;", "Lcom/expedia/bookings/androidcommon/cookiemanagement/CookieManagementEvent;", "getErrorEvent", "()Lcom/expedia/bookings/androidcommon/cookiemanagement/CookieManagementEvent;", "errorEvent", "getInfoEvent", "infoEvent", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class EGCookieManagementLogger {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC53109a<SystemEventLogger> logger;

    public EGCookieManagementLogger(@NotNull InterfaceC53109a<SystemEventLogger> logger) {
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.logger = logger;
    }

    private final CookieManagementEvent getErrorEvent() {
        return new CookieManagementEvent(SystemEventLogLevel.ERROR);
    }

    private final CookieManagementEvent getInfoEvent() {
        return new CookieManagementEvent(SystemEventLogLevel.INFO);
    }

    private final HashMap<String, String> getMapForLog(List<Cookie> cookies) {
        List<Cookie> list = cookies;
        LinkedHashMap linkedHashMap = new LinkedHashMap(C41123b.m123969g(C41076s.m123583e(C41064g.m123540y(list, 10)), 16));
        for (Cookie cookie : list) {
            Pair pairM122991a = TuplesKt.m122991a(cookie.name(), C41407m.m130429H1(cookie.value(), 20) + ", " + cookie.domain());
            linkedHashMap.put(pairM122991a.m122970e(), pairM122991a.m122971f());
        }
        return linkedHashMap;
    }

    public static /* synthetic */ void logErrorEvent$default(EGCookieManagementLogger eGCookieManagementLogger, String str, String str2, String str3, String str4, Throwable th4, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            str2 = null;
        }
        if ((i14 & 4) != 0) {
            str3 = null;
        }
        if ((i14 & 8) != 0) {
            str4 = null;
        }
        if ((i14 & 16) != 0) {
            th4 = null;
        }
        eGCookieManagementLogger.logErrorEvent(str, str2, str3, str4, th4);
    }

    public final void logErrorEvent(@NotNull String event, String cookieName, String cookieValue, String cookieDomain, Throwable throwable) {
        Intrinsics.checkNotNullParameter(event, "event");
        HashMap map = new HashMap();
        map.put(CookieManagementEvent.KEY_EVENT, event);
        if (cookieName != null) {
            map.put(CookieManagementEvent.COOKIE_KEY, cookieName);
        }
        if (cookieValue != null) {
            map.put(CookieManagementEvent.COOKIE_VALUE, cookieValue);
        }
        if (cookieDomain != null) {
            map.put(CookieManagementEvent.COOKIE_URL, cookieDomain);
        }
        this.logger.get().log(getErrorEvent(), map, throwable);
    }

    public final void logInfoEvent(@NotNull String event, @NotNull List<Cookie> cookies) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(cookies, "cookies");
        HashMap<String, String> mapForLog = getMapForLog(cookies);
        mapForLog.put(CookieManagementEvent.KEY_EVENT, event);
        SystemEventLogger.DefaultImpls.log$default(this.logger.get(), getInfoEvent(), mapForLog, null, 4, null);
    }

    public static /* synthetic */ void logErrorEvent$default(EGCookieManagementLogger eGCookieManagementLogger, String str, Map map, Throwable th4, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            th4 = null;
        }
        eGCookieManagementLogger.logErrorEvent(str, map, th4);
    }

    public final void logErrorEvent(@NotNull String event, @NotNull Map<String, String> data, Throwable throwable) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(data, "data");
        Map<String, String> mapM123589B = C41077t.m123589B(data);
        mapM123589B.put(CookieManagementEvent.KEY_EVENT, event);
        this.logger.get().log(getErrorEvent(), mapM123589B, throwable);
    }
}
