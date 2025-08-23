package ge2;

import android.content.res.Resources;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.C3343t0;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cd2.AbstractC7918j1;
import cd3.AbstractC7990d;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.PropertySearchCriteriaInput;
import org.jetbrains.annotations.NotNull;
import p396l2.C42769r;
import p658v0.C76975c;
import za3.C87004d;

/* compiled from: LodgingPropertyCompare.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u001aL\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042!\u0010\n\u001a\u001d\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u0006H\u0007¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lge2/c0;", "compareViewModel", "Lmd0/w23;", "searchCriteriaInput", "", "isLoggedIn", "Lkotlin/Function1;", "Lcd2/j1;", "Lkotlin/ParameterName;", "name", "interaction", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lge2/c0;Lmd0/w23;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ge2.f0 */
/* loaded from: classes19.dex */
public final class C29736f0 {

    /* compiled from: LodgingPropertyCompare.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ge2.f0$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C29729c0 f110964d;

        /* renamed from: e */
        public final /* synthetic */ boolean f110965e;

        /* renamed from: f */
        public final /* synthetic */ Function1<AbstractC7918j1, Unit> f110966f;

        /* renamed from: g */
        public final /* synthetic */ PropertySearchCriteriaInput f110967g;

        /* JADX WARN: Multi-variable type inference failed */
        public a(C29729c0 c29729c0, boolean z14, Function1<? super AbstractC7918j1, Unit> function1, PropertySearchCriteriaInput propertySearchCriteriaInput) {
            this.f110964d = c29729c0;
            this.f110965e = z14;
            this.f110966f = function1;
            this.f110967g = propertySearchCriteriaInput;
        }

        /* renamed from: a */
        public final void m88701a(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1403817731, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.propertycompare.LodgingPropertyCompare.<anonymous>.<anonymous> (LodgingPropertyCompare.kt:41)");
            }
            C29758q0.m88712k(this.f110964d, this.f110965e, this.f110966f, this.f110967g, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m88701a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: c */
    public static final void m88698c(@NotNull final C29729c0 compareViewModel, final PropertySearchCriteriaInput propertySearchCriteriaInput, final boolean z14, @NotNull final Function1<? super AbstractC7918j1, Unit> interaction, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(compareViewModel, "compareViewModel");
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1491138661);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(compareViewModel) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(propertySearchCriteriaInput) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interaction) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1491138661, i15, -1, "com.eg.shareduicomponents.lodging.propertyListing.propertycompare.LodgingPropertyCompare (LodgingPropertyCompare.kt:24)");
            }
            interfaceC3048aMo12172C.mo12271u(1598772652);
            if (compareViewModel.m88648G3().isEmpty() || !compareViewModel.getIsSwipeReveal()) {
                interaction.invoke(new AbstractC7918j1.h(AbstractC7918j1.i.f40602d, null, 2, null));
            } else {
                AbstractC7990d.c cVar = new AbstractC7990d.c(false, C29761s.f111034a.m88781a());
                Modifier modifierM6777c = C1882e.m6777c(Modifier.INSTANCE, C18516a.f60310a.m47200Rn(interfaceC3048aMo12172C, C18516a.f60311b), C2329e.m8720d(C18518c.f60317a.m48294X3(interfaceC3048aMo12172C, C18518c.f60318b)));
                interfaceC3048aMo12172C.mo12271u(-1970595430);
                boolean z15 = (i15 & 14) == 4;
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (z15 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: ge2.d0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C29736f0.m88699d(compareViewModel, (InterfaceC3348w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C87004d.m273025f(FocusableKt.m6657c(C3343t0.m14150a(modifierM6777c, (Function1) objMo12199O), false, null, 3, null), cVar, C76975c.m241308e(1403817731, true, new a(compareViewModel, z14, interaction, propertySearchCriteriaInput), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, (AbstractC7990d.c.f41033d << 3) | 384, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ge2.e0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C29736f0.m88700e(compareViewModel, propertySearchCriteriaInput, z14, interaction, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d */
    public static final Unit m88699d(C29729c0 c29729c0, InterfaceC3348w it) {
        Intrinsics.checkNotNullParameter(it, "it");
        c29729c0.m88677j4(C42769r.m134845f(it.mo14052b()));
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final Unit m88700e(C29729c0 c29729c0, PropertySearchCriteriaInput propertySearchCriteriaInput, boolean z14, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m88698c(c29729c0, propertySearchCriteriaInput, z14, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
