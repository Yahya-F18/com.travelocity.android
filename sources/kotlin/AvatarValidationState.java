package kotlin;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p222ey.UIBannerFragment;

/* compiled from: TravelerProfileAvatarFormData.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ:\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0015\u001a\u0004\b\u0016\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0015\u001a\u0004\b\u001b\u0010\u000eR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, m122960d2 = {"Lpw1/e1;", "", "", "errorMessage", "", "isShowErrorBanner", "errorIconToken", "Ley/n;", "uiBannerFragment", "<init>", "(Ljava/lang/String;ZLjava/lang/String;Ley/n;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;ZLjava/lang/String;Ley/n;)Lpw1/e1;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "d", "b", "Z", "e", "()Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ley/n;", "getUiBannerFragment", "()Ley/n;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: pw1.e1, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class AvatarValidationState {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String errorMessage;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final boolean isShowErrorBanner;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String errorIconToken;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final UIBannerFragment uiBannerFragment;

    public AvatarValidationState() {
        this(null, false, null, null, 15, null);
    }

    /* renamed from: b */
    public static /* synthetic */ AvatarValidationState m191216b(AvatarValidationState avatarValidationState, String str, boolean z14, String str2, UIBannerFragment uIBannerFragment, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = avatarValidationState.errorMessage;
        }
        if ((i14 & 2) != 0) {
            z14 = avatarValidationState.isShowErrorBanner;
        }
        if ((i14 & 4) != 0) {
            str2 = avatarValidationState.errorIconToken;
        }
        if ((i14 & 8) != 0) {
            uIBannerFragment = avatarValidationState.uiBannerFragment;
        }
        return avatarValidationState.m191217a(str, z14, str2, uIBannerFragment);
    }

    @NotNull
    /* renamed from: a */
    public final AvatarValidationState m191217a(@NotNull String errorMessage, boolean isShowErrorBanner, @NotNull String errorIconToken, UIBannerFragment uiBannerFragment) {
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        Intrinsics.checkNotNullParameter(errorIconToken, "errorIconToken");
        return new AvatarValidationState(errorMessage, isShowErrorBanner, errorIconToken, uiBannerFragment);
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getErrorIconToken() {
        return this.errorIconToken;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    /* renamed from: e, reason: from getter */
    public final boolean getIsShowErrorBanner() {
        return this.isShowErrorBanner;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AvatarValidationState)) {
            return false;
        }
        AvatarValidationState avatarValidationState = (AvatarValidationState) other;
        return Intrinsics.m123810e(this.errorMessage, avatarValidationState.errorMessage) && this.isShowErrorBanner == avatarValidationState.isShowErrorBanner && Intrinsics.m123810e(this.errorIconToken, avatarValidationState.errorIconToken) && Intrinsics.m123810e(this.uiBannerFragment, avatarValidationState.uiBannerFragment);
    }

    public int hashCode() {
        int iHashCode = ((((this.errorMessage.hashCode() * 31) + Boolean.hashCode(this.isShowErrorBanner)) * 31) + this.errorIconToken.hashCode()) * 31;
        UIBannerFragment uIBannerFragment = this.uiBannerFragment;
        return iHashCode + (uIBannerFragment == null ? 0 : uIBannerFragment.hashCode());
    }

    @NotNull
    public String toString() {
        return "AvatarValidationState(errorMessage=" + this.errorMessage + ", isShowErrorBanner=" + this.isShowErrorBanner + ", errorIconToken=" + this.errorIconToken + ", uiBannerFragment=" + this.uiBannerFragment + ")";
    }

    public AvatarValidationState(@NotNull String errorMessage, boolean z14, @NotNull String errorIconToken, UIBannerFragment uIBannerFragment) {
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        Intrinsics.checkNotNullParameter(errorIconToken, "errorIconToken");
        this.errorMessage = errorMessage;
        this.isShowErrorBanner = z14;
        this.errorIconToken = errorIconToken;
        this.uiBannerFragment = uIBannerFragment;
    }

    public /* synthetic */ AvatarValidationState(String str, boolean z14, String str2, UIBannerFragment uIBannerFragment, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? "" : str, (i14 & 2) != 0 ? false : z14, (i14 & 4) != 0 ? "" : str2, (i14 & 8) != 0 ? null : uIBannerFragment);
    }
}
