package k52;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.C3350x;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.EGDSTypographyAttributes;
import com.expediagroup.egds.tokens.C18518c;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import du3.C23268a;
import e52.C24064h;
import h52.FareCardPaddingConfig;
import java.util.Iterator;
import java.util.List;
import k52.C38735q;
import ke.ClientSideAnalytics;
import kotlin.C53512x1;
import kotlin.InterfaceC53434f1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.cx0;
import md3.AbstractC52073a;
import md3.AbstractC52077e;
import p165d1.C21061g;
import p396l2.C42769r;
import p396l2.InterfaceC42755d;
import p415lq.ClientActionFragment;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p714wr.FlightsFaresInformation;
import p714wr.FlightsFaresScrollAnalytics;
import p760y0.SnapshotStateMap;
import q52.C61979a;
import s72.C68042r;
import tz2.InterfaceC74590v;
import xv3.InterfaceC84103o0;

/* compiled from: FlightsFaresInformation.kt */
@Metadata(m122959d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u001aÛ\u0001\u0010\u001c\u001a\u00020\u000e2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00042\u0006\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0016\b\u0002\u0010\u000f\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r\u0018\u00010\f2\b\b\u0002\u0010\u0011\u001a\u00020\u00102$\b\u0002\u0010\u0014\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u00102\b\b\u0002\u0010\u0016\u001a\u00020\u00062\b\b\u0002\u0010\u0017\u001a\u00020\u00062\u001c\b\u0002\u0010\u001a\u001a\u0016\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00182\b\b\u0002\u0010\u001b\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u001c\u0010\u001d\u001a!\u0010\u001e\u001a\u00020\u000e2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u001e\u0010\u001f\u001a¯\u0001\u0010%\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u00022\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00042\b\u0010!\u001a\u0004\u0018\u00010 2\u0006\u0010\t\u001a\u00020\b2\u0014\u0010\u000f\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r\u0018\u00010\f2\b\b\u0002\u0010#\u001a\u00020\"2\b\b\u0002\u0010\u0015\u001a\u00020\u00102\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u0016\u001a\u00020\u00062\b\b\u0002\u0010\u001b\u001a\u00020\u00062\"\b\u0002\u0010\u0014\u001a\u001c\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0012H\u0003¢\u0006\u0004\b%\u0010&\u001a\u001f\u0010)\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b)\u0010*\u001a\u0013\u0010+\u001a\u00020\"*\u00020\u0002H\u0003¢\u0006\u0004\b+\u0010,¨\u00060²\u0006\u000e\u0010-\u001a\u00020\u00108\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010.\u001a\u00020\u00108\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010/\u001a\u00020\u00108\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lwr/w7;", "data", "Ly0/x;", "", "", "dialogState", "Le52/h;", "actionHandler", "Lh52/d;", "fareCardPaddingConfig", "", "Lkotlin/Function0;", "", "actionsOnClick", "", "initialPageIndex", "Lkotlin/Function3;", "Llq/j;", "onToggleStatusChanged", "selectedTabIndex", "isVariantPriceCTAPlacement", "isVerticalScroll", "Lkotlin/Function2;", "", "onFabScrollToInfo", "shouldHighlightFare", "l", "(Landroidx/compose/ui/Modifier;Lwr/w7;Ly0/x;Le52/h;Lh52/d;Ljava/util/List;ILkotlin/jvm/functions/Function3;IZZLkotlin/jvm/functions/Function2;ZLandroidx/compose/runtime/a;III)V", "w", "(Landroidx/compose/ui/Modifier;Lwr/w7;Landroidx/compose/runtime/a;II)V", "Lwr/w7$b;", "fareInfo", "Ll2/h;", "minHeight", "Lmd0/cx0;", "j", "(Lwr/w7;Ly0/x;Lwr/w7$b;Le52/h;Ljava/util/List;FILh52/d;ZZLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;III)V", "Ltz2/v;", "tracking", "C", "(Lwr/w7;Ltz2/v;)V", "B", "(Lwr/w7;Landroidx/compose/runtime/a;I)F", "previousVisibleFareIndex", OTUXParamsKeys.OT_UX_HEIGHT, OTUXParamsKeys.OT_UX_WIDTH, "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: k52.q */
/* loaded from: classes19.dex */
public final class C38735q {

    /* compiled from: FlightsFaresInformation.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.internal.flightsDetailsAndFares.flightsFareInformation.FlightsFaresInformationKt$FlightsFaresInformation$1$1", m123675f = "FlightsFaresInformation.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: k52.q$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f149854d;

        /* renamed from: e */
        public final /* synthetic */ FlightsFaresInformation f149855e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f149856f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(FlightsFaresInformation flightsFaresInformation, InterfaceC74590v interfaceC74590v, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f149855e = flightsFaresInformation;
            this.f149856f = interfaceC74590v;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f149855e, this.f149856f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f149854d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C38735q.m115816C(this.f149855e, this.f149856f);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: FlightsFaresInformation.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: k52.q$b */
    public static final class b implements Function4<Integer, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ FlightsFaresInformation f149857d;

        /* renamed from: e */
        public final /* synthetic */ SnapshotStateMap<String, Boolean> f149858e;

        /* renamed from: f */
        public final /* synthetic */ C24064h f149859f;

        /* renamed from: g */
        public final /* synthetic */ List<Function0<Unit>> f149860g;

        /* renamed from: h */
        public final /* synthetic */ int f149861h;

        /* renamed from: i */
        public final /* synthetic */ FareCardPaddingConfig f149862i;

        /* renamed from: j */
        public final /* synthetic */ boolean f149863j;

        /* renamed from: k */
        public final /* synthetic */ boolean f149864k;

        /* renamed from: l */
        public final /* synthetic */ Function3<Boolean, ClientActionFragment, String, Unit> f149865l;

        /* JADX WARN: Multi-variable type inference failed */
        public b(FlightsFaresInformation flightsFaresInformation, SnapshotStateMap<String, Boolean> snapshotStateMap, C24064h c24064h, List<? extends Function0<Unit>> list, int i14, FareCardPaddingConfig fareCardPaddingConfig, boolean z14, boolean z15, Function3<? super Boolean, ? super ClientActionFragment, ? super String, Unit> function3) {
            this.f149857d = flightsFaresInformation;
            this.f149858e = snapshotStateMap;
            this.f149859f = c24064h;
            this.f149860g = list;
            this.f149861h = i14;
            this.f149862i = fareCardPaddingConfig;
            this.f149863j = z14;
            this.f149864k = z15;
            this.f149865l = function3;
        }

        /* renamed from: h */
        public static final Unit m115844h(Function3 function3, FlightsFaresInformation flightsFaresInformation, int i14, boolean z14, ClientActionFragment clientAction, cx0 fareState) {
            Intrinsics.checkNotNullParameter(clientAction, "clientAction");
            Intrinsics.checkNotNullParameter(fareState, "fareState");
            if (function3 != null) {
                function3.invoke(Boolean.valueOf(z14), clientAction, C61979a.m193305c(flightsFaresInformation.m255402c().get(i14), fareState));
            }
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m115845g(final int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
            int i17;
            if ((i16 & 6) == 0) {
                i17 = i16 | (interfaceC3048a.mo12283y(i14) ? 4 : 2);
            } else {
                i17 = i16;
            }
            if ((i16 & 48) == 0) {
                i17 |= interfaceC3048a.mo12283y(i15) ? 32 : 16;
            }
            if ((i17 & 147) == 146 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-403559945, i17, -1, "com.eg.shareduicomponents.flights.internal.flightsDetailsAndFares.flightsFareInformation.FlightsFaresInformation.<anonymous>.<anonymous> (FlightsFaresInformation.kt:185)");
            }
            Object objX0 = CollectionsKt.m123365x0(this.f149857d.m255402c(), i14);
            final FlightsFaresInformation flightsFaresInformation = this.f149857d;
            SnapshotStateMap<String, Boolean> snapshotStateMap = this.f149858e;
            int i18 = i17;
            C24064h c24064h = this.f149859f;
            List<Function0<Unit>> list = this.f149860g;
            int i19 = this.f149861h;
            FareCardPaddingConfig fareCardPaddingConfig = this.f149862i;
            boolean z14 = this.f149863j;
            boolean z15 = this.f149864k;
            final Function3<Boolean, ClientActionFragment, String, Unit> function3 = this.f149865l;
            FlightsFaresInformation.Fare fare = (FlightsFaresInformation.Fare) objX0;
            float fMo6764w = ((InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g())).mo6764w(i15);
            interfaceC3048a.mo12271u(56443902);
            boolean zMo12268t = ((i18 & 14) == 4) | interfaceC3048a.mo12268t(function3) | interfaceC3048a.mo12203Q(flightsFaresInformation);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function3() { // from class: k52.r
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return C38735q.b.m115844h(function3, flightsFaresInformation, i14, ((Boolean) obj).booleanValue(), (ClientActionFragment) obj2, (cx0) obj3);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C38735q.m115826j(flightsFaresInformation, snapshotStateMap, fare, c24064h, list, fMo6764w, i19, fareCardPaddingConfig, z14, z15, (Function3) objMo12199O, interfaceC3048a, 0, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(Integer num, Integer num2, InterfaceC3048a interfaceC3048a, Integer num3) {
            m115845g(num.intValue(), num2.intValue(), interfaceC3048a, num3.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: B */
    public static final float m115815B(FlightsFaresInformation flightsFaresInformation, InterfaceC3048a interfaceC3048a, int i14) {
        float fM48120B5;
        interfaceC3048a.mo12271u(2016245795);
        if (C3049b.m12463J()) {
            C3049b.m12472S(2016245795, i14, -1, "com.eg.shareduicomponents.flights.internal.flightsDetailsAndFares.flightsFareInformation.getHeadingSpacing (FlightsFaresInformation.kt:281)");
        }
        if (flightsFaresInformation.getHeading() == null && flightsFaresInformation.getSubheading() == null) {
            interfaceC3048a.mo12271u(796351423);
            fM48120B5 = C18518c.f60317a.m48461s5(interfaceC3048a, C18518c.f60318b);
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(796309759);
            fM48120B5 = C18518c.f60317a.m48120B5(interfaceC3048a, C18518c.f60318b);
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fM48120B5;
    }

    /* renamed from: C */
    public static final void m115816C(FlightsFaresInformation flightsFaresInformation, InterfaceC74590v interfaceC74590v) {
        Iterator<T> it = flightsFaresInformation.m255401b().iterator();
        while (it.hasNext()) {
            C68042r.m213549l(interfaceC74590v, ((FlightsFaresInformation.CurrentDisplayAnalytic) it.next()).getClientSideAnalytics());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0271  */
    /* JADX WARN: Removed duplicated region for block: B:168:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00fb  */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m115826j(final p714wr.FlightsFaresInformation r32, p760y0.SnapshotStateMap<java.lang.String, java.lang.Boolean> r33, final p714wr.FlightsFaresInformation.Fare r34, final e52.C24064h r35, final java.util.List<? extends kotlin.jvm.functions.Function0<kotlin.Unit>> r36, float r37, int r38, h52.FareCardPaddingConfig r39, boolean r40, boolean r41, kotlin.jvm.functions.Function3<? super java.lang.Boolean, ? super p415lq.ClientActionFragment, ? super md0.cx0, kotlin.Unit> r42, androidx.compose.runtime.InterfaceC3048a r43, final int r44, final int r45, final int r46) {
        /*
            Method dump skipped, instructions count: 644
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: k52.C38735q.m115826j(wr.w7, y0.x, wr.w7$b, e52.h, java.util.List, float, int, h52.d, boolean, boolean, kotlin.jvm.functions.Function3, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: k */
    public static final Unit m115827k(FlightsFaresInformation flightsFaresInformation, SnapshotStateMap snapshotStateMap, FlightsFaresInformation.Fare fare, C24064h c24064h, List list, float f14, int i14, FareCardPaddingConfig fareCardPaddingConfig, boolean z14, boolean z15, Function3 function3, int i15, int i16, int i17, InterfaceC3048a interfaceC3048a, int i18) {
        m115826j(flightsFaresInformation, snapshotStateMap, fare, c24064h, list, f14, i14, fareCardPaddingConfig, z14, z15, function3, interfaceC3048a, C53512x1.m167679a(i15 | 1), C53512x1.m167679a(i16), i17);
        return Unit.f159932a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0258  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x02ed  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x02f9  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x02fd  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x031e  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x032c  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x036a  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0376  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x037a  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x03a9  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x03ea  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0428  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0473  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x0862  */
    /* JADX WARN: Removed duplicated region for block: B:342:0x087a  */
    /* JADX WARN: Removed duplicated region for block: B:347:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0130  */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m115828l(androidx.compose.p019ui.Modifier r42, @org.jetbrains.annotations.NotNull final p714wr.FlightsFaresInformation r43, p760y0.SnapshotStateMap<java.lang.String, java.lang.Boolean> r44, @org.jetbrains.annotations.NotNull final e52.C24064h r45, h52.FareCardPaddingConfig r46, java.util.List<? extends kotlin.jvm.functions.Function0<kotlin.Unit>> r47, int r48, kotlin.jvm.functions.Function3<? super java.lang.Boolean, ? super p415lq.ClientActionFragment, ? super java.lang.String, kotlin.Unit> r49, int r50, boolean r51, boolean r52, kotlin.jvm.functions.Function2<? super java.lang.Float, ? super java.lang.Boolean, kotlin.Unit> r53, boolean r54, androidx.compose.runtime.InterfaceC3048a r55, final int r56, final int r57, final int r58) {
        /*
            Method dump skipped, instructions count: 2194
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: k52.C38735q.m115828l(androidx.compose.ui.Modifier, wr.w7, y0.x, e52.h, h52.d, java.util.List, int, kotlin.jvm.functions.Function3, int, boolean, boolean, kotlin.jvm.functions.Function2, boolean, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: m */
    public static final int m115829m(InterfaceC53434f1 interfaceC53434f1) {
        return interfaceC53434f1.getIntValue();
    }

    /* renamed from: n */
    public static final void m115830n(InterfaceC53434f1 interfaceC53434f1, int i14) {
        interfaceC53434f1.setIntValue(i14);
    }

    /* renamed from: o */
    public static final void m115831o(InterfaceC53449i1<Integer> interfaceC53449i1, int i14) {
        interfaceC53449i1.setValue(Integer.valueOf(i14));
    }

    /* renamed from: p */
    public static final void m115832p(InterfaceC53449i1<Integer> interfaceC53449i1, int i14) {
        interfaceC53449i1.setValue(Integer.valueOf(i14));
    }

    /* renamed from: q */
    public static final Unit m115833q(FlightsFaresInformation.Fare fare, InterfaceC53449i1 interfaceC53449i1, Function2 function2, int i14, InterfaceC53449i1 interfaceC53449i12, InterfaceC53449i1 interfaceC53449i13, InterfaceC3348w coordinates) {
        Intrinsics.checkNotNullParameter(coordinates, "coordinates");
        if (fare.getFlightsFareInformationCard().getIsSponsored()) {
            float fM61897n = C21061g.m61897n(C3350x.m14160e(coordinates));
            if (!((Boolean) interfaceC53449i1.getValue()).booleanValue()) {
                Boolean bool = Boolean.TRUE;
                interfaceC53449i1.setValue(bool);
                if (function2 != null) {
                    function2.invoke(Float.valueOf(fM61897n), bool);
                }
            }
        }
        if (i14 == 1 && !((Boolean) interfaceC53449i1.getValue()).booleanValue()) {
            float fM61897n2 = C21061g.m61897n(C3350x.m14161f(coordinates));
            int iM134845f = C42769r.m134845f(coordinates.mo14052b()) / 3;
            if (function2 != null) {
                function2.invoke(Float.valueOf(fM61897n2 - iM134845f), Boolean.FALSE);
            }
        }
        m115831o(interfaceC53449i12, C42769r.m134845f(coordinates.mo14052b()));
        m115832p(interfaceC53449i13, C42769r.m134846g(coordinates.mo14052b()));
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m115834r(Function3 function3, FlightsFaresInformation flightsFaresInformation, int i14, boolean z14, ClientActionFragment clientAction, cx0 fareState) {
        Intrinsics.checkNotNullParameter(clientAction, "clientAction");
        Intrinsics.checkNotNullParameter(fareState, "fareState");
        if (function3 != null) {
            function3.invoke(Boolean.valueOf(z14), clientAction, C61979a.m193305c(flightsFaresInformation.m255402c().get(i14), fareState));
        }
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final int m115835s(FlightsFaresInformation flightsFaresInformation) {
        return flightsFaresInformation.getTotalFareCount();
    }

    /* renamed from: t */
    public static final Unit m115836t(FlightsFaresInformation flightsFaresInformation, InterfaceC53449i1 interfaceC53449i1, InterfaceC74590v interfaceC74590v, InterfaceC53449i1 interfaceC53449i12, InterfaceC53434f1 interfaceC53434f1, int i14) {
        FlightsFaresScrollAnalytics.ScrollLeft scrollLeft;
        FlightsFaresScrollAnalytics.ScrollRight scrollRight;
        FlightsFaresInformation.FaresScrollAnalytics faresScrollAnalytics = flightsFaresInformation.getFaresScrollAnalytics();
        ClientSideAnalytics clientSideAnalytics = null;
        FlightsFaresScrollAnalytics flightsFaresScrollAnalytics = faresScrollAnalytics != null ? faresScrollAnalytics.getFlightsFaresScrollAnalytics() : null;
        if (!((Boolean) interfaceC53449i1.getValue()).booleanValue() && m115829m(interfaceC53434f1) > i14) {
            if (flightsFaresScrollAnalytics != null && (scrollRight = flightsFaresScrollAnalytics.getScrollRight()) != null) {
                clientSideAnalytics = scrollRight.getClientSideAnalytics();
            }
            C68042r.m213549l(interfaceC74590v, clientSideAnalytics);
            interfaceC53449i1.setValue(Boolean.TRUE);
        } else if (!((Boolean) interfaceC53449i12.getValue()).booleanValue() && m115829m(interfaceC53434f1) < i14) {
            if (flightsFaresScrollAnalytics != null && (scrollLeft = flightsFaresScrollAnalytics.getScrollLeft()) != null) {
                clientSideAnalytics = scrollLeft.getClientSideAnalytics();
            }
            C68042r.m213549l(interfaceC74590v, clientSideAnalytics);
            interfaceC53449i12.setValue(Boolean.TRUE);
        }
        m115830n(interfaceC53434f1, i14);
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m115837u(Function3 function3, FlightsFaresInformation flightsFaresInformation, boolean z14, ClientActionFragment clientAction, cx0 fareState) {
        Intrinsics.checkNotNullParameter(clientAction, "clientAction");
        Intrinsics.checkNotNullParameter(fareState, "fareState");
        if (function3 != null) {
            function3.invoke(Boolean.valueOf(z14), clientAction, C61979a.m193305c(flightsFaresInformation.m255402c().get(0), fareState));
        }
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final Unit m115838v(Modifier modifier, FlightsFaresInformation flightsFaresInformation, SnapshotStateMap snapshotStateMap, C24064h c24064h, FareCardPaddingConfig fareCardPaddingConfig, List list, int i14, Function3 function3, int i15, boolean z14, boolean z15, Function2 function2, boolean z16, int i16, int i17, int i18, InterfaceC3048a interfaceC3048a, int i19) {
        m115828l(modifier, flightsFaresInformation, snapshotStateMap, c24064h, fareCardPaddingConfig, list, i14, function3, i15, z14, z15, function2, z16, interfaceC3048a, C53512x1.m167679a(i16 | 1), C53512x1.m167679a(i17), i18);
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final void m115839w(Modifier modifier, final FlightsFaresInformation flightsFaresInformation, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        final Modifier modifier3;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(49429819);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
            modifier2 = modifier;
        } else if ((i14 & 6) == 0) {
            modifier2 = modifier;
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier2) ? 4 : 2) | i14;
        } else {
            modifier2 = modifier;
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(flightsFaresInformation) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
        } else {
            modifier3 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(49429819, i16, -1, "com.eg.shareduicomponents.flights.internal.flightsDetailsAndFares.flightsFareInformation.FlightsFaresInformationHeaders (FlightsFaresInformation.kt:216)");
            }
            String heading = flightsFaresInformation.getHeading();
            interfaceC3048aMo12172C.mo12271u(1888901029);
            if (heading != null) {
                Modifier modifierM15206a = C3519q2.m15206a(modifier3, "Heading");
                interfaceC3048aMo12172C.mo12271u(-1376438240);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: k52.n
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C38735q.m115840x((InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C18400a1.m45685a(C77028m.m241498f(modifierM15206a, false, (Function1) objMo12199O, 1, null), new EGDSTypographyAttributes(heading, null, false, null, null, 0, 62, null), AbstractC52077e.g.f208213b, interfaceC3048aMo12172C, (EGDSTypographyAttributes.f58720g << 3) | (AbstractC52077e.g.f208222k << 6), 0);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            String subheading = flightsFaresInformation.getSubheading();
            if (subheading != null) {
                C18465v0.m46468a(subheading, new AbstractC52073a.c(null, null, 0, null, 15, null), C3519q2.m15206a(modifier3, "Subheading"), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.c.f208127f << 3, 56);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: k52.o
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C38735q.m115841y(modifier3, flightsFaresInformation, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: x */
    public static final Unit m115840x(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241667v(semantics);
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final Unit m115841y(Modifier modifier, FlightsFaresInformation flightsFaresInformation, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m115839w(modifier, flightsFaresInformation, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
