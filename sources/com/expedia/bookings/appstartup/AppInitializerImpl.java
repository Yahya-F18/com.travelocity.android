package com.expedia.bookings.appstartup;

import com.expedia.bookings.androidcommon.util.Initializer;
import com.expedia.bookings.scheduler.BexDispatcher;
import com.expedia.bookings.scheduler.BexDispatchers;
import du3.C23268a;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import xt3.InterfaceC83974a;
import xv3.C84086k;
import xv3.InterfaceC84046b2;
import xv3.InterfaceC84103o0;

/* compiled from: AppInitializer.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B.\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0019\b\u0001\u0010\b\u001a\u0013\u0012\u000f\u0012\r\u0012\t\u0012\u00070\u0006¢\u0006\u0002\b\u00070\u00050\u0004¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0010R%\u0010\b\u001a\u0013\u0012\u000f\u0012\r\u0012\t\u0012\u00070\u0006¢\u0006\u0002\b\u00070\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/bookings/appstartup/AppInitializerImpl;", "Lcom/expedia/bookings/appstartup/AppInitializer;", "Lkotlin/coroutines/CoroutineContext;", "backgroundContext", "Lxt3/a;", "", "Lcom/expedia/bookings/androidcommon/util/Initializer;", "Lkotlin/jvm/JvmSuppressWildcards;", "backgroundInitializers", "<init>", "(Lkotlin/coroutines/CoroutineContext;Lxt3/a;)V", "Lxv3/o0;", "scope", "Lxv3/b2;", "initialize", "(Lxv3/o0;)Lxv3/b2;", "Lkotlin/coroutines/CoroutineContext;", "Lxt3/a;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class AppInitializerImpl implements AppInitializer {
    public static final int $stable = 8;

    @NotNull
    private final CoroutineContext backgroundContext;

    @NotNull
    private final InterfaceC83974a<Set<Initializer>> backgroundInitializers;

    /* compiled from: AppInitializer.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.appstartup.AppInitializerImpl$initialize$1", m123675f = "AppInitializer.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.appstartup.AppInitializerImpl$initialize$1 */
    public static final class C106691 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: AppInitializer.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.expedia.bookings.appstartup.AppInitializerImpl$initialize$1$1", m123675f = "AppInitializer.kt", m123676l = {}, m123677m = "invokeSuspend")
        @SourceDebugExtension
        /* renamed from: com.expedia.bookings.appstartup.AppInitializerImpl$initialize$1$1, reason: invalid class name */
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ AppInitializerImpl this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(AppInitializerImpl appInitializerImpl, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = appInitializerImpl;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                C23268a.m68194g();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.L$0;
                Object obj2 = this.this$0.backgroundInitializers.get();
                Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
                Iterator it = ((Iterable) obj2).iterator();
                while (it.hasNext()) {
                    C84086k.m264625d(interfaceC84103o0, null, null, new AppInitializerImpl$initialize$1$1$1$1((Initializer) it.next(), null), 3, null);
                }
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        public C106691(Continuation<? super C106691> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C106691 c106691 = AppInitializerImpl.this.new C106691(continuation);
            c106691.L$0 = obj;
            return c106691;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C84086k.m264625d((InterfaceC84103o0) this.L$0, AppInitializerImpl.this.backgroundContext, null, new AnonymousClass1(AppInitializerImpl.this, null), 2, null);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C106691) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public AppInitializerImpl(@BexDispatcher(BexDispatchers.DEFAULT) @NotNull CoroutineContext backgroundContext, @BexDispatcher(BexDispatchers.DEFAULT) @NotNull InterfaceC83974a<Set<Initializer>> backgroundInitializers) {
        Intrinsics.checkNotNullParameter(backgroundContext, "backgroundContext");
        Intrinsics.checkNotNullParameter(backgroundInitializers, "backgroundInitializers");
        this.backgroundContext = backgroundContext;
        this.backgroundInitializers = backgroundInitializers;
    }

    @Override // com.expedia.bookings.appstartup.AppInitializer
    @NotNull
    public InterfaceC84046b2 initialize(@NotNull InterfaceC84103o0 scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        return C84086k.m264625d(scope, null, null, new C106691(null), 3, null);
    }
}
