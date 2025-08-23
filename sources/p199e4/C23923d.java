package p199e4;

import com.activeandroid.DatabaseHelper;
import com.expedia.bookings.fragment.PendingPointsDialogFragment;
import com.expedia.bookings.webview.WebViewConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DataMigrationInitializer.kt */
@Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0000\u0018\u0000 \u0003*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001\u0003¨\u0006\u0004"}, m122960d2 = {"Le4/d;", "T", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "datastore-core"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: e4.d */
/* loaded from: classes.dex */
public final class C23923d<T> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* compiled from: DataMigrationInitializer.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J[\u0010\u000f\u001a3\b\u0001\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00028\u00010\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\u0006\u0012\u0004\u0018\u00010\u00010\b\"\u0004\b\u0001\u0010\u00042\u0012\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00060\u0005ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010J;\u0010\u0011\u001a\u00020\u000e\"\u0004\b\u0001\u0010\u00042\u0012\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00060\u00052\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00010\tH\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0013"}, m122960d2 = {"Le4/d$a;", "", "<init>", "()V", "T", "", "Le4/c;", DatabaseHelper.MIGRATION_PATH, "Lkotlin/Function2;", "Le4/h;", "Lkotlin/ParameterName;", "name", "api", "Lkotlin/coroutines/Continuation;", "", "b", "(Ljava/util/List;)Lkotlin/jvm/functions/Function2;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/util/List;Le4/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "datastore-core"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: e4.d$a, reason: from kotlin metadata */
    public static final class Companion {

        /* compiled from: DataMigrationInitializer.kt */
        @Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00010\u0001H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"T", "Le4/h;", "api", "", "<anonymous>", "(Le4/h;)V"}, m122961k = 3, m122962mv = {1, 5, 1})
        @DebugMetadata(m123674c = "androidx.datastore.core.DataMigrationInitializer$Companion$getInitializer$1", m123675f = "DataMigrationInitializer.kt", m123676l = {WebViewConstants.MINIMUM_LOADER_VALUE_TO_SHOW_CHECKOUT}, m123677m = "invokeSuspend")
        /* renamed from: e4.d$a$a, reason: collision with other inner class name */
        public static final class C89647a extends SuspendLambda implements Function2<InterfaceC23927h<T>, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f83938d;

            /* renamed from: e */
            public /* synthetic */ Object f83939e;

            /* renamed from: f */
            public final /* synthetic */ List<InterfaceC23922c<T>> f83940f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C89647a(List<? extends InterfaceC23922c<T>> list, Continuation<? super C89647a> continuation) {
                super(2, continuation);
                this.f83940f = list;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                C89647a c89647a = new C89647a(this.f83940f, continuation);
                c89647a.f83939e = obj;
                return c89647a;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f83938d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    InterfaceC23927h interfaceC23927h = (InterfaceC23927h) this.f83939e;
                    Companion companion = C23923d.INSTANCE;
                    List<InterfaceC23922c<T>> list = this.f83940f;
                    this.f83938d = 1;
                    if (companion.m70357c(list, interfaceC23927h, this) == objM68194g) {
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
            public final Object invoke(@NotNull InterfaceC23927h<T> interfaceC23927h, Continuation<? super Unit> continuation) {
                return ((C89647a) create(interfaceC23927h, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* compiled from: DataMigrationInitializer.kt */
        @Metadata(m122961k = 3, m122962mv = {1, 5, 1}, m122964xi = 48)
        @DebugMetadata(m123674c = "androidx.datastore.core.DataMigrationInitializer$Companion", m123675f = "DataMigrationInitializer.kt", m123676l = {42, 57}, m123677m = "runMigrations")
        /* renamed from: e4.d$a$b */
        public static final class b<T> extends ContinuationImpl {

            /* renamed from: d */
            public Object f83941d;

            /* renamed from: e */
            public Object f83942e;

            /* renamed from: f */
            public /* synthetic */ Object f83943f;

            /* renamed from: h */
            public int f83945h;

            public b(Continuation<? super b> continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                this.f83943f = obj;
                this.f83945h |= Integer.MIN_VALUE;
                return Companion.this.m70357c(null, null, this);
            }
        }

        /* compiled from: DataMigrationInitializer.kt */
        @Metadata(m122959d1 = {"\u0000\u0004\n\u0002\b\u0003\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u0002H\u0001H\u008a@"}, m122960d2 = {"<anonymous>", "T", "startingData"}, m122961k = 3, m122962mv = {1, 5, 1}, m122964xi = 48)
        @DebugMetadata(m123674c = "androidx.datastore.core.DataMigrationInitializer$Companion$runMigrations$2", m123675f = "DataMigrationInitializer.kt", m123676l = {44, 46}, m123677m = "invokeSuspend")
        /* renamed from: e4.d$a$c */
        public static final class c extends SuspendLambda implements Function2<T, Continuation<? super T>, Object> {

            /* renamed from: d */
            public Object f83946d;

            /* renamed from: e */
            public Object f83947e;

            /* renamed from: f */
            public Object f83948f;

            /* renamed from: g */
            public int f83949g;

            /* renamed from: h */
            public /* synthetic */ Object f83950h;

            /* renamed from: i */
            public final /* synthetic */ List<InterfaceC23922c<T>> f83951i;

            /* renamed from: j */
            public final /* synthetic */ List<Function1<Continuation<? super Unit>, Object>> f83952j;

            /* compiled from: DataMigrationInitializer.kt */
            @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0002H\u008a@"}, m122960d2 = {"<anonymous>", "", "T"}, m122961k = 3, m122962mv = {1, 5, 1}, m122964xi = 48)
            @DebugMetadata(m123674c = "androidx.datastore.core.DataMigrationInitializer$Companion$runMigrations$2$1$1", m123675f = "DataMigrationInitializer.kt", m123676l = {PendingPointsDialogFragment.CRUISE_DAYS}, m123677m = "invokeSuspend")
            /* renamed from: e4.d$a$c$a, reason: collision with other inner class name */
            public static final class C89648a extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

                /* renamed from: d */
                public int f83953d;

                /* renamed from: e */
                public final /* synthetic */ InterfaceC23922c<T> f83954e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C89648a(InterfaceC23922c<T> interfaceC23922c, Continuation<? super C89648a> continuation) {
                    super(1, continuation);
                    this.f83954e = interfaceC23922c;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
                    return new C89648a(this.f83954e, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(@NotNull Object obj) {
                    Object objM68194g = C23268a.m68194g();
                    int i14 = this.f83953d;
                    if (i14 == 0) {
                        ResultKt.m122984b(obj);
                        InterfaceC23922c<T> interfaceC23922c = this.f83954e;
                        this.f83953d = 1;
                        if (interfaceC23922c.m70353b(this) == objM68194g) {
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

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Continuation<? super Unit> continuation) {
                    return ((C89648a) create(continuation)).invokeSuspend(Unit.f159932a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public c(List<? extends InterfaceC23922c<T>> list, List<Function1<Continuation<? super Unit>, Object>> list2, Continuation<? super c> continuation) {
                super(2, continuation);
                this.f83951i = list;
                this.f83952j = list2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                c cVar = new c(this.f83951i, this.f83952j, continuation);
                cVar.f83950h = obj;
                return cVar;
            }

            /* JADX WARN: Removed duplicated region for block: B:13:0x004c  */
            /* JADX WARN: Removed duplicated region for block: B:19:0x0070  */
            /* JADX WARN: Removed duplicated region for block: B:23:0x008c  */
            /* JADX WARN: Removed duplicated region for block: B:24:0x008e A[RETURN] */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r10) {
                /*
                    r9 = this;
                    java.lang.Object r0 = du3.C23268a.m68194g()
                    int r1 = r9.f83949g
                    r2 = 2
                    r3 = 1
                    if (r1 == 0) goto L37
                    if (r1 == r3) goto L22
                    if (r1 != r2) goto L1a
                    java.lang.Object r1 = r9.f83946d
                    java.util.Iterator r1 = (java.util.Iterator) r1
                    java.lang.Object r4 = r9.f83950h
                    java.util.List r4 = (java.util.List) r4
                    kotlin.ResultKt.m122984b(r10)
                    goto L46
                L1a:
                    java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                    java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                    r9.<init>(r10)
                    throw r9
                L22:
                    java.lang.Object r1 = r9.f83948f
                    java.lang.Object r4 = r9.f83947e
                    e4.c r4 = (p199e4.InterfaceC23922c) r4
                    java.lang.Object r5 = r9.f83946d
                    java.util.Iterator r5 = (java.util.Iterator) r5
                    java.lang.Object r6 = r9.f83950h
                    java.util.List r6 = (java.util.List) r6
                    kotlin.ResultKt.m122984b(r10)
                    r8 = r6
                    r6 = r4
                    r4 = r8
                    goto L68
                L37:
                    kotlin.ResultKt.m122984b(r10)
                    java.lang.Object r10 = r9.f83950h
                    java.util.List<e4.c<T>> r1 = r9.f83951i
                    java.lang.Iterable r1 = (java.lang.Iterable) r1
                    java.util.List<kotlin.jvm.functions.Function1<kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object>> r4 = r9.f83952j
                    java.util.Iterator r1 = r1.iterator()
                L46:
                    boolean r5 = r1.hasNext()
                    if (r5 == 0) goto L8e
                    java.lang.Object r5 = r1.next()
                    e4.c r5 = (p199e4.InterfaceC23922c) r5
                    r9.f83950h = r4
                    r9.f83946d = r1
                    r9.f83947e = r5
                    r9.f83948f = r10
                    r9.f83949g = r3
                    java.lang.Object r6 = r5.m70352a(r10, r9)
                    if (r6 != r0) goto L63
                    goto L89
                L63:
                    r8 = r1
                    r1 = r10
                    r10 = r6
                    r6 = r5
                    r5 = r8
                L68:
                    java.lang.Boolean r10 = (java.lang.Boolean) r10
                    boolean r10 = r10.booleanValue()
                    if (r10 == 0) goto L8c
                    e4.d$a$c$a r10 = new e4.d$a$c$a
                    r7 = 0
                    r10.<init>(r6, r7)
                    r4.add(r10)
                    r9.f83950h = r4
                    r9.f83946d = r5
                    r9.f83947e = r7
                    r9.f83948f = r7
                    r9.f83949g = r2
                    java.lang.Object r10 = r6.m70354c(r1, r9)
                    if (r10 != r0) goto L8a
                L89:
                    return r0
                L8a:
                    r1 = r5
                    goto L46
                L8c:
                    r10 = r1
                    goto L8a
                L8e:
                    return r10
                */
                throw new UnsupportedOperationException("Method not decompiled: p199e4.C23923d.Companion.c.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            @Override // kotlin.jvm.functions.Function2
            /* renamed from: m, reason: merged with bridge method [inline-methods] */
            public final Object invoke(T t14, Continuation<? super T> continuation) {
                return ((c) create(t14, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: b */
        public final <T> Function2<InterfaceC23927h<T>, Continuation<? super Unit>, Object> m70356b(@NotNull List<? extends InterfaceC23922c<T>> migrations) {
            Intrinsics.checkNotNullParameter(migrations, "migrations");
            return new C89647a(migrations, null);
        }

        /* JADX WARN: Removed duplicated region for block: B:27:0x0072  */
        /* JADX WARN: Removed duplicated region for block: B:37:0x009d  */
        /* JADX WARN: Removed duplicated region for block: B:39:0x00a0  */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        /* JADX WARN: Type inference failed for: r5v4, types: [T, java.lang.Throwable] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x0089 -> B:25:0x006c). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x008c -> B:25:0x006c). Please report as a decompilation issue!!! */
        /* renamed from: c */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final <T> java.lang.Object m70357c(java.util.List<? extends p199e4.InterfaceC23922c<T>> r6, p199e4.InterfaceC23927h<T> r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) throws java.lang.Throwable {
            /*
                r5 = this;
                boolean r0 = r8 instanceof p199e4.C23923d.Companion.b
                if (r0 == 0) goto L13
                r0 = r8
                e4.d$a$b r0 = (p199e4.C23923d.Companion.b) r0
                int r1 = r0.f83945h
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f83945h = r1
                goto L18
            L13:
                e4.d$a$b r0 = new e4.d$a$b
                r0.<init>(r8)
            L18:
                java.lang.Object r5 = r0.f83943f
                java.lang.Object r8 = du3.C23268a.m68194g()
                int r1 = r0.f83945h
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L46
                if (r1 == r3) goto L3e
                if (r1 != r2) goto L36
                java.lang.Object r6 = r0.f83942e
                java.util.Iterator r6 = (java.util.Iterator) r6
                java.lang.Object r7 = r0.f83941d
                kotlin.jvm.internal.Ref$ObjectRef r7 = (kotlin.jvm.internal.Ref.ObjectRef) r7
                kotlin.ResultKt.m122984b(r5)     // Catch: java.lang.Throwable -> L34
                goto L6c
            L34:
                r5 = move-exception
                goto L85
            L36:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L3e:
                java.lang.Object r6 = r0.f83941d
                java.util.List r6 = (java.util.List) r6
                kotlin.ResultKt.m122984b(r5)
                goto L60
            L46:
                kotlin.ResultKt.m122984b(r5)
                java.util.ArrayList r5 = new java.util.ArrayList
                r5.<init>()
                e4.d$a$c r1 = new e4.d$a$c
                r4 = 0
                r1.<init>(r6, r5, r4)
                r0.f83941d = r5
                r0.f83945h = r3
                java.lang.Object r6 = r7.mo70363a(r1, r0)
                if (r6 != r8) goto L5f
                goto L84
            L5f:
                r6 = r5
            L60:
                kotlin.jvm.internal.Ref$ObjectRef r5 = new kotlin.jvm.internal.Ref$ObjectRef
                r5.<init>()
                java.lang.Iterable r6 = (java.lang.Iterable) r6
                java.util.Iterator r6 = r6.iterator()
                r7 = r5
            L6c:
                boolean r5 = r6.hasNext()
                if (r5 == 0) goto L97
                java.lang.Object r5 = r6.next()
                kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
                r0.f83941d = r7     // Catch: java.lang.Throwable -> L34
                r0.f83942e = r6     // Catch: java.lang.Throwable -> L34
                r0.f83945h = r2     // Catch: java.lang.Throwable -> L34
                java.lang.Object r5 = r5.invoke(r0)     // Catch: java.lang.Throwable -> L34
                if (r5 != r8) goto L6c
            L84:
                return r8
            L85:
                T r1 = r7.f160328d
                if (r1 != 0) goto L8c
                r7.f160328d = r5
                goto L6c
            L8c:
                kotlin.jvm.internal.Intrinsics.m123812g(r1)
                T r1 = r7.f160328d
                java.lang.Throwable r1 = (java.lang.Throwable) r1
                au3.C5427b.m25156a(r1, r5)
                goto L6c
            L97:
                T r5 = r7.f160328d
                java.lang.Throwable r5 = (java.lang.Throwable) r5
                if (r5 != 0) goto La0
                kotlin.Unit r5 = kotlin.Unit.f159932a
                return r5
            La0:
                throw r5
            */
            throw new UnsupportedOperationException("Method not decompiled: p199e4.C23923d.Companion.m70357c(java.util.List, e4.h, kotlin.coroutines.Continuation):java.lang.Object");
        }

        public Companion() {
        }
    }
}
