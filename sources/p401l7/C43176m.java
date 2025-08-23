package p401l7;

import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlowExt.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a~\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0003\u001a\u00028\u00012F\u0010\u000b\u001aB\b\u0001\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\b\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\t\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0004H\u0000ø\u0001\u0000¢\u0006\u0004\b\f\u0010\r\u001ap\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022F\u0010\u000b\u001aB\b\u0001\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\b\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\t\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0004H\u0000ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001ar\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022B\u0010\u0013\u001a>\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0010\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\t\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0004¢\u0006\u0002\b\u0012H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u000f\"\u0014\u0010\u0017\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0018"}, m122960d2 = {"T", "R", "Law3/i;", "initial", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", "accumulator", "value", "Lkotlin/coroutines/Continuation;", "", "operation", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Law3/i;Ljava/lang/Object;Lkotlin/jvm/functions/Function3;)Law3/i;", "b", "(Law3/i;Lkotlin/jvm/functions/Function3;)Law3/i;", "Law3/j;", "", "Lkotlin/ExtensionFunctionType;", "transform", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/Object;", "NULL", "paging-common"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: l7.m */
/* loaded from: classes12.dex */
public final class C43176m {

    /* renamed from: a */
    @NotNull
    public static final Object f172495a = new Object();

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: FlowExt.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"T", "Law3/j;", "", "<anonymous>", "(Law3/j;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.paging.FlowExtKt$simpleRunningReduce$1", m123675f = "FlowExt.kt", m123676l = {69}, m123677m = "invokeSuspend")
    /* renamed from: l7.m$a */
    public static final class a<T> extends SuspendLambda implements Function2<InterfaceC5606j<? super T>, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f172496d;

        /* renamed from: e */
        public /* synthetic */ Object f172497e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC5604i<T> f172498f;

        /* renamed from: g */
        public final /* synthetic */ Function3<T, T, Continuation<? super T>, Object> f172499g;

        /* compiled from: FlowExt.kt */
        @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"<anonymous>", "", "T", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: l7.m$a$a, reason: collision with other inner class name */
        public static final class C89919a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ Ref.ObjectRef<Object> f172500d;

            /* renamed from: e */
            public final /* synthetic */ Function3<T, T, Continuation<? super T>, Object> f172501e;

            /* renamed from: f */
            public final /* synthetic */ InterfaceC5606j<T> f172502f;

            /* compiled from: FlowExt.kt */
            @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
            @DebugMetadata(m123674c = "androidx.paging.FlowExtKt$simpleRunningReduce$1$1", m123675f = "FlowExt.kt", m123676l = {74, 77}, m123677m = "emit")
            /* renamed from: l7.m$a$a$a, reason: collision with other inner class name */
            public static final class C89920a extends ContinuationImpl {

                /* renamed from: d */
                public Object f172503d;

                /* renamed from: e */
                public Object f172504e;

                /* renamed from: f */
                public /* synthetic */ Object f172505f;

                /* renamed from: g */
                public final /* synthetic */ C89919a<T> f172506g;

                /* renamed from: h */
                public int f172507h;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C89920a(C89919a<? super T> c89919a, Continuation<? super C89920a> continuation) {
                    super(continuation);
                    this.f172506g = c89919a;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(@NotNull Object obj) {
                    this.f172505f = obj;
                    this.f172507h |= Integer.MIN_VALUE;
                    return this.f172506g.emit(null, this);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            public C89919a(Ref.ObjectRef<Object> objectRef, Function3<? super T, ? super T, ? super Continuation<? super T>, ? extends Object> function3, InterfaceC5606j<? super T> interfaceC5606j) {
                this.f172500d = objectRef;
                this.f172501e = function3;
                this.f172502f = interfaceC5606j;
            }

            /* JADX WARN: Code restructure failed: missing block: B:25:0x007c, code lost:
            
                if (r8.emit(r7, r0) != r1) goto L27;
             */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @Override // aw3.InterfaceC5606j
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(T r8, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
                /*
                    r7 = this;
                    boolean r0 = r9 instanceof p401l7.C43176m.a.C89919a.C89920a
                    if (r0 == 0) goto L13
                    r0 = r9
                    l7.m$a$a$a r0 = (p401l7.C43176m.a.C89919a.C89920a) r0
                    int r1 = r0.f172507h
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f172507h = r1
                    goto L18
                L13:
                    l7.m$a$a$a r0 = new l7.m$a$a$a
                    r0.<init>(r7, r9)
                L18:
                    java.lang.Object r9 = r0.f172505f
                    java.lang.Object r1 = du3.C23268a.m68194g()
                    int r2 = r0.f172507h
                    r3 = 2
                    r4 = 1
                    if (r2 == 0) goto L40
                    if (r2 == r4) goto L34
                    if (r2 != r3) goto L2c
                    kotlin.ResultKt.m122984b(r9)
                    goto L7f
                L2c:
                    java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                    java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                    r7.<init>(r8)
                    throw r7
                L34:
                    java.lang.Object r7 = r0.f172504e
                    kotlin.jvm.internal.Ref$ObjectRef r7 = (kotlin.jvm.internal.Ref.ObjectRef) r7
                    java.lang.Object r8 = r0.f172503d
                    l7.m$a$a r8 = (p401l7.C43176m.a.C89919a) r8
                    kotlin.ResultKt.m122984b(r9)
                    goto L65
                L40:
                    kotlin.ResultKt.m122984b(r9)
                    kotlin.jvm.internal.Ref$ObjectRef<java.lang.Object> r9 = r7.f172500d
                    T r2 = r9.f160328d
                    java.lang.Object r5 = p401l7.C43176m.m136254a()
                    if (r2 != r5) goto L4e
                    goto L69
                L4e:
                    kotlin.jvm.functions.Function3<T, T, kotlin.coroutines.Continuation<? super T>, java.lang.Object> r2 = r7.f172501e
                    kotlin.jvm.internal.Ref$ObjectRef<java.lang.Object> r5 = r7.f172500d
                    T r5 = r5.f160328d
                    r0.f172503d = r7
                    r0.f172504e = r9
                    r0.f172507h = r4
                    java.lang.Object r8 = r2.invoke(r5, r8, r0)
                    if (r8 != r1) goto L61
                    goto L7e
                L61:
                    r6 = r8
                    r8 = r7
                    r7 = r9
                    r9 = r6
                L65:
                    r6 = r9
                    r9 = r7
                    r7 = r8
                    r8 = r6
                L69:
                    r9.f160328d = r8
                    aw3.j<T> r8 = r7.f172502f
                    kotlin.jvm.internal.Ref$ObjectRef<java.lang.Object> r7 = r7.f172500d
                    T r7 = r7.f160328d
                    r9 = 0
                    r0.f172503d = r9
                    r0.f172504e = r9
                    r0.f172507h = r3
                    java.lang.Object r7 = r8.emit(r7, r0)
                    if (r7 != r1) goto L7f
                L7e:
                    return r1
                L7f:
                    kotlin.Unit r7 = kotlin.Unit.f159932a
                    return r7
                */
                throw new UnsupportedOperationException("Method not decompiled: p401l7.C43176m.a.C89919a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC5604i<? extends T> interfaceC5604i, Function3<? super T, ? super T, ? super Continuation<? super T>, ? extends Object> function3, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f172498f = interfaceC5604i;
            this.f172499g = function3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            a aVar = new a(this.f172498f, this.f172499g, continuation);
            aVar.f172497e = obj;
            return aVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC5606j<? super T> interfaceC5606j, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC5606j, continuation)).invokeSuspend(Unit.f159932a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f172496d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5606j interfaceC5606j = (InterfaceC5606j) this.f172497e;
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                objectRef.f160328d = (T) C43176m.f172495a;
                InterfaceC5604i<T> interfaceC5604i = this.f172498f;
                C89919a c89919a = new C89919a(objectRef, this.f172499g, interfaceC5606j);
                this.f172496d = 1;
                if (interfaceC5604i.collect(c89919a, this) == objM68194g) {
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

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* compiled from: FlowExt.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00010\u0002H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"T", "R", "Law3/j;", "", "<anonymous>", "(Law3/j;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.paging.FlowExtKt$simpleScan$1", m123675f = "FlowExt.kt", m123676l = {55, 56}, m123677m = "invokeSuspend")
    /* renamed from: l7.m$b */
    public static final class b<R> extends SuspendLambda implements Function2<InterfaceC5606j<? super R>, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public Object f172508d;

        /* renamed from: e */
        public int f172509e;

        /* renamed from: f */
        public /* synthetic */ Object f172510f;

        /* renamed from: g */
        public final /* synthetic */ R f172511g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC5604i<T> f172512h;

        /* renamed from: i */
        public final /* synthetic */ Function3<R, T, Continuation<? super R>, Object> f172513i;

        /* compiled from: FlowExt.kt */
        @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"<anonymous>", "", "T", "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: l7.m$b$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ Ref.ObjectRef<R> f172514d;

            /* renamed from: e */
            public final /* synthetic */ Function3<R, T, Continuation<? super R>, Object> f172515e;

            /* renamed from: f */
            public final /* synthetic */ InterfaceC5606j<R> f172516f;

            /* compiled from: FlowExt.kt */
            @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
            @DebugMetadata(m123674c = "androidx.paging.FlowExtKt$simpleScan$1$1", m123675f = "FlowExt.kt", m123676l = {57, 58}, m123677m = "emit")
            /* renamed from: l7.m$b$a$a, reason: collision with other inner class name */
            public static final class C89921a extends ContinuationImpl {

                /* renamed from: d */
                public Object f172517d;

                /* renamed from: e */
                public Object f172518e;

                /* renamed from: f */
                public /* synthetic */ Object f172519f;

                /* renamed from: g */
                public final /* synthetic */ a<T> f172520g;

                /* renamed from: h */
                public int f172521h;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C89921a(a<? super T> aVar, Continuation<? super C89921a> continuation) {
                    super(continuation);
                    this.f172520g = aVar;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(@NotNull Object obj) {
                    this.f172519f = obj;
                    this.f172521h |= Integer.MIN_VALUE;
                    return this.f172520g.emit(null, this);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            public a(Ref.ObjectRef<R> objectRef, Function3<? super R, ? super T, ? super Continuation<? super R>, ? extends Object> function3, InterfaceC5606j<? super R> interfaceC5606j) {
                this.f172514d = objectRef;
                this.f172515e = function3;
                this.f172516f = interfaceC5606j;
            }

            /* JADX WARN: Code restructure failed: missing block: B:21:0x006d, code lost:
            
                if (r7.emit(r8, r0) == r1) goto L22;
             */
            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @Override // aw3.InterfaceC5606j
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(T r8, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
                /*
                    r7 = this;
                    boolean r0 = r9 instanceof p401l7.C43176m.b.a.C89921a
                    if (r0 == 0) goto L13
                    r0 = r9
                    l7.m$b$a$a r0 = (p401l7.C43176m.b.a.C89921a) r0
                    int r1 = r0.f172521h
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f172521h = r1
                    goto L18
                L13:
                    l7.m$b$a$a r0 = new l7.m$b$a$a
                    r0.<init>(r7, r9)
                L18:
                    java.lang.Object r9 = r0.f172519f
                    java.lang.Object r1 = du3.C23268a.m68194g()
                    int r2 = r0.f172521h
                    r3 = 2
                    r4 = 1
                    if (r2 == 0) goto L40
                    if (r2 == r4) goto L34
                    if (r2 != r3) goto L2c
                    kotlin.ResultKt.m122984b(r9)
                    goto L70
                L2c:
                    java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                    java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                    r7.<init>(r8)
                    throw r7
                L34:
                    java.lang.Object r7 = r0.f172518e
                    kotlin.jvm.internal.Ref$ObjectRef r7 = (kotlin.jvm.internal.Ref.ObjectRef) r7
                    java.lang.Object r8 = r0.f172517d
                    l7.m$b$a r8 = (p401l7.C43176m.b.a) r8
                    kotlin.ResultKt.m122984b(r9)
                    goto L5a
                L40:
                    kotlin.ResultKt.m122984b(r9)
                    kotlin.jvm.internal.Ref$ObjectRef<R> r9 = r7.f172514d
                    kotlin.jvm.functions.Function3<R, T, kotlin.coroutines.Continuation<? super R>, java.lang.Object> r2 = r7.f172515e
                    T r5 = r9.f160328d
                    r0.f172517d = r7
                    r0.f172518e = r9
                    r0.f172521h = r4
                    java.lang.Object r8 = r2.invoke(r5, r8, r0)
                    if (r8 != r1) goto L56
                    goto L6f
                L56:
                    r6 = r8
                    r8 = r7
                    r7 = r9
                    r9 = r6
                L5a:
                    r7.f160328d = r9
                    aw3.j<R> r7 = r8.f172516f
                    kotlin.jvm.internal.Ref$ObjectRef<R> r8 = r8.f172514d
                    T r8 = r8.f160328d
                    r9 = 0
                    r0.f172517d = r9
                    r0.f172518e = r9
                    r0.f172521h = r3
                    java.lang.Object r7 = r7.emit(r8, r0)
                    if (r7 != r1) goto L70
                L6f:
                    return r1
                L70:
                    kotlin.Unit r7 = kotlin.Unit.f159932a
                    return r7
                */
                throw new UnsupportedOperationException("Method not decompiled: p401l7.C43176m.b.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(R r14, InterfaceC5604i<? extends T> interfaceC5604i, Function3<? super R, ? super T, ? super Continuation<? super R>, ? extends Object> function3, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f172511g = r14;
            this.f172512h = interfaceC5604i;
            this.f172513i = function3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            b bVar = new b(this.f172511g, this.f172512h, this.f172513i, continuation);
            bVar.f172510f = obj;
            return bVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC5606j<? super R> interfaceC5606j, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC5606j, continuation)).invokeSuspend(Unit.f159932a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x0058, code lost:
        
            if (r7.collect(r4, r6) == r0) goto L16;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r6.f172509e
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L26
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.m122984b(r7)
                goto L5b
            L12:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L1a:
                java.lang.Object r1 = r6.f172508d
                kotlin.jvm.internal.Ref$ObjectRef r1 = (kotlin.jvm.internal.Ref.ObjectRef) r1
                java.lang.Object r3 = r6.f172510f
                aw3.j r3 = (aw3.InterfaceC5606j) r3
                kotlin.ResultKt.m122984b(r7)
                goto L44
            L26:
                kotlin.ResultKt.m122984b(r7)
                java.lang.Object r7 = r6.f172510f
                aw3.j r7 = (aw3.InterfaceC5606j) r7
                kotlin.jvm.internal.Ref$ObjectRef r1 = new kotlin.jvm.internal.Ref$ObjectRef
                r1.<init>()
                R r4 = r6.f172511g
                r1.f160328d = r4
                r6.f172510f = r7
                r6.f172508d = r1
                r6.f172509e = r3
                java.lang.Object r3 = r7.emit(r4, r6)
                if (r3 != r0) goto L43
                goto L5a
            L43:
                r3 = r7
            L44:
                aw3.i<T> r7 = r6.f172512h
                l7.m$b$a r4 = new l7.m$b$a
                kotlin.jvm.functions.Function3<R, T, kotlin.coroutines.Continuation<? super R>, java.lang.Object> r5 = r6.f172513i
                r4.<init>(r1, r5, r3)
                r1 = 0
                r6.f172510f = r1
                r6.f172508d = r1
                r6.f172509e = r2
                java.lang.Object r6 = r7.collect(r4, r6)
                if (r6 != r0) goto L5b
            L5a:
                return r0
            L5b:
                kotlin.Unit r6 = kotlin.Unit.f159932a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: p401l7.C43176m.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* compiled from: FlowExt.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00010\u0002H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"T", "R", "Ll7/t0;", "", "<anonymous>", "(Ll7/t0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.paging.FlowExtKt$simpleTransformLatest$1", m123675f = "FlowExt.kt", m123676l = {89}, m123677m = "invokeSuspend")
    /* renamed from: l7.m$c */
    public static final class c<R> extends SuspendLambda implements Function2<InterfaceC43191t0<R>, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f172522d;

        /* renamed from: e */
        public /* synthetic */ Object f172523e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC5604i<T> f172524f;

        /* renamed from: g */
        public final /* synthetic */ Function3<InterfaceC5606j<? super R>, T, Continuation<? super Unit>, Object> f172525g;

        /* JADX INFO: Add missing generic type declarations: [T] */
        /* compiled from: FlowExt.kt */
        @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@"}, m122960d2 = {"<anonymous>", "", "T", "R", "value"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
        @DebugMetadata(m123674c = "androidx.paging.FlowExtKt$simpleTransformLatest$1$1", m123675f = "FlowExt.kt", m123676l = {90}, m123677m = "invokeSuspend")
        /* renamed from: l7.m$c$a */
        public static final class a<T> extends SuspendLambda implements Function2<T, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f172526d;

            /* renamed from: e */
            public /* synthetic */ Object f172527e;

            /* renamed from: f */
            public final /* synthetic */ Function3<InterfaceC5606j<? super R>, T, Continuation<? super Unit>, Object> f172528f;

            /* renamed from: g */
            public final /* synthetic */ C43160e<R> f172529g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(Function3<? super InterfaceC5606j<? super R>, ? super T, ? super Continuation<? super Unit>, ? extends Object> function3, C43160e<R> c43160e, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f172528f = function3;
                this.f172529g = c43160e;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                a aVar = new a(this.f172528f, this.f172529g, continuation);
                aVar.f172527e = obj;
                return aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f172526d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    Object obj2 = this.f172527e;
                    Function3<InterfaceC5606j<? super R>, T, Continuation<? super Unit>, Object> function3 = this.f172528f;
                    C43160e<R> c43160e = this.f172529g;
                    this.f172526d = 1;
                    if (function3.invoke(c43160e, obj2, this) == objM68194g) {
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
            /* renamed from: m, reason: merged with bridge method [inline-methods] */
            public final Object invoke(T t14, Continuation<? super Unit> continuation) {
                return ((a) create(t14, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(InterfaceC5604i<? extends T> interfaceC5604i, Function3<? super InterfaceC5606j<? super R>, ? super T, ? super Continuation<? super Unit>, ? extends Object> function3, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f172524f = interfaceC5604i;
            this.f172525g = function3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            c cVar = new c(this.f172524f, this.f172525g, continuation);
            cVar.f172523e = obj;
            return cVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f172522d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC43191t0 interfaceC43191t0 = (InterfaceC43191t0) this.f172523e;
                InterfaceC5604i<T> interfaceC5604i = this.f172524f;
                a aVar = new a(this.f172525g, new C43160e(interfaceC43191t0), null);
                this.f172522d = 1;
                if (C5608k.m25696k(interfaceC5604i, aVar, this) == objM68194g) {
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
        /* renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@NotNull InterfaceC43191t0<R> interfaceC43191t0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC43191t0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    @NotNull
    /* renamed from: b */
    public static final <T> InterfaceC5604i<T> m136255b(@NotNull InterfaceC5604i<? extends T> interfaceC5604i, @NotNull Function3<? super T, ? super T, ? super Continuation<? super T>, ? extends Object> operation) {
        Intrinsics.checkNotNullParameter(interfaceC5604i, "<this>");
        Intrinsics.checkNotNullParameter(operation, "operation");
        return C5608k.m25659J(new a(interfaceC5604i, operation, null));
    }

    @NotNull
    /* renamed from: c */
    public static final <T, R> InterfaceC5604i<R> m136256c(@NotNull InterfaceC5604i<? extends T> interfaceC5604i, R r14, @NotNull Function3<? super R, ? super T, ? super Continuation<? super R>, ? extends Object> operation) {
        Intrinsics.checkNotNullParameter(interfaceC5604i, "<this>");
        Intrinsics.checkNotNullParameter(operation, "operation");
        return C5608k.m25659J(new b(r14, interfaceC5604i, operation, null));
    }

    @NotNull
    /* renamed from: d */
    public static final <T, R> InterfaceC5604i<R> m136257d(@NotNull InterfaceC5604i<? extends T> interfaceC5604i, @NotNull Function3<? super InterfaceC5606j<? super R>, ? super T, ? super Continuation<? super Unit>, ? extends Object> transform) {
        Intrinsics.checkNotNullParameter(interfaceC5604i, "<this>");
        Intrinsics.checkNotNullParameter(transform, "transform");
        return C43189s0.m136328a(new c(interfaceC5604i, transform, null));
    }
}
