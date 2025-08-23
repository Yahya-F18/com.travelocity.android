package androidx.compose.p019ui.input.pointer;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.node.ModifierNodeElement;
import androidx.compose.p019ui.platform.C3523r1;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p421m1.C45877r;
import p421m1.InterfaceC45878s;

/* compiled from: PointerIcon.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\b\b\u0080\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0019\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0013\u0010\u0010\u001a\u00020\f*\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J$\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010 \u001a\u00020\u00052\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eHÖ\u0003¢\u0006\u0004\b \u0010!R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\"\u001a\u0004\b#\u0010\u0013R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010$\u001a\u0004\b%\u0010\u0015¨\u0006&"}, m122960d2 = {"Landroidx/compose/ui/input/pointer/PointerHoverIconModifierElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Lm1/r;", "Lm1/s;", IconElement.JSON_PROPERTY_ICON, "", "overrideDescendants", "<init>", "(Lm1/s;Z)V", "create", "()Lm1/r;", "node", "", "update", "(Lm1/r;)V", "Landroidx/compose/ui/platform/r1;", "inspectableProperties", "(Landroidx/compose/ui/platform/r1;)V", "component1", "()Lm1/s;", "component2", "()Z", "copy", "(Lm1/s;Z)Landroidx/compose/ui/input/pointer/PointerHoverIconModifierElement;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Lm1/s;", "getIcon", "Z", "getOverrideDescendants", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* loaded from: classes.dex */
public final /* data */ class PointerHoverIconModifierElement extends ModifierNodeElement<C45877r> {
    public static final int $stable = 0;

    @NotNull
    private final InterfaceC45878s icon;
    private final boolean overrideDescendants;

    public /* synthetic */ PointerHoverIconModifierElement(InterfaceC45878s interfaceC45878s, boolean z14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC45878s, (i14 & 2) != 0 ? false : z14);
    }

    public static /* synthetic */ PointerHoverIconModifierElement copy$default(PointerHoverIconModifierElement pointerHoverIconModifierElement, InterfaceC45878s interfaceC45878s, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            interfaceC45878s = pointerHoverIconModifierElement.icon;
        }
        if ((i14 & 2) != 0) {
            z14 = pointerHoverIconModifierElement.overrideDescendants;
        }
        return pointerHoverIconModifierElement.copy(interfaceC45878s, z14);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final InterfaceC45878s getIcon() {
        return this.icon;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getOverrideDescendants() {
        return this.overrideDescendants;
    }

    @NotNull
    public final PointerHoverIconModifierElement copy(@NotNull InterfaceC45878s icon, boolean overrideDescendants) {
        return new PointerHoverIconModifierElement(icon, overrideDescendants);
    }

    @Override // androidx.compose.p019ui.node.ModifierNodeElement
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PointerHoverIconModifierElement)) {
            return false;
        }
        PointerHoverIconModifierElement pointerHoverIconModifierElement = (PointerHoverIconModifierElement) other;
        return Intrinsics.m123810e(this.icon, pointerHoverIconModifierElement.icon) && this.overrideDescendants == pointerHoverIconModifierElement.overrideDescendants;
    }

    @NotNull
    public final InterfaceC45878s getIcon() {
        return this.icon;
    }

    public final boolean getOverrideDescendants() {
        return this.overrideDescendants;
    }

    @Override // androidx.compose.p019ui.node.ModifierNodeElement
    public int hashCode() {
        return (this.icon.hashCode() * 31) + Boolean.hashCode(this.overrideDescendants);
    }

    @Override // androidx.compose.p019ui.node.ModifierNodeElement
    public void inspectableProperties(@NotNull C3523r1 c3523r1) {
        c3523r1.m15214d("pointerHoverIcon");
        c3523r1.getProperties().m15356c(IconElement.JSON_PROPERTY_ICON, this.icon);
        c3523r1.getProperties().m15356c("overrideDescendants", Boolean.valueOf(this.overrideDescendants));
    }

    @Override // androidx.compose.p019ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.p019ui.Modifier
    @NotNull
    public /* bridge */ /* synthetic */ Modifier then(@NotNull Modifier modifier) {
        return super.then(modifier);
    }

    @NotNull
    public String toString() {
        return "PointerHoverIconModifierElement(icon=" + this.icon + ", overrideDescendants=" + this.overrideDescendants + ')';
    }

    public PointerHoverIconModifierElement(@NotNull InterfaceC45878s interfaceC45878s, boolean z14) {
        this.icon = interfaceC45878s;
        this.overrideDescendants = z14;
    }

    @Override // androidx.compose.p019ui.node.ModifierNodeElement
    @NotNull
    public C45877r create() {
        return new C45877r(this.icon, this.overrideDescendants);
    }

    @Override // androidx.compose.p019ui.node.ModifierNodeElement
    public void update(@NotNull C45877r node) {
        node.m144547U1(this.icon);
        node.m144548V1(this.overrideDescendants);
    }
}
