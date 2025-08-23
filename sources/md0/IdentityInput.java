package md0;

import com.expedia.analytics.legacy.carnival.model.CarnivalConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: IdentityInput.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001BE\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0002\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u001f\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\fR\u001f\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u0019\u0010\u0016R\u001f\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u001a\u0010\u0016¨\u0006\u001b"}, m122960d2 = {"Lmd0/ck1;", "", "Lma/w0;", "Lmd0/mm;", "authState", "", CarnivalConstants.APP_OPEN_LAUNCH_RELAUNCH_DUAID, "expUserId", "tuid", "<init>", "(Lma/w0;Ljava/lang/String;Lma/w0;Lma/w0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lma/w0;", "()Lma/w0;", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.ck1, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class IdentityInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<EnumC49272mm> authState;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String duaid;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> expUserId;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> tuid;

    /* JADX WARN: Multi-variable type inference failed */
    public IdentityInput(@NotNull AbstractC46506w0<? extends EnumC49272mm> authState, @NotNull String duaid, @NotNull AbstractC46506w0<String> expUserId, @NotNull AbstractC46506w0<String> tuid) {
        Intrinsics.checkNotNullParameter(authState, "authState");
        Intrinsics.checkNotNullParameter(duaid, "duaid");
        Intrinsics.checkNotNullParameter(expUserId, "expUserId");
        Intrinsics.checkNotNullParameter(tuid, "tuid");
        this.authState = authState;
        this.duaid = duaid;
        this.expUserId = expUserId;
        this.tuid = tuid;
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<EnumC49272mm> m148362a() {
        return this.authState;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getDuaid() {
        return this.duaid;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<String> m148364c() {
        return this.expUserId;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC46506w0<String> m148365d() {
        return this.tuid;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IdentityInput)) {
            return false;
        }
        IdentityInput identityInput = (IdentityInput) other;
        return Intrinsics.m123810e(this.authState, identityInput.authState) && Intrinsics.m123810e(this.duaid, identityInput.duaid) && Intrinsics.m123810e(this.expUserId, identityInput.expUserId) && Intrinsics.m123810e(this.tuid, identityInput.tuid);
    }

    public int hashCode() {
        return (((((this.authState.hashCode() * 31) + this.duaid.hashCode()) * 31) + this.expUserId.hashCode()) * 31) + this.tuid.hashCode();
    }

    @NotNull
    public String toString() {
        return "IdentityInput(authState=" + this.authState + ", duaid=" + this.duaid + ", expUserId=" + this.expUserId + ", tuid=" + this.tuid + ")";
    }
}
