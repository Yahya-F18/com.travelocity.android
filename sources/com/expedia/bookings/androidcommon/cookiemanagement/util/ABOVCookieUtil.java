package com.expedia.bookings.androidcommon.cookiemanagement.util;

import com.expedia.bookings.androidcommon.cookiemanagement.EGCookieHandler;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Cookie;
import org.jetbrains.annotations.NotNull;

/* compiled from: ABOVCookieUtil.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u0006\u0010\n\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/cookiemanagement/util/ABOVCookieUtil;", "", "handler", "Lcom/expedia/bookings/androidcommon/cookiemanagement/EGCookieHandler;", "<init>", "(Lcom/expedia/bookings/androidcommon/cookiemanagement/EGCookieHandler;)V", "setValue", "", "value", "", "getValue", "Companion", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class ABOVCookieUtil {

    @NotNull
    private static final String COOKIE_NAME = "abov";

    @NotNull
    private final EGCookieHandler handler;
    public static final int $stable = 8;

    public ABOVCookieUtil(@NotNull EGCookieHandler handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.handler = handler;
    }

    @NotNull
    public final String getValue() {
        Cookie cookie = (Cookie) CollectionsKt.firstOrNull(this.handler.getCookie("abov"));
        String strValue = cookie != null ? cookie.value() : null;
        return strValue == null ? "" : strValue;
    }

    public final void setValue(@NotNull String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.handler.setCookie("abov", value);
    }
}
