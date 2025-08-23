package md0;

import com.appsflyer.AppsFlyerProperties;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: UniversalProfileCommunicationPreferenceUnsubRequestInput.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0010\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000fR\u0017\u0010\u0013\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0004R\u0017\u0010\u0015\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0014\u0010\u0004R\u001f\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00168\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R\u001f\u0010\u001c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00168\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0018\u001a\u0004\b\u001b\u0010\u0019¨\u0006\u001d"}, m122960d2 = {"Lmd0/tt4;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lmd0/m30;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/m30;", "()Lmd0/m30;", AppsFlyerProperties.CHANNEL, "b", "Ljava/lang/String;", "checksum", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "egAccountId", "Lma/w0;", "d", "Lma/w0;", "()Lma/w0;", "emlCid", "e", "emlDtl", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.tt4, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class UniversalProfileCommunicationPreferenceUnsubRequestInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final m30 channel;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String checksum;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String egAccountId;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> emlCid;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> emlDtl;

    @NotNull
    /* renamed from: a, reason: from getter */
    public final m30 getChannel() {
        return this.channel;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getChecksum() {
        return this.checksum;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getEgAccountId() {
        return this.egAccountId;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC46506w0<String> m158771d() {
        return this.emlCid;
    }

    @NotNull
    /* renamed from: e */
    public final AbstractC46506w0<String> m158772e() {
        return this.emlDtl;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UniversalProfileCommunicationPreferenceUnsubRequestInput)) {
            return false;
        }
        UniversalProfileCommunicationPreferenceUnsubRequestInput universalProfileCommunicationPreferenceUnsubRequestInput = (UniversalProfileCommunicationPreferenceUnsubRequestInput) other;
        return this.channel == universalProfileCommunicationPreferenceUnsubRequestInput.channel && Intrinsics.m123810e(this.checksum, universalProfileCommunicationPreferenceUnsubRequestInput.checksum) && Intrinsics.m123810e(this.egAccountId, universalProfileCommunicationPreferenceUnsubRequestInput.egAccountId) && Intrinsics.m123810e(this.emlCid, universalProfileCommunicationPreferenceUnsubRequestInput.emlCid) && Intrinsics.m123810e(this.emlDtl, universalProfileCommunicationPreferenceUnsubRequestInput.emlDtl);
    }

    public int hashCode() {
        return (((((((this.channel.hashCode() * 31) + this.checksum.hashCode()) * 31) + this.egAccountId.hashCode()) * 31) + this.emlCid.hashCode()) * 31) + this.emlDtl.hashCode();
    }

    @NotNull
    public String toString() {
        return "UniversalProfileCommunicationPreferenceUnsubRequestInput(channel=" + this.channel + ", checksum=" + this.checksum + ", egAccountId=" + this.egAccountId + ", emlCid=" + this.emlCid + ", emlDtl=" + this.emlDtl + ")";
    }
}
