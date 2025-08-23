package p034b3;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.StateSet;
import android.util.TypedValue;
import android.util.Xml;
import androidx.annotation.NonNull;
import androidx.core.C3728R;
import com.expedia.bookings.data.SuggestionResultType;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p259g3.C28834a;

/* compiled from: ColorStateListInflaterCompat.java */
/* renamed from: b3.c */
/* loaded from: classes.dex */
public final class C5934c {

    /* renamed from: a */
    public static final ThreadLocal<TypedValue> f31096a = new ThreadLocal<>();

    @NonNull
    /* renamed from: a */
    public static ColorStateList m26573a(@NonNull Resources resources, @NonNull XmlPullParser xmlPullParser, Resources.Theme theme) throws XmlPullParserException, IOException {
        int next;
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xmlPullParser);
        do {
            next = xmlPullParser.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next == 2) {
            return m26574b(resources, xmlPullParser, attributeSetAsAttributeSet, theme);
        }
        throw new XmlPullParserException("No start tag found");
    }

    @NonNull
    /* renamed from: b */
    public static ColorStateList m26574b(@NonNull Resources resources, @NonNull XmlPullParser xmlPullParser, @NonNull AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        String name = xmlPullParser.getName();
        if (name.equals("selector")) {
            return m26577e(resources, xmlPullParser, attributeSet, theme);
        }
        throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": invalid color state list tag " + name);
    }

    @NonNull
    /* renamed from: c */
    public static TypedValue m26575c() {
        ThreadLocal<TypedValue> threadLocal = f31096a;
        TypedValue typedValue = threadLocal.get();
        if (typedValue != null) {
            return typedValue;
        }
        TypedValue typedValue2 = new TypedValue();
        threadLocal.set(typedValue2);
        return typedValue2;
    }

    /* renamed from: d */
    public static ColorStateList m26576d(@NonNull Resources resources, int i14, Resources.Theme theme) {
        try {
            return m26573a(resources, resources.getXml(i14), theme);
        } catch (Exception e14) {
            Log.e("CSLCompat", "Failed to inflate ColorStateList.", e14);
            return null;
        }
    }

    /* renamed from: e */
    public static ColorStateList m26577e(@NonNull Resources resources, @NonNull XmlPullParser xmlPullParser, @NonNull AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        int depth;
        int color;
        Resources resources2 = resources;
        int i14 = 1;
        int depth2 = xmlPullParser.getDepth() + 1;
        int[][] iArr = new int[20][];
        int[] iArrM26616a = new int[20];
        int i15 = 0;
        while (true) {
            int next = xmlPullParser.next();
            if (next == i14 || ((depth = xmlPullParser.getDepth()) < depth2 && next == 3)) {
                break;
            }
            if (next == 2 && depth <= depth2 && xmlPullParser.getName().equals("item")) {
                TypedArray typedArrayM26580h = m26580h(resources2, theme, attributeSet, C3728R.styleable.ColorStateListItem);
                int resourceId = typedArrayM26580h.getResourceId(C3728R.styleable.ColorStateListItem_android_color, -1);
                if (resourceId == -1 || m26578f(resources2, resourceId)) {
                    color = typedArrayM26580h.getColor(C3728R.styleable.ColorStateListItem_android_color, -65281);
                } else {
                    try {
                        color = m26573a(resources2, resources2.getXml(resourceId), theme).getDefaultColor();
                    } catch (Exception unused) {
                        color = typedArrayM26580h.getColor(C3728R.styleable.ColorStateListItem_android_color, -65281);
                    }
                }
                float f14 = 1.0f;
                if (typedArrayM26580h.hasValue(C3728R.styleable.ColorStateListItem_android_alpha)) {
                    f14 = typedArrayM26580h.getFloat(C3728R.styleable.ColorStateListItem_android_alpha, 1.0f);
                } else if (typedArrayM26580h.hasValue(C3728R.styleable.ColorStateListItem_alpha)) {
                    f14 = typedArrayM26580h.getFloat(C3728R.styleable.ColorStateListItem_alpha, 1.0f);
                }
                float f15 = (Build.VERSION.SDK_INT < 31 || !typedArrayM26580h.hasValue(C3728R.styleable.ColorStateListItem_android_lStar)) ? typedArrayM26580h.getFloat(C3728R.styleable.ColorStateListItem_lStar, -1.0f) : typedArrayM26580h.getFloat(C3728R.styleable.ColorStateListItem_android_lStar, -1.0f);
                typedArrayM26580h.recycle();
                int attributeCount = attributeSet.getAttributeCount();
                int[] iArr2 = new int[attributeCount];
                int i16 = 0;
                for (int i17 = 0; i17 < attributeCount; i17++) {
                    int attributeNameResource = attributeSet.getAttributeNameResource(i17);
                    if (attributeNameResource != 16843173 && attributeNameResource != 16843551 && attributeNameResource != C3728R.attr.alpha && attributeNameResource != C3728R.attr.lStar) {
                        int i18 = i16 + 1;
                        if (!attributeSet.getAttributeBooleanValue(i17, false)) {
                            attributeNameResource = -attributeNameResource;
                        }
                        iArr2[i16] = attributeNameResource;
                        i16 = i18;
                    }
                }
                int[] iArrTrimStateSet = StateSet.trimStateSet(iArr2, i16);
                iArrM26616a = C5938g.m26616a(iArrM26616a, i15, m26579g(color, f14, f15));
                iArr = (int[][]) C5938g.m26617b(iArr, i15, iArrTrimStateSet);
                i15++;
            }
            i14 = 1;
            resources2 = resources;
        }
        int[] iArr3 = new int[i15];
        int[][] iArr4 = new int[i15][];
        System.arraycopy(iArrM26616a, 0, iArr3, 0, i15);
        System.arraycopy(iArr, 0, iArr4, 0, i15);
        return new ColorStateList(iArr4, iArr3);
    }

    /* renamed from: f */
    public static boolean m26578f(@NonNull Resources resources, int i14) throws Resources.NotFoundException {
        TypedValue typedValueM26575c = m26575c();
        resources.getValue(i14, typedValueM26575c, true);
        int i15 = typedValueM26575c.type;
        return i15 >= 28 && i15 <= 31;
    }

    /* renamed from: g */
    public static int m26579g(int i14, float f14, float f15) {
        boolean z14 = f15 >= 0.0f && f15 <= 100.0f;
        if (f14 == 1.0f && !z14) {
            return i14;
        }
        int iM85883b = C28834a.m85883b((int) ((Color.alpha(i14) * f14) + 0.5f), 0, SuggestionResultType.REGION);
        if (z14) {
            C5932a c5932aM26550c = C5932a.m26550c(i14);
            i14 = C5932a.m26554m(c5932aM26550c.m26560j(), c5932aM26550c.m26559i(), f15);
        }
        return (i14 & 16777215) | (iM85883b << 24);
    }

    /* renamed from: h */
    public static TypedArray m26580h(Resources resources, Resources.Theme theme, AttributeSet attributeSet, int[] iArr) {
        return theme == null ? resources.obtainAttributes(attributeSet, iArr) : theme.obtainStyledAttributes(attributeSet, iArr, 0, 0);
    }
}
