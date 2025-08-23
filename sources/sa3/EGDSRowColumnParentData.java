package sa3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;

/* compiled from: EGDSFlexBox.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0080\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0003\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\b\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0014\u001a\u0004\b\u0015\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004ø\u0001\u0001ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0015\u0010\u0014\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006\u0016"}, m122960d2 = {"Lsa3/h;", "", "", "growFactor", "Ll2/h;", "basis", "<init>", "(FFLkotlin/jvm/internal/DefaultConstructorMarker;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()F", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "F", "b", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: sa3.h, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class EGDSRowColumnParentData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final float growFactor;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final float basis;

    public /* synthetic */ EGDSRowColumnParentData(float f14, float f15, DefaultConstructorMarker defaultConstructorMarker) {
        this(f14, f15);
    }

    /* renamed from: a */
    public final float m213832a() {
        return Float.isNaN(this.basis) ? C42759h.m134762p(0) : this.basis;
    }

    /* renamed from: b, reason: from getter */
    public final float getGrowFactor() {
        return this.growFactor;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGDSRowColumnParentData)) {
            return false;
        }
        EGDSRowColumnParentData eGDSRowColumnParentData = (EGDSRowColumnParentData) other;
        return Float.compare(this.growFactor, eGDSRowColumnParentData.growFactor) == 0 && C42759h.m134764r(this.basis, eGDSRowColumnParentData.basis);
    }

    public int hashCode() {
        return (Float.hashCode(this.growFactor) * 31) + C42759h.m134765t(this.basis);
    }

    @NotNull
    public String toString() {
        return "EGDSRowColumnParentData(growFactor=" + this.growFactor + ", basis=" + C42759h.m134766u(this.basis) + ")";
    }

    public EGDSRowColumnParentData(float f14, float f15) {
        this.growFactor = f14;
        this.basis = f15;
    }

    public /* synthetic */ EGDSRowColumnParentData(float f14, float f15, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? 0.0f : f14, (i14 & 2) != 0 ? C68128a.f272509a.m213826a() : f15, null);
    }
}
