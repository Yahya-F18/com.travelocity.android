package com.expedia.bookings.notification;

import android.app.AlarmManager;
import com.activeandroid.query.Delete;
import com.activeandroid.query.Select;
import com.expedia.bookings.androidcommon.utils.Log;
import com.expedia.bookings.notification.Notification;
import com.expedia.bookings.utils.ApiDateUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.joda.time.DateTime;

/* compiled from: NotificationManager.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0010\u0010\u0010\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0010\u0010\u0011\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0010\u0010\u0012\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0010\u0010\u0016\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0017\u001a\u00020\rH\u0016J\u0010\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u000bH\u0016J\b\u0010\u001a\u001a\u00020\rH\u0016J\b\u0010\u001b\u001a\u00020\rH\u0016J\u0010\u0010\u001c\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082D¢\u0006\u0002\n\u0000¨\u0006\u001d"}, m122960d2 = {"Lcom/expedia/bookings/notification/NotificationManager;", "Lcom/expedia/bookings/notification/INotificationManager;", "intentUtils", "Lcom/expedia/bookings/notification/NotificationIntentUtils;", "mgr", "Landroid/app/AlarmManager;", "nm", "Landroid/app/NotificationManager;", "<init>", "(Lcom/expedia/bookings/notification/NotificationIntentUtils;Landroid/app/AlarmManager;Landroid/app/NotificationManager;)V", "LOGGING_TAG", "", "scheduleNotification", "", "notification", "Lcom/expedia/bookings/notification/Notification;", "cancelNotificationIntent", "cancelAndDeleteNotification", "dismissNotification", "findExisting", "hasExisting", "", "setNotificationStatusToDismissed", "scheduleAll", "wasFired", "uniqueId", "cancelAllExpired", "clear", "searchForExistingAndUpdate", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class NotificationManager implements INotificationManager {
    public static final int $stable = 8;

    @NotNull
    private final String LOGGING_TAG;

    @NotNull
    private final NotificationIntentUtils intentUtils;

    @NotNull
    private final AlarmManager mgr;

    @NotNull
    private final android.app.NotificationManager nm;

    public NotificationManager(@NotNull NotificationIntentUtils intentUtils, @NotNull AlarmManager mgr, @NotNull android.app.NotificationManager nm4) {
        Intrinsics.checkNotNullParameter(intentUtils, "intentUtils");
        Intrinsics.checkNotNullParameter(mgr, "mgr");
        Intrinsics.checkNotNullParameter(nm4, "nm");
        this.intentUtils = intentUtils;
        this.mgr = mgr;
        this.nm = nm4;
        this.LOGGING_TAG = "NotificationManager";
    }

    @Override // com.expedia.bookings.notification.INotificationManager
    public void cancelAllExpired() {
        for (Notification notification : new Select().from(Notification.class).where("ExpirationTimeMillis<?", Long.valueOf(System.currentTimeMillis())).execute()) {
            Intrinsics.m123812g(notification);
            cancelAndDeleteNotification(notification);
        }
    }

    @Override // com.expedia.bookings.notification.INotificationManager
    public void cancelAndDeleteNotification(@NotNull Notification notification) {
        Intrinsics.checkNotNullParameter(notification, "notification");
        cancelNotificationIntent(notification);
        notification.delete();
    }

    @Override // com.expedia.bookings.notification.INotificationManager
    public void cancelNotificationIntent(@NotNull Notification notification) {
        Intrinsics.checkNotNullParameter(notification, "notification");
        this.mgr.cancel(this.intentUtils.generateSchedulePendingIntent(notification));
    }

    @Override // com.expedia.bookings.notification.INotificationManager, com.expedia.bookings.androidcommon.Clearable
    public void clear() {
        for (Notification notification : new Select().from(Notification.class).execute()) {
            Intrinsics.m123812g(notification);
            cancelNotificationIntent(notification);
            dismissNotification(notification);
        }
        new Delete().from(Notification.class).execute();
    }

    @Override // com.expedia.bookings.notification.INotificationManager
    public void dismissNotification(@NotNull Notification notification) {
        Intrinsics.checkNotNullParameter(notification, "notification");
        this.nm.cancel(notification.getUniqueId(), 0);
    }

    @Override // com.expedia.bookings.notification.INotificationManager
    public Notification findExisting(@NotNull Notification notification) {
        Intrinsics.checkNotNullParameter(notification, "notification");
        List listExecute = new Select().from(Notification.class).where("UniqueId=? AND NotificationType=?", notification.getUniqueId(), notification.getNotificationType()).limit("1").execute();
        if (listExecute == null || listExecute.size() == 0) {
            return null;
        }
        return (Notification) listExecute.get(0);
    }

    @Override // com.expedia.bookings.notification.INotificationManager
    public boolean hasExisting(@NotNull Notification notification) {
        Intrinsics.checkNotNullParameter(notification, "notification");
        return findExisting(notification) != null;
    }

    @Override // com.expedia.bookings.notification.INotificationManager
    public void scheduleAll() {
        for (Notification notification : new Select().from(Notification.class).where("Status=? AND ExpirationTimeMillis>?", "NEW", Long.valueOf(System.currentTimeMillis())).orderBy("TriggerTimeMillis").execute()) {
            Intrinsics.m123812g(notification);
            scheduleNotification(notification);
        }
    }

    @Override // com.expedia.bookings.notification.INotificationManager
    public void scheduleNotification(@NotNull Notification notification) {
        Intrinsics.checkNotNullParameter(notification, "notification");
        this.mgr.set(0, notification.getTriggerTimeMillis(), this.intentUtils.generateSchedulePendingIntent(notification));
    }

    @Override // com.expedia.bookings.notification.INotificationManager
    public void searchForExistingAndUpdate(@NotNull Notification notification) {
        Intrinsics.checkNotNullParameter(notification, "notification");
        Notification notificationFindExisting = findExisting(notification);
        DateTime dateTime = new DateTime(notification.getTriggerTimeMillis());
        if (notificationFindExisting == null) {
            notification.save();
            Log.m40560i(this.LOGGING_TAG, "New Notification scheduled for " + dateTime);
            return;
        }
        if (Intrinsics.m123810e(notification, notificationFindExisting)) {
            String strConvertMilliSecondsForLogging = ApiDateUtils.convertMilliSecondsForLogging(Long.valueOf(notificationFindExisting.getTriggerTimeMillis()));
            Log.m40560i(this.LOGGING_TAG, "Existing notification found and not updated: scheduled for " + strConvertMilliSecondsForLogging);
            return;
        }
        notification.save();
        notificationFindExisting.delete();
        Log.m40560i(this.LOGGING_TAG, "Existing notification found and updated: scheduled for " + dateTime);
    }

    @Override // com.expedia.bookings.notification.INotificationManager
    public void setNotificationStatusToDismissed(@NotNull Notification notification) {
        Intrinsics.checkNotNullParameter(notification, "notification");
        for (Notification notification2 : new Select().from(Notification.class).where("UniqueId=? AND NotificationType=?", notification.getUniqueId(), notification.getNotificationType()).execute()) {
            notification2.setStatus(Notification.StatusType.DISMISSED);
            notification2.save();
        }
    }

    @Override // com.expedia.bookings.notification.INotificationManager
    public boolean wasFired(@NotNull String uniqueId) {
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        List listExecute = new Select().from(Notification.class).where("UniqueId=?", uniqueId).limit("1").execute();
        Intrinsics.m123812g(listExecute);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listExecute) {
            if (((Notification) obj).getStatus() != Notification.StatusType.NEW) {
                arrayList.add(obj);
            }
        }
        return !arrayList.isEmpty();
    }
}
