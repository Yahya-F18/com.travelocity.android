package com.expedia.bookings.androidcommon.utils;

import android.webkit.CookieManager;
import android.webkit.ValueCallback;
import com.expedia.bookings.utils.ICookieManager;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AndroidCookieManager.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0016J\u0012\u0010\t\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\n\u001a\u00020\u0005H\u0016J\u000e\u0010\u000b\u001a\u00020\fH\u0096@¢\u0006\u0002\u0010\rJ\n\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0002¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/utils/AndroidCookieManager;", "Lcom/expedia/bookings/utils/ICookieManager;", "<init>", "()V", "setCookie", "", "url", "", "headerValue", "getCookie", "removeAllCookies", "removeSessionCookies", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCookieManager", "Landroid/webkit/CookieManager;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class AndroidCookieManager implements ICookieManager {
    public static final int $stable = 0;

    private final CookieManager getCookieManager() {
        try {
            return CookieManager.getInstance();
        } catch (Exception e14) {
            com.expedia.bookings.platformfeatures.Log.m41490e("CookieManager.getInstance()", e14.toString());
            return null;
        }
    }

    @Override // com.expedia.bookings.utils.ICookieManager
    public String getCookie(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        CookieManager cookieManager = getCookieManager();
        if (cookieManager != null) {
            return cookieManager.getCookie(url);
        }
        return null;
    }

    @Override // com.expedia.bookings.utils.ICookieManager
    public void removeAllCookies() {
        CookieManager cookieManager = getCookieManager();
        if (cookieManager != null) {
            cookieManager.removeAllCookies(null);
        }
    }

    @Override // com.expedia.bookings.utils.ICookieManager
    public Object removeSessionCookies(@NotNull Continuation<? super Boolean> continuation) throws Throwable {
        final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.m123666d(continuation));
        CookieManager cookieManager = getCookieManager();
        if (cookieManager != null) {
            cookieManager.removeSessionCookies(new ValueCallback() { // from class: com.expedia.bookings.androidcommon.utils.AndroidCookieManager$removeSessionCookies$2$1
                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(Boolean bool) {
                    safeContinuation.resumeWith(Result.m122974b(bool));
                }
            });
        } else {
            Result.Companion companion = Result.INSTANCE;
            safeContinuation.resumeWith(Result.m122974b(Boxing.m123669a(false)));
        }
        Object objM123661b = safeContinuation.m123661b();
        if (objM123661b == C23268a.m68194g()) {
            DebugProbesKt.c(continuation);
        }
        return objM123661b;
    }

    @Override // com.expedia.bookings.utils.ICookieManager
    public void setCookie(@NotNull String url, @NotNull String headerValue) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(headerValue, "headerValue");
        CookieManager cookieManager = getCookieManager();
        if (cookieManager != null) {
            cookieManager.setCookie(url, headerValue);
        }
    }
}
