package com.expedia.cars.components;

import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.lazy.C2080b;
import androidx.compose.foundation.lazy.InterfaceC2082c;
import androidx.compose.foundation.lazy.InterfaceC2252x;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.cars.search.CarSearchResultsEvent;
import com.expedia.cars.search.ShoppingCriteriaUpdateType;
import com.expedia.cars.utils.SortAndFilterTags;
import com.expediagroup.egds.components.core.composables.C18439k0;
import com.expediagroup.egds.tokens.C18518c;
import java.util.List;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.SelectedValueInput;
import org.jetbrains.annotations.NotNull;
import p579rl.C65668f;
import p658v0.C76975c;
import tl.CarAnalytics;
import zc3.AbstractC87105b;

/* compiled from: AppliedFilters.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a1\u0010\u0007\u001a\u00020\u00052\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"", "Lrl/f$c;", "appliedFilters", "Lkotlin/Function1;", "Lcom/expedia/cars/search/CarSearchResultsEvent$UpdateSelection;", "", "onClick", SortAndFilterTags.APPLIED_FILTERS, "(Ljava/util/List;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "cars_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class AppliedFiltersKt {
    public static final void AppliedFilters(@NotNull final List<C65668f.AppliedSortAndFilter> appliedFilters, @NotNull final Function1<? super CarSearchResultsEvent.UpdateSelection, Unit> onClick, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(appliedFilters, "appliedFilters");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1107913277);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(appliedFilters) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onClick) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1107913277, i15, -1, "com.expedia.cars.components.AppliedFilters (AppliedFilters.kt:23)");
            }
            C2008g.f fVarM7434o = C2008g.f10113a.m7434o(C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b));
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, SortAndFilterTags.APPLIED_FILTERS);
            interfaceC3048aMo12172C.mo12271u(-925005602);
            boolean zMo12203Q = ((i15 & 112) == 32) | interfaceC3048aMo12172C.mo12203Q(appliedFilters);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.cars.components.f
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return AppliedFiltersKt.AppliedFilters$lambda$3$lambda$2(appliedFilters, onClick, (InterfaceC2252x) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C2080b.m7740b(modifierM15206a, null, null, false, fVarM7434o, null, null, false, (Function1) objMo12199O, interfaceC3048aMo12172C, 6, 238);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.cars.components.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AppliedFiltersKt.AppliedFilters$lambda$4(appliedFilters, onClick, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppliedFilters$lambda$3$lambda$2(final List list, final Function1 function1, InterfaceC2252x LazyRow) {
        Intrinsics.checkNotNullParameter(LazyRow, "$this$LazyRow");
        final C13200x1b55d8f7 c13200x1b55d8f7 = new Function1() { // from class: com.expedia.cars.components.AppliedFiltersKt$AppliedFilters$lambda$3$lambda$2$$inlined$items$default$1
            @Override // kotlin.jvm.functions.Function1
            public final Void invoke(C65668f.AppliedSortAndFilter appliedSortAndFilter) {
                return null;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke((C65668f.AppliedSortAndFilter) obj);
            }
        };
        LazyRow.mo7967j(list.size(), null, new Function1<Integer, Object>() { // from class: com.expedia.cars.components.AppliedFiltersKt$AppliedFilters$lambda$3$lambda$2$$inlined$items$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int i14) {
                return c13200x1b55d8f7.invoke(list.get(i14));
            }
        }, C76975c.m241306c(-632812321, true, new Function4<InterfaceC2082c, Integer, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.cars.components.AppliedFiltersKt$AppliedFilters$lambda$3$lambda$2$$inlined$items$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(4);
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
                invoke(interfaceC2082c, num.intValue(), interfaceC3048a, num2.intValue());
                return Unit.f159932a;
            }

            public final void invoke(@NotNull InterfaceC2082c interfaceC2082c, int i14, InterfaceC3048a interfaceC3048a, int i15) {
                int i16;
                if ((i15 & 6) == 0) {
                    i16 = i15 | (interfaceC3048a.mo12268t(interfaceC2082c) ? 4 : 2);
                } else {
                    i16 = i15;
                }
                if ((i15 & 48) == 0) {
                    i16 |= interfaceC3048a.mo12283y(i14) ? 32 : 16;
                }
                if ((i16 & 147) == 146 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-632812321, i16, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:152)");
                }
                final C65668f.AppliedSortAndFilter appliedSortAndFilter = (C65668f.AppliedSortAndFilter) list.get(i14);
                interfaceC3048a.mo12271u(-1367234610);
                String text = appliedSortAndFilter.getText();
                AbstractC87105b.a aVar = AbstractC87105b.a.f360154b;
                interfaceC3048a.mo12271u(-736835344);
                boolean zMo12268t = interfaceC3048a.mo12268t(function1) | interfaceC3048a.mo12203Q(appliedSortAndFilter);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    final Function1 function12 = function1;
                    objMo12199O = new Function0<Unit>() { // from class: com.expedia.cars.components.AppliedFiltersKt$AppliedFilters$1$1$1$1$1
                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.f159932a;
                        }

                        /* renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            function12.invoke(new CarSearchResultsEvent.UpdateSelection(new SelectedValueInput(appliedSortAndFilter.getId(), appliedSortAndFilter.getValue()), null, ShoppingCriteriaUpdateType.REMOVED, new CarAnalytics("", appliedSortAndFilter.getAnalytics().getClientSideAnalytics().getLinkName(), appliedSortAndFilter.getAnalytics().getClientSideAnalytics().getReferrerId()), 2, null));
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                C18439k0.m46044c(text, true, null, null, aVar, true, null, false, null, (Function0) objMo12199O, interfaceC3048a, 221232, 460);
                interfaceC3048a.mo12262r();
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppliedFilters$lambda$4(List list, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        AppliedFilters(list, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
