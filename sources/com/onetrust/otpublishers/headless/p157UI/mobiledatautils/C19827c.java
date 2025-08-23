package com.onetrust.otpublishers.headless.p157UI.mobiledatautils;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.util.DisplayMetrics;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.C1575q;
import androidx.fragment.app.FragmentActivity;
import com.expedia.bookings.utils.Constants;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.DialogC18873a;
import com.onetrust.otpublishers.headless.C19617R;
import com.onetrust.otpublishers.headless.Internal.C19598b;
import com.onetrust.otpublishers.headless.Internal.Helper.C19573z;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import p423m3.C46013a;
import p423m3.C46023c1;
import p438n3.C53645j;

/* renamed from: com.onetrust.otpublishers.headless.UI.mobiledatautils.c */
/* loaded from: classes11.dex */
public class C19827c {

    /* renamed from: com.onetrust.otpublishers.headless.UI.mobiledatautils.c$a */
    public class a extends C46013a {

        /* renamed from: a */
        public final /* synthetic */ String f66253a;

        public a(String str) {
            this.f66253a = str;
        }

        @Override // p423m3.C46013a
        public void onInitializeAccessibilityNodeInfo(View view, C53645j c53645j) {
            super.onInitializeAccessibilityNodeInfo(view, c53645j);
            c53645j.m168175b(new C53645j.a(16, this.f66253a));
        }
    }

    /* renamed from: b */
    public static void m56031b(@NonNull Context context, @NonNull String str, ViewGroup viewGroup, int i14) {
        if (viewGroup != null) {
            TextView textView = new TextView(context);
            textView.setVisibility(0);
            textView.setHeight(0);
            textView.setWidth(0);
            textView.setText(str);
            viewGroup.addView(textView);
            C46023c1.m144958B0(textView, i14);
        }
    }

    /* renamed from: c */
    public static void m56032c(@NonNull View view, String str) {
        if (C19598b.m55455u(str)) {
            return;
        }
        view.setBackgroundColor(Color.parseColor(str));
    }

    /* renamed from: d */
    public static void m56033d(@NonNull CompoundButton compoundButton, int i14, int i15) {
        compoundButton.setButtonTintList(new ColorStateList(new int[][]{new int[]{R.attr.state_checked}, new int[0]}, new int[]{i14, i15}));
    }

    /* renamed from: e */
    public static void m56034e(@NonNull TextView textView, String str) {
        C46023c1.m145021n0(textView, new a(str));
    }

    /* renamed from: f */
    public static void m56035f(@NonNull FragmentActivity fragmentActivity, @NonNull C1575q c1575q, @NonNull String str) {
        try {
            c1575q.show(fragmentActivity.getSupportFragmentManager(), str);
        } catch (IllegalStateException e14) {
            OTLogger.m55341a(3, "OneTrust", "Activity in illegal state to add a Banner fragment " + e14);
            if (fragmentActivity == null) {
                OTLogger.m55341a(6, "OneTrust", "showUIOnForeground : Activity is null - " + str);
                return;
            }
            if (!fragmentActivity.isDestroyed()) {
                fragmentActivity.getLifecycle().mo18743a(new C19825a(c1575q, fragmentActivity, str));
                return;
            }
            OTLogger.m55341a(6, "OneTrust", "showUIOnForeground : Activity is destroyed - " + str);
        }
    }

    /* renamed from: g */
    public static void m56036g(String str, Context context, View view) {
        boolean zM55314G = C19573z.m55314G(context);
        OTLogger.m55341a(3, str, "useRTL: " + zM55314G);
        if (zM55314G) {
            view.setLayoutDirection(1);
        }
    }

    /* renamed from: h */
    public static boolean m56037h(int i14, KeyEvent keyEvent) {
        return i14 == 4 && keyEvent.getAction() == 1;
    }

    /* renamed from: i */
    public static boolean m56038i(@NonNull Context context) {
        if (!((AccessibilityManager) context.getSystemService(Constants.HOTEL_FILTER_ACCESSIBILITY)).isEnabled()) {
            return false;
        }
        OTLogger.m55341a(3, "OneTrust", "isAccessibilityEnabled - true");
        return true;
    }

    /* renamed from: j */
    public static boolean m56039j(Context context, String str) {
        if (context != null) {
            return true;
        }
        OTLogger.m55341a(6, "OneTrust", "Context is null - " + str);
        return false;
    }

    /* renamed from: a */
    public void m56040a(Context context, DialogC18873a dialogC18873a) {
        int i14;
        FrameLayout frameLayout = (FrameLayout) dialogC18873a.findViewById(C19617R.id.design_bottom_sheet);
        if (frameLayout != null) {
            BottomSheetBehavior bottomSheetBehaviorM50089G = BottomSheetBehavior.m50089G(frameLayout);
            ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
            if (context == null) {
                i14 = 0;
            } else {
                DisplayMetrics displayMetrics = new DisplayMetrics();
                ((Activity) context).getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
                i14 = displayMetrics.heightPixels;
            }
            if (layoutParams != null) {
                layoutParams.height = (i14 * 2) / 3;
            }
            frameLayout.setLayoutParams(layoutParams);
            bottomSheetBehaviorM50089G.m50145l0(3);
            bottomSheetBehaviorM50089G.m50140g0(frameLayout.getMeasuredHeight());
        }
    }
}
