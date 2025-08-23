package androidx.compose.foundation.lazy.layout;

import androidx.compose.foundation.gestures.EnumC1906c0;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.node.ModifierNodeElement;
import androidx.compose.p019ui.platform.C3523r1;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ListElement;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LazyLayoutSemantics.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0010\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B5\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0013\u0010\u0016\u001a\u00020\u0012*\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\n2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0096\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001f\u001a\u0004\b \u0010!R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010%\u001a\u0004\b&\u0010'R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010(\u001a\u0004\b)\u0010*R\u0017\u0010\f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\f\u0010(\u001a\u0004\b+\u0010*¨\u0006,"}, m122960d2 = {"Landroidx/compose/foundation/lazy/layout/LazyLayoutSemanticsModifier;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/foundation/lazy/layout/j0;", "Lkotlin/Function0;", "Landroidx/compose/foundation/lazy/layout/s;", "itemProviderLambda", "Landroidx/compose/foundation/lazy/layout/h0;", "state", "Landroidx/compose/foundation/gestures/c0;", ListElement.JSON_PROPERTY_ORIENTATION, "", "userScrollEnabled", "reverseScrolling", "<init>", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/foundation/lazy/layout/h0;Landroidx/compose/foundation/gestures/c0;ZZ)V", "create", "()Landroidx/compose/foundation/lazy/layout/j0;", "node", "", "update", "(Landroidx/compose/foundation/lazy/layout/j0;)V", "Landroidx/compose/ui/platform/r1;", "inspectableProperties", "(Landroidx/compose/ui/platform/r1;)V", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Lkotlin/jvm/functions/Function0;", "getItemProviderLambda", "()Lkotlin/jvm/functions/Function0;", "Landroidx/compose/foundation/lazy/layout/h0;", "getState", "()Landroidx/compose/foundation/lazy/layout/h0;", "Landroidx/compose/foundation/gestures/c0;", "getOrientation", "()Landroidx/compose/foundation/gestures/c0;", "Z", "getUserScrollEnabled", "()Z", "getReverseScrolling", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* loaded from: classes.dex */
final class LazyLayoutSemanticsModifier extends ModifierNodeElement<C2168j0> {

    @NotNull
    private final Function0<InterfaceC2185s> itemProviderLambda;

    @NotNull
    private final EnumC1906c0 orientation;
    private final boolean reverseScrolling;

    @NotNull
    private final InterfaceC2164h0 state;
    private final boolean userScrollEnabled;

    /* JADX WARN: Multi-variable type inference failed */
    public LazyLayoutSemanticsModifier(@NotNull Function0<? extends InterfaceC2185s> function0, @NotNull InterfaceC2164h0 interfaceC2164h0, @NotNull EnumC1906c0 enumC1906c0, boolean z14, boolean z15) {
        this.itemProviderLambda = function0;
        this.state = interfaceC2164h0;
        this.orientation = enumC1906c0;
        this.userScrollEnabled = z14;
        this.reverseScrolling = z15;
    }

    @Override // androidx.compose.p019ui.node.ModifierNodeElement
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LazyLayoutSemanticsModifier)) {
            return false;
        }
        LazyLayoutSemanticsModifier lazyLayoutSemanticsModifier = (LazyLayoutSemanticsModifier) other;
        return this.itemProviderLambda == lazyLayoutSemanticsModifier.itemProviderLambda && Intrinsics.m123810e(this.state, lazyLayoutSemanticsModifier.state) && this.orientation == lazyLayoutSemanticsModifier.orientation && this.userScrollEnabled == lazyLayoutSemanticsModifier.userScrollEnabled && this.reverseScrolling == lazyLayoutSemanticsModifier.reverseScrolling;
    }

    @NotNull
    public final Function0<InterfaceC2185s> getItemProviderLambda() {
        return this.itemProviderLambda;
    }

    @NotNull
    public final EnumC1906c0 getOrientation() {
        return this.orientation;
    }

    public final boolean getReverseScrolling() {
        return this.reverseScrolling;
    }

    @NotNull
    public final InterfaceC2164h0 getState() {
        return this.state;
    }

    public final boolean getUserScrollEnabled() {
        return this.userScrollEnabled;
    }

    @Override // androidx.compose.p019ui.node.ModifierNodeElement
    public int hashCode() {
        return (((((((this.itemProviderLambda.hashCode() * 31) + this.state.hashCode()) * 31) + this.orientation.hashCode()) * 31) + Boolean.hashCode(this.userScrollEnabled)) * 31) + Boolean.hashCode(this.reverseScrolling);
    }

    @Override // androidx.compose.p019ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.p019ui.Modifier
    @NotNull
    public /* bridge */ /* synthetic */ Modifier then(@NotNull Modifier modifier) {
        return super.then(modifier);
    }

    @Override // androidx.compose.p019ui.node.ModifierNodeElement
    @NotNull
    /* renamed from: create */
    public C2168j0 getNode() {
        return new C2168j0(this.itemProviderLambda, this.state, this.orientation, this.userScrollEnabled, this.reverseScrolling);
    }

    @Override // androidx.compose.p019ui.node.ModifierNodeElement
    public void update(@NotNull C2168j0 node) {
        node.m8089L1(this.itemProviderLambda, this.state, this.orientation, this.userScrollEnabled, this.reverseScrolling);
    }

    @Override // androidx.compose.p019ui.node.ModifierNodeElement
    public void inspectableProperties(@NotNull C3523r1 c3523r1) {
    }
}
