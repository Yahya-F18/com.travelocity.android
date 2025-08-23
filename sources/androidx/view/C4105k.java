package androidx.view;

import androidx.view.AbstractC4126q;
import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xv3.InterfaceC84103o0;
import zv3.InterfaceC88761t;
import zv3.InterfaceC88764w;

/* compiled from: FlowExt.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a5\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"T", "Law3/i;", "Landroidx/lifecycle/q;", "lifecycle", "Landroidx/lifecycle/q$b;", "minActiveState", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Law3/i;Landroidx/lifecycle/q;Landroidx/lifecycle/q$b;)Law3/i;", "lifecycle-runtime_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.lifecycle.k */
/* loaded from: classes.dex */
public final class C4105k {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: FlowExt.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"T", "Lzv3/t;", "", "<anonymous>", "(Lzv3/t;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.lifecycle.FlowExtKt$flowWithLifecycle$1", m123675f = "FlowExt.kt", m123676l = {91}, m123677m = "invokeSuspend")
    /* renamed from: androidx.lifecycle.k$a */
    public static final class a<T> extends SuspendLambda implements Function2<InterfaceC88761t<? super T>, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f22529d;

        /* renamed from: e */
        public /* synthetic */ Object f22530e;

        /* renamed from: f */
        public final /* synthetic */ AbstractC4126q f22531f;

        /* renamed from: g */
        public final /* synthetic */ AbstractC4126q.b f22532g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC5604i<T> f22533h;

        /* compiled from: FlowExt.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"T", "Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        @DebugMetadata(m123674c = "androidx.lifecycle.FlowExtKt$flowWithLifecycle$1$1", m123675f = "FlowExt.kt", m123676l = {92}, m123677m = "invokeSuspend")
        /* renamed from: androidx.lifecycle.k$a$a, reason: collision with other inner class name */
        public static final class C89252a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f22534d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC5604i<T> f22535e;

            /* renamed from: f */
            public final /* synthetic */ InterfaceC88761t<T> f22536f;

            /* compiled from: FlowExt.kt */
            @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"<anonymous>", "", "T", "it", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
            /* renamed from: androidx.lifecycle.k$a$a$a, reason: collision with other inner class name */
            public static final class C89253a<T> implements InterfaceC5606j {

                /* renamed from: d */
                public final /* synthetic */ InterfaceC88761t<T> f22537d;

                /* JADX WARN: Multi-variable type inference failed */
                public C89253a(InterfaceC88761t<? super T> interfaceC88761t) {
                    this.f22537d = interfaceC88761t;
                }

                @Override // aw3.InterfaceC5606j
                public final Object emit(T t14, @NotNull Continuation<? super Unit> continuation) {
                    Object objMo136340t = this.f22537d.mo136340t(t14, continuation);
                    return objMo136340t == C23268a.m68194g() ? objMo136340t : Unit.f159932a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C89252a(InterfaceC5604i<? extends T> interfaceC5604i, InterfaceC88761t<? super T> interfaceC88761t, Continuation<? super C89252a> continuation) {
                super(2, continuation);
                this.f22535e = interfaceC5604i;
                this.f22536f = interfaceC88761t;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                return new C89252a(this.f22535e, this.f22536f, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f22534d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    InterfaceC5604i<T> interfaceC5604i = this.f22535e;
                    C89253a c89253a = new C89253a(this.f22536f);
                    this.f22534d = 1;
                    if (interfaceC5604i.collect(c89253a, this) == objM68194g) {
                        return objM68194g;
                    }
                } else {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m122984b(obj);
                }
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((C89252a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(AbstractC4126q abstractC4126q, AbstractC4126q.b bVar, InterfaceC5604i<? extends T> interfaceC5604i, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f22531f = abstractC4126q;
            this.f22532g = bVar;
            this.f22533h = interfaceC5604i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            a aVar = new a(this.f22531f, this.f22532g, this.f22533h, continuation);
            aVar.f22530e = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            InterfaceC88761t interfaceC88761t;
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f22529d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC88761t interfaceC88761t2 = (InterfaceC88761t) this.f22530e;
                AbstractC4126q abstractC4126q = this.f22531f;
                AbstractC4126q.b bVar = this.f22532g;
                C89252a c89252a = new C89252a(this.f22533h, interfaceC88761t2, null);
                this.f22530e = interfaceC88761t2;
                this.f22529d = 1;
                if (C4124p0.m18741a(abstractC4126q, bVar, c89252a, this) == objM68194g) {
                    return objM68194g;
                }
                interfaceC88761t = interfaceC88761t2;
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC88761t = (InterfaceC88761t) this.f22530e;
                ResultKt.m122984b(obj);
            }
            InterfaceC88764w.a.m278969a(interfaceC88761t, null, 1, null);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC88761t<? super T> interfaceC88761t, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC88761t, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    @NotNull
    /* renamed from: a */
    public static final <T> InterfaceC5604i<T> m18711a(@NotNull InterfaceC5604i<? extends T> interfaceC5604i, @NotNull AbstractC4126q lifecycle, @NotNull AbstractC4126q.b minActiveState) {
        Intrinsics.checkNotNullParameter(interfaceC5604i, "<this>");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        Intrinsics.checkNotNullParameter(minActiveState, "minActiveState");
        return C5608k.m25684e(new a(lifecycle, minActiveState, interfaceC5604i, null));
    }
}
