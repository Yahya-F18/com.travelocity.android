package com.salesforce.marketingcloud;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import com.salesforce.marketingcloud.behaviors.EnumC20110a;

@SuppressLint({"UnknownNullness"})
/* loaded from: classes11.dex */
public class MCReceiver extends BroadcastReceiver {

    /* renamed from: a */
    public static final String f68123a = "com.salesforce.marketingcloud.WAKE_FOR_ALARM";

    /* renamed from: b */
    private static final String f68124b = "alarmName";

    /* renamed from: c */
    private static final String f68125c = C20144g.m57918a("MCReceiver");

    /* renamed from: a */
    public static Intent m57529a(@NonNull Context context, String str) {
        return new Intent(context, (Class<?>) MCReceiver.class).setAction(context.getApplicationContext().getPackageName() + TypeaheadConstants.DOT_VALUE + "com.salesforce.marketingcloud.WAKE_FOR_ALARM").putExtra(f68124b, str);
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String strReplaceFirst;
        String action = intent.getAction();
        if (TextUtils.isEmpty(action)) {
            C20144g.m57923a(f68125c, "Action was empty %s", intent.toString());
        }
        strReplaceFirst = action.replaceFirst(context.getApplicationContext().getPackageName() + TypeaheadConstants.DOT_VALUE, "");
        C20144g.m57934d(f68125c, "onReceive with action: %s", strReplaceFirst);
        strReplaceFirst.getClass();
        switch (strReplaceFirst) {
            case "android.intent.action.AIRPLANE_MODE":
            case "android.intent.action.TIMEZONE_CHANGED":
            case "android.intent.action.BOOT_COMPLETED":
            case "android.intent.action.MY_PACKAGE_REPLACED":
            case "android.intent.action.ACTION_SHUTDOWN":
                EnumC20110a enumC20110aM57752a = EnumC20110a.m57752a(strReplaceFirst);
                if (enumC20110aM57752a != null) {
                    MCService.m57530a(context, enumC20110aM57752a, intent.getExtras());
                    break;
                }
                break;
            case "com.salesforce.marketingcloud.WAKE_FOR_ALARM":
                MCService.m57532a(context, intent.getStringExtra(f68124b));
                break;
        }
    }
}
