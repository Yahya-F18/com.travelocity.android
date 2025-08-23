package ah1;

import ah1.InterfaceC0862e;
import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5625s0;
import ch1.ComponentState;
import ch1.QueryComponentData;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import du3.C23268a;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.InterfaceC46510y0;
import nz2.C56438d;
import org.jetbrains.annotations.NotNull;
import uz2.AbstractC76863d;
import vx3.C78546a;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: DefaultChoreographyManager.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001:\u0001\u001aB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J+\u0010\f\u001a\u00020\u000b2\u0010\u0010\b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ1\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00062\u0010\u0010\b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J9\u0010\u0016\u001a\u00020\u000b2\u0010\u0010\b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u00062\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00110\u00142\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001cR\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u001fR\u0018\u0010#\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006$"}, m122960d2 = {"Lah1/s;", "", "Lxv3/o0;", "coroutineScope", "<init>", "(Lxv3/o0;)V", "Law3/s0;", "Lch1/a;", "state", "", "componentTag", "", PhoneLaunchActivity.TAG, "(Law3/s0;Ljava/lang/String;)V", "h", "()V", "Luz2/d;", "Lah1/f;", "b", "(Law3/s0;Ljava/lang/String;)Law3/s0;", "Law3/e0;", "choreographyState", "g", "(Law3/s0;Law3/e0;Ljava/lang/String;)V", "Lah1/e$b;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lah1/e$b;)V", "Lxv3/o0;", "Ljava/util/concurrent/ConcurrentLinkedQueue;", "Lah1/s$a;", "Ljava/util/concurrent/ConcurrentLinkedQueue;", "queue", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lah1/e$b;", "queueListener", "choreography_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ah1.s */
/* loaded from: classes14.dex */
public final class C0876s implements InterfaceC0862e {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC84103o0 coroutineScope;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final ConcurrentLinkedQueue<ComponentStateWrapper> queue;

    /* renamed from: c, reason: from kotlin metadata */
    public InterfaceC0862e.b queueListener;

    /* compiled from: DefaultChoreographyManager.kt */
    @Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0082\b\u0018\u00002\u00020\u0001B1\u0012\u0010\u0010\u0004\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00030\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R!\u0010\u0004\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0015\u0010\u001bR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001c\u001a\u0004\b\u0019\u0010\r¨\u0006\u001d"}, m122960d2 = {"Lah1/s$a;", "", "Law3/s0;", "Lch1/a;", "state", "Law3/e0;", "Lah1/f;", "choreographyState", "", "componentTag", "<init>", "(Law3/s0;Law3/e0;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Law3/s0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Law3/s0;", "b", "Law3/e0;", "()Law3/e0;", "Ljava/lang/String;", "choreography_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ah1.s$a, reason: from toString */
    public static final /* data */ class ComponentStateWrapper {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final InterfaceC5625s0<ComponentState<?>> state;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final InterfaceC5597e0<EnumC0863f> choreographyState;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String componentTag;

        /* JADX WARN: Multi-variable type inference failed */
        public ComponentStateWrapper(@NotNull InterfaceC5625s0<? extends ComponentState<?>> state, @NotNull InterfaceC5597e0<EnumC0863f> choreographyState, String str) {
            Intrinsics.checkNotNullParameter(state, "state");
            Intrinsics.checkNotNullParameter(choreographyState, "choreographyState");
            this.state = state;
            this.choreographyState = choreographyState;
            this.componentTag = str;
        }

        @NotNull
        /* renamed from: a */
        public final InterfaceC5597e0<EnumC0863f> m2772a() {
            return this.choreographyState;
        }

        /* renamed from: b, reason: from getter */
        public final String getComponentTag() {
            return this.componentTag;
        }

        @NotNull
        /* renamed from: c */
        public final InterfaceC5625s0<ComponentState<?>> m2774c() {
            return this.state;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ComponentStateWrapper)) {
                return false;
            }
            ComponentStateWrapper componentStateWrapper = (ComponentStateWrapper) other;
            return Intrinsics.m123810e(this.state, componentStateWrapper.state) && Intrinsics.m123810e(this.choreographyState, componentStateWrapper.choreographyState) && Intrinsics.m123810e(this.componentTag, componentStateWrapper.componentTag);
        }

        public int hashCode() {
            int iHashCode = ((this.state.hashCode() * 31) + this.choreographyState.hashCode()) * 31;
            String str = this.componentTag;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return "ComponentStateWrapper(state=" + this.state + ", choreographyState=" + this.choreographyState + ", componentTag=" + this.componentTag + ")";
        }
    }

    /* compiled from: DefaultChoreographyManager.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.sharedui.choreography.DefaultChoreographyManager$observeState$1", m123675f = "DefaultChoreographyManager.kt", m123676l = {103}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: ah1.s$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f4288d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC5625s0<ComponentState<?>> f4289e;

        /* renamed from: f */
        public final /* synthetic */ String f4290f;

        /* renamed from: g */
        public final /* synthetic */ C0876s f4291g;

        /* compiled from: SafeCollector.common.kt */
        @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Law3/i;", "Law3/j;", "collector", "", "collect", "(Law3/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: ah1.s$b$a */
        public static final class a implements InterfaceC5604i<ComponentState<?>> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC5604i f4292d;

            /* compiled from: Emitters.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: ah1.s$b$a$a, reason: collision with other inner class name */
            public static final class C89046a<T> implements InterfaceC5606j {

                /* renamed from: d */
                public final /* synthetic */ InterfaceC5606j f4293d;

                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "com.eg.sharedui.choreography.DefaultChoreographyManager$observeState$1$invokeSuspend$$inlined$filter$1$2", m123675f = "DefaultChoreographyManager.kt", m123676l = {50}, m123677m = "emit")
                /* renamed from: ah1.s$b$a$a$a, reason: collision with other inner class name */
                public static final class C89047a extends ContinuationImpl {

                    /* renamed from: d */
                    public /* synthetic */ Object f4294d;

                    /* renamed from: e */
                    public int f4295e;

                    public C89047a(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.f4294d = obj;
                        this.f4295e |= Integer.MIN_VALUE;
                        return C89046a.this.emit(null, this);
                    }
                }

                public C89046a(InterfaceC5606j interfaceC5606j) {
                    this.f4293d = interfaceC5606j;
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
                        boolean r0 = r6 instanceof ah1.C0876s.b.a.C89046a.C89047a
                        if (r0 == 0) goto L13
                        r0 = r6
                        ah1.s$b$a$a$a r0 = (ah1.C0876s.b.a.C89046a.C89047a) r0
                        int r1 = r0.f4295e
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.f4295e = r1
                        goto L18
                    L13:
                        ah1.s$b$a$a$a r0 = new ah1.s$b$a$a$a
                        r0.<init>(r6)
                    L18:
                        java.lang.Object r6 = r0.f4294d
                        java.lang.Object r1 = du3.C23268a.m68194g()
                        int r2 = r0.f4295e
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.m122984b(r6)
                        goto L52
                    L29:
                        java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                        java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                        r4.<init>(r5)
                        throw r4
                    L31:
                        kotlin.ResultKt.m122984b(r6)
                        aw3.j r4 = r4.f4293d
                        r6 = r5
                        ch1.a r6 = (ch1.ComponentState) r6
                        ch1.a$e r2 = r6.getType()
                        boolean r2 = r2 instanceof ch1.ComponentState.d
                        if (r2 != 0) goto L49
                        ch1.a$e r6 = r6.getType()
                        boolean r6 = r6 instanceof ch1.ComponentState.a
                        if (r6 == 0) goto L52
                    L49:
                        r0.f4295e = r3
                        java.lang.Object r4 = r4.emit(r5, r0)
                        if (r4 != r1) goto L52
                        return r1
                    L52:
                        kotlin.Unit r4 = kotlin.Unit.f159932a
                        return r4
                    */
                    throw new UnsupportedOperationException("Method not decompiled: ah1.C0876s.b.a.C89046a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            public a(InterfaceC5604i interfaceC5604i) {
                this.f4292d = interfaceC5604i;
            }

            @Override // aw3.InterfaceC5604i
            public Object collect(InterfaceC5606j<? super ComponentState<?>> interfaceC5606j, Continuation continuation) {
                Object objCollect = this.f4292d.collect(new C89046a(interfaceC5606j), continuation);
                return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(InterfaceC5625s0<? extends ComponentState<?>> interfaceC5625s0, String str, C0876s c0876s, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f4289e = interfaceC5625s0;
            this.f4290f = str;
            this.f4291g = c0876s;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f4289e, this.f4290f, this.f4291g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f4288d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                a aVar = new a(this.f4289e);
                this.f4288d = 1;
                obj = C5608k.m25653D(aVar, this);
                if (obj == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            String str = this.f4290f;
            C0876s c0876s = this.f4291g;
            C78546a.INSTANCE.m246645k("DefaultChoreographyManager").mo246636a(str + " API response received. Triggering render.", new Object[0]);
            c0876s.m2770h();
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: DefaultChoreographyManager.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.sharedui.choreography.DefaultChoreographyManager$renderComponentsInOrder$1", m123675f = "DefaultChoreographyManager.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: ah1.s$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f4297d;

        public c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C0876s.this.new c(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f4297d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            Iterator it = C0876s.this.queue.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                ComponentStateWrapper componentStateWrapper = (ComponentStateWrapper) it.next();
                ComponentState.e type = componentStateWrapper.m2774c().getValue().getType();
                if (!(type instanceof ComponentState.d) && !(type instanceof ComponentState.a)) {
                    break;
                }
                C78546a.INSTANCE.m246645k("DefaultChoreographyManager").mo246636a("Rendering component: " + componentStateWrapper.getComponentTag(), new Object[0]);
                InterfaceC5597e0<EnumC0863f> interfaceC5597e0M2772a = componentStateWrapper.m2772a();
                while (!interfaceC5597e0M2772a.compareAndSet(interfaceC5597e0M2772a.getValue(), EnumC0863f.f4226e)) {
                }
                it.remove();
                if (C0876s.this.queue.isEmpty()) {
                    C78546a.INSTANCE.m246645k("DefaultChoreographyManager").mo246636a("Queue is empty. Notifying listener.", new Object[0]);
                    InterfaceC0862e.b bVar = C0876s.this.queueListener;
                    if (bVar != null) {
                        bVar.onQueueEmpty();
                    }
                }
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public C0876s(@NotNull InterfaceC84103o0 coroutineScope) {
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        this.coroutineScope = coroutineScope;
        this.queue = new ConcurrentLinkedQueue<>();
    }

    /* renamed from: f */
    private final void m2769f(InterfaceC5625s0<? extends ComponentState<?>> state, String componentTag) {
        C84086k.m264625d(this.coroutineScope, null, null, new b(state, componentTag, this, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public final void m2770h() {
        if (this.queue.isEmpty()) {
            return;
        }
        C84086k.m264625d(this.coroutineScope, null, null, new c(null), 3, null);
    }

    @Override // ah1.InterfaceC0862e
    /* renamed from: a */
    public void mo2708a(@NotNull InterfaceC0862e.b listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.queueListener = listener;
    }

    @Override // ah1.InterfaceC0862e
    @NotNull
    /* renamed from: b */
    public InterfaceC5625s0<EnumC0863f> mo2709b(@NotNull InterfaceC5625s0<? extends AbstractC76863d<?>> state, String componentTag) {
        Intrinsics.checkNotNullParameter(state, "state");
        C78546a.INSTANCE.m246645k("DefaultChoreographyManager").mo246636a("Registered component: " + componentTag + ", State: " + state, new Object[0]);
        InterfaceC5625s0<ComponentState<? extends QueryComponentData<InterfaceC46510y0.a, Object>>> interfaceC5625s0M175774a = C56438d.m175774a(state, this.coroutineScope);
        InterfaceC5597e0<EnumC0863f> interfaceC5597e0M25784a = C5629u0.m25784a(EnumC0863f.f4225d);
        m2771g(interfaceC5625s0M175774a, interfaceC5597e0M25784a, componentTag);
        return C5608k.m25678b(interfaceC5597e0M25784a);
    }

    /* renamed from: g */
    public void m2771g(@NotNull InterfaceC5625s0<? extends ComponentState<?>> state, @NotNull InterfaceC5597e0<EnumC0863f> choreographyState, String componentTag) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(choreographyState, "choreographyState");
        C78546a.INSTANCE.m246645k("DefaultChoreographyManager").mo246636a("Registering component: " + state + " and tag= " + componentTag, new Object[0]);
        this.queue.add(new ComponentStateWrapper(state, choreographyState, componentTag));
        m2769f(state, componentTag);
    }
}
