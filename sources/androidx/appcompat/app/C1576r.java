package androidx.appcompat.app;

import android.R;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.InflateException;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.appcompat.C1533R;
import androidx.appcompat.widget.AppCompatAutoCompleteTextView;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.appcompat.widget.AppCompatCheckedTextView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatMultiAutoCompleteTextView;
import androidx.appcompat.widget.AppCompatRadioButton;
import androidx.appcompat.widget.AppCompatRatingBar;
import androidx.appcompat.widget.AppCompatSeekBar;
import androidx.appcompat.widget.AppCompatSpinner;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.AppCompatToggleButton;
import androidx.appcompat.widget.C1683c0;
import androidx.collection.C1739a1;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import p330j.C35847d;

/* compiled from: AppCompatViewInflater.java */
/* renamed from: androidx.appcompat.app.r */
/* loaded from: classes.dex */
public class C1576r {

    /* renamed from: b */
    public static final Class<?>[] f7565b = {Context.class, AttributeSet.class};

    /* renamed from: c */
    public static final int[] f7566c = {R.attr.onClick};

    /* renamed from: d */
    public static final int[] f7567d = {R.attr.accessibilityHeading};

    /* renamed from: e */
    public static final int[] f7568e = {R.attr.accessibilityPaneTitle};

    /* renamed from: f */
    public static final int[] f7569f = {R.attr.screenReaderFocusable};

    /* renamed from: g */
    public static final String[] f7570g = {"android.widget.", "android.view.", "android.webkit."};

    /* renamed from: h */
    public static final C1739a1<String, Constructor<? extends View>> f7571h = new C1739a1<>();

    /* renamed from: a */
    public final Object[] f7572a = new Object[2];

    /* compiled from: AppCompatViewInflater.java */
    /* renamed from: androidx.appcompat.app.r$a */
    public static class a implements View.OnClickListener {

        /* renamed from: d */
        public final View f7573d;

        /* renamed from: e */
        public final String f7574e;

        /* renamed from: f */
        public Method f7575f;

        /* renamed from: g */
        public Context f7576g;

        public a(@NonNull View view, @NonNull String str) {
            this.f7573d = view;
            this.f7574e = str;
        }

        /* renamed from: a */
        public final void m5088a(Context context) {
            String str;
            Method method;
            while (context != null) {
                try {
                    if (!context.isRestricted() && (method = context.getClass().getMethod(this.f7574e, View.class)) != null) {
                        this.f7575f = method;
                        this.f7576g = context;
                        return;
                    }
                } catch (NoSuchMethodException unused) {
                }
                context = context instanceof ContextWrapper ? ((ContextWrapper) context).getBaseContext() : null;
            }
            int id4 = this.f7573d.getId();
            if (id4 == -1) {
                str = "";
            } else {
                str = " with id '" + this.f7573d.getContext().getResources().getResourceEntryName(id4) + "'";
            }
            throw new IllegalStateException("Could not find method " + this.f7574e + "(View) in a parent or ancestor Context for android:onClick attribute defined on view " + this.f7573d.getClass() + str);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(@NonNull View view) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            if (this.f7575f == null) {
                m5088a(this.f7573d.getContext());
            }
            try {
                this.f7575f.invoke(this.f7576g, view);
            } catch (IllegalAccessException e14) {
                throw new IllegalStateException("Could not execute non-public method for android:onClick", e14);
            } catch (InvocationTargetException e15) {
                throw new IllegalStateException("Could not execute method for android:onClick", e15);
            }
        }
    }

    /* renamed from: u */
    public static Context m5066u(Context context, AttributeSet attributeSet, boolean z14, boolean z15) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C1533R.styleable.View, 0, 0);
        int resourceId = z14 ? typedArrayObtainStyledAttributes.getResourceId(C1533R.styleable.View_android_theme, 0) : 0;
        if (z15 && resourceId == 0 && (resourceId = typedArrayObtainStyledAttributes.getResourceId(C1533R.styleable.View_theme, 0)) != 0) {
            Log.i("AppCompatViewInflater", "app:theme is now deprecated. Please move to using android:theme instead.");
        }
        typedArrayObtainStyledAttributes.recycle();
        return (resourceId == 0 || ((context instanceof C35847d) && ((C35847d) context).m107182c() == resourceId)) ? context : new C35847d(context, resourceId);
    }

    /* renamed from: b */
    public final void m5068b(View view, AttributeSet attributeSet) {
        Context context = view.getContext();
        if ((context instanceof ContextWrapper) && view.hasOnClickListeners()) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f7566c);
            String string = typedArrayObtainStyledAttributes.getString(0);
            if (string != null) {
                view.setOnClickListener(new a(view, string));
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @NonNull
    /* renamed from: c */
    public AppCompatAutoCompleteTextView mo5069c(Context context, AttributeSet attributeSet) {
        return new AppCompatAutoCompleteTextView(context, attributeSet);
    }

    @NonNull
    /* renamed from: d */
    public AppCompatButton mo5070d(Context context, AttributeSet attributeSet) {
        return new AppCompatButton(context, attributeSet);
    }

    @NonNull
    /* renamed from: e */
    public AppCompatCheckBox mo5071e(Context context, AttributeSet attributeSet) {
        return new AppCompatCheckBox(context, attributeSet);
    }

    @NonNull
    /* renamed from: f */
    public AppCompatCheckedTextView m5072f(Context context, AttributeSet attributeSet) {
        return new AppCompatCheckedTextView(context, attributeSet);
    }

    @NonNull
    /* renamed from: g */
    public AppCompatEditText m5073g(Context context, AttributeSet attributeSet) {
        return new AppCompatEditText(context, attributeSet);
    }

    @NonNull
    /* renamed from: h */
    public AppCompatImageButton m5074h(Context context, AttributeSet attributeSet) {
        return new AppCompatImageButton(context, attributeSet);
    }

    @NonNull
    /* renamed from: i */
    public AppCompatImageView m5075i(Context context, AttributeSet attributeSet) {
        return new AppCompatImageView(context, attributeSet);
    }

    @NonNull
    /* renamed from: j */
    public AppCompatMultiAutoCompleteTextView m5076j(Context context, AttributeSet attributeSet) {
        return new AppCompatMultiAutoCompleteTextView(context, attributeSet);
    }

    @NonNull
    /* renamed from: k */
    public AppCompatRadioButton mo5077k(Context context, AttributeSet attributeSet) {
        return new AppCompatRadioButton(context, attributeSet);
    }

    @NonNull
    /* renamed from: l */
    public AppCompatRatingBar m5078l(Context context, AttributeSet attributeSet) {
        return new AppCompatRatingBar(context, attributeSet);
    }

    @NonNull
    /* renamed from: m */
    public AppCompatSeekBar m5079m(Context context, AttributeSet attributeSet) {
        return new AppCompatSeekBar(context, attributeSet);
    }

    @NonNull
    /* renamed from: n */
    public AppCompatSpinner m5080n(Context context, AttributeSet attributeSet) {
        return new AppCompatSpinner(context, attributeSet);
    }

    @NonNull
    /* renamed from: o */
    public AppCompatTextView mo5081o(Context context, AttributeSet attributeSet) {
        return new AppCompatTextView(context, attributeSet);
    }

    @NonNull
    /* renamed from: p */
    public AppCompatToggleButton m5082p(Context context, AttributeSet attributeSet) {
        return new AppCompatToggleButton(context, attributeSet);
    }

    /* renamed from: q */
    public View m5083q(Context context, String str, AttributeSet attributeSet) {
        return null;
    }

    /* renamed from: r */
    public final View m5084r(View view, @NonNull String str, @NonNull Context context, @NonNull AttributeSet attributeSet, boolean z14, boolean z15, boolean z16, boolean z17) {
        Context context2;
        View viewM5078l;
        context2 = (!z14 || view == null) ? context : view.getContext();
        if (z15 || z16) {
            context2 = m5066u(context2, attributeSet, z15, z16);
        }
        if (z17) {
            context2 = C1683c0.m5619b(context2);
        }
        str.getClass();
        switch (str) {
            case "RatingBar":
                viewM5078l = m5078l(context2, attributeSet);
                m5087v(viewM5078l, str);
                break;
            case "CheckedTextView":
                viewM5078l = m5072f(context2, attributeSet);
                m5087v(viewM5078l, str);
                break;
            case "MultiAutoCompleteTextView":
                viewM5078l = m5076j(context2, attributeSet);
                m5087v(viewM5078l, str);
                break;
            case "TextView":
                viewM5078l = mo5081o(context2, attributeSet);
                m5087v(viewM5078l, str);
                break;
            case "ImageButton":
                viewM5078l = m5074h(context2, attributeSet);
                m5087v(viewM5078l, str);
                break;
            case "SeekBar":
                viewM5078l = m5079m(context2, attributeSet);
                m5087v(viewM5078l, str);
                break;
            case "Spinner":
                viewM5078l = m5080n(context2, attributeSet);
                m5087v(viewM5078l, str);
                break;
            case "RadioButton":
                viewM5078l = mo5077k(context2, attributeSet);
                m5087v(viewM5078l, str);
                break;
            case "ToggleButton":
                viewM5078l = m5082p(context2, attributeSet);
                m5087v(viewM5078l, str);
                break;
            case "ImageView":
                viewM5078l = m5075i(context2, attributeSet);
                m5087v(viewM5078l, str);
                break;
            case "AutoCompleteTextView":
                viewM5078l = mo5069c(context2, attributeSet);
                m5087v(viewM5078l, str);
                break;
            case "CheckBox":
                viewM5078l = mo5071e(context2, attributeSet);
                m5087v(viewM5078l, str);
                break;
            case "EditText":
                viewM5078l = m5073g(context2, attributeSet);
                m5087v(viewM5078l, str);
                break;
            case "Button":
                viewM5078l = mo5070d(context2, attributeSet);
                m5087v(viewM5078l, str);
                break;
            default:
                viewM5078l = m5083q(context2, str, attributeSet);
                break;
        }
        if (viewM5078l == null && context != context2) {
            viewM5078l = m5086t(context2, str, attributeSet);
        }
        if (viewM5078l != null) {
            m5068b(viewM5078l, attributeSet);
            m5067a(context2, viewM5078l, attributeSet);
        }
        return viewM5078l;
    }

    /* renamed from: s */
    public final View m5085s(Context context, String str, String str2) throws InflateException, NoSuchMethodException, SecurityException, ClassNotFoundException {
        String str3;
        C1739a1<String, Constructor<? extends View>> c1739a1 = f7571h;
        Constructor<? extends View> constructor = c1739a1.get(str);
        if (constructor == null) {
            if (str2 != null) {
                try {
                    str3 = str2 + str;
                } catch (Exception unused) {
                    return null;
                }
            } else {
                str3 = str;
            }
            constructor = Class.forName(str3, false, context.getClassLoader()).asSubclass(View.class).getConstructor(f7565b);
            c1739a1.put(str, constructor);
        }
        constructor.setAccessible(true);
        return constructor.newInstance(this.f7572a);
    }

    /* renamed from: t */
    public final View m5086t(Context context, String str, AttributeSet attributeSet) {
        if (str.equals("view")) {
            str = attributeSet.getAttributeValue(null, "class");
        }
        try {
            Object[] objArr = this.f7572a;
            objArr[0] = context;
            objArr[1] = attributeSet;
            if (-1 != str.indexOf(46)) {
                return m5085s(context, str, null);
            }
            int i14 = 0;
            while (true) {
                String[] strArr = f7570g;
                if (i14 >= strArr.length) {
                    return null;
                }
                View viewM5085s = m5085s(context, str, strArr[i14]);
                if (viewM5085s != null) {
                    return viewM5085s;
                }
                i14++;
            }
        } catch (Exception unused) {
            return null;
        } finally {
            Object[] objArr2 = this.f7572a;
            objArr2[0] = null;
            objArr2[1] = null;
        }
    }

    /* renamed from: v */
    public final void m5087v(View view, String str) {
        if (view != null) {
            return;
        }
        throw new IllegalStateException(getClass().getName() + " asked to inflate view for <" + str + ">, but returned null");
    }

    /* renamed from: a */
    public final void m5067a(@NonNull Context context, @NonNull View view, @NonNull AttributeSet attributeSet) {
    }
}
