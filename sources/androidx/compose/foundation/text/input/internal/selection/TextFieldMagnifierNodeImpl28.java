package androidx.compose.foundation.text.input.internal.selection;

import androidx.compose.foundation.C2303q0;
import androidx.compose.foundation.C2304r0;
import androidx.compose.foundation.text.input.internal.TextLayoutState;
import androidx.compose.foundation.text.input.internal.TransformedTextFieldState;
import androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState;
import androidx.compose.foundation.text.selection.C2605g0;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.platform.C3448c1;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import kotlin.C53493s2;
import kotlin.C53513x2;
import kotlin.C76878a;
import kotlin.C76930n;
import kotlin.C76936o1;
import kotlin.InterfaceC53449i1;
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
import p049c0.C7292c;
import p165d1.C21061g;
import p165d1.C21062h;
import p226f1.InterfaceC26241c;
import p396l2.C42762k;
import p396l2.C42769r;
import p396l2.C42770s;
import p396l2.InterfaceC42755d;
import p501p1.C59263f;
import p501p1.InterfaceC59260e;
import p659v1.InterfaceC77038w;
import xv3.C84086k;
import xv3.InterfaceC84046b2;
import xv3.InterfaceC84103o0;

/* compiled from: AndroidTextFieldMagnifier.android.kt */
@Metadata(m122959d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B'\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ/\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0011\u0010\fJ\u0013\u0010\u0013\u001a\u00020\r*\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0013\u0010\u001a\u001a\u00020\r*\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0016\u0010\u0004\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0004\u0010\u001cR\u0016\u0010\u0006\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u001dR\u0016\u0010\b\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\u001eR\u0016\u0010\n\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u001fR1\u0010(\u001a\u00020 2\u0006\u0010!\u001a\u00020 8B@BX\u0082\u008e\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R \u0010,\u001a\u000e\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020+0)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u0010/\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0018\u00102\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u00064"}, m122960d2 = {"Landroidx/compose/foundation/text/input/internal/selection/TextFieldMagnifierNodeImpl28;", "Landroidx/compose/foundation/text/input/internal/selection/TextFieldMagnifierNode;", "Lp1/e;", "Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;", "textFieldState", "Landroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState;", "textFieldSelectionState", "Landroidx/compose/foundation/text/input/internal/TextLayoutState;", "textLayoutState", "", "visible", "<init>", "(Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;Landroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState;Landroidx/compose/foundation/text/input/internal/TextLayoutState;Z)V", "", "restartAnimationJob", "()V", "onAttach", "update", "Lf1/c;", "draw", "(Lf1/c;)V", "Landroidx/compose/ui/layout/w;", "coordinates", "onGloballyPositioned", "(Landroidx/compose/ui/layout/w;)V", "Lv1/w;", "applySemantics", "(Lv1/w;)V", "Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;", "Landroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState;", "Landroidx/compose/foundation/text/input/internal/TextLayoutState;", "Z", "Ll2/r;", "<set-?>", "magnifierSize$delegate", "Ln0/i1;", "getMagnifierSize-YbymL2g", "()J", "setMagnifierSize-ozmzZPI", "(J)V", "magnifierSize", "Lv/a;", "Ld1/g;", "Lv/n;", "animatable", "Lv/a;", "Landroidx/compose/foundation/q0;", "magnifierNode", "Landroidx/compose/foundation/q0;", "Lxv3/b2;", "animationJob", "Lxv3/b2;", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes.dex */
public final class TextFieldMagnifierNodeImpl28 extends TextFieldMagnifierNode implements InterfaceC59260e {
    public static final int $stable = 0;

    @NotNull
    private final C76878a<C21061g, C76930n> animatable;
    private InterfaceC84046b2 animationJob;

    @NotNull
    private TextFieldSelectionState textFieldSelectionState;

    @NotNull
    private TransformedTextFieldState textFieldState;

    @NotNull
    private TextLayoutState textLayoutState;
    private boolean visible;

    /* renamed from: magnifierSize$delegate, reason: from kotlin metadata */
    @NotNull
    private final InterfaceC53449i1 magnifierSize = C53513x2.m167685f(C42769r.m134841b(C42769r.INSTANCE.m134850a()), null, 2, null);

    @NotNull
    private final C2303q0 magnifierNode = (C2303q0) delegate(new C2303q0(new C2504a(), null, new C2505b(), 0.0f, true, 0, 0.0f, 0.0f, false, null, 1002, null));

    /* compiled from: AndroidTextFieldMagnifier.android.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Ll2/d;", "Ld1/g;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ll2/d;)J"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.input.internal.selection.TextFieldMagnifierNodeImpl28$a */
    public static final class C2504a extends Lambda implements Function1<InterfaceC42755d, C21061g> {
        public C2504a() {
            super(1);
        }

        /* renamed from: a */
        public final long m9624a(@NotNull InterfaceC42755d interfaceC42755d) {
            return ((C21061g) TextFieldMagnifierNodeImpl28.this.animatable.m240822n()).getPackedValue();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ C21061g invoke(InterfaceC42755d interfaceC42755d) {
            return C21061g.m61887d(m9624a(interfaceC42755d));
        }
    }

    /* compiled from: AndroidTextFieldMagnifier.android.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Ll2/k;", "size", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(J)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.input.internal.selection.TextFieldMagnifierNodeImpl28$b */
    public static final class C2505b extends Lambda implements Function1<C42762k, Unit> {
        public C2505b() {
            super(1);
        }

        /* renamed from: a */
        public final void m9625a(long j14) {
            TextFieldMagnifierNodeImpl28 textFieldMagnifierNodeImpl28 = TextFieldMagnifierNodeImpl28.this;
            InterfaceC42755d interfaceC42755d = (InterfaceC42755d) C59263f.m185257a(textFieldMagnifierNodeImpl28, C3448c1.m14926g());
            textFieldMagnifierNodeImpl28.m279754setMagnifierSizeozmzZPI(C42770s.m134851a(interfaceC42755d.mo6757S0(C42762k.m134793j(j14)), interfaceC42755d.mo6757S0(C42762k.m134792i(j14))));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C42762k c42762k) {
            m9625a(c42762k.getPackedValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: AndroidTextFieldMagnifier.android.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.foundation.text.input.internal.selection.TextFieldMagnifierNodeImpl28$restartAnimationJob$1", m123675f = "AndroidTextFieldMagnifier.android.kt", m123676l = {134}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.foundation.text.input.internal.selection.TextFieldMagnifierNodeImpl28$c */
    public static final class C2506c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f12855d;

        /* renamed from: e */
        public /* synthetic */ Object f12856e;

        /* compiled from: AndroidTextFieldMagnifier.android.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Ld1/g;", "g", "()J"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.foundation.text.input.internal.selection.TextFieldMagnifierNodeImpl28$c$a */
        public static final class a extends Lambda implements Function0<C21061g> {

            /* renamed from: d */
            public final /* synthetic */ TextFieldMagnifierNodeImpl28 f12858d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(TextFieldMagnifierNodeImpl28 textFieldMagnifierNodeImpl28) {
                super(0);
                this.f12858d = textFieldMagnifierNodeImpl28;
            }

            /* renamed from: g */
            public final long m9626g() {
                return (this.f12858d.visible || this.f12858d.textFieldSelectionState.m9685U() == TextFieldSelectionState.EnumC2507a.Touch) ? C7292c.m30710a(this.f12858d.textFieldState, this.f12858d.textFieldSelectionState, this.f12858d.textLayoutState, this.f12858d.m279753getMagnifierSizeYbymL2g()) : C21061g.INSTANCE.m61907b();
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ C21061g invoke() {
                return C21061g.m61887d(m9626g());
            }
        }

        /* compiled from: AndroidTextFieldMagnifier.android.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Ld1/g;", "targetValue", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.foundation.text.input.internal.selection.TextFieldMagnifierNodeImpl28$c$b */
        public static final class b<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ TextFieldMagnifierNodeImpl28 f12859d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC84103o0 f12860e;

            /* compiled from: AndroidTextFieldMagnifier.android.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
            @DebugMetadata(m123674c = "androidx.compose.foundation.text.input.internal.selection.TextFieldMagnifierNodeImpl28$restartAnimationJob$1$2$1", m123675f = "AndroidTextFieldMagnifier.android.kt", m123676l = {148}, m123677m = "invokeSuspend")
            /* renamed from: androidx.compose.foundation.text.input.internal.selection.TextFieldMagnifierNodeImpl28$c$b$a */
            public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

                /* renamed from: d */
                public int f12861d;

                /* renamed from: e */
                public final /* synthetic */ TextFieldMagnifierNodeImpl28 f12862e;

                /* renamed from: f */
                public final /* synthetic */ long f12863f;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(TextFieldMagnifierNodeImpl28 textFieldMagnifierNodeImpl28, long j14, Continuation<? super a> continuation) {
                    super(2, continuation);
                    this.f12862e = textFieldMagnifierNodeImpl28;
                    this.f12863f = j14;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                    return new a(this.f12862e, this.f12863f, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(@NotNull Object obj) {
                    Object objM68194g = C23268a.m68194g();
                    int i14 = this.f12861d;
                    if (i14 == 0) {
                        ResultKt.m122984b(obj);
                        C76878a c76878a = this.f12862e.animatable;
                        C21061g c21061gM61887d = C21061g.m61887d(this.f12863f);
                        C76936o1<C21061g> c76936o1M10026e = C2605g0.m10026e();
                        this.f12861d = 1;
                        if (C76878a.m240813g(c76878a, c21061gM61887d, c76936o1M10026e, null, null, this, 12, null) == objM68194g) {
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

            public b(TextFieldMagnifierNodeImpl28 textFieldMagnifierNodeImpl28, InterfaceC84103o0 interfaceC84103o0) {
                this.f12859d = textFieldMagnifierNodeImpl28;
                this.f12860e = interfaceC84103o0;
            }

            /* renamed from: a */
            public final Object m9627a(long j14, @NotNull Continuation<? super Unit> continuation) {
                if (C21062h.m61911c(((C21061g) this.f12859d.animatable.m240822n()).getPackedValue()) && C21062h.m61911c(j14) && C21061g.m61897n(((C21061g) this.f12859d.animatable.m240822n()).getPackedValue()) != C21061g.m61897n(j14)) {
                    C84086k.m264625d(this.f12860e, null, null, new a(this.f12859d, j14, null), 3, null);
                    return Unit.f159932a;
                }
                Object objM240829u = this.f12859d.animatable.m240829u(C21061g.m61887d(j14), continuation);
                return objM240829u == C23268a.m68194g() ? objM240829u : Unit.f159932a;
            }

            @Override // aw3.InterfaceC5606j
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return m9627a(((C21061g) obj).getPackedValue(), continuation);
            }
        }

        public C2506c(Continuation<? super C2506c> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            C2506c c2506c = TextFieldMagnifierNodeImpl28.this.new C2506c(continuation);
            c2506c.f12856e = obj;
            return c2506c;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f12855d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f12856e;
                InterfaceC5604i interfaceC5604iM167632s = C53493s2.m167632s(new a(TextFieldMagnifierNodeImpl28.this));
                b bVar = new b(TextFieldMagnifierNodeImpl28.this, interfaceC84103o0);
                this.f12855d = 1;
                if (interfaceC5604iM167632s.collect(bVar, this) == objM68194g) {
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
            return ((C2506c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public TextFieldMagnifierNodeImpl28(@NotNull TransformedTextFieldState transformedTextFieldState, @NotNull TextFieldSelectionState textFieldSelectionState, @NotNull TextLayoutState textLayoutState, boolean z14) {
        this.textFieldState = transformedTextFieldState;
        this.textFieldSelectionState = textFieldSelectionState;
        this.textLayoutState = textLayoutState;
        this.visible = z14;
        this.animatable = new C76878a<>(C21061g.m61887d(C7292c.m30710a(this.textFieldState, this.textFieldSelectionState, this.textLayoutState, m279753getMagnifierSizeYbymL2g())), C2605g0.m10028g(), C21061g.m61887d(C2605g0.m10027f()), null, 8, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: getMagnifierSize-YbymL2g, reason: not valid java name */
    public final long m279753getMagnifierSizeYbymL2g() {
        return ((C42769r) this.magnifierSize.getValue()).getPackedValue();
    }

    private final void restartAnimationJob() {
        InterfaceC84046b2 interfaceC84046b2 = this.animationJob;
        if (interfaceC84046b2 != null) {
            InterfaceC84046b2.a.m264439a(interfaceC84046b2, null, 1, null);
        }
        this.animationJob = null;
        if (C2304r0.m8642d(0, 1, null)) {
            this.animationJob = C84086k.m264625d(getCoroutineScope(), null, null, new C2506c(null), 3, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: setMagnifierSize-ozmzZPI, reason: not valid java name */
    public final void m279754setMagnifierSizeozmzZPI(long j14) {
        this.magnifierSize.setValue(C42769r.m134841b(j14));
    }

    @Override // androidx.compose.foundation.text.input.internal.selection.TextFieldMagnifierNode, p501p1.InterfaceC59268g1
    public void applySemantics(@NotNull InterfaceC77038w interfaceC77038w) {
        this.magnifierNode.applySemantics(interfaceC77038w);
    }

    @Override // androidx.compose.foundation.text.input.internal.selection.TextFieldMagnifierNode, p501p1.InterfaceC59290o
    public void draw(@NotNull InterfaceC26241c interfaceC26241c) {
        interfaceC26241c.mo77875z0();
        this.magnifierNode.draw(interfaceC26241c);
    }

    @Override // androidx.compose.foundation.text.input.internal.selection.TextFieldMagnifierNode, p501p1.InterfaceC59268g1
    /* renamed from: getShouldClearDescendantSemantics */
    public /* bridge */ /* synthetic */ boolean getIsClearingSemantics() {
        return super.getIsClearingSemantics();
    }

    @Override // androidx.compose.foundation.text.input.internal.selection.TextFieldMagnifierNode, p501p1.InterfaceC59268g1
    /* renamed from: getShouldMergeDescendantSemantics */
    public /* bridge */ /* synthetic */ boolean getMergeDescendants() {
        return super.getMergeDescendants();
    }

    @Override // androidx.compose.p019ui.Modifier.AbstractC3066a
    public void onAttach() {
        restartAnimationJob();
    }

    @Override // androidx.compose.foundation.text.input.internal.selection.TextFieldMagnifierNode, androidx.compose.p019ui.layout.OnGloballyPositionedModifier
    public void onGloballyPositioned(@NotNull InterfaceC3348w coordinates) {
        this.magnifierNode.onGloballyPositioned(coordinates);
    }

    @Override // androidx.compose.foundation.text.input.internal.selection.TextFieldMagnifierNode, p501p1.InterfaceC59290o
    public /* bridge */ /* synthetic */ void onMeasureResultChanged() {
        super.onMeasureResultChanged();
    }

    @Override // androidx.compose.foundation.text.input.internal.selection.TextFieldMagnifierNode, androidx.compose.p019ui.layout.OnGloballyPositionedModifier, androidx.compose.ui.Modifier.Element, androidx.compose.p019ui.Modifier
    @NotNull
    public /* bridge */ /* synthetic */ Modifier then(@NotNull Modifier modifier) {
        return super.then(modifier);
    }

    @Override // androidx.compose.foundation.text.input.internal.selection.TextFieldMagnifierNode
    public void update(@NotNull TransformedTextFieldState textFieldState, @NotNull TextFieldSelectionState textFieldSelectionState, @NotNull TextLayoutState textLayoutState, boolean visible) {
        TransformedTextFieldState transformedTextFieldState = this.textFieldState;
        TextFieldSelectionState textFieldSelectionState2 = this.textFieldSelectionState;
        TextLayoutState textLayoutState2 = this.textLayoutState;
        boolean z14 = this.visible;
        this.textFieldState = textFieldState;
        this.textFieldSelectionState = textFieldSelectionState;
        this.textLayoutState = textLayoutState;
        this.visible = visible;
        if (Intrinsics.m123810e(textFieldState, transformedTextFieldState) && Intrinsics.m123810e(textFieldSelectionState, textFieldSelectionState2) && Intrinsics.m123810e(textLayoutState, textLayoutState2) && visible == z14) {
            return;
        }
        restartAnimationJob();
    }
}
