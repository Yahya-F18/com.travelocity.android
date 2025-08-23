package ah1;

import ah1.InterfaceC0862e;
import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5625s0;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import du3.C23268a;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import uz2.AbstractC76863d;
import vx3.C78546a;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: BatchingChoreographyManager.kt */
@Metadata(m122959d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0015B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J1\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00062\u0010\u0010\b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J+\u0010\u0019\u001a\u00020\u00102\u0010\u0010\b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001b\u0010\u0018J\u000f\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u001fR\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020!0 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\"R\u0018\u0010&\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010*\u001a\u00020'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R$\u00100\u001a\u00020\u000e2\u0006\u0010+\u001a\u00020\u000e8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/¨\u00061"}, m122960d2 = {"Lah1/a;", "Lah1/e;", "Lxv3/o0;", "coroutineScope", "<init>", "(Lxv3/o0;)V", "Law3/s0;", "Luz2/d;", "state", "", "componentTag", "Lah1/f;", "b", "(Law3/s0;Ljava/lang/String;)Law3/s0;", "Lah1/b;", "config", "", "l", "(Lah1/b;)V", "Lah1/e$b;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lah1/e$b;)V", "h", "()V", "j", "(Law3/s0;Ljava/lang/String;)V", "k", "", "i", "()I", "Lxv3/o0;", "Ljava/util/concurrent/ConcurrentLinkedQueue;", "Lah1/a$a;", "Ljava/util/concurrent/ConcurrentLinkedQueue;", "queue", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lah1/e$b;", "queueListener", "", "d", "Z", "isInitialBatchRendered", "value", "e", "Lah1/b;", "getBatchingConfig", "()Lah1/b;", "batchingConfig", "choreography_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ah1.a */
/* loaded from: classes14.dex */
public final class C0858a implements InterfaceC0862e {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC84103o0 coroutineScope;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final ConcurrentLinkedQueue<ComponentStateWrapper> queue;

    /* renamed from: c, reason: from kotlin metadata */
    public InterfaceC0862e.b queueListener;

    /* renamed from: d, reason: from kotlin metadata */
    public boolean isInitialBatchRendered;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public BatchingConfig batchingConfig;

    /* compiled from: BatchingChoreographyManager.kt */
    @Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u0010\u0010\u0004\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00030\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R!\u0010\u0004\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0015\u0010\u001bR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001c\u001a\u0004\b\u0019\u0010\r¨\u0006\u001d"}, m122960d2 = {"Lah1/a$a;", "", "Law3/s0;", "Luz2/d;", "state", "Law3/e0;", "Lah1/f;", "choreographyState", "", "componentTag", "<init>", "(Law3/s0;Law3/e0;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Law3/s0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Law3/s0;", "b", "Law3/e0;", "()Law3/e0;", "Ljava/lang/String;", "choreography_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ah1.a$a, reason: from toString */
    public static final /* data */ class ComponentStateWrapper {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final InterfaceC5625s0<AbstractC76863d<?>> state;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final InterfaceC5597e0<EnumC0863f> choreographyState;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String componentTag;

        /* JADX WARN: Multi-variable type inference failed */
        public ComponentStateWrapper(@NotNull InterfaceC5625s0<? extends AbstractC76863d<?>> state, @NotNull InterfaceC5597e0<EnumC0863f> choreographyState, String str) {
            Intrinsics.checkNotNullParameter(state, "state");
            Intrinsics.checkNotNullParameter(choreographyState, "choreographyState");
            this.state = state;
            this.choreographyState = choreographyState;
            this.componentTag = str;
        }

        @NotNull
        /* renamed from: a */
        public final InterfaceC5597e0<EnumC0863f> m2715a() {
            return this.choreographyState;
        }

        /* renamed from: b, reason: from getter */
        public final String getComponentTag() {
            return this.componentTag;
        }

        @NotNull
        /* renamed from: c */
        public final InterfaceC5625s0<AbstractC76863d<?>> m2717c() {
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

    /* compiled from: BatchingChoreographyManager.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ah1.a$b */
    public /* synthetic */ class b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f4201a;

        static {
            int[] iArr = new int[EnumC0860c.values().length];
            try {
                iArr[EnumC0860c.f4215d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC0860c.f4216e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC0860c.f4217f.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f4201a = iArr;
        }
    }

    /* compiled from: BatchingChoreographyManager.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.sharedui.choreography.BatchingChoreographyManager$observeState$1", m123675f = "BatchingChoreographyManager.kt", m123676l = {105}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: ah1.a$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f4202d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC5625s0<AbstractC76863d<?>> f4203e;

        /* renamed from: f */
        public final /* synthetic */ String f4204f;

        /* renamed from: g */
        public final /* synthetic */ C0858a f4205g;

        /* compiled from: SafeCollector.common.kt */
        @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Law3/i;", "Law3/j;", "collector", "", "collect", "(Law3/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: ah1.a$c$a */
        public static final class a implements InterfaceC5604i<AbstractC76863d<?>> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC5604i f4206d;

            /* compiled from: Emitters.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: ah1.a$c$a$a, reason: collision with other inner class name */
            public static final class C89043a<T> implements InterfaceC5606j {

                /* renamed from: d */
                public final /* synthetic */ InterfaceC5606j f4207d;

                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "com.eg.sharedui.choreography.BatchingChoreographyManager$observeState$1$invokeSuspend$$inlined$filter$1$2", m123675f = "BatchingChoreographyManager.kt", m123676l = {50}, m123677m = "emit")
                /* renamed from: ah1.a$c$a$a$a, reason: collision with other inner class name */
                public static final class C89044a extends ContinuationImpl {

                    /* renamed from: d */
                    public /* synthetic */ Object f4208d;

                    /* renamed from: e */
                    public int f4209e;

                    public C89044a(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.f4208d = obj;
                        this.f4209e |= Integer.MIN_VALUE;
                        return C89043a.this.emit(null, this);
                    }
                }

                public C89043a(InterfaceC5606j interfaceC5606j) {
                    this.f4207d = interfaceC5606j;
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
                        boolean r0 = r6 instanceof ah1.C0858a.c.a.C89043a.C89044a
                        if (r0 == 0) goto L13
                        r0 = r6
                        ah1.a$c$a$a$a r0 = (ah1.C0858a.c.a.C89043a.C89044a) r0
                        int r1 = r0.f4209e
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.f4209e = r1
                        goto L18
                    L13:
                        ah1.a$c$a$a$a r0 = new ah1.a$c$a$a$a
                        r0.<init>(r6)
                    L18:
                        java.lang.Object r6 = r0.f4208d
                        java.lang.Object r1 = du3.C23268a.m68194g()
                        int r2 = r0.f4209e
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.m122984b(r6)
                        goto L4a
                    L29:
                        java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                        java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                        r4.<init>(r5)
                        throw r4
                    L31:
                        kotlin.ResultKt.m122984b(r6)
                        aw3.j r4 = r4.f4207d
                        r6 = r5
                        uz2.d r6 = (uz2.AbstractC76863d) r6
                        boolean r2 = r6 instanceof uz2.AbstractC76863d.Success
                        if (r2 != 0) goto L41
                        boolean r6 = r6 instanceof uz2.AbstractC76863d.Error
                        if (r6 == 0) goto L4a
                    L41:
                        r0.f4209e = r3
                        java.lang.Object r4 = r4.emit(r5, r0)
                        if (r4 != r1) goto L4a
                        return r1
                    L4a:
                        kotlin.Unit r4 = kotlin.Unit.f159932a
                        return r4
                    */
                    throw new UnsupportedOperationException("Method not decompiled: ah1.C0858a.c.a.C89043a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            public a(InterfaceC5604i interfaceC5604i) {
                this.f4206d = interfaceC5604i;
            }

            @Override // aw3.InterfaceC5604i
            public Object collect(InterfaceC5606j<? super AbstractC76863d<?>> interfaceC5606j, Continuation continuation) {
                Object objCollect = this.f4206d.collect(new C89043a(interfaceC5606j), continuation);
                return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(InterfaceC5625s0<? extends AbstractC76863d<?>> interfaceC5625s0, String str, C0858a c0858a, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f4203e = interfaceC5625s0;
            this.f4204f = str;
            this.f4205g = c0858a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f4203e, this.f4204f, this.f4205g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f4202d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                a aVar = new a(this.f4203e);
                this.f4202d = 1;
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
            String str = this.f4204f;
            C0858a c0858a = this.f4205g;
            C78546a.INSTANCE.m246645k("BatchingChoreographyManager").mo246636a(str + " API response received", new Object[0]);
            c0858a.m2713k();
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: BatchingChoreographyManager.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.sharedui.choreography.BatchingChoreographyManager$renderComponentsInOrder$1", m123675f = "BatchingChoreographyManager.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: ah1.a$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f4211d;

        public d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C0858a.this.new d(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            InterfaceC0862e.b bVar;
            C23268a.m68194g();
            if (this.f4211d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            int iM2711i = C0858a.this.m2711i();
            loop0: while (!C0858a.this.queue.isEmpty()) {
                List<ComponentStateWrapper> listI1 = CollectionsKt.m123336i1(CollectionsKt.m123352q1(C0858a.this.queue), iM2711i);
                if (!(listI1 instanceof Collection) || !listI1.isEmpty()) {
                    Iterator it = listI1.iterator();
                    while (it.hasNext()) {
                        if (((ComponentStateWrapper) it.next()).m2717c().getValue() instanceof AbstractC76863d.Loading) {
                            break loop0;
                        }
                    }
                }
                for (ComponentStateWrapper componentStateWrapper : listI1) {
                    InterfaceC5597e0<EnumC0863f> interfaceC5597e0M2715a = componentStateWrapper.m2715a();
                    while (!interfaceC5597e0M2715a.compareAndSet(interfaceC5597e0M2715a.getValue(), EnumC0863f.f4226e)) {
                    }
                    C78546a.INSTANCE.m246645k("BatchingChoreographyManager").mo246636a(componentStateWrapper.getComponentTag() + " choreographyState set to SHOW and removed from queue", new Object[0]);
                }
                C0858a.this.queue.removeAll(CollectionsKt.m123362v1(listI1));
                C0858a.this.isInitialBatchRendered = true;
                if (C0858a.this.queue.isEmpty() && (bVar = C0858a.this.queueListener) != null) {
                    bVar.onQueueEmpty();
                }
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public C0858a(@NotNull InterfaceC84103o0 coroutineScope) {
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        this.coroutineScope = coroutineScope;
        this.queue = new ConcurrentLinkedQueue<>();
        this.batchingConfig = new BatchingConfig(0, null, 3, null);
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
        C78546a.INSTANCE.m246645k("BatchingChoreographyManager").mo246636a("Registered component: " + componentTag + ", State: " + state, new Object[0]);
        InterfaceC5597e0 interfaceC5597e0M25784a = C5629u0.m25784a(EnumC0863f.f4225d);
        this.queue.add(new ComponentStateWrapper(state, interfaceC5597e0M25784a, componentTag));
        m2712j(state, componentTag);
        return interfaceC5597e0M25784a;
    }

    /* renamed from: h */
    public void m2710h() {
        this.queue.clear();
    }

    /* renamed from: i */
    public final int m2711i() {
        int i14 = b.f4201a[this.batchingConfig.getRule().ordinal()];
        if (i14 == 1) {
            if (this.isInitialBatchRendered) {
                return 1;
            }
            return this.batchingConfig.getBatchSize();
        }
        if (i14 == 2) {
            return this.batchingConfig.getBatchSize();
        }
        if (i14 == 3) {
            return 1;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* renamed from: j */
    public final void m2712j(InterfaceC5625s0<? extends AbstractC76863d<?>> state, String componentTag) {
        C84086k.m264625d(this.coroutineScope, null, null, new c(state, componentTag, this, null), 3, null);
    }

    /* renamed from: k */
    public final void m2713k() {
        C84086k.m264625d(this.coroutineScope, null, null, new d(null), 3, null);
    }

    /* renamed from: l */
    public final void m2714l(@NotNull BatchingConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.batchingConfig = config;
        this.isInitialBatchRendered = false;
    }
}
