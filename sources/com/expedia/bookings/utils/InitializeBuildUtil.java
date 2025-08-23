package com.expedia.bookings.utils;

import android.content.Context;
import com.expedia.bookings.androidcommon.utils.Log;
import com.expedia.bookings.dagger.AppComponent;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: InitializeBuildUtil.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0018\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\nH\u0007J\b\u0010\u000b\u001a\u00020\u0005H\u0007J\u0018\u0010\f\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000eH\u0007¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/bookings/utils/InitializeBuildUtil;", "", "<init>", "()V", "initializeLanguageForDebugBuild", "", "context", "Landroid/content/Context;", "initializeMockWebServerIfMockMode", "appComponent", "Lcom/expedia/bookings/dagger/AppComponent;", "configureAppLogger", "setOrRemoveSoakCookie", "soakCookieName", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class InitializeBuildUtil {
    public static final int $stable = 0;

    @NotNull
    public static final InitializeBuildUtil INSTANCE = new InitializeBuildUtil();

    private InitializeBuildUtil() {
    }

    @JvmStatic
    public static final void configureAppLogger() {
        Log.configureLogging("ExpediaBookings", false);
    }

    @JvmStatic
    public static final void initializeLanguageForDebugBuild(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @JvmStatic
    public static final void initializeMockWebServerIfMockMode(@NotNull Context context, @NotNull AppComponent appComponent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appComponent, "appComponent");
    }

    @JvmStatic
    public static final void setOrRemoveSoakCookie(@NotNull AppComponent appComponent, @NotNull String soakCookieName) {
        Intrinsics.checkNotNullParameter(appComponent, "appComponent");
        Intrinsics.checkNotNullParameter(soakCookieName, "soakCookieName");
    }
}
