package androidx.compose.material;

import androidx.compose.p019ui.graphics.Color;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.C53493s2;
import kotlin.InterfaceC53426d3;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: Button.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0017¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0017¢\u0006\u0004\b\u000e\u0010\rJ\u001a\u0010\u0011\u001a\u00020\t2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\f\u0010\u0016R\u001a\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u000e\u0010\u0016R\u001a\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0017\u0010\u0016R\u001a\u0010\u0006\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0018\u0010\u0016\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0019"}, m122960d2 = {"Landroidx/compose/material/i0;", "Landroidx/compose/material/o;", "Landroidx/compose/ui/graphics/Color;", "backgroundColor", "contentColor", "disabledBackgroundColor", "disabledContentColor", "<init>", "(JJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "enabled", "Ln0/d3;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(ZLandroidx/compose/runtime/a;I)Ln0/d3;", "b", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "J", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "material_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.material.i0 */
/* loaded from: classes.dex */
public final class C2751i0 implements InterfaceC2785o {

    /* renamed from: a, reason: from kotlin metadata */
    public final long backgroundColor;

    /* renamed from: b, reason: from kotlin metadata */
    public final long contentColor;

    /* renamed from: c, reason: from kotlin metadata */
    public final long disabledBackgroundColor;

    /* renamed from: d, reason: from kotlin metadata */
    public final long disabledContentColor;

    public /* synthetic */ C2751i0(long j14, long j15, long j16, long j17, DefaultConstructorMarker defaultConstructorMarker) {
        this(j14, j15, j16, j17);
    }

    @Override // androidx.compose.material.InterfaceC2785o
    @NotNull
    /* renamed from: a */
    public InterfaceC53426d3<Color> mo10869a(boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-655254499);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-655254499, i14, -1, "androidx.compose.material.DefaultButtonColors.backgroundColor (Button.kt:587)");
        }
        InterfaceC53426d3<Color> interfaceC53426d3M167631r = C53493s2.m167631r(Color.m13116j(z14 ? this.backgroundColor : this.disabledBackgroundColor), interfaceC3048a, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC53426d3M167631r;
    }

    @Override // androidx.compose.material.InterfaceC2785o
    @NotNull
    /* renamed from: b */
    public InterfaceC53426d3<Color> mo10870b(boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-2133647540);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-2133647540, i14, -1, "androidx.compose.material.DefaultButtonColors.contentColor (Button.kt:592)");
        }
        InterfaceC53426d3<Color> interfaceC53426d3M167631r = C53493s2.m167631r(Color.m13116j(z14 ? this.contentColor : this.disabledContentColor), interfaceC3048a, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC53426d3M167631r;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || C2751i0.class != other.getClass()) {
            return false;
        }
        C2751i0 c2751i0 = (C2751i0) other;
        return Color.m13122p(this.backgroundColor, c2751i0.backgroundColor) && Color.m13122p(this.contentColor, c2751i0.contentColor) && Color.m13122p(this.disabledBackgroundColor, c2751i0.disabledBackgroundColor) && Color.m13122p(this.disabledContentColor, c2751i0.disabledContentColor);
    }

    public int hashCode() {
        return (((((Color.m13128v(this.backgroundColor) * 31) + Color.m13128v(this.contentColor)) * 31) + Color.m13128v(this.disabledBackgroundColor)) * 31) + Color.m13128v(this.disabledContentColor);
    }

    public C2751i0(long j14, long j15, long j16, long j17) {
        this.backgroundColor = j14;
        this.contentColor = j15;
        this.disabledBackgroundColor = j16;
        this.disabledContentColor = j17;
    }
}
