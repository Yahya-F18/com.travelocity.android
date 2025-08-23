package androidx.compose.foundation.text.input.internal;

import android.os.Build;
import android.os.CancellationSignal;
import android.view.KeyEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.HandwritingGesture;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.PreviewableHandwritingGesture;
import androidx.compose.foundation.text.input.TextFieldState;
import androidx.compose.foundation.text.input.internal.C2422c;
import androidx.compose.p019ui.platform.InterfaceC3449c2;
import androidx.compose.p019ui.platform.InterfaceC3450c3;
import androidx.compose.p019ui.platform.InterfaceC3464f2;
import aw3.InterfaceC5595d0;
import aw3.InterfaceC5606j;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import du3.C23268a;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p031b0.C5808d;
import p164d0.EnumC21028c;
import p166d2.C21173r;
import p166d2.ImeOptions;
import p687w.C78645f;
import p722x.AbstractC81220c;
import p724x1.C81433t0;
import xv3.C84086k;
import xv3.EnumC84111q0;
import xv3.InterfaceC84103o0;

/* compiled from: AndroidTextInputSession.android.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0004\u001aj\u0010\u0012\u001a\u00020\u0011*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0080@¢\u0006\u0004\b\u0012\u0010\u0013\u001an\u0010\u0016\u001a\u00020\u0011*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t2\u0006\u0010\u0015\u001a\u00020\u00142\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0081@¢\u0006\u0004\b\u0016\u0010\u0017\u001a'\u0010\u001c\u001a\u00020\u000b2\b\b\u0002\u0010\u0019\u001a\u00020\u00182\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00180\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001d\"\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00180\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006\""}, m122960d2 = {"Landroidx/compose/ui/platform/f2;", "Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;", "state", "Landroidx/compose/foundation/text/input/internal/TextLayoutState;", "layoutState", "Ld2/s;", "imeOptions", "Lx/c;", "receiveContentConfiguration", "Lkotlin/Function1;", "Ld2/r;", "", "onImeAction", "Law3/d0;", "stylusHandwritingTrigger", "Landroidx/compose/ui/platform/c3;", "viewConfiguration", "", "e", "(Landroidx/compose/ui/platform/f2;Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;Landroidx/compose/foundation/text/input/internal/TextLayoutState;Ld2/s;Lx/c;Lkotlin/jvm/functions/Function1;Law3/d0;Landroidx/compose/ui/platform/c3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/foundation/text/input/internal/q;", "composeImm", "d", "(Landroidx/compose/ui/platform/f2;Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;Landroidx/compose/foundation/text/input/internal/TextLayoutState;Ld2/s;Lx/c;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/text/input/internal/q;Law3/d0;Landroidx/compose/ui/platform/c3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "tag", "Lkotlin/Function0;", "content", "b", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "[Ljava/lang/String;", "ALL_MIME_TYPES", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.text.input.internal.c */
/* loaded from: classes.dex */
public final class C2422c {

    /* renamed from: a */
    @NotNull
    public static final String[] f12535a = {"*/*", "image/*", "video/*"};

    /* compiled from: AndroidTextInputSession.android.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "androidx.compose.foundation.text.input.internal.AndroidTextInputSession_androidKt", m123675f = "AndroidTextInputSession.android.kt", m123676l = {59}, m123677m = "platformSpecificTextInputSession")
    /* renamed from: androidx.compose.foundation.text.input.internal.c$a */
    public static final class a extends ContinuationImpl {

        /* renamed from: d */
        public /* synthetic */ Object f12536d;

        /* renamed from: e */
        public int f12537e;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f12536d = obj;
            this.f12537e |= Integer.MIN_VALUE;
            return C2422c.m9219e(null, null, null, null, null, null, null, null, this);
        }
    }

    /* compiled from: AndroidTextInputSession.android.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "androidx.compose.foundation.text.input.internal.AndroidTextInputSession_androidKt", m123675f = "AndroidTextInputSession.android.kt", m123676l = {82}, m123677m = "platformSpecificTextInputSession")
    /* renamed from: androidx.compose.foundation.text.input.internal.c$b */
    public static final class b extends ContinuationImpl {

        /* renamed from: d */
        public /* synthetic */ Object f12538d;

        /* renamed from: e */
        public int f12539e;

        public b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f12538d = obj;
            this.f12539e |= Integer.MIN_VALUE;
            return C2422c.m9218d(null, null, null, null, null, null, null, null, null, this);
        }
    }

    /* compiled from: AndroidTextInputSession.android.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)Ljava/lang/Void;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.foundation.text.input.internal.AndroidTextInputSession_androidKt$platformSpecificTextInputSession$3", m123675f = "AndroidTextInputSession.android.kt", m123676l = {129}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.text.input.internal.c$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<?>, Object> {

        /* renamed from: d */
        public int f12540d;

        /* renamed from: e */
        public /* synthetic */ Object f12541e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC5595d0<Unit> f12542f;

        /* renamed from: g */
        public final /* synthetic */ TransformedTextFieldState f12543g;

        /* renamed from: h */
        public final /* synthetic */ TextLayoutState f12544h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC2491q f12545i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC3464f2 f12546j;

        /* renamed from: k */
        public final /* synthetic */ ImeOptions f12547k;

        /* renamed from: l */
        public final /* synthetic */ AbstractC81220c f12548l;

        /* renamed from: m */
        public final /* synthetic */ Function1<C21173r, Unit> f12549m;

        /* renamed from: n */
        public final /* synthetic */ InterfaceC3450c3 f12550n;

        /* compiled from: AndroidTextInputSession.android.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        @DebugMetadata(m123674c = "androidx.compose.foundation.text.input.internal.AndroidTextInputSession_androidKt$platformSpecificTextInputSession$3$1", m123675f = "AndroidTextInputSession.android.kt", m123676l = {84}, m123677m = "invokeSuspend")
        /* renamed from: androidx.compose.foundation.text.input.internal.c$c$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f12551d;

            /* renamed from: e */
            public final /* synthetic */ TransformedTextFieldState f12552e;

            /* renamed from: f */
            public final /* synthetic */ InterfaceC2491q f12553f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(TransformedTextFieldState transformedTextFieldState, InterfaceC2491q interfaceC2491q, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f12552e = transformedTextFieldState;
                this.f12553f = interfaceC2491q;
            }

            /* renamed from: n */
            public static final void m9223n(InterfaceC2491q interfaceC2491q, C5808d c5808d, C5808d c5808d2, boolean z14) {
                long selection = c5808d.getSelection();
                long selection2 = c5808d2.getSelection();
                C81433t0 composition = c5808d.getComposition();
                C81433t0 composition2 = c5808d2.getComposition();
                if (z14 && c5808d.getComposition() != null && !c5808d.m26269a(c5808d2)) {
                    interfaceC2491q.mo9585c();
                } else {
                    if (C81433t0.m257760g(selection, selection2) && Intrinsics.m123810e(composition, composition2)) {
                        return;
                    }
                    interfaceC2491q.mo9584b(C81433t0.m257765l(selection2), C81433t0.m257764k(selection2), composition2 != null ? C81433t0.m257765l(composition2.getPackedValue()) : -1, composition2 != null ? C81433t0.m257764k(composition2.getPackedValue()) : -1);
                }
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                return new a(this.f12552e, this.f12553f, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f12551d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    TransformedTextFieldState transformedTextFieldState = this.f12552e;
                    final InterfaceC2491q interfaceC2491q = this.f12553f;
                    TextFieldState.InterfaceC2397a interfaceC2397a = new TextFieldState.InterfaceC2397a() { // from class: androidx.compose.foundation.text.input.internal.e
                        @Override // androidx.compose.foundation.text.input.TextFieldState.InterfaceC2397a
                        /* renamed from: a */
                        public final void mo9059a(C5808d c5808d, C5808d c5808d2, boolean z14) {
                            C2422c.c.a.m9223n(interfaceC2491q, c5808d, c5808d2, z14);
                        }
                    };
                    this.f12551d = 1;
                    if (transformedTextFieldState.m9138g(interfaceC2397a, this) == objM68194g) {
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
            public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* compiled from: AndroidTextInputSession.android.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        @DebugMetadata(m123674c = "androidx.compose.foundation.text.input.internal.AndroidTextInputSession_androidKt$platformSpecificTextInputSession$3$2$1", m123675f = "AndroidTextInputSession.android.kt", m123676l = {115, 116}, m123677m = "invokeSuspend")
        /* renamed from: androidx.compose.foundation.text.input.internal.c$c$b */
        public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f12554d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC5595d0<Unit> f12555e;

            /* renamed from: f */
            public final /* synthetic */ InterfaceC2491q f12556f;

            /* compiled from: AndroidTextInputSession.android.kt */
            @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"", "it", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkotlin/Unit;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, m122961k = 3, m122962mv = {1, 8, 0})
            /* renamed from: androidx.compose.foundation.text.input.internal.c$c$b$b, reason: collision with other inner class name */
            public static final class C89120b<T> implements InterfaceC5606j {

                /* renamed from: d */
                public final /* synthetic */ InterfaceC2491q f12558d;

                public C89120b(InterfaceC2491q interfaceC2491q) {
                    this.f12558d = interfaceC2491q;
                }

                @Override // aw3.InterfaceC5606j
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object emit(@NotNull Unit unit, @NotNull Continuation<? super Unit> continuation) {
                    this.f12558d.mo9586d();
                    return Unit.f159932a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(InterfaceC5595d0<Unit> interfaceC5595d0, InterfaceC2491q interfaceC2491q, Continuation<? super b> continuation) {
                super(2, continuation);
                this.f12555e = interfaceC5595d0;
                this.f12556f = interfaceC2491q;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                return new b(this.f12555e, this.f12556f, continuation);
            }

            /* JADX WARN: Code restructure failed: missing block: B:14:0x003b, code lost:
            
                if (r5.collect(r1, r4) == r0) goto L15;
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
                    int r1 = r4.f12554d
                    r2 = 2
                    r3 = 1
                    if (r1 == 0) goto L1e
                    if (r1 == r3) goto L1a
                    if (r1 == r2) goto L16
                    java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                    java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                    r4.<init>(r5)
                    throw r4
                L16:
                    kotlin.ResultKt.m122984b(r5)
                    goto L3e
                L1a:
                    kotlin.ResultKt.m122984b(r5)
                    goto L2c
                L1e:
                    kotlin.ResultKt.m122984b(r5)
                    androidx.compose.foundation.text.input.internal.c$c$b$a r5 = androidx.compose.foundation.text.input.internal.C2422c.c.b.a.f12557d
                    r4.f12554d = r3
                    java.lang.Object r5 = kotlin.C53515y0.m167690b(r5, r4)
                    if (r5 != r0) goto L2c
                    goto L3d
                L2c:
                    aw3.d0<kotlin.Unit> r5 = r4.f12555e
                    androidx.compose.foundation.text.input.internal.c$c$b$b r1 = new androidx.compose.foundation.text.input.internal.c$c$b$b
                    androidx.compose.foundation.text.input.internal.q r3 = r4.f12556f
                    r1.<init>(r3)
                    r4.f12554d = r2
                    java.lang.Object r4 = r5.collect(r1, r4)
                    if (r4 != r0) goto L3e
                L3d:
                    return r0
                L3e:
                    kotlin.KotlinNothingValueException r4 = new kotlin.KotlinNothingValueException
                    r4.<init>()
                    throw r4
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.input.internal.C2422c.c.b.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }

            /* compiled from: AndroidTextInputSession.android.kt */
            @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(J)V"}, m122961k = 3, m122962mv = {1, 8, 0})
            /* renamed from: androidx.compose.foundation.text.input.internal.c$c$b$a */
            public static final class a extends Lambda implements Function1<Long, Unit> {

                /* renamed from: d */
                public static final a f12557d = new a();

                public a() {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Long l14) {
                    m9224a(l14.longValue());
                    return Unit.f159932a;
                }

                /* renamed from: a */
                public final void m9224a(long j14) {
                }
            }
        }

        /* compiled from: AndroidTextInputSession.android.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: androidx.compose.foundation.text.input.internal.c$c$c, reason: collision with other inner class name */
        public static final class C89121c extends Lambda implements Function0<String> {

            /* renamed from: d */
            public final /* synthetic */ TransformedTextFieldState f12559d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C89121c(TransformedTextFieldState transformedTextFieldState) {
                super(0);
                this.f12559d = transformedTextFieldState;
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final String invoke() {
                return "createInputConnection(value=\"" + ((Object) this.f12559d.m9143l()) + "\")";
            }
        }

        /* compiled from: AndroidTextInputSession.android.kt */
        @Metadata(m122959d1 = {"\u0000_\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J(\u0010\u0007\u001a\u00020\u00042\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0002\b\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rH\u0016ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0010J\u0017\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ!\u0010 \u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u001d2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b \u0010!R\u0014\u0010%\u001a\u00020\"8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b#\u0010$\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006&"}, m122960d2 = {"androidx/compose/foundation/text/input/internal/c$c$d", "Landroidx/compose/foundation/text/input/internal/l3;", "Lkotlin/Function1;", "Landroidx/compose/foundation/text/input/internal/j0;", "", "Lkotlin/ExtensionFunctionType;", "block", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lkotlin/jvm/functions/Function1;)V", "Landroid/view/KeyEvent;", "keyEvent", "sendKeyEvent", "(Landroid/view/KeyEvent;)V", "Ld2/r;", "imeAction", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(I)V", "Lw/f;", "transferableContent", "", "b", "(Lw/f;)Z", "", "cursorUpdateMode", "requestCursorUpdates", "Landroid/view/inputmethod/HandwritingGesture;", "gesture", "d", "(Landroid/view/inputmethod/HandwritingGesture;)I", "Landroid/view/inputmethod/PreviewableHandwritingGesture;", "Landroid/os/CancellationSignal;", "cancellationSignal", "previewHandwritingGesture", "(Landroid/view/inputmethod/PreviewableHandwritingGesture;Landroid/os/CancellationSignal;)Z", "Lb0/d;", "getText", "()Lb0/d;", TextNodeElement.JSON_PROPERTY_TEXT, "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: androidx.compose.foundation.text.input.internal.c$c$d */
        public static final class d implements InterfaceC2471l3 {

            /* renamed from: a */
            public final /* synthetic */ TransformedTextFieldState f12560a;

            /* renamed from: b */
            public final /* synthetic */ InterfaceC2491q f12561b;

            /* renamed from: c */
            public final /* synthetic */ Function1<C21173r, Unit> f12562c;

            /* renamed from: d */
            public final /* synthetic */ AbstractC81220c f12563d;

            /* renamed from: e */
            public final /* synthetic */ C2448h0 f12564e;

            /* renamed from: f */
            public final /* synthetic */ TextLayoutState f12565f;

            /* renamed from: g */
            public final /* synthetic */ InterfaceC3450c3 f12566g;

            /* JADX WARN: Multi-variable type inference failed */
            public d(TransformedTextFieldState transformedTextFieldState, InterfaceC2491q interfaceC2491q, Function1<? super C21173r, Unit> function1, AbstractC81220c abstractC81220c, C2448h0 c2448h0, TextLayoutState textLayoutState, InterfaceC3450c3 interfaceC3450c3) {
                this.f12560a = transformedTextFieldState;
                this.f12561b = interfaceC2491q;
                this.f12562c = function1;
                this.f12563d = abstractC81220c;
                this.f12564e = c2448h0;
                this.f12565f = textLayoutState;
                this.f12566g = interfaceC3450c3;
            }

            @Override // androidx.compose.foundation.text.input.internal.InterfaceC2471l3
            /* renamed from: a */
            public void mo9226a(int imeAction) {
                Function1<C21173r, Unit> function1 = this.f12562c;
                if (function1 != null) {
                    function1.invoke(C21173r.m62145j(imeAction));
                }
            }

            @Override // androidx.compose.foundation.text.input.internal.InterfaceC2471l3
            /* renamed from: b */
            public boolean mo9227b(@NotNull C78645f transferableContent) {
                AbstractC81220c abstractC81220c = this.f12563d;
                if (abstractC81220c != null) {
                    return abstractC81220c.m256780b(transferableContent);
                }
                return false;
            }

            @Override // androidx.compose.foundation.text.input.internal.InterfaceC2471l3
            /* renamed from: c */
            public void mo9228c(@NotNull Function1<? super C2458j0, Unit> block) {
                TransformedTextFieldState transformedTextFieldState = this.f12560a;
                TextFieldState textFieldState = transformedTextFieldState.textFieldState;
                TransformedTextFieldState.m9128b(transformedTextFieldState);
                EnumC21028c enumC21028c = EnumC21028c.MergeIfPossible;
                textFieldState.getMainBuffer().getChangeTracker().m9537e();
                block.invoke(textFieldState.getMainBuffer());
                textFieldState.m9043e(null, false, enumC21028c);
            }

            @Override // androidx.compose.foundation.text.input.internal.InterfaceC2471l3
            /* renamed from: d */
            public int mo9229d(@NotNull HandwritingGesture gesture) {
                if (Build.VERSION.SDK_INT >= 34) {
                    return C2435e2.f12614a.m9299m(this.f12560a, gesture, this.f12565f, this.f12566g);
                }
                return 2;
            }

            @Override // androidx.compose.foundation.text.input.internal.InterfaceC2471l3
            @NotNull
            public C5808d getText() {
                return this.f12560a.m9143l();
            }

            @Override // androidx.compose.foundation.text.input.internal.InterfaceC2471l3
            public boolean previewHandwritingGesture(@NotNull PreviewableHandwritingGesture gesture, CancellationSignal cancellationSignal) {
                if (Build.VERSION.SDK_INT >= 34) {
                    return C2435e2.f12614a.m9296E(this.f12560a, gesture, this.f12565f, cancellationSignal);
                }
                return false;
            }

            @Override // androidx.compose.foundation.text.input.internal.InterfaceC2471l3
            public void requestCursorUpdates(int cursorUpdateMode) {
                this.f12564e.m9406d(cursorUpdateMode);
            }

            @Override // androidx.compose.foundation.text.input.internal.InterfaceC2471l3
            public void sendKeyEvent(@NotNull KeyEvent keyEvent) {
                this.f12561b.sendKeyEvent(keyEvent);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(InterfaceC5595d0<Unit> interfaceC5595d0, TransformedTextFieldState transformedTextFieldState, TextLayoutState textLayoutState, InterfaceC2491q interfaceC2491q, InterfaceC3464f2 interfaceC3464f2, ImeOptions imeOptions, AbstractC81220c abstractC81220c, Function1<? super C21173r, Unit> function1, InterfaceC3450c3 interfaceC3450c3, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f12542f = interfaceC5595d0;
            this.f12543g = transformedTextFieldState;
            this.f12544h = textLayoutState;
            this.f12545i = interfaceC2491q;
            this.f12546j = interfaceC3464f2;
            this.f12547k = imeOptions;
            this.f12548l = abstractC81220c;
            this.f12549m = function1;
            this.f12550n = interfaceC3450c3;
        }

        /* renamed from: n */
        public static final InputConnection m9221n(TransformedTextFieldState transformedTextFieldState, ImeOptions imeOptions, AbstractC81220c abstractC81220c, InterfaceC2491q interfaceC2491q, Function1 function1, C2448h0 c2448h0, TextLayoutState textLayoutState, InterfaceC3450c3 interfaceC3450c3, EditorInfo editorInfo) {
            C2422c.m9217c(null, new C89121c(transformedTextFieldState), 1, null);
            d dVar = new d(transformedTextFieldState, interfaceC2491q, function1, abstractC81220c, c2448h0, textLayoutState, interfaceC3450c3);
            C2547v0.m9756b(editorInfo, transformedTextFieldState.m9143l(), transformedTextFieldState.m9143l().getSelection(), imeOptions, abstractC81220c != null ? C2422c.f12535a : null);
            return new InputConnectionC2416a3(dVar, editorInfo);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            c cVar = new c(this.f12542f, this.f12543g, this.f12544h, this.f12545i, this.f12546j, this.f12547k, this.f12548l, this.f12549m, this.f12550n, continuation);
            cVar.f12541e = obj;
            return cVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f12540d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f12541e;
                C84086k.m264625d(interfaceC84103o0, null, EnumC84111q0.f346806g, new a(this.f12543g, this.f12545i, null), 1, null);
                InterfaceC5595d0<Unit> interfaceC5595d0 = this.f12542f;
                if (interfaceC5595d0 != null) {
                    C84086k.m264625d(interfaceC84103o0, null, null, new b(interfaceC5595d0, this.f12545i, null), 3, null);
                }
                final C2448h0 c2448h0 = new C2448h0(this.f12543g, this.f12544h, this.f12545i, interfaceC84103o0);
                InterfaceC3464f2 interfaceC3464f2 = this.f12546j;
                final TransformedTextFieldState transformedTextFieldState = this.f12543g;
                final ImeOptions imeOptions = this.f12547k;
                final AbstractC81220c abstractC81220c = this.f12548l;
                final InterfaceC2491q interfaceC2491q = this.f12545i;
                final Function1<C21173r, Unit> function1 = this.f12549m;
                final TextLayoutState textLayoutState = this.f12544h;
                final InterfaceC3450c3 interfaceC3450c3 = this.f12550n;
                InterfaceC3449c2 interfaceC3449c2 = new InterfaceC3449c2() { // from class: androidx.compose.foundation.text.input.internal.d
                    @Override // androidx.compose.p019ui.platform.InterfaceC3449c2
                    /* renamed from: a */
                    public final InputConnection mo9238a(EditorInfo editorInfo) {
                        return C2422c.c.m9221n(transformedTextFieldState, imeOptions, abstractC81220c, interfaceC2491q, function1, c2448h0, textLayoutState, interfaceC3450c3, editorInfo);
                    }
                };
                this.f12540d = 1;
                if (interfaceC3464f2.mo15039a(interfaceC3449c2, this) == objM68194g) {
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
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<?> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: c */
    public static /* synthetic */ void m9217c(String str, Function0 function0, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = "AndroidTextInputSession";
        }
        m9216b(str, function0);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m9218d(@org.jetbrains.annotations.NotNull androidx.compose.p019ui.platform.InterfaceC3464f2 r16, @org.jetbrains.annotations.NotNull androidx.compose.foundation.text.input.internal.TransformedTextFieldState r17, @org.jetbrains.annotations.NotNull androidx.compose.foundation.text.input.internal.TextLayoutState r18, @org.jetbrains.annotations.NotNull p166d2.ImeOptions r19, p722x.AbstractC81220c r20, kotlin.jvm.functions.Function1<? super p166d2.C21173r, kotlin.Unit> r21, @org.jetbrains.annotations.NotNull androidx.compose.foundation.text.input.internal.InterfaceC2491q r22, aw3.InterfaceC5595d0<kotlin.Unit> r23, androidx.compose.p019ui.platform.InterfaceC3450c3 r24, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<?> r25) {
        /*
            r0 = r25
            boolean r1 = r0 instanceof androidx.compose.foundation.text.input.internal.C2422c.b
            if (r1 == 0) goto L15
            r1 = r0
            androidx.compose.foundation.text.input.internal.c$b r1 = (androidx.compose.foundation.text.input.internal.C2422c.b) r1
            int r2 = r1.f12539e
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.f12539e = r2
            goto L1a
        L15:
            androidx.compose.foundation.text.input.internal.c$b r1 = new androidx.compose.foundation.text.input.internal.c$b
            r1.<init>(r0)
        L1a:
            java.lang.Object r0 = r1.f12538d
            java.lang.Object r2 = du3.C23268a.m68194g()
            int r3 = r1.f12539e
            r4 = 1
            if (r3 == 0) goto L33
            if (r3 == r4) goto L2f
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L2f:
            kotlin.ResultKt.m122984b(r0)
            goto L57
        L33:
            kotlin.ResultKt.m122984b(r0)
            androidx.compose.foundation.text.input.internal.c$c r5 = new androidx.compose.foundation.text.input.internal.c$c
            r15 = 0
            r10 = r16
            r7 = r17
            r8 = r18
            r11 = r19
            r12 = r20
            r13 = r21
            r9 = r22
            r6 = r23
            r14 = r24
            r5.<init>(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            r1.f12539e = r4
            java.lang.Object r0 = xv3.C84107p0.m264718e(r5, r1)
            if (r0 != r2) goto L57
            return r2
        L57:
            kotlin.KotlinNothingValueException r0 = new kotlin.KotlinNothingValueException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.input.internal.C2422c.m9218d(androidx.compose.ui.platform.f2, androidx.compose.foundation.text.input.internal.TransformedTextFieldState, androidx.compose.foundation.text.input.internal.TextLayoutState, d2.s, x.c, kotlin.jvm.functions.Function1, androidx.compose.foundation.text.input.internal.q, aw3.d0, androidx.compose.ui.platform.c3, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m9219e(@org.jetbrains.annotations.NotNull androidx.compose.p019ui.platform.InterfaceC3464f2 r12, @org.jetbrains.annotations.NotNull androidx.compose.foundation.text.input.internal.TransformedTextFieldState r13, @org.jetbrains.annotations.NotNull androidx.compose.foundation.text.input.internal.TextLayoutState r14, @org.jetbrains.annotations.NotNull p166d2.ImeOptions r15, p722x.AbstractC81220c r16, kotlin.jvm.functions.Function1<? super p166d2.C21173r, kotlin.Unit> r17, aw3.InterfaceC5595d0<kotlin.Unit> r18, androidx.compose.p019ui.platform.InterfaceC3450c3 r19, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<?> r20) {
        /*
            r0 = r20
            boolean r1 = r0 instanceof androidx.compose.foundation.text.input.internal.C2422c.a
            if (r1 == 0) goto L16
            r1 = r0
            androidx.compose.foundation.text.input.internal.c$a r1 = (androidx.compose.foundation.text.input.internal.C2422c.a) r1
            int r2 = r1.f12537e
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L16
            int r2 = r2 - r3
            r1.f12537e = r2
        L14:
            r11 = r1
            goto L1c
        L16:
            androidx.compose.foundation.text.input.internal.c$a r1 = new androidx.compose.foundation.text.input.internal.c$a
            r1.<init>(r0)
            goto L14
        L1c:
            java.lang.Object r0 = r11.f12536d
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r11.f12537e
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 == r3) goto L31
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L31:
            kotlin.ResultKt.m122984b(r0)
            goto L55
        L35:
            kotlin.ResultKt.m122984b(r0)
            android.view.View r0 = r12.getView()
            androidx.compose.foundation.text.input.internal.q r8 = androidx.compose.foundation.text.input.internal.C2554x.m9779a(r0)
            r11.f12537e = r3
            r2 = r12
            r3 = r13
            r4 = r14
            r5 = r15
            r6 = r16
            r7 = r17
            r9 = r18
            r10 = r19
            java.lang.Object r12 = m9218d(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            if (r12 != r1) goto L55
            return r1
        L55:
            kotlin.KotlinNothingValueException r12 = new kotlin.KotlinNothingValueException
            r12.<init>()
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.input.internal.C2422c.m9219e(androidx.compose.ui.platform.f2, androidx.compose.foundation.text.input.internal.TransformedTextFieldState, androidx.compose.foundation.text.input.internal.TextLayoutState, d2.s, x.c, kotlin.jvm.functions.Function1, aw3.d0, androidx.compose.ui.platform.c3, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: b */
    public static final void m9216b(String str, Function0<String> function0) {
    }
}
