package tv2;

import androidx.compose.runtime.InterfaceC3048a;
import du3.C23268a;
import java.util.Arrays;
import kotlin.C53512x1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import vj0.InterfaceC77835d;
import xv3.InterfaceC84103o0;

/* compiled from: SignalExtensions.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u007f\u0010\r\u001a\u00020\n2*\u0010\u0003\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00020\u00010\u0000\"\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00020\u00012\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0018\u00010\b2\u0016\u0010\f\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0002\u0012\u0004\u0012\u00020\n0\bH\u0007¢\u0006\u0004\b\r\u0010\u000e*\u001e\u0010\u0011\"\f\u0012\u0004\u0012\u00020\u0010\u0012\u0002\b\u00030\u000f2\f\u0012\u0004\u0012\u00020\u0010\u0012\u0002\b\u00030\u000f¨\u0006\u0012"}, m122960d2 = {"", "Lkotlin/reflect/KClass;", "Ltv2/l0;", "signals", "Lvj0/d;", "signalProvider", "Lkotlin/coroutines/CoroutineContext;", "signalDispatcher", "Lkotlin/Function1;", "", "", "onError", "onSignal", "b", "([Lkotlin/reflect/KClass;Lvj0/d;Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lvj0/c;", "Ltv2/r0;", "TripsSignal", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: tv2.g */
/* loaded from: classes2.dex */
public final class C74238g {

    /* compiled from: SignalExtensions.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.trips.signals.SignalExtensionsKt$SubscribeToSignals$1$1$1", m123675f = "SignalExtensions.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: tv2.g$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f300003d;

        /* renamed from: e */
        public /* synthetic */ Object f300004e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC77835d f300005f;

        /* renamed from: g */
        public final /* synthetic */ KClass<? extends AbstractC74249l0<?>> f300006g;

        /* renamed from: h */
        public final /* synthetic */ CoroutineContext f300007h;

        /* renamed from: i */
        public final /* synthetic */ Function1<Throwable, Unit> f300008i;

        /* renamed from: j */
        public final /* synthetic */ Function1<AbstractC74249l0<?>, Unit> f300009j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC77835d interfaceC77835d, KClass<? extends AbstractC74249l0<?>> kClass, CoroutineContext coroutineContext, Function1<? super Throwable, Unit> function1, Function1<? super AbstractC74249l0<?>, Unit> function12, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f300005f = interfaceC77835d;
            this.f300006g = kClass;
            this.f300007h = coroutineContext;
            this.f300008i = function1;
            this.f300009j = function12;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f300005f, this.f300006g, this.f300007h, this.f300008i, this.f300009j, continuation);
            aVar.f300004e = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f300003d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f300005f.subscribe(this.f300006g, (InterfaceC84103o0) this.f300004e, this.f300007h, this.f300008i, this.f300009j);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:114:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0115  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m233964b(@org.jetbrains.annotations.NotNull final kotlin.reflect.KClass<? extends tv2.AbstractC74249l0<?>>[] r16, vj0.InterfaceC77835d r17, kotlin.coroutines.CoroutineContext r18, kotlin.jvm.functions.Function1<? super java.lang.Throwable, kotlin.Unit> r19, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super tv2.AbstractC74249l0<?>, kotlin.Unit> r20, androidx.compose.runtime.InterfaceC3048a r21, final int r22, final int r23) {
        /*
            Method dump skipped, instructions count: 387
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: tv2.C74238g.m233964b(kotlin.reflect.KClass[], vj0.d, kotlin.coroutines.CoroutineContext, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: c */
    public static final Unit m233965c(KClass[] kClassArr, InterfaceC77835d interfaceC77835d, CoroutineContext coroutineContext, Function1 function1, Function1 function12, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m233964b((KClass[]) Arrays.copyOf(kClassArr, kClassArr.length), interfaceC77835d, coroutineContext, function1, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
