package androidx.compose.foundation;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.node.ModifierNodeElement;
import androidx.compose.p019ui.platform.C3523r1;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;

/* compiled from: BasicMarquee.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B7\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0003HÂ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0016\u0010\u0012\u001a\u00020\u0005HÂ\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0011\u0010\u0010J\u0010\u0010\u0013\u001a\u00020\u0003HÂ\u0003¢\u0006\u0004\b\u0013\u0010\u0010J\u0010\u0010\u0014\u001a\u00020\u0003HÂ\u0003¢\u0006\u0004\b\u0014\u0010\u0010J\u0010\u0010\u0015\u001a\u00020\tHÂ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0016\u0010\u0019\u001a\u00020\u000bHÂ\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0013\u0010!\u001a\u00020\u001d*\u00020 H\u0016¢\u0006\u0004\b!\u0010\"JO\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000bHÆ\u0001ø\u0001\u0001¢\u0006\u0004\b#\u0010$J\u0010\u0010'\u001a\u00020&HÖ\u0001¢\u0006\u0004\b'\u0010(J\u0010\u0010)\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b)\u0010\u0010J\u001a\u0010-\u001a\u00020,2\b\u0010+\u001a\u0004\u0018\u00010*HÖ\u0003¢\u0006\u0004\b-\u0010.R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010/R\u001a\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004ø\u0001\u0001ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0006\u0010/R\u0014\u0010\u0007\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010/R\u0014\u0010\b\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010/R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u00100R\u001a\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004ø\u0001\u0001ø\u0001\u0000¢\u0006\u0006\n\u0004\b\f\u00101\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u00062"}, m122960d2 = {"Landroidx/compose/foundation/MarqueeModifierElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/foundation/t0;", "", "iterations", "Landroidx/compose/foundation/s0;", "animationMode", "delayMillis", "initialDelayMillis", "Landroidx/compose/foundation/u0;", "spacing", "Ll2/h;", "velocity", "<init>", "(IIIILandroidx/compose/foundation/u0;FLkotlin/jvm/internal/DefaultConstructorMarker;)V", "component1", "()I", "component2-ZbEOnfQ", "component2", "component3", "component4", "component5", "()Landroidx/compose/foundation/u0;", "component6-D9Ej5fM", "()F", "component6", "create", "()Landroidx/compose/foundation/t0;", "node", "", "update", "(Landroidx/compose/foundation/t0;)V", "Landroidx/compose/ui/platform/r1;", "inspectableProperties", "(Landroidx/compose/ui/platform/r1;)V", "copy-lWfNwf4", "(IIIILandroidx/compose/foundation/u0;F)Landroidx/compose/foundation/MarqueeModifierElement;", "copy", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "Landroidx/compose/foundation/u0;", "F", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* loaded from: classes.dex */
final /* data */ class MarqueeModifierElement extends ModifierNodeElement<C2331t0> {
    private final int animationMode;
    private final int delayMillis;
    private final int initialDelayMillis;
    private final int iterations;

    @NotNull
    private final InterfaceC2655u0 spacing;
    private final float velocity;

    public /* synthetic */ MarqueeModifierElement(int i14, int i15, int i16, int i17, InterfaceC2655u0 interfaceC2655u0, float f14, DefaultConstructorMarker defaultConstructorMarker) {
        this(i14, i15, i16, i17, interfaceC2655u0, f14);
    }

    /* renamed from: component1, reason: from getter */
    private final int getIterations() {
        return this.iterations;
    }

    /* renamed from: component2-ZbEOnfQ, reason: not valid java name and from getter */
    private final int getAnimationMode() {
        return this.animationMode;
    }

    /* renamed from: component3, reason: from getter */
    private final int getDelayMillis() {
        return this.delayMillis;
    }

    /* renamed from: component4, reason: from getter */
    private final int getInitialDelayMillis() {
        return this.initialDelayMillis;
    }

    private final InterfaceC2655u0 component5() {
        return null;
    }

    /* renamed from: component6-D9Ej5fM, reason: not valid java name and from getter */
    private final float getVelocity() {
        return this.velocity;
    }

    /* renamed from: copy-lWfNwf4$default, reason: not valid java name */
    public static /* synthetic */ MarqueeModifierElement m279714copylWfNwf4$default(MarqueeModifierElement marqueeModifierElement, int i14, int i15, int i16, int i17, InterfaceC2655u0 interfaceC2655u0, float f14, int i18, Object obj) {
        if ((i18 & 1) != 0) {
            i14 = marqueeModifierElement.iterations;
        }
        if ((i18 & 2) != 0) {
            i15 = marqueeModifierElement.animationMode;
        }
        if ((i18 & 4) != 0) {
            i16 = marqueeModifierElement.delayMillis;
        }
        if ((i18 & 8) != 0) {
            i17 = marqueeModifierElement.initialDelayMillis;
        }
        if ((i18 & 16) != 0) {
            marqueeModifierElement.getClass();
            interfaceC2655u0 = null;
        }
        if ((i18 & 32) != 0) {
            f14 = marqueeModifierElement.velocity;
        }
        InterfaceC2655u0 interfaceC2655u02 = interfaceC2655u0;
        float f15 = f14;
        return marqueeModifierElement.m279715copylWfNwf4(i14, i15, i16, i17, interfaceC2655u02, f15);
    }

    @NotNull
    /* renamed from: copy-lWfNwf4, reason: not valid java name */
    public final MarqueeModifierElement m279715copylWfNwf4(int iterations, int animationMode, int delayMillis, int initialDelayMillis, @NotNull InterfaceC2655u0 spacing, float velocity) {
        return new MarqueeModifierElement(iterations, animationMode, delayMillis, initialDelayMillis, spacing, velocity, null);
    }

    @Override // androidx.compose.p019ui.node.ModifierNodeElement
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MarqueeModifierElement)) {
            return false;
        }
        MarqueeModifierElement marqueeModifierElement = (MarqueeModifierElement) other;
        return this.iterations == marqueeModifierElement.iterations && C2318s0.m8680e(this.animationMode, marqueeModifierElement.animationMode) && this.delayMillis == marqueeModifierElement.delayMillis && this.initialDelayMillis == marqueeModifierElement.initialDelayMillis && Intrinsics.m123810e(null, null) && C42759h.m134764r(this.velocity, marqueeModifierElement.velocity);
    }

    @Override // androidx.compose.p019ui.node.ModifierNodeElement
    public int hashCode() {
        Integer.hashCode(this.iterations);
        C2318s0.m8681f(this.animationMode);
        Integer.hashCode(this.delayMillis);
        Integer.hashCode(this.initialDelayMillis);
        throw null;
    }

    @Override // androidx.compose.p019ui.node.ModifierNodeElement
    public void inspectableProperties(@NotNull C3523r1 c3523r1) {
        c3523r1.m15214d("basicMarquee");
        c3523r1.getProperties().m15356c("iterations", Integer.valueOf(this.iterations));
        c3523r1.getProperties().m15356c("animationMode", C2318s0.m8677b(this.animationMode));
        c3523r1.getProperties().m15356c("delayMillis", Integer.valueOf(this.delayMillis));
        c3523r1.getProperties().m15356c("initialDelayMillis", Integer.valueOf(this.initialDelayMillis));
        c3523r1.getProperties().m15356c("spacing", null);
        c3523r1.getProperties().m15356c("velocity", C42759h.m134760k(this.velocity));
    }

    @Override // androidx.compose.p019ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.p019ui.Modifier
    @NotNull
    public /* bridge */ /* synthetic */ Modifier then(@NotNull Modifier modifier) {
        return super.then(modifier);
    }

    @NotNull
    public String toString() {
        return "MarqueeModifierElement(iterations=" + this.iterations + ", animationMode=" + ((Object) C2318s0.m8682g(this.animationMode)) + ", delayMillis=" + this.delayMillis + ", initialDelayMillis=" + this.initialDelayMillis + ", spacing=" + ((Object) null) + ", velocity=" + ((Object) C42759h.m134766u(this.velocity)) + ')';
    }

    private MarqueeModifierElement(int i14, int i15, int i16, int i17, InterfaceC2655u0 interfaceC2655u0, float f14) {
        this.iterations = i14;
        this.animationMode = i15;
        this.delayMillis = i16;
        this.initialDelayMillis = i17;
        this.velocity = f14;
    }

    @Override // androidx.compose.p019ui.node.ModifierNodeElement
    @NotNull
    /* renamed from: create */
    public C2331t0 getNode() {
        return new C2331t0(this.iterations, this.animationMode, this.delayMillis, this.initialDelayMillis, null, this.velocity, null);
    }

    @Override // androidx.compose.p019ui.node.ModifierNodeElement
    public void update(@NotNull C2331t0 node) {
        node.m8754f2(this.iterations, this.animationMode, this.delayMillis, this.initialDelayMillis, null, this.velocity);
    }
}
