package c02;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import vb3.EnumC77608b;

/* compiled from: GuestRatingBadgeConfig.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u00020\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Lc02/u;", "", "Lmd3/a;", "badgeSecondaryTextStyle", "Lvb3/b;", "guestRatingBadgeSize", "", "shouldGuestRatingBadgeInline", "<init>", "(Lmd3/a;Lvb3/b;Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd3/a;", "()Lmd3/a;", "b", "Lvb3/b;", "()Lvb3/b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Z", "()Z", "discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: c02.u, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class GuestRatingBadgeConfig {

    /* renamed from: d */
    public static final int f38009d = AbstractC52073a.f208120e;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC52073a badgeSecondaryTextStyle;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC77608b guestRatingBadgeSize;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final boolean shouldGuestRatingBadgeInline;

    public GuestRatingBadgeConfig() {
        this(null, null, false, 7, null);
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final AbstractC52073a getBadgeSecondaryTextStyle() {
        return this.badgeSecondaryTextStyle;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final EnumC77608b getGuestRatingBadgeSize() {
        return this.guestRatingBadgeSize;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getShouldGuestRatingBadgeInline() {
        return this.shouldGuestRatingBadgeInline;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GuestRatingBadgeConfig)) {
            return false;
        }
        GuestRatingBadgeConfig guestRatingBadgeConfig = (GuestRatingBadgeConfig) other;
        return Intrinsics.m123810e(this.badgeSecondaryTextStyle, guestRatingBadgeConfig.badgeSecondaryTextStyle) && this.guestRatingBadgeSize == guestRatingBadgeConfig.guestRatingBadgeSize && this.shouldGuestRatingBadgeInline == guestRatingBadgeConfig.shouldGuestRatingBadgeInline;
    }

    public int hashCode() {
        return (((this.badgeSecondaryTextStyle.hashCode() * 31) + this.guestRatingBadgeSize.hashCode()) * 31) + Boolean.hashCode(this.shouldGuestRatingBadgeInline);
    }

    @NotNull
    public String toString() {
        return "GuestRatingBadgeConfig(badgeSecondaryTextStyle=" + this.badgeSecondaryTextStyle + ", guestRatingBadgeSize=" + this.guestRatingBadgeSize + ", shouldGuestRatingBadgeInline=" + this.shouldGuestRatingBadgeInline + ")";
    }

    public GuestRatingBadgeConfig(@NotNull AbstractC52073a badgeSecondaryTextStyle, @NotNull EnumC77608b guestRatingBadgeSize, boolean z14) {
        Intrinsics.checkNotNullParameter(badgeSecondaryTextStyle, "badgeSecondaryTextStyle");
        Intrinsics.checkNotNullParameter(guestRatingBadgeSize, "guestRatingBadgeSize");
        this.badgeSecondaryTextStyle = badgeSecondaryTextStyle;
        this.guestRatingBadgeSize = guestRatingBadgeSize;
        this.shouldGuestRatingBadgeInline = z14;
    }

    public /* synthetic */ GuestRatingBadgeConfig(AbstractC52073a abstractC52073a, EnumC77608b enumC77608b, boolean z14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? new AbstractC52073a.c(EnumC52076d.f208149f, EnumC52075c.f208134e, 0, null, 12, null) : abstractC52073a, (i14 & 2) != 0 ? EnumC77608b.f316457k : enumC77608b, (i14 & 4) != 0 ? false : z14);
    }
}
