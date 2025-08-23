package com.expedia.analytics.platformentry;

import com.expedia.analytics.legacy.carnival.model.PushNotificationConstants;
import kotlin.Metadata;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.Query;
import ws3.AbstractC80858z;

/* compiled from: PlatformEntryApi.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\r\bf\u0018\u00002\u00020\u0001J9\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00072\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0006\u001a\u00020\u0004H'¢\u0006\u0004\b\n\u0010\u000bJo\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00072\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\f\u001a\u00020\u00022\b\b\u0003\u0010\r\u001a\u00020\u00022\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u00022\b\b\u0003\u0010\u0010\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0006\u001a\u00020\u0004H'¢\u0006\u0004\b\u0011\u0010\u0012J\u008b\u0001\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00072\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\f\u001a\u00020\u00022\b\b\u0003\u0010\r\u001a\u00020\u00022\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u00022\b\b\u0003\u0010\u0013\u001a\u00020\u00042\b\b\u0003\u0010\u0015\u001a\u00020\u00142\b\b\u0003\u0010\u0016\u001a\u00020\u00022\b\b\u0003\u0010\u0017\u001a\u00020\u00022\b\b\u0003\u0010\u0010\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0006\u001a\u00020\u0004H'¢\u0006\u0004\b\u0018\u0010\u0019Jc\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00072\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\f\u001a\u00020\u00022\b\b\u0003\u0010\r\u001a\u00020\u00022\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u00022\b\b\u0003\u0010\u0010\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0006\u001a\u00020\u0004H'¢\u0006\u0004\b\u001a\u0010\u001bJc\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00072\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\f\u001a\u00020\u00022\b\b\u0003\u0010\r\u001a\u00020\u00022\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u00022\b\b\u0003\u0010\u0010\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0006\u001a\u00020\u0004H'¢\u0006\u0004\b\u001c\u0010\u001bJY\u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00072\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u001d\u001a\u00020\u00022\n\b\u0003\u0010\u001e\u001a\u0004\u0018\u00010\u00022\b\b\u0003\u0010\r\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0006\u001a\u00020\u0004H'¢\u0006\u0004\b\u001f\u0010 ¨\u0006!"}, m122960d2 = {"Lcom/expedia/analytics/platformentry/PlatformEntryApi;", "", "", "appOpenType", "", "bringToFocus", "firstAppOpen", "Lws3/z;", "Lretrofit2/Response;", "", "appOpensViaLauncherIcon", "(Ljava/lang/String;ZZ)Lws3/z;", "service", PlatformEntrySystemEvent.DATA_INCOMING_URL, "destinationUrl", "resolvedUrl", "referer", "appOpensViaDeeplink", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZ)Lws3/z;", "firstLaunch", "", "clickTimeStamp", "posbackUrl", "referrer", "appOpensViaBranchDeeplink", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZ)Lws3/z;", "appOpensViaButtonDeeplink", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZ)Lws3/z;", "appOpensViaFacebookDeeplink", "mktCode", "mktCodeDetail", "appOpensViaNotification", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZ)Lws3/z;", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface PlatformEntryApi {

    /* compiled from: PlatformEntryApi.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ AbstractC80858z appOpensViaBranchDeeplink$default(PlatformEntryApi platformEntryApi, String str, String str2, String str3, String str4, boolean z14, long j14, String str5, String str6, String str7, boolean z15, boolean z16, int i14, Object obj) {
            String str8;
            boolean z17;
            String str9;
            String str10;
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: appOpensViaBranchDeeplink");
            }
            if ((i14 & 1) != 0) {
                str = AppOpenType.BRANCH_DEEPLINK.getValue();
            }
            if ((i14 & 2) != 0) {
                str2 = "branch";
            }
            if ((i14 & 4) != 0) {
                str3 = "";
            }
            if ((i14 & 8) != 0) {
                str4 = null;
            }
            if ((i14 & 16) != 0) {
                z14 = false;
            }
            if ((i14 & 32) != 0) {
                j14 = 0;
            }
            if ((i14 & 64) != 0) {
                str5 = "";
            }
            if ((i14 & 128) != 0) {
                str6 = "";
            }
            if ((i14 & 256) != 0) {
                str8 = "";
                str10 = str5;
                z17 = z15;
                str9 = str6;
            } else {
                str8 = str7;
                z17 = z15;
                str9 = str6;
                str10 = str5;
            }
            long j15 = j14;
            boolean z18 = z14;
            return platformEntryApi.appOpensViaBranchDeeplink(str, str2, str3, str4, z18, j15, str10, str9, str8, z17, z16);
        }

        public static /* synthetic */ AbstractC80858z appOpensViaButtonDeeplink$default(PlatformEntryApi platformEntryApi, String str, String str2, String str3, String str4, String str5, boolean z14, boolean z15, int i14, Object obj) {
            String str6;
            boolean z16;
            String str7;
            String str8;
            String str9;
            PlatformEntryApi platformEntryApi2;
            String str10;
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: appOpensViaButtonDeeplink");
            }
            if ((i14 & 1) != 0) {
                str = AppOpenType.BUTTON_DEEPLINK.getValue();
            }
            if ((i14 & 2) != 0) {
                str2 = "button";
            }
            if ((i14 & 4) != 0) {
                str3 = "";
            }
            if ((i14 & 8) != 0) {
                str4 = null;
            }
            if ((i14 & 16) != 0) {
                str6 = "";
                str9 = str3;
                z16 = z14;
                str10 = str;
                str7 = str4;
                str8 = str2;
                platformEntryApi2 = platformEntryApi;
            } else {
                str6 = str5;
                z16 = z14;
                str7 = str4;
                str8 = str2;
                str9 = str3;
                platformEntryApi2 = platformEntryApi;
                str10 = str;
            }
            return platformEntryApi2.appOpensViaButtonDeeplink(str10, str8, str9, str7, str6, z16, z15);
        }

        public static /* synthetic */ AbstractC80858z appOpensViaDeeplink$default(PlatformEntryApi platformEntryApi, String str, String str2, String str3, String str4, String str5, String str6, boolean z14, boolean z15, int i14, Object obj) {
            String str7;
            boolean z16;
            String str8;
            String str9;
            String str10;
            String str11;
            String str12;
            PlatformEntryApi platformEntryApi2;
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: appOpensViaDeeplink");
            }
            if ((i14 & 1) != 0) {
                str = AppOpenType.UNIVERSAL_DEEPLINK.getValue();
            }
            if ((i14 & 2) != 0) {
                str2 = "universal";
            }
            if ((i14 & 4) != 0) {
                str3 = "";
            }
            if ((i14 & 8) != 0) {
                str4 = null;
            }
            if ((i14 & 16) != 0) {
                str5 = null;
            }
            if ((i14 & 32) != 0) {
                str7 = "";
                str10 = str4;
                z16 = z14;
                str12 = str2;
                str8 = str5;
                platformEntryApi2 = platformEntryApi;
                str9 = str3;
                str11 = str;
            } else {
                str7 = str6;
                z16 = z14;
                str8 = str5;
                str9 = str3;
                str10 = str4;
                str11 = str;
                str12 = str2;
                platformEntryApi2 = platformEntryApi;
            }
            return platformEntryApi2.appOpensViaDeeplink(str11, str12, str9, str10, str8, str7, z16, z15);
        }

        public static /* synthetic */ AbstractC80858z appOpensViaFacebookDeeplink$default(PlatformEntryApi platformEntryApi, String str, String str2, String str3, String str4, String str5, boolean z14, boolean z15, int i14, Object obj) {
            String str6;
            boolean z16;
            String str7;
            String str8;
            String str9;
            PlatformEntryApi platformEntryApi2;
            String str10;
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: appOpensViaFacebookDeeplink");
            }
            if ((i14 & 1) != 0) {
                str = AppOpenType.FACEBOOK_DEEPLINK.getValue();
            }
            if ((i14 & 2) != 0) {
                str2 = "facebook";
            }
            if ((i14 & 4) != 0) {
                str3 = "";
            }
            if ((i14 & 8) != 0) {
                str4 = null;
            }
            if ((i14 & 16) != 0) {
                str6 = "";
                str9 = str3;
                z16 = z14;
                str10 = str;
                str7 = str4;
                str8 = str2;
                platformEntryApi2 = platformEntryApi;
            } else {
                str6 = str5;
                z16 = z14;
                str7 = str4;
                str8 = str2;
                str9 = str3;
                platformEntryApi2 = platformEntryApi;
                str10 = str;
            }
            return platformEntryApi2.appOpensViaFacebookDeeplink(str10, str8, str9, str7, str6, z16, z15);
        }

        public static /* synthetic */ AbstractC80858z appOpensViaLauncherIcon$default(PlatformEntryApi platformEntryApi, String str, boolean z14, boolean z15, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: appOpensViaLauncherIcon");
            }
            if ((i14 & 1) != 0) {
                str = AppOpenType.MANUAL.getValue();
            }
            return platformEntryApi.appOpensViaLauncherIcon(str, z14, z15);
        }

        public static /* synthetic */ AbstractC80858z appOpensViaNotification$default(PlatformEntryApi platformEntryApi, String str, String str2, String str3, String str4, boolean z14, boolean z15, int i14, Object obj) {
            String str5;
            boolean z16;
            String str6;
            String str7;
            String str8;
            PlatformEntryApi platformEntryApi2;
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: appOpensViaNotification");
            }
            if ((i14 & 1) != 0) {
                str = AppOpenType.PUSH_NOTIFICATION.getValue();
            }
            if ((i14 & 2) != 0) {
                str2 = "";
            }
            if ((i14 & 4) != 0) {
                str3 = "";
            }
            if ((i14 & 8) != 0) {
                str5 = "";
                str8 = str2;
                z16 = z14;
                platformEntryApi2 = platformEntryApi;
                str6 = str3;
                str7 = str;
            } else {
                str5 = str4;
                z16 = z14;
                str6 = str3;
                str7 = str;
                str8 = str2;
                platformEntryApi2 = platformEntryApi;
            }
            return platformEntryApi2.appOpensViaNotification(str7, str8, str6, str5, z16, z15);
        }
    }

    @GET("/cgp/simple/pev")
    @NotNull
    AbstractC80858z<Response<Unit>> appOpensViaBranchDeeplink(@NotNull @Query("app_open_type") String appOpenType, @NotNull @Query("service") String service, @Header("incoming_url") @NotNull String incomingUrl, @Header("destination_url") String destinationUrl, @Header("branch_first_launch") boolean firstLaunch, @Header("branch_timestamp") long clickTimeStamp, @Header("branch_posback_url") @NotNull String posbackUrl, @Header("branch_referrer") @NotNull String referrer, @Header("Referer") @NotNull String referer, @Header("bring_to_focus") boolean bringToFocus, @Header("first_app_open") boolean firstAppOpen);

    @GET("cgp/simple/pev")
    @NotNull
    AbstractC80858z<Response<Unit>> appOpensViaButtonDeeplink(@NotNull @Query("app_open_type") String appOpenType, @NotNull @Query("service") String service, @Header("incoming_url") @NotNull String incomingUrl, @Header("destination_url") String destinationUrl, @Header("Referer") @NotNull String referer, @Header("bring_to_focus") boolean bringToFocus, @Header("first_app_open") boolean firstAppOpen);

    @GET("/cgp/simple/pev")
    @NotNull
    AbstractC80858z<Response<Unit>> appOpensViaDeeplink(@NotNull @Query("app_open_type") String appOpenType, @NotNull @Query("service") String service, @Header("incoming_url") @NotNull String incomingUrl, @Header("destination_url") String destinationUrl, @Header("resolved_url") String resolvedUrl, @Header("Referer") @NotNull String referer, @Header("bring_to_focus") boolean bringToFocus, @Header("first_app_open") boolean firstAppOpen);

    @GET("cgp/simple/pev")
    @NotNull
    AbstractC80858z<Response<Unit>> appOpensViaFacebookDeeplink(@NotNull @Query("app_open_type") String appOpenType, @NotNull @Query("service") String service, @Header("incoming_url") @NotNull String incomingUrl, @Header("destination_url") String destinationUrl, @Header("Referer") @NotNull String referer, @Header("bring_to_focus") boolean bringToFocus, @Header("first_app_open") boolean firstAppOpen);

    @GET("/cgp/simple/pev")
    @NotNull
    AbstractC80858z<Response<Unit>> appOpensViaLauncherIcon(@NotNull @Query("app_open_type") String appOpenType, @Header("bring_to_focus") boolean bringToFocus, @Header("first_app_open") boolean firstAppOpen);

    @GET("/cgp/simple/pev")
    @NotNull
    AbstractC80858z<Response<Unit>> appOpensViaNotification(@NotNull @Query("app_open_type") String appOpenType, @NotNull @Query(PushNotificationConstants.KEY_PAYLOAD_MARKETING) String mktCode, @Query(PushNotificationConstants.KEY_PAYLOAD_MARKETING_DETAIL) String mktCodeDetail, @Header("incoming_url") @NotNull String incomingUrl, @Header("bring_to_focus") boolean bringToFocus, @Header("first_app_open") boolean firstAppOpen);
}
