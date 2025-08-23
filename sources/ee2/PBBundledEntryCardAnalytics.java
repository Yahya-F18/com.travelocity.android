package ee2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PBBundledEntryCardVO.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0015\u0010\b¨\u0006\u0016"}, m122960d2 = {"Lee2/c;", "Ljava/io/Serializable;", "", UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", "b", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ee2.c, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class PBBundledEntryCardAnalytics implements Serializable {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String linkName;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String referrerId;

    public PBBundledEntryCardAnalytics(@NotNull String linkName, @NotNull String referrerId) {
        Intrinsics.checkNotNullParameter(linkName, "linkName");
        Intrinsics.checkNotNullParameter(referrerId, "referrerId");
        this.linkName = linkName;
        this.referrerId = referrerId;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getLinkName() {
        return this.linkName;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getReferrerId() {
        return this.referrerId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PBBundledEntryCardAnalytics)) {
            return false;
        }
        PBBundledEntryCardAnalytics pBBundledEntryCardAnalytics = (PBBundledEntryCardAnalytics) other;
        return Intrinsics.m123810e(this.linkName, pBBundledEntryCardAnalytics.linkName) && Intrinsics.m123810e(this.referrerId, pBBundledEntryCardAnalytics.referrerId);
    }

    public int hashCode() {
        return (this.linkName.hashCode() * 31) + this.referrerId.hashCode();
    }

    @NotNull
    public String toString() {
        return "PBBundledEntryCardAnalytics(linkName=" + this.linkName + ", referrerId=" + this.referrerId + ")";
    }
}
