package mc2;

import androidx.compose.foundation.text.C2644v;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import ke.ClientSideAnalytics;
import kotlin.C53512x1;
import kotlin.C75356c;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p166d2.C21173r;
import q10.EGDSOpenTravelerSelectorActionFragment;
import q10.EgdsSearchFormTravelersField;
import rz2.C66903q;
import s72.C68042r;
import sb3.EnumC68191p;
import sb3.IconData;
import tz2.C74592x;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import zg2.C87314t2;

/* compiled from: LodgingTravelerPicker.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a7\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Ln0/d3;", "Lq10/k1;", "state", "Lkotlin/Function0;", "", "onClick", "d", "(Landroidx/compose/ui/Modifier;Ln0/d3;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: mc2.p */
/* loaded from: classes19.dex */
public final class C46640p {
    /* renamed from: d */
    public static final void m146896d(Modifier modifier, @NotNull final InterfaceC53426d3<EgdsSearchFormTravelersField> state, @NotNull final Function0<Unit> onClick, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        String str;
        IconData iconData;
        String str2;
        boolean z14;
        InterfaceC3048a interfaceC3048a2;
        Boolean required;
        EgdsSearchFormTravelersField.RightIcon rightIcon;
        EgdsSearchFormTravelersField.LeftIcon leftIcon;
        EGDSOpenTravelerSelectorActionFragment.Analytics analytics;
        EgdsSearchFormTravelersField.Action action;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1125312863);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
            modifier2 = modifier;
        } else if ((i14 & 6) == 0) {
            modifier2 = modifier;
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier2) ? 4 : 2) | i14;
        } else {
            modifier2 = modifier;
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(state) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onClick) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (i17 != 0) {
                modifier2 = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1125312863, i16, -1, "com.eg.shareduicomponents.lodging.fields.travelers.LodgingTravelerPicker (LodgingTravelerPicker.kt:42)");
            }
            EgdsSearchFormTravelersField value = state.getValue();
            final InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            EGDSOpenTravelerSelectorActionFragment eGDSOpenTravelerSelectorActionFragment = (value == null || (action = value.getAction()) == null) ? null : action.getEGDSOpenTravelerSelectorActionFragment();
            final ClientSideAnalytics clientSideAnalytics = (eGDSOpenTravelerSelectorActionFragment == null || (analytics = eGDSOpenTravelerSelectorActionFragment.getAnalytics()) == null) ? null : analytics.getClientSideAnalytics();
            String travelSelectorLabel = value != null ? value.getTravelSelectorLabel() : null;
            if (travelSelectorLabel == null) {
                travelSelectorLabel = "";
            }
            EnumC68191p enumC68191p = EnumC68191p.f272825m;
            String value2 = value != null ? value.getValue() : null;
            String placeholder = value != null ? value.getPlaceholder() : null;
            String errorMessage = value != null ? value.getErrorMessage() : null;
            String str3 = errorMessage != null ? errorMessage : "";
            String instructions = value != null ? value.getInstructions() : null;
            Icon icon = (value == null || (leftIcon = value.getLeftIcon()) == null) ? null : leftIcon.getIcon();
            interfaceC3048aMo12172C.mo12271u(-484868232);
            IconData iconDataM274293e = icon == null ? null : C87314t2.m274293e(icon, interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12262r();
            Icon icon2 = (value == null || (rightIcon = value.getRightIcon()) == null) ? null : rightIcon.getIcon();
            interfaceC3048aMo12172C.mo12271u(-484866312);
            IconData iconDataM274293e2 = icon2 == null ? null : C87314t2.m274293e(icon2, interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12262r();
            if (value == null || !value.getReadOnly()) {
                str = str3;
                iconData = iconDataM274293e;
                str2 = value2;
                z14 = true;
            } else {
                str = str3;
                iconData = iconDataM274293e;
                str2 = value2;
                z14 = false;
            }
            boolean zBooleanValue = (value == null || (required = value.getRequired()) == null) ? false : required.booleanValue();
            boolean readOnly = value != null ? value.getReadOnly() : false;
            int iM62152a = C21173r.INSTANCE.m62152a();
            C2644v c2644vM10427a = C2644v.INSTANCE.m10427a();
            interfaceC3048aMo12172C.mo12271u(-484855789);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a) | interfaceC3048aMo12172C.mo12203Q(clientSideAnalytics) | ((i16 & 896) == 256);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: mc2.m
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C46640p.m146897e(interfaceC74590vM234673a, clientSideAnalytics, onClick);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            Function0 function0 = (Function0) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-484852753);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: mc2.n
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C46640p.m146898f((String) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            int i18 = ((i16 << 3) & 112) | 384;
            int i19 = IconData.f272847d;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C75356c.m236281d(travelSelectorLabel, modifier2, enumC68191p, str2, placeholder, str, instructions, iconData, iconDataM274293e2, z14, zBooleanValue, readOnly, iM62152a, c2644vM10427a, null, null, function0, (Function1) objMo12199O2, interfaceC3048a2, i18 | (i19 << 21) | (i19 << 24), 12807552, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        final Modifier modifier3 = modifier2;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: mc2.o
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C46640p.m146899g(modifier3, state, onClick, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: e */
    public static final Unit m146897e(InterfaceC74590v interfaceC74590v, ClientSideAnalytics clientSideAnalytics, Function0 function0) {
        C68042r.m213549l(interfaceC74590v, clientSideAnalytics);
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final Unit m146898f(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m146899g(Modifier modifier, InterfaceC53426d3 interfaceC53426d3, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m146896d(modifier, interfaceC53426d3, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
