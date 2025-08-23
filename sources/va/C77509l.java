package va;

import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.apollographql.apollo.exception.DefaultApolloException;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

/* compiled from: WatcherInterceptor.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a+\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00010\u0001H\u0002¢\u0006\u0004\b\u0002\u0010\u0003\"\u001a\u0010\t\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, m122960d2 = {"T", "Law3/i;", "b", "(Law3/i;)Law3/i;", "Lcom/apollographql/apollo/exception/DefaultApolloException;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lcom/apollographql/apollo/exception/DefaultApolloException;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lcom/apollographql/apollo/exception/DefaultApolloException;", "WatcherSentinel", "apollo-normalized-cache"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: va.l */
/* loaded from: classes12.dex */
public final class C77509l {

    /* renamed from: a */
    @NotNull
    public static final DefaultApolloException f316026a = new DefaultApolloException("The watcher has started", null, 2, null);

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: WatcherInterceptor.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"T", "Law3/j;", "", "<anonymous>", "(Law3/j;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.apollographql.apollo.cache.normalized.internal.WatcherInterceptorKt$flattenConcatPolyfill$1", m123675f = "WatcherInterceptor.kt", m123676l = {71}, m123677m = "invokeSuspend")
    /* renamed from: va.l$a */
    public static final class a<T> extends SuspendLambda implements Function2<InterfaceC5606j<? super T>, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f316027d;

        /* renamed from: e */
        public /* synthetic */ Object f316028e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC5604i<InterfaceC5604i<T>> f316029f;

        /* compiled from: WatcherInterceptor.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: va.l$a$a, reason: collision with other inner class name */
        public static final class C90237a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC5606j<T> f316030d;

            /* JADX WARN: Multi-variable type inference failed */
            public C90237a(InterfaceC5606j<? super T> interfaceC5606j) {
                this.f316030d = interfaceC5606j;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(InterfaceC5604i<? extends T> interfaceC5604i, Continuation<? super Unit> continuation) {
                Object objM25712y = C5608k.m25712y(this.f316030d, interfaceC5604i, continuation);
                return objM25712y == C23268a.m68194g() ? objM25712y : Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC5604i<? extends InterfaceC5604i<? extends T>> interfaceC5604i, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f316029f = interfaceC5604i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f316029f, continuation);
            aVar.f316028e = obj;
            return aVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC5606j<? super T> interfaceC5606j, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC5606j, continuation)).invokeSuspend(Unit.f159932a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f316027d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5606j interfaceC5606j = (InterfaceC5606j) this.f316028e;
                InterfaceC5604i<InterfaceC5604i<T>> interfaceC5604i = this.f316029f;
                C90237a c90237a = new C90237a(interfaceC5606j);
                this.f316027d = 1;
                if (interfaceC5604i.collect(c90237a, this) == objM68194g) {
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
    }

    /* renamed from: b */
    public static final <T> InterfaceC5604i<T> m243233b(InterfaceC5604i<? extends InterfaceC5604i<? extends T>> interfaceC5604i) {
        return C5608k.m25659J(new a(interfaceC5604i, null));
    }

    @NotNull
    /* renamed from: c */
    public static final DefaultApolloException m243234c() {
        return f316026a;
    }
}
