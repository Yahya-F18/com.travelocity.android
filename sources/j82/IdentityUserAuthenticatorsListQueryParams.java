package j82;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.ContextInput;
import org.jetbrains.annotations.NotNull;

/* compiled from: IdentityUserAuthenticatorsListQueryParams.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\nR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u0017\u0010\n¨\u0006\u0018"}, m122960d2 = {"Lj82/y;", "", "Lmd0/u40;", "context", "", "email", "phoneNumber", "<init>", "(Lmd0/u40;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: j82.y, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class IdentityUserAuthenticatorsListQueryParams {

    /* renamed from: d */
    public static final int f139190d = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String email;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String phoneNumber;

    public IdentityUserAuthenticatorsListQueryParams(ContextInput contextInput, String str, String str2) {
        this.context = contextInput;
        this.email = str;
        this.phoneNumber = str2;
    }

    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    /* renamed from: b, reason: from getter */
    public final String getEmail() {
        return this.email;
    }

    /* renamed from: c, reason: from getter */
    public final String getPhoneNumber() {
        return this.phoneNumber;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IdentityUserAuthenticatorsListQueryParams)) {
            return false;
        }
        IdentityUserAuthenticatorsListQueryParams identityUserAuthenticatorsListQueryParams = (IdentityUserAuthenticatorsListQueryParams) other;
        return Intrinsics.m123810e(this.context, identityUserAuthenticatorsListQueryParams.context) && Intrinsics.m123810e(this.email, identityUserAuthenticatorsListQueryParams.email) && Intrinsics.m123810e(this.phoneNumber, identityUserAuthenticatorsListQueryParams.phoneNumber);
    }

    public int hashCode() {
        ContextInput contextInput = this.context;
        int iHashCode = (contextInput == null ? 0 : contextInput.hashCode()) * 31;
        String str = this.email;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.phoneNumber;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "IdentityUserAuthenticatorsListQueryParams(context=" + this.context + ", email=" + this.email + ", phoneNumber=" + this.phoneNumber + ")";
    }
}
