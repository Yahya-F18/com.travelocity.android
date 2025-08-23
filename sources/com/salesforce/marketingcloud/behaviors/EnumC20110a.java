package com.salesforce.marketingcloud.behaviors;

import android.annotation.SuppressLint;
import androidx.annotation.NonNull;

@SuppressLint({"UnknownNullness"})
/* renamed from: com.salesforce.marketingcloud.behaviors.a */
/* loaded from: classes11.dex */
public enum EnumC20110a {
    BEHAVIOR_DEVICE_SHUTDOWN("com.salesforce.marketingcloud.DEVICE_SHUTDOWN"),
    BEHAVIOR_DEVICE_BOOT_COMPLETE("com.salesforce.marketingcloud.BOOT_COMPLETE"),
    BEHAVIOR_DEVICE_TIME_ZONE_CHANGED("com.salesforce.marketingcloud.TIME_ZONE_CHANGED"),
    BEHAVIOR_APP_PACKAGE_REPLACED("com.salesforce.marketingcloud.PACKAGE_REPLACED"),
    BEHAVIOR_APP_FOREGROUNDED("com.salesforce.marketingcloud.APP_FOREGROUNDED", true),
    BEHAVIOR_APP_BACKGROUNDED("com.salesforce.marketingcloud.APP_BACKGROUNDED", BEHAVIOR_APP_FOREGROUNDED),
    BEHAVIOR_SDK_REGISTRATION_SEND("com.salesforce.marketingcloud.REGISTRATION_SEND"),
    BEHAVIOR_SDK_PUSH_RECEIVED("com.salesforce.marketingcloud.PUSH_RECEIVED"),
    BEHAVIOR_CUSTOMER_FENCE_MESSAGING_TOGGLED("com.salesforce.marketingcloud.FENCE_MESSAGING_TOGGLED"),
    BEHAVIOR_CUSTOMER_PROXIMITY_MESSAGING_TOGGLED("com.salesforce.marketingcloud.PROXIMITY_MESSAGING_TOGGLED"),
    BEHAVIOR_CUSTOMER_PUSH_MESSAGING_TOGGLED("com.salesforce.marketingcloud.PUSH_MESSAGING_TOGGLED"),
    BEHAVIOR_SDK_NOTIFICATION_OPENED("com.salesforce.marketingcloud.NOTIFICATION_OPENED"),
    BEHAVIOR_SDK_TOKEN_REFRESHED("com.salesforce.marketingcloud.TOKEN_REFRESHED");


    /* renamed from: a */
    @SuppressLint({"NoHardKeywords"})
    public final String f68463a;

    /* renamed from: b */
    public final boolean f68464b;

    /* renamed from: c */
    public final EnumC20110a f68465c;

    EnumC20110a(String str) {
        this(str, false);
    }

    @Override // java.lang.Enum
    @NonNull
    public String toString() {
        return this.f68463a;
    }

    EnumC20110a(String str, EnumC20110a enumC20110a) {
        this.f68463a = str;
        this.f68464b = false;
        this.f68465c = enumC20110a;
    }

    /* renamed from: a */
    public static EnumC20110a m57752a(String str) {
        int i14;
        if (str == null) {
            return null;
        }
        switch (str) {
            case "android.intent.action.TIMEZONE_CHANGED":
                return BEHAVIOR_DEVICE_TIME_ZONE_CHANGED;
            case "android.intent.action.BOOT_COMPLETED":
                return BEHAVIOR_DEVICE_BOOT_COMPLETE;
            case "android.intent.action.MY_PACKAGE_REPLACED":
                return BEHAVIOR_APP_PACKAGE_REPLACED;
            case "android.intent.action.ACTION_SHUTDOWN":
                return BEHAVIOR_DEVICE_SHUTDOWN;
            default:
                for (EnumC20110a enumC20110a : values()) {
                    if (str.equals(enumC20110a.f68463a)) {
                        return enumC20110a;
                    }
                }
                return null;
        }
    }

    EnumC20110a(String str, boolean z14) {
        this.f68463a = str;
        this.f68464b = z14;
        this.f68465c = null;
    }
}
