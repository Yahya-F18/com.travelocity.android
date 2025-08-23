package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.TypedValue;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.C1533R;
import com.expedia.bookings.utils.Constants;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.concurrent.ConcurrentHashMap;
import p423m3.C46023c1;

/* compiled from: AppCompatTextViewAutoSizeHelper.java */
/* renamed from: androidx.appcompat.widget.o */
/* loaded from: classes.dex */
public class C1706o {

    /* renamed from: l */
    public static final RectF f8361l = new RectF();

    /* renamed from: m */
    @SuppressLint({"BanConcurrentHashMap"})
    public static ConcurrentHashMap<String, Method> f8362m = new ConcurrentHashMap<>();

    /* renamed from: h */
    public TextPaint f8370h;

    /* renamed from: i */
    @NonNull
    public final TextView f8371i;

    /* renamed from: j */
    public final Context f8372j;

    /* renamed from: a */
    public int f8363a = 0;

    /* renamed from: b */
    public boolean f8364b = false;

    /* renamed from: c */
    public float f8365c = -1.0f;

    /* renamed from: d */
    public float f8366d = -1.0f;

    /* renamed from: e */
    public float f8367e = -1.0f;

    /* renamed from: f */
    public int[] f8368f = new int[0];

    /* renamed from: g */
    public boolean f8369g = false;

    /* renamed from: k */
    public final d f8373k = new c();

    /* compiled from: AppCompatTextViewAutoSizeHelper.java */
    /* renamed from: androidx.appcompat.widget.o$a */
    public static final class a {
        @NonNull
        /* renamed from: a */
        public static StaticLayout m5820a(@NonNull CharSequence charSequence, @NonNull Layout.Alignment alignment, int i14, int i15, @NonNull TextView textView, @NonNull TextPaint textPaint, @NonNull d dVar) {
            StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), textPaint, i14);
            StaticLayout.Builder hyphenationFrequency = builderObtain.setAlignment(alignment).setLineSpacing(textView.getLineSpacingExtra(), textView.getLineSpacingMultiplier()).setIncludePad(textView.getIncludeFontPadding()).setBreakStrategy(textView.getBreakStrategy()).setHyphenationFrequency(textView.getHyphenationFrequency());
            if (i15 == -1) {
                i15 = Integer.MAX_VALUE;
            }
            hyphenationFrequency.setMaxLines(i15);
            try {
                dVar.mo5821a(builderObtain, textView);
            } catch (ClassCastException unused) {
                Log.w("ACTVAutoSizeHelper", "Failed to obtain TextDirectionHeuristic, auto size may be incorrect");
            }
            return builderObtain.build();
        }
    }

    /* compiled from: AppCompatTextViewAutoSizeHelper.java */
    /* renamed from: androidx.appcompat.widget.o$b */
    public static class b extends d {
    }

    /* compiled from: AppCompatTextViewAutoSizeHelper.java */
    /* renamed from: androidx.appcompat.widget.o$c */
    public static class c extends b {
        @Override // androidx.appcompat.widget.C1706o.d
        /* renamed from: a */
        public void mo5821a(StaticLayout.Builder builder, TextView textView) {
            builder.setTextDirection(textView.getTextDirectionHeuristic());
        }

        @Override // androidx.appcompat.widget.C1706o.d
        /* renamed from: b */
        public boolean mo5822b(TextView textView) {
            return textView.isHorizontallyScrollable();
        }
    }

    /* compiled from: AppCompatTextViewAutoSizeHelper.java */
    /* renamed from: androidx.appcompat.widget.o$d */
    public static class d {
        /* renamed from: a */
        public void mo5821a(StaticLayout.Builder builder, TextView textView) {
            throw null;
        }

        /* renamed from: b */
        public boolean mo5822b(TextView textView) {
            throw null;
        }
    }

    public C1706o(@NonNull TextView textView) {
        this.f8371i = textView;
        this.f8372j = textView.getContext();
    }

    /* renamed from: k */
    public static Method m5794k(@NonNull String str) throws SecurityException {
        try {
            Method declaredMethod = f8362m.get(str);
            if (declaredMethod != null || (declaredMethod = TextView.class.getDeclaredMethod(str, null)) == null) {
                return declaredMethod;
            }
            declaredMethod.setAccessible(true);
            f8362m.put(str, declaredMethod);
            return declaredMethod;
        } catch (Exception e14) {
            Log.w("ACTVAutoSizeHelper", "Failed to retrieve TextView#" + str + "() method", e14);
            return null;
        }
    }

    @SuppressLint({"BanUncheckedReflection"})
    /* renamed from: m */
    public static <T> T m5795m(@NonNull Object obj, @NonNull String str, @NonNull T t14) {
        try {
            return (T) m5794k(str).invoke(obj, null);
        } catch (Exception e14) {
            Log.w("ACTVAutoSizeHelper", "Failed to invoke TextView#" + str + "() method", e14);
            return t14;
        }
    }

    /* renamed from: a */
    public void m5796a() {
        if (m5807n()) {
            if (this.f8364b) {
                if (this.f8371i.getMeasuredHeight() <= 0 || this.f8371i.getMeasuredWidth() <= 0) {
                    return;
                }
                int measuredWidth = this.f8373k.mo5822b(this.f8371i) ? Constants.DEFAULT_MAX_CACHE_SIZE : (this.f8371i.getMeasuredWidth() - this.f8371i.getTotalPaddingLeft()) - this.f8371i.getTotalPaddingRight();
                int height = (this.f8371i.getHeight() - this.f8371i.getCompoundPaddingBottom()) - this.f8371i.getCompoundPaddingTop();
                if (measuredWidth <= 0 || height <= 0) {
                    return;
                }
                RectF rectF = f8361l;
                synchronized (rectF) {
                    try {
                        rectF.setEmpty();
                        rectF.right = measuredWidth;
                        rectF.bottom = height;
                        float fM5800e = m5800e(rectF);
                        if (fM5800e != this.f8371i.getTextSize()) {
                            m5813t(0, fM5800e);
                        }
                    } finally {
                    }
                }
            }
            this.f8364b = true;
        }
    }

    /* renamed from: b */
    public final int[] m5797b(int[] iArr) {
        int length = iArr.length;
        if (length != 0) {
            Arrays.sort(iArr);
            ArrayList arrayList = new ArrayList();
            for (int i14 : iArr) {
                if (i14 > 0 && Collections.binarySearch(arrayList, Integer.valueOf(i14)) < 0) {
                    arrayList.add(Integer.valueOf(i14));
                }
            }
            if (length != arrayList.size()) {
                int size = arrayList.size();
                int[] iArr2 = new int[size];
                for (int i15 = 0; i15 < size; i15++) {
                    iArr2[i15] = ((Integer) arrayList.get(i15)).intValue();
                }
                return iArr2;
            }
        }
        return iArr;
    }

    /* renamed from: c */
    public final void m5798c() {
        this.f8363a = 0;
        this.f8366d = -1.0f;
        this.f8367e = -1.0f;
        this.f8365c = -1.0f;
        this.f8368f = new int[0];
        this.f8364b = false;
    }

    @NonNull
    /* renamed from: d */
    public StaticLayout m5799d(@NonNull CharSequence charSequence, @NonNull Layout.Alignment alignment, int i14, int i15) {
        return a.m5820a(charSequence, alignment, i14, i15, this.f8371i, this.f8370h, this.f8373k);
    }

    /* renamed from: e */
    public final int m5800e(RectF rectF) {
        int length = this.f8368f.length;
        if (length == 0) {
            throw new IllegalStateException("No available text sizes to choose from.");
        }
        int i14 = 1;
        int i15 = length - 1;
        int i16 = 0;
        while (i14 <= i15) {
            int i17 = (i14 + i15) / 2;
            if (m5817x(this.f8368f[i17], rectF)) {
                int i18 = i17 + 1;
                i16 = i14;
                i14 = i18;
            } else {
                i16 = i17 - 1;
                i15 = i16;
            }
        }
        return this.f8368f[i16];
    }

    /* renamed from: f */
    public int m5801f() {
        return Math.round(this.f8367e);
    }

    /* renamed from: g */
    public int m5802g() {
        return Math.round(this.f8366d);
    }

    /* renamed from: h */
    public int m5803h() {
        return Math.round(this.f8365c);
    }

    /* renamed from: i */
    public int[] m5804i() {
        return this.f8368f;
    }

    /* renamed from: j */
    public int m5805j() {
        return this.f8363a;
    }

    /* renamed from: l */
    public void m5806l(int i14) {
        TextPaint textPaint = this.f8370h;
        if (textPaint == null) {
            this.f8370h = new TextPaint();
        } else {
            textPaint.reset();
        }
        this.f8370h.set(this.f8371i.getPaint());
        this.f8370h.setTextSize(i14);
    }

    /* renamed from: n */
    public boolean m5807n() {
        return m5818y() && this.f8363a != 0;
    }

    /* renamed from: o */
    public void m5808o(AttributeSet attributeSet, int i14) throws Resources.NotFoundException, IllegalArgumentException {
        int resourceId;
        TypedArray typedArrayObtainStyledAttributes = this.f8372j.obtainStyledAttributes(attributeSet, C1533R.styleable.AppCompatTextView, i14, 0);
        TextView textView = this.f8371i;
        C46023c1.m145017l0(textView, textView.getContext(), C1533R.styleable.AppCompatTextView, attributeSet, typedArrayObtainStyledAttributes, i14, 0);
        if (typedArrayObtainStyledAttributes.hasValue(C1533R.styleable.AppCompatTextView_autoSizeTextType)) {
            this.f8363a = typedArrayObtainStyledAttributes.getInt(C1533R.styleable.AppCompatTextView_autoSizeTextType, 0);
        }
        float dimension = typedArrayObtainStyledAttributes.hasValue(C1533R.styleable.AppCompatTextView_autoSizeStepGranularity) ? typedArrayObtainStyledAttributes.getDimension(C1533R.styleable.AppCompatTextView_autoSizeStepGranularity, -1.0f) : -1.0f;
        float dimension2 = typedArrayObtainStyledAttributes.hasValue(C1533R.styleable.AppCompatTextView_autoSizeMinTextSize) ? typedArrayObtainStyledAttributes.getDimension(C1533R.styleable.AppCompatTextView_autoSizeMinTextSize, -1.0f) : -1.0f;
        float dimension3 = typedArrayObtainStyledAttributes.hasValue(C1533R.styleable.AppCompatTextView_autoSizeMaxTextSize) ? typedArrayObtainStyledAttributes.getDimension(C1533R.styleable.AppCompatTextView_autoSizeMaxTextSize, -1.0f) : -1.0f;
        if (typedArrayObtainStyledAttributes.hasValue(C1533R.styleable.AppCompatTextView_autoSizePresetSizes) && (resourceId = typedArrayObtainStyledAttributes.getResourceId(C1533R.styleable.AppCompatTextView_autoSizePresetSizes, 0)) > 0) {
            TypedArray typedArrayObtainTypedArray = typedArrayObtainStyledAttributes.getResources().obtainTypedArray(resourceId);
            m5815v(typedArrayObtainTypedArray);
            typedArrayObtainTypedArray.recycle();
        }
        typedArrayObtainStyledAttributes.recycle();
        if (!m5818y()) {
            this.f8363a = 0;
            return;
        }
        if (this.f8363a == 1) {
            if (!this.f8369g) {
                DisplayMetrics displayMetrics = this.f8372j.getResources().getDisplayMetrics();
                if (dimension2 == -1.0f) {
                    dimension2 = TypedValue.applyDimension(2, 12.0f, displayMetrics);
                }
                if (dimension3 == -1.0f) {
                    dimension3 = TypedValue.applyDimension(2, 112.0f, displayMetrics);
                }
                if (dimension == -1.0f) {
                    dimension = 1.0f;
                }
                m5819z(dimension2, dimension3, dimension);
            }
            m5814u();
        }
    }

    /* renamed from: p */
    public void m5809p(int i14, int i15, int i16, int i17) throws IllegalArgumentException {
        if (m5818y()) {
            DisplayMetrics displayMetrics = this.f8372j.getResources().getDisplayMetrics();
            m5819z(TypedValue.applyDimension(i17, i14, displayMetrics), TypedValue.applyDimension(i17, i15, displayMetrics), TypedValue.applyDimension(i17, i16, displayMetrics));
            if (m5814u()) {
                m5796a();
            }
        }
    }

    /* renamed from: q */
    public void m5810q(@NonNull int[] iArr, int i14) throws IllegalArgumentException {
        if (m5818y()) {
            int length = iArr.length;
            if (length > 0) {
                int[] iArrCopyOf = new int[length];
                if (i14 == 0) {
                    iArrCopyOf = Arrays.copyOf(iArr, length);
                } else {
                    DisplayMetrics displayMetrics = this.f8372j.getResources().getDisplayMetrics();
                    for (int i15 = 0; i15 < length; i15++) {
                        iArrCopyOf[i15] = Math.round(TypedValue.applyDimension(i14, iArr[i15], displayMetrics));
                    }
                }
                this.f8368f = m5797b(iArrCopyOf);
                if (!m5816w()) {
                    throw new IllegalArgumentException("None of the preset sizes is valid: " + Arrays.toString(iArr));
                }
            } else {
                this.f8369g = false;
            }
            if (m5814u()) {
                m5796a();
            }
        }
    }

    /* renamed from: r */
    public void m5811r(int i14) throws IllegalArgumentException {
        if (m5818y()) {
            if (i14 == 0) {
                m5798c();
                return;
            }
            if (i14 != 1) {
                throw new IllegalArgumentException("Unknown auto-size text type: " + i14);
            }
            DisplayMetrics displayMetrics = this.f8372j.getResources().getDisplayMetrics();
            m5819z(TypedValue.applyDimension(2, 12.0f, displayMetrics), TypedValue.applyDimension(2, 112.0f, displayMetrics), 1.0f);
            if (m5814u()) {
                m5796a();
            }
        }
    }

    @SuppressLint({"BanUncheckedReflection"})
    /* renamed from: s */
    public final void m5812s(float f14) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (f14 != this.f8371i.getPaint().getTextSize()) {
            this.f8371i.getPaint().setTextSize(f14);
            boolean zIsInLayout = this.f8371i.isInLayout();
            if (this.f8371i.getLayout() != null) {
                this.f8364b = false;
                try {
                    Method methodM5794k = m5794k("nullLayouts");
                    if (methodM5794k != null) {
                        methodM5794k.invoke(this.f8371i, null);
                    }
                } catch (Exception e14) {
                    Log.w("ACTVAutoSizeHelper", "Failed to invoke TextView#nullLayouts() method", e14);
                }
                if (zIsInLayout) {
                    this.f8371i.forceLayout();
                } else {
                    this.f8371i.requestLayout();
                }
                this.f8371i.invalidate();
            }
        }
    }

    /* renamed from: t */
    public void m5813t(int i14, float f14) {
        Context context = this.f8372j;
        m5812s(TypedValue.applyDimension(i14, f14, (context == null ? Resources.getSystem() : context.getResources()).getDisplayMetrics()));
    }

    /* renamed from: u */
    public final boolean m5814u() {
        if (m5818y() && this.f8363a == 1) {
            if (!this.f8369g || this.f8368f.length == 0) {
                int iFloor = ((int) Math.floor((this.f8367e - this.f8366d) / this.f8365c)) + 1;
                int[] iArr = new int[iFloor];
                for (int i14 = 0; i14 < iFloor; i14++) {
                    iArr[i14] = Math.round(this.f8366d + (i14 * this.f8365c));
                }
                this.f8368f = m5797b(iArr);
            }
            this.f8364b = true;
        } else {
            this.f8364b = false;
        }
        return this.f8364b;
    }

    /* renamed from: v */
    public final void m5815v(TypedArray typedArray) {
        int length = typedArray.length();
        int[] iArr = new int[length];
        if (length > 0) {
            for (int i14 = 0; i14 < length; i14++) {
                iArr[i14] = typedArray.getDimensionPixelSize(i14, -1);
            }
            this.f8368f = m5797b(iArr);
            m5816w();
        }
    }

    /* renamed from: w */
    public final boolean m5816w() {
        boolean z14 = this.f8368f.length > 0;
        this.f8369g = z14;
        if (z14) {
            this.f8363a = 1;
            this.f8366d = r0[0];
            this.f8367e = r0[r1 - 1];
            this.f8365c = -1.0f;
        }
        return z14;
    }

    /* renamed from: x */
    public final boolean m5817x(int i14, RectF rectF) {
        CharSequence transformation;
        CharSequence text = this.f8371i.getText();
        TransformationMethod transformationMethod = this.f8371i.getTransformationMethod();
        if (transformationMethod != null && (transformation = transformationMethod.getTransformation(text, this.f8371i)) != null) {
            text = transformation;
        }
        int maxLines = this.f8371i.getMaxLines();
        m5806l(i14);
        StaticLayout staticLayoutM5799d = m5799d(text, (Layout.Alignment) m5795m(this.f8371i, "getLayoutAlignment", Layout.Alignment.ALIGN_NORMAL), Math.round(rectF.right), maxLines);
        return (maxLines == -1 || (staticLayoutM5799d.getLineCount() <= maxLines && staticLayoutM5799d.getLineEnd(staticLayoutM5799d.getLineCount() - 1) == text.length())) && ((float) staticLayoutM5799d.getHeight()) <= rectF.bottom;
    }

    /* renamed from: y */
    public final boolean m5818y() {
        return !(this.f8371i instanceof AppCompatEditText);
    }

    /* renamed from: z */
    public final void m5819z(float f14, float f15, float f16) throws IllegalArgumentException {
        if (f14 <= 0.0f) {
            throw new IllegalArgumentException("Minimum auto-size text size (" + f14 + "px) is less or equal to (0px)");
        }
        if (f15 <= f14) {
            throw new IllegalArgumentException("Maximum auto-size text size (" + f15 + "px) is less or equal to minimum auto-size text size (" + f14 + "px)");
        }
        if (f16 <= 0.0f) {
            throw new IllegalArgumentException("The auto-size step granularity (" + f16 + "px) is less or equal to (0px)");
        }
        this.f8363a = 1;
        this.f8366d = f14;
        this.f8367e = f15;
        this.f8365c = f16;
        this.f8369g = false;
    }
}
