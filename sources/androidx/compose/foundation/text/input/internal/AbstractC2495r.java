package androidx.compose.foundation.text.input.internal;

import android.view.View;
import android.view.inputmethod.CursorAnchorInfo;
import android.view.inputmethod.InputMethodManager;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p423m3.C46078q0;

/* compiled from: ComposeInputMethodManager.android.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\"\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ/\u0010\u000e\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0014\u0010\bJ\u000f\u0010\u0015\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0015\u0010\bJ\u000f\u0010\u0016\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0016\u0010\bJ\u000f\u0010\u0018\u001a\u00020\u0017H\u0004¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u0019R\u001a\u0010\u0003\u001a\u00020\u00028\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u001eR\u0014\u0010\"\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010!¨\u0006#"}, m122960d2 = {"Landroidx/compose/foundation/text/input/internal/r;", "Landroidx/compose/foundation/text/input/internal/q;", "Landroid/view/View;", "view", "<init>", "(Landroid/view/View;)V", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()V", "", "selectionStart", "selectionEnd", "compositionStart", "compositionEnd", "b", "(IIII)V", "Landroid/view/inputmethod/CursorAnchorInfo;", "info", "updateCursorAnchorInfo", "(Landroid/view/inputmethod/CursorAnchorInfo;)V", "d", PhoneLaunchActivity.TAG, "e", "Landroid/view/inputmethod/InputMethodManager;", "h", "()Landroid/view/inputmethod/InputMethodManager;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroid/view/View;", "g", "()Landroid/view/View;", "Landroid/view/inputmethod/InputMethodManager;", "imm", "Lm3/q0;", "Lm3/q0;", "softwareKeyboardControllerCompat", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.text.input.internal.r */
/* loaded from: classes.dex */
public abstract class AbstractC2495r implements InterfaceC2491q {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final View view;

    /* renamed from: b, reason: from kotlin metadata */
    public InputMethodManager imm;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final C46078q0 softwareKeyboardControllerCompat;

    public AbstractC2495r(@NotNull View view) {
        this.view = view;
        this.softwareKeyboardControllerCompat = new C46078q0(view);
    }

    /* renamed from: a */
    public final InputMethodManager m9607a() {
        Object systemService = this.view.getContext().getSystemService("input_method");
        Intrinsics.m123813h(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        return (InputMethodManager) systemService;
    }

    @Override // androidx.compose.foundation.text.input.internal.InterfaceC2491q
    /* renamed from: b */
    public void mo9584b(int selectionStart, int selectionEnd, int compositionStart, int compositionEnd) {
        m9609h().updateSelection(this.view, selectionStart, selectionEnd, compositionStart, compositionEnd);
    }

    @Override // androidx.compose.foundation.text.input.internal.InterfaceC2491q
    /* renamed from: c */
    public void mo9585c() {
        m9609h().restartInput(this.view);
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final View getView() {
        return this.view;
    }

    @NotNull
    /* renamed from: h */
    public final InputMethodManager m9609h() {
        InputMethodManager inputMethodManager = this.imm;
        if (inputMethodManager != null) {
            return inputMethodManager;
        }
        InputMethodManager inputMethodManagerM9607a = m9607a();
        this.imm = inputMethodManagerM9607a;
        return inputMethodManagerM9607a;
    }

    @Override // androidx.compose.foundation.text.input.internal.InterfaceC2491q
    public void updateCursorAnchorInfo(@NotNull CursorAnchorInfo info) {
        m9609h().updateCursorAnchorInfo(this.view, info);
    }

    @Override // androidx.compose.foundation.text.input.internal.InterfaceC2491q
    /* renamed from: d */
    public void mo9586d() {
    }

    @Override // androidx.compose.foundation.text.input.internal.InterfaceC2491q
    /* renamed from: e */
    public void mo9587e() {
    }

    @Override // androidx.compose.foundation.text.input.internal.InterfaceC2491q
    /* renamed from: f */
    public void mo9588f() {
    }
}
