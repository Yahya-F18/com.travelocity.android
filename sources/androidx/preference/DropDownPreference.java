package androidx.preference;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Spinner;

/* loaded from: classes12.dex */
public class DropDownPreference extends ListPreference {

    /* renamed from: P */
    public final Context f25563P;

    /* renamed from: Q */
    public final ArrayAdapter f25564Q;

    /* renamed from: R */
    public Spinner f25565R;

    /* renamed from: S */
    public final AdapterView.OnItemSelectedListener f25566S;

    public DropDownPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C4628R.attr.dropdownPreferenceStyle);
    }

    @Override // androidx.preference.DialogPreference, androidx.preference.Preference
    /* renamed from: A */
    public void mo22039A() {
        this.f25565R.performClick();
    }

    /* renamed from: S */
    public ArrayAdapter m22040S() {
        return new ArrayAdapter(this.f25563P, android.R.layout.simple_spinner_dropdown_item);
    }

    /* renamed from: T */
    public final void m22041T() {
        this.f25564Q.clear();
        if (m22048M() != null) {
            for (CharSequence charSequence : m22048M()) {
                this.f25564Q.add(charSequence.toString());
            }
        }
    }

    @Override // androidx.preference.Preference
    /* renamed from: y */
    public void mo22042y() {
        super.mo22042y();
        this.f25564Q.notifyDataSetChanged();
    }

    public DropDownPreference(Context context, AttributeSet attributeSet, int i14) {
        this(context, attributeSet, i14, 0);
    }

    public DropDownPreference(Context context, AttributeSet attributeSet, int i14, int i15) {
        super(context, attributeSet, i14, i15);
        this.f25566S = new C4620a();
        this.f25563P = context;
        this.f25564Q = m22040S();
        m22041T();
    }

    /* renamed from: androidx.preference.DropDownPreference$a */
    public class C4620a implements AdapterView.OnItemSelectedListener {
        public C4620a() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView<?> adapterView, View view, int i14, long j14) {
            if (i14 >= 0) {
                String string = DropDownPreference.this.m22050O()[i14].toString();
                if (string.equals(DropDownPreference.this.m22051P()) || !DropDownPreference.this.m22066a(string)) {
                    return;
                }
                DropDownPreference.this.m22053R(string);
            }
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView<?> adapterView) {
        }
    }
}
