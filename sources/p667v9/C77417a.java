package p667v9;

import android.content.Context;
import android.content.ContextWrapper;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.C1525t;
import androidx.view.ComponentActivity;
import androidx.view.InterfaceC1528w;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import kotlin.AbstractC53500u1;
import kotlin.C53423d0;
import kotlin.C53482q;
import kotlin.C53504v1;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53418c0;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import xv3.InterfaceC84103o0;

/* compiled from: BackButtonHandler.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a'\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001d\u0010\u0007\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0001¢\u0006\u0004\b\u0007\u0010\b\"\u001c\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u000b¨\u0006\r"}, m122960d2 = {"", "enabled", "Lkotlin/Function0;", "", "onBackPressed", "b", "(ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Ln0/u1;", "Landroidx/activity/w;", "Ln0/u1;", "LocalBackPressedDispatcher", "showkase_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: v9.a */
/* loaded from: classes12.dex */
public final class C77417a {

    /* renamed from: a */
    @NotNull
    public static final AbstractC53500u1<InterfaceC1528w> f314532a = C53482q.m167590f(c.f314538d);

    /* compiled from: BackButtonHandler.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: v9.a$a */
    public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function0<Unit> f314533d;

        /* renamed from: e */
        public final /* synthetic */ int f314534e;

        /* compiled from: BackButtonHandler.kt */
        @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: v9.a$a$a, reason: collision with other inner class name */
        public static final class C90221a extends Lambda implements Function0<Unit> {

            /* renamed from: d */
            public final /* synthetic */ Function0<Unit> f314535d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C90221a(Function0<Unit> function0) {
                super(0);
                this.f314535d = function0;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.f314535d.invoke();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Function0<Unit> function0, int i14) {
            super(2);
            this.f314533d = function0;
            this.f314534e = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 11) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-955225945, i14, -1, "com.airbnb.android.showkase.ui.BackButtonHandler.<anonymous> (BackButtonHandler.kt:66)");
            }
            Function0<Unit> function0 = this.f314533d;
            interfaceC3048a.mo12197N(1157296644);
            boolean zMo12268t = interfaceC3048a.mo12268t(function0);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new C90221a(function0);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12221Z();
            C77417a.m242867b(false, (Function0) objMo12199O, interfaceC3048a, 0, 1);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: BackButtonHandler.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: v9.a$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function0<Unit> f314536d;

        /* renamed from: e */
        public final /* synthetic */ int f314537e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Function0<Unit> function0, int i14) {
            super(2);
            this.f314536d = function0;
            this.f314537e = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C77417a.m242866a(this.f314536d, interfaceC3048a, C53512x1.m167679a(this.f314537e | 1));
        }
    }

    /* compiled from: BackButtonHandler.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/activity/w;", "g", "()Landroidx/activity/w;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: v9.a$c */
    public static final class c extends Lambda implements Function0<InterfaceC1528w> {

        /* renamed from: d */
        public static final c f314538d = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final InterfaceC1528w invoke() {
            return null;
        }
    }

    /* compiled from: BackButtonHandler.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: v9.a$d */
    public static final class d extends Lambda implements Function1<C53423d0, InterfaceC53418c0> {

        /* renamed from: d */
        public final /* synthetic */ C1525t f314539d;

        /* renamed from: e */
        public final /* synthetic */ C77420d f314540e;

        /* compiled from: Effects.kt */
        @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"v9/a$d$a", "Ln0/c0;", "", "dispose", "()V", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: v9.a$d$a */
        public static final class a implements InterfaceC53418c0 {

            /* renamed from: a */
            public final /* synthetic */ C77420d f314541a;

            public a(C77420d c77420d) {
                this.f314541a = c77420d;
            }

            @Override // kotlin.InterfaceC53418c0
            public void dispose() {
                this.f314541a.remove();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(C1525t c1525t, C77420d c77420d) {
            super(1);
            this.f314539d = c1525t;
            this.f314540e = c77420d;
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC53418c0 invoke(@NotNull C53423d0 DisposableEffect) {
            Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
            this.f314539d.m4804h(this.f314540e);
            return new a(this.f314540e);
        }
    }

    /* compiled from: BackButtonHandler.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.airbnb.android.showkase.ui.BackButtonHandlerKt$handler$2", m123675f = "BackButtonHandler.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: v9.a$e */
    public static final class e extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f314542d;

        /* renamed from: e */
        public final /* synthetic */ C77420d f314543e;

        /* renamed from: f */
        public final /* synthetic */ boolean f314544f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(C77420d c77420d, boolean z14, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f314543e = c77420d;
            this.f314544f = z14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return new e(this.f314543e, this.f314544f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            C23268a.m68194g();
            if (this.f314542d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f314543e.setEnabled(this.f314544f);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((e) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: BackButtonHandler.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.airbnb.android.showkase.ui.BackButtonHandlerKt$handler$3", m123675f = "BackButtonHandler.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: v9.a$f */
    public static final class f extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f314545d;

        /* renamed from: e */
        public final /* synthetic */ C77420d f314546e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f314547f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(C77420d c77420d, Function0<Unit> function0, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f314546e = c77420d;
            this.f314547f = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return new f(this.f314546e, this.f314547f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            C23268a.m68194g();
            if (this.f314545d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f314546e.m242877b(this.f314547f);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((f) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: BackButtonHandler.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: v9.a$g */
    public static final class g extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f314548d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f314549e;

        /* renamed from: f */
        public final /* synthetic */ int f314550f;

        /* renamed from: g */
        public final /* synthetic */ int f314551g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(boolean z14, Function0<Unit> function0, int i14, int i15) {
            super(2);
            this.f314548d = z14;
            this.f314549e = function0;
            this.f314550f = i14;
            this.f314551g = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C77417a.m242867b(this.f314548d, this.f314549e, interfaceC3048a, C53512x1.m167679a(this.f314550f | 1), this.f314551g);
        }
    }

    /* compiled from: BackButtonHandler.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: v9.a$h */
    public static final class h extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f314552d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f314553e;

        /* renamed from: f */
        public final /* synthetic */ int f314554f;

        /* renamed from: g */
        public final /* synthetic */ int f314555g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(boolean z14, Function0<Unit> function0, int i14, int i15) {
            super(2);
            this.f314552d = z14;
            this.f314553e = function0;
            this.f314554f = i14;
            this.f314555g = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C77417a.m242867b(this.f314552d, this.f314553e, interfaceC3048a, C53512x1.m167679a(this.f314554f | 1), this.f314555g);
        }
    }

    /* renamed from: a */
    public static final void m242866a(@NotNull Function0<Unit> onBackPressed, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(onBackPressed, "onBackPressed");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1799539737);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(onBackPressed) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 11) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1799539737, i15, -1, "com.airbnb.android.showkase.ui.BackButtonHandler (BackButtonHandler.kt:49)");
            }
            Context baseContext = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            while ((baseContext instanceof ContextWrapper) && !(baseContext instanceof InterfaceC1528w)) {
                baseContext = ((ContextWrapper) baseContext).getBaseContext();
                Intrinsics.checkNotNullExpressionValue(baseContext, "context.baseContext");
            }
            AbstractC53500u1<InterfaceC1528w> abstractC53500u1 = f314532a;
            Intrinsics.m123813h(baseContext, "null cannot be cast to non-null type androidx.activity.ComponentActivity");
            C53482q.m167586b(new C53504v1[]{abstractC53500u1.m167645d((ComponentActivity) baseContext)}, C76975c.m241305b(interfaceC3048aMo12172C, -955225945, true, new a(onBackPressed, i15)), interfaceC3048aMo12172C, 56);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F == null) {
            return;
        }
        interfaceC53450i2Mo12181F.mo12535a(new b(onBackPressed, i14));
    }

    /* renamed from: b */
    public static final void m242867b(boolean z14, @NotNull Function0<Unit> onBackPressed, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        int i16;
        Intrinsics.checkNotNullParameter(onBackPressed, "onBackPressed");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-876255588);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 14) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12274v(z14) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 112) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onBackPressed) ? 32 : 16;
        }
        if ((i16 & 91) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                z14 = true;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-876255588, i16, -1, "com.airbnb.android.showkase.ui.handler (BackButtonHandler.kt:29)");
            }
            InterfaceC1528w interfaceC1528w = (InterfaceC1528w) interfaceC3048aMo12172C.mo12231e(f314532a);
            if (interfaceC1528w == null) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F == null) {
                    return;
                }
                interfaceC53450i2Mo12181F.mo12535a(new h(z14, onBackPressed, i14, i15));
                return;
            }
            C1525t onBackPressedDispatcher = interfaceC1528w.getOnBackPressedDispatcher();
            interfaceC3048aMo12172C.mo12197N(-492369756);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new C77420d(z14);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12221Z();
            C77420d c77420d = (C77420d) objMo12199O;
            C90423g0.m167423c(onBackPressedDispatcher, new d(onBackPressedDispatcher, c77420d), interfaceC3048aMo12172C, 8);
            C90423g0.m167427g(Boolean.valueOf(z14), new e(c77420d, z14, null), interfaceC3048aMo12172C, (i16 & 14) | 64);
            C90423g0.m167427g(onBackPressed, new f(c77420d, onBackPressed, null), interfaceC3048aMo12172C, ((i16 >> 3) & 14) | 64);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 == null) {
            return;
        }
        interfaceC53450i2Mo12181F2.mo12535a(new g(z14, onBackPressed, i14, i15));
    }
}
