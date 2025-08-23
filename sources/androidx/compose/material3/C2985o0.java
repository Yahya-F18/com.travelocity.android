package androidx.compose.material3;

import androidx.compose.foundation.InterfaceC2265p0;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.graphics.InterfaceC3202n0;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p002a0.InterfaceC0014j;
import p396l2.C42759h;
import p501p1.InterfaceC59266g;

/* compiled from: Ripple.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\n\b\u0003\u0018\u00002\u00020\u0001B+\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bB!\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00022\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0096\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0010\u0010\u001bR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001a\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006 "}, m122960d2 = {"Landroidx/compose/material3/o0;", "Landroidx/compose/foundation/p0;", "", "bounded", "Ll2/h;", "radius", "Landroidx/compose/ui/graphics/n0;", "colorProducer", "Landroidx/compose/ui/graphics/Color;", "color", "<init>", "(ZFLandroidx/compose/ui/graphics/n0;J)V", "(ZFJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "La0/j;", "interactionSource", "Lp1/g;", "b", "(La0/j;)Lp1/g;", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Z", "F", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Landroidx/compose/ui/graphics/n0;", "d", "J", "material3_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.material3.o0 */
/* loaded from: classes.dex */
public final class C2985o0 implements InterfaceC2265p0 {

    /* renamed from: a, reason: from kotlin metadata */
    public final boolean bounded;

    /* renamed from: b, reason: from kotlin metadata */
    public final float radius;

    /* renamed from: c, reason: from kotlin metadata */
    public final InterfaceC3202n0 colorProducer;

    /* renamed from: d, reason: from kotlin metadata */
    public final long color;

    /* compiled from: Ripple.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/compose/ui/graphics/Color;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()J"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material3.o0$a */
    public static final class a implements InterfaceC3202n0 {
        public a() {
        }

        @Override // androidx.compose.p019ui.graphics.InterfaceC3202n0
        /* renamed from: a */
        public final long mo10608a() {
            return C2985o0.this.color;
        }
    }

    public /* synthetic */ C2985o0(boolean z14, float f14, long j14, DefaultConstructorMarker defaultConstructorMarker) {
        this(z14, f14, j14);
    }

    @Override // androidx.compose.foundation.InterfaceC2265p0
    @NotNull
    /* renamed from: b */
    public InterfaceC59266g mo8502b(@NotNull InterfaceC0014j interactionSource) {
        InterfaceC3202n0 aVar = this.colorProducer;
        if (aVar == null) {
            aVar = new a();
        }
        return new C2975l(interactionSource, this.bounded, this.radius, aVar, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof C2985o0)) {
            return false;
        }
        C2985o0 c2985o0 = (C2985o0) other;
        if (this.bounded == c2985o0.bounded && C42759h.m134764r(this.radius, c2985o0.radius) && Intrinsics.m123810e(this.colorProducer, c2985o0.colorProducer)) {
            return Color.m13122p(this.color, c2985o0.color);
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = ((Boolean.hashCode(this.bounded) * 31) + C42759h.m134765t(this.radius)) * 31;
        InterfaceC3202n0 interfaceC3202n0 = this.colorProducer;
        return ((iHashCode + (interfaceC3202n0 != null ? interfaceC3202n0.hashCode() : 0)) * 31) + Color.m13128v(this.color);
    }

    public C2985o0(boolean z14, float f14, InterfaceC3202n0 interfaceC3202n0, long j14) {
        this.bounded = z14;
        this.radius = f14;
        this.colorProducer = interfaceC3202n0;
        this.color = j14;
    }

    public C2985o0(boolean z14, float f14, long j14) {
        this(z14, f14, (InterfaceC3202n0) null, j14);
    }
}
