package androidx.compose.foundation.text.input.internal;

import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.gestures.EnumC1906c0;
import androidx.compose.foundation.text.input.internal.selection.AndroidTextFieldMagnifier_androidKt;
import androidx.compose.foundation.text.input.internal.selection.TextFieldMagnifierNode;
import androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState;
import androidx.compose.foundation.text.selection.C2633u0;
import androidx.compose.foundation.text.selection.SelectionColors;
import androidx.compose.p019ui.graphics.AbstractC3154b0;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.graphics.InterfaceC3195l1;
import androidx.compose.p019ui.layout.AbstractC3298c1;
import androidx.compose.p019ui.layout.InterfaceC3318j0;
import androidx.compose.p019ui.layout.InterfaceC3324l0;
import androidx.compose.p019ui.layout.InterfaceC3327m0;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.p019ui.platform.InterfaceC3485j3;
import aw3.C5608k;
import aw3.InterfaceC5604i;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ListElement;
import du3.C23268a;
import kotlin.C53493s2;
import kotlin.Metadata;
import kotlin.Pair;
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
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p031b0.C5808d;
import p031b0.C5812h;
import p165d1.C21063i;
import p226f1.InterfaceC26241c;
import p226f1.InterfaceC26244f;
import p396l2.C42753b;
import p501p1.AbstractC59275j;
import p501p1.C59263f;
import p501p1.C59312z;
import p501p1.InterfaceC59260e;
import p501p1.InterfaceC59268g1;
import p501p1.InterfaceC59290o;
import p501p1.InterfaceC59294q;
import p501p1.InterfaceC59308x;
import p659v1.InterfaceC77038w;
import p724x1.C81431s0;
import p724x1.C81433t0;
import p724x1.TextLayoutResult;
import xv3.C84086k;
import xv3.InterfaceC84046b2;
import xv3.InterfaceC84103o0;

/* compiled from: TextFieldCoreModifier.kt */
@Metadata(m122959d1 = {"\u0000Ü\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u0006BO\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0012\u001a\u00020\u0007\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJU\u0010\u001c\u001a\u00020\u00192\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u001c\u0010\u0018J&\u0010%\u001a\u00020\"*\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 H\u0016ø\u0001\u0000¢\u0006\u0004\b#\u0010$J\u0013\u0010'\u001a\u00020\u0019*\u00020&H\u0016¢\u0006\u0004\b'\u0010(J\u0017\u0010+\u001a\u00020\u00192\u0006\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b+\u0010,J\u0013\u0010.\u001a\u00020\u0019*\u00020-H\u0016¢\u0006\u0004\b.\u0010/J&\u00100\u001a\u00020\"*\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 H\u0002ø\u0001\u0000¢\u0006\u0004\b0\u0010$J&\u00101\u001a\u00020\"*\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 H\u0002ø\u0001\u0000¢\u0006\u0004\b1\u0010$J\"\u00106\u001a\u0002042\u0006\u00103\u001a\u0002022\u0006\u00105\u001a\u000204H\u0002ø\u0001\u0000¢\u0006\u0004\b6\u00107J6\u0010=\u001a\u00020\u0019*\u0002082\u0006\u00109\u001a\u0002042\u0006\u0010:\u001a\u0002042\u0006\u00103\u001a\u0002022\u0006\u0010<\u001a\u00020;H\u0002ø\u0001\u0000¢\u0006\u0004\b=\u0010>J&\u0010C\u001a\u00020\u0019*\u00020?2\u0006\u0010@\u001a\u0002022\u0006\u0010B\u001a\u00020AH\u0002ø\u0001\u0000¢\u0006\u0004\bC\u0010DJ/\u0010H\u001a\u00020\u0019*\u00020?2\u0012\u0010G\u001a\u000e\u0012\u0004\u0012\u00020F\u0012\u0004\u0012\u0002020E2\u0006\u0010B\u001a\u00020AH\u0002¢\u0006\u0004\bH\u0010IJ\u001b\u0010J\u001a\u00020\u0019*\u00020?2\u0006\u0010B\u001a\u00020AH\u0002¢\u0006\u0004\bJ\u0010KJ\u0013\u0010L\u001a\u00020\u0019*\u00020?H\u0002¢\u0006\u0004\bL\u0010MJ\u000f\u0010N\u001a\u00020\u0019H\u0002¢\u0006\u0004\bN\u0010\u001bR\u0016\u0010\b\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010PR\u0016\u0010\t\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010PR\u0016\u0010\u000b\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010SR\u0016\u0010\r\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010UR\u0016\u0010\u000f\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010WR\u0016\u0010\u0011\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010YR\u0016\u0010\u0012\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010PR\u0016\u0010\u0014\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010\\R\u0016\u0010\u0016\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010^R\u0014\u0010b\u001a\u00020_8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b`\u0010aR\u0018\u0010f\u001a\u0004\u0018\u00010c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010eR\u001e\u0010i\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\bg\u0010hR\u0016\u0010m\u001a\u00020j8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bk\u0010lR\u0016\u0010p\u001a\u0002048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bn\u0010oR\u0014\u0010t\u001a\u00020q8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\br\u0010sR\u0014\u0010w\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bu\u0010v\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006x"}, m122960d2 = {"Landroidx/compose/foundation/text/input/internal/d3;", "Lp1/j;", "Lp1/x;", "Lp1/o;", "Lp1/e;", "Lp1/q;", "Lp1/g1;", "", "isFocused", "isDragHovered", "Landroidx/compose/foundation/text/input/internal/TextLayoutState;", "textLayoutState", "Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;", "textFieldState", "Landroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState;", "textFieldSelectionState", "Landroidx/compose/ui/graphics/b0;", "cursorBrush", "writeable", "Landroidx/compose/foundation/ScrollState;", "scrollState", "Landroidx/compose/foundation/gestures/c0;", ListElement.JSON_PROPERTY_ORIENTATION, "<init>", "(ZZLandroidx/compose/foundation/text/input/internal/TextLayoutState;Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;Landroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState;Landroidx/compose/ui/graphics/b0;ZLandroidx/compose/foundation/ScrollState;Landroidx/compose/foundation/gestures/c0;)V", "", "onAttach", "()V", "V1", "Landroidx/compose/ui/layout/m0;", "Landroidx/compose/ui/layout/j0;", "measurable", "Ll2/b;", "constraints", "Landroidx/compose/ui/layout/l0;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/m0;Landroidx/compose/ui/layout/j0;J)Landroidx/compose/ui/layout/l0;", "measure", "Lf1/c;", "draw", "(Lf1/c;)V", "Landroidx/compose/ui/layout/w;", "coordinates", "onGloballyPositioned", "(Landroidx/compose/ui/layout/w;)V", "Lv1/w;", "applySemantics", "(Lv1/w;)V", "T1", "S1", "Lx1/t0;", "currSelection", "", "currTextLayoutSize", "M1", "(JI)I", "Ll2/d;", "containerSize", "textLayoutSize", "Ll2/t;", "layoutDirection", "W1", "(Ll2/d;IIJLl2/t;)V", "Lf1/f;", "selection", "Lx1/o0;", "textLayoutResult", "P1", "(Lf1/f;JLx1/o0;)V", "Lkotlin/Pair;", "Lb0/h;", "highlight", "O1", "(Lf1/f;Lkotlin/Pair;Lx1/o0;)V", "Q1", "(Lf1/f;Lx1/o0;)V", "N1", "(Lf1/f;)V", "U1", "d", "Z", "e", PhoneLaunchActivity.TAG, "Landroidx/compose/foundation/text/input/internal/TextLayoutState;", "g", "Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;", "h", "Landroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState;", "i", "Landroidx/compose/ui/graphics/b0;", "j", "k", "Landroidx/compose/foundation/ScrollState;", "l", "Landroidx/compose/foundation/gestures/c0;", "Landroidx/compose/foundation/text/input/internal/CursorAnimationState;", "m", "Landroidx/compose/foundation/text/input/internal/CursorAnimationState;", "cursorAnimation", "Lxv3/b2;", "n", "Lxv3/b2;", "changeObserverJob", "o", "Lx1/t0;", "previousSelection", "Ld1/i;", "p", "Ld1/i;", "previousCursorRect", "q", "I", "previousTextLayoutSize", "Landroidx/compose/foundation/text/input/internal/selection/TextFieldMagnifierNode;", "r", "Landroidx/compose/foundation/text/input/internal/selection/TextFieldMagnifierNode;", "textFieldMagnifierNode", "R1", "()Z", "showCursor", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.text.input.internal.d3 */
/* loaded from: classes.dex */
public final class C2431d3 extends AbstractC59275j implements InterfaceC59308x, InterfaceC59290o, InterfaceC59260e, InterfaceC59294q, InterfaceC59268g1 {

    /* renamed from: d, reason: from kotlin metadata */
    public boolean isFocused;

    /* renamed from: e, reason: from kotlin metadata */
    public boolean isDragHovered;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public TextLayoutState textLayoutState;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public TransformedTextFieldState textFieldState;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public TextFieldSelectionState textFieldSelectionState;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public AbstractC3154b0 cursorBrush;

    /* renamed from: j, reason: from kotlin metadata */
    public boolean writeable;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public ScrollState scrollState;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public EnumC1906c0 orientation;

    /* renamed from: n, reason: from kotlin metadata */
    public InterfaceC84046b2 changeObserverJob;

    /* renamed from: o, reason: from kotlin metadata */
    public C81433t0 previousSelection;

    /* renamed from: q, reason: from kotlin metadata */
    public int previousTextLayoutSize;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final TextFieldMagnifierNode textFieldMagnifierNode;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final CursorAnimationState cursorAnimation = new CursorAnimationState();

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public C21063i previousCursorRect = new C21063i(-1.0f, -1.0f, -1.0f, -1.0f);

    /* compiled from: TextFieldCoreModifier.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/layout/c1$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/c1$a;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.input.internal.d3$a */
    public static final class a extends Lambda implements Function1<AbstractC3298c1.a, Unit> {

        /* renamed from: e */
        public final /* synthetic */ InterfaceC3327m0 f12595e;

        /* renamed from: f */
        public final /* synthetic */ int f12596f;

        /* renamed from: g */
        public final /* synthetic */ AbstractC3298c1 f12597g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC3327m0 interfaceC3327m0, int i14, AbstractC3298c1 abstractC3298c1) {
            super(1);
            this.f12595e = interfaceC3327m0;
            this.f12596f = i14;
            this.f12597g = abstractC3298c1;
        }

        /* renamed from: a */
        public final void m9257a(@NotNull AbstractC3298c1.a aVar) {
            C2431d3.this.m9256W1(this.f12595e, this.f12596f, this.f12597g.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), C2431d3.this.textFieldState.m9143l().getSelection(), this.f12595e.getLayoutDirection());
            AbstractC3298c1.a.m14006m(aVar, this.f12597g, -C2431d3.this.scrollState.m6678j(), 0, 0.0f, 4, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC3298c1.a aVar) {
            m9257a(aVar);
            return Unit.f159932a;
        }
    }

    /* compiled from: TextFieldCoreModifier.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/layout/c1$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/c1$a;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.input.internal.d3$b */
    public static final class b extends Lambda implements Function1<AbstractC3298c1.a, Unit> {

        /* renamed from: e */
        public final /* synthetic */ InterfaceC3327m0 f12599e;

        /* renamed from: f */
        public final /* synthetic */ int f12600f;

        /* renamed from: g */
        public final /* synthetic */ AbstractC3298c1 f12601g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC3327m0 interfaceC3327m0, int i14, AbstractC3298c1 abstractC3298c1) {
            super(1);
            this.f12599e = interfaceC3327m0;
            this.f12600f = i14;
            this.f12601g = abstractC3298c1;
        }

        /* renamed from: a */
        public final void m9258a(@NotNull AbstractC3298c1.a aVar) {
            C2431d3.this.m9256W1(this.f12599e, this.f12600f, this.f12601g.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), C2431d3.this.textFieldState.m9143l().getSelection(), this.f12599e.getLayoutDirection());
            AbstractC3298c1.a.m14006m(aVar, this.f12601g, 0, -C2431d3.this.scrollState.m6678j(), 0.0f, 4, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC3298c1.a aVar) {
            m9258a(aVar);
            return Unit.f159932a;
        }
    }

    /* compiled from: TextFieldCoreModifier.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.foundation.text.input.internal.TextFieldCoreModifierNode$startCursorJob$1", m123675f = "TextFieldCoreModifier.kt", m123676l = {563}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.foundation.text.input.internal.d3$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f12602d;

        /* compiled from: TextFieldCoreModifier.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "g", "()Ljava/lang/Integer;"}, m122961k = 3, m122962mv = {1, 8, 0})
        @SourceDebugExtension
        /* renamed from: androidx.compose.foundation.text.input.internal.d3$c$a */
        public static final class a extends Lambda implements Function0<Integer> {

            /* renamed from: d */
            public final /* synthetic */ C2431d3 f12604d;

            /* renamed from: e */
            public final /* synthetic */ Ref.IntRef f12605e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C2431d3 c2431d3, Ref.IntRef intRef) {
                super(0);
                this.f12604d = c2431d3;
                this.f12605e = intRef;
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            /* renamed from: g, reason: merged with bridge method [inline-methods] */
            public final Integer invoke() {
                this.f12604d.textFieldState.m9143l();
                Integer numValueOf = Integer.valueOf(((this.f12604d.getIsAttached() && ((InterfaceC3485j3) C59263f.m185257a(this.f12604d, C3448c1.m14940u())).mo15097a()) ? 1 : 2) * this.f12605e.f160326d);
                this.f12605e.f160326d *= -1;
                return numValueOf;
            }
        }

        /* compiled from: TextFieldCoreModifier.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, m122960d2 = {"<anonymous>", "", "isWindowFocused", ""}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
        @DebugMetadata(m123674c = "androidx.compose.foundation.text.input.internal.TextFieldCoreModifierNode$startCursorJob$1$2", m123675f = "TextFieldCoreModifier.kt", m123676l = {565}, m123677m = "invokeSuspend")
        /* renamed from: androidx.compose.foundation.text.input.internal.d3$c$b */
        public static final class b extends SuspendLambda implements Function2<Integer, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f12606d;

            /* renamed from: e */
            public /* synthetic */ int f12607e;

            /* renamed from: f */
            public final /* synthetic */ C2431d3 f12608f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(C2431d3 c2431d3, Continuation<? super b> continuation) {
                super(2, continuation);
                this.f12608f = c2431d3;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                b bVar = new b(this.f12608f, continuation);
                bVar.f12607e = ((Number) obj).intValue();
                return bVar;
            }

            public final Object invoke(int i14, Continuation<? super Unit> continuation) {
                return ((b) create(Integer.valueOf(i14), continuation)).invokeSuspend(Unit.f159932a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f12606d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    if (Math.abs(this.f12607e) == 1) {
                        CursorAnimationState cursorAnimationState = this.f12608f.cursorAnimation;
                        this.f12606d = 1;
                        if (cursorAnimationState.m9107f(this) == objM68194g) {
                            return objM68194g;
                        }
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
            public /* bridge */ /* synthetic */ Object invoke(Integer num, Continuation<? super Unit> continuation) {
                return invoke(num.intValue(), continuation);
            }
        }

        public c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return C2431d3.this.new c(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f12602d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                Ref.IntRef intRef = new Ref.IntRef();
                intRef.f160326d = 1;
                InterfaceC5604i interfaceC5604iM167632s = C53493s2.m167632s(new a(C2431d3.this, intRef));
                b bVar = new b(C2431d3.this, null);
                this.f12602d = 1;
                if (C5608k.m25696k(interfaceC5604iM167632s, bVar, this) == objM68194g) {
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
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: TextFieldCoreModifier.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.foundation.text.input.internal.TextFieldCoreModifierNode$updateScrollState$1", m123675f = "TextFieldCoreModifier.kt", m123676l = {448, 451}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.foundation.text.input.internal.d3$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f12609d;

        /* renamed from: f */
        public final /* synthetic */ float f12611f;

        /* renamed from: g */
        public final /* synthetic */ C21063i f12612g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(float f14, C21063i c21063i, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f12611f = f14;
            this.f12612g = c21063i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return C2431d3.this.new d(this.f12611f, this.f12612g, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0048, code lost:
        
            if (r5.mo8647a(r1, r4) == r0) goto L15;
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
                int r1 = r4.f12609d
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.m122984b(r5)
                goto L4b
            L12:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L1a:
                kotlin.ResultKt.m122984b(r5)
                goto L36
            L1e:
                kotlin.ResultKt.m122984b(r5)
                androidx.compose.foundation.text.input.internal.d3 r5 = androidx.compose.foundation.text.input.internal.C2431d3.this
                androidx.compose.foundation.ScrollState r5 = androidx.compose.foundation.text.input.internal.C2431d3.m9242I1(r5)
                float r1 = r4.f12611f
                float r1 = androidx.compose.foundation.text.input.internal.C2426c3.m9234c(r1)
                r4.f12609d = r3
                java.lang.Object r5 = androidx.compose.foundation.gestures.C1914g0.m6876c(r5, r1, r4)
                if (r5 != r0) goto L36
                goto L4a
            L36:
                androidx.compose.foundation.text.input.internal.d3 r5 = androidx.compose.foundation.text.input.internal.C2431d3.this
                androidx.compose.foundation.text.input.internal.TextLayoutState r5 = androidx.compose.foundation.text.input.internal.C2431d3.m9244K1(r5)
                androidx.compose.foundation.relocation.b r5 = r5.getBringIntoViewRequester()
                d1.i r1 = r4.f12612g
                r4.f12609d = r2
                java.lang.Object r4 = r5.mo8647a(r1, r4)
                if (r4 != r0) goto L4b
            L4a:
                return r0
            L4b:
                kotlin.Unit r4 = kotlin.Unit.f159932a
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.input.internal.C2431d3.d.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public C2431d3(boolean z14, boolean z15, @NotNull TextLayoutState textLayoutState, @NotNull TransformedTextFieldState transformedTextFieldState, @NotNull TextFieldSelectionState textFieldSelectionState, @NotNull AbstractC3154b0 abstractC3154b0, boolean z16, @NotNull ScrollState scrollState, @NotNull EnumC1906c0 enumC1906c0) {
        this.isFocused = z14;
        this.isDragHovered = z15;
        this.textLayoutState = textLayoutState;
        this.textFieldState = transformedTextFieldState;
        this.textFieldSelectionState = textFieldSelectionState;
        this.cursorBrush = abstractC3154b0;
        this.writeable = z16;
        this.scrollState = scrollState;
        this.orientation = enumC1906c0;
        this.textFieldMagnifierNode = (TextFieldMagnifierNode) delegate(AndroidTextFieldMagnifier_androidKt.m9617a(this.textFieldState, this.textFieldSelectionState, this.textLayoutState, this.isFocused || this.isDragHovered));
    }

    /* renamed from: M1 */
    public final int m9246M1(long currSelection, int currTextLayoutSize) {
        C81433t0 c81433t0 = this.previousSelection;
        if (c81433t0 == null || C81433t0.m257762i(currSelection) != C81433t0.m257762i(c81433t0.getPackedValue())) {
            return C81433t0.m257762i(currSelection);
        }
        C81433t0 c81433t02 = this.previousSelection;
        if (c81433t02 == null || C81433t0.m257767n(currSelection) != C81433t0.m257767n(c81433t02.getPackedValue())) {
            return C81433t0.m257767n(currSelection);
        }
        if (currTextLayoutSize != this.previousTextLayoutSize) {
            return C81433t0.m257767n(currSelection);
        }
        return -1;
    }

    /* renamed from: N1 */
    public final void m9247N1(InterfaceC26244f interfaceC26244f) {
        float fM9105d = this.cursorAnimation.m9105d();
        if (fM9105d != 0.0f && m9251R1()) {
            C21063i c21063iM9684T = this.textFieldSelectionState.m9684T();
            InterfaceC26244f.m77883R(interfaceC26244f, this.cursorBrush, c21063iM9684T.m61934s(), c21063iM9684T.m61925j(), c21063iM9684T.m61937v(), 0, null, fM9105d, null, 0, 432, null);
        }
    }

    /* renamed from: O1 */
    public final void m9248O1(InterfaceC26244f interfaceC26244f, Pair<C5812h, C81433t0> pair, TextLayoutResult textLayoutResult) {
        int value = pair.m122967a().getValue();
        long packedValue = pair.m122968b().getPackedValue();
        if (C81433t0.m257761h(packedValue)) {
            return;
        }
        InterfaceC3195l1 interfaceC3195l1M257714z = textLayoutResult.m257714z(C81433t0.m257765l(packedValue), C81433t0.m257764k(packedValue));
        if (!C5812h.m26289f(value, C5812h.INSTANCE.m26293a())) {
            InterfaceC26244f.m77891r1(interfaceC26244f, interfaceC3195l1M257714z, ((SelectionColors) C59263f.m185257a(this, C2633u0.m10327b())).getSelectionBackgroundColor(), 0.0f, null, null, 0, 60, null);
            return;
        }
        AbstractC3154b0 abstractC3154b0M257815g = textLayoutResult.getLayoutInput().getStyle().m257815g();
        if (abstractC3154b0M257815g != null) {
            InterfaceC26244f.m77880N(interfaceC26244f, interfaceC3195l1M257714z, abstractC3154b0M257815g, 0.2f, null, null, 0, 56, null);
            return;
        }
        long jM257816h = textLayoutResult.getLayoutInput().getStyle().m257816h();
        if (jM257816h == 16) {
            jM257816h = Color.INSTANCE.m13131a();
        }
        long j14 = jM257816h;
        InterfaceC26244f.m77891r1(interfaceC26244f, interfaceC3195l1M257714z, Color.m13120n(j14, Color.m13123q(j14) * 0.2f, 0.0f, 0.0f, 0.0f, 14, null), 0.0f, null, null, 0, 60, null);
    }

    /* renamed from: P1 */
    public final void m9249P1(InterfaceC26244f interfaceC26244f, long j14, TextLayoutResult textLayoutResult) {
        int iM257765l = C81433t0.m257765l(j14);
        int iM257764k = C81433t0.m257764k(j14);
        if (iM257765l != iM257764k) {
            InterfaceC26244f.m77891r1(interfaceC26244f, textLayoutResult.m257714z(iM257765l, iM257764k), ((SelectionColors) C59263f.m185257a(this, C2633u0.m10327b())).getSelectionBackgroundColor(), 0.0f, null, null, 0, 60, null);
        }
    }

    /* renamed from: Q1 */
    public final void m9250Q1(InterfaceC26244f interfaceC26244f, TextLayoutResult textLayoutResult) throws Throwable {
        C81431s0.f336546a.m257751a(interfaceC26244f.getDrawContext().mo77857b(), textLayoutResult);
    }

    /* renamed from: R1 */
    public final boolean m9251R1() {
        if (this.writeable) {
            return (this.isFocused || this.isDragHovered) && C2426c3.m9236e(this.cursorBrush);
        }
        return false;
    }

    /* renamed from: S1 */
    public final InterfaceC3324l0 m9252S1(InterfaceC3327m0 interfaceC3327m0, InterfaceC3318j0 interfaceC3318j0, long j14) {
        AbstractC3298c1 abstractC3298c1Mo14089Y0 = interfaceC3318j0.mo14089Y0(C42753b.m134719d(j14, 0, Integer.MAX_VALUE, 0, 0, 13, null));
        int iMin = Math.min(abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), C42753b.m134727l(j14));
        return InterfaceC3327m0.m14130T0(interfaceC3327m0, iMin, abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), null, new a(interfaceC3327m0, iMin, abstractC3298c1Mo14089Y0), 4, null);
    }

    /* renamed from: T1 */
    public final InterfaceC3324l0 m9253T1(InterfaceC3327m0 interfaceC3327m0, InterfaceC3318j0 interfaceC3318j0, long j14) {
        AbstractC3298c1 abstractC3298c1Mo14089Y0 = interfaceC3318j0.mo14089Y0(C42753b.m134719d(j14, 0, 0, 0, Integer.MAX_VALUE, 7, null));
        int iMin = Math.min(abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), C42753b.m134726k(j14));
        return InterfaceC3327m0.m14130T0(interfaceC3327m0, abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), iMin, null, new b(interfaceC3327m0, iMin, abstractC3298c1Mo14089Y0), 4, null);
    }

    /* renamed from: U1 */
    public final void m9254U1() {
        this.changeObserverJob = C84086k.m264625d(getCoroutineScope(), null, null, new c(null), 3, null);
    }

    /* renamed from: V1 */
    public final void m9255V1(boolean isFocused, boolean isDragHovered, @NotNull TextLayoutState textLayoutState, @NotNull TransformedTextFieldState textFieldState, @NotNull TextFieldSelectionState textFieldSelectionState, @NotNull AbstractC3154b0 cursorBrush, boolean writeable, @NotNull ScrollState scrollState, @NotNull EnumC1906c0 orientation) {
        boolean zM9251R1 = m9251R1();
        boolean z14 = this.isFocused;
        TransformedTextFieldState transformedTextFieldState = this.textFieldState;
        TextLayoutState textLayoutState2 = this.textLayoutState;
        TextFieldSelectionState textFieldSelectionState2 = this.textFieldSelectionState;
        ScrollState scrollState2 = this.scrollState;
        this.isFocused = isFocused;
        this.isDragHovered = isDragHovered;
        this.textLayoutState = textLayoutState;
        this.textFieldState = textFieldState;
        this.textFieldSelectionState = textFieldSelectionState;
        this.cursorBrush = cursorBrush;
        this.writeable = writeable;
        this.scrollState = scrollState;
        this.orientation = orientation;
        this.textFieldMagnifierNode.update(textFieldState, textFieldSelectionState, textLayoutState, isFocused || isDragHovered);
        if (!m9251R1()) {
            InterfaceC84046b2 interfaceC84046b2 = this.changeObserverJob;
            if (interfaceC84046b2 != null) {
                InterfaceC84046b2.a.m264439a(interfaceC84046b2, null, 1, null);
            }
            this.changeObserverJob = null;
            this.cursorAnimation.m9104c();
        } else if (!z14 || !Intrinsics.m123810e(transformedTextFieldState, textFieldState) || !zM9251R1) {
            m9254U1();
        }
        if (Intrinsics.m123810e(transformedTextFieldState, textFieldState) && Intrinsics.m123810e(textLayoutState2, textLayoutState) && Intrinsics.m123810e(textFieldSelectionState2, textFieldSelectionState) && Intrinsics.m123810e(scrollState2, scrollState)) {
            return;
        }
        C59312z.m185495b(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x008f  */
    /* renamed from: W1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m9256W1(p396l2.InterfaceC42755d r9, int r10, int r11, long r12, p396l2.EnumC42771t r14) {
        /*
            r8 = this;
            int r0 = r11 - r10
            androidx.compose.foundation.ScrollState r1 = r8.scrollState
            r1.m6680l(r0)
            int r0 = r8.m9246M1(r12, r11)
            if (r0 < 0) goto Lc6
            boolean r1 = r8.m9251R1()
            if (r1 != 0) goto L15
            goto Lc6
        L15:
            androidx.compose.foundation.text.input.internal.TextLayoutState r1 = r8.textLayoutState
            x1.o0 r1 = r1.m9114f()
            if (r1 != 0) goto L1f
            goto Lc6
        L1f:
            kotlin.ranges.IntRange r2 = new kotlin.ranges.IntRange
            x1.n0 r3 = r1.getLayoutInput()
            x1.d r3 = r3.getText()
            int r3 = r3.length()
            r4 = 0
            r2.<init>(r4, r3)
            int r0 = kotlin.ranges.C41123b.m123980r(r0, r2)
            d1.i r0 = r1.m257694e(r0)
            l2.t r1 = p396l2.EnumC42771t.Rtl
            r2 = 1
            if (r14 != r1) goto L40
            r14 = r2
            goto L41
        L40:
            r14 = r4
        L41:
            d1.i r9 = androidx.compose.foundation.text.input.internal.C2426c3.m9232a(r9, r0, r14, r11)
            float r14 = r9.m61930o()
            d1.i r1 = r8.previousCursorRect
            float r1 = r1.m61930o()
            int r14 = (r14 > r1 ? 1 : (r14 == r1 ? 0 : -1))
            if (r14 != 0) goto L65
            float r14 = r9.m61933r()
            d1.i r1 = r8.previousCursorRect
            float r1 = r1.m61933r()
            int r14 = (r14 > r1 ? 1 : (r14 == r1 ? 0 : -1))
            if (r14 != 0) goto L65
            int r14 = r8.previousTextLayoutSize
            if (r11 == r14) goto Lc6
        L65:
            androidx.compose.foundation.gestures.c0 r14 = r8.orientation
            androidx.compose.foundation.gestures.c0 r1 = androidx.compose.foundation.gestures.EnumC1906c0.Vertical
            if (r14 != r1) goto L6c
            r4 = r2
        L6c:
            if (r4 == 0) goto L73
            float r14 = r9.m61933r()
            goto L77
        L73:
            float r14 = r9.m61930o()
        L77:
            if (r4 == 0) goto L7e
            float r1 = r9.m61924i()
            goto L82
        L7e:
            float r1 = r9.m61931p()
        L82:
            androidx.compose.foundation.ScrollState r2 = r8.scrollState
            int r2 = r2.m6678j()
            int r3 = r2 + r10
            float r3 = (float) r3
            int r4 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r4 <= 0) goto L91
        L8f:
            float r1 = r1 - r3
            goto Laa
        L91:
            float r2 = (float) r2
            int r4 = (r14 > r2 ? 1 : (r14 == r2 ? 0 : -1))
            if (r4 >= 0) goto L9e
            float r5 = r1 - r14
            float r6 = (float) r10
            int r5 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
            if (r5 <= 0) goto L9e
            goto L8f
        L9e:
            if (r4 >= 0) goto La9
            float r1 = r1 - r14
            float r10 = (float) r10
            int r10 = (r1 > r10 ? 1 : (r1 == r10 ? 0 : -1))
            if (r10 > 0) goto La9
            float r1 = r14 - r2
            goto Laa
        La9:
            r1 = 0
        Laa:
            x1.t0 r10 = p724x1.C81433t0.m257755b(r12)
            r8.previousSelection = r10
            r8.previousCursorRect = r9
            r8.previousTextLayoutSize = r11
            xv3.o0 r2 = r8.getCoroutineScope()
            xv3.q0 r4 = xv3.EnumC84111q0.f346806g
            androidx.compose.foundation.text.input.internal.d3$d r5 = new androidx.compose.foundation.text.input.internal.d3$d
            r9 = 0
            r5.<init>(r1, r0, r9)
            r6 = 1
            r7 = 0
            r3 = 0
            xv3.C84078i.m264603d(r2, r3, r4, r5, r6, r7)
        Lc6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.input.internal.C2431d3.m9256W1(l2.d, int, int, long, l2.t):void");
    }

    @Override // p501p1.InterfaceC59268g1
    public void applySemantics(@NotNull InterfaceC77038w interfaceC77038w) {
        this.textFieldMagnifierNode.applySemantics(interfaceC77038w);
    }

    @Override // p501p1.InterfaceC59290o
    public void draw(@NotNull InterfaceC26241c interfaceC26241c) throws Throwable {
        interfaceC26241c.mo77875z0();
        C5808d c5808dM9143l = this.textFieldState.m9143l();
        TextLayoutResult textLayoutResultM9114f = this.textLayoutState.m9114f();
        if (textLayoutResultM9114f == null) {
            return;
        }
        Pair<C5812h, C81433t0> pairM26272d = c5808dM9143l.m26272d();
        if (pairM26272d != null) {
            m9248O1(interfaceC26241c, pairM26272d, textLayoutResultM9114f);
        }
        if (C81433t0.m257761h(c5808dM9143l.getSelection())) {
            m9250Q1(interfaceC26241c, textLayoutResultM9114f);
            if (c5808dM9143l.m26276h()) {
                m9247N1(interfaceC26241c);
            }
        } else {
            if (c5808dM9143l.m26276h()) {
                m9249P1(interfaceC26241c, c5808dM9143l.getSelection(), textLayoutResultM9114f);
            }
            m9250Q1(interfaceC26241c, textLayoutResultM9114f);
        }
        this.textFieldMagnifierNode.draw(interfaceC26241c);
    }

    @Override // p501p1.InterfaceC59308x
    @NotNull
    /* renamed from: measure-3p2s80s */
    public InterfaceC3324l0 mo279706measure3p2s80s(@NotNull InterfaceC3327m0 interfaceC3327m0, @NotNull InterfaceC3318j0 interfaceC3318j0, long j14) {
        return this.orientation == EnumC1906c0.Vertical ? m9253T1(interfaceC3327m0, interfaceC3318j0, j14) : m9252S1(interfaceC3327m0, interfaceC3318j0, j14);
    }

    @Override // androidx.compose.p019ui.Modifier.AbstractC3066a
    public void onAttach() {
        if (this.isFocused && m9251R1()) {
            m9254U1();
        }
    }

    @Override // p501p1.InterfaceC59294q
    public void onGloballyPositioned(@NotNull InterfaceC3348w coordinates) {
        this.textLayoutState.m9120m(coordinates);
        this.textFieldMagnifierNode.onGloballyPositioned(coordinates);
    }
}
