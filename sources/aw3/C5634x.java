package aw3;

import com.expedia.account.presenter.Presenter;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.webview.WebViewConstants;
import com.expedia.bookingservicing.common.tracking.TrackingConstantsKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: Limit.kt */
@Metadata(m122959d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a+\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001aG\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\"\u0010\n\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0006¢\u0006\u0004\b\u000b\u0010\f\u001a+\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\r\u0010\u0005\u001a0\u0010\u0012\u001a\u00020\u0011\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u000f\u001a\u00028\u00002\u0006\u0010\u0010\u001a\u00020\tH\u0082@¢\u0006\u0004\b\u0012\u0010\u0013\u001aG\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\"\u0010\n\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0006¢\u0006\u0004\b\u0014\u0010\f¨\u0006\u0015"}, m122960d2 = {"T", "Law3/i;", "", "count", "b", "(Law3/i;I)Law3/i;", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "", "predicate", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Law3/i;Lkotlin/jvm/functions/Function2;)Law3/i;", "e", "Law3/j;", "value", "ownershipMarker", "", "d", "(Law3/j;Ljava/lang/Object;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", PhoneLaunchActivity.TAG, "kotlinx-coroutines-core"}, m122961k = 5, m122962mv = {2, 0, 0}, m122964xi = 48, m122965xs = "kotlinx/coroutines/flow/FlowKt")
@SourceDebugExtension
/* renamed from: aw3.x */
/* loaded from: classes11.dex */
public final /* synthetic */ class C5634x {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: SafeCollector.common.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"aw3/x$a", "Law3/i;", "Law3/j;", "collector", "", "collect", "(Law3/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: aw3.x$a */
    public static final class a<T> implements InterfaceC5604i<T> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC5604i f29992d;

        /* renamed from: e */
        public final /* synthetic */ int f29993e;

        public a(InterfaceC5604i interfaceC5604i, int i14) {
            this.f29992d = interfaceC5604i;
            this.f29993e = i14;
        }

        @Override // aw3.InterfaceC5604i
        public Object collect(InterfaceC5606j<? super T> interfaceC5606j, Continuation<? super Unit> continuation) {
            Object objCollect = this.f29992d.collect(new b(new Ref.IntRef(), this.f29993e, interfaceC5606j), continuation);
            return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
        }
    }

    /* compiled from: Limit.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: aw3.x$b */
    public static final class b<T> implements InterfaceC5606j {

        /* renamed from: d */
        public final /* synthetic */ Ref.IntRef f29994d;

        /* renamed from: e */
        public final /* synthetic */ int f29995e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC5606j<T> f29996f;

        /* compiled from: Limit.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @DebugMetadata(m123674c = "kotlinx.coroutines.flow.FlowKt__LimitKt$drop$2$1", m123675f = "Limit.kt", m123676l = {21}, m123677m = "emit")
        /* renamed from: aw3.x$b$a */
        public static final class a extends ContinuationImpl {

            /* renamed from: d */
            public /* synthetic */ Object f29997d;

            /* renamed from: e */
            public final /* synthetic */ b<T> f29998e;

            /* renamed from: f */
            public int f29999f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(b<? super T> bVar, Continuation<? super a> continuation) {
                super(continuation);
                this.f29998e = bVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.f29997d = obj;
                this.f29999f |= Integer.MIN_VALUE;
                return this.f29998e.emit(null, this);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public b(Ref.IntRef intRef, int i14, InterfaceC5606j<? super T> interfaceC5606j) {
            this.f29994d = intRef;
            this.f29995e = i14;
            this.f29996f = interfaceC5606j;
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // aw3.InterfaceC5606j
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object emit(T r6, kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
            /*
                r5 = this;
                boolean r0 = r7 instanceof aw3.C5634x.b.a
                if (r0 == 0) goto L13
                r0 = r7
                aw3.x$b$a r0 = (aw3.C5634x.b.a) r0
                int r1 = r0.f29999f
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f29999f = r1
                goto L18
            L13:
                aw3.x$b$a r0 = new aw3.x$b$a
                r0.<init>(r5, r7)
            L18:
                java.lang.Object r7 = r0.f29997d
                java.lang.Object r1 = du3.C23268a.m68194g()
                int r2 = r0.f29999f
                r3 = 1
                if (r2 == 0) goto L31
                if (r2 != r3) goto L29
                kotlin.ResultKt.m122984b(r7)
                goto L47
            L29:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L31:
                kotlin.ResultKt.m122984b(r7)
                kotlin.jvm.internal.Ref$IntRef r7 = r5.f29994d
                int r2 = r7.f160326d
                int r4 = r5.f29995e
                if (r2 < r4) goto L4a
                aw3.j<T> r5 = r5.f29996f
                r0.f29999f = r3
                java.lang.Object r5 = r5.emit(r6, r0)
                if (r5 != r1) goto L47
                return r1
            L47:
                kotlin.Unit r5 = kotlin.Unit.f159932a
                return r5
            L4a:
                int r2 = r2 + r3
                r7.f160326d = r2
                kotlin.Unit r5 = kotlin.Unit.f159932a
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: aw3.C5634x.b.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: SafeCollector.common.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"aw3/x$c", "Law3/i;", "Law3/j;", "collector", "", "collect", "(Law3/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: aw3.x$c */
    public static final class c<T> implements InterfaceC5604i<T> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC5604i f30000d;

        /* renamed from: e */
        public final /* synthetic */ Function2 f30001e;

        public c(InterfaceC5604i interfaceC5604i, Function2 function2) {
            this.f30000d = interfaceC5604i;
            this.f30001e = function2;
        }

        @Override // aw3.InterfaceC5604i
        public Object collect(InterfaceC5606j<? super T> interfaceC5606j, Continuation<? super Unit> continuation) {
            Object objCollect = this.f30000d.collect(new d(new Ref.BooleanRef(), interfaceC5606j, this.f30001e), continuation);
            return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
        }
    }

    /* compiled from: Limit.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: aw3.x$d */
    public static final class d<T> implements InterfaceC5606j {

        /* renamed from: d */
        public final /* synthetic */ Ref.BooleanRef f30002d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC5606j<T> f30003e;

        /* renamed from: f */
        public final /* synthetic */ Function2<T, Continuation<? super Boolean>, Object> f30004f;

        /* compiled from: Limit.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @DebugMetadata(m123674c = "kotlinx.coroutines.flow.FlowKt__LimitKt$dropWhile$1$1", m123675f = "Limit.kt", m123676l = {WebViewConstants.MINIMUM_LOADER_VALUE_TO_SHOW_CHECKOUT, Presenter.FLAG_SKIP_ANIMATION_TIME, 36}, m123677m = "emit")
        /* renamed from: aw3.x$d$a */
        public static final class a extends ContinuationImpl {

            /* renamed from: d */
            public Object f30005d;

            /* renamed from: e */
            public Object f30006e;

            /* renamed from: f */
            public /* synthetic */ Object f30007f;

            /* renamed from: g */
            public final /* synthetic */ d<T> f30008g;

            /* renamed from: h */
            public int f30009h;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(d<? super T> dVar, Continuation<? super a> continuation) {
                super(continuation);
                this.f30008g = dVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.f30007f = obj;
                this.f30009h |= Integer.MIN_VALUE;
                return this.f30008g.emit(null, this);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public d(Ref.BooleanRef booleanRef, InterfaceC5606j<? super T> interfaceC5606j, Function2<? super T, ? super Continuation<? super Boolean>, ? extends Object> function2) {
            this.f30002d = booleanRef;
            this.f30003e = interfaceC5606j;
            this.f30004f = function2;
        }

        /* JADX WARN: Code restructure failed: missing block: B:21:0x0056, code lost:
        
            if (r6.emit(r7, r0) == r1) goto L32;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x0084, code lost:
        
            if (r6.emit(r7, r0) == r1) goto L32;
         */
        /* JADX WARN: Removed duplicated region for block: B:30:0x0073  */
        /* JADX WARN: Removed duplicated region for block: B:35:0x008a  */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // aw3.InterfaceC5606j
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object emit(T r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
            /*
                r6 = this;
                boolean r0 = r8 instanceof aw3.C5634x.d.a
                if (r0 == 0) goto L13
                r0 = r8
                aw3.x$d$a r0 = (aw3.C5634x.d.a) r0
                int r1 = r0.f30009h
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f30009h = r1
                goto L18
            L13:
                aw3.x$d$a r0 = new aw3.x$d$a
                r0.<init>(r6, r8)
            L18:
                java.lang.Object r8 = r0.f30007f
                java.lang.Object r1 = du3.C23268a.m68194g()
                int r2 = r0.f30009h
                r3 = 3
                r4 = 2
                r5 = 1
                if (r2 == 0) goto L45
                if (r2 == r5) goto L41
                if (r2 == r4) goto L37
                if (r2 != r3) goto L2f
                kotlin.ResultKt.m122984b(r8)
                goto L87
            L2f:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L37:
                java.lang.Object r7 = r0.f30006e
                java.lang.Object r6 = r0.f30005d
                aw3.x$d r6 = (aw3.C5634x.d) r6
                kotlin.ResultKt.m122984b(r8)
                goto L6b
            L41:
                kotlin.ResultKt.m122984b(r8)
                goto L59
            L45:
                kotlin.ResultKt.m122984b(r8)
                kotlin.jvm.internal.Ref$BooleanRef r8 = r6.f30002d
                boolean r8 = r8.f160321d
                if (r8 == 0) goto L5c
                aw3.j<T> r6 = r6.f30003e
                r0.f30009h = r5
                java.lang.Object r6 = r6.emit(r7, r0)
                if (r6 != r1) goto L59
                goto L86
            L59:
                kotlin.Unit r6 = kotlin.Unit.f159932a
                return r6
            L5c:
                kotlin.jvm.functions.Function2<T, kotlin.coroutines.Continuation<? super java.lang.Boolean>, java.lang.Object> r8 = r6.f30004f
                r0.f30005d = r6
                r0.f30006e = r7
                r0.f30009h = r4
                java.lang.Object r8 = r8.invoke(r7, r0)
                if (r8 != r1) goto L6b
                goto L86
            L6b:
                java.lang.Boolean r8 = (java.lang.Boolean) r8
                boolean r8 = r8.booleanValue()
                if (r8 != 0) goto L8a
                kotlin.jvm.internal.Ref$BooleanRef r8 = r6.f30002d
                r8.f160321d = r5
                aw3.j<T> r6 = r6.f30003e
                r8 = 0
                r0.f30005d = r8
                r0.f30006e = r8
                r0.f30009h = r3
                java.lang.Object r6 = r6.emit(r7, r0)
                if (r6 != r1) goto L87
            L86:
                return r1
            L87:
                kotlin.Unit r6 = kotlin.Unit.f159932a
                return r6
            L8a:
                kotlin.Unit r6 = kotlin.Unit.f159932a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: aw3.C5634x.d.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    /* compiled from: Limit.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "kotlinx.coroutines.flow.FlowKt__LimitKt", m123675f = "Limit.kt", m123676l = {TrackingConstantsKt.BOOKING_SERVICING_CANCEL_SCREEN_CONFIRM_FUNNEL_LOC_FLIGHT}, m123677m = "emitAbort$FlowKt__LimitKt")
    /* renamed from: aw3.x$e */
    public static final class e<T> extends ContinuationImpl {

        /* renamed from: d */
        public Object f30010d;

        /* renamed from: e */
        public /* synthetic */ Object f30011e;

        /* renamed from: f */
        public int f30012f;

        public e(Continuation<? super e> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f30011e = obj;
            this.f30012f |= Integer.MIN_VALUE;
            return C5634x.m25809d(null, null, null, this);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: SafeCollector.common.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"aw3/x$f", "Law3/i;", "Law3/j;", "collector", "", "collect", "(Law3/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: aw3.x$f */
    public static final class f<T> implements InterfaceC5604i<T> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC5604i f30013d;

        /* renamed from: e */
        public final /* synthetic */ int f30014e;

        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @DebugMetadata(m123674c = "kotlinx.coroutines.flow.FlowKt__LimitKt$take$$inlined$unsafeFlow$1", m123675f = "Limit.kt", m123676l = {112}, m123677m = "collect")
        /* renamed from: aw3.x$f$a */
        public static final class a extends ContinuationImpl {

            /* renamed from: d */
            public /* synthetic */ Object f30015d;

            /* renamed from: e */
            public int f30016e;

            /* renamed from: g */
            public Object f30018g;

            public a(Continuation continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.f30015d = obj;
                this.f30016e |= Integer.MIN_VALUE;
                return f.this.collect(null, this);
            }
        }

        public f(InterfaceC5604i interfaceC5604i, int i14) {
            this.f30013d = interfaceC5604i;
            this.f30014e = i14;
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // aw3.InterfaceC5604i
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public java.lang.Object collect(aw3.InterfaceC5606j<? super T> r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
            /*
                r6 = this;
                boolean r0 = r8 instanceof aw3.C5634x.f.a
                if (r0 == 0) goto L13
                r0 = r8
                aw3.x$f$a r0 = (aw3.C5634x.f.a) r0
                int r1 = r0.f30016e
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f30016e = r1
                goto L18
            L13:
                aw3.x$f$a r0 = new aw3.x$f$a
                r0.<init>(r8)
            L18:
                java.lang.Object r8 = r0.f30015d
                java.lang.Object r1 = du3.C23268a.m68194g()
                int r2 = r0.f30016e
                r3 = 1
                if (r2 == 0) goto L35
                if (r2 != r3) goto L2d
                java.lang.Object r6 = r0.f30018g
                kotlin.ResultKt.m122984b(r8)     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L2b
                goto L5b
            L2b:
                r7 = move-exception
                goto L58
            L2d:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L35:
                kotlin.ResultKt.m122984b(r8)
                java.lang.Object r8 = new java.lang.Object
                r8.<init>()
                kotlin.jvm.internal.Ref$IntRef r2 = new kotlin.jvm.internal.Ref$IntRef
                r2.<init>()
                aw3.i r4 = r6.f30013d     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L56
                aw3.x$g r5 = new aw3.x$g     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L56
                int r6 = r6.f30014e     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L56
                r5.<init>(r2, r6, r7, r8)     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L56
                r0.f30018g = r8     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L56
                r0.f30016e = r3     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L56
                java.lang.Object r6 = r4.collect(r5, r0)     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L56
                if (r6 != r1) goto L5b
                return r1
            L56:
                r7 = move-exception
                r6 = r8
            L58:
                kotlin.C7170n.m30401a(r7, r6)
            L5b:
                kotlin.Unit r6 = kotlin.Unit.f159932a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: aw3.C5634x.f.collect(aw3.j, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    /* compiled from: Limit.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: aw3.x$g */
    public static final class g<T> implements InterfaceC5606j {

        /* renamed from: d */
        public final /* synthetic */ Ref.IntRef f30019d;

        /* renamed from: e */
        public final /* synthetic */ int f30020e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC5606j<T> f30021f;

        /* renamed from: g */
        public final /* synthetic */ Object f30022g;

        /* compiled from: Limit.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @DebugMetadata(m123674c = "kotlinx.coroutines.flow.FlowKt__LimitKt$take$2$1", m123675f = "Limit.kt", m123676l = {58, 60}, m123677m = "emit")
        /* renamed from: aw3.x$g$a */
        public static final class a extends ContinuationImpl {

            /* renamed from: d */
            public /* synthetic */ Object f30023d;

            /* renamed from: e */
            public final /* synthetic */ g<T> f30024e;

            /* renamed from: f */
            public int f30025f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(g<? super T> gVar, Continuation<? super a> continuation) {
                super(continuation);
                this.f30024e = gVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.f30023d = obj;
                this.f30025f |= Integer.MIN_VALUE;
                return this.f30024e.emit(null, this);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public g(Ref.IntRef intRef, int i14, InterfaceC5606j<? super T> interfaceC5606j, Object obj) {
            this.f30019d = intRef;
            this.f30020e = i14;
            this.f30021f = interfaceC5606j;
            this.f30022g = obj;
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x004e, code lost:
        
            if (r5.emit(r6, r0) == r1) goto L25;
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x005e, code lost:
        
            if (aw3.C5634x.m25809d(r7, r6, r5, r0) == r1) goto L25;
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // aw3.InterfaceC5606j
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object emit(T r6, kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
            /*
                r5 = this;
                boolean r0 = r7 instanceof aw3.C5634x.g.a
                if (r0 == 0) goto L13
                r0 = r7
                aw3.x$g$a r0 = (aw3.C5634x.g.a) r0
                int r1 = r0.f30025f
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f30025f = r1
                goto L18
            L13:
                aw3.x$g$a r0 = new aw3.x$g$a
                r0.<init>(r5, r7)
            L18:
                java.lang.Object r7 = r0.f30023d
                java.lang.Object r1 = du3.C23268a.m68194g()
                int r2 = r0.f30025f
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L38
                if (r2 == r4) goto L34
                if (r2 != r3) goto L2c
                kotlin.ResultKt.m122984b(r7)
                goto L61
            L2c:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L34:
                kotlin.ResultKt.m122984b(r7)
                goto L51
            L38:
                kotlin.ResultKt.m122984b(r7)
                kotlin.jvm.internal.Ref$IntRef r7 = r5.f30019d
                int r2 = r7.f160326d
                int r2 = r2 + r4
                r7.f160326d = r2
                int r7 = r5.f30020e
                if (r2 >= r7) goto L54
                aw3.j<T> r5 = r5.f30021f
                r0.f30025f = r4
                java.lang.Object r5 = r5.emit(r6, r0)
                if (r5 != r1) goto L51
                goto L60
            L51:
                kotlin.Unit r5 = kotlin.Unit.f159932a
                return r5
            L54:
                aw3.j<T> r7 = r5.f30021f
                java.lang.Object r5 = r5.f30022g
                r0.f30025f = r3
                java.lang.Object r5 = aw3.C5634x.m25806a(r7, r6, r5, r0)
                if (r5 != r1) goto L61
            L60:
                return r1
            L61:
                kotlin.Unit r5 = kotlin.Unit.f159932a
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: aw3.C5634x.g.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: SafeCollector.common.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"aw3/x$h", "Law3/i;", "Law3/j;", "collector", "", "collect", "(Law3/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: aw3.x$h */
    public static final class h<T> implements InterfaceC5604i<T> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC5604i f30026d;

        /* renamed from: e */
        public final /* synthetic */ Function2 f30027e;

        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @DebugMetadata(m123674c = "kotlinx.coroutines.flow.FlowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1", m123675f = "Limit.kt", m123676l = {Constants.SWIPE_MIN_DISTANCE}, m123677m = "collect")
        /* renamed from: aw3.x$h$a */
        public static final class a extends ContinuationImpl {

            /* renamed from: d */
            public /* synthetic */ Object f30028d;

            /* renamed from: e */
            public int f30029e;

            /* renamed from: g */
            public Object f30031g;

            public a(Continuation continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.f30028d = obj;
                this.f30029e |= Integer.MIN_VALUE;
                return h.this.collect(null, this);
            }
        }

        public h(InterfaceC5604i interfaceC5604i, Function2 function2) {
            this.f30026d = interfaceC5604i;
            this.f30027e = function2;
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // aw3.InterfaceC5604i
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public java.lang.Object collect(aw3.InterfaceC5606j<? super T> r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
            /*
                r4 = this;
                boolean r0 = r6 instanceof aw3.C5634x.h.a
                if (r0 == 0) goto L13
                r0 = r6
                aw3.x$h$a r0 = (aw3.C5634x.h.a) r0
                int r1 = r0.f30029e
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f30029e = r1
                goto L18
            L13:
                aw3.x$h$a r0 = new aw3.x$h$a
                r0.<init>(r6)
            L18:
                java.lang.Object r6 = r0.f30028d
                java.lang.Object r1 = du3.C23268a.m68194g()
                int r2 = r0.f30029e
                r3 = 1
                if (r2 == 0) goto L37
                if (r2 != r3) goto L2f
                java.lang.Object r4 = r0.f30031g
                aw3.x$i r4 = (aw3.C5634x.i) r4
                kotlin.ResultKt.m122984b(r6)     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L2d
                goto L53
            L2d:
                r5 = move-exception
                goto L50
            L2f:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L37:
                kotlin.ResultKt.m122984b(r6)
                aw3.i r6 = r4.f30026d
                aw3.x$i r2 = new aw3.x$i
                kotlin.jvm.functions.Function2 r4 = r4.f30027e
                r2.<init>(r4, r5)
                r0.f30031g = r2     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L4e
                r0.f30029e = r3     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L4e
                java.lang.Object r4 = r6.collect(r2, r0)     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L4e
                if (r4 != r1) goto L53
                return r1
            L4e:
                r5 = move-exception
                r4 = r2
            L50:
                kotlin.C7170n.m30401a(r5, r4)
            L53:
                kotlin.Unit r4 = kotlin.Unit.f159932a
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: aw3.C5634x.h.collect(aw3.j, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: Limit.kt */
    @Metadata(m122959d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0018\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00028\u0000H\u0096@¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"aw3/x$i", "Law3/j;", "value", "", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: aw3.x$i */
    public static final class i<T> implements InterfaceC5606j<T> {

        /* renamed from: d */
        public final /* synthetic */ Function2 f30032d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC5606j f30033e;

        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @DebugMetadata(m123674c = "kotlinx.coroutines.flow.FlowKt__LimitKt$takeWhile$lambda$6$$inlined$collectWhile$1", m123675f = "Limit.kt", m123676l = {131, 132}, m123677m = "emit")
        /* renamed from: aw3.x$i$a */
        public static final class a extends ContinuationImpl {

            /* renamed from: d */
            public Object f30034d;

            /* renamed from: e */
            public /* synthetic */ Object f30035e;

            /* renamed from: f */
            public int f30036f;

            /* renamed from: h */
            public Object f30038h;

            public a(Continuation continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.f30035e = obj;
                this.f30036f |= Integer.MIN_VALUE;
                return i.this.emit(null, this);
            }
        }

        public i(Function2 function2, InterfaceC5606j interfaceC5606j) {
            this.f30032d = function2;
            this.f30033e = interfaceC5606j;
        }

        /* JADX WARN: Code restructure failed: missing block: B:22:0x0071, code lost:
        
            if (r7.emit(r6, r0) == r1) goto L23;
         */
        /* JADX WARN: Removed duplicated region for block: B:26:0x0077  */
        /* JADX WARN: Removed duplicated region for block: B:28:0x007a  */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // aw3.InterfaceC5606j
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public java.lang.Object emit(T r6, kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
            /*
                r5 = this;
                boolean r0 = r7 instanceof aw3.C5634x.i.a
                if (r0 == 0) goto L13
                r0 = r7
                aw3.x$i$a r0 = (aw3.C5634x.i.a) r0
                int r1 = r0.f30036f
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f30036f = r1
                goto L18
            L13:
                aw3.x$i$a r0 = new aw3.x$i$a
                r0.<init>(r7)
            L18:
                java.lang.Object r7 = r0.f30035e
                java.lang.Object r1 = du3.C23268a.m68194g()
                int r2 = r0.f30036f
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L42
                if (r2 == r4) goto L38
                if (r2 != r3) goto L30
                java.lang.Object r5 = r0.f30034d
                aw3.x$i r5 = (aw3.C5634x.i) r5
                kotlin.ResultKt.m122984b(r7)
                goto L75
            L30:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L38:
                java.lang.Object r6 = r0.f30038h
                java.lang.Object r5 = r0.f30034d
                aw3.x$i r5 = (aw3.C5634x.i) r5
                kotlin.ResultKt.m122984b(r7)
                goto L5c
            L42:
                kotlin.ResultKt.m122984b(r7)
                kotlin.jvm.functions.Function2 r7 = r5.f30032d
                r0.f30034d = r5
                r0.f30038h = r6
                r0.f30036f = r4
                r2 = 6
                kotlin.jvm.internal.InlineMarker.m123805c(r2)
                java.lang.Object r7 = r7.invoke(r6, r0)
                r2 = 7
                kotlin.jvm.internal.InlineMarker.m123805c(r2)
                if (r7 != r1) goto L5c
                goto L73
            L5c:
                java.lang.Boolean r7 = (java.lang.Boolean) r7
                boolean r7 = r7.booleanValue()
                if (r7 == 0) goto L74
                aw3.j r7 = r5.f30033e
                r0.f30034d = r5
                r2 = 0
                r0.f30038h = r2
                r0.f30036f = r3
                java.lang.Object r6 = r7.emit(r6, r0)
                if (r6 != r1) goto L75
            L73:
                return r1
            L74:
                r4 = 0
            L75:
                if (r4 == 0) goto L7a
                kotlin.Unit r5 = kotlin.Unit.f159932a
                return r5
            L7a:
                kotlinx.coroutines.flow.internal.AbortFlowException r6 = new kotlinx.coroutines.flow.internal.AbortFlowException
                r6.<init>(r5)
                throw r6
            */
            throw new UnsupportedOperationException("Method not decompiled: aw3.C5634x.i.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    @NotNull
    /* renamed from: b */
    public static final <T> InterfaceC5604i<T> m25807b(@NotNull InterfaceC5604i<? extends T> interfaceC5604i, int i14) {
        if (i14 >= 0) {
            return new a(interfaceC5604i, i14);
        }
        throw new IllegalArgumentException(("Drop count should be non-negative, but had " + i14).toString());
    }

    @NotNull
    /* renamed from: c */
    public static final <T> InterfaceC5604i<T> m25808c(@NotNull InterfaceC5604i<? extends T> interfaceC5604i, @NotNull Function2<? super T, ? super Continuation<? super Boolean>, ? extends Object> function2) {
        return new c(interfaceC5604i, function2);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <T> java.lang.Object m25809d(aw3.InterfaceC5606j<? super T> r4, T r5, java.lang.Object r6, kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
        /*
            boolean r0 = r7 instanceof aw3.C5634x.e
            if (r0 == 0) goto L13
            r0 = r7
            aw3.x$e r0 = (aw3.C5634x.e) r0
            int r1 = r0.f30012f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f30012f = r1
            goto L18
        L13:
            aw3.x$e r0 = new aw3.x$e
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f30011e
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f30012f
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 == r3) goto L2d
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2d:
            java.lang.Object r6 = r0.f30010d
            kotlin.ResultKt.m122984b(r7)
            goto L41
        L33:
            kotlin.ResultKt.m122984b(r7)
            r0.f30010d = r6
            r0.f30012f = r3
            java.lang.Object r4 = r4.emit(r5, r0)
            if (r4 != r1) goto L41
            return r1
        L41:
            kotlinx.coroutines.flow.internal.AbortFlowException r4 = new kotlinx.coroutines.flow.internal.AbortFlowException
            r4.<init>(r6)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: aw3.C5634x.m25809d(aw3.j, java.lang.Object, java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @NotNull
    /* renamed from: e */
    public static final <T> InterfaceC5604i<T> m25810e(@NotNull InterfaceC5604i<? extends T> interfaceC5604i, int i14) {
        if (i14 > 0) {
            return new f(interfaceC5604i, i14);
        }
        throw new IllegalArgumentException(("Requested element count " + i14 + " should be positive").toString());
    }

    @NotNull
    /* renamed from: f */
    public static final <T> InterfaceC5604i<T> m25811f(@NotNull InterfaceC5604i<? extends T> interfaceC5604i, @NotNull Function2<? super T, ? super Continuation<? super Boolean>, ? extends Object> function2) {
        return new h(interfaceC5604i, function2);
    }
}
