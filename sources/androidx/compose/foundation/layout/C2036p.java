package androidx.compose.foundation.layout;

import androidx.compose.foundation.layout.C2008g;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42753b;
import p396l2.C42754c;

/* compiled from: Column.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a7\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\tH\u0000¢\u0006\u0004\b\u000f\u0010\u0010\" \u0010\u0016\u001a\u00020\u00048\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010\u0011\u0012\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0017"}, m122960d2 = {"Landroidx/compose/foundation/layout/g$m;", "verticalArrangement", "Landroidx/compose/ui/c$b;", "horizontalAlignment", "Landroidx/compose/ui/layout/k0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/layout/g$m;Landroidx/compose/ui/c$b;Landroidx/compose/runtime/a;I)Landroidx/compose/ui/layout/k0;", "", "isPrioritizing", "", "mainAxisMin", "crossAxisMin", "mainAxisMax", "crossAxisMax", "Ll2/b;", "b", "(ZIIII)J", "Landroidx/compose/ui/layout/k0;", "getDefaultColumnMeasurePolicy", "()Landroidx/compose/ui/layout/k0;", "getDefaultColumnMeasurePolicy$annotations", "()V", "DefaultColumnMeasurePolicy", "foundation-layout_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.layout.p */
/* loaded from: classes.dex */
public final class C2036p {

    /* renamed from: a */
    @NotNull
    public static final InterfaceC3321k0 f10233a = new ColumnMeasurePolicy(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k());

    @PublishedApi
    @NotNull
    /* renamed from: a */
    public static final InterfaceC3321k0 m7539a(@NotNull C2008g.m mVar, @NotNull InterfaceC3070c.b bVar, InterfaceC3048a interfaceC3048a, int i14) {
        InterfaceC3321k0 interfaceC3321k0;
        if (C3049b.m12463J()) {
            C3049b.m12472S(1089876336, i14, -1, "androidx.compose.foundation.layout.columnMeasurePolicy (Column.kt:106)");
        }
        if (Intrinsics.m123810e(mVar, C2008g.f10113a.m7427h()) && Intrinsics.m123810e(bVar, InterfaceC3070c.INSTANCE.m12808k())) {
            interfaceC3048a.mo12271u(345962472);
            interfaceC3048a.mo12262r();
            interfaceC3321k0 = f10233a;
        } else {
            interfaceC3048a.mo12271u(346016319);
            boolean z14 = ((((i14 & 14) ^ 6) > 4 && interfaceC3048a.mo12268t(mVar)) || (i14 & 6) == 4) | ((((i14 & 112) ^ 48) > 32 && interfaceC3048a.mo12268t(bVar)) || (i14 & 48) == 32);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new ColumnMeasurePolicy(mVar, bVar);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3321k0 = (ColumnMeasurePolicy) objMo12199O;
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return interfaceC3321k0;
    }

    /* renamed from: b */
    public static final long m7540b(boolean z14, int i14, int i15, int i16, int i17) {
        return !z14 ? C42754c.m134739a(i15, i17, i14, i16) : C42753b.INSTANCE.m134734a(i15, i17, i14, i16);
    }
}
