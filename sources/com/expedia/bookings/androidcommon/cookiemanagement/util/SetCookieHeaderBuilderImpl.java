package com.expedia.bookings.androidcommon.cookiemanagement.util;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Cookie;
import org.jetbrains.annotations.NotNull;

/* compiled from: SetCookieHeaderBuilder.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0016¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/cookiemanagement/util/SetCookieHeaderBuilderImpl;", "Lcom/expedia/bookings/androidcommon/cookiemanagement/util/SetCookieHeaderBuilder;", "<init>", "()V", "buildSetCookieHeaderValue", "", "cookies", "", "Lokhttp3/Cookie;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class SetCookieHeaderBuilderImpl implements SetCookieHeaderBuilder {
    public static final int $stable = 0;

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence buildSetCookieHeaderValue$lambda$0(Cookie cookie) {
        Intrinsics.checkNotNullParameter(cookie, "cookie");
        return cookie.name() + "=" + cookie.value();
    }

    @Override // com.expedia.bookings.androidcommon.cookiemanagement.util.SetCookieHeaderBuilder
    @NotNull
    public String buildSetCookieHeaderValue(@NotNull List<Cookie> cookies) {
        Intrinsics.checkNotNullParameter(cookies, "cookies");
        return CollectionsKt.m123302E0(cookies, "; ", null, null, 0, null, new Function1() { // from class: com.expedia.bookings.androidcommon.cookiemanagement.util.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SetCookieHeaderBuilderImpl.buildSetCookieHeaderValue$lambda$0((Cookie) obj);
            }
        }, 30, null);
    }
}
