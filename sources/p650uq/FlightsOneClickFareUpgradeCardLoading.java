package p650uq;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsOneClickFareUpgradeCardLoading.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001:\u0002\u0013\u0015B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, m122960d2 = {"Luq/z;", "Lma/m0;", "Luq/z$a;", "selectedFareSection", "<init>", "(Luq/z$a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Luq/z$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Luq/z$a;", "b", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: uq.z, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class FlightsOneClickFareUpgradeCardLoading implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final SelectedFareSection selectedFareSection;

    /* compiled from: FlightsOneClickFareUpgradeCardLoading.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Luq/z$a;", "", "Luq/z$b;", "title", "<init>", "(Luq/z$b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Luq/z$b;", "()Luq/z$b;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: uq.z$a, reason: from toString */
    public static final /* data */ class SelectedFareSection {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final Title title;

        public SelectedFareSection(Title title) {
            this.title = title;
        }

        /* renamed from: a, reason: from getter */
        public final Title getTitle() {
            return this.title;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SelectedFareSection) && Intrinsics.m123810e(this.title, ((SelectedFareSection) other).title);
        }

        public int hashCode() {
            Title title = this.title;
            if (title == null) {
                return 0;
            }
            return title.hashCode();
        }

        @NotNull
        public String toString() {
            return "SelectedFareSection(title=" + this.title + ")";
        }
    }

    /* compiled from: FlightsOneClickFareUpgradeCardLoading.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Luq/z$b;", "", "", "__typename", "Luq/z0;", "flightsSelectedFareSectionTitleFragment", "<init>", "(Ljava/lang/String;Luq/z0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Luq/z0;", "()Luq/z0;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: uq.z$b, reason: from toString */
    public static final /* data */ class Title {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsSelectedFareSectionTitleFragment flightsSelectedFareSectionTitleFragment;

        public Title(@NotNull String __typename, @NotNull FlightsSelectedFareSectionTitleFragment flightsSelectedFareSectionTitleFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsSelectedFareSectionTitleFragment, "flightsSelectedFareSectionTitleFragment");
            this.__typename = __typename;
            this.flightsSelectedFareSectionTitleFragment = flightsSelectedFareSectionTitleFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsSelectedFareSectionTitleFragment getFlightsSelectedFareSectionTitleFragment() {
            return this.flightsSelectedFareSectionTitleFragment;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Title)) {
                return false;
            }
            Title title = (Title) other;
            return Intrinsics.m123810e(this.__typename, title.__typename) && Intrinsics.m123810e(this.flightsSelectedFareSectionTitleFragment, title.flightsSelectedFareSectionTitleFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsSelectedFareSectionTitleFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Title(__typename=" + this.__typename + ", flightsSelectedFareSectionTitleFragment=" + this.flightsSelectedFareSectionTitleFragment + ")";
        }
    }

    public FlightsOneClickFareUpgradeCardLoading(SelectedFareSection selectedFareSection) {
        this.selectedFareSection = selectedFareSection;
    }

    /* renamed from: a, reason: from getter */
    public final SelectedFareSection getSelectedFareSection() {
        return this.selectedFareSection;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof FlightsOneClickFareUpgradeCardLoading) && Intrinsics.m123810e(this.selectedFareSection, ((FlightsOneClickFareUpgradeCardLoading) other).selectedFareSection);
    }

    public int hashCode() {
        SelectedFareSection selectedFareSection = this.selectedFareSection;
        if (selectedFareSection == null) {
            return 0;
        }
        return selectedFareSection.hashCode();
    }

    @NotNull
    public String toString() {
        return "FlightsOneClickFareUpgradeCardLoading(selectedFareSection=" + this.selectedFareSection + ")";
    }
}
