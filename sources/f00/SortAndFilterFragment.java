package f00;

import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: SortAndFilterFragment.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001:\u0003\u001a\u0015\u0019B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\n¨\u0006\u001b"}, m122960d2 = {"Lf00/m1;", "Lma/m0;", "", "Lf00/m1$c;", "sortAndFilter", "", "__typename", "<init>", "(Ljava/util/List;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "e", "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: f00.m1, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class SortAndFilterFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<SortAndFilter> sortAndFilter;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* compiled from: SortAndFilterFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lf00/m1$a;", "", "", "__typename", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", IconElement.JSON_PROPERTY_ICON, "<init>", "(Ljava/lang/String;Lcom/bex/graphqlmodels/egds/fragment/Icon;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", "()Lcom/bex/graphqlmodels/egds/fragment/Icon;", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: f00.m1$a, reason: from toString */
    public static final /* data */ class Graphic {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final Icon icon;

        public Graphic(@NotNull String __typename, Icon icon) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.icon = icon;
        }

        /* renamed from: a, reason: from getter */
        public final Icon getIcon() {
            return this.icon;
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
            if (!(other instanceof Graphic)) {
                return false;
            }
            Graphic graphic = (Graphic) other;
            return Intrinsics.m123810e(this.__typename, graphic.__typename) && Intrinsics.m123810e(this.icon, graphic.icon);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            Icon icon = this.icon;
            return iHashCode + (icon == null ? 0 : icon.hashCode());
        }

        @NotNull
        public String toString() {
            return "Graphic(__typename=" + this.__typename + ", icon=" + this.icon + ")";
        }
    }

    /* compiled from: SortAndFilterFragment.kt */
    @Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bJT\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\t\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0014\u001a\u00020\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u0016\u001a\u0004\b\u0017\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0016\u001a\u0004\b\u001d\u0010\u000fR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0016\u001a\u0004\b\u001e\u0010\u000fR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u001c\u0010\u000fR\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0016\u001a\u0004\b\u001f\u0010\u000f¨\u0006 "}, m122960d2 = {"Lf00/m1$b;", "", "", PillElement.JSON_PROPERTY_LABEL, "", "isSelected", "optionValue", "description", "clickStreamAnalytics", "__typename", "<init>", "(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lf00/m1$b;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "e", "b", "Z", "h", "()Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PhoneLaunchActivity.TAG, "d", "g", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: f00.m1$b, reason: from toString */
    public static final /* data */ class Option {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String label;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final boolean isSelected;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String optionValue;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final String description;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final String clickStreamAnalytics;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        public Option(String str, boolean z14, String str2, String str3, String str4, @NotNull String __typename) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.label = str;
            this.isSelected = z14;
            this.optionValue = str2;
            this.description = str3;
            this.clickStreamAnalytics = str4;
            this.__typename = __typename;
        }

        /* renamed from: b */
        public static /* synthetic */ Option m77678b(Option option, String str, boolean z14, String str2, String str3, String str4, String str5, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = option.label;
            }
            if ((i14 & 2) != 0) {
                z14 = option.isSelected;
            }
            if ((i14 & 4) != 0) {
                str2 = option.optionValue;
            }
            if ((i14 & 8) != 0) {
                str3 = option.description;
            }
            if ((i14 & 16) != 0) {
                str4 = option.clickStreamAnalytics;
            }
            if ((i14 & 32) != 0) {
                str5 = option.__typename;
            }
            String str6 = str4;
            String str7 = str5;
            return option.m77679a(str, z14, str2, str3, str6, str7);
        }

        @NotNull
        /* renamed from: a */
        public final Option m77679a(String label, boolean isSelected, String optionValue, String description, String clickStreamAnalytics, @NotNull String __typename) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            return new Option(label, isSelected, optionValue, description, clickStreamAnalytics, __typename);
        }

        /* renamed from: c, reason: from getter */
        public final String getClickStreamAnalytics() {
            return this.clickStreamAnalytics;
        }

        /* renamed from: d, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        /* renamed from: e, reason: from getter */
        public final String getLabel() {
            return this.label;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Option)) {
                return false;
            }
            Option option = (Option) other;
            return Intrinsics.m123810e(this.label, option.label) && this.isSelected == option.isSelected && Intrinsics.m123810e(this.optionValue, option.optionValue) && Intrinsics.m123810e(this.description, option.description) && Intrinsics.m123810e(this.clickStreamAnalytics, option.clickStreamAnalytics) && Intrinsics.m123810e(this.__typename, option.__typename);
        }

        /* renamed from: f, reason: from getter */
        public final String getOptionValue() {
            return this.optionValue;
        }

        @NotNull
        /* renamed from: g, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        /* renamed from: h, reason: from getter */
        public final boolean getIsSelected() {
            return this.isSelected;
        }

        public int hashCode() {
            String str = this.label;
            int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + Boolean.hashCode(this.isSelected)) * 31;
            String str2 = this.optionValue;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.description;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.clickStreamAnalytics;
            return ((iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31) + this.__typename.hashCode();
        }

        @NotNull
        public String toString() {
            return "Option(label=" + this.label + ", isSelected=" + this.isSelected + ", optionValue=" + this.optionValue + ", description=" + this.description + ", clickStreamAnalytics=" + this.clickStreamAnalytics + ", __typename=" + this.__typename + ")";
        }
    }

    /* compiled from: SortAndFilterFragment.kt */
    @Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0087\b\u0018\u00002\u00020\u0001B_\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0010\u000e\u001a\u00020\u0002¢\u0006\u0004\b\u000f\u0010\u0010Jz\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00022\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0011\u0010\u001c\u0012\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001d\u0010\u0014R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u001c\u001a\u0004\b!\u0010\u0014R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\u001c\u001a\u0004\b#\u0010\u0014R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b$\u0010&R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b'\u0010\u001c\u001a\u0004\b(\u0010\u0014R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b#\u0010\u001c\u001a\u0004\b'\u0010\u0014R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001c\u001a\u0004\b\"\u0010\u0014R\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b)\u0010+R\u0017\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b(\u0010\u001c\u001a\u0004\b,\u0010\u0014¨\u0006-"}, m122960d2 = {"Lf00/m1$c;", "", "", "name", "title", PillElement.JSON_PROPERTY_LABEL, "Lf00/m1$a;", "graphic", "submittedAnalytics", "initiatedAnalytics", "clickStreamAnalytics", "", "Lf00/m1$b;", UrlParamsAndKeys.optionsParam, "__typename", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lf00/m1$a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lf00/m1$a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)Lf00/m1$c;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "g", "getName$annotations", "()V", "b", "j", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PhoneLaunchActivity.TAG, "d", "Lf00/m1$a;", "()Lf00/m1$a;", "e", "i", "h", "Ljava/util/List;", "()Ljava/util/List;", "k", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: f00.m1$c, reason: from toString */
    public static final /* data */ class SortAndFilter {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String name;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String title;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String label;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final Graphic graphic;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final String submittedAnalytics;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final String initiatedAnalytics;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        public final String clickStreamAnalytics;

        /* renamed from: h, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Option> options;

        /* renamed from: i, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        public SortAndFilter(@NotNull String name, @NotNull String title, String str, Graphic graphic, String str2, String str3, String str4, @NotNull List<Option> options, @NotNull String __typename) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(options, "options");
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.name = name;
            this.title = title;
            this.label = str;
            this.graphic = graphic;
            this.submittedAnalytics = str2;
            this.initiatedAnalytics = str3;
            this.clickStreamAnalytics = str4;
            this.options = options;
            this.__typename = __typename;
        }

        /* renamed from: b */
        public static /* synthetic */ SortAndFilter m77686b(SortAndFilter sortAndFilter, String str, String str2, String str3, Graphic graphic, String str4, String str5, String str6, List list, String str7, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = sortAndFilter.name;
            }
            if ((i14 & 2) != 0) {
                str2 = sortAndFilter.title;
            }
            if ((i14 & 4) != 0) {
                str3 = sortAndFilter.label;
            }
            if ((i14 & 8) != 0) {
                graphic = sortAndFilter.graphic;
            }
            if ((i14 & 16) != 0) {
                str4 = sortAndFilter.submittedAnalytics;
            }
            if ((i14 & 32) != 0) {
                str5 = sortAndFilter.initiatedAnalytics;
            }
            if ((i14 & 64) != 0) {
                str6 = sortAndFilter.clickStreamAnalytics;
            }
            if ((i14 & 128) != 0) {
                list = sortAndFilter.options;
            }
            if ((i14 & 256) != 0) {
                str7 = sortAndFilter.__typename;
            }
            List list2 = list;
            String str8 = str7;
            String str9 = str5;
            String str10 = str6;
            String str11 = str4;
            String str12 = str3;
            return sortAndFilter.m77687a(str, str2, str12, graphic, str11, str9, str10, list2, str8);
        }

        @NotNull
        /* renamed from: a */
        public final SortAndFilter m77687a(@NotNull String name, @NotNull String title, String label, Graphic graphic, String submittedAnalytics, String initiatedAnalytics, String clickStreamAnalytics, @NotNull List<Option> options, @NotNull String __typename) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(options, "options");
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            return new SortAndFilter(name, title, label, graphic, submittedAnalytics, initiatedAnalytics, clickStreamAnalytics, options, __typename);
        }

        /* renamed from: c, reason: from getter */
        public final String getClickStreamAnalytics() {
            return this.clickStreamAnalytics;
        }

        /* renamed from: d, reason: from getter */
        public final Graphic getGraphic() {
            return this.graphic;
        }

        /* renamed from: e, reason: from getter */
        public final String getInitiatedAnalytics() {
            return this.initiatedAnalytics;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SortAndFilter)) {
                return false;
            }
            SortAndFilter sortAndFilter = (SortAndFilter) other;
            return Intrinsics.m123810e(this.name, sortAndFilter.name) && Intrinsics.m123810e(this.title, sortAndFilter.title) && Intrinsics.m123810e(this.label, sortAndFilter.label) && Intrinsics.m123810e(this.graphic, sortAndFilter.graphic) && Intrinsics.m123810e(this.submittedAnalytics, sortAndFilter.submittedAnalytics) && Intrinsics.m123810e(this.initiatedAnalytics, sortAndFilter.initiatedAnalytics) && Intrinsics.m123810e(this.clickStreamAnalytics, sortAndFilter.clickStreamAnalytics) && Intrinsics.m123810e(this.options, sortAndFilter.options) && Intrinsics.m123810e(this.__typename, sortAndFilter.__typename);
        }

        /* renamed from: f, reason: from getter */
        public final String getLabel() {
            return this.label;
        }

        @NotNull
        /* renamed from: g, reason: from getter */
        public final String getName() {
            return this.name;
        }

        @NotNull
        /* renamed from: h */
        public final List<Option> m77693h() {
            return this.options;
        }

        public int hashCode() {
            int iHashCode = ((this.name.hashCode() * 31) + this.title.hashCode()) * 31;
            String str = this.label;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            Graphic graphic = this.graphic;
            int iHashCode3 = (iHashCode2 + (graphic == null ? 0 : graphic.hashCode())) * 31;
            String str2 = this.submittedAnalytics;
            int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.initiatedAnalytics;
            int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.clickStreamAnalytics;
            return ((((iHashCode5 + (str4 != null ? str4.hashCode() : 0)) * 31) + this.options.hashCode()) * 31) + this.__typename.hashCode();
        }

        /* renamed from: i, reason: from getter */
        public final String getSubmittedAnalytics() {
            return this.submittedAnalytics;
        }

        @NotNull
        /* renamed from: j, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @NotNull
        /* renamed from: k, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        @NotNull
        public String toString() {
            return "SortAndFilter(name=" + this.name + ", title=" + this.title + ", label=" + this.label + ", graphic=" + this.graphic + ", submittedAnalytics=" + this.submittedAnalytics + ", initiatedAnalytics=" + this.initiatedAnalytics + ", clickStreamAnalytics=" + this.clickStreamAnalytics + ", options=" + this.options + ", __typename=" + this.__typename + ")";
        }
    }

    public SortAndFilterFragment(@NotNull List<SortAndFilter> sortAndFilter, @NotNull String __typename) {
        Intrinsics.checkNotNullParameter(sortAndFilter, "sortAndFilter");
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.sortAndFilter = sortAndFilter;
        this.__typename = __typename;
    }

    @NotNull
    /* renamed from: a */
    public final List<SortAndFilter> m77674a() {
        return this.sortAndFilter;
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
        if (!(other instanceof SortAndFilterFragment)) {
            return false;
        }
        SortAndFilterFragment sortAndFilterFragment = (SortAndFilterFragment) other;
        return Intrinsics.m123810e(this.sortAndFilter, sortAndFilterFragment.sortAndFilter) && Intrinsics.m123810e(this.__typename, sortAndFilterFragment.__typename);
    }

    public int hashCode() {
        return (this.sortAndFilter.hashCode() * 31) + this.__typename.hashCode();
    }

    @NotNull
    public String toString() {
        return "SortAndFilterFragment(sortAndFilter=" + this.sortAndFilter + ", __typename=" + this.__typename + ")";
    }
}
