package p401l7;

import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: ConflatedEventBus.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00028\u0000¢\u0006\u0004\b\b\u0010\u0005R(\u0010\u000e\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00018\u00000\n0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u000f8\u0006¢\u0006\f\n\u0004\b\b\u0010\u0010\u001a\u0004\b\f\u0010\u0011¨\u0006\u0013"}, m122960d2 = {"Ll7/h;", "", "T", "initialValue", "<init>", "(Ljava/lang/Object;)V", "data", "", "b", "Law3/e0;", "Lkotlin/Pair;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Law3/e0;", "state", "Law3/i;", "Law3/i;", "()Law3/i;", CancelUrlParams.flow, "paging-common"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: l7.h */
/* loaded from: classes12.dex */
public final class C43166h<T> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<Pair<Integer, T>> state;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5604i<T> flow;

    /* compiled from: SafeCollector.common.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J!\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007"}, m122960d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Law3/i;", "Law3/j;", "collector", "", "collect", "(Law3/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: l7.h$a */
    public static final class a implements InterfaceC5604i<T> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC5604i f172413d;

        /* compiled from: Emitters.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"T", "R", "value", "", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
        @SourceDebugExtension
        /* renamed from: l7.h$a$a, reason: collision with other inner class name */
        public static final class C89916a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC5606j f172414d;

            /* compiled from: Emitters.kt */
            @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
            @DebugMetadata(m123674c = "androidx.paging.ConflatedEventBus$special$$inlined$mapNotNull$1$2", m123675f = "ConflatedEventBus.kt", m123676l = {225}, m123677m = "emit")
            @SourceDebugExtension
            /* renamed from: l7.h$a$a$a, reason: collision with other inner class name */
            public static final class C89917a extends ContinuationImpl {

                /* renamed from: d */
                public /* synthetic */ Object f172415d;

                /* renamed from: e */
                public int f172416e;

                public C89917a(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(@NotNull Object obj) {
                    this.f172415d = obj;
                    this.f172416e |= Integer.MIN_VALUE;
                    return C89916a.this.emit(null, this);
                }
            }

            public C89916a(InterfaceC5606j interfaceC5606j) {
                this.f172414d = interfaceC5606j;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @Override // aw3.InterfaceC5606j
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(java.lang.Object r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r6) {
                /*
                    r4 = this;
                    boolean r0 = r6 instanceof p401l7.C43166h.a.C89916a.C89917a
                    if (r0 == 0) goto L13
                    r0 = r6
                    l7.h$a$a$a r0 = (p401l7.C43166h.a.C89916a.C89917a) r0
                    int r1 = r0.f172416e
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f172416e = r1
                    goto L18
                L13:
                    l7.h$a$a$a r0 = new l7.h$a$a$a
                    r0.<init>(r6)
                L18:
                    java.lang.Object r6 = r0.f172415d
                    java.lang.Object r1 = du3.C23268a.m68194g()
                    int r2 = r0.f172416e
                    r3 = 1
                    if (r2 == 0) goto L31
                    if (r2 != r3) goto L29
                    kotlin.ResultKt.m122984b(r6)
                    goto L47
                L29:
                    java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                    java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                    r4.<init>(r5)
                    throw r4
                L31:
                    kotlin.ResultKt.m122984b(r6)
                    aw3.j r4 = r4.f172414d
                    kotlin.Pair r5 = (kotlin.Pair) r5
                    java.lang.Object r5 = r5.m122971f()
                    if (r5 == 0) goto L47
                    r0.f172416e = r3
                    java.lang.Object r4 = r4.emit(r5, r0)
                    if (r4 != r1) goto L47
                    return r1
                L47:
                    kotlin.Unit r4 = kotlin.Unit.f159932a
                    return r4
                */
                throw new UnsupportedOperationException("Method not decompiled: p401l7.C43166h.a.C89916a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public a(InterfaceC5604i interfaceC5604i) {
            this.f172413d = interfaceC5604i;
        }

        @Override // aw3.InterfaceC5604i
        public Object collect(@NotNull InterfaceC5606j interfaceC5606j, @NotNull Continuation continuation) {
            Object objCollect = this.f172413d.collect(new C89916a(interfaceC5606j), continuation);
            return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
        }
    }

    public C43166h(T t14) {
        InterfaceC5597e0<Pair<Integer, T>> interfaceC5597e0M25784a = C5629u0.m25784a(new Pair(Integer.MIN_VALUE, t14));
        this.state = interfaceC5597e0M25784a;
        this.flow = new a(interfaceC5597e0M25784a);
    }

    @NotNull
    /* renamed from: a */
    public final InterfaceC5604i<T> m136178a() {
        return this.flow;
    }

    /* renamed from: b */
    public final void m136179b(@NotNull T data) {
        Intrinsics.checkNotNullParameter(data, "data");
        InterfaceC5597e0<Pair<Integer, T>> interfaceC5597e0 = this.state;
        interfaceC5597e0.setValue(new Pair<>(Integer.valueOf(interfaceC5597e0.getValue().m122970e().intValue() + 1), data));
    }

    public /* synthetic */ C43166h(Object obj, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : obj);
    }
}
