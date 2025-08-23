package h52;

import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import d52.C21272c;
import du3.C23268a;
import e52.C24064h;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.C53512x1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.vr0;
import org.jetbrains.annotations.NotNull;
import p714wr.FlightsDetailsAndFaresContent;
import p760y0.SnapshotStateMap;
import tz2.InterfaceC74590v;
import xv3.InterfaceC84103o0;

/* compiled from: FlightsDetailsAndFaresContent.kt */
@Metadata(m122959d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u001aÓ\u0001\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2$\b\u0002\u0010\u0011\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000e2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\b\u0002\u0010\u0016\u001a\u00020\f2\b\b\u0002\u0010\u0017\u001a\u00020\u00042\b\b\u0002\u0010\u0018\u001a\u00020\u00042\u001c\b\u0002\u0010\u001b\u001a\u0016\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u00192\b\b\u0002\u0010\u001c\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u0017\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u001f\u0010 \u001a\u0019\u0010\"\u001a\u00020\n*\u00020\n2\u0006\u0010!\u001a\u00020\u0004¢\u0006\u0004\b\"\u0010#\u001a%\u0010(\u001a\u00020\u00042\u0006\u0010$\u001a\u00020\f2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020&0%H\u0000¢\u0006\u0004\b(\u0010)¨\u0006*"}, m122960d2 = {"Lwr/z5;", "data", "Ly0/x;", "", "", "dialogState", "Le52/h;", "actionHandler", "Landroidx/compose/foundation/ScrollState;", "scrollState", "Landroidx/compose/ui/Modifier;", "modifier", "", "initialPageIndex", "Lkotlin/Function3;", "Llq/j;", "", "onToggleStatusChanged", "Lh52/e;", "flightsDetailsAndFaresContentData", "Lh52/d;", "fareCardPaddingConfig", "selectedTabIndex", "isVariantPriceCTAPlacement", "isVerticalScroll", "Lkotlin/Function2;", "", "onFabScrollToInfo", "shouldHighlightFare", "b", "(Lwr/z5;Ly0/x;Le52/h;Landroidx/compose/foundation/ScrollState;Landroidx/compose/ui/Modifier;ILkotlin/jvm/functions/Function3;Lh52/e;Lh52/d;IZZLkotlin/jvm/functions/Function2;ZLandroidx/compose/runtime/a;III)V", "e", "(Lwr/z5;)Z", "isDetailsExpandoAvailable", "d", "(Landroidx/compose/ui/Modifier;Z)Landroidx/compose/ui/Modifier;", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "Lwr/z5$d;", "dataSection", PhoneLaunchActivity.TAG, "(ILjava/util/List;)Z", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: h52.g */
/* loaded from: classes19.dex */
public final class C31379g {

    /* compiled from: FlightsDetailsAndFaresContent.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.internal.flightsDetailsAndFares.FlightsDetailsAndFaresContentKt$FlightsDetailsAndFaresContent$1$1$1", m123675f = "FlightsDetailsAndFaresContent.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: h52.g$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f117560d;

        /* renamed from: e */
        public final /* synthetic */ FlightsDetailsAndFaresContent f117561e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f117562f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(FlightsDetailsAndFaresContent flightsDetailsAndFaresContent, InterfaceC74590v interfaceC74590v, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f117561e = flightsDetailsAndFaresContent;
            this.f117562f = interfaceC74590v;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f117561e, this.f117562f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f117560d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            List<FlightsDetailsAndFaresContent.DisplayAnalytic> listM255612b = this.f117561e.m255612b();
            InterfaceC74590v interfaceC74590v = this.f117562f;
            Iterator<T> it = listM255612b.iterator();
            while (it.hasNext()) {
                C21272c.m62463b(interfaceC74590v, ((FlightsDetailsAndFaresContent.DisplayAnalytic) it.next()).getUisPrimeClientSideAnalytics(), vr0.f205001h);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: FlightsDetailsAndFaresContent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: h52.g$b */
    public static final class b implements Function3<Modifier, InterfaceC3048a, Integer, Modifier> {

        /* renamed from: d */
        public final /* synthetic */ boolean f117563d;

        public b(boolean z14) {
            this.f117563d = z14;
        }

        /* renamed from: a */
        public final Modifier m93480a(Modifier composed, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(composed, "$this$composed");
            interfaceC3048a.mo12271u(-1993806751);
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1993806751, i14, -1, "com.eg.shareduicomponents.flights.internal.flightsDetailsAndFares.applySectionModifier.<anonymous> (FlightsDetailsAndFaresContent.kt:122)");
            }
            Modifier modifierThen = C3519q2.m15206a(C2043r1.m7573h(composed, 0.0f, 1, null), "FlightsDetailsAndFaresSections").then(!this.f117563d ? C1998d1.m7352o(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48128C5(interfaceC3048a, C18518c.f60318b), 0.0f, 0.0f, 13, null) : Modifier.INSTANCE);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return modifierThen;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier, InterfaceC3048a interfaceC3048a, Integer num) {
            return m93480a(modifier, interfaceC3048a, num.intValue());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x02ed  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x030e  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x04df  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x04fb  */
    /* JADX WARN: Removed duplicated region for block: B:256:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x012e  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m93475b(@org.jetbrains.annotations.NotNull final p714wr.FlightsDetailsAndFaresContent r32, @org.jetbrains.annotations.NotNull final p760y0.SnapshotStateMap<java.lang.String, java.lang.Boolean> r33, @org.jetbrains.annotations.NotNull final e52.C24064h r34, @org.jetbrains.annotations.NotNull final androidx.compose.foundation.ScrollState r35, androidx.compose.p019ui.Modifier r36, int r37, kotlin.jvm.functions.Function3<? super java.lang.Boolean, ? super p415lq.ClientActionFragment, ? super java.lang.String, kotlin.Unit> r38, h52.FlightsDetailsAndFaresContentData r39, h52.FareCardPaddingConfig r40, int r41, boolean r42, boolean r43, kotlin.jvm.functions.Function2<? super java.lang.Float, ? super java.lang.Boolean, kotlin.Unit> r44, boolean r45, androidx.compose.runtime.InterfaceC3048a r46, final int r47, final int r48, final int r49) {
        /*
            Method dump skipped, instructions count: 1283
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: h52.C31379g.m93475b(wr.z5, y0.x, e52.h, androidx.compose.foundation.ScrollState, androidx.compose.ui.Modifier, int, kotlin.jvm.functions.Function3, h52.e, h52.d, int, boolean, boolean, kotlin.jvm.functions.Function2, boolean, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: c */
    public static final Unit m93476c(FlightsDetailsAndFaresContent flightsDetailsAndFaresContent, SnapshotStateMap snapshotStateMap, C24064h c24064h, ScrollState scrollState, Modifier modifier, int i14, Function3 function3, FlightsDetailsAndFaresContentData flightsDetailsAndFaresContentData, FareCardPaddingConfig fareCardPaddingConfig, int i15, boolean z14, boolean z15, Function2 function2, boolean z16, int i16, int i17, int i18, InterfaceC3048a interfaceC3048a, int i19) {
        m93475b(flightsDetailsAndFaresContent, snapshotStateMap, c24064h, scrollState, modifier, i14, function3, flightsDetailsAndFaresContentData, fareCardPaddingConfig, i15, z14, z15, function2, z16, interfaceC3048a, C53512x1.m167679a(i16 | 1), C53512x1.m167679a(i17), i18);
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: d */
    public static final Modifier m93477d(@NotNull Modifier modifier, boolean z14) {
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        return C3093f.m12880c(modifier, null, new b(z14), 1, null);
    }

    /* renamed from: e */
    public static final boolean m93478e(@NotNull FlightsDetailsAndFaresContent data) {
        Intrinsics.checkNotNullParameter(data, "data");
        List<FlightsDetailsAndFaresContent.Section> listM255616f = data.m255616f();
        if ((listM255616f instanceof Collection) && listM255616f.isEmpty()) {
            return false;
        }
        Iterator<T> it = listM255616f.iterator();
        while (it.hasNext()) {
            if (((FlightsDetailsAndFaresContent.Section) it.next()).getFlightsDetailsAndFaresSection().getFlightsJourneyDetailsInformation() != null) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: f */
    public static final boolean m93479f(int i14, @NotNull List<FlightsDetailsAndFaresContent.Section> dataSection) {
        Intrinsics.checkNotNullParameter(dataSection, "dataSection");
        int i15 = i14 - 1;
        return i15 >= 0 && dataSection.get(i15).getFlightsDetailsAndFaresSection().getFlightsJourneyWithDetails() != null;
    }
}
