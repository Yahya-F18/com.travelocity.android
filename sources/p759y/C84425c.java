package p759y;

import androidx.compose.foundation.gestures.C1900a0;
import androidx.compose.p019ui.Modifier;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p421m1.C45869m0;
import p421m1.InterfaceC45848c;
import p421m1.InterfaceC45853e0;
import p759y.ContextMenuState;

/* compiled from: ContextMenuGestures.android.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a(\u0010\n\u001a\u00020\b*\u00020\u00052\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0081@¢\u0006\u0004\b\n\u0010\u000b\u001a\u0014\u0010\u000e\u001a\u00020\r*\u00020\fH\u0082@¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "Ly/i;", "state", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/Modifier;Ly/i;)Landroidx/compose/ui/Modifier;", "Lm1/e0;", "Lkotlin/Function1;", "Ld1/g;", "", "onDown", "d", "(Lm1/e0;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lm1/c;", "Lm1/x;", "b", "(Lm1/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: y.c */
/* loaded from: classes.dex */
public final class C84425c {

    /* compiled from: ContextMenuGestures.android.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "androidx.compose.foundation.contextmenu.ContextMenuGestures_androidKt", m123675f = "ContextMenuGestures.android.kt", m123676l = {66}, m123677m = "awaitFirstRightClickDown")
    /* renamed from: y.c$a */
    public static final class a extends ContinuationImpl {

        /* renamed from: d */
        public Object f347899d;

        /* renamed from: e */
        public /* synthetic */ Object f347900e;

        /* renamed from: f */
        public int f347901f;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f347900e = obj;
            this.f347901f |= Integer.MIN_VALUE;
            return C84425c.m265634b(null, this);
        }
    }

    /* compiled from: ContextMenuGestures.android.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lm1/e0;", "", "<anonymous>", "(Lm1/e0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.foundation.contextmenu.ContextMenuGestures_androidKt$contextMenuGestures$1", m123675f = "ContextMenuGestures.android.kt", m123676l = {44}, m123677m = "invokeSuspend")
    /* renamed from: y.c$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC45853e0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f347902d;

        /* renamed from: e */
        public /* synthetic */ Object f347903e;

        /* renamed from: f */
        public final /* synthetic */ ContextMenuState f347904f;

        /* compiled from: ContextMenuGestures.android.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Ld1/g;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(J)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: y.c$b$a */
        public static final class a extends Lambda implements Function1<C21061g, Unit> {

            /* renamed from: d */
            public final /* synthetic */ ContextMenuState f347905d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(ContextMenuState contextMenuState) {
                super(1);
                this.f347905d = contextMenuState;
            }

            /* renamed from: a */
            public final void m265637a(long j14) {
                this.f347905d.m265662b(new ContextMenuState.a.Open(j14, null));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C21061g c21061g) {
                m265637a(c21061g.getPackedValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(ContextMenuState contextMenuState, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f347904f = contextMenuState;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            b bVar = new b(this.f347904f, continuation);
            bVar.f347903e = obj;
            return bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f347902d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC45853e0 interfaceC45853e0 = (InterfaceC45853e0) this.f347903e;
                a aVar = new a(this.f347904f);
                this.f347902d = 1;
                if (C84425c.m265636d(interfaceC45853e0, aVar, this) == objM68194g) {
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
        public final Object invoke(@NotNull InterfaceC45853e0 interfaceC45853e0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC45853e0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ContextMenuGestures.android.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lm1/c;", "", "<anonymous>", "(Lm1/c;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.foundation.contextmenu.ContextMenuGestures_androidKt$onRightClickDown$2", m123675f = "ContextMenuGestures.android.kt", m123676l = {53, 56}, m123677m = "invokeSuspend")
    /* renamed from: y.c$c */
    public static final class c extends RestrictedSuspendLambda implements Function2<InterfaceC45848c, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f347906d;

        /* renamed from: e */
        public /* synthetic */ Object f347907e;

        /* renamed from: f */
        public final /* synthetic */ Function1<C21061g, Unit> f347908f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(Function1<? super C21061g, Unit> function1, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f347908f = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            c cVar = new c(this.f347908f, continuation);
            cVar.f347907e = obj;
            return cVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0050, code lost:
        
            if (r8 == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r7.f347906d
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L22
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.m122984b(r8)
                goto L53
            L12:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L1a:
                java.lang.Object r1 = r7.f347907e
                m1.c r1 = (p421m1.InterfaceC45848c) r1
                kotlin.ResultKt.m122984b(r8)
                goto L35
            L22:
                kotlin.ResultKt.m122984b(r8)
                java.lang.Object r8 = r7.f347907e
                r1 = r8
                m1.c r1 = (p421m1.InterfaceC45848c) r1
                r7.f347907e = r1
                r7.f347906d = r3
                java.lang.Object r8 = p759y.C84425c.m265633a(r1, r7)
                if (r8 != r0) goto L35
                goto L52
            L35:
                m1.x r8 = (p421m1.PointerInputChange) r8
                r8.m144570a()
                kotlin.jvm.functions.Function1<d1.g, kotlin.Unit> r4 = r7.f347908f
                long r5 = r8.getPosition()
                d1.g r8 = p165d1.C21061g.m61887d(r5)
                r4.invoke(r8)
                r8 = 0
                r7.f347907e = r8
                r7.f347906d = r2
                java.lang.Object r8 = androidx.compose.foundation.gestures.C1934q0.m7071l(r1, r8, r7, r3, r8)
                if (r8 != r0) goto L53
            L52:
                return r0
            L53:
                m1.x r8 = (p421m1.PointerInputChange) r8
                if (r8 == 0) goto L5a
                r8.m144570a()
            L5a:
                kotlin.Unit r7 = kotlin.Unit.f159932a
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: p759y.C84425c.c.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC45848c interfaceC45848c, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC45848c, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0043 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0041 -> B:18:0x0044). Please report as a decompilation issue!!! */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m265634b(p421m1.InterfaceC45848c r8, kotlin.coroutines.Continuation<? super p421m1.PointerInputChange> r9) {
        /*
            boolean r0 = r9 instanceof p759y.C84425c.a
            if (r0 == 0) goto L13
            r0 = r9
            y.c$a r0 = (p759y.C84425c.a) r0
            int r1 = r0.f347901f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f347901f = r1
            goto L18
        L13:
            y.c$a r0 = new y.c$a
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.f347900e
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f347901f
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r8 = r0.f347899d
            m1.c r8 = (p421m1.InterfaceC45848c) r8
            kotlin.ResultKt.m122984b(r9)
            goto L44
        L2d:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L35:
            kotlin.ResultKt.m122984b(r9)
        L38:
            r0.f347899d = r8
            r0.f347901f = r3
            r9 = 0
            java.lang.Object r9 = p421m1.InterfaceC45848c.m144389G0(r8, r9, r0, r3, r9)
            if (r9 != r1) goto L44
            return r1
        L44:
            m1.m r9 = (p421m1.C45868m) r9
            int r2 = r9.getButtons()
            boolean r2 = p421m1.C45876q.m144533c(r2)
            if (r2 == 0) goto L38
            java.util.List r2 = r9.m144477c()
            int r4 = r2.size()
            r5 = 0
            r6 = r5
        L5a:
            if (r6 >= r4) goto L6c
            java.lang.Object r7 = r2.get(r6)
            m1.x r7 = (p421m1.PointerInputChange) r7
            boolean r7 = p421m1.C45870n.m144487a(r7)
            if (r7 != 0) goto L69
            goto L38
        L69:
            int r6 = r6 + 1
            goto L5a
        L6c:
            java.util.List r8 = r9.m144477c()
            java.lang.Object r8 = r8.get(r5)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: p759y.C84425c.m265634b(m1.c, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @NotNull
    /* renamed from: c */
    public static final Modifier m265635c(@NotNull Modifier modifier, @NotNull ContextMenuState contextMenuState) {
        return C45869m0.m144485d(modifier, C84426d.f347909a, new b(contextMenuState, null));
    }

    /* renamed from: d */
    public static final Object m265636d(@NotNull InterfaceC45853e0 interfaceC45853e0, @NotNull Function1<? super C21061g, Unit> function1, @NotNull Continuation<? super Unit> continuation) {
        Object objM6816d = C1900a0.m6816d(interfaceC45853e0, new c(function1, null), continuation);
        return objM6816d == C23268a.m68194g() ? objM6816d : Unit.f159932a;
    }
}
