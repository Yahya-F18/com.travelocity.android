package androidx.compose.animation;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.node.ModifierNodeElement;
import androidx.compose.p019ui.platform.C3523r1;
import kotlin.C76930n;
import kotlin.C76960v1;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p396l2.C42765n;
import p396l2.C42769r;

/* compiled from: EnterExitTransition.kt */
@Metadata(m122959d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u001d\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u009b\u0001\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u001e\u0010\t\u001a\u001a\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006R\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u001e\u0010\u000b\u001a\u001a\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006R\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u001e\u0010\f\u001a\u001a\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006R\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011\u0012\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0013\u0010\u001f\u001a\u00020\u001b*\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0016\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003¢\u0006\u0004\b!\u0010\"J(\u0010#\u001a\u001a\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006R\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003¢\u0006\u0004\b#\u0010$J(\u0010%\u001a\u001a\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006R\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003¢\u0006\u0004\b%\u0010$J(\u0010&\u001a\u001a\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006R\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003¢\u0006\u0004\b&\u0010$J\u0010\u0010'\u001a\u00020\rHÆ\u0003¢\u0006\u0004\b'\u0010(J\u0010\u0010)\u001a\u00020\u000fHÆ\u0003¢\u0006\u0004\b)\u0010*J\u0016\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011HÆ\u0003¢\u0006\u0004\b+\u0010,J\u0010\u0010-\u001a\u00020\u0014HÆ\u0003¢\u0006\u0004\b-\u0010.J´\u0001\u0010/\u001a\u00020\u00002\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032 \b\u0002\u0010\t\u001a\u001a\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006R\b\u0012\u0004\u0012\u00020\u00040\u00032 \b\u0002\u0010\u000b\u001a\u001a\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006R\b\u0012\u0004\u0012\u00020\u00040\u00032 \b\u0002\u0010\f\u001a\u001a\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006R\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\b\b\u0002\u0010\u0015\u001a\u00020\u0014HÆ\u0001¢\u0006\u0004\b/\u00100J\u0010\u00102\u001a\u000201HÖ\u0001¢\u0006\u0004\b2\u00103J\u0010\u00105\u001a\u000204HÖ\u0001¢\u0006\u0004\b5\u00106J\u001a\u00109\u001a\u00020\u00122\b\u00108\u001a\u0004\u0018\u000107HÖ\u0003¢\u0006\u0004\b9\u0010:R\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006¢\u0006\f\n\u0004\b\u0005\u0010;\u001a\u0004\b<\u0010\"R:\u0010\t\u001a\u001a\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006R\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010=\u001a\u0004\b>\u0010$\"\u0004\b?\u0010@R:\u0010\u000b\u001a\u001a\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006R\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010=\u001a\u0004\bA\u0010$\"\u0004\bB\u0010@R:\u0010\f\u001a\u001a\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006R\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010=\u001a\u0004\bC\u0010$\"\u0004\bD\u0010@R\"\u0010\u000e\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010E\u001a\u0004\bF\u0010(\"\u0004\bG\u0010HR\"\u0010\u0010\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010I\u001a\u0004\bJ\u0010*\"\u0004\bK\u0010LR(\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010M\u001a\u0004\b\u0013\u0010,\"\u0004\bN\u0010OR\"\u0010\u0015\u001a\u00020\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010P\u001a\u0004\bQ\u0010.\"\u0004\bR\u0010S¨\u0006T"}, m122960d2 = {"Landroidx/compose/animation/EnterExitTransitionElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/animation/t;", "Lv/v1;", "Landroidx/compose/animation/p;", "transition", "Lv/v1$a;", "Ll2/r;", "Lv/n;", "sizeAnimation", "Ll2/n;", "offsetAnimation", "slideAnimation", "Landroidx/compose/animation/u;", "enter", "Landroidx/compose/animation/w;", "exit", "Lkotlin/Function0;", "", "isEnabled", "Landroidx/compose/animation/b0;", "graphicsLayerBlock", "<init>", "(Lv/v1;Lv/v1$a;Lv/v1$a;Lv/v1$a;Landroidx/compose/animation/u;Landroidx/compose/animation/w;Lkotlin/jvm/functions/Function0;Landroidx/compose/animation/b0;)V", "create", "()Landroidx/compose/animation/t;", "node", "", "update", "(Landroidx/compose/animation/t;)V", "Landroidx/compose/ui/platform/r1;", "inspectableProperties", "(Landroidx/compose/ui/platform/r1;)V", "component1", "()Lv/v1;", "component2", "()Lv/v1$a;", "component3", "component4", "component5", "()Landroidx/compose/animation/u;", "component6", "()Landroidx/compose/animation/w;", "component7", "()Lkotlin/jvm/functions/Function0;", "component8", "()Landroidx/compose/animation/b0;", "copy", "(Lv/v1;Lv/v1$a;Lv/v1$a;Lv/v1$a;Landroidx/compose/animation/u;Landroidx/compose/animation/w;Lkotlin/jvm/functions/Function0;Landroidx/compose/animation/b0;)Landroidx/compose/animation/EnterExitTransitionElement;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Lv/v1;", "getTransition", "Lv/v1$a;", "getSizeAnimation", "setSizeAnimation", "(Lv/v1$a;)V", "getOffsetAnimation", "setOffsetAnimation", "getSlideAnimation", "setSlideAnimation", "Landroidx/compose/animation/u;", "getEnter", "setEnter", "(Landroidx/compose/animation/u;)V", "Landroidx/compose/animation/w;", "getExit", "setExit", "(Landroidx/compose/animation/w;)V", "Lkotlin/jvm/functions/Function0;", "setEnabled", "(Lkotlin/jvm/functions/Function0;)V", "Landroidx/compose/animation/b0;", "getGraphicsLayerBlock", "setGraphicsLayerBlock", "(Landroidx/compose/animation/b0;)V", "animation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* loaded from: classes.dex */
final /* data */ class EnterExitTransitionElement extends ModifierNodeElement<C1838t> {

    @NotNull
    private AbstractC1840u enter;

    @NotNull
    private AbstractC1844w exit;

    @NotNull
    private InterfaceC1803b0 graphicsLayerBlock;

    @NotNull
    private Function0<Boolean> isEnabled;
    private C76960v1<EnumC1831p>.a<C42765n, C76930n> offsetAnimation;
    private C76960v1<EnumC1831p>.a<C42769r, C76930n> sizeAnimation;
    private C76960v1<EnumC1831p>.a<C42765n, C76930n> slideAnimation;

    @NotNull
    private final C76960v1<EnumC1831p> transition;

    public EnterExitTransitionElement(@NotNull C76960v1<EnumC1831p> c76960v1, C76960v1<EnumC1831p>.a<C42769r, C76930n> aVar, C76960v1<EnumC1831p>.a<C42765n, C76930n> aVar2, C76960v1<EnumC1831p>.a<C42765n, C76930n> aVar3, @NotNull AbstractC1840u abstractC1840u, @NotNull AbstractC1844w abstractC1844w, @NotNull Function0<Boolean> function0, @NotNull InterfaceC1803b0 interfaceC1803b0) {
        this.transition = c76960v1;
        this.sizeAnimation = aVar;
        this.offsetAnimation = aVar2;
        this.slideAnimation = aVar3;
        this.enter = abstractC1840u;
        this.exit = abstractC1844w;
        this.isEnabled = function0;
        this.graphicsLayerBlock = interfaceC1803b0;
    }

    public static /* synthetic */ EnterExitTransitionElement copy$default(EnterExitTransitionElement enterExitTransitionElement, C76960v1 c76960v1, C76960v1.a aVar, C76960v1.a aVar2, C76960v1.a aVar3, AbstractC1840u abstractC1840u, AbstractC1844w abstractC1844w, Function0 function0, InterfaceC1803b0 interfaceC1803b0, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            c76960v1 = enterExitTransitionElement.transition;
        }
        if ((i14 & 2) != 0) {
            aVar = enterExitTransitionElement.sizeAnimation;
        }
        if ((i14 & 4) != 0) {
            aVar2 = enterExitTransitionElement.offsetAnimation;
        }
        if ((i14 & 8) != 0) {
            aVar3 = enterExitTransitionElement.slideAnimation;
        }
        if ((i14 & 16) != 0) {
            abstractC1840u = enterExitTransitionElement.enter;
        }
        if ((i14 & 32) != 0) {
            abstractC1844w = enterExitTransitionElement.exit;
        }
        if ((i14 & 64) != 0) {
            function0 = enterExitTransitionElement.isEnabled;
        }
        if ((i14 & 128) != 0) {
            interfaceC1803b0 = enterExitTransitionElement.graphicsLayerBlock;
        }
        Function0 function02 = function0;
        InterfaceC1803b0 interfaceC1803b02 = interfaceC1803b0;
        AbstractC1840u abstractC1840u2 = abstractC1840u;
        AbstractC1844w abstractC1844w2 = abstractC1844w;
        return enterExitTransitionElement.copy(c76960v1, aVar, aVar2, aVar3, abstractC1840u2, abstractC1844w2, function02, interfaceC1803b02);
    }

    @NotNull
    public final C76960v1<EnumC1831p> component1() {
        return this.transition;
    }

    public final C76960v1<EnumC1831p>.a<C42769r, C76930n> component2() {
        return this.sizeAnimation;
    }

    public final C76960v1<EnumC1831p>.a<C42765n, C76930n> component3() {
        return this.offsetAnimation;
    }

    public final C76960v1<EnumC1831p>.a<C42765n, C76930n> component4() {
        return this.slideAnimation;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final AbstractC1840u getEnter() {
        return this.enter;
    }

    @NotNull
    /* renamed from: component6, reason: from getter */
    public final AbstractC1844w getExit() {
        return this.exit;
    }

    @NotNull
    public final Function0<Boolean> component7() {
        return this.isEnabled;
    }

    @NotNull
    /* renamed from: component8, reason: from getter */
    public final InterfaceC1803b0 getGraphicsLayerBlock() {
        return this.graphicsLayerBlock;
    }

    @NotNull
    public final EnterExitTransitionElement copy(@NotNull C76960v1<EnumC1831p> transition, C76960v1<EnumC1831p>.a<C42769r, C76930n> sizeAnimation, C76960v1<EnumC1831p>.a<C42765n, C76930n> offsetAnimation, C76960v1<EnumC1831p>.a<C42765n, C76930n> slideAnimation, @NotNull AbstractC1840u enter, @NotNull AbstractC1844w exit, @NotNull Function0<Boolean> isEnabled, @NotNull InterfaceC1803b0 graphicsLayerBlock) {
        return new EnterExitTransitionElement(transition, sizeAnimation, offsetAnimation, slideAnimation, enter, exit, isEnabled, graphicsLayerBlock);
    }

    @Override // androidx.compose.p019ui.node.ModifierNodeElement
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EnterExitTransitionElement)) {
            return false;
        }
        EnterExitTransitionElement enterExitTransitionElement = (EnterExitTransitionElement) other;
        return Intrinsics.m123810e(this.transition, enterExitTransitionElement.transition) && Intrinsics.m123810e(this.sizeAnimation, enterExitTransitionElement.sizeAnimation) && Intrinsics.m123810e(this.offsetAnimation, enterExitTransitionElement.offsetAnimation) && Intrinsics.m123810e(this.slideAnimation, enterExitTransitionElement.slideAnimation) && Intrinsics.m123810e(this.enter, enterExitTransitionElement.enter) && Intrinsics.m123810e(this.exit, enterExitTransitionElement.exit) && Intrinsics.m123810e(this.isEnabled, enterExitTransitionElement.isEnabled) && Intrinsics.m123810e(this.graphicsLayerBlock, enterExitTransitionElement.graphicsLayerBlock);
    }

    @NotNull
    public final AbstractC1840u getEnter() {
        return this.enter;
    }

    @NotNull
    public final AbstractC1844w getExit() {
        return this.exit;
    }

    @NotNull
    public final InterfaceC1803b0 getGraphicsLayerBlock() {
        return this.graphicsLayerBlock;
    }

    public final C76960v1<EnumC1831p>.a<C42765n, C76930n> getOffsetAnimation() {
        return this.offsetAnimation;
    }

    public final C76960v1<EnumC1831p>.a<C42769r, C76930n> getSizeAnimation() {
        return this.sizeAnimation;
    }

    public final C76960v1<EnumC1831p>.a<C42765n, C76930n> getSlideAnimation() {
        return this.slideAnimation;
    }

    @NotNull
    public final C76960v1<EnumC1831p> getTransition() {
        return this.transition;
    }

    @Override // androidx.compose.p019ui.node.ModifierNodeElement
    public int hashCode() {
        int iHashCode = this.transition.hashCode() * 31;
        C76960v1<EnumC1831p>.a<C42769r, C76930n> aVar = this.sizeAnimation;
        int iHashCode2 = (iHashCode + (aVar == null ? 0 : aVar.hashCode())) * 31;
        C76960v1<EnumC1831p>.a<C42765n, C76930n> aVar2 = this.offsetAnimation;
        int iHashCode3 = (iHashCode2 + (aVar2 == null ? 0 : aVar2.hashCode())) * 31;
        C76960v1<EnumC1831p>.a<C42765n, C76930n> aVar3 = this.slideAnimation;
        return ((((((((iHashCode3 + (aVar3 != null ? aVar3.hashCode() : 0)) * 31) + this.enter.hashCode()) * 31) + this.exit.hashCode()) * 31) + this.isEnabled.hashCode()) * 31) + this.graphicsLayerBlock.hashCode();
    }

    @Override // androidx.compose.p019ui.node.ModifierNodeElement
    public void inspectableProperties(@NotNull C3523r1 c3523r1) {
        c3523r1.m15214d("enterExitTransition");
        c3523r1.getProperties().m15356c("transition", this.transition);
        c3523r1.getProperties().m15356c("sizeAnimation", this.sizeAnimation);
        c3523r1.getProperties().m15356c("offsetAnimation", this.offsetAnimation);
        c3523r1.getProperties().m15356c("slideAnimation", this.slideAnimation);
        c3523r1.getProperties().m15356c("enter", this.enter);
        c3523r1.getProperties().m15356c("exit", this.exit);
        c3523r1.getProperties().m15356c("graphicsLayerBlock", this.graphicsLayerBlock);
    }

    @NotNull
    public final Function0<Boolean> isEnabled() {
        return this.isEnabled;
    }

    public final void setEnabled(@NotNull Function0<Boolean> function0) {
        this.isEnabled = function0;
    }

    public final void setEnter(@NotNull AbstractC1840u abstractC1840u) {
        this.enter = abstractC1840u;
    }

    public final void setExit(@NotNull AbstractC1844w abstractC1844w) {
        this.exit = abstractC1844w;
    }

    public final void setGraphicsLayerBlock(@NotNull InterfaceC1803b0 interfaceC1803b0) {
        this.graphicsLayerBlock = interfaceC1803b0;
    }

    public final void setOffsetAnimation(C76960v1<EnumC1831p>.a<C42765n, C76930n> aVar) {
        this.offsetAnimation = aVar;
    }

    public final void setSizeAnimation(C76960v1<EnumC1831p>.a<C42769r, C76930n> aVar) {
        this.sizeAnimation = aVar;
    }

    public final void setSlideAnimation(C76960v1<EnumC1831p>.a<C42765n, C76930n> aVar) {
        this.slideAnimation = aVar;
    }

    @Override // androidx.compose.p019ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.p019ui.Modifier
    @NotNull
    public /* bridge */ /* synthetic */ Modifier then(@NotNull Modifier modifier) {
        return super.then(modifier);
    }

    @NotNull
    public String toString() {
        return "EnterExitTransitionElement(transition=" + this.transition + ", sizeAnimation=" + this.sizeAnimation + ", offsetAnimation=" + this.offsetAnimation + ", slideAnimation=" + this.slideAnimation + ", enter=" + this.enter + ", exit=" + this.exit + ", isEnabled=" + this.isEnabled + ", graphicsLayerBlock=" + this.graphicsLayerBlock + ')';
    }

    @Override // androidx.compose.p019ui.node.ModifierNodeElement
    @NotNull
    /* renamed from: create */
    public C1838t getNode() {
        return new C1838t(this.transition, this.sizeAnimation, this.offsetAnimation, this.slideAnimation, this.enter, this.exit, this.isEnabled, this.graphicsLayerBlock);
    }

    @Override // androidx.compose.p019ui.node.ModifierNodeElement
    public void update(@NotNull C1838t node) {
        node.m6588S1(this.transition);
        node.m6586Q1(this.sizeAnimation);
        node.m6585P1(this.offsetAnimation);
        node.m6587R1(this.slideAnimation);
        node.m6581L1(this.enter);
        node.m6582M1(this.exit);
        node.m6580K1(this.isEnabled);
        node.m6583N1(this.graphicsLayerBlock);
    }
}
