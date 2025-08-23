package com.onetrust.otpublishers.headless.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.SwitchCompat;
import com.onetrust.otpublishers.headless.C19617R;
import p264g8.InterfaceC29070a;

/* renamed from: com.onetrust.otpublishers.headless.databinding.d */
/* loaded from: classes11.dex */
public final class C19839d implements InterfaceC29070a {

    /* renamed from: a */
    @NonNull
    public final RelativeLayout f66401a;

    /* renamed from: b */
    @NonNull
    public final ImageView f66402b;

    /* renamed from: c */
    @NonNull
    public final SwitchCompat f66403c;

    /* renamed from: d */
    @NonNull
    public final TextView f66404d;

    /* renamed from: e */
    @NonNull
    public final View f66405e;

    /* renamed from: f */
    @NonNull
    public final TextView f66406f;

    /* renamed from: g */
    @NonNull
    public final RelativeLayout f66407g;

    public C19839d(@NonNull RelativeLayout relativeLayout, @NonNull ImageView imageView, @NonNull SwitchCompat switchCompat, @NonNull TextView textView, @NonNull View view, @NonNull TextView textView2, @NonNull RelativeLayout relativeLayout2) {
        this.f66401a = relativeLayout;
        this.f66402b = imageView;
        this.f66403c = switchCompat;
        this.f66404d = textView;
        this.f66405e = view;
        this.f66406f = textView2;
        this.f66407g = relativeLayout2;
    }

    @NonNull
    /* renamed from: b */
    public static C19839d m56105b(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewFindViewById;
        View viewInflate = layoutInflater.inflate(C19617R.layout.ot_google_vendor_list_item, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        int i14 = C19617R.id.gv_show_more;
        ImageView imageView = (ImageView) viewInflate.findViewById(i14);
        if (imageView != null) {
            i14 = C19617R.id.switchButton;
            SwitchCompat switchCompat = (SwitchCompat) viewInflate.findViewById(i14);
            if (switchCompat != null) {
                i14 = C19617R.id.vendor_name;
                TextView textView = (TextView) viewInflate.findViewById(i14);
                if (textView != null && (viewFindViewById = viewInflate.findViewById((i14 = C19617R.id.view3))) != null) {
                    i14 = C19617R.id.view_powered_by_logo;
                    TextView textView2 = (TextView) viewInflate.findViewById(i14);
                    if (textView2 != null) {
                        i14 = C19617R.id.vl_items;
                        RelativeLayout relativeLayout = (RelativeLayout) viewInflate.findViewById(i14);
                        if (relativeLayout != null) {
                            return new C19839d((RelativeLayout) viewInflate, imageView, switchCompat, textView, viewFindViewById, textView2, relativeLayout);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i14)));
    }

    @NonNull
    /* renamed from: a */
    public RelativeLayout m56106a() {
        return this.f66401a;
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public View getRoot() {
        return this.f66401a;
    }
}
