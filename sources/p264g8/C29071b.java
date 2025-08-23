package p264g8;

import android.view.View;
import android.view.ViewGroup;

/* compiled from: ViewBindings.java */
/* renamed from: g8.b */
/* loaded from: classes12.dex */
public class C29071b {
    /* renamed from: a */
    public static <T extends View> T m86554a(View view, int i14) {
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i15 = 0; i15 < childCount; i15++) {
            T t14 = (T) viewGroup.getChildAt(i15).findViewById(i14);
            if (t14 != null) {
                return t14;
            }
        }
        return null;
    }
}
