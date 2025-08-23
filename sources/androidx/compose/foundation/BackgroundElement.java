package androidx.compose.foundation;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.AbstractC3154b0;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.graphics.InterfaceC3172f2;
import androidx.compose.p019ui.node.ModifierNodeElement;
import androidx.compose.p019ui.platform.C3523r1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Background.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BF\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0017\u0010\u000f\u001a\u0013\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0002\b\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0013\u0010\u0017\u001a\u00020\r*\u00020\fH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0096\u0002¢\u0006\u0004\b\u001f\u0010 R\u001a\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0004\u0010!R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\"R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010#R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010$R%\u0010\u000f\u001a\u0013\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0002\b\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010%\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006&"}, m122960d2 = {"Landroidx/compose/foundation/BackgroundElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/foundation/f;", "Landroidx/compose/ui/graphics/Color;", "color", "Landroidx/compose/ui/graphics/b0;", "brush", "", "alpha", "Landroidx/compose/ui/graphics/f2;", "shape", "Lkotlin/Function1;", "Landroidx/compose/ui/platform/r1;", "", "Lkotlin/ExtensionFunctionType;", "inspectorInfo", "<init>", "(JLandroidx/compose/ui/graphics/b0;FLandroidx/compose/ui/graphics/f2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "create", "()Landroidx/compose/foundation/f;", "node", "update", "(Landroidx/compose/foundation/f;)V", "inspectableProperties", "(Landroidx/compose/ui/platform/r1;)V", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "J", "Landroidx/compose/ui/graphics/b0;", "F", "Landroidx/compose/ui/graphics/f2;", "Lkotlin/jvm/functions/Function1;", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* loaded from: classes.dex */
final class BackgroundElement extends ModifierNodeElement<C1885f> {
    private final float alpha;
    private final AbstractC3154b0 brush;
    private final long color;

    @NotNull
    private final Function1<C3523r1, Unit> inspectorInfo;

    @NotNull
    private final InterfaceC3172f2 shape;

    public /* synthetic */ BackgroundElement(long j14, AbstractC3154b0 abstractC3154b0, float f14, InterfaceC3172f2 interfaceC3172f2, Function1 function1, DefaultConstructorMarker defaultConstructorMarker) {
        this(j14, abstractC3154b0, f14, interfaceC3172f2, function1);
    }

    @Override // androidx.compose.p019ui.node.ModifierNodeElement
    public boolean equals(Object other) {
        BackgroundElement backgroundElement = other instanceof BackgroundElement ? (BackgroundElement) other : null;
        return backgroundElement != null && Color.m13122p(this.color, backgroundElement.color) && Intrinsics.m123810e(this.brush, backgroundElement.brush) && this.alpha == backgroundElement.alpha && Intrinsics.m123810e(this.shape, backgroundElement.shape);
    }

    @Override // androidx.compose.p019ui.node.ModifierNodeElement
    public int hashCode() {
        int iM13128v = Color.m13128v(this.color) * 31;
        AbstractC3154b0 abstractC3154b0 = this.brush;
        return ((((iM13128v + (abstractC3154b0 != null ? abstractC3154b0.hashCode() : 0)) * 31) + Float.hashCode(this.alpha)) * 31) + this.shape.hashCode();
    }

    @Override // androidx.compose.p019ui.node.ModifierNodeElement
    public void inspectableProperties(@NotNull C3523r1 c3523r1) {
        this.inspectorInfo.invoke(c3523r1);
    }

    @Override // androidx.compose.p019ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.p019ui.Modifier
    @NotNull
    public /* bridge */ /* synthetic */ Modifier then(@NotNull Modifier modifier) {
        return super.then(modifier);
    }

    public /* synthetic */ BackgroundElement(long j14, AbstractC3154b0 abstractC3154b0, float f14, InterfaceC3172f2 interfaceC3172f2, Function1 function1, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? Color.INSTANCE.m13138h() : j14, (i14 & 2) != 0 ? null : abstractC3154b0, f14, interfaceC3172f2, function1, null);
    }

    @Override // androidx.compose.p019ui.node.ModifierNodeElement
    @NotNull
    /* renamed from: create */
    public C1885f getNode() {
        return new C1885f(this.color, this.brush, this.alpha, this.shape, null);
    }

    @Override // androidx.compose.p019ui.node.ModifierNodeElement
    public void update(@NotNull C1885f node) {
        node.m6790M1(this.color);
        node.m6789L1(this.brush);
        node.m6791c(this.alpha);
        node.m6792r0(this.shape);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private BackgroundElement(long j14, AbstractC3154b0 abstractC3154b0, float f14, InterfaceC3172f2 interfaceC3172f2, Function1<? super C3523r1, Unit> function1) {
        this.color = j14;
        this.brush = abstractC3154b0;
        this.alpha = f14;
        this.shape = interfaceC3172f2;
        this.inspectorInfo = function1;
    }
}
