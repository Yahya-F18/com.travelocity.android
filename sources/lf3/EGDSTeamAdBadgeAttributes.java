package lf3;

import androidx.compose.p019ui.Modifier;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSTeamOverlayContentAttributes.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u000eR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u0018\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0019\u001a\u0004\b\u001c\u0010\u001bR\u0017\u0010\b\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0019\u001a\u0004\b\u001d\u0010\u001bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001e\u001a\u0004\b\u0015\u0010\u001f¨\u0006 "}, m122960d2 = {"Llf3/b;", "", "", "badgeText", "contentDescription", "", "isEnabled", "useAdBadge", "useAdButton", "Landroidx/compose/ui/Modifier;", "adBadgeModifier", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZZZLandroidx/compose/ui/Modifier;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Z", PhoneLaunchActivity.TAG, "()Z", "d", "e", "Landroidx/compose/ui/Modifier;", "()Landroidx/compose/ui/Modifier;", "sponsored-content_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lf3.b, reason: from toString */
/* loaded from: classes6.dex */
public final /* data */ class EGDSTeamAdBadgeAttributes {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String badgeText;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String contentDescription;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final boolean isEnabled;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final boolean useAdBadge;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final boolean useAdButton;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final Modifier adBadgeModifier;

    public EGDSTeamAdBadgeAttributes(@NotNull String badgeText, String str, boolean z14, boolean z15, boolean z16, @NotNull Modifier adBadgeModifier) {
        Intrinsics.checkNotNullParameter(badgeText, "badgeText");
        Intrinsics.checkNotNullParameter(adBadgeModifier, "adBadgeModifier");
        this.badgeText = badgeText;
        this.contentDescription = str;
        this.isEnabled = z14;
        this.useAdBadge = z15;
        this.useAdButton = z16;
        this.adBadgeModifier = adBadgeModifier;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final Modifier getAdBadgeModifier() {
        return this.adBadgeModifier;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getBadgeText() {
        return this.badgeText;
    }

    /* renamed from: c, reason: from getter */
    public final String getContentDescription() {
        return this.contentDescription;
    }

    /* renamed from: d, reason: from getter */
    public final boolean getUseAdBadge() {
        return this.useAdBadge;
    }

    /* renamed from: e, reason: from getter */
    public final boolean getUseAdButton() {
        return this.useAdButton;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGDSTeamAdBadgeAttributes)) {
            return false;
        }
        EGDSTeamAdBadgeAttributes eGDSTeamAdBadgeAttributes = (EGDSTeamAdBadgeAttributes) other;
        return Intrinsics.m123810e(this.badgeText, eGDSTeamAdBadgeAttributes.badgeText) && Intrinsics.m123810e(this.contentDescription, eGDSTeamAdBadgeAttributes.contentDescription) && this.isEnabled == eGDSTeamAdBadgeAttributes.isEnabled && this.useAdBadge == eGDSTeamAdBadgeAttributes.useAdBadge && this.useAdButton == eGDSTeamAdBadgeAttributes.useAdButton && Intrinsics.m123810e(this.adBadgeModifier, eGDSTeamAdBadgeAttributes.adBadgeModifier);
    }

    /* renamed from: f, reason: from getter */
    public final boolean getIsEnabled() {
        return this.isEnabled;
    }

    public int hashCode() {
        int iHashCode = this.badgeText.hashCode() * 31;
        String str = this.contentDescription;
        return ((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.isEnabled)) * 31) + Boolean.hashCode(this.useAdBadge)) * 31) + Boolean.hashCode(this.useAdButton)) * 31) + this.adBadgeModifier.hashCode();
    }

    @NotNull
    public String toString() {
        return "EGDSTeamAdBadgeAttributes(badgeText=" + this.badgeText + ", contentDescription=" + this.contentDescription + ", isEnabled=" + this.isEnabled + ", useAdBadge=" + this.useAdBadge + ", useAdButton=" + this.useAdButton + ", adBadgeModifier=" + this.adBadgeModifier + ")";
    }

    public /* synthetic */ EGDSTeamAdBadgeAttributes(String str, String str2, boolean z14, boolean z15, boolean z16, Modifier modifier, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i14 & 2) != 0 ? null : str2, (i14 & 4) != 0 ? true : z14, (i14 & 8) != 0 ? true : z15, (i14 & 16) != 0 ? false : z16, (i14 & 32) != 0 ? Modifier.INSTANCE : modifier);
    }
}
