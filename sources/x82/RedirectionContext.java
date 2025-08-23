package x82;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.universalloginv2.navigation.ULScreensKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.EnumC47821fm;
import md0.d73;
import org.jetbrains.annotations.NotNull;

/* compiled from: RedirectionContext.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u000bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lx82/a;", "", "Lmd0/fm;", "authStepIdentifier", "", "cmsToken", "Lmd0/d73;", ULScreensKt.SCENARIO, "<init>", "(Lmd0/fm;Ljava/lang/String;Lmd0/d73;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/fm;", "()Lmd0/fm;", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/d73;", "()Lmd0/d73;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: x82.a, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class RedirectionContext {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final EnumC47821fm authStepIdentifier;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String cmsToken;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final d73 scenario;

    public RedirectionContext(EnumC47821fm enumC47821fm, String str, d73 d73Var) {
        this.authStepIdentifier = enumC47821fm;
        this.cmsToken = str;
        this.scenario = d73Var;
    }

    /* renamed from: a, reason: from getter */
    public final EnumC47821fm getAuthStepIdentifier() {
        return this.authStepIdentifier;
    }

    /* renamed from: b, reason: from getter */
    public final String getCmsToken() {
        return this.cmsToken;
    }

    /* renamed from: c, reason: from getter */
    public final d73 getScenario() {
        return this.scenario;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RedirectionContext)) {
            return false;
        }
        RedirectionContext redirectionContext = (RedirectionContext) other;
        return this.authStepIdentifier == redirectionContext.authStepIdentifier && Intrinsics.m123810e(this.cmsToken, redirectionContext.cmsToken) && this.scenario == redirectionContext.scenario;
    }

    public int hashCode() {
        EnumC47821fm enumC47821fm = this.authStepIdentifier;
        int iHashCode = (enumC47821fm == null ? 0 : enumC47821fm.hashCode()) * 31;
        String str = this.cmsToken;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        d73 d73Var = this.scenario;
        return iHashCode2 + (d73Var != null ? d73Var.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "RedirectionContext(authStepIdentifier=" + this.authStepIdentifier + ", cmsToken=" + this.cmsToken + ", scenario=" + this.scenario + ")";
    }
}
