package com.expedia.bookings.cookiemanagement;

import kotlin.Metadata;

/* compiled from: AuthCookieCleanupManager.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&¨\u0006\u0005"}, m122960d2 = {"Lcom/expedia/bookings/cookiemanagement/AuthCookieCleanupManager;", "", "runPreLoginCookieCleanup", "", "runPostLogoutCookieCleanup", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface AuthCookieCleanupManager {
    void runPostLogoutCookieCleanup();

    void runPreLoginCookieCleanup();
}
