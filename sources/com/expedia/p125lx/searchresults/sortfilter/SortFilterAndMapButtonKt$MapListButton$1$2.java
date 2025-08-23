package com.expedia.p125lx.searchresults.sortfilter;

import android.content.res.Resources;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.material.C2711a4;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.androidcommon.mojo.utils.MojoUtilsKt;
import com.expedia.p125lx.C16007R;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import kotlin.FontWeight;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p607t1.C71330i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import pc3.EnumC59867a;
import qr1.C62963h;

/* compiled from: SortFilterAndMapButton.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class SortFilterAndMapButtonKt$MapListButton$1$2 implements Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> {
    final /* synthetic */ String $contentDesc;
    final /* synthetic */ boolean $isSinglePill;

    public SortFilterAndMapButtonKt$MapListButton$1$2(boolean z14, String str) {
        this.$isSinglePill = z14;
        this.$contentDesc = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(String str, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        if (str == null) {
            str = "";
        }
        C77035t.m241632d0(semantics, str);
        return Unit.f159932a;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2035o1 interfaceC2035o1, InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
        invoke(interfaceC2035o1, interfaceC3048a, num.intValue());
        return Unit.f159932a;
    }

    public final void invoke(InterfaceC2035o1 Button, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(Button, "$this$Button");
        if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
            interfaceC3048a.mo12256p();
            return;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(28226460, i14, -1, "com.expedia.lx.searchresults.sortfilter.MapListButton.<anonymous>.<anonymous> (SortFilterAndMapButton.kt:167)");
        }
        Integer numM195972m = C62963h.m195972m(!this.$isSinglePill ? "icon__map" : "icon__view_list", null, interfaceC3048a, 0, 1);
        int iIntValue = numM195972m != null ? numM195972m.intValue() : 0;
        EnumC59867a enumC59867a = EnumC59867a.f237976g;
        C18516a c18516a = C18516a.f60310a;
        int i15 = C18516a.f60311b;
        C18470y.m46503d(iIntValue, enumC59867a, null, null, c18516a.m47865r2(interfaceC3048a, i15), interfaceC3048a, 48, 12);
        Modifier.Companion companion = Modifier.INSTANCE;
        C2049t1.m7612a(C2043r1.m7587v(companion, C18518c.f60317a.m48112A5(interfaceC3048a, C18518c.f60318b)), interfaceC3048a, 0);
        String strM223057b = C71330i.m223057b(!this.$isSinglePill ? C16007R.string.lx_map_button_label : C16007R.string.lx_list_button_label, interfaceC3048a, 0);
        long jM47891s2 = c18516a.m47891s2(interfaceC3048a, i15);
        FontWeight fontWeightM31077c = FontWeight.INSTANCE.m31077c();
        long resolvedFontSize = MojoUtilsKt.getResolvedFontSize(C18515R.dimen.font__size__300, interfaceC3048a, 0);
        interfaceC3048a.mo12271u(-152972065);
        boolean zMo12268t = interfaceC3048a.mo12268t(this.$contentDesc);
        final String str = this.$contentDesc;
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new Function1() { // from class: com.expedia.lx.searchresults.sortfilter.j
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return SortFilterAndMapButtonKt$MapListButton$1$2.invoke$lambda$1$lambda$0(str, (InterfaceC77038w) obj);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12262r();
        C2711a4.m10603b(strM223057b, C77028m.m241498f(companion, false, (Function1) objMo12199O, 1, null), jM47891s2, resolvedFontSize, null, fontWeightM31077c, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC3048a, 196608, 0, 131024);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
    }
}
