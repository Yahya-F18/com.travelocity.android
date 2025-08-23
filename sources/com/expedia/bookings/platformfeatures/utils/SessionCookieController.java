package com.expedia.bookings.platformfeatures.utils;

import kotlin.Metadata;

/* compiled from: SessionCookieController.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/bookings/platformfeatures/utils/SessionCookieController;", "", "shouldLog", "", "shouldLogSessionTokenEncoding", "shouldLogDuplicateSessionTokenInRequest", "PlatformFeatures_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface SessionCookieController {
    boolean shouldLog();

    boolean shouldLogDuplicateSessionTokenInRequest();

    boolean shouldLogSessionTokenEncoding();
}
