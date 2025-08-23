package t03;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ULSocialLoginCredentials.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\tR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0014\u0010\t¨\u0006\u0015"}, m122960d2 = {"Lt03/u;", "", "", "googleClientId", "naverClientId", "naverIdpId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: t03.u, reason: from toString */
/* loaded from: classes3.dex */
public final /* data */ class ULSocialLoginCredentials {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String googleClientId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String naverClientId;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String naverIdpId;

    public ULSocialLoginCredentials(String str, String str2, String str3) {
        this.googleClientId = str;
        this.naverClientId = str2;
        this.naverIdpId = str3;
    }

    /* renamed from: a, reason: from getter */
    public final String getGoogleClientId() {
        return this.googleClientId;
    }

    /* renamed from: b, reason: from getter */
    public final String getNaverClientId() {
        return this.naverClientId;
    }

    /* renamed from: c, reason: from getter */
    public final String getNaverIdpId() {
        return this.naverIdpId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ULSocialLoginCredentials)) {
            return false;
        }
        ULSocialLoginCredentials uLSocialLoginCredentials = (ULSocialLoginCredentials) other;
        return Intrinsics.m123810e(this.googleClientId, uLSocialLoginCredentials.googleClientId) && Intrinsics.m123810e(this.naverClientId, uLSocialLoginCredentials.naverClientId) && Intrinsics.m123810e(this.naverIdpId, uLSocialLoginCredentials.naverIdpId);
    }

    public int hashCode() {
        String str = this.googleClientId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.naverClientId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.naverIdpId;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ULSocialLoginCredentials(googleClientId=" + this.googleClientId + ", naverClientId=" + this.naverClientId + ", naverIdpId=" + this.naverIdpId + ")";
    }
}
