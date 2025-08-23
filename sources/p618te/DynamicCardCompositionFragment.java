package p618te;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.o35;
import org.jetbrains.annotations.NotNull;

/* compiled from: DynamicCardCompositionFragment.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0016\b\u0087\b\u0018\u00002\u00020\u0001:\t\u001d\u0019(!+\u001f\u001b&$B9\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b\u0019\u0010#R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b\u001d\u0010*¨\u0006,"}, m122960d2 = {"Lte/a1;", "Lma/m0;", "Lte/a1$e;", "rating", "Lte/a1$d;", "progressBar", "Lte/a1$h;", "stepIndicator", "Lte/a1$f;", "starRatingAndDetails", "Lte/a1$i;", "title", "<init>", "(Lte/a1$e;Lte/a1$d;Lte/a1$h;Lte/a1$f;Lte/a1$i;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lte/a1$e;", "b", "()Lte/a1$e;", "e", "Lte/a1$d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lte/a1$d;", PhoneLaunchActivity.TAG, "Lte/a1$h;", "()Lte/a1$h;", "g", "Lte/a1$f;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lte/a1$f;", "h", "Lte/a1$i;", "()Lte/a1$i;", "i", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: te.a1, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class DynamicCardCompositionFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final Rating rating;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final ProgressBar progressBar;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final StepIndicator stepIndicator;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final StarRatingAndDetails starRatingAndDetails;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final Title title;

    /* compiled from: DynamicCardCompositionFragment.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\rR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0015\u0010\rR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0018\u0010\u001bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0016\u001a\u0004\b\u0019\u0010\rR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0016\u001a\u0004\b\u001c\u0010\rR\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u001d\u0010\r¨\u0006\u001e"}, m122960d2 = {"Lte/a1$a;", "", "", "__typename", Constants.HOTEL_FILTER_ACCESSIBILITY, "Lte/a1$b;", "graphic", "size", TextNodeElement.JSON_PROPERTY_TEXT, "theme", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lte/a1$b;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PhoneLaunchActivity.TAG, "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lte/a1$b;", "()Lte/a1$b;", "d", "e", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: te.a1$a, reason: from toString */
    public static final /* data */ class Badge {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String accessibility;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final Graphic graphic;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final String size;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final String text;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final String theme;

        public Badge(@NotNull String __typename, String str, Graphic graphic, String str2, String str3, String str4) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.accessibility = str;
            this.graphic = graphic;
            this.size = str2;
            this.text = str3;
            this.theme = str4;
        }

        /* renamed from: a, reason: from getter */
        public final String getAccessibility() {
            return this.accessibility;
        }

        /* renamed from: b, reason: from getter */
        public final Graphic getGraphic() {
            return this.graphic;
        }

        /* renamed from: c, reason: from getter */
        public final String getSize() {
            return this.size;
        }

        /* renamed from: d, reason: from getter */
        public final String getText() {
            return this.text;
        }

        /* renamed from: e, reason: from getter */
        public final String getTheme() {
            return this.theme;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Badge)) {
                return false;
            }
            Badge badge = (Badge) other;
            return Intrinsics.m123810e(this.__typename, badge.__typename) && Intrinsics.m123810e(this.accessibility, badge.accessibility) && Intrinsics.m123810e(this.graphic, badge.graphic) && Intrinsics.m123810e(this.size, badge.size) && Intrinsics.m123810e(this.text, badge.text) && Intrinsics.m123810e(this.theme, badge.theme);
        }

        @NotNull
        /* renamed from: f, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            String str = this.accessibility;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            Graphic graphic = this.graphic;
            int iHashCode3 = (iHashCode2 + (graphic == null ? 0 : graphic.hashCode())) * 31;
            String str2 = this.size;
            int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.text;
            int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.theme;
            return iHashCode5 + (str4 != null ? str4.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Badge(__typename=" + this.__typename + ", accessibility=" + this.accessibility + ", graphic=" + this.graphic + ", size=" + this.size + ", text=" + this.text + ", theme=" + this.theme + ")";
        }
    }

    /* compiled from: DynamicCardCompositionFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lte/a1$b;", "", "", "__typename", "Lte/q3;", "vacIcon", "<init>", "(Ljava/lang/String;Lte/q3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lte/q3;", "()Lte/q3;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: te.a1$b, reason: from toString */
    public static final /* data */ class Graphic {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final VacIcon vacIcon;

        public Graphic(@NotNull String __typename, VacIcon vacIcon) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.vacIcon = vacIcon;
        }

        /* renamed from: a, reason: from getter */
        public final VacIcon getVacIcon() {
            return this.vacIcon;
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
            return Intrinsics.m123810e(this.__typename, graphic.__typename) && Intrinsics.m123810e(this.vacIcon, graphic.vacIcon);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            VacIcon vacIcon = this.vacIcon;
            return iHashCode + (vacIcon == null ? 0 : vacIcon.hashCode());
        }

        @NotNull
        public String toString() {
            return "Graphic(__typename=" + this.__typename + ", vacIcon=" + this.vacIcon + ")";
        }
    }

    /* compiled from: DynamicCardCompositionFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lte/a1$c;", "", "", "__typename", "Lte/w1;", "egdsProgressBar", "<init>", "(Ljava/lang/String;Lte/w1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lte/w1;", "()Lte/w1;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: te.a1$c, reason: from toString */
    public static final /* data */ class ProgressBar1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsProgressBar egdsProgressBar;

        public ProgressBar1(@NotNull String __typename, @NotNull EgdsProgressBar egdsProgressBar) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsProgressBar, "egdsProgressBar");
            this.__typename = __typename;
            this.egdsProgressBar = egdsProgressBar;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsProgressBar getEgdsProgressBar() {
            return this.egdsProgressBar;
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
            if (!(other instanceof ProgressBar1)) {
                return false;
            }
            ProgressBar1 progressBar1 = (ProgressBar1) other;
            return Intrinsics.m123810e(this.__typename, progressBar1.__typename) && Intrinsics.m123810e(this.egdsProgressBar, progressBar1.egdsProgressBar);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsProgressBar.hashCode();
        }

        @NotNull
        public String toString() {
            return "ProgressBar1(__typename=" + this.__typename + ", egdsProgressBar=" + this.egdsProgressBar + ")";
        }
    }

    /* compiled from: DynamicCardCompositionFragment.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lte/a1$d;", "", "Lte/a1$c;", "progressBar", "Lmd0/o35;", "theme", "<init>", "(Lte/a1$c;Lmd0/o35;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lte/a1$c;", "()Lte/a1$c;", "b", "Lmd0/o35;", "()Lmd0/o35;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: te.a1$d, reason: from toString */
    public static final /* data */ class ProgressBar {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final ProgressBar1 progressBar;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final o35 theme;

        public ProgressBar(@NotNull ProgressBar1 progressBar, o35 o35Var) {
            Intrinsics.checkNotNullParameter(progressBar, "progressBar");
            this.progressBar = progressBar;
            this.theme = o35Var;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ProgressBar1 getProgressBar() {
            return this.progressBar;
        }

        /* renamed from: b, reason: from getter */
        public final o35 getTheme() {
            return this.theme;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ProgressBar)) {
                return false;
            }
            ProgressBar progressBar = (ProgressBar) other;
            return Intrinsics.m123810e(this.progressBar, progressBar.progressBar) && this.theme == progressBar.theme;
        }

        public int hashCode() {
            int iHashCode = this.progressBar.hashCode() * 31;
            o35 o35Var = this.theme;
            return iHashCode + (o35Var == null ? 0 : o35Var.hashCode());
        }

        @NotNull
        public String toString() {
            return "ProgressBar(progressBar=" + this.progressBar + ", theme=" + this.theme + ")";
        }
    }

    /* compiled from: DynamicCardCompositionFragment.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\rR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0019\u001a\u0004\b\u001a\u0010\rR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0019\u001a\u0004\b\u001c\u0010\rR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001b\u0010\u001e¨\u0006\u001f"}, m122960d2 = {"Lte/a1$e;", "", "Lte/a1$a;", "badge", "", IconElement.JSON_PROPERTY_ICON, "primary", "secondary", "", "rating", "<init>", "(Lte/a1$a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;D)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lte/a1$a;", "()Lte/a1$a;", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "e", "D", "()D", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: te.a1$e, reason: from toString */
    public static final /* data */ class Rating {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final Badge badge;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String icon;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String primary;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final String secondary;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final double rating;

        public Rating(Badge badge, String str, String str2, String str3, double d14) {
            this.badge = badge;
            this.icon = str;
            this.primary = str2;
            this.secondary = str3;
            this.rating = d14;
        }

        /* renamed from: a, reason: from getter */
        public final Badge getBadge() {
            return this.badge;
        }

        /* renamed from: b, reason: from getter */
        public final String getIcon() {
            return this.icon;
        }

        /* renamed from: c, reason: from getter */
        public final String getPrimary() {
            return this.primary;
        }

        /* renamed from: d, reason: from getter */
        public final double getRating() {
            return this.rating;
        }

        /* renamed from: e, reason: from getter */
        public final String getSecondary() {
            return this.secondary;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Rating)) {
                return false;
            }
            Rating rating = (Rating) other;
            return Intrinsics.m123810e(this.badge, rating.badge) && Intrinsics.m123810e(this.icon, rating.icon) && Intrinsics.m123810e(this.primary, rating.primary) && Intrinsics.m123810e(this.secondary, rating.secondary) && Double.compare(this.rating, rating.rating) == 0;
        }

        public int hashCode() {
            Badge badge = this.badge;
            int iHashCode = (badge == null ? 0 : badge.hashCode()) * 31;
            String str = this.icon;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.primary;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.secondary;
            return ((iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31) + Double.hashCode(this.rating);
        }

        @NotNull
        public String toString() {
            return "Rating(badge=" + this.badge + ", icon=" + this.icon + ", primary=" + this.primary + ", secondary=" + this.secondary + ", rating=" + this.rating + ")";
        }
    }

    /* compiled from: DynamicCardCompositionFragment.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u0019\u0010\u000b¨\u0006\u001a"}, m122960d2 = {"Lte/a1$f;", "", "", "fractionRating", "numberReviews", "", "rating", "secondLine", "<init>", "(Ljava/lang/String;Ljava/lang/String;DLjava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "D", "()D", "d", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: te.a1$f, reason: from toString */
    public static final /* data */ class StarRatingAndDetails {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String fractionRating;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String numberReviews;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final double rating;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final String secondLine;

        public StarRatingAndDetails(String str, @NotNull String numberReviews, double d14, String str2) {
            Intrinsics.checkNotNullParameter(numberReviews, "numberReviews");
            this.fractionRating = str;
            this.numberReviews = numberReviews;
            this.rating = d14;
            this.secondLine = str2;
        }

        /* renamed from: a, reason: from getter */
        public final String getFractionRating() {
            return this.fractionRating;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getNumberReviews() {
            return this.numberReviews;
        }

        /* renamed from: c, reason: from getter */
        public final double getRating() {
            return this.rating;
        }

        /* renamed from: d, reason: from getter */
        public final String getSecondLine() {
            return this.secondLine;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof StarRatingAndDetails)) {
                return false;
            }
            StarRatingAndDetails starRatingAndDetails = (StarRatingAndDetails) other;
            return Intrinsics.m123810e(this.fractionRating, starRatingAndDetails.fractionRating) && Intrinsics.m123810e(this.numberReviews, starRatingAndDetails.numberReviews) && Double.compare(this.rating, starRatingAndDetails.rating) == 0 && Intrinsics.m123810e(this.secondLine, starRatingAndDetails.secondLine);
        }

        public int hashCode() {
            String str = this.fractionRating;
            int iHashCode = (((((str == null ? 0 : str.hashCode()) * 31) + this.numberReviews.hashCode()) * 31) + Double.hashCode(this.rating)) * 31;
            String str2 = this.secondLine;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "StarRatingAndDetails(fractionRating=" + this.fractionRating + ", numberReviews=" + this.numberReviews + ", rating=" + this.rating + ", secondLine=" + this.secondLine + ")";
        }
    }

    /* compiled from: DynamicCardCompositionFragment.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lte/a1$g;", "", "", "primary", "secondary", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: te.a1$g, reason: from toString */
    public static final /* data */ class Step {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String primary;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String secondary;

        public Step(@NotNull String primary, String str) {
            Intrinsics.checkNotNullParameter(primary, "primary");
            this.primary = primary;
            this.secondary = str;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getPrimary() {
            return this.primary;
        }

        /* renamed from: b, reason: from getter */
        public final String getSecondary() {
            return this.secondary;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Step)) {
                return false;
            }
            Step step = (Step) other;
            return Intrinsics.m123810e(this.primary, step.primary) && Intrinsics.m123810e(this.secondary, step.secondary);
        }

        public int hashCode() {
            int iHashCode = this.primary.hashCode() * 31;
            String str = this.secondary;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return "Step(primary=" + this.primary + ", secondary=" + this.secondary + ")";
        }
    }

    /* compiled from: DynamicCardCompositionFragment.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\rR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lte/a1$h;", "", "", "activeStep", "", "Lte/a1$g;", "steps", "<init>", "(ILjava/util/List;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "b", "Ljava/util/List;", "()Ljava/util/List;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: te.a1$h, reason: from toString */
    public static final /* data */ class StepIndicator {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final int activeStep;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Step> steps;

        public StepIndicator(int i14, @NotNull List<Step> steps) {
            Intrinsics.checkNotNullParameter(steps, "steps");
            this.activeStep = i14;
            this.steps = steps;
        }

        /* renamed from: a, reason: from getter */
        public final int getActiveStep() {
            return this.activeStep;
        }

        @NotNull
        /* renamed from: b */
        public final List<Step> m225406b() {
            return this.steps;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof StepIndicator)) {
                return false;
            }
            StepIndicator stepIndicator = (StepIndicator) other;
            return this.activeStep == stepIndicator.activeStep && Intrinsics.m123810e(this.steps, stepIndicator.steps);
        }

        public int hashCode() {
            return (Integer.hashCode(this.activeStep) * 31) + this.steps.hashCode();
        }

        @NotNull
        public String toString() {
            return "StepIndicator(activeStep=" + this.activeStep + ", steps=" + this.steps + ")";
        }
    }

    /* compiled from: DynamicCardCompositionFragment.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lte/a1$i;", "", "", "heading", "subHeading", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: te.a1$i, reason: from toString */
    public static final /* data */ class Title {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String heading;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String subHeading;

        public Title(@NotNull String heading, String str) {
            Intrinsics.checkNotNullParameter(heading, "heading");
            this.heading = heading;
            this.subHeading = str;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getHeading() {
            return this.heading;
        }

        /* renamed from: b, reason: from getter */
        public final String getSubHeading() {
            return this.subHeading;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Title)) {
                return false;
            }
            Title title = (Title) other;
            return Intrinsics.m123810e(this.heading, title.heading) && Intrinsics.m123810e(this.subHeading, title.subHeading);
        }

        public int hashCode() {
            int iHashCode = this.heading.hashCode() * 31;
            String str = this.subHeading;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return "Title(heading=" + this.heading + ", subHeading=" + this.subHeading + ")";
        }
    }

    public DynamicCardCompositionFragment(Rating rating, ProgressBar progressBar, StepIndicator stepIndicator, StarRatingAndDetails starRatingAndDetails, Title title) {
        this.rating = rating;
        this.progressBar = progressBar;
        this.stepIndicator = stepIndicator;
        this.starRatingAndDetails = starRatingAndDetails;
        this.title = title;
    }

    /* renamed from: a, reason: from getter */
    public final ProgressBar getProgressBar() {
        return this.progressBar;
    }

    /* renamed from: b, reason: from getter */
    public final Rating getRating() {
        return this.rating;
    }

    /* renamed from: c, reason: from getter */
    public final StarRatingAndDetails getStarRatingAndDetails() {
        return this.starRatingAndDetails;
    }

    /* renamed from: d, reason: from getter */
    public final StepIndicator getStepIndicator() {
        return this.stepIndicator;
    }

    /* renamed from: e, reason: from getter */
    public final Title getTitle() {
        return this.title;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DynamicCardCompositionFragment)) {
            return false;
        }
        DynamicCardCompositionFragment dynamicCardCompositionFragment = (DynamicCardCompositionFragment) other;
        return Intrinsics.m123810e(this.rating, dynamicCardCompositionFragment.rating) && Intrinsics.m123810e(this.progressBar, dynamicCardCompositionFragment.progressBar) && Intrinsics.m123810e(this.stepIndicator, dynamicCardCompositionFragment.stepIndicator) && Intrinsics.m123810e(this.starRatingAndDetails, dynamicCardCompositionFragment.starRatingAndDetails) && Intrinsics.m123810e(this.title, dynamicCardCompositionFragment.title);
    }

    public int hashCode() {
        Rating rating = this.rating;
        int iHashCode = (rating == null ? 0 : rating.hashCode()) * 31;
        ProgressBar progressBar = this.progressBar;
        int iHashCode2 = (iHashCode + (progressBar == null ? 0 : progressBar.hashCode())) * 31;
        StepIndicator stepIndicator = this.stepIndicator;
        int iHashCode3 = (iHashCode2 + (stepIndicator == null ? 0 : stepIndicator.hashCode())) * 31;
        StarRatingAndDetails starRatingAndDetails = this.starRatingAndDetails;
        int iHashCode4 = (iHashCode3 + (starRatingAndDetails == null ? 0 : starRatingAndDetails.hashCode())) * 31;
        Title title = this.title;
        return iHashCode4 + (title != null ? title.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "DynamicCardCompositionFragment(rating=" + this.rating + ", progressBar=" + this.progressBar + ", stepIndicator=" + this.stepIndicator + ", starRatingAndDetails=" + this.starRatingAndDetails + ", title=" + this.title + ")";
    }
}
