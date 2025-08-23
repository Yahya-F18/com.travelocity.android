package com.expedia.bookings.androidcommon.utils;

import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: WebViewUtils.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/utils/WebViewUtils;", "", "<init>", "()V", "Companion", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class WebViewUtils {
    public static final int $stable = 0;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String tabletString = "app.webview.tablet";

    @NotNull
    private static final String phoneString = "app.webview.phone";

    /* compiled from: WebViewUtils.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\rH\u0007R\u0014\u0010\u0004\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/utils/WebViewUtils$Companion;", "", "<init>", "()V", "tabletString", "", "getTabletString", "()Ljava/lang/String;", "phoneString", "getPhoneString", "generateUserAgentStringWithDeviceType", "userAgentString", "isTabletDevice", "", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final String generateUserAgentStringWithDeviceType(@NotNull String userAgentString, boolean isTabletDevice) {
            Intrinsics.checkNotNullParameter(userAgentString, "userAgentString");
            return "Android " + userAgentString + " " + (isTabletDevice ? getTabletString() : getPhoneString());
        }

        @NotNull
        public final String getPhoneString() {
            return WebViewUtils.phoneString;
        }

        @NotNull
        public final String getTabletString() {
            return WebViewUtils.tabletString;
        }

        private Companion() {
        }
    }

    @JvmStatic
    @NotNull
    public static final String generateUserAgentStringWithDeviceType(@NotNull String str, boolean z14) {
        return INSTANCE.generateUserAgentStringWithDeviceType(str, z14);
    }
}
