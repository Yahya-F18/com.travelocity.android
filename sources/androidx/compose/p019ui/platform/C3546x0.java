package androidx.compose.p019ui.platform;

import android.view.View;
import androidx.compose.p019ui.C3273j;
import aw3.C5608k;
import aw3.InterfaceC5604i;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import du3.C23268a;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.C53493s2;
import kotlin.InterfaceC53449i1;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import xv3.InterfaceC84103o0;

/* compiled from: PlatformTextInputModifierNode.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\b\u0003\u0018\u00002\u00020\u0001JA\u0010\n\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022'\u0010\t\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0004¢\u0006\u0002\b\bH\u0086@¢\u0006\u0004\b\n\u0010\u000bR\u0016\u0010\u000e\u001a\u0004\u0018\u00010\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR+\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Landroidx/compose/ui/platform/x0;", "", "Landroidx/compose/ui/node/m;", "owner", "Lkotlin/Function2;", "Landroidx/compose/ui/platform/g2;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "session", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/node/m;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/compose/ui/platform/x0;", LocalState.JSON_PROPERTY_PARENT, "Landroidx/compose/ui/platform/b2;", "<set-?>", "b", "Ln0/i1;", "()Landroidx/compose/ui/platform/b2;", "setInterceptor", "(Landroidx/compose/ui/platform/b2;)V", "interceptor", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.ui.platform.x0 */
/* loaded from: classes.dex */
public final class C3546x0 {

    /* renamed from: a, reason: from kotlin metadata */
    public final C3546x0 parent;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 interceptor;

    /* compiled from: PlatformTextInputModifierNode.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "androidx.compose.ui.platform.ChainedPlatformTextInputInterceptor", m123675f = "PlatformTextInputModifierNode.kt", m123676l = {229}, m123677m = "textInputSession")
    /* renamed from: androidx.compose.ui.platform.x0$a */
    public static final class a extends ContinuationImpl {

        /* renamed from: d */
        public /* synthetic */ Object f19840d;

        /* renamed from: f */
        public int f19842f;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f19840d = obj;
            this.f19842f |= Integer.MIN_VALUE;
            return C3546x0.this.m15350c(null, null, this);
        }
    }

    /* renamed from: b */
    public final InterfaceC3444b2 m15349b() {
        return (InterfaceC3444b2) this.interceptor.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m15350c(@org.jetbrains.annotations.NotNull androidx.compose.p019ui.node.InterfaceC3387m r6, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function2<? super androidx.compose.p019ui.platform.InterfaceC3469g2, ? super kotlin.coroutines.Continuation<?>, ? extends java.lang.Object> r7, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<?> r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof androidx.compose.p019ui.platform.C3546x0.a
            if (r0 == 0) goto L13
            r0 = r8
            androidx.compose.ui.platform.x0$a r0 = (androidx.compose.p019ui.platform.C3546x0.a) r0
            int r1 = r0.f19842f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f19842f = r1
            goto L18
        L13:
            androidx.compose.ui.platform.x0$a r0 = new androidx.compose.ui.platform.x0$a
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f19840d
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f19842f
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 == r3) goto L2d
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L2d:
            kotlin.ResultKt.m122984b(r8)
            goto L45
        L31:
            kotlin.ResultKt.m122984b(r8)
            androidx.compose.ui.platform.x0 r8 = r5.parent
            androidx.compose.ui.platform.x0$b r2 = new androidx.compose.ui.platform.x0$b
            r4 = 0
            r2.<init>(r7, r5, r4)
            r0.f19842f = r3
            java.lang.Object r5 = androidx.compose.p019ui.platform.C3459e2.m14996a(r6, r8, r2, r0)
            if (r5 != r1) goto L45
            return r1
        L45:
            kotlin.KotlinNothingValueException r5 = new kotlin.KotlinNothingValueException
            r5.<init>()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.p019ui.platform.C3546x0.m15350c(androidx.compose.ui.node.m, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* compiled from: PlatformTextInputModifierNode.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/platform/g2;", "", "<anonymous>", "(Landroidx/compose/ui/platform/g2;)Ljava/lang/Void;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.ui.platform.ChainedPlatformTextInputInterceptor$textInputSession$2", m123675f = "PlatformTextInputModifierNode.kt", m123676l = {252}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.ui.platform.x0$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC3469g2, Continuation<?>, Object> {

        /* renamed from: d */
        public int f19843d;

        /* renamed from: e */
        public /* synthetic */ Object f19844e;

        /* renamed from: f */
        public final /* synthetic */ Function2<InterfaceC3469g2, Continuation<?>, Object> f19845f;

        /* renamed from: g */
        public final /* synthetic */ C3546x0 f19846g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(Function2<? super InterfaceC3469g2, ? super Continuation<?>, ? extends Object> function2, C3546x0 c3546x0, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f19845f = function2;
            this.f19846g = c3546x0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            b bVar = new b(this.f19845f, this.f19846g, continuation);
            bVar.f19844e = obj;
            return bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f19843d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                a aVar = new a((InterfaceC3469g2) this.f19844e, C3273j.m13886a(), this.f19846g);
                Function2<InterfaceC3469g2, Continuation<?>, Object> function2 = this.f19845f;
                this.f19843d = 1;
                if (function2.invoke(aVar, this) == objM68194g) {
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
        public final Object invoke(@NotNull InterfaceC3469g2 interfaceC3469g2, Continuation<?> continuation) {
            return ((b) create(interfaceC3469g2, continuation)).invokeSuspend(Unit.f159932a);
        }

        /* compiled from: PlatformTextInputModifierNode.kt */
        @Metadata(m122959d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00078\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0014\u0010\u000e\u001a\u00020\u000b8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m122960d2 = {"androidx/compose/ui/platform/x0$b$a", "Landroidx/compose/ui/platform/g2;", "Landroidx/compose/ui/platform/c2;", ReqResponseLog.KEY_REQUEST, "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/platform/c2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "Landroid/view/View;", "getView", "()Landroid/view/View;", "view", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: androidx.compose.ui.platform.x0$b$a */
        public static final class a implements InterfaceC3469g2 {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC3469g2 f19847d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC3469g2 f19848e;

            /* renamed from: f */
            public final /* synthetic */ AtomicReference f19849f;

            /* renamed from: g */
            public final /* synthetic */ C3546x0 f19850g;

            /* compiled from: PlatformTextInputModifierNode.kt */
            @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
            @DebugMetadata(m123674c = "androidx.compose.ui.platform.ChainedPlatformTextInputInterceptor$textInputSession$2$scope$1", m123675f = "PlatformTextInputModifierNode.kt", m123676l = {239}, m123677m = "startInputMethod")
            /* renamed from: androidx.compose.ui.platform.x0$b$a$a, reason: collision with other inner class name */
            public static final class C89234a extends ContinuationImpl {

                /* renamed from: d */
                public /* synthetic */ Object f19851d;

                /* renamed from: f */
                public int f19853f;

                public C89234a(Continuation<? super C89234a> continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(@NotNull Object obj) {
                    this.f19851d = obj;
                    this.f19853f |= Integer.MIN_VALUE;
                    return a.this.mo15039a(null, this);
                }
            }

            /* compiled from: PlatformTextInputModifierNode.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0001\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, m122960d2 = {"<anonymous>", "", "it", ""}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
            @DebugMetadata(m123674c = "androidx.compose.ui.platform.ChainedPlatformTextInputInterceptor$textInputSession$2$scope$1$startInputMethod$3", m123675f = "PlatformTextInputModifierNode.kt", m123676l = {244}, m123677m = "invokeSuspend")
            /* renamed from: androidx.compose.ui.platform.x0$b$a$c */
            public static final class c extends SuspendLambda implements Function2<Unit, Continuation<?>, Object> {

                /* renamed from: d */
                public int f19855d;

                /* renamed from: e */
                public final /* synthetic */ C3546x0 f19856e;

                /* renamed from: f */
                public final /* synthetic */ InterfaceC3449c2 f19857f;

                /* renamed from: g */
                public final /* synthetic */ InterfaceC3469g2 f19858g;

                /* compiled from: PlatformTextInputModifierNode.kt */
                @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/compose/ui/platform/b2;", "g", "()Landroidx/compose/ui/platform/b2;"}, m122961k = 3, m122962mv = {1, 8, 0})
                /* renamed from: androidx.compose.ui.platform.x0$b$a$c$a, reason: collision with other inner class name */
                public static final class C89236a extends Lambda implements Function0<InterfaceC3444b2> {

                    /* renamed from: d */
                    public final /* synthetic */ C3546x0 f19859d;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C89236a(C3546x0 c3546x0) {
                        super(0);
                        this.f19859d = c3546x0;
                    }

                    @Override // kotlin.jvm.functions.Function0
                    @NotNull
                    /* renamed from: g, reason: merged with bridge method [inline-methods] */
                    public final InterfaceC3444b2 invoke() {
                        return this.f19859d.m15349b();
                    }
                }

                /* compiled from: PlatformTextInputModifierNode.kt */
                @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/ui/platform/b2;", "interceptor", "", "<anonymous>", "(Landroidx/compose/ui/platform/b2;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
                @DebugMetadata(m123674c = "androidx.compose.ui.platform.ChainedPlatformTextInputInterceptor$textInputSession$2$scope$1$startInputMethod$3$2", m123675f = "PlatformTextInputModifierNode.kt", m123676l = {245}, m123677m = "invokeSuspend")
                /* renamed from: androidx.compose.ui.platform.x0$b$a$c$b, reason: collision with other inner class name */
                public static final class C89237b extends SuspendLambda implements Function2<InterfaceC3444b2, Continuation<? super Unit>, Object> {

                    /* renamed from: d */
                    public int f19860d;

                    /* renamed from: e */
                    public /* synthetic */ Object f19861e;

                    /* renamed from: f */
                    public final /* synthetic */ InterfaceC3449c2 f19862f;

                    /* renamed from: g */
                    public final /* synthetic */ InterfaceC3469g2 f19863g;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C89237b(InterfaceC3449c2 interfaceC3449c2, InterfaceC3469g2 interfaceC3469g2, Continuation<? super C89237b> continuation) {
                        super(2, continuation);
                        this.f19862f = interfaceC3449c2;
                        this.f19863g = interfaceC3469g2;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    @NotNull
                    public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                        C89237b c89237b = new C89237b(this.f19862f, this.f19863g, continuation);
                        c89237b.f19861e = obj;
                        return c89237b;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(@NotNull Object obj) {
                        Object objM68194g = C23268a.m68194g();
                        int i14 = this.f19860d;
                        if (i14 == 0) {
                            ResultKt.m122984b(obj);
                            InterfaceC3444b2 interfaceC3444b2 = (InterfaceC3444b2) this.f19861e;
                            InterfaceC3449c2 interfaceC3449c2 = this.f19862f;
                            InterfaceC3469g2 interfaceC3469g2 = this.f19863g;
                            this.f19860d = 1;
                            if (interfaceC3444b2.m14909a(interfaceC3449c2, interfaceC3469g2, this) == objM68194g) {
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
                    public final Object invoke(@NotNull InterfaceC3444b2 interfaceC3444b2, Continuation<? super Unit> continuation) {
                        return ((C89237b) create(interfaceC3444b2, continuation)).invokeSuspend(Unit.f159932a);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public c(C3546x0 c3546x0, InterfaceC3449c2 interfaceC3449c2, InterfaceC3469g2 interfaceC3469g2, Continuation<? super c> continuation) {
                    super(2, continuation);
                    this.f19856e = c3546x0;
                    this.f19857f = interfaceC3449c2;
                    this.f19858g = interfaceC3469g2;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                    return new c(this.f19856e, this.f19857f, this.f19858g, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(@NotNull Object obj) {
                    Object objM68194g = C23268a.m68194g();
                    int i14 = this.f19855d;
                    if (i14 == 0) {
                        ResultKt.m122984b(obj);
                        InterfaceC5604i interfaceC5604iM167632s = C53493s2.m167632s(new C89236a(this.f19856e));
                        C89237b c89237b = new C89237b(this.f19857f, this.f19858g, null);
                        this.f19855d = 1;
                        if (C5608k.m25696k(interfaceC5604iM167632s, c89237b, this) == objM68194g) {
                            return objM68194g;
                        }
                    } else {
                        if (i14 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.m122984b(obj);
                    }
                    throw new IllegalStateException("Interceptors flow should never terminate.");
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(@NotNull Unit unit, Continuation<?> continuation) {
                    return ((c) create(unit, continuation)).invokeSuspend(Unit.f159932a);
                }
            }

            public a(InterfaceC3469g2 interfaceC3469g2, AtomicReference atomicReference, C3546x0 c3546x0) {
                this.f19848e = interfaceC3469g2;
                this.f19849f = atomicReference;
                this.f19850g = c3546x0;
                this.f19847d = interfaceC3469g2;
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @Override // androidx.compose.p019ui.platform.InterfaceC3464f2
            /* renamed from: a */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public java.lang.Object mo15039a(@org.jetbrains.annotations.NotNull androidx.compose.p019ui.platform.InterfaceC3449c2 r8, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<?> r9) {
                /*
                    r7 = this;
                    boolean r0 = r9 instanceof androidx.compose.p019ui.platform.C3546x0.b.a.C89234a
                    if (r0 == 0) goto L13
                    r0 = r9
                    androidx.compose.ui.platform.x0$b$a$a r0 = (androidx.compose.p019ui.platform.C3546x0.b.a.C89234a) r0
                    int r1 = r0.f19853f
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f19853f = r1
                    goto L18
                L13:
                    androidx.compose.ui.platform.x0$b$a$a r0 = new androidx.compose.ui.platform.x0$b$a$a
                    r0.<init>(r9)
                L18:
                    java.lang.Object r9 = r0.f19851d
                    java.lang.Object r1 = du3.C23268a.m68194g()
                    int r2 = r0.f19853f
                    r3 = 1
                    if (r2 == 0) goto L31
                    if (r2 == r3) goto L2d
                    java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                    java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                    r7.<init>(r8)
                    throw r7
                L2d:
                    kotlin.ResultKt.m122984b(r9)
                    goto L4b
                L31:
                    kotlin.ResultKt.m122984b(r9)
                    java.util.concurrent.atomic.AtomicReference r9 = r7.f19849f
                    androidx.compose.ui.platform.x0$b$a$b r2 = androidx.compose.p019ui.platform.C3546x0.b.a.C89235b.f19854d
                    androidx.compose.ui.platform.x0$b$a$c r4 = new androidx.compose.ui.platform.x0$b$a$c
                    androidx.compose.ui.platform.x0 r5 = r7.f19850g
                    androidx.compose.ui.platform.g2 r7 = r7.f19848e
                    r6 = 0
                    r4.<init>(r5, r8, r7, r6)
                    r0.f19853f = r3
                    java.lang.Object r7 = androidx.compose.p019ui.C3273j.m13889d(r9, r2, r4, r0)
                    if (r7 != r1) goto L4b
                    return r1
                L4b:
                    kotlin.KotlinNothingValueException r7 = new kotlin.KotlinNothingValueException
                    r7.<init>()
                    throw r7
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.compose.p019ui.platform.C3546x0.b.a.mo15039a(androidx.compose.ui.platform.c2, kotlin.coroutines.Continuation):java.lang.Object");
            }

            @Override // xv3.InterfaceC84103o0
            @NotNull
            public CoroutineContext getCoroutineContext() {
                return this.f19847d.getCoroutineContext();
            }

            @Override // androidx.compose.p019ui.platform.InterfaceC3464f2
            @NotNull
            public View getView() {
                return this.f19847d.getView();
            }

            /* compiled from: PlatformTextInputModifierNode.kt */
            @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lxv3/o0;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
            /* renamed from: androidx.compose.ui.platform.x0$b$a$b, reason: collision with other inner class name */
            public static final class C89235b extends Lambda implements Function1<InterfaceC84103o0, Unit> {

                /* renamed from: d */
                public static final C89235b f19854d = new C89235b();

                public C89235b() {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC84103o0 interfaceC84103o0) {
                    m15352a(interfaceC84103o0);
                    return Unit.f159932a;
                }

                /* renamed from: a */
                public final void m15352a(@NotNull InterfaceC84103o0 interfaceC84103o0) {
                }
            }
        }
    }
}
