package com.google.android.material.textfield;

import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.widget.EditText;
import androidx.annotation.NonNull;
import com.google.android.material.C18818R;

/* compiled from: PasswordToggleEndIconDelegate.java */
/* renamed from: com.google.android.material.textfield.v */
/* loaded from: classes10.dex */
public class C19088v extends AbstractC19083q {

    /* renamed from: e */
    public int f63118e;

    /* renamed from: f */
    public EditText f63119f;

    /* renamed from: g */
    public final View.OnClickListener f63120g;

    public C19088v(@NonNull EndCompoundLayout endCompoundLayout, int i14) {
        super(endCompoundLayout);
        this.f63118e = C18818R.drawable.design_password_eye;
        this.f63120g = new View.OnClickListener() { // from class: com.google.android.material.textfield.u
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C19088v.m52030v(this.f63117d, view);
            }
        };
        if (i14 != 0) {
            this.f63118e = i14;
        }
    }

    /* renamed from: v */
    public static /* synthetic */ void m52030v(C19088v c19088v, View view) {
        EditText editText = c19088v.f63119f;
        if (editText == null) {
            return;
        }
        int selectionEnd = editText.getSelectionEnd();
        if (c19088v.m52032w()) {
            c19088v.f63119f.setTransformationMethod(null);
        } else {
            c19088v.f63119f.setTransformationMethod(PasswordTransformationMethod.getInstance());
        }
        if (selectionEnd >= 0) {
            c19088v.f63119f.setSelection(selectionEnd);
        }
        c19088v.m51974r();
    }

    /* renamed from: x */
    public static boolean m52031x(EditText editText) {
        if (editText != null) {
            return editText.getInputType() == 16 || editText.getInputType() == 128 || editText.getInputType() == 144 || editText.getInputType() == 224;
        }
        return false;
    }

    @Override // com.google.android.material.textfield.AbstractC19083q
    /* renamed from: b */
    public void mo51973b(CharSequence charSequence, int i14, int i15, int i16) {
        m51974r();
    }

    @Override // com.google.android.material.textfield.AbstractC19083q
    /* renamed from: c */
    public int mo51938c() {
        return C18818R.string.password_toggle_content_description;
    }

    @Override // com.google.android.material.textfield.AbstractC19083q
    /* renamed from: d */
    public int mo51939d() {
        return this.f63118e;
    }

    @Override // com.google.android.material.textfield.AbstractC19083q
    /* renamed from: f */
    public View.OnClickListener mo51941f() {
        return this.f63120g;
    }

    @Override // com.google.android.material.textfield.AbstractC19083q
    /* renamed from: l */
    public boolean mo51967l() {
        return true;
    }

    @Override // com.google.android.material.textfield.AbstractC19083q
    /* renamed from: m */
    public boolean mo51968m() {
        return !m52032w();
    }

    @Override // com.google.android.material.textfield.AbstractC19083q
    /* renamed from: n */
    public void mo51943n(EditText editText) {
        this.f63119f = editText;
        m51974r();
    }

    @Override // com.google.android.material.textfield.AbstractC19083q
    /* renamed from: s */
    public void mo51945s() {
        if (m52031x(this.f63119f)) {
            this.f63119f.setTransformationMethod(PasswordTransformationMethod.getInstance());
        }
    }

    @Override // com.google.android.material.textfield.AbstractC19083q
    /* renamed from: u */
    public void mo51946u() {
        EditText editText = this.f63119f;
        if (editText != null) {
            editText.setTransformationMethod(PasswordTransformationMethod.getInstance());
        }
    }

    /* renamed from: w */
    public final boolean m52032w() {
        EditText editText = this.f63119f;
        return editText != null && (editText.getTransformationMethod() instanceof PasswordTransformationMethod);
    }
}
