package kotlin;

import android.net.Uri;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TravelerProfileAvatarFormData.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0013\u0010\u000bR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0018\u001a\u0004\b\u0019\u0010\u000bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0018\u001a\u0004\b\u0017\u0010\u000b¨\u0006\u001a"}, m122960d2 = {"Lpw1/i2;", "", "Landroid/net/Uri;", "uri", "", "category", "uploadUrl", "md5Hash", "<init>", "(Landroid/net/Uri;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroid/net/Uri;", "d", "()Landroid/net/Uri;", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: pw1.i2, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class ImageConfiguration {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final Uri uri;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String category;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String uploadUrl;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String md5Hash;

    public ImageConfiguration(@NotNull Uri uri, @NotNull String category, @NotNull String uploadUrl, String str) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(uploadUrl, "uploadUrl");
        this.uri = uri;
        this.category = category;
        this.uploadUrl = uploadUrl;
        this.md5Hash = str;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getCategory() {
        return this.category;
    }

    /* renamed from: b, reason: from getter */
    public final String getMd5Hash() {
        return this.md5Hash;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getUploadUrl() {
        return this.uploadUrl;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final Uri getUri() {
        return this.uri;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ImageConfiguration)) {
            return false;
        }
        ImageConfiguration imageConfiguration = (ImageConfiguration) other;
        return Intrinsics.m123810e(this.uri, imageConfiguration.uri) && Intrinsics.m123810e(this.category, imageConfiguration.category) && Intrinsics.m123810e(this.uploadUrl, imageConfiguration.uploadUrl) && Intrinsics.m123810e(this.md5Hash, imageConfiguration.md5Hash);
    }

    public int hashCode() {
        int iHashCode = ((((this.uri.hashCode() * 31) + this.category.hashCode()) * 31) + this.uploadUrl.hashCode()) * 31;
        String str = this.md5Hash;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "ImageConfiguration(uri=" + this.uri + ", category=" + this.category + ", uploadUrl=" + this.uploadUrl + ", md5Hash=" + this.md5Hash + ")";
    }
}
