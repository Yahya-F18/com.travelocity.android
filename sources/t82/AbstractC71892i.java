package t82;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import io.ably.lib.realtime.Presence;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SocialData.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, m122960d2 = {"Lt82/i;", "", "<init>", "()V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", "Lt82/i$a;", "Lt82/i$b;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: t82.i */
/* loaded from: classes19.dex */
public abstract class AbstractC71892i {

    /* compiled from: SocialData.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u0012"}, m122960d2 = {"Lt82/i$a;", "Lt82/i;", "", Presence.GET_CLIENTID, "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: t82.i$a, reason: from toString */
    public static final /* data */ class GoogleConfig extends AbstractC71892i {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String clientId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GoogleConfig(@NotNull String clientId) {
            super(null);
            Intrinsics.checkNotNullParameter(clientId, "clientId");
            this.clientId = clientId;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getClientId() {
            return this.clientId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof GoogleConfig) && Intrinsics.m123810e(this.clientId, ((GoogleConfig) other).clientId);
        }

        public int hashCode() {
            return this.clientId.hashCode();
        }

        @NotNull
        public String toString() {
            return "GoogleConfig(clientId=" + this.clientId + ")";
        }
    }

    /* compiled from: SocialData.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0015\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0012\u0010\t¨\u0006\u0016"}, m122960d2 = {"Lt82/i$b;", "Lt82/i;", "", "naverClientId", "naverIdpId", "baseEndpointURL", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: t82.i$b, reason: from toString */
    public static final /* data */ class NaverConfig extends AbstractC71892i {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String naverClientId;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String naverIdpId;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String baseEndpointURL;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NaverConfig(@NotNull String naverClientId, @NotNull String naverIdpId, @NotNull String baseEndpointURL) {
            super(null);
            Intrinsics.checkNotNullParameter(naverClientId, "naverClientId");
            Intrinsics.checkNotNullParameter(naverIdpId, "naverIdpId");
            Intrinsics.checkNotNullParameter(baseEndpointURL, "baseEndpointURL");
            this.naverClientId = naverClientId;
            this.naverIdpId = naverIdpId;
            this.baseEndpointURL = baseEndpointURL;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getBaseEndpointURL() {
            return this.baseEndpointURL;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getNaverClientId() {
            return this.naverClientId;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getNaverIdpId() {
            return this.naverIdpId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NaverConfig)) {
                return false;
            }
            NaverConfig naverConfig = (NaverConfig) other;
            return Intrinsics.m123810e(this.naverClientId, naverConfig.naverClientId) && Intrinsics.m123810e(this.naverIdpId, naverConfig.naverIdpId) && Intrinsics.m123810e(this.baseEndpointURL, naverConfig.baseEndpointURL);
        }

        public int hashCode() {
            return (((this.naverClientId.hashCode() * 31) + this.naverIdpId.hashCode()) * 31) + this.baseEndpointURL.hashCode();
        }

        @NotNull
        public String toString() {
            return "NaverConfig(naverClientId=" + this.naverClientId + ", naverIdpId=" + this.naverIdpId + ", baseEndpointURL=" + this.baseEndpointURL + ")";
        }
    }

    public /* synthetic */ AbstractC71892i(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public AbstractC71892i() {
    }
}
