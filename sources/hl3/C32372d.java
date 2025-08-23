package hl3;

import android.util.Property;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.google.android.material.C18818R;

/* compiled from: ChildrenAlphaProperty.java */
/* renamed from: hl3.d */
/* loaded from: classes10.dex */
public class C32372d extends Property<ViewGroup, Float> {

    /* renamed from: a */
    public static final Property<ViewGroup, Float> f121746a = new C32372d("childrenAlpha");

    public C32372d(String str) {
        super(Float.class, str);
    }

    @Override // android.util.Property
    @NonNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public Float get(@NonNull ViewGroup viewGroup) {
        Float f14 = (Float) viewGroup.getTag(C18818R.id.mtrl_internal_children_alpha_tag);
        return f14 != null ? f14 : Float.valueOf(1.0f);
    }

    @Override // android.util.Property
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void set(@NonNull ViewGroup viewGroup, @NonNull Float f14) {
        float fFloatValue = f14.floatValue();
        viewGroup.setTag(C18818R.id.mtrl_internal_children_alpha_tag, f14);
        int childCount = viewGroup.getChildCount();
        for (int i14 = 0; i14 < childCount; i14++) {
            viewGroup.getChildAt(i14).setAlpha(fFloatValue);
        }
    }
}
