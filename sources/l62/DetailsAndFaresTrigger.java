package l62;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import e52.AbstractC24049c;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: OneClickFareUpgradeLoadedDataHelper.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0081\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0012\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Ll62/c;", "", "", "title", "contentDescription", "Le52/c$g;", "flightsActionLink", "<init>", "(Ljava/lang/String;Ljava/lang/String;Le52/c$g;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Le52/c$g;", "()Le52/c$g;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: l62.c, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class DetailsAndFaresTrigger {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String title;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String contentDescription;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC24049c.FlightsNavigateToDetailsAndFares flightsActionLink;

    public DetailsAndFaresTrigger(@NotNull String title, @NotNull String contentDescription, @NotNull AbstractC24049c.FlightsNavigateToDetailsAndFares flightsActionLink) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(contentDescription, "contentDescription");
        Intrinsics.checkNotNullParameter(flightsActionLink, "flightsActionLink");
        this.title = title;
        this.contentDescription = contentDescription;
        this.flightsActionLink = flightsActionLink;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getContentDescription() {
        return this.contentDescription;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final AbstractC24049c.FlightsNavigateToDetailsAndFares getFlightsActionLink() {
        return this.flightsActionLink;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DetailsAndFaresTrigger)) {
            return false;
        }
        DetailsAndFaresTrigger detailsAndFaresTrigger = (DetailsAndFaresTrigger) other;
        return Intrinsics.m123810e(this.title, detailsAndFaresTrigger.title) && Intrinsics.m123810e(this.contentDescription, detailsAndFaresTrigger.contentDescription) && Intrinsics.m123810e(this.flightsActionLink, detailsAndFaresTrigger.flightsActionLink);
    }

    public int hashCode() {
        return (((this.title.hashCode() * 31) + this.contentDescription.hashCode()) * 31) + this.flightsActionLink.hashCode();
    }

    @NotNull
    public String toString() {
        return "DetailsAndFaresTrigger(title=" + this.title + ", contentDescription=" + this.contentDescription + ", flightsActionLink=" + this.flightsActionLink + ")";
    }
}
