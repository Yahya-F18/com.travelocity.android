package com.expedia.flights.detailsAndFares.view;

import android.content.Context;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.flights.detailsAndFares.p114vm.DetailsAndFaresViewModel;
import e52.AbstractC24049c;
import e52.C24080m0;
import e52.InterfaceC24057e1;
import h52.FareCardPaddingConfig;
import java.lang.ref.WeakReference;
import kotlin.C53512x1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p760y0.SnapshotStateMap;

/* compiled from: DetailsAndFaresWrapper.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a_\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\fH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001a;\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00032\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0002¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/flights/detailsAndFares/vm/DetailsAndFaresViewModel;", "viewModel", "Ly0/x;", "", "", "dialogState", "Le52/e1;", "flightsLinkLauncher", "Landroidx/compose/ui/Modifier;", "modifier", "Lh52/d;", "fareCardPaddingConfig", "Lkotlin/Function1;", "", "", "onCodeShareOfferSelection", "DetailsAndFaresWrapper", "(Lcom/expedia/flights/detailsAndFares/vm/DetailsAndFaresViewModel;Ly0/x;Le52/e1;Landroidx/compose/ui/Modifier;Lh52/d;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Le52/c;", "action", "dialogId", "handleOnAction", "(Lcom/expedia/flights/detailsAndFares/vm/DetailsAndFaresViewModel;Le52/c;Ljava/lang/String;Ly0/x;)V", "flights_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class DetailsAndFaresWrapperKt {
    /* JADX WARN: Removed duplicated region for block: B:100:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0300  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x030b  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0318  */
    /* JADX WARN: Removed duplicated region for block: B:150:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0175  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void DetailsAndFaresWrapper(@org.jetbrains.annotations.NotNull final com.expedia.flights.detailsAndFares.p114vm.DetailsAndFaresViewModel r42, @org.jetbrains.annotations.NotNull final p760y0.SnapshotStateMap<java.lang.String, java.lang.Boolean> r43, @org.jetbrains.annotations.NotNull final e52.InterfaceC24057e1 r44, androidx.compose.p019ui.Modifier r45, h52.FareCardPaddingConfig r46, kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r47, androidx.compose.runtime.InterfaceC3048a r48, final int r49, final int r50) {
        /*
            Method dump skipped, instructions count: 808
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.flights.detailsAndFares.view.DetailsAndFaresWrapperKt.DetailsAndFaresWrapper(com.expedia.flights.detailsAndFares.vm.DetailsAndFaresViewModel, y0.x, e52.e1, androidx.compose.ui.Modifier, h52.d, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DetailsAndFaresWrapper$lambda$1$lambda$0(int i14) {
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DetailsAndFaresWrapper$lambda$12$lambda$11(WeakReference weakReference, InterfaceC24057e1 interfaceC24057e1, String str) {
        Context context;
        if (str != null && (context = (Context) weakReference.get()) != null) {
            InterfaceC24057e1.a.m70876a(interfaceC24057e1, context, str, false, false, 4, null);
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DetailsAndFaresWrapper$lambda$13(DetailsAndFaresViewModel detailsAndFaresViewModel, SnapshotStateMap snapshotStateMap, InterfaceC24057e1 interfaceC24057e1, Modifier modifier, FareCardPaddingConfig fareCardPaddingConfig, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        DetailsAndFaresWrapper(detailsAndFaresViewModel, snapshotStateMap, interfaceC24057e1, modifier, fareCardPaddingConfig, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DetailsAndFaresWrapper$lambda$3$lambda$2(DetailsAndFaresViewModel detailsAndFaresViewModel, String str, SnapshotStateMap snapshotStateMap, AbstractC24049c.FlightsNavigateToDetails flightsNavigateToDetails, Context context) {
        Intrinsics.checkNotNullParameter(flightsNavigateToDetails, "flightsNavigateToDetails");
        Intrinsics.checkNotNullParameter(context, "<unused var>");
        handleOnAction(detailsAndFaresViewModel, flightsNavigateToDetails, str, snapshotStateMap);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DetailsAndFaresWrapper$lambda$5$lambda$4(DetailsAndFaresViewModel detailsAndFaresViewModel, String str, SnapshotStateMap snapshotStateMap, AbstractC24049c.MultiItemSelectProducts multiItemSelectProducts, Context context) {
        Intrinsics.checkNotNullParameter(multiItemSelectProducts, "multiItemSelectProducts");
        Intrinsics.checkNotNullParameter(context, "<unused var>");
        handleOnAction(detailsAndFaresViewModel, multiItemSelectProducts, str, snapshotStateMap);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DetailsAndFaresWrapper$lambda$7$lambda$6(DetailsAndFaresViewModel detailsAndFaresViewModel, String str, SnapshotStateMap snapshotStateMap, AbstractC24049c.FlightsBoundNavigation flightsBoundNavigation, Context context) {
        Intrinsics.checkNotNullParameter(flightsBoundNavigation, "flightsBoundNavigation");
        Intrinsics.checkNotNullParameter(context, "<unused var>");
        handleOnAction(detailsAndFaresViewModel, flightsBoundNavigation, str, snapshotStateMap);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DetailsAndFaresWrapper$lambda$9$lambda$8(DetailsAndFaresViewModel detailsAndFaresViewModel, String str, SnapshotStateMap snapshotStateMap, AbstractC24049c.FlightsSelectionAction flightsSelectionAction, Context context) {
        Intrinsics.checkNotNullParameter(flightsSelectionAction, "flightsSelectionAction");
        Intrinsics.checkNotNullParameter(context, "<unused var>");
        handleOnAction(detailsAndFaresViewModel, flightsSelectionAction, str, snapshotStateMap);
        return Unit.f159932a;
    }

    private static final void handleOnAction(DetailsAndFaresViewModel detailsAndFaresViewModel, AbstractC24049c abstractC24049c, String str, SnapshotStateMap<String, Boolean> snapshotStateMap) {
        C24080m0.f85030a.m70968a(str, snapshotStateMap);
        detailsAndFaresViewModel.onSelectedFare(abstractC24049c);
    }
}
