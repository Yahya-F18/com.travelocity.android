package no2;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import mo2.InterfaceC52671d;
import org.jetbrains.annotations.NotNull;
import q00.ActivitySearchFormQuery;
import s00.ActivitySearchFormFragment;
import sp2.C69543b;
import uz2.AbstractC76863d;
import wo2.C80109a;

/* compiled from: ActivitySearchFormQueryInternal.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aU\u0010\f\u001a\u00020\b2\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\b0\u0006H\u0001¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Ln0/d3;", "Luz2/d;", "Lq00/a$c;", "state", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function1;", "Ls00/a;", "", "internalOnLoadedAction", "Lmo2/d;", "publicAction", "b", "(Ln0/d3;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "search-tools_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: no2.d0 */
/* loaded from: classes2.dex */
public final class C55760d0 {
    /* renamed from: b */
    public static final void m173969b(@NotNull final InterfaceC53426d3<? extends AbstractC76863d<ActivitySearchFormQuery.Data>> state, Modifier modifier, @NotNull final Function1<? super ActivitySearchFormFragment, Unit> internalOnLoadedAction, @NotNull final Function1<? super InterfaceC52671d, Unit> publicAction, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        final Modifier modifier2;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(internalOnLoadedAction, "internalOnLoadedAction");
        Intrinsics.checkNotNullParameter(publicAction, "publicAction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-218517843);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(state) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(internalOnLoadedAction) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(publicAction) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier2 = modifier;
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            Modifier modifier3 = modifier;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-218517843, i16, -1, "com.eg.shareduicomponents.searchtools.forms.activity.ui.ActivitySearchFormQueryInternal (ActivitySearchFormQueryInternal.kt:20)");
            }
            AbstractC76863d<ActivitySearchFormQuery.Data> value = state.getValue();
            if (value instanceof AbstractC76863d.Success) {
                ActivitySearchFormFragment activitySearchFormFragment = ((ActivitySearchFormQuery.Data) ((AbstractC76863d.Success) value).mo240752a()).getSearchForm().getActivity().getActivitySearchFormFragment();
                if (activitySearchFormFragment != null) {
                    internalOnLoadedAction.invoke(activitySearchFormFragment);
                }
            } else if (value instanceof AbstractC76863d.Loading) {
                C69543b.m217190b(modifier3, 3, false, interfaceC3048aMo12172C, ((i16 >> 3) & 14) | 48, 4);
            } else {
                if (!(value instanceof AbstractC76863d.Error)) {
                    throw new NoWhenBranchMatchedException();
                }
                publicAction.invoke(InterfaceC52671d.a.f210809a);
                internalOnLoadedAction.invoke(C80109a.f330948a.m253000a());
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier2 = modifier3;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: no2.c0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C55760d0.m173970c(state, modifier2, internalOnLoadedAction, publicAction, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c */
    public static final Unit m173970c(InterfaceC53426d3 interfaceC53426d3, Modifier modifier, Function1 function1, Function1 function12, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m173969b(interfaceC53426d3, modifier, function1, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
