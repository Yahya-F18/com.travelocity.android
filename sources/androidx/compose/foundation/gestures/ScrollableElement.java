package androidx.compose.foundation.gestures;

import androidx.compose.foundation.InterfaceC1870b1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.node.ModifierNodeElement;
import androidx.compose.p019ui.platform.C3523r1;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ListElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p002a0.InterfaceC0016l;

/* compiled from: Scrollable.kt */
@Metadata(m122959d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0019\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BO\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001f\u001a\u00020\t2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0096\u0002¢\u0006\u0004\b\u001f\u0010 J\u0013\u0010\"\u001a\u00020\u0017*\u00020!H\u0016¢\u0006\u0004\b\"\u0010#R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010$\u001a\u0004\b%\u0010&R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010'\u001a\u0004\b(\u0010)R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010*\u001a\u0004\b+\u0010,R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010-\u001a\u0004\b.\u0010/R\u0017\u0010\u000b\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u000b\u0010-\u001a\u0004\b0\u0010/R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\r\u00101\u001a\u0004\b2\u00103R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u00104\u001a\u0004\b5\u00106R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u00107\u001a\u0004\b8\u00109¨\u0006:"}, m122960d2 = {"Landroidx/compose/foundation/gestures/ScrollableElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/foundation/gestures/m0;", "Landroidx/compose/foundation/gestures/n0;", "state", "Landroidx/compose/foundation/gestures/c0;", ListElement.JSON_PROPERTY_ORIENTATION, "Landroidx/compose/foundation/b1;", "overscrollEffect", "", "enabled", "reverseDirection", "Landroidx/compose/foundation/gestures/z;", "flingBehavior", "La0/l;", "interactionSource", "Landroidx/compose/foundation/gestures/h;", "bringIntoViewSpec", "<init>", "(Landroidx/compose/foundation/gestures/n0;Landroidx/compose/foundation/gestures/c0;Landroidx/compose/foundation/b1;ZZLandroidx/compose/foundation/gestures/z;La0/l;Landroidx/compose/foundation/gestures/h;)V", "create", "()Landroidx/compose/foundation/gestures/m0;", "node", "", "update", "(Landroidx/compose/foundation/gestures/m0;)V", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Landroidx/compose/ui/platform/r1;", "inspectableProperties", "(Landroidx/compose/ui/platform/r1;)V", "Landroidx/compose/foundation/gestures/n0;", "getState", "()Landroidx/compose/foundation/gestures/n0;", "Landroidx/compose/foundation/gestures/c0;", "getOrientation", "()Landroidx/compose/foundation/gestures/c0;", "Landroidx/compose/foundation/b1;", "getOverscrollEffect", "()Landroidx/compose/foundation/b1;", "Z", "getEnabled", "()Z", "getReverseDirection", "Landroidx/compose/foundation/gestures/z;", "getFlingBehavior", "()Landroidx/compose/foundation/gestures/z;", "La0/l;", "getInteractionSource", "()La0/l;", "Landroidx/compose/foundation/gestures/h;", "getBringIntoViewSpec", "()Landroidx/compose/foundation/gestures/h;", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* loaded from: classes.dex */
final class ScrollableElement extends ModifierNodeElement<C1926m0> {
    private final InterfaceC1915h bringIntoViewSpec;
    private final boolean enabled;
    private final InterfaceC1951z flingBehavior;
    private final InterfaceC0016l interactionSource;

    @NotNull
    private final EnumC1906c0 orientation;
    private final InterfaceC1870b1 overscrollEffect;
    private final boolean reverseDirection;

    @NotNull
    private final InterfaceC1928n0 state;

    public ScrollableElement(@NotNull InterfaceC1928n0 interfaceC1928n0, @NotNull EnumC1906c0 enumC1906c0, InterfaceC1870b1 interfaceC1870b1, boolean z14, boolean z15, InterfaceC1951z interfaceC1951z, InterfaceC0016l interfaceC0016l, InterfaceC1915h interfaceC1915h) {
        this.state = interfaceC1928n0;
        this.orientation = enumC1906c0;
        this.overscrollEffect = interfaceC1870b1;
        this.enabled = z14;
        this.reverseDirection = z15;
        this.flingBehavior = interfaceC1951z;
        this.interactionSource = interfaceC0016l;
        this.bringIntoViewSpec = interfaceC1915h;
    }

    @Override // androidx.compose.p019ui.node.ModifierNodeElement
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ScrollableElement)) {
            return false;
        }
        ScrollableElement scrollableElement = (ScrollableElement) other;
        return Intrinsics.m123810e(this.state, scrollableElement.state) && this.orientation == scrollableElement.orientation && Intrinsics.m123810e(this.overscrollEffect, scrollableElement.overscrollEffect) && this.enabled == scrollableElement.enabled && this.reverseDirection == scrollableElement.reverseDirection && Intrinsics.m123810e(this.flingBehavior, scrollableElement.flingBehavior) && Intrinsics.m123810e(this.interactionSource, scrollableElement.interactionSource) && Intrinsics.m123810e(this.bringIntoViewSpec, scrollableElement.bringIntoViewSpec);
    }

    public final InterfaceC1915h getBringIntoViewSpec() {
        return this.bringIntoViewSpec;
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    public final InterfaceC1951z getFlingBehavior() {
        return this.flingBehavior;
    }

    public final InterfaceC0016l getInteractionSource() {
        return this.interactionSource;
    }

    @NotNull
    public final EnumC1906c0 getOrientation() {
        return this.orientation;
    }

    public final InterfaceC1870b1 getOverscrollEffect() {
        return this.overscrollEffect;
    }

    public final boolean getReverseDirection() {
        return this.reverseDirection;
    }

    @NotNull
    public final InterfaceC1928n0 getState() {
        return this.state;
    }

    @Override // androidx.compose.p019ui.node.ModifierNodeElement
    public int hashCode() {
        int iHashCode = ((this.state.hashCode() * 31) + this.orientation.hashCode()) * 31;
        InterfaceC1870b1 interfaceC1870b1 = this.overscrollEffect;
        int iHashCode2 = (((((iHashCode + (interfaceC1870b1 != null ? interfaceC1870b1.hashCode() : 0)) * 31) + Boolean.hashCode(this.enabled)) * 31) + Boolean.hashCode(this.reverseDirection)) * 31;
        InterfaceC1951z interfaceC1951z = this.flingBehavior;
        int iHashCode3 = (iHashCode2 + (interfaceC1951z != null ? interfaceC1951z.hashCode() : 0)) * 31;
        InterfaceC0016l interfaceC0016l = this.interactionSource;
        int iHashCode4 = (iHashCode3 + (interfaceC0016l != null ? interfaceC0016l.hashCode() : 0)) * 31;
        InterfaceC1915h interfaceC1915h = this.bringIntoViewSpec;
        return iHashCode4 + (interfaceC1915h != null ? interfaceC1915h.hashCode() : 0);
    }

    @Override // androidx.compose.p019ui.node.ModifierNodeElement
    public void inspectableProperties(@NotNull C3523r1 c3523r1) {
        c3523r1.m15214d("scrollable");
        c3523r1.getProperties().m15356c(ListElement.JSON_PROPERTY_ORIENTATION, this.orientation);
        c3523r1.getProperties().m15356c("state", this.state);
        c3523r1.getProperties().m15356c("overscrollEffect", this.overscrollEffect);
        c3523r1.getProperties().m15356c("enabled", Boolean.valueOf(this.enabled));
        c3523r1.getProperties().m15356c("reverseDirection", Boolean.valueOf(this.reverseDirection));
        c3523r1.getProperties().m15356c("flingBehavior", this.flingBehavior);
        c3523r1.getProperties().m15356c("interactionSource", this.interactionSource);
        c3523r1.getProperties().m15356c("bringIntoViewSpec", this.bringIntoViewSpec);
    }

    @Override // androidx.compose.p019ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.p019ui.Modifier
    @NotNull
    public /* bridge */ /* synthetic */ Modifier then(@NotNull Modifier modifier) {
        return super.then(modifier);
    }

    @Override // androidx.compose.p019ui.node.ModifierNodeElement
    @NotNull
    /* renamed from: create */
    public C1926m0 getNode() {
        return new C1926m0(this.state, this.overscrollEffect, this.flingBehavior, this.orientation, this.enabled, this.reverseDirection, this.interactionSource, this.bringIntoViewSpec);
    }

    @Override // androidx.compose.p019ui.node.ModifierNodeElement
    public void update(@NotNull C1926m0 node) {
        node.m6962j2(this.state, this.orientation, this.overscrollEffect, this.enabled, this.reverseDirection, this.flingBehavior, this.interactionSource, this.bringIntoViewSpec);
    }
}
