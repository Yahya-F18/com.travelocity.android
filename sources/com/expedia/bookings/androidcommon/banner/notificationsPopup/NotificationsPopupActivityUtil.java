package com.expedia.bookings.androidcommon.banner.notificationsPopup;

import android.content.Context;
import android.content.Intent;
import com.expedia.bookings.androidcommon.udsCommonActivity.UDSFullScreenDialogActivity;
import com.expedia.bookings.androidcommon.udsCommonActivity.UDSFullScreenDialogDisplayState;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: NotificationsPopupActivityUtil.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/banner/notificationsPopup/NotificationsPopupActivityUtil;", "", "<init>", "()V", "launchActivity", "", "notificationPartsJson", "", "context", "Landroid/content/Context;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class NotificationsPopupActivityUtil {
    public static final int $stable = 0;

    @NotNull
    public static final NotificationsPopupActivityUtil INSTANCE = new NotificationsPopupActivityUtil();

    private NotificationsPopupActivityUtil() {
    }

    public final void launchActivity(@NotNull String notificationPartsJson, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(notificationPartsJson, "notificationPartsJson");
        Intrinsics.checkNotNullParameter(context, "context");
        Intent intent = new Intent(context, (Class<?>) NotificationsPopupActivity.class);
        intent.putExtra(NotificationsPopupActivity.NOTIFICATION_PARTS, notificationPartsJson);
        intent.putExtra(UDSFullScreenDialogActivity.DISPLAY_STATE, UDSFullScreenDialogDisplayState.LIGHT_WITH_TOOLBAR);
        intent.setFlags(67108864);
        context.startActivity(intent);
    }
}
