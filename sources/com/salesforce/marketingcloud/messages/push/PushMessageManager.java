package com.salesforce.marketingcloud.messages.push;

import androidx.annotation.NonNull;
import com.expedia.analytics.legacy.carnival.model.PushNotificationConstants;
import com.google.firebase.messaging.RemoteMessage;
import com.salesforce.marketingcloud.C20144g;
import com.salesforce.marketingcloud.MCKeep;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public abstract class PushMessageManager {

    /* renamed from: d */
    static final String f69242d = C20144g.m57918a("PushMessageManager");

    /* renamed from: e */
    @NonNull
    public static final String f69243e = "com.salesforce.marketingcloud.messages.push.TOKEN_REFRESHED";

    /* renamed from: f */
    @NonNull
    public static final String f69244f = "com.salesforce.marketingcloud.push.TOKEN_REFRESH_SUCCESSFUL";

    /* renamed from: g */
    @NonNull
    public static final String f69245g = "com.salesforce.marketingcloud.push.TOKEN_SENDER_ID";

    /* renamed from: h */
    @NonNull
    public static final String f69246h = "com.salesforce.marketingcloud.notifications.PUSH_ENABLED";

    /* renamed from: i */
    @NonNull
    public static final String f69247i = "com.salesforce.marketingcloud.push.TOKEN";

    @MCKeep
    public interface PushTokenRefreshListener {
        void onTokenRefreshed(String str);
    }

    @MCKeep
    public interface SilentPushListener {
        void silentPushReceived(@NonNull Map<String, String> map);
    }

    @MCKeep
    public static boolean isMarketingCloudPush(@NonNull RemoteMessage remoteMessage) {
        return remoteMessage != null && isMarketingCloudPush(remoteMessage.getData());
    }

    @MCKeep
    public abstract void disablePush();

    @MCKeep
    public abstract void enablePush();

    @NonNull
    @MCKeep
    public abstract JSONObject getPushDebugInfo();

    @MCKeep
    public abstract String getPushToken();

    @MCKeep
    public abstract boolean handleMessage(@NonNull RemoteMessage remoteMessage);

    @MCKeep
    public abstract boolean handleMessage(@NonNull Map<String, String> map);

    @MCKeep
    public abstract boolean isPushEnabled();

    @MCKeep
    public abstract void registerSilentPushListener(@NonNull SilentPushListener silentPushListener);

    @MCKeep
    public abstract void registerTokenRefreshListener(@NonNull PushTokenRefreshListener pushTokenRefreshListener);

    @MCKeep
    public abstract void setPushToken(@NonNull String str);

    @MCKeep
    public abstract void unregisterSilentPushListener(@NonNull SilentPushListener silentPushListener);

    @MCKeep
    public abstract void unregisterTokenRefreshListener(@NonNull PushTokenRefreshListener pushTokenRefreshListener);

    @MCKeep
    public static boolean isMarketingCloudPush(@NonNull Map<String, String> map) {
        return map != null && PushNotificationConstants.KEY_PUSH_SFMC_PROVIDER_VALUE.equalsIgnoreCase(map.get("_sid"));
    }
}
