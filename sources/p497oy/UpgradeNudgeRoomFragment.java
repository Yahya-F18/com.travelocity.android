package p497oy;

import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import java.util.List;
import ke.ClientSideIncludeUISPrimeAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import sy.PropertyImageGallery;
import sy.PropertyInfoItem;

/* compiled from: UpgradeNudgeRoomFragment.kt */
@Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b \b\u0086\b\u0018\u00002\u00020\u0001:\b$(,*.&0\"Bq\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\r\u001a\u00020\t\u0012\u0006\u0010\u000e\u001a\u00020\t\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\u0006\u0010\u0013\u001a\u00020\t\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dHÖ\u0003¢\u0006\u0004\b \u0010!R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b\"\u0010\u0019R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b*\u00102R\u0017\u0010\r\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b3\u0010/\u001a\u0004\b.\u0010\u0019R\u0017\u0010\u000e\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b4\u0010/\u001a\u0004\b0\u0010\u0019R\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b3\u00107R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b&\u0010:R\u0017\u0010\u0013\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b;\u0010/\u001a\u0004\b4\u0010\u0019R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b5\u0010>¨\u0006?"}, m122960d2 = {"Loy/bg;", "Lma/m0;", "", "Loy/bg$a;", "features", "Loy/bg$b;", "footerText", "Loy/bg$c;", "header", "", "impressionAnalytics", "Loy/bg$f;", "nudgeRoomDelta", "nudgeRoomId", "parentRoomId", "Loy/bg$g;", AppsFlyerConstants.PRICE, "Loy/bg$e;", "lodgingButton", "title", "Loy/bg$h;", "unitGallery", "<init>", "(Ljava/util/List;Loy/bg$b;Loy/bg$c;Ljava/lang/String;Loy/bg$f;Ljava/lang/String;Ljava/lang/String;Loy/bg$g;Loy/bg$e;Ljava/lang/String;Loy/bg$h;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "e", "Loy/bg$b;", "b", "()Loy/bg$b;", PhoneLaunchActivity.TAG, "Loy/bg$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Loy/bg$c;", "g", "Ljava/lang/String;", "h", "Loy/bg$f;", "()Loy/bg$f;", "i", "j", "k", "Loy/bg$g;", "()Loy/bg$g;", "l", "Loy/bg$e;", "()Loy/bg$e;", "m", "n", "Loy/bg$h;", "()Loy/bg$h;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: oy.bg, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class UpgradeNudgeRoomFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final List<Feature> features;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final FooterText footerText;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final Header header;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final String impressionAnalytics;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final NudgeRoomDelta nudgeRoomDelta;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final String nudgeRoomId;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final String parentRoomId;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    @NotNull
    public final Price price;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final LodgingButton lodgingButton;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    @NotNull
    public final String title;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    public final UnitGallery unitGallery;

    /* compiled from: UpgradeNudgeRoomFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Loy/bg$a;", "", "", "__typename", "Lsy/fl;", "propertyInfoItem", "<init>", "(Ljava/lang/String;Lsy/fl;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lsy/fl;", "()Lsy/fl;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy.bg$a, reason: from toString */
    public static final /* data */ class Feature {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final PropertyInfoItem propertyInfoItem;

        public Feature(@NotNull String __typename, @NotNull PropertyInfoItem propertyInfoItem) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(propertyInfoItem, "propertyInfoItem");
            this.__typename = __typename;
            this.propertyInfoItem = propertyInfoItem;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final PropertyInfoItem getPropertyInfoItem() {
            return this.propertyInfoItem;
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
            if (!(other instanceof Feature)) {
                return false;
            }
            Feature feature = (Feature) other;
            return Intrinsics.m123810e(this.__typename, feature.__typename) && Intrinsics.m123810e(this.propertyInfoItem, feature.propertyInfoItem);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.propertyInfoItem.hashCode();
        }

        @NotNull
        public String toString() {
            return "Feature(__typename=" + this.__typename + ", propertyInfoItem=" + this.propertyInfoItem + ")";
        }
    }

    /* compiled from: UpgradeNudgeRoomFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Loy/bg$b;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, "Loy/bg$d;", "impressionAnalytics", "<init>", "(Ljava/lang/String;Loy/bg$d;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Loy/bg$d;", "()Loy/bg$d;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy.bg$b, reason: from toString */
    public static final /* data */ class FooterText {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String text;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final ImpressionAnalytics impressionAnalytics;

        public FooterText(String str, ImpressionAnalytics impressionAnalytics) {
            this.text = str;
            this.impressionAnalytics = impressionAnalytics;
        }

        /* renamed from: a, reason: from getter */
        public final ImpressionAnalytics getImpressionAnalytics() {
            return this.impressionAnalytics;
        }

        /* renamed from: b, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FooterText)) {
                return false;
            }
            FooterText footerText = (FooterText) other;
            return Intrinsics.m123810e(this.text, footerText.text) && Intrinsics.m123810e(this.impressionAnalytics, footerText.impressionAnalytics);
        }

        public int hashCode() {
            String str = this.text;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            ImpressionAnalytics impressionAnalytics = this.impressionAnalytics;
            return iHashCode + (impressionAnalytics != null ? impressionAnalytics.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "FooterText(text=" + this.text + ", impressionAnalytics=" + this.impressionAnalytics + ")";
        }
    }

    /* compiled from: UpgradeNudgeRoomFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Loy/bg$c;", "", "", "__typename", "Loy/d8;", "lodgingHeader", "<init>", "(Ljava/lang/String;Loy/d8;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Loy/d8;", "()Loy/d8;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy.bg$c, reason: from toString */
    public static final /* data */ class Header {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final LodgingHeader lodgingHeader;

        public Header(@NotNull String __typename, @NotNull LodgingHeader lodgingHeader) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(lodgingHeader, "lodgingHeader");
            this.__typename = __typename;
            this.lodgingHeader = lodgingHeader;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final LodgingHeader getLodgingHeader() {
            return this.lodgingHeader;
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
            if (!(other instanceof Header)) {
                return false;
            }
            Header header = (Header) other;
            return Intrinsics.m123810e(this.__typename, header.__typename) && Intrinsics.m123810e(this.lodgingHeader, header.lodgingHeader);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.lodgingHeader.hashCode();
        }

        @NotNull
        public String toString() {
            return "Header(__typename=" + this.__typename + ", lodgingHeader=" + this.lodgingHeader + ")";
        }
    }

    /* compiled from: UpgradeNudgeRoomFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Loy/bg$d;", "", "", "__typename", "Lke/p;", "clientSideIncludeUISPrimeAnalytics", "<init>", "(Ljava/lang/String;Lke/p;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/p;", "()Lke/p;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy.bg$d, reason: from toString */
    public static final /* data */ class ImpressionAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideIncludeUISPrimeAnalytics clientSideIncludeUISPrimeAnalytics;

        public ImpressionAnalytics(@NotNull String __typename, @NotNull ClientSideIncludeUISPrimeAnalytics clientSideIncludeUISPrimeAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(clientSideIncludeUISPrimeAnalytics, "clientSideIncludeUISPrimeAnalytics");
            this.__typename = __typename;
            this.clientSideIncludeUISPrimeAnalytics = clientSideIncludeUISPrimeAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ClientSideIncludeUISPrimeAnalytics getClientSideIncludeUISPrimeAnalytics() {
            return this.clientSideIncludeUISPrimeAnalytics;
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
            if (!(other instanceof ImpressionAnalytics)) {
                return false;
            }
            ImpressionAnalytics impressionAnalytics = (ImpressionAnalytics) other;
            return Intrinsics.m123810e(this.__typename, impressionAnalytics.__typename) && Intrinsics.m123810e(this.clientSideIncludeUISPrimeAnalytics, impressionAnalytics.clientSideIncludeUISPrimeAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clientSideIncludeUISPrimeAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "ImpressionAnalytics(__typename=" + this.__typename + ", clientSideIncludeUISPrimeAnalytics=" + this.clientSideIncludeUISPrimeAnalytics + ")";
        }
    }

    /* compiled from: UpgradeNudgeRoomFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Loy/bg$e;", "", "", "__typename", "Lsy/f4;", "lodgingButton", "<init>", "(Ljava/lang/String;Lsy/f4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lsy/f4;", "()Lsy/f4;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy.bg$e, reason: from toString */
    public static final /* data */ class LodgingButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final sy.LodgingButton lodgingButton;

        public LodgingButton(@NotNull String __typename, @NotNull sy.LodgingButton lodgingButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(lodgingButton, "lodgingButton");
            this.__typename = __typename;
            this.lodgingButton = lodgingButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final sy.LodgingButton getLodgingButton() {
            return this.lodgingButton;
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
            if (!(other instanceof LodgingButton)) {
                return false;
            }
            LodgingButton lodgingButton = (LodgingButton) other;
            return Intrinsics.m123810e(this.__typename, lodgingButton.__typename) && Intrinsics.m123810e(this.lodgingButton, lodgingButton.lodgingButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.lodgingButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "LodgingButton(__typename=" + this.__typename + ", lodgingButton=" + this.lodgingButton + ")";
        }
    }

    /* compiled from: UpgradeNudgeRoomFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Loy/bg$f;", "", "", "__typename", "Loy/zf;", "upgradeNudgeRoomDeltaFragment", "<init>", "(Ljava/lang/String;Loy/zf;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Loy/zf;", "()Loy/zf;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy.bg$f, reason: from toString */
    public static final /* data */ class NudgeRoomDelta {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final UpgradeNudgeRoomDeltaFragment upgradeNudgeRoomDeltaFragment;

        public NudgeRoomDelta(@NotNull String __typename, @NotNull UpgradeNudgeRoomDeltaFragment upgradeNudgeRoomDeltaFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(upgradeNudgeRoomDeltaFragment, "upgradeNudgeRoomDeltaFragment");
            this.__typename = __typename;
            this.upgradeNudgeRoomDeltaFragment = upgradeNudgeRoomDeltaFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final UpgradeNudgeRoomDeltaFragment getUpgradeNudgeRoomDeltaFragment() {
            return this.upgradeNudgeRoomDeltaFragment;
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
            if (!(other instanceof NudgeRoomDelta)) {
                return false;
            }
            NudgeRoomDelta nudgeRoomDelta = (NudgeRoomDelta) other;
            return Intrinsics.m123810e(this.__typename, nudgeRoomDelta.__typename) && Intrinsics.m123810e(this.upgradeNudgeRoomDeltaFragment, nudgeRoomDelta.upgradeNudgeRoomDeltaFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.upgradeNudgeRoomDeltaFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "NudgeRoomDelta(__typename=" + this.__typename + ", upgradeNudgeRoomDeltaFragment=" + this.upgradeNudgeRoomDeltaFragment + ")";
        }
    }

    /* compiled from: UpgradeNudgeRoomFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Loy/bg$g;", "", "", "__typename", "Loy/lg;", "upgradePriceFragment", "<init>", "(Ljava/lang/String;Loy/lg;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Loy/lg;", "()Loy/lg;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy.bg$g, reason: from toString */
    public static final /* data */ class Price {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final UpgradePriceFragment upgradePriceFragment;

        public Price(@NotNull String __typename, @NotNull UpgradePriceFragment upgradePriceFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(upgradePriceFragment, "upgradePriceFragment");
            this.__typename = __typename;
            this.upgradePriceFragment = upgradePriceFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final UpgradePriceFragment getUpgradePriceFragment() {
            return this.upgradePriceFragment;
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
            if (!(other instanceof Price)) {
                return false;
            }
            Price price = (Price) other;
            return Intrinsics.m123810e(this.__typename, price.__typename) && Intrinsics.m123810e(this.upgradePriceFragment, price.upgradePriceFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.upgradePriceFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Price(__typename=" + this.__typename + ", upgradePriceFragment=" + this.upgradePriceFragment + ")";
        }
    }

    /* compiled from: UpgradeNudgeRoomFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Loy/bg$h;", "", "", "__typename", "Lsy/ok;", "propertyImageGallery", "<init>", "(Ljava/lang/String;Lsy/ok;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lsy/ok;", "()Lsy/ok;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy.bg$h, reason: from toString */
    public static final /* data */ class UnitGallery {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final PropertyImageGallery propertyImageGallery;

        public UnitGallery(@NotNull String __typename, @NotNull PropertyImageGallery propertyImageGallery) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(propertyImageGallery, "propertyImageGallery");
            this.__typename = __typename;
            this.propertyImageGallery = propertyImageGallery;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final PropertyImageGallery getPropertyImageGallery() {
            return this.propertyImageGallery;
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
            if (!(other instanceof UnitGallery)) {
                return false;
            }
            UnitGallery unitGallery = (UnitGallery) other;
            return Intrinsics.m123810e(this.__typename, unitGallery.__typename) && Intrinsics.m123810e(this.propertyImageGallery, unitGallery.propertyImageGallery);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.propertyImageGallery.hashCode();
        }

        @NotNull
        public String toString() {
            return "UnitGallery(__typename=" + this.__typename + ", propertyImageGallery=" + this.propertyImageGallery + ")";
        }
    }

    public UpgradeNudgeRoomFragment(List<Feature> list, FooterText footerText, @NotNull Header header, String str, NudgeRoomDelta nudgeRoomDelta, @NotNull String nudgeRoomId, @NotNull String parentRoomId, @NotNull Price price, LodgingButton lodgingButton, @NotNull String title, UnitGallery unitGallery) {
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(nudgeRoomId, "nudgeRoomId");
        Intrinsics.checkNotNullParameter(parentRoomId, "parentRoomId");
        Intrinsics.checkNotNullParameter(price, "price");
        Intrinsics.checkNotNullParameter(title, "title");
        this.features = list;
        this.footerText = footerText;
        this.header = header;
        this.impressionAnalytics = str;
        this.nudgeRoomDelta = nudgeRoomDelta;
        this.nudgeRoomId = nudgeRoomId;
        this.parentRoomId = parentRoomId;
        this.price = price;
        this.lodgingButton = lodgingButton;
        this.title = title;
        this.unitGallery = unitGallery;
    }

    /* renamed from: a */
    public final List<Feature> m182969a() {
        return this.features;
    }

    /* renamed from: b, reason: from getter */
    public final FooterText getFooterText() {
        return this.footerText;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final Header getHeader() {
        return this.header;
    }

    /* renamed from: d, reason: from getter */
    public final String getImpressionAnalytics() {
        return this.impressionAnalytics;
    }

    /* renamed from: e, reason: from getter */
    public final LodgingButton getLodgingButton() {
        return this.lodgingButton;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpgradeNudgeRoomFragment)) {
            return false;
        }
        UpgradeNudgeRoomFragment upgradeNudgeRoomFragment = (UpgradeNudgeRoomFragment) other;
        return Intrinsics.m123810e(this.features, upgradeNudgeRoomFragment.features) && Intrinsics.m123810e(this.footerText, upgradeNudgeRoomFragment.footerText) && Intrinsics.m123810e(this.header, upgradeNudgeRoomFragment.header) && Intrinsics.m123810e(this.impressionAnalytics, upgradeNudgeRoomFragment.impressionAnalytics) && Intrinsics.m123810e(this.nudgeRoomDelta, upgradeNudgeRoomFragment.nudgeRoomDelta) && Intrinsics.m123810e(this.nudgeRoomId, upgradeNudgeRoomFragment.nudgeRoomId) && Intrinsics.m123810e(this.parentRoomId, upgradeNudgeRoomFragment.parentRoomId) && Intrinsics.m123810e(this.price, upgradeNudgeRoomFragment.price) && Intrinsics.m123810e(this.lodgingButton, upgradeNudgeRoomFragment.lodgingButton) && Intrinsics.m123810e(this.title, upgradeNudgeRoomFragment.title) && Intrinsics.m123810e(this.unitGallery, upgradeNudgeRoomFragment.unitGallery);
    }

    /* renamed from: f, reason: from getter */
    public final NudgeRoomDelta getNudgeRoomDelta() {
        return this.nudgeRoomDelta;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final String getNudgeRoomId() {
        return this.nudgeRoomId;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final String getParentRoomId() {
        return this.parentRoomId;
    }

    public int hashCode() {
        List<Feature> list = this.features;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        FooterText footerText = this.footerText;
        int iHashCode2 = (((iHashCode + (footerText == null ? 0 : footerText.hashCode())) * 31) + this.header.hashCode()) * 31;
        String str = this.impressionAnalytics;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        NudgeRoomDelta nudgeRoomDelta = this.nudgeRoomDelta;
        int iHashCode4 = (((((((iHashCode3 + (nudgeRoomDelta == null ? 0 : nudgeRoomDelta.hashCode())) * 31) + this.nudgeRoomId.hashCode()) * 31) + this.parentRoomId.hashCode()) * 31) + this.price.hashCode()) * 31;
        LodgingButton lodgingButton = this.lodgingButton;
        int iHashCode5 = (((iHashCode4 + (lodgingButton == null ? 0 : lodgingButton.hashCode())) * 31) + this.title.hashCode()) * 31;
        UnitGallery unitGallery = this.unitGallery;
        return iHashCode5 + (unitGallery != null ? unitGallery.hashCode() : 0);
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final Price getPrice() {
        return this.price;
    }

    @NotNull
    /* renamed from: j, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* renamed from: k, reason: from getter */
    public final UnitGallery getUnitGallery() {
        return this.unitGallery;
    }

    @NotNull
    public String toString() {
        return "UpgradeNudgeRoomFragment(features=" + this.features + ", footerText=" + this.footerText + ", header=" + this.header + ", impressionAnalytics=" + this.impressionAnalytics + ", nudgeRoomDelta=" + this.nudgeRoomDelta + ", nudgeRoomId=" + this.nudgeRoomId + ", parentRoomId=" + this.parentRoomId + ", price=" + this.price + ", lodgingButton=" + this.lodgingButton + ", title=" + this.title + ", unitGallery=" + this.unitGallery + ")";
    }
}
