package p402l8;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.Rect;
import android.inputmethodservice.InputMethodService;
import android.os.Build;
import android.util.Log;
import android.view.Display;
import android.view.DisplayCutout;
import android.view.WindowManager;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LayoutGridElement;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p339j8.C36227b;
import p423m3.C46032e2;
import p508p8.C59691a;
import p508p8.C59692b;
import p508p8.C59696f;
import p508p8.C59697g;

/* compiled from: WindowMetricsCalculatorCompat.kt */
@Metadata(m122959d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\tH\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\tH\u0001¢\u0006\u0004\b\u0010\u0010\u000fJ\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010!\u001a\u0004\u0018\u00010 2\u0006\u0010\u0012\u001a\u00020\u0011H\u0003¢\u0006\u0004\b!\u0010\"R\u0014\u0010%\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010$R*\u0010+\u001a\u0012\u0012\u0004\u0012\u00020\u001d0&j\b\u0012\u0004\u0012\u00020\u001d`'8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000e\u0010(\u001a\u0004\b)\u0010*¨\u0006,"}, m122960d2 = {"Ll8/n;", "Ll8/m;", "<init>", "()V", "Landroid/content/Context;", "context", "Ll8/l;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/content/Context;)Ll8/l;", "Landroid/app/Activity;", "activity", "b", "(Landroid/app/Activity;)Ll8/l;", "Landroid/graphics/Rect;", "d", "(Landroid/app/Activity;)Landroid/graphics/Rect;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Landroid/view/Display;", LayoutGridElement.JSON_PROPERTY_DISPLAY, "Landroid/graphics/Point;", "h", "(Landroid/view/Display;)Landroid/graphics/Point;", "Lm3/e2;", "e", "(Landroid/content/Context;)Lm3/e2;", "bounds", "", "i", "(Landroid/app/Activity;Landroid/graphics/Rect;)V", "", "g", "(Landroid/content/Context;)I", "Landroid/view/DisplayCutout;", PhoneLaunchActivity.TAG, "(Landroid/view/Display;)Landroid/view/DisplayCutout;", "", "Ljava/lang/String;", "TAG", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "Ljava/util/ArrayList;", "getInsetsTypeMasks$window_release", "()Ljava/util/ArrayList;", "insetsTypeMasks", "window_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: l8.n */
/* loaded from: classes12.dex */
public final class C43240n implements InterfaceC43239m {

    /* renamed from: b */
    @NotNull
    public static final C43240n f172870b = new C43240n();

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final String TAG;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final ArrayList<Integer> insetsTypeMasks;

    static {
        String simpleName = C43240n.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "WindowMetricsCalculatorC…at::class.java.simpleName");
        TAG = simpleName;
        insetsTypeMasks = C41063f.m123521h(Integer.valueOf(C46032e2.l.m145241h()), Integer.valueOf(C46032e2.l.m145240g()), Integer.valueOf(C46032e2.l.m145235b()), Integer.valueOf(C46032e2.l.m145237d()), Integer.valueOf(C46032e2.l.m145243j()), Integer.valueOf(C46032e2.l.m145239f()), Integer.valueOf(C46032e2.l.m145244k()), Integer.valueOf(C46032e2.l.m145236c()));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p402l8.InterfaceC43239m
    @NotNull
    /* renamed from: a */
    public WindowMetrics mo136452a(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (Build.VERSION.SDK_INT >= 30) {
            return C59696f.f237170a.m186628c(context);
        }
        Context contextM186622a = C59692b.f237169a.m186622a(context);
        if (contextM186622a instanceof Activity) {
            return mo136453b((Activity) contextM186622a);
        }
        if (!(contextM186622a instanceof InputMethodService)) {
            throw new IllegalArgumentException(context + " is not a UiContext");
        }
        Object systemService = context.getSystemService("window");
        Intrinsics.m123813h(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
        Intrinsics.checkNotNullExpressionValue(defaultDisplay, "wm.defaultDisplay");
        Point pointM136461h = m136461h(defaultDisplay);
        return new WindowMetrics(new Rect(0, 0, pointM136461h.x, pointM136461h.y), null, 2, 0 == true ? 1 : 0);
    }

    @Override // p402l8.InterfaceC43239m
    @NotNull
    /* renamed from: b */
    public WindowMetrics mo136453b(@NotNull Activity activity) throws Exception {
        C46032e2 c46032e2M145196a;
        Intrinsics.checkNotNullParameter(activity, "activity");
        int i14 = Build.VERSION.SDK_INT;
        Rect rectM186626a = i14 >= 30 ? C59696f.f237170a.m186626a(activity) : m136457d(activity);
        if (i14 >= 30) {
            c46032e2M145196a = m136458e(activity);
        } else {
            c46032e2M145196a = new C46032e2.b().m145196a();
            Intrinsics.checkNotNullExpressionValue(c46032e2M145196a, "{\n            WindowInse…ilder().build()\n        }");
        }
        return new WindowMetrics(new C36227b(rectM186626a), c46032e2M145196a);
    }

    @SuppressLint({"BanUncheckedReflection", "BlockedPrivateApi"})
    @NotNull
    /* renamed from: c */
    public final Rect m136456c(@NotNull Activity activity) throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, InstantiationException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Rect rect = new Rect();
        Configuration configuration = activity.getResources().getConfiguration();
        try {
            Field declaredField = Configuration.class.getDeclaredField("windowConfiguration");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(configuration);
            if (C59691a.f237168a.m186621a(activity)) {
                Object objInvoke = obj.getClass().getDeclaredMethod("getBounds", null).invoke(obj, null);
                Intrinsics.m123813h(objInvoke, "null cannot be cast to non-null type android.graphics.Rect");
                rect.set((Rect) objInvoke);
            } else {
                Object objInvoke2 = obj.getClass().getDeclaredMethod("getAppBounds", null).invoke(obj, null);
                Intrinsics.m123813h(objInvoke2, "null cannot be cast to non-null type android.graphics.Rect");
                rect.set((Rect) objInvoke2);
            }
        } catch (IllegalAccessException e14) {
            Log.w(TAG, e14);
            m136462i(activity, rect);
        } catch (NoSuchFieldException e15) {
            Log.w(TAG, e15);
            m136462i(activity, rect);
        } catch (NoSuchMethodException e16) {
            Log.w(TAG, e16);
            m136462i(activity, rect);
        } catch (InvocationTargetException e17) {
            Log.w(TAG, e17);
            m136462i(activity, rect);
        }
        Display currentDisplay = activity.getWindowManager().getDefaultDisplay();
        Point point = new Point();
        currentDisplay.getRealSize(point);
        C59691a c59691a = C59691a.f237168a;
        if (!c59691a.m186621a(activity)) {
            int iM136460g = m136460g(activity);
            int i14 = rect.bottom;
            if (i14 + iM136460g == point.y) {
                rect.bottom = i14 + iM136460g;
            } else {
                int i15 = rect.right;
                if (i15 + iM136460g == point.x) {
                    rect.right = i15 + iM136460g;
                } else if (rect.left == iM136460g) {
                    rect.left = 0;
                }
            }
        }
        if ((rect.width() < point.x || rect.height() < point.y) && !c59691a.m186621a(activity)) {
            Intrinsics.checkNotNullExpressionValue(currentDisplay, "currentDisplay");
            DisplayCutout displayCutoutM136459f = m136459f(currentDisplay);
            if (displayCutoutM136459f != null) {
                int i16 = rect.left;
                C59697g c59697g = C59697g.f237171a;
                if (i16 == c59697g.m186630b(displayCutoutM136459f)) {
                    rect.left = 0;
                }
                if (point.x - rect.right == c59697g.m186631c(displayCutoutM136459f)) {
                    rect.right += c59697g.m186631c(displayCutoutM136459f);
                }
                if (rect.top == c59697g.m186632d(displayCutoutM136459f)) {
                    rect.top = 0;
                }
                if (point.y - rect.bottom == c59697g.m186629a(displayCutoutM136459f)) {
                    rect.bottom += c59697g.m186629a(displayCutoutM136459f);
                }
            }
        }
        return rect;
    }

    @SuppressLint({"BanUncheckedReflection", "BlockedPrivateApi"})
    @NotNull
    /* renamed from: d */
    public final Rect m136457d(@NotNull Activity activity) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Configuration configuration = activity.getResources().getConfiguration();
        try {
            Field declaredField = Configuration.class.getDeclaredField("windowConfiguration");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(configuration);
            Object objInvoke = obj.getClass().getDeclaredMethod("getBounds", null).invoke(obj, null);
            Intrinsics.m123813h(objInvoke, "null cannot be cast to non-null type android.graphics.Rect");
            return new Rect((Rect) objInvoke);
        } catch (IllegalAccessException e14) {
            Log.w(TAG, e14);
            return m136456c(activity);
        } catch (NoSuchFieldException e15) {
            Log.w(TAG, e15);
            return m136456c(activity);
        } catch (NoSuchMethodException e16) {
            Log.w(TAG, e16);
            return m136456c(activity);
        } catch (InvocationTargetException e17) {
            Log.w(TAG, e17);
            return m136456c(activity);
        }
    }

    @NotNull
    /* renamed from: e */
    public final C46032e2 m136458e(@NotNull Context context) throws Exception {
        Intrinsics.checkNotNullParameter(context, "context");
        if (Build.VERSION.SDK_INT >= 30) {
            return C59696f.f237170a.m186627b(context);
        }
        throw new Exception("Incompatible SDK version");
    }

    @SuppressLint({"BanUncheckedReflection"})
    /* renamed from: f */
    public final DisplayCutout m136459f(Display display) throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, InstantiationException, SecurityException, IllegalArgumentException, InvocationTargetException {
        try {
            Constructor<?> constructor = Class.forName("android.view.DisplayInfo").getConstructor(null);
            constructor.setAccessible(true);
            Object objNewInstance = constructor.newInstance(null);
            Method declaredMethod = display.getClass().getDeclaredMethod("getDisplayInfo", objNewInstance.getClass());
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(display, objNewInstance);
            Field declaredField = objNewInstance.getClass().getDeclaredField("displayCutout");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(objNewInstance);
            if (obj instanceof DisplayCutout) {
                return (DisplayCutout) obj;
            }
        } catch (ClassNotFoundException e14) {
            Log.w(TAG, e14);
        } catch (IllegalAccessException e15) {
            Log.w(TAG, e15);
        } catch (InstantiationException e16) {
            Log.w(TAG, e16);
        } catch (NoSuchFieldException e17) {
            Log.w(TAG, e17);
        } catch (NoSuchMethodException e18) {
            Log.w(TAG, e18);
        } catch (InvocationTargetException e19) {
            Log.w(TAG, e19);
        }
        return null;
    }

    /* renamed from: g */
    public final int m136460g(Context context) {
        Resources resources = context.getResources();
        int identifier = resources.getIdentifier("navigation_bar_height", "dimen", "android");
        if (identifier > 0) {
            return resources.getDimensionPixelSize(identifier);
        }
        return 0;
    }

    @NotNull
    /* renamed from: h */
    public final Point m136461h(@NotNull Display display) {
        Intrinsics.checkNotNullParameter(display, "display");
        Point point = new Point();
        display.getRealSize(point);
        return point;
    }

    /* renamed from: i */
    public final void m136462i(Activity activity, Rect bounds) {
        activity.getWindowManager().getDefaultDisplay().getRectSize(bounds);
    }
}
