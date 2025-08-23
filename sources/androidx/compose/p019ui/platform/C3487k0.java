package androidx.compose.p019ui.platform;

import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import androidx.compose.p019ui.C3273j;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p166d2.C21176s0;
import xv3.C84106p;
import xv3.C84107p0;
import xv3.InterfaceC84103o0;

/* compiled from: AndroidPlatformTextInputSession.android.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0096@¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0007\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR \u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b8\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010#\u001a\u00020 8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b!\u0010\"R\u0011\u0010&\u001a\u00020$8F¢\u0006\u0006\u001a\u0004\b\u0017\u0010%\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006'"}, m122960d2 = {"Landroidx/compose/ui/platform/k0;", "Landroidx/compose/ui/platform/g2;", "Lxv3/o0;", "Landroid/view/View;", "view", "Ld2/s0;", "textInputService", "coroutineScope", "<init>", "(Landroid/view/View;Ld2/s0;Lxv3/o0;)V", "Landroidx/compose/ui/platform/c2;", ReqResponseLog.KEY_REQUEST, "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/platform/c2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/view/inputmethod/EditorInfo;", "outAttrs", "Landroid/view/inputmethod/InputConnection;", "d", "(Landroid/view/inputmethod/EditorInfo;)Landroid/view/inputmethod/InputConnection;", "Landroid/view/View;", "getView", "()Landroid/view/View;", "e", "Ld2/s0;", PhoneLaunchActivity.TAG, "Lxv3/o0;", "Landroidx/compose/ui/j;", "Landroidx/compose/ui/platform/o1;", "g", "Ljava/util/concurrent/atomic/AtomicReference;", "methodSessionMutex", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "", "()Z", "isReadyForConnection", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.ui.platform.k0 */
/* loaded from: classes.dex */
public final class C3487k0 implements InterfaceC3469g2, InterfaceC84103o0 {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final View view;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final C21176s0 textInputService;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC84103o0 coroutineScope;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final AtomicReference methodSessionMutex = C3273j.m13886a();

    /* compiled from: AndroidPlatformTextInputSession.android.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "androidx.compose.ui.platform.AndroidPlatformTextInputSession", m123675f = "AndroidPlatformTextInputSession.android.kt", m123676l = {73}, m123677m = "startInputMethod")
    /* renamed from: androidx.compose.ui.platform.k0$a */
    public static final class a extends ContinuationImpl {

        /* renamed from: d */
        public /* synthetic */ Object f19588d;

        /* renamed from: f */
        public int f19590f;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f19588d = obj;
            this.f19590f |= Integer.MIN_VALUE;
            return C3487k0.this.mo15039a(null, this);
        }
    }

    /* compiled from: AndroidPlatformTextInputSession.android.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lxv3/o0;", "it", "Landroidx/compose/ui/platform/o1;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lxv3/o0;)Landroidx/compose/ui/platform/o1;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.ui.platform.k0$b */
    public static final class b extends Lambda implements Function1<InterfaceC84103o0, C3508o1> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC3449c2 f19591d;

        /* renamed from: e */
        public final /* synthetic */ C3487k0 f19592e;

        /* compiled from: AndroidPlatformTextInputSession.android.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: androidx.compose.ui.platform.k0$b$a */
        public static final class a extends Lambda implements Function0<Unit> {

            /* renamed from: d */
            public final /* synthetic */ C3487k0 f19593d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C3487k0 c3487k0) {
                super(0);
                this.f19593d = c3487k0;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                C84107p0.m264717d(this.f19593d.coroutineScope, null, 1, null);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC3449c2 interfaceC3449c2, C3487k0 c3487k0) {
            super(1);
            this.f19591d = interfaceC3449c2;
            this.f19592e = c3487k0;
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C3508o1 invoke(@NotNull InterfaceC84103o0 interfaceC84103o0) {
            return new C3508o1(this.f19591d, new a(this.f19592e));
        }
    }

    /* compiled from: AndroidPlatformTextInputSession.android.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/ui/platform/o1;", "methodSession", "", "<anonymous>", "(Landroidx/compose/ui/platform/o1;)Ljava/lang/Void;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.ui.platform.AndroidPlatformTextInputSession$startInputMethod$3", m123675f = "AndroidPlatformTextInputSession.android.kt", m123676l = {185}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: androidx.compose.ui.platform.k0$c */
    public static final class c extends SuspendLambda implements Function2<C3508o1, Continuation<?>, Object> {

        /* renamed from: d */
        public Object f19594d;

        /* renamed from: e */
        public int f19595e;

        /* renamed from: f */
        public /* synthetic */ Object f19596f;

        /* compiled from: AndroidPlatformTextInputSession.android.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, m122960d2 = {"<anonymous>", "", "it", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: androidx.compose.ui.platform.k0$c$a */
        public static final class a extends Lambda implements Function1<Throwable, Unit> {

            /* renamed from: d */
            public final /* synthetic */ C3508o1 f19598d;

            /* renamed from: e */
            public final /* synthetic */ C3487k0 f19599e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C3508o1 c3508o1, C3487k0 c3487k0) {
                super(1);
                this.f19598d = c3508o1;
                this.f19599e = c3487k0;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th4) {
                invoke2(th4);
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th4) {
                this.f19598d.m15181d();
                this.f19599e.textInputService.m62178f();
            }
        }

        public c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            c cVar = C3487k0.this.new c(continuation);
            cVar.f19596f = obj;
            return cVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f19595e;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C3508o1 c3508o1 = (C3508o1) this.f19596f;
                C3487k0 c3487k0 = C3487k0.this;
                this.f19596f = c3508o1;
                this.f19594d = c3487k0;
                this.f19595e = 1;
                C84106p c84106p = new C84106p(IntrinsicsKt__IntrinsicsJvmKt.m123666d(this), 1);
                c84106p.m264689B();
                c3487k0.textInputService.m62177e();
                c84106p.mo106807O(new a(c3508o1, c3487k0));
                Object objM264711u = c84106p.m264711u();
                if (objM264711u == C23268a.m68194g()) {
                    DebugProbesKt.c(this);
                }
                if (objM264711u == objM68194g) {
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

        @Override // kotlin.jvm.functions.Function2
        /* renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@NotNull C3508o1 c3508o1, Continuation<?> continuation) {
            return ((c) create(c3508o1, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public C3487k0(@NotNull View view, @NotNull C21176s0 c21176s0, @NotNull InterfaceC84103o0 interfaceC84103o0) {
        this.view = view;
        this.textInputService = c21176s0;
        this.coroutineScope = interfaceC84103o0;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // androidx.compose.p019ui.platform.InterfaceC3464f2
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object mo15039a(@org.jetbrains.annotations.NotNull androidx.compose.p019ui.platform.InterfaceC3449c2 r6, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<?> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof androidx.compose.p019ui.platform.C3487k0.a
            if (r0 == 0) goto L13
            r0 = r7
            androidx.compose.ui.platform.k0$a r0 = (androidx.compose.p019ui.platform.C3487k0.a) r0
            int r1 = r0.f19590f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f19590f = r1
            goto L18
        L13:
            androidx.compose.ui.platform.k0$a r0 = new androidx.compose.ui.platform.k0$a
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f19588d
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f19590f
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 == r3) goto L2d
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L2d:
            kotlin.ResultKt.m122984b(r7)
            goto L4a
        L31:
            kotlin.ResultKt.m122984b(r7)
            java.util.concurrent.atomic.AtomicReference r7 = r5.methodSessionMutex
            androidx.compose.ui.platform.k0$b r2 = new androidx.compose.ui.platform.k0$b
            r2.<init>(r6, r5)
            androidx.compose.ui.platform.k0$c r6 = new androidx.compose.ui.platform.k0$c
            r4 = 0
            r6.<init>(r4)
            r0.f19590f = r3
            java.lang.Object r5 = androidx.compose.p019ui.C3273j.m13889d(r7, r2, r6, r0)
            if (r5 != r1) goto L4a
            return r1
        L4a:
            kotlin.KotlinNothingValueException r5 = new kotlin.KotlinNothingValueException
            r5.<init>()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.p019ui.platform.C3487k0.mo15039a(androidx.compose.ui.platform.c2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: d */
    public final InputConnection m15104d(@NotNull EditorInfo outAttrs) {
        C3508o1 c3508o1 = (C3508o1) C3273j.m13888c(this.methodSessionMutex);
        if (c3508o1 != null) {
            return c3508o1.m15180c(outAttrs);
        }
        return null;
    }

    /* renamed from: e */
    public final boolean m15105e() {
        C3508o1 c3508o1 = (C3508o1) C3273j.m13888c(this.methodSessionMutex);
        return c3508o1 != null && c3508o1.m15182e();
    }

    @Override // xv3.InterfaceC84103o0
    @NotNull
    public CoroutineContext getCoroutineContext() {
        return this.coroutineScope.getCoroutineContext();
    }

    @Override // androidx.compose.p019ui.platform.InterfaceC3464f2
    @NotNull
    public View getView() {
        return this.view;
    }
}
