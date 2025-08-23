package i52;

import android.content.res.Resources;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import e52.C24064h;
import ge.EgdsDialogToolbar;
import ge.EgdsFullScreenDialog;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p415lq.PriceDropProtectionDialog;
import p658v0.C76975c;
import p760y0.SnapshotStateMap;
import rz2.C66903q;
import s72.C68042r;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;

/* compiled from: FlightsPriceMatchPromiseDialog.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a7\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0007¢\u0006\u0004\b\t\u0010\n\u001a7\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0003¢\u0006\u0004\b\u000b\u0010\n¨\u0006\f"}, m122960d2 = {"Llq/mg;", "data", "Le52/h;", "actionHandler", "Ly0/x;", "", "", "dialogState", "", "e", "(Llq/mg;Le52/h;Ly0/x;Landroidx/compose/runtime/a;II)V", "i", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: i52.o */
/* loaded from: classes19.dex */
public final class C33692o {

    /* compiled from: FlightsPriceMatchPromiseDialog.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: i52.o$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ PriceDropProtectionDialog f127199d;

        /* renamed from: e */
        public final /* synthetic */ C24064h f127200e;

        /* renamed from: f */
        public final /* synthetic */ SnapshotStateMap<String, Boolean> f127201f;

        public a(PriceDropProtectionDialog priceDropProtectionDialog, C24064h c24064h, SnapshotStateMap<String, Boolean> snapshotStateMap) {
            this.f127199d = priceDropProtectionDialog;
            this.f127200e = c24064h;
            this.f127201f = snapshotStateMap;
        }

        /* renamed from: a */
        public final void m99949a(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-417890315, i14, -1, "com.eg.shareduicomponents.flights.internal.flightsDetailsAndFares.dialog.FlightsPriceMatchPromiseDialog.<anonymous> (FlightsPriceMatchPromiseDialog.kt:49)");
            }
            C33692o.m99946i(this.f127199d, this.f127200e, this.f127201f, interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m99949a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: e */
    public static final void m99942e(@NotNull final PriceDropProtectionDialog data, C24064h c24064h, @NotNull final SnapshotStateMap<String, Boolean> dialogState, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        final C24064h c24064h2;
        EgdsFullScreenDialog.Toolbar toolbar;
        EgdsDialogToolbar egdsDialogToolbar;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(dialogState, "dialogState");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1595807830);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(c24064h) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(dialogState) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            c24064h2 = c24064h;
        } else {
            String title = null;
            C24064h c24064h3 = i17 != 0 ? null : c24064h;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1595807830, i16, -1, "com.eg.shareduicomponents.flights.internal.flightsDetailsAndFares.dialog.FlightsPriceMatchPromiseDialog (FlightsPriceMatchPromiseDialog.kt:32)");
            }
            Object objMo12231e = interfaceC3048aMo12172C.mo12231e(C66903q.m209722U());
            if (objMo12231e == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) objMo12231e).getTracking();
            String strName = data.getDialogId().name();
            EgdsFullScreenDialog egdsFullScreenDialog = data.getDialog().getEGDSDialogFragment().getEgdsFullScreenDialog();
            if (egdsFullScreenDialog != null && (toolbar = egdsFullScreenDialog.getToolbar()) != null && (egdsDialogToolbar = toolbar.getEgdsDialogToolbar()) != null) {
                title = egdsDialogToolbar.getTitle();
            }
            if (title == null) {
                title = "";
            }
            interfaceC3048aMo12172C.mo12271u(1553267361);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(data);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: i52.k
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C33692o.m99943f(tracking, data);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            Function0 function0 = (Function0) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1553270786);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(data);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: i52.l
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C33692o.m99944g(tracking, data);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C33682e.m99914d(strName, dialogState, title, function0, (Function0) objMo12199O2, C76975c.m241308e(-417890315, true, new a(data, c24064h3, dialogState), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, ((i16 >> 3) & 112) | 196608);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            c24064h2 = c24064h3;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: i52.m
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C33692o.m99945h(data, c24064h2, dialogState, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: f */
    public static final Unit m99943f(InterfaceC74590v interfaceC74590v, PriceDropProtectionDialog priceDropProtectionDialog) {
        PriceDropProtectionDialog.DisplayAnalytics displayAnalytics = priceDropProtectionDialog.getDisplayAnalytics();
        C68042r.m213549l(interfaceC74590v, displayAnalytics != null ? displayAnalytics.getClientSideAnalytics() : null);
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m99944g(InterfaceC74590v interfaceC74590v, PriceDropProtectionDialog priceDropProtectionDialog) {
        EgdsFullScreenDialog.CloseAnalytics closeAnalytics;
        EgdsFullScreenDialog egdsFullScreenDialog = priceDropProtectionDialog.getDialog().getEGDSDialogFragment().getEgdsFullScreenDialog();
        C68042r.m213549l(interfaceC74590v, (egdsFullScreenDialog == null || (closeAnalytics = egdsFullScreenDialog.getCloseAnalytics()) == null) ? null : closeAnalytics.getClientSideAnalytics());
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m99945h(PriceDropProtectionDialog priceDropProtectionDialog, C24064h c24064h, SnapshotStateMap snapshotStateMap, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m99942e(priceDropProtectionDialog, c24064h, snapshotStateMap, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x02ad  */
    /* JADX WARN: Removed duplicated region for block: B:110:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0183  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m99946i(p415lq.PriceDropProtectionDialog r19, e52.C24064h r20, final p760y0.SnapshotStateMap<java.lang.String, java.lang.Boolean> r21, androidx.compose.runtime.InterfaceC3048a r22, final int r23, final int r24) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 698
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: i52.C33692o.m99946i(lq.mg, e52.h, y0.x, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: j */
    public static final Unit m99947j(PriceDropProtectionDialog priceDropProtectionDialog, C24064h c24064h, SnapshotStateMap snapshotStateMap, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m99946i(priceDropProtectionDialog, c24064h, snapshotStateMap, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
