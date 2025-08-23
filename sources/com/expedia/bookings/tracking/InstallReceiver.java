package com.expedia.bookings.tracking;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.expedia.bookings.androidcommon.receiver.BaseReceiver;
import com.expedia.bookings.androidcommon.utils.Log;
import com.expedia.bookings.utils.Strings;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;

/* loaded from: classes5.dex */
public class InstallReceiver extends BaseReceiver {
    private static final String MAT_DEEPLINK_PARAM = "mat_deeplink=";
    private static final String RECEIVER_FORWARDED = "RECEIVER_FORWARDED";

    @Override // com.expedia.bookings.androidcommon.receiver.BaseReceiver, android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) throws UnsupportedEncodingException {
        super.onReceive(context, intent);
        Log.m40551d("Install receiver called.");
        if (!intent.getBooleanExtra(RECEIVER_FORWARDED, false) && intent.getAction().equals("com.android.vending.INSTALL_REFERRER")) {
            String stringExtra = intent.getStringExtra("referrer");
            Log.m40551d("Referrer value from install: " + stringExtra);
            if (stringExtra != null) {
                try {
                    int iIndexOf = stringExtra.indexOf(MAT_DEEPLINK_PARAM);
                    if (iIndexOf != -1) {
                        int i14 = iIndexOf + 13;
                        int iIndexOf2 = stringExtra.indexOf("&", i14);
                        String strDecode = URLDecoder.decode(iIndexOf2 == -1 ? stringExtra.substring(i14) : stringExtra.substring(i14, iIndexOf2), "UTF-8");
                        Log.m40551d("Referrer deeplink:" + strDecode);
                        if (Strings.isNotEmpty(strDecode)) {
                            Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(strDecode));
                            intent2.addFlags(268468224);
                            context.startActivity(intent2);
                        }
                    }
                } catch (Exception e14) {
                    Log.m40555e("Referrer deeplink error:" + e14.getMessage());
                }
            }
            intent.setComponent(null);
            intent.setPackage(context.getPackageName());
            intent.putExtra(RECEIVER_FORWARDED, true);
            context.sendBroadcast(intent);
        }
    }
}
