package aw3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import xv3.C84078i;
import xv3.EnumC84111q0;
import xv3.InterfaceC84046b2;
import xv3.InterfaceC84103o0;

/* compiled from: Share.kt */
@Metadata(m122959d1 = {"\u0000l\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a=\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n\u001a-\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\r\u001aM\u0010\u0015\u001a\u00020\u0014\"\u0004\b\u0000\u0010\u0000*\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u00012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u00112\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0015\u0010\u0016\u001a;\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\u0017\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00028\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u001a#\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0011¢\u0006\u0004\b\u001a\u0010\u001b\u001a#\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u0017\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u001c¢\u0006\u0004\b\u001d\u0010\u001e\u001aR\u0010&\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\b2-\u0010%\u001a)\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000 \u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0!\u0012\u0006\u0012\u0004\u0018\u00010#0\u001f¢\u0006\u0002\b$¢\u0006\u0004\b&\u0010'¨\u0006("}, m122960d2 = {"T", "Law3/i;", "Lxv3/o0;", "scope", "Law3/o0;", "started", "", "replay", "Law3/i0;", PhoneLaunchActivity.TAG, "(Law3/i;Lxv3/o0;Law3/o0;I)Law3/i0;", "Law3/n0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Law3/i;I)Law3/n0;", "Lkotlin/coroutines/CoroutineContext;", "context", "upstream", "Law3/d0;", "shared", "initialValue", "Lxv3/b2;", "d", "(Lxv3/o0;Lkotlin/coroutines/CoroutineContext;Law3/i;Law3/d0;Law3/o0;Ljava/lang/Object;)Lxv3/b2;", "Law3/s0;", "h", "(Law3/i;Lxv3/o0;Law3/o0;Ljava/lang/Object;)Law3/s0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Law3/d0;)Law3/i0;", "Law3/e0;", "b", "(Law3/e0;)Law3/s0;", "Lkotlin/Function2;", "Law3/j;", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "action", "e", "(Law3/i0;Lkotlin/jvm/functions/Function2;)Law3/i0;", "kotlinx-coroutines-core"}, m122961k = 5, m122962mv = {2, 0, 0}, m122964xi = 48, m122965xs = "kotlinx/coroutines/flow/FlowKt")
@SourceDebugExtension
/* renamed from: aw3.a0 */
/* loaded from: classes11.dex */
public final /* synthetic */ class C5589a0 {

    /* compiled from: Share.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1", m123675f = "Share.kt", m123676l = {OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_SHOW_PC_CALLED, 214, 215, 221}, m123677m = "invokeSuspend")
    /* renamed from: aw3.a0$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f29718d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC5617o0 f29719e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC5604i<T> f29720f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC5595d0<T> f29721g;

        /* renamed from: h */
        public final /* synthetic */ T f29722h;

        /* compiled from: Share.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, m122960d2 = {"<anonymous>", "", "it", ""}, m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @DebugMetadata(m123674c = "kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1$1", m123675f = "Share.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: aw3.a0$a$a, reason: collision with other inner class name */
        public static final class C89290a extends SuspendLambda implements Function2<Integer, Continuation<? super Boolean>, Object> {

            /* renamed from: d */
            public int f29723d;

            /* renamed from: e */
            public /* synthetic */ int f29724e;

            public C89290a(Continuation<? super C89290a> continuation) {
                super(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C89290a c89290a = new C89290a(continuation);
                c89290a.f29724e = ((Number) obj).intValue();
                return c89290a;
            }

            public final Object invoke(int i14, Continuation<? super Boolean> continuation) {
                return ((C89290a) create(Integer.valueOf(i14), continuation)).invokeSuspend(Unit.f159932a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                C23268a.m68194g();
                if (this.f29723d != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                return Boxing.m123669a(this.f29724e > 0);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Integer num, Continuation<? super Boolean> continuation) {
                return invoke(num.intValue(), continuation);
            }
        }

        /* compiled from: Share.kt */
        @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u00052\u0015\u0010\u0004\u001a\u00110\u0000¢\u0006\f\b\u0001\u0012\b\b\u0002\u0012\u0004\b\b(\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m122960d2 = {"Law3/m0;", "Lkotlin/ParameterName;", "name", "value", "it", "", "<anonymous>", "(Law3/m0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1$2", m123675f = "Share.kt", m123676l = {223}, m123677m = "invokeSuspend")
        /* renamed from: aw3.a0$a$b */
        public static final class b extends SuspendLambda implements Function2<EnumC5613m0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f29725d;

            /* renamed from: e */
            public /* synthetic */ Object f29726e;

            /* renamed from: f */
            public final /* synthetic */ InterfaceC5604i<T> f29727f;

            /* renamed from: g */
            public final /* synthetic */ InterfaceC5595d0<T> f29728g;

            /* renamed from: h */
            public final /* synthetic */ T f29729h;

            /* compiled from: Share.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            /* renamed from: aw3.a0$a$b$a, reason: collision with other inner class name */
            public /* synthetic */ class C89291a {

                /* renamed from: a */
                public static final /* synthetic */ int[] f29730a;

                static {
                    int[] iArr = new int[EnumC5613m0.values().length];
                    try {
                        iArr[EnumC5613m0.f29844d.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[EnumC5613m0.f29845e.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[EnumC5613m0.f29846f.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    f29730a = iArr;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public b(InterfaceC5604i<? extends T> interfaceC5604i, InterfaceC5595d0<T> interfaceC5595d0, T t14, Continuation<? super b> continuation) {
                super(2, continuation);
                this.f29727f = interfaceC5604i;
                this.f29728g = interfaceC5595d0;
                this.f29729h = t14;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                b bVar = new b(this.f29727f, this.f29728g, this.f29729h, continuation);
                bVar.f29726e = obj;
                return bVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f29725d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    int i15 = C89291a.f29730a[((EnumC5613m0) this.f29726e).ordinal()];
                    if (i15 == 1) {
                        InterfaceC5604i<T> interfaceC5604i = this.f29727f;
                        InterfaceC5605i0 interfaceC5605i0 = this.f29728g;
                        this.f29725d = 1;
                        if (interfaceC5604i.collect(interfaceC5605i0, this) == objM68194g) {
                            return objM68194g;
                        }
                    } else if (i15 != 2) {
                        if (i15 != 3) {
                            throw new NoWhenBranchMatchedException();
                        }
                        T t14 = this.f29729h;
                        if (t14 == C5609k0.f29826a) {
                            this.f29728g.mo25600g();
                        } else {
                            Boxing.m123669a(this.f29728g.mo25601h(t14));
                        }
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
            public final Object invoke(EnumC5613m0 enumC5613m0, Continuation<? super Unit> continuation) {
                return ((b) create(enumC5613m0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC5617o0 interfaceC5617o0, InterfaceC5604i<? extends T> interfaceC5604i, InterfaceC5595d0<T> interfaceC5595d0, T t14, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f29719e = interfaceC5617o0;
            this.f29720f = interfaceC5604i;
            this.f29721g = interfaceC5595d0;
            this.f29722h = t14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f29719e, this.f29720f, this.f29721g, this.f29722h, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x003c, code lost:
        
            if (r8.collect(r1, r7) == r0) goto L28;
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x0066, code lost:
        
            if (r8.collect(r1, r7) != r0) goto L29;
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x008a, code lost:
        
            if (aw3.C5608k.m25696k(r8, r1, r7) == r0) goto L28;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r7.f29718d
                r2 = 4
                r3 = 3
                r4 = 2
                r5 = 1
                if (r1 == 0) goto L25
                if (r1 == r5) goto L21
                if (r1 == r4) goto L1d
                if (r1 == r3) goto L21
                if (r1 != r2) goto L15
                goto L21
            L15:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L1d:
                kotlin.ResultKt.m122984b(r8)
                goto L5c
            L21:
                kotlin.ResultKt.m122984b(r8)
                goto L8d
            L25:
                kotlin.ResultKt.m122984b(r8)
                aw3.o0 r8 = r7.f29719e
                aw3.o0$a r1 = aw3.InterfaceC5617o0.INSTANCE
                aw3.o0 r6 = r1.m25748c()
                if (r8 != r6) goto L3f
                aw3.i<T> r8 = r7.f29720f
                aw3.d0<T> r1 = r7.f29721g
                r7.f29718d = r5
                java.lang.Object r7 = r8.collect(r1, r7)
                if (r7 != r0) goto L8d
                goto L8c
            L3f:
                aw3.o0 r8 = r7.f29719e
                aw3.o0 r1 = r1.m25749d()
                r5 = 0
                if (r8 != r1) goto L69
                aw3.d0<T> r8 = r7.f29721g
                aw3.s0 r8 = r8.m25602i()
                aw3.a0$a$a r1 = new aw3.a0$a$a
                r1.<init>(r5)
                r7.f29718d = r4
                java.lang.Object r8 = aw3.C5608k.m25654E(r8, r1, r7)
                if (r8 != r0) goto L5c
                goto L8c
            L5c:
                aw3.i<T> r8 = r7.f29720f
                aw3.d0<T> r1 = r7.f29721g
                r7.f29718d = r3
                java.lang.Object r7 = r8.collect(r1, r7)
                if (r7 != r0) goto L8d
                goto L8c
            L69:
                aw3.o0 r8 = r7.f29719e
                aw3.d0<T> r1 = r7.f29721g
                aw3.s0 r1 = r1.m25602i()
                aw3.i r8 = r8.mo25745a(r1)
                aw3.i r8 = aw3.C5608k.m25707t(r8)
                aw3.a0$a$b r1 = new aw3.a0$a$b
                aw3.i<T> r3 = r7.f29720f
                aw3.d0<T> r4 = r7.f29721g
                T r6 = r7.f29722h
                r1.<init>(r3, r4, r6, r5)
                r7.f29718d = r2
                java.lang.Object r7 = aw3.C5608k.m25696k(r8, r1, r7)
                if (r7 != r0) goto L8d
            L8c:
                return r0
            L8d:
                kotlin.Unit r7 = kotlin.Unit.f159932a
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: aw3.C5589a0.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    @NotNull
    /* renamed from: a */
    public static final <T> InterfaceC5605i0<T> m25578a(@NotNull InterfaceC5595d0<T> interfaceC5595d0) {
        return new C5599f0(interfaceC5595d0, null);
    }

    @NotNull
    /* renamed from: b */
    public static final <T> InterfaceC5625s0<T> m25579b(@NotNull InterfaceC5597e0<T> interfaceC5597e0) {
        return new C5601g0(interfaceC5597e0, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <T> aw3.C5615n0<T> m25580c(aw3.InterfaceC5604i<? extends T> r7, int r8) {
        /*
            zv3.g$a r0 = zv3.InterfaceC88748g.INSTANCE
            int r0 = r0.m278922a()
            int r0 = kotlin.ranges.C41123b.m123969g(r8, r0)
            int r0 = r0 - r8
            boolean r1 = r7 instanceof kotlin.AbstractC7160d
            if (r1 == 0) goto L3c
            r1 = r7
            bw3.d r1 = (kotlin.AbstractC7160d) r1
            aw3.i r2 = r1.mo25605j()
            if (r2 == 0) goto L3c
            aw3.n0 r7 = new aw3.n0
            int r3 = r1.capacity
            r4 = -3
            if (r3 == r4) goto L26
            r4 = -2
            if (r3 == r4) goto L26
            if (r3 == 0) goto L26
            r0 = r3
            goto L34
        L26:
            zv3.a r4 = r1.onBufferOverflow
            zv3.a r5 = zv3.EnumC88742a.f367004d
            r6 = 0
            if (r4 != r5) goto L31
            if (r3 != 0) goto L34
        L2f:
            r0 = r6
            goto L34
        L31:
            if (r8 != 0) goto L2f
            r0 = 1
        L34:
            zv3.a r8 = r1.onBufferOverflow
            kotlin.coroutines.CoroutineContext r1 = r1.context
            r7.<init>(r2, r0, r8, r1)
            return r7
        L3c:
            aw3.n0 r8 = new aw3.n0
            zv3.a r1 = zv3.EnumC88742a.f367004d
            kotlin.coroutines.EmptyCoroutineContext r2 = kotlin.coroutines.EmptyCoroutineContext.f160155d
            r8.<init>(r7, r0, r1, r2)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: aw3.C5589a0.m25580c(aw3.i, int):aw3.n0");
    }

    /* renamed from: d */
    public static final <T> InterfaceC84046b2 m25581d(InterfaceC84103o0 interfaceC84103o0, CoroutineContext coroutineContext, InterfaceC5604i<? extends T> interfaceC5604i, InterfaceC5595d0<T> interfaceC5595d0, InterfaceC5617o0 interfaceC5617o0, T t14) {
        return C84078i.m264602c(interfaceC84103o0, coroutineContext, Intrinsics.m123810e(interfaceC5617o0, InterfaceC5617o0.INSTANCE.m25748c()) ? EnumC84111q0.f346803d : EnumC84111q0.f346806g, new a(interfaceC5617o0, interfaceC5604i, interfaceC5595d0, t14, null));
    }

    @NotNull
    /* renamed from: e */
    public static final <T> InterfaceC5605i0<T> m25582e(@NotNull InterfaceC5605i0<? extends T> interfaceC5605i0, @NotNull Function2<? super InterfaceC5606j<? super T>, ? super Continuation<? super Unit>, ? extends Object> function2) {
        return new C5635x0(interfaceC5605i0, function2);
    }

    @NotNull
    /* renamed from: f */
    public static final <T> InterfaceC5605i0<T> m25583f(@NotNull InterfaceC5604i<? extends T> interfaceC5604i, @NotNull InterfaceC84103o0 interfaceC84103o0, @NotNull InterfaceC5617o0 interfaceC5617o0, int i14) {
        C5615n0 c5615n0M25580c = m25580c(interfaceC5604i, i14);
        InterfaceC5595d0 interfaceC5595d0M25714a = C5609k0.m25714a(i14, c5615n0M25580c.extraBufferCapacity, c5615n0M25580c.onBufferOverflow);
        return new C5599f0(interfaceC5595d0M25714a, m25581d(interfaceC84103o0, c5615n0M25580c.context, c5615n0M25580c.upstream, interfaceC5595d0M25714a, interfaceC5617o0, C5609k0.f29826a));
    }

    /* renamed from: g */
    public static /* synthetic */ InterfaceC5605i0 m25584g(InterfaceC5604i interfaceC5604i, InterfaceC84103o0 interfaceC84103o0, InterfaceC5617o0 interfaceC5617o0, int i14, int i15, Object obj) {
        if ((i15 & 4) != 0) {
            i14 = 0;
        }
        return C5608k.m25677a0(interfaceC5604i, interfaceC84103o0, interfaceC5617o0, i14);
    }

    @NotNull
    /* renamed from: h */
    public static final <T> InterfaceC5625s0<T> m25585h(@NotNull InterfaceC5604i<? extends T> interfaceC5604i, @NotNull InterfaceC84103o0 interfaceC84103o0, @NotNull InterfaceC5617o0 interfaceC5617o0, T t14) {
        C5615n0 c5615n0M25580c = m25580c(interfaceC5604i, 1);
        InterfaceC5597e0 interfaceC5597e0M25784a = C5629u0.m25784a(t14);
        return new C5601g0(interfaceC5597e0M25784a, m25581d(interfaceC84103o0, c5615n0M25580c.context, c5615n0M25580c.upstream, interfaceC5597e0M25784a, interfaceC5617o0, t14));
    }
}
