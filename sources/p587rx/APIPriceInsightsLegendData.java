package p587rx;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: APIPriceInsightsLegendData.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0086\b\u0018\u00002\u00020\u0001:\u0004\u001a\u001e\u0018#B9\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00048\u0006¢\u0006\f\n\u0004\b \u0010\u001d\u001a\u0004\b\u0018\u0010\u001fR\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$¨\u0006%"}, m122960d2 = {"Lrx/j4;", "Lma/m0;", "Lrx/j4$a;", "averagePriceLabel", "", "Lrx/j4$b;", "horizontalLabels", "Lrx/j4$d;", "verticalLabels", "Lrx/j4$c;", "pinLabel", "<init>", "(Lrx/j4$a;Ljava/util/List;Ljava/util/List;Lrx/j4$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lrx/j4$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lrx/j4$a;", "e", "Ljava/util/List;", "b", "()Ljava/util/List;", PhoneLaunchActivity.TAG, "g", "Lrx/j4$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lrx/j4$c;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: rx.j4, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class APIPriceInsightsLegendData implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final AveragePriceLabel averagePriceLabel;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final List<HorizontalLabel> horizontalLabels;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<VerticalLabel> verticalLabels;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final PinLabel pinLabel;

    /* compiled from: APIPriceInsightsLegendData.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrx/j4$a;", "", "", "__typename", "Lrx/f0;", "aPIPriceInsightLegendLabel", "<init>", "(Ljava/lang/String;Lrx/f0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lrx/f0;", "()Lrx/f0;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rx.j4$a, reason: from toString */
    public static final /* data */ class AveragePriceLabel {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final APIPriceInsightLegendLabel aPIPriceInsightLegendLabel;

        public AveragePriceLabel(@NotNull String __typename, @NotNull APIPriceInsightLegendLabel aPIPriceInsightLegendLabel) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(aPIPriceInsightLegendLabel, "aPIPriceInsightLegendLabel");
            this.__typename = __typename;
            this.aPIPriceInsightLegendLabel = aPIPriceInsightLegendLabel;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final APIPriceInsightLegendLabel getAPIPriceInsightLegendLabel() {
            return this.aPIPriceInsightLegendLabel;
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
            if (!(other instanceof AveragePriceLabel)) {
                return false;
            }
            AveragePriceLabel averagePriceLabel = (AveragePriceLabel) other;
            return Intrinsics.m123810e(this.__typename, averagePriceLabel.__typename) && Intrinsics.m123810e(this.aPIPriceInsightLegendLabel, averagePriceLabel.aPIPriceInsightLegendLabel);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.aPIPriceInsightLegendLabel.hashCode();
        }

        @NotNull
        public String toString() {
            return "AveragePriceLabel(__typename=" + this.__typename + ", aPIPriceInsightLegendLabel=" + this.aPIPriceInsightLegendLabel + ")";
        }
    }

    /* compiled from: APIPriceInsightsLegendData.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrx/j4$b;", "", "", "__typename", "Lrx/f0;", "aPIPriceInsightLegendLabel", "<init>", "(Ljava/lang/String;Lrx/f0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lrx/f0;", "()Lrx/f0;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rx.j4$b, reason: from toString */
    public static final /* data */ class HorizontalLabel {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final APIPriceInsightLegendLabel aPIPriceInsightLegendLabel;

        public HorizontalLabel(@NotNull String __typename, @NotNull APIPriceInsightLegendLabel aPIPriceInsightLegendLabel) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(aPIPriceInsightLegendLabel, "aPIPriceInsightLegendLabel");
            this.__typename = __typename;
            this.aPIPriceInsightLegendLabel = aPIPriceInsightLegendLabel;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final APIPriceInsightLegendLabel getAPIPriceInsightLegendLabel() {
            return this.aPIPriceInsightLegendLabel;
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
            if (!(other instanceof HorizontalLabel)) {
                return false;
            }
            HorizontalLabel horizontalLabel = (HorizontalLabel) other;
            return Intrinsics.m123810e(this.__typename, horizontalLabel.__typename) && Intrinsics.m123810e(this.aPIPriceInsightLegendLabel, horizontalLabel.aPIPriceInsightLegendLabel);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.aPIPriceInsightLegendLabel.hashCode();
        }

        @NotNull
        public String toString() {
            return "HorizontalLabel(__typename=" + this.__typename + ", aPIPriceInsightLegendLabel=" + this.aPIPriceInsightLegendLabel + ")";
        }
    }

    /* compiled from: APIPriceInsightsLegendData.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lrx/j4$c;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rx.j4$c, reason: from toString */
    public static final /* data */ class PinLabel {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String text;

        public PinLabel(@NotNull String text) {
            Intrinsics.checkNotNullParameter(text, "text");
            this.text = text;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PinLabel) && Intrinsics.m123810e(this.text, ((PinLabel) other).text);
        }

        public int hashCode() {
            return this.text.hashCode();
        }

        @NotNull
        public String toString() {
            return "PinLabel(text=" + this.text + ")";
        }
    }

    /* compiled from: APIPriceInsightsLegendData.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrx/j4$d;", "", "", "__typename", "Lrx/f0;", "aPIPriceInsightLegendLabel", "<init>", "(Ljava/lang/String;Lrx/f0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lrx/f0;", "()Lrx/f0;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rx.j4$d, reason: from toString */
    public static final /* data */ class VerticalLabel {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final APIPriceInsightLegendLabel aPIPriceInsightLegendLabel;

        public VerticalLabel(@NotNull String __typename, @NotNull APIPriceInsightLegendLabel aPIPriceInsightLegendLabel) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(aPIPriceInsightLegendLabel, "aPIPriceInsightLegendLabel");
            this.__typename = __typename;
            this.aPIPriceInsightLegendLabel = aPIPriceInsightLegendLabel;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final APIPriceInsightLegendLabel getAPIPriceInsightLegendLabel() {
            return this.aPIPriceInsightLegendLabel;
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
            if (!(other instanceof VerticalLabel)) {
                return false;
            }
            VerticalLabel verticalLabel = (VerticalLabel) other;
            return Intrinsics.m123810e(this.__typename, verticalLabel.__typename) && Intrinsics.m123810e(this.aPIPriceInsightLegendLabel, verticalLabel.aPIPriceInsightLegendLabel);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.aPIPriceInsightLegendLabel.hashCode();
        }

        @NotNull
        public String toString() {
            return "VerticalLabel(__typename=" + this.__typename + ", aPIPriceInsightLegendLabel=" + this.aPIPriceInsightLegendLabel + ")";
        }
    }

    public APIPriceInsightsLegendData(AveragePriceLabel averagePriceLabel, List<HorizontalLabel> list, @NotNull List<VerticalLabel> verticalLabels, PinLabel pinLabel) {
        Intrinsics.checkNotNullParameter(verticalLabels, "verticalLabels");
        this.averagePriceLabel = averagePriceLabel;
        this.horizontalLabels = list;
        this.verticalLabels = verticalLabels;
        this.pinLabel = pinLabel;
    }

    /* renamed from: a, reason: from getter */
    public final AveragePriceLabel getAveragePriceLabel() {
        return this.averagePriceLabel;
    }

    /* renamed from: b */
    public final List<HorizontalLabel> m208446b() {
        return this.horizontalLabels;
    }

    /* renamed from: c, reason: from getter */
    public final PinLabel getPinLabel() {
        return this.pinLabel;
    }

    @NotNull
    /* renamed from: d */
    public final List<VerticalLabel> m208448d() {
        return this.verticalLabels;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof APIPriceInsightsLegendData)) {
            return false;
        }
        APIPriceInsightsLegendData aPIPriceInsightsLegendData = (APIPriceInsightsLegendData) other;
        return Intrinsics.m123810e(this.averagePriceLabel, aPIPriceInsightsLegendData.averagePriceLabel) && Intrinsics.m123810e(this.horizontalLabels, aPIPriceInsightsLegendData.horizontalLabels) && Intrinsics.m123810e(this.verticalLabels, aPIPriceInsightsLegendData.verticalLabels) && Intrinsics.m123810e(this.pinLabel, aPIPriceInsightsLegendData.pinLabel);
    }

    public int hashCode() {
        AveragePriceLabel averagePriceLabel = this.averagePriceLabel;
        int iHashCode = (averagePriceLabel == null ? 0 : averagePriceLabel.hashCode()) * 31;
        List<HorizontalLabel> list = this.horizontalLabels;
        int iHashCode2 = (((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + this.verticalLabels.hashCode()) * 31;
        PinLabel pinLabel = this.pinLabel;
        return iHashCode2 + (pinLabel != null ? pinLabel.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "APIPriceInsightsLegendData(averagePriceLabel=" + this.averagePriceLabel + ", horizontalLabels=" + this.horizontalLabels + ", verticalLabels=" + this.verticalLabels + ", pinLabel=" + this.pinLabel + ")";
    }
}
