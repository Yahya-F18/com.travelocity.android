package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.banner.notificationsPopup.NotificationsPopupActivity;
import com.expedia.bookings.androidcommon.banner.notificationsPopup.NotificationsPopupScope;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: NotificationsPopupComponent.kt */
@NotificationsPopupScope
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001:\u0001\u0006J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/bookings/dagger/NotificationsPopupComponent;", "", "inject", "", "notificationsPopupActivity", "Lcom/expedia/bookings/androidcommon/banner/notificationsPopup/NotificationsPopupActivity;", "Factory", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface NotificationsPopupComponent {

    /* compiled from: NotificationsPopupComponent.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/bookings/dagger/NotificationsPopupComponent$Factory;", "", "create", "Lcom/expedia/bookings/dagger/NotificationsPopupComponent;", "activity", "Lcom/expedia/bookings/androidcommon/banner/notificationsPopup/NotificationsPopupActivity;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public interface Factory {
        @NotNull
        NotificationsPopupComponent create(@NotNull NotificationsPopupActivity activity);
    }

    void inject(@NotNull NotificationsPopupActivity notificationsPopupActivity);
}
