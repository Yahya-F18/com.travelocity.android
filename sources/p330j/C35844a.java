package p330j;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import androidx.appcompat.C1533R;

/* compiled from: ActionBarPolicy.java */
/* renamed from: j.a */
/* loaded from: classes.dex */
public class C35844a {

    /* renamed from: a */
    public Context f137196a;

    public C35844a(Context context) {
        this.f137196a = context;
    }

    /* renamed from: b */
    public static C35844a m107168b(Context context) {
        return new C35844a(context);
    }

    /* renamed from: a */
    public boolean m107169a() {
        return this.f137196a.getApplicationInfo().targetSdkVersion < 14;
    }

    /* renamed from: c */
    public int m107170c() {
        return this.f137196a.getResources().getDisplayMetrics().widthPixels / 2;
    }

    /* renamed from: d */
    public int m107171d() {
        Configuration configuration = this.f137196a.getResources().getConfiguration();
        int i14 = configuration.screenWidthDp;
        int i15 = configuration.screenHeightDp;
        if (configuration.smallestScreenWidthDp > 600 || i14 > 600) {
            return 5;
        }
        if (i14 > 960 && i15 > 720) {
            return 5;
        }
        if (i14 > 720 && i15 > 960) {
            return 5;
        }
        if (i14 >= 500) {
            return 4;
        }
        if (i14 > 640 && i15 > 480) {
            return 4;
        }
        if (i14 <= 480 || i15 <= 640) {
            return i14 >= 360 ? 3 : 2;
        }
        return 4;
    }

    /* renamed from: e */
    public int m107172e() {
        return this.f137196a.getResources().getDimensionPixelSize(C1533R.dimen.abc_action_bar_stacked_tab_max_width);
    }

    /* renamed from: f */
    public int m107173f() {
        TypedArray typedArrayObtainStyledAttributes = this.f137196a.obtainStyledAttributes(null, C1533R.styleable.ActionBar, C1533R.attr.actionBarStyle, 0);
        int layoutDimension = typedArrayObtainStyledAttributes.getLayoutDimension(C1533R.styleable.ActionBar_height, 0);
        Resources resources = this.f137196a.getResources();
        if (!m107174g()) {
            layoutDimension = Math.min(layoutDimension, resources.getDimensionPixelSize(C1533R.dimen.abc_action_bar_stacked_max_height));
        }
        typedArrayObtainStyledAttributes.recycle();
        return layoutDimension;
    }

    /* renamed from: g */
    public boolean m107174g() {
        return this.f137196a.getResources().getBoolean(C1533R.bool.abc_action_bar_embed_tabs);
    }

    /* renamed from: h */
    public boolean m107175h() {
        return true;
    }
}
