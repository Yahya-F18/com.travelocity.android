package androidx.compose.foundation.text.input.internal;

import android.graphics.Matrix;
import android.os.Build;
import android.view.inputmethod.CursorAnchorInfo;
import androidx.compose.foundation.text.selection.C2609i0;
import androidx.compose.p019ui.graphics.C3171f1;
import androidx.compose.p019ui.graphics.C3181i;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import kotlin.C53493s2;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p031b0.C5808d;
import p165d1.C21061g;
import p165d1.C21063i;
import p724x1.TextLayoutResult;
import xv3.C84086k;
import xv3.EnumC84111q0;
import xv3.InterfaceC84046b2;
import xv3.InterfaceC84103o0;

/* compiled from: CursorAnchorInfoController.android.kt */
@Metadata(m122959d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J?\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0011\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010#R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010$R\u0016\u0010&\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010%R\u0016\u0010'\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010%R\u0018\u0010+\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010\u0014\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010%R\u0016\u0010\u0015\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010%R\u0016\u0010\u0016\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010%R\u0016\u0010\u0017\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010%R\u0014\u00103\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u001a\u00107\u001a\u0002048\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b5\u00106R\u0014\u0010;\u001a\u0002088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006<"}, m122960d2 = {"Landroidx/compose/foundation/text/input/internal/h0;", "", "Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;", "textFieldState", "Landroidx/compose/foundation/text/input/internal/TextLayoutState;", "textLayoutState", "Landroidx/compose/foundation/text/input/internal/q;", "composeImm", "Lxv3/o0;", "monitorScope", "<init>", "(Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;Landroidx/compose/foundation/text/input/internal/TextLayoutState;Landroidx/compose/foundation/text/input/internal/q;Lxv3/o0;)V", "", "cursorUpdateMode", "", "d", "(I)V", "", "immediate", "monitor", "includeInsertionMarker", "includeCharacterBounds", "includeEditorBounds", "includeLineBounds", "e", "(ZZZZZZ)V", PhoneLaunchActivity.TAG, "()V", "Landroid/view/inputmethod/CursorAnchorInfo;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Landroid/view/inputmethod/CursorAnchorInfo;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;", "b", "Landroidx/compose/foundation/text/input/internal/TextLayoutState;", "Landroidx/compose/foundation/text/input/internal/q;", "Lxv3/o0;", "Z", "monitorEnabled", "hasPendingImmediateRequest", "Lxv3/b2;", "g", "Lxv3/b2;", "monitorJob", "h", "i", "j", "k", "Landroid/view/inputmethod/CursorAnchorInfo$Builder;", "l", "Landroid/view/inputmethod/CursorAnchorInfo$Builder;", "builder", "Landroidx/compose/ui/graphics/f1;", "m", "[F", "matrix", "Landroid/graphics/Matrix;", "n", "Landroid/graphics/Matrix;", "androidMatrix", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.text.input.internal.h0 */
/* loaded from: classes.dex */
public final class C2448h0 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final TransformedTextFieldState textFieldState;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final TextLayoutState textLayoutState;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC2491q composeImm;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC84103o0 monitorScope;

    /* renamed from: e, reason: from kotlin metadata */
    public boolean monitorEnabled;

    /* renamed from: f, reason: from kotlin metadata */
    public boolean hasPendingImmediateRequest;

    /* renamed from: g, reason: from kotlin metadata */
    public InterfaceC84046b2 monitorJob;

    /* renamed from: h, reason: from kotlin metadata */
    public boolean includeInsertionMarker;

    /* renamed from: i, reason: from kotlin metadata */
    public boolean includeCharacterBounds;

    /* renamed from: j, reason: from kotlin metadata */
    public boolean includeEditorBounds;

    /* renamed from: k, reason: from kotlin metadata */
    public boolean includeLineBounds;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final CursorAnchorInfo.Builder builder = new CursorAnchorInfo.Builder();

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final float[] matrix = C3171f1.m13282c(null, 1, null);

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final Matrix androidMatrix = new Matrix();

    /* compiled from: CursorAnchorInfoController.android.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.foundation.text.input.internal.CursorAnchorInfoController$startOrStopMonitoring$1", m123675f = "CursorAnchorInfoController.android.kt", m123676l = {155}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.foundation.text.input.internal.h0$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f12730d;

        /* compiled from: CursorAnchorInfoController.android.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroid/view/inputmethod/CursorAnchorInfo;", "g", "()Landroid/view/inputmethod/CursorAnchorInfo;"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.foundation.text.input.internal.h0$a$a, reason: collision with other inner class name */
        public static final class C89125a extends Lambda implements Function0<CursorAnchorInfo> {

            /* renamed from: d */
            public final /* synthetic */ C2448h0 f12732d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C89125a(C2448h0 c2448h0) {
                super(0);
                this.f12732d = c2448h0;
            }

            @Override // kotlin.jvm.functions.Function0
            /* renamed from: g, reason: merged with bridge method [inline-methods] */
            public final CursorAnchorInfo invoke() {
                return this.f12732d.m9405c();
            }
        }

        /* compiled from: CursorAnchorInfoController.android.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroid/view/inputmethod/CursorAnchorInfo;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/view/inputmethod/CursorAnchorInfo;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.foundation.text.input.internal.h0$a$b */
        public static final class b<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ C2448h0 f12733d;

            public b(C2448h0 c2448h0) {
                this.f12733d = c2448h0;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(@NotNull CursorAnchorInfo cursorAnchorInfo, @NotNull Continuation<? super Unit> continuation) {
                this.f12733d.composeImm.updateCursorAnchorInfo(cursorAnchorInfo);
                return Unit.f159932a;
            }
        }

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return C2448h0.this.new a(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f12730d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5604i interfaceC5604iM25652C = C5608k.m25652C(C5608k.m25710w(C53493s2.m167632s(new C89125a(C2448h0.this)), 1));
                b bVar = new b(C2448h0.this);
                this.f12730d = 1;
                if (interfaceC5604iM25652C.collect(bVar, this) == objM68194g) {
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

    public C2448h0(@NotNull TransformedTextFieldState transformedTextFieldState, @NotNull TextLayoutState textLayoutState, @NotNull InterfaceC2491q interfaceC2491q, @NotNull InterfaceC84103o0 interfaceC84103o0) {
        this.textFieldState = transformedTextFieldState;
        this.textLayoutState = textLayoutState;
        this.composeImm = interfaceC2491q;
        this.monitorScope = interfaceC84103o0;
    }

    /* renamed from: c */
    public final CursorAnchorInfo m9405c() {
        InterfaceC3348w interfaceC3348wM9112d;
        InterfaceC3348w interfaceC3348wM9113e;
        TextLayoutResult textLayoutResultM9114f;
        InterfaceC3348w interfaceC3348wM9117j = this.textLayoutState.m9117j();
        if (interfaceC3348wM9117j != null) {
            if (!interfaceC3348wM9117j.isAttached()) {
                interfaceC3348wM9117j = null;
            }
            if (interfaceC3348wM9117j != null && (interfaceC3348wM9112d = this.textLayoutState.m9112d()) != null) {
                if (!interfaceC3348wM9112d.isAttached()) {
                    interfaceC3348wM9112d = null;
                }
                if (interfaceC3348wM9112d != null && (interfaceC3348wM9113e = this.textLayoutState.m9113e()) != null) {
                    if (!interfaceC3348wM9113e.isAttached()) {
                        interfaceC3348wM9113e = null;
                    }
                    if (interfaceC3348wM9113e == null || (textLayoutResultM9114f = this.textLayoutState.m9114f()) == null) {
                        return null;
                    }
                    C5808d c5808dM9143l = this.textFieldState.m9143l();
                    C3171f1.m13287h(this.matrix);
                    interfaceC3348wM9117j.mo14049P0(this.matrix);
                    C3181i.m13362a(this.androidMatrix, this.matrix);
                    C21063i c21063iM10135i = C2609i0.m10135i(interfaceC3348wM9112d);
                    C21061g.Companion companion = C21061g.INSTANCE;
                    return C2443g0.m9386b(this.builder, c5808dM9143l, c5808dM9143l.getSelection(), c5808dM9143l.getComposition(), textLayoutResultM9114f, this.androidMatrix, c21063iM10135i.m61917B(interfaceC3348wM9117j.mo14058s0(interfaceC3348wM9112d, companion.m61908c())), C2609i0.m10135i(interfaceC3348wM9113e).m61917B(interfaceC3348wM9117j.mo14058s0(interfaceC3348wM9113e, companion.m61908c())), this.includeInsertionMarker, this.includeCharacterBounds, this.includeEditorBounds, this.includeLineBounds);
                }
            }
        }
        return null;
    }

    /* renamed from: d */
    public final void m9406d(int cursorUpdateMode) {
        C2448h0 c2448h0;
        boolean z14;
        boolean z15;
        boolean z16;
        boolean z17;
        boolean z18 = false;
        boolean z19 = (cursorUpdateMode & 1) != 0;
        boolean z24 = (cursorUpdateMode & 2) != 0;
        int i14 = Build.VERSION.SDK_INT;
        if (i14 >= 33) {
            boolean z25 = (cursorUpdateMode & 16) != 0;
            boolean z26 = (cursorUpdateMode & 8) != 0;
            boolean z27 = (cursorUpdateMode & 4) != 0;
            if (i14 >= 34 && (cursorUpdateMode & 32) != 0) {
                z18 = true;
            }
            if (z25 || z26 || z27 || z18) {
                z15 = z18;
                z14 = z27;
                z17 = z26;
                z16 = z25;
                c2448h0 = this;
            } else {
                c2448h0 = this;
                if (i14 >= 34) {
                    z16 = true;
                    z17 = true;
                    z14 = true;
                    z15 = true;
                } else {
                    z15 = z18;
                    z16 = true;
                    z17 = true;
                    z14 = true;
                }
            }
        } else {
            c2448h0 = this;
            z14 = false;
            z15 = false;
            z16 = true;
            z17 = true;
        }
        c2448h0.m9407e(z19, z24, z16, z17, z14, z15);
    }

    /* renamed from: e */
    public final void m9407e(boolean immediate, boolean monitor, boolean includeInsertionMarker, boolean includeCharacterBounds, boolean includeEditorBounds, boolean includeLineBounds) {
        this.includeInsertionMarker = includeInsertionMarker;
        this.includeCharacterBounds = includeCharacterBounds;
        this.includeEditorBounds = includeEditorBounds;
        this.includeLineBounds = includeLineBounds;
        if (immediate) {
            this.hasPendingImmediateRequest = true;
            CursorAnchorInfo cursorAnchorInfoM9405c = m9405c();
            if (cursorAnchorInfoM9405c != null) {
                this.composeImm.updateCursorAnchorInfo(cursorAnchorInfoM9405c);
            }
        }
        this.monitorEnabled = monitor;
        m9408f();
    }

    /* renamed from: f */
    public final void m9408f() {
        if (!this.monitorEnabled) {
            InterfaceC84046b2 interfaceC84046b2 = this.monitorJob;
            if (interfaceC84046b2 != null) {
                InterfaceC84046b2.a.m264439a(interfaceC84046b2, null, 1, null);
            }
            this.monitorJob = null;
            return;
        }
        InterfaceC84046b2 interfaceC84046b22 = this.monitorJob;
        if (interfaceC84046b22 == null || !interfaceC84046b22.mo264413a()) {
            this.monitorJob = C84086k.m264625d(this.monitorScope, null, EnumC84111q0.f346806g, new a(null), 1, null);
        }
    }
}
