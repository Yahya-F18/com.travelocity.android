package y12;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.libraries.places.api.model.PlaceTypes;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Config.kt */
@Metadata(m122959d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b*\b\u0087\b\u0018\u00002\u00020\u0001B£\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010\"\u001a\u00020!HÖ\u0001¢\u0006\u0004\b\"\u0010#J\u001a\u0010&\u001a\u00020%2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b&\u0010'R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b(\u0010*R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b+\u0010-R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b.\u00100R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b1\u00103R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b4\u00106R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b7\u00109R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b:\u0010<R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b=\u0010?R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\b@\u0010BR\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bC\u0010ER\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006¢\u0006\f\n\u0004\bF\u0010G\u001a\u0004\bF\u0010HR\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0006¢\u0006\f\n\u0004\bI\u0010J\u001a\u0004\bI\u0010KR\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0006¢\u0006\f\n\u0004\bL\u0010M\u001a\u0004\bL\u0010N¨\u0006O"}, m122960d2 = {"Ly12/h;", "", "Ly12/c;", "card", "Ly12/e;", "carousel", "Ly12/f;", "clickable", "Ly12/i;", "container", "Ly12/x;", "grid", "Ly12/e0;", "infoSection", "Ly12/d0;", PlaceTypes.INTERSECTION, "Ly12/h0;", "media", "Ly12/j0;", "modal", "Ly12/o0;", "rating", "Ly12/q0;", "spacing", "Ly12/t0;", "tabs", "Ly12/w0;", "tooltip", "<init>", "(Ly12/c;Ly12/e;Ly12/f;Ly12/i;Ly12/x;Ly12/e0;Ly12/d0;Ly12/h0;Ly12/j0;Ly12/o0;Ly12/q0;Ly12/t0;Ly12/w0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ly12/c;", "()Ly12/c;", "b", "Ly12/e;", "()Ly12/e;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ly12/f;", "()Ly12/f;", "d", "Ly12/i;", "()Ly12/i;", "e", "Ly12/x;", "()Ly12/x;", PhoneLaunchActivity.TAG, "Ly12/e0;", "()Ly12/e0;", "g", "Ly12/d0;", "()Ly12/d0;", "h", "Ly12/h0;", "()Ly12/h0;", "i", "Ly12/j0;", "()Ly12/j0;", "j", "Ly12/o0;", "()Ly12/o0;", "k", "Ly12/q0;", "()Ly12/q0;", "l", "Ly12/t0;", "()Ly12/t0;", "m", "Ly12/w0;", "()Ly12/w0;", "fast-track_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: y12.h, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class Config {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final CardConfig card;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final CarouselConfig carousel;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final ClickableConfig clickable;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final ContainerConfig container;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final GridConfig grid;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final InfoSectionConfig infoSection;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final ImpressionTrackerConfig intersection;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final MediaConfig media;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final ModalConfig modal;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final RatingConfig rating;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final SpacingConfig spacing;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final TabsConfig tabs;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final TooltipConfig tooltip;

    public Config() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, 8191, null);
    }

    /* renamed from: a, reason: from getter */
    public final CardConfig getCard() {
        return this.card;
    }

    /* renamed from: b, reason: from getter */
    public final CarouselConfig getCarousel() {
        return this.carousel;
    }

    /* renamed from: c, reason: from getter */
    public final ClickableConfig getClickable() {
        return this.clickable;
    }

    /* renamed from: d, reason: from getter */
    public final ContainerConfig getContainer() {
        return this.container;
    }

    /* renamed from: e, reason: from getter */
    public final GridConfig getGrid() {
        return this.grid;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Config)) {
            return false;
        }
        Config config = (Config) other;
        return Intrinsics.m123810e(this.card, config.card) && Intrinsics.m123810e(this.carousel, config.carousel) && Intrinsics.m123810e(this.clickable, config.clickable) && Intrinsics.m123810e(this.container, config.container) && Intrinsics.m123810e(this.grid, config.grid) && Intrinsics.m123810e(this.infoSection, config.infoSection) && Intrinsics.m123810e(this.intersection, config.intersection) && Intrinsics.m123810e(this.media, config.media) && Intrinsics.m123810e(this.modal, config.modal) && Intrinsics.m123810e(this.rating, config.rating) && Intrinsics.m123810e(this.spacing, config.spacing) && Intrinsics.m123810e(this.tabs, config.tabs) && Intrinsics.m123810e(this.tooltip, config.tooltip);
    }

    /* renamed from: f, reason: from getter */
    public final InfoSectionConfig getInfoSection() {
        return this.infoSection;
    }

    /* renamed from: g, reason: from getter */
    public final ImpressionTrackerConfig getIntersection() {
        return this.intersection;
    }

    /* renamed from: h, reason: from getter */
    public final MediaConfig getMedia() {
        return this.media;
    }

    public int hashCode() {
        CardConfig c84616c = this.card;
        int iHashCode = (c84616c == null ? 0 : c84616c.hashCode()) * 31;
        CarouselConfig c84620e = this.carousel;
        int iHashCode2 = (iHashCode + (c84620e == null ? 0 : c84620e.hashCode())) * 31;
        ClickableConfig clickableConfig = this.clickable;
        int iHashCode3 = (iHashCode2 + (clickableConfig == null ? 0 : clickableConfig.hashCode())) * 31;
        ContainerConfig c84628i = this.container;
        int iHashCode4 = (iHashCode3 + (c84628i == null ? 0 : c84628i.hashCode())) * 31;
        GridConfig gridConfig = this.grid;
        int iHashCode5 = (iHashCode4 + (gridConfig == null ? 0 : gridConfig.hashCode())) * 31;
        InfoSectionConfig c84621e0 = this.infoSection;
        int iHashCode6 = (iHashCode5 + (c84621e0 == null ? 0 : c84621e0.hashCode())) * 31;
        ImpressionTrackerConfig impressionTrackerConfig = this.intersection;
        int iHashCode7 = (iHashCode6 + (impressionTrackerConfig == null ? 0 : impressionTrackerConfig.hashCode())) * 31;
        MediaConfig c84627h0 = this.media;
        int iHashCode8 = (iHashCode7 + (c84627h0 == null ? 0 : c84627h0.hashCode())) * 31;
        ModalConfig c84631j0 = this.modal;
        int iHashCode9 = (iHashCode8 + (c84631j0 == null ? 0 : c84631j0.hashCode())) * 31;
        RatingConfig ratingConfig = this.rating;
        int iHashCode10 = (iHashCode9 + (ratingConfig == null ? 0 : ratingConfig.hashCode())) * 31;
        SpacingConfig spacingConfig = this.spacing;
        int iHashCode11 = (iHashCode10 + (spacingConfig == null ? 0 : spacingConfig.hashCode())) * 31;
        TabsConfig c84651t0 = this.tabs;
        int iHashCode12 = (iHashCode11 + (c84651t0 == null ? 0 : c84651t0.hashCode())) * 31;
        TooltipConfig c84657w0 = this.tooltip;
        return iHashCode12 + (c84657w0 != null ? c84657w0.hashCode() : 0);
    }

    /* renamed from: i, reason: from getter */
    public final ModalConfig getModal() {
        return this.modal;
    }

    /* renamed from: j, reason: from getter */
    public final RatingConfig getRating() {
        return this.rating;
    }

    /* renamed from: k, reason: from getter */
    public final SpacingConfig getSpacing() {
        return this.spacing;
    }

    /* renamed from: l, reason: from getter */
    public final TabsConfig getTabs() {
        return this.tabs;
    }

    /* renamed from: m, reason: from getter */
    public final TooltipConfig getTooltip() {
        return this.tooltip;
    }

    @NotNull
    public String toString() {
        return "Config(card=" + this.card + ", carousel=" + this.carousel + ", clickable=" + this.clickable + ", container=" + this.container + ", grid=" + this.grid + ", infoSection=" + this.infoSection + ", intersection=" + this.intersection + ", media=" + this.media + ", modal=" + this.modal + ", rating=" + this.rating + ", spacing=" + this.spacing + ", tabs=" + this.tabs + ", tooltip=" + this.tooltip + ")";
    }

    public Config(CardConfig c84616c, CarouselConfig c84620e, ClickableConfig clickableConfig, ContainerConfig c84628i, GridConfig gridConfig, InfoSectionConfig c84621e0, ImpressionTrackerConfig impressionTrackerConfig, MediaConfig c84627h0, ModalConfig c84631j0, RatingConfig ratingConfig, SpacingConfig spacingConfig, TabsConfig c84651t0, TooltipConfig c84657w0) {
        this.card = c84616c;
        this.carousel = c84620e;
        this.clickable = clickableConfig;
        this.container = c84628i;
        this.grid = gridConfig;
        this.infoSection = c84621e0;
        this.intersection = impressionTrackerConfig;
        this.media = c84627h0;
        this.modal = c84631j0;
        this.rating = ratingConfig;
        this.spacing = spacingConfig;
        this.tabs = c84651t0;
        this.tooltip = c84657w0;
    }

    public /* synthetic */ Config(CardConfig c84616c, CarouselConfig c84620e, ClickableConfig clickableConfig, ContainerConfig c84628i, GridConfig gridConfig, InfoSectionConfig c84621e0, ImpressionTrackerConfig impressionTrackerConfig, MediaConfig c84627h0, ModalConfig c84631j0, RatingConfig ratingConfig, SpacingConfig spacingConfig, TabsConfig c84651t0, TooltipConfig c84657w0, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : c84616c, (i14 & 2) != 0 ? null : c84620e, (i14 & 4) != 0 ? null : clickableConfig, (i14 & 8) != 0 ? null : c84628i, (i14 & 16) != 0 ? null : gridConfig, (i14 & 32) != 0 ? null : c84621e0, (i14 & 64) != 0 ? null : impressionTrackerConfig, (i14 & 128) != 0 ? null : c84627h0, (i14 & 256) != 0 ? null : c84631j0, (i14 & 512) != 0 ? null : ratingConfig, (i14 & 1024) != 0 ? null : spacingConfig, (i14 & 2048) != 0 ? null : c84651t0, (i14 & 4096) != 0 ? null : c84657w0);
    }
}
