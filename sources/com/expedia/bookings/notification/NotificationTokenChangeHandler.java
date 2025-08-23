package com.expedia.bookings.notification;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: NotificationTokenChangeHandler.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/notification/NotificationTokenChangeHandler;", "", "firebaseTokenKeeper", "Lcom/expedia/bookings/notification/FirebaseTokenKeeper;", "<init>", "(Lcom/expedia/bookings/notification/FirebaseTokenKeeper;)V", "handleTokenChange", "", "token", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class NotificationTokenChangeHandler {
    public static final int $stable = 8;

    @NotNull
    private final FirebaseTokenKeeper firebaseTokenKeeper;

    public NotificationTokenChangeHandler(@NotNull FirebaseTokenKeeper firebaseTokenKeeper) {
        Intrinsics.checkNotNullParameter(firebaseTokenKeeper, "firebaseTokenKeeper");
        this.firebaseTokenKeeper = firebaseTokenKeeper;
    }

    public final void handleTokenChange(String token) {
        if (token != null) {
            this.firebaseTokenKeeper.setLatestToken(token);
        }
    }
}
