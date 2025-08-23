package l52;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.runtime.InterfaceC3048a;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import e52.AbstractC24049c;
import e52.C24064h;
import e52.C24080m0;
import ke.ClientSideAnalytics;
import kotlin.C53512x1;
import kotlin.InterfaceC53434f1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p396l2.C42769r;
import p415lq.FareActionFragment;
import p415lq.FlightsDialogFragment;
import p760y0.SnapshotStateMap;
import s72.C68042r;
import tz2.InterfaceC74590v;

/* compiled from: FareAction.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u001a]\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u00062\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fH\u0007¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0014²\u0006\u000e\u0010\u0012\u001a\u00020\u00118\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0013\u001a\u00020\u00118\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Llq/h1;", "data", "Landroidx/compose/ui/Modifier;", "modifier", "Le52/h;", "actionHandler", "Ly0/x;", "", "", "dialogState", "Lke/l;", "scrollClientSideAnalytics", "Lkotlin/Function0;", "", "actionOnClick", "e", "(Llq/h1;Landroidx/compose/ui/Modifier;Le52/h;Ly0/x;Lke/l;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "", OTUXParamsKeys.OT_UX_WIDTH, OTUXParamsKeys.OT_UX_HEIGHT, "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: l52.g */
/* loaded from: classes19.dex */
public final class C43019g {
    /* JADX WARN: Removed duplicated region for block: B:105:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:132:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00e4  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m135630e(@org.jetbrains.annotations.NotNull final p415lq.FareActionFragment r27, androidx.compose.p019ui.Modifier r28, @org.jetbrains.annotations.NotNull final e52.C24064h r29, final p760y0.SnapshotStateMap<java.lang.String, java.lang.Boolean> r30, ke.ClientSideAnalytics r31, kotlin.jvm.functions.Function0<kotlin.Unit> r32, androidx.compose.runtime.InterfaceC3048a r33, final int r34, final int r35) {
        /*
            Method dump skipped, instructions count: 650
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: l52.C43019g.m135630e(lq.h1, androidx.compose.ui.Modifier, e52.h, y0.x, ke.l, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: f */
    public static final Unit m135631f(InterfaceC53434f1 interfaceC53434f1, InterfaceC53434f1 interfaceC53434f12, InterfaceC3348w layoutCoordinates) {
        Intrinsics.checkNotNullParameter(layoutCoordinates, "layoutCoordinates");
        m135638m(interfaceC53434f1, C42769r.m134845f(layoutCoordinates.mo14052b()));
        m135636k(interfaceC53434f12, C42769r.m134846g(layoutCoordinates.mo14052b()));
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m135632g(InterfaceC74590v interfaceC74590v, ClientSideAnalytics clientSideAnalytics) {
        C68042r.m213549l(interfaceC74590v, clientSideAnalytics);
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m135633h(FareActionFragment fareActionFragment, Modifier modifier, C24064h c24064h, SnapshotStateMap snapshotStateMap, ClientSideAnalytics clientSideAnalytics, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m135630e(fareActionFragment, modifier, c24064h, snapshotStateMap, clientSideAnalytics, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m135634i(FlightsDialogFragment flightsDialogFragment, SnapshotStateMap snapshotStateMap, C24064h c24064h, AbstractC24049c action) {
        Intrinsics.checkNotNullParameter(action, "action");
        C24080m0 c24080m0 = C24080m0.f85030a;
        String dynamicDialogId = flightsDialogFragment.getDynamicDialogId();
        if (dynamicDialogId == null) {
            dynamicDialogId = flightsDialogFragment.getDialogId().name();
        }
        c24080m0.m70968a(dynamicDialogId, snapshotStateMap);
        c24064h.mo70884b(action);
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final int m135635j(InterfaceC53434f1 interfaceC53434f1) {
        return interfaceC53434f1.getIntValue();
    }

    /* renamed from: k */
    public static final void m135636k(InterfaceC53434f1 interfaceC53434f1, int i14) {
        interfaceC53434f1.setIntValue(i14);
    }

    /* renamed from: l */
    public static final int m135637l(InterfaceC53434f1 interfaceC53434f1) {
        return interfaceC53434f1.getIntValue();
    }

    /* renamed from: m */
    public static final void m135638m(InterfaceC53434f1 interfaceC53434f1, int i14) {
        interfaceC53434f1.setIntValue(i14);
    }
}
