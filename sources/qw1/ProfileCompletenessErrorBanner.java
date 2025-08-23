package qw1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ke.UiBanner;
import kotlin.C76888c1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProfileCompletenessState.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ*\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lqw1/l;", "", "Lke/h3;", "banner", "Lv/c1;", "", "visibleState", "<init>", "(Lke/h3;Lv/c1;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lke/h3;Lv/c1;)Lqw1/l;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Lke/h3;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lke/h3;", "b", "Lv/c1;", "d", "()Lv/c1;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: qw1.l, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class ProfileCompletenessErrorBanner {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final UiBanner banner;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final C76888c1<Boolean> visibleState;

    public ProfileCompletenessErrorBanner(@NotNull UiBanner banner, @NotNull C76888c1<Boolean> visibleState) {
        Intrinsics.checkNotNullParameter(banner, "banner");
        Intrinsics.checkNotNullParameter(visibleState, "visibleState");
        this.banner = banner;
        this.visibleState = visibleState;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public static /* synthetic */ ProfileCompletenessErrorBanner m196712b(ProfileCompletenessErrorBanner profileCompletenessErrorBanner, UiBanner uiBanner, C76888c1 c76888c1, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            uiBanner = profileCompletenessErrorBanner.banner;
        }
        if ((i14 & 2) != 0) {
            c76888c1 = profileCompletenessErrorBanner.visibleState;
        }
        return profileCompletenessErrorBanner.m196713a(uiBanner, c76888c1);
    }

    @NotNull
    /* renamed from: a */
    public final ProfileCompletenessErrorBanner m196713a(@NotNull UiBanner banner, @NotNull C76888c1<Boolean> visibleState) {
        Intrinsics.checkNotNullParameter(banner, "banner");
        Intrinsics.checkNotNullParameter(visibleState, "visibleState");
        return new ProfileCompletenessErrorBanner(banner, visibleState);
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final UiBanner getBanner() {
        return this.banner;
    }

    @NotNull
    /* renamed from: d */
    public final C76888c1<Boolean> m196715d() {
        return this.visibleState;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProfileCompletenessErrorBanner)) {
            return false;
        }
        ProfileCompletenessErrorBanner profileCompletenessErrorBanner = (ProfileCompletenessErrorBanner) other;
        return Intrinsics.m123810e(this.banner, profileCompletenessErrorBanner.banner) && Intrinsics.m123810e(this.visibleState, profileCompletenessErrorBanner.visibleState);
    }

    public int hashCode() {
        return (this.banner.hashCode() * 31) + this.visibleState.hashCode();
    }

    @NotNull
    public String toString() {
        return "ProfileCompletenessErrorBanner(banner=" + this.banner + ", visibleState=" + this.visibleState + ")";
    }
}
