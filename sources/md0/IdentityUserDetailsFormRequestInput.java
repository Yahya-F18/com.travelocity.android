package md0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.universalloginv2.navigation.ULScreensKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: IdentityUserDetailsFormRequestInput.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B=\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001f\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u001f\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0016\u0010\u0015R\u001f\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0017\u0010\u0015¨\u0006\u0018"}, m122960d2 = {"Lmd0/dm1;", "", "Lma/w0;", "", "cmsToken", "flowVariant", "Lmd0/d73;", ULScreensKt.SCENARIO, "<init>", "(Lma/w0;Lma/w0;Lma/w0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lma/w0;", "()Lma/w0;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.dm1, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class IdentityUserDetailsFormRequestInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> cmsToken;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> flowVariant;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<d73> scenario;

    public IdentityUserDetailsFormRequestInput() {
        this(null, null, null, 7, null);
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<String> m148914a() {
        return this.cmsToken;
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<String> m148915b() {
        return this.flowVariant;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<d73> m148916c() {
        return this.scenario;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IdentityUserDetailsFormRequestInput)) {
            return false;
        }
        IdentityUserDetailsFormRequestInput identityUserDetailsFormRequestInput = (IdentityUserDetailsFormRequestInput) other;
        return Intrinsics.m123810e(this.cmsToken, identityUserDetailsFormRequestInput.cmsToken) && Intrinsics.m123810e(this.flowVariant, identityUserDetailsFormRequestInput.flowVariant) && Intrinsics.m123810e(this.scenario, identityUserDetailsFormRequestInput.scenario);
    }

    public int hashCode() {
        return (((this.cmsToken.hashCode() * 31) + this.flowVariant.hashCode()) * 31) + this.scenario.hashCode();
    }

    @NotNull
    public String toString() {
        return "IdentityUserDetailsFormRequestInput(cmsToken=" + this.cmsToken + ", flowVariant=" + this.flowVariant + ", scenario=" + this.scenario + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public IdentityUserDetailsFormRequestInput(@NotNull AbstractC46506w0<String> cmsToken, @NotNull AbstractC46506w0<String> flowVariant, @NotNull AbstractC46506w0<? extends d73> scenario) {
        Intrinsics.checkNotNullParameter(cmsToken, "cmsToken");
        Intrinsics.checkNotNullParameter(flowVariant, "flowVariant");
        Intrinsics.checkNotNullParameter(scenario, "scenario");
        this.cmsToken = cmsToken;
        this.flowVariant = flowVariant;
        this.scenario = scenario;
    }

    public /* synthetic */ IdentityUserDetailsFormRequestInput(AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, (i14 & 2) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w02, (i14 & 4) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w03);
    }
}
