package androidx.compose.material;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p396l2.InterfaceC42755d;

/* compiled from: Swipeable.kt */
@Deprecated
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\n\u001a\u00020\u0007*\u00020\u00062\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\n\u0010\u0017\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0018"}, m122960d2 = {"Landroidx/compose/material/k1;", "Landroidx/compose/material/b4;", "Ll2/h;", "offset", "<init>", "(FLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Ll2/d;", "", "fromValue", "toValue", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ll2/d;FF)F", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "F", "material_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.material.k1, reason: from toString */
/* loaded from: classes.dex */
public final /* data */ class FixedThreshold implements InterfaceC2717b4 {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final float offset;

    public /* synthetic */ FixedThreshold(float f14, DefaultConstructorMarker defaultConstructorMarker) {
        this(f14);
    }

    @Override // androidx.compose.material.InterfaceC2717b4
    /* renamed from: a */
    public float mo10641a(@NotNull InterfaceC42755d interfaceC42755d, float f14, float f15) {
        return f14 + (interfaceC42755d.mo6765w1(this.offset) * Math.signum(f15 - f14));
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof FixedThreshold) && C42759h.m134764r(this.offset, ((FixedThreshold) other).offset);
    }

    public int hashCode() {
        return C42759h.m134765t(this.offset);
    }

    @NotNull
    public String toString() {
        return "FixedThreshold(offset=" + ((Object) C42759h.m134766u(this.offset)) + ')';
    }

    public FixedThreshold(float f14) {
        this.offset = f14;
    }
}
