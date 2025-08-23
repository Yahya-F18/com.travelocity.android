package p587rx;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: APIPriceInsightsGraphBasedContent.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0086\b\u0018\u00002\u00020\u0001:\u0005\u001f'\u001d,!BY\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010\u0017R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b$\u0010\"\u001a\u0004\b!\u0010\u0017R\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b#\u0010\"\u001a\u0004\b\u001d\u0010\u0017R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u001f\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b)\u0010&\u001a\u0004\b$\u0010(R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b%\u00100¨\u00061"}, m122960d2 = {"Lrx/h3;", "Lma/m0;", "Lrx/h3$a;", Constants.HOTEL_FILTER_ACCESSIBILITY, "", "totalHorizontalPoints", "minValue", "maxValue", "", "Lrx/h3$b;", "data", "Lrx/h3$d;", "shading", "Lrx/h3$c;", "legend", "Lrx/h3$e;", "trackingToggleActionData", "<init>", "(Lrx/h3$a;IIILjava/util/List;Ljava/util/List;Lrx/h3$c;Lrx/h3$e;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lrx/h3$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lrx/h3$a;", "e", "I", "g", PhoneLaunchActivity.TAG, "h", "Ljava/util/List;", "b", "()Ljava/util/List;", "i", "j", "Lrx/h3$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lrx/h3$c;", "k", "Lrx/h3$e;", "()Lrx/h3$e;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: rx.h3, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class APIPriceInsightsGraphBasedContent implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final Accessibility accessibility;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final int totalHorizontalPoints;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final int minValue;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final int maxValue;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Data> data;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final List<Shading> shading;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final Legend legend;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final TrackingToggleActionData trackingToggleActionData;

    /* compiled from: APIPriceInsightsGraphBasedContent.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrx/h3$a;", "", "", "__typename", "Lrx/a;", "aPIClientAccessibility", "<init>", "(Ljava/lang/String;Lrx/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lrx/a;", "()Lrx/a;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rx.h3$a, reason: from toString */
    public static final /* data */ class Accessibility {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final APIClientAccessibility aPIClientAccessibility;

        public Accessibility(@NotNull String __typename, @NotNull APIClientAccessibility aPIClientAccessibility) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(aPIClientAccessibility, "aPIClientAccessibility");
            this.__typename = __typename;
            this.aPIClientAccessibility = aPIClientAccessibility;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final APIClientAccessibility getAPIClientAccessibility() {
            return this.aPIClientAccessibility;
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
            if (!(other instanceof Accessibility)) {
                return false;
            }
            Accessibility accessibility = (Accessibility) other;
            return Intrinsics.m123810e(this.__typename, accessibility.__typename) && Intrinsics.m123810e(this.aPIClientAccessibility, accessibility.aPIClientAccessibility);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.aPIClientAccessibility.hashCode();
        }

        @NotNull
        public String toString() {
            return "Accessibility(__typename=" + this.__typename + ", aPIClientAccessibility=" + this.aPIClientAccessibility + ")";
        }
    }

    /* compiled from: APIPriceInsightsGraphBasedContent.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrx/h3$b;", "", "", "__typename", "Lrx/o3;", "aPIPriceInsightsGraphData", "<init>", "(Ljava/lang/String;Lrx/o3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lrx/o3;", "()Lrx/o3;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rx.h3$b, reason: from toString */
    public static final /* data */ class Data {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final APIPriceInsightsGraphData aPIPriceInsightsGraphData;

        public Data(@NotNull String __typename, @NotNull APIPriceInsightsGraphData aPIPriceInsightsGraphData) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(aPIPriceInsightsGraphData, "aPIPriceInsightsGraphData");
            this.__typename = __typename;
            this.aPIPriceInsightsGraphData = aPIPriceInsightsGraphData;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final APIPriceInsightsGraphData getAPIPriceInsightsGraphData() {
            return this.aPIPriceInsightsGraphData;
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
            if (!(other instanceof Data)) {
                return false;
            }
            Data data = (Data) other;
            return Intrinsics.m123810e(this.__typename, data.__typename) && Intrinsics.m123810e(this.aPIPriceInsightsGraphData, data.aPIPriceInsightsGraphData);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.aPIPriceInsightsGraphData.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(__typename=" + this.__typename + ", aPIPriceInsightsGraphData=" + this.aPIPriceInsightsGraphData + ")";
        }
    }

    /* compiled from: APIPriceInsightsGraphBasedContent.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrx/h3$c;", "", "", "__typename", "Lrx/j4;", "aPIPriceInsightsLegendData", "<init>", "(Ljava/lang/String;Lrx/j4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lrx/j4;", "()Lrx/j4;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rx.h3$c, reason: from toString */
    public static final /* data */ class Legend {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final APIPriceInsightsLegendData aPIPriceInsightsLegendData;

        public Legend(@NotNull String __typename, @NotNull APIPriceInsightsLegendData aPIPriceInsightsLegendData) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(aPIPriceInsightsLegendData, "aPIPriceInsightsLegendData");
            this.__typename = __typename;
            this.aPIPriceInsightsLegendData = aPIPriceInsightsLegendData;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final APIPriceInsightsLegendData getAPIPriceInsightsLegendData() {
            return this.aPIPriceInsightsLegendData;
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
            if (!(other instanceof Legend)) {
                return false;
            }
            Legend legend = (Legend) other;
            return Intrinsics.m123810e(this.__typename, legend.__typename) && Intrinsics.m123810e(this.aPIPriceInsightsLegendData, legend.aPIPriceInsightsLegendData);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.aPIPriceInsightsLegendData.hashCode();
        }

        @NotNull
        public String toString() {
            return "Legend(__typename=" + this.__typename + ", aPIPriceInsightsLegendData=" + this.aPIPriceInsightsLegendData + ")";
        }
    }

    /* compiled from: APIPriceInsightsGraphBasedContent.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrx/h3$d;", "", "", "__typename", "Lrx/b4;", "aPIPriceInsightsGraphShading", "<init>", "(Ljava/lang/String;Lrx/b4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lrx/b4;", "()Lrx/b4;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rx.h3$d, reason: from toString */
    public static final /* data */ class Shading {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final APIPriceInsightsGraphShading aPIPriceInsightsGraphShading;

        public Shading(@NotNull String __typename, @NotNull APIPriceInsightsGraphShading aPIPriceInsightsGraphShading) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(aPIPriceInsightsGraphShading, "aPIPriceInsightsGraphShading");
            this.__typename = __typename;
            this.aPIPriceInsightsGraphShading = aPIPriceInsightsGraphShading;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final APIPriceInsightsGraphShading getAPIPriceInsightsGraphShading() {
            return this.aPIPriceInsightsGraphShading;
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
            if (!(other instanceof Shading)) {
                return false;
            }
            Shading shading = (Shading) other;
            return Intrinsics.m123810e(this.__typename, shading.__typename) && Intrinsics.m123810e(this.aPIPriceInsightsGraphShading, shading.aPIPriceInsightsGraphShading);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.aPIPriceInsightsGraphShading.hashCode();
        }

        @NotNull
        public String toString() {
            return "Shading(__typename=" + this.__typename + ", aPIPriceInsightsGraphShading=" + this.aPIPriceInsightsGraphShading + ")";
        }
    }

    /* compiled from: APIPriceInsightsGraphBasedContent.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lrx/h3$e;", "", "", "__typename", "Lrx/l5;", "aPIPriceInsightsToggleActionData", "<init>", "(Ljava/lang/String;Lrx/l5;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lrx/l5;", "()Lrx/l5;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rx.h3$e, reason: from toString */
    public static final /* data */ class TrackingToggleActionData {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final APIPriceInsightsToggleActionData aPIPriceInsightsToggleActionData;

        public TrackingToggleActionData(@NotNull String __typename, APIPriceInsightsToggleActionData aPIPriceInsightsToggleActionData) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.aPIPriceInsightsToggleActionData = aPIPriceInsightsToggleActionData;
        }

        /* renamed from: a, reason: from getter */
        public final APIPriceInsightsToggleActionData getAPIPriceInsightsToggleActionData() {
            return this.aPIPriceInsightsToggleActionData;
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
            if (!(other instanceof TrackingToggleActionData)) {
                return false;
            }
            TrackingToggleActionData trackingToggleActionData = (TrackingToggleActionData) other;
            return Intrinsics.m123810e(this.__typename, trackingToggleActionData.__typename) && Intrinsics.m123810e(this.aPIPriceInsightsToggleActionData, trackingToggleActionData.aPIPriceInsightsToggleActionData);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            APIPriceInsightsToggleActionData aPIPriceInsightsToggleActionData = this.aPIPriceInsightsToggleActionData;
            return iHashCode + (aPIPriceInsightsToggleActionData == null ? 0 : aPIPriceInsightsToggleActionData.hashCode());
        }

        @NotNull
        public String toString() {
            return "TrackingToggleActionData(__typename=" + this.__typename + ", aPIPriceInsightsToggleActionData=" + this.aPIPriceInsightsToggleActionData + ")";
        }
    }

    public APIPriceInsightsGraphBasedContent(Accessibility accessibility, int i14, int i15, int i16, @NotNull List<Data> data, List<Shading> list, @NotNull Legend legend, TrackingToggleActionData trackingToggleActionData) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(legend, "legend");
        this.accessibility = accessibility;
        this.totalHorizontalPoints = i14;
        this.minValue = i15;
        this.maxValue = i16;
        this.data = data;
        this.shading = list;
        this.legend = legend;
        this.trackingToggleActionData = trackingToggleActionData;
    }

    /* renamed from: a, reason: from getter */
    public final Accessibility getAccessibility() {
        return this.accessibility;
    }

    @NotNull
    /* renamed from: b */
    public final List<Data> m208309b() {
        return this.data;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final Legend getLegend() {
        return this.legend;
    }

    /* renamed from: d, reason: from getter */
    public final int getMaxValue() {
        return this.maxValue;
    }

    /* renamed from: e, reason: from getter */
    public final int getMinValue() {
        return this.minValue;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof APIPriceInsightsGraphBasedContent)) {
            return false;
        }
        APIPriceInsightsGraphBasedContent aPIPriceInsightsGraphBasedContent = (APIPriceInsightsGraphBasedContent) other;
        return Intrinsics.m123810e(this.accessibility, aPIPriceInsightsGraphBasedContent.accessibility) && this.totalHorizontalPoints == aPIPriceInsightsGraphBasedContent.totalHorizontalPoints && this.minValue == aPIPriceInsightsGraphBasedContent.minValue && this.maxValue == aPIPriceInsightsGraphBasedContent.maxValue && Intrinsics.m123810e(this.data, aPIPriceInsightsGraphBasedContent.data) && Intrinsics.m123810e(this.shading, aPIPriceInsightsGraphBasedContent.shading) && Intrinsics.m123810e(this.legend, aPIPriceInsightsGraphBasedContent.legend) && Intrinsics.m123810e(this.trackingToggleActionData, aPIPriceInsightsGraphBasedContent.trackingToggleActionData);
    }

    /* renamed from: f */
    public final List<Shading> m208313f() {
        return this.shading;
    }

    /* renamed from: g, reason: from getter */
    public final int getTotalHorizontalPoints() {
        return this.totalHorizontalPoints;
    }

    /* renamed from: h, reason: from getter */
    public final TrackingToggleActionData getTrackingToggleActionData() {
        return this.trackingToggleActionData;
    }

    public int hashCode() {
        Accessibility accessibility = this.accessibility;
        int iHashCode = (((((((((accessibility == null ? 0 : accessibility.hashCode()) * 31) + Integer.hashCode(this.totalHorizontalPoints)) * 31) + Integer.hashCode(this.minValue)) * 31) + Integer.hashCode(this.maxValue)) * 31) + this.data.hashCode()) * 31;
        List<Shading> list = this.shading;
        int iHashCode2 = (((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + this.legend.hashCode()) * 31;
        TrackingToggleActionData trackingToggleActionData = this.trackingToggleActionData;
        return iHashCode2 + (trackingToggleActionData != null ? trackingToggleActionData.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "APIPriceInsightsGraphBasedContent(accessibility=" + this.accessibility + ", totalHorizontalPoints=" + this.totalHorizontalPoints + ", minValue=" + this.minValue + ", maxValue=" + this.maxValue + ", data=" + this.data + ", shading=" + this.shading + ", legend=" + this.legend + ", trackingToggleActionData=" + this.trackingToggleActionData + ")";
    }
}
