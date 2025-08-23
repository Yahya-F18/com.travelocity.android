package r22;

import android.content.Context;
import androidx.compose.runtime.InterfaceC3048a;
import e52.AbstractC24049c;
import e52.C24080m0;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.C53512x1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import l22.FlightAncillaryToolbarData;
import p415lq.FlightsDialogFragment;
import p760y0.SnapshotStateMap;
import p786yr.AndroidSeatMapDetailsLoadedQuery;
import w22.AncillarySeatSelectionDataModel;
import w22.InterfaceC78750m1;

/* compiled from: AncillaryDialogs.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\u001a]\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0001¢\u0006\u0004\b\u0011\u0010\u0012\u001aM\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\b\b\u0002\u0010\u0013\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0001¢\u0006\u0004\b\u0015\u0010\u0016\u001aE\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\b\b\u0002\u0010\u0013\u001a\u00020\u00062\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eH\u0001¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Ll22/s;", "toolbarData", "Llq/a5;", "dialogData", "Ly0/x;", "", "", "dialogState", "Lw22/m1;", "seatMapViewModel", "Lw22/b;", "ancillaryLoading", "Lyr/b$b;", "journeyData", "Lkotlin/Function0;", "", "saveBooking", "n", "(Ll22/s;Llq/a5;Ly0/x;Lw22/m1;Lw22/b;Lyr/b$b;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "dividerDialog", "onActionInvoked", "k", "(Llq/a5;Ly0/x;ZLw22/m1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "h", "(Llq/a5;Ly0/x;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: r22.h */
/* loaded from: classes19.dex */
public final class C63597h {
    /* JADX WARN: Removed duplicated region for block: B:36:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:76:? A[RETURN, SYNTHETIC] */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m198025h(@org.jetbrains.annotations.NotNull final p415lq.FlightsDialogFragment r37, @org.jetbrains.annotations.NotNull final p760y0.SnapshotStateMap<java.lang.String, java.lang.Boolean> r38, boolean r39, final kotlin.jvm.functions.Function0<kotlin.Unit> r40, androidx.compose.runtime.InterfaceC3048a r41, final int r42, final int r43) {
        /*
            Method dump skipped, instructions count: 334
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: r22.C63597h.m198025h(lq.a5, y0.x, boolean, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: i */
    public static final Unit m198026i(Function0 function0, AbstractC24049c.FlightsClickAction flightsClickAction, Context context) {
        Intrinsics.checkNotNullParameter(flightsClickAction, "<unused var>");
        Intrinsics.checkNotNullParameter(context, "<unused var>");
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m198027j(FlightsDialogFragment flightsDialogFragment, SnapshotStateMap snapshotStateMap, boolean z14, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m198025h(flightsDialogFragment, snapshotStateMap, z14, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:98:? A[RETURN, SYNTHETIC] */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m198028k(@org.jetbrains.annotations.NotNull final p415lq.FlightsDialogFragment r14, @org.jetbrains.annotations.NotNull final p760y0.SnapshotStateMap<java.lang.String, java.lang.Boolean> r15, boolean r16, final w22.InterfaceC78750m1 r17, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r18, androidx.compose.runtime.InterfaceC3048a r19, final int r20, final int r21) {
        /*
            Method dump skipped, instructions count: 310
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: r22.C63597h.m198028k(lq.a5, y0.x, boolean, w22.m1, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: l */
    public static final Unit m198029l(Function0 function0, InterfaceC78750m1 interfaceC78750m1, FlightsDialogFragment flightsDialogFragment, SnapshotStateMap snapshotStateMap) {
        function0.invoke();
        if (interfaceC78750m1 != null) {
            interfaceC78750m1.mo247346h3(false);
        }
        C24080m0.f85030a.m70968a(flightsDialogFragment.getDialogId().name(), snapshotStateMap);
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m198030m(FlightsDialogFragment flightsDialogFragment, SnapshotStateMap snapshotStateMap, boolean z14, InterfaceC78750m1 interfaceC78750m1, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m198028k(flightsDialogFragment, snapshotStateMap, z14, interfaceC78750m1, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:131:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x011b  */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m198031n(@org.jetbrains.annotations.NotNull final l22.FlightAncillaryToolbarData r18, p415lq.FlightsDialogFragment r19, @org.jetbrains.annotations.NotNull final p760y0.SnapshotStateMap<java.lang.String, java.lang.Boolean> r20, @org.jetbrains.annotations.NotNull final w22.InterfaceC78750m1 r21, @org.jetbrains.annotations.NotNull final w22.AncillarySeatSelectionDataModel r22, @org.jetbrains.annotations.NotNull final p786yr.AndroidSeatMapDetailsLoadedQuery.Content r23, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r24, androidx.compose.runtime.InterfaceC3048a r25, final int r26, final int r27) {
        /*
            Method dump skipped, instructions count: 506
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: r22.C63597h.m198031n(l22.s, lq.a5, y0.x, w22.m1, w22.b, yr.b$b, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: o */
    public static final Unit m198032o(Function0 function0, FlightsDialogFragment flightsDialogFragment, SnapshotStateMap snapshotStateMap) {
        function0.invoke();
        C24080m0.f85030a.m70968a(flightsDialogFragment.getDialogId().name(), snapshotStateMap);
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m198033p(AndroidSeatMapDetailsLoadedQuery.Content content, InterfaceC78750m1 interfaceC78750m1, AncillarySeatSelectionDataModel ancillarySeatSelectionDataModel, FlightsDialogFragment flightsDialogFragment, SnapshotStateMap snapshotStateMap) {
        List<AndroidSeatMapDetailsLoadedQuery.JourneySeatMapCabinSection> listM269983a = content.m269983a();
        boolean z14 = false;
        if (!(listM269983a instanceof Collection) || !listM269983a.isEmpty()) {
            Iterator<T> it = listM269983a.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (((AndroidSeatMapDetailsLoadedQuery.JourneySeatMapCabinSection) it.next()).getOnFlightsJourneySeatAncillaryCabinFailure() != null) {
                    z14 = true;
                    break;
                }
            }
        }
        interfaceC78750m1.mo247346h3(!z14);
        if (z14) {
            Function0<Unit> function0M247183j = ancillarySeatSelectionDataModel.m247183j();
            if (function0M247183j != null) {
                function0M247183j.invoke();
            }
        } else {
            C24080m0.f85030a.m70970c(flightsDialogFragment.getDialogId().name(), snapshotStateMap);
        }
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m198034q(FlightAncillaryToolbarData flightAncillaryToolbarData, FlightsDialogFragment flightsDialogFragment, SnapshotStateMap snapshotStateMap, InterfaceC78750m1 interfaceC78750m1, AncillarySeatSelectionDataModel ancillarySeatSelectionDataModel, AndroidSeatMapDetailsLoadedQuery.Content content, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m198031n(flightAncillaryToolbarData, flightsDialogFragment, snapshotStateMap, interfaceC78750m1, ancillarySeatSelectionDataModel, content, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
