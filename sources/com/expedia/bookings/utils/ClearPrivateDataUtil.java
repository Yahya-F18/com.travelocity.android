package com.expedia.bookings.utils;

import android.content.Context;
import android.webkit.CookieManager;
import android.webkit.WebStorage;
import androidx.preference.C4636b;
import com.expedia.account.user.IUserStateManager;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.androidcommon.data.C10185Db;
import com.expedia.bookings.androidcommon.utils.Log;
import com.expedia.bookings.data.AppDatabase;
import com.expedia.bookings.launch.profilecompleteness.ProfileCompletenessFlags;
import com.expedia.p125lx.common.LXUtils;
import com.expedia.p125lx.search.suggestion.LXSearchDataProvider;

/* loaded from: classes5.dex */
public class ClearPrivateDataUtil {
    public static void clear(Context context) {
        Log.m40559i("Clearing all private data!");
        new ProfileCompletenessFlags(C12889Ui.getApplication(context).appComponent().uniquePersistenceProvider()).setFlagsToDefaultState();
        IUserStateManager iUserStateManagerUserStateManager = C12889Ui.getApplication(context).appComponent().userStateManager();
        final AppDatabase appDatabaseProvideAppDatabase = C12889Ui.getApplication(context).appComponent().provideAppDatabase();
        C12889Ui.getApplication(context).tripComponent().tripSyncManager().clearTripFolders();
        if (iUserStateManagerUserStateManager.isUserAuthenticated()) {
            iUserStateManagerUserStateManager.signOut("ClearPrivateDataUtil clear");
        } else {
            C12889Ui.getApplication(context).appComponent().hotelFavoritesCache().clear();
        }
        new LXSearchDataProvider(C12889Ui.getApplication(context).appComponent().provideFetchResources(), C12889Ui.getApplication(context).appComponent().jsonUtilProvider(), C12889Ui.getApplication(context).appComponent().stringSource(), C12889Ui.getApplication(context).appComponent().itinFilters(), C12889Ui.getApplication(context).appComponent().dateTimeSource(), LXUtils.INSTANCE).clearSearchData();
        C12889Ui.getApplication(context).appComponent().persistentCookieManager().clear();
        try {
            CookieManager.getInstance().removeAllCookies(null);
        } catch (Exception e14) {
            Log.m40556e("CookieManager.getInstance()", e14.toString());
        }
        C12889Ui.getApplication(context).appComponent().platformDeviceCookieUtil().setupCookies();
        C10185Db c10185Db = C10185Db.sharedInstance;
        c10185Db.deleteCachedFlightRoutes(context);
        c10185Db.clear();
        new SuggestionV4Utils(context).deleteCachedSuggestions();
        SearchParamsHistoryUtil.deleteCachedSearchParams(context);
        WebStorage.getInstance().deleteAllData();
        new Thread() { // from class: com.expedia.bookings.utils.ClearPrivateDataUtil.1
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                appDatabaseProvideAppDatabase.flightsRecentSearchDAO().clear();
                appDatabaseProvideAppDatabase.packagesRecentSearchDAO().clearPackagesData();
            }
        }.start();
        C4636b.m22110a(context).edit().remove(context.getString(C9869R.string.preference_saved_guest_booked_itineraries)).apply();
    }
}
