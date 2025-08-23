package aw3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;

/* compiled from: SharingStarted.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Law3/q0;", "Law3/o0;", "<init>", "()V", "Law3/s0;", "", "subscriptionCount", "Law3/i;", "Law3/m0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Law3/s0;)Law3/i;", "", "toString", "()Ljava/lang/String;", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: aw3.q0 */
/* loaded from: classes11.dex */
public final class C5621q0 implements InterfaceC5617o0 {

    /* compiled from: SharingStarted.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Law3/j;", "Law3/m0;", "", "<anonymous>", "(Law3/j;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "kotlinx.coroutines.flow.StartedLazily$command$1", m123675f = "SharingStarted.kt", m123676l = {151}, m123677m = "invokeSuspend")
    /* renamed from: aw3.q0$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC5606j<? super EnumC5613m0>, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f29864d;

        /* renamed from: e */
        public /* synthetic */ Object f29865e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC5625s0<Integer> f29866f;

        /* compiled from: SharingStarted.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: aw3.q0$a$a, reason: collision with other inner class name */
        public static final class C89299a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ Ref.BooleanRef f29867d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC5606j<EnumC5613m0> f29868e;

            /* compiled from: SharingStarted.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @DebugMetadata(m123674c = "kotlinx.coroutines.flow.StartedLazily$command$1$1", m123675f = "SharingStarted.kt", m123676l = {154}, m123677m = "emit")
            /* renamed from: aw3.q0$a$a$a, reason: collision with other inner class name */
            public static final class C89300a extends ContinuationImpl {

                /* renamed from: d */
                public /* synthetic */ Object f29869d;

                /* renamed from: e */
                public final /* synthetic */ C89299a<T> f29870e;

                /* renamed from: f */
                public int f29871f;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C89300a(C89299a<? super T> c89299a, Continuation<? super C89300a> continuation) {
                    super(continuation);
                    this.f29870e = c89299a;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.f29869d = obj;
                    this.f29871f |= Integer.MIN_VALUE;
                    return this.f29870e.m25756a(0, this);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            public C89299a(Ref.BooleanRef booleanRef, InterfaceC5606j<? super EnumC5613m0> interfaceC5606j) {
                this.f29867d = booleanRef;
                this.f29868e = interfaceC5606j;
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            /* renamed from: a */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object m25756a(int r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
                /*
                    r4 = this;
                    boolean r0 = r6 instanceof aw3.C5621q0.a.C89299a.C89300a
                    if (r0 == 0) goto L13
                    r0 = r6
                    aw3.q0$a$a$a r0 = (aw3.C5621q0.a.C89299a.C89300a) r0
                    int r1 = r0.f29871f
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f29871f = r1
                    goto L18
                L13:
                    aw3.q0$a$a$a r0 = new aw3.q0$a$a$a
                    r0.<init>(r4, r6)
                L18:
                    java.lang.Object r6 = r0.f29869d
                    java.lang.Object r1 = du3.C23268a.m68194g()
                    int r2 = r0.f29871f
                    r3 = 1
                    if (r2 == 0) goto L31
                    if (r2 != r3) goto L29
                    kotlin.ResultKt.m122984b(r6)
                    goto L4b
                L29:
                    java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                    java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                    r4.<init>(r5)
                    throw r4
                L31:
                    kotlin.ResultKt.m122984b(r6)
                    if (r5 <= 0) goto L4e
                    kotlin.jvm.internal.Ref$BooleanRef r5 = r4.f29867d
                    boolean r6 = r5.f160321d
                    if (r6 != 0) goto L4e
                    r5.f160321d = r3
                    aw3.j<aw3.m0> r4 = r4.f29868e
                    aw3.m0 r5 = aw3.EnumC5613m0.f29844d
                    r0.f29871f = r3
                    java.lang.Object r4 = r4.emit(r5, r0)
                    if (r4 != r1) goto L4b
                    return r1
                L4b:
                    kotlin.Unit r4 = kotlin.Unit.f159932a
                    return r4
                L4e:
                    kotlin.Unit r4 = kotlin.Unit.f159932a
                    return r4
                */
                throw new UnsupportedOperationException("Method not decompiled: aw3.C5621q0.a.C89299a.m25756a(int, kotlin.coroutines.Continuation):java.lang.Object");
            }

            @Override // aw3.InterfaceC5606j
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return m25756a(((Number) obj).intValue(), continuation);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC5625s0<Integer> interfaceC5625s0, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f29866f = interfaceC5625s0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f29866f, continuation);
            aVar.f29865e = obj;
            return aVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC5606j<? super EnumC5613m0> interfaceC5606j, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC5606j, continuation)).invokeSuspend(Unit.f159932a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f29864d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5606j interfaceC5606j = (InterfaceC5606j) this.f29865e;
                Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                InterfaceC5625s0<Integer> interfaceC5625s0 = this.f29866f;
                C89299a c89299a = new C89299a(booleanRef, interfaceC5606j);
                this.f29864d = 1;
                if (interfaceC5625s0.collect(c89299a, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            throw new KotlinNothingValueException();
        }
    }

    @Override // aw3.InterfaceC5617o0
    @NotNull
    /* renamed from: a */
    public InterfaceC5604i<EnumC5613m0> mo25745a(@NotNull InterfaceC5625s0<Integer> subscriptionCount) {
        return C5608k.m25659J(new a(subscriptionCount, null));
    }

    @NotNull
    public String toString() {
        return "SharingStarted.Lazily";
    }
}
