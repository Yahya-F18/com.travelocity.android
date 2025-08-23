package com.expedia.bookings.utils;

import du3.C23268a;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import vj0.C77833b;
import vj0.InterfaceC77834c;
import vj0.InterfaceC77835d;
import xv3.C84078i;
import xv3.C84086k;
import xv3.InterfaceC84046b2;
import xv3.InterfaceC84103o0;

/* compiled from: CacheableSignalProvider.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J)\u0010\t\u001a\u00020\b\"\u0010\b\u0000\u0010\u0006*\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00052\u0006\u0010\u0007\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\t\u0010\nJi\u0010\u0017\u001a\u00020\u0016\"\u0010\b\u0000\u0010\u0006*\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00052\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0014\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00112\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00130\u0011H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0002\u0010\u0019R(\u0010\u001c\u001a\u0016\u0012\u0004\u0012\u00020\u001b\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00050\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Lcom/expedia/bookings/utils/CacheableSignalProvider;", "Lvj0/d;", "delegate", "<init>", "(Lvj0/d;)V", "Lvj0/c;", "S", "signal", "", "publish", "(Lvj0/c;)Z", "Lkotlin/reflect/KClass;", "expectedSignalKlass", "Lxv3/o0;", "scope", "Lkotlin/coroutines/CoroutineContext;", "signalDispatcher", "Lkotlin/Function1;", "", "", "onError", "onSignal", "Lxv3/b2;", "subscribe", "(Lkotlin/reflect/KClass;Lxv3/o0;Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lxv3/b2;", "Lvj0/d;", "Ljava/util/concurrent/ConcurrentHashMap;", "", "cache", "Ljava/util/concurrent/ConcurrentHashMap;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class CacheableSignalProvider implements InterfaceC77835d {
    public static final int $stable = 8;

    @NotNull
    private final ConcurrentHashMap<String, InterfaceC77834c<?, ?>> cache;

    @NotNull
    private final InterfaceC77835d delegate;

    /* compiled from: CacheableSignalProvider.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.utils.CacheableSignalProvider$subscribe$1", m123675f = "CacheableSignalProvider.kt", m123676l = {44}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.utils.CacheableSignalProvider$subscribe$1 */
    public static final class C128241 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ KClass<S> $expectedSignalKlass;
        final /* synthetic */ Function1<Throwable, Unit> $onError;
        final /* synthetic */ Function1<S, Unit> $onSignal;
        final /* synthetic */ InterfaceC84103o0 $scope;
        final /* synthetic */ CoroutineContext $signalDispatcher;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C128241(KClass<S> kClass, InterfaceC84103o0 interfaceC84103o0, CoroutineContext coroutineContext, Function1<? super Throwable, Unit> function1, Function1<? super S, Unit> function12, Continuation<? super C128241> continuation) {
            super(2, continuation);
            this.$expectedSignalKlass = kClass;
            this.$scope = interfaceC84103o0;
            this.$signalDispatcher = coroutineContext;
            this.$onError = function1;
            this.$onSignal = function12;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CacheableSignalProvider.this.new C128241(this.$expectedSignalKlass, this.$scope, this.$signalDispatcher, this.$onError, this.$onSignal, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC77834c interfaceC77834c = (InterfaceC77834c) CacheableSignalProvider.this.cache.get(JvmClassMappingKt.m123762b(this.$expectedSignalKlass).getName());
                if (interfaceC77834c != null) {
                    CoroutineContext coroutineContext = this.$signalDispatcher;
                    CacheableSignalProvider$subscribe$1$1$1 cacheableSignalProvider$subscribe$1$1$1 = new CacheableSignalProvider$subscribe$1$1$1(this.$onSignal, interfaceC77834c, this.$onError, null);
                    this.label = 1;
                    obj = C84078i.m264606g(coroutineContext, cacheableSignalProvider$subscribe$1$1$1, this);
                    if (obj == objM68194g) {
                        return objM68194g;
                    }
                }
                CacheableSignalProvider.this.delegate.subscribe(this.$expectedSignalKlass, this.$scope, this.$signalDispatcher, this.$onError, this.$onSignal);
                return Unit.f159932a;
            }
            if (i14 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            CacheableSignalProvider.this.delegate.subscribe(this.$expectedSignalKlass, this.$scope, this.$signalDispatcher, this.$onError, this.$onSignal);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C128241) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CacheableSignalProvider() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @Override // vj0.InterfaceC77835d
    public <S extends InterfaceC77834c<?, ?>> boolean publish(@NotNull S signal) {
        Intrinsics.checkNotNullParameter(signal, "signal");
        String name = signal.getClass().getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        if (StringsKt.m130301U(name, "LobSelectorSignal", false, 2, null)) {
            this.cache.put(signal.getClass().getName(), signal);
        }
        return this.delegate.publish(signal);
    }

    @Override // vj0.InterfaceC77835d
    @NotNull
    public <S extends InterfaceC77834c<?, ?>> InterfaceC84046b2 subscribe(@NotNull KClass<S> expectedSignalKlass, @NotNull InterfaceC84103o0 scope, @NotNull CoroutineContext signalDispatcher, Function1<? super Throwable, Unit> onError, @NotNull Function1<? super S, Unit> onSignal) {
        Intrinsics.checkNotNullParameter(expectedSignalKlass, "expectedSignalKlass");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(signalDispatcher, "signalDispatcher");
        Intrinsics.checkNotNullParameter(onSignal, "onSignal");
        return C84086k.m264625d(scope, null, null, new C128241(expectedSignalKlass, scope, signalDispatcher, onError, onSignal, null), 3, null);
    }

    public CacheableSignalProvider(@NotNull InterfaceC77835d delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.delegate = delegate;
        this.cache = new ConcurrentHashMap<>();
    }

    public /* synthetic */ CacheableSignalProvider(InterfaceC77835d interfaceC77835d, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? new C77833b(null, 1, null) : interfaceC77835d);
    }
}
