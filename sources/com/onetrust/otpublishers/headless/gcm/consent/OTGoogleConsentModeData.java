package com.onetrust.otpublishers.headless.gcm.consent;

import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Keep
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0019"}, m122960d2 = {"Lcom/onetrust/otpublishers/headless/gcm/consent/OTGoogleConsentModeData;", "", "sdkStatus", "Lcom/onetrust/otpublishers/headless/gcm/consent/OTSDKStatus;", "consentType", "Lcom/onetrust/otpublishers/headless/gcm/consent/OTGoogleConsentType;", "(Lcom/onetrust/otpublishers/headless/gcm/consent/OTSDKStatus;Lcom/onetrust/otpublishers/headless/gcm/consent/OTGoogleConsentType;)V", "getConsentType", "()Lcom/onetrust/otpublishers/headless/gcm/consent/OTGoogleConsentType;", "setConsentType", "(Lcom/onetrust/otpublishers/headless/gcm/consent/OTGoogleConsentType;)V", "getSdkStatus", "()Lcom/onetrust/otpublishers/headless/gcm/consent/OTSDKStatus;", "setSdkStatus", "(Lcom/onetrust/otpublishers/headless/gcm/consent/OTSDKStatus;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "OTPublishersHeadlessSDK_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
/* loaded from: classes11.dex */
public final /* data */ class OTGoogleConsentModeData {

    @NotNull
    private OTGoogleConsentType consentType;

    @NotNull
    private OTSDKStatus sdkStatus;

    /* JADX WARN: Multi-variable type inference failed */
    public OTGoogleConsentModeData() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ OTGoogleConsentModeData copy$default(OTGoogleConsentModeData oTGoogleConsentModeData, OTSDKStatus oTSDKStatus, OTGoogleConsentType oTGoogleConsentType, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            oTSDKStatus = oTGoogleConsentModeData.sdkStatus;
        }
        if ((i14 & 2) != 0) {
            oTGoogleConsentType = oTGoogleConsentModeData.consentType;
        }
        return oTGoogleConsentModeData.copy(oTSDKStatus, oTGoogleConsentType);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final OTSDKStatus getSdkStatus() {
        return this.sdkStatus;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final OTGoogleConsentType getConsentType() {
        return this.consentType;
    }

    @NotNull
    public final OTGoogleConsentModeData copy(@NotNull OTSDKStatus sdkStatus, @NotNull OTGoogleConsentType consentType) {
        Intrinsics.checkNotNullParameter(sdkStatus, "sdkStatus");
        Intrinsics.checkNotNullParameter(consentType, "consentType");
        return new OTGoogleConsentModeData(sdkStatus, consentType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OTGoogleConsentModeData)) {
            return false;
        }
        OTGoogleConsentModeData oTGoogleConsentModeData = (OTGoogleConsentModeData) other;
        return this.sdkStatus == oTGoogleConsentModeData.sdkStatus && Intrinsics.m123810e(this.consentType, oTGoogleConsentModeData.consentType);
    }

    @NotNull
    public final OTGoogleConsentType getConsentType() {
        return this.consentType;
    }

    @NotNull
    public final OTSDKStatus getSdkStatus() {
        return this.sdkStatus;
    }

    public int hashCode() {
        return (this.sdkStatus.hashCode() * 31) + this.consentType.hashCode();
    }

    public final void setConsentType(@NotNull OTGoogleConsentType oTGoogleConsentType) {
        Intrinsics.checkNotNullParameter(oTGoogleConsentType, "<set-?>");
        this.consentType = oTGoogleConsentType;
    }

    public final void setSdkStatus(@NotNull OTSDKStatus oTSDKStatus) {
        Intrinsics.checkNotNullParameter(oTSDKStatus, "<set-?>");
        this.sdkStatus = oTSDKStatus;
    }

    @NotNull
    public String toString() {
        return "OTGoogleConsentModeData(sdkStatus=" + this.sdkStatus + ", consentType=" + this.consentType + ')';
    }

    public OTGoogleConsentModeData(@NotNull OTSDKStatus sdkStatus, @NotNull OTGoogleConsentType consentType) {
        Intrinsics.checkNotNullParameter(sdkStatus, "sdkStatus");
        Intrinsics.checkNotNullParameter(consentType, "consentType");
        this.sdkStatus = sdkStatus;
        this.consentType = consentType;
    }

    public /* synthetic */ OTGoogleConsentModeData(OTSDKStatus oTSDKStatus, OTGoogleConsentType oTGoogleConsentType, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? OTSDKStatus.NOT_INITIALIZED : oTSDKStatus, (i14 & 2) != 0 ? new OTGoogleConsentType(null, null, null, null, null, null, null, 127, null) : oTGoogleConsentType);
    }
}
