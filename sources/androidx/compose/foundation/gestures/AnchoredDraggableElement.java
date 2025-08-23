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

/* compiled from: AnchoredDraggable.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0002BK\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\r\u001a\u00020\b\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0016\u001a\u00020\u00152\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001d\u001a\u00020\b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0096\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0013\u0010 \u001a\u00020\u0015*\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\"R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010#R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010$R\u0016\u0010\n\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010%R\u0016\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010&R\u0014\u0010\r\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010$R\u0016\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010'¨\u0006("}, m122960d2 = {"Landroidx/compose/foundation/gestures/AnchoredDraggableElement;", "T", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/foundation/gestures/c;", "Landroidx/compose/foundation/gestures/d;", "state", "Landroidx/compose/foundation/gestures/c0;", ListElement.JSON_PROPERTY_ORIENTATION, "", "enabled", "reverseDirection", "La0/l;", "interactionSource", "startDragImmediately", "Landroidx/compose/foundation/b1;", "overscrollEffect", "<init>", "(Landroidx/compose/foundation/gestures/d;Landroidx/compose/foundation/gestures/c0;ZLjava/lang/Boolean;La0/l;ZLandroidx/compose/foundation/b1;)V", "create", "()Landroidx/compose/foundation/gestures/c;", "node", "", "update", "(Landroidx/compose/foundation/gestures/c;)V", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Landroidx/compose/ui/platform/r1;", "inspectableProperties", "(Landroidx/compose/ui/platform/r1;)V", "Landroidx/compose/foundation/gestures/d;", "Landroidx/compose/foundation/gestures/c0;", "Z", "Ljava/lang/Boolean;", "La0/l;", "Landroidx/compose/foundation/b1;", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* loaded from: classes.dex */
final class AnchoredDraggableElement<T> extends ModifierNodeElement<C1905c<T>> {
    private final boolean enabled;
    private final InterfaceC0016l interactionSource;

    @NotNull
    private final EnumC1906c0 orientation;
    private final InterfaceC1870b1 overscrollEffect;
    private final Boolean reverseDirection;
    private final boolean startDragImmediately;

    @NotNull
    private final C1907d<T> state;

    public AnchoredDraggableElement(@NotNull C1907d<T> c1907d, @NotNull EnumC1906c0 enumC1906c0, boolean z14, Boolean bool, InterfaceC0016l interfaceC0016l, boolean z15, InterfaceC1870b1 interfaceC1870b1) {
        this.orientation = enumC1906c0;
        this.enabled = z14;
        this.reverseDirection = bool;
        this.interactionSource = interfaceC0016l;
        this.startDragImmediately = z15;
        this.overscrollEffect = interfaceC1870b1;
    }

    @Override // androidx.compose.p019ui.node.ModifierNodeElement
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AnchoredDraggableElement)) {
            return false;
        }
        AnchoredDraggableElement anchoredDraggableElement = (AnchoredDraggableElement) other;
        anchoredDraggableElement.getClass();
        return Intrinsics.m123810e(null, null) && this.orientation == anchoredDraggableElement.orientation && this.enabled == anchoredDraggableElement.enabled && Intrinsics.m123810e(this.reverseDirection, anchoredDraggableElement.reverseDirection) && Intrinsics.m123810e(this.interactionSource, anchoredDraggableElement.interactionSource) && this.startDragImmediately == anchoredDraggableElement.startDragImmediately && Intrinsics.m123810e(this.overscrollEffect, anchoredDraggableElement.overscrollEffect);
    }

    @Override // androidx.compose.p019ui.node.ModifierNodeElement
    public int hashCode() {
        throw null;
    }

    @Override // androidx.compose.p019ui.node.ModifierNodeElement
    public void inspectableProperties(@NotNull C3523r1 c3523r1) {
        c3523r1.m15214d("anchoredDraggable");
        c3523r1.getProperties().m15356c("state", null);
        c3523r1.getProperties().m15356c(ListElement.JSON_PROPERTY_ORIENTATION, this.orientation);
        c3523r1.getProperties().m15356c("enabled", Boolean.valueOf(this.enabled));
        c3523r1.getProperties().m15356c("reverseDirection", this.reverseDirection);
        c3523r1.getProperties().m15356c("interactionSource", this.interactionSource);
        c3523r1.getProperties().m15356c("startDragImmediately", Boolean.valueOf(this.startDragImmediately));
        c3523r1.getProperties().m15356c("overscrollEffect", this.overscrollEffect);
    }

    @Override // androidx.compose.p019ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.p019ui.Modifier
    @NotNull
    public /* bridge */ /* synthetic */ Modifier then(@NotNull Modifier modifier) {
        return super.then(modifier);
    }

    @Override // androidx.compose.p019ui.node.ModifierNodeElement
    @NotNull
    /* renamed from: create */
    public C1905c<T> getNode() {
        return new C1905c<>(null, this.orientation, this.enabled, this.reverseDirection, this.interactionSource, this.overscrollEffect, this.startDragImmediately);
    }

    @Override // androidx.compose.p019ui.node.ModifierNodeElement
    public void update(@NotNull C1905c<T> node) {
        node.m6856q2(null, this.orientation, this.enabled, this.reverseDirection, this.interactionSource, this.overscrollEffect, this.startDragImmediately);
    }
}
