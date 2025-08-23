package qw1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProfileCompletenessState.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lqw1/t;", "", "Lqw1/x;", "prompt", "Lqw1/l;", "errorBanner", "<init>", "(Lqw1/x;Lqw1/l;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lqw1/x;", "b", "()Lqw1/x;", "Lqw1/l;", "()Lqw1/l;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: qw1.t, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class ProfileCompletenessState {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final AbstractC63277x prompt;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final ProfileCompletenessErrorBanner errorBanner;

    public ProfileCompletenessState(AbstractC63277x abstractC63277x, ProfileCompletenessErrorBanner profileCompletenessErrorBanner) {
        this.prompt = abstractC63277x;
        this.errorBanner = profileCompletenessErrorBanner;
    }

    /* renamed from: a, reason: from getter */
    public final ProfileCompletenessErrorBanner getErrorBanner() {
        return this.errorBanner;
    }

    /* renamed from: b, reason: from getter */
    public final AbstractC63277x getPrompt() {
        return this.prompt;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProfileCompletenessState)) {
            return false;
        }
        ProfileCompletenessState profileCompletenessState = (ProfileCompletenessState) other;
        return Intrinsics.m123810e(this.prompt, profileCompletenessState.prompt) && Intrinsics.m123810e(this.errorBanner, profileCompletenessState.errorBanner);
    }

    public int hashCode() {
        AbstractC63277x abstractC63277x = this.prompt;
        int iHashCode = (abstractC63277x == null ? 0 : abstractC63277x.hashCode()) * 31;
        ProfileCompletenessErrorBanner profileCompletenessErrorBanner = this.errorBanner;
        return iHashCode + (profileCompletenessErrorBanner != null ? profileCompletenessErrorBanner.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ProfileCompletenessState(prompt=" + this.prompt + ", errorBanner=" + this.errorBanner + ")";
    }
}
