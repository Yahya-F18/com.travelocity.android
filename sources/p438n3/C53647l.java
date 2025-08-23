package p438n3;

import android.view.View;
import android.view.accessibility.AccessibilityRecord;
import androidx.annotation.NonNull;

/* compiled from: AccessibilityRecordCompat.java */
/* renamed from: n3.l */
/* loaded from: classes.dex */
public class C53647l {
    /* renamed from: a */
    public static void m168257a(@NonNull AccessibilityRecord accessibilityRecord, int i14) {
        accessibilityRecord.setMaxScrollX(i14);
    }

    /* renamed from: b */
    public static void m168258b(@NonNull AccessibilityRecord accessibilityRecord, int i14) {
        accessibilityRecord.setMaxScrollY(i14);
    }

    /* renamed from: c */
    public static void m168259c(@NonNull AccessibilityRecord accessibilityRecord, View view, int i14) {
        accessibilityRecord.setSource(view, i14);
    }
}
