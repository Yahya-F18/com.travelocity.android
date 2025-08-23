package androidx.view;

import androidx.view.AbstractC4126q;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import du3.C23268a;
import iw3.InterfaceC35699a;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import xv3.AbstractC84089k2;
import xv3.C84060e1;
import xv3.C84078i;
import xv3.C84086k;
import xv3.C84107p0;
import xv3.InterfaceC84046b2;
import xv3.InterfaceC84098n;
import xv3.InterfaceC84103o0;

/* compiled from: RepeatOnLifecycle.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aE\u0010\n\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012'\u0010\t\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0003¢\u0006\u0002\b\bH\u0086@¢\u0006\u0004\b\n\u0010\u000b\u001aE\u0010\r\u001a\u00020\u0006*\u00020\f2\u0006\u0010\u0002\u001a\u00020\u00012'\u0010\t\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0003¢\u0006\u0002\b\bH\u0086@¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Landroidx/lifecycle/q;", "Landroidx/lifecycle/q$b;", "state", "Lkotlin/Function2;", "Lxv3/o0;", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "block", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/lifecycle/q;Landroidx/lifecycle/q$b;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/lifecycle/x;", "b", "(Landroidx/lifecycle/x;Landroidx/lifecycle/q$b;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "lifecycle-runtime_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.lifecycle.p0 */
/* loaded from: classes.dex */
public final class C4124p0 {

    /* compiled from: RepeatOnLifecycle.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3", m123675f = "RepeatOnLifecycle.kt", m123676l = {84}, m123677m = "invokeSuspend")
    /* renamed from: androidx.lifecycle.p0$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f22583d;

        /* renamed from: e */
        public /* synthetic */ Object f22584e;

        /* renamed from: f */
        public final /* synthetic */ AbstractC4126q f22585f;

        /* renamed from: g */
        public final /* synthetic */ AbstractC4126q.b f22586g;

        /* renamed from: h */
        public final /* synthetic */ Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> f22587h;

        /* compiled from: RepeatOnLifecycle.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        @DebugMetadata(m123674c = "androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1", m123675f = "RepeatOnLifecycle.kt", m123676l = {166}, m123677m = "invokeSuspend")
        @SourceDebugExtension
        /* renamed from: androidx.lifecycle.p0$a$a, reason: collision with other inner class name */
        public static final class C89258a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public Object f22588d;

            /* renamed from: e */
            public Object f22589e;

            /* renamed from: f */
            public Object f22590f;

            /* renamed from: g */
            public Object f22591g;

            /* renamed from: h */
            public Object f22592h;

            /* renamed from: i */
            public Object f22593i;

            /* renamed from: j */
            public int f22594j;

            /* renamed from: k */
            public final /* synthetic */ AbstractC4126q f22595k;

            /* renamed from: l */
            public final /* synthetic */ AbstractC4126q.b f22596l;

            /* renamed from: m */
            public final /* synthetic */ InterfaceC84103o0 f22597m;

            /* renamed from: n */
            public final /* synthetic */ Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> f22598n;

            /* compiled from: RepeatOnLifecycle.kt */
            @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"Landroidx/lifecycle/x;", "<anonymous parameter 0>", "Landroidx/lifecycle/q$a;", "event", "", "onStateChanged", "(Landroidx/lifecycle/x;Landroidx/lifecycle/q$a;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
            /* renamed from: androidx.lifecycle.p0$a$a$a, reason: collision with other inner class name */
            public static final class C89259a implements InterfaceC4139u {

                /* renamed from: d */
                public final /* synthetic */ AbstractC4126q.a f22599d;

                /* renamed from: e */
                public final /* synthetic */ Ref.ObjectRef<InterfaceC84046b2> f22600e;

                /* renamed from: f */
                public final /* synthetic */ InterfaceC84103o0 f22601f;

                /* renamed from: g */
                public final /* synthetic */ AbstractC4126q.a f22602g;

                /* renamed from: h */
                public final /* synthetic */ InterfaceC84098n<Unit> f22603h;

                /* renamed from: i */
                public final /* synthetic */ InterfaceC35699a f22604i;

                /* renamed from: j */
                public final /* synthetic */ Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> f22605j;

                /* compiled from: RepeatOnLifecycle.kt */
                @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
                @DebugMetadata(m123674c = "androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1", m123675f = "RepeatOnLifecycle.kt", m123676l = {171, 110}, m123677m = "invokeSuspend")
                @SourceDebugExtension
                /* renamed from: androidx.lifecycle.p0$a$a$a$a, reason: collision with other inner class name */
                public static final class C89260a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

                    /* renamed from: d */
                    public Object f22606d;

                    /* renamed from: e */
                    public Object f22607e;

                    /* renamed from: f */
                    public int f22608f;

                    /* renamed from: g */
                    public final /* synthetic */ InterfaceC35699a f22609g;

                    /* renamed from: h */
                    public final /* synthetic */ Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> f22610h;

                    /* compiled from: RepeatOnLifecycle.kt */
                    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
                    @DebugMetadata(m123674c = "androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1$1$1", m123675f = "RepeatOnLifecycle.kt", m123676l = {OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_NEW_GROUP_ADDED}, m123677m = "invokeSuspend")
                    /* renamed from: androidx.lifecycle.p0$a$a$a$a$a, reason: collision with other inner class name */
                    public static final class C89261a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

                        /* renamed from: d */
                        public int f22611d;

                        /* renamed from: e */
                        public /* synthetic */ Object f22612e;

                        /* renamed from: f */
                        public final /* synthetic */ Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> f22613f;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        public C89261a(Function2<? super InterfaceC84103o0, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super C89261a> continuation) {
                            super(2, continuation);
                            this.f22613f = function2;
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        @NotNull
                        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                            C89261a c89261a = new C89261a(this.f22613f, continuation);
                            c89261a.f22612e = obj;
                            return c89261a;
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(@NotNull Object obj) {
                            Object objM68194g = C23268a.m68194g();
                            int i14 = this.f22611d;
                            if (i14 == 0) {
                                ResultKt.m122984b(obj);
                                InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f22612e;
                                Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> function2 = this.f22613f;
                                this.f22611d = 1;
                                if (function2.invoke(interfaceC84103o0, this) == objM68194g) {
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
                        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                            return ((C89261a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    public C89260a(InterfaceC35699a interfaceC35699a, Function2<? super InterfaceC84103o0, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super C89260a> continuation) {
                        super(2, continuation);
                        this.f22609g = interfaceC35699a;
                        this.f22610h = function2;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    @NotNull
                    public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                        return new C89260a(this.f22609g, this.f22610h, continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
                        InterfaceC35699a interfaceC35699a;
                        Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> function2;
                        Throwable th4;
                        InterfaceC35699a interfaceC35699a2;
                        Object objM68194g = C23268a.m68194g();
                        int i14 = this.f22608f;
                        try {
                            if (i14 == 0) {
                                ResultKt.m122984b(obj);
                                interfaceC35699a = this.f22609g;
                                function2 = this.f22610h;
                                this.f22606d = interfaceC35699a;
                                this.f22607e = function2;
                                this.f22608f = 1;
                                if (interfaceC35699a.mo106785d(null, this) != objM68194g) {
                                }
                                return objM68194g;
                            }
                            if (i14 != 1) {
                                if (i14 != 2) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                interfaceC35699a2 = (InterfaceC35699a) this.f22606d;
                                try {
                                    ResultKt.m122984b(obj);
                                    Unit unit = Unit.f159932a;
                                    interfaceC35699a2.mo106786e(null);
                                    return Unit.f159932a;
                                } catch (Throwable th5) {
                                    th4 = th5;
                                    interfaceC35699a2.mo106786e(null);
                                    throw th4;
                                }
                            }
                            function2 = (Function2) this.f22607e;
                            InterfaceC35699a interfaceC35699a3 = (InterfaceC35699a) this.f22606d;
                            ResultKt.m122984b(obj);
                            interfaceC35699a = interfaceC35699a3;
                            C89261a c89261a = new C89261a(function2, null);
                            this.f22606d = interfaceC35699a;
                            this.f22607e = null;
                            this.f22608f = 2;
                            if (C84107p0.m264718e(c89261a, this) != objM68194g) {
                                interfaceC35699a2 = interfaceC35699a;
                                Unit unit2 = Unit.f159932a;
                                interfaceC35699a2.mo106786e(null);
                                return Unit.f159932a;
                            }
                            return objM68194g;
                        } catch (Throwable th6) {
                            InterfaceC35699a interfaceC35699a4 = interfaceC35699a;
                            th4 = th6;
                            interfaceC35699a2 = interfaceC35699a4;
                            interfaceC35699a2.mo106786e(null);
                            throw th4;
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                        return ((C89260a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                public C89259a(AbstractC4126q.a aVar, Ref.ObjectRef<InterfaceC84046b2> objectRef, InterfaceC84103o0 interfaceC84103o0, AbstractC4126q.a aVar2, InterfaceC84098n<? super Unit> interfaceC84098n, InterfaceC35699a interfaceC35699a, Function2<? super InterfaceC84103o0, ? super Continuation<? super Unit>, ? extends Object> function2) {
                    this.f22599d = aVar;
                    this.f22600e = objectRef;
                    this.f22601f = interfaceC84103o0;
                    this.f22602g = aVar2;
                    this.f22603h = interfaceC84098n;
                    this.f22604i = interfaceC35699a;
                    this.f22605j = function2;
                }

                /* JADX WARN: Type inference failed for: r7v3, types: [T, xv3.b2] */
                @Override // androidx.view.InterfaceC4139u
                public final void onStateChanged(@NotNull InterfaceC4149x interfaceC4149x, @NotNull AbstractC4126q.a event) {
                    Intrinsics.checkNotNullParameter(interfaceC4149x, "<anonymous parameter 0>");
                    Intrinsics.checkNotNullParameter(event, "event");
                    if (event == this.f22599d) {
                        this.f22600e.f160328d = C84086k.m264625d(this.f22601f, null, null, new C89260a(this.f22604i, this.f22605j, null), 3, null);
                        return;
                    }
                    if (event == this.f22602g) {
                        InterfaceC84046b2 interfaceC84046b2 = this.f22600e.f160328d;
                        if (interfaceC84046b2 != null) {
                            InterfaceC84046b2.a.m264439a(interfaceC84046b2, null, 1, null);
                        }
                        this.f22600e.f160328d = null;
                    }
                    if (event == AbstractC4126q.a.ON_DESTROY) {
                        InterfaceC84098n<Unit> interfaceC84098n = this.f22603h;
                        Result.Companion companion = Result.INSTANCE;
                        interfaceC84098n.resumeWith(Result.m122974b(Unit.f159932a));
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C89258a(AbstractC4126q abstractC4126q, AbstractC4126q.b bVar, InterfaceC84103o0 interfaceC84103o0, Function2<? super InterfaceC84103o0, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super C89258a> continuation) {
                super(2, continuation);
                this.f22595k = abstractC4126q;
                this.f22596l = bVar;
                this.f22597m = interfaceC84103o0;
                this.f22598n = function2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                return new C89258a(this.f22595k, this.f22596l, this.f22597m, this.f22598n, continuation);
            }

            /* JADX WARN: Removed duplicated region for block: B:28:0x00af  */
            /* JADX WARN: Removed duplicated region for block: B:31:0x00b8  */
            /* JADX WARN: Removed duplicated region for block: B:36:0x00c6  */
            /* JADX WARN: Removed duplicated region for block: B:39:0x00cf  */
            /* JADX WARN: Removed duplicated region for block: B:45:? A[SYNTHETIC] */
            /* JADX WARN: Type inference failed for: r4v3, types: [T, androidx.lifecycle.p0$a$a$a, java.lang.Object] */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r14) throws java.lang.Throwable {
                /*
                    r13 = this;
                    java.lang.Object r0 = du3.C23268a.m68194g()
                    int r1 = r13.f22594j
                    r2 = 0
                    r3 = 1
                    if (r1 == 0) goto L37
                    if (r1 != r3) goto L2f
                    java.lang.Object r0 = r13.f22593i
                    kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
                    java.lang.Object r0 = r13.f22592h
                    xv3.o0 r0 = (xv3.InterfaceC84103o0) r0
                    java.lang.Object r0 = r13.f22591g
                    androidx.lifecycle.q r0 = (androidx.view.AbstractC4126q) r0
                    java.lang.Object r0 = r13.f22590f
                    androidx.lifecycle.q$b r0 = (androidx.view.AbstractC4126q.b) r0
                    java.lang.Object r0 = r13.f22589e
                    r1 = r0
                    kotlin.jvm.internal.Ref$ObjectRef r1 = (kotlin.jvm.internal.Ref.ObjectRef) r1
                    java.lang.Object r0 = r13.f22588d
                    r4 = r0
                    kotlin.jvm.internal.Ref$ObjectRef r4 = (kotlin.jvm.internal.Ref.ObjectRef) r4
                    kotlin.ResultKt.m122984b(r14)     // Catch: java.lang.Throwable -> L2b
                    goto La9
                L2b:
                    r0 = move-exception
                    r14 = r0
                    goto Lc0
                L2f:
                    java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
                    java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
                    r13.<init>(r14)
                    throw r13
                L37:
                    kotlin.ResultKt.m122984b(r14)
                    androidx.lifecycle.q r14 = r13.f22595k
                    androidx.lifecycle.q$b r14 = r14.getState()
                    androidx.lifecycle.q$b r1 = androidx.view.AbstractC4126q.b.DESTROYED
                    if (r14 != r1) goto L47
                    kotlin.Unit r13 = kotlin.Unit.f159932a
                    return r13
                L47:
                    kotlin.jvm.internal.Ref$ObjectRef r6 = new kotlin.jvm.internal.Ref$ObjectRef
                    r6.<init>()
                    kotlin.jvm.internal.Ref$ObjectRef r1 = new kotlin.jvm.internal.Ref$ObjectRef
                    r1.<init>()
                    androidx.lifecycle.q$b r14 = r13.f22596l     // Catch: java.lang.Throwable -> La1
                    androidx.lifecycle.q r12 = r13.f22595k     // Catch: java.lang.Throwable -> La1
                    xv3.o0 r7 = r13.f22597m     // Catch: java.lang.Throwable -> La1
                    kotlin.jvm.functions.Function2<xv3.o0, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r11 = r13.f22598n     // Catch: java.lang.Throwable -> La1
                    r13.f22588d = r6     // Catch: java.lang.Throwable -> La1
                    r13.f22589e = r1     // Catch: java.lang.Throwable -> La1
                    r13.f22590f = r14     // Catch: java.lang.Throwable -> La1
                    r13.f22591g = r12     // Catch: java.lang.Throwable -> La1
                    r13.f22592h = r7     // Catch: java.lang.Throwable -> La1
                    r13.f22593i = r11     // Catch: java.lang.Throwable -> La1
                    r13.f22594j = r3     // Catch: java.lang.Throwable -> La1
                    xv3.p r9 = new xv3.p     // Catch: java.lang.Throwable -> La1
                    kotlin.coroutines.Continuation r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.m123666d(r13)     // Catch: java.lang.Throwable -> La1
                    r9.<init>(r4, r3)     // Catch: java.lang.Throwable -> La1
                    r9.m264689B()     // Catch: java.lang.Throwable -> La1
                    androidx.lifecycle.q$a$a r4 = androidx.view.AbstractC4126q.a.INSTANCE     // Catch: java.lang.Throwable -> La1
                    androidx.lifecycle.q$a r5 = r4.m18753c(r14)     // Catch: java.lang.Throwable -> La1
                    androidx.lifecycle.q$a r8 = r4.m18751a(r14)     // Catch: java.lang.Throwable -> La1
                    r14 = 0
                    iw3.a r10 = iw3.C35705g.m106817b(r14, r3, r2)     // Catch: java.lang.Throwable -> La1
                    androidx.lifecycle.p0$a$a$a r4 = new androidx.lifecycle.p0$a$a$a     // Catch: java.lang.Throwable -> La1
                    r4.<init>(r5, r6, r7, r8, r9, r10, r11)     // Catch: java.lang.Throwable -> La1
                    r1.f160328d = r4     // Catch: java.lang.Throwable -> La1
                    java.lang.String r14 = "null cannot be cast to non-null type androidx.lifecycle.LifecycleEventObserver"
                    kotlin.jvm.internal.Intrinsics.m123813h(r4, r14)     // Catch: java.lang.Throwable -> La1
                    androidx.lifecycle.u r4 = (androidx.view.InterfaceC4139u) r4     // Catch: java.lang.Throwable -> La1
                    r12.mo18743a(r4)     // Catch: java.lang.Throwable -> La1
                    java.lang.Object r14 = r9.m264711u()     // Catch: java.lang.Throwable -> La1
                    java.lang.Object r4 = du3.C23268a.m68194g()     // Catch: java.lang.Throwable -> La1
                    if (r14 != r4) goto La5
                    kotlin.coroutines.jvm.internal.DebugProbesKt.c(r13)     // Catch: java.lang.Throwable -> La1
                    goto La5
                La1:
                    r0 = move-exception
                    r14 = r0
                    r4 = r6
                    goto Lc0
                La5:
                    if (r14 != r0) goto La8
                    return r0
                La8:
                    r4 = r6
                La9:
                    T r14 = r4.f160328d
                    xv3.b2 r14 = (xv3.InterfaceC84046b2) r14
                    if (r14 == 0) goto Lb2
                    xv3.InterfaceC84046b2.a.m264439a(r14, r2, r3, r2)
                Lb2:
                    T r14 = r1.f160328d
                    androidx.lifecycle.u r14 = (androidx.view.InterfaceC4139u) r14
                    if (r14 == 0) goto Lbd
                    androidx.lifecycle.q r13 = r13.f22595k
                    r13.mo18746d(r14)
                Lbd:
                    kotlin.Unit r13 = kotlin.Unit.f159932a
                    return r13
                Lc0:
                    T r0 = r4.f160328d
                    xv3.b2 r0 = (xv3.InterfaceC84046b2) r0
                    if (r0 == 0) goto Lc9
                    xv3.InterfaceC84046b2.a.m264439a(r0, r2, r3, r2)
                Lc9:
                    T r0 = r1.f160328d
                    androidx.lifecycle.u r0 = (androidx.view.InterfaceC4139u) r0
                    if (r0 == 0) goto Ld4
                    androidx.lifecycle.q r13 = r13.f22595k
                    r13.mo18746d(r0)
                Ld4:
                    throw r14
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.view.C4124p0.a.C89258a.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((C89258a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(AbstractC4126q abstractC4126q, AbstractC4126q.b bVar, Function2<? super InterfaceC84103o0, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f22585f = abstractC4126q;
            this.f22586g = bVar;
            this.f22587h = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            a aVar = new a(this.f22585f, this.f22586g, this.f22587h, continuation);
            aVar.f22584e = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f22583d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f22584e;
                AbstractC84089k2 abstractC84089k2Mo264643E0 = C84060e1.m264496c().mo270681K0();
                C89258a c89258a = new C89258a(this.f22585f, this.f22586g, interfaceC84103o0, this.f22587h, null);
                this.f22583d = 1;
                if (C84078i.m264606g(abstractC84089k2Mo264643E0, c89258a, this) == objM68194g) {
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
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: a */
    public static final Object m18741a(@NotNull AbstractC4126q abstractC4126q, @NotNull AbstractC4126q.b bVar, @NotNull Function2<? super InterfaceC84103o0, ? super Continuation<? super Unit>, ? extends Object> function2, @NotNull Continuation<? super Unit> continuation) {
        if (bVar == AbstractC4126q.b.INITIALIZED) {
            throw new IllegalArgumentException("repeatOnLifecycle cannot start work with the INITIALIZED lifecycle state.");
        }
        if (abstractC4126q.getState() == AbstractC4126q.b.DESTROYED) {
            return Unit.f159932a;
        }
        Object objM264718e = C84107p0.m264718e(new a(abstractC4126q, bVar, function2, null), continuation);
        return objM264718e == C23268a.m68194g() ? objM264718e : Unit.f159932a;
    }

    /* renamed from: b */
    public static final Object m18742b(@NotNull InterfaceC4149x interfaceC4149x, @NotNull AbstractC4126q.b bVar, @NotNull Function2<? super InterfaceC84103o0, ? super Continuation<? super Unit>, ? extends Object> function2, @NotNull Continuation<? super Unit> continuation) {
        Object objM18741a = m18741a(interfaceC4149x.getLifecycle(), bVar, function2, continuation);
        return objM18741a == C23268a.m68194g() ? objM18741a : Unit.f159932a;
    }
}
