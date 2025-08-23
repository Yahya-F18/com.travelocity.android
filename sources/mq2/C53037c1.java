package mq2;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import c20.PackagesSearchFormQuery;
import e20.PackagesSearchFormFragment;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import lq2.InterfaceC45078k;
import ma.AbstractC46506w0;
import md0.ak2;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import sp2.C69543b;
import uz2.AbstractC76863d;
import wo2.C80118j;

/* compiled from: PackagesSearchFromQueryInternal.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001ae\u0010\u000f\u001a\u00020\u000b2\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000b0\tH\u0001¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Ln0/d3;", "Luz2/d;", "Lc20/a$b;", "state", "Lma/w0;", "Lmd0/ak2;", "packageType", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function1;", "Le20/a;", "", "internalOnLoadedAction", "Llq2/k;", "publicAction", "b", "(Ln0/d3;Lma/w0;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "search-tools_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mq2.c1 */
/* loaded from: classes2.dex */
public final class C53037c1 {
    /* renamed from: b */
    public static final void m166569b(@NotNull final InterfaceC53426d3<? extends AbstractC76863d<PackagesSearchFormQuery.Data>> state, @NotNull final AbstractC46506w0<? extends ak2> packageType, Modifier modifier, @NotNull final Function1<? super PackagesSearchFormFragment, Unit> internalOnLoadedAction, @NotNull final Function1<? super InterfaceC45078k, Unit> publicAction, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        final Modifier modifier2;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(packageType, "packageType");
        Intrinsics.checkNotNullParameter(internalOnLoadedAction, "internalOnLoadedAction");
        Intrinsics.checkNotNullParameter(publicAction, "publicAction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1587715725);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(state) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(packageType) ? 32 : 16;
        }
        int i17 = i15 & 4;
        if (i17 != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(internalOnLoadedAction) ? 2048 : 1024;
        }
        if ((i15 & 16) != 0) {
            i16 |= 24576;
        } else if ((i14 & 24576) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(publicAction) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i16 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier2 = modifier;
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            Modifier modifier3 = modifier;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1587715725, i16, -1, "com.eg.shareduicomponents.searchtools.forms.packages.ui.PackagesSearchFormQueryInternal (PackagesSearchFromQueryInternal.kt:23)");
            }
            AbstractC76863d<PackagesSearchFormQuery.Data> value = state.getValue();
            if (value instanceof AbstractC76863d.Success) {
                PackagesSearchFormFragment packagesSearchFormFragment = ((PackagesSearchFormQuery.Data) ((AbstractC76863d.Success) value).mo240752a()).getSearchForm().getPackages().getPackagesSearchFormFragment();
                if (packagesSearchFormFragment != null) {
                    internalOnLoadedAction.invoke(packagesSearchFormFragment);
                }
            } else if (value instanceof AbstractC76863d.Loading) {
                C69543b.m217190b(modifier3, 3, false, interfaceC3048aMo12172C, ((i16 >> 6) & 14) | 48, 4);
            } else {
                if (!(value instanceof AbstractC76863d.Error)) {
                    throw new NoWhenBranchMatchedException();
                }
                publicAction.invoke(InterfaceC45078k.a.f181070a);
                internalOnLoadedAction.invoke(C80118j.f330975a.m253094m(packageType.m146515a()));
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier2 = modifier3;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: mq2.b1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C53037c1.m166570c(state, packageType, modifier2, internalOnLoadedAction, publicAction, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c */
    public static final Unit m166570c(InterfaceC53426d3 interfaceC53426d3, AbstractC46506w0 abstractC46506w0, Modifier modifier, Function1 function1, Function1 function12, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m166569b(interfaceC53426d3, abstractC46506w0, modifier, function1, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
