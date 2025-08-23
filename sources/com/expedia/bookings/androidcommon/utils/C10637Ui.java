package com.expedia.bookings.androidcommon.utils;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Point;
import android.os.ResultReceiver;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.expedia.android.design.C9671R;
import com.expedia.bookings.androidcommon.C10001R;
import com.expediagroup.egds.tokens.C18515R;
import p005a3.C0149a;

/* renamed from: com.expedia.bookings.androidcommon.utils.Ui */
/* loaded from: classes3.dex */
public class C10637Ui {
    /* JADX WARN: Type inference failed for: r0v0, types: [T, androidx.fragment.app.Fragment, java.lang.Object] */
    public static <T> T findFragmentListener(Fragment fragment, Class<T> cls, boolean z14) {
        ?? r04 = (T) fragment.getParentFragment();
        if (cls.isInstance(r04)) {
            return r04;
        }
        if (r04 != 0) {
            T t14 = (T) r04.getParentFragment();
            if (cls.isInstance(t14)) {
                return t14;
            }
        }
        T t15 = (T) fragment.getActivity();
        if (cls.isInstance(t15)) {
            return t15;
        }
        if (!z14) {
            return null;
        }
        throw new RuntimeException("Fragment (" + fragment.getClass().getName() + ") could not find parent Fragment/Activity that implements listener (" + cls.getName() + ")");
    }

    public static <T extends Fragment> T findSupportFragment(Fragment fragment, String str) {
        T t14 = (T) fragment.getChildFragmentManager().m18177o0(str);
        return t14 != null ? t14 : (T) fragment.getFragmentManager().m18177o0(str);
    }

    public static <T extends View> T findView(Activity activity, int i14) {
        return (T) activity.findViewById(i14);
    }

    public static Point getScreenSize(Context context) {
        return DeviceUtils.getDisplaySize(context);
    }

    public static int getStatusBarHeight(Context context) {
        int identifier = context.getResources().getIdentifier("status_bar_height", "dimen", "android");
        if (identifier > 0) {
            return context.getResources().getDimensionPixelSize(identifier);
        }
        return 0;
    }

    public static int getToolbarSize(Context context) {
        return context.getResources().getDimensionPixelSize(C18515R.dimen.toolbar__sizing_height);
    }

    public static void hideKeyboard(Activity activity) {
        hideKeyboard(activity, 0);
    }

    public static <T extends View> T inflate(LayoutInflater layoutInflater, int i14, ViewGroup viewGroup, boolean z14) {
        return (T) layoutInflater.inflate(i14, viewGroup, z14);
    }

    public static boolean isAdded(Fragment fragment) {
        return fragment != null && fragment.isAdded();
    }

    public static int obtainThemeColor(Context context, int i14) {
        TypedArray typedArrayObtainTypedArray = obtainTypedArray(context, i14);
        int color = typedArrayObtainTypedArray.getColor(0, 0);
        typedArrayObtainTypedArray.recycle();
        return color;
    }

    public static int obtainThemeResID(Context context, int i14) {
        TypedArray typedArrayObtainTypedArray = obtainTypedArray(context, i14);
        int resourceId = typedArrayObtainTypedArray.getResourceId(0, -1);
        typedArrayObtainTypedArray.recycle();
        return resourceId;
    }

    private static TypedArray obtainTypedArray(Context context, int i14) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(new int[]{i14});
        if (typedArrayObtainStyledAttributes.hasValue(0)) {
            return typedArrayObtainStyledAttributes;
        }
        throw new RuntimeException("Theme attribute not defined for attr=" + Integer.toHexString(i14));
    }

    public static void setFullScreen(Context context, boolean z14) {
        Window window = ((Activity) context).getWindow();
        int systemUiVisibility = window.getDecorView().getSystemUiVisibility();
        if (z14) {
            window.getDecorView().setSystemUiVisibility(systemUiVisibility | 1024);
        } else {
            window.getDecorView().setSystemUiVisibility(systemUiVisibility & (-1025));
        }
    }

    public static void setOnClickListener(View view, int i14, View.OnClickListener onClickListener) {
        findView(view, i14).setOnClickListener(onClickListener);
    }

    public static void setText(View view, int i14, CharSequence charSequence) {
        ((TextView) findView(view, i14)).setText(charSequence);
    }

    public static View setUpStatusBar(Context context, View view, ViewGroup viewGroup) {
        return setUpStatusBar(context, view, viewGroup, C18515R.dimen.toolbar__sizing_height);
    }

    public static void showKeyboard(View view, ResultReceiver resultReceiver) {
        Context context = view.getContext();
        if (context.getResources().getConfiguration().hardKeyboardHidden == 2) {
            InputMethodManager inputMethodManager = (InputMethodManager) context.getSystemService("input_method");
            if (resultReceiver != null) {
                inputMethodManager.showSoftInput(view, 1, resultReceiver);
            } else {
                inputMethodManager.showSoftInput(view, 1);
            }
        }
    }

    public static void showTransparentStatusBar(Context context) {
        Window window = ((Activity) context).getWindow();
        window.getDecorView().setSystemUiVisibility(window.getDecorView().getSystemUiVisibility() | 1024);
        window.setStatusBarColor(0);
    }

    public static int toolbarSizeWithStatusBar(Context context) {
        return getToolbarSize(context) + getStatusBarHeight(context);
    }

    public static <T extends View> T findView(View view, int i14) {
        return (T) view.findViewById(i14);
    }

    public static void hideKeyboard(View view) {
        hideKeyboard(view, 0);
    }

    public static <T extends View> T inflate(int i14, ViewGroup viewGroup, boolean z14) {
        return (T) inflate(LayoutInflater.from(viewGroup.getContext()), i14, viewGroup, z14);
    }

    public static View setUpStatusBar(Context context, View view, ViewGroup viewGroup, int i14) throws Resources.NotFoundException {
        View view2 = new View(context);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -2);
        int statusBarHeight = getStatusBarHeight(context);
        layoutParams.height = statusBarHeight;
        view2.setId(C10001R.id.expedia_fake_status_bar);
        view2.setLayoutParams(layoutParams);
        view2.setBackgroundColor(C0149a.getColor(context, C9671R.color.statusBarBackground));
        if (view != null) {
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(i14);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
            marginLayoutParams.topMargin = statusBarHeight;
            marginLayoutParams.height = dimensionPixelSize;
            view.setLayoutParams(marginLayoutParams);
            if (viewGroup != null) {
                viewGroup.setPadding(0, dimensionPixelSize + statusBarHeight, 0, 0);
            }
        }
        return view2;
    }

    public static void hideKeyboard(Activity activity, int i14) {
        hideKeyboard(activity == null ? null : activity.getCurrentFocus(), i14);
    }

    public static void hideKeyboard(View view, int i14) {
        if (view != null) {
            ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), i14);
        }
    }
}
