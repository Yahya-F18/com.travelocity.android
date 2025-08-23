package com.expedia.bookings.data.user;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.accounts.AccountManagerCallback;
import android.accounts.AccountManagerFuture;
import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import com.expedia.analytics.clickstream.ClickstreamConstants;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AccountLoginProvider.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\u0006\u001a\f\u0012\u0006\b\u0001\u0012\u00020\b\u0018\u00010\u00072\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJB\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017Ja\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00192\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\n2\u0010\u0010\u001b\u001a\f\u0012\u0006\b\u0001\u0012\u00020\n\u0018\u00010\u00072\b\u0010\u001c\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017¢\u0006\u0002\u0010\u001dR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, m122960d2 = {"Lcom/expedia/bookings/data/user/AccountLoginProvider;", "", "manager", "Landroid/accounts/AccountManager;", "<init>", "(Landroid/accounts/AccountManager;)V", "getAccountsByType", "", "Landroid/accounts/Account;", "type", "", "(Ljava/lang/String;)[Landroid/accounts/Account;", "getAuthToken", "", ClickstreamConstants.ACCOUNT_CATEGORY, "accountType", UrlParamsAndKeys.optionsParam, "Landroid/os/Bundle;", "activity", "Landroid/app/Activity;", "callback", "Landroid/accounts/AccountManagerCallback;", "handler", "Landroid/os/Handler;", "addAccount", "Landroid/accounts/AccountManagerFuture;", "authTokenType", "requiredFeatures", "addAccountOptions", "(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Landroid/os/Bundle;Landroid/app/Activity;Landroid/accounts/AccountManagerCallback;Landroid/os/Handler;)Landroid/accounts/AccountManagerFuture;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class AccountLoginProvider {
    public static final int $stable = 8;

    @NotNull
    private final AccountManager manager;

    public AccountLoginProvider(@NotNull AccountManager manager) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        this.manager = manager;
    }

    public final AccountManagerFuture<Bundle> addAccount(@NotNull String accountType, @NotNull String authTokenType, String[] requiredFeatures, Bundle addAccountOptions, @NotNull Activity activity, AccountManagerCallback<Bundle> callback, Handler handler) {
        Intrinsics.checkNotNullParameter(accountType, "accountType");
        Intrinsics.checkNotNullParameter(authTokenType, "authTokenType");
        Intrinsics.checkNotNullParameter(activity, "activity");
        return this.manager.addAccount(accountType, authTokenType, requiredFeatures, addAccountOptions, activity, callback, handler);
    }

    public final Account[] getAccountsByType(@NotNull String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return this.manager.getAccountsByType(type);
    }

    public final void getAuthToken(@NotNull Account account, @NotNull String accountType, Bundle options, @NotNull Activity activity, AccountManagerCallback<Bundle> callback, Handler handler) {
        Intrinsics.checkNotNullParameter(account, "account");
        Intrinsics.checkNotNullParameter(accountType, "accountType");
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.manager.getAuthToken(account, accountType, options, activity, callback, handler);
    }
}
