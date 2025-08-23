package xv1;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.C18376R;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18518c;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.GraphQLPairInput;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p307i2.C33519j;
import p607t1.C71327f;
import p659v1.C77024i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p699wb.SharedUIAndroid_VoiceOfTheCustomerQuery;
import re.VoiceOfTheCustomerResponse;
import rz2.C66892f0;
import uz2.AbstractC76863d;
import uz2.EnumC76865f;
import vz2.AbstractC78634e;
import wz2.EnumC81214a;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;

/* compiled from: VoiceOfTheCustomer.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a7\u0010\b\u001a\u00020\u00062\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0007¢\u0006\u0004\b\b\u0010\t\u001aC\u0010\u0014\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\u00052\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ln0/d3;", "Luz2/d;", "Lwb/f1$b;", "state", "Lkotlin/Function1;", "", "", "urlHandler", "d", "(Ln0/d3;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "surveyContext", "", "Lmd0/df1;", "additionalParams", "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "Lvz2/e;", "batching", "h", "(Ljava/lang/String;Ljava/util/List;Lwz2/a;Luz2/f;Lvz2/e;)V", "customer_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: xv1.g */
/* loaded from: classes18.dex */
public final class C84036g {
    /* renamed from: d */
    public static final void m264398d(@NotNull final InterfaceC53426d3<? extends AbstractC76863d<SharedUIAndroid_VoiceOfTheCustomerQuery.Data>> state, @NotNull final Function1<? super String, Unit> urlHandler, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        SharedUIAndroid_VoiceOfTheCustomerQuery.VoiceOfTheCustomerOptional voiceOfTheCustomerOptional;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(urlHandler, "urlHandler");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1718046214);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(state) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(urlHandler) ? 32 : 16;
        }
        int i16 = i15;
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1718046214, i16, -1, "com.eg.shareduicomponents.customer.voiceofthecustomer.VoiceOfTheCustomer (VoiceOfTheCustomer.kt:43)");
            }
            SharedUIAndroid_VoiceOfTheCustomerQuery.Data dataMo240752a = state.getValue().mo240752a();
            final VoiceOfTheCustomerResponse voiceOfTheCustomerResponse = (dataMo240752a == null || (voiceOfTheCustomerOptional = dataMo240752a.getVoiceOfTheCustomerOptional()) == null) ? null : voiceOfTheCustomerOptional.getVoiceOfTheCustomerResponse();
            if (!(state.getValue() instanceof AbstractC76863d.Success) || voiceOfTheCustomerResponse == null) {
                interfaceC3048a2 = interfaceC3048aMo12172C;
            } else {
                Modifier.Companion companion = Modifier.INSTANCE;
                C18518c c18518c = C18518c.f60317a;
                int i17 = C18518c.f60318b;
                Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(C1998d1.m7352o(companion, 0.0f, c18518c.m48112A5(interfaceC3048aMo12172C, i17), 0.0f, 0.0f, 13, null), 0.0f, 1, null), "VoiceOfTheCustomer");
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12804g(), interfaceC3048aMo12172C, 48);
                int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
                InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
                if (interfaceC3048aMo12172C.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048aMo12172C.mo12250n();
                if (interfaceC3048aMo12172C.getInserting()) {
                    interfaceC3048aMo12172C.mo12213V(function0M14357a);
                } else {
                    interfaceC3048aMo12172C.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
                C2044s c2044s = C2044s.f10280a;
                C18465v0.m46468a(voiceOfTheCustomerResponse.getLabel(), new AbstractC52073a.b(EnumC52076d.f208150g, null, C33519j.INSTANCE.m99525a(), null, 10, null), C3519q2.m15206a(companion, "VoiceOfTheCustomer_Label"), 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.b.f208126f << 3) | 384, 56);
                Modifier modifierM15206a2 = C3519q2.m15206a(C1998d1.m7352o(companion, 0.0f, c18518c.m48112A5(interfaceC3048aMo12172C, i17), 0.0f, c18518c.m48120B5(interfaceC3048aMo12172C, i17), 5, null), "VoiceOfTheCustomer_Button");
                interfaceC3048aMo12172C.mo12271u(-1066140886);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(voiceOfTheCustomerResponse);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: xv1.d
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C84036g.m264399e(voiceOfTheCustomerResponse, (InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                Modifier modifierM241498f = C77028m.m241498f(modifierM15206a2, false, (Function1) objMo12199O, 1, null);
                EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(new AbstractC82441k.Secondary(EnumC82438h.f340253g), null, voiceOfTheCustomerResponse.getDisplayAction(), false, false, false, null, 122, null);
                interfaceC3048aMo12172C.mo12271u(-1066129585);
                boolean zMo12203Q2 = ((i16 & 112) == 32) | interfaceC3048aMo12172C.mo12203Q(voiceOfTheCustomerResponse);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: xv1.e
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C84036g.m264400f(urlHandler, voiceOfTheCustomerResponse);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O2, modifierM241498f, null, interfaceC3048aMo12172C, 0, 8);
                interfaceC3048a2 = interfaceC3048aMo12172C;
                C2049t1.m7612a(C2043r1.m7574i(companion, C71327f.m223050a(C18376R.dimen.sizing__11x, interfaceC3048a2, 0)), interfaceC3048a2, 0);
                interfaceC3048a2.mo12244l();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xv1.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C84036g.m264401g(state, urlHandler, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: e */
    public static final Unit m264399e(VoiceOfTheCustomerResponse voiceOfTheCustomerResponse, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, voiceOfTheCustomerResponse.getAccessibilityMessage());
        C77035t.m241654o0(semantics, C77024i.INSTANCE.m241445a());
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final Unit m264400f(Function1 function1, VoiceOfTheCustomerResponse voiceOfTheCustomerResponse) {
        function1.invoke(voiceOfTheCustomerResponse.getRelativeURI().getHttpURI().getValue());
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m264401g(InterfaceC53426d3 interfaceC53426d3, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m264398d(interfaceC53426d3, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final void m264402h(String str, @NotNull List<GraphQLPairInput> additionalParams, @NotNull EnumC81214a cacheStrategy, @NotNull EnumC76865f fetchStrategy, @NotNull AbstractC78634e batching) {
        Intrinsics.checkNotNullParameter(additionalParams, "additionalParams");
        Intrinsics.checkNotNullParameter(cacheStrategy, "cacheStrategy");
        Intrinsics.checkNotNullParameter(fetchStrategy, "fetchStrategy");
        Intrinsics.checkNotNullParameter(batching, "batching");
        ContextInput contextInput = C66892f0.m209689n().contextInput();
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        C66892f0.m209688m(batching, false, false, 6, null).mo241L2(new SharedUIAndroid_VoiceOfTheCustomerQuery(contextInput, companion.m146518b(str), companion.m146519c(additionalParams)), cacheStrategy, fetchStrategy, true);
    }

    /* renamed from: i */
    public static /* synthetic */ void m264403i(String str, List list, EnumC81214a enumC81214a, EnumC76865f enumC76865f, AbstractC78634e abstractC78634e, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            enumC81214a = EnumC81214a.f335356f;
        }
        if ((i14 & 8) != 0) {
            enumC76865f = EnumC76865f.f311913e;
        }
        if ((i14 & 16) != 0) {
            abstractC78634e = AbstractC78634e.b.f322201b;
        }
        m264402h(str, list, enumC81214a, enumC76865f, abstractC78634e);
    }
}
