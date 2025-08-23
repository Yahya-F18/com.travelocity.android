package androidx.compose.animation;

import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.node.ModifierNodeElement;
import androidx.compose.p019ui.platform.C3523r1;
import kotlin.InterfaceC76931n0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p396l2.C42769r;

/* compiled from: AnimationModifier.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BW\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u00128\u0010\u000e\u001a4\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r\u0018\u00010\b¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0013\u0010\u0017\u001a\u00020\r*\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0016\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJB\u0010\u001d\u001a4\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJf\u0010\u001f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00062:\b\u0002\u0010\u000e\u001a4\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010\"\u001a\u00020!HÖ\u0001¢\u0006\u0004\b\"\u0010#J\u0010\u0010%\u001a\u00020$HÖ\u0001¢\u0006\u0004\b%\u0010&J\u001a\u0010*\u001a\u00020)2\b\u0010(\u001a\u0004\u0018\u00010'HÖ\u0003¢\u0006\u0004\b*\u0010+R\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006¢\u0006\f\n\u0004\b\u0005\u0010,\u001a\u0004\b-\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010.\u001a\u0004\b/\u0010\u001cRI\u0010\u000e\u001a4\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u000e\u00100\u001a\u0004\b1\u0010\u001e¨\u00062"}, m122960d2 = {"Landroidx/compose/animation/SizeAnimationModifierElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/animation/s0;", "Lv/n0;", "Ll2/r;", "animationSpec", "Landroidx/compose/ui/c;", "alignment", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "initialValue", "targetValue", "", "finishedListener", "<init>", "(Lv/n0;Landroidx/compose/ui/c;Lkotlin/jvm/functions/Function2;)V", "create", "()Landroidx/compose/animation/s0;", "node", "update", "(Landroidx/compose/animation/s0;)V", "Landroidx/compose/ui/platform/r1;", "inspectableProperties", "(Landroidx/compose/ui/platform/r1;)V", "component1", "()Lv/n0;", "component2", "()Landroidx/compose/ui/c;", "component3", "()Lkotlin/jvm/functions/Function2;", "copy", "(Lv/n0;Landroidx/compose/ui/c;Lkotlin/jvm/functions/Function2;)Landroidx/compose/animation/SizeAnimationModifierElement;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lv/n0;", "getAnimationSpec", "Landroidx/compose/ui/c;", "getAlignment", "Lkotlin/jvm/functions/Function2;", "getFinishedListener", "animation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* loaded from: classes.dex */
final /* data */ class SizeAnimationModifierElement extends ModifierNodeElement<C1837s0> {

    @NotNull
    private final InterfaceC3070c alignment;

    @NotNull
    private final InterfaceC76931n0<C42769r> animationSpec;
    private final Function2<C42769r, C42769r, Unit> finishedListener;

    /* JADX WARN: Multi-variable type inference failed */
    public SizeAnimationModifierElement(@NotNull InterfaceC76931n0<C42769r> interfaceC76931n0, @NotNull InterfaceC3070c interfaceC3070c, Function2<? super C42769r, ? super C42769r, Unit> function2) {
        this.animationSpec = interfaceC76931n0;
        this.alignment = interfaceC3070c;
        this.finishedListener = function2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SizeAnimationModifierElement copy$default(SizeAnimationModifierElement sizeAnimationModifierElement, InterfaceC76931n0 interfaceC76931n0, InterfaceC3070c interfaceC3070c, Function2 function2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            interfaceC76931n0 = sizeAnimationModifierElement.animationSpec;
        }
        if ((i14 & 2) != 0) {
            interfaceC3070c = sizeAnimationModifierElement.alignment;
        }
        if ((i14 & 4) != 0) {
            function2 = sizeAnimationModifierElement.finishedListener;
        }
        return sizeAnimationModifierElement.copy(interfaceC76931n0, interfaceC3070c, function2);
    }

    @NotNull
    public final InterfaceC76931n0<C42769r> component1() {
        return this.animationSpec;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final InterfaceC3070c getAlignment() {
        return this.alignment;
    }

    public final Function2<C42769r, C42769r, Unit> component3() {
        return this.finishedListener;
    }

    @NotNull
    public final SizeAnimationModifierElement copy(@NotNull InterfaceC76931n0<C42769r> animationSpec, @NotNull InterfaceC3070c alignment, Function2<? super C42769r, ? super C42769r, Unit> finishedListener) {
        return new SizeAnimationModifierElement(animationSpec, alignment, finishedListener);
    }

    @Override // androidx.compose.p019ui.node.ModifierNodeElement
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SizeAnimationModifierElement)) {
            return false;
        }
        SizeAnimationModifierElement sizeAnimationModifierElement = (SizeAnimationModifierElement) other;
        return Intrinsics.m123810e(this.animationSpec, sizeAnimationModifierElement.animationSpec) && Intrinsics.m123810e(this.alignment, sizeAnimationModifierElement.alignment) && Intrinsics.m123810e(this.finishedListener, sizeAnimationModifierElement.finishedListener);
    }

    @NotNull
    public final InterfaceC3070c getAlignment() {
        return this.alignment;
    }

    @NotNull
    public final InterfaceC76931n0<C42769r> getAnimationSpec() {
        return this.animationSpec;
    }

    public final Function2<C42769r, C42769r, Unit> getFinishedListener() {
        return this.finishedListener;
    }

    @Override // androidx.compose.p019ui.node.ModifierNodeElement
    public int hashCode() {
        int iHashCode = ((this.animationSpec.hashCode() * 31) + this.alignment.hashCode()) * 31;
        Function2<C42769r, C42769r, Unit> function2 = this.finishedListener;
        return iHashCode + (function2 == null ? 0 : function2.hashCode());
    }

    @Override // androidx.compose.p019ui.node.ModifierNodeElement
    public void inspectableProperties(@NotNull C3523r1 c3523r1) {
        c3523r1.m15214d("animateContentSize");
        c3523r1.getProperties().m15356c("animationSpec", this.animationSpec);
        c3523r1.getProperties().m15356c("alignment", this.alignment);
        c3523r1.getProperties().m15356c("finishedListener", this.finishedListener);
    }

    @Override // androidx.compose.p019ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.p019ui.Modifier
    @NotNull
    public /* bridge */ /* synthetic */ Modifier then(@NotNull Modifier modifier) {
        return super.then(modifier);
    }

    @NotNull
    public String toString() {
        return "SizeAnimationModifierElement(animationSpec=" + this.animationSpec + ", alignment=" + this.alignment + ", finishedListener=" + this.finishedListener + ')';
    }

    @Override // androidx.compose.p019ui.node.ModifierNodeElement
    @NotNull
    /* renamed from: create */
    public C1837s0 getNode() {
        return new C1837s0(this.animationSpec, this.alignment, this.finishedListener);
    }

    @Override // androidx.compose.p019ui.node.ModifierNodeElement
    public void update(@NotNull C1837s0 node) {
        node.m6570O1(this.animationSpec);
        node.m6571P1(this.finishedListener);
        node.m6568M1(this.alignment);
    }
}
