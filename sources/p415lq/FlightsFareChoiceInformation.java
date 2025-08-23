package p415lq;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionArgument;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.salesforce.marketingcloud.storage.p158db.C20312i;
import io.ably.lib.transport.Defaults;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.t01;
import org.jetbrains.annotations.NotNull;
import p714wr.FlightsToggle;
import p755xw.CarNaturalKey;
import p755xw.PropertyNaturalKey;

/* compiled from: FlightsFareChoiceInformation.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b,\b\u0086\b\u0018\u00002\u00020\u0001: /01,2\u001c345\"($678-9*:;<\u001f=!>?.@ABCDBW\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\t\u0012\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\t¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u001eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001f\u0010\u0013R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b!\u0010 \u001a\u0004\b\"\u0010\u0013R \u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\"\u0010#\u0012\u0004\b&\u0010'\u001a\u0004\b$\u0010%R\u001f\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u001f\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b,\u0010)\u001a\u0004\b-\u0010+R\u001f\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b.\u0010)\u001a\u0004\b!\u0010+¨\u0006E"}, m122960d2 = {"Llq/c6;", "Lma/m0;", "Llq/c6$u;", "heading", "", GrowthMobileProviderImpl.MESSAGE, "tripTypePerTraveler", "Llq/c6$l;", "displayAnalytics", "", "Llq/c6$n;", "fares", "Llq/c6$i;", "dialogs", "Llq/c6$b0;", "priceMatchPromiseDialogs", "<init>", "(Llq/c6$u;Ljava/lang/String;Ljava/lang/String;Llq/c6$l;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Llq/c6$u;", "()Llq/c6$u;", "e", "Ljava/lang/String;", PhoneLaunchActivity.TAG, "g", "Llq/c6$l;", "b", "()Llq/c6$l;", "getDisplayAnalytics$annotations", "()V", "h", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/util/List;", "i", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "j", "u", "l", "n", "b0", "t", "e0", "o", "w", "m", "d0", Defaults.ABLY_VERSION_PARAM, "r", "s", "f0", "c0", "y", "x", "k", "z", "q", "p", "a0", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lq.c6, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class FlightsFareChoiceInformation implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final Heading heading;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String message;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String tripTypePerTraveler;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final DisplayAnalytics displayAnalytics;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final List<Fare> fares;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final List<Dialog> dialogs;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final List<PriceMatchPromiseDialog> priceMatchPromiseDialogs;

    /* compiled from: FlightsFareChoiceInformation.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0017\u0010\nR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u0012\u0010\n¨\u0006\u0018"}, m122960d2 = {"Llq/c6$a;", "", "Llq/c6$v;", IconElement.JSON_PROPERTY_ICON, "", PillElement.JSON_PROPERTY_LABEL, Constants.HOTEL_FILTER_ACCESSIBILITY, "<init>", "(Llq/c6$v;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Llq/c6$v;", "b", "()Llq/c6$v;", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq.c6$a, reason: from toString */
    public static final /* data */ class Amenity1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Icon1 icon;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String label;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String accessibility;

        public Amenity1(@NotNull Icon1 icon, @NotNull String label, String str) {
            Intrinsics.checkNotNullParameter(icon, "icon");
            Intrinsics.checkNotNullParameter(label, "label");
            this.icon = icon;
            this.label = label;
            this.accessibility = str;
        }

        /* renamed from: a, reason: from getter */
        public final String getAccessibility() {
            return this.accessibility;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final Icon1 getIcon() {
            return this.icon;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getLabel() {
            return this.label;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Amenity1)) {
                return false;
            }
            Amenity1 amenity1 = (Amenity1) other;
            return Intrinsics.m123810e(this.icon, amenity1.icon) && Intrinsics.m123810e(this.label, amenity1.label) && Intrinsics.m123810e(this.accessibility, amenity1.accessibility);
        }

        public int hashCode() {
            int iHashCode = ((this.icon.hashCode() * 31) + this.label.hashCode()) * 31;
            String str = this.accessibility;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return "Amenity1(icon=" + this.icon + ", label=" + this.label + ", accessibility=" + this.accessibility + ")";
        }
    }

    /* compiled from: FlightsFareChoiceInformation.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0013\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Llq/c6$a0;", "", "", "__typename", "Lxw/y2;", "propertyNaturalKey", "Lxw/a;", "carNaturalKey", "<init>", "(Ljava/lang/String;Lxw/y2;Lxw/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lxw/y2;", "()Lxw/y2;", "Lxw/a;", "()Lxw/a;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq.c6$a0, reason: from toString */
    public static final /* data */ class PackagedProductsNaturalKey {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final PropertyNaturalKey propertyNaturalKey;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final CarNaturalKey carNaturalKey;

        public PackagedProductsNaturalKey(@NotNull String __typename, PropertyNaturalKey propertyNaturalKey, CarNaturalKey carNaturalKey) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.propertyNaturalKey = propertyNaturalKey;
            this.carNaturalKey = carNaturalKey;
        }

        /* renamed from: a, reason: from getter */
        public final CarNaturalKey getCarNaturalKey() {
            return this.carNaturalKey;
        }

        /* renamed from: b, reason: from getter */
        public final PropertyNaturalKey getPropertyNaturalKey() {
            return this.propertyNaturalKey;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PackagedProductsNaturalKey)) {
                return false;
            }
            PackagedProductsNaturalKey packagedProductsNaturalKey = (PackagedProductsNaturalKey) other;
            return Intrinsics.m123810e(this.__typename, packagedProductsNaturalKey.__typename) && Intrinsics.m123810e(this.propertyNaturalKey, packagedProductsNaturalKey.propertyNaturalKey) && Intrinsics.m123810e(this.carNaturalKey, packagedProductsNaturalKey.carNaturalKey);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            PropertyNaturalKey propertyNaturalKey = this.propertyNaturalKey;
            int iHashCode2 = (iHashCode + (propertyNaturalKey == null ? 0 : propertyNaturalKey.hashCode())) * 31;
            CarNaturalKey carNaturalKey = this.carNaturalKey;
            return iHashCode2 + (carNaturalKey != null ? carNaturalKey.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "PackagedProductsNaturalKey(__typename=" + this.__typename + ", propertyNaturalKey=" + this.propertyNaturalKey + ", carNaturalKey=" + this.carNaturalKey + ")";
        }
    }

    /* compiled from: FlightsFareChoiceInformation.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0017\u0010\nR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u0012\u0010\n¨\u0006\u0018"}, m122960d2 = {"Llq/c6$b;", "", "Llq/c6$w;", IconElement.JSON_PROPERTY_ICON, "", PillElement.JSON_PROPERTY_LABEL, Constants.HOTEL_FILTER_ACCESSIBILITY, "<init>", "(Llq/c6$w;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Llq/c6$w;", "b", "()Llq/c6$w;", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq.c6$b, reason: from toString */
    public static final /* data */ class Amenity {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Icon icon;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String label;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String accessibility;

        public Amenity(@NotNull Icon icon, @NotNull String label, String str) {
            Intrinsics.checkNotNullParameter(icon, "icon");
            Intrinsics.checkNotNullParameter(label, "label");
            this.icon = icon;
            this.label = label;
            this.accessibility = str;
        }

        /* renamed from: a, reason: from getter */
        public final String getAccessibility() {
            return this.accessibility;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final Icon getIcon() {
            return this.icon;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getLabel() {
            return this.label;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Amenity)) {
                return false;
            }
            Amenity amenity = (Amenity) other;
            return Intrinsics.m123810e(this.icon, amenity.icon) && Intrinsics.m123810e(this.label, amenity.label) && Intrinsics.m123810e(this.accessibility, amenity.accessibility);
        }

        public int hashCode() {
            int iHashCode = ((this.icon.hashCode() * 31) + this.label.hashCode()) * 31;
            String str = this.accessibility;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return "Amenity(icon=" + this.icon + ", label=" + this.label + ", accessibility=" + this.accessibility + ")";
        }
    }

    /* compiled from: FlightsFareChoiceInformation.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Llq/c6$b0;", "", "", "__typename", "Llq/mg;", "priceDropProtectionDialog", "<init>", "(Ljava/lang/String;Llq/mg;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llq/mg;", "()Llq/mg;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq.c6$b0, reason: from toString */
    public static final /* data */ class PriceMatchPromiseDialog {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final PriceDropProtectionDialog priceDropProtectionDialog;

        public PriceMatchPromiseDialog(@NotNull String __typename, @NotNull PriceDropProtectionDialog priceDropProtectionDialog) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(priceDropProtectionDialog, "priceDropProtectionDialog");
            this.__typename = __typename;
            this.priceDropProtectionDialog = priceDropProtectionDialog;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final PriceDropProtectionDialog getPriceDropProtectionDialog() {
            return this.priceDropProtectionDialog;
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
            if (!(other instanceof PriceMatchPromiseDialog)) {
                return false;
            }
            PriceMatchPromiseDialog priceMatchPromiseDialog = (PriceMatchPromiseDialog) other;
            return Intrinsics.m123810e(this.__typename, priceMatchPromiseDialog.__typename) && Intrinsics.m123810e(this.priceDropProtectionDialog, priceMatchPromiseDialog.priceDropProtectionDialog);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.priceDropProtectionDialog.hashCode();
        }

        @NotNull
        public String toString() {
            return "PriceMatchPromiseDialog(__typename=" + this.__typename + ", priceDropProtectionDialog=" + this.priceDropProtectionDialog + ")";
        }
    }

    /* compiled from: FlightsFareChoiceInformation.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Llq/c6$c;", "", "", "__typename", "Llq/o8;", "flightsJourneyAmenitiesWithLabel", "<init>", "(Ljava/lang/String;Llq/o8;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llq/o8;", "()Llq/o8;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq.c6$c, reason: from toString */
    public static final /* data */ class AmenityHierarchyRule {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsJourneyAmenitiesWithLabel flightsJourneyAmenitiesWithLabel;

        public AmenityHierarchyRule(@NotNull String __typename, @NotNull FlightsJourneyAmenitiesWithLabel flightsJourneyAmenitiesWithLabel) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsJourneyAmenitiesWithLabel, "flightsJourneyAmenitiesWithLabel");
            this.__typename = __typename;
            this.flightsJourneyAmenitiesWithLabel = flightsJourneyAmenitiesWithLabel;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsJourneyAmenitiesWithLabel getFlightsJourneyAmenitiesWithLabel() {
            return this.flightsJourneyAmenitiesWithLabel;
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
            if (!(other instanceof AmenityHierarchyRule)) {
                return false;
            }
            AmenityHierarchyRule amenityHierarchyRule = (AmenityHierarchyRule) other;
            return Intrinsics.m123810e(this.__typename, amenityHierarchyRule.__typename) && Intrinsics.m123810e(this.flightsJourneyAmenitiesWithLabel, amenityHierarchyRule.flightsJourneyAmenitiesWithLabel);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsJourneyAmenitiesWithLabel.hashCode();
        }

        @NotNull
        public String toString() {
            return "AmenityHierarchyRule(__typename=" + this.__typename + ", flightsJourneyAmenitiesWithLabel=" + this.flightsJourneyAmenitiesWithLabel + ")";
        }
    }

    /* compiled from: FlightsFareChoiceInformation.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Llq/c6$c0;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, "Lmd0/t01;", "type", "<init>", "(Ljava/lang/String;Lmd0/t01;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lmd0/t01;", "()Lmd0/t01;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq.c6$c0, reason: from toString */
    public static final /* data */ class Recommendation {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String text;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final t01 type;

        public Recommendation(String str, @NotNull t01 type) {
            Intrinsics.checkNotNullParameter(type, "type");
            this.text = str;
            this.type = type;
        }

        /* renamed from: a, reason: from getter */
        public final String getText() {
            return this.text;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final t01 getType() {
            return this.type;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Recommendation)) {
                return false;
            }
            Recommendation recommendation = (Recommendation) other;
            return Intrinsics.m123810e(this.text, recommendation.text) && this.type == recommendation.type;
        }

        public int hashCode() {
            String str = this.text;
            return ((str == null ? 0 : str.hashCode()) * 31) + this.type.hashCode();
        }

        @NotNull
        public String toString() {
            return "Recommendation(text=" + this.text + ", type=" + this.type + ")";
        }
    }

    /* compiled from: FlightsFareChoiceInformation.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0013\u0010\u000bR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0017\u001a\u0004\b\u0018\u0010\u000bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0017\u001a\u0004\b\u0019\u0010\u000b¨\u0006\u001a"}, m122960d2 = {"Llq/c6$d;", "", "Llq/c6$t;", "graphic", "", Constants.HOTEL_FILTER_ACCESSIBILITY, TextNodeElement.JSON_PROPERTY_TEXT, "theme", "<init>", "(Llq/c6$t;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Llq/c6$t;", "b", "()Llq/c6$t;", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq.c6$d, reason: from toString */
    public static final /* data */ class Badge {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final Graphic graphic;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String accessibility;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String text;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final String theme;

        public Badge(Graphic graphic, String str, String str2, String str3) {
            this.graphic = graphic;
            this.accessibility = str;
            this.text = str2;
            this.theme = str3;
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
        public final String getText() {
            return this.text;
        }

        /* renamed from: d, reason: from getter */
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
            return Intrinsics.m123810e(this.graphic, badge.graphic) && Intrinsics.m123810e(this.accessibility, badge.accessibility) && Intrinsics.m123810e(this.text, badge.text) && Intrinsics.m123810e(this.theme, badge.theme);
        }

        public int hashCode() {
            Graphic graphic = this.graphic;
            int iHashCode = (graphic == null ? 0 : graphic.hashCode()) * 31;
            String str = this.accessibility;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.text;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.theme;
            return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Badge(graphic=" + this.graphic + ", accessibility=" + this.accessibility + ", text=" + this.text + ", theme=" + this.theme + ")";
        }
    }

    /* compiled from: FlightsFareChoiceInformation.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Llq/c6$d0;", "", "", "Llq/c6$a;", Constants.HOTEL_FILTER_AMENITIES_KEY, "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq.c6$d0, reason: from toString */
    public static final /* data */ class Rules {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Amenity1> amenities;

        public Rules(@NotNull List<Amenity1> amenities) {
            Intrinsics.checkNotNullParameter(amenities, "amenities");
            this.amenities = amenities;
        }

        @NotNull
        /* renamed from: a */
        public final List<Amenity1> m140417a() {
            return this.amenities;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Rules) && Intrinsics.m123810e(this.amenities, ((Rules) other).amenities);
        }

        public int hashCode() {
            return this.amenities.hashCode();
        }

        @NotNull
        public String toString() {
            return "Rules(amenities=" + this.amenities + ")";
        }
    }

    /* compiled from: FlightsFareChoiceInformation.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Llq/c6$e;", "", "", "__typename", "Llq/a;", "baggageInformation", "<init>", "(Ljava/lang/String;Llq/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llq/a;", "()Llq/a;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq.c6$e, reason: from toString */
    public static final /* data */ class BaggageFeesInformation {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final BaggageInformation baggageInformation;

        public BaggageFeesInformation(@NotNull String __typename, @NotNull BaggageInformation baggageInformation) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(baggageInformation, "baggageInformation");
            this.__typename = __typename;
            this.baggageInformation = baggageInformation;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final BaggageInformation getBaggageInformation() {
            return this.baggageInformation;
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
            if (!(other instanceof BaggageFeesInformation)) {
                return false;
            }
            BaggageFeesInformation baggageFeesInformation = (BaggageFeesInformation) other;
            return Intrinsics.m123810e(this.__typename, baggageFeesInformation.__typename) && Intrinsics.m123810e(this.baggageInformation, baggageFeesInformation.baggageInformation);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.baggageInformation.hashCode();
        }

        @NotNull
        public String toString() {
            return "BaggageFeesInformation(__typename=" + this.__typename + ", baggageInformation=" + this.baggageInformation + ")";
        }
    }

    /* compiled from: FlightsFareChoiceInformation.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Llq/c6$e0;", "", "", "__typename", "Llq/p1;", "flightsAction", "<init>", "(Ljava/lang/String;Llq/p1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llq/p1;", "()Llq/p1;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq.c6$e0, reason: from toString */
    public static final /* data */ class SelectFareAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsAction flightsAction;

        public SelectFareAction(@NotNull String __typename, @NotNull FlightsAction flightsAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsAction, "flightsAction");
            this.__typename = __typename;
            this.flightsAction = flightsAction;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsAction getFlightsAction() {
            return this.flightsAction;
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
            if (!(other instanceof SelectFareAction)) {
                return false;
            }
            SelectFareAction selectFareAction = (SelectFareAction) other;
            return Intrinsics.m123810e(this.__typename, selectFareAction.__typename) && Intrinsics.m123810e(this.flightsAction, selectFareAction.flightsAction);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsAction.hashCode();
        }

        @NotNull
        public String toString() {
            return "SelectFareAction(__typename=" + this.__typename + ", flightsAction=" + this.flightsAction + ")";
        }
    }

    /* compiled from: FlightsFareChoiceInformation.kt */
    @Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0086\b\u0018\u00002\u00020\u0001B=\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u0010R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001f\u001a\u0004\b\u0018\u0010 R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u001d\u0010!\u001a\u0004\b\u001b\u0010\"R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b#\u0010%¨\u0006&"}, m122960d2 = {"Llq/c6$f;", "", "", "heading", "", "Llq/c6$y;", C20312i.f69494e, "Llq/c6$j;", "displayAction", "Llq/c6$k;", "displayAnalytics", "Llq/c6$z;", "onViewedAnalytics", "<init>", "(Ljava/lang/String;Ljava/util/List;Llq/c6$j;Llq/c6$k;Llq/c6$z;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Ljava/util/List;", "d", "()Ljava/util/List;", "Llq/c6$j;", "()Llq/c6$j;", "Llq/c6$k;", "()Llq/c6$k;", "e", "Llq/c6$z;", "()Llq/c6$z;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq.c6$f, reason: from toString */
    public static final /* data */ class ChangeCancellationMessages {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String heading;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Message> messages;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final DisplayAction displayAction;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final DisplayAnalytics1 displayAnalytics;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final OnViewedAnalytics onViewedAnalytics;

        public ChangeCancellationMessages(String str, @NotNull List<Message> messages, DisplayAction displayAction, DisplayAnalytics1 displayAnalytics1, OnViewedAnalytics onViewedAnalytics) {
            Intrinsics.checkNotNullParameter(messages, "messages");
            this.heading = str;
            this.messages = messages;
            this.displayAction = displayAction;
            this.displayAnalytics = displayAnalytics1;
            this.onViewedAnalytics = onViewedAnalytics;
        }

        /* renamed from: a, reason: from getter */
        public final DisplayAction getDisplayAction() {
            return this.displayAction;
        }

        /* renamed from: b, reason: from getter */
        public final DisplayAnalytics1 getDisplayAnalytics() {
            return this.displayAnalytics;
        }

        /* renamed from: c, reason: from getter */
        public final String getHeading() {
            return this.heading;
        }

        @NotNull
        /* renamed from: d */
        public final List<Message> m140425d() {
            return this.messages;
        }

        /* renamed from: e, reason: from getter */
        public final OnViewedAnalytics getOnViewedAnalytics() {
            return this.onViewedAnalytics;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ChangeCancellationMessages)) {
                return false;
            }
            ChangeCancellationMessages changeCancellationMessages = (ChangeCancellationMessages) other;
            return Intrinsics.m123810e(this.heading, changeCancellationMessages.heading) && Intrinsics.m123810e(this.messages, changeCancellationMessages.messages) && Intrinsics.m123810e(this.displayAction, changeCancellationMessages.displayAction) && Intrinsics.m123810e(this.displayAnalytics, changeCancellationMessages.displayAnalytics) && Intrinsics.m123810e(this.onViewedAnalytics, changeCancellationMessages.onViewedAnalytics);
        }

        public int hashCode() {
            String str = this.heading;
            int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.messages.hashCode()) * 31;
            DisplayAction displayAction = this.displayAction;
            int iHashCode2 = (iHashCode + (displayAction == null ? 0 : displayAction.hashCode())) * 31;
            DisplayAnalytics1 displayAnalytics1 = this.displayAnalytics;
            int iHashCode3 = (iHashCode2 + (displayAnalytics1 == null ? 0 : displayAnalytics1.hashCode())) * 31;
            OnViewedAnalytics onViewedAnalytics = this.onViewedAnalytics;
            return iHashCode3 + (onViewedAnalytics != null ? onViewedAnalytics.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "ChangeCancellationMessages(heading=" + this.heading + ", messages=" + this.messages + ", displayAction=" + this.displayAction + ", displayAnalytics=" + this.displayAnalytics + ", onViewedAnalytics=" + this.onViewedAnalytics + ")";
        }
    }

    /* compiled from: FlightsFareChoiceInformation.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Llq/c6$f0;", "", "", "__typename", "Lwr/pg;", "flightsToggle", "<init>", "(Ljava/lang/String;Lwr/pg;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lwr/pg;", "()Lwr/pg;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq.c6$f0, reason: from toString */
    public static final /* data */ class ShowMoreAmenitiesToggle {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsToggle flightsToggle;

        public ShowMoreAmenitiesToggle(@NotNull String __typename, @NotNull FlightsToggle flightsToggle) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsToggle, "flightsToggle");
            this.__typename = __typename;
            this.flightsToggle = flightsToggle;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsToggle getFlightsToggle() {
            return this.flightsToggle;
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
            if (!(other instanceof ShowMoreAmenitiesToggle)) {
                return false;
            }
            ShowMoreAmenitiesToggle showMoreAmenitiesToggle = (ShowMoreAmenitiesToggle) other;
            return Intrinsics.m123810e(this.__typename, showMoreAmenitiesToggle.__typename) && Intrinsics.m123810e(this.flightsToggle, showMoreAmenitiesToggle.flightsToggle);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsToggle.hashCode();
        }

        @NotNull
        public String toString() {
            return "ShowMoreAmenitiesToggle(__typename=" + this.__typename + ", flightsToggle=" + this.flightsToggle + ")";
        }
    }

    /* compiled from: FlightsFareChoiceInformation.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Llq/c6$g;", "", "", "__typename", "Llq/p1;", "flightsAction", "<init>", "(Ljava/lang/String;Llq/p1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llq/p1;", "()Llq/p1;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq.c6$g, reason: from toString */
    public static final /* data */ class ChooseFareAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsAction flightsAction;

        public ChooseFareAction(@NotNull String __typename, @NotNull FlightsAction flightsAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsAction, "flightsAction");
            this.__typename = __typename;
            this.flightsAction = flightsAction;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsAction getFlightsAction() {
            return this.flightsAction;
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
            if (!(other instanceof ChooseFareAction)) {
                return false;
            }
            ChooseFareAction chooseFareAction = (ChooseFareAction) other;
            return Intrinsics.m123810e(this.__typename, chooseFareAction.__typename) && Intrinsics.m123810e(this.flightsAction, chooseFareAction.flightsAction);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsAction.hashCode();
        }

        @NotNull
        public String toString() {
            return "ChooseFareAction(__typename=" + this.__typename + ", flightsAction=" + this.flightsAction + ")";
        }
    }

    /* compiled from: FlightsFareChoiceInformation.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Llq/c6$h;", "", "", "Llq/c6$b;", Constants.HOTEL_FILTER_AMENITIES_KEY, "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq.c6$h, reason: from toString */
    public static final /* data */ class CollapsedRules {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Amenity> amenities;

        public CollapsedRules(@NotNull List<Amenity> amenities) {
            Intrinsics.checkNotNullParameter(amenities, "amenities");
            this.amenities = amenities;
        }

        @NotNull
        /* renamed from: a */
        public final List<Amenity> m140431a() {
            return this.amenities;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof CollapsedRules) && Intrinsics.m123810e(this.amenities, ((CollapsedRules) other).amenities);
        }

        public int hashCode() {
            return this.amenities.hashCode();
        }

        @NotNull
        public String toString() {
            return "CollapsedRules(amenities=" + this.amenities + ")";
        }
    }

    /* compiled from: FlightsFareChoiceInformation.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Llq/c6$i;", "", "", "__typename", "Llq/a5;", "flightsDialogFragment", "<init>", "(Ljava/lang/String;Llq/a5;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llq/a5;", "()Llq/a5;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq.c6$i, reason: from toString */
    public static final /* data */ class Dialog {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsDialogFragment flightsDialogFragment;

        public Dialog(@NotNull String __typename, @NotNull FlightsDialogFragment flightsDialogFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsDialogFragment, "flightsDialogFragment");
            this.__typename = __typename;
            this.flightsDialogFragment = flightsDialogFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsDialogFragment getFlightsDialogFragment() {
            return this.flightsDialogFragment;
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
            if (!(other instanceof Dialog)) {
                return false;
            }
            Dialog dialog = (Dialog) other;
            return Intrinsics.m123810e(this.__typename, dialog.__typename) && Intrinsics.m123810e(this.flightsDialogFragment, dialog.flightsDialogFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsDialogFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Dialog(__typename=" + this.__typename + ", flightsDialogFragment=" + this.flightsDialogFragment + ")";
        }
    }

    /* compiled from: FlightsFareChoiceInformation.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Llq/c6$j;", "", "", "__typename", "Lwr/pg;", "flightsToggle", "<init>", "(Ljava/lang/String;Lwr/pg;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lwr/pg;", "()Lwr/pg;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq.c6$j, reason: from toString */
    public static final /* data */ class DisplayAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsToggle flightsToggle;

        public DisplayAction(@NotNull String __typename, @NotNull FlightsToggle flightsToggle) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsToggle, "flightsToggle");
            this.__typename = __typename;
            this.flightsToggle = flightsToggle;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsToggle getFlightsToggle() {
            return this.flightsToggle;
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
            if (!(other instanceof DisplayAction)) {
                return false;
            }
            DisplayAction displayAction = (DisplayAction) other;
            return Intrinsics.m123810e(this.__typename, displayAction.__typename) && Intrinsics.m123810e(this.flightsToggle, displayAction.flightsToggle);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsToggle.hashCode();
        }

        @NotNull
        public String toString() {
            return "DisplayAction(__typename=" + this.__typename + ", flightsToggle=" + this.flightsToggle + ")";
        }
    }

    /* compiled from: FlightsFareChoiceInformation.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Llq/c6$k;", "", "", "__typename", "Llq/q2;", "flightsAnalytics", "<init>", "(Ljava/lang/String;Llq/q2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llq/q2;", "()Llq/q2;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq.c6$k, reason: from toString */
    public static final /* data */ class DisplayAnalytics1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsAnalytics flightsAnalytics;

        public DisplayAnalytics1(@NotNull String __typename, @NotNull FlightsAnalytics flightsAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsAnalytics, "flightsAnalytics");
            this.__typename = __typename;
            this.flightsAnalytics = flightsAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsAnalytics getFlightsAnalytics() {
            return this.flightsAnalytics;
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
            if (!(other instanceof DisplayAnalytics1)) {
                return false;
            }
            DisplayAnalytics1 displayAnalytics1 = (DisplayAnalytics1) other;
            return Intrinsics.m123810e(this.__typename, displayAnalytics1.__typename) && Intrinsics.m123810e(this.flightsAnalytics, displayAnalytics1.flightsAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "DisplayAnalytics1(__typename=" + this.__typename + ", flightsAnalytics=" + this.flightsAnalytics + ")";
        }
    }

    /* compiled from: FlightsFareChoiceInformation.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Llq/c6$l;", "", "", "__typename", "Llq/q2;", "flightsAnalytics", "<init>", "(Ljava/lang/String;Llq/q2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llq/q2;", "()Llq/q2;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq.c6$l, reason: from toString */
    public static final /* data */ class DisplayAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsAnalytics flightsAnalytics;

        public DisplayAnalytics(@NotNull String __typename, @NotNull FlightsAnalytics flightsAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsAnalytics, "flightsAnalytics");
            this.__typename = __typename;
            this.flightsAnalytics = flightsAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsAnalytics getFlightsAnalytics() {
            return this.flightsAnalytics;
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
            if (!(other instanceof DisplayAnalytics)) {
                return false;
            }
            DisplayAnalytics displayAnalytics = (DisplayAnalytics) other;
            return Intrinsics.m123810e(this.__typename, displayAnalytics.__typename) && Intrinsics.m123810e(this.flightsAnalytics, displayAnalytics.flightsAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "DisplayAnalytics(__typename=" + this.__typename + ", flightsAnalytics=" + this.flightsAnalytics + ")";
        }
    }

    /* compiled from: FlightsFareChoiceInformation.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Llq/c6$m;", "", "", PillElement.JSON_PROPERTY_LABEL, "Llq/c6$d0;", "rules", "<init>", "(Ljava/lang/String;Llq/c6$d0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llq/c6$d0;", "()Llq/c6$d0;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq.c6$m, reason: from toString */
    public static final /* data */ class ExpandedRule {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String label;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Rules rules;

        public ExpandedRule(@NotNull String label, @NotNull Rules rules) {
            Intrinsics.checkNotNullParameter(label, "label");
            Intrinsics.checkNotNullParameter(rules, "rules");
            this.label = label;
            this.rules = rules;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getLabel() {
            return this.label;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final Rules getRules() {
            return this.rules;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ExpandedRule)) {
                return false;
            }
            ExpandedRule expandedRule = (ExpandedRule) other;
            return Intrinsics.m123810e(this.label, expandedRule.label) && Intrinsics.m123810e(this.rules, expandedRule.rules);
        }

        public int hashCode() {
            return (this.label.hashCode() * 31) + this.rules.hashCode();
        }

        @NotNull
        public String toString() {
            return "ExpandedRule(label=" + this.label + ", rules=" + this.rules + ")";
        }
    }

    /* compiled from: FlightsFareChoiceInformation.kt */
    @Metadata(m122959d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\bE\b\u0086\b\u0018\u00002\u00020\u0001B\u0083\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000b\u0012\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0013\u001a\u00020\u0002\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u000b\u0012\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u000b\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\b\u0010!\u001a\u0004\u0018\u00010 \u0012\u0006\u0010#\u001a\u00020\"\u0012\b\u0010%\u001a\u0004\u0018\u00010$\u0012\b\u0010'\u001a\u0004\u0018\u00010&\u0012\b\u0010(\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010)\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010+\u001a\u0004\u0018\u00010*\u0012\b\u0010-\u001a\u0004\u0018\u00010,¢\u0006\u0004\b.\u0010/J\u0010\u00100\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b0\u00101J\u0010\u00103\u001a\u000202HÖ\u0001¢\u0006\u0004\b3\u00104J\u001a\u00106\u001a\u00020\b2\b\u00105\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b6\u00107R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u00101R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b;\u00109\u001a\u0004\b<\u00101R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b=\u00109\u001a\u0004\b8\u00101R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b>\u00109\u001a\u0004\b?\u00101R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b@\u00109\u001a\u0004\bA\u00101R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bD\u0010ER\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bF\u00109\u001a\u0004\b@\u00101R\u001f\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\bG\u0010H\u001a\u0004\bB\u0010IR\u001f\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\bJ\u0010H\u001a\u0004\b=\u0010IR\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\bK\u0010L\u001a\u0004\bM\u0010NR\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\bO\u0010P\u001a\u0004\bO\u0010QR \u0010\u0013\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bR\u00109\u0012\u0004\bT\u0010U\u001a\u0004\bS\u00101R \u0010\u0015\u001a\u00020\u00148\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bV\u0010W\u0012\u0004\bY\u0010U\u001a\u0004\bG\u0010XR \u0010\u0017\u001a\u00020\u00168\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bZ\u0010[\u0012\u0004\b]\u0010U\u001a\u0004\bJ\u0010\\R&\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u000b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b^\u0010H\u0012\u0004\b_\u0010U\u001a\u0004\bK\u0010IR\u001f\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b?\u0010H\u001a\u0004\b;\u0010IR \u0010\u001d\u001a\u00020\u001c8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b`\u0010a\u0012\u0004\bc\u0010U\u001a\u0004\bZ\u0010bR \u0010\u001f\u001a\u00020\u001e8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b<\u0010d\u0012\u0004\bf\u0010U\u001a\u0004\b^\u0010eR\u0019\u0010!\u001a\u0004\u0018\u00010 8\u0006¢\u0006\f\n\u0004\bg\u0010h\u001a\u0004\bi\u0010jR\u0017\u0010#\u001a\u00020\"8\u0006¢\u0006\f\n\u0004\bk\u0010l\u001a\u0004\b>\u0010mR\"\u0010%\u001a\u0004\u0018\u00010$8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bM\u0010n\u0012\u0004\bp\u0010U\u001a\u0004\bk\u0010oR\u0019\u0010'\u001a\u0004\u0018\u00010&8\u0006¢\u0006\f\n\u0004\bD\u0010q\u001a\u0004\bF\u0010rR\u0019\u0010(\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bi\u00109\u001a\u0004\b`\u00101R\u0019\u0010)\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bS\u00109\u001a\u0004\bg\u00101R\u0019\u0010+\u001a\u0004\u0018\u00010*8\u0006¢\u0006\f\n\u0004\bA\u0010s\u001a\u0004\bR\u0010tR\u0019\u0010-\u001a\u0004\u0018\u00010,8\u0006¢\u0006\f\n\u0004\b:\u0010u\u001a\u0004\bV\u0010v¨\u0006w"}, m122960d2 = {"Llq/c6$n;", "", "", "__typename", "name", "accessibilityMessage", ConditionArgument.JSON_PROPERTY_IDENTIFIER, FlightsConstants.UPSELL_OFFER_TOKEN, "", "selected", "cabinClass", "", "cabinClassAndBookingCodes", "Llq/c6$d;", "badges", "Llq/c6$e0;", "selectFareAction", "Llq/c6$o;", "fareScrollAnalytics", "totalPrice", "Llq/c6$g;", "chooseFareAction", "Llq/c6$h;", "collapsedRules", "Llq/c6$m;", "expandedRules", "Llq/c6$c;", "amenityHierarchyRules", "Llq/c6$r;", "formattedMainPrice", "Llq/c6$s;", "formattedPrice", "Llq/c6$f0;", "showMoreAmenitiesToggle", "Llq/c6$e;", "baggageFeesInformation", "Llq/c6$c0;", "recommendation", "Llq/c6$f;", "changeCancellationMessages", "multiItemPriceToken", "packageOfferId", "Llq/c6$q;", "flightsOfferNaturalKeys", "Llq/fc;", "flightsPMPJourneyFareFragment", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/util/List;Ljava/util/List;Llq/c6$e0;Llq/c6$o;Ljava/lang/String;Llq/c6$g;Llq/c6$h;Ljava/util/List;Ljava/util/List;Llq/c6$r;Llq/c6$s;Llq/c6$f0;Llq/c6$e;Llq/c6$c0;Llq/c6$f;Ljava/lang/String;Ljava/lang/String;Llq/c6$q;Llq/fc;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "z", "b", "r", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "p", "e", "y", PhoneLaunchActivity.TAG, "Z", Defaults.ABLY_VERSION_PARAM, "()Z", "g", "h", "Ljava/util/List;", "()Ljava/util/List;", "i", "j", "Llq/c6$e0;", "u", "()Llq/c6$e0;", "k", "Llq/c6$o;", "()Llq/c6$o;", "l", "x", "getTotalPrice$annotations", "()V", "m", "Llq/c6$g;", "()Llq/c6$g;", "getChooseFareAction$annotations", "n", "Llq/c6$h;", "()Llq/c6$h;", "getCollapsedRules$annotations", "o", "getExpandedRules$annotations", "q", "Llq/c6$r;", "()Llq/c6$r;", "getFormattedMainPrice$annotations", "Llq/c6$s;", "()Llq/c6$s;", "getFormattedPrice$annotations", "s", "Llq/c6$f0;", "w", "()Llq/c6$f0;", "t", "Llq/c6$e;", "()Llq/c6$e;", "Llq/c6$c0;", "()Llq/c6$c0;", "getRecommendation$annotations", "Llq/c6$f;", "()Llq/c6$f;", "Llq/c6$q;", "()Llq/c6$q;", "Llq/fc;", "()Llq/fc;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq.c6$n, reason: from toString */
    public static final /* data */ class Fare {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String name;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String accessibilityMessage;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final String identifier;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final String upsellOfferToken;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final boolean selected;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        @NotNull
        public final String cabinClass;

        /* renamed from: h, reason: from kotlin metadata and from toString */
        public final List<String> cabinClassAndBookingCodes;

        /* renamed from: i, reason: from kotlin metadata and from toString */
        public final List<Badge> badges;

        /* renamed from: j, reason: from kotlin metadata and from toString */
        @NotNull
        public final SelectFareAction selectFareAction;

        /* renamed from: k, reason: from kotlin metadata and from toString */
        @NotNull
        public final FareScrollAnalytics fareScrollAnalytics;

        /* renamed from: l, reason: from kotlin metadata and from toString */
        @NotNull
        public final String totalPrice;

        /* renamed from: m, reason: from kotlin metadata and from toString */
        @NotNull
        public final ChooseFareAction chooseFareAction;

        /* renamed from: n, reason: from kotlin metadata and from toString */
        @NotNull
        public final CollapsedRules collapsedRules;

        /* renamed from: o, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<ExpandedRule> expandedRules;

        /* renamed from: p, reason: from kotlin metadata and from toString */
        public final List<AmenityHierarchyRule> amenityHierarchyRules;

        /* renamed from: q, reason: from kotlin metadata and from toString */
        @NotNull
        public final FormattedMainPrice formattedMainPrice;

        /* renamed from: r, reason: from kotlin metadata and from toString */
        @NotNull
        public final FormattedPrice formattedPrice;

        /* renamed from: s, reason: from kotlin metadata and from toString */
        public final ShowMoreAmenitiesToggle showMoreAmenitiesToggle;

        /* renamed from: t, reason: from kotlin metadata and from toString */
        @NotNull
        public final BaggageFeesInformation baggageFeesInformation;

        /* renamed from: u, reason: from kotlin metadata and from toString */
        public final Recommendation recommendation;

        /* renamed from: v, reason: from kotlin metadata and from toString */
        public final ChangeCancellationMessages changeCancellationMessages;

        /* renamed from: w, reason: from kotlin metadata and from toString */
        public final String multiItemPriceToken;

        /* renamed from: x, reason: from kotlin metadata and from toString */
        public final String packageOfferId;

        /* renamed from: y, reason: from kotlin metadata and from toString */
        public final FlightsOfferNaturalKeys flightsOfferNaturalKeys;

        /* renamed from: z, reason: from kotlin metadata and from toString */
        public final FlightsPMPJourneyFareFragment flightsPMPJourneyFareFragment;

        public Fare(@NotNull String __typename, @NotNull String name, @NotNull String accessibilityMessage, @NotNull String identifier, @NotNull String upsellOfferToken, boolean z14, @NotNull String cabinClass, List<String> list, List<Badge> list2, @NotNull SelectFareAction selectFareAction, @NotNull FareScrollAnalytics fareScrollAnalytics, @NotNull String totalPrice, @NotNull ChooseFareAction chooseFareAction, @NotNull CollapsedRules collapsedRules, @NotNull List<ExpandedRule> expandedRules, List<AmenityHierarchyRule> list3, @NotNull FormattedMainPrice formattedMainPrice, @NotNull FormattedPrice formattedPrice, ShowMoreAmenitiesToggle showMoreAmenitiesToggle, @NotNull BaggageFeesInformation baggageFeesInformation, Recommendation recommendation, ChangeCancellationMessages changeCancellationMessages, String str, String str2, FlightsOfferNaturalKeys flightsOfferNaturalKeys, FlightsPMPJourneyFareFragment c44662fc) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(accessibilityMessage, "accessibilityMessage");
            Intrinsics.checkNotNullParameter(identifier, "identifier");
            Intrinsics.checkNotNullParameter(upsellOfferToken, "upsellOfferToken");
            Intrinsics.checkNotNullParameter(cabinClass, "cabinClass");
            Intrinsics.checkNotNullParameter(selectFareAction, "selectFareAction");
            Intrinsics.checkNotNullParameter(fareScrollAnalytics, "fareScrollAnalytics");
            Intrinsics.checkNotNullParameter(totalPrice, "totalPrice");
            Intrinsics.checkNotNullParameter(chooseFareAction, "chooseFareAction");
            Intrinsics.checkNotNullParameter(collapsedRules, "collapsedRules");
            Intrinsics.checkNotNullParameter(expandedRules, "expandedRules");
            Intrinsics.checkNotNullParameter(formattedMainPrice, "formattedMainPrice");
            Intrinsics.checkNotNullParameter(formattedPrice, "formattedPrice");
            Intrinsics.checkNotNullParameter(baggageFeesInformation, "baggageFeesInformation");
            this.__typename = __typename;
            this.name = name;
            this.accessibilityMessage = accessibilityMessage;
            this.identifier = identifier;
            this.upsellOfferToken = upsellOfferToken;
            this.selected = z14;
            this.cabinClass = cabinClass;
            this.cabinClassAndBookingCodes = list;
            this.badges = list2;
            this.selectFareAction = selectFareAction;
            this.fareScrollAnalytics = fareScrollAnalytics;
            this.totalPrice = totalPrice;
            this.chooseFareAction = chooseFareAction;
            this.collapsedRules = collapsedRules;
            this.expandedRules = expandedRules;
            this.amenityHierarchyRules = list3;
            this.formattedMainPrice = formattedMainPrice;
            this.formattedPrice = formattedPrice;
            this.showMoreAmenitiesToggle = showMoreAmenitiesToggle;
            this.baggageFeesInformation = baggageFeesInformation;
            this.recommendation = recommendation;
            this.changeCancellationMessages = changeCancellationMessages;
            this.multiItemPriceToken = str;
            this.packageOfferId = str2;
            this.flightsOfferNaturalKeys = flightsOfferNaturalKeys;
            this.flightsPMPJourneyFareFragment = c44662fc;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getAccessibilityMessage() {
            return this.accessibilityMessage;
        }

        /* renamed from: b */
        public final List<AmenityHierarchyRule> m140443b() {
            return this.amenityHierarchyRules;
        }

        /* renamed from: c */
        public final List<Badge> m140444c() {
            return this.badges;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final BaggageFeesInformation getBaggageFeesInformation() {
            return this.baggageFeesInformation;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final String getCabinClass() {
            return this.cabinClass;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Fare)) {
                return false;
            }
            Fare fare = (Fare) other;
            return Intrinsics.m123810e(this.__typename, fare.__typename) && Intrinsics.m123810e(this.name, fare.name) && Intrinsics.m123810e(this.accessibilityMessage, fare.accessibilityMessage) && Intrinsics.m123810e(this.identifier, fare.identifier) && Intrinsics.m123810e(this.upsellOfferToken, fare.upsellOfferToken) && this.selected == fare.selected && Intrinsics.m123810e(this.cabinClass, fare.cabinClass) && Intrinsics.m123810e(this.cabinClassAndBookingCodes, fare.cabinClassAndBookingCodes) && Intrinsics.m123810e(this.badges, fare.badges) && Intrinsics.m123810e(this.selectFareAction, fare.selectFareAction) && Intrinsics.m123810e(this.fareScrollAnalytics, fare.fareScrollAnalytics) && Intrinsics.m123810e(this.totalPrice, fare.totalPrice) && Intrinsics.m123810e(this.chooseFareAction, fare.chooseFareAction) && Intrinsics.m123810e(this.collapsedRules, fare.collapsedRules) && Intrinsics.m123810e(this.expandedRules, fare.expandedRules) && Intrinsics.m123810e(this.amenityHierarchyRules, fare.amenityHierarchyRules) && Intrinsics.m123810e(this.formattedMainPrice, fare.formattedMainPrice) && Intrinsics.m123810e(this.formattedPrice, fare.formattedPrice) && Intrinsics.m123810e(this.showMoreAmenitiesToggle, fare.showMoreAmenitiesToggle) && Intrinsics.m123810e(this.baggageFeesInformation, fare.baggageFeesInformation) && Intrinsics.m123810e(this.recommendation, fare.recommendation) && Intrinsics.m123810e(this.changeCancellationMessages, fare.changeCancellationMessages) && Intrinsics.m123810e(this.multiItemPriceToken, fare.multiItemPriceToken) && Intrinsics.m123810e(this.packageOfferId, fare.packageOfferId) && Intrinsics.m123810e(this.flightsOfferNaturalKeys, fare.flightsOfferNaturalKeys) && Intrinsics.m123810e(this.flightsPMPJourneyFareFragment, fare.flightsPMPJourneyFareFragment);
        }

        /* renamed from: f */
        public final List<String> m140447f() {
            return this.cabinClassAndBookingCodes;
        }

        /* renamed from: g, reason: from getter */
        public final ChangeCancellationMessages getChangeCancellationMessages() {
            return this.changeCancellationMessages;
        }

        @NotNull
        /* renamed from: h, reason: from getter */
        public final ChooseFareAction getChooseFareAction() {
            return this.chooseFareAction;
        }

        public int hashCode() {
            int iHashCode = ((((((((((((this.__typename.hashCode() * 31) + this.name.hashCode()) * 31) + this.accessibilityMessage.hashCode()) * 31) + this.identifier.hashCode()) * 31) + this.upsellOfferToken.hashCode()) * 31) + Boolean.hashCode(this.selected)) * 31) + this.cabinClass.hashCode()) * 31;
            List<String> list = this.cabinClassAndBookingCodes;
            int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
            List<Badge> list2 = this.badges;
            int iHashCode3 = (((((((((((((iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31) + this.selectFareAction.hashCode()) * 31) + this.fareScrollAnalytics.hashCode()) * 31) + this.totalPrice.hashCode()) * 31) + this.chooseFareAction.hashCode()) * 31) + this.collapsedRules.hashCode()) * 31) + this.expandedRules.hashCode()) * 31;
            List<AmenityHierarchyRule> list3 = this.amenityHierarchyRules;
            int iHashCode4 = (((((iHashCode3 + (list3 == null ? 0 : list3.hashCode())) * 31) + this.formattedMainPrice.hashCode()) * 31) + this.formattedPrice.hashCode()) * 31;
            ShowMoreAmenitiesToggle showMoreAmenitiesToggle = this.showMoreAmenitiesToggle;
            int iHashCode5 = (((iHashCode4 + (showMoreAmenitiesToggle == null ? 0 : showMoreAmenitiesToggle.hashCode())) * 31) + this.baggageFeesInformation.hashCode()) * 31;
            Recommendation recommendation = this.recommendation;
            int iHashCode6 = (iHashCode5 + (recommendation == null ? 0 : recommendation.hashCode())) * 31;
            ChangeCancellationMessages changeCancellationMessages = this.changeCancellationMessages;
            int iHashCode7 = (iHashCode6 + (changeCancellationMessages == null ? 0 : changeCancellationMessages.hashCode())) * 31;
            String str = this.multiItemPriceToken;
            int iHashCode8 = (iHashCode7 + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.packageOfferId;
            int iHashCode9 = (iHashCode8 + (str2 == null ? 0 : str2.hashCode())) * 31;
            FlightsOfferNaturalKeys flightsOfferNaturalKeys = this.flightsOfferNaturalKeys;
            int iHashCode10 = (iHashCode9 + (flightsOfferNaturalKeys == null ? 0 : flightsOfferNaturalKeys.hashCode())) * 31;
            FlightsPMPJourneyFareFragment c44662fc = this.flightsPMPJourneyFareFragment;
            return iHashCode10 + (c44662fc != null ? c44662fc.hashCode() : 0);
        }

        @NotNull
        /* renamed from: i, reason: from getter */
        public final CollapsedRules getCollapsedRules() {
            return this.collapsedRules;
        }

        @NotNull
        /* renamed from: j */
        public final List<ExpandedRule> m140451j() {
            return this.expandedRules;
        }

        @NotNull
        /* renamed from: k, reason: from getter */
        public final FareScrollAnalytics getFareScrollAnalytics() {
            return this.fareScrollAnalytics;
        }

        /* renamed from: l, reason: from getter */
        public final FlightsOfferNaturalKeys getFlightsOfferNaturalKeys() {
            return this.flightsOfferNaturalKeys;
        }

        /* renamed from: m, reason: from getter */
        public final FlightsPMPJourneyFareFragment getFlightsPMPJourneyFareFragment() {
            return this.flightsPMPJourneyFareFragment;
        }

        @NotNull
        /* renamed from: n, reason: from getter */
        public final FormattedMainPrice getFormattedMainPrice() {
            return this.formattedMainPrice;
        }

        @NotNull
        /* renamed from: o, reason: from getter */
        public final FormattedPrice getFormattedPrice() {
            return this.formattedPrice;
        }

        @NotNull
        /* renamed from: p, reason: from getter */
        public final String getIdentifier() {
            return this.identifier;
        }

        /* renamed from: q, reason: from getter */
        public final String getMultiItemPriceToken() {
            return this.multiItemPriceToken;
        }

        @NotNull
        /* renamed from: r, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* renamed from: s, reason: from getter */
        public final String getPackageOfferId() {
            return this.packageOfferId;
        }

        /* renamed from: t, reason: from getter */
        public final Recommendation getRecommendation() {
            return this.recommendation;
        }

        @NotNull
        public String toString() {
            return "Fare(__typename=" + this.__typename + ", name=" + this.name + ", accessibilityMessage=" + this.accessibilityMessage + ", identifier=" + this.identifier + ", upsellOfferToken=" + this.upsellOfferToken + ", selected=" + this.selected + ", cabinClass=" + this.cabinClass + ", cabinClassAndBookingCodes=" + this.cabinClassAndBookingCodes + ", badges=" + this.badges + ", selectFareAction=" + this.selectFareAction + ", fareScrollAnalytics=" + this.fareScrollAnalytics + ", totalPrice=" + this.totalPrice + ", chooseFareAction=" + this.chooseFareAction + ", collapsedRules=" + this.collapsedRules + ", expandedRules=" + this.expandedRules + ", amenityHierarchyRules=" + this.amenityHierarchyRules + ", formattedMainPrice=" + this.formattedMainPrice + ", formattedPrice=" + this.formattedPrice + ", showMoreAmenitiesToggle=" + this.showMoreAmenitiesToggle + ", baggageFeesInformation=" + this.baggageFeesInformation + ", recommendation=" + this.recommendation + ", changeCancellationMessages=" + this.changeCancellationMessages + ", multiItemPriceToken=" + this.multiItemPriceToken + ", packageOfferId=" + this.packageOfferId + ", flightsOfferNaturalKeys=" + this.flightsOfferNaturalKeys + ", flightsPMPJourneyFareFragment=" + this.flightsPMPJourneyFareFragment + ")";
        }

        @NotNull
        /* renamed from: u, reason: from getter */
        public final SelectFareAction getSelectFareAction() {
            return this.selectFareAction;
        }

        /* renamed from: v, reason: from getter */
        public final boolean getSelected() {
            return this.selected;
        }

        /* renamed from: w, reason: from getter */
        public final ShowMoreAmenitiesToggle getShowMoreAmenitiesToggle() {
            return this.showMoreAmenitiesToggle;
        }

        @NotNull
        /* renamed from: x, reason: from getter */
        public final String getTotalPrice() {
            return this.totalPrice;
        }

        @NotNull
        /* renamed from: y, reason: from getter */
        public final String getUpsellOfferToken() {
            return this.upsellOfferToken;
        }

        @NotNull
        /* renamed from: z, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }
    }

    /* compiled from: FlightsFareChoiceInformation.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Llq/c6$o;", "", "", "__typename", "Llq/q2;", "flightsAnalytics", "<init>", "(Ljava/lang/String;Llq/q2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llq/q2;", "()Llq/q2;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq.c6$o, reason: from toString */
    public static final /* data */ class FareScrollAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsAnalytics flightsAnalytics;

        public FareScrollAnalytics(@NotNull String __typename, @NotNull FlightsAnalytics flightsAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsAnalytics, "flightsAnalytics");
            this.__typename = __typename;
            this.flightsAnalytics = flightsAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsAnalytics getFlightsAnalytics() {
            return this.flightsAnalytics;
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
            if (!(other instanceof FareScrollAnalytics)) {
                return false;
            }
            FareScrollAnalytics fareScrollAnalytics = (FareScrollAnalytics) other;
            return Intrinsics.m123810e(this.__typename, fareScrollAnalytics.__typename) && Intrinsics.m123810e(this.flightsAnalytics, fareScrollAnalytics.flightsAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "FareScrollAnalytics(__typename=" + this.__typename + ", flightsAnalytics=" + this.flightsAnalytics + ")";
        }
    }

    /* compiled from: FlightsFareChoiceInformation.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Llq/c6$p;", "", "", "__typename", "Lxw/l;", "flightNaturalKey", "<init>", "(Ljava/lang/String;Lxw/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lxw/l;", "()Lxw/l;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq.c6$p, reason: from toString */
    public static final /* data */ class FlightNaturalKey {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final p755xw.FlightNaturalKey flightNaturalKey;

        public FlightNaturalKey(@NotNull String __typename, @NotNull p755xw.FlightNaturalKey flightNaturalKey) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightNaturalKey, "flightNaturalKey");
            this.__typename = __typename;
            this.flightNaturalKey = flightNaturalKey;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final p755xw.FlightNaturalKey getFlightNaturalKey() {
            return this.flightNaturalKey;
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
            if (!(other instanceof FlightNaturalKey)) {
                return false;
            }
            FlightNaturalKey flightNaturalKey = (FlightNaturalKey) other;
            return Intrinsics.m123810e(this.__typename, flightNaturalKey.__typename) && Intrinsics.m123810e(this.flightNaturalKey, flightNaturalKey.flightNaturalKey);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightNaturalKey.hashCode();
        }

        @NotNull
        public String toString() {
            return "FlightNaturalKey(__typename=" + this.__typename + ", flightNaturalKey=" + this.flightNaturalKey + ")";
        }
    }

    /* compiled from: FlightsFareChoiceInformation.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Llq/c6$q;", "", "Llq/c6$p;", "flightNaturalKey", "", "Llq/c6$a0;", "packagedProductsNaturalKeys", "<init>", "(Llq/c6$p;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Llq/c6$p;", "()Llq/c6$p;", "b", "Ljava/util/List;", "()Ljava/util/List;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq.c6$q, reason: from toString */
    public static final /* data */ class FlightsOfferNaturalKeys {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightNaturalKey flightNaturalKey;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final List<PackagedProductsNaturalKey> packagedProductsNaturalKeys;

        public FlightsOfferNaturalKeys(@NotNull FlightNaturalKey flightNaturalKey, List<PackagedProductsNaturalKey> list) {
            Intrinsics.checkNotNullParameter(flightNaturalKey, "flightNaturalKey");
            this.flightNaturalKey = flightNaturalKey;
            this.packagedProductsNaturalKeys = list;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightNaturalKey getFlightNaturalKey() {
            return this.flightNaturalKey;
        }

        /* renamed from: b */
        public final List<PackagedProductsNaturalKey> m140473b() {
            return this.packagedProductsNaturalKeys;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FlightsOfferNaturalKeys)) {
                return false;
            }
            FlightsOfferNaturalKeys flightsOfferNaturalKeys = (FlightsOfferNaturalKeys) other;
            return Intrinsics.m123810e(this.flightNaturalKey, flightsOfferNaturalKeys.flightNaturalKey) && Intrinsics.m123810e(this.packagedProductsNaturalKeys, flightsOfferNaturalKeys.packagedProductsNaturalKeys);
        }

        public int hashCode() {
            int iHashCode = this.flightNaturalKey.hashCode() * 31;
            List<PackagedProductsNaturalKey> list = this.packagedProductsNaturalKeys;
            return iHashCode + (list == null ? 0 : list.hashCode());
        }

        @NotNull
        public String toString() {
            return "FlightsOfferNaturalKeys(flightNaturalKey=" + this.flightNaturalKey + ", packagedProductsNaturalKeys=" + this.packagedProductsNaturalKeys + ")";
        }
    }

    /* compiled from: FlightsFareChoiceInformation.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Llq/c6$r;", "", "", "completeText", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq.c6$r, reason: from toString */
    public static final /* data */ class FormattedMainPrice {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String completeText;

        public FormattedMainPrice(@NotNull String completeText) {
            Intrinsics.checkNotNullParameter(completeText, "completeText");
            this.completeText = completeText;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getCompleteText() {
            return this.completeText;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof FormattedMainPrice) && Intrinsics.m123810e(this.completeText, ((FormattedMainPrice) other).completeText);
        }

        public int hashCode() {
            return this.completeText.hashCode();
        }

        @NotNull
        public String toString() {
            return "FormattedMainPrice(completeText=" + this.completeText + ")";
        }
    }

    /* compiled from: FlightsFareChoiceInformation.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Llq/c6$s;", "", "", "completeText", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq.c6$s, reason: from toString */
    public static final /* data */ class FormattedPrice {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String completeText;

        public FormattedPrice(@NotNull String completeText) {
            Intrinsics.checkNotNullParameter(completeText, "completeText");
            this.completeText = completeText;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getCompleteText() {
            return this.completeText;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof FormattedPrice) && Intrinsics.m123810e(this.completeText, ((FormattedPrice) other).completeText);
        }

        public int hashCode() {
            return this.completeText.hashCode();
        }

        @NotNull
        public String toString() {
            return "FormattedPrice(completeText=" + this.completeText + ")";
        }
    }

    /* compiled from: FlightsFareChoiceInformation.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Llq/c6$t;", "", "", "__typename", "Llq/fi;", "uIGraphicFragment", "<init>", "(Ljava/lang/String;Llq/fi;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llq/fi;", "()Llq/fi;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq.c6$t, reason: from toString */
    public static final /* data */ class Graphic {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final UIGraphicFragment uIGraphicFragment;

        public Graphic(@NotNull String __typename, @NotNull UIGraphicFragment uIGraphicFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(uIGraphicFragment, "uIGraphicFragment");
            this.__typename = __typename;
            this.uIGraphicFragment = uIGraphicFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final UIGraphicFragment getUIGraphicFragment() {
            return this.uIGraphicFragment;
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
            return Intrinsics.m123810e(this.__typename, graphic.__typename) && Intrinsics.m123810e(this.uIGraphicFragment, graphic.uIGraphicFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.uIGraphicFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Graphic(__typename=" + this.__typename + ", uIGraphicFragment=" + this.uIGraphicFragment + ")";
        }
    }

    /* compiled from: FlightsFareChoiceInformation.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Llq/c6$u;", "", "", "longMessage", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq.c6$u, reason: from toString */
    public static final /* data */ class Heading {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String longMessage;

        public Heading(@NotNull String longMessage) {
            Intrinsics.checkNotNullParameter(longMessage, "longMessage");
            this.longMessage = longMessage;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getLongMessage() {
            return this.longMessage;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Heading) && Intrinsics.m123810e(this.longMessage, ((Heading) other).longMessage);
        }

        public int hashCode() {
            return this.longMessage.hashCode();
        }

        @NotNull
        public String toString() {
            return "Heading(longMessage=" + this.longMessage + ")";
        }
    }

    /* compiled from: FlightsFareChoiceInformation.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Llq/c6$v;", "", "", "id", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq.c6$v, reason: from toString */
    public static final /* data */ class Icon1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String id;

        public Icon1(@NotNull String id4) {
            Intrinsics.checkNotNullParameter(id4, "id");
            this.id = id4;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getId() {
            return this.id;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Icon1) && Intrinsics.m123810e(this.id, ((Icon1) other).id);
        }

        public int hashCode() {
            return this.id.hashCode();
        }

        @NotNull
        public String toString() {
            return "Icon1(id=" + this.id + ")";
        }
    }

    /* compiled from: FlightsFareChoiceInformation.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Llq/c6$w;", "", "", "id", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq.c6$w, reason: from toString */
    public static final /* data */ class Icon {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String id;

        public Icon(@NotNull String id4) {
            Intrinsics.checkNotNullParameter(id4, "id");
            this.id = id4;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getId() {
            return this.id;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Icon) && Intrinsics.m123810e(this.id, ((Icon) other).id);
        }

        public int hashCode() {
            return this.id.hashCode();
        }

        @NotNull
        public String toString() {
            return "Icon(id=" + this.id + ")";
        }
    }

    /* compiled from: FlightsFareChoiceInformation.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Llq/c6$x;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq.c6$x, reason: from toString */
    public static final /* data */ class Item {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String text;

        public Item(@NotNull String text) {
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
            return (other instanceof Item) && Intrinsics.m123810e(this.text, ((Item) other).text);
        }

        public int hashCode() {
            return this.text.hashCode();
        }

        @NotNull
        public String toString() {
            return "Item(text=" + this.text + ")";
        }
    }

    /* compiled from: FlightsFareChoiceInformation.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\nR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Llq/c6$y;", "", "", "completeText", "", "Llq/c6$x;", "items", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ljava/util/List;", "()Ljava/util/List;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq.c6$y, reason: from toString */
    public static final /* data */ class Message {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String completeText;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Item> items;

        public Message(@NotNull String completeText, @NotNull List<Item> items) {
            Intrinsics.checkNotNullParameter(completeText, "completeText");
            Intrinsics.checkNotNullParameter(items, "items");
            this.completeText = completeText;
            this.items = items;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getCompleteText() {
            return this.completeText;
        }

        @NotNull
        /* renamed from: b */
        public final List<Item> m140483b() {
            return this.items;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Message)) {
                return false;
            }
            Message message = (Message) other;
            return Intrinsics.m123810e(this.completeText, message.completeText) && Intrinsics.m123810e(this.items, message.items);
        }

        public int hashCode() {
            return (this.completeText.hashCode() * 31) + this.items.hashCode();
        }

        @NotNull
        public String toString() {
            return "Message(completeText=" + this.completeText + ", items=" + this.items + ")";
        }
    }

    /* compiled from: FlightsFareChoiceInformation.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Llq/c6$z;", "", "", "__typename", "Llq/q2;", "flightsAnalytics", "<init>", "(Ljava/lang/String;Llq/q2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llq/q2;", "()Llq/q2;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq.c6$z, reason: from toString */
    public static final /* data */ class OnViewedAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsAnalytics flightsAnalytics;

        public OnViewedAnalytics(@NotNull String __typename, @NotNull FlightsAnalytics flightsAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsAnalytics, "flightsAnalytics");
            this.__typename = __typename;
            this.flightsAnalytics = flightsAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsAnalytics getFlightsAnalytics() {
            return this.flightsAnalytics;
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
            if (!(other instanceof OnViewedAnalytics)) {
                return false;
            }
            OnViewedAnalytics onViewedAnalytics = (OnViewedAnalytics) other;
            return Intrinsics.m123810e(this.__typename, onViewedAnalytics.__typename) && Intrinsics.m123810e(this.flightsAnalytics, onViewedAnalytics.flightsAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnViewedAnalytics(__typename=" + this.__typename + ", flightsAnalytics=" + this.flightsAnalytics + ")";
        }
    }

    public FlightsFareChoiceInformation(@NotNull Heading heading, @NotNull String message, @NotNull String tripTypePerTraveler, @NotNull DisplayAnalytics displayAnalytics, List<Fare> list, List<Dialog> list2, List<PriceMatchPromiseDialog> list3) {
        Intrinsics.checkNotNullParameter(heading, "heading");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(tripTypePerTraveler, "tripTypePerTraveler");
        Intrinsics.checkNotNullParameter(displayAnalytics, "displayAnalytics");
        this.heading = heading;
        this.message = message;
        this.tripTypePerTraveler = tripTypePerTraveler;
        this.displayAnalytics = displayAnalytics;
        this.fares = list;
        this.dialogs = list2;
        this.priceMatchPromiseDialogs = list3;
    }

    /* renamed from: a */
    public final List<Dialog> m140391a() {
        return this.dialogs;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final DisplayAnalytics getDisplayAnalytics() {
        return this.displayAnalytics;
    }

    /* renamed from: c */
    public final List<Fare> m140393c() {
        return this.fares;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final Heading getHeading() {
        return this.heading;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsFareChoiceInformation)) {
            return false;
        }
        FlightsFareChoiceInformation flightsFareChoiceInformation = (FlightsFareChoiceInformation) other;
        return Intrinsics.m123810e(this.heading, flightsFareChoiceInformation.heading) && Intrinsics.m123810e(this.message, flightsFareChoiceInformation.message) && Intrinsics.m123810e(this.tripTypePerTraveler, flightsFareChoiceInformation.tripTypePerTraveler) && Intrinsics.m123810e(this.displayAnalytics, flightsFareChoiceInformation.displayAnalytics) && Intrinsics.m123810e(this.fares, flightsFareChoiceInformation.fares) && Intrinsics.m123810e(this.dialogs, flightsFareChoiceInformation.dialogs) && Intrinsics.m123810e(this.priceMatchPromiseDialogs, flightsFareChoiceInformation.priceMatchPromiseDialogs);
    }

    /* renamed from: f */
    public final List<PriceMatchPromiseDialog> m140396f() {
        return this.priceMatchPromiseDialogs;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final String getTripTypePerTraveler() {
        return this.tripTypePerTraveler;
    }

    public int hashCode() {
        int iHashCode = ((((((this.heading.hashCode() * 31) + this.message.hashCode()) * 31) + this.tripTypePerTraveler.hashCode()) * 31) + this.displayAnalytics.hashCode()) * 31;
        List<Fare> list = this.fares;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<Dialog> list2 = this.dialogs;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<PriceMatchPromiseDialog> list3 = this.priceMatchPromiseDialogs;
        return iHashCode3 + (list3 != null ? list3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "FlightsFareChoiceInformation(heading=" + this.heading + ", message=" + this.message + ", tripTypePerTraveler=" + this.tripTypePerTraveler + ", displayAnalytics=" + this.displayAnalytics + ", fares=" + this.fares + ", dialogs=" + this.dialogs + ", priceMatchPromiseDialogs=" + this.priceMatchPromiseDialogs + ")";
    }
}
