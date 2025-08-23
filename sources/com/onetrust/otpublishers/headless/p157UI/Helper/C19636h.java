package com.onetrust.otpublishers.headless.p157UI.Helper;

import android.app.Activity;
import android.app.AlertDialog;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.expedia.bookings.utils.Constants;
import com.onetrust.otpublishers.headless.C19617R;
import com.onetrust.otpublishers.headless.Internal.C19598b;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19648f;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19659q;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19666x;
import com.onetrust.otpublishers.headless.p157UI.mobiledatautils.C19827c;
import com.onetrust.otpublishers.headless.qrcode.OTQRCodeUtils;
import zq3.C88411c;

/* renamed from: com.onetrust.otpublishers.headless.UI.Helper.h */
/* loaded from: classes11.dex */
public class C19636h {
    /* renamed from: a */
    public static int m55580a(int i14, @NonNull KeyEvent keyEvent) {
        if (keyEvent.getAction() != 0) {
            return 20;
        }
        if (i14 == 4) {
            return 23;
        }
        if (i14 == 61) {
            return 22;
        }
        if (i14 == 66) {
            return 21;
        }
        switch (i14) {
        }
        return 20;
    }

    @NonNull
    /* renamed from: b */
    public static GradientDrawable m55581b(boolean z14, String str, String str2, String str3, String str4, @NonNull ImageView imageView) {
        float f14;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setCornerRadius(Float.parseFloat(Constants.PROMOTION_ID));
        if (z14) {
            gradientDrawable.setStroke(Integer.parseInt("2"), m55588k(str));
            gradientDrawable.setColor(m55588k(str2));
            f14 = 6.0f;
        } else {
            gradientDrawable.setStroke(Integer.parseInt("2"), m55588k(str3));
            gradientDrawable.setColor(m55588k(str4));
            f14 = 0.0f;
        }
        imageView.setElevation(f14);
        return gradientDrawable;
    }

    /* renamed from: e */
    public static void m55582e(@NonNull TextView textView, @NonNull String str) {
        for (Drawable drawable : textView.getCompoundDrawables()) {
            if (drawable != null) {
                drawable.setColorFilter(new PorterDuffColorFilter(m55588k(str), PorterDuff.Mode.SRC_IN));
            }
        }
    }

    /* renamed from: f */
    public static void m55583f(@NonNull C19648f c19648f, @NonNull Button button) {
        button.setVisibility(c19648f.mo55577d());
        button.setText(c19648f.mo55574a());
        m55586i(false, c19648f, button);
    }

    /* renamed from: g */
    public static void m55584g(boolean z14, @NonNull Button button, @NonNull C19648f c19648f) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(Float.parseFloat(Constants.PROMOTION_ID));
        if (z14) {
            gradientDrawable.setStroke(Integer.parseInt("2"), m55588k(c19648f.f65308k));
            gradientDrawable.setColor(m55588k(c19648f.f65306i));
            button.setTextColor(m55588k(c19648f.f65307j));
            button.setElevation(6.0f);
        } else {
            gradientDrawable.setStroke(Integer.parseInt("2"), m55588k(c19648f.f65301d));
            gradientDrawable.setColor(m55588k(c19648f.f65299b));
            button.setTextColor(m55588k(c19648f.mo55576c()));
            button.setElevation(0.0f);
        }
        button.setBackground(gradientDrawable);
        button.setMinHeight(5);
        button.setMinimumHeight(5);
    }

    /* renamed from: h */
    public static void m55585h(boolean z14, @NonNull Button button, @NonNull C88411c c88411c, String str, int i14, boolean z15) {
        String str2;
        String str3;
        String str4;
        C19666x c19666x = c88411c.f365966k;
        C19648f c19648f = c19666x.f65424y;
        C19659q c19659q = c19666x.f65389B;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(i14);
        gradientDrawable.setCornerRadius(Float.parseFloat(str));
        if (z14) {
            str2 = c19648f.f65308k;
            str3 = c19648f.f65306i;
            str4 = c19648f.f65307j;
            button.setElevation(6.0f);
        } else if (z15) {
            str4 = c19659q.f65338f;
            str3 = c19659q.f65337e;
            button.setElevation(0.0f);
            str2 = str4;
        } else {
            String str5 = c19648f.f65301d;
            String str6 = c19648f.f65299b;
            String strMo55576c = c19648f.mo55576c();
            button.setElevation(0.0f);
            str2 = str5;
            str3 = str6;
            str4 = strMo55576c;
        }
        gradientDrawable.setStroke(Integer.parseInt("2"), m55588k(str2));
        gradientDrawable.setColor(m55588k(str3));
        button.setTextColor(m55588k(str4));
        button.setElevation(6.0f);
        button.setBackground(gradientDrawable);
        button.setMinHeight(0);
        button.setMinimumHeight(0);
    }

    /* renamed from: i */
    public static void m55586i(boolean z14, @NonNull C19648f c19648f, @NonNull Button button) {
        button.setElevation(0.0f);
        if (c19648f.mo55576c() != null) {
            button.setTextColor(m55588k(c19648f.mo55576c()));
        }
        button.getBackground().setTint(m55588k(c19648f.f65299b));
        if (C19598b.m55455u(c19648f.f65301d)) {
            return;
        }
        m55584g(z14, button, c19648f);
    }

    /* renamed from: j */
    public static void m55587j(boolean z14, @NonNull C19648f c19648f, @NonNull ImageView imageView) {
        Drawable background;
        String str;
        if (z14) {
            imageView.getDrawable().setTint(m55588k(c19648f.f65307j));
            if (!C19598b.m55455u(c19648f.f65301d)) {
                imageView.setBackground(m55581b(true, c19648f.f65308k, c19648f.f65306i, c19648f.f65301d, c19648f.f65299b, imageView));
                return;
            } else {
                background = imageView.getBackground();
                str = c19648f.f65306i;
            }
        } else {
            imageView.getDrawable().setTint(m55588k(c19648f.mo55576c()));
            if (!C19598b.m55455u(c19648f.f65301d)) {
                imageView.setBackground(m55581b(false, c19648f.f65308k, c19648f.f65306i, c19648f.f65301d, c19648f.f65299b, imageView));
                return;
            } else {
                background = imageView.getBackground();
                str = c19648f.f65299b;
            }
        }
        background.setTint(m55588k(str));
    }

    /* renamed from: k */
    public static int m55588k(String str) {
        if (C19598b.m55455u(str)) {
            return 0;
        }
        return Color.parseColor(str);
    }

    /* renamed from: l */
    public static void m55589l(boolean z14, Button button, C19648f c19648f) {
        if (z14) {
            button.setElevation(6.0f);
            if (!C19598b.m55455u(c19648f.f65306i) && !C19598b.m55455u(c19648f.f65307j)) {
                button.getBackground().setTint(m55588k(c19648f.f65306i));
                button.setTextColor(m55588k(c19648f.f65307j));
            }
        } else {
            button.setElevation(0.0f);
            button.getBackground().setTint(m55588k(c19648f.f65299b));
            button.setTextColor(m55588k(c19648f.mo55576c()));
        }
        if (C19598b.m55455u(c19648f.f65301d)) {
            return;
        }
        m55584g(z14, button, c19648f);
    }

    @NonNull
    /* renamed from: c */
    public String m55590c(@NonNull String str) {
        try {
        } catch (Exception e14) {
            OTLogger.m55341a(6, "TV Utils", "error on computing dark colors " + e14.getMessage());
        }
        String str2 = ((((double) Integer.valueOf(str.substring(1, 3), 16).intValue()) * 0.299d) + (((double) Integer.valueOf(str.substring(3, 5), 16).intValue()) * 0.587d)) + (((double) Integer.valueOf(str.substring(5, 7), 16).intValue()) * 0.114d) <= 90.0d ? "bb" : "F1";
        return str.substring(0, 1) + str2 + str.substring(1, str.length());
    }

    /* renamed from: d */
    public void m55591d(Activity activity, String str, String str2, C19648f c19648f) {
        if (activity == null || !C19827c.m56039j(activity, "TV Utils")) {
            return;
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(activity);
        View viewInflate = activity.getLayoutInflater().inflate(C19617R.layout.ot_tv_vendor_qrcode, (ViewGroup) null);
        LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(C19617R.id.vendor_qrcode_tv_layout);
        TextView textView = (TextView) viewInflate.findViewById(C19617R.id.ot_tv_qr_code_vendor_title);
        ImageView imageView = (ImageView) viewInflate.findViewById(C19617R.id.ot_tv_qr_code_vendor);
        textView.setText(str2);
        String str3 = c19648f.f65306i;
        String str4 = c19648f.f65307j;
        if (!C19598b.m55455u(str3)) {
            linearLayout.setBackgroundColor(m55588k(str3));
        }
        if (!C19598b.m55455u(str4)) {
            textView.setTextColor(m55588k(str4));
        }
        OTQRCodeUtils.m56138b(str, activity, "#00000000", str4, imageView, true);
        builder.setView(viewInflate);
        AlertDialog alertDialogCreate = builder.create();
        alertDialogCreate.setCancelable(true);
        alertDialogCreate.show();
        int dimensionPixelSize = activity.getResources().getDimensionPixelSize(C19617R.dimen.ot_tv_margin_medium);
        int dimensionPixelSize2 = activity.getResources().getDimensionPixelSize(C19617R.dimen.ot_tv_qr_vendor_vertical_margin);
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.copyFrom(alertDialogCreate.getWindow().getAttributes());
        layoutParams.gravity = 49;
        layoutParams.x = dimensionPixelSize;
        layoutParams.y = dimensionPixelSize2;
        alertDialogCreate.getWindow().setAttributes(layoutParams);
        alertDialogCreate.getWindow().setLayout(activity.getResources().getDimensionPixelSize(C19617R.dimen.ot_tv_qr_code_view_width), activity.getResources().getDimensionPixelSize(C19617R.dimen.ot_tv_qr_code_view_height));
        Drawable background = alertDialogCreate.getWindow().getDecorView().getBackground();
        if (background != null) {
            background.setTint(m55588k(str3));
        }
    }
}
