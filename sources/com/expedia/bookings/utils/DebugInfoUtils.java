package com.expedia.bookings.utils;

import android.content.Context;
import android.location.LocationManager;
import com.expedia.account.user.IUserStateManager;
import com.expedia.bookings.BuildConfig;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.androidcommon.utils.DebugUtils;
import com.expedia.bookings.androidcommon.utils.DeviceUtils;
import com.expedia.bookings.data.pos.PointOfSale;
import com.expedia.bookings.platformfeatures.user.IUser;
import com.expedia.bookings.platformfeatures.user.UserLoyaltyMembershipInfo;
import java.util.Locale;
import jr3.C37921a;

/* loaded from: classes5.dex */
public class DebugInfoUtils {
    public static StringBuilder generateEmailBody(Context context, String str, String str2) {
        boolean zIsProviderEnabled;
        IUserStateManager iUserStateManagerUserStateManager = C12889Ui.getApplication(context).appComponent().userStateManager();
        StringBuilder sb4 = new StringBuilder();
        sb4.append("\n\n\n");
        sb4.append("------");
        sb4.append("\n\n");
        sb4.append(context.getString(C9869R.string.app_support_message_body));
        sb4.append("\n\n");
        sb4.append("PACKAGE: ");
        sb4.append(context.getPackageName());
        sb4.append("\n");
        sb4.append("VERSION: ");
        sb4.append(BuildConfig.VERSION_NAME);
        sb4.append("\n");
        sb4.append("CODE: ");
        sb4.append(DeviceUtils.getAppCode(context));
        sb4.append("\n");
        sb4.append("POS: ");
        sb4.append(PointOfSale.getPointOfSale(context).getPointOfSaleId().toString());
        sb4.append("\n");
        sb4.append("LOCALE: ");
        sb4.append(Locale.getDefault().toString());
        sb4.append("\n");
        sb4.append("ABACUS GUID: ");
        sb4.append(str2);
        sb4.append("\n\n");
        sb4.append("MC1 COOKIE: ");
        sb4.append(getMC1CookieStr(context));
        sb4.append("\n\n");
        IUser user = iUserStateManagerUserStateManager.getUserSource().getUser();
        if (iUserStateManagerUserStateManager.isUserAuthenticated() && user != null) {
            String email = user.getPrimaryTraveler().getEmail();
            UserLoyaltyMembershipInfo loyaltyMembershipInformation = user.getLoyaltyMembershipInformation();
            String string = context.getString(C9869R.string.brand_name);
            if (email != null) {
                sb4.append(C37921a.m113651c(context, C9869R.string.email_user_name_TEMPLATE).m113662l("brand", string).m113662l("email", email).m113657b());
                sb4.append("\n");
            }
            if (loyaltyMembershipInformation != null) {
                sb4.append(C37921a.m113651c(context, C9869R.string.user_points_level_TEMPLATE).m113662l("brand", string).m113662l(BranchConstants.BRANCH_EVENT_LEVEL, loyaltyMembershipInformation.getLoyaltyMembershipTier().name()).m113657b());
                sb4.append("\n");
                sb4.append(C37921a.m113651c(context, C9869R.string.user_points_available_TEMPLATE).m113662l("brand", string).m113662l("points_amount", String.valueOf(loyaltyMembershipInformation.getLoyaltyPointsAvailable())).m113657b());
                sb4.append("\n");
                sb4.append(C37921a.m113651c(context, C9869R.string.user_points_pending_TEMPLATE).m113662l("brand", string).m113662l("points_amount", String.valueOf(loyaltyMembershipInformation.getLoyaltyPointsPending())).m113657b());
                sb4.append("\n");
            }
            sb4.append(C37921a.m113651c(context, C9869R.string.account_sign_in_method_TEMPLATE).m113662l("sign_in_method", iUserStateManagerUserStateManager.getSignInType().name()).m113657b());
            sb4.append("\n\n");
        }
        LocationManager locationManager = (LocationManager) context.getSystemService("location");
        if (locationManager != null) {
            boolean zIsProviderEnabled2 = false;
            try {
                zIsProviderEnabled = locationManager.isProviderEnabled("gps");
            } catch (Exception unused) {
                zIsProviderEnabled = false;
            }
            try {
                zIsProviderEnabled2 = locationManager.isProviderEnabled("network");
            } catch (Exception unused2) {
            }
            sb4.append("Location Services: GPS=" + zIsProviderEnabled + ", Network=" + zIsProviderEnabled2);
            sb4.append("\n\n");
            if (str != null && !str.isEmpty()) {
                sb4.append("Firebase Push Token: " + str);
                sb4.append("\n\n");
            }
        }
        sb4.append(DebugUtils.getBuildInfo());
        return sb4;
    }

    public static String getMC1CookieStr(Context context) {
        return C12889Ui.getApplication(context).appComponent().persistentCookieManager().getMC1CookieValue(C12889Ui.getApplication(context).appComponent().endpointProvider().getE3EndpointAsHttpUrl());
    }
}
