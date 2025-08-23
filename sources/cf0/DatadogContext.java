package cf0;

import af0.EnumC0756c;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import yg0.EnumC85379a;

/* compiled from: DatadogContext.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b%\b\u0086\b\u0018\u00002\u00020\u0001B£\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\u0004\u0012\u0006\u0010\u000b\u001a\u00020\u0004\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0004\u0012 \u0010\u001a\u001a\u001c\u0012\u0004\u0012\u00020\u0004\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00190\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010 \u001a\u00020\u001fHÖ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010$\u001a\u00020#2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b$\u0010%R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b*\u0010\u001eR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b,\u0010+\u001a\u0004\b-\u0010\u001eR\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b.\u0010+\u001a\u0004\b.\u0010\u001eR\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b/\u0010+\u001a\u0004\b0\u0010\u001eR\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b1\u0010+\u001a\u0004\b2\u0010\u001eR\u0017\u0010\n\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b3\u0010+\u001a\u0004\b4\u0010\u001eR\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b5\u0010+\u001a\u0004\b5\u0010\u001eR\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b-\u00106\u001a\u0004\b7\u00108R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b(\u00109\u001a\u0004\b3\u0010:R\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b4\u0010;\u001a\u0004\b1\u0010<R\u0017\u0010\u0013\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b7\u0010=\u001a\u0004\b,\u0010>R\u0017\u0010\u0015\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\b?\u0010AR\u0017\u0010\u0017\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b2\u0010B\u001a\u0004\bC\u0010DR\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b0\u0010+\u001a\u0004\b&\u0010\u001eR1\u0010\u001a\u001a\u001c\u0012\u0004\u0012\u00020\u0004\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00190\u00198\u0006¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\b/\u0010G¨\u0006H"}, m122960d2 = {"Lcf0/a;", "", "Laf0/c;", "site", "", "clientToken", "service", "env", "version", "variant", "source", "sdkVersion", "Lcf0/f;", "time", "Lcf0/e;", "processInfo", "Lcf0/d;", "networkInfo", "Lcf0/b;", "deviceInfo", "Lcf0/g;", "userInfo", "Lyg0/a;", "trackingConsent", "appBuildId", "", "featuresContext", "<init>", "(Laf0/c;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcf0/f;Lcf0/e;Lcf0/d;Lcf0/b;Lcf0/g;Lyg0/a;Ljava/lang/String;Ljava/util/Map;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Laf0/c;", "j", "()Laf0/c;", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "i", "d", "e", "o", PhoneLaunchActivity.TAG, "n", "g", "k", "h", "Lcf0/f;", "l", "()Lcf0/f;", "Lcf0/e;", "()Lcf0/e;", "Lcf0/d;", "()Lcf0/d;", "Lcf0/b;", "()Lcf0/b;", "m", "Lcf0/g;", "()Lcf0/g;", "Lyg0/a;", "getTrackingConsent", "()Lyg0/a;", "p", "Ljava/util/Map;", "()Ljava/util/Map;", "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: cf0.a, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class DatadogContext {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC0756c site;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String clientToken;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String service;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String env;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String version;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String variant;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final String source;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final String sdkVersion;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final TimeInfo time;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final ProcessInfo processInfo;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    @NotNull
    public final NetworkInfo networkInfo;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    @NotNull
    public final DeviceInfo deviceInfo;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    @NotNull
    public final UserInfo userInfo;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC85379a trackingConsent;

    /* renamed from: o, reason: from kotlin metadata and from toString */
    public final String appBuildId;

    /* renamed from: p, reason: from kotlin metadata and from toString */
    @NotNull
    public final Map<String, Map<String, Object>> featuresContext;

    /* JADX WARN: Multi-variable type inference failed */
    public DatadogContext(@NotNull EnumC0756c site, @NotNull String clientToken, @NotNull String service, @NotNull String env, @NotNull String version, @NotNull String variant, @NotNull String source, @NotNull String sdkVersion, @NotNull TimeInfo time, @NotNull ProcessInfo processInfo, @NotNull NetworkInfo networkInfo, @NotNull DeviceInfo deviceInfo, @NotNull UserInfo userInfo, @NotNull EnumC85379a trackingConsent, String str, @NotNull Map<String, ? extends Map<String, ? extends Object>> featuresContext) {
        Intrinsics.checkNotNullParameter(site, "site");
        Intrinsics.checkNotNullParameter(clientToken, "clientToken");
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(env, "env");
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(variant, "variant");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(sdkVersion, "sdkVersion");
        Intrinsics.checkNotNullParameter(time, "time");
        Intrinsics.checkNotNullParameter(processInfo, "processInfo");
        Intrinsics.checkNotNullParameter(networkInfo, "networkInfo");
        Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
        Intrinsics.checkNotNullParameter(userInfo, "userInfo");
        Intrinsics.checkNotNullParameter(trackingConsent, "trackingConsent");
        Intrinsics.checkNotNullParameter(featuresContext, "featuresContext");
        this.site = site;
        this.clientToken = clientToken;
        this.service = service;
        this.env = env;
        this.version = version;
        this.variant = variant;
        this.source = source;
        this.sdkVersion = sdkVersion;
        this.time = time;
        this.processInfo = processInfo;
        this.networkInfo = networkInfo;
        this.deviceInfo = deviceInfo;
        this.userInfo = userInfo;
        this.trackingConsent = trackingConsent;
        this.appBuildId = str;
        this.featuresContext = featuresContext;
    }

    /* renamed from: a, reason: from getter */
    public final String getAppBuildId() {
        return this.appBuildId;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getClientToken() {
        return this.clientToken;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final DeviceInfo getDeviceInfo() {
        return this.deviceInfo;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getEnv() {
        return this.env;
    }

    @NotNull
    /* renamed from: e */
    public final Map<String, Map<String, Object>> m33341e() {
        return this.featuresContext;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DatadogContext)) {
            return false;
        }
        DatadogContext datadogContext = (DatadogContext) other;
        return this.site == datadogContext.site && Intrinsics.m123810e(this.clientToken, datadogContext.clientToken) && Intrinsics.m123810e(this.service, datadogContext.service) && Intrinsics.m123810e(this.env, datadogContext.env) && Intrinsics.m123810e(this.version, datadogContext.version) && Intrinsics.m123810e(this.variant, datadogContext.variant) && Intrinsics.m123810e(this.source, datadogContext.source) && Intrinsics.m123810e(this.sdkVersion, datadogContext.sdkVersion) && Intrinsics.m123810e(this.time, datadogContext.time) && Intrinsics.m123810e(this.processInfo, datadogContext.processInfo) && Intrinsics.m123810e(this.networkInfo, datadogContext.networkInfo) && Intrinsics.m123810e(this.deviceInfo, datadogContext.deviceInfo) && Intrinsics.m123810e(this.userInfo, datadogContext.userInfo) && this.trackingConsent == datadogContext.trackingConsent && Intrinsics.m123810e(this.appBuildId, datadogContext.appBuildId) && Intrinsics.m123810e(this.featuresContext, datadogContext.featuresContext);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final NetworkInfo getNetworkInfo() {
        return this.networkInfo;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final ProcessInfo getProcessInfo() {
        return this.processInfo;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final String getSdkVersion() {
        return this.sdkVersion;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((((((((((((this.site.hashCode() * 31) + this.clientToken.hashCode()) * 31) + this.service.hashCode()) * 31) + this.env.hashCode()) * 31) + this.version.hashCode()) * 31) + this.variant.hashCode()) * 31) + this.source.hashCode()) * 31) + this.sdkVersion.hashCode()) * 31) + this.time.hashCode()) * 31) + this.processInfo.hashCode()) * 31) + this.networkInfo.hashCode()) * 31) + this.deviceInfo.hashCode()) * 31) + this.userInfo.hashCode()) * 31) + this.trackingConsent.hashCode()) * 31;
        String str = this.appBuildId;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.featuresContext.hashCode();
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final String getService() {
        return this.service;
    }

    @NotNull
    /* renamed from: j, reason: from getter */
    public final EnumC0756c getSite() {
        return this.site;
    }

    @NotNull
    /* renamed from: k, reason: from getter */
    public final String getSource() {
        return this.source;
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final TimeInfo getTime() {
        return this.time;
    }

    @NotNull
    /* renamed from: m, reason: from getter */
    public final UserInfo getUserInfo() {
        return this.userInfo;
    }

    @NotNull
    /* renamed from: n, reason: from getter */
    public final String getVariant() {
        return this.variant;
    }

    @NotNull
    /* renamed from: o, reason: from getter */
    public final String getVersion() {
        return this.version;
    }

    @NotNull
    public String toString() {
        return "DatadogContext(site=" + this.site + ", clientToken=" + this.clientToken + ", service=" + this.service + ", env=" + this.env + ", version=" + this.version + ", variant=" + this.variant + ", source=" + this.source + ", sdkVersion=" + this.sdkVersion + ", time=" + this.time + ", processInfo=" + this.processInfo + ", networkInfo=" + this.networkInfo + ", deviceInfo=" + this.deviceInfo + ", userInfo=" + this.userInfo + ", trackingConsent=" + this.trackingConsent + ", appBuildId=" + this.appBuildId + ", featuresContext=" + this.featuresContext + ")";
    }
}
