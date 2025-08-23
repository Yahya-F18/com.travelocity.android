package com.expedia.bookings.androidcommon.filters.widget;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.filters.viewmodel.FilterAnalytics;
import com.expedia.bookings.androidcommon.filters.viewmodel.MultiSelectFilterViewModel;
import com.expedia.bookings.androidcommon.filters.viewmodel.Option;
import com.expediagroup.egds.components.core.composables.C18446o;
import com.expediagroup.egds.components.core.composables.C18462u;
import java.util.ArrayList;
import java.util.List;
import jc3.C36494c;
import jc3.EGDSCheckboxComposableAttributes;
import kotlin.C53512x1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p607t1.C71330i;
import p658v0.C76975c;
import p689w1.EnumC78664a;
import tc3.EnumC72105i;

/* compiled from: ExpandoWithCheckboxGroup.kt */
@Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/filters/viewmodel/MultiSelectFilterViewModel;", "viewModel", "", "ExpandoWithCheckboxes", "(Lcom/expedia/bookings/androidcommon/filters/viewmodel/MultiSelectFilterViewModel;Landroidx/compose/runtime/a;I)V", "ShoppingMultiSelectionOption", "AndroidCommon_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class ExpandoWithCheckboxGroupKt {
    public static final void ExpandoWithCheckboxes(@NotNull final MultiSelectFilterViewModel viewModel, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1265987840);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(viewModel) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1265987840, i15, -1, "com.expedia.bookings.androidcommon.filters.widget.ExpandoWithCheckboxes (ExpandoWithCheckboxGroup.kt:18)");
            }
            Integer displayCountSetting = viewModel.getOptions().getDisplayCountSetting();
            int iIntValue = displayCountSetting != null ? displayCountSetting.intValue() : viewModel.getOptions().getFilterOptions().size();
            int size = viewModel.getOptions().getFilterOptions().size();
            boolean zIsExpanded = viewModel.isExpanded();
            EnumC72105i enumC72105i = EnumC72105i.f289076g;
            String strM223057b = C71330i.m223057b(C10001R.string.expando_show_more, interfaceC3048aMo12172C, 0);
            String strM223057b2 = C71330i.m223057b(C10001R.string.expando_show_less, interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12271u(-1969973691);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(viewModel);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.bookings.androidcommon.filters.widget.a
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ExpandoWithCheckboxGroupKt.ExpandoWithCheckboxes$lambda$1$lambda$0(viewModel, ((Boolean) obj).booleanValue());
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18462u.m46434a(iIntValue, size, zIsExpanded, enumC72105i, strM223057b, strM223057b2, false, (Function1) objMo12199O, C76975c.m241308e(-672059916, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.androidcommon.filters.widget.ExpandoWithCheckboxGroupKt.ExpandoWithCheckboxes.2
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) {
                    invoke(interfaceC3048a2, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(InterfaceC3048a interfaceC3048a2, int i16) {
                    if ((i16 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                        interfaceC3048a2.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(-672059916, i16, -1, "com.expedia.bookings.androidcommon.filters.widget.ExpandoWithCheckboxes.<anonymous> (ExpandoWithCheckboxGroup.kt:30)");
                    }
                    ExpandoWithCheckboxGroupKt.ShoppingMultiSelectionOption(viewModel, interfaceC3048a2, 0);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }, interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 100666368, 64);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookings.androidcommon.filters.widget.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ExpandoWithCheckboxGroupKt.ExpandoWithCheckboxes$lambda$2(viewModel, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ExpandoWithCheckboxes$lambda$1$lambda$0(MultiSelectFilterViewModel multiSelectFilterViewModel, boolean z14) {
        multiSelectFilterViewModel.setExpanded(z14);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ExpandoWithCheckboxes$lambda$2(MultiSelectFilterViewModel multiSelectFilterViewModel, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        ExpandoWithCheckboxes(multiSelectFilterViewModel, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ShoppingMultiSelectionOption(final MultiSelectFilterViewModel multiSelectFilterViewModel, InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1988421952);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(multiSelectFilterViewModel) ? 4 : 2) | i14 : i14;
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1988421952, i15, -1, "com.expedia.bookings.androidcommon.filters.widget.ShoppingMultiSelectionOption (ExpandoWithCheckboxGroup.kt:37)");
            }
            if (multiSelectFilterViewModel.getOptions().getFilterOptions().isEmpty()) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookings.androidcommon.filters.widget.c
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ExpandoWithCheckboxGroupKt.ShoppingMultiSelectionOption$lambda$3(multiSelectFilterViewModel, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            interfaceC3048aMo12172C.mo12271u(-1488833455);
            List<Option> filterOptions = multiSelectFilterViewModel.getOptions().getFilterOptions();
            ArrayList arrayList = new ArrayList(C41064g.m123540y(filterOptions, 10));
            for (final Option option : filterOptions) {
                multiSelectFilterViewModel.getCheckboxState().onNext(new Pair<>(option, Boolean.valueOf(option.isChecked())));
                String label = option.getLabel();
                String secondaryLabel = option.getSecondaryLabel();
                InterfaceC53449i1<EnumC78664a> interfaceC53449i1M109052c = option.isChecked() ? C36494c.m109052c() : C36494c.m109051b();
                String description = option.getDescription();
                boolean enabled = option.getEnabled();
                interfaceC3048aMo12172C.mo12271u(1074741795);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(option) | interfaceC3048aMo12172C.mo12203Q(multiSelectFilterViewModel);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: com.expedia.bookings.androidcommon.filters.widget.d
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ExpandoWithCheckboxGroupKt.ShoppingMultiSelectionOption$lambda$8$lambda$7$lambda$6(option, multiSelectFilterViewModel, (EnumC78664a) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                arrayList.add(new EGDSCheckboxComposableAttributes(label, interfaceC53449i1M109052c, enabled, secondaryLabel, description, false, null, (Function1) objMo12199O, null, 352, null));
            }
            interfaceC3048aMo12172C.mo12262r();
            C18446o.m46182c(arrayList, null, null, null, interfaceC3048aMo12172C, 0, 14);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: com.expedia.bookings.androidcommon.filters.widget.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ExpandoWithCheckboxGroupKt.ShoppingMultiSelectionOption$lambda$9(multiSelectFilterViewModel, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ShoppingMultiSelectionOption$lambda$3(MultiSelectFilterViewModel multiSelectFilterViewModel, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        ShoppingMultiSelectionOption(multiSelectFilterViewModel, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ShoppingMultiSelectionOption$lambda$8$lambda$7$lambda$6(Option option, MultiSelectFilterViewModel multiSelectFilterViewModel, EnumC78664a state) {
        Intrinsics.checkNotNullParameter(state, "state");
        if (state == EnumC78664a.On) {
            option.setChecked(true);
            FilterAnalytics analytics = option.getAnalytics();
            if (analytics != null) {
                multiSelectFilterViewModel.getAnalyticsSubject().onNext(analytics);
            }
            multiSelectFilterViewModel.getCheckboxState().onNext(new Pair<>(option, Boolean.TRUE));
        } else {
            option.setChecked(false);
            FilterAnalytics deselectAnalytics = option.getDeselectAnalytics();
            if (deselectAnalytics != null) {
                multiSelectFilterViewModel.getAnalyticsSubject().onNext(deselectAnalytics);
            }
            multiSelectFilterViewModel.getCheckboxState().onNext(new Pair<>(option, Boolean.FALSE));
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ShoppingMultiSelectionOption$lambda$9(MultiSelectFilterViewModel multiSelectFilterViewModel, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        ShoppingMultiSelectionOption(multiSelectFilterViewModel, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
