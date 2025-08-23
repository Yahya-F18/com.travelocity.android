package com.salesforce.marketingcloud.messages.iam;

import android.content.res.Resources;
import android.graphics.Typeface;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.C3714c;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.salesforce.marketingcloud.C20059R;
import com.salesforce.marketingcloud.messages.iam.InAppMessage;
import java.util.List;

/* renamed from: com.salesforce.marketingcloud.messages.iam.b */
/* loaded from: classes11.dex */
class C20228b extends AbstractC20230d {

    /* renamed from: com.salesforce.marketingcloud.messages.iam.b$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        static final /* synthetic */ int[] f69106a;

        static {
            int[] iArr = new int[InAppMessage.Size.values().length];
            f69106a = iArr;
            try {
                iArr[InAppMessage.Size.f69096l.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f69106a[InAppMessage.Size.f69097m.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f69106a[InAppMessage.Size.f69098s.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public C20228b(View.OnClickListener onClickListener, Typeface typeface) {
        super(onClickListener, typeface);
    }

    @Override // com.salesforce.marketingcloud.messages.iam.AbstractC20230d
    /* renamed from: a */
    public void mo58434a(View view, String str) {
    }

    @Override // com.salesforce.marketingcloud.messages.iam.AbstractC20230d
    /* renamed from: b */
    public float mo58436b(Resources resources, InAppMessage.Size size) {
        if (size == null) {
            size = InAppMessage.Size.f69098s;
        }
        int i14 = a.f69106a[size.ordinal()];
        return resources.getDimension(i14 != 1 ? i14 != 2 ? C20059R.dimen.mcsdk_iam_banner_btn_font_small : C20059R.dimen.mcsdk_iam_banner_btn_font_medium : C20059R.dimen.mcsdk_iam_banner_btn_font_large);
    }

    @Override // com.salesforce.marketingcloud.messages.iam.AbstractC20230d
    /* renamed from: c */
    public int mo58441c() {
        return C20059R.id.mcsdk_iam_close;
    }

    @Override // com.salesforce.marketingcloud.messages.iam.AbstractC20230d
    /* renamed from: d */
    public int mo58442d() {
        return C20059R.id.mcsdk_iam_media;
    }

    @Override // com.salesforce.marketingcloud.messages.iam.AbstractC20230d
    /* renamed from: e */
    public int mo58443e() {
        return C20059R.id.mcsdk_iam_media;
    }

    @Override // com.salesforce.marketingcloud.messages.iam.AbstractC20230d
    /* renamed from: f */
    public int mo58444f() {
        return C20059R.id.mcsdk_iam_container;
    }

    @Override // com.salesforce.marketingcloud.messages.iam.AbstractC20230d
    /* renamed from: g */
    public int mo58445g() {
        return C20059R.id.mcsdk_iam_parent;
    }

    @Override // com.salesforce.marketingcloud.messages.iam.AbstractC20230d
    /* renamed from: h */
    public int mo58446h() {
        return C20059R.id.mcsdk_iam_title;
    }

    @Override // com.salesforce.marketingcloud.messages.iam.AbstractC20230d
    /* renamed from: a */
    public float mo58431a(Resources resources, InAppMessage.Size size) {
        if (size == null) {
            size = InAppMessage.Size.f69098s;
        }
        int i14 = a.f69106a[size.ordinal()];
        return resources.getDimension(i14 != 1 ? i14 != 2 ? C20059R.dimen.mcsdk_iam_banner_body_font_small : C20059R.dimen.mcsdk_iam_banner_body_font_medium : C20059R.dimen.mcsdk_iam_banner_body_font_large);
    }

    @Override // com.salesforce.marketingcloud.messages.iam.AbstractC20230d
    /* renamed from: b */
    public int mo58437b() {
        return C20059R.id.mcsdk_iam_buttons;
    }

    @Override // com.salesforce.marketingcloud.messages.iam.AbstractC20230d
    /* renamed from: c */
    public float mo58440c(Resources resources, InAppMessage.Size size) {
        if (size == null) {
            size = InAppMessage.Size.f69098s;
        }
        int i14 = a.f69106a[size.ordinal()];
        return resources.getDimension((i14 == 1 || i14 == 2) ? C20059R.dimen.mcsdk_iam_banner_title_font_large : C20059R.dimen.mcsdk_iam_banner_title_font_small);
    }

    @Override // com.salesforce.marketingcloud.messages.iam.AbstractC20230d
    /* renamed from: a */
    public int mo58432a() {
        return C20059R.id.mcsdk_iam_body;
    }

    @Override // com.salesforce.marketingcloud.messages.iam.AbstractC20230d
    /* renamed from: b */
    public float mo58435b(Resources resources) {
        return resources.getDimension(C20059R.dimen.mcsdk_button_group_horizontal_divider);
    }

    @Override // com.salesforce.marketingcloud.messages.iam.AbstractC20230d
    /* renamed from: c */
    public float mo58439c(Resources resources) {
        return resources.getDimension(C20059R.dimen.mcsdk_button_group_vertical_divider);
    }

    @Override // com.salesforce.marketingcloud.messages.iam.AbstractC20230d
    /* renamed from: a */
    public float mo58430a(Resources resources) {
        return resources.getDimension(C20059R.dimen.mcsdk_iam_banner_closebtn_hitbox_increase);
    }

    @Override // com.salesforce.marketingcloud.messages.iam.AbstractC20230d
    /* renamed from: b */
    public void mo58438b(@NonNull View view, @NonNull C20237k c20237k) {
        ConstraintLayout constraintLayout;
        super.mo58438b(view, c20237k);
        InAppMessage inAppMessageM58496d = c20237k.m58496d();
        if (inAppMessageM58496d.closeButton() == null || AbstractC20230d.m58455a(inAppMessageM58496d.title()) || (constraintLayout = (ConstraintLayout) view.findViewById(mo58444f())) == null) {
            return;
        }
        C3714c c3714c = new C3714c();
        c3714c.m16090n(constraintLayout);
        c3714c.m16093q(mo58432a(), 7, mo58441c(), 6);
        c3714c.m16086i(constraintLayout);
    }

    @Override // com.salesforce.marketingcloud.messages.iam.AbstractC20230d
    /* renamed from: a */
    public void mo58433a(View view, InAppMessage.ButtonConfig buttonConfig, List<InAppMessage.Button> list) {
        super.mo58433a(view, InAppMessage.ButtonConfig.twoUp, list);
    }
}
