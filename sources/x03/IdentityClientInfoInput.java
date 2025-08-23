package x03;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: IdentityClientInfoInput.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u0010R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0019\u001a\u0004\b\u001a\u0010\u0010R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001dR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0019\u001a\u0004\b\u001e\u0010\u0010R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001f\u0010!R\u001f\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\"\u0010$¨\u0006%"}, m122960d2 = {"Lx03/d1;", "", "", "appName", Constants.APP_VERSION_COOKIE, "Lx03/c1;", "channelType", "deviceOS", "Lx03/l;", "deviceType", "Lma/w0;", "Lx03/f3;", "pageLocation", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lx03/c1;Ljava/lang/String;Lx03/l;Lma/w0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lx03/c1;", "()Lx03/c1;", "d", "e", "Lx03/l;", "()Lx03/l;", PhoneLaunchActivity.TAG, "Lma/w0;", "()Lma/w0;", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: x03.d1, reason: from toString */
/* loaded from: classes3.dex */
public final /* data */ class IdentityClientInfoInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String appName;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String appVersion;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC81276c1 channelType;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String deviceOS;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC81319l deviceType;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<EnumC81293f3> pageLocation;

    /* JADX WARN: Multi-variable type inference failed */
    public IdentityClientInfoInput(@NotNull String appName, @NotNull String appVersion, @NotNull EnumC81276c1 channelType, @NotNull String deviceOS, @NotNull EnumC81319l deviceType, @NotNull AbstractC46506w0<? extends EnumC81293f3> pageLocation) {
        Intrinsics.checkNotNullParameter(appName, "appName");
        Intrinsics.checkNotNullParameter(appVersion, "appVersion");
        Intrinsics.checkNotNullParameter(channelType, "channelType");
        Intrinsics.checkNotNullParameter(deviceOS, "deviceOS");
        Intrinsics.checkNotNullParameter(deviceType, "deviceType");
        Intrinsics.checkNotNullParameter(pageLocation, "pageLocation");
        this.appName = appName;
        this.appVersion = appVersion;
        this.channelType = channelType;
        this.deviceOS = deviceOS;
        this.deviceType = deviceType;
        this.pageLocation = pageLocation;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getAppName() {
        return this.appName;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getAppVersion() {
        return this.appVersion;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final EnumC81276c1 getChannelType() {
        return this.channelType;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getDeviceOS() {
        return this.deviceOS;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final EnumC81319l getDeviceType() {
        return this.deviceType;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IdentityClientInfoInput)) {
            return false;
        }
        IdentityClientInfoInput identityClientInfoInput = (IdentityClientInfoInput) other;
        return Intrinsics.m123810e(this.appName, identityClientInfoInput.appName) && Intrinsics.m123810e(this.appVersion, identityClientInfoInput.appVersion) && this.channelType == identityClientInfoInput.channelType && Intrinsics.m123810e(this.deviceOS, identityClientInfoInput.deviceOS) && this.deviceType == identityClientInfoInput.deviceType && Intrinsics.m123810e(this.pageLocation, identityClientInfoInput.pageLocation);
    }

    @NotNull
    /* renamed from: f */
    public final AbstractC46506w0<EnumC81293f3> m257021f() {
        return this.pageLocation;
    }

    public int hashCode() {
        return (((((((((this.appName.hashCode() * 31) + this.appVersion.hashCode()) * 31) + this.channelType.hashCode()) * 31) + this.deviceOS.hashCode()) * 31) + this.deviceType.hashCode()) * 31) + this.pageLocation.hashCode();
    }

    @NotNull
    public String toString() {
        return "IdentityClientInfoInput(appName=" + this.appName + ", appVersion=" + this.appVersion + ", channelType=" + this.channelType + ", deviceOS=" + this.deviceOS + ", deviceType=" + this.deviceType + ", pageLocation=" + this.pageLocation + ")";
    }

    public /* synthetic */ IdentityClientInfoInput(String str, String str2, EnumC81276c1 enumC81276c1, String str3, EnumC81319l enumC81319l, AbstractC46506w0 abstractC46506w0, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, enumC81276c1, str3, enumC81319l, (i14 & 32) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0);
    }
}
