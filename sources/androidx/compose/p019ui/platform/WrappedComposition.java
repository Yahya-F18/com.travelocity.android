package androidx.compose.p019ui.platform;

import android.view.View;
import androidx.compose.p019ui.C3067R;
import androidx.compose.p019ui.platform.AndroidComposeView;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.AbstractC4126q;
import androidx.view.InterfaceC4139u;
import androidx.view.InterfaceC4149x;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import java.util.Set;
import kotlin.C53482q;
import kotlin.C53504v1;
import kotlin.C90423g0;
import kotlin.InterfaceC53462l;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import p795z0.C86426d;
import p795z0.InterfaceC86423a;
import xv3.InterfaceC84103o0;

/* compiled from: Wrapper.android.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\f\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0006\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0016\u0010 \u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0018\u0010$\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u001c\u0010'\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006("}, m122960d2 = {"Landroidx/compose/ui/platform/WrappedComposition;", "Ln0/l;", "Landroidx/lifecycle/u;", "", "Landroidx/compose/ui/platform/AndroidComposeView;", "owner", "original", "<init>", "(Landroidx/compose/ui/platform/AndroidComposeView;Ln0/l;)V", "Lkotlin/Function0;", "", "content", "b", "(Lkotlin/jvm/functions/Function2;)V", "dispose", "()V", "Landroidx/lifecycle/x;", "source", "Landroidx/lifecycle/q$a;", "event", "onStateChanged", "(Landroidx/lifecycle/x;Landroidx/lifecycle/q$a;)V", "d", "Landroidx/compose/ui/platform/AndroidComposeView;", "z", "()Landroidx/compose/ui/platform/AndroidComposeView;", "Ln0/l;", "y", "()Ln0/l;", "", "e", "Z", "disposed", "Landroidx/lifecycle/q;", PhoneLaunchActivity.TAG, "Landroidx/lifecycle/q;", "addedToLifecycle", "g", "Lkotlin/jvm/functions/Function2;", "lastContent", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* loaded from: classes.dex */
final class WrappedComposition implements InterfaceC53462l, InterfaceC4139u {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final AndroidComposeView owner;

    /* renamed from: e, reason: from kotlin metadata */
    public boolean disposed;

    /* renamed from: f, reason: from kotlin metadata */
    public AbstractC4126q addedToLifecycle;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public Function2<? super InterfaceC3048a, ? super Integer, Unit> lastContent = C3443b1.f19458a.m14908a();

    @NotNull
    private final InterfaceC53462l original;

    /* compiled from: Wrapper.android.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/ui/platform/AndroidComposeView$b;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/platform/AndroidComposeView$b;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.ui.platform.WrappedComposition$a */
    public static final class C3435a extends Lambda implements Function1<AndroidComposeView.C3390b, Unit> {

        /* renamed from: e */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f19425e;

        /* compiled from: Wrapper.android.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
        @SourceDebugExtension
        /* renamed from: androidx.compose.ui.platform.WrappedComposition$a$a */
        public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ WrappedComposition f19426d;

            /* renamed from: e */
            public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f19427e;

            /* compiled from: Wrapper.android.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
            @DebugMetadata(m123674c = "androidx.compose.ui.platform.WrappedComposition$setContent$1$1$1$1", m123675f = "Wrapper.android.kt", m123676l = {148}, m123677m = "invokeSuspend")
            /* renamed from: androidx.compose.ui.platform.WrappedComposition$a$a$a, reason: collision with other inner class name */
            public static final class C89230a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

                /* renamed from: d */
                public int f19428d;

                /* renamed from: e */
                public final /* synthetic */ WrappedComposition f19429e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C89230a(WrappedComposition wrappedComposition, Continuation<? super C89230a> continuation) {
                    super(2, continuation);
                    this.f19429e = wrappedComposition;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                    return new C89230a(this.f19429e, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(@NotNull Object obj) {
                    Object objM68194g = C23268a.m68194g();
                    int i14 = this.f19428d;
                    if (i14 == 0) {
                        ResultKt.m122984b(obj);
                        AndroidComposeView owner = this.f19429e.getOwner();
                        this.f19428d = 1;
                        if (owner.m14763a0(this) == objM68194g) {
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
                    return ((C89230a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
                }
            }

            /* compiled from: Wrapper.android.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
            @DebugMetadata(m123674c = "androidx.compose.ui.platform.WrappedComposition$setContent$1$1$2$1", m123675f = "Wrapper.android.kt", m123676l = {151}, m123677m = "invokeSuspend")
            /* renamed from: androidx.compose.ui.platform.WrappedComposition$a$a$b */
            public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

                /* renamed from: d */
                public int f19430d;

                /* renamed from: e */
                public final /* synthetic */ WrappedComposition f19431e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(WrappedComposition wrappedComposition, Continuation<? super b> continuation) {
                    super(2, continuation);
                    this.f19431e = wrappedComposition;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                    return new b(this.f19431e, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(@NotNull Object obj) {
                    Object objM68194g = C23268a.m68194g();
                    int i14 = this.f19430d;
                    if (i14 == 0) {
                        ResultKt.m122984b(obj);
                        AndroidComposeView owner = this.f19431e.getOwner();
                        this.f19430d = 1;
                        if (owner.m14764b0(this) == objM68194g) {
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
                    return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
                }
            }

            /* compiled from: Wrapper.android.kt */
            @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
            /* renamed from: androidx.compose.ui.platform.WrappedComposition$a$a$c */
            public static final class c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

                /* renamed from: d */
                public final /* synthetic */ WrappedComposition f19432d;

                /* renamed from: e */
                public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f19433e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public c(WrappedComposition wrappedComposition, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2) {
                    super(2);
                    this.f19432d = wrappedComposition;
                    this.f19433e = function2;
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                    invoke(interfaceC3048a, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                    if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                        interfaceC3048a.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(-1193460702, i14, -1, "androidx.compose.ui.platform.WrappedComposition.setContent.<anonymous>.<anonymous>.<anonymous> (Wrapper.android.kt:154)");
                    }
                    AndroidCompositionLocals_androidKt.m14814a(this.f19432d.getOwner(), this.f19433e, interfaceC3048a, 0);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(WrappedComposition wrappedComposition, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2) {
                super(2);
                this.f19426d = wrappedComposition;
                this.f19427e = function2;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-2000640158, i14, -1, "androidx.compose.ui.platform.WrappedComposition.setContent.<anonymous>.<anonymous> (Wrapper.android.kt:134)");
                }
                Object tag = this.f19426d.getOwner().getTag(C3067R.id.inspection_slot_table_set);
                Set<InterfaceC86423a> set = TypeIntrinsics.m123888q(tag) ? (Set) tag : null;
                if (set == null) {
                    Object parent = this.f19426d.getOwner().getParent();
                    View view = parent instanceof View ? (View) parent : null;
                    Object tag2 = view != null ? view.getTag(C3067R.id.inspection_slot_table_set) : null;
                    set = TypeIntrinsics.m123888q(tag2) ? (Set) tag2 : null;
                }
                if (set != null) {
                    set.add(interfaceC3048a.mo12201P());
                    interfaceC3048a.mo12191K();
                }
                AndroidComposeView owner = this.f19426d.getOwner();
                boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f19426d);
                WrappedComposition wrappedComposition = this.f19426d;
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new C89230a(wrappedComposition, null);
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                C90423g0.m167427g(owner, (Function2) objMo12199O, interfaceC3048a, 0);
                AndroidComposeView owner2 = this.f19426d.getOwner();
                boolean zMo12203Q2 = interfaceC3048a.mo12203Q(this.f19426d);
                WrappedComposition wrappedComposition2 = this.f19426d;
                Object objMo12199O2 = interfaceC3048a.mo12199O();
                if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new b(wrappedComposition2, null);
                    interfaceC3048a.mo12187I(objMo12199O2);
                }
                C90423g0.m167427g(owner2, (Function2) objMo12199O2, interfaceC3048a, 0);
                C53482q.m167585a(C86426d.m271211a().m167645d(set), C76975c.m241308e(-1193460702, true, new c(this.f19426d, this.f19427e), interfaceC3048a, 54), interfaceC3048a, C53504v1.f214261i | 48);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C3435a(Function2<? super InterfaceC3048a, ? super Integer, Unit> function2) {
            super(1);
            this.f19425e = function2;
        }

        /* renamed from: a */
        public final void m14881a(@NotNull AndroidComposeView.C3390b c3390b) {
            if (WrappedComposition.this.disposed) {
                return;
            }
            AbstractC4126q lifecycle = c3390b.getLifecycleOwner().getLifecycle();
            WrappedComposition.this.lastContent = this.f19425e;
            if (WrappedComposition.this.addedToLifecycle == null) {
                WrappedComposition.this.addedToLifecycle = lifecycle;
                lifecycle.mo18743a(WrappedComposition.this);
            } else if (lifecycle.getState().m18755b(AbstractC4126q.b.CREATED)) {
                WrappedComposition.this.getOriginal().mo12331b(C76975c.m241306c(-2000640158, true, new a(WrappedComposition.this, this.f19425e)));
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AndroidComposeView.C3390b c3390b) {
            m14881a(c3390b);
            return Unit.f159932a;
        }
    }

    public WrappedComposition(@NotNull AndroidComposeView androidComposeView, @NotNull InterfaceC53462l interfaceC53462l) {
        this.owner = androidComposeView;
        this.original = interfaceC53462l;
    }

    @Override // kotlin.InterfaceC53462l
    /* renamed from: b */
    public void mo12331b(@NotNull Function2<? super InterfaceC3048a, ? super Integer, Unit> content) {
        this.owner.setOnViewTreeOwnersAvailable(new C3435a(content));
    }

    @Override // kotlin.InterfaceC53462l
    public void dispose() {
        if (!this.disposed) {
            this.disposed = true;
            this.owner.getView().setTag(C3067R.id.wrapped_composition_tag, null);
            AbstractC4126q abstractC4126q = this.addedToLifecycle;
            if (abstractC4126q != null) {
                abstractC4126q.mo18746d(this);
            }
        }
        this.original.dispose();
    }

    @Override // androidx.view.InterfaceC4139u
    public void onStateChanged(@NotNull InterfaceC4149x source, @NotNull AbstractC4126q.a event) {
        if (event == AbstractC4126q.a.ON_DESTROY) {
            dispose();
        } else {
            if (event != AbstractC4126q.a.ON_CREATE || this.disposed) {
                return;
            }
            mo12331b(this.lastContent);
        }
    }

    @NotNull
    /* renamed from: y, reason: from getter */
    public final InterfaceC53462l getOriginal() {
        return this.original;
    }

    @NotNull
    /* renamed from: z, reason: from getter */
    public final AndroidComposeView getOwner() {
        return this.owner;
    }
}
