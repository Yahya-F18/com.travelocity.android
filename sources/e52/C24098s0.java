package e52;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import ke.ClientSideAnalytics;
import kotlin.C53512x1;
import kotlin.InterfaceC53434f1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.g31;
import org.jetbrains.annotations.NotNull;
import p396l2.C42769r;
import p415lq.FlightsDialogTriggerFragment;
import p760y0.SnapshotStateMap;
import s72.C68042r;
import tz2.InterfaceC74590v;

/* compiled from: FlightsDialogTrigger.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u001aI\u0010\r\u001a\u00020\f2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a)\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0014²\u0006\u000e\u0010\u0012\u001a\u00020\u00118\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0013\u001a\u00020\u00118\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Llq/j5;", "data", "Le52/h;", "actionHandler", "Ly0/x;", "", "", "dialogState", "Lke/l;", "scrollClientSideAnalytics", "Landroidx/compose/ui/Modifier;", "modifier", "", PhoneLaunchActivity.TAG, "(Llq/j5;Le52/h;Ly0/x;Lke/l;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "p", "(Llq/j5;Ly0/x;)V", "", OTUXParamsKeys.OT_UX_WIDTH, OTUXParamsKeys.OT_UX_HEIGHT, "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: e52.s0 */
/* loaded from: classes19.dex */
public final class C24098s0 {

    /* compiled from: FlightsDialogTrigger.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: e52.s0$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f85082a;

        static {
            int[] iArr = new int[g31.values().length];
            try {
                iArr[g31.f191446g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[g31.f191447h.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[g31.f191448i.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f85082a = iArr;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:120:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01ea  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m70996f(@org.jetbrains.annotations.NotNull final p415lq.FlightsDialogTriggerFragment r27, @org.jetbrains.annotations.NotNull final e52.C24064h r28, @org.jetbrains.annotations.NotNull final p760y0.SnapshotStateMap<java.lang.String, java.lang.Boolean> r29, ke.ClientSideAnalytics r30, androidx.compose.p019ui.Modifier r31, androidx.compose.runtime.InterfaceC3048a r32, final int r33, final int r34) {
        /*
            Method dump skipped, instructions count: 610
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: e52.C24098s0.m70996f(lq.j5, e52.h, y0.x, ke.l, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: g */
    public static final int m70997g(InterfaceC53434f1 interfaceC53434f1) {
        return interfaceC53434f1.getIntValue();
    }

    /* renamed from: h */
    public static final Unit m70998h(FlightsDialogTriggerFragment flightsDialogTriggerFragment, SnapshotStateMap snapshotStateMap) {
        m71006p(flightsDialogTriggerFragment, snapshotStateMap);
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m70999i(FlightsDialogTriggerFragment flightsDialogTriggerFragment, SnapshotStateMap snapshotStateMap) {
        m71006p(flightsDialogTriggerFragment, snapshotStateMap);
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m71000j(FlightsDialogTriggerFragment flightsDialogTriggerFragment, C24064h c24064h, SnapshotStateMap snapshotStateMap, ClientSideAnalytics clientSideAnalytics, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m70996f(flightsDialogTriggerFragment, c24064h, snapshotStateMap, clientSideAnalytics, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final void m71001k(InterfaceC53434f1 interfaceC53434f1, int i14) {
        interfaceC53434f1.setIntValue(i14);
    }

    /* renamed from: l */
    public static final int m71002l(InterfaceC53434f1 interfaceC53434f1) {
        return interfaceC53434f1.getIntValue();
    }

    /* renamed from: m */
    public static final void m71003m(InterfaceC53434f1 interfaceC53434f1, int i14) {
        interfaceC53434f1.setIntValue(i14);
    }

    /* renamed from: n */
    public static final Unit m71004n(InterfaceC53434f1 interfaceC53434f1, InterfaceC53434f1 interfaceC53434f12, InterfaceC3348w layoutCoordinates) {
        Intrinsics.checkNotNullParameter(layoutCoordinates, "layoutCoordinates");
        m71003m(interfaceC53434f1, C42769r.m134845f(layoutCoordinates.mo14052b()));
        m71001k(interfaceC53434f12, C42769r.m134846g(layoutCoordinates.mo14052b()));
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m71005o(InterfaceC74590v interfaceC74590v, ClientSideAnalytics clientSideAnalytics) {
        C68042r.m213549l(interfaceC74590v, clientSideAnalytics);
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final void m71006p(@NotNull FlightsDialogTriggerFragment data, @NotNull SnapshotStateMap<String, Boolean> dialogState) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(dialogState, "dialogState");
        String dynamicDialogId = data.getDynamicDialogId();
        if (dynamicDialogId == null) {
            dynamicDialogId = data.getDialogId().name();
        }
        int i14 = a.f85082a[data.getDialogAction().ordinal()];
        if (i14 == 1) {
            C24080m0.f85030a.m70968a(dynamicDialogId, dialogState);
        } else if (i14 == 2) {
            C24080m0.f85030a.m70970c(dynamicDialogId, dialogState);
        } else {
            if (i14 != 3) {
                return;
            }
            C24080m0.f85030a.m70971d(dynamicDialogId, dialogState);
        }
    }
}
