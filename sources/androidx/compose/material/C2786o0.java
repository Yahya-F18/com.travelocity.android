package androidx.compose.material;

import androidx.compose.animation.C1835r0;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.C53493s2;
import kotlin.C76914j;
import kotlin.InterfaceC53426d3;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: RadioButton.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J%\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0017¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\f\u0010\u0015R\u001a\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0016\u0010\u0015R\u001a\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0017\u0010\u0015\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0018"}, m122960d2 = {"Landroidx/compose/material/o0;", "Landroidx/compose/material/m2;", "Landroidx/compose/ui/graphics/Color;", "selectedColor", "unselectedColor", "disabledColor", "<init>", "(JJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "enabled", "selected", "Ln0/d3;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(ZZLandroidx/compose/runtime/a;I)Ln0/d3;", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "J", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "material_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.material.o0 */
/* loaded from: classes.dex */
public final class C2786o0 implements InterfaceC2778m2 {

    /* renamed from: a, reason: from kotlin metadata */
    public final long selectedColor;

    /* renamed from: b, reason: from kotlin metadata */
    public final long unselectedColor;

    /* renamed from: c, reason: from kotlin metadata */
    public final long disabledColor;

    public /* synthetic */ C2786o0(long j14, long j15, long j16, DefaultConstructorMarker defaultConstructorMarker) {
        this(j14, j15, j16);
    }

    @Override // androidx.compose.material.InterfaceC2778m2
    @NotNull
    /* renamed from: a */
    public InterfaceC53426d3<Color> mo11016a(boolean z14, boolean z15, InterfaceC3048a interfaceC3048a, int i14) {
        InterfaceC3048a interfaceC3048a2;
        InterfaceC53426d3<Color> interfaceC53426d3M167631r;
        interfaceC3048a.mo12271u(1243421834);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1243421834, i14, -1, "androidx.compose.material.DefaultRadioButtonColors.radioColor (RadioButton.kt:186)");
        }
        long j14 = !z14 ? this.disabledColor : !z15 ? this.unselectedColor : this.selectedColor;
        if (z14) {
            interfaceC3048a.mo12271u(1872507307);
            interfaceC3048a2 = interfaceC3048a;
            interfaceC53426d3M167631r = C1835r0.m6486b(j14, C76914j.m240974n(100, 0, null, 6, null), null, null, interfaceC3048a2, 48, 12);
            interfaceC3048a2.mo12262r();
        } else {
            interfaceC3048a2 = interfaceC3048a;
            interfaceC3048a2.mo12271u(1872610010);
            interfaceC53426d3M167631r = C53493s2.m167631r(Color.m13116j(j14), interfaceC3048a2, 0);
            interfaceC3048a2.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a2.mo12262r();
        return interfaceC53426d3M167631r;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || C2786o0.class != other.getClass()) {
            return false;
        }
        C2786o0 c2786o0 = (C2786o0) other;
        return Color.m13122p(this.selectedColor, c2786o0.selectedColor) && Color.m13122p(this.unselectedColor, c2786o0.unselectedColor) && Color.m13122p(this.disabledColor, c2786o0.disabledColor);
    }

    public int hashCode() {
        return (((Color.m13128v(this.selectedColor) * 31) + Color.m13128v(this.unselectedColor)) * 31) + Color.m13128v(this.disabledColor);
    }

    public C2786o0(long j14, long j15, long j16) {
        this.selectedColor = j14;
        this.unselectedColor = j15;
        this.disabledColor = j16;
    }
}
