package p059cb;

import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.bookings.fragment.PendingPointsDialogFragment;
import com.expedia.bookings.utils.Constants;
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
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: flows.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001ao\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022B\u0010\f\u001a>\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0004\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0003¢\u0006\u0002\b\u000bH\u0000¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"T", "R", "Law3/i;", "Lkotlin/Function3;", "Law3/j;", "Lkotlin/ParameterName;", "name", "value", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "transform", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Law3/i;Lkotlin/jvm/functions/Function3;)Law3/i;", "apollo-runtime_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: cb.f */
/* loaded from: classes12.dex */
public final class C7817f {

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* compiled from: flows.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"R", "Law3/j;", "", "<anonymous>", "(Law3/j;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.apollographql.apollo.internal.FlowsKt$transformWhile$1", m123675f = "flows.kt", m123676l = {Constants.ITIN_WEBVIEW_REFRESH_ON_EXIT_CODE}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: cb.f$a */
    public static final class a<R> extends SuspendLambda implements Function2<InterfaceC5606j<? super R>, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f40125d;

        /* renamed from: e */
        public /* synthetic */ Object f40126e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC5604i<T> f40127f;

        /* renamed from: g */
        public final /* synthetic */ Function3<InterfaceC5606j<? super R>, T, Continuation<? super Boolean>, Object> f40128g;

        /* JADX INFO: Add missing generic type declarations: [T] */
        /* compiled from: flows.kt */
        @Metadata(m122959d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0018\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00028\u0000H\u0096@¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"cb/f$a$a", "Law3/j;", "value", "", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "apollo-runtime_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: cb.f$a$a, reason: collision with other inner class name */
        public static final class C89353a<T> implements InterfaceC5606j<T> {

            /* renamed from: d */
            public final /* synthetic */ Function3 f40129d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC5606j f40130e;

            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @DebugMetadata(m123674c = "com.apollographql.apollo.internal.FlowsKt$transformWhile$1$invokeSuspend$$inlined$collectWhile$1", m123675f = "flows.kt", m123676l = {PendingPointsDialogFragment.HOTEL_DAYS}, m123677m = "emit")
            /* renamed from: cb.f$a$a$a, reason: collision with other inner class name */
            public static final class C89354a extends ContinuationImpl {

                /* renamed from: d */
                public Object f40131d;

                /* renamed from: e */
                public /* synthetic */ Object f40132e;

                /* renamed from: f */
                public int f40133f;

                public C89354a(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.f40132e = obj;
                    this.f40133f |= Integer.MIN_VALUE;
                    return C89353a.this.emit(null, this);
                }
            }

            public C89353a(Function3 function3, InterfaceC5606j interfaceC5606j) {
                this.f40129d = function3;
                this.f40130e = interfaceC5606j;
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @Override // aw3.InterfaceC5606j
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public java.lang.Object emit(T r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
                /*
                    r4 = this;
                    boolean r0 = r6 instanceof p059cb.C7817f.a.C89353a.C89354a
                    if (r0 == 0) goto L13
                    r0 = r6
                    cb.f$a$a$a r0 = (p059cb.C7817f.a.C89353a.C89354a) r0
                    int r1 = r0.f40133f
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f40133f = r1
                    goto L18
                L13:
                    cb.f$a$a$a r0 = new cb.f$a$a$a
                    r0.<init>(r6)
                L18:
                    java.lang.Object r6 = r0.f40132e
                    java.lang.Object r1 = du3.C23268a.m68194g()
                    int r2 = r0.f40133f
                    r3 = 1
                    if (r2 == 0) goto L35
                    if (r2 != r3) goto L2d
                    java.lang.Object r4 = r0.f40131d
                    cb.f$a$a r4 = (p059cb.C7817f.a.C89353a) r4
                    kotlin.ResultKt.m122984b(r6)
                    goto L4f
                L2d:
                    java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                    java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                    r4.<init>(r5)
                    throw r4
                L35:
                    kotlin.ResultKt.m122984b(r6)
                    kotlin.jvm.functions.Function3 r6 = r4.f40129d
                    aw3.j r2 = r4.f40130e
                    r0.f40131d = r4
                    r0.f40133f = r3
                    r3 = 6
                    kotlin.jvm.internal.InlineMarker.m123805c(r3)
                    java.lang.Object r6 = r6.invoke(r2, r5, r0)
                    r5 = 7
                    kotlin.jvm.internal.InlineMarker.m123805c(r5)
                    if (r6 != r1) goto L4f
                    return r1
                L4f:
                    java.lang.Boolean r6 = (java.lang.Boolean) r6
                    boolean r5 = r6.booleanValue()
                    if (r5 == 0) goto L5a
                    kotlin.Unit r4 = kotlin.Unit.f159932a
                    return r4
                L5a:
                    cb.a r5 = new cb.a
                    r5.<init>(r4)
                    throw r5
                */
                throw new UnsupportedOperationException("Method not decompiled: p059cb.C7817f.a.C89353a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        /* compiled from: flows.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: cb.f$a$b */
        public static final class b<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ C89353a f40135d;

            public b(C89353a c89353a) {
                this.f40135d = c89353a;
            }

            @Override // aw3.InterfaceC5606j
            public final Object emit(T t14, Continuation<? super Unit> continuation) {
                Object objEmit = this.f40135d.emit(t14, continuation);
                return objEmit == C23268a.m68194g() ? objEmit : Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC5604i<? extends T> interfaceC5604i, Function3<? super InterfaceC5606j<? super R>, ? super T, ? super Continuation<? super Boolean>, ? extends Object> function3, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f40127f = interfaceC5604i;
            this.f40128g = function3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f40127f, this.f40128g, continuation);
            aVar.f40126e = obj;
            return aVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC5606j<? super R> interfaceC5606j, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC5606j, continuation)).invokeSuspend(Unit.f159932a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C89353a c89353a;
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f40125d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5606j interfaceC5606j = (InterfaceC5606j) this.f40126e;
                InterfaceC5604i<T> interfaceC5604i = this.f40127f;
                C89353a c89353a2 = new C89353a(this.f40128g, interfaceC5606j);
                try {
                    b bVar = new b(c89353a2);
                    this.f40126e = c89353a2;
                    this.f40125d = 1;
                    if (interfaceC5604i.collect(bVar, this) == objM68194g) {
                        return objM68194g;
                    }
                } catch (C7812a e14) {
                    e = e14;
                    c89353a = c89353a2;
                    e.m32226a(c89353a);
                    return Unit.f159932a;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c89353a = (C89353a) this.f40126e;
                try {
                    ResultKt.m122984b(obj);
                } catch (C7812a e15) {
                    e = e15;
                    e.m32226a(c89353a);
                    return Unit.f159932a;
                }
            }
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: a */
    public static final <T, R> InterfaceC5604i<R> m32241a(@NotNull InterfaceC5604i<? extends T> interfaceC5604i, @NotNull Function3<? super InterfaceC5606j<? super R>, ? super T, ? super Continuation<? super Boolean>, ? extends Object> transform) {
        Intrinsics.checkNotNullParameter(interfaceC5604i, "<this>");
        Intrinsics.checkNotNullParameter(transform, "transform");
        return C5608k.m25659J(new a(interfaceC5604i, transform, null));
    }
}
