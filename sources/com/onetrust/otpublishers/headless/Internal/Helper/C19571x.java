package com.onetrust.otpublishers.headless.Internal.Helper;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import com.onetrust.otpublishers.headless.Internal.C19598b;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Internal.profile.C19602d;
import com.onetrust.otpublishers.headless.Public.DataModel.OTCache;
import com.onetrust.otpublishers.headless.Public.DataModel.OTRenameProfileParams;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import java.util.UUID;
import org.json.JSONException;

/* renamed from: com.onetrust.otpublishers.headless.Internal.Helper.x */
/* loaded from: classes11.dex */
public class C19571x {
    /* renamed from: a */
    public boolean m55307a(@NonNull Context context, @NonNull OTPublishersHeadlessSDK oTPublishersHeadlessSDK, @NonNull OTCache oTCache) throws JSONException {
        if (C19573z.m55339y(context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0).getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            String dataSubjectIdentifier = oTCache.getDataSubjectIdentifier();
            if (dataSubjectIdentifier == null) {
                OTLogger.m55341a(4, "OTCacheHandler", "setDataSubjectIdentifier: Pass a valid identifier.");
                return false;
            }
            OTLogger.m55341a(5, "OTCacheHandler", "This method is now deprecated and replaced with renameProfile().");
            if (C19598b.m55455u(dataSubjectIdentifier)) {
                return oTPublishersHeadlessSDK.switchUserProfile(dataSubjectIdentifier);
            }
            return new C19602d(context).m55484e(OTRenameProfileParams.OTRenameProfileParamsBuilder.newInstance().setOldProfileID("").setNewProfileID(dataSubjectIdentifier).build());
        }
        String dataSubjectIdentifier2 = oTCache.getDataSubjectIdentifier();
        if (dataSubjectIdentifier2 == null) {
            OTLogger.m55341a(4, "OTUtils", "setDataSubjectIdentifier: Pass a valid identifier.");
            return false;
        }
        C19560m c19560m = new C19560m(context);
        if (dataSubjectIdentifier2.isEmpty()) {
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
            String string = sharedPreferences.getString("OT_GENERIC_PROFILE_IDENTIFIER", null);
            if (C19598b.m55455u(string)) {
                string = UUID.randomUUID().toString();
                sharedPreferences.edit().putString("OT_GENERIC_PROFILE_IDENTIFIER", string).apply();
            }
            dataSubjectIdentifier2 = string;
            OTLogger.m55341a(4, "OTUtils", "Generated identifier = " + dataSubjectIdentifier2);
            c19560m.m55221b(1);
        } else {
            c19560m.m55221b(2);
        }
        c19560m.m55224e(dataSubjectIdentifier2);
        c19560m.m55225f();
        return true;
    }
}
