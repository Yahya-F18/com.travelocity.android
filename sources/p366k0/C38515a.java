package p366k0;

import androidx.compose.p019ui.input.nestedscroll.C3265e;
import androidx.compose.p019ui.input.nestedscroll.InterfaceC3261a;
import androidx.compose.p019ui.platform.C3448c1;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import du3.C23268a;
import kotlin.C53480p1;
import kotlin.InterfaceC53429e1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.InterfaceC42755d;
import p501p1.AbstractC59275j;
import p501p1.C59263f;
import p501p1.InterfaceC59260e;
import p501p1.InterfaceC59266g;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: PullToRefresh.kt */
@Metadata(m122959d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B5\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0018\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010H\u0082@¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0007H\u0082@¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0007H\u0082@¢\u0006\u0004\b\u0016\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\"\u0010\u001f\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001bH\u0016ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001eJ*\u0010#\u001a\u00020\u00192\u0006\u0010 \u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001bH\u0016ø\u0001\u0000¢\u0006\u0004\b!\u0010\"J\u001b\u0010'\u001a\u00020$2\u0006\u0010\u001a\u001a\u00020$H\u0096@ø\u0001\u0000¢\u0006\u0004\b%\u0010&J\r\u0010(\u001a\u00020\u0007¢\u0006\u0004\b(\u0010\u0018R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R(\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\"\u0010\t\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u0010*\u001a\u0004\b6\u0010,\"\u0004\b7\u0010.R(\u0010\r\u001a\u00020\f8\u0006@\u0006X\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\u0016\u0010A\u001a\u00020>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R+\u0010G\u001a\u00020\u00102\u0006\u0010B\u001a\u00020\u00108B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010;\"\u0004\bF\u0010=R+\u0010K\u001a\u00020\u00102\u0006\u0010B\u001a\u00020\u00108B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bH\u0010D\u001a\u0004\bI\u0010;\"\u0004\bJ\u0010=R\u0014\u0010M\u001a\u00020\u00108BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bL\u0010;R\u0014\u0010Q\u001a\u00020N8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bO\u0010PR\"\u0010\u000b\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010R\u001a\u0004\bS\u0010T\"\u0004\bU\u0010V\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006W"}, m122960d2 = {"Lk0/a;", "Lp1/j;", "Lp1/e;", "Landroidx/compose/ui/input/nestedscroll/a;", "", "isRefreshing", "Lkotlin/Function0;", "", "onRefresh", "enabled", "Lk0/b;", "state", "Ll2/h;", "threshold", "<init>", "(ZLkotlin/jvm/functions/Function0;ZLk0/b;FLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "velocity", "R1", "(FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "L1", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "K1", "onAttach", "()V", "Ld1/g;", "available", "Landroidx/compose/ui/input/nestedscroll/f;", "source", "onPreScroll-OzD1aCk", "(JI)J", "onPreScroll", "consumed", "onPostScroll-DzOQY0M", "(JJI)J", "onPostScroll", "Ll2/y;", "onPreFling-QWom1Mo", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onPreFling", "Z1", "d", "Z", "Q1", "()Z", "V1", "(Z)V", "e", "Lkotlin/jvm/functions/Function0;", "getOnRefresh", "()Lkotlin/jvm/functions/Function0;", "U1", "(Lkotlin/jvm/functions/Function0;)V", PhoneLaunchActivity.TAG, "getEnabled", "T1", "g", "F", "getThreshold-D9Ej5fM", "()F", "X1", "(F)V", "Lp1/g;", "h", "Lp1/g;", "nestedScrollNode", "<set-?>", "i", "Ln0/e1;", "getVerticalOffset", "Y1", "verticalOffset", "j", "N1", "S1", "distancePulled", "M1", "adjustedDistancePulled", "", "P1", "()I", "thresholdPx", "Lk0/b;", "O1", "()Lk0/b;", "W1", "(Lk0/b;)V", "material3_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: k0.a */
/* loaded from: classes.dex */
public final class C38515a extends AbstractC59275j implements InterfaceC59260e, InterfaceC3261a {

    /* renamed from: d, reason: from kotlin metadata */
    public boolean isRefreshing;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public Function0<Unit> onRefresh;

    /* renamed from: f, reason: from kotlin metadata */
    public boolean enabled;

    /* renamed from: g, reason: from kotlin metadata */
    public float threshold;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public InterfaceC59266g nestedScrollNode;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53429e1 verticalOffset;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53429e1 distancePulled;

    /* compiled from: PullToRefresh.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "androidx.compose.material3.pulltorefresh.PullToRefreshModifierNode", m123675f = "PullToRefresh.kt", m123676l = {406}, m123677m = "animateToHidden")
    /* renamed from: k0.a$a */
    public static final class a extends ContinuationImpl {

        /* renamed from: d */
        public Object f148860d;

        /* renamed from: e */
        public /* synthetic */ Object f148861e;

        /* renamed from: g */
        public int f148863g;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f148861e = obj;
            this.f148863g |= Integer.MIN_VALUE;
            return C38515a.this.m115205K1(this);
        }
    }

    /* compiled from: PullToRefresh.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "androidx.compose.material3.pulltorefresh.PullToRefreshModifierNode", m123675f = "PullToRefresh.kt", m123676l = {400}, m123677m = "animateToThreshold")
    /* renamed from: k0.a$b */
    public static final class b extends ContinuationImpl {

        /* renamed from: d */
        public Object f148864d;

        /* renamed from: e */
        public /* synthetic */ Object f148865e;

        /* renamed from: g */
        public int f148867g;

        public b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f148865e = obj;
            this.f148867g |= Integer.MIN_VALUE;
            return C38515a.this.m115206L1(this);
        }
    }

    /* compiled from: PullToRefresh.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.material3.pulltorefresh.PullToRefreshModifierNode$onAttach$1", m123675f = "PullToRefresh.kt", m123676l = {287, 289}, m123677m = "invokeSuspend")
    /* renamed from: k0.a$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f148868d;

        public c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return C38515a.this.new c(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            C23268a.m68194g();
            int i14 = this.f148868d;
            if (i14 != 0) {
                if (i14 != 1 && i14 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                return Unit.f159932a;
            }
            ResultKt.m122984b(obj);
            if (C38515a.this.getIsRefreshing()) {
                C38515a.this.m115209O1();
                this.f148868d = 1;
                throw null;
            }
            C38515a.this.m115209O1();
            this.f148868d = 2;
            throw null;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PullToRefresh.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "androidx.compose.material3.pulltorefresh.PullToRefreshModifierNode", m123675f = "PullToRefresh.kt", m123676l = {327}, m123677m = "onPreFling-QWom1Mo")
    /* renamed from: k0.a$d */
    public static final class d extends ContinuationImpl {

        /* renamed from: d */
        public float f148870d;

        /* renamed from: e */
        public /* synthetic */ Object f148871e;

        /* renamed from: g */
        public int f148873g;

        public d(Continuation<? super d> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f148871e = obj;
            this.f148873g |= Integer.MIN_VALUE;
            return C38515a.this.mo279761onPreFlingQWom1Mo(0L, this);
        }
    }

    /* compiled from: PullToRefresh.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "androidx.compose.material3.pulltorefresh.PullToRefreshModifierNode", m123675f = "PullToRefresh.kt", m123676l = {359, 362}, m123677m = "onRelease")
    /* renamed from: k0.a$e */
    public static final class e extends ContinuationImpl {

        /* renamed from: d */
        public Object f148874d;

        /* renamed from: e */
        public float f148875e;

        /* renamed from: f */
        public /* synthetic */ Object f148876f;

        /* renamed from: h */
        public int f148878h;

        public e(Continuation<? super e> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f148876f = obj;
            this.f148878h |= Integer.MIN_VALUE;
            return C38515a.this.m115212R1(0.0f, this);
        }
    }

    /* compiled from: PullToRefresh.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.material3.pulltorefresh.PullToRefreshModifierNode$update$1", m123675f = "PullToRefresh.kt", m123676l = {333, 335}, m123677m = "invokeSuspend")
    /* renamed from: k0.a$f */
    public static final class f extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f148879d;

        public f(Continuation<? super f> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return C38515a.this.new f(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x002e, code lost:
        
            if (r5.m115205K1(r4) == r0) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0039, code lost:
        
            if (r5.m115206L1(r4) == r0) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x003b, code lost:
        
            return r0;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r5) {
            /*
                r4 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r4.f148879d
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1b
                if (r1 == r3) goto L17
                if (r1 != r2) goto Lf
                goto L17
            Lf:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L17:
                kotlin.ResultKt.m122984b(r5)
                goto L3c
            L1b:
                kotlin.ResultKt.m122984b(r5)
                k0.a r5 = p366k0.C38515a.this
                boolean r5 = r5.getIsRefreshing()
                if (r5 != 0) goto L31
                k0.a r5 = p366k0.C38515a.this
                r4.f148879d = r3
                java.lang.Object r4 = p366k0.C38515a.m115202H1(r5, r4)
                if (r4 != r0) goto L3c
                goto L3b
            L31:
                k0.a r5 = p366k0.C38515a.this
                r4.f148879d = r2
                java.lang.Object r4 = p366k0.C38515a.m115203I1(r5, r4)
                if (r4 != r0) goto L3c
            L3b:
                return r0
            L3c:
                kotlin.Unit r4 = kotlin.Unit.f159932a
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: p366k0.C38515a.f.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((f) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public /* synthetic */ C38515a(boolean z14, Function0 function0, boolean z15, InterfaceC38516b interfaceC38516b, float f14, DefaultConstructorMarker defaultConstructorMarker) {
        this(z14, function0, z15, interfaceC38516b, f14);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: K1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m115205K1(kotlin.coroutines.Continuation<? super kotlin.Unit> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof p366k0.C38515a.a
            if (r0 == 0) goto L13
            r0 = r5
            k0.a$a r0 = (p366k0.C38515a.a) r0
            int r1 = r0.f148863g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f148863g = r1
            goto L18
        L13:
            k0.a$a r0 = new k0.a$a
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.f148861e
            du3.C23268a.m68194g()
            int r1 = r0.f148863g
            r2 = 1
            if (r1 == 0) goto L3d
            if (r1 != r2) goto L35
            java.lang.Object r4 = r0.f148860d
            k0.a r4 = (p366k0.C38515a) r4
            kotlin.ResultKt.m122984b(r5)
            r5 = 0
            r4.m115213S1(r5)
            r4.m115219Y1(r5)
            kotlin.Unit r4 = kotlin.Unit.f159932a
            return r4
        L35:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L3d:
            kotlin.ResultKt.m122984b(r5)
            r0.f148860d = r4
            r0.f148863g = r2
            r4 = 0
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: p366k0.C38515a.m115205K1(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: L1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m115206L1(kotlin.coroutines.Continuation<? super kotlin.Unit> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof p366k0.C38515a.b
            if (r0 == 0) goto L13
            r0 = r5
            k0.a$b r0 = (p366k0.C38515a.b) r0
            int r1 = r0.f148867g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f148867g = r1
            goto L18
        L13:
            k0.a$b r0 = new k0.a$b
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.f148865e
            du3.C23268a.m68194g()
            int r1 = r0.f148867g
            r2 = 1
            if (r1 == 0) goto L46
            if (r1 != r2) goto L3e
            java.lang.Object r4 = r0.f148864d
            k0.a r4 = (p366k0.C38515a) r4
            kotlin.ResultKt.m122984b(r5)
            int r5 = r4.m115210P1()
            float r5 = (float) r5
            r4.m115213S1(r5)
            int r5 = r4.m115210P1()
            float r5 = (float) r5
            r4.m115219Y1(r5)
            kotlin.Unit r4 = kotlin.Unit.f159932a
            return r4
        L3e:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L46:
            kotlin.ResultKt.m122984b(r5)
            r0.f148864d = r4
            r0.f148867g = r2
            r4 = 0
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: p366k0.C38515a.m115206L1(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: M1 */
    public final float m115207M1() {
        return m115208N1() * 0.5f;
    }

    /* renamed from: N1 */
    public final float m115208N1() {
        return this.distancePulled.mo12771a();
    }

    @NotNull
    /* renamed from: O1 */
    public final InterfaceC38516b m115209O1() {
        return null;
    }

    /* renamed from: P1 */
    public final int m115210P1() {
        return ((InterfaceC42755d) C59263f.m185257a(this, C3448c1.m14926g())).mo6757S0(this.threshold);
    }

    /* renamed from: Q1, reason: from getter */
    public final boolean getIsRefreshing() {
        return this.isRefreshing;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0068, code lost:
    
        if (m115206L1(r0) == r1) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x007b, code lost:
    
        if (m115205K1(r0) == r1) goto L28;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: R1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m115212R1(float r7, kotlin.coroutines.Continuation<? super java.lang.Float> r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof p366k0.C38515a.e
            if (r0 == 0) goto L13
            r0 = r8
            k0.a$e r0 = (p366k0.C38515a.e) r0
            int r1 = r0.f148878h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f148878h = r1
            goto L18
        L13:
            k0.a$e r0 = new k0.a$e
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f148876f
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f148878h
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L45
            if (r2 == r4) goto L3b
            if (r2 != r3) goto L33
            float r7 = r0.f148875e
            java.lang.Object r6 = r0.f148874d
            k0.a r6 = (p366k0.C38515a) r6
            kotlin.ResultKt.m122984b(r8)
            goto L7e
        L33:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3b:
            float r7 = r0.f148875e
            java.lang.Object r6 = r0.f148874d
            k0.a r6 = (p366k0.C38515a) r6
            kotlin.ResultKt.m122984b(r8)
            goto L6b
        L45:
            kotlin.ResultKt.m122984b(r8)
            boolean r8 = r6.isRefreshing
            if (r8 == 0) goto L51
            java.lang.Float r6 = kotlin.coroutines.jvm.internal.Boxing.m123671c(r5)
            return r6
        L51:
            float r8 = r6.m115207M1()
            int r2 = r6.m115210P1()
            float r2 = (float) r2
            int r8 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r8 <= 0) goto L71
            r0.f148874d = r6
            r0.f148875e = r7
            r0.f148878h = r4
            java.lang.Object r8 = r6.m115206L1(r0)
            if (r8 != r1) goto L6b
            goto L7d
        L6b:
            kotlin.jvm.functions.Function0<kotlin.Unit> r8 = r6.onRefresh
            r8.invoke()
            goto L7e
        L71:
            r0.f148874d = r6
            r0.f148875e = r7
            r0.f148878h = r3
            java.lang.Object r8 = r6.m115205K1(r0)
            if (r8 != r1) goto L7e
        L7d:
            return r1
        L7e:
            float r8 = r6.m115208N1()
            int r8 = (r8 > r5 ? 1 : (r8 == r5 ? 0 : -1))
            if (r8 != 0) goto L88
        L86:
            r7 = r5
            goto L8d
        L88:
            int r8 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r8 >= 0) goto L8d
            goto L86
        L8d:
            r6.m115213S1(r5)
            java.lang.Float r6 = kotlin.coroutines.jvm.internal.Boxing.m123671c(r7)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: p366k0.C38515a.m115212R1(float, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: S1 */
    public final void m115213S1(float f14) {
        this.distancePulled.mo12772k(f14);
    }

    /* renamed from: T1 */
    public final void m115214T1(boolean z14) {
        this.enabled = z14;
    }

    /* renamed from: U1 */
    public final void m115215U1(@NotNull Function0<Unit> function0) {
        this.onRefresh = function0;
    }

    /* renamed from: V1 */
    public final void m115216V1(boolean z14) {
        this.isRefreshing = z14;
    }

    /* renamed from: X1 */
    public final void m115218X1(float f14) {
        this.threshold = f14;
    }

    /* renamed from: Y1 */
    public final void m115219Y1(float f14) {
        this.verticalOffset.mo12772k(f14);
    }

    /* renamed from: Z1 */
    public final void m115220Z1() {
        C84086k.m264625d(getCoroutineScope(), null, null, new f(null), 3, null);
    }

    @Override // androidx.compose.p019ui.Modifier.AbstractC3066a
    public void onAttach() {
        delegate(this.nestedScrollNode);
        C84086k.m264625d(getCoroutineScope(), null, null, new c(null), 3, null);
    }

    @Override // androidx.compose.p019ui.input.nestedscroll.InterfaceC3261a
    /* renamed from: onPostScroll-DzOQY0M */
    public long mo279718onPostScrollDzOQY0M(long consumed, long available, int source) {
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // androidx.compose.p019ui.input.nestedscroll.InterfaceC3261a
    /* renamed from: onPreFling-QWom1Mo */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object mo279761onPreFlingQWom1Mo(long r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super p396l2.C42776y> r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof p366k0.C38515a.d
            if (r0 == 0) goto L13
            r0 = r7
            k0.a$d r0 = (p366k0.C38515a.d) r0
            int r1 = r0.f148873g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f148873g = r1
            goto L18
        L13:
            k0.a$d r0 = new k0.a$d
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f148871e
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f148873g
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            float r4 = r0.f148870d
            kotlin.ResultKt.m122984b(r7)
            goto L47
        L2b:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L33:
            kotlin.ResultKt.m122984b(r7)
            float r5 = p396l2.C42776y.m134901i(r5)
            r6 = 0
            r0.f148870d = r6
            r0.f148873g = r3
            java.lang.Object r7 = r4.m115212R1(r5, r0)
            if (r7 != r1) goto L46
            return r1
        L46:
            r4 = r6
        L47:
            java.lang.Number r7 = (java.lang.Number) r7
            float r5 = r7.floatValue()
            long r4 = p396l2.C42777z.m134909a(r4, r5)
            l2.y r4 = p396l2.C42776y.m134894b(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: p366k0.C38515a.mo279761onPreFlingQWom1Mo(long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // androidx.compose.p019ui.input.nestedscroll.InterfaceC3261a
    /* renamed from: onPreScroll-OzD1aCk */
    public long mo279749onPreScrollOzD1aCk(long available, int source) {
        throw null;
    }

    public C38515a(boolean z14, Function0<Unit> function0, boolean z15, InterfaceC38516b interfaceC38516b, float f14) {
        this.isRefreshing = z14;
        this.onRefresh = function0;
        this.enabled = z15;
        this.threshold = f14;
        this.nestedScrollNode = C3265e.m13860a(this, null);
        this.verticalOffset = C53480p1.m167583a(0.0f);
        this.distancePulled = C53480p1.m167583a(0.0f);
    }

    /* renamed from: W1 */
    public final void m115217W1(@NotNull InterfaceC38516b interfaceC38516b) {
    }
}
