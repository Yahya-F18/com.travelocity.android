package p166d2;

import android.view.View;
import android.view.inputmethod.CursorAnchorInfo;
import android.view.inputmethod.ExtractedText;
import android.view.inputmethod.InputMethodManager;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Deprecated;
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
@Deprecated
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000bJ\u001f\u0010\u0012\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J/\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001eR\u001b\u0010#\u001a\u00020\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010 \u001a\u0004\b!\u0010\"R\u0014\u0010&\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010%¨\u0006'"}, m122960d2 = {"Ld2/v;", "Ld2/u;", "Landroid/view/View;", "view", "<init>", "(Landroid/view/View;)V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Z", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()V", "e", "d", "", "token", "Landroid/view/inputmethod/ExtractedText;", "extractedText", "updateExtractedText", "(ILandroid/view/inputmethod/ExtractedText;)V", "selectionStart", "selectionEnd", "compositionStart", "compositionEnd", "b", "(IIII)V", "Landroid/view/inputmethod/CursorAnchorInfo;", "cursorAnchorInfo", "updateCursorAnchorInfo", "(Landroid/view/inputmethod/CursorAnchorInfo;)V", "Landroid/view/View;", "Landroid/view/inputmethod/InputMethodManager;", "Lkotlin/Lazy;", "g", "()Landroid/view/inputmethod/InputMethodManager;", "imm", "Lm3/q0;", "Lm3/q0;", "softwareKeyboardControllerCompat", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: d2.v */
/* loaded from: classes.dex */
public final class C21181v implements InterfaceC21179u {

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
    /* renamed from: d2.v$a */
    public static final class a extends Lambda implements Function0<InputMethodManager> {
        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final InputMethodManager invoke() {
            Object systemService = C21181v.this.view.getContext().getSystemService("input_method");
            Intrinsics.m123813h(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            return (InputMethodManager) systemService;
        }
    }

    public C21181v(@NotNull View view) {
        this.view = view;
        this.softwareKeyboardControllerCompat = new C46078q0(view);
    }

    @Override // p166d2.InterfaceC21179u
    /* renamed from: a */
    public boolean mo62185a() {
        return m62213g().isActive(this.view);
    }

    @Override // p166d2.InterfaceC21179u
    /* renamed from: b */
    public void mo62186b(int selectionStart, int selectionEnd, int compositionStart, int compositionEnd) {
        m62213g().updateSelection(this.view, selectionStart, selectionEnd, compositionStart, compositionEnd);
    }

    @Override // p166d2.InterfaceC21179u
    /* renamed from: c */
    public void mo62187c() {
        m62213g().restartInput(this.view);
    }

    @Override // p166d2.InterfaceC21179u
    /* renamed from: d */
    public void mo62188d() {
        this.softwareKeyboardControllerCompat.m145373a();
    }

    @Override // p166d2.InterfaceC21179u
    /* renamed from: e */
    public void mo62189e() {
        this.softwareKeyboardControllerCompat.m145374b();
    }

    /* renamed from: g */
    public final InputMethodManager m62213g() {
        return (InputMethodManager) this.imm.getValue();
    }

    @Override // p166d2.InterfaceC21179u
    public void updateCursorAnchorInfo(@NotNull CursorAnchorInfo cursorAnchorInfo) {
        m62213g().updateCursorAnchorInfo(this.view, cursorAnchorInfo);
    }

    @Override // p166d2.InterfaceC21179u
    public void updateExtractedText(int token, @NotNull ExtractedText extractedText) {
        m62213g().updateExtractedText(this.view, token, extractedText);
    }
}
