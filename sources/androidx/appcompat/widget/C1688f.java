package androidx.appcompat.widget;

import android.content.res.TypedArray;
import android.text.InputFilter;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.C1533R;
import p424m4.C46160f;

/* compiled from: AppCompatEmojiTextHelper.java */
/* renamed from: androidx.appcompat.widget.f */
/* loaded from: classes.dex */
public class C1688f {

    /* renamed from: a */
    @NonNull
    public final TextView f8290a;

    /* renamed from: b */
    @NonNull
    public final C46160f f8291b;

    public C1688f(@NonNull TextView textView) {
        this.f8290a = textView;
        this.f8291b = new C46160f(textView, false);
    }

    @NonNull
    /* renamed from: a */
    public InputFilter[] m5649a(@NonNull InputFilter[] inputFilterArr) {
        return this.f8291b.m145571a(inputFilterArr);
    }

    /* renamed from: b */
    public boolean m5650b() {
        return this.f8291b.m145572b();
    }

    /* renamed from: c */
    public void m5651c(AttributeSet attributeSet, int i14) {
        TypedArray typedArrayObtainStyledAttributes = this.f8290a.getContext().obtainStyledAttributes(attributeSet, C1533R.styleable.AppCompatTextView, i14, 0);
        try {
            boolean z14 = typedArrayObtainStyledAttributes.hasValue(C1533R.styleable.AppCompatTextView_emojiCompatEnabled) ? typedArrayObtainStyledAttributes.getBoolean(C1533R.styleable.AppCompatTextView_emojiCompatEnabled, true) : true;
            typedArrayObtainStyledAttributes.recycle();
            m5653e(z14);
        } catch (Throwable th4) {
            typedArrayObtainStyledAttributes.recycle();
            throw th4;
        }
    }

    /* renamed from: d */
    public void m5652d(boolean z14) {
        this.f8291b.m145573c(z14);
    }

    /* renamed from: e */
    public void m5653e(boolean z14) {
        this.f8291b.m145574d(z14);
    }

    /* renamed from: f */
    public TransformationMethod m5654f(TransformationMethod transformationMethod) {
        return this.f8291b.m145575e(transformationMethod);
    }
}
