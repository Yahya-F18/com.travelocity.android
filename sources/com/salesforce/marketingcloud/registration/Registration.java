package com.salesforce.marketingcloud.registration;

import android.text.TextUtils;
import com.expedia.bookings.utils.Constants;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import com.salesforce.marketingcloud.MCKeep;
import com.salesforce.marketingcloud.internal.C20164m;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.collections.C41076s;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import kotlin.ranges.IntRange;
import kotlin.reflect.KClass;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@MCKeep
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\"\n\u0000\n\u0002\u0010$\n\u0002\b6\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\b\u0010\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B½\u0001\b\u0000\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\b\u0012\u0006\u0010\f\u001a\u00020\b\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0010\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\b\u0012\u0006\u0010\u0012\u001a\u00020\u000e\u0012\u0006\u0010\u0013\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u0015\u001a\u00020\b\u0012\u0006\u0010\u0016\u001a\u00020\b\u0012\u0006\u0010\u0017\u001a\u00020\b\u0012\u0006\u0010\u0018\u001a\u00020\b\u0012\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\b0\u001a\u0012\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u001c¢\u0006\u0002\u0010\u001dJ\r\u0010\u0017\u001a\u00020\bH\u0007¢\u0006\u0002\b&J\r\u0010\f\u001a\u00020\bH\u0007¢\u0006\u0002\b'J\u0019\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u001cH\u0007¢\u0006\u0002\b(J\u000e\u0010)\u001a\u00020\u0006HÀ\u0003¢\u0006\u0002\b*J\t\u0010+\u001a\u00020\bHÆ\u0003J\t\u0010,\u001a\u00020\u000eHÆ\u0003J\t\u0010-\u001a\u00020\u0006HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u0010/\u001a\u00020\bHÆ\u0003J\t\u00100\u001a\u00020\bHÆ\u0003J\t\u00101\u001a\u00020\bHÆ\u0003J\t\u00102\u001a\u00020\bHÆ\u0003J\u000f\u00103\u001a\b\u0012\u0004\u0012\u00020\b0\u001aHÆ\u0003J\u0015\u00104\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u001cHÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u00106\u001a\u00020\bHÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u00108\u001a\u00020\bHÆ\u0003J\t\u00109\u001a\u00020\bHÆ\u0003J\t\u0010:\u001a\u00020\u000eHÆ\u0003J\t\u0010;\u001a\u00020\u000eHÆ\u0003J\t\u0010<\u001a\u00020\u000eHÆ\u0003J\u000f\u0010\u0014\u001a\u0004\u0018\u00010\bH\u0007¢\u0006\u0002\b=Jß\u0001\u0010>\u001a\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u000b\u001a\u00020\b2\b\b\u0002\u0010\f\u001a\u00020\b2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\b2\b\b\u0002\u0010\u0012\u001a\u00020\u000e2\b\b\u0002\u0010\u0013\u001a\u00020\u00062\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u0015\u001a\u00020\b2\b\b\u0002\u0010\u0016\u001a\u00020\b2\b\b\u0002\u0010\u0017\u001a\u00020\b2\b\b\u0002\u0010\u0018\u001a\u00020\b2\u000e\b\u0002\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\b0\u001a2\u0014\b\u0002\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u001cHÆ\u0001J\r\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0002\b?J\u0013\u0010@\u001a\u00020\u000e2\b\u0010A\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010B\u001a\u00020\u0006HÖ\u0001J\r\u0010\u0016\u001a\u00020\bH\u0007¢\u0006\u0002\bCJ\r\u0010\u0018\u001a\u00020\bH\u0007¢\u0006\u0002\bDJ\r\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0002\bEJ\r\u0010\u0015\u001a\u00020\bH\u0007¢\u0006\u0002\bFJ\r\u0010\u0011\u001a\u00020\bH\u0007¢\u0006\u0002\bGJ\r\u0010\u0010\u001a\u00020\u000eH\u0007¢\u0006\u0002\bHJ\r\u0010\u0012\u001a\u00020\u000eH\u0007¢\u0006\u0002\bIJ\r\u0010\u000b\u001a\u00020\bH\u0007¢\u0006\u0002\bJJ\u000f\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0007¢\u0006\u0002\bKJ\u000f\u0010\n\u001a\u0004\u0018\u00010\bH\u0007¢\u0006\u0002\bLJ\u0013\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\b0\u001aH\u0007¢\u0006\u0002\bMJ\r\u0010\u0013\u001a\u00020\u0006H\u0007¢\u0006\u0002\bNJ\r\u0010O\u001a\u00020\u0003H\u0000¢\u0006\u0002\bPJ\t\u0010Q\u001a\u00020\bHÖ\u0001R\u0013\u0010\u0017\u001a\u00020\b8\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u001eR\u0013\u0010\f\u001a\u00020\b8\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u001eR\u001f\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u001c8\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001fR\u0015\u0010\u0014\u001a\u0004\u0018\u00010\b8\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u001eR\u0013\u0010\t\u001a\u00020\b8\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u001eR\u0013\u0010\r\u001a\u00020\u000e8\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010 R\u0013\u0010\u0016\u001a\u00020\b8\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u001eR\u001c\u0010\u0005\u001a\u00020\u00068\u0001X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u0013\u0010\u0018\u001a\u00020\b8\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u001eR\u0013\u0010\u000f\u001a\u00020\u000e8\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010 R\u0013\u0010\u0015\u001a\u00020\b8\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u001eR\u0013\u0010\u0011\u001a\u00020\b8\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u001eR\u0013\u0010\u0010\u001a\u00020\u000e8\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010 R\u0013\u0010\u0012\u001a\u00020\u000e8\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010 R\u0013\u0010\u000b\u001a\u00020\b8\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u001eR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u001eR\u0015\u0010\n\u001a\u0004\u0018\u00010\b8\u0007¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u001eR\u0019\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\b0\u001a8\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010%R\u0013\u0010\u0013\u001a\u00020\u00068\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\"¨\u0006R"}, m122960d2 = {"Lcom/salesforce/marketingcloud/registration/Registration;", "", TypeaheadConstants.RESPONSE_FORMAT, "Lorg/json/JSONObject;", "(Lorg/json/JSONObject;)V", "id", "", "signedString", "", "deviceId", "systemToken", "sdkVersion", Constants.APP_VERSION_COOKIE, C20314k.a.f69534f, "", "locationEnabled", "proximityEnabled", "platformVersion", "pushEnabled", "timeZone", "contactKey", C20314k.a.f69530b, C20314k.a.f69541m, "appId", C20314k.a.f69542n, C20314k.a.f69535g, "", C20314k.a.f69536h, "", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZLjava/lang/String;ZILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Set;Ljava/util/Map;)V", "()Ljava/lang/String;", "()Ljava/util/Map;", "()Z", "-id", "()I", "setId$sdk_release", "(I)V", "()Ljava/util/Set;", "-deprecated_appId", "-deprecated_appVersion", "-deprecated_attributes", "component1", "component1$sdk_release", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "-deprecated_contactKey", "copy", "-deprecated_deviceId", "equals", "other", "hashCode", "-deprecated_hwid", "-deprecated_locale", "-deprecated_locationEnabled", "-deprecated_platform", "-deprecated_platformVersion", "-deprecated_proximityEnabled", "-deprecated_pushEnabled", "-deprecated_sdkVersion", "-deprecated_signedString", "-deprecated_systemToken", "-deprecated_tags", "-deprecated_timeZone", "toJson", "toJson$sdk_release", "toString", "sdk_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes11.dex */
public final /* data */ class Registration {

    @NotNull
    private final String appId;

    @NotNull
    private final String appVersion;

    @NotNull
    private final Map<String, String> attributes;
    private final String contactKey;

    @NotNull
    private final String deviceId;
    private final boolean dst;

    @NotNull
    private final String hwid;
    private int id;

    @NotNull
    private final String locale;
    private final boolean locationEnabled;

    @NotNull
    private final String platform;

    @NotNull
    private final String platformVersion;
    private final boolean proximityEnabled;
    private final boolean pushEnabled;

    @NotNull
    private final String sdkVersion;
    private final String signedString;
    private final String systemToken;

    @NotNull
    private final Set<String> tags;
    private final int timeZone;

    public Registration(int i14, String str, @NotNull String deviceId, String str2, @NotNull String sdkVersion, @NotNull String appVersion, boolean z14, boolean z15, boolean z16, @NotNull String platformVersion, boolean z17, int i15, String str3, @NotNull String platform, @NotNull String hwid, @NotNull String appId, @NotNull String locale, @NotNull Set<String> tags, @NotNull Map<String, String> attributes) {
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        Intrinsics.checkNotNullParameter(sdkVersion, "sdkVersion");
        Intrinsics.checkNotNullParameter(appVersion, "appVersion");
        Intrinsics.checkNotNullParameter(platformVersion, "platformVersion");
        Intrinsics.checkNotNullParameter(platform, "platform");
        Intrinsics.checkNotNullParameter(hwid, "hwid");
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(locale, "locale");
        Intrinsics.checkNotNullParameter(tags, "tags");
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        this.id = i14;
        this.signedString = str;
        this.deviceId = deviceId;
        this.systemToken = str2;
        this.sdkVersion = sdkVersion;
        this.appVersion = appVersion;
        this.dst = z14;
        this.locationEnabled = z15;
        this.proximityEnabled = z16;
        this.platformVersion = platformVersion;
        this.pushEnabled = z17;
        this.timeZone = i15;
        this.contactKey = str3;
        this.platform = platform;
        this.hwid = hwid;
        this.appId = appId;
        this.locale = locale;
        this.tags = tags;
        this.attributes = attributes;
    }

    public static /* synthetic */ Registration copy$default(Registration registration, int i14, String str, String str2, String str3, String str4, String str5, boolean z14, boolean z15, boolean z16, String str6, boolean z17, int i15, String str7, String str8, String str9, String str10, String str11, Set set, Map map, int i16, Object obj) {
        Map map2;
        Set set2;
        int i17 = (i16 & 1) != 0 ? registration.id : i14;
        String str12 = (i16 & 2) != 0 ? registration.signedString : str;
        String str13 = (i16 & 4) != 0 ? registration.deviceId : str2;
        String str14 = (i16 & 8) != 0 ? registration.systemToken : str3;
        String str15 = (i16 & 16) != 0 ? registration.sdkVersion : str4;
        String str16 = (i16 & 32) != 0 ? registration.appVersion : str5;
        boolean z18 = (i16 & 64) != 0 ? registration.dst : z14;
        boolean z19 = (i16 & 128) != 0 ? registration.locationEnabled : z15;
        boolean z24 = (i16 & 256) != 0 ? registration.proximityEnabled : z16;
        String str17 = (i16 & 512) != 0 ? registration.platformVersion : str6;
        boolean z25 = (i16 & 1024) != 0 ? registration.pushEnabled : z17;
        int i18 = (i16 & 2048) != 0 ? registration.timeZone : i15;
        String str18 = (i16 & 4096) != 0 ? registration.contactKey : str7;
        String str19 = (i16 & Segment.SIZE) != 0 ? registration.platform : str8;
        int i19 = i17;
        String str20 = (i16 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? registration.hwid : str9;
        String str21 = (i16 & 32768) != 0 ? registration.appId : str10;
        String str22 = (i16 & 65536) != 0 ? registration.locale : str11;
        Set set3 = (i16 & 131072) != 0 ? registration.tags : set;
        if ((i16 & 262144) != 0) {
            set2 = set3;
            map2 = registration.attributes;
        } else {
            map2 = map;
            set2 = set3;
        }
        return registration.copy(i19, str12, str13, str14, str15, str16, z18, z19, z24, str17, z25, i18, str18, str19, str20, str21, str22, set2, map2);
    }

    @Deprecated
    @JvmName
    @NotNull
    /* renamed from: -deprecated_appId, reason: not valid java name and from getter */
    public final String getAppId() {
        return this.appId;
    }

    @Deprecated
    @JvmName
    @NotNull
    /* renamed from: -deprecated_appVersion, reason: not valid java name and from getter */
    public final String getAppVersion() {
        return this.appVersion;
    }

    @Deprecated
    @JvmName
    @NotNull
    /* renamed from: -deprecated_attributes, reason: not valid java name */
    public final Map<String, String> m280281deprecated_attributes() {
        return this.attributes;
    }

    @Deprecated
    @JvmName
    /* renamed from: -deprecated_contactKey, reason: not valid java name and from getter */
    public final String getContactKey() {
        return this.contactKey;
    }

    @Deprecated
    @JvmName
    @NotNull
    /* renamed from: -deprecated_deviceId, reason: not valid java name and from getter */
    public final String getDeviceId() {
        return this.deviceId;
    }

    @Deprecated
    @JvmName
    @NotNull
    /* renamed from: -deprecated_hwid, reason: not valid java name and from getter */
    public final String getHwid() {
        return this.hwid;
    }

    @Deprecated
    @JvmName
    @NotNull
    /* renamed from: -deprecated_locale, reason: not valid java name and from getter */
    public final String getLocale() {
        return this.locale;
    }

    @Deprecated
    @JvmName
    /* renamed from: -deprecated_locationEnabled, reason: not valid java name and from getter */
    public final boolean getLocationEnabled() {
        return this.locationEnabled;
    }

    @Deprecated
    @JvmName
    @NotNull
    /* renamed from: -deprecated_platform, reason: not valid java name and from getter */
    public final String getPlatform() {
        return this.platform;
    }

    @Deprecated
    @JvmName
    @NotNull
    /* renamed from: -deprecated_platformVersion, reason: not valid java name and from getter */
    public final String getPlatformVersion() {
        return this.platformVersion;
    }

    @Deprecated
    @JvmName
    /* renamed from: -deprecated_proximityEnabled, reason: not valid java name and from getter */
    public final boolean getProximityEnabled() {
        return this.proximityEnabled;
    }

    @Deprecated
    @JvmName
    /* renamed from: -deprecated_pushEnabled, reason: not valid java name and from getter */
    public final boolean getPushEnabled() {
        return this.pushEnabled;
    }

    @Deprecated
    @JvmName
    @NotNull
    /* renamed from: -deprecated_sdkVersion, reason: not valid java name and from getter */
    public final String getSdkVersion() {
        return this.sdkVersion;
    }

    @Deprecated
    @JvmName
    /* renamed from: -deprecated_signedString, reason: not valid java name and from getter */
    public final String getSignedString() {
        return this.signedString;
    }

    @Deprecated
    @JvmName
    /* renamed from: -deprecated_systemToken, reason: not valid java name and from getter */
    public final String getSystemToken() {
        return this.systemToken;
    }

    @Deprecated
    @JvmName
    @NotNull
    /* renamed from: -deprecated_tags, reason: not valid java name */
    public final Set<String> m280294deprecated_tags() {
        return this.tags;
    }

    @Deprecated
    @JvmName
    /* renamed from: -deprecated_timeZone, reason: not valid java name and from getter */
    public final int getTimeZone() {
        return this.timeZone;
    }

    @JvmName
    /* renamed from: -id, reason: not valid java name and from getter */
    public final int getId() {
        return this.id;
    }

    @JvmName
    @NotNull
    public final String appId() {
        return this.appId;
    }

    @JvmName
    @NotNull
    public final String appVersion() {
        return this.appVersion;
    }

    @JvmName
    @NotNull
    public final Map<String, String> attributes() {
        return this.attributes;
    }

    public final int component1$sdk_release() {
        return this.id;
    }

    @NotNull
    public final String component10() {
        return this.platformVersion;
    }

    public final boolean component11() {
        return this.pushEnabled;
    }

    public final int component12() {
        return this.timeZone;
    }

    public final String component13() {
        return this.contactKey;
    }

    @NotNull
    public final String component14() {
        return this.platform;
    }

    @NotNull
    public final String component15() {
        return this.hwid;
    }

    @NotNull
    public final String component16() {
        return this.appId;
    }

    @NotNull
    public final String component17() {
        return this.locale;
    }

    @NotNull
    public final Set<String> component18() {
        return this.tags;
    }

    @NotNull
    public final Map<String, String> component19() {
        return this.attributes;
    }

    public final String component2() {
        return this.signedString;
    }

    @NotNull
    public final String component3() {
        return this.deviceId;
    }

    public final String component4() {
        return this.systemToken;
    }

    @NotNull
    public final String component5() {
        return this.sdkVersion;
    }

    @NotNull
    public final String component6() {
        return this.appVersion;
    }

    /* renamed from: component7, reason: from getter */
    public final boolean getDst() {
        return this.dst;
    }

    public final boolean component8() {
        return this.locationEnabled;
    }

    public final boolean component9() {
        return this.proximityEnabled;
    }

    @JvmName
    public final String contactKey() {
        return this.contactKey;
    }

    @NotNull
    public final Registration copy(int id4, String signedString, @NotNull String deviceId, String systemToken, @NotNull String sdkVersion, @NotNull String appVersion, boolean dst, boolean locationEnabled, boolean proximityEnabled, @NotNull String platformVersion, boolean pushEnabled, int timeZone, String contactKey, @NotNull String platform, @NotNull String hwid, @NotNull String appId, @NotNull String locale, @NotNull Set<String> tags, @NotNull Map<String, String> attributes) {
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        Intrinsics.checkNotNullParameter(sdkVersion, "sdkVersion");
        Intrinsics.checkNotNullParameter(appVersion, "appVersion");
        Intrinsics.checkNotNullParameter(platformVersion, "platformVersion");
        Intrinsics.checkNotNullParameter(platform, "platform");
        Intrinsics.checkNotNullParameter(hwid, "hwid");
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(locale, "locale");
        Intrinsics.checkNotNullParameter(tags, "tags");
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        return new Registration(id4, signedString, deviceId, systemToken, sdkVersion, appVersion, dst, locationEnabled, proximityEnabled, platformVersion, pushEnabled, timeZone, contactKey, platform, hwid, appId, locale, tags, attributes);
    }

    @JvmName
    @NotNull
    public final String deviceId() {
        return this.deviceId;
    }

    @JvmName
    public final boolean dst() {
        return this.dst;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Registration)) {
            return false;
        }
        Registration registration = (Registration) other;
        return this.id == registration.id && Intrinsics.m123810e(this.signedString, registration.signedString) && Intrinsics.m123810e(this.deviceId, registration.deviceId) && Intrinsics.m123810e(this.systemToken, registration.systemToken) && Intrinsics.m123810e(this.sdkVersion, registration.sdkVersion) && Intrinsics.m123810e(this.appVersion, registration.appVersion) && this.dst == registration.dst && this.locationEnabled == registration.locationEnabled && this.proximityEnabled == registration.proximityEnabled && Intrinsics.m123810e(this.platformVersion, registration.platformVersion) && this.pushEnabled == registration.pushEnabled && this.timeZone == registration.timeZone && Intrinsics.m123810e(this.contactKey, registration.contactKey) && Intrinsics.m123810e(this.platform, registration.platform) && Intrinsics.m123810e(this.hwid, registration.hwid) && Intrinsics.m123810e(this.appId, registration.appId) && Intrinsics.m123810e(this.locale, registration.locale) && Intrinsics.m123810e(this.tags, registration.tags) && Intrinsics.m123810e(this.attributes, registration.attributes);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int iHashCode = Integer.hashCode(this.id) * 31;
        String str = this.signedString;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.deviceId.hashCode()) * 31;
        String str2 = this.systemToken;
        int iHashCode3 = (((((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.sdkVersion.hashCode()) * 31) + this.appVersion.hashCode()) * 31;
        boolean z14 = this.dst;
        int i14 = z14;
        if (z14 != 0) {
            i14 = 1;
        }
        int i15 = (iHashCode3 + i14) * 31;
        boolean z15 = this.locationEnabled;
        int i16 = z15;
        if (z15 != 0) {
            i16 = 1;
        }
        int i17 = (i15 + i16) * 31;
        boolean z16 = this.proximityEnabled;
        int i18 = z16;
        if (z16 != 0) {
            i18 = 1;
        }
        int iHashCode4 = (((i17 + i18) * 31) + this.platformVersion.hashCode()) * 31;
        boolean z17 = this.pushEnabled;
        int iHashCode5 = (((iHashCode4 + (z17 ? 1 : z17 ? 1 : 0)) * 31) + Integer.hashCode(this.timeZone)) * 31;
        String str3 = this.contactKey;
        return ((((((((((((iHashCode5 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.platform.hashCode()) * 31) + this.hwid.hashCode()) * 31) + this.appId.hashCode()) * 31) + this.locale.hashCode()) * 31) + this.tags.hashCode()) * 31) + this.attributes.hashCode();
    }

    @JvmName
    @NotNull
    public final String hwid() {
        return this.hwid;
    }

    @JvmName
    @NotNull
    public final String locale() {
        return this.locale;
    }

    @JvmName
    public final boolean locationEnabled() {
        return this.locationEnabled;
    }

    @JvmName
    @NotNull
    public final String platform() {
        return this.platform;
    }

    @JvmName
    @NotNull
    public final String platformVersion() {
        return this.platformVersion;
    }

    @JvmName
    public final boolean proximityEnabled() {
        return this.proximityEnabled;
    }

    @JvmName
    public final boolean pushEnabled() {
        return this.pushEnabled;
    }

    @JvmName
    @NotNull
    public final String sdkVersion() {
        return this.sdkVersion;
    }

    public final void setId$sdk_release(int i14) {
        this.id = i14;
    }

    @JvmName
    public final String signedString() {
        return this.signedString;
    }

    @JvmName
    public final String systemToken() {
        return this.systemToken;
    }

    @JvmName
    @NotNull
    public final Set<String> tags() {
        return this.tags;
    }

    @JvmName
    public final int timeZone() {
        return this.timeZone;
    }

    @NotNull
    public final JSONObject toJson$sdk_release() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("signedString", this.signedString);
        jSONObject.put("deviceID", this.deviceId);
        String str = this.systemToken;
        if (str != null) {
            jSONObject.put("device_Token", str);
        }
        jSONObject.put("sdk_Version", this.sdkVersion);
        jSONObject.put("app_Version", this.appVersion);
        jSONObject.put("dST", this.dst);
        jSONObject.put("location_Enabled", this.locationEnabled);
        jSONObject.put("proximity_Enabled", this.proximityEnabled);
        jSONObject.put("platform_Version", this.platformVersion);
        jSONObject.put("push_Enabled", this.pushEnabled);
        jSONObject.put("timeZone", String.valueOf(this.timeZone));
        String str2 = this.contactKey;
        if (str2 != null) {
            jSONObject.put("subscriberKey", str2);
        }
        jSONObject.put(C20314k.a.f69530b, this.platform);
        jSONObject.put(C20314k.a.f69541m, this.hwid);
        jSONObject.put("etAppId", this.appId);
        jSONObject.put(C20314k.a.f69542n, this.locale);
        jSONObject.put(C20314k.a.f69535g, new JSONArray((Collection) new TreeSet(this.tags)));
        jSONObject.put(C20314k.a.f69536h, C20164m.m58130a(C41076s.m123586h(this.attributes)));
        return jSONObject;
    }

    @NotNull
    public String toString() {
        return "Registration(id=" + this.id + ", signedString=" + this.signedString + ", deviceId=" + this.deviceId + ", systemToken=" + this.systemToken + ", sdkVersion=" + this.sdkVersion + ", appVersion=" + this.appVersion + ", dst=" + this.dst + ", locationEnabled=" + this.locationEnabled + ", proximityEnabled=" + this.proximityEnabled + ", platformVersion=" + this.platformVersion + ", pushEnabled=" + this.pushEnabled + ", timeZone=" + this.timeZone + ", contactKey=" + this.contactKey + ", platform=" + this.platform + ", hwid=" + this.hwid + ", appId=" + this.appId + ", locale=" + this.locale + ", tags=" + this.tags + ", attributes=" + this.attributes + ")";
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.getPhiList()" because "resultVar" is null
        	at jadx.core.dex.visitors.InitCodeVariables.collectConnectedVars(InitCodeVariables.java:119)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:82)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:48)
        	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:29)
        */
    public /* synthetic */ Registration(int r23, java.lang.String r24, java.lang.String r25, java.lang.String r26, java.lang.String r27, java.lang.String r28, boolean r29, boolean r30, boolean r31, java.lang.String r32, boolean r33, int r34, java.lang.String r35, java.lang.String r36, java.lang.String r37, java.lang.String r38, java.lang.String r39, java.util.Set r40, java.util.Map r41, int r42, kotlin.jvm.internal.DefaultConstructorMarker r43) {
        /*
            r22 = this;
            r0 = r42
            r1 = r0 & 1
            if (r1 == 0) goto L9
            r1 = 0
            r3 = r1
            goto Lb
        L9:
            r3 = r23
        Lb:
            r1 = r0 & 8
            r2 = 0
            if (r1 == 0) goto L12
            r6 = r2
            goto L14
        L12:
            r6 = r26
        L14:
            r0 = r0 & 4096(0x1000, float:5.74E-42)
            if (r0 == 0) goto L3c
            r15 = r2
            r4 = r24
            r5 = r25
            r7 = r27
            r8 = r28
            r9 = r29
            r10 = r30
            r11 = r31
            r12 = r32
            r13 = r33
            r14 = r34
            r16 = r36
            r17 = r37
            r18 = r38
            r19 = r39
            r20 = r40
            r21 = r41
            r2 = r22
            goto L60
        L3c:
            r15 = r35
            r2 = r22
            r4 = r24
            r5 = r25
            r7 = r27
            r8 = r28
            r9 = r29
            r10 = r30
            r11 = r31
            r12 = r32
            r13 = r33
            r14 = r34
            r16 = r36
            r17 = r37
            r18 = r38
            r19 = r39
            r20 = r40
            r21 = r41
        L60:
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.salesforce.marketingcloud.registration.Registration.<init>(int, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, boolean, boolean, java.lang.String, boolean, int, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.util.Set, java.util.Map, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }

    public Registration(@NotNull JSONObject json) throws JSONException, NumberFormatException {
        String str;
        Object objValueOf;
        String string;
        Intrinsics.checkNotNullParameter(json, "json");
        String strOptString = json.optString("signedString");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        String strM58132b = C20164m.m58132b(strOptString);
        String string2 = json.getString("deviceID");
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String strOptString2 = json.optString("device_Token");
        Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
        String strM58132b2 = C20164m.m58132b(strOptString2);
        String string3 = json.getString("sdk_Version");
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        String string4 = json.getString("app_Version");
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        boolean z14 = json.getBoolean("dST");
        boolean z15 = json.getBoolean("location_Enabled");
        boolean z16 = json.getBoolean("proximity_Enabled");
        String string5 = json.getString("platform_Version");
        Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
        boolean z17 = json.getBoolean("push_Enabled");
        String string6 = json.getString("timeZone");
        Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
        int i14 = Integer.parseInt(string6);
        String strOptString3 = json.optString("subscriberKey");
        Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
        String strM58132b3 = C20164m.m58132b(strOptString3);
        String string7 = json.getString(C20314k.a.f69530b);
        Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
        String string8 = json.getString(C20314k.a.f69541m);
        Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
        String string9 = json.getString("etAppId");
        Intrinsics.checkNotNullExpressionValue(string9, "getString(...)");
        String string10 = json.getString(C20314k.a.f69542n);
        Intrinsics.checkNotNullExpressionValue(string10, "getString(...)");
        JSONArray jSONArray = json.getJSONArray(C20314k.a.f69535g);
        Intrinsics.checkNotNullExpressionValue(jSONArray, "getJSONArray(...)");
        IntRange intRangeM123966D = C41123b.m123966D(0, jSONArray.length());
        ArrayList arrayList = new ArrayList(C41064g.m123540y(intRangeM123966D, 10));
        Iterator<Integer> it = intRangeM123966D.iterator();
        while (it.hasNext()) {
            int iNextInt = ((IntIterator) it).nextInt();
            Iterator<Integer> it4 = it;
            KClass kClassM123839c = Reflection.m123839c(String.class);
            String str2 = string2;
            if (Intrinsics.m123810e(kClassM123839c, Reflection.m123839c(JSONObject.class))) {
                objValueOf = jSONArray.getJSONObject(iNextInt);
                if (objValueOf == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                }
                str = strM58132b2;
            } else {
                str = strM58132b2;
                if (Intrinsics.m123810e(kClassM123839c, Reflection.m123839c(Integer.TYPE))) {
                    objValueOf = Integer.valueOf(jSONArray.getInt(iNextInt));
                } else if (Intrinsics.m123810e(kClassM123839c, Reflection.m123839c(Double.TYPE))) {
                    objValueOf = Double.valueOf(jSONArray.getDouble(iNextInt));
                } else if (Intrinsics.m123810e(kClassM123839c, Reflection.m123839c(Long.TYPE))) {
                    objValueOf = Long.valueOf(jSONArray.getLong(iNextInt));
                } else if (Intrinsics.m123810e(kClassM123839c, Reflection.m123839c(Boolean.TYPE))) {
                    objValueOf = Boolean.valueOf(jSONArray.getBoolean(iNextInt));
                } else if (Intrinsics.m123810e(kClassM123839c, Reflection.m123839c(String.class))) {
                    string = jSONArray.getString(iNextInt);
                    if (string == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }
                    arrayList.add(string);
                    it = it4;
                    string2 = str2;
                    strM58132b2 = str;
                } else {
                    objValueOf = jSONArray.get(iNextInt);
                    if (objValueOf == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }
                }
            }
            string = (String) objValueOf;
            arrayList.add(string);
            it = it4;
            string2 = str2;
            strM58132b2 = str;
        }
        String str3 = string2;
        String str4 = strM58132b2;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (!TextUtils.isEmpty((String) obj)) {
                arrayList2.add(obj);
            }
        }
        Set setV1 = CollectionsKt.m123362v1(arrayList2);
        JSONArray jSONArray2 = json.getJSONArray(C20314k.a.f69536h);
        Intrinsics.checkNotNullExpressionValue(jSONArray2, "getJSONArray(...)");
        this(0, strM58132b, str3, str4, string3, string4, z14, z15, z16, string5, z17, i14, strM58132b3, string7, string8, string9, string10, setV1, C20164m.m58134b(jSONArray2));
    }
}
