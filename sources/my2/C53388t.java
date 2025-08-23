package my2;

import androidx.compose.foundation.gestures.C1900a0;
import androidx.compose.foundation.gestures.C1934q0;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import du3.C23268a;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import p421m1.InterfaceC45848c;
import p421m1.InterfaceC45853e0;

/* compiled from: CoachMarkPointerInputScope.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\u0010\u000b\n\u0002\b\u0007\u001a?\u0010\b\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012!\u0010\u0007\u001a\u001d\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0002\u0012\u0004\u0012\u00020\u00060\u0003H\u0086@¢\u0006\u0004\b\b\u0010\t\u001a\u001c\u0010\n\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0086@¢\u0006\u0004\b\n\u0010\u000b\".\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\r0\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, m122960d2 = {"Lm1/e0;", "", Element.JSON_PROPERTY_KEY, "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "", "hideCoachMark", "b", "(Lm1/e0;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lm1/e0;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "", "Ljava/util/Map;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/util/Map;", "setOutSideClicked", "(Ljava/util/Map;)V", "isOutSideClicked", "virtual-agent_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: my2.t */
/* loaded from: classes2.dex */
public final class C53388t {

    /* renamed from: a */
    @NotNull
    public static Map<String, Boolean> f214013a = new LinkedHashMap();

    /* compiled from: CoachMarkPointerInputScope.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lm1/c;", "", "<anonymous>", "(Lm1/c;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.virtualAgent.chatbot.ui.coachmark.CoachMarkPointerInputScopeKt$coachMarkChildInputScope$2", m123675f = "CoachMarkPointerInputScope.kt", m123676l = {22}, m123677m = "invokeSuspend")
    /* renamed from: my2.t$a */
    public static final class a extends RestrictedSuspendLambda implements Function2<InterfaceC45848c, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f214014d;

        /* renamed from: e */
        public /* synthetic */ Object f214015e;

        /* renamed from: f */
        public final /* synthetic */ String f214016f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f214016f = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f214016f, continuation);
            aVar.f214015e = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f214014d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC45848c interfaceC45848c = (InterfaceC45848c) this.f214015e;
                this.f214014d = 1;
                if (C1934q0.m7071l(interfaceC45848c, null, this, 1, null) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            C53388t.m167312c().put(this.f214016f, Boxing.m123669a(false));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC45848c interfaceC45848c, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC45848c, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: CoachMarkPointerInputScope.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lm1/c;", "", "<anonymous>", "(Lm1/c;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.virtualAgent.chatbot.ui.coachmark.CoachMarkPointerInputScopeKt$coachMarkParentInputScope$2", m123675f = "CoachMarkPointerInputScope.kt", m123676l = {11, 13}, m123677m = "invokeSuspend")
    /* renamed from: my2.t$b */
    public static final class b extends RestrictedSuspendLambda implements Function2<InterfaceC45848c, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f214017d;

        /* renamed from: e */
        public /* synthetic */ Object f214018e;

        /* renamed from: f */
        public final /* synthetic */ String f214019f;

        /* renamed from: g */
        public final /* synthetic */ Function1<String, Unit> f214020g;

        /* compiled from: CoachMarkPointerInputScope.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lm1/c;", "", "<anonymous>", "(Lm1/c;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.virtualAgent.chatbot.ui.coachmark.CoachMarkPointerInputScopeKt$coachMarkParentInputScope$2$1", m123675f = "CoachMarkPointerInputScope.kt", m123676l = {14}, m123677m = "invokeSuspend")
        /* renamed from: my2.t$b$a */
        public static final class a extends RestrictedSuspendLambda implements Function2<InterfaceC45848c, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f214021d;

            /* renamed from: e */
            public /* synthetic */ Object f214022e;

            /* renamed from: f */
            public final /* synthetic */ String f214023f;

            /* renamed from: g */
            public final /* synthetic */ Function1<String, Unit> f214024g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(String str, Function1<? super String, Unit> function1, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f214023f = str;
                this.f214024g = function1;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f214023f, this.f214024g, continuation);
                aVar.f214022e = obj;
                return aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f214021d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    InterfaceC45848c interfaceC45848c = (InterfaceC45848c) this.f214022e;
                    this.f214021d = 1;
                    if (C1934q0.m7071l(interfaceC45848c, null, this, 1, null) == objM68194g) {
                        return objM68194g;
                    }
                } else {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m122984b(obj);
                }
                if (C53388t.m167312c().getOrDefault(this.f214023f, Boxing.m123669a(false)).booleanValue()) {
                    this.f214024g.invoke(this.f214023f);
                }
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC45848c interfaceC45848c, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC45848c, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(String str, Function1<? super String, Unit> function1, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f214019f = str;
            this.f214020g = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f214019f, this.f214020g, continuation);
            bVar.f214018e = obj;
            return bVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0058, code lost:
        
            if (r1.mo144394X(300, r7, r6) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r6.f214017d
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L22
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
                java.lang.Object r1 = r6.f214018e
                m1.c r1 = (p421m1.InterfaceC45848c) r1
                kotlin.ResultKt.m122984b(r7)
                goto L37
            L22:
                kotlin.ResultKt.m122984b(r7)
                java.lang.Object r7 = r6.f214018e
                r1 = r7
                m1.c r1 = (p421m1.InterfaceC45848c) r1
                m1.o r7 = p421m1.EnumC45872o.Initial
                r6.f214018e = r1
                r6.f214017d = r3
                java.lang.Object r7 = r1.mo144396b0(r7, r6)
                if (r7 != r0) goto L37
                goto L5a
            L37:
                java.util.Map r7 = my2.C53388t.m167312c()
                java.lang.String r4 = r6.f214019f
                java.lang.Boolean r3 = kotlin.coroutines.jvm.internal.Boxing.m123669a(r3)
                r7.put(r4, r3)
                my2.t$b$a r7 = new my2.t$b$a
                java.lang.String r3 = r6.f214019f
                kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> r4 = r6.f214020g
                r5 = 0
                r7.<init>(r3, r4, r5)
                r6.f214018e = r5
                r6.f214017d = r2
                r2 = 300(0x12c, double:1.48E-321)
                java.lang.Object r6 = r1.mo144394X(r2, r7, r6)
                if (r6 != r0) goto L5b
            L5a:
                return r0
            L5b:
                kotlin.Unit r6 = kotlin.Unit.f159932a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: my2.C53388t.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC45848c interfaceC45848c, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC45848c, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: a */
    public static final Object m167310a(@NotNull InterfaceC45853e0 interfaceC45853e0, @NotNull String str, @NotNull Continuation<? super Unit> continuation) {
        Object objM6816d = C1900a0.m6816d(interfaceC45853e0, new a(str, null), continuation);
        return objM6816d == C23268a.m68194g() ? objM6816d : Unit.f159932a;
    }

    /* renamed from: b */
    public static final Object m167311b(@NotNull InterfaceC45853e0 interfaceC45853e0, @NotNull String str, @NotNull Function1<? super String, Unit> function1, @NotNull Continuation<? super Unit> continuation) {
        Object objM6816d = C1900a0.m6816d(interfaceC45853e0, new b(str, function1, null), continuation);
        return objM6816d == C23268a.m68194g() ? objM6816d : Unit.f159932a;
    }

    @NotNull
    /* renamed from: c */
    public static final Map<String, Boolean> m167312c() {
        return f214013a;
    }
}
