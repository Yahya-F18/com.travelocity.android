package ua2;

import androidx.compose.foundation.lazy.InterfaceC2135l;
import androidx.compose.foundation.lazy.InterfaceC2204q;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import du3.C23268a;
import kotlin.C53493s2;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import ua2.AbstractC75353l;
import ua2.C75351j;
import xv3.InterfaceC84103o0;

/* compiled from: LazyColumnInfiniteScrollHandler.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a=\u0010\t\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004H\u0007¢\u0006\u0004\b\t\u0010\n\u001a=\u0010\f\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u000b2\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004H\u0003¢\u0006\u0004\b\f\u0010\r\u001a=\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u000e2\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004H\u0003¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Landroidx/compose/foundation/lazy/LazyListState;", "lazyListState", "Lua2/l;", "loadMoreLoader", "Lkotlin/Function0;", "", "additionalCanLoadMoreLogic", "", "onLoadMore", "i", "(Landroidx/compose/foundation/lazy/LazyListState;Lua2/l;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Lua2/l$a;", "l", "(Landroidx/compose/foundation/lazy/LazyListState;Lua2/l$a;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Lua2/l$b;", "p", "(Landroidx/compose/foundation/lazy/LazyListState;Lua2/l$b;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "common_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ua2.j */
/* loaded from: classes19.dex */
public final class C75351j {

    /* compiled from: LazyColumnInfiniteScrollHandler.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.internal.composables.lazylist.LazyColumnInfiniteScrollHandlerKt$PositionLoaderAtPosition$2$1", m123675f = "LazyColumnInfiniteScrollHandler.kt", m123676l = {75}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: ua2.j$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f304369d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53426d3<Boolean> f304370e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f304371f;

        /* compiled from: LazyColumnInfiniteScrollHandler.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: ua2.j$a$a, reason: collision with other inner class name */
        public static final class C90176a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ Function0<Unit> f304372d;

            public C90176a(Function0<Unit> function0) {
                this.f304372d = function0;
            }

            /* renamed from: a */
            public final Object m236212a(boolean z14, Continuation<? super Unit> continuation) {
                this.f304372d.invoke();
                return Unit.f159932a;
            }

            @Override // aw3.InterfaceC5606j
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return m236212a(((Boolean) obj).booleanValue(), continuation);
            }
        }

        /* compiled from: SafeCollector.common.kt */
        @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Law3/i;", "Law3/j;", "collector", "", "collect", "(Law3/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: ua2.j$a$b */
        public static final class b implements InterfaceC5604i<Boolean> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC5604i f304373d;

            /* compiled from: Emitters.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: ua2.j$a$b$a, reason: collision with other inner class name */
            public static final class C90177a<T> implements InterfaceC5606j {

                /* renamed from: d */
                public final /* synthetic */ InterfaceC5606j f304374d;

                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "com.eg.shareduicomponents.internal.composables.lazylist.LazyColumnInfiniteScrollHandlerKt$PositionLoaderAtPosition$2$1$invokeSuspend$$inlined$filter$1$2", m123675f = "LazyColumnInfiniteScrollHandler.kt", m123676l = {50}, m123677m = "emit")
                /* renamed from: ua2.j$a$b$a$a, reason: collision with other inner class name */
                public static final class C90178a extends ContinuationImpl {

                    /* renamed from: d */
                    public /* synthetic */ Object f304375d;

                    /* renamed from: e */
                    public int f304376e;

                    public C90178a(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.f304375d = obj;
                        this.f304376e |= Integer.MIN_VALUE;
                        return C90177a.this.emit(null, this);
                    }
                }

                public C90177a(InterfaceC5606j interfaceC5606j) {
                    this.f304374d = interfaceC5606j;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // aw3.InterfaceC5606j
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                    /*
                        r4 = this;
                        boolean r0 = r6 instanceof ua2.C75351j.a.b.C90177a.C90178a
                        if (r0 == 0) goto L13
                        r0 = r6
                        ua2.j$a$b$a$a r0 = (ua2.C75351j.a.b.C90177a.C90178a) r0
                        int r1 = r0.f304376e
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.f304376e = r1
                        goto L18
                    L13:
                        ua2.j$a$b$a$a r0 = new ua2.j$a$b$a$a
                        r0.<init>(r6)
                    L18:
                        java.lang.Object r6 = r0.f304375d
                        java.lang.Object r1 = du3.C23268a.m68194g()
                        int r2 = r0.f304376e
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.m122984b(r6)
                        goto L48
                    L29:
                        java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                        java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                        r4.<init>(r5)
                        throw r4
                    L31:
                        kotlin.ResultKt.m122984b(r6)
                        aw3.j r4 = r4.f304374d
                        r6 = r5
                        java.lang.Boolean r6 = (java.lang.Boolean) r6
                        boolean r6 = r6.booleanValue()
                        if (r6 == 0) goto L48
                        r0.f304376e = r3
                        java.lang.Object r4 = r4.emit(r5, r0)
                        if (r4 != r1) goto L48
                        return r1
                    L48:
                        kotlin.Unit r4 = kotlin.Unit.f159932a
                        return r4
                    */
                    throw new UnsupportedOperationException("Method not decompiled: ua2.C75351j.a.b.C90177a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            public b(InterfaceC5604i interfaceC5604i) {
                this.f304373d = interfaceC5604i;
            }

            @Override // aw3.InterfaceC5604i
            public Object collect(InterfaceC5606j<? super Boolean> interfaceC5606j, Continuation continuation) {
                Object objCollect = this.f304373d.collect(new C90177a(interfaceC5606j), continuation);
                return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC53426d3<Boolean> interfaceC53426d3, Function0<Unit> function0, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f304370e = interfaceC53426d3;
            this.f304371f = function0;
        }

        public static final boolean invokeSuspend$lambda$0(InterfaceC53426d3 interfaceC53426d3) {
            return ((Boolean) interfaceC53426d3.getValue()).booleanValue();
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f304370e, this.f304371f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f304369d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                final InterfaceC53426d3<Boolean> interfaceC53426d3 = this.f304370e;
                b bVar = new b(C5608k.m25707t(C53493s2.m167632s(new Function0() { // from class: ua2.i
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Boolean.valueOf(C75351j.a.invokeSuspend$lambda$0(interfaceC53426d3));
                    }
                })));
                C90176a c90176a = new C90176a(this.f304371f);
                this.f304369d = 1;
                if (bVar.collect(c90176a, this) == objM68194g) {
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
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: LazyColumnInfiniteScrollHandler.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.internal.composables.lazylist.LazyColumnInfiniteScrollHandlerKt$PositionLoaderBeforeEnd$2$1", m123675f = "LazyColumnInfiniteScrollHandler.kt", m123676l = {100}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: ua2.j$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f304378d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53426d3<Boolean> f304379e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f304380f;

        /* compiled from: LazyColumnInfiniteScrollHandler.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: ua2.j$b$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ Function0<Unit> f304381d;

            public a(Function0<Unit> function0) {
                this.f304381d = function0;
            }

            /* renamed from: a */
            public final Object m236214a(boolean z14, Continuation<? super Unit> continuation) {
                this.f304381d.invoke();
                return Unit.f159932a;
            }

            @Override // aw3.InterfaceC5606j
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return m236214a(((Boolean) obj).booleanValue(), continuation);
            }
        }

        /* compiled from: SafeCollector.common.kt */
        @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Law3/i;", "Law3/j;", "collector", "", "collect", "(Law3/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: ua2.j$b$b, reason: collision with other inner class name */
        public static final class C90179b implements InterfaceC5604i<Boolean> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC5604i f304382d;

            /* compiled from: Emitters.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: ua2.j$b$b$a */
            public static final class a<T> implements InterfaceC5606j {

                /* renamed from: d */
                public final /* synthetic */ InterfaceC5606j f304383d;

                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "com.eg.shareduicomponents.internal.composables.lazylist.LazyColumnInfiniteScrollHandlerKt$PositionLoaderBeforeEnd$2$1$invokeSuspend$$inlined$filter$1$2", m123675f = "LazyColumnInfiniteScrollHandler.kt", m123676l = {50}, m123677m = "emit")
                /* renamed from: ua2.j$b$b$a$a, reason: collision with other inner class name */
                public static final class C90180a extends ContinuationImpl {

                    /* renamed from: d */
                    public /* synthetic */ Object f304384d;

                    /* renamed from: e */
                    public int f304385e;

                    public C90180a(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.f304384d = obj;
                        this.f304385e |= Integer.MIN_VALUE;
                        return a.this.emit(null, this);
                    }
                }

                public a(InterfaceC5606j interfaceC5606j) {
                    this.f304383d = interfaceC5606j;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // aw3.InterfaceC5606j
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                    /*
                        r4 = this;
                        boolean r0 = r6 instanceof ua2.C75351j.b.C90179b.a.C90180a
                        if (r0 == 0) goto L13
                        r0 = r6
                        ua2.j$b$b$a$a r0 = (ua2.C75351j.b.C90179b.a.C90180a) r0
                        int r1 = r0.f304385e
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.f304385e = r1
                        goto L18
                    L13:
                        ua2.j$b$b$a$a r0 = new ua2.j$b$b$a$a
                        r0.<init>(r6)
                    L18:
                        java.lang.Object r6 = r0.f304384d
                        java.lang.Object r1 = du3.C23268a.m68194g()
                        int r2 = r0.f304385e
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.m122984b(r6)
                        goto L48
                    L29:
                        java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                        java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                        r4.<init>(r5)
                        throw r4
                    L31:
                        kotlin.ResultKt.m122984b(r6)
                        aw3.j r4 = r4.f304383d
                        r6 = r5
                        java.lang.Boolean r6 = (java.lang.Boolean) r6
                        boolean r6 = r6.booleanValue()
                        if (r6 == 0) goto L48
                        r0.f304385e = r3
                        java.lang.Object r4 = r4.emit(r5, r0)
                        if (r4 != r1) goto L48
                        return r1
                    L48:
                        kotlin.Unit r4 = kotlin.Unit.f159932a
                        return r4
                    */
                    throw new UnsupportedOperationException("Method not decompiled: ua2.C75351j.b.C90179b.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            public C90179b(InterfaceC5604i interfaceC5604i) {
                this.f304382d = interfaceC5604i;
            }

            @Override // aw3.InterfaceC5604i
            public Object collect(InterfaceC5606j<? super Boolean> interfaceC5606j, Continuation continuation) {
                Object objCollect = this.f304382d.collect(new a(interfaceC5606j), continuation);
                return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC53426d3<Boolean> interfaceC53426d3, Function0<Unit> function0, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f304379e = interfaceC53426d3;
            this.f304380f = function0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean invokeSuspend$lambda$0(InterfaceC53426d3 interfaceC53426d3) {
            return ((Boolean) interfaceC53426d3.getValue()).booleanValue();
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f304379e, this.f304380f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f304378d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                final InterfaceC53426d3<Boolean> interfaceC53426d3 = this.f304379e;
                C90179b c90179b = new C90179b(C5608k.m25707t(C53493s2.m167632s(new Function0() { // from class: ua2.k
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Boolean.valueOf(C75351j.b.invokeSuspend$lambda$0(interfaceC53426d3));
                    }
                })));
                a aVar = new a(this.f304380f);
                this.f304378d = 1;
                if (c90179b.collect(aVar, this) == objM68194g) {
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
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: i */
    public static final void m236200i(@NotNull LazyListState lazyListState, @NotNull final AbstractC75353l loadMoreLoader, Function0<Boolean> function0, @NotNull Function0<Unit> onLoadMore, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        LazyListState lazyListState2;
        Function0<Unit> function02;
        final Function0<Boolean> function03;
        Intrinsics.checkNotNullParameter(lazyListState, "lazyListState");
        Intrinsics.checkNotNullParameter(loadMoreLoader, "loadMoreLoader");
        Intrinsics.checkNotNullParameter(onLoadMore, "onLoadMore");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(611152458);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(lazyListState) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(loadMoreLoader) ? 32 : 16;
        }
        int i17 = i15 & 4;
        if (i17 != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onLoadMore) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            lazyListState2 = lazyListState;
            function02 = onLoadMore;
            function03 = function0;
        } else {
            if (i17 != 0) {
                interfaceC3048aMo12172C.mo12271u(-206092028);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: ua2.a
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Boolean.valueOf(C75351j.m236201j());
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                function0 = (Function0) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
            }
            Function0<Boolean> function04 = function0;
            if (C3049b.m12463J()) {
                C3049b.m12472S(611152458, i16, -1, "com.eg.shareduicomponents.internal.composables.lazylist.LazyColumnInfiniteScrollHandler (LazyColumnInfiniteScrollHandler.kt:39)");
            }
            if (loadMoreLoader instanceof AbstractC75353l.a) {
                interfaceC3048aMo12172C.mo12271u(-2093773071);
                lazyListState2 = lazyListState;
                function02 = onLoadMore;
                m236203l(lazyListState2, (AbstractC75353l.a) loadMoreLoader, function04, function02, interfaceC3048aMo12172C, i16 & 8078, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                lazyListState2 = lazyListState;
                function02 = onLoadMore;
                if (!(loadMoreLoader instanceof AbstractC75353l.b)) {
                    interfaceC3048aMo12172C.mo12271u(-206090189);
                    interfaceC3048aMo12172C.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048aMo12172C.mo12271u(-2093585614);
                m236207p(lazyListState2, (AbstractC75353l.b) loadMoreLoader, function04, function02, interfaceC3048aMo12172C, i16 & 8078, 0);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            function03 = function04;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            final LazyListState lazyListState3 = lazyListState2;
            final Function0<Unit> function05 = function02;
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ua2.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C75351j.m236202k(lazyListState3, loadMoreLoader, function03, function05, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: j */
    public static final boolean m236201j() {
        return true;
    }

    /* renamed from: k */
    public static final Unit m236202k(LazyListState lazyListState, AbstractC75353l abstractC75353l, Function0 function0, Function0 function02, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m236200i(lazyListState, abstractC75353l, function0, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final void m236203l(final LazyListState lazyListState, final AbstractC75353l.a aVar, final Function0<Boolean> function0, final Function0<Unit> function02, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1642655167);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(lazyListState) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(aVar) ? 32 : 16;
        }
        int i17 = i15 & 4;
        if (i17 != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function02) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                interfaceC3048aMo12172C.mo12271u(-2004802365);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: ua2.f
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Boolean.valueOf(C75351j.m236204m());
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                function0 = (Function0) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1642655167, i16, -1, "com.eg.shareduicomponents.internal.composables.lazylist.PositionLoaderAtPosition (LazyColumnInfiniteScrollHandler.kt:60)");
            }
            int position = aVar.getPosition();
            interfaceC3048aMo12172C.mo12271u(-2004800107);
            boolean zMo12283y = interfaceC3048aMo12172C.mo12283y(position);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12283y || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = C53493s2.m167617d(new Function0() { // from class: ua2.g
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Boolean.valueOf(C75351j.m236205n(lazyListState, aVar, function0));
                    }
                });
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            InterfaceC53426d3 interfaceC53426d3 = (InterfaceC53426d3) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-2004788241);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(interfaceC53426d3) | ((i16 & 7168) == 2048);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = new a(interfaceC53426d3, function02, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(interfaceC53426d3, (Function2) objMo12199O3, interfaceC3048aMo12172C, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        final Function0<Boolean> function03 = function0;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ua2.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C75351j.m236206o(lazyListState, aVar, function03, function02, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: m */
    public static final boolean m236204m() {
        return true;
    }

    /* renamed from: n */
    public static final boolean m236205n(LazyListState lazyListState, AbstractC75353l.a aVar, Function0 function0) {
        InterfaceC2135l interfaceC2135l = (InterfaceC2135l) CollectionsKt.m123306I0(lazyListState.m7718t().mo7673h());
        return (interfaceC2135l != null ? interfaceC2135l.getIndex() : 0) + 1 >= aVar.getPosition() && ((Boolean) function0.invoke()).booleanValue();
    }

    /* renamed from: o */
    public static final Unit m236206o(LazyListState lazyListState, AbstractC75353l.a aVar, Function0 function0, Function0 function02, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m236203l(lazyListState, aVar, function0, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final void m236207p(final LazyListState lazyListState, final AbstractC75353l.b bVar, final Function0<Boolean> function0, final Function0<Unit> function02, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(895734993);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(lazyListState) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(bVar) ? 32 : 16;
        }
        int i17 = i15 & 4;
        if (i17 != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function02) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                interfaceC3048aMo12172C.mo12271u(-375676347);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: ua2.c
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Boolean.valueOf(C75351j.m236208q());
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                function0 = (Function0) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(895734993, i16, -1, "com.eg.shareduicomponents.internal.composables.lazylist.PositionLoaderBeforeEnd (LazyColumnInfiniteScrollHandler.kt:84)");
            }
            int indexBeforeEnd = bVar.getIndexBeforeEnd();
            interfaceC3048aMo12172C.mo12271u(-375673994);
            boolean zMo12283y = interfaceC3048aMo12172C.mo12283y(indexBeforeEnd);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12283y || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = C53493s2.m167617d(new Function0() { // from class: ua2.d
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Boolean.valueOf(C75351j.m236209r(lazyListState, bVar, function0));
                    }
                });
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            InterfaceC53426d3 interfaceC53426d3 = (InterfaceC53426d3) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-375659183);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(interfaceC53426d3) | ((i16 & 7168) == 2048);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = new b(interfaceC53426d3, function02, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(interfaceC53426d3, (Function2) objMo12199O3, interfaceC3048aMo12172C, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        final Function0<Boolean> function03 = function0;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ua2.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C75351j.m236210s(lazyListState, bVar, function03, function02, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: q */
    public static final boolean m236208q() {
        return true;
    }

    /* renamed from: r */
    public static final boolean m236209r(LazyListState lazyListState, AbstractC75353l.b bVar, Function0 function0) {
        InterfaceC2204q interfaceC2204qM7718t = lazyListState.m7718t();
        int totalItemsCount = interfaceC2204qM7718t.getTotalItemsCount();
        InterfaceC2135l interfaceC2135l = (InterfaceC2135l) CollectionsKt.m123306I0(interfaceC2204qM7718t.mo7673h());
        return (interfaceC2135l != null ? interfaceC2135l.getIndex() : 0) + 1 >= totalItemsCount - bVar.getIndexBeforeEnd() && ((Boolean) function0.invoke()).booleanValue();
    }

    /* renamed from: s */
    public static final Unit m236210s(LazyListState lazyListState, AbstractC75353l.b bVar, Function0 function0, Function0 function02, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m236207p(lazyListState, bVar, function0, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
