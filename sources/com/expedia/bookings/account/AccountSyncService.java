package com.expedia.bookings.account;

import android.content.Intent;
import android.os.IBinder;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AccountSyncService.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016R$\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0005@GX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/bookings/account/AccountSyncService;", "Lcom/expedia/bookings/androidcommon/service/BaseService;", "<init>", "()V", "value", "Lcom/expedia/bookings/account/AccountSyncAdapter;", "syncAdapter", "getSyncAdapter", "()Lcom/expedia/bookings/account/AccountSyncAdapter;", "setSyncAdapter", "(Lcom/expedia/bookings/account/AccountSyncAdapter;)V", "onBind", "Landroid/os/IBinder;", CancelUrlParams.intent, "Landroid/content/Intent;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class AccountSyncService extends Hilt_AccountSyncService {
    public static final int $stable = 8;
    public AccountSyncAdapter syncAdapter;

    @NotNull
    public final AccountSyncAdapter getSyncAdapter() {
        AccountSyncAdapter accountSyncAdapter = this.syncAdapter;
        if (accountSyncAdapter != null) {
            return accountSyncAdapter;
        }
        Intrinsics.m123828w("syncAdapter");
        return null;
    }

    @Override // android.app.Service
    public IBinder onBind(@NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        return getSyncAdapter().getSyncAdapterBinder();
    }

    public final void setSyncAdapter(@NotNull AccountSyncAdapter accountSyncAdapter) {
        Intrinsics.checkNotNullParameter(accountSyncAdapter, "<set-?>");
        this.syncAdapter = accountSyncAdapter;
    }
}
