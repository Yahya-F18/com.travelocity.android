package com.salesforce.marketingcloud.messages.iam;

import android.content.res.Resources;
import android.graphics.Typeface;
import android.view.View;
import com.salesforce.marketingcloud.C20059R;
import com.salesforce.marketingcloud.messages.iam.InAppMessage;

/* renamed from: com.salesforce.marketingcloud.messages.iam.l */
/* loaded from: classes11.dex */
class C20238l extends AbstractC20230d {

    /* renamed from: com.salesforce.marketingcloud.messages.iam.l$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        static final /* synthetic */ int[] f69141a;

        static {
            int[] iArr = new int[InAppMessage.Size.values().length];
            f69141a = iArr;
            try {
                iArr[InAppMessage.Size.f69096l.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f69141a[InAppMessage.Size.f69097m.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f69141a[InAppMessage.Size.f69098s.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public C20238l(View.OnClickListener onClickListener, Typeface typeface) {
        super(onClickListener, typeface);
    }

    @Override // com.salesforce.marketingcloud.messages.iam.AbstractC20230d
    /* renamed from: a */
    public float mo58431a(Resources resources, InAppMessage.Size size) {
        if (size == null) {
            size = InAppMessage.Size.f69098s;
        }
        int i14 = a.f69141a[size.ordinal()];
        return resources.getDimension(i14 != 1 ? i14 != 2 ? C20059R.dimen.mcsdk_iam_modal_body_font_small : C20059R.dimen.mcsdk_iam_modal_body_font_medium : C20059R.dimen.mcsdk_iam_modal_body_font_large);
    }

    @Override // com.salesforce.marketingcloud.messages.iam.AbstractC20230d
    /* renamed from: b */
    public float mo58436b(Resources resources, InAppMessage.Size size) {
        if (size == null) {
            size = InAppMessage.Size.f69098s;
        }
        int i14 = a.f69141a[size.ordinal()];
        return resources.getDimension(i14 != 1 ? i14 != 2 ? C20059R.dimen.mcsdk_iam_modal_btn_font_small : C20059R.dimen.mcsdk_iam_modal_btn_font_medium : C20059R.dimen.mcsdk_iam_modal_btn_font_large);
    }

    @Override // com.salesforce.marketingcloud.messages.iam.AbstractC20230d
    /* renamed from: c */
    public int mo58441c() {
        return C20059R.id.mcsdk_iam_close;
    }

    @Override // com.salesforce.marketingcloud.messages.iam.AbstractC20230d
    /* renamed from: d */
    public int mo58442d() {
        return C20059R.id.mcsdk_iam_media_group;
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
    public int mo58432a() {
        return C20059R.id.mcsdk_iam_body;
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
        int i14 = a.f69141a[size.ordinal()];
        return resources.getDimension((i14 == 1 || i14 == 2) ? C20059R.dimen.mcsdk_iam_modal_title_font_large : C20059R.dimen.mcsdk_iam_modal_title_font_small);
    }

    @Override // com.salesforce.marketingcloud.messages.iam.AbstractC20230d
    /* renamed from: a */
    public float mo58430a(Resources resources) {
        return resources.getDimension(C20059R.dimen.mcsdk_iam_modal_closebtn_hitbox_increase);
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
}
