package androidx.preference;

import android.content.Context;
import android.util.AttributeSet;
import p034b3.C5942k;

/* loaded from: classes12.dex */
public class PreferenceCategory extends PreferenceGroup {
    public PreferenceCategory(Context context, AttributeSet attributeSet, int i14, int i15) {
        super(context, attributeSet, i14, i15);
    }

    @Override // androidx.preference.Preference
    /* renamed from: J */
    public boolean mo22044J() {
        return !super.mo22079x();
    }

    @Override // androidx.preference.Preference
    /* renamed from: x */
    public boolean mo22079x() {
        return false;
    }

    public PreferenceCategory(Context context, AttributeSet attributeSet, int i14) {
        this(context, attributeSet, i14, 0);
    }

    public PreferenceCategory(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C5942k.m26644a(context, C4628R.attr.preferenceCategoryStyle, android.R.attr.preferenceCategoryStyle));
    }
}
