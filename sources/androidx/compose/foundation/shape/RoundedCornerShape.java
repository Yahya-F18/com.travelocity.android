package androidx.compose.foundation.shape;

import androidx.compose.p019ui.graphics.AbstractC3179h1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p165d1.C21056b;
import p165d1.C21063i;
import p165d1.C21066l;
import p165d1.C21068n;
import p396l2.EnumC42771t;

/* compiled from: RoundedCornerShape.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJB\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\fH\u0016ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010J/\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0096\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001d\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001e"}, m122960d2 = {"Landroidx/compose/foundation/shape/d;", "Landroidx/compose/foundation/shape/a;", "Landroidx/compose/foundation/shape/b;", "topStart", "topEnd", "bottomEnd", "bottomStart", "<init>", "(Landroidx/compose/foundation/shape/b;Landroidx/compose/foundation/shape/b;Landroidx/compose/foundation/shape/b;Landroidx/compose/foundation/shape/b;)V", "Ld1/m;", "size", "", "Ll2/t;", "layoutDirection", "Landroidx/compose/ui/graphics/h1;", "e", "(JFFFFLl2/t;)Landroidx/compose/ui/graphics/h1;", "j", "(Landroidx/compose/foundation/shape/b;Landroidx/compose/foundation/shape/b;Landroidx/compose/foundation/shape/b;Landroidx/compose/foundation/shape/b;)Landroidx/compose/foundation/shape/d;", "", "toString", "()Ljava/lang/String;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.shape.d, reason: from toString */
/* loaded from: classes.dex */
public final class RoundedCornerShape extends AbstractC2325a {
    public RoundedCornerShape(@NotNull InterfaceC2326b interfaceC2326b, @NotNull InterfaceC2326b interfaceC2326b2, @NotNull InterfaceC2326b interfaceC2326b3, @NotNull InterfaceC2326b interfaceC2326b4) {
        super(interfaceC2326b, interfaceC2326b2, interfaceC2326b3, interfaceC2326b4);
    }

    @Override // androidx.compose.foundation.shape.AbstractC2325a
    @NotNull
    /* renamed from: e */
    public AbstractC3179h1 mo8711e(long size, float topStart, float topEnd, float bottomEnd, float bottomStart, @NotNull EnumC42771t layoutDirection) {
        if (topStart + topEnd + bottomEnd + bottomStart == 0.0f) {
            return new AbstractC3179h1.b(C21068n.m61978c(size));
        }
        C21063i c21063iM61978c = C21068n.m61978c(size);
        EnumC42771t enumC42771t = EnumC42771t.Ltr;
        return new AbstractC3179h1.c(C21066l.m61956b(c21063iM61978c, C21056b.m61869b(layoutDirection == enumC42771t ? topStart : topEnd, 0.0f, 2, null), C21056b.m61869b(layoutDirection == enumC42771t ? topEnd : topStart, 0.0f, 2, null), C21056b.m61869b(layoutDirection == enumC42771t ? bottomEnd : bottomStart, 0.0f, 2, null), C21056b.m61869b(layoutDirection == enumC42771t ? bottomStart : bottomEnd, 0.0f, 2, null)));
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RoundedCornerShape)) {
            return false;
        }
        RoundedCornerShape roundedCornerShape = (RoundedCornerShape) other;
        return Intrinsics.m123810e(getTopStart(), roundedCornerShape.getTopStart()) && Intrinsics.m123810e(getTopEnd(), roundedCornerShape.getTopEnd()) && Intrinsics.m123810e(getBottomEnd(), roundedCornerShape.getBottomEnd()) && Intrinsics.m123810e(getBottomStart(), roundedCornerShape.getBottomStart());
    }

    public int hashCode() {
        return (((((getTopStart().hashCode() * 31) + getTopEnd().hashCode()) * 31) + getBottomEnd().hashCode()) * 31) + getBottomStart().hashCode();
    }

    @Override // androidx.compose.foundation.shape.AbstractC2325a
    @NotNull
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public RoundedCornerShape mo8710c(@NotNull InterfaceC2326b topStart, @NotNull InterfaceC2326b topEnd, @NotNull InterfaceC2326b bottomEnd, @NotNull InterfaceC2326b bottomStart) {
        return new RoundedCornerShape(topStart, topEnd, bottomEnd, bottomStart);
    }

    @NotNull
    public String toString() {
        return "RoundedCornerShape(topStart = " + getTopStart() + ", topEnd = " + getTopEnd() + ", bottomEnd = " + getBottomEnd() + ", bottomStart = " + getBottomStart() + ')';
    }
}
