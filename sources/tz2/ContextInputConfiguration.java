package tz2;

import com.expedia.analytics.legacy.carnival.model.CarnivalConstants;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.DebugContextInput;
import md0.EnumC49272mm;
import md0.yf0;
import org.jetbrains.annotations.NotNull;

/* compiled from: ContextInputProvider.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u001a\b\u0087\b\u0018\u00002\u00020\u0001B\u0089\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001e\u0010\u0017R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u001f\u001a\u0004\b \u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u001f\u001a\u0004\b\"\u0010\u0017R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010\u0019R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b!\u0010(R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\u001f\u001a\u0004\b-\u0010\u0017R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b+\u0010\u001f\u001a\u0004\b.\u0010\u0017R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b-\u0010/\u001a\u0004\b)\u00100R\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b1\u0010\u001f\u001a\u0004\b1\u0010\u0017R\u0017\u0010\u0010\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b%\u0010\u001f\u001a\u0004\b#\u0010\u0017R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b&\u00104R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b.\u0010*\u001a\u0004\b2\u0010,¨\u00065"}, m122960d2 = {"Ltz2/f;", "", "", "applicationName", "applicationVersion", CarnivalConstants.APP_OPEN_LAUNCH_RELAUNCH_DUAID, "", "siteId", "Lmd0/mm;", "authenticationState", "eapId", "expUserId", "tuid", "Lmd0/yf0;", "deviceType", C20314k.a.f69542n, "currency", "Lmd0/xd0;", "debugContextInput", "tpid", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILmd0/mm;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Lmd0/yf0;Ljava/lang/String;Ljava/lang/String;Lmd0/xd0;Ljava/lang/Integer;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "g", "d", "I", "k", "e", "Lmd0/mm;", "()Lmd0/mm;", PhoneLaunchActivity.TAG, "Ljava/lang/Integer;", "h", "()Ljava/lang/Integer;", "i", "m", "Lmd0/yf0;", "()Lmd0/yf0;", "j", "l", "Lmd0/xd0;", "()Lmd0/xd0;", "shared-ui-core_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tz2.f, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class ContextInputConfiguration {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String applicationName;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String applicationVersion;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String duaid;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final int siteId;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC49272mm authenticationState;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final Integer eapId;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final String expUserId;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final String tuid;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final yf0 deviceType;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final String locale;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    @NotNull
    public final String currency;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final DebugContextInput debugContextInput;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final Integer tpid;

    public ContextInputConfiguration(@NotNull String applicationName, @NotNull String applicationVersion, @NotNull String duaid, int i14, @NotNull EnumC49272mm authenticationState, Integer num, String str, String str2, @NotNull yf0 deviceType, @NotNull String locale, @NotNull String currency, DebugContextInput debugContextInput, Integer num2) {
        Intrinsics.checkNotNullParameter(applicationName, "applicationName");
        Intrinsics.checkNotNullParameter(applicationVersion, "applicationVersion");
        Intrinsics.checkNotNullParameter(duaid, "duaid");
        Intrinsics.checkNotNullParameter(authenticationState, "authenticationState");
        Intrinsics.checkNotNullParameter(deviceType, "deviceType");
        Intrinsics.checkNotNullParameter(locale, "locale");
        Intrinsics.checkNotNullParameter(currency, "currency");
        this.applicationName = applicationName;
        this.applicationVersion = applicationVersion;
        this.duaid = duaid;
        this.siteId = i14;
        this.authenticationState = authenticationState;
        this.eapId = num;
        this.expUserId = str;
        this.tuid = str2;
        this.deviceType = deviceType;
        this.locale = locale;
        this.currency = currency;
        this.debugContextInput = debugContextInput;
        this.tpid = num2;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getApplicationName() {
        return this.applicationName;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getApplicationVersion() {
        return this.applicationVersion;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final EnumC49272mm getAuthenticationState() {
        return this.authenticationState;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getCurrency() {
        return this.currency;
    }

    /* renamed from: e, reason: from getter */
    public final DebugContextInput getDebugContextInput() {
        return this.debugContextInput;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ContextInputConfiguration)) {
            return false;
        }
        ContextInputConfiguration contextInputConfiguration = (ContextInputConfiguration) other;
        return Intrinsics.m123810e(this.applicationName, contextInputConfiguration.applicationName) && Intrinsics.m123810e(this.applicationVersion, contextInputConfiguration.applicationVersion) && Intrinsics.m123810e(this.duaid, contextInputConfiguration.duaid) && this.siteId == contextInputConfiguration.siteId && this.authenticationState == contextInputConfiguration.authenticationState && Intrinsics.m123810e(this.eapId, contextInputConfiguration.eapId) && Intrinsics.m123810e(this.expUserId, contextInputConfiguration.expUserId) && Intrinsics.m123810e(this.tuid, contextInputConfiguration.tuid) && this.deviceType == contextInputConfiguration.deviceType && Intrinsics.m123810e(this.locale, contextInputConfiguration.locale) && Intrinsics.m123810e(this.currency, contextInputConfiguration.currency) && Intrinsics.m123810e(this.debugContextInput, contextInputConfiguration.debugContextInput) && Intrinsics.m123810e(this.tpid, contextInputConfiguration.tpid);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final yf0 getDeviceType() {
        return this.deviceType;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final String getDuaid() {
        return this.duaid;
    }

    /* renamed from: h, reason: from getter */
    public final Integer getEapId() {
        return this.eapId;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.applicationName.hashCode() * 31) + this.applicationVersion.hashCode()) * 31) + this.duaid.hashCode()) * 31) + Integer.hashCode(this.siteId)) * 31) + this.authenticationState.hashCode()) * 31;
        Integer num = this.eapId;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.expUserId;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.tuid;
        int iHashCode4 = (((((((iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.deviceType.hashCode()) * 31) + this.locale.hashCode()) * 31) + this.currency.hashCode()) * 31;
        DebugContextInput debugContextInput = this.debugContextInput;
        int iHashCode5 = (iHashCode4 + (debugContextInput == null ? 0 : debugContextInput.hashCode())) * 31;
        Integer num2 = this.tpid;
        return iHashCode5 + (num2 != null ? num2.hashCode() : 0);
    }

    /* renamed from: i, reason: from getter */
    public final String getExpUserId() {
        return this.expUserId;
    }

    @NotNull
    /* renamed from: j, reason: from getter */
    public final String getLocale() {
        return this.locale;
    }

    /* renamed from: k, reason: from getter */
    public final int getSiteId() {
        return this.siteId;
    }

    /* renamed from: l, reason: from getter */
    public final Integer getTpid() {
        return this.tpid;
    }

    /* renamed from: m, reason: from getter */
    public final String getTuid() {
        return this.tuid;
    }

    @NotNull
    public String toString() {
        return "ContextInputConfiguration(applicationName=" + this.applicationName + ", applicationVersion=" + this.applicationVersion + ", duaid=" + this.duaid + ", siteId=" + this.siteId + ", authenticationState=" + this.authenticationState + ", eapId=" + this.eapId + ", expUserId=" + this.expUserId + ", tuid=" + this.tuid + ", deviceType=" + this.deviceType + ", locale=" + this.locale + ", currency=" + this.currency + ", debugContextInput=" + this.debugContextInput + ", tpid=" + this.tpid + ")";
    }

    public /* synthetic */ ContextInputConfiguration(String str, String str2, String str3, int i14, EnumC49272mm enumC49272mm, Integer num, String str4, String str5, yf0 yf0Var, String str6, String str7, DebugContextInput debugContextInput, Integer num2, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, i14, enumC49272mm, (i15 & 32) != 0 ? 0 : num, (i15 & 64) != 0 ? null : str4, (i15 & 128) != 0 ? "-1" : str5, (i15 & 256) != 0 ? yf0.f206728g : yf0Var, (i15 & 512) != 0 ? "en_US" : str6, (i15 & 1024) != 0 ? "USD" : str7, (i15 & 2048) != 0 ? null : debugContextInput, (i15 & 4096) != 0 ? 0 : num2);
    }
}
