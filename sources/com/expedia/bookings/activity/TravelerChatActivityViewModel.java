package com.expedia.bookings.activity;

import androidx.view.AbstractC4086d1;
import com.expedia.bookings.notification.FirebaseTokenKeeper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TravelerChatActivityViewModel.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/activity/TravelerChatActivityViewModel;", "Landroidx/lifecycle/d1;", "Lcom/expedia/bookings/notification/FirebaseTokenKeeper;", "firebaseTokenKeeper", "<init>", "(Lcom/expedia/bookings/notification/FirebaseTokenKeeper;)V", "Lcom/expedia/bookings/notification/FirebaseTokenKeeper;", "getFirebaseTokenKeeper", "()Lcom/expedia/bookings/notification/FirebaseTokenKeeper;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class TravelerChatActivityViewModel extends AbstractC4086d1 {
    public static final int $stable = 8;

    @NotNull
    private final FirebaseTokenKeeper firebaseTokenKeeper;

    public TravelerChatActivityViewModel(@NotNull FirebaseTokenKeeper firebaseTokenKeeper) {
        Intrinsics.checkNotNullParameter(firebaseTokenKeeper, "firebaseTokenKeeper");
        this.firebaseTokenKeeper = firebaseTokenKeeper;
    }

    @NotNull
    public final FirebaseTokenKeeper getFirebaseTokenKeeper() {
        return this.firebaseTokenKeeper;
    }
}
