package zz1;

import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import c02.EnumC7309j;
import c02.GuestRatingBadgeConfig;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.nh0;
import md3.AbstractC52073a;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import qc3.EnumC62199a;
import sb3.EnumC68177b;
import sb3.EnumC68178c;
import vq1.ScreenBorderRatio;

/* compiled from: DiscoveryCardsProperties.kt */
@Metadata(m122959d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b+\b\u0087\b\u0018\u00002\u00020\u0001B\u009b\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u0010\u001a\u00020\f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\b\b\u0002\u0010\u0013\u001a\u00020\f\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0014\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\b\b\u0002\u0010\u001a\u001a\u00020\f¢\u0006\u0004\b\u001b\u0010\u001cJ¦\u0001\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010\u0013\u001a\u00020\f2\b\b\u0002\u0010\u0015\u001a\u00020\u00142\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\b\u0002\u0010\u001a\u001a\u00020\fHÆ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010 \u001a\u00020\u001fHÖ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010#\u001a\u00020\"HÖ\u0001¢\u0006\u0004\b#\u0010$J\u001a\u0010&\u001a\u00020\f2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b&\u0010'R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010(\u001a\u0004\b)\u0010*R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b-\u0010/\u001a\u0004\b0\u00101R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b0\u00102\u001a\u0004\b3\u00104R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b)\u00109\u001a\u0004\b:\u0010;R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b7\u0010<\u001a\u0004\b=\u0010>R\u0017\u0010\u0010\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b3\u00109\u001a\u0004\b?\u0010;R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\b5\u0010BR\u0017\u0010\u0013\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\bC\u00109\u001a\u0004\bD\u0010;R\u0017\u0010\u0015\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\bC\u0010GR\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006¢\u0006\f\n\u0004\b?\u0010H\u001a\u0004\bE\u0010IR\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0006¢\u0006\f\n\u0004\b=\u0010J\u001a\u0004\b@\u0010KR\u0017\u0010\u001a\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b:\u00109\u001a\u0004\bL\u0010;¨\u0006M"}, m122960d2 = {"Lzz1/w;", "", "Lmd0/nh0;", "contentSize", "Lsb3/b;", "background", "Lsb3/c;", "border", "Lc02/j;", "detailsListOrientation", "Lqc3/a;", "defaultAspectRatio", "", "shouldBeFullyVisibleForTracking", "Lvq1/u;", "screenBorderRatio", "reportOnNewRecomposition", "Landroidx/compose/ui/Modifier;", "cardPaddingModifier", "shouldShowRatingAndPriceInSingleLine", "Lc02/u;", "guestRatingBadgeConfig", "Landroidx/compose/ui/c$b;", "priceAlignment", "Ll2/h;", "fixedWidth", "shouldFocusIndividualComponents", "<init>", "(Lmd0/nh0;Lsb3/b;Lsb3/c;Lc02/j;Lqc3/a;ZLvq1/u;ZLandroidx/compose/ui/Modifier;ZLc02/u;Landroidx/compose/ui/c$b;Ll2/h;ZLkotlin/jvm/internal/DefaultConstructorMarker;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lmd0/nh0;Lsb3/b;Lsb3/c;Lc02/j;Lqc3/a;ZLvq1/u;ZLandroidx/compose/ui/Modifier;ZLc02/u;Landroidx/compose/ui/c$b;Ll2/h;Z)Lzz1/w;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Lmd0/nh0;", PhoneLaunchActivity.TAG, "()Lmd0/nh0;", "b", "Lsb3/b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lsb3/b;", "Lsb3/c;", "d", "()Lsb3/c;", "Lc02/j;", "h", "()Lc02/j;", "e", "Lqc3/a;", "g", "()Lqc3/a;", "Z", "n", "()Z", "Lvq1/u;", "m", "()Lvq1/u;", "l", "i", "Landroidx/compose/ui/Modifier;", "()Landroidx/compose/ui/Modifier;", "j", "p", "k", "Lc02/u;", "()Lc02/u;", "Landroidx/compose/ui/c$b;", "()Landroidx/compose/ui/c$b;", "Ll2/h;", "()Ll2/h;", "o", "discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: zz1.w, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class DiscoveryCardsProperties {

    /* renamed from: o */
    public static final int f368057o = AbstractC52073a.f208120e | ScreenBorderRatio.f320522e;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final nh0 contentSize;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final EnumC68177b background;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC68178c border;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC7309j detailsListOrientation;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC62199a defaultAspectRatio;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final boolean shouldBeFullyVisibleForTracking;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final ScreenBorderRatio screenBorderRatio;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final boolean reportOnNewRecomposition;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final Modifier cardPaddingModifier;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final boolean shouldShowRatingAndPriceInSingleLine;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    @NotNull
    public final GuestRatingBadgeConfig guestRatingBadgeConfig;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final InterfaceC3070c.b priceAlignment;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final C42759h fixedWidth;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    public final boolean shouldFocusIndividualComponents;

    public /* synthetic */ DiscoveryCardsProperties(nh0 nh0Var, EnumC68177b enumC68177b, EnumC68178c enumC68178c, EnumC7309j enumC7309j, EnumC62199a enumC62199a, boolean z14, ScreenBorderRatio screenBorderRatio, boolean z15, Modifier modifier, boolean z16, GuestRatingBadgeConfig guestRatingBadgeConfig, InterfaceC3070c.b bVar, C42759h c42759h, boolean z17, DefaultConstructorMarker defaultConstructorMarker) {
        this(nh0Var, enumC68177b, enumC68178c, enumC7309j, enumC62199a, z14, screenBorderRatio, z15, modifier, z16, guestRatingBadgeConfig, bVar, c42759h, z17);
    }

    @NotNull
    /* renamed from: a */
    public final DiscoveryCardsProperties m279663a(@NotNull nh0 contentSize, EnumC68177b background, @NotNull EnumC68178c border, @NotNull EnumC7309j detailsListOrientation, @NotNull EnumC62199a defaultAspectRatio, boolean shouldBeFullyVisibleForTracking, ScreenBorderRatio screenBorderRatio, boolean reportOnNewRecomposition, Modifier cardPaddingModifier, boolean shouldShowRatingAndPriceInSingleLine, @NotNull GuestRatingBadgeConfig guestRatingBadgeConfig, InterfaceC3070c.b priceAlignment, C42759h fixedWidth, boolean shouldFocusIndividualComponents) {
        Intrinsics.checkNotNullParameter(contentSize, "contentSize");
        Intrinsics.checkNotNullParameter(border, "border");
        Intrinsics.checkNotNullParameter(detailsListOrientation, "detailsListOrientation");
        Intrinsics.checkNotNullParameter(defaultAspectRatio, "defaultAspectRatio");
        Intrinsics.checkNotNullParameter(guestRatingBadgeConfig, "guestRatingBadgeConfig");
        return new DiscoveryCardsProperties(contentSize, background, border, detailsListOrientation, defaultAspectRatio, shouldBeFullyVisibleForTracking, screenBorderRatio, reportOnNewRecomposition, cardPaddingModifier, shouldShowRatingAndPriceInSingleLine, guestRatingBadgeConfig, priceAlignment, fixedWidth, shouldFocusIndividualComponents, null);
    }

    /* renamed from: c, reason: from getter */
    public final EnumC68177b getBackground() {
        return this.background;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final EnumC68178c getBorder() {
        return this.border;
    }

    /* renamed from: e, reason: from getter */
    public final Modifier getCardPaddingModifier() {
        return this.cardPaddingModifier;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DiscoveryCardsProperties)) {
            return false;
        }
        DiscoveryCardsProperties discoveryCardsProperties = (DiscoveryCardsProperties) other;
        return this.contentSize == discoveryCardsProperties.contentSize && this.background == discoveryCardsProperties.background && this.border == discoveryCardsProperties.border && this.detailsListOrientation == discoveryCardsProperties.detailsListOrientation && this.defaultAspectRatio == discoveryCardsProperties.defaultAspectRatio && this.shouldBeFullyVisibleForTracking == discoveryCardsProperties.shouldBeFullyVisibleForTracking && Intrinsics.m123810e(this.screenBorderRatio, discoveryCardsProperties.screenBorderRatio) && this.reportOnNewRecomposition == discoveryCardsProperties.reportOnNewRecomposition && Intrinsics.m123810e(this.cardPaddingModifier, discoveryCardsProperties.cardPaddingModifier) && this.shouldShowRatingAndPriceInSingleLine == discoveryCardsProperties.shouldShowRatingAndPriceInSingleLine && Intrinsics.m123810e(this.guestRatingBadgeConfig, discoveryCardsProperties.guestRatingBadgeConfig) && Intrinsics.m123810e(this.priceAlignment, discoveryCardsProperties.priceAlignment) && Intrinsics.m123810e(this.fixedWidth, discoveryCardsProperties.fixedWidth) && this.shouldFocusIndividualComponents == discoveryCardsProperties.shouldFocusIndividualComponents;
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final nh0 getContentSize() {
        return this.contentSize;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final EnumC62199a getDefaultAspectRatio() {
        return this.defaultAspectRatio;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final EnumC7309j getDetailsListOrientation() {
        return this.detailsListOrientation;
    }

    public int hashCode() {
        int iHashCode = this.contentSize.hashCode() * 31;
        EnumC68177b enumC68177b = this.background;
        int iHashCode2 = (((((((((iHashCode + (enumC68177b == null ? 0 : enumC68177b.hashCode())) * 31) + this.border.hashCode()) * 31) + this.detailsListOrientation.hashCode()) * 31) + this.defaultAspectRatio.hashCode()) * 31) + Boolean.hashCode(this.shouldBeFullyVisibleForTracking)) * 31;
        ScreenBorderRatio screenBorderRatio = this.screenBorderRatio;
        int iHashCode3 = (((iHashCode2 + (screenBorderRatio == null ? 0 : screenBorderRatio.hashCode())) * 31) + Boolean.hashCode(this.reportOnNewRecomposition)) * 31;
        Modifier modifier = this.cardPaddingModifier;
        int iHashCode4 = (((((iHashCode3 + (modifier == null ? 0 : modifier.hashCode())) * 31) + Boolean.hashCode(this.shouldShowRatingAndPriceInSingleLine)) * 31) + this.guestRatingBadgeConfig.hashCode()) * 31;
        InterfaceC3070c.b bVar = this.priceAlignment;
        int iHashCode5 = (iHashCode4 + (bVar == null ? 0 : bVar.hashCode())) * 31;
        C42759h c42759h = this.fixedWidth;
        return ((iHashCode5 + (c42759h != null ? C42759h.m134765t(c42759h.m134769v()) : 0)) * 31) + Boolean.hashCode(this.shouldFocusIndividualComponents);
    }

    /* renamed from: i, reason: from getter */
    public final C42759h getFixedWidth() {
        return this.fixedWidth;
    }

    @NotNull
    /* renamed from: j, reason: from getter */
    public final GuestRatingBadgeConfig getGuestRatingBadgeConfig() {
        return this.guestRatingBadgeConfig;
    }

    /* renamed from: k, reason: from getter */
    public final InterfaceC3070c.b getPriceAlignment() {
        return this.priceAlignment;
    }

    /* renamed from: l, reason: from getter */
    public final boolean getReportOnNewRecomposition() {
        return this.reportOnNewRecomposition;
    }

    /* renamed from: m, reason: from getter */
    public final ScreenBorderRatio getScreenBorderRatio() {
        return this.screenBorderRatio;
    }

    /* renamed from: n, reason: from getter */
    public final boolean getShouldBeFullyVisibleForTracking() {
        return this.shouldBeFullyVisibleForTracking;
    }

    /* renamed from: o, reason: from getter */
    public final boolean getShouldFocusIndividualComponents() {
        return this.shouldFocusIndividualComponents;
    }

    /* renamed from: p, reason: from getter */
    public final boolean getShouldShowRatingAndPriceInSingleLine() {
        return this.shouldShowRatingAndPriceInSingleLine;
    }

    @NotNull
    public String toString() {
        return "DiscoveryCardsProperties(contentSize=" + this.contentSize + ", background=" + this.background + ", border=" + this.border + ", detailsListOrientation=" + this.detailsListOrientation + ", defaultAspectRatio=" + this.defaultAspectRatio + ", shouldBeFullyVisibleForTracking=" + this.shouldBeFullyVisibleForTracking + ", screenBorderRatio=" + this.screenBorderRatio + ", reportOnNewRecomposition=" + this.reportOnNewRecomposition + ", cardPaddingModifier=" + this.cardPaddingModifier + ", shouldShowRatingAndPriceInSingleLine=" + this.shouldShowRatingAndPriceInSingleLine + ", guestRatingBadgeConfig=" + this.guestRatingBadgeConfig + ", priceAlignment=" + this.priceAlignment + ", fixedWidth=" + this.fixedWidth + ", shouldFocusIndividualComponents=" + this.shouldFocusIndividualComponents + ")";
    }

    public DiscoveryCardsProperties(nh0 contentSize, EnumC68177b enumC68177b, EnumC68178c border, EnumC7309j detailsListOrientation, EnumC62199a defaultAspectRatio, boolean z14, ScreenBorderRatio screenBorderRatio, boolean z15, Modifier modifier, boolean z16, GuestRatingBadgeConfig guestRatingBadgeConfig, InterfaceC3070c.b bVar, C42759h c42759h, boolean z17) {
        Intrinsics.checkNotNullParameter(contentSize, "contentSize");
        Intrinsics.checkNotNullParameter(border, "border");
        Intrinsics.checkNotNullParameter(detailsListOrientation, "detailsListOrientation");
        Intrinsics.checkNotNullParameter(defaultAspectRatio, "defaultAspectRatio");
        Intrinsics.checkNotNullParameter(guestRatingBadgeConfig, "guestRatingBadgeConfig");
        this.contentSize = contentSize;
        this.background = enumC68177b;
        this.border = border;
        this.detailsListOrientation = detailsListOrientation;
        this.defaultAspectRatio = defaultAspectRatio;
        this.shouldBeFullyVisibleForTracking = z14;
        this.screenBorderRatio = screenBorderRatio;
        this.reportOnNewRecomposition = z15;
        this.cardPaddingModifier = modifier;
        this.shouldShowRatingAndPriceInSingleLine = z16;
        this.guestRatingBadgeConfig = guestRatingBadgeConfig;
        this.priceAlignment = bVar;
        this.fixedWidth = c42759h;
        this.shouldFocusIndividualComponents = z17;
    }

    public /* synthetic */ DiscoveryCardsProperties(nh0 nh0Var, EnumC68177b enumC68177b, EnumC68178c enumC68178c, EnumC7309j enumC7309j, EnumC62199a enumC62199a, boolean z14, ScreenBorderRatio screenBorderRatio, boolean z15, Modifier modifier, boolean z16, GuestRatingBadgeConfig guestRatingBadgeConfig, InterfaceC3070c.b bVar, C42759h c42759h, boolean z17, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(nh0Var, (i14 & 2) != 0 ? null : enumC68177b, (i14 & 4) != 0 ? EnumC68178c.f272728e : enumC68178c, (i14 & 8) != 0 ? EnumC7309j.f37937e : enumC7309j, (i14 & 16) != 0 ? EnumC62199a.f247569f : enumC62199a, (i14 & 32) != 0 ? false : z14, (i14 & 64) != 0 ? null : screenBorderRatio, (i14 & 128) != 0 ? false : z15, (i14 & 256) != 0 ? null : modifier, (i14 & 512) != 0 ? false : z16, (i14 & 1024) != 0 ? new GuestRatingBadgeConfig(null, null, false, 7, null) : guestRatingBadgeConfig, (i14 & 2048) != 0 ? null : bVar, (i14 & 4096) != 0 ? null : c42759h, (i14 & Segment.SIZE) != 0 ? false : z17, null);
    }
}
