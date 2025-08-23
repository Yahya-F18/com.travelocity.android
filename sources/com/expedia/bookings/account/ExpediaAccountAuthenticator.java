package com.expedia.bookings.account;

import android.accounts.AbstractAccountAuthenticator;
import android.accounts.Account;
import android.accounts.AccountAuthenticatorResponse;
import android.accounts.AccountManager;
import android.accounts.NetworkErrorException;
import android.accounts.OnAccountsUpdateListener;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.expedia.account.user.IUserStateManager;
import com.expedia.bookings.activity.AccountLibActivity;
import com.expedia.bookings.activity.UniversalLoginActivity;
import com.expedia.bookings.androidcommon.signin.AccountTab;
import com.expedia.bookings.dagger.AppComponent;
import com.expedia.bookings.data.user.UserStateManager;
import com.expedia.bookings.utils.C12889Ui;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expedia.util.UniversalLoginExposureTracking;
import com.expedia.util.UniversalLoginFeatureFilter;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes3.dex */
public class ExpediaAccountAuthenticator extends AbstractAccountAuthenticator implements OnAccountsUpdateListener {
    private Context mContext;
    private UniversalLoginFeatureFilter ulFeatureFilter;
    private UniversalLoginExposureTracking universalLoginExposureTracking;
    private IUserStateManager userStateManager;

    public ExpediaAccountAuthenticator(Context context) {
        super(context);
        this.mContext = context;
        AppComponent appComponent = C12889Ui.getApplication(context).appComponent();
        this.userStateManager = appComponent.userStateManager();
        this.ulFeatureFilter = appComponent.universalLoginFeatureFilter();
        this.universalLoginExposureTracking = appComponent.universalLoginExposureTracking();
        AccountManager.get(this.mContext).addOnAccountsUpdatedListener(this, null, true);
    }

    @NotNull
    private Bundle getAuthenticatedToken(Account account) {
        Bundle bundle = new Bundle();
        String tuidString = this.userStateManager.getUserSource().getUser().getTuidString();
        if (TextUtils.isEmpty(tuidString)) {
            bundle.putInt("errorCode", 1);
            bundle.putString("errorMessage", "Could not get user information.");
            return bundle;
        }
        bundle.putString("authAccount", account.name);
        bundle.putString("accountType", account.type);
        bundle.putString("authtoken", tuidString);
        return bundle;
    }

    private String getDefaultULView(Bundle bundle) {
        return bundle == null ? UniversalLoginActivity.SIGN_IN_VIEW : bundle.containsKey(UniversalLoginActivity.DEFAULT_VIEW_KEY) ? bundle.getString(UniversalLoginActivity.DEFAULT_VIEW_KEY) : (!bundle.containsKey(AccountLibActivity.ARG_INITIAL_TAB) || bundle.getString(AccountLibActivity.ARG_INITIAL_TAB).equals(AccountTab.SIGN_IN.name())) ? UniversalLoginActivity.SIGN_IN_VIEW : UniversalLoginActivity.SIGN_UP_VIEW;
    }

    @NotNull
    private Bundle sendUserToLoginActivity(AccountAuthenticatorResponse accountAuthenticatorResponse, Bundle bundle) {
        Bundle bundle2 = new Bundle();
        this.universalLoginExposureTracking.trackExposure();
        if (!this.ulFeatureFilter.useUniversalLogin()) {
            Intent intentCreateIntent = AccountLibActivity.createIntent(this.mContext, bundle);
            intentCreateIntent.putExtra("accountAuthenticatorResponse", accountAuthenticatorResponse);
            bundle2.putParcelable(CancelUrlParams.intent, intentCreateIntent);
            return bundle2;
        }
        bundle.putString(UniversalLoginActivity.DEFAULT_VIEW_KEY, getDefaultULView(bundle));
        Intent intentCreateIntent2 = UniversalLoginActivity.createIntent(this.mContext, bundle);
        intentCreateIntent2.putExtra("accountAuthenticatorResponse", accountAuthenticatorResponse);
        bundle2.putParcelable(CancelUrlParams.intent, intentCreateIntent2);
        return bundle2;
    }

    @Override // android.accounts.AbstractAccountAuthenticator
    public Bundle addAccount(AccountAuthenticatorResponse accountAuthenticatorResponse, String str, String str2, String[] strArr, Bundle bundle) throws NetworkErrorException {
        return sendUserToLoginActivity(accountAuthenticatorResponse, bundle);
    }

    @Override // android.accounts.AbstractAccountAuthenticator
    public Bundle confirmCredentials(AccountAuthenticatorResponse accountAuthenticatorResponse, Account account, Bundle bundle) throws NetworkErrorException {
        return null;
    }

    @Override // android.accounts.AbstractAccountAuthenticator
    public Bundle editProperties(AccountAuthenticatorResponse accountAuthenticatorResponse, String str) {
        return null;
    }

    @Override // android.accounts.AbstractAccountAuthenticator
    public Bundle getAccountRemovalAllowed(AccountAuthenticatorResponse accountAuthenticatorResponse, Account account) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("booleanResult", true);
        return bundle;
    }

    @Override // android.accounts.AbstractAccountAuthenticator
    public Bundle getAuthToken(AccountAuthenticatorResponse accountAuthenticatorResponse, Account account, String str, Bundle bundle) throws NetworkErrorException {
        return this.userStateManager.isUserAuthenticated() ? getAuthenticatedToken(account) : sendUserToLoginActivity(accountAuthenticatorResponse, bundle);
    }

    @Override // android.accounts.AbstractAccountAuthenticator
    public String getAuthTokenLabel(String str) {
        return null;
    }

    @Override // android.accounts.AbstractAccountAuthenticator
    public Bundle hasFeatures(AccountAuthenticatorResponse accountAuthenticatorResponse, Account account, String[] strArr) throws NetworkErrorException {
        return null;
    }

    @Override // android.accounts.OnAccountsUpdateListener
    public void onAccountsUpdated(Account[] accountArr) {
        C12889Ui.getApplication(this.mContext).appComponent().userStateManager().onLoginAccountsChanged();
    }

    @Override // android.accounts.AbstractAccountAuthenticator
    public Bundle updateCredentials(AccountAuthenticatorResponse accountAuthenticatorResponse, Account account, String str, Bundle bundle) throws NetworkErrorException {
        return null;
    }

    public ExpediaAccountAuthenticator(Context context, UserStateManager userStateManager, UniversalLoginFeatureFilter universalLoginFeatureFilter, UniversalLoginExposureTracking universalLoginExposureTracking) {
        super(context);
        this.mContext = context;
        this.userStateManager = userStateManager;
        this.ulFeatureFilter = universalLoginFeatureFilter;
        this.universalLoginExposureTracking = universalLoginExposureTracking;
    }
}
