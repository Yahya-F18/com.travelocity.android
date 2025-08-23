package com.onetrust.otpublishers.headless.Public.DataModel;

import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.annotation.NonNull;
import com.onetrust.otpublishers.headless.Internal.C19598b;
import com.onetrust.otpublishers.headless.Public.OTBackButtonMode;
import com.onetrust.otpublishers.headless.Public.OTVendorListDismissMode;
import java.util.HashMap;

/* loaded from: classes11.dex */
public class OTConfiguration {

    /* renamed from: a */
    public final HashMap<String, Typeface> f64996a;

    /* renamed from: b */
    public final String f64997b;

    /* renamed from: c */
    public final String f64998c;

    /* renamed from: d */
    public final String f64999d;

    /* renamed from: e */
    public final View f65000e;

    /* renamed from: f */
    public final Drawable f65001f;

    /* renamed from: g */
    public final Drawable f65002g;

    /* renamed from: h */
    public final boolean f65003h;

    public static class OTConfigurationBuilder {

        /* renamed from: a */
        public final HashMap<String, Typeface> f65004a = new HashMap<>();

        /* renamed from: b */
        public String f65005b;

        /* renamed from: c */
        public String f65006c;

        /* renamed from: d */
        public String f65007d;

        /* renamed from: e */
        public View f65008e;

        /* renamed from: f */
        public Drawable f65009f;

        /* renamed from: g */
        public Drawable f65010g;

        /* renamed from: h */
        public boolean f65011h;

        @NonNull
        public static OTConfigurationBuilder newInstance() {
            return new OTConfigurationBuilder();
        }

        @NonNull
        public OTConfigurationBuilder addOTTypeFace(@NonNull String str, @NonNull Typeface typeface) {
            this.f65004a.put(str, typeface);
            return this;
        }

        @NonNull
        public OTConfiguration build() {
            return new OTConfiguration(this);
        }

        @NonNull
        public OTConfigurationBuilder setBackButton(@NonNull String str) {
            this.f65005b = str;
            return this;
        }

        @NonNull
        public OTConfigurationBuilder setBannerLogo(@NonNull Drawable drawable) {
            this.f65009f = drawable;
            return this;
        }

        @NonNull
        public OTConfigurationBuilder setPCLogo(@NonNull Drawable drawable) {
            this.f65010g = drawable;
            return this;
        }

        @NonNull
        public OTConfigurationBuilder setSyncNotificationView(@NonNull View view) {
            this.f65008e = view;
            return this;
        }

        @NonNull
        public OTConfigurationBuilder setVendorListJourney(@NonNull String str) {
            this.f65006c = str;
            return this;
        }

        @NonNull
        public OTConfigurationBuilder shouldEnableDarkMode(@NonNull String str) {
            this.f65007d = str;
            return this;
        }

        @NonNull
        public OTConfigurationBuilder syncOTUIWithBYOUIMethods(boolean z14) {
            this.f65011h = z14;
            return this;
        }
    }

    public OTConfiguration(@NonNull OTConfigurationBuilder oTConfigurationBuilder) {
        this.f64996a = oTConfigurationBuilder.f65004a;
        this.f64997b = oTConfigurationBuilder.f65005b;
        this.f64998c = oTConfigurationBuilder.f65006c;
        this.f64999d = oTConfigurationBuilder.f65007d;
        this.f65000e = oTConfigurationBuilder.f65008e;
        this.f65001f = oTConfigurationBuilder.f65009f;
        this.f65002g = oTConfigurationBuilder.f65010g;
        this.f65003h = oTConfigurationBuilder.f65011h;
    }

    public Drawable getBannerLogo() {
        return this.f65001f;
    }

    public String getDarkModeThemeValue() {
        return this.f64999d;
    }

    public Typeface getOtTypeFaceMap(@NonNull String str) {
        if (this.f64996a.containsKey(str)) {
            return this.f64996a.get(str);
        }
        return null;
    }

    public Drawable getPcLogo() {
        return this.f65002g;
    }

    public View getView() {
        return this.f65000e;
    }

    public boolean isBannerBackButtonCloseBanner() {
        if (C19598b.m55455u(this.f64997b)) {
            return false;
        }
        return OTBackButtonMode.DEFAULT_CONSENT_AND_CLOSE_BANNER.equalsIgnoreCase(this.f64997b);
    }

    public boolean isBannerBackButtonDisMissUI() {
        if (C19598b.m55455u(this.f64997b)) {
            return false;
        }
        return OTBackButtonMode.DISMISS_BANNER.equalsIgnoreCase(this.f64997b);
    }

    public boolean isBannerBackButtonDisabled() {
        return (isBannerBackButtonDisMissUI() || isBannerBackButtonCloseBanner()) ? false : true;
    }

    public boolean isShowConfirmMyChoice() {
        if (C19598b.m55455u(this.f64998c)) {
            return false;
        }
        return OTVendorListDismissMode.SHOW_CONFIRM_MY_CHOICE.equalsIgnoreCase(this.f64998c);
    }

    public boolean issSncOTUIWithBYOUIMethodsEnabled() {
        return this.f65003h;
    }

    @NonNull
    public String toString() {
        return "OTConfig{otTypeFaceMap=" + this.f64996a + "bannerBackButton=" + this.f64997b + "vendorListMode=" + this.f64998c + "darkMode=" + this.f64999d + '}';
    }

    @NonNull
    public HashMap<String, Typeface> getOtTypeFaceMap() {
        return this.f64996a;
    }
}
