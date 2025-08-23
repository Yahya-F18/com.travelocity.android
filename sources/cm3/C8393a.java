package cm3;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import com.google.android.material.C18818R;
import p330j.C35847d;

/* compiled from: MaterialThemeOverlay.java */
/* renamed from: cm3.a */
/* loaded from: classes10.dex */
public class C8393a {

    /* renamed from: a */
    public static final int[] f42879a = {R.attr.theme, C18818R.attr.theme};

    /* renamed from: b */
    public static final int[] f42880b = {C18818R.attr.materialThemeOverlay};

    /* renamed from: a */
    public static int m34296a(@NonNull Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f42879a);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        return resourceId != 0 ? resourceId : resourceId2;
    }

    /* renamed from: b */
    public static int m34297b(@NonNull Context context, AttributeSet attributeSet, int i14, int i15) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f42880b, i14, i15);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        return resourceId;
    }

    @NonNull
    /* renamed from: c */
    public static Context m34298c(@NonNull Context context, AttributeSet attributeSet, int i14, int i15) {
        int iM34297b = m34297b(context, attributeSet, i14, i15);
        boolean z14 = (context instanceof C35847d) && ((C35847d) context).m107182c() == iM34297b;
        if (iM34297b == 0 || z14) {
            return context;
        }
        C35847d c35847d = new C35847d(context, iM34297b);
        int iM34296a = m34296a(context, attributeSet);
        if (iM34296a != 0) {
            c35847d.getTheme().applyStyle(iM34296a, true);
        }
        return c35847d;
    }
}
