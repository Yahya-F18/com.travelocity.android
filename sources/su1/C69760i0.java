package su1;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.uh1;
import md0.wh1;
import org.jetbrains.annotations.NotNull;
import p275h1.AbstractC31158c;
import p607t1.C71326e;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import pc3.EnumC59867a;
import pc3.EnumC59869c;
import qr1.C62963h;
import s72.C68031g;
import s72.C68032h;

/* compiled from: CreditCardCtaIcon.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a!\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", IconElement.JSON_PROPERTY_ICON, "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/Modifier;Lcom/bex/graphqlmodels/egds/fragment/Icon;Landroidx/compose/runtime/a;II)V", "credit-card_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: su1.i0 */
/* loaded from: classes18.dex */
public final class C69760i0 {
    /* renamed from: c */
    public static final void m217830c(final Modifier modifier, @NotNull final Icon icon, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        EnumC59867a enumC59867aM213507b;
        EnumC59869c enumC59869cM213511b;
        Intrinsics.checkNotNullParameter(icon, "icon");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1248870442);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(icon) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1248870442, i16, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.common.CreditCardCtaIcon (CreditCardCtaIcon.kt:22)");
            }
            Integer numM195972m = C62963h.m195972m(icon.getToken(), "icon__", interfaceC3048aMo12172C, 48, 0);
            if (numM195972m != null) {
                int iIntValue = numM195972m.intValue();
                interfaceC3048aMo12172C.mo12271u(1834509960);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: su1.g0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C69760i0.m217831d((InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                Modifier modifierM241498f = C77028m.m241498f(modifier, false, (Function1) objMo12199O, 1, null);
                AbstractC31158c abstractC31158cM223049c = C71326e.m223049c(iIntValue, interfaceC3048aMo12172C, 0);
                uh1 size = icon.getSize();
                if (size == null || (enumC59867aM213507b = C68031g.m213507b(size)) == null) {
                    enumC59867aM213507b = EnumC59867a.f237977h;
                }
                EnumC59867a enumC59867a = enumC59867aM213507b;
                wh1 theme = icon.getTheme();
                if (theme == null || (enumC59869cM213511b = C68032h.m213511b(theme)) == null) {
                    enumC59869cM213511b = EnumC59869c.f237993d;
                }
                C18470y.m46501b(abstractC31158cM223049c, enumC59867a, modifierM241498f, icon.getDescription(), enumC59869cM213511b, interfaceC3048aMo12172C, 0, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: su1.h0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C69760i0.m217832e(modifier, icon, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d */
    public static final Unit m217831d(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241675z(semantics);
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final Unit m217832e(Modifier modifier, Icon icon, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m217830c(modifier, icon, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
