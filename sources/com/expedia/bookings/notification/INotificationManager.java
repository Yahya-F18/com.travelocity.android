package com.expedia.bookings.notification;

import com.expedia.bookings.androidcommon.Clearable;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: INotificationManager.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH&J\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\u0013\u001a\u00020\u0003H&¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/bookings/notification/INotificationManager;", "Lcom/expedia/bookings/androidcommon/Clearable;", "scheduleAll", "", "cancelAllExpired", "searchForExistingAndUpdate", "notification", "Lcom/expedia/bookings/notification/Notification;", "wasFired", "", "uniqueId", "", "scheduleNotification", "cancelNotificationIntent", "cancelAndDeleteNotification", "dismissNotification", "findExisting", "hasExisting", "setNotificationStatusToDismissed", "clear", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface INotificationManager extends Clearable {
    void cancelAllExpired();

    void cancelAndDeleteNotification(@NotNull Notification notification);

    void cancelNotificationIntent(@NotNull Notification notification);

    @Override // com.expedia.bookings.androidcommon.Clearable
    void clear();

    void dismissNotification(@NotNull Notification notification);

    Notification findExisting(@NotNull Notification notification);

    boolean hasExisting(@NotNull Notification notification);

    void scheduleAll();

    void scheduleNotification(@NotNull Notification notification);

    void searchForExistingAndUpdate(@NotNull Notification notification);

    void setNotificationStatusToDismissed(@NotNull Notification notification);

    boolean wasFired(@NotNull String uniqueId);
}
