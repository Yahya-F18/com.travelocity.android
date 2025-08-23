package md0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SocialConnectionsManageConnectionRequestInput.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\t¨\u0006\u0016"}, m122960d2 = {"Lmd0/si3;", "", "Lmd0/ti3;", "type", "", "userToken", "<init>", "(Lmd0/ti3;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/ti3;", "()Lmd0/ti3;", "b", "Ljava/lang/String;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.si3, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class SocialConnectionsManageConnectionRequestInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ti3 type;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String userToken;

    public SocialConnectionsManageConnectionRequestInput(@NotNull ti3 type, @NotNull String userToken) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(userToken, "userToken");
        this.type = type;
        this.userToken = userToken;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ti3 getType() {
        return this.type;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getUserToken() {
        return this.userToken;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SocialConnectionsManageConnectionRequestInput)) {
            return false;
        }
        SocialConnectionsManageConnectionRequestInput socialConnectionsManageConnectionRequestInput = (SocialConnectionsManageConnectionRequestInput) other;
        return this.type == socialConnectionsManageConnectionRequestInput.type && Intrinsics.m123810e(this.userToken, socialConnectionsManageConnectionRequestInput.userToken);
    }

    public int hashCode() {
        return (this.type.hashCode() * 31) + this.userToken.hashCode();
    }

    @NotNull
    public String toString() {
        return "SocialConnectionsManageConnectionRequestInput(type=" + this.type + ", userToken=" + this.userToken + ")";
    }
}
