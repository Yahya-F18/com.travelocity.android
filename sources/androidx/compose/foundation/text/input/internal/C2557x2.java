package androidx.compose.foundation.text.input.internal;

import android.view.inputmethod.ExtractedText;
import kotlin.Metadata;
import kotlin.text.StringsKt;
import p166d2.TextFieldValue;
import p724x1.C81433t0;

/* compiled from: RecordingInputConnection.android.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Ld2/q0;", "Landroid/view/inputmethod/ExtractedText;", "b", "(Ld2/q0;)Landroid/view/inputmethod/ExtractedText;", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.text.input.internal.x2 */
/* loaded from: classes.dex */
public final class C2557x2 {
    /* renamed from: b */
    public static final ExtractedText m9784b(TextFieldValue textFieldValue) {
        ExtractedText extractedText = new ExtractedText();
        extractedText.text = textFieldValue.m62133h();
        extractedText.startOffset = 0;
        extractedText.partialEndOffset = textFieldValue.m62133h().length();
        extractedText.partialStartOffset = -1;
        extractedText.selectionStart = C81433t0.m257765l(textFieldValue.getSelection());
        extractedText.selectionEnd = C81433t0.m257764k(textFieldValue.getSelection());
        extractedText.flags = !StringsKt.m130299T(textFieldValue.m62133h(), '\n', false, 2, null) ? 1 : 0;
        return extractedText;
    }
}
