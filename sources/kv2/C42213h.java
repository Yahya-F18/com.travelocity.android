package kv2;

import a03.InterfaceC0087n;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import du3.C23268a;
import hc0.SharedUIAndroid_TripsPrimersCustomerNotificationQuery;
import iz2.InterfaceC35841c;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.z04;
import org.jetbrains.annotations.NotNull;
import rz2.C66892f0;
import tv2.C74250m;
import uz2.EnumC76865f;
import vj0.InterfaceC77835d;
import vz2.AbstractC78634e;
import wt2.InterfaceC80868c;
import wz2.EnumC81214a;
import xv3.InterfaceC84103o0;

/* compiled from: TripsPrimersCustomerNotification.kt */
@Metadata(m122959d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a%\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a3\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\fH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001aU\u0010\u001d\u001a\u00020\u001b2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0014\b\u0002\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0\u0019H\u0007¢\u0006\u0004\b\u001d\u0010\u001e\u001aM\u0010$\u001a\u00020\u001b2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\u0012\u0010!\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050 0\u001f2\b\b\u0002\u0010#\u001a\u00020\"2\u0014\b\u0002\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0\u0019H\u0007¢\u0006\u0004\b$\u0010%\u001a?\u0010&\u001a\u00020\u001b2\u0006\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b&\u0010'¨\u0006)²\u0006\f\u0010(\u001a\u00020\"8\nX\u008a\u0084\u0002"}, m122960d2 = {"Lvz2/e;", "batching", "", "viewModelKey", "La03/n;", "Lhc0/b$c;", "s", "(Lvz2/e;Ljava/lang/String;Landroidx/compose/runtime/a;I)La03/n;", "Lmd0/u40;", "context", "Lmd0/z04;", "tripsScreen", "Lma/w0;", "tripId", "Lhc0/b;", "r", "(Lmd0/u40;Lmd0/z04;Lma/w0;Landroidx/compose/runtime/a;II)Lhc0/b;", "Landroidx/compose/ui/Modifier;", "modifier", "viewModel", "query", "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "Lkotlin/Function1;", "Lwt2/c;", "", "onNotificationLinkClicked", "g", "(Landroidx/compose/ui/Modifier;La03/n;Lhc0/b;Lwz2/a;Luz2/f;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Ln0/d3;", "Luz2/d;", "state", "Liz2/c;", "forceRefresh", "h", "(Landroidx/compose/ui/Modifier;Ln0/d3;Liz2/c;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "p", "(Lmd0/z04;Ljava/lang/String;Lwz2/a;Luz2/f;Lvz2/e;)V", "currentOnRefresh", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: kv2.h */
/* loaded from: classes2.dex */
public final class C42213h {

    /* compiled from: SignalExtensions.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.android.core.signals.SignalExtensionsKt$subscribeComposable$1$1", m123675f = "SignalExtensions.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: kv2.h$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f167450d;

        /* renamed from: e */
        public /* synthetic */ Object f167451e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC77835d f167452f;

        /* renamed from: g */
        public final /* synthetic */ CoroutineContext f167453g;

        /* renamed from: h */
        public final /* synthetic */ Function1 f167454h;

        /* renamed from: i */
        public final /* synthetic */ Function1 f167455i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC77835d interfaceC77835d, CoroutineContext coroutineContext, Function1 function1, Function1 function12, Continuation continuation) {
            super(2, continuation);
            this.f167452f = interfaceC77835d;
            this.f167453g = coroutineContext;
            this.f167454h = function1;
            this.f167455i = function12;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f167452f, this.f167453g, this.f167454h, this.f167455i, continuation);
            aVar.f167451e = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f167450d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f167451e;
            this.f167452f.subscribe(Reflection.m123839c(C74250m.class), interfaceC84103o0, this.f167453g, this.f167454h, this.f167455i);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: TripsPrimersCustomerNotification.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0005\u001a\u00020\u0004H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0007¨\u0006\b"}, m122960d2 = {"kv2/h$b", "Liz2/c;", "Luz2/f;", "fetchStrategy", "", "invoke", "(Luz2/f;)V", "()V", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kv2.h$b */
    public static final class b implements InterfaceC35841c {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC0087n<SharedUIAndroid_TripsPrimersCustomerNotificationQuery.Data> f167456a;

        /* renamed from: b */
        public final /* synthetic */ SharedUIAndroid_TripsPrimersCustomerNotificationQuery f167457b;

        /* renamed from: c */
        public final /* synthetic */ EnumC81214a f167458c;

        /* renamed from: d */
        public final /* synthetic */ EnumC76865f f167459d;

        public b(InterfaceC0087n<SharedUIAndroid_TripsPrimersCustomerNotificationQuery.Data> interfaceC0087n, SharedUIAndroid_TripsPrimersCustomerNotificationQuery sharedUIAndroid_TripsPrimersCustomerNotificationQuery, EnumC81214a enumC81214a, EnumC76865f enumC76865f) {
            this.f167456a = interfaceC0087n;
            this.f167457b = sharedUIAndroid_TripsPrimersCustomerNotificationQuery;
            this.f167458c = enumC81214a;
            this.f167459d = enumC76865f;
        }

        @Override // iz2.InterfaceC35841c
        public void invoke(EnumC76865f fetchStrategy) {
            Intrinsics.checkNotNullParameter(fetchStrategy, "fetchStrategy");
            this.f167456a.mo241L2(this.f167457b, this.f167458c, fetchStrategy, true);
        }

        @Override // iz2.InterfaceC35841c
        public void invoke() {
            this.f167456a.mo241L2(this.f167457b, this.f167458c, this.f167459d, true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:91:? A[RETURN, SYNTHETIC] */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m132953g(androidx.compose.p019ui.Modifier r16, @org.jetbrains.annotations.NotNull final a03.InterfaceC0087n<hc0.SharedUIAndroid_TripsPrimersCustomerNotificationQuery.Data> r17, @org.jetbrains.annotations.NotNull final hc0.SharedUIAndroid_TripsPrimersCustomerNotificationQuery r18, @org.jetbrains.annotations.NotNull final wz2.EnumC81214a r19, @org.jetbrains.annotations.NotNull final uz2.EnumC76865f r20, kotlin.jvm.functions.Function1<? super wt2.InterfaceC80868c, kotlin.Unit> r21, androidx.compose.runtime.InterfaceC3048a r22, final int r23, final int r24) {
        /*
            Method dump skipped, instructions count: 326
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kv2.C42213h.m132953g(androidx.compose.ui.Modifier, a03.n, hc0.b, wz2.a, uz2.f, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:110:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0179  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m132954h(androidx.compose.p019ui.Modifier r27, @org.jetbrains.annotations.NotNull final kotlin.InterfaceC53426d3<? extends uz2.AbstractC76863d<hc0.SharedUIAndroid_TripsPrimersCustomerNotificationQuery.Data>> r28, iz2.InterfaceC35841c r29, kotlin.jvm.functions.Function1<? super wt2.InterfaceC80868c, kotlin.Unit> r30, androidx.compose.runtime.InterfaceC3048a r31, final int r32, final int r33) {
        /*
            Method dump skipped, instructions count: 675
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kv2.C42213h.m132954h(androidx.compose.ui.Modifier, n0.d3, iz2.c, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: i */
    public static final Unit m132955i(InterfaceC53426d3 interfaceC53426d3, C74250m it) {
        Intrinsics.checkNotNullParameter(it, "it");
        m132961o(interfaceC53426d3).invoke();
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m132956j(Function1 function1, String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        function1.invoke(new InterfaceC80868c.e(url, false, false, false, false, 30, null));
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m132957k(Modifier modifier, InterfaceC53426d3 interfaceC53426d3, InterfaceC35841c interfaceC35841c, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m132954h(modifier, interfaceC53426d3, interfaceC35841c, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m132958l(InterfaceC80868c it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m132959m(Modifier modifier, InterfaceC0087n interfaceC0087n, SharedUIAndroid_TripsPrimersCustomerNotificationQuery sharedUIAndroid_TripsPrimersCustomerNotificationQuery, EnumC81214a enumC81214a, EnumC76865f enumC76865f, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m132953g(modifier, interfaceC0087n, sharedUIAndroid_TripsPrimersCustomerNotificationQuery, enumC81214a, enumC76865f, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m132960n(InterfaceC80868c it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final InterfaceC35841c m132961o(InterfaceC53426d3<? extends InterfaceC35841c> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: p */
    public static final void m132962p(@NotNull z04 tripsScreen, String str, @NotNull EnumC81214a cacheStrategy, @NotNull EnumC76865f fetchStrategy, @NotNull AbstractC78634e batching) {
        Intrinsics.checkNotNullParameter(tripsScreen, "tripsScreen");
        Intrinsics.checkNotNullParameter(cacheStrategy, "cacheStrategy");
        Intrinsics.checkNotNullParameter(fetchStrategy, "fetchStrategy");
        Intrinsics.checkNotNullParameter(batching, "batching");
        C66892f0.m209688m(batching, false, false, 6, null).mo241L2(new SharedUIAndroid_TripsPrimersCustomerNotificationQuery(C66892f0.m209689n().contextInput(), tripsScreen, AbstractC46506w0.INSTANCE.m146519c(str)), cacheStrategy, fetchStrategy, true);
    }

    /* renamed from: q */
    public static /* synthetic */ void m132963q(z04 z04Var, String str, EnumC81214a enumC81214a, EnumC76865f enumC76865f, AbstractC78634e abstractC78634e, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            str = null;
        }
        if ((i14 & 4) != 0) {
            enumC81214a = EnumC81214a.f335356f;
        }
        if ((i14 & 8) != 0) {
            enumC76865f = EnumC76865f.f311913e;
        }
        if ((i14 & 16) != 0) {
            abstractC78634e = AbstractC78634e.b.f322201b;
        }
        m132962p(z04Var, str, enumC81214a, enumC76865f, abstractC78634e);
    }

    @NotNull
    /* renamed from: r */
    public static final SharedUIAndroid_TripsPrimersCustomerNotificationQuery m132964r(ContextInput contextInput, @NotNull z04 tripsScreen, AbstractC46506w0<String> abstractC46506w0, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        Intrinsics.checkNotNullParameter(tripsScreen, "tripsScreen");
        interfaceC3048a.mo12271u(-1915111090);
        if ((i15 & 1) != 0) {
            contextInput = C66892f0.m209675E(interfaceC3048a, 0);
        }
        if ((i15 & 4) != 0) {
            abstractC46506w0 = AbstractC46506w0.a.f186573b;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1915111090, i14, -1, "com.eg.shareduicomponents.trips.primers.customerNotification.getTripsPrimersCustomerNotificationQuery (TripsPrimersCustomerNotification.kt:71)");
        }
        interfaceC3048a.mo12271u(-1868016608);
        boolean zMo12268t = interfaceC3048a.mo12268t(contextInput) | ((((i14 & 112) ^ 48) > 32 && interfaceC3048a.mo12268t(tripsScreen)) || (i14 & 48) == 32) | interfaceC3048a.mo12268t(abstractC46506w0);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new SharedUIAndroid_TripsPrimersCustomerNotificationQuery(contextInput, tripsScreen, abstractC46506w0);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        SharedUIAndroid_TripsPrimersCustomerNotificationQuery sharedUIAndroid_TripsPrimersCustomerNotificationQuery = (SharedUIAndroid_TripsPrimersCustomerNotificationQuery) objMo12199O;
        interfaceC3048a.mo12262r();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return sharedUIAndroid_TripsPrimersCustomerNotificationQuery;
    }

    @NotNull
    /* renamed from: s */
    public static final InterfaceC0087n<SharedUIAndroid_TripsPrimersCustomerNotificationQuery.Data> m132965s(@NotNull AbstractC78634e batching, @NotNull String viewModelKey, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(batching, "batching");
        Intrinsics.checkNotNullParameter(viewModelKey, "viewModelKey");
        interfaceC3048a.mo12271u(-1451406257);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1451406257, i14, -1, "com.eg.shareduicomponents.trips.primers.customerNotification.getTripsPrimersCustomerNotificationSharedUIModel (TripsPrimersCustomerNotification.kt:61)");
        }
        InterfaceC0087n<SharedUIAndroid_TripsPrimersCustomerNotificationQuery.Data> interfaceC0087nM209701z = C66892f0.m209701z(batching, false, false, viewModelKey, interfaceC3048a, AbstractC78634e.f322198a | (i14 & 14) | ((i14 << 6) & 7168), 6);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC0087nM209701z;
    }
}
