package com.onetrust.otpublishers.headless.Internal.Helper;

import android.content.Context;
import androidx.annotation.NonNull;
import com.onetrust.otpublishers.headless.Internal.C19598b;
import com.onetrust.otpublishers.headless.Public.DataModel.OTUXParams;

/* renamed from: com.onetrust.otpublishers.headless.Internal.Helper.a0 */
/* loaded from: classes11.dex */
public class C19544a0 {
    /* renamed from: a */
    public boolean m55088a(@NonNull Context context, @NonNull OTUXParams oTUXParams) {
        boolean z14;
        if (oTUXParams.getUxParam() != null) {
            C19598b.m55444i(context, oTUXParams.getUxParam());
            z14 = true;
        } else {
            z14 = false;
        }
        if (oTUXParams.getOTSDKTheme() != null) {
            C19598b.m55454t(context, oTUXParams.getOTSDKTheme());
        }
        return z14;
    }
}
