package com.salesforce.marketingcloud.messages.iam;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.widget.TextView;
import com.salesforce.marketingcloud.messages.iam.InAppMessage;

/* renamed from: com.salesforce.marketingcloud.messages.iam.g */
/* loaded from: classes11.dex */
class C20233g {

    /* renamed from: com.salesforce.marketingcloud.messages.iam.g$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        static final /* synthetic */ int[] f69125a;

        static {
            int[] iArr = new int[InAppMessage.Alignment.values().length];
            f69125a = iArr;
            try {
                iArr[InAppMessage.Alignment.center.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f69125a[InAppMessage.Alignment.end.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f69125a[InAppMessage.Alignment.beginning.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private C20233g() {
    }

    /* renamed from: a */
    public static int m58473a(InAppMessage.Alignment alignment) {
        int i14 = a.f69125a[alignment.ordinal()];
        if (i14 != 1) {
            return i14 != 2 ? 8388611 : 8388613;
        }
        return 17;
    }

    /* renamed from: a */
    public static void m58475a(TextView textView, String str, int i14, float f14, int i15) {
        textView.setText(str);
        textView.setTextColor(i14);
        textView.setTextSize(0, f14);
        textView.setGravity(i15);
    }

    /* renamed from: a */
    public static Drawable m58474a(int i14, float f14, int i15, float f15) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(f14);
        gradientDrawable.setColor(i14);
        gradientDrawable.setStroke(Math.round(f15), i15);
        return gradientDrawable;
    }

    /* renamed from: a */
    public static int m58472a(Context context, String str, int i14) {
        try {
            return str != null ? Color.parseColor(str.replace("0x", "#")) : context.getResources().getColor(i14);
        } catch (Exception unused) {
            return context.getResources().getColor(i14);
        }
    }
}
