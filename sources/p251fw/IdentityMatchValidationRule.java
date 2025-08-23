package p251fw;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.uj1;
import org.jetbrains.annotations.NotNull;

/* compiled from: IdentityMatchValidationRule.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0017\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Lfw/g4;", "Lma/m0;", "", "matchString", GrowthMobileProviderImpl.MESSAGE, "Lmd0/uj1;", "theme", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lmd0/uj1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", "b", PhoneLaunchActivity.TAG, "Lmd0/uj1;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lmd0/uj1;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fw.g4, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class IdentityMatchValidationRule implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String matchString;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String message;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final uj1 theme;

    public IdentityMatchValidationRule(@NotNull String matchString, @NotNull String message, @NotNull uj1 theme) {
        Intrinsics.checkNotNullParameter(matchString, "matchString");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(theme, "theme");
        this.matchString = matchString;
        this.message = message;
        this.theme = theme;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getMatchString() {
        return this.matchString;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final uj1 getTheme() {
        return this.theme;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IdentityMatchValidationRule)) {
            return false;
        }
        IdentityMatchValidationRule identityMatchValidationRule = (IdentityMatchValidationRule) other;
        return Intrinsics.m123810e(this.matchString, identityMatchValidationRule.matchString) && Intrinsics.m123810e(this.message, identityMatchValidationRule.message) && this.theme == identityMatchValidationRule.theme;
    }

    public int hashCode() {
        return (((this.matchString.hashCode() * 31) + this.message.hashCode()) * 31) + this.theme.hashCode();
    }

    @NotNull
    public String toString() {
        return "IdentityMatchValidationRule(matchString=" + this.matchString + ", message=" + this.message + ", theme=" + this.theme + ")";
    }
}
