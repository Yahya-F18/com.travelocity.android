package p034b3;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import androidx.annotation.NonNull;
import org.xmlpull.v1.XmlPullParser;

/* compiled from: TypedArrayUtils.java */
/* renamed from: b3.k */
/* loaded from: classes.dex */
public class C5942k {
    /* renamed from: a */
    public static int m26644a(@NonNull Context context, int i14, int i15) {
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(i14, typedValue, true);
        return typedValue.resourceId != 0 ? i14 : i15;
    }

    /* renamed from: b */
    public static boolean m26645b(@NonNull TypedArray typedArray, int i14, int i15, boolean z14) {
        return typedArray.getBoolean(i14, typedArray.getBoolean(i15, z14));
    }

    /* renamed from: c */
    public static Drawable m26646c(@NonNull TypedArray typedArray, int i14, int i15) {
        Drawable drawable = typedArray.getDrawable(i14);
        return drawable == null ? typedArray.getDrawable(i15) : drawable;
    }

    /* renamed from: d */
    public static int m26647d(@NonNull TypedArray typedArray, int i14, int i15, int i16) {
        return typedArray.getInt(i14, typedArray.getInt(i15, i16));
    }

    /* renamed from: e */
    public static boolean m26648e(@NonNull TypedArray typedArray, @NonNull XmlPullParser xmlPullParser, @NonNull String str, int i14, boolean z14) {
        return !m26659p(xmlPullParser, str) ? z14 : typedArray.getBoolean(i14, z14);
    }

    /* renamed from: f */
    public static int m26649f(@NonNull TypedArray typedArray, @NonNull XmlPullParser xmlPullParser, @NonNull String str, int i14, int i15) {
        return !m26659p(xmlPullParser, str) ? i15 : typedArray.getColor(i14, i15);
    }

    /* renamed from: g */
    public static ColorStateList m26650g(@NonNull TypedArray typedArray, @NonNull XmlPullParser xmlPullParser, Resources.Theme theme, @NonNull String str, int i14) {
        if (!m26659p(xmlPullParser, str)) {
            return null;
        }
        TypedValue typedValue = new TypedValue();
        typedArray.getValue(i14, typedValue);
        int i15 = typedValue.type;
        if (i15 != 2) {
            return (i15 < 28 || i15 > 31) ? C5934c.m26576d(typedArray.getResources(), typedArray.getResourceId(i14, 0), theme) : m26651h(typedValue);
        }
        throw new UnsupportedOperationException("Failed to resolve attribute at index " + i14 + ": " + typedValue);
    }

    @NonNull
    /* renamed from: h */
    public static ColorStateList m26651h(@NonNull TypedValue typedValue) {
        return ColorStateList.valueOf(typedValue.data);
    }

    /* renamed from: i */
    public static C5935d m26652i(@NonNull TypedArray typedArray, @NonNull XmlPullParser xmlPullParser, Resources.Theme theme, @NonNull String str, int i14, int i15) {
        if (m26659p(xmlPullParser, str)) {
            TypedValue typedValue = new TypedValue();
            typedArray.getValue(i14, typedValue);
            int i16 = typedValue.type;
            if (i16 >= 28 && i16 <= 31) {
                return C5935d.m26582b(typedValue.data);
            }
            C5935d c5935dM26585g = C5935d.m26585g(typedArray.getResources(), typedArray.getResourceId(i14, 0), theme);
            if (c5935dM26585g != null) {
                return c5935dM26585g;
            }
        }
        return C5935d.m26582b(i15);
    }

    /* renamed from: j */
    public static float m26653j(@NonNull TypedArray typedArray, @NonNull XmlPullParser xmlPullParser, @NonNull String str, int i14, float f14) {
        return !m26659p(xmlPullParser, str) ? f14 : typedArray.getFloat(i14, f14);
    }

    /* renamed from: k */
    public static int m26654k(@NonNull TypedArray typedArray, @NonNull XmlPullParser xmlPullParser, @NonNull String str, int i14, int i15) {
        return !m26659p(xmlPullParser, str) ? i15 : typedArray.getInt(i14, i15);
    }

    /* renamed from: l */
    public static int m26655l(@NonNull TypedArray typedArray, int i14, int i15, int i16) {
        return typedArray.getResourceId(i14, typedArray.getResourceId(i15, i16));
    }

    /* renamed from: m */
    public static String m26656m(@NonNull TypedArray typedArray, int i14, int i15) {
        String string = typedArray.getString(i14);
        return string == null ? typedArray.getString(i15) : string;
    }

    /* renamed from: n */
    public static CharSequence m26657n(@NonNull TypedArray typedArray, int i14, int i15) {
        CharSequence text = typedArray.getText(i14);
        return text == null ? typedArray.getText(i15) : text;
    }

    /* renamed from: o */
    public static CharSequence[] m26658o(@NonNull TypedArray typedArray, int i14, int i15) {
        CharSequence[] textArray = typedArray.getTextArray(i14);
        return textArray == null ? typedArray.getTextArray(i15) : textArray;
    }

    /* renamed from: p */
    public static boolean m26659p(@NonNull XmlPullParser xmlPullParser, @NonNull String str) {
        return xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", str) != null;
    }

    @NonNull
    /* renamed from: q */
    public static TypedArray m26660q(@NonNull Resources resources, Resources.Theme theme, @NonNull AttributeSet attributeSet, @NonNull int[] iArr) {
        return theme == null ? resources.obtainAttributes(attributeSet, iArr) : theme.obtainStyledAttributes(attributeSet, iArr, 0, 0);
    }
}
