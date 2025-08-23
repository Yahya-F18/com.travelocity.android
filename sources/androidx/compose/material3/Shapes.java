package androidx.compose.material3;

import androidx.compose.foundation.shape.AbstractC2325a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Shapes.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B9\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0015\u001a\u0004\b\u0018\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u001a\u0010\u0017R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u0019\u0010\u0017R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0014\u0010\u0017¨\u0006\u001b"}, m122960d2 = {"Landroidx/compose/material3/w0;", "", "Landroidx/compose/foundation/shape/a;", "extraSmall", "small", "medium", "large", "extraLarge", "<init>", "(Landroidx/compose/foundation/shape/a;Landroidx/compose/foundation/shape/a;Landroidx/compose/foundation/shape/a;Landroidx/compose/foundation/shape/a;Landroidx/compose/foundation/shape/a;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/compose/foundation/shape/a;", "b", "()Landroidx/compose/foundation/shape/a;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "material3_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.material3.w0, reason: from toString */
/* loaded from: classes.dex */
public final class Shapes {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC2325a extraSmall;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC2325a small;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC2325a medium;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC2325a large;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC2325a extraLarge;

    public Shapes() {
        this(null, null, null, null, null, 31, null);
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final AbstractC2325a getExtraLarge() {
        return this.extraLarge;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final AbstractC2325a getExtraSmall() {
        return this.extraSmall;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final AbstractC2325a getLarge() {
        return this.large;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final AbstractC2325a getMedium() {
        return this.medium;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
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
        return Intrinsics.m123810e(this.extraSmall, shapes.extraSmall) && Intrinsics.m123810e(this.small, shapes.small) && Intrinsics.m123810e(this.medium, shapes.medium) && Intrinsics.m123810e(this.large, shapes.large) && Intrinsics.m123810e(this.extraLarge, shapes.extraLarge);
    }

    public int hashCode() {
        return (((((((this.extraSmall.hashCode() * 31) + this.small.hashCode()) * 31) + this.medium.hashCode()) * 31) + this.large.hashCode()) * 31) + this.extraLarge.hashCode();
    }

    @NotNull
    public String toString() {
        return "Shapes(extraSmall=" + this.extraSmall + ", small=" + this.small + ", medium=" + this.medium + ", large=" + this.large + ", extraLarge=" + this.extraLarge + ')';
    }

    public Shapes(@NotNull AbstractC2325a abstractC2325a, @NotNull AbstractC2325a abstractC2325a2, @NotNull AbstractC2325a abstractC2325a3, @NotNull AbstractC2325a abstractC2325a4, @NotNull AbstractC2325a abstractC2325a5) {
        this.extraSmall = abstractC2325a;
        this.small = abstractC2325a2;
        this.medium = abstractC2325a3;
        this.large = abstractC2325a4;
        this.extraLarge = abstractC2325a5;
    }

    public /* synthetic */ Shapes(AbstractC2325a abstractC2325a, AbstractC2325a abstractC2325a2, AbstractC2325a abstractC2325a3, AbstractC2325a abstractC2325a4, AbstractC2325a abstractC2325a5, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? C3005v0.f17502a.m12081b() : abstractC2325a, (i14 & 2) != 0 ? C3005v0.f17502a.m12084e() : abstractC2325a2, (i14 & 4) != 0 ? C3005v0.f17502a.m12083d() : abstractC2325a3, (i14 & 8) != 0 ? C3005v0.f17502a.m12082c() : abstractC2325a4, (i14 & 16) != 0 ? C3005v0.f17502a.m12080a() : abstractC2325a5);
    }
}
