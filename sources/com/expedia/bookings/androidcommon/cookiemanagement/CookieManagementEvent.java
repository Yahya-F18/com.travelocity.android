package com.expedia.bookings.androidcommon.cookiemanagement;

import com.expedia.bookings.platformfeatures.systemevent.SystemEvent;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogLevel;
import com.expedia.bookings.utils.BranchConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CookieManagementEvent.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u0000 \b2\u00020\u0001:\u0001\bB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/cookiemanagement/CookieManagementEvent;", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEvent;", BranchConstants.BRANCH_EVENT_LEVEL, "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogLevel;", "<init>", "(Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogLevel;)V", "getLevel", "()Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogLevel;", "Companion", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class CookieManagementEvent implements SystemEvent {
    public static final int $stable = 0;

    @NotNull
    public static final String COOKIE_KEY = "cookieKey";

    @NotNull
    public static final String COOKIE_URL = "cookieUrl";

    @NotNull
    public static final String COOKIE_VALUE = "cookieValue";

    @NotNull
    public static final String KEY_EVENT = "EVENT";

    @NotNull
    private final SystemEventLogLevel level;

    public CookieManagementEvent(@NotNull SystemEventLogLevel level) {
        Intrinsics.checkNotNullParameter(level, "level");
        this.level = level;
    }

    @Override // com.expedia.bookings.platformfeatures.systemevent.SystemEvent
    @NotNull
    public SystemEventLogLevel getLevel() {
        return this.level;
    }

    @Override // com.expedia.bookings.platformfeatures.systemevent.SystemEvent
    @NotNull
    public String getName() {
        return SystemEvent.DefaultImpls.getName(this);
    }
}
