package androidx.compose.p019ui.focus;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.node.ModifierNodeElement;
import androidx.compose.p019ui.platform.C3523r1;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FocusRestorer.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0013\u0010\u000f\u001a\u00020\u000b*\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0018\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\"\u0010\u0013\u001a\u00020\u00002\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u001f\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0005\u0010 \u001a\u0004\b!\u0010\u0012¨\u0006\""}, m122960d2 = {"Landroidx/compose/ui/focus/FocusRestorerElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/ui/focus/e0;", "Lkotlin/Function0;", "Landroidx/compose/ui/focus/y;", "onRestoreFailed", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "create", "()Landroidx/compose/ui/focus/e0;", "node", "", "update", "(Landroidx/compose/ui/focus/e0;)V", "Landroidx/compose/ui/platform/r1;", "inspectableProperties", "(Landroidx/compose/ui/platform/r1;)V", "component1", "()Lkotlin/jvm/functions/Function0;", "copy", "(Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/focus/FocusRestorerElement;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lkotlin/jvm/functions/Function0;", "getOnRestoreFailed", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* loaded from: classes.dex */
final /* data */ class FocusRestorerElement extends ModifierNodeElement<C3112e0> {
    private final Function0<C3143y> onRestoreFailed;

    public FocusRestorerElement(Function0<C3143y> function0) {
        this.onRestoreFailed = function0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FocusRestorerElement copy$default(FocusRestorerElement focusRestorerElement, Function0 function0, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            function0 = focusRestorerElement.onRestoreFailed;
        }
        return focusRestorerElement.copy(function0);
    }

    public final Function0<C3143y> component1() {
        return this.onRestoreFailed;
    }

    @NotNull
    public final FocusRestorerElement copy(Function0<C3143y> onRestoreFailed) {
        return new FocusRestorerElement(onRestoreFailed);
    }

    @Override // androidx.compose.p019ui.node.ModifierNodeElement
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof FocusRestorerElement) && Intrinsics.m123810e(this.onRestoreFailed, ((FocusRestorerElement) other).onRestoreFailed);
    }

    public final Function0<C3143y> getOnRestoreFailed() {
        return this.onRestoreFailed;
    }

    @Override // androidx.compose.p019ui.node.ModifierNodeElement
    public int hashCode() {
        Function0<C3143y> function0 = this.onRestoreFailed;
        if (function0 == null) {
            return 0;
        }
        return function0.hashCode();
    }

    @Override // androidx.compose.p019ui.node.ModifierNodeElement
    public void inspectableProperties(@NotNull C3523r1 c3523r1) {
        c3523r1.m15214d("focusRestorer");
        c3523r1.getProperties().m15356c("onRestoreFailed", this.onRestoreFailed);
    }

    @Override // androidx.compose.p019ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.p019ui.Modifier
    @NotNull
    public /* bridge */ /* synthetic */ Modifier then(@NotNull Modifier modifier) {
        return super.then(modifier);
    }

    @NotNull
    public String toString() {
        return "FocusRestorerElement(onRestoreFailed=" + this.onRestoreFailed + ')';
    }

    @Override // androidx.compose.p019ui.node.ModifierNodeElement
    @NotNull
    /* renamed from: create */
    public C3112e0 getNode() {
        return new C3112e0(this.onRestoreFailed);
    }

    @Override // androidx.compose.p019ui.node.ModifierNodeElement
    public void update(@NotNull C3112e0 node) {
        node.m12968K1(this.onRestoreFailed);
    }
}
