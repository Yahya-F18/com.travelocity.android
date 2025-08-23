package com.onetrust.otpublishers.headless.p157UI.viewmodel;

import android.app.Application;
import android.content.SharedPreferences;
import androidx.view.AbstractC4086d1;
import androidx.view.AbstractC4088e0;
import androidx.view.C4078b;
import androidx.view.C4095g1;
import androidx.view.C4103j0;
import com.onetrust.otpublishers.headless.Internal.Helper.C19573z;
import com.onetrust.otpublishers.headless.Internal.Preferences.C19593d;
import com.onetrust.otpublishers.headless.Internal.Preferences.SharedPreferencesC19595f;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.p157UI.DataModels.BannerData;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19643c;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19648f;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19663u;
import io.ably.lib.util.AgentHeaderCreator;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.C41405k;
import org.jetbrains.annotations.NotNull;

@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0012\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001:\u0001=B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000e\u0010\fJ\u000f\u0010\u000f\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000f\u0010\fJ\r\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0013\u0010\fJ\u000f\u0010\u0014\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0014\u0010\fJ\u000f\u0010\u0015\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0015\u0010\fJ\u000f\u0010\u0016\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0016\u0010\fJ\u000f\u0010\u0017\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0017\u0010\fJ\u000f\u0010\u0018\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0018\u0010\fJ\u000f\u0010\u0019\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0019\u0010\fJ\u000f\u0010\u001a\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u001a\u0010\fJ\u000f\u0010\u001b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u001b\u0010\fJ\u000f\u0010\u001c\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u001c\u0010\fJ\u000f\u0010\u001d\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u001d\u0010\fJ\u000f\u0010\u001e\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u001e\u0010\fJ\u000f\u0010\u001f\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u001f\u0010\fJ\u000f\u0010 \u001a\u0004\u0018\u00010\n¢\u0006\u0004\b \u0010\fJ\u000f\u0010!\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b!\u0010\fJ\u000f\u0010\"\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\"\u0010\fJ\u0015\u0010&\u001a\u00020%2\u0006\u0010$\u001a\u00020#¢\u0006\u0004\b&\u0010'J\r\u0010(\u001a\u00020%¢\u0006\u0004\b(\u0010)J\r\u0010*\u001a\u00020%¢\u0006\u0004\b*\u0010)J\r\u0010+\u001a\u00020%¢\u0006\u0004\b+\u0010)J\u0015\u0010.\u001a\u00020-2\u0006\u0010,\u001a\u00020\n¢\u0006\u0004\b.\u0010/R\u001a\u00102\u001a\b\u0012\u0004\u0012\u000201008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u001d\u00105\u001a\b\u0012\u0004\u0012\u000201048\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u00109\u001a\u0004\b:\u0010;R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010<¨\u0006>"}, m122960d2 = {"Lcom/onetrust/otpublishers/headless/UI/viewmodel/OTBannerViewModel;", "Landroidx/lifecycle/b;", "Landroid/app/Application;", "application", "Lcom/onetrust/otpublishers/headless/Public/OTPublishersHeadlessSDK;", "otPublishersHeadlessSDK", "Landroid/content/SharedPreferences;", "otSharedPreference", "<init>", "(Landroid/app/Application;Lcom/onetrust/otpublishers/headless/Public/OTPublishersHeadlessSDK;Landroid/content/SharedPreferences;)V", "", "getAcceptButtonBackgroundColor", "()Ljava/lang/String;", "getAcceptButtonTextColor", "getAdditionalDescriptionTextColor", "getAlertNoticeTextColor", "", "getBannerHeightRatio", "()D", "getBannerIABDescriptionText", "getBannerIABDescriptionTextColor", "getBannerIABTitleTextColor", "getBannerLayoutBackgroundColor", "getBannerTitleColor", "getCloseBannerButtonBackgroundColor", "getCloseBannerButtonTextColor", "getCloseBannerColor", "getCloseBannerTextColor", "getPreferenceCenterButtonBackgroundColor", "getPreferenceCenterButtonBorderColor", "getPreferenceCenterButtonTextColor", "getRejectButtonBackgroundColor", "getRejectButtonTextColor", "getSmallBannerTitleColor", "getSmallCloseButtonColor", "", "themeMode", "", "initializeData", "(I)Z", "isBannerLogoVisible", "()Z", "isBannerTopLayoutVisible", "isSmallBannerTopLayoutVisible", "type", "", "onSaveConsent", "(Ljava/lang/String;)V", "Landroidx/lifecycle/j0;", "Lcom/onetrust/otpublishers/headless/UI/DataModels/BannerData;", "_bannerData", "Landroidx/lifecycle/j0;", "Landroidx/lifecycle/e0;", "bannerData", "Landroidx/lifecycle/e0;", "getBannerData", "()Landroidx/lifecycle/e0;", "Lcom/onetrust/otpublishers/headless/Public/OTPublishersHeadlessSDK;", "getOtPublishersHeadlessSDK", "()Lcom/onetrust/otpublishers/headless/Public/OTPublishersHeadlessSDK;", "Landroid/content/SharedPreferences;", "Factory", "OTPublishersHeadlessSDK_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
/* renamed from: com.onetrust.otpublishers.headless.UI.viewmodel.a, reason: from Kotlin metadata */
/* loaded from: classes11.dex */
public final class OTBannerViewModel extends C4078b {

    /* renamed from: d */
    @NotNull
    public final OTPublishersHeadlessSDK f66331d;

    /* renamed from: e */
    @NotNull
    public final SharedPreferences f66332e;

    /* renamed from: f */
    @NotNull
    public final C4103j0<BannerData> f66333f;

    /* renamed from: g */
    @NotNull
    public final AbstractC4088e0<BannerData> f66334g;

    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\f\u001a\u00028\u0000\"\b\b\u0000\u0010\t*\u00020\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\nH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u000e\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0010R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Lcom/onetrust/otpublishers/headless/UI/viewmodel/OTBannerViewModel$Factory;", "Landroidx/lifecycle/g1$c;", "Landroid/app/Application;", "application", "Lcom/onetrust/otpublishers/headless/Public/OTPublishersHeadlessSDK;", "otPublishersHeadlessSDKInstance", "<init>", "(Landroid/app/Application;Lcom/onetrust/otpublishers/headless/Public/OTPublishersHeadlessSDK;)V", "Landroidx/lifecycle/d1;", "T", "Ljava/lang/Class;", "modelClass", "create", "(Ljava/lang/Class;)Landroidx/lifecycle/d1;", "getOTInstance", "(Lcom/onetrust/otpublishers/headless/Public/OTPublishersHeadlessSDK;Landroid/app/Application;)Lcom/onetrust/otpublishers/headless/Public/OTPublishersHeadlessSDK;", "Landroid/app/Application;", "Lcom/onetrust/otpublishers/headless/Public/OTPublishersHeadlessSDK;", "OTPublishersHeadlessSDK_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
    /* renamed from: com.onetrust.otpublishers.headless.UI.viewmodel.a$a */
    public static final class a implements C4095g1.c {

        /* renamed from: b */
        @NotNull
        public final Application f66335b;

        /* renamed from: c */
        public final OTPublishersHeadlessSDK f66336c;

        public a(@NotNull Application application, OTPublishersHeadlessSDK oTPublishersHeadlessSDK) {
            Intrinsics.checkNotNullParameter(application, "application");
            this.f66335b = application;
            this.f66336c = oTPublishersHeadlessSDK;
        }

        @Override // androidx.view.C4095g1.c
        @NotNull
        public <T extends AbstractC4086d1> T create(@NotNull Class<T> modelClass) {
            SharedPreferencesC19595f sharedPreferencesC19595f;
            Intrinsics.checkNotNullParameter(modelClass, "modelClass");
            Application application = this.f66335b;
            boolean z14 = false;
            SharedPreferences sharedPreferences = application.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
            if (C19573z.m55339y(new C19593d(application, "OTT_DEFAULT_USER", false).m55392a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
                z14 = true;
                sharedPreferencesC19595f = new SharedPreferencesC19595f(application, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
            } else {
                sharedPreferencesC19595f = null;
            }
            if (z14) {
                sharedPreferences = sharedPreferencesC19595f;
            }
            Intrinsics.checkNotNullExpressionValue(sharedPreferences, "OTSharedPreference(\n    …      ).sharedPreferences");
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.f66336c;
            Application application2 = this.f66335b;
            if (oTPublishersHeadlessSDK == null) {
                oTPublishersHeadlessSDK = new OTPublishersHeadlessSDK(application2);
            }
            return new OTBannerViewModel(this.f66335b, oTPublishersHeadlessSDK, sharedPreferences);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OTBannerViewModel(@NotNull Application application, @NotNull OTPublishersHeadlessSDK otPublishersHeadlessSDK, @NotNull SharedPreferences otSharedPreference) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(otPublishersHeadlessSDK, "otPublishersHeadlessSDK");
        Intrinsics.checkNotNullParameter(otSharedPreference, "otSharedPreference");
        this.f66331d = otPublishersHeadlessSDK;
        this.f66332e = otSharedPreference;
        C4103j0<BannerData> c4103j0 = new C4103j0<>();
        this.f66333f = c4103j0;
        this.f66334g = c4103j0;
    }

    /* renamed from: o3 */
    public final String m56081o3() {
        C19663u c19663u;
        C19643c c19643c;
        BannerData bannerDataM18665f = this.f66333f.m18665f();
        String str = (bannerDataM18665f == null || (c19663u = bannerDataM18665f.otBannerUIProperty) == null || (c19643c = c19663u.f65361g) == null) ? null : c19643c.f65262c;
        if (str == null || str.length() == 0) {
            str = null;
        }
        if (str != null) {
            return str;
        }
        BannerData bannerDataM18665f2 = this.f66333f.m18665f();
        if (bannerDataM18665f2 != null) {
            return bannerDataM18665f2.textColor;
        }
        return null;
    }

    /* renamed from: p3 */
    public final void m56082p3(@NotNull String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.f66331d.saveConsent(type);
    }

    /* renamed from: q3 */
    public final String m56083q3() {
        String str;
        BannerData bannerDataM18665f = this.f66333f.m18665f();
        if (bannerDataM18665f == null || (str = bannerDataM18665f.bannerDPDDescription) == null) {
            return "";
        }
        BannerData bannerDataM18665f2 = this.f66333f.m18665f();
        String str2 = bannerDataM18665f2 != null ? bannerDataM18665f2.bannerDPDDescription : null;
        if (!Pattern.compile(".*\\<[^>]+>.*", 32).matcher(str2 != null ? str2 : "").matches()) {
            BannerData bannerDataM18665f3 = this.f66333f.m18665f();
            if (bannerDataM18665f3 != null) {
                return bannerDataM18665f3.m55569a(str);
            }
            return null;
        }
        BannerData bannerDataM18665f4 = this.f66333f.m18665f();
        String str3 = bannerDataM18665f4 != null ? bannerDataM18665f4.bannerDPDDescription : null;
        Intrinsics.m123812g(str3);
        String strM130407J = C41405k.m130407J(str3, "\\/", AgentHeaderCreator.AGENT_DIVIDER, false, 4, null);
        if (!C41405k.m130413P(strM130407J, "[", false, 2, null) && !C41405k.m130421z(strM130407J, "]", false, 2, null)) {
            return strM130407J;
        }
        BannerData bannerDataM18665f5 = this.f66333f.m18665f();
        if (bannerDataM18665f5 != null) {
            return bannerDataM18665f5.m55569a(strM130407J);
        }
        return null;
    }

    /* renamed from: r3 */
    public final String m56084r3() {
        C19663u c19663u;
        C19648f c19648f;
        BannerData bannerDataM18665f = this.f66333f.m18665f();
        String strMo55576c = (bannerDataM18665f == null || (c19663u = bannerDataM18665f.otBannerUIProperty) == null || (c19648f = c19663u.f65365k) == null) ? null : c19648f.mo55576c();
        if (strMo55576c == null || strMo55576c.length() == 0) {
            strMo55576c = null;
        }
        if (strMo55576c != null) {
            return strMo55576c;
        }
        BannerData bannerDataM18665f2 = this.f66333f.m18665f();
        if (bannerDataM18665f2 != null) {
            return bannerDataM18665f2.bannerMPButtonTextColor;
        }
        return null;
    }
}
