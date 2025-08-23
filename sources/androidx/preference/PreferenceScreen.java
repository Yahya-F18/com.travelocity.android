package androidx.preference;

import android.content.Context;
import android.util.AttributeSet;
import p034b3.C5942k;

/* loaded from: classes12.dex */
public final class PreferenceScreen extends PreferenceGroup {

    /* renamed from: M */
    public boolean f25618M;

    public PreferenceScreen(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, C5942k.m26644a(context, C4628R.attr.preferenceScreenStyle, android.R.attr.preferenceScreenStyle));
        this.f25618M = true;
    }

    @Override // androidx.preference.Preference
    /* renamed from: A */
    public void mo22039A() {
        if (m22071m() == null && m22070l() == null && m22084M() != 0) {
            m22076t();
            throw null;
        }
    }
}
