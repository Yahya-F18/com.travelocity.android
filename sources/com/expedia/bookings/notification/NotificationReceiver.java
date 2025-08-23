package com.expedia.bookings.notification;

import android.content.Context;
import android.content.Intent;
import com.expedia.bookings.androidcommon.receiver.BaseReceiver;
import com.expedia.bookings.androidcommon.utils.Log;
import com.expedia.bookings.itin.tripstore.utils.NotificationTripObserverUtil;
import com.expedia.bookings.notification.Notification;
import com.expedia.bookings.utils.C12889Ui;
import io.reactivex.rxjava3.observers.AbstractC35179c;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes4.dex */
public class NotificationReceiver extends BaseReceiver {
    static final int ACTION_DISMISS = 1;
    static final int ACTION_SCHEDULE = 0;
    static final String EXTRA_ACTION = "EXTRA_ACTION";
    static final String EXTRA_NOTIFICATION = "EXTRA_NOTIFICATION";
    NotificationBuilder notificationBuilder;
    INotificationManager notificationManager;
    NotificationTripObserverUtil notificationTripObserverUtil;
    NotifierProvider notifierProvider;
    NotificationValidator validator;

    private void checkTripValidAndShowNotification(Notification notification) {
        String itinId = notification.getItinId();
        if (itinId != null) {
            this.notificationTripObserverUtil.getFolderObserver(itinId, getTripObserver(notification));
        }
    }

    private Notification findExistingNotification(Notification notification) {
        return this.notificationManager.findExisting(notification);
    }

    @NotNull
    private AbstractC35179c<NotificationTripObserverUtil.Result> getTripObserver(final Notification notification) {
        return new AbstractC35179c<NotificationTripObserverUtil.Result>() { // from class: com.expedia.bookings.notification.NotificationReceiver.1
            @Override // ws3.InterfaceC80856x
            public void onNext(NotificationTripObserverUtil.Result result) {
                if (result == NotificationTripObserverUtil.Result.VALID_NOTIFICATION) {
                    NotificationReceiver.this.scheduleNotification(notification);
                } else {
                    NotificationReceiver.this.notificationManager.cancelNotificationIntent(notification);
                }
            }

            @Override // ws3.InterfaceC80856x
            public void onComplete() {
            }

            @Override // ws3.InterfaceC80856x
            public void onError(Throwable th4) {
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void scheduleNotification(Notification notification) {
        Notification notificationValidate = this.validator.validate(notification);
        if (notificationValidate != null) {
            showNotification(notificationValidate);
        }
    }

    private void showNotification(Notification notification) {
        notification.didNotify();
        this.notifierProvider.provide(notification).start();
    }

    @Override // com.expedia.bookings.androidcommon.receiver.BaseReceiver, android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        super.onReceive(context, intent);
        C12889Ui.getApplication(context).tripComponent().inject(this);
        Notification instanceFromJsonString = this.notificationBuilder.getInstanceFromJsonString(intent.getStringExtra(EXTRA_NOTIFICATION));
        if (instanceFromJsonString != null) {
            Notification notificationFindExistingNotification = findExistingNotification(instanceFromJsonString);
            if (notificationFindExistingNotification == null) {
                Log.m40568w("Unable to find existing notification. Ignoring");
                return;
            }
            if (notificationFindExistingNotification.getExpirationTimeMillis() < System.currentTimeMillis()) {
                this.notificationManager.cancelAndDeleteNotification(notificationFindExistingNotification);
            } else if (intent.getIntExtra(EXTRA_ACTION, 0) != 1) {
                checkTripValidAndShowNotification(notificationFindExistingNotification);
            } else {
                notificationFindExistingNotification.setStatus(Notification.StatusType.DISMISSED);
                notificationFindExistingNotification.save();
            }
        }
    }
}
