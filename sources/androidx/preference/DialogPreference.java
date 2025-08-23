package androidx.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import p034b3.C5942k;

/* loaded from: classes12.dex */
public abstract class DialogPreference extends Preference {

    /* renamed from: E */
    public CharSequence f25557E;

    /* renamed from: F */
    public CharSequence f25558F;

    /* renamed from: G */
    public Drawable f25559G;

    /* renamed from: H */
    public CharSequence f25560H;

    /* renamed from: I */
    public CharSequence f25561I;

    /* renamed from: J */
    public int f25562J;

    public DialogPreference(Context context, AttributeSet attributeSet, int i14, int i15) {
        super(context, attributeSet, i14, i15);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4628R.styleable.DialogPreference, i14, i15);
        String strM26656m = C5942k.m26656m(typedArrayObtainStyledAttributes, C4628R.styleable.DialogPreference_dialogTitle, C4628R.styleable.DialogPreference_android_dialogTitle);
        this.f25557E = strM26656m;
        if (strM26656m == null) {
            this.f25557E = m22077v();
        }
        this.f25558F = C5942k.m26656m(typedArrayObtainStyledAttributes, C4628R.styleable.DialogPreference_dialogMessage, C4628R.styleable.DialogPreference_android_dialogMessage);
        this.f25559G = C5942k.m26646c(typedArrayObtainStyledAttributes, C4628R.styleable.DialogPreference_dialogIcon, C4628R.styleable.DialogPreference_android_dialogIcon);
        this.f25560H = C5942k.m26656m(typedArrayObtainStyledAttributes, C4628R.styleable.DialogPreference_positiveButtonText, C4628R.styleable.DialogPreference_android_positiveButtonText);
        this.f25561I = C5942k.m26656m(typedArrayObtainStyledAttributes, C4628R.styleable.DialogPreference_negativeButtonText, C4628R.styleable.DialogPreference_android_negativeButtonText);
        this.f25562J = C5942k.m26655l(typedArrayObtainStyledAttributes, C4628R.styleable.DialogPreference_dialogLayout, C4628R.styleable.DialogPreference_android_dialogLayout, 0);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // androidx.preference.Preference
    /* renamed from: A */
    public void mo22039A() {
        m22076t();
        throw null;
    }

    public DialogPreference(Context context, AttributeSet attributeSet, int i14) {
        this(context, attributeSet, i14, 0);
    }

    public DialogPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C5942k.m26644a(context, C4628R.attr.dialogPreferenceStyle, android.R.attr.dialogPreferenceStyle));
    }
}
