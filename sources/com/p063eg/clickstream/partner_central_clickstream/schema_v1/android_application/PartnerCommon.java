package com.p063eg.clickstream.partner_central_clickstream.schema_v1.android_application;

import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: PartnerCommon.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u0000 \u00162\u00020\u0001:\u0002\u0015\u0016B\u001d\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0007\"\u0004\b\u000b\u0010\t¨\u0006\u0017"}, m122960d2 = {"Lcom/eg/clickstream/partner_central_clickstream/schema_v1/android_application/PartnerCommon;", "", "epcSessionCookieId", "", "spxPartnerTuid", "(Ljava/lang/String;Ljava/lang/String;)V", "getEpcSessionCookieId", "()Ljava/lang/String;", "setEpcSessionCookieId", "(Ljava/lang/String;)V", "getSpxPartnerTuid", "setSpxPartnerTuid", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "Builder", "Companion", "clickstream-sdk-android_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* loaded from: classes13.dex */
public final /* data */ class PartnerCommon {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @InterfaceC55851c("epc_session_cookie_id")
    private String epcSessionCookieId;

    @InterfaceC55851c("spx_partner_tuid")
    private String spxPartnerTuid;

    /* compiled from: PartnerCommon.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007\b\u0000¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0006\u001a\u00020\u0007J\u0010\u0010\u0003\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004J\u0010\u0010\u0005\u001a\u00020\u00002\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\b"}, m122960d2 = {"Lcom/eg/clickstream/partner_central_clickstream/schema_v1/android_application/PartnerCommon$Builder;", "", "()V", "epcSessionCookieId", "", "spxPartnerTuid", "build", "Lcom/eg/clickstream/partner_central_clickstream/schema_v1/android_application/PartnerCommon;", "clickstream-sdk-android_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    public static final class Builder {
        private String epcSessionCookieId;
        private String spxPartnerTuid;

        @NotNull
        public final PartnerCommon build() {
            return new PartnerCommon(this.epcSessionCookieId, this.spxPartnerTuid);
        }

        @NotNull
        public final Builder epcSessionCookieId(String epcSessionCookieId) {
            this.epcSessionCookieId = epcSessionCookieId;
            return this;
        }

        @NotNull
        public final Builder spxPartnerTuid(String spxPartnerTuid) {
            this.spxPartnerTuid = spxPartnerTuid;
            return this;
        }
    }

    /* compiled from: PartnerCommon.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0007¨\u0006\u0005"}, m122960d2 = {"Lcom/eg/clickstream/partner_central_clickstream/schema_v1/android_application/PartnerCommon$Companion;", "", "()V", "builder", "Lcom/eg/clickstream/partner_central_clickstream/schema_v1/android_application/PartnerCommon$Builder;", "clickstream-sdk-android_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final Builder builder() {
            return new Builder();
        }

        private Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PartnerCommon() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    @JvmStatic
    @NotNull
    public static final Builder builder() {
        return INSTANCE.builder();
    }

    public static /* synthetic */ PartnerCommon copy$default(PartnerCommon partnerCommon, String str, String str2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = partnerCommon.epcSessionCookieId;
        }
        if ((i14 & 2) != 0) {
            str2 = partnerCommon.spxPartnerTuid;
        }
        return partnerCommon.copy(str, str2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getEpcSessionCookieId() {
        return this.epcSessionCookieId;
    }

    /* renamed from: component2, reason: from getter */
    public final String getSpxPartnerTuid() {
        return this.spxPartnerTuid;
    }

    @NotNull
    public final PartnerCommon copy(String epcSessionCookieId, String spxPartnerTuid) {
        return new PartnerCommon(epcSessionCookieId, spxPartnerTuid);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PartnerCommon)) {
            return false;
        }
        PartnerCommon partnerCommon = (PartnerCommon) other;
        return Intrinsics.m123810e(this.epcSessionCookieId, partnerCommon.epcSessionCookieId) && Intrinsics.m123810e(this.spxPartnerTuid, partnerCommon.spxPartnerTuid);
    }

    public final String getEpcSessionCookieId() {
        return this.epcSessionCookieId;
    }

    public final String getSpxPartnerTuid() {
        return this.spxPartnerTuid;
    }

    public int hashCode() {
        String str = this.epcSessionCookieId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.spxPartnerTuid;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final void setEpcSessionCookieId(String str) {
        this.epcSessionCookieId = str;
    }

    public final void setSpxPartnerTuid(String str) {
        this.spxPartnerTuid = str;
    }

    @NotNull
    public String toString() {
        return "PartnerCommon(epcSessionCookieId=" + this.epcSessionCookieId + ", spxPartnerTuid=" + this.spxPartnerTuid + ")";
    }

    public PartnerCommon(String str, String str2) {
        this.epcSessionCookieId = str;
        this.spxPartnerTuid = str2;
    }

    public /* synthetic */ PartnerCommon(String str, String str2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : str, (i14 & 2) != 0 ? null : str2);
    }
}
