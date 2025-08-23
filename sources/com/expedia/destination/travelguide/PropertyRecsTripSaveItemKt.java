package com.expedia.destination.travelguide;

import android.app.Activity;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.material.C2749h3;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.destination.model.TripViewDataSnackBar;
import com.expedia.destination.utils.ExtensionsKt;
import com.expedia.destination.viewmodel.DestinationViewModel;
import com.expediagroup.egds.tokens.C18518c;
import hb2.C31739k2;
import kb2.C39129y1;
import kb2.TripsSaveItemVM;
import kb2.TripsViewData;
import ke.ClientSideAnalytics;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.mt0;
import org.jetbrains.annotations.NotNull;
import rz2.C66903q;
import s30.TripsSaveItem;
import s72.C68042r;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import wy1.C81085b1;

/* compiled from: PropertyRecsTripSaveItem.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a'\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0017\u0010\b\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\b\u0010\t\u001a'\u0010\n\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\n\u0010\u0007\u001a\u001f\u0010\r\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0011²\u0006\f\u0010\u0010\u001a\u00020\u000f8\nX\u008a\u0084\u0002"}, m122960d2 = {"Lcom/expedia/destination/viewmodel/DestinationViewModel;", "viewModel", "Landroidx/compose/material/h3;", "snackBarSaveTrip", "snackBarEraseTrip", "", "PropertyRecsToast", "(Lcom/expedia/destination/viewmodel/DestinationViewModel;Landroidx/compose/material/h3;Landroidx/compose/material/h3;Landroidx/compose/runtime/a;I)V", "LoadingSpinner", "(Lcom/expedia/destination/viewmodel/DestinationViewModel;Landroidx/compose/runtime/a;I)V", "SnackBackCollector", "Ls30/zj;", "tripSaveItemData", "TripSaveItemIconHeart", "(Ls30/zj;Lcom/expedia/destination/viewmodel/DestinationViewModel;Landroidx/compose/runtime/a;I)V", "Lkb2/s1;", "data", "destination_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class PropertyRecsTripSaveItemKt {
    private static final void LoadingSpinner(final DestinationViewModel destinationViewModel, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1806605149);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(destinationViewModel) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1806605149, i15, -1, "com.expedia.destination.travelguide.LoadingSpinner (PropertyRecsTripSaveItem.kt:43)");
            }
            if (destinationViewModel.getShowLoadingState().getValue().booleanValue()) {
                C81085b1.m256418f(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b), 7, null), null, interfaceC3048aMo12172C, 0, 2);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.destination.travelguide.k
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PropertyRecsTripSaveItemKt.LoadingSpinner$lambda$1(destinationViewModel, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LoadingSpinner$lambda$1(DestinationViewModel destinationViewModel, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        LoadingSpinner(destinationViewModel, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    public static final void PropertyRecsToast(@NotNull final DestinationViewModel viewModel, @NotNull final C2749h3 snackBarSaveTrip, @NotNull final C2749h3 snackBarEraseTrip, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(snackBarSaveTrip, "snackBarSaveTrip");
        Intrinsics.checkNotNullParameter(snackBarEraseTrip, "snackBarEraseTrip");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-701491203);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(viewModel) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(snackBarSaveTrip) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(snackBarEraseTrip) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-701491203, i15, -1, "com.expedia.destination.travelguide.PropertyRecsToast (PropertyRecsTripSaveItem.kt:35)");
            }
            SnackBackCollector(viewModel, snackBarSaveTrip, snackBarEraseTrip, interfaceC3048aMo12172C, i15 & 1022);
            C81085b1.m256420h(snackBarSaveTrip, interfaceC3048aMo12172C, (i15 >> 3) & 14);
            C81085b1.m256416d(snackBarEraseTrip, interfaceC3048aMo12172C, (i15 >> 6) & 14);
            LoadingSpinner(viewModel, interfaceC3048aMo12172C, i15 & 14);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.destination.travelguide.m
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PropertyRecsTripSaveItemKt.PropertyRecsToast$lambda$0(viewModel, snackBarSaveTrip, snackBarEraseTrip, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PropertyRecsToast$lambda$0(DestinationViewModel destinationViewModel, C2749h3 c2749h3, C2749h3 c2749h32, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        PropertyRecsToast(destinationViewModel, c2749h3, c2749h32, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    public static final void SnackBackCollector(@NotNull final DestinationViewModel viewModel, @NotNull final C2749h3 snackBarSaveTrip, @NotNull final C2749h3 snackBarEraseTrip, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(snackBarSaveTrip, "snackBarSaveTrip");
        Intrinsics.checkNotNullParameter(snackBarEraseTrip, "snackBarEraseTrip");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(85117496);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(viewModel) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(snackBarSaveTrip) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(snackBarEraseTrip) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(85117496, i15, -1, "com.expedia.destination.travelguide.SnackBackCollector (PropertyRecsTripSaveItem.kt:57)");
            }
            Unit unit = Unit.f159932a;
            interfaceC3048aMo12172C.mo12271u(1968015586);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(viewModel) | ((i15 & 112) == 32) | ((i15 & 896) == 256);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new PropertyRecsTripSaveItemKt$SnackBackCollector$1$1(viewModel, snackBarSaveTrip, snackBarEraseTrip, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(unit, (Function2) objMo12199O, interfaceC3048aMo12172C, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.destination.travelguide.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PropertyRecsTripSaveItemKt.SnackBackCollector$lambda$3(viewModel, snackBarSaveTrip, snackBarEraseTrip, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SnackBackCollector$lambda$3(DestinationViewModel destinationViewModel, C2749h3 c2749h3, C2749h3 c2749h32, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        SnackBackCollector(destinationViewModel, c2749h3, c2749h32, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    public static final void TripSaveItemIconHeart(@NotNull final TripsSaveItem tripSaveItemData, @NotNull final DestinationViewModel viewModel, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(tripSaveItemData, "tripSaveItemData");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-33645806);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(tripSaveItemData) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(viewModel) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-33645806, i15, -1, "com.expedia.destination.travelguide.TripSaveItemIconHeart (PropertyRecsTripSaveItem.kt:70)");
            }
            Object objMo12231e = interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            final Activity activity = objMo12231e instanceof Activity ? (Activity) objMo12231e : null;
            InterfaceC53426d3<TripsSaveItemVM> interfaceC53426d3M116916t = C39129y1.m116916t(tripSaveItemData, mt0.f195973o, interfaceC3048aMo12172C, (i15 & 14) | 48);
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            TripsSaveItemVM tripsSaveItemVMTripSaveItemIconHeart$lambda$4 = TripSaveItemIconHeart$lambda$4(interfaceC53426d3M116916t);
            interfaceC3048aMo12172C.mo12271u(-1154773998);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(viewModel) | interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(activity);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.destination.travelguide.h
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return PropertyRecsTripSaveItemKt.TripSaveItemIconHeart$lambda$8$lambda$7(viewModel, tracking, activity, (TripsViewData) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            Function1 function1 = (Function1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1154777628);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(viewModel);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: com.expedia.destination.travelguide.i
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PropertyRecsTripSaveItemKt.TripSaveItemIconHeart$lambda$10$lambda$9(viewModel);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C31739k2.m94229R(null, tripsSaveItemVMTripSaveItemIconHeart$lambda$4, false, function1, null, null, (Function0) objMo12199O2, null, interfaceC3048aMo12172C, TripsSaveItemVM.f151658p << 3, 181);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.destination.travelguide.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PropertyRecsTripSaveItemKt.TripSaveItemIconHeart$lambda$11(tripSaveItemData, viewModel, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TripSaveItemIconHeart$lambda$10$lambda$9(DestinationViewModel destinationViewModel) {
        destinationViewModel.getShowLoadingState().setValue(Boolean.TRUE);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TripSaveItemIconHeart$lambda$11(TripsSaveItem tripsSaveItem, DestinationViewModel destinationViewModel, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        TripSaveItemIconHeart(tripsSaveItem, destinationViewModel, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    private static final TripsSaveItemVM TripSaveItemIconHeart$lambda$4(InterfaceC53426d3<TripsSaveItemVM> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TripSaveItemIconHeart$lambda$8$lambda$7(final DestinationViewModel destinationViewModel, InterfaceC74590v interfaceC74590v, final Activity activity, final TripsViewData tripViewData) {
        Intrinsics.checkNotNullParameter(tripViewData, "tripViewData");
        destinationViewModel.getShowLoadingState().setValue(Boolean.FALSE);
        C68042r.m213549l(interfaceC74590v, new ClientSideAnalytics(ExtensionsKt.getLinkName(tripViewData), ExtensionsKt.getReferrerID(tripViewData), ExtensionsKt.getEGEvent(tripViewData)));
        destinationViewModel.showSnackBar(new TripViewDataSnackBar(ExtensionsKt.getToastLabel(tripViewData), ExtensionsKt.getActionLabel(tripViewData), new Function0() { // from class: com.expedia.destination.travelguide.l
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PropertyRecsTripSaveItemKt.TripSaveItemIconHeart$lambda$8$lambda$7$lambda$6(activity, destinationViewModel, tripViewData);
            }
        }));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TripSaveItemIconHeart$lambda$8$lambda$7$lambda$6(Activity activity, DestinationViewModel destinationViewModel, TripsViewData tripsViewData) {
        if (activity != null) {
            destinationViewModel.navigateToTripsContainer(activity, ExtensionsKt.getTripViewID(tripsViewData));
        }
        return Unit.f159932a;
    }
}
