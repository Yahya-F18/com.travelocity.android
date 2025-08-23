package l10;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import p415lq.EGDSButtonFragment;

/* compiled from: EGDSPrimaryButtonFragment.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\nR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0017\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Ll10/u;", "Lma/m0;", "", "__typename", "egdsElementId", "Llq/f0;", "eGDSButtonFragment", "<init>", "(Ljava/lang/String;Ljava/lang/String;Llq/f0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", "b", PhoneLaunchActivity.TAG, "Llq/f0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Llq/f0;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: l10.u, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class EGDSPrimaryButtonFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String egdsElementId;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final EGDSButtonFragment eGDSButtonFragment;

    public EGDSPrimaryButtonFragment(@NotNull String __typename, String str, @NotNull EGDSButtonFragment eGDSButtonFragment) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        Intrinsics.checkNotNullParameter(eGDSButtonFragment, "eGDSButtonFragment");
        this.__typename = __typename;
        this.egdsElementId = str;
        this.eGDSButtonFragment = eGDSButtonFragment;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final EGDSButtonFragment getEGDSButtonFragment() {
        return this.eGDSButtonFragment;
    }

    /* renamed from: b, reason: from getter */
    public final String getEgdsElementId() {
        return this.egdsElementId;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGDSPrimaryButtonFragment)) {
            return false;
        }
        EGDSPrimaryButtonFragment eGDSPrimaryButtonFragment = (EGDSPrimaryButtonFragment) other;
        return Intrinsics.m123810e(this.__typename, eGDSPrimaryButtonFragment.__typename) && Intrinsics.m123810e(this.egdsElementId, eGDSPrimaryButtonFragment.egdsElementId) && Intrinsics.m123810e(this.eGDSButtonFragment, eGDSPrimaryButtonFragment.eGDSButtonFragment);
    }

    public int hashCode() {
        int iHashCode = this.__typename.hashCode() * 31;
        String str = this.egdsElementId;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.eGDSButtonFragment.hashCode();
    }

    @NotNull
    public String toString() {
        return "EGDSPrimaryButtonFragment(__typename=" + this.__typename + ", egdsElementId=" + this.egdsElementId + ", eGDSButtonFragment=" + this.eGDSButtonFragment + ")";
    }
}
