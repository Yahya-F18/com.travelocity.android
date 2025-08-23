package ee2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PBBundledEntryCardVO.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0017\u0010\nR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Lee2/b;", "Ljava/io/Serializable;", "", "value", "relativePath", "Lee2/c;", "analytics", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lee2/c;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "b", "e", "getRelativePath", PhoneLaunchActivity.TAG, "Lee2/c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lee2/c;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ee2.b, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class PBBundledEntryCardAction implements Serializable {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String value;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String relativePath;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final PBBundledEntryCardAnalytics analytics;

    public PBBundledEntryCardAction(@NotNull String value, @NotNull String relativePath, PBBundledEntryCardAnalytics pBBundledEntryCardAnalytics) {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(relativePath, "relativePath");
        this.value = value;
        this.relativePath = relativePath;
        this.analytics = pBBundledEntryCardAnalytics;
    }

    /* renamed from: a, reason: from getter */
    public final PBBundledEntryCardAnalytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PBBundledEntryCardAction)) {
            return false;
        }
        PBBundledEntryCardAction pBBundledEntryCardAction = (PBBundledEntryCardAction) other;
        return Intrinsics.m123810e(this.value, pBBundledEntryCardAction.value) && Intrinsics.m123810e(this.relativePath, pBBundledEntryCardAction.relativePath) && Intrinsics.m123810e(this.analytics, pBBundledEntryCardAction.analytics);
    }

    public int hashCode() {
        int iHashCode = ((this.value.hashCode() * 31) + this.relativePath.hashCode()) * 31;
        PBBundledEntryCardAnalytics pBBundledEntryCardAnalytics = this.analytics;
        return iHashCode + (pBBundledEntryCardAnalytics == null ? 0 : pBBundledEntryCardAnalytics.hashCode());
    }

    @NotNull
    public String toString() {
        return "PBBundledEntryCardAction(value=" + this.value + ", relativePath=" + this.relativePath + ", analytics=" + this.analytics + ")";
    }
}
