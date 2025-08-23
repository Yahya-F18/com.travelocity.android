package androidx.compose.animation;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.InterfaceC3195l1;
import androidx.compose.p019ui.node.ModifierNodeElement;
import androidx.compose.p019ui.platform.C3523r1;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p396l2.EnumC42771t;
import p396l2.InterfaceC42755d;

/* compiled from: RenderInTransitionOverlayNodeElement.kt */
@Metadata(m122959d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0080\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BA\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u001a\u0010\u000e\u001a\u0016\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\r0\n¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\u00062\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0096\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0013\u0010\u001f\u001a\u00020\u0014*\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b!\u0010\"J\u0016\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003¢\u0006\u0004\b#\u0010$J\u0010\u0010%\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b%\u0010&J$\u0010'\u001a\u0016\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\r0\nHÆ\u0003¢\u0006\u0004\b'\u0010(JR\u0010)\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\t\u001a\u00020\b2\u001c\b\u0002\u0010\u000e\u001a\u0016\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\r0\nHÆ\u0001¢\u0006\u0004\b)\u0010*J\u0010\u0010,\u001a\u00020+HÖ\u0001¢\u0006\u0004\b,\u0010-R\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010.\u001a\u0004\b/\u0010\"\"\u0004\b0\u00101R(\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u00102\u001a\u0004\b3\u0010$\"\u0004\b4\u00105R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u00106\u001a\u0004\b7\u0010&R+\u0010\u000e\u001a\u0016\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\r0\n8\u0006¢\u0006\f\n\u0004\b\u000e\u00108\u001a\u0004\b9\u0010(¨\u0006:"}, m122960d2 = {"Landroidx/compose/animation/RenderInTransitionOverlayNodeElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/animation/e0;", "Landroidx/compose/animation/o0;", "sharedTransitionScope", "Lkotlin/Function0;", "", "renderInOverlay", "", "zIndexInOverlay", "Lkotlin/Function2;", "Ll2/t;", "Ll2/d;", "Landroidx/compose/ui/graphics/l1;", "clipInOverlay", "<init>", "(Landroidx/compose/animation/o0;Lkotlin/jvm/functions/Function0;FLkotlin/jvm/functions/Function2;)V", "create", "()Landroidx/compose/animation/e0;", "node", "", "update", "(Landroidx/compose/animation/e0;)V", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Landroidx/compose/ui/platform/r1;", "inspectableProperties", "(Landroidx/compose/ui/platform/r1;)V", "component1", "()Landroidx/compose/animation/o0;", "component2", "()Lkotlin/jvm/functions/Function0;", "component3", "()F", "component4", "()Lkotlin/jvm/functions/Function2;", "copy", "(Landroidx/compose/animation/o0;Lkotlin/jvm/functions/Function0;FLkotlin/jvm/functions/Function2;)Landroidx/compose/animation/RenderInTransitionOverlayNodeElement;", "", "toString", "()Ljava/lang/String;", "Landroidx/compose/animation/o0;", "getSharedTransitionScope", "setSharedTransitionScope", "(Landroidx/compose/animation/o0;)V", "Lkotlin/jvm/functions/Function0;", "getRenderInOverlay", "setRenderInOverlay", "(Lkotlin/jvm/functions/Function0;)V", "F", "getZIndexInOverlay", "Lkotlin/jvm/functions/Function2;", "getClipInOverlay", "animation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* loaded from: classes.dex */
public final /* data */ class RenderInTransitionOverlayNodeElement extends ModifierNodeElement<C1810e0> {
    public static final int $stable = 0;

    @NotNull
    private final Function2<EnumC42771t, InterfaceC42755d, InterfaceC3195l1> clipInOverlay;

    @NotNull
    private Function0<Boolean> renderInOverlay;

    @NotNull
    private C1830o0 sharedTransitionScope;
    private final float zIndexInOverlay;

    /* JADX WARN: Multi-variable type inference failed */
    public RenderInTransitionOverlayNodeElement(@NotNull C1830o0 c1830o0, @NotNull Function0<Boolean> function0, float f14, @NotNull Function2<? super EnumC42771t, ? super InterfaceC42755d, ? extends InterfaceC3195l1> function2) {
        this.renderInOverlay = function0;
        this.zIndexInOverlay = f14;
        this.clipInOverlay = function2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RenderInTransitionOverlayNodeElement copy$default(RenderInTransitionOverlayNodeElement renderInTransitionOverlayNodeElement, C1830o0 c1830o0, Function0 function0, float f14, Function2 function2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            renderInTransitionOverlayNodeElement.getClass();
            c1830o0 = null;
        }
        if ((i14 & 2) != 0) {
            function0 = renderInTransitionOverlayNodeElement.renderInOverlay;
        }
        if ((i14 & 4) != 0) {
            f14 = renderInTransitionOverlayNodeElement.zIndexInOverlay;
        }
        if ((i14 & 8) != 0) {
            function2 = renderInTransitionOverlayNodeElement.clipInOverlay;
        }
        return renderInTransitionOverlayNodeElement.copy(c1830o0, function0, f14, function2);
    }

    @NotNull
    public final C1830o0 component1() {
        return null;
    }

    @NotNull
    public final Function0<Boolean> component2() {
        return this.renderInOverlay;
    }

    /* renamed from: component3, reason: from getter */
    public final float getZIndexInOverlay() {
        return this.zIndexInOverlay;
    }

    @NotNull
    public final Function2<EnumC42771t, InterfaceC42755d, InterfaceC3195l1> component4() {
        return this.clipInOverlay;
    }

    @NotNull
    public final RenderInTransitionOverlayNodeElement copy(@NotNull C1830o0 sharedTransitionScope, @NotNull Function0<Boolean> renderInOverlay, float zIndexInOverlay, @NotNull Function2<? super EnumC42771t, ? super InterfaceC42755d, ? extends InterfaceC3195l1> clipInOverlay) {
        return new RenderInTransitionOverlayNodeElement(sharedTransitionScope, renderInOverlay, zIndexInOverlay, clipInOverlay);
    }

    @Override // androidx.compose.p019ui.node.ModifierNodeElement
    public boolean equals(Object other) {
        if (other instanceof RenderInTransitionOverlayNodeElement) {
            RenderInTransitionOverlayNodeElement renderInTransitionOverlayNodeElement = (RenderInTransitionOverlayNodeElement) other;
            renderInTransitionOverlayNodeElement.getClass();
            if (Intrinsics.m123810e(null, null) && this.renderInOverlay == renderInTransitionOverlayNodeElement.renderInOverlay && this.zIndexInOverlay == renderInTransitionOverlayNodeElement.zIndexInOverlay && this.clipInOverlay == renderInTransitionOverlayNodeElement.clipInOverlay) {
                return true;
            }
        }
        return false;
    }

    @NotNull
    public final Function2<EnumC42771t, InterfaceC42755d, InterfaceC3195l1> getClipInOverlay() {
        return this.clipInOverlay;
    }

    @NotNull
    public final Function0<Boolean> getRenderInOverlay() {
        return this.renderInOverlay;
    }

    @NotNull
    public final C1830o0 getSharedTransitionScope() {
        return null;
    }

    public final float getZIndexInOverlay() {
        return this.zIndexInOverlay;
    }

    @Override // androidx.compose.p019ui.node.ModifierNodeElement
    public int hashCode() {
        throw null;
    }

    @Override // androidx.compose.p019ui.node.ModifierNodeElement
    public void inspectableProperties(@NotNull C3523r1 c3523r1) {
        c3523r1.m15214d("renderInSharedTransitionOverlay");
        c3523r1.getProperties().m15356c("sharedTransitionScope", null);
        c3523r1.getProperties().m15356c("renderInOverlay", this.renderInOverlay);
        c3523r1.getProperties().m15356c("zIndexInOverlay", Float.valueOf(this.zIndexInOverlay));
        c3523r1.getProperties().m15356c("clipInOverlayDuringTransition", this.clipInOverlay);
    }

    public final void setRenderInOverlay(@NotNull Function0<Boolean> function0) {
        this.renderInOverlay = function0;
    }

    @Override // androidx.compose.p019ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.p019ui.Modifier
    @NotNull
    public /* bridge */ /* synthetic */ Modifier then(@NotNull Modifier modifier) {
        return super.then(modifier);
    }

    @NotNull
    public String toString() {
        return "RenderInTransitionOverlayNodeElement(sharedTransitionScope=" + ((Object) null) + ", renderInOverlay=" + this.renderInOverlay + ", zIndexInOverlay=" + this.zIndexInOverlay + ", clipInOverlay=" + this.clipInOverlay + ')';
    }

    @Override // androidx.compose.p019ui.node.ModifierNodeElement
    @NotNull
    /* renamed from: create */
    public C1810e0 getNode() {
        return new C1810e0(null, this.renderInOverlay, this.zIndexInOverlay, this.clipInOverlay);
    }

    @Override // androidx.compose.p019ui.node.ModifierNodeElement
    public void update(@NotNull C1810e0 node) {
        node.m6358K1(null);
        node.m6357J1(this.renderInOverlay);
        node.m6359L1(this.zIndexInOverlay);
        node.m6356I1(this.clipInOverlay);
    }

    public final void setSharedTransitionScope(@NotNull C1830o0 c1830o0) {
    }
}
