package p562r3;

import android.annotation.SuppressLint;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.inputmethod.EditorInfo;
import androidx.annotation.NonNull;
import p397l3.C42826i;

/* compiled from: EditorInfoCompat.java */
@SuppressLint({"PrivateConstructorForUtilityClass"})
/* renamed from: r3.a */
/* loaded from: classes.dex */
public final class C63605a {

    /* renamed from: a */
    public static final String[] f253793a = new String[0];

    /* compiled from: EditorInfoCompat.java */
    /* renamed from: r3.a$a */
    public static class a {
        /* renamed from: a */
        public static void m198050a(@NonNull EditorInfo editorInfo, CharSequence charSequence, int i14) {
            editorInfo.setInitialSurroundingSubText(charSequence, i14);
        }
    }

    /* renamed from: a */
    public static boolean m198042a(CharSequence charSequence, int i14, int i15) {
        if (i15 == 0) {
            return Character.isLowSurrogate(charSequence.charAt(i14));
        }
        if (i15 != 1) {
            return false;
        }
        return Character.isHighSurrogate(charSequence.charAt(i14));
    }

    /* renamed from: b */
    public static boolean m198043b(int i14) {
        int i15 = i14 & 4095;
        return i15 == 129 || i15 == 225 || i15 == 18;
    }

    /* renamed from: c */
    public static void m198044c(@NonNull EditorInfo editorInfo, String[] strArr) {
        editorInfo.contentMimeTypes = strArr;
    }

    /* renamed from: d */
    public static void m198045d(@NonNull EditorInfo editorInfo, @NonNull CharSequence charSequence, int i14) {
        C42826i.m135060g(charSequence);
        if (Build.VERSION.SDK_INT >= 30) {
            a.m198050a(editorInfo, charSequence, i14);
            return;
        }
        int i15 = editorInfo.initialSelStart;
        int i16 = editorInfo.initialSelEnd;
        int i17 = i15 > i16 ? i16 - i14 : i15 - i14;
        int i18 = i15 > i16 ? i15 - i14 : i16 - i14;
        int length = charSequence.length();
        if (i14 < 0 || i17 < 0 || i18 > length) {
            m198048g(editorInfo, null, 0, 0);
            return;
        }
        if (m198043b(editorInfo.inputType)) {
            m198048g(editorInfo, null, 0, 0);
        } else if (length <= 2048) {
            m198048g(editorInfo, charSequence, i17, i18);
        } else {
            m198049h(editorInfo, charSequence, i17, i18);
        }
    }

    /* renamed from: e */
    public static void m198046e(@NonNull EditorInfo editorInfo, @NonNull CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 30) {
            a.m198050a(editorInfo, charSequence, 0);
        } else {
            m198045d(editorInfo, charSequence, 0);
        }
    }

    /* renamed from: f */
    public static void m198047f(@NonNull EditorInfo editorInfo, boolean z14) {
        if (editorInfo.extras == null) {
            editorInfo.extras = new Bundle();
        }
        editorInfo.extras.putBoolean("androidx.core.view.inputmethod.EditorInfoCompat.STYLUS_HANDWRITING_ENABLED", z14);
    }

    /* renamed from: g */
    public static void m198048g(EditorInfo editorInfo, CharSequence charSequence, int i14, int i15) {
        if (editorInfo.extras == null) {
            editorInfo.extras = new Bundle();
        }
        editorInfo.extras.putCharSequence("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SURROUNDING_TEXT", charSequence != null ? new SpannableStringBuilder(charSequence) : null);
        editorInfo.extras.putInt("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SELECTION_HEAD", i14);
        editorInfo.extras.putInt("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SELECTION_END", i15);
    }

    /* renamed from: h */
    public static void m198049h(EditorInfo editorInfo, CharSequence charSequence, int i14, int i15) {
        int i16 = i15 - i14;
        int i17 = i16 > 1024 ? 0 : i16;
        int i18 = 2048 - i17;
        int iMin = Math.min(charSequence.length() - i15, i18 - Math.min(i14, (int) (i18 * 0.8d)));
        int iMin2 = Math.min(i14, i18 - iMin);
        int i19 = i14 - iMin2;
        if (m198042a(charSequence, i19, 0)) {
            i19++;
            iMin2--;
        }
        if (m198042a(charSequence, (i15 + iMin) - 1, 1)) {
            iMin--;
        }
        m198048g(editorInfo, i17 != i16 ? TextUtils.concat(charSequence.subSequence(i19, i19 + iMin2), charSequence.subSequence(i15, iMin + i15)) : charSequence.subSequence(i19, iMin2 + i17 + iMin + i19), iMin2, i17 + iMin2);
    }
}
