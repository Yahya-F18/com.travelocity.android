package p438n3;

import android.annotation.SuppressLint;
import android.view.accessibility.AccessibilityEvent;
import androidx.annotation.NonNull;

/* compiled from: AccessibilityEventCompat.java */
/* renamed from: n3.b */
/* loaded from: classes.dex */
public final class C53637b {
    @SuppressLint({"WrongConstant"})
    /* renamed from: a */
    public static int m168111a(@NonNull AccessibilityEvent accessibilityEvent) {
        return accessibilityEvent.getContentChangeTypes();
    }

    /* renamed from: b */
    public static void m168112b(@NonNull AccessibilityEvent accessibilityEvent, int i14) {
        accessibilityEvent.setContentChangeTypes(i14);
    }
}
