package com.expedia.android.foundation.remotelogger.model;

import com.salesforce.marketingcloud.storage.p158db.C20314k;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: GlobalProperties.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0016\u0018\u00002\u00020\u0001:\u0003\u0015\u0016\u0017B\u0005¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0010X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/android/foundation/remotelogger/model/GlobalProperties;", "Lcom/expedia/android/foundation/remotelogger/model/Properties;", "()V", "app", "Lcom/expedia/android/foundation/remotelogger/model/GlobalProperties$App;", "getApp", "()Lcom/expedia/android/foundation/remotelogger/model/GlobalProperties$App;", "setApp", "(Lcom/expedia/android/foundation/remotelogger/model/GlobalProperties$App;)V", "device", "Lcom/expedia/android/foundation/remotelogger/model/GlobalProperties$Device;", "getDevice", "()Lcom/expedia/android/foundation/remotelogger/model/GlobalProperties$Device;", "setDevice", "(Lcom/expedia/android/foundation/remotelogger/model/GlobalProperties$Device;)V", "remoteLoggerSdk", "Lcom/expedia/android/foundation/remotelogger/model/GlobalProperties$RemoteLoggerSdk;", "getRemoteLoggerSdk", "()Lcom/expedia/android/foundation/remotelogger/model/GlobalProperties$RemoteLoggerSdk;", "setRemoteLoggerSdk", "(Lcom/expedia/android/foundation/remotelogger/model/GlobalProperties$RemoteLoggerSdk;)V", "App", "Device", "RemoteLoggerSdk", "remote-logger_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public class GlobalProperties implements Properties {
    public App app;
    public Device device;
    public RemoteLoggerSdk remoteLoggerSdk;

    /* compiled from: GlobalProperties.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\b\u0016\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/android/foundation/remotelogger/model/GlobalProperties$App;", "", "name", "", "id", "versionName", "versionNumber", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "getId", "()Ljava/lang/String;", "getName", "getVersionName", "getVersionNumber", "()I", "remote-logger_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
    public static class App {

        @NotNull
        private final String id;

        @NotNull
        private final String name;

        @NotNull
        private final String versionName;
        private final int versionNumber;

        public App(@NotNull String name, @NotNull String id4, @NotNull String versionName, int i14) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(id4, "id");
            Intrinsics.checkNotNullParameter(versionName, "versionName");
            this.name = name;
            this.id = id4;
            this.versionName = versionName;
            this.versionNumber = i14;
        }

        @NotNull
        public final String getId() {
            return this.id;
        }

        @NotNull
        public final String getName() {
            return this.name;
        }

        @NotNull
        public final String getVersionName() {
            return this.versionName;
        }

        public final int getVersionNumber() {
            return this.versionNumber;
        }
    }

    /* compiled from: GlobalProperties.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/android/foundation/remotelogger/model/GlobalProperties$RemoteLoggerSdk;", "", "sdkVersionName", "", "sdkVersionNumber", "", "(Ljava/lang/String;I)V", "getSdkVersionName", "()Ljava/lang/String;", "getSdkVersionNumber", "()I", "remote-logger_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
    public static class RemoteLoggerSdk {

        @NotNull
        private final String sdkVersionName;
        private final int sdkVersionNumber;

        public RemoteLoggerSdk(@NotNull String sdkVersionName, int i14) {
            Intrinsics.checkNotNullParameter(sdkVersionName, "sdkVersionName");
            this.sdkVersionName = sdkVersionName;
            this.sdkVersionNumber = i14;
        }

        @NotNull
        public final String getSdkVersionName() {
            return this.sdkVersionName;
        }

        public final int getSdkVersionNumber() {
            return this.sdkVersionNumber;
        }
    }

    @NotNull
    public final App getApp() {
        App app2 = this.app;
        if (app2 != null) {
            return app2;
        }
        Intrinsics.m123828w("app");
        return null;
    }

    @NotNull
    public final Device getDevice() {
        Device device = this.device;
        if (device != null) {
            return device;
        }
        Intrinsics.m123828w("device");
        return null;
    }

    @NotNull
    public final RemoteLoggerSdk getRemoteLoggerSdk() {
        RemoteLoggerSdk remoteLoggerSdk = this.remoteLoggerSdk;
        if (remoteLoggerSdk != null) {
            return remoteLoggerSdk;
        }
        Intrinsics.m123828w("remoteLoggerSdk");
        return null;
    }

    public final void setApp(@NotNull App app2) {
        Intrinsics.checkNotNullParameter(app2, "<set-?>");
        this.app = app2;
    }

    public final void setDevice(@NotNull Device device) {
        Intrinsics.checkNotNullParameter(device, "<set-?>");
        this.device = device;
    }

    public final void setRemoteLoggerSdk(@NotNull RemoteLoggerSdk remoteLoggerSdk) {
        Intrinsics.checkNotNullParameter(remoteLoggerSdk, "<set-?>");
        this.remoteLoggerSdk = remoteLoggerSdk;
    }

    /* compiled from: GlobalProperties.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\b\u0016\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003¢\u0006\u0002\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\rR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\r¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/android/foundation/remotelogger/model/GlobalProperties$Device;", "", "id", "", "manufacturer", "model", "name", "os", "osVersion", C20314k.a.f69542n, C20314k.a.f69533e, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getLocale", "getManufacturer", "getModel", "getName", "getOs", "getOsVersion", "getTimezone", "remote-logger_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
    public static class Device {

        @NotNull
        private final String id;

        @NotNull
        private final String locale;

        @NotNull
        private final String manufacturer;

        @NotNull
        private final String model;

        @NotNull
        private final String name;

        @NotNull
        private final String os;

        @NotNull
        private final String osVersion;

        @NotNull
        private final String timezone;

        public Device(@NotNull String id4, @NotNull String manufacturer, @NotNull String model, @NotNull String name, @NotNull String os4, @NotNull String osVersion, @NotNull String locale, @NotNull String timezone) {
            Intrinsics.checkNotNullParameter(id4, "id");
            Intrinsics.checkNotNullParameter(manufacturer, "manufacturer");
            Intrinsics.checkNotNullParameter(model, "model");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(os4, "os");
            Intrinsics.checkNotNullParameter(osVersion, "osVersion");
            Intrinsics.checkNotNullParameter(locale, "locale");
            Intrinsics.checkNotNullParameter(timezone, "timezone");
            this.id = id4;
            this.manufacturer = manufacturer;
            this.model = model;
            this.name = name;
            this.os = os4;
            this.osVersion = osVersion;
            this.locale = locale;
            this.timezone = timezone;
        }

        @NotNull
        public final String getId() {
            return this.id;
        }

        @NotNull
        public final String getLocale() {
            return this.locale;
        }

        @NotNull
        public final String getManufacturer() {
            return this.manufacturer;
        }

        @NotNull
        public final String getModel() {
            return this.model;
        }

        @NotNull
        public final String getName() {
            return this.name;
        }

        @NotNull
        public final String getOs() {
            return this.os;
        }

        @NotNull
        public final String getOsVersion() {
            return this.osVersion;
        }

        @NotNull
        public final String getTimezone() {
            return this.timezone;
        }

        public /* synthetic */ Device(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, str3, str4, (i14 & 16) != 0 ? "Android" : str5, str6, str7, str8);
        }
    }
}
