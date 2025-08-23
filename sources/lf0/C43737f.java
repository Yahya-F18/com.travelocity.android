package lf0;

import af0.EnumC0756c;
import cf0.DatadogContext;
import cf0.DeviceInfo;
import cf0.EnumC8118c;
import cf0.NetworkInfo;
import cf0.ProcessInfo;
import cf0.TimeInfo;
import cf0.UserInfo;
import cg0.InterfaceC8152a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import eg0.InterfaceC24719g;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import yg0.EnumC85379a;

/* compiled from: DatadogContextProvider.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J-\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\t0\bH\u0016¢\u0006\u0004\b\f\u0010\rJ%\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\t0\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\n\u001a\u00020\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Llf0/f;", "Llf0/a;", "Llf0/e;", "coreFeature", "<init>", "(Llf0/e;)V", "", "feature", "", "", "context", "", "b", "(Ljava/lang/String;Ljava/util/Map;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Ljava/util/Map;", "Llf0/e;", "getCoreFeature", "()Llf0/e;", "Lcf0/a;", "getContext", "()Lcf0/a;", "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: lf0.f */
/* loaded from: classes17.dex */
public final class C43737f implements InterfaceC43732a {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C43736e coreFeature;

    public C43737f(@NotNull C43736e coreFeature) {
        Intrinsics.checkNotNullParameter(coreFeature, "coreFeature");
        this.coreFeature = coreFeature;
    }

    @Override // lf0.InterfaceC43732a
    @NotNull
    /* renamed from: a */
    public Map<String, Object> mo137314a(@NotNull String feature) {
        Intrinsics.checkNotNullParameter(feature, "feature");
        Map<String, Object> map = this.coreFeature.m137327A().get(feature);
        return map == null ? C41077t.m123590j() : map;
    }

    @Override // lf0.InterfaceC43732a
    /* renamed from: b */
    public void mo137315b(@NotNull String feature, @NotNull Map<String, ? extends Object> context) {
        Intrinsics.checkNotNullParameter(feature, "feature");
        Intrinsics.checkNotNullParameter(context, "context");
        this.coreFeature.m137327A().put(feature, context);
    }

    @Override // lf0.InterfaceC43732a
    @NotNull
    public DatadogContext getContext() {
        EnumC0756c site = this.coreFeature.getSite();
        String clientToken = this.coreFeature.getClientToken();
        String serviceName = this.coreFeature.getServiceName();
        String envName = this.coreFeature.getEnvName();
        String version = this.coreFeature.getPackageVersionProvider().getVersion();
        String variant = this.coreFeature.getVariant();
        String sdkVersion = this.coreFeature.getSdkVersion();
        String sourceName = this.coreFeature.getSourceName();
        InterfaceC24719g timeProvider = this.coreFeature.getTimeProvider();
        long jMo73368b = timeProvider.mo73368b();
        long jMo73367a = timeProvider.mo73367a();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        long nanos = timeUnit.toNanos(jMo73368b);
        long nanos2 = timeUnit.toNanos(jMo73367a);
        long j14 = jMo73367a - jMo73368b;
        TimeInfo timeInfo = new TimeInfo(nanos, nanos2, timeUnit.toNanos(j14), j14);
        ProcessInfo processInfo = new ProcessInfo(this.coreFeature.getIsMainProcess());
        NetworkInfo lastNetworkInfo = this.coreFeature.getNetworkInfoProvider().getLastNetworkInfo();
        InterfaceC8152a interfaceC8152aM137376p = this.coreFeature.m137376p();
        String deviceName = interfaceC8152aM137376p.getDeviceName();
        String deviceBrand = interfaceC8152aM137376p.getDeviceBrand();
        EnumC8118c deviceType = interfaceC8152aM137376p.getDeviceType();
        DeviceInfo deviceInfo = new DeviceInfo(deviceName, deviceBrand, interfaceC8152aM137376p.getDeviceModel(), deviceType, interfaceC8152aM137376p.getDeviceBuildId(), interfaceC8152aM137376p.getOsName(), interfaceC8152aM137376p.getOsMajorVersion(), interfaceC8152aM137376p.getOsVersion(), interfaceC8152aM137376p.getArchitecture(), interfaceC8152aM137376p.getNumberOfDisplays());
        UserInfo internalUserInfo = this.coreFeature.getUserInfoProvider().getInternalUserInfo();
        EnumC85379a enumC85379a = this.coreFeature.getTrackingConsentProvider().getCom.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils.CONSENT_TYPE java.lang.String();
        String appBuildId = this.coreFeature.getAppBuildId();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Iterator<Map.Entry<String, Map<String, Object>>> it = this.coreFeature.m137327A().entrySet().iterator(); it.hasNext(); it = it) {
            Map.Entry<String, Map<String, Object>> next = it.next();
            linkedHashMap.put(next.getKey(), C41077t.m123604x(next.getValue()));
        }
        return new DatadogContext(site, clientToken, serviceName, envName, version, variant, sourceName, sdkVersion, timeInfo, processInfo, lastNetworkInfo, deviceInfo, internalUserInfo, enumC85379a, appBuildId, linkedHashMap);
    }
}
