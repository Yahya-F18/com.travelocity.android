package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.util.TypedValue;
import android.util.Xml;
import android.view.View;
import com.expedia.bookings.data.SuggestionResultType;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import org.xmlpull.v1.XmlPullParser;

/* compiled from: ConstraintAttribute.java */
/* renamed from: androidx.constraintlayout.widget.a */
/* loaded from: classes.dex */
public class C3712a {

    /* renamed from: a */
    public boolean f20785a;

    /* renamed from: b */
    public String f20786b;

    /* renamed from: c */
    public b f20787c;

    /* renamed from: d */
    public int f20788d;

    /* renamed from: e */
    public float f20789e;

    /* renamed from: f */
    public String f20790f;

    /* renamed from: g */
    public boolean f20791g;

    /* renamed from: h */
    public int f20792h;

    /* compiled from: ConstraintAttribute.java */
    /* renamed from: androidx.constraintlayout.widget.a$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f20793a;

        static {
            int[] iArr = new int[b.values().length];
            f20793a = iArr;
            try {
                iArr[b.REFERENCE_TYPE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f20793a[b.BOOLEAN_TYPE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f20793a[b.STRING_TYPE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f20793a[b.COLOR_TYPE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f20793a[b.COLOR_DRAWABLE_TYPE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f20793a[b.INT_TYPE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f20793a[b.FLOAT_TYPE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f20793a[b.DIMENSION_TYPE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    /* compiled from: ConstraintAttribute.java */
    /* renamed from: androidx.constraintlayout.widget.a$b */
    public enum b {
        INT_TYPE,
        FLOAT_TYPE,
        COLOR_TYPE,
        COLOR_DRAWABLE_TYPE,
        STRING_TYPE,
        BOOLEAN_TYPE,
        DIMENSION_TYPE,
        REFERENCE_TYPE
    }

    public C3712a(String str, b bVar, Object obj, boolean z14) {
        this.f20786b = str;
        this.f20787c = bVar;
        this.f20785a = z14;
        m16051j(obj);
    }

    /* renamed from: b */
    public static HashMap<String, C3712a> m16042b(HashMap<String, C3712a> map, View view) {
        HashMap<String, C3712a> map2 = new HashMap<>();
        Class<?> cls = view.getClass();
        for (String str : map.keySet()) {
            C3712a c3712a = map.get(str);
            try {
                if (str.equals("BackgroundColor")) {
                    map2.put(str, new C3712a(c3712a, Integer.valueOf(((ColorDrawable) view.getBackground()).getColor())));
                } else {
                    map2.put(str, new C3712a(c3712a, cls.getMethod("getMap" + str, null).invoke(view, null)));
                }
            } catch (IllegalAccessException e14) {
                e14.printStackTrace();
            } catch (NoSuchMethodException e15) {
                e15.printStackTrace();
            } catch (InvocationTargetException e16) {
                e16.printStackTrace();
            }
        }
        return map2;
    }

    /* renamed from: h */
    public static void m16043h(Context context, XmlPullParser xmlPullParser, HashMap<String, C3712a> map) {
        b bVar;
        Object objValueOf;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), C3711R.styleable.CustomAttribute);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        String string = null;
        Object objValueOf2 = null;
        b bVar2 = null;
        boolean z14 = false;
        for (int i14 = 0; i14 < indexCount; i14++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i14);
            if (index == C3711R.styleable.CustomAttribute_attributeName) {
                string = typedArrayObtainStyledAttributes.getString(index);
                if (string != null && string.length() > 0) {
                    string = Character.toUpperCase(string.charAt(0)) + string.substring(1);
                }
            } else if (index == C3711R.styleable.CustomAttribute_methodName) {
                string = typedArrayObtainStyledAttributes.getString(index);
                z14 = true;
            } else if (index == C3711R.styleable.CustomAttribute_customBoolean) {
                objValueOf2 = Boolean.valueOf(typedArrayObtainStyledAttributes.getBoolean(index, false));
                bVar2 = b.BOOLEAN_TYPE;
            } else {
                if (index == C3711R.styleable.CustomAttribute_customColorValue) {
                    bVar = b.COLOR_TYPE;
                    objValueOf = Integer.valueOf(typedArrayObtainStyledAttributes.getColor(index, 0));
                } else if (index == C3711R.styleable.CustomAttribute_customColorDrawableValue) {
                    bVar = b.COLOR_DRAWABLE_TYPE;
                    objValueOf = Integer.valueOf(typedArrayObtainStyledAttributes.getColor(index, 0));
                } else if (index == C3711R.styleable.CustomAttribute_customPixelDimension) {
                    bVar = b.DIMENSION_TYPE;
                    objValueOf = Float.valueOf(TypedValue.applyDimension(1, typedArrayObtainStyledAttributes.getDimension(index, 0.0f), context.getResources().getDisplayMetrics()));
                } else if (index == C3711R.styleable.CustomAttribute_customDimension) {
                    bVar = b.DIMENSION_TYPE;
                    objValueOf = Float.valueOf(typedArrayObtainStyledAttributes.getDimension(index, 0.0f));
                } else if (index == C3711R.styleable.CustomAttribute_customFloatValue) {
                    bVar = b.FLOAT_TYPE;
                    objValueOf = Float.valueOf(typedArrayObtainStyledAttributes.getFloat(index, Float.NaN));
                } else if (index == C3711R.styleable.CustomAttribute_customIntegerValue) {
                    bVar = b.INT_TYPE;
                    objValueOf = Integer.valueOf(typedArrayObtainStyledAttributes.getInteger(index, -1));
                } else if (index == C3711R.styleable.CustomAttribute_customStringValue) {
                    bVar = b.STRING_TYPE;
                    objValueOf = typedArrayObtainStyledAttributes.getString(index);
                } else if (index == C3711R.styleable.CustomAttribute_customReference) {
                    bVar = b.REFERENCE_TYPE;
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                    if (resourceId == -1) {
                        resourceId = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    objValueOf = Integer.valueOf(resourceId);
                }
                Object obj = objValueOf;
                bVar2 = bVar;
                objValueOf2 = obj;
            }
        }
        if (string != null && objValueOf2 != null) {
            map.put(string, new C3712a(string, bVar2, objValueOf2, z14));
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    /* renamed from: i */
    public static void m16044i(View view, HashMap<String, C3712a> map) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Class<?> cls = view.getClass();
        for (String str : map.keySet()) {
            C3712a c3712a = map.get(str);
            String str2 = c3712a.f20785a ? str : "set" + str;
            try {
                int i14 = a.f20793a[c3712a.f20787c.ordinal()];
                Class cls2 = Float.TYPE;
                Class cls3 = Integer.TYPE;
                switch (i14) {
                    case 1:
                        cls.getMethod(str2, cls3).invoke(view, Integer.valueOf(c3712a.f20788d));
                        break;
                    case 2:
                        cls.getMethod(str2, Boolean.TYPE).invoke(view, Boolean.valueOf(c3712a.f20791g));
                        break;
                    case 3:
                        cls.getMethod(str2, CharSequence.class).invoke(view, c3712a.f20790f);
                        break;
                    case 4:
                        cls.getMethod(str2, cls3).invoke(view, Integer.valueOf(c3712a.f20792h));
                        break;
                    case 5:
                        Method method = cls.getMethod(str2, Drawable.class);
                        ColorDrawable colorDrawable = new ColorDrawable();
                        colorDrawable.setColor(c3712a.f20792h);
                        method.invoke(view, colorDrawable);
                        break;
                    case 6:
                        cls.getMethod(str2, cls3).invoke(view, Integer.valueOf(c3712a.f20788d));
                        break;
                    case 7:
                        cls.getMethod(str2, cls2).invoke(view, Float.valueOf(c3712a.f20789e));
                        break;
                    case 8:
                        cls.getMethod(str2, cls2).invoke(view, Float.valueOf(c3712a.f20789e));
                        break;
                }
            } catch (IllegalAccessException e14) {
                Log.e("TransitionLayout", " Custom Attribute \"" + str + "\" not found on " + cls.getName());
                e14.printStackTrace();
            } catch (NoSuchMethodException e15) {
                Log.e("TransitionLayout", e15.getMessage());
                Log.e("TransitionLayout", " Custom Attribute \"" + str + "\" not found on " + cls.getName());
                StringBuilder sb4 = new StringBuilder();
                sb4.append(cls.getName());
                sb4.append(" must have a method ");
                sb4.append(str2);
                Log.e("TransitionLayout", sb4.toString());
            } catch (InvocationTargetException e16) {
                Log.e("TransitionLayout", " Custom Attribute \"" + str + "\" not found on " + cls.getName());
                e16.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    public void m16045a(View view) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        String str;
        Class<?> cls = view.getClass();
        String str2 = this.f20786b;
        if (this.f20785a) {
            str = str2;
        } else {
            str = "set" + str2;
        }
        try {
            int i14 = a.f20793a[this.f20787c.ordinal()];
            Class cls2 = Integer.TYPE;
            Class cls3 = Float.TYPE;
            switch (i14) {
                case 1:
                case 6:
                    cls.getMethod(str, cls2).invoke(view, Integer.valueOf(this.f20788d));
                    break;
                case 2:
                    cls.getMethod(str, Boolean.TYPE).invoke(view, Boolean.valueOf(this.f20791g));
                    break;
                case 3:
                    cls.getMethod(str, CharSequence.class).invoke(view, this.f20790f);
                    break;
                case 4:
                    cls.getMethod(str, cls2).invoke(view, Integer.valueOf(this.f20792h));
                    break;
                case 5:
                    Method method = cls.getMethod(str, Drawable.class);
                    ColorDrawable colorDrawable = new ColorDrawable();
                    colorDrawable.setColor(this.f20792h);
                    method.invoke(view, colorDrawable);
                    break;
                case 7:
                    cls.getMethod(str, cls3).invoke(view, Float.valueOf(this.f20789e));
                    break;
                case 8:
                    cls.getMethod(str, cls3).invoke(view, Float.valueOf(this.f20789e));
                    break;
            }
        } catch (IllegalAccessException e14) {
            Log.e("TransitionLayout", " Custom Attribute \"" + str2 + "\" not found on " + cls.getName());
            e14.printStackTrace();
        } catch (NoSuchMethodException e15) {
            Log.e("TransitionLayout", e15.getMessage());
            Log.e("TransitionLayout", " Custom Attribute \"" + str2 + "\" not found on " + cls.getName());
            StringBuilder sb4 = new StringBuilder();
            sb4.append(cls.getName());
            sb4.append(" must have a method ");
            sb4.append(str);
            Log.e("TransitionLayout", sb4.toString());
        } catch (InvocationTargetException e16) {
            Log.e("TransitionLayout", " Custom Attribute \"" + str2 + "\" not found on " + cls.getName());
            e16.printStackTrace();
        }
    }

    /* renamed from: c */
    public String m16046c() {
        return this.f20786b;
    }

    /* renamed from: d */
    public b m16047d() {
        return this.f20787c;
    }

    /* renamed from: e */
    public float m16048e() {
        switch (a.f20793a[this.f20787c.ordinal()]) {
            case 2:
                return this.f20791g ? 1.0f : 0.0f;
            case 3:
                throw new RuntimeException("Cannot interpolate String");
            case 4:
            case 5:
                throw new RuntimeException("Color does not have a single color to interpolate");
            case 6:
                return this.f20788d;
            case 7:
                return this.f20789e;
            case 8:
                return this.f20789e;
            default:
                return Float.NaN;
        }
    }

    /* renamed from: f */
    public void m16049f(float[] fArr) {
        switch (a.f20793a[this.f20787c.ordinal()]) {
            case 2:
                fArr[0] = this.f20791g ? 1.0f : 0.0f;
                return;
            case 3:
                throw new RuntimeException("Color does not have a single color to interpolate");
            case 4:
            case 5:
                int i14 = this.f20792h;
                int i15 = (i14 >> 24) & SuggestionResultType.REGION;
                int i16 = (i14 >> 16) & SuggestionResultType.REGION;
                int i17 = (i14 >> 8) & SuggestionResultType.REGION;
                int i18 = i14 & SuggestionResultType.REGION;
                float fPow = (float) Math.pow(i16 / 255.0f, 2.2d);
                float fPow2 = (float) Math.pow(i17 / 255.0f, 2.2d);
                float fPow3 = (float) Math.pow(i18 / 255.0f, 2.2d);
                fArr[0] = fPow;
                fArr[1] = fPow2;
                fArr[2] = fPow3;
                fArr[3] = i15 / 255.0f;
                return;
            case 6:
                fArr[0] = this.f20788d;
                return;
            case 7:
                fArr[0] = this.f20789e;
                return;
            case 8:
                fArr[0] = this.f20789e;
                return;
            default:
                return;
        }
    }

    /* renamed from: g */
    public int m16050g() {
        int i14 = a.f20793a[this.f20787c.ordinal()];
        return (i14 == 4 || i14 == 5) ? 4 : 1;
    }

    /* renamed from: j */
    public void m16051j(Object obj) {
        switch (a.f20793a[this.f20787c.ordinal()]) {
            case 1:
            case 6:
                this.f20788d = ((Integer) obj).intValue();
                break;
            case 2:
                this.f20791g = ((Boolean) obj).booleanValue();
                break;
            case 3:
                this.f20790f = (String) obj;
                break;
            case 4:
            case 5:
                this.f20792h = ((Integer) obj).intValue();
                break;
            case 7:
                this.f20789e = ((Float) obj).floatValue();
                break;
            case 8:
                this.f20789e = ((Float) obj).floatValue();
                break;
        }
    }

    public C3712a(C3712a c3712a, Object obj) {
        this.f20785a = false;
        this.f20786b = c3712a.f20786b;
        this.f20787c = c3712a.f20787c;
        m16051j(obj);
    }
}
