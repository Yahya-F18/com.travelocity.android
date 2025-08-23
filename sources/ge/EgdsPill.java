package ge;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: EgdsPill.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#¨\u0006$"}, m122960d2 = {"Lge/k6;", "Lma/m0;", "", "__typename", "Lge/f0;", "egdsBasicPill", "Lge/o0;", "egdsBasicRemovablePill", "Lge/g1;", "egdsBasicTriggerPill", "<init>", "(Ljava/lang/String;Lge/f0;Lge/o0;Lge/g1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "e", "Lge/f0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lge/f0;", PhoneLaunchActivity.TAG, "Lge/o0;", "b", "()Lge/o0;", "g", "Lge/g1;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lge/g1;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ge.k6, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class EgdsPill implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final EgdsBasicPill egdsBasicPill;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final EgdsBasicRemovablePill egdsBasicRemovablePill;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final EgdsBasicTriggerPill egdsBasicTriggerPill;

    public EgdsPill(@NotNull String __typename, EgdsBasicPill egdsBasicPill, EgdsBasicRemovablePill egdsBasicRemovablePill, EgdsBasicTriggerPill egdsBasicTriggerPill) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.__typename = __typename;
        this.egdsBasicPill = egdsBasicPill;
        this.egdsBasicRemovablePill = egdsBasicRemovablePill;
        this.egdsBasicTriggerPill = egdsBasicTriggerPill;
    }

    /* renamed from: a, reason: from getter */
    public final EgdsBasicPill getEgdsBasicPill() {
        return this.egdsBasicPill;
    }

    /* renamed from: b, reason: from getter */
    public final EgdsBasicRemovablePill getEgdsBasicRemovablePill() {
        return this.egdsBasicRemovablePill;
    }

    /* renamed from: c, reason: from getter */
    public final EgdsBasicTriggerPill getEgdsBasicTriggerPill() {
        return this.egdsBasicTriggerPill;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EgdsPill)) {
            return false;
        }
        EgdsPill egdsPill = (EgdsPill) other;
        return Intrinsics.m123810e(this.__typename, egdsPill.__typename) && Intrinsics.m123810e(this.egdsBasicPill, egdsPill.egdsBasicPill) && Intrinsics.m123810e(this.egdsBasicRemovablePill, egdsPill.egdsBasicRemovablePill) && Intrinsics.m123810e(this.egdsBasicTriggerPill, egdsPill.egdsBasicTriggerPill);
    }

    public int hashCode() {
        int iHashCode = this.__typename.hashCode() * 31;
        EgdsBasicPill egdsBasicPill = this.egdsBasicPill;
        int iHashCode2 = (iHashCode + (egdsBasicPill == null ? 0 : egdsBasicPill.hashCode())) * 31;
        EgdsBasicRemovablePill egdsBasicRemovablePill = this.egdsBasicRemovablePill;
        int iHashCode3 = (iHashCode2 + (egdsBasicRemovablePill == null ? 0 : egdsBasicRemovablePill.hashCode())) * 31;
        EgdsBasicTriggerPill egdsBasicTriggerPill = this.egdsBasicTriggerPill;
        return iHashCode3 + (egdsBasicTriggerPill != null ? egdsBasicTriggerPill.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "EgdsPill(__typename=" + this.__typename + ", egdsBasicPill=" + this.egdsBasicPill + ", egdsBasicRemovablePill=" + this.egdsBasicRemovablePill + ", egdsBasicTriggerPill=" + this.egdsBasicTriggerPill + ")";
    }
}
