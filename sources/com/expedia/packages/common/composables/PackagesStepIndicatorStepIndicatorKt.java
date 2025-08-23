package com.expedia.packages.common.composables;

import android.content.Context;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.p019ui.viewinterop.C3593e;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.egcomponents.stepIndicator.price.StepIndicatorWithPriceWidget;
import com.expedia.bookings.androidcommon.utils.NamedDrawableFinder;
import com.expedia.flights.data.StepIndicatorState;
import com.expediagroup.egds.components.core.composables.C18449p0;
import dd3.EnumC21639b;
import dd3.EnumC21643f;
import e30.AndroidMultiItemStepIndicatorQuery;
import java.util.List;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n43.C53689h;
import n43.InterfaceC53684c;
import org.jetbrains.annotations.NotNull;
import p43.InterfaceViewOnClickListenerC59475d;
import p43.PriceLockUp;
import p43.StepIndicatorData;
import p587rx.APIIcon;
import s43.InterfaceC67911a;

/* compiled from: PackagesStepIndicatorStepIndicator.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aA\u0010\n\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\bH\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a!\u0010\u0010\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001a1\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\u0015\u0010\u0016\u001a1\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/flights/data/StepIndicatorState;", "stepIndicatorState", "Lcom/expedia/bookings/androidcommon/utils/NamedDrawableFinder;", "namedDrawableFinder", "Lkotlin/Function1;", "", "", "onStepIndicatorItemClick", "Lkotlin/Function0;", "errorContent", "PackagesStepIndicatorStepIndicator", "(Lcom/expedia/flights/data/StepIndicatorState;Lcom/expedia/bookings/androidcommon/utils/NamedDrawableFinder;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V", "Ls43/a;", "stepIndicatorWidgetVM", "Landroidx/compose/ui/Modifier;", "modifier", "StepIndicatorWithPrice", "(Ls43/a;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "Lp43/c;", "data", "Ln43/h;", "getStepIndicatorWidgetVM", "(Lp43/c;Lcom/expedia/bookings/androidcommon/utils/NamedDrawableFinder;Lkotlin/jvm/functions/Function1;)Ln43/h;", "provideEGStepIndicatorViewModel", "(Lp43/c;Lcom/expedia/bookings/androidcommon/utils/NamedDrawableFinder;Lkotlin/jvm/functions/Function1;)Ls43/a;", "packages_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class PackagesStepIndicatorStepIndicatorKt {
    public static final void PackagesStepIndicatorStepIndicator(@NotNull final StepIndicatorState stepIndicatorState, @NotNull final NamedDrawableFinder namedDrawableFinder, @NotNull final Function1<? super Integer, Unit> onStepIndicatorItemClick, @NotNull final Function2<? super InterfaceC3048a, ? super Integer, Unit> errorContent, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(stepIndicatorState, "stepIndicatorState");
        Intrinsics.checkNotNullParameter(namedDrawableFinder, "namedDrawableFinder");
        Intrinsics.checkNotNullParameter(onStepIndicatorItemClick, "onStepIndicatorItemClick");
        Intrinsics.checkNotNullParameter(errorContent, "errorContent");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(754887910);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(stepIndicatorState) : interfaceC3048aMo12172C.mo12203Q(stepIndicatorState) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(namedDrawableFinder) : interfaceC3048aMo12172C.mo12203Q(namedDrawableFinder) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onStepIndicatorItemClick) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(errorContent) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(754887910, i15, -1, "com.expedia.packages.common.composables.PackagesStepIndicatorStepIndicator (PackagesStepIndicatorStepIndicator.kt:26)");
            }
            if (stepIndicatorState instanceof StepIndicatorState.Loading) {
                interfaceC3048aMo12172C.mo12271u(-781858658);
                C18449p0.m46231a(EnumC21643f.f74846d, EnumC21639b.f74831e, null, interfaceC3048aMo12172C, 54, 4);
                interfaceC3048aMo12172C.mo12262r();
            } else if (stepIndicatorState instanceof StepIndicatorState.Success) {
                interfaceC3048aMo12172C.mo12271u(-781643177);
                StepIndicatorState.Success success = (StepIndicatorState.Success) stepIndicatorState;
                if (!success.getStepIndicatorData().m186023c().isEmpty()) {
                    StepIndicatorWithPrice(provideEGStepIndicatorViewModel(success.getStepIndicatorData(), namedDrawableFinder, onStepIndicatorItemClick), null, interfaceC3048aMo12172C, 0, 2);
                }
                interfaceC3048aMo12172C.mo12262r();
            } else {
                if (!(stepIndicatorState instanceof StepIndicatorState.Error)) {
                    interfaceC3048aMo12172C.mo12271u(-995054154);
                    interfaceC3048aMo12172C.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048aMo12172C.mo12271u(-781189058);
                errorContent.invoke(interfaceC3048aMo12172C, Integer.valueOf((i15 >> 9) & 14));
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.packages.common.composables.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PackagesStepIndicatorStepIndicatorKt.PackagesStepIndicatorStepIndicator$lambda$0(stepIndicatorState, namedDrawableFinder, onStepIndicatorItemClick, errorContent, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PackagesStepIndicatorStepIndicator$lambda$0(StepIndicatorState stepIndicatorState, NamedDrawableFinder namedDrawableFinder, Function1 function1, Function2 function2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        PackagesStepIndicatorStepIndicator(stepIndicatorState, namedDrawableFinder, function1, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    public static final void StepIndicatorWithPrice(@NotNull final InterfaceC67911a stepIndicatorWidgetVM, final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Intrinsics.checkNotNullParameter(stepIndicatorWidgetVM, "stepIndicatorWidgetVM");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(211518772);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(stepIndicatorWidgetVM) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(211518772, i16, -1, "com.expedia.packages.common.composables.StepIndicatorWithPrice (PackagesStepIndicatorStepIndicator.kt:57)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7571f(modifier, 0.0f, 1, null), "StepIndicatorWithPrice");
            interfaceC3048aMo12172C.mo12271u(-1469595368);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(stepIndicatorWidgetVM);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.packages.common.composables.a
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return PackagesStepIndicatorStepIndicatorKt.StepIndicatorWithPrice$lambda$3$lambda$2(stepIndicatorWidgetVM, (Context) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            Function1 function1 = (Function1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1469589501);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(stepIndicatorWidgetVM);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: com.expedia.packages.common.composables.b
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return PackagesStepIndicatorStepIndicatorKt.StepIndicatorWithPrice$lambda$5$lambda$4(stepIndicatorWidgetVM, (StepIndicatorWithPriceWidget) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C3593e.m15452a(function1, modifierM15206a, (Function1) objMo12199O2, interfaceC3048aMo12172C, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.packages.common.composables.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PackagesStepIndicatorStepIndicatorKt.StepIndicatorWithPrice$lambda$6(stepIndicatorWidgetVM, modifier, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final StepIndicatorWithPriceWidget StepIndicatorWithPrice$lambda$3$lambda$2(InterfaceC67911a interfaceC67911a, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        StepIndicatorWithPriceWidget stepIndicatorWithPriceWidget = new StepIndicatorWithPriceWidget(context, null);
        stepIndicatorWithPriceWidget.setStepIndicatorWidgetVM(interfaceC67911a);
        return stepIndicatorWithPriceWidget;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StepIndicatorWithPrice$lambda$5$lambda$4(InterfaceC67911a interfaceC67911a, StepIndicatorWithPriceWidget view) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setStepIndicatorWidgetVM(interfaceC67911a);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StepIndicatorWithPrice$lambda$6(InterfaceC67911a interfaceC67911a, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        StepIndicatorWithPrice(interfaceC67911a, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    @NotNull
    public static final C53689h getStepIndicatorWidgetVM(@NotNull StepIndicatorData data, @NotNull NamedDrawableFinder namedDrawableFinder, @NotNull final Function1<? super Integer, Unit> onStepIndicatorItemClick) {
        AndroidMultiItemStepIndicatorQuery.Badge1 badge;
        AndroidMultiItemStepIndicatorQuery.Graphic graphic;
        APIIcon aPIIcon;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(namedDrawableFinder, "namedDrawableFinder");
        Intrinsics.checkNotNullParameter(onStepIndicatorItemClick, "onStepIndicatorItemClick");
        List<InterfaceViewOnClickListenerC59475d> listM186023c = data.m186023c();
        InterfaceC53684c interfaceC53684c = new InterfaceC53684c() { // from class: com.expedia.packages.common.composables.PackagesStepIndicatorStepIndicatorKt.getStepIndicatorWidgetVM.1
            @Override // n43.InterfaceC53684c
            public void onStepIndicatorItemClick(int legNumber) {
                onStepIndicatorItemClick.invoke(Integer.valueOf(legNumber));
            }
        };
        PriceLockUp priceLockUp = data.getPriceLockUp();
        return new C53689h(listM186023c, 0, 0, interfaceC53684c, namedDrawableFinder.getIconDrawableIdFromName((priceLockUp == null || (badge = priceLockUp.getBadge()) == null || (graphic = badge.getGraphic()) == null || (aPIIcon = graphic.getAPIIcon()) == null) ? null : aPIIcon.getId()));
    }

    @NotNull
    public static final InterfaceC67911a provideEGStepIndicatorViewModel(@NotNull final StepIndicatorData data, @NotNull final NamedDrawableFinder namedDrawableFinder, @NotNull final Function1<? super Integer, Unit> onStepIndicatorItemClick) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(namedDrawableFinder, "namedDrawableFinder");
        Intrinsics.checkNotNullParameter(onStepIndicatorItemClick, "onStepIndicatorItemClick");
        return new InterfaceC67911a() { // from class: com.expedia.packages.common.composables.PackagesStepIndicatorStepIndicatorKt.provideEGStepIndicatorViewModel.1
            public int getFirstItemStartPadding() {
                return 0;
            }

            public int getLastItemEndPadding() {
                return 0;
            }

            @Override // s43.InterfaceC67911a
            public PriceLockUp getPriceLockUp() {
                return data.getPriceLockUp();
            }

            public List<InterfaceViewOnClickListenerC59475d> getStepIndicatorItemDataList() {
                return data.m186023c();
            }

            @Override // s43.InterfaceC67911a
            public C53689h getStepIndicatorWidgetVM() {
                return PackagesStepIndicatorStepIndicatorKt.getStepIndicatorWidgetVM(data, namedDrawableFinder, onStepIndicatorItemClick);
            }
        };
    }
}
