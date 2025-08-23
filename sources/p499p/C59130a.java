package p499p;

import android.os.Bundle;
import androidx.annotation.NonNull;

/* compiled from: CustomTabColorSchemeParams.java */
/* renamed from: p.a */
/* loaded from: classes.dex */
public final class C59130a {

    /* renamed from: a */
    public final Integer f235116a;

    /* renamed from: b */
    public final Integer f235117b;

    /* renamed from: c */
    public final Integer f235118c;

    /* renamed from: d */
    public final Integer f235119d;

    /* compiled from: CustomTabColorSchemeParams.java */
    /* renamed from: p.a$a */
    public static final class a {

        /* renamed from: a */
        public Integer f235120a;

        /* renamed from: b */
        public Integer f235121b;

        /* renamed from: c */
        public Integer f235122c;

        /* renamed from: d */
        public Integer f235123d;

        @NonNull
        /* renamed from: a */
        public C59130a m185033a() {
            return new C59130a(this.f235120a, this.f235121b, this.f235122c, this.f235123d);
        }
    }

    public C59130a(Integer num, Integer num2, Integer num3, Integer num4) {
        this.f235116a = num;
        this.f235117b = num2;
        this.f235118c = num3;
        this.f235119d = num4;
    }

    @NonNull
    /* renamed from: a */
    public Bundle m185032a() {
        Bundle bundle = new Bundle();
        Integer num = this.f235116a;
        if (num != null) {
            bundle.putInt("android.support.customtabs.extra.TOOLBAR_COLOR", num.intValue());
        }
        Integer num2 = this.f235117b;
        if (num2 != null) {
            bundle.putInt("android.support.customtabs.extra.SECONDARY_TOOLBAR_COLOR", num2.intValue());
        }
        Integer num3 = this.f235118c;
        if (num3 != null) {
            bundle.putInt("androidx.browser.customtabs.extra.NAVIGATION_BAR_COLOR", num3.intValue());
        }
        Integer num4 = this.f235119d;
        if (num4 != null) {
            bundle.putInt("androidx.browser.customtabs.extra.NAVIGATION_BAR_DIVIDER_COLOR", num4.intValue());
        }
        return bundle;
    }
}
