package k52;

import android.content.res.Resources;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import e52.C24064h;
import ge.EgdsExpandoPeekFragment;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.C53512x1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import l52.C43052s0;
import md0.cx0;
import p415lq.ClientActionFragment;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p714wr.FlightsFaresInformation;
import p760y0.SnapshotStateMap;
import q52.C61979a;
import s72.C68042r;
import tz2.InterfaceC74590v;

/* compiled from: FlightsFaresInformationExpando.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aÁ\u0001\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0018\u00010\b2\u0016\b\u0002\u0010\u000f\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r\u0018\u00010\f2\u0016\b\u0002\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\n\u0018\u00010\b2$\b\u0002\u0010\u0013\u001a\u001e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0012\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00112\u0016\b\u0002\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0014\u0018\u00010\b2\b\b\u0002\u0010\u0016\u001a\u00020\nH\u0007¢\u0006\u0004\b\u0017\u0010\u0018\u001aÑ\u0001\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0014\u0010\u000f\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r\u0018\u00010\f2\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0018\u00010\b2\u0006\u0010\u0003\u001a\u00020\u00022\"\u0010\u0013\u001a\u001e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0012\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00112\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0019\u001a\u00020\u00022\u0016\b\u0002\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\n\u0018\u00010\b2\u0016\b\u0002\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0014\u0018\u00010\b2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u0016\u001a\u00020\nH\u0003¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u001d\u0010 \u001a\u0004\u0018\u00010\u001f*\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\nH\u0002¢\u0006\u0004\b \u0010!¨\u0006\""}, m122960d2 = {"Lwr/w7;", "data", "", "faresOnFSRExperimentBucketValue", "Le52/h;", "actionHandler", "Landroidx/compose/ui/Modifier;", "modifier", "Ly0/x;", "", "", "dialogState", "", "Lkotlin/Function0;", "", "actionsOnClick", "expandedElements", "Lkotlin/Function3;", "Llq/j;", "onToggleStatusChanged", "Lmd0/cx0;", "pmpStates", "searchFinishedWithError", "g", "(Lwr/w7;ILe52/h;Landroidx/compose/ui/Modifier;Ly0/x;Ljava/util/List;Ly0/x;Lkotlin/jvm/functions/Function3;Ly0/x;ZLandroidx/compose/runtime/a;II)V", "faresToShow", "isExpandedContent", "k", "(Lwr/w7;Le52/h;Ljava/util/List;Ly0/x;ILkotlin/jvm/functions/Function3;Landroidx/compose/ui/Modifier;ILy0/x;Ly0/x;Ljava/lang/Boolean;ZLandroidx/compose/runtime/a;III)V", "Lge/m3;", "isExpanded", "Lke/l;", "p", "(Lge/m3;Z)Lke/l;", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: k52.g */
/* loaded from: classes19.dex */
public final class C38725g {

    /* compiled from: FlightsFaresInformationExpando.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: k52.g$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ FlightsFaresInformation f149784d;

        /* renamed from: e */
        public final /* synthetic */ C24064h f149785e;

        /* renamed from: f */
        public final /* synthetic */ List<Function0<Unit>> f149786f;

        /* renamed from: g */
        public final /* synthetic */ SnapshotStateMap<String, Boolean> f149787g;

        /* renamed from: h */
        public final /* synthetic */ int f149788h;

        /* renamed from: i */
        public final /* synthetic */ Function3<Boolean, ClientActionFragment, String, Unit> f149789i;

        /* renamed from: j */
        public final /* synthetic */ SnapshotStateMap<Integer, Boolean> f149790j;

        /* renamed from: k */
        public final /* synthetic */ SnapshotStateMap<Integer, cx0> f149791k;

        /* renamed from: l */
        public final /* synthetic */ boolean f149792l;

        /* JADX WARN: Multi-variable type inference failed */
        public a(FlightsFaresInformation flightsFaresInformation, C24064h c24064h, List<? extends Function0<Unit>> list, SnapshotStateMap<String, Boolean> snapshotStateMap, int i14, Function3<? super Boolean, ? super ClientActionFragment, ? super String, Unit> function3, SnapshotStateMap<Integer, Boolean> snapshotStateMap2, SnapshotStateMap<Integer, cx0> snapshotStateMap3, boolean z14) {
            this.f149784d = flightsFaresInformation;
            this.f149785e = c24064h;
            this.f149786f = list;
            this.f149787g = snapshotStateMap;
            this.f149788h = i14;
            this.f149789i = function3;
            this.f149790j = snapshotStateMap2;
            this.f149791k = snapshotStateMap3;
            this.f149792l = z14;
        }

        /* renamed from: a */
        public final void m115812a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-527779880, i14, -1, "com.eg.shareduicomponents.flights.internal.flightsDetailsAndFares.flightsFareInformation.FlightsFaresInformationExpando.<anonymous>.<anonymous>.<anonymous> (FlightsFaresInformationExpando.kt:66)");
            }
            C38725g.m115806k(this.f149784d, this.f149785e, this.f149786f, this.f149787g, this.f149788h, this.f149789i, null, 3, this.f149790j, this.f149791k, Boolean.valueOf(this.f149792l), false, interfaceC3048a, 12582912, 0, 2112);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m115812a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: FlightsFaresInformationExpando.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: k52.g$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ FlightsFaresInformation f149793d;

        /* renamed from: e */
        public final /* synthetic */ C24064h f149794e;

        /* renamed from: f */
        public final /* synthetic */ List<Function0<Unit>> f149795f;

        /* renamed from: g */
        public final /* synthetic */ SnapshotStateMap<String, Boolean> f149796g;

        /* renamed from: h */
        public final /* synthetic */ int f149797h;

        /* renamed from: i */
        public final /* synthetic */ Function3<Boolean, ClientActionFragment, String, Unit> f149798i;

        /* renamed from: j */
        public final /* synthetic */ SnapshotStateMap<Integer, Boolean> f149799j;

        /* renamed from: k */
        public final /* synthetic */ SnapshotStateMap<Integer, cx0> f149800k;

        /* renamed from: l */
        public final /* synthetic */ boolean f149801l;

        /* renamed from: m */
        public final /* synthetic */ boolean f149802m;

        /* JADX WARN: Multi-variable type inference failed */
        public b(FlightsFaresInformation flightsFaresInformation, C24064h c24064h, List<? extends Function0<Unit>> list, SnapshotStateMap<String, Boolean> snapshotStateMap, int i14, Function3<? super Boolean, ? super ClientActionFragment, ? super String, Unit> function3, SnapshotStateMap<Integer, Boolean> snapshotStateMap2, SnapshotStateMap<Integer, cx0> snapshotStateMap3, boolean z14, boolean z15) {
            this.f149793d = flightsFaresInformation;
            this.f149794e = c24064h;
            this.f149795f = list;
            this.f149796g = snapshotStateMap;
            this.f149797h = i14;
            this.f149798i = function3;
            this.f149799j = snapshotStateMap2;
            this.f149800k = snapshotStateMap3;
            this.f149801l = z14;
            this.f149802m = z15;
        }

        /* renamed from: a */
        public final void m115813a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1070636647, i14, -1, "com.eg.shareduicomponents.flights.internal.flightsDetailsAndFares.flightsFareInformation.FlightsFaresInformationExpando.<anonymous>.<anonymous>.<anonymous> (FlightsFaresInformationExpando.kt:80)");
            }
            C38725g.m115806k(this.f149793d, this.f149794e, this.f149795f, this.f149796g, this.f149797h, this.f149798i, null, 0, this.f149799j, this.f149800k, Boolean.valueOf(this.f149801l), this.f149802m, interfaceC3048a, 0, 0, 192);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m115813a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0344  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0393  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x03a6  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x03b9  */
    /* JADX WARN: Removed duplicated region for block: B:191:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0102  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m115802g(@org.jetbrains.annotations.NotNull final p714wr.FlightsFaresInformation r27, final int r28, @org.jetbrains.annotations.NotNull final e52.C24064h r29, androidx.compose.p019ui.Modifier r30, p760y0.SnapshotStateMap<java.lang.String, java.lang.Boolean> r31, java.util.List<? extends kotlin.jvm.functions.Function0<kotlin.Unit>> r32, p760y0.SnapshotStateMap<java.lang.Integer, java.lang.Boolean> r33, kotlin.jvm.functions.Function3<? super java.lang.Boolean, ? super p415lq.ClientActionFragment, ? super java.lang.String, kotlin.Unit> r34, p760y0.SnapshotStateMap<java.lang.Integer, md0.cx0> r35, boolean r36, androidx.compose.runtime.InterfaceC3048a r37, final int r38, final int r39) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 972
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: k52.C38725g.m115802g(wr.w7, int, e52.h, androidx.compose.ui.Modifier, y0.x, java.util.List, y0.x, kotlin.jvm.functions.Function3, y0.x, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: h */
    public static final Unit m115803h(FlightsFaresInformation flightsFaresInformation, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        String accessibility = flightsFaresInformation.getAccessibility();
        if (accessibility == null) {
            accessibility = "";
        }
        C77035t.m241632d0(semantics, accessibility);
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m115804i(InterfaceC74590v interfaceC74590v, EgdsExpandoPeekFragment egdsExpandoPeekFragment, boolean z14, SnapshotStateMap snapshotStateMap, boolean z15) {
        C68042r.m213549l(interfaceC74590v, m115811p(egdsExpandoPeekFragment, z14));
        if (snapshotStateMap != null) {
            snapshotStateMap.put(-100, Boolean.valueOf(z15));
        }
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m115805j(FlightsFaresInformation flightsFaresInformation, int i14, C24064h c24064h, Modifier modifier, SnapshotStateMap snapshotStateMap, List list, SnapshotStateMap snapshotStateMap2, Function3 function3, SnapshotStateMap snapshotStateMap3, boolean z14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) throws Resources.NotFoundException {
        m115802g(flightsFaresInformation, i14, c24064h, modifier, snapshotStateMap, list, snapshotStateMap2, function3, snapshotStateMap3, z14, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x029c  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x02b3  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x0438  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x044c  */
    /* JADX WARN: Removed duplicated region for block: B:264:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00fa  */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m115806k(final p714wr.FlightsFaresInformation r38, final e52.C24064h r39, final java.util.List<? extends kotlin.jvm.functions.Function0<kotlin.Unit>> r40, final p760y0.SnapshotStateMap<java.lang.String, java.lang.Boolean> r41, final int r42, final kotlin.jvm.functions.Function3<? super java.lang.Boolean, ? super p415lq.ClientActionFragment, ? super java.lang.String, kotlin.Unit> r43, androidx.compose.p019ui.Modifier r44, int r45, p760y0.SnapshotStateMap<java.lang.Integer, java.lang.Boolean> r46, p760y0.SnapshotStateMap<java.lang.Integer, md0.cx0> r47, java.lang.Boolean r48, boolean r49, androidx.compose.runtime.InterfaceC3048a r50, final int r51, final int r52, final int r53) {
        /*
            Method dump skipped, instructions count: 1126
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: k52.C38725g.m115806k(wr.w7, e52.h, java.util.List, y0.x, int, kotlin.jvm.functions.Function3, androidx.compose.ui.Modifier, int, y0.x, y0.x, java.lang.Boolean, boolean, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: l */
    public static final Unit m115807l(SnapshotStateMap snapshotStateMap, int i14, SnapshotStateMap snapshotStateMap2, FlightsFaresInformation.Fare fare, boolean z14) {
        if (snapshotStateMap != null) {
            snapshotStateMap.put(Integer.valueOf(i14), Boolean.valueOf(z14));
        }
        if (snapshotStateMap2 != null) {
            snapshotStateMap2.put(Integer.valueOf(i14), fare.getFlightsFareInformationCard().getState());
        }
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m115808m(SnapshotStateMap snapshotStateMap, int i14, cx0 cx0Var, Function3 function3, FlightsFaresInformation.Fare fare, boolean z14, ClientActionFragment clientAction) {
        Intrinsics.checkNotNullParameter(clientAction, "clientAction");
        if (snapshotStateMap != null) {
            snapshotStateMap.put(Integer.valueOf(i14), C43052s0.m135712Y(z14, cx0Var));
        }
        if (function3 != null) {
            function3.invoke(Boolean.valueOf(z14), clientAction, C61979a.m193305c(fare, cx0Var));
        }
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m115809n(FlightsFaresInformation flightsFaresInformation, C24064h c24064h, List list, SnapshotStateMap snapshotStateMap, int i14, Function3 function3, Modifier modifier, int i15, SnapshotStateMap snapshotStateMap2, SnapshotStateMap snapshotStateMap3, Boolean bool, boolean z14, int i16, int i17, int i18, InterfaceC3048a interfaceC3048a, int i19) {
        m115806k(flightsFaresInformation, c24064h, list, snapshotStateMap, i14, function3, modifier, i15, snapshotStateMap2, snapshotStateMap3, bool, z14, interfaceC3048a, C53512x1.m167679a(i16 | 1), C53512x1.m167679a(i17), i18);
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final ClientSideAnalytics m115811p(EgdsExpandoPeekFragment egdsExpandoPeekFragment, boolean z14) {
        if (z14) {
            EgdsExpandoPeekFragment.CollapseAnalytics collapseAnalytics = egdsExpandoPeekFragment.getCollapseAnalytics();
            if (collapseAnalytics != null) {
                return collapseAnalytics.getClientSideAnalytics();
            }
            return null;
        }
        EgdsExpandoPeekFragment.ExpandAnalytics expandAnalytics = egdsExpandoPeekFragment.getExpandAnalytics();
        if (expandAnalytics != null) {
            return expandAnalytics.getClientSideAnalytics();
        }
        return null;
    }
}
