package androidx.compose.material;

import androidx.compose.foundation.shape.AbstractC2325a;
import androidx.compose.foundation.shape.C2329e;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;

/* compiled from: Shapes.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0016\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0012\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Landroidx/compose/material/y2;", "", "Landroidx/compose/foundation/shape/a;", "small", "medium", "large", "<init>", "(Landroidx/compose/foundation/shape/a;Landroidx/compose/foundation/shape/a;Landroidx/compose/foundation/shape/a;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/compose/foundation/shape/a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Landroidx/compose/foundation/shape/a;", "b", "material_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.material.y2, reason: from toString */
/* loaded from: classes.dex */
public final class Shapes {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC2325a small;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC2325a medium;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC2325a large;

    public Shapes() {
        this(null, null, null, 7, null);
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final AbstractC2325a getLarge() {
        return this.large;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final AbstractC2325a getMedium() {
        return this.medium;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final AbstractC2325a getSmall() {
        return this.small;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Shapes)) {
            return false;
        }
        Shapes shapes = (Shapes) other;
        return Intrinsics.m123810e(this.small, shapes.small) && Intrinsics.m123810e(this.medium, shapes.medium) && Intrinsics.m123810e(this.large, shapes.large);
    }

    public int hashCode() {
        return (((this.small.hashCode() * 31) + this.medium.hashCode()) * 31) + this.large.hashCode();
    }

    @NotNull
    public String toString() {
        return "Shapes(small=" + this.small + ", medium=" + this.medium + ", large=" + this.large + ')';
    }

    public Shapes(@NotNull AbstractC2325a abstractC2325a, @NotNull AbstractC2325a abstractC2325a2, @NotNull AbstractC2325a abstractC2325a3) {
        this.small = abstractC2325a;
        this.medium = abstractC2325a2;
        this.large = abstractC2325a3;
    }

    public /* synthetic */ Shapes(AbstractC2325a abstractC2325a, AbstractC2325a abstractC2325a2, AbstractC2325a abstractC2325a3, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? C2329e.m8720d(C42759h.m134762p(4)) : abstractC2325a, (i14 & 2) != 0 ? C2329e.m8720d(C42759h.m134762p(4)) : abstractC2325a2, (i14 & 4) != 0 ? C2329e.m8720d(C42759h.m134762p(0)) : abstractC2325a3);
    }
}
