package com.google.android.material.timepicker;

import android.content.Context;
import android.content.res.Configuration;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Checkable;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.google.android.material.C18818R;
import com.google.android.material.chip.Chip;
import com.google.android.material.internal.C18974l;
import com.google.android.material.internal.C18977o;
import com.google.android.material.textfield.TextInputLayout;
import p423m3.C46023c1;

/* loaded from: classes10.dex */
class ChipTextInputComboView extends FrameLayout implements Checkable {

    /* renamed from: d */
    public final Chip f63121d;

    /* renamed from: e */
    public final TextInputLayout f63122e;

    /* renamed from: f */
    public final EditText f63123f;

    /* renamed from: g */
    public TextWatcher f63124g;

    /* renamed from: h */
    public TextView f63125h;

    /* renamed from: com.google.android.material.timepicker.ChipTextInputComboView$b */
    public class C19091b extends C18974l {
        public C19091b() {
        }

        @Override // com.google.android.material.internal.C18974l, android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (TextUtils.isEmpty(editable)) {
                ChipTextInputComboView.this.f63121d.setText(ChipTextInputComboView.this.m52041c("00"));
                return;
            }
            String strM52041c = ChipTextInputComboView.this.m52041c(editable);
            Chip chip = ChipTextInputComboView.this.f63121d;
            if (TextUtils.isEmpty(strM52041c)) {
                strM52041c = ChipTextInputComboView.this.m52041c("00");
            }
            chip.setText(strM52041c);
        }
    }

    public ChipTextInputComboView(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: c */
    public final String m52041c(CharSequence charSequence) {
        return TimeModel.m52078a(getResources(), charSequence);
    }

    /* renamed from: d */
    public final void m52042d() {
        this.f63123f.setImeHintLocales(getContext().getResources().getConfiguration().getLocales());
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.f63121d.isChecked();
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        m52042d();
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z14) {
        this.f63121d.setChecked(z14);
        this.f63123f.setVisibility(z14 ? 0 : 4);
        this.f63121d.setVisibility(z14 ? 8 : 0);
        if (isChecked()) {
            C18977o.m51130n(this.f63123f);
        }
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.f63121d.setOnClickListener(onClickListener);
    }

    @Override // android.view.View
    public void setTag(int i14, Object obj) {
        this.f63121d.setTag(i14, obj);
    }

    @Override // android.widget.Checkable
    public void toggle() {
        this.f63121d.toggle();
    }

    public ChipTextInputComboView(@NonNull Context context, AttributeSet attributeSet, int i14) {
        super(context, attributeSet, i14);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        Chip chip = (Chip) layoutInflaterFrom.inflate(C18818R.layout.material_time_chip, (ViewGroup) this, false);
        this.f63121d = chip;
        chip.setAccessibilityClassName("android.view.View");
        TextInputLayout textInputLayout = (TextInputLayout) layoutInflaterFrom.inflate(C18818R.layout.material_time_input, (ViewGroup) this, false);
        this.f63122e = textInputLayout;
        EditText editText = textInputLayout.getEditText();
        this.f63123f = editText;
        editText.setVisibility(4);
        C19091b c19091b = new C19091b();
        this.f63124g = c19091b;
        editText.addTextChangedListener(c19091b);
        m52042d();
        addView(chip);
        addView(textInputLayout);
        this.f63125h = (TextView) findViewById(C18818R.id.material_label);
        editText.setId(C46023c1.m145014k());
        C46023c1.m144958B0(this.f63125h, editText.getId());
        editText.setSaveEnabled(false);
        editText.setLongClickable(false);
    }
}
