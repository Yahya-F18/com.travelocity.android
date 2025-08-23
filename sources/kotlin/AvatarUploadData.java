package kotlin;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p222ey.UniversalProfileAvatarUploadConfirmationComponentFragment;
import p222ey.UniversalProfileButtonFragment;
import p222ey.UniversalProfileHeadingFragment;
import p222ey.UniversalProfileNavigationBarFragment;

/* compiled from: TravelerProfileAvatarFormData.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0015\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0016\u001a\u00020\b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001f\u0010!R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\"\u001a\u0004\b#\u0010$R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0006¢\u0006\f\n\u0004\b#\u0010%\u001a\u0004\b\u0018\u0010&¨\u0006'"}, m122960d2 = {"Lpw1/d1;", "", "Ley/m1;", "confirmButton", "Ley/a4;", "navigationBar", "Ley/t3;", "heading", "", "isConfirmAvatarUploadSuccessful", "", "Ley/g1$a;", "analytics", "<init>", "(Ley/m1;Ley/a4;Ley/t3;ZLjava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ley/m1;", "b", "()Ley/m1;", "Ley/a4;", "d", "()Ley/a4;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ley/t3;", "()Ley/t3;", "Z", "e", "()Z", "Ljava/util/List;", "()Ljava/util/List;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: pw1.d1, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class AvatarUploadData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final UniversalProfileButtonFragment confirmButton;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final UniversalProfileNavigationBarFragment navigationBar;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final UniversalProfileHeadingFragment heading;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final boolean isConfirmAvatarUploadSuccessful;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<UniversalProfileAvatarUploadConfirmationComponentFragment.Analytic> analytics;

    public AvatarUploadData(@NotNull UniversalProfileButtonFragment confirmButton, @NotNull UniversalProfileNavigationBarFragment navigationBar, @NotNull UniversalProfileHeadingFragment heading, boolean z14, @NotNull List<UniversalProfileAvatarUploadConfirmationComponentFragment.Analytic> analytics) {
        Intrinsics.checkNotNullParameter(confirmButton, "confirmButton");
        Intrinsics.checkNotNullParameter(navigationBar, "navigationBar");
        Intrinsics.checkNotNullParameter(heading, "heading");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        this.confirmButton = confirmButton;
        this.navigationBar = navigationBar;
        this.heading = heading;
        this.isConfirmAvatarUploadSuccessful = z14;
        this.analytics = analytics;
    }

    @NotNull
    /* renamed from: a */
    public final List<UniversalProfileAvatarUploadConfirmationComponentFragment.Analytic> m191210a() {
        return this.analytics;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final UniversalProfileButtonFragment getConfirmButton() {
        return this.confirmButton;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final UniversalProfileHeadingFragment getHeading() {
        return this.heading;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final UniversalProfileNavigationBarFragment getNavigationBar() {
        return this.navigationBar;
    }

    /* renamed from: e, reason: from getter */
    public final boolean getIsConfirmAvatarUploadSuccessful() {
        return this.isConfirmAvatarUploadSuccessful;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AvatarUploadData)) {
            return false;
        }
        AvatarUploadData avatarUploadData = (AvatarUploadData) other;
        return Intrinsics.m123810e(this.confirmButton, avatarUploadData.confirmButton) && Intrinsics.m123810e(this.navigationBar, avatarUploadData.navigationBar) && Intrinsics.m123810e(this.heading, avatarUploadData.heading) && this.isConfirmAvatarUploadSuccessful == avatarUploadData.isConfirmAvatarUploadSuccessful && Intrinsics.m123810e(this.analytics, avatarUploadData.analytics);
    }

    public int hashCode() {
        return (((((((this.confirmButton.hashCode() * 31) + this.navigationBar.hashCode()) * 31) + this.heading.hashCode()) * 31) + Boolean.hashCode(this.isConfirmAvatarUploadSuccessful)) * 31) + this.analytics.hashCode();
    }

    @NotNull
    public String toString() {
        return "AvatarUploadData(confirmButton=" + this.confirmButton + ", navigationBar=" + this.navigationBar + ", heading=" + this.heading + ", isConfirmAvatarUploadSuccessful=" + this.isConfirmAvatarUploadSuccessful + ", analytics=" + this.analytics + ")";
    }
}
