package com.expedia.bookings.androidcommon.uilistitem;

import com.expedia.bookings.androidcommon.sharedui.ButtonListItem;
import com.expedia.bookings.androidcommon.sharedui.TripsFullBleedImageCardItem;
import com.expedia.bookings.androidcommon.template.block.BlockViewType;
import com.expedia.bookings.androidcommon.uilistitem.TripsListItem;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsSectionItem.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B3\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0015\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0004HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\t\u0010\u0018\u001a\u00020\bHÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\nHÆ\u0003J?\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eHÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0004HÖ\u0001R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\""}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/uilistitem/TripsSectionItem;", "Lcom/expedia/bookings/androidcommon/uilistitem/TripsListItem;", "Lcom/expedia/bookings/androidcommon/uilistitem/StorefrontItem;", "id", "", "heading", "subheading", "card", "Lcom/expedia/bookings/androidcommon/sharedui/TripsFullBleedImageCardItem;", "button", "Lcom/expedia/bookings/androidcommon/sharedui/ButtonListItem;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/androidcommon/sharedui/TripsFullBleedImageCardItem;Lcom/expedia/bookings/androidcommon/sharedui/ButtonListItem;)V", "getId", "()Ljava/lang/String;", "getHeading", "getSubheading", "getCard", "()Lcom/expedia/bookings/androidcommon/sharedui/TripsFullBleedImageCardItem;", "getButton", "()Lcom/expedia/bookings/androidcommon/sharedui/ButtonListItem;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "", "toString", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class TripsSectionItem implements TripsListItem, StorefrontItem {
    public static final int $stable = 0;
    private final ButtonListItem button;

    @NotNull
    private final TripsFullBleedImageCardItem card;

    @NotNull
    private final String heading;

    @NotNull
    private final String id;
    private final String subheading;

    public TripsSectionItem(@NotNull String id4, @NotNull String heading, String str, @NotNull TripsFullBleedImageCardItem card, ButtonListItem buttonListItem) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(heading, "heading");
        Intrinsics.checkNotNullParameter(card, "card");
        this.id = id4;
        this.heading = heading;
        this.subheading = str;
        this.card = card;
        this.button = buttonListItem;
    }

    public static /* synthetic */ TripsSectionItem copy$default(TripsSectionItem tripsSectionItem, String str, String str2, String str3, TripsFullBleedImageCardItem tripsFullBleedImageCardItem, ButtonListItem buttonListItem, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = tripsSectionItem.id;
        }
        if ((i14 & 2) != 0) {
            str2 = tripsSectionItem.heading;
        }
        if ((i14 & 4) != 0) {
            str3 = tripsSectionItem.subheading;
        }
        if ((i14 & 8) != 0) {
            tripsFullBleedImageCardItem = tripsSectionItem.card;
        }
        if ((i14 & 16) != 0) {
            buttonListItem = tripsSectionItem.button;
        }
        ButtonListItem buttonListItem2 = buttonListItem;
        String str4 = str3;
        return tripsSectionItem.copy(str, str2, str4, tripsFullBleedImageCardItem, buttonListItem2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getHeading() {
        return this.heading;
    }

    /* renamed from: component3, reason: from getter */
    public final String getSubheading() {
        return this.subheading;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final TripsFullBleedImageCardItem getCard() {
        return this.card;
    }

    /* renamed from: component5, reason: from getter */
    public final ButtonListItem getButton() {
        return this.button;
    }

    @NotNull
    public final TripsSectionItem copy(@NotNull String id4, @NotNull String heading, String subheading, @NotNull TripsFullBleedImageCardItem card, ButtonListItem button) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(heading, "heading");
        Intrinsics.checkNotNullParameter(card, "card");
        return new TripsSectionItem(id4, heading, subheading, card, button);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsSectionItem)) {
            return false;
        }
        TripsSectionItem tripsSectionItem = (TripsSectionItem) other;
        return Intrinsics.m123810e(this.id, tripsSectionItem.id) && Intrinsics.m123810e(this.heading, tripsSectionItem.heading) && Intrinsics.m123810e(this.subheading, tripsSectionItem.subheading) && Intrinsics.m123810e(this.card, tripsSectionItem.card) && Intrinsics.m123810e(this.button, tripsSectionItem.button);
    }

    @Override // com.expedia.bookings.androidcommon.template.block.Block
    public BlockViewType getBlockViewType() {
        return TripsListItem.DefaultImpls.getBlockViewType(this);
    }

    public final ButtonListItem getButton() {
        return this.button;
    }

    @NotNull
    public final TripsFullBleedImageCardItem getCard() {
        return this.card;
    }

    @NotNull
    public final String getHeading() {
        return this.heading;
    }

    @Override // com.expedia.bookings.androidcommon.template.block.Block
    @NotNull
    public String getId() {
        return this.id;
    }

    public final String getSubheading() {
        return this.subheading;
    }

    public int hashCode() {
        int iHashCode = ((this.id.hashCode() * 31) + this.heading.hashCode()) * 31;
        String str = this.subheading;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.card.hashCode()) * 31;
        ButtonListItem buttonListItem = this.button;
        return iHashCode2 + (buttonListItem != null ? buttonListItem.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TripsSectionItem(id=" + this.id + ", heading=" + this.heading + ", subheading=" + this.subheading + ", card=" + this.card + ", button=" + this.button + ")";
    }
}
