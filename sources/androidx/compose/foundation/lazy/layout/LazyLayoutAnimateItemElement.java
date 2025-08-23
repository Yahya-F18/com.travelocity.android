package androidx.compose.foundation.lazy.layout;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.node.ModifierNodeElement;
import androidx.compose.p019ui.platform.C3523r1;
import kotlin.InterfaceC76931n0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p396l2.C42765n;

/* compiled from: LazyLayoutItemAnimation.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0080\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B7\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÂ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003HÂ\u0003¢\u0006\u0004\b\r\u0010\fJ\u0018\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÂ\u0003¢\u0006\u0004\b\u000e\u0010\fJ\u000f\u0010\u000f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0013\u0010\u0016\u001a\u00020\u0012*\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017JF\u0010\u0018\u001a\u00020\u00002\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00032\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001e\u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010#\u001a\u00020\"2\b\u0010!\u001a\u0004\u0018\u00010 HÖ\u0003¢\u0006\u0004\b#\u0010$R\u001c\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010%R\u001c\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010%R\u001c\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010%¨\u0006&"}, m122960d2 = {"Landroidx/compose/foundation/lazy/layout/LazyLayoutAnimateItemElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/foundation/lazy/layout/h;", "Lv/n0;", "", "fadeInSpec", "Ll2/n;", "placementSpec", "fadeOutSpec", "<init>", "(Lv/n0;Lv/n0;Lv/n0;)V", "component1", "()Lv/n0;", "component2", "component3", "create", "()Landroidx/compose/foundation/lazy/layout/h;", "node", "", "update", "(Landroidx/compose/foundation/lazy/layout/h;)V", "Landroidx/compose/ui/platform/r1;", "inspectableProperties", "(Landroidx/compose/ui/platform/r1;)V", "copy", "(Lv/n0;Lv/n0;Lv/n0;)Landroidx/compose/foundation/lazy/layout/LazyLayoutAnimateItemElement;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lv/n0;", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* loaded from: classes.dex */
public final /* data */ class LazyLayoutAnimateItemElement extends ModifierNodeElement<C2163h> {
    public static final int $stable = 0;
    private final InterfaceC76931n0<Float> fadeInSpec;
    private final InterfaceC76931n0<Float> fadeOutSpec;
    private final InterfaceC76931n0<C42765n> placementSpec;

    public LazyLayoutAnimateItemElement(InterfaceC76931n0<Float> interfaceC76931n0, InterfaceC76931n0<C42765n> interfaceC76931n02, InterfaceC76931n0<Float> interfaceC76931n03) {
        this.fadeInSpec = interfaceC76931n0;
        this.placementSpec = interfaceC76931n02;
        this.fadeOutSpec = interfaceC76931n03;
    }

    private final InterfaceC76931n0<Float> component1() {
        return this.fadeInSpec;
    }

    private final InterfaceC76931n0<C42765n> component2() {
        return this.placementSpec;
    }

    private final InterfaceC76931n0<Float> component3() {
        return this.fadeOutSpec;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LazyLayoutAnimateItemElement copy$default(LazyLayoutAnimateItemElement lazyLayoutAnimateItemElement, InterfaceC76931n0 interfaceC76931n0, InterfaceC76931n0 interfaceC76931n02, InterfaceC76931n0 interfaceC76931n03, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            interfaceC76931n0 = lazyLayoutAnimateItemElement.fadeInSpec;
        }
        if ((i14 & 2) != 0) {
            interfaceC76931n02 = lazyLayoutAnimateItemElement.placementSpec;
        }
        if ((i14 & 4) != 0) {
            interfaceC76931n03 = lazyLayoutAnimateItemElement.fadeOutSpec;
        }
        return lazyLayoutAnimateItemElement.copy(interfaceC76931n0, interfaceC76931n02, interfaceC76931n03);
    }

    @NotNull
    public final LazyLayoutAnimateItemElement copy(InterfaceC76931n0<Float> fadeInSpec, InterfaceC76931n0<C42765n> placementSpec, InterfaceC76931n0<Float> fadeOutSpec) {
        return new LazyLayoutAnimateItemElement(fadeInSpec, placementSpec, fadeOutSpec);
    }

    @Override // androidx.compose.p019ui.node.ModifierNodeElement
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LazyLayoutAnimateItemElement)) {
            return false;
        }
        LazyLayoutAnimateItemElement lazyLayoutAnimateItemElement = (LazyLayoutAnimateItemElement) other;
        return Intrinsics.m123810e(this.fadeInSpec, lazyLayoutAnimateItemElement.fadeInSpec) && Intrinsics.m123810e(this.placementSpec, lazyLayoutAnimateItemElement.placementSpec) && Intrinsics.m123810e(this.fadeOutSpec, lazyLayoutAnimateItemElement.fadeOutSpec);
    }

    @Override // androidx.compose.p019ui.node.ModifierNodeElement
    public int hashCode() {
        InterfaceC76931n0<Float> interfaceC76931n0 = this.fadeInSpec;
        int iHashCode = (interfaceC76931n0 == null ? 0 : interfaceC76931n0.hashCode()) * 31;
        InterfaceC76931n0<C42765n> interfaceC76931n02 = this.placementSpec;
        int iHashCode2 = (iHashCode + (interfaceC76931n02 == null ? 0 : interfaceC76931n02.hashCode())) * 31;
        InterfaceC76931n0<Float> interfaceC76931n03 = this.fadeOutSpec;
        return iHashCode2 + (interfaceC76931n03 != null ? interfaceC76931n03.hashCode() : 0);
    }

    @Override // androidx.compose.p019ui.node.ModifierNodeElement
    public void inspectableProperties(@NotNull C3523r1 c3523r1) {
        c3523r1.m15214d("animateItem");
        c3523r1.getProperties().m15356c("fadeInSpec", this.fadeInSpec);
        c3523r1.getProperties().m15356c("placementSpec", this.placementSpec);
        c3523r1.getProperties().m15356c("fadeOutSpec", this.fadeOutSpec);
    }

    @Override // androidx.compose.p019ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.p019ui.Modifier
    @NotNull
    public /* bridge */ /* synthetic */ Modifier then(@NotNull Modifier modifier) {
        return super.then(modifier);
    }

    @NotNull
    public String toString() {
        return "LazyLayoutAnimateItemElement(fadeInSpec=" + this.fadeInSpec + ", placementSpec=" + this.placementSpec + ", fadeOutSpec=" + this.fadeOutSpec + ')';
    }

    @Override // androidx.compose.p019ui.node.ModifierNodeElement
    @NotNull
    /* renamed from: create */
    public C2163h getNode() {
        return new C2163h(this.fadeInSpec, this.placementSpec, this.fadeOutSpec);
    }

    @Override // androidx.compose.p019ui.node.ModifierNodeElement
    public void update(@NotNull C2163h node) {
        node.m8069K1(this.fadeInSpec);
        node.m8071M1(this.placementSpec);
        node.m8070L1(this.fadeOutSpec);
    }
}
