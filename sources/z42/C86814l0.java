package z42;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import c32.EnumC7468c;
import c52.C7528h;
import c52.FlightsJourneySummaryHeadingData;
import c52.FlightsJourneySummaryHelper;
import c52.FlightsJourneySummaryLoadedData;
import du3.C23268a;
import java.util.List;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import l62.C43117k1;
import p452nq.FlightsJourneySummaryLoadedQuery;
import uz2.AbstractC76863d;
import xv3.InterfaceC84103o0;

/* compiled from: FlightsJourneySummaryLoaded.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001aG\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\u0010\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lc52/f;", "dataHelper", "", "Lc52/d;", "preloadingState", "", "tripType", "Ll62/k1;", "viewModel", "", "isExpanded", "", "b", "(Lc52/f;Ljava/util/List;Ljava/lang/String;Ll62/k1;ZLandroidx/compose/runtime/a;II)V", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: z42.l0 */
/* loaded from: classes19.dex */
public final class C86814l0 {

    /* compiled from: FlightsJourneySummaryLoaded.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.flightsinfosite.journeysummary.FlightsJourneySummaryLoadedKt$FlightsJourneySummaryLoaded$1$1", m123675f = "FlightsJourneySummaryLoaded.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: z42.l0$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f358446d;

        /* renamed from: e */
        public final /* synthetic */ C43117k1 f358447e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C43117k1 c43117k1, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f358447e = c43117k1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f358447e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f358446d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f358447e.m135901P3(true);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: FlightsJourneySummaryLoaded.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: z42.l0$b */
    public static final class b implements Function4<Modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends FlightsJourneySummaryLoadedQuery.Data>>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ FlightsJourneySummaryHelper f358448d;

        /* renamed from: e */
        public final /* synthetic */ C43117k1 f358449e;

        /* renamed from: f */
        public final /* synthetic */ List<FlightsJourneySummaryHeadingData> f358450f;

        /* renamed from: g */
        public final /* synthetic */ String f358451g;

        /* renamed from: h */
        public final /* synthetic */ boolean f358452h;

        public b(FlightsJourneySummaryHelper flightsJourneySummaryHelper, C43117k1 c43117k1, List<FlightsJourneySummaryHeadingData> list, String str, boolean z14) {
            this.f358448d = flightsJourneySummaryHelper;
            this.f358449e = c43117k1;
            this.f358450f = list;
            this.f358451g = str;
            this.f358452h = z14;
        }

        /* renamed from: a */
        public final void m272548a(Modifier unused$var$, InterfaceC53426d3<? extends AbstractC76863d<FlightsJourneySummaryLoadedQuery.Data>> state, InterfaceC3048a interfaceC3048a, int i14) {
            InterfaceC3048a interfaceC3048a2;
            Intrinsics.checkNotNullParameter(unused$var$, "$unused$var$");
            Intrinsics.checkNotNullParameter(state, "state");
            if ((i14 & 48) == 0) {
                i14 |= interfaceC3048a.mo12268t(state) ? 32 : 16;
            }
            if ((i14 & 145) == 144 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1385084665, i14, -1, "com.eg.shareduicomponents.flights.flightsinfosite.journeysummary.FlightsJourneySummaryLoaded.<anonymous> (FlightsJourneySummaryLoaded.kt:32)");
            }
            AbstractC76863d<FlightsJourneySummaryLoadedQuery.Data> value = state.getValue();
            if (value instanceof AbstractC76863d.Error) {
                interfaceC3048a.mo12271u(1205867674);
                interfaceC3048a.mo12262r();
                this.f358448d.m31484b().invoke();
            } else if (value instanceof AbstractC76863d.Success) {
                interfaceC3048a.mo12271u(1205990868);
                FlightsJourneySummaryLoadedQuery.Data dataMo240752a = state.getValue().mo240752a();
                List<FlightsJourneySummaryLoadedData> listM31506o = dataMo240752a != null ? C7528h.m31506o(dataMo240752a) : null;
                if (listM31506o == null) {
                    interfaceC3048a2 = interfaceC3048a;
                } else {
                    String str = this.f358451g;
                    FlightsJourneySummaryHelper flightsJourneySummaryHelper = this.f358448d;
                    interfaceC3048a2 = interfaceC3048a;
                    C86806h0.m272481d0(listM31506o, str, flightsJourneySummaryHelper.getActionHandler(), Boolean.valueOf(this.f358452h), flightsJourneySummaryHelper.m31485c(), interfaceC3048a2, 0, 0);
                }
                this.f358449e.m135897L3().invoke(EnumC7468c.f38592e);
                interfaceC3048a2.mo12262r();
            } else {
                if (!(value instanceof AbstractC76863d.Loading)) {
                    interfaceC3048a.mo12271u(-1208027940);
                    interfaceC3048a.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048a.mo12271u(1206629034);
                List<FlightsJourneySummaryHeadingData> list = this.f358450f;
                if (list != null) {
                    C86820o0.m272553e(this.f358451g, list, interfaceC3048a, 0, 0);
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048a.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends FlightsJourneySummaryLoadedQuery.Data>> interfaceC53426d3, InterfaceC3048a interfaceC3048a, Integer num) {
            m272548a(modifier, interfaceC53426d3, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:103:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x018f  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m272546b(@org.jetbrains.annotations.NotNull final c52.FlightsJourneySummaryHelper r17, final java.util.List<c52.FlightsJourneySummaryHeadingData> r18, final java.lang.String r19, l62.C43117k1 r20, boolean r21, androidx.compose.runtime.InterfaceC3048a r22, final int r23, final int r24) {
        /*
            Method dump skipped, instructions count: 426
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: z42.C86814l0.m272546b(c52.f, java.util.List, java.lang.String, l62.k1, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: c */
    public static final Unit m272547c(FlightsJourneySummaryHelper flightsJourneySummaryHelper, List list, String str, C43117k1 c43117k1, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m272546b(flightsJourneySummaryHelper, list, str, c43117k1, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
