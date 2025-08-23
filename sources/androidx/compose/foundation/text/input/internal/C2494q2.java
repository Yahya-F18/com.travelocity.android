package androidx.compose.foundation.text.input.internal;

import android.graphics.Rect;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.EditorInfo;
import androidx.compose.foundation.text.LegacyTextFieldState;
import androidx.compose.foundation.text.input.internal.AbstractC2485o2;
import androidx.compose.foundation.text.selection.C2625q0;
import androidx.compose.p019ui.graphics.C3171f1;
import androidx.compose.p019ui.platform.InterfaceC3449c2;
import androidx.compose.p019ui.platform.InterfaceC3450c3;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import ju3.C38171b;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import p165d1.C21063i;
import p166d2.C21173r;
import p166d2.ImeOptions;
import p166d2.InterfaceC21154h0;
import p166d2.InterfaceC21155i;
import p166d2.TextFieldValue;
import p724x1.C81433t0;
import p724x1.TextLayoutResult;

/* compiled from: LegacyPlatformTextInputServiceAdapter.android.kt */
@Metadata(m122959d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJU\u0010\u0017\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0018\u0010\u0014\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u0012\u0012\u0004\u0012\u00020\u00060\u00042\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010 \u001a\u00020\u00062\b\u0010\u001e\u001a\u0004\u0018\u00010\f2\u0006\u0010\u001f\u001a\u00020\f¢\u0006\u0004\b \u0010!J\u0015\u0010$\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\"¢\u0006\u0004\b$\u0010%J5\u0010-\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\f2\u0006\u0010(\u001a\u00020'2\u0006\u0010*\u001a\u00020)2\u0006\u0010+\u001a\u00020\"2\u0006\u0010,\u001a\u00020\"¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\u0006H\u0002¢\u0006\u0004\b/\u00100R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R(\u0010\u0014\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u0012\u0012\u0004\u0012\u00020\u00060\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\"\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00060\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u00108R\u0018\u0010=\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0018\u0010A\u001a\u0004\u0018\u00010>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u0018\u0010D\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010CR$\u0010J\u001a\u00020\f2\u0006\u0010E\u001a\u00020\f8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bF\u0010G\u001a\u0004\bH\u0010IR\u0016\u0010\u0011\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u0010KR\"\u0010O\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0M0L8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010NR\u001b\u0010S\u001a\u00020P8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b/\u0010Q\u001a\u0004\bF\u0010RR$\u0010Z\u001a\u0004\u0018\u00010T8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010U\u001a\u0004\bV\u0010W\"\u0004\bX\u0010YR\u0014\u0010]\u001a\u00020[8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010\\¨\u0006^"}, m122960d2 = {"Landroidx/compose/foundation/text/input/internal/q2;", "Landroidx/compose/ui/platform/c2;", "Landroid/view/View;", "view", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/f1;", "", "localToScreen", "Landroidx/compose/foundation/text/input/internal/i2;", "inputMethodManager", "<init>", "(Landroid/view/View;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/text/input/internal/i2;)V", "Ld2/q0;", "value", "Landroidx/compose/foundation/text/input/internal/o2$a;", "textInputNode", "Ld2/s;", "imeOptions", "", "Ld2/i;", "onEditCommand", "Ld2/r;", "onImeActionPerformed", "l", "(Ld2/q0;Landroidx/compose/foundation/text/input/internal/o2$a;Ld2/s;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "Landroid/view/inputmethod/EditorInfo;", "outAttributes", "Landroidx/compose/foundation/text/input/internal/w2;", "g", "(Landroid/view/inputmethod/EditorInfo;)Landroidx/compose/foundation/text/input/internal/w2;", "oldValue", "newValue", "m", "(Ld2/q0;Ld2/q0;)V", "Ld1/i;", "rect", "j", "(Ld1/i;)V", "textFieldValue", "Ld2/h0;", "offsetMapping", "Lx1/o0;", "textLayoutResult", "innerTextFieldBounds", "decorationBoxBounds", "n", "(Ld2/q0;Ld2/h0;Lx1/o0;Ld1/i;Ld1/i;)V", "k", "()V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroid/view/View;", "i", "()Landroid/view/View;", "b", "Landroidx/compose/foundation/text/input/internal/i2;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lkotlin/jvm/functions/Function1;", "d", "Landroidx/compose/foundation/text/LegacyTextFieldState;", "e", "Landroidx/compose/foundation/text/LegacyTextFieldState;", "legacyTextFieldState", "Landroidx/compose/foundation/text/selection/q0;", PhoneLaunchActivity.TAG, "Landroidx/compose/foundation/text/selection/q0;", "textFieldSelectionManager", "Landroidx/compose/ui/platform/c3;", "Landroidx/compose/ui/platform/c3;", "viewConfiguration", "<set-?>", "h", "Ld2/q0;", "getState", "()Ld2/q0;", "state", "Ld2/s;", "", "Ljava/lang/ref/WeakReference;", "Ljava/util/List;", "ics", "Landroid/view/inputmethod/BaseInputConnection;", "Lkotlin/Lazy;", "()Landroid/view/inputmethod/BaseInputConnection;", "baseInputConnection", "Landroid/graphics/Rect;", "Landroid/graphics/Rect;", "getFocusedRect$foundation_release", "()Landroid/graphics/Rect;", "setFocusedRect$foundation_release", "(Landroid/graphics/Rect;)V", "focusedRect", "Landroidx/compose/foundation/text/input/internal/n2;", "Landroidx/compose/foundation/text/input/internal/n2;", "cursorAnchorInfoController", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.text.input.internal.q2 */
/* loaded from: classes.dex */
public final class C2494q2 implements InterfaceC3449c2 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final View view;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC2455i2 inputMethodManager;

    /* renamed from: e, reason: from kotlin metadata */
    public LegacyTextFieldState legacyTextFieldState;

    /* renamed from: f, reason: from kotlin metadata */
    public C2625q0 textFieldSelectionManager;

    /* renamed from: g, reason: from kotlin metadata */
    public InterfaceC3450c3 viewConfiguration;

    /* renamed from: l, reason: from kotlin metadata */
    public Rect focusedRect;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final C2480n2 cursorAnchorInfoController;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public Function1<? super List<? extends InterfaceC21155i>, Unit> onEditCommand = c.f12841d;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public Function1<? super C21173r, Unit> onImeActionPerformed = d.f12842d;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public TextFieldValue state = new TextFieldValue("", C81433t0.INSTANCE.m257772a(), (C81433t0) null, 4, (DefaultConstructorMarker) null);

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public ImeOptions imeOptions = ImeOptions.INSTANCE.m62172a();

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public List<WeakReference<InputConnectionC2553w2>> ics = new ArrayList();

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final Lazy baseInputConnection = LazyKt__LazyJVMKt.m122955a(LazyThreadSafetyMode.f159891f, new a());

    /* compiled from: LegacyPlatformTextInputServiceAdapter.android.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroid/view/inputmethod/BaseInputConnection;", "g", "()Landroid/view/inputmethod/BaseInputConnection;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.input.internal.q2$a */
    public static final class a extends Lambda implements Function0<BaseInputConnection> {
        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final BaseInputConnection invoke() {
            return new BaseInputConnection(C2494q2.this.getView(), false);
        }
    }

    /* compiled from: LegacyPlatformTextInputServiceAdapter.android.kt */
    @Metadata(m122959d1 = {"\u0000;\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH\u0016ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ?\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001c\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001d"}, m122960d2 = {"androidx/compose/foundation/text/input/internal/q2$b", "Landroidx/compose/foundation/text/input/internal/h2;", "", "Ld2/i;", "editCommands", "", "d", "(Ljava/util/List;)V", "Ld2/r;", "imeAction", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(I)V", "Landroid/view/KeyEvent;", "event", "b", "(Landroid/view/KeyEvent;)V", "", "immediate", "monitor", "includeInsertionMarker", "includeCharacterBounds", "includeEditorBounds", "includeLineBounds", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(ZZZZZZ)V", "Landroidx/compose/foundation/text/input/internal/w2;", "inputConnection", "e", "(Landroidx/compose/foundation/text/input/internal/w2;)V", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.text.input.internal.q2$b */
    public static final class b implements InterfaceC2450h2 {
        public b() {
        }

        @Override // androidx.compose.foundation.text.input.internal.InterfaceC2450h2
        /* renamed from: a */
        public void mo9412a(int imeAction) {
            C2494q2.this.onImeActionPerformed.invoke(C21173r.m62145j(imeAction));
        }

        @Override // androidx.compose.foundation.text.input.internal.InterfaceC2450h2
        /* renamed from: b */
        public void mo9413b(@NotNull KeyEvent event) {
            C2494q2.this.m9597h().sendKeyEvent(event);
        }

        @Override // androidx.compose.foundation.text.input.internal.InterfaceC2450h2
        /* renamed from: c */
        public void mo9414c(boolean immediate, boolean monitor, boolean includeInsertionMarker, boolean includeCharacterBounds, boolean includeEditorBounds, boolean includeLineBounds) {
            C2494q2.this.cursorAnchorInfoController.m9563b(immediate, monitor, includeInsertionMarker, includeCharacterBounds, includeEditorBounds, includeLineBounds);
        }

        @Override // androidx.compose.foundation.text.input.internal.InterfaceC2450h2
        /* renamed from: d */
        public void mo9415d(@NotNull List<? extends InterfaceC21155i> editCommands) {
            C2494q2.this.onEditCommand.invoke(editCommands);
        }

        @Override // androidx.compose.foundation.text.input.internal.InterfaceC2450h2
        /* renamed from: e */
        public void mo9416e(@NotNull InputConnectionC2553w2 inputConnection) {
            int size = C2494q2.this.ics.size();
            for (int i14 = 0; i14 < size; i14++) {
                if (Intrinsics.m123810e(((WeakReference) C2494q2.this.ics.get(i14)).get(), inputConnection)) {
                    C2494q2.this.ics.remove(i14);
                    return;
                }
            }
        }
    }

    public C2494q2(@NotNull View view, @NotNull Function1<? super C3171f1, Unit> function1, @NotNull InterfaceC2455i2 interfaceC2455i2) {
        this.view = view;
        this.inputMethodManager = interfaceC2455i2;
        this.cursorAnchorInfoController = new C2480n2(function1, interfaceC2455i2);
    }

    @Override // androidx.compose.p019ui.platform.InterfaceC3449c2
    @NotNull
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public InputConnectionC2553w2 mo9238a(@NotNull EditorInfo outAttributes) {
        C2547v0.m9757c(outAttributes, this.state.m62133h(), this.state.getSelection(), this.imeOptions, null, 8, null);
        C2490p2.m9582d(outAttributes);
        InputConnectionC2553w2 inputConnectionC2553w2 = new InputConnectionC2553w2(this.state, new b(), this.imeOptions.getAutoCorrect(), this.legacyTextFieldState, this.textFieldSelectionManager, this.viewConfiguration);
        this.ics.add(new WeakReference<>(inputConnectionC2553w2));
        return inputConnectionC2553w2;
    }

    /* renamed from: h */
    public final BaseInputConnection m9597h() {
        return (BaseInputConnection) this.baseInputConnection.getValue();
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final View getView() {
        return this.view;
    }

    /* renamed from: j */
    public final void m9599j(@NotNull C21063i rect) {
        Rect rect2;
        this.focusedRect = new Rect(C38171b.m114355d(rect.m61930o()), C38171b.m114355d(rect.m61933r()), C38171b.m114355d(rect.m61931p()), C38171b.m114355d(rect.m61924i()));
        if (!this.ics.isEmpty() || (rect2 = this.focusedRect) == null) {
            return;
        }
        this.view.requestRectangleOnScreen(new Rect(rect2));
    }

    /* renamed from: k */
    public final void m9600k() {
        this.inputMethodManager.mo9431c();
    }

    /* renamed from: l */
    public final void m9601l(@NotNull TextFieldValue value, AbstractC2485o2.a textInputNode, @NotNull ImeOptions imeOptions, @NotNull Function1<? super List<? extends InterfaceC21155i>, Unit> onEditCommand, @NotNull Function1<? super C21173r, Unit> onImeActionPerformed) {
        this.state = value;
        this.imeOptions = imeOptions;
        this.onEditCommand = onEditCommand;
        this.onImeActionPerformed = onImeActionPerformed;
        this.legacyTextFieldState = textInputNode != null ? textInputNode.getLegacyTextFieldState() : null;
        this.textFieldSelectionManager = textInputNode != null ? textInputNode.getTextFieldSelectionManager() : null;
        this.viewConfiguration = textInputNode != null ? textInputNode.getViewConfiguration() : null;
    }

    /* renamed from: m */
    public final void m9602m(TextFieldValue oldValue, @NotNull TextFieldValue newValue) {
        boolean z14 = (C81433t0.m257760g(this.state.getSelection(), newValue.getSelection()) && Intrinsics.m123810e(this.state.getComposition(), newValue.getComposition())) ? false : true;
        this.state = newValue;
        int size = this.ics.size();
        for (int i14 = 0; i14 < size; i14++) {
            InputConnectionC2553w2 inputConnectionC2553w2 = this.ics.get(i14).get();
            if (inputConnectionC2553w2 != null) {
                inputConnectionC2553w2.m9776g(newValue);
            }
        }
        this.cursorAnchorInfoController.m9562a();
        if (Intrinsics.m123810e(oldValue, newValue)) {
            if (z14) {
                InterfaceC2455i2 interfaceC2455i2 = this.inputMethodManager;
                int iM257765l = C81433t0.m257765l(newValue.getSelection());
                int iM257764k = C81433t0.m257764k(newValue.getSelection());
                C81433t0 composition = this.state.getComposition();
                int iM257765l2 = composition != null ? C81433t0.m257765l(composition.getPackedValue()) : -1;
                C81433t0 composition2 = this.state.getComposition();
                interfaceC2455i2.mo9430b(iM257765l, iM257764k, iM257765l2, composition2 != null ? C81433t0.m257764k(composition2.getPackedValue()) : -1);
                return;
            }
            return;
        }
        if (oldValue != null && (!Intrinsics.m123810e(oldValue.m62133h(), newValue.m62133h()) || (C81433t0.m257760g(oldValue.getSelection(), newValue.getSelection()) && !Intrinsics.m123810e(oldValue.getComposition(), newValue.getComposition())))) {
            m9600k();
            return;
        }
        int size2 = this.ics.size();
        for (int i15 = 0; i15 < size2; i15++) {
            InputConnectionC2553w2 inputConnectionC2553w22 = this.ics.get(i15).get();
            if (inputConnectionC2553w22 != null) {
                inputConnectionC2553w22.m9777h(this.state, this.inputMethodManager);
            }
        }
    }

    /* renamed from: n */
    public final void m9603n(@NotNull TextFieldValue textFieldValue, @NotNull InterfaceC21154h0 offsetMapping, @NotNull TextLayoutResult textLayoutResult, @NotNull C21063i innerTextFieldBounds, @NotNull C21063i decorationBoxBounds) {
        this.cursorAnchorInfoController.m9565d(textFieldValue, offsetMapping, textLayoutResult, innerTextFieldBounds, decorationBoxBounds);
    }

    /* compiled from: LegacyPlatformTextInputServiceAdapter.android.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"", "Ld2/i;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/List;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.input.internal.q2$c */
    public static final class c extends Lambda implements Function1<List<? extends InterfaceC21155i>, Unit> {

        /* renamed from: d */
        public static final c f12841d = new c();

        public c() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(List<? extends InterfaceC21155i> list) {
            m9605a(list);
            return Unit.f159932a;
        }

        /* renamed from: a */
        public final void m9605a(@NotNull List<? extends InterfaceC21155i> list) {
        }
    }

    /* compiled from: LegacyPlatformTextInputServiceAdapter.android.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Ld2/r;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(I)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.input.internal.q2$d */
    public static final class d extends Lambda implements Function1<C21173r, Unit> {

        /* renamed from: d */
        public static final d f12842d = new d();

        public d() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C21173r c21173r) {
            m9606a(c21173r.getValue());
            return Unit.f159932a;
        }

        /* renamed from: a */
        public final void m9606a(int i14) {
        }
    }
}
