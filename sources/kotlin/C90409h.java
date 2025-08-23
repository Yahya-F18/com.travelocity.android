package kotlin;

import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18518c;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import pc3.EnumC59867a;

/* compiled from: CloseIcon.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a\u001d\u0010\u0003\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"Lkotlin/Function0;", "", "dismiss", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "fast-track_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: h22.h, reason: from Kotlin metadata and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C90409h {
    /* renamed from: c */
    public static final void m93165c(@NotNull final Function0<Unit> dismiss, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(dismiss, "dismiss");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1315112888);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(dismiss) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1315112888, i15, -1, "com.eg.shareduicomponents.fastTrack.ui.views.common.CloseIcon (CloseIcon.kt:16)");
            }
            int i16 = i15;
            int i17 = C18515R.drawable.icon__close;
            EnumC59867a enumC59867a = EnumC59867a.f237975f;
            int i18 = C18515R.color.card__icon__fill_color;
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i19 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(C2043r1.m7557A(companion, c18518c.m48279V4(interfaceC3048aMo12172C, i19)), 0.0f, c18518c.m48112A5(interfaceC3048aMo12172C, i19), 0.0f, 0.0f, 13, null);
            interfaceC3048aMo12172C.mo12271u(2104291702);
            boolean z14 = (i16 & 14) == 4;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: h22.f
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C90409h.m93166d(dismiss);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18470y.m46500a(i17, enumC59867a, C3519q2.m15206a(C2258n.m8471d(modifierM7352o, false, null, null, (Function0) objMo12199O, 7, null), "CLOSE_ICON"), null, Integer.valueOf(i18), interfaceC3048aMo12172C, 48, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: h22.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C90409h.m93167e(dismiss, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d */
    public static final Unit m93166d(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final Unit m93167e(Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m93165c(function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
