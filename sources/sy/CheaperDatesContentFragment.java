package sy;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.f43;
import md0.g43;
import md0.tn3;
import org.jetbrains.annotations.NotNull;

/* compiled from: CheaperDatesContentFragment.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001:\b\u0012\u0019\u001a\u0014\u001b\u0015\u0017\u001cB\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001d"}, m122960d2 = {"Lsy/a2;", "Lma/m0;", "", "__typename", "Lsy/a2$d;", "onCheaperDatesDisclaimer", "<init>", "(Ljava/lang/String;Lsy/a2$d;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "b", "e", "Lsy/a2$d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lsy/a2$d;", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "g", "h", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sy.a2, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class CheaperDatesContentFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final OnCheaperDatesDisclaimer onCheaperDatesDisclaimer;

    /* compiled from: CheaperDatesContentFragment.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lsy/a2$a;", "", "", Constants.HOTEL_FILTER_ACCESSIBILITY, TextNodeElement.JSON_PROPERTY_TEXT, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.a2$a, reason: from toString */
    public static final /* data */ class Badge {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String accessibility;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String text;

        public Badge(String str, String str2) {
            this.accessibility = str;
            this.text = str2;
        }

        /* renamed from: a, reason: from getter */
        public final String getAccessibility() {
            return this.accessibility;
        }

        /* renamed from: b, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Badge)) {
                return false;
            }
            Badge badge = (Badge) other;
            return Intrinsics.m123810e(this.accessibility, badge.accessibility) && Intrinsics.m123810e(this.text, badge.text);
        }

        public int hashCode() {
            String str = this.accessibility;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.text;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Badge(accessibility=" + this.accessibility + ", text=" + this.text + ")";
        }
    }

    /* compiled from: CheaperDatesContentFragment.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u000bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0016\u0010\u000bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Lsy/a2$b;", "", "", Constants.HOTEL_FILTER_ACCESSIBILITY, "size", TextNodeElement.JSON_PROPERTY_TEXT, "Lmd0/tn3;", TextElement.JSON_PROPERTY_WEIGHT, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lmd0/tn3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "Lmd0/tn3;", "()Lmd0/tn3;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.a2$b, reason: from toString */
    public static final /* data */ class Label {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String accessibility;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String size;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String text;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final tn3 weight;

        public Label(String str, String str2, @NotNull String text, tn3 tn3Var) {
            Intrinsics.checkNotNullParameter(text, "text");
            this.accessibility = str;
            this.size = str2;
            this.text = text;
            this.weight = tn3Var;
        }

        /* renamed from: a, reason: from getter */
        public final String getAccessibility() {
            return this.accessibility;
        }

        /* renamed from: b, reason: from getter */
        public final String getSize() {
            return this.size;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getText() {
            return this.text;
        }

        /* renamed from: d, reason: from getter */
        public final tn3 getWeight() {
            return this.weight;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Label)) {
                return false;
            }
            Label label = (Label) other;
            return Intrinsics.m123810e(this.accessibility, label.accessibility) && Intrinsics.m123810e(this.size, label.size) && Intrinsics.m123810e(this.text, label.text) && this.weight == label.weight;
        }

        public int hashCode() {
            String str = this.accessibility;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.size;
            int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.text.hashCode()) * 31;
            tn3 tn3Var = this.weight;
            return iHashCode2 + (tn3Var != null ? tn3Var.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Label(accessibility=" + this.accessibility + ", size=" + this.size + ", text=" + this.text + ", weight=" + this.weight + ")";
        }
    }

    /* compiled from: CheaperDatesContentFragment.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lsy/a2$c;", "", "Lsy/a2$b;", PillElement.JSON_PROPERTY_LABEL, "<init>", "(Lsy/a2$b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lsy/a2$b;", "()Lsy/a2$b;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.a2$c, reason: from toString */
    public static final /* data */ class Milestone {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Label label;

        public Milestone(@NotNull Label label) {
            Intrinsics.checkNotNullParameter(label, "label");
            this.label = label;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Label getLabel() {
            return this.label;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Milestone) && Intrinsics.m123810e(this.label, ((Milestone) other).label);
        }

        public int hashCode() {
            return this.label.hashCode();
        }

        @NotNull
        public String toString() {
            return "Milestone(label=" + this.label + ")";
        }
    }

    /* compiled from: CheaperDatesContentFragment.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\fR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0015\u001a\u0004\b\u0016\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Lsy/a2$d;", "", "", "description", "footer", "Lsy/a2$f;", "rangeIndicator", "Lsy/a2$h;", "title", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lsy/a2$f;Lsy/a2$h;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lsy/a2$f;", "()Lsy/a2$f;", "d", "Lsy/a2$h;", "()Lsy/a2$h;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.a2$d, reason: from toString */
    public static final /* data */ class OnCheaperDatesDisclaimer {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String description;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String footer;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final RangeIndicator rangeIndicator;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final Title title;

        public OnCheaperDatesDisclaimer(String str, String str2, @NotNull RangeIndicator rangeIndicator, @NotNull Title title) {
            Intrinsics.checkNotNullParameter(rangeIndicator, "rangeIndicator");
            Intrinsics.checkNotNullParameter(title, "title");
            this.description = str;
            this.footer = str2;
            this.rangeIndicator = rangeIndicator;
            this.title = title;
        }

        /* renamed from: a, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        /* renamed from: b, reason: from getter */
        public final String getFooter() {
            return this.footer;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final RangeIndicator getRangeIndicator() {
            return this.rangeIndicator;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final Title getTitle() {
            return this.title;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnCheaperDatesDisclaimer)) {
                return false;
            }
            OnCheaperDatesDisclaimer onCheaperDatesDisclaimer = (OnCheaperDatesDisclaimer) other;
            return Intrinsics.m123810e(this.description, onCheaperDatesDisclaimer.description) && Intrinsics.m123810e(this.footer, onCheaperDatesDisclaimer.footer) && Intrinsics.m123810e(this.rangeIndicator, onCheaperDatesDisclaimer.rangeIndicator) && Intrinsics.m123810e(this.title, onCheaperDatesDisclaimer.title);
        }

        public int hashCode() {
            String str = this.description;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.footer;
            return ((((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.rangeIndicator.hashCode()) * 31) + this.title.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnCheaperDatesDisclaimer(description=" + this.description + ", footer=" + this.footer + ", rangeIndicator=" + this.rangeIndicator + ", title=" + this.title + ")";
        }
    }

    /* compiled from: CheaperDatesContentFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\f¨\u0006\u0016"}, m122960d2 = {"Lsy/a2$e;", "", "Lsy/a2$a;", "badge", "", "percentage", "<init>", "(Lsy/a2$a;I)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lsy/a2$a;", "()Lsy/a2$a;", "b", "I", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.a2$e, reason: from toString */
    public static final /* data */ class Pin {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Badge badge;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final int percentage;

        public Pin(@NotNull Badge badge, int i14) {
            Intrinsics.checkNotNullParameter(badge, "badge");
            this.badge = badge;
            this.percentage = i14;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Badge getBadge() {
            return this.badge;
        }

        /* renamed from: b, reason: from getter */
        public final int getPercentage() {
            return this.percentage;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Pin)) {
                return false;
            }
            Pin pin = (Pin) other;
            return Intrinsics.m123810e(this.badge, pin.badge) && this.percentage == pin.percentage;
        }

        public int hashCode() {
            return (this.badge.hashCode() * 31) + Integer.hashCode(this.percentage);
        }

        @NotNull
        public String toString() {
            return "Pin(badge=" + this.badge + ", percentage=" + this.percentage + ")";
        }
    }

    /* compiled from: CheaperDatesContentFragment.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\fR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0017\u001a\u0004\b\u0019\u0010\u0018¨\u0006\u001a"}, m122960d2 = {"Lsy/a2$f;", "", "", Constants.HOTEL_FILTER_ACCESSIBILITY, "", "Lsy/a2$c;", "milestones", "Lsy/a2$g;", "segments", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ljava/util/List;", "()Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.a2$f, reason: from toString */
    public static final /* data */ class RangeIndicator {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String accessibility;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Milestone> milestones;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Segment> segments;

        public RangeIndicator(@NotNull String accessibility, @NotNull List<Milestone> milestones, @NotNull List<Segment> segments) {
            Intrinsics.checkNotNullParameter(accessibility, "accessibility");
            Intrinsics.checkNotNullParameter(milestones, "milestones");
            Intrinsics.checkNotNullParameter(segments, "segments");
            this.accessibility = accessibility;
            this.milestones = milestones;
            this.segments = segments;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getAccessibility() {
            return this.accessibility;
        }

        @NotNull
        /* renamed from: b */
        public final List<Milestone> m219156b() {
            return this.milestones;
        }

        @NotNull
        /* renamed from: c */
        public final List<Segment> m219157c() {
            return this.segments;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RangeIndicator)) {
                return false;
            }
            RangeIndicator rangeIndicator = (RangeIndicator) other;
            return Intrinsics.m123810e(this.accessibility, rangeIndicator.accessibility) && Intrinsics.m123810e(this.milestones, rangeIndicator.milestones) && Intrinsics.m123810e(this.segments, rangeIndicator.segments);
        }

        public int hashCode() {
            return (((this.accessibility.hashCode() * 31) + this.milestones.hashCode()) * 31) + this.segments.hashCode();
        }

        @NotNull
        public String toString() {
            return "RangeIndicator(accessibility=" + this.accessibility + ", milestones=" + this.milestones + ", segments=" + this.segments + ")";
        }
    }

    /* compiled from: CheaperDatesContentFragment.kt */
    @Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Lsy/a2$g;", "", "", "Lsy/a2$e;", "pins", "Lmd0/f43;", "style", "Lmd0/g43;", "theme", "<init>", "(Ljava/util/List;Lmd0/f43;Lmd0/g43;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "b", "Lmd0/f43;", "()Lmd0/f43;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/g43;", "()Lmd0/g43;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.a2$g, reason: from toString */
    public static final /* data */ class Segment {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Pin> pins;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final f43 style;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final g43 theme;

        public Segment(@NotNull List<Pin> pins, f43 f43Var, @NotNull g43 theme) {
            Intrinsics.checkNotNullParameter(pins, "pins");
            Intrinsics.checkNotNullParameter(theme, "theme");
            this.pins = pins;
            this.style = f43Var;
            this.theme = theme;
        }

        @NotNull
        /* renamed from: a */
        public final List<Pin> m219158a() {
            return this.pins;
        }

        /* renamed from: b, reason: from getter */
        public final f43 getStyle() {
            return this.style;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final g43 getTheme() {
            return this.theme;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Segment)) {
                return false;
            }
            Segment segment = (Segment) other;
            return Intrinsics.m123810e(this.pins, segment.pins) && this.style == segment.style && this.theme == segment.theme;
        }

        public int hashCode() {
            int iHashCode = this.pins.hashCode() * 31;
            f43 f43Var = this.style;
            return ((iHashCode + (f43Var == null ? 0 : f43Var.hashCode())) * 31) + this.theme.hashCode();
        }

        @NotNull
        public String toString() {
            return "Segment(pins=" + this.pins + ", style=" + this.style + ", theme=" + this.theme + ")";
        }
    }

    /* compiled from: CheaperDatesContentFragment.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u000bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0016\u0010\u000bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Lsy/a2$h;", "", "", Constants.HOTEL_FILTER_ACCESSIBILITY, "size", TextNodeElement.JSON_PROPERTY_TEXT, "Lmd0/tn3;", TextElement.JSON_PROPERTY_WEIGHT, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lmd0/tn3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "Lmd0/tn3;", "()Lmd0/tn3;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.a2$h, reason: from toString */
    public static final /* data */ class Title {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String accessibility;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String size;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String text;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final tn3 weight;

        public Title(String str, String str2, @NotNull String text, tn3 tn3Var) {
            Intrinsics.checkNotNullParameter(text, "text");
            this.accessibility = str;
            this.size = str2;
            this.text = text;
            this.weight = tn3Var;
        }

        /* renamed from: a, reason: from getter */
        public final String getAccessibility() {
            return this.accessibility;
        }

        /* renamed from: b, reason: from getter */
        public final String getSize() {
            return this.size;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getText() {
            return this.text;
        }

        /* renamed from: d, reason: from getter */
        public final tn3 getWeight() {
            return this.weight;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Title)) {
                return false;
            }
            Title title = (Title) other;
            return Intrinsics.m123810e(this.accessibility, title.accessibility) && Intrinsics.m123810e(this.size, title.size) && Intrinsics.m123810e(this.text, title.text) && this.weight == title.weight;
        }

        public int hashCode() {
            String str = this.accessibility;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.size;
            int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.text.hashCode()) * 31;
            tn3 tn3Var = this.weight;
            return iHashCode2 + (tn3Var != null ? tn3Var.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Title(accessibility=" + this.accessibility + ", size=" + this.size + ", text=" + this.text + ", weight=" + this.weight + ")";
        }
    }

    public CheaperDatesContentFragment(@NotNull String __typename, OnCheaperDatesDisclaimer onCheaperDatesDisclaimer) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.__typename = __typename;
        this.onCheaperDatesDisclaimer = onCheaperDatesDisclaimer;
    }

    /* renamed from: a, reason: from getter */
    public final OnCheaperDatesDisclaimer getOnCheaperDatesDisclaimer() {
        return this.onCheaperDatesDisclaimer;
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
        if (!(other instanceof CheaperDatesContentFragment)) {
            return false;
        }
        CheaperDatesContentFragment cheaperDatesContentFragment = (CheaperDatesContentFragment) other;
        return Intrinsics.m123810e(this.__typename, cheaperDatesContentFragment.__typename) && Intrinsics.m123810e(this.onCheaperDatesDisclaimer, cheaperDatesContentFragment.onCheaperDatesDisclaimer);
    }

    public int hashCode() {
        int iHashCode = this.__typename.hashCode() * 31;
        OnCheaperDatesDisclaimer onCheaperDatesDisclaimer = this.onCheaperDatesDisclaimer;
        return iHashCode + (onCheaperDatesDisclaimer == null ? 0 : onCheaperDatesDisclaimer.hashCode());
    }

    @NotNull
    public String toString() {
        return "CheaperDatesContentFragment(__typename=" + this.__typename + ", onCheaperDatesDisclaimer=" + this.onCheaperDatesDisclaimer + ")";
    }
}
