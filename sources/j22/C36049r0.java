package j22;

import a03.InterfaceC0087n;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bk0.ViewMetadata;
import du3.C23268a;
import iz2.InterfaceC35841c;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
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
import ma.AbstractC46506w0;
import md0.ContextInput;
import p699wb.FlightDelayBenefitPageQuery;
import uz2.AbstractC76863d;
import uz2.EnumC76865f;
import vz2.AbstractC78634e;
import wz2.EnumC81214a;
import xv3.InterfaceC84103o0;

/* compiled from: QueryComponents_FlightDelayBenefits.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aç\u0001\u0010\u001c\u001a\u00020\u00152\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00022\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00022\u0010\b\u0002\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\u0014\b\u0002\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u00132\b\b\u0002\u0010\u0017\u001a\u00020\u00032\b\b\u0002\u0010\u0018\u001a\u00020\u00032\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00150\u00192\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00150\u0013H\u0007¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Lmd0/u40;", "context", "Lma/w0;", "", "flightRegistrationId", "orderId", "Lmd0/cy0;", "source", "Lmd0/hy0;", "pageOrigin", "redirectUrl", "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "Lvz2/e;", "batching", "", "enableAutoPersistedQueries", "Lkotlin/Function1;", "", "", "onError", "componentId", "viewModelCreationKey", "Lkotlin/Function0;", "onBackPress", "openLink", "b", "(Lmd0/u40;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lwz2/a;Luz2/f;Lvz2/e;ZLkotlin/jvm/functions/Function3;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;III)V", "loyalty_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: j22.r0 */
/* loaded from: classes19.dex */
public final class C36049r0 {

    /* compiled from: QueryComponents_FlightDelayBenefits.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.fdb.QueryComponents_FlightDelayBenefitsKt$FlightDelayBenefits$1$1", m123675f = "QueryComponents_FlightDelayBenefits.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: j22.r0$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f138142d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0087n<FlightDelayBenefitPageQuery.Data> f138143e;

        /* renamed from: f */
        public final /* synthetic */ FlightDelayBenefitPageQuery f138144f;

        /* renamed from: g */
        public final /* synthetic */ EnumC81214a f138145g;

        /* renamed from: h */
        public final /* synthetic */ EnumC76865f f138146h;

        /* renamed from: i */
        public final /* synthetic */ ViewMetadata f138147i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC0087n<FlightDelayBenefitPageQuery.Data> interfaceC0087n, FlightDelayBenefitPageQuery flightDelayBenefitPageQuery, EnumC81214a enumC81214a, EnumC76865f enumC76865f, ViewMetadata viewMetadata, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f138143e = interfaceC0087n;
            this.f138144f = flightDelayBenefitPageQuery;
            this.f138145g = enumC81214a;
            this.f138146h = enumC76865f;
            this.f138147i = viewMetadata;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f138143e, this.f138144f, this.f138145g, this.f138146h, this.f138147i, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f138142d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f138143e.mo242w(this.f138144f, this.f138145g, this.f138146h, false, this.f138147i);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: QueryComponents_FlightDelayBenefits.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: j22.r0$b */
    public static final class b implements Function4<Modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends FlightDelayBenefitPageQuery.Data>>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53426d3<AbstractC76863d<FlightDelayBenefitPageQuery.Data>> f138148d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC46506w0<String> f138149e;

        /* renamed from: f */
        public final /* synthetic */ AbstractC46506w0<String> f138150f;

        /* renamed from: g */
        public final /* synthetic */ Function0<Unit> f138151g;

        /* renamed from: h */
        public final /* synthetic */ Function1<String, Unit> f138152h;

        /* renamed from: i */
        public final /* synthetic */ c f138153i;

        /* JADX WARN: Multi-variable type inference failed */
        public b(InterfaceC53426d3<? extends AbstractC76863d<FlightDelayBenefitPageQuery.Data>> interfaceC53426d3, AbstractC46506w0<String> abstractC46506w0, AbstractC46506w0<String> abstractC46506w02, Function0<Unit> function0, Function1<? super String, Unit> function1, c cVar) {
            this.f138148d = interfaceC53426d3;
            this.f138149e = abstractC46506w0;
            this.f138150f = abstractC46506w02;
            this.f138151g = function0;
            this.f138152h = function1;
            this.f138153i = cVar;
        }

        /* renamed from: a */
        public final void m107855a(Modifier unused$var$, InterfaceC53426d3<? extends AbstractC76863d<FlightDelayBenefitPageQuery.Data>> unused$var$2, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(unused$var$, "$unused$var$");
            Intrinsics.checkNotNullParameter(unused$var$2, "$unused$var$");
            if ((i14 & 129) == 128 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-216143005, i14, -1, "com.eg.shareduicomponents.fdb.FlightDelayBenefits.<anonymous> (QueryComponents_FlightDelayBenefits.kt:109)");
            }
            C36029h0.m107768p(this.f138148d, this.f138149e, this.f138150f, this.f138151g, this.f138152h, this.f138153i, interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier, InterfaceC53426d3<? extends AbstractC76863d<? extends FlightDelayBenefitPageQuery.Data>> interfaceC53426d3, InterfaceC3048a interfaceC3048a, Integer num) {
            m107855a(modifier, interfaceC53426d3, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: QueryComponents_FlightDelayBenefits.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0005\u001a\u00020\u0004H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0007¨\u0006\b"}, m122960d2 = {"j22/r0$c", "Liz2/c;", "Luz2/f;", "fetchStrategy", "", "invoke", "(Luz2/f;)V", "()V", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: j22.r0$c */
    public static final class c implements InterfaceC35841c {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC0087n<FlightDelayBenefitPageQuery.Data> f138154a;

        /* renamed from: b */
        public final /* synthetic */ FlightDelayBenefitPageQuery f138155b;

        /* renamed from: c */
        public final /* synthetic */ EnumC81214a f138156c;

        /* renamed from: d */
        public final /* synthetic */ ViewMetadata f138157d;

        /* renamed from: e */
        public final /* synthetic */ EnumC76865f f138158e;

        public c(InterfaceC0087n<FlightDelayBenefitPageQuery.Data> interfaceC0087n, FlightDelayBenefitPageQuery flightDelayBenefitPageQuery, EnumC81214a enumC81214a, ViewMetadata viewMetadata, EnumC76865f enumC76865f) {
            this.f138154a = interfaceC0087n;
            this.f138155b = flightDelayBenefitPageQuery;
            this.f138156c = enumC81214a;
            this.f138157d = viewMetadata;
            this.f138158e = enumC76865f;
        }

        @Override // iz2.InterfaceC35841c
        public void invoke(EnumC76865f fetchStrategy) {
            Intrinsics.checkNotNullParameter(fetchStrategy, "fetchStrategy");
            this.f138154a.mo242w(this.f138155b, this.f138156c, fetchStrategy, true, this.f138157d);
        }

        @Override // iz2.InterfaceC35841c
        public void invoke() {
            this.f138154a.mo242w(this.f138155b, this.f138156c, this.f138158e, true, this.f138157d);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:268:0x0417  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x0419  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x041f  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x0421  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x0435  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x0454  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x0489  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x0513  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x012a  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m107853b(md0.ContextInput r33, ma.AbstractC46506w0<java.lang.String> r34, ma.AbstractC46506w0<java.lang.String> r35, ma.AbstractC46506w0<? extends md0.cy0> r36, ma.AbstractC46506w0<? extends md0.hy0> r37, ma.AbstractC46506w0<java.lang.String> r38, wz2.EnumC81214a r39, uz2.EnumC76865f r40, vz2.AbstractC78634e r41, boolean r42, kotlin.jvm.functions.Function3<? super java.lang.Throwable, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r43, java.lang.String r44, java.lang.String r45, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r46, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r47, androidx.compose.runtime.InterfaceC3048a r48, final int r49, final int r50, final int r51) {
        /*
            Method dump skipped, instructions count: 1351
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: j22.C36049r0.m107853b(md0.u40, ma.w0, ma.w0, ma.w0, ma.w0, ma.w0, wz2.a, uz2.f, vz2.e, boolean, kotlin.jvm.functions.Function3, java.lang.String, java.lang.String, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: c */
    public static final Unit m107854c(ContextInput contextInput, AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, AbstractC46506w0 abstractC46506w04, AbstractC46506w0 abstractC46506w05, EnumC81214a enumC81214a, EnumC76865f enumC76865f, AbstractC78634e abstractC78634e, boolean z14, Function3 function3, String str, String str2, Function0 function0, Function1 function1, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m107853b(contextInput, abstractC46506w0, abstractC46506w02, abstractC46506w03, abstractC46506w04, abstractC46506w05, enumC81214a, enumC76865f, abstractC78634e, z14, function3, str, str2, function0, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }
}
