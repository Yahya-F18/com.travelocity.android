package androidx.compose.foundation.text;

import androidx.compose.p019ui.focus.InterfaceC3127m;
import androidx.compose.p019ui.graphics.C3189k;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.graphics.InterfaceC3187j1;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.platform.InterfaceC3514p2;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.HeadingElement;
import io.ably.lib.transport.Defaults;
import kotlin.AbstractC7402n;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53508w1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p166d2.C21159k;
import p166d2.C21173r;
import p166d2.C21188y0;
import p166d2.TextFieldValue;
import p396l2.C42759h;
import p396l2.InterfaceC42755d;
import p724x1.C81400d;
import p724x1.C81433t0;
import p724x1.TextStyle;

/* compiled from: CoreTextField.kt */
@Metadata(m122959d1 = {"\u0000´\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0000\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJl\u0010!\u001a\u00020\u00192\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u00172\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001fø\u0001\u0000¢\u0006\u0004\b!\u0010\"R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u0017\u00105\u001a\u0002008\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R$\u0010=\u001a\u0004\u0018\u0001068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R+\u0010C\u001a\u00020\n2\u0006\u0010>\u001a\u00020\n8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\b?\u0010\f\"\u0004\bA\u0010BR1\u0010J\u001a\u00020D2\u0006\u0010>\u001a\u00020D8F@FX\u0086\u008e\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\bE\u0010@\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR\u0018\u0010M\u001a\u0004\u0018\u00010K8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010LR\u001c\u0010P\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010O0N8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010@R$\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010T\"\u0004\bU\u0010VR+\u0010\\\u001a\u00020W2\u0006\u0010>\u001a\u00020W8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bX\u0010@\u001a\u0004\b7\u0010Y\"\u0004\bZ\u0010[R+\u0010_\u001a\u00020\n2\u0006\u0010>\u001a\u00020\n8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bF\u0010@\u001a\u0004\b]\u0010\f\"\u0004\b^\u0010BR+\u0010c\u001a\u00020\n2\u0006\u0010>\u001a\u00020\n8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b`\u0010@\u001a\u0004\ba\u0010\f\"\u0004\bb\u0010BR+\u0010g\u001a\u00020\n2\u0006\u0010>\u001a\u00020\n8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bd\u0010@\u001a\u0004\be\u0010\f\"\u0004\bf\u0010BR+\u0010j\u001a\u00020\n2\u0006\u0010>\u001a\u00020\n8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b3\u0010@\u001a\u0004\bh\u0010\f\"\u0004\bi\u0010BR$\u0010m\u001a\u00020\n2\u0006\u0010>\u001a\u00020\n8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b*\u0010k\u001a\u0004\bl\u0010\fR+\u0010q\u001a\u00020\n2\u0006\u0010>\u001a\u00020\n8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bn\u0010@\u001a\u0004\bo\u0010\f\"\u0004\bp\u0010BR\u0014\u0010u\u001a\u00020r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bs\u0010tR\"\u0010w\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010vR#\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u00178\u0006¢\u0006\f\n\u0004\b]\u0010v\u001a\u0004\bd\u0010xR#\u0010z\u001a\u000e\u0012\u0004\u0012\u00020y\u0012\u0004\u0012\u00020\u00190\u00178\u0006¢\u0006\f\n\u0004\be\u0010v\u001a\u0004\b`\u0010xR\u0017\u0010~\u001a\u00020{8\u0006¢\u0006\f\n\u0004\ba\u0010|\u001a\u0004\bE\u0010}R*\u0010 \u001a\u00020\u001f8\u0006@\u0006X\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0014\n\u0004\b$\u0010i\u001a\u0004\bn\u0010\u007f\"\u0006\b\u0080\u0001\u0010\u0081\u0001R6\u0010\u0084\u0001\u001a\u00030\u0082\u00012\u0007\u0010>\u001a\u00030\u0082\u00018F@FX\u0086\u008e\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0014\n\u0004\bS\u0010@\u001a\u0004\bs\u0010\u007f\"\u0006\b\u0083\u0001\u0010\u0081\u0001R6\u0010\u0086\u0001\u001a\u00030\u0082\u00012\u0007\u0010>\u001a\u00030\u0082\u00018F@FX\u0086\u008e\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0014\n\u0004\b\u000b\u0010@\u001a\u0004\b1\u0010\u007f\"\u0006\b\u0085\u0001\u0010\u0081\u0001R-\u0010\u008b\u0001\u001a\u0004\u0018\u00010K2\t\u0010\u0087\u0001\u001a\u0004\u0018\u00010K8F@FX\u0086\u000e¢\u0006\u000f\u001a\u0005\bQ\u0010\u0088\u0001\"\u0006\b\u0089\u0001\u0010\u008a\u0001R-\u0010\u008f\u0001\u001a\u0004\u0018\u00010O2\t\u0010\u0087\u0001\u001a\u0004\u0018\u00010O8F@FX\u0086\u000e¢\u0006\u000f\u001a\u0005\bX\u0010\u008c\u0001\"\u0006\b\u008d\u0001\u0010\u008e\u0001\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0090\u0001"}, m122960d2 = {"Landroidx/compose/foundation/text/LegacyTextFieldState;", "", "Landroidx/compose/foundation/text/g0;", "textDelegate", "Ln0/w1;", "recomposeScope", "Landroidx/compose/ui/platform/p2;", "keyboardController", "<init>", "(Landroidx/compose/foundation/text/g0;Ln0/w1;Landroidx/compose/ui/platform/p2;)V", "", "x", "()Z", "Lx1/d;", "untransformedText", "visualText", "Lx1/v0;", HeadingElement.JSON_PROPERTY_TEXT_STYLE, "softWrap", "Ll2/d;", "density", "Lc2/n$b;", "fontFamilyResolver", "Lkotlin/Function1;", "Ld2/q0;", "", "onValueChange", "Landroidx/compose/foundation/text/v;", "keyboardActions", "Landroidx/compose/ui/focus/m;", "focusManager", "Landroidx/compose/ui/graphics/Color;", "selectionBackgroundColor", "N", "(Lx1/d;Lx1/d;Lx1/v0;ZLl2/d;Lc2/n$b;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/text/v;Landroidx/compose/ui/focus/m;J)V", "Landroidx/compose/foundation/text/g0;", Defaults.ABLY_VERSION_PARAM, "()Landroidx/compose/foundation/text/g0;", "setTextDelegate", "(Landroidx/compose/foundation/text/g0;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ln0/w1;", "o", "()Ln0/w1;", "b", "Landroidx/compose/ui/platform/p2;", "h", "()Landroidx/compose/ui/platform/p2;", "Ld2/k;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ld2/k;", "n", "()Ld2/k;", "processor", "Ld2/y0;", "d", "Ld2/y0;", "g", "()Ld2/y0;", "E", "(Ld2/y0;)V", "inputSession", "<set-?>", "e", "Ln0/i1;", "C", "(Z)V", "hasFocus", "Ll2/h;", PhoneLaunchActivity.TAG, "k", "()F", "H", "(F)V", "minHeightForSingleLineField", "Landroidx/compose/ui/layout/w;", "Landroidx/compose/ui/layout/w;", "_layoutCoordinates", "Ln0/i1;", "Landroidx/compose/foundation/text/x0;", "layoutResultState", "i", "Lx1/d;", "w", "()Lx1/d;", "setUntransformedText", "(Lx1/d;)V", "Landroidx/compose/foundation/text/HandleState;", "j", "()Landroidx/compose/foundation/text/HandleState;", "B", "(Landroidx/compose/foundation/text/HandleState;)V", "handleState", "s", "K", "showFloatingToolbar", "l", "u", "M", "showSelectionHandleStart", "m", "t", "L", "showSelectionHandleEnd", "r", "J", "showCursorHandle", "Z", "z", "isLayoutResultStale", "p", "y", "D", "isInTouchMode", "Landroidx/compose/foundation/text/t;", "q", "Landroidx/compose/foundation/text/t;", "keyboardActionRunner", "Lkotlin/jvm/functions/Function1;", "onValueChangeOriginal", "()Lkotlin/jvm/functions/Function1;", "Ld2/r;", "onImeActionPerformed", "Landroidx/compose/ui/graphics/j1;", "Landroidx/compose/ui/graphics/j1;", "()Landroidx/compose/ui/graphics/j1;", "highlightPaint", "()J", "setSelectionBackgroundColor-8_81llA", "(J)V", "Lx1/t0;", "I", "selectionPreviewHighlightRange", "A", "deletionPreviewHighlightRange", "value", "()Landroidx/compose/ui/layout/w;", "F", "(Landroidx/compose/ui/layout/w;)V", "layoutCoordinates", "()Landroidx/compose/foundation/text/x0;", "G", "(Landroidx/compose/foundation/text/x0;)V", "layoutResult", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes.dex */
public final class LegacyTextFieldState {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53508w1 recomposeScope;

    /* renamed from: b, reason: from kotlin metadata */
    public final InterfaceC3514p2 keyboardController;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final C21159k processor = new C21159k();

    /* renamed from: d, reason: from kotlin metadata */
    public C21188y0 inputSession;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 hasFocus;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 minHeightForSingleLineField;

    /* renamed from: g, reason: from kotlin metadata */
    public InterfaceC3348w _layoutCoordinates;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<C2649x0> layoutResultState;

    /* renamed from: i, reason: from kotlin metadata */
    public C81400d untransformedText;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 handleState;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 showFloatingToolbar;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 showSelectionHandleStart;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 showSelectionHandleEnd;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 showCursorHandle;

    /* renamed from: o, reason: from kotlin metadata */
    public boolean isLayoutResultStale;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 isInTouchMode;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final C2640t keyboardActionRunner;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public Function1<? super TextFieldValue, Unit> onValueChangeOriginal;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final Function1<TextFieldValue, Unit> onValueChange;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final Function1<C21173r, Unit> onImeActionPerformed;

    @NotNull
    private C2383g0 textDelegate;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC3187j1 highlightPaint;

    /* renamed from: v, reason: from kotlin metadata */
    public long selectionBackgroundColor;

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 selectionPreviewHighlightRange;

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 deletionPreviewHighlightRange;

    /* compiled from: CoreTextField.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Ld2/r;", "imeAction", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(I)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.LegacyTextFieldState$a */
    public static final class C2358a extends Lambda implements Function1<C21173r, Unit> {
        public C2358a() {
            super(1);
        }

        /* renamed from: a */
        public final void m8842a(int i14) {
            LegacyTextFieldState.this.keyboardActionRunner.m10401d(i14);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C21173r c21173r) {
            m8842a(c21173r.getValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: CoreTextField.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Ld2/q0;", "it", "", "invoke", "(Ld2/q0;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.LegacyTextFieldState$b */
    public static final class C2359b extends Lambda implements Function1<TextFieldValue, Unit> {
        public C2359b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TextFieldValue textFieldValue) {
            invoke2(textFieldValue);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull TextFieldValue textFieldValue) {
            String strM62133h = textFieldValue.m62133h();
            C81400d untransformedText = LegacyTextFieldState.this.getUntransformedText();
            if (!Intrinsics.m123810e(strM62133h, untransformedText != null ? untransformedText.getCom.expediagroup.ui.platform.mojo.protocol.model.TextNodeElement.JSON_PROPERTY_TEXT java.lang.String() : null)) {
                LegacyTextFieldState.this.m8805B(HandleState.None);
            }
            LegacyTextFieldState legacyTextFieldState = LegacyTextFieldState.this;
            C81433t0.Companion companion = C81433t0.INSTANCE;
            legacyTextFieldState.m8812I(companion.m257772a());
            LegacyTextFieldState.this.m8804A(companion.m257772a());
            LegacyTextFieldState.this.onValueChangeOriginal.invoke(textFieldValue);
            LegacyTextFieldState.this.getRecomposeScope().invalidate();
        }
    }

    /* compiled from: CoreTextField.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Ld2/q0;", "it", "", "invoke", "(Ld2/q0;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.LegacyTextFieldState$c */
    public static final class C2360c extends Lambda implements Function1<TextFieldValue, Unit> {

        /* renamed from: d */
        public static final C2360c f12010d = new C2360c();

        public C2360c() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TextFieldValue textFieldValue) {
            invoke2(textFieldValue);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull TextFieldValue textFieldValue) {
        }
    }

    public LegacyTextFieldState(@NotNull C2383g0 c2383g0, @NotNull InterfaceC53508w1 interfaceC53508w1, InterfaceC3514p2 interfaceC3514p2) {
        this.textDelegate = c2383g0;
        this.recomposeScope = interfaceC53508w1;
        this.keyboardController = interfaceC3514p2;
        Boolean bool = Boolean.FALSE;
        this.hasFocus = C53513x2.m167685f(bool, null, 2, null);
        this.minHeightForSingleLineField = C53513x2.m167685f(C42759h.m134760k(C42759h.m134762p(0)), null, 2, null);
        this.layoutResultState = C53513x2.m167685f(null, null, 2, null);
        this.handleState = C53513x2.m167685f(HandleState.None, null, 2, null);
        this.showFloatingToolbar = C53513x2.m167685f(bool, null, 2, null);
        this.showSelectionHandleStart = C53513x2.m167685f(bool, null, 2, null);
        this.showSelectionHandleEnd = C53513x2.m167685f(bool, null, 2, null);
        this.showCursorHandle = C53513x2.m167685f(bool, null, 2, null);
        this.isLayoutResultStale = true;
        this.isInTouchMode = C53513x2.m167685f(Boolean.TRUE, null, 2, null);
        this.keyboardActionRunner = new C2640t(interfaceC3514p2);
        this.onValueChangeOriginal = C2360c.f12010d;
        this.onValueChange = new C2359b();
        this.onImeActionPerformed = new C2358a();
        this.highlightPaint = C3189k.m13418a();
        this.selectionBackgroundColor = Color.INSTANCE.m13138h();
        C81433t0.Companion companion = C81433t0.INSTANCE;
        this.selectionPreviewHighlightRange = C53513x2.m167685f(C81433t0.m257755b(companion.m257772a()), null, 2, null);
        this.deletionPreviewHighlightRange = C53513x2.m167685f(C81433t0.m257755b(companion.m257772a()), null, 2, null);
    }

    /* renamed from: A */
    public final void m8804A(long j14) {
        this.deletionPreviewHighlightRange.setValue(C81433t0.m257755b(j14));
    }

    /* renamed from: B */
    public final void m8805B(@NotNull HandleState handleState) {
        this.handleState.setValue(handleState);
    }

    /* renamed from: C */
    public final void m8806C(boolean z14) {
        this.hasFocus.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: D */
    public final void m8807D(boolean z14) {
        this.isInTouchMode.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: E */
    public final void m8808E(C21188y0 c21188y0) {
        this.inputSession = c21188y0;
    }

    /* renamed from: F */
    public final void m8809F(InterfaceC3348w interfaceC3348w) {
        this._layoutCoordinates = interfaceC3348w;
    }

    /* renamed from: G */
    public final void m8810G(C2649x0 c2649x0) {
        this.layoutResultState.setValue(c2649x0);
        this.isLayoutResultStale = false;
    }

    /* renamed from: H */
    public final void m8811H(float f14) {
        this.minHeightForSingleLineField.setValue(C42759h.m134760k(f14));
    }

    /* renamed from: I */
    public final void m8812I(long j14) {
        this.selectionPreviewHighlightRange.setValue(C81433t0.m257755b(j14));
    }

    /* renamed from: J */
    public final void m8813J(boolean z14) {
        this.showCursorHandle.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: K */
    public final void m8814K(boolean z14) {
        this.showFloatingToolbar.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: L */
    public final void m8815L(boolean z14) {
        this.showSelectionHandleEnd.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: M */
    public final void m8816M(boolean z14) {
        this.showSelectionHandleStart.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: N */
    public final void m8817N(@NotNull C81400d untransformedText, @NotNull C81400d visualText, @NotNull TextStyle textStyle, boolean softWrap, @NotNull InterfaceC42755d density, @NotNull AbstractC7402n.b fontFamilyResolver, @NotNull Function1<? super TextFieldValue, Unit> onValueChange, @NotNull C2644v keyboardActions, @NotNull InterfaceC3127m focusManager, long selectionBackgroundColor) {
        this.onValueChangeOriginal = onValueChange;
        this.selectionBackgroundColor = selectionBackgroundColor;
        C2640t c2640t = this.keyboardActionRunner;
        c2640t.m10403f(keyboardActions);
        c2640t.m10402e(focusManager);
        this.untransformedText = untransformedText;
        C2383g0 c2383g0M9013c = C2386h0.m9013c(this.textDelegate, visualText, textStyle, density, fontFamilyResolver, softWrap, 0, 0, 0, C41063f.m123527n(), 448, null);
        if (this.textDelegate != c2383g0M9013c) {
            this.isLayoutResultStale = true;
        }
        this.textDelegate = c2383g0M9013c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: c */
    public final long m8818c() {
        return ((C81433t0) this.deletionPreviewHighlightRange.getValue()).getPackedValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    /* renamed from: d */
    public final HandleState m8819d() {
        return (HandleState) this.handleState.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: e */
    public final boolean m8820e() {
        return ((Boolean) this.hasFocus.getValue()).booleanValue();
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final InterfaceC3187j1 getHighlightPaint() {
        return this.highlightPaint;
    }

    /* renamed from: g, reason: from getter */
    public final C21188y0 getInputSession() {
        return this.inputSession;
    }

    /* renamed from: h, reason: from getter */
    public final InterfaceC3514p2 getKeyboardController() {
        return this.keyboardController;
    }

    /* renamed from: i */
    public final InterfaceC3348w m8824i() {
        InterfaceC3348w interfaceC3348w = this._layoutCoordinates;
        if (interfaceC3348w == null || !interfaceC3348w.isAttached()) {
            return null;
        }
        return interfaceC3348w;
    }

    /* renamed from: j */
    public final C2649x0 m8825j() {
        return this.layoutResultState.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: k */
    public final float m8826k() {
        return ((C42759h) this.minHeightForSingleLineField.getValue()).m134769v();
    }

    @NotNull
    /* renamed from: l */
    public final Function1<C21173r, Unit> m8827l() {
        return this.onImeActionPerformed;
    }

    @NotNull
    /* renamed from: m */
    public final Function1<TextFieldValue, Unit> m8828m() {
        return this.onValueChange;
    }

    @NotNull
    /* renamed from: n, reason: from getter */
    public final C21159k getProcessor() {
        return this.processor;
    }

    @NotNull
    /* renamed from: o, reason: from getter */
    public final InterfaceC53508w1 getRecomposeScope() {
        return this.recomposeScope;
    }

    /* renamed from: p, reason: from getter */
    public final long getSelectionBackgroundColor() {
        return this.selectionBackgroundColor;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: q */
    public final long m8832q() {
        return ((C81433t0) this.selectionPreviewHighlightRange.getValue()).getPackedValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: r */
    public final boolean m8833r() {
        return ((Boolean) this.showCursorHandle.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: s */
    public final boolean m8834s() {
        return ((Boolean) this.showFloatingToolbar.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: t */
    public final boolean m8835t() {
        return ((Boolean) this.showSelectionHandleEnd.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: u */
    public final boolean m8836u() {
        return ((Boolean) this.showSelectionHandleStart.getValue()).booleanValue();
    }

    @NotNull
    /* renamed from: v, reason: from getter */
    public final C2383g0 getTextDelegate() {
        return this.textDelegate;
    }

    /* renamed from: w, reason: from getter */
    public final C81400d getUntransformedText() {
        return this.untransformedText;
    }

    /* renamed from: x */
    public final boolean m8839x() {
        return (C81433t0.m257761h(m8832q()) && C81433t0.m257761h(m8818c())) ? false : true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: y */
    public final boolean m8840y() {
        return ((Boolean) this.isInTouchMode.getValue()).booleanValue();
    }

    /* renamed from: z, reason: from getter */
    public final boolean getIsLayoutResultStale() {
        return this.isLayoutResultStale;
    }
}
