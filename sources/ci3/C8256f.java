package ci3;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RadioGroup;
import android.widget.RatingBar;
import android.widget.Spinner;
import android.widget.Switch;
import android.widget.TextView;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import oi3.C57569k0;
import okhttp3.internal.http2.Http2;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import ti3.C72602a;

/* compiled from: ViewHierarchy.kt */
@Metadata(m122959d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0014\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001a\u001a\u00020\u00192\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001c\u001a\u00020\u00192\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u001c\u0010\u001bJ\u001b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ!\u0010!\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010 \u001a\u0004\u0018\u00010\u001dH\u0007¢\u0006\u0004\b!\u0010\"J\u001b\u0010$\u001a\u0004\u0018\u00010#2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b$\u0010%J\u001b\u0010&\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b&\u0010'J\u001f\u0010)\u001a\u00020\u00162\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010(\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b)\u0010*J\u0017\u0010+\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b+\u0010\u0012J%\u0010.\u001a\u0004\u0018\u00010\u00042\b\u0010-\u001a\u0004\u0018\u00010,2\b\u0010(\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b.\u0010/J\u0017\u00100\u001a\u00020\u00162\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b0\u0010\u0018J\u0017\u00101\u001a\u00020,2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\u000eH\u0002¢\u0006\u0004\b3\u0010\u0003J\u001d\u00106\u001a\b\u0012\u0002\b\u0003\u0018\u0001052\u0006\u00104\u001a\u00020\u0019H\u0002¢\u0006\u0004\b6\u00107R\u001c\u0010:\u001a\n 8*\u0004\u0018\u00010\u00190\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u00109R\u001e\u0010=\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010<R\u0018\u0010@\u001a\u0004\u0018\u00010>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010?¨\u0006A"}, m122960d2 = {"Lci3/f;", "", "<init>", "()V", "Landroid/view/View;", "view", "Landroid/view/ViewGroup;", "j", "(Landroid/view/View;)Landroid/view/ViewGroup;", "", "b", "(Landroid/view/View;)Ljava/util/List;", "Lorg/json/JSONObject;", TypeaheadConstants.RESPONSE_FORMAT, "", "s", "(Landroid/view/View;Lorg/json/JSONObject;)V", "d", "(Landroid/view/View;)Lorg/json/JSONObject;", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroid/view/View;)I", "", "o", "(Landroid/view/View;)Z", "", "k", "(Landroid/view/View;)Ljava/lang/String;", "i", "Landroid/view/View$OnClickListener;", "g", "(Landroid/view/View;)Landroid/view/View$OnClickListener;", "newListener", "r", "(Landroid/view/View;Landroid/view/View$OnClickListener;)V", "Landroid/view/View$OnTouchListener;", "h", "(Landroid/view/View;)Landroid/view/View$OnTouchListener;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/view/View;)Landroid/view/View;", "RCTRootView", "p", "(Landroid/view/View;Landroid/view/View;)Z", "e", "", "location", "l", "([FLandroid/view/View;)Landroid/view/View;", "q", "m", "(Landroid/view/View;)[F", "n", "className", "Ljava/lang/Class;", PhoneLaunchActivity.TAG, "(Ljava/lang/String;)Ljava/lang/Class;", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "TAG", "Ljava/lang/ref/WeakReference;", "Ljava/lang/ref/WeakReference;", "RCTRootViewReference", "Ljava/lang/reflect/Method;", "Ljava/lang/reflect/Method;", "methodFindTouchTargetView", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: ci3.f */
/* loaded from: classes7.dex */
public final class C8256f {

    /* renamed from: a */
    @NotNull
    public static final C8256f f42286a = new C8256f();

    /* renamed from: b, reason: from kotlin metadata */
    public static final String TAG = C8256f.class.getCanonicalName();

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static WeakReference<View> RCTRootViewReference = new WeakReference<>(null);

    /* renamed from: d, reason: from kotlin metadata */
    public static Method methodFindTouchTargetView;

    @JvmStatic
    /* renamed from: a */
    public static final View m33749a(View view) {
        if (C72602a.m228783d(C8256f.class)) {
            return null;
        }
        while (view != null) {
            try {
                if (!f42286a.m33767q(view)) {
                    Object parent = view.getParent();
                    if (!(parent instanceof View)) {
                        break;
                    }
                    view = (View) parent;
                } else {
                    return view;
                }
            } catch (Throwable th4) {
                C72602a.m228781b(th4, C8256f.class);
            }
        }
        return null;
    }

    @JvmStatic
    @NotNull
    /* renamed from: b */
    public static final List<View> m33750b(View view) {
        int childCount;
        if (C72602a.m228783d(C8256f.class)) {
            return null;
        }
        try {
            ArrayList arrayList = new ArrayList();
            if ((view instanceof ViewGroup) && (childCount = ((ViewGroup) view).getChildCount()) > 0) {
                int i14 = 0;
                while (true) {
                    int i15 = i14 + 1;
                    arrayList.add(((ViewGroup) view).getChildAt(i14));
                    if (i15 >= childCount) {
                        break;
                    }
                    i14 = i15;
                }
            }
            return arrayList;
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C8256f.class);
            return null;
        }
    }

    @JvmStatic
    /* renamed from: c */
    public static final int m33751c(@NotNull View view) {
        if (C72602a.m228783d(C8256f.class)) {
            return 0;
        }
        try {
            Intrinsics.checkNotNullParameter(view, "view");
            int i14 = view instanceof ImageView ? 2 : 0;
            if (view.isClickable()) {
                i14 |= 32;
            }
            if (m33758o(view)) {
                i14 |= 512;
            }
            if (!(view instanceof TextView)) {
                if (!(view instanceof Spinner) && !(view instanceof DatePicker)) {
                    return view instanceof RatingBar ? 65536 | i14 : view instanceof RadioGroup ? i14 | Http2.INITIAL_MAX_FRAME_SIZE : ((view instanceof ViewGroup) && f42286a.m33766p(view, RCTRootViewReference.get())) ? i14 | 64 : i14;
                }
                return i14 | 4096;
            }
            int i15 = i14 | 1025;
            if (view instanceof Button) {
                i15 = i14 | 1029;
                if (view instanceof Switch) {
                    i15 = i14 | 9221;
                } else if (view instanceof CheckBox) {
                    i15 = 33797 | i14;
                }
            }
            return view instanceof EditText ? i15 | 2048 : i15;
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C8256f.class);
            return 0;
        }
    }

    @JvmStatic
    @NotNull
    /* renamed from: d */
    public static final JSONObject m33752d(@NotNull View view) {
        if (C72602a.m228783d(C8256f.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(view, "view");
            if (Intrinsics.m123810e(view.getClass().getName(), "com.facebook.react.ReactRootView")) {
                RCTRootViewReference = new WeakReference<>(view);
            }
            JSONObject jSONObject = new JSONObject();
            try {
                m33760s(view, jSONObject);
                JSONArray jSONArray = new JSONArray();
                List<View> listM33750b = m33750b(view);
                int size = listM33750b.size() - 1;
                if (size >= 0) {
                    int i14 = 0;
                    while (true) {
                        int i15 = i14 + 1;
                        jSONArray.put(m33752d(listM33750b.get(i14)));
                        if (i15 > size) {
                            break;
                        }
                        i14 = i15;
                    }
                }
                jSONObject.put("childviews", jSONArray);
                return jSONObject;
            } catch (JSONException e14) {
                Log.e(TAG, "Failed to create JSONObject for view.", e14);
                return jSONObject;
            }
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C8256f.class);
            return null;
        }
    }

    @JvmStatic
    /* renamed from: g */
    public static final View.OnClickListener m33753g(View view) {
        Field declaredField;
        if (C72602a.m228783d(C8256f.class)) {
            return null;
        }
        try {
            Field declaredField2 = Class.forName("android.view.View").getDeclaredField("mListenerInfo");
            if (declaredField2 != null) {
                declaredField2.setAccessible(true);
            }
            Object obj = declaredField2.get(view);
            if (obj == null || (declaredField = Class.forName("android.view.View$ListenerInfo").getDeclaredField("mOnClickListener")) == null) {
                return null;
            }
            declaredField.setAccessible(true);
            Object obj2 = declaredField.get(obj);
            if (obj2 != null) {
                return (View.OnClickListener) obj2;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.view.View.OnClickListener");
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException unused) {
            return null;
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C8256f.class);
            return null;
        }
    }

    @JvmStatic
    /* renamed from: h */
    public static final View.OnTouchListener m33754h(View view) {
        Field declaredField;
        try {
            if (C72602a.m228783d(C8256f.class)) {
                return null;
            }
            try {
                try {
                    Field declaredField2 = Class.forName("android.view.View").getDeclaredField("mListenerInfo");
                    if (declaredField2 != null) {
                        declaredField2.setAccessible(true);
                    }
                    Object obj = declaredField2.get(view);
                    if (obj == null || (declaredField = Class.forName("android.view.View$ListenerInfo").getDeclaredField("mOnTouchListener")) == null) {
                        return null;
                    }
                    declaredField.setAccessible(true);
                    Object obj2 = declaredField.get(obj);
                    if (obj2 != null) {
                        return (View.OnTouchListener) obj2;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type android.view.View.OnTouchListener");
                } catch (NoSuchFieldException e14) {
                    C57569k0 c57569k0 = C57569k0.f228819a;
                    C57569k0.m179926d0(TAG, e14);
                    return null;
                }
            } catch (ClassNotFoundException e15) {
                C57569k0 c57569k02 = C57569k0.f228819a;
                C57569k0.m179926d0(TAG, e15);
                return null;
            } catch (IllegalAccessException e16) {
                C57569k0 c57569k03 = C57569k0.f228819a;
                C57569k0.m179926d0(TAG, e16);
                return null;
            }
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C8256f.class);
            return null;
        }
    }

    @JvmStatic
    @NotNull
    /* renamed from: i */
    public static final String m33755i(View view) {
        if (C72602a.m228783d(C8256f.class)) {
            return null;
        }
        try {
            CharSequence hint = view instanceof EditText ? ((EditText) view).getHint() : view instanceof TextView ? ((TextView) view).getHint() : null;
            if (hint == null) {
                return "";
            }
            String string = hint.toString();
            return string == null ? "" : string;
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C8256f.class);
            return null;
        }
    }

    @JvmStatic
    /* renamed from: j */
    public static final ViewGroup m33756j(View view) {
        if (C72602a.m228783d(C8256f.class) || view == null) {
            return null;
        }
        try {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                return (ViewGroup) parent;
            }
            return null;
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C8256f.class);
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0106 A[EDGE_INSN: B:41:0x00f4->B:47:0x0106 BREAK  A[LOOP:0: B:35:0x00d8->B:42:0x00f5]] */
    @kotlin.jvm.JvmStatic
    @org.jetbrains.annotations.NotNull
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String m33757k(android.view.View r7) {
        /*
            Method dump skipped, instructions count: 280
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ci3.C8256f.m33757k(android.view.View):java.lang.String");
    }

    @JvmStatic
    /* renamed from: o */
    public static final boolean m33758o(View view) {
        if (C72602a.m228783d(C8256f.class)) {
            return false;
        }
        try {
            ViewParent parent = view.getParent();
            if (parent instanceof AdapterView) {
                return true;
            }
            C8256f c8256f = f42286a;
            Class<?> clsM33762f = c8256f.m33762f("android.support.v4.view.NestedScrollingChild");
            if (clsM33762f != null && clsM33762f.isInstance(parent)) {
                return true;
            }
            Class<?> clsM33762f2 = c8256f.m33762f("androidx.core.view.NestedScrollingChild");
            if (clsM33762f2 != null) {
                if (clsM33762f2.isInstance(parent)) {
                    return true;
                }
            }
            return false;
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C8256f.class);
            return false;
        }
    }

    @JvmStatic
    /* renamed from: r */
    public static final void m33759r(@NotNull View view, View.OnClickListener newListener) {
        Field declaredField;
        Field declaredField2;
        if (C72602a.m228783d(C8256f.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(view, "view");
            Object obj = null;
            try {
                try {
                    declaredField = Class.forName("android.view.View").getDeclaredField("mListenerInfo");
                    try {
                        declaredField2 = Class.forName("android.view.View$ListenerInfo").getDeclaredField("mOnClickListener");
                    } catch (ClassNotFoundException | NoSuchFieldException unused) {
                        declaredField2 = null;
                        if (declaredField != null) {
                        }
                        view.setOnClickListener(newListener);
                        return;
                    }
                } catch (Exception unused2) {
                    return;
                }
            } catch (ClassNotFoundException | NoSuchFieldException unused3) {
                declaredField = null;
            }
            if (declaredField != null || declaredField2 == null) {
                view.setOnClickListener(newListener);
                return;
            }
            declaredField.setAccessible(true);
            declaredField2.setAccessible(true);
            try {
                declaredField.setAccessible(true);
                obj = declaredField.get(view);
            } catch (IllegalAccessException unused4) {
            }
            if (obj == null) {
                view.setOnClickListener(newListener);
            } else {
                declaredField2.set(obj, newListener);
            }
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C8256f.class);
        }
    }

    @JvmStatic
    /* renamed from: s */
    public static final void m33760s(@NotNull View view, @NotNull JSONObject json) {
        if (C72602a.m228783d(C8256f.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(json, "json");
            try {
                String strM33757k = m33757k(view);
                String strM33755i = m33755i(view);
                Object tag = view.getTag();
                CharSequence contentDescription = view.getContentDescription();
                json.put("classname", view.getClass().getCanonicalName());
                json.put("classtypebitmask", m33751c(view));
                json.put("id", view.getId());
                if (C8254d.m33738g(view)) {
                    json.put(TextNodeElement.JSON_PROPERTY_TEXT, "");
                    json.put("is_user_input", true);
                } else {
                    json.put(TextNodeElement.JSON_PROPERTY_TEXT, C57569k0.m179938k(C57569k0.m179899A0(strM33757k), ""));
                }
                json.put("hint", C57569k0.m179938k(C57569k0.m179899A0(strM33755i), ""));
                if (tag != null) {
                    json.put("tag", C57569k0.m179938k(C57569k0.m179899A0(tag.toString()), ""));
                }
                if (contentDescription != null) {
                    json.put("description", C57569k0.m179938k(C57569k0.m179899A0(contentDescription.toString()), ""));
                }
                json.put("dimension", f42286a.m33761e(view));
            } catch (JSONException e14) {
                C57569k0 c57569k0 = C57569k0.f228819a;
                C57569k0.m179926d0(TAG, e14);
            }
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C8256f.class);
        }
    }

    /* renamed from: e */
    public final JSONObject m33761e(View view) {
        if (C72602a.m228783d(this)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("top", view.getTop());
                jSONObject.put("left", view.getLeft());
                jSONObject.put(OTUXParamsKeys.OT_UX_WIDTH, view.getWidth());
                jSONObject.put(OTUXParamsKeys.OT_UX_HEIGHT, view.getHeight());
                jSONObject.put("scrollx", view.getScrollX());
                jSONObject.put("scrolly", view.getScrollY());
                jSONObject.put("visibility", view.getVisibility());
                return jSONObject;
            } catch (JSONException e14) {
                Log.e(TAG, "Failed to create JSONObject for dimension.", e14);
                return jSONObject;
            }
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
            return null;
        }
    }

    /* renamed from: f */
    public final Class<?> m33762f(String className) {
        if (C72602a.m228783d(this)) {
            return null;
        }
        try {
            return Class.forName(className);
        } catch (ClassNotFoundException unused) {
            return null;
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
            return null;
        }
    }

    /* renamed from: l */
    public final View m33763l(float[] location, View RCTRootView) {
        if (C72602a.m228783d(this)) {
            return null;
        }
        try {
            m33765n();
            Method method = methodFindTouchTargetView;
            if (method != null && RCTRootView != null) {
                try {
                    if (method == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    Object objInvoke = method.invoke(null, location, RCTRootView);
                    if (objInvoke == null) {
                        throw new NullPointerException("null cannot be cast to non-null type android.view.View");
                    }
                    View view = (View) objInvoke;
                    if (view.getId() > 0) {
                        Object parent = view.getParent();
                        if (parent != null) {
                            return (View) parent;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type android.view.View");
                    }
                } catch (IllegalAccessException e14) {
                    C57569k0 c57569k0 = C57569k0.f228819a;
                    C57569k0.m179926d0(TAG, e14);
                } catch (InvocationTargetException e15) {
                    C57569k0 c57569k02 = C57569k0.f228819a;
                    C57569k0.m179926d0(TAG, e15);
                }
            }
            return null;
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
            return null;
        }
    }

    /* renamed from: m */
    public final float[] m33764m(View view) {
        if (C72602a.m228783d(this)) {
            return null;
        }
        try {
            view.getLocationOnScreen(new int[2]);
            return new float[]{r2[0], r2[1]};
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
            return null;
        }
    }

    /* renamed from: n */
    public final void m33765n() {
        if (C72602a.m228783d(this)) {
            return;
        }
        try {
            if (methodFindTouchTargetView != null) {
                return;
            }
            try {
                Method declaredMethod = Class.forName("com.facebook.react.uimanager.TouchTargetHelper").getDeclaredMethod("findTouchTargetView", float[].class, ViewGroup.class);
                methodFindTouchTargetView = declaredMethod;
                if (declaredMethod == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                declaredMethod.setAccessible(true);
            } catch (ClassNotFoundException e14) {
                C57569k0 c57569k0 = C57569k0.f228819a;
                C57569k0.m179926d0(TAG, e14);
            } catch (NoSuchMethodException e15) {
                C57569k0 c57569k02 = C57569k0.f228819a;
                C57569k0.m179926d0(TAG, e15);
            }
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
        }
    }

    /* renamed from: p */
    public final boolean m33766p(@NotNull View view, View RCTRootView) {
        View viewM33763l;
        if (C72602a.m228783d(this)) {
            return false;
        }
        try {
            Intrinsics.checkNotNullParameter(view, "view");
            if (Intrinsics.m123810e(view.getClass().getName(), "com.facebook.react.views.view.ReactViewGroup") && (viewM33763l = m33763l(m33764m(view), RCTRootView)) != null) {
                if (viewM33763l.getId() == view.getId()) {
                    return true;
                }
            }
            return false;
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
            return false;
        }
    }

    /* renamed from: q */
    public final boolean m33767q(View view) {
        if (C72602a.m228783d(this)) {
            return false;
        }
        try {
            return Intrinsics.m123810e(view.getClass().getName(), "com.facebook.react.ReactRootView");
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
            return false;
        }
    }
}
