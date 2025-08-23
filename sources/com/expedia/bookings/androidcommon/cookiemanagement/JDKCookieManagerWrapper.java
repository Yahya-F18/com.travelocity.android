package com.expedia.bookings.androidcommon.cookiemanagement;

import java.net.CookieManager;
import java.net.CookiePolicy;
import kotlin.Metadata;

/* compiled from: JDKCookieManagerWrapper.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/cookiemanagement/JDKCookieManagerWrapper;", "Ljava/net/CookieManager;", "<init>", "()V", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class JDKCookieManagerWrapper extends CookieManager {
    public static final int $stable = 0;

    public JDKCookieManagerWrapper() {
        super.setCookiePolicy(CookiePolicy.ACCEPT_ALL);
    }
}
