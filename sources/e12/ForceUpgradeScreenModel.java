package e12;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ForceUpgradeScreenModel.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u0005¢\u0006\u0004\b\u000b\u0010\fJL\u0010\r\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u0017\u001a\u0004\b\u0018\u0010\u0012R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0017\u001a\u0004\b\u001a\u0010\u0012R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u0010R\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001c\u001a\u0004\b\u001b\u0010\u0010R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001e\u0010 R\u0017\u0010\n\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001c\u001a\u0004\b!\u0010\u0010¨\u0006\""}, m122960d2 = {"Le12/b;", "", "", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "brandMark", "", "header", "body", "Le12/a;", "buttonAppUpgrade", "onShowScreenAnalytics", "<init>", "(IILjava/lang/String;Ljava/lang/String;Le12/a;Ljava/lang/String;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(IILjava/lang/String;Ljava/lang/String;Le12/a;Ljava/lang/String;)Le12/b;", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "g", "b", "d", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/String;", PhoneLaunchActivity.TAG, "e", "Le12/a;", "()Le12/a;", "h", "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: e12.b, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class ForceUpgradeScreenModel {

    /* renamed from: g */
    public static final int f83586g = 0;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final int image;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final int brandMark;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String header;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String body;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final AppUpgradeButton buttonAppUpgrade;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String onShowScreenAnalytics;

    public ForceUpgradeScreenModel(int i14, int i15, @NotNull String header, @NotNull String body, @NotNull AppUpgradeButton buttonAppUpgrade, @NotNull String onShowScreenAnalytics) {
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.checkNotNullParameter(buttonAppUpgrade, "buttonAppUpgrade");
        Intrinsics.checkNotNullParameter(onShowScreenAnalytics, "onShowScreenAnalytics");
        this.image = i14;
        this.brandMark = i15;
        this.header = header;
        this.body = body;
        this.buttonAppUpgrade = buttonAppUpgrade;
        this.onShowScreenAnalytics = onShowScreenAnalytics;
    }

    /* renamed from: b */
    public static /* synthetic */ ForceUpgradeScreenModel m70092b(ForceUpgradeScreenModel forceUpgradeScreenModel, int i14, int i15, String str, String str2, AppUpgradeButton appUpgradeButton, String str3, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            i14 = forceUpgradeScreenModel.image;
        }
        if ((i16 & 2) != 0) {
            i15 = forceUpgradeScreenModel.brandMark;
        }
        if ((i16 & 4) != 0) {
            str = forceUpgradeScreenModel.header;
        }
        if ((i16 & 8) != 0) {
            str2 = forceUpgradeScreenModel.body;
        }
        if ((i16 & 16) != 0) {
            appUpgradeButton = forceUpgradeScreenModel.buttonAppUpgrade;
        }
        if ((i16 & 32) != 0) {
            str3 = forceUpgradeScreenModel.onShowScreenAnalytics;
        }
        AppUpgradeButton appUpgradeButton2 = appUpgradeButton;
        String str4 = str3;
        return forceUpgradeScreenModel.m70093a(i14, i15, str, str2, appUpgradeButton2, str4);
    }

    @NotNull
    /* renamed from: a */
    public final ForceUpgradeScreenModel m70093a(int image, int brandMark, @NotNull String header, @NotNull String body, @NotNull AppUpgradeButton buttonAppUpgrade, @NotNull String onShowScreenAnalytics) {
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.checkNotNullParameter(buttonAppUpgrade, "buttonAppUpgrade");
        Intrinsics.checkNotNullParameter(onShowScreenAnalytics, "onShowScreenAnalytics");
        return new ForceUpgradeScreenModel(image, brandMark, header, body, buttonAppUpgrade, onShowScreenAnalytics);
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getBody() {
        return this.body;
    }

    /* renamed from: d, reason: from getter */
    public final int getBrandMark() {
        return this.brandMark;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final AppUpgradeButton getButtonAppUpgrade() {
        return this.buttonAppUpgrade;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ForceUpgradeScreenModel)) {
            return false;
        }
        ForceUpgradeScreenModel forceUpgradeScreenModel = (ForceUpgradeScreenModel) other;
        return this.image == forceUpgradeScreenModel.image && this.brandMark == forceUpgradeScreenModel.brandMark && Intrinsics.m123810e(this.header, forceUpgradeScreenModel.header) && Intrinsics.m123810e(this.body, forceUpgradeScreenModel.body) && Intrinsics.m123810e(this.buttonAppUpgrade, forceUpgradeScreenModel.buttonAppUpgrade) && Intrinsics.m123810e(this.onShowScreenAnalytics, forceUpgradeScreenModel.onShowScreenAnalytics);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final String getHeader() {
        return this.header;
    }

    /* renamed from: g, reason: from getter */
    public final int getImage() {
        return this.image;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final String getOnShowScreenAnalytics() {
        return this.onShowScreenAnalytics;
    }

    public int hashCode() {
        return (((((((((Integer.hashCode(this.image) * 31) + Integer.hashCode(this.brandMark)) * 31) + this.header.hashCode()) * 31) + this.body.hashCode()) * 31) + this.buttonAppUpgrade.hashCode()) * 31) + this.onShowScreenAnalytics.hashCode();
    }

    @NotNull
    public String toString() {
        return "ForceUpgradeScreenModel(image=" + this.image + ", brandMark=" + this.brandMark + ", header=" + this.header + ", body=" + this.body + ", buttonAppUpgrade=" + this.buttonAppUpgrade + ", onShowScreenAnalytics=" + this.onShowScreenAnalytics + ")";
    }
}
