package n62;

import a03.InterfaceC0087n;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bk0.ViewMetadata;
import du3.C23268a;
import hr.FlightsMerchHubLoadingQuery;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.FlightsAncillaryCriteriaInput;
import p62.PostAncillaryActionsModel;
import p62.PostAncillaryErrorDialogButtonModel;
import p760y0.SnapshotStateMap;
import q22.AncillaryCardActions;
import uz2.AbstractC76863d;
import uz2.EnumC76865f;
import vz2.AbstractC78634e;
import wz2.EnumC81214a;
import xv3.InterfaceC84103o0;

/* compiled from: QueryComponents_PostAncillaryMerchPageLoadingCall.kt */
@Metadata(m122959d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aÉ\u0001\u0010!\u001a\u00020\u00112\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\u0014\b\u0002\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f2\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u00182\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\r0\u001b2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001fH\u0007¢\u0006\u0004\b!\u0010\"¨\u0006#"}, m122960d2 = {"Lmd0/b01;", "ancillaryCriteria", "Lmd0/u40;", "context", "Lma/w0;", "Lmd0/jz0;", "tripInfoData", "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "Lvz2/e;", "batching", "", "enableAutoPersistedQueries", "Lkotlin/Function1;", "", "", "onError", "", "componentId", "viewModelCreationKey", "tripId", "refreshPostAncillaryCards", "Lq22/f;", "ancillaryCardSeatActions", "ancillaryCardBagActions", "Ly0/x;", "dialogState", "Lp62/c;", "postAncillaryErrorDialogButtonModel", "Lp62/b;", "postAncillaryMerchLoadingActions", "b", "(Lmd0/b01;Lmd0/u40;Lma/w0;Lwz2/a;Luz2/f;Lvz2/e;ZLkotlin/jvm/functions/Function3;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLq22/f;Lq22/f;Ly0/x;Lp62/c;Lp62/b;Landroidx/compose/runtime/a;III)V", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: n62.f1 */
/* loaded from: classes19.dex */
public final class C53751f1 {

    /* compiled from: QueryComponents_PostAncillaryMerchPageLoadingCall.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.postancillary.QueryComponents_PostAncillaryMerchPageLoadingCallKt$PostAncillaryMerchPageLoadingCall$1$1", m123675f = "QueryComponents_PostAncillaryMerchPageLoadingCall.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: n62.f1$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f215398d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0087n<FlightsMerchHubLoadingQuery.Data> f215399e;

        /* renamed from: f */
        public final /* synthetic */ FlightsMerchHubLoadingQuery f215400f;

        /* renamed from: g */
        public final /* synthetic */ EnumC81214a f215401g;

        /* renamed from: h */
        public final /* synthetic */ EnumC76865f f215402h;

        /* renamed from: i */
        public final /* synthetic */ ViewMetadata f215403i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC0087n<FlightsMerchHubLoadingQuery.Data> interfaceC0087n, FlightsMerchHubLoadingQuery flightsMerchHubLoadingQuery, EnumC81214a enumC81214a, EnumC76865f enumC76865f, ViewMetadata viewMetadata, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f215399e = interfaceC0087n;
            this.f215400f = flightsMerchHubLoadingQuery;
            this.f215401g = enumC81214a;
            this.f215402h = enumC76865f;
            this.f215403i = viewMetadata;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f215399e, this.f215400f, this.f215401g, this.f215402h, this.f215403i, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f215398d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f215399e.mo242w(this.f215400f, this.f215401g, this.f215402h, false, this.f215403i);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: QueryComponents_PostAncillaryMerchPageLoadingCall.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: n62.f1$b */
    public static final class b implements Function4<Modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends FlightsMerchHubLoadingQuery.Data>>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53426d3<AbstractC76863d<FlightsMerchHubLoadingQuery.Data>> f215404d;

        /* renamed from: e */
        public final /* synthetic */ String f215405e;

        /* renamed from: f */
        public final /* synthetic */ boolean f215406f;

        /* renamed from: g */
        public final /* synthetic */ AncillaryCardActions f215407g;

        /* renamed from: h */
        public final /* synthetic */ AncillaryCardActions f215408h;

        /* renamed from: i */
        public final /* synthetic */ SnapshotStateMap<String, Boolean> f215409i;

        /* renamed from: j */
        public final /* synthetic */ PostAncillaryErrorDialogButtonModel f215410j;

        /* renamed from: k */
        public final /* synthetic */ PostAncillaryActionsModel f215411k;

        /* JADX WARN: Multi-variable type inference failed */
        public b(InterfaceC53426d3<? extends AbstractC76863d<FlightsMerchHubLoadingQuery.Data>> interfaceC53426d3, String str, boolean z14, AncillaryCardActions ancillaryCardActions, AncillaryCardActions ancillaryCardActions2, SnapshotStateMap<String, Boolean> snapshotStateMap, PostAncillaryErrorDialogButtonModel postAncillaryErrorDialogButtonModel, PostAncillaryActionsModel postAncillaryActionsModel) {
            this.f215404d = interfaceC53426d3;
            this.f215405e = str;
            this.f215406f = z14;
            this.f215407g = ancillaryCardActions;
            this.f215408h = ancillaryCardActions2;
            this.f215409i = snapshotStateMap;
            this.f215410j = postAncillaryErrorDialogButtonModel;
            this.f215411k = postAncillaryActionsModel;
        }

        /* renamed from: a */
        public final void m168474a(Modifier unused$var$, InterfaceC53426d3<? extends AbstractC76863d<FlightsMerchHubLoadingQuery.Data>> unused$var$2, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(unused$var$, "$unused$var$");
            Intrinsics.checkNotNullParameter(unused$var$2, "$unused$var$");
            if ((i14 & 129) == 128 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1546246056, i14, -1, "com.eg.shareduicomponents.flights.postancillary.PostAncillaryMerchPageLoadingCall.<anonymous> (QueryComponents_PostAncillaryMerchPageLoadingCall.kt:100)");
            }
            C53763l0.m168503o(this.f215404d, this.f215405e, this.f215406f, this.f215407g, this.f215408h, this.f215409i, this.f215410j, this.f215411k, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends FlightsMerchHubLoadingQuery.Data>> interfaceC53426d3, InterfaceC3048a interfaceC3048a, Integer num) {
            m168474a(modifier, interfaceC53426d3, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0298  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x02a5  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x02ad  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x02b8  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x02bf  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x02d0  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x02de  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0310  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0368  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x036a  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0374  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0376  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x0393  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x03b9  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x03ee  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0476  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x048e  */
    /* JADX WARN: Removed duplicated region for block: B:273:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0144  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m168472b(@org.jetbrains.annotations.NotNull final md0.FlightsAncillaryCriteriaInput r36, md0.ContextInput r37, ma.AbstractC46506w0<md0.FlightTripInfoDataInput> r38, wz2.EnumC81214a r39, uz2.EnumC76865f r40, vz2.AbstractC78634e r41, boolean r42, kotlin.jvm.functions.Function3<? super java.lang.Throwable, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r43, java.lang.String r44, java.lang.String r45, @org.jetbrains.annotations.NotNull final java.lang.String r46, final boolean r47, @org.jetbrains.annotations.NotNull final q22.AncillaryCardActions r48, @org.jetbrains.annotations.NotNull final q22.AncillaryCardActions r49, @org.jetbrains.annotations.NotNull final p760y0.SnapshotStateMap<java.lang.String, java.lang.Boolean> r50, @org.jetbrains.annotations.NotNull final p62.PostAncillaryErrorDialogButtonModel r51, @org.jetbrains.annotations.NotNull final p62.PostAncillaryActionsModel r52, androidx.compose.runtime.InterfaceC3048a r53, final int r54, final int r55, final int r56) {
        /*
            Method dump skipped, instructions count: 1202
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: n62.C53751f1.m168472b(md0.b01, md0.u40, ma.w0, wz2.a, uz2.f, vz2.e, boolean, kotlin.jvm.functions.Function3, java.lang.String, java.lang.String, java.lang.String, boolean, q22.f, q22.f, y0.x, p62.c, p62.b, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: c */
    public static final Unit m168473c(FlightsAncillaryCriteriaInput flightsAncillaryCriteriaInput, ContextInput contextInput, AbstractC46506w0 abstractC46506w0, EnumC81214a enumC81214a, EnumC76865f enumC76865f, AbstractC78634e abstractC78634e, boolean z14, Function3 function3, String str, String str2, String str3, boolean z15, AncillaryCardActions ancillaryCardActions, AncillaryCardActions ancillaryCardActions2, SnapshotStateMap snapshotStateMap, PostAncillaryErrorDialogButtonModel postAncillaryErrorDialogButtonModel, PostAncillaryActionsModel postAncillaryActionsModel, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m168472b(flightsAncillaryCriteriaInput, contextInput, abstractC46506w0, enumC81214a, enumC76865f, abstractC78634e, z14, function3, str, str2, str3, z15, ancillaryCardActions, ancillaryCardActions2, snapshotStateMap, postAncillaryErrorDialogButtonModel, postAncillaryActionsModel, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }
}
