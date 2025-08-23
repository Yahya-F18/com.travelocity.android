package androidx.compose.foundation.selection;

import androidx.compose.foundation.InterfaceC2265p0;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.node.ModifierNodeElement;
import androidx.compose.p019ui.platform.C3523r1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p002a0.InterfaceC0016l;
import p659v1.C77024i;

/* compiled from: Toggleable.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BI\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0013\u0010\u0017\u001a\u00020\r*\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u00032\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0096\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010 R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010!R\u0016\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\"R\u0014\u0010\t\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010 R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u000b\u0010#R \u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\r0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010$\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006%"}, m122960d2 = {"Landroidx/compose/foundation/selection/ToggleableElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/foundation/selection/e;", "", "value", "La0/l;", "interactionSource", "Landroidx/compose/foundation/p0;", "indicationNodeFactory", "enabled", "Lv1/i;", "role", "Lkotlin/Function1;", "", "onValueChange", "<init>", "(ZLa0/l;Landroidx/compose/foundation/p0;ZLv1/i;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "create", "()Landroidx/compose/foundation/selection/e;", "node", "update", "(Landroidx/compose/foundation/selection/e;)V", "Landroidx/compose/ui/platform/r1;", "inspectableProperties", "(Landroidx/compose/ui/platform/r1;)V", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Z", "La0/l;", "Landroidx/compose/foundation/p0;", "Lv1/i;", "Lkotlin/jvm/functions/Function1;", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* loaded from: classes.dex */
final class ToggleableElement extends ModifierNodeElement<C2323e> {
    private final boolean enabled;
    private final InterfaceC2265p0 indicationNodeFactory;
    private final InterfaceC0016l interactionSource;

    @NotNull
    private final Function1<Boolean, Unit> onValueChange;
    private final C77024i role;
    private final boolean value;

    public /* synthetic */ ToggleableElement(boolean z14, InterfaceC0016l interfaceC0016l, InterfaceC2265p0 interfaceC2265p0, boolean z15, C77024i c77024i, Function1 function1, DefaultConstructorMarker defaultConstructorMarker) {
        this(z14, interfaceC0016l, interfaceC2265p0, z15, c77024i, function1);
    }

    @Override // androidx.compose.p019ui.node.ModifierNodeElement
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || ToggleableElement.class != other.getClass()) {
            return false;
        }
        ToggleableElement toggleableElement = (ToggleableElement) other;
        return this.value == toggleableElement.value && Intrinsics.m123810e(this.interactionSource, toggleableElement.interactionSource) && Intrinsics.m123810e(this.indicationNodeFactory, toggleableElement.indicationNodeFactory) && this.enabled == toggleableElement.enabled && Intrinsics.m123810e(this.role, toggleableElement.role) && this.onValueChange == toggleableElement.onValueChange;
    }

    @Override // androidx.compose.p019ui.node.ModifierNodeElement
    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.value) * 31;
        InterfaceC0016l interfaceC0016l = this.interactionSource;
        int iHashCode2 = (iHashCode + (interfaceC0016l != null ? interfaceC0016l.hashCode() : 0)) * 31;
        InterfaceC2265p0 interfaceC2265p0 = this.indicationNodeFactory;
        int iHashCode3 = (((iHashCode2 + (interfaceC2265p0 != null ? interfaceC2265p0.hashCode() : 0)) * 31) + Boolean.hashCode(this.enabled)) * 31;
        C77024i c77024i = this.role;
        return ((iHashCode3 + (c77024i != null ? C77024i.m241442l(c77024i.getValue()) : 0)) * 31) + this.onValueChange.hashCode();
    }

    @Override // androidx.compose.p019ui.node.ModifierNodeElement
    public void inspectableProperties(@NotNull C3523r1 c3523r1) {
        c3523r1.m15214d("toggleable");
        c3523r1.getProperties().m15356c("value", c3523r1.getValue());
        c3523r1.getProperties().m15356c("interactionSource", this.interactionSource);
        c3523r1.getProperties().m15356c("indicationNodeFactory", this.indicationNodeFactory);
        c3523r1.getProperties().m15356c("enabled", Boolean.valueOf(this.enabled));
        c3523r1.getProperties().m15356c("role", this.role);
        c3523r1.getProperties().m15356c("onValueChange", this.onValueChange);
    }

    @Override // androidx.compose.p019ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.p019ui.Modifier
    @NotNull
    public /* bridge */ /* synthetic */ Modifier then(@NotNull Modifier modifier) {
        return super.then(modifier);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private ToggleableElement(boolean z14, InterfaceC0016l interfaceC0016l, InterfaceC2265p0 interfaceC2265p0, boolean z15, C77024i c77024i, Function1<? super Boolean, Unit> function1) {
        this.value = z14;
        this.interactionSource = interfaceC0016l;
        this.indicationNodeFactory = interfaceC2265p0;
        this.enabled = z15;
        this.role = c77024i;
        this.onValueChange = function1;
    }

    @Override // androidx.compose.p019ui.node.ModifierNodeElement
    @NotNull
    /* renamed from: create */
    public C2323e getNode() {
        return new C2323e(this.value, this.interactionSource, this.indicationNodeFactory, this.enabled, this.role, this.onValueChange, null);
    }

    @Override // androidx.compose.p019ui.node.ModifierNodeElement
    public void update(@NotNull C2323e node) {
        node.m8701e2(this.value, this.interactionSource, this.indicationNodeFactory, this.enabled, this.role, this.onValueChange);
    }
}
