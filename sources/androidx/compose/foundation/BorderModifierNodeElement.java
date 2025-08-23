package androidx.compose.foundation;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.AbstractC3154b0;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.graphics.InterfaceC3172f2;
import androidx.compose.p019ui.graphics.SolidColor;
import androidx.compose.p019ui.node.ModifierNodeElement;
import androidx.compose.p019ui.platform.C3523r1;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;

/* compiled from: Border.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0080\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0013\u0010\u0012\u001a\u00020\u000e*\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0016\u0010\u0016\u001a\u00020\u0003HÆ\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ1\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001ø\u0001\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010\"\u001a\u00020!HÖ\u0001¢\u0006\u0004\b\"\u0010#J\u001a\u0010'\u001a\u00020&2\b\u0010%\u001a\u0004\u0018\u00010$HÖ\u0003¢\u0006\u0004\b'\u0010(R\u001d\u0010\u0004\u001a\u00020\u00038\u0006ø\u0001\u0001ø\u0001\u0000¢\u0006\f\n\u0004\b\u0004\u0010)\u001a\u0004\b*\u0010\u0015R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010+\u001a\u0004\b,\u0010\u0018R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010-\u001a\u0004\b.\u0010\u001a\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006/"}, m122960d2 = {"Landroidx/compose/foundation/BorderModifierNodeElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/foundation/i;", "Ll2/h;", OTUXParamsKeys.OT_UX_WIDTH, "Landroidx/compose/ui/graphics/b0;", "brush", "Landroidx/compose/ui/graphics/f2;", "shape", "<init>", "(FLandroidx/compose/ui/graphics/b0;Landroidx/compose/ui/graphics/f2;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "create", "()Landroidx/compose/foundation/i;", "node", "", "update", "(Landroidx/compose/foundation/i;)V", "Landroidx/compose/ui/platform/r1;", "inspectableProperties", "(Landroidx/compose/ui/platform/r1;)V", "component1-D9Ej5fM", "()F", "component1", "component2", "()Landroidx/compose/ui/graphics/b0;", "component3", "()Landroidx/compose/ui/graphics/f2;", "copy-8Feqmps", "(FLandroidx/compose/ui/graphics/b0;Landroidx/compose/ui/graphics/f2;)Landroidx/compose/foundation/BorderModifierNodeElement;", "copy", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "F", "getWidth-D9Ej5fM", "Landroidx/compose/ui/graphics/b0;", "getBrush", "Landroidx/compose/ui/graphics/f2;", "getShape", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* loaded from: classes.dex */
public final /* data */ class BorderModifierNodeElement extends ModifierNodeElement<C1956i> {
    public static final int $stable = 0;

    @NotNull
    private final AbstractC3154b0 brush;

    @NotNull
    private final InterfaceC3172f2 shape;
    private final float width;

    public /* synthetic */ BorderModifierNodeElement(float f14, AbstractC3154b0 abstractC3154b0, InterfaceC3172f2 interfaceC3172f2, DefaultConstructorMarker defaultConstructorMarker) {
        this(f14, abstractC3154b0, interfaceC3172f2);
    }

    /* renamed from: copy-8Feqmps$default, reason: not valid java name */
    public static /* synthetic */ BorderModifierNodeElement m279707copy8Feqmps$default(BorderModifierNodeElement borderModifierNodeElement, float f14, AbstractC3154b0 abstractC3154b0, InterfaceC3172f2 interfaceC3172f2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            f14 = borderModifierNodeElement.width;
        }
        if ((i14 & 2) != 0) {
            abstractC3154b0 = borderModifierNodeElement.brush;
        }
        if ((i14 & 4) != 0) {
            interfaceC3172f2 = borderModifierNodeElement.shape;
        }
        return borderModifierNodeElement.m279709copy8Feqmps(f14, abstractC3154b0, interfaceC3172f2);
    }

    /* renamed from: component1-D9Ej5fM, reason: not valid java name and from getter */
    public final float getWidth() {
        return this.width;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final AbstractC3154b0 getBrush() {
        return this.brush;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final InterfaceC3172f2 getShape() {
        return this.shape;
    }

    @NotNull
    /* renamed from: copy-8Feqmps, reason: not valid java name */
    public final BorderModifierNodeElement m279709copy8Feqmps(float width, @NotNull AbstractC3154b0 brush, @NotNull InterfaceC3172f2 shape) {
        return new BorderModifierNodeElement(width, brush, shape, null);
    }

    @Override // androidx.compose.p019ui.node.ModifierNodeElement
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BorderModifierNodeElement)) {
            return false;
        }
        BorderModifierNodeElement borderModifierNodeElement = (BorderModifierNodeElement) other;
        return C42759h.m134764r(this.width, borderModifierNodeElement.width) && Intrinsics.m123810e(this.brush, borderModifierNodeElement.brush) && Intrinsics.m123810e(this.shape, borderModifierNodeElement.shape);
    }

    @NotNull
    public final AbstractC3154b0 getBrush() {
        return this.brush;
    }

    @NotNull
    public final InterfaceC3172f2 getShape() {
        return this.shape;
    }

    /* renamed from: getWidth-D9Ej5fM, reason: not valid java name */
    public final float m279710getWidthD9Ej5fM() {
        return this.width;
    }

    @Override // androidx.compose.p019ui.node.ModifierNodeElement
    public int hashCode() {
        return (((C42759h.m134765t(this.width) * 31) + this.brush.hashCode()) * 31) + this.shape.hashCode();
    }

    @Override // androidx.compose.p019ui.node.ModifierNodeElement
    public void inspectableProperties(@NotNull C3523r1 c3523r1) {
        c3523r1.m15214d("border");
        c3523r1.getProperties().m15356c(OTUXParamsKeys.OT_UX_WIDTH, C42759h.m134760k(this.width));
        if (this.brush instanceof SolidColor) {
            c3523r1.getProperties().m15356c("color", Color.m13116j(((SolidColor) this.brush).getValue()));
            c3523r1.m15215e(Color.m13116j(((SolidColor) this.brush).getValue()));
        } else {
            c3523r1.getProperties().m15356c("brush", this.brush);
        }
        c3523r1.getProperties().m15356c("shape", this.shape);
    }

    @Override // androidx.compose.p019ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.p019ui.Modifier
    @NotNull
    public /* bridge */ /* synthetic */ Modifier then(@NotNull Modifier modifier) {
        return super.then(modifier);
    }

    @NotNull
    public String toString() {
        return "BorderModifierNodeElement(width=" + ((Object) C42759h.m134766u(this.width)) + ", brush=" + this.brush + ", shape=" + this.shape + ')';
    }

    private BorderModifierNodeElement(float f14, AbstractC3154b0 abstractC3154b0, InterfaceC3172f2 interfaceC3172f2) {
        this.width = f14;
        this.brush = abstractC3154b0;
        this.shape = interfaceC3172f2;
    }

    @Override // androidx.compose.p019ui.node.ModifierNodeElement
    @NotNull
    /* renamed from: create */
    public C1956i getNode() {
        return new C1956i(this.width, this.brush, this.shape, null);
    }

    @Override // androidx.compose.p019ui.node.ModifierNodeElement
    public void update(@NotNull C1956i node) {
        node.m7168P1(this.width);
        node.m7167O1(this.brush);
        node.m7169r0(this.shape);
    }
}
