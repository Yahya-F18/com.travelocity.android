package com.expedia.bookings.notification;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import com.expedia.appstatus.AppStatusProvider;
import com.expedia.bookings.activity.TravelerChatActivity;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.C41405k;
import org.jetbrains.annotations.NotNull;

/* compiled from: SalesforceNotificationValidator.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bJ\b\u0010\f\u001a\u00020\u000bH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, m122960d2 = {"Lcom/expedia/bookings/notification/SalesforceNotificationValidator;", "", "appStatusProvider", "Lcom/expedia/appstatus/AppStatusProvider;", "context", "Landroid/content/Context;", "<init>", "(Lcom/expedia/appstatus/AppStatusProvider;Landroid/content/Context;)V", "shouldShowNotification", "", "url", "", "getActivityOnTop", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class SalesforceNotificationValidator {
    public static final int $stable = 8;

    @NotNull
    private final AppStatusProvider appStatusProvider;

    @NotNull
    private final Context context;

    public SalesforceNotificationValidator(@NotNull AppStatusProvider appStatusProvider, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(appStatusProvider, "appStatusProvider");
        Intrinsics.checkNotNullParameter(context, "context");
        this.appStatusProvider = appStatusProvider;
        this.context = context;
    }

    private final String getActivityOnTop() throws SecurityException {
        Object systemService = this.context.getSystemService("activity");
        Intrinsics.m123813h(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
        List<ActivityManager.RunningTaskInfo> runningTasks = ((ActivityManager) systemService).getRunningTasks(1);
        Intrinsics.m123812g(runningTasks);
        if (runningTasks.isEmpty()) {
            return "";
        }
        ComponentName componentName = runningTasks.get(0).topActivity;
        String className = componentName != null ? componentName.getClassName() : null;
        return className == null ? "" : className;
    }

    public final boolean shouldShowNotification(String url) {
        return this.appStatusProvider.isAppInBackground() || !Intrinsics.m123810e(getActivityOnTop(), TravelerChatActivity.class.getName()) || url == null || !C41405k.m130420y(url, "virtualAgentControl", true);
    }
}
