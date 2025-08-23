package androidx.appcompat.widget;

import android.content.res.TypedArray;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;
import androidx.annotation.NonNull;
import androidx.appcompat.C1533R;
import p424m4.C46155a;

/* compiled from: AppCompatEmojiEditTextHelper.java */
/* renamed from: androidx.appcompat.widget.e */
/* loaded from: classes.dex */
public class C1686e {

    /* renamed from: a */
    @NonNull
    public final EditText f8287a;

    /* renamed from: b */
    @NonNull
    public final C46155a f8288b;

    public C1686e(@NonNull EditText editText) {
        this.f8287a = editText;
        this.f8288b = new C46155a(editText, false);
    }

    /* renamed from: a */
    public KeyListener m5643a(KeyListener keyListener) {
        return m5644b(keyListener) ? this.f8288b.m145556a(keyListener) : keyListener;
    }

    /* renamed from: b */
    public boolean m5644b(KeyListener keyListener) {
        return !(keyListener instanceof NumberKeyListener);
    }

    /* renamed from: c */
    public boolean m5645c() {
        return this.f8288b.m145557b();
    }

    /* renamed from: d */
    public void m5646d(AttributeSet attributeSet, int i14) {
        TypedArray typedArrayObtainStyledAttributes = this.f8287a.getContext().obtainStyledAttributes(attributeSet, C1533R.styleable.AppCompatTextView, i14, 0);
        try {
            boolean z14 = typedArrayObtainStyledAttributes.hasValue(C1533R.styleable.AppCompatTextView_emojiCompatEnabled) ? typedArrayObtainStyledAttributes.getBoolean(C1533R.styleable.AppCompatTextView_emojiCompatEnabled, true) : true;
            typedArrayObtainStyledAttributes.recycle();
            m5648f(z14);
        } catch (Throwable th4) {
            typedArrayObtainStyledAttributes.recycle();
            throw th4;
        }
    }

    /* renamed from: e */
    public InputConnection m5647e(InputConnection inputConnection, @NonNull EditorInfo editorInfo) {
        return this.f8288b.m145558c(inputConnection, editorInfo);
    }

    /* renamed from: f */
    public void m5648f(boolean z14) {
        this.f8288b.m145559d(z14);
    }
}
