package androidx.compose.foundation.text.input.internal;

import android.os.Build;
import android.view.View;
import android.view.inputmethod.CursorAnchorInfo;
import android.view.inputmethod.ExtractedText;
import android.view.inputmethod.InputMethodManager;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import p423m3.C46078q0;

/* compiled from: InputMethodManager.android.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0010\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J/\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001c\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001dR\u001b\u0010\"\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u001f\u001a\u0004\b \u0010!R\u0014\u0010%\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010$¨\u0006&"}, m122960d2 = {"Landroidx/compose/foundation/text/input/internal/j2;", "Landroidx/compose/foundation/text/input/internal/i2;", "Landroid/view/View;", "view", "<init>", "(Landroid/view/View;)V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Z", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()V", "", "token", "Landroid/view/inputmethod/ExtractedText;", "extractedText", "updateExtractedText", "(ILandroid/view/inputmethod/ExtractedText;)V", "selectionStart", "selectionEnd", "compositionStart", "compositionEnd", "b", "(IIII)V", "Landroid/view/inputmethod/CursorAnchorInfo;", "cursorAnchorInfo", "updateCursorAnchorInfo", "(Landroid/view/inputmethod/CursorAnchorInfo;)V", "d", "Landroid/view/View;", "Landroid/view/inputmethod/InputMethodManager;", "Lkotlin/Lazy;", PhoneLaunchActivity.TAG, "()Landroid/view/inputmethod/InputMethodManager;", "imm", "Lm3/q0;", "Lm3/q0;", "softwareKeyboardControllerCompat", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.text.input.internal.j2 */
/* loaded from: classes.dex */
public final class C2460j2 implements InterfaceC2455i2 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final View view;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Lazy imm = LazyKt__LazyJVMKt.m122955a(LazyThreadSafetyMode.f159891f, new a());

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final C46078q0 softwareKeyboardControllerCompat;

    /* compiled from: InputMethodManager.android.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroid/view/inputmethod/InputMethodManager;", "g", "()Landroid/view/inputmethod/InputMethodManager;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.input.internal.j2$a */
    public static final class a extends Lambda implements Function0<InputMethodManager> {
        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final InputMethodManager invoke() {
            Object systemService = C2460j2.this.view.getContext().getSystemService("input_method");
            Intrinsics.m123813h(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            return (InputMethodManager) systemService;
        }
    }

    public C2460j2(@NotNull View view) {
        this.view = view;
        this.softwareKeyboardControllerCompat = new C46078q0(view);
    }

    @Override // androidx.compose.foundation.text.input.internal.InterfaceC2455i2
    /* renamed from: a */
    public boolean mo9429a() {
        return m9466f().isActive(this.view);
    }

    @Override // androidx.compose.foundation.text.input.internal.InterfaceC2455i2
    /* renamed from: b */
    public void mo9430b(int selectionStart, int selectionEnd, int compositionStart, int compositionEnd) {
        m9466f().updateSelection(this.view, selectionStart, selectionEnd, compositionStart, compositionEnd);
    }

    @Override // androidx.compose.foundation.text.input.internal.InterfaceC2455i2
    /* renamed from: c */
    public void mo9431c() {
        m9466f().restartInput(this.view);
    }

    @Override // androidx.compose.foundation.text.input.internal.InterfaceC2455i2
    /* renamed from: d */
    public void mo9432d() {
        if (Build.VERSION.SDK_INT >= 34) {
            C2467l.f12796a.m9532a(m9466f(), this.view);
        }
    }

    /* renamed from: f */
    public final InputMethodManager m9466f() {
        return (InputMethodManager) this.imm.getValue();
    }

    @Override // androidx.compose.foundation.text.input.internal.InterfaceC2455i2
    public void updateCursorAnchorInfo(@NotNull CursorAnchorInfo cursorAnchorInfo) {
        m9466f().updateCursorAnchorInfo(this.view, cursorAnchorInfo);
    }

    @Override // androidx.compose.foundation.text.input.internal.InterfaceC2455i2
    public void updateExtractedText(int token, @NotNull ExtractedText extractedText) {
        m9466f().updateExtractedText(this.view, token, extractedText);
    }
}
