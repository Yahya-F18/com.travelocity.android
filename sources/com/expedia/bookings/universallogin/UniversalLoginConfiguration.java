package com.expedia.bookings.universallogin;

import com.expedia.analytics.legacy.carnival.model.CarnivalConstants;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import t03.InterfaceC71300b;
import t03.InterfaceC71307i;
import x03.EnumC81284e;
import x03.EnumC81319l;

/* compiled from: UniversalLoginConfigurationSource.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0016\b\u0087\b\u0018\u00002\u00020\u0001Bu\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0013\u001a\u00020\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0017J\u0010\u0010\u001a\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0017J\u0010\u0010\u001b\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u0017J\u0010\u0010 \u001a\u00020\fHÆ\u0003¢\u0006\u0004\b \u0010!J\u0012\u0010\"\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\"\u0010#J\u0012\u0010$\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b$\u0010\u0017J\u0012\u0010%\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b%\u0010\u0017J\u0010\u0010&\u001a\u00020\u0011HÆ\u0003¢\u0006\u0004\b&\u0010'J\u0010\u0010(\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b(\u0010\u0017J\u0098\u0001\u0010)\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\u00022\b\b\u0002\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b)\u0010*J\u0010\u0010+\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b+\u0010\u0017J\u0010\u0010,\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b,\u0010\u001cJ\u001a\u00100\u001a\u00020/2\b\u0010.\u001a\u0004\u0018\u00010-HÖ\u0003¢\u0006\u0004\b0\u00101R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u00102\u001a\u0004\b3\u0010\u0017R\u001a\u0010\u0004\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u00102\u001a\u0004\b4\u0010\u0017R\u001a\u0010\u0005\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u00102\u001a\u0004\b5\u0010\u0017R\u001a\u0010\u0006\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u00102\u001a\u0004\b6\u0010\u0017R\u001a\u0010\b\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u00107\u001a\u0004\b8\u0010\u001cR\u001a\u0010\n\u001a\u00020\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u00109\u001a\u0004\b:\u0010\u001eR\u001a\u0010\u000b\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u00102\u001a\u0004\b;\u0010\u0017R\u001a\u0010\r\u001a\u00020\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010<\u001a\u0004\b=\u0010!R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000e\u0010>\u001a\u0004\b?\u0010#R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u00102\u001a\u0004\b@\u0010\u0017R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u00102\u001a\u0004\bA\u0010\u0017R\u001a\u0010\u0012\u001a\u00020\u00118\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010B\u001a\u0004\bC\u0010'R\u001a\u0010\u0013\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u00102\u001a\u0004\bD\u0010\u0017¨\u0006E"}, m122960d2 = {"Lcom/expedia/bookings/universallogin/UniversalLoginConfiguration;", "Lt03/i;", "", "applicationName", "applicationVersion", CarnivalConstants.APP_OPEN_LAUNCH_RELAUNCH_DUAID, C20314k.a.f69542n, "", "siteId", "Lx03/e;", "authenticationState", "currency", "Lx03/l;", "deviceType", "eapId", "expUserId", "tuid", "Lt03/b;", "exposureInputsProvider", "baseEndpointURL", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILx03/e;Ljava/lang/String;Lx03/l;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Lt03/b;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "()I", "component6", "()Lx03/e;", "component7", "component8", "()Lx03/l;", "component9", "()Ljava/lang/Integer;", "component10", "component11", "component12", "()Lt03/b;", "component13", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILx03/e;Ljava/lang/String;Lx03/l;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Lt03/b;Ljava/lang/String;)Lcom/expedia/bookings/universallogin/UniversalLoginConfiguration;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getApplicationName", "getApplicationVersion", "getDuaid", "getLocale", "I", "getSiteId", "Lx03/e;", "getAuthenticationState", "getCurrency", "Lx03/l;", "getDeviceType", "Ljava/lang/Integer;", "getEapId", "getExpUserId", "getTuid", "Lt03/b;", "getExposureInputsProvider", "getBaseEndpointURL", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class UniversalLoginConfiguration implements InterfaceC71307i {
    public static final int $stable = 8;

    @NotNull
    private final String applicationName;

    @NotNull
    private final String applicationVersion;

    @NotNull
    private final EnumC81284e authenticationState;

    @NotNull
    private final String baseEndpointURL;

    @NotNull
    private final String currency;

    @NotNull
    private final EnumC81319l deviceType;

    @NotNull
    private final String duaid;
    private final Integer eapId;
    private final String expUserId;

    @NotNull
    private final InterfaceC71300b exposureInputsProvider;

    @NotNull
    private final String locale;
    private final int siteId;
    private final String tuid;

    public UniversalLoginConfiguration(@NotNull String applicationName, @NotNull String applicationVersion, @NotNull String duaid, @NotNull String locale, int i14, @NotNull EnumC81284e authenticationState, @NotNull String currency, @NotNull EnumC81319l deviceType, Integer num, String str, String str2, @NotNull InterfaceC71300b exposureInputsProvider, @NotNull String baseEndpointURL) {
        Intrinsics.checkNotNullParameter(applicationName, "applicationName");
        Intrinsics.checkNotNullParameter(applicationVersion, "applicationVersion");
        Intrinsics.checkNotNullParameter(duaid, "duaid");
        Intrinsics.checkNotNullParameter(locale, "locale");
        Intrinsics.checkNotNullParameter(authenticationState, "authenticationState");
        Intrinsics.checkNotNullParameter(currency, "currency");
        Intrinsics.checkNotNullParameter(deviceType, "deviceType");
        Intrinsics.checkNotNullParameter(exposureInputsProvider, "exposureInputsProvider");
        Intrinsics.checkNotNullParameter(baseEndpointURL, "baseEndpointURL");
        this.applicationName = applicationName;
        this.applicationVersion = applicationVersion;
        this.duaid = duaid;
        this.locale = locale;
        this.siteId = i14;
        this.authenticationState = authenticationState;
        this.currency = currency;
        this.deviceType = deviceType;
        this.eapId = num;
        this.expUserId = str;
        this.tuid = str2;
        this.exposureInputsProvider = exposureInputsProvider;
        this.baseEndpointURL = baseEndpointURL;
    }

    public static /* synthetic */ UniversalLoginConfiguration copy$default(UniversalLoginConfiguration universalLoginConfiguration, String str, String str2, String str3, String str4, int i14, EnumC81284e enumC81284e, String str5, EnumC81319l enumC81319l, Integer num, String str6, String str7, InterfaceC71300b interfaceC71300b, String str8, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            str = universalLoginConfiguration.applicationName;
        }
        return universalLoginConfiguration.copy(str, (i15 & 2) != 0 ? universalLoginConfiguration.applicationVersion : str2, (i15 & 4) != 0 ? universalLoginConfiguration.duaid : str3, (i15 & 8) != 0 ? universalLoginConfiguration.locale : str4, (i15 & 16) != 0 ? universalLoginConfiguration.siteId : i14, (i15 & 32) != 0 ? universalLoginConfiguration.authenticationState : enumC81284e, (i15 & 64) != 0 ? universalLoginConfiguration.currency : str5, (i15 & 128) != 0 ? universalLoginConfiguration.deviceType : enumC81319l, (i15 & 256) != 0 ? universalLoginConfiguration.eapId : num, (i15 & 512) != 0 ? universalLoginConfiguration.expUserId : str6, (i15 & 1024) != 0 ? universalLoginConfiguration.tuid : str7, (i15 & 2048) != 0 ? universalLoginConfiguration.exposureInputsProvider : interfaceC71300b, (i15 & 4096) != 0 ? universalLoginConfiguration.baseEndpointURL : str8);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getApplicationName() {
        return this.applicationName;
    }

    /* renamed from: component10, reason: from getter */
    public final String getExpUserId() {
        return this.expUserId;
    }

    /* renamed from: component11, reason: from getter */
    public final String getTuid() {
        return this.tuid;
    }

    @NotNull
    /* renamed from: component12, reason: from getter */
    public final InterfaceC71300b getExposureInputsProvider() {
        return this.exposureInputsProvider;
    }

    @NotNull
    /* renamed from: component13, reason: from getter */
    public final String getBaseEndpointURL() {
        return this.baseEndpointURL;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getApplicationVersion() {
        return this.applicationVersion;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getDuaid() {
        return this.duaid;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getLocale() {
        return this.locale;
    }

    /* renamed from: component5, reason: from getter */
    public final int getSiteId() {
        return this.siteId;
    }

    @NotNull
    /* renamed from: component6, reason: from getter */
    public final EnumC81284e getAuthenticationState() {
        return this.authenticationState;
    }

    @NotNull
    /* renamed from: component7, reason: from getter */
    public final String getCurrency() {
        return this.currency;
    }

    @NotNull
    /* renamed from: component8, reason: from getter */
    public final EnumC81319l getDeviceType() {
        return this.deviceType;
    }

    /* renamed from: component9, reason: from getter */
    public final Integer getEapId() {
        return this.eapId;
    }

    @NotNull
    public final UniversalLoginConfiguration copy(@NotNull String applicationName, @NotNull String applicationVersion, @NotNull String duaid, @NotNull String locale, int siteId, @NotNull EnumC81284e authenticationState, @NotNull String currency, @NotNull EnumC81319l deviceType, Integer eapId, String expUserId, String tuid, @NotNull InterfaceC71300b exposureInputsProvider, @NotNull String baseEndpointURL) {
        Intrinsics.checkNotNullParameter(applicationName, "applicationName");
        Intrinsics.checkNotNullParameter(applicationVersion, "applicationVersion");
        Intrinsics.checkNotNullParameter(duaid, "duaid");
        Intrinsics.checkNotNullParameter(locale, "locale");
        Intrinsics.checkNotNullParameter(authenticationState, "authenticationState");
        Intrinsics.checkNotNullParameter(currency, "currency");
        Intrinsics.checkNotNullParameter(deviceType, "deviceType");
        Intrinsics.checkNotNullParameter(exposureInputsProvider, "exposureInputsProvider");
        Intrinsics.checkNotNullParameter(baseEndpointURL, "baseEndpointURL");
        return new UniversalLoginConfiguration(applicationName, applicationVersion, duaid, locale, siteId, authenticationState, currency, deviceType, eapId, expUserId, tuid, exposureInputsProvider, baseEndpointURL);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UniversalLoginConfiguration)) {
            return false;
        }
        UniversalLoginConfiguration universalLoginConfiguration = (UniversalLoginConfiguration) other;
        return Intrinsics.m123810e(this.applicationName, universalLoginConfiguration.applicationName) && Intrinsics.m123810e(this.applicationVersion, universalLoginConfiguration.applicationVersion) && Intrinsics.m123810e(this.duaid, universalLoginConfiguration.duaid) && Intrinsics.m123810e(this.locale, universalLoginConfiguration.locale) && this.siteId == universalLoginConfiguration.siteId && this.authenticationState == universalLoginConfiguration.authenticationState && Intrinsics.m123810e(this.currency, universalLoginConfiguration.currency) && this.deviceType == universalLoginConfiguration.deviceType && Intrinsics.m123810e(this.eapId, universalLoginConfiguration.eapId) && Intrinsics.m123810e(this.expUserId, universalLoginConfiguration.expUserId) && Intrinsics.m123810e(this.tuid, universalLoginConfiguration.tuid) && Intrinsics.m123810e(this.exposureInputsProvider, universalLoginConfiguration.exposureInputsProvider) && Intrinsics.m123810e(this.baseEndpointURL, universalLoginConfiguration.baseEndpointURL);
    }

    @Override // t03.InterfaceC71307i
    @NotNull
    public String getApplicationName() {
        return this.applicationName;
    }

    @Override // t03.InterfaceC71307i
    @NotNull
    public String getApplicationVersion() {
        return this.applicationVersion;
    }

    @Override // t03.InterfaceC71307i
    @NotNull
    public EnumC81284e getAuthenticationState() {
        return this.authenticationState;
    }

    @Override // t03.InterfaceC71307i
    @NotNull
    public String getBaseEndpointURL() {
        return this.baseEndpointURL;
    }

    @Override // t03.InterfaceC71307i
    @NotNull
    public String getCurrency() {
        return this.currency;
    }

    @Override // t03.InterfaceC71307i
    @NotNull
    public EnumC81319l getDeviceType() {
        return this.deviceType;
    }

    @Override // t03.InterfaceC71307i
    @NotNull
    public String getDuaid() {
        return this.duaid;
    }

    @Override // t03.InterfaceC71307i
    public Integer getEapId() {
        return this.eapId;
    }

    @Override // t03.InterfaceC71307i
    public String getExpUserId() {
        return this.expUserId;
    }

    @Override // t03.InterfaceC71307i
    @NotNull
    public InterfaceC71300b getExposureInputsProvider() {
        return this.exposureInputsProvider;
    }

    @Override // t03.InterfaceC71307i
    @NotNull
    public String getLocale() {
        return this.locale;
    }

    @Override // t03.InterfaceC71307i
    public int getSiteId() {
        return this.siteId;
    }

    @Override // t03.InterfaceC71307i
    public String getTuid() {
        return this.tuid;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((this.applicationName.hashCode() * 31) + this.applicationVersion.hashCode()) * 31) + this.duaid.hashCode()) * 31) + this.locale.hashCode()) * 31) + Integer.hashCode(this.siteId)) * 31) + this.authenticationState.hashCode()) * 31) + this.currency.hashCode()) * 31) + this.deviceType.hashCode()) * 31;
        Integer num = this.eapId;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.expUserId;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.tuid;
        return ((((iHashCode3 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.exposureInputsProvider.hashCode()) * 31) + this.baseEndpointURL.hashCode();
    }

    @NotNull
    public String toString() {
        return "UniversalLoginConfiguration(applicationName=" + this.applicationName + ", applicationVersion=" + this.applicationVersion + ", duaid=" + this.duaid + ", locale=" + this.locale + ", siteId=" + this.siteId + ", authenticationState=" + this.authenticationState + ", currency=" + this.currency + ", deviceType=" + this.deviceType + ", eapId=" + this.eapId + ", expUserId=" + this.expUserId + ", tuid=" + this.tuid + ", exposureInputsProvider=" + this.exposureInputsProvider + ", baseEndpointURL=" + this.baseEndpointURL + ")";
    }
}
