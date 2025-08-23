package ke;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.wq0;
import org.jetbrains.annotations.NotNull;

/* compiled from: EgdsThemeProviderConfig.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Lke/l1;", "Lma/m0;", "", "isGradient", "isThemeBase", "Lmd0/wq0;", "themeProviderColor", "<init>", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Lmd0/wq0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/Boolean;", "b", "()Ljava/lang/Boolean;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PhoneLaunchActivity.TAG, "Lmd0/wq0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lmd0/wq0;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ke.l1, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class EgdsThemeProviderConfig implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final Boolean isGradient;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final Boolean isThemeBase;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final wq0 themeProviderColor;

    public EgdsThemeProviderConfig(Boolean bool, Boolean bool2, wq0 wq0Var) {
        this.isGradient = bool;
        this.isThemeBase = bool2;
        this.themeProviderColor = wq0Var;
    }

    /* renamed from: a, reason: from getter */
    public final wq0 getThemeProviderColor() {
        return this.themeProviderColor;
    }

    /* renamed from: b, reason: from getter */
    public final Boolean getIsGradient() {
        return this.isGradient;
    }

    /* renamed from: c, reason: from getter */
    public final Boolean getIsThemeBase() {
        return this.isThemeBase;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EgdsThemeProviderConfig)) {
            return false;
        }
        EgdsThemeProviderConfig egdsThemeProviderConfig = (EgdsThemeProviderConfig) other;
        return Intrinsics.m123810e(this.isGradient, egdsThemeProviderConfig.isGradient) && Intrinsics.m123810e(this.isThemeBase, egdsThemeProviderConfig.isThemeBase) && this.themeProviderColor == egdsThemeProviderConfig.themeProviderColor;
    }

    public int hashCode() {
        Boolean bool = this.isGradient;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.isThemeBase;
        int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        wq0 wq0Var = this.themeProviderColor;
        return iHashCode2 + (wq0Var != null ? wq0Var.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "EgdsThemeProviderConfig(isGradient=" + this.isGradient + ", isThemeBase=" + this.isThemeBase + ", themeProviderColor=" + this.themeProviderColor + ")";
    }
}
