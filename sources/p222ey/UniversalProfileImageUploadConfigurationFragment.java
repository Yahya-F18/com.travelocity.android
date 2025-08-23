package p222ey;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.hw4;
import org.jetbrains.annotations.NotNull;

/* compiled from: UniversalProfileImageUploadConfigurationFragment.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0014\u001a\u0004\b\u001b\u0010\n¨\u0006\u001c"}, m122960d2 = {"Ley/y3;", "Lma/m0;", "", "__typename", "Lmd0/hw4;", "category", "uploadUrl", "<init>", "(Ljava/lang/String;Lmd0/hw4;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", "Lmd0/hw4;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lmd0/hw4;", PhoneLaunchActivity.TAG, "b", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ey.y3, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class UniversalProfileImageUploadConfigurationFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final hw4 category;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String uploadUrl;

    public UniversalProfileImageUploadConfigurationFragment(@NotNull String __typename, @NotNull hw4 category, @NotNull String uploadUrl) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(uploadUrl, "uploadUrl");
        this.__typename = __typename;
        this.category = category;
        this.uploadUrl = uploadUrl;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final hw4 getCategory() {
        return this.category;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getUploadUrl() {
        return this.uploadUrl;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UniversalProfileImageUploadConfigurationFragment)) {
            return false;
        }
        UniversalProfileImageUploadConfigurationFragment universalProfileImageUploadConfigurationFragment = (UniversalProfileImageUploadConfigurationFragment) other;
        return Intrinsics.m123810e(this.__typename, universalProfileImageUploadConfigurationFragment.__typename) && this.category == universalProfileImageUploadConfigurationFragment.category && Intrinsics.m123810e(this.uploadUrl, universalProfileImageUploadConfigurationFragment.uploadUrl);
    }

    public int hashCode() {
        return (((this.__typename.hashCode() * 31) + this.category.hashCode()) * 31) + this.uploadUrl.hashCode();
    }

    @NotNull
    public String toString() {
        return "UniversalProfileImageUploadConfigurationFragment(__typename=" + this.__typename + ", category=" + this.category + ", uploadUrl=" + this.uploadUrl + ")";
    }
}
