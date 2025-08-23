package p520px;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: LodgingInstallmentPlan.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001:\u0003\u0015\u0016\u0013B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0017"}, m122960d2 = {"Lpx/a;", "Lma/m0;", "Lpx/a$b;", "installmentPlanDetails", "<init>", "(Lpx/a$b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lpx/a$b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lpx/a$b;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: px.a, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class LodgingInstallmentPlan implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final InstallmentPlanDetails installmentPlanDetails;

    /* compiled from: LodgingInstallmentPlan.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lpx/a$a;", "", "", Element.JSON_PROPERTY_KEY, "value", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: px.a$a, reason: from toString */
    public static final /* data */ class ElementAttribute {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String key;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String value;

        public ElementAttribute(@NotNull String key, @NotNull String value) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(value, "value");
            this.key = key;
            this.value = value;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getKey() {
            return this.key;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getValue() {
            return this.value;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ElementAttribute)) {
                return false;
            }
            ElementAttribute elementAttribute = (ElementAttribute) other;
            return Intrinsics.m123810e(this.key, elementAttribute.key) && Intrinsics.m123810e(this.value, elementAttribute.value);
        }

        public int hashCode() {
            return (this.key.hashCode() * 31) + this.value.hashCode();
        }

        @NotNull
        public String toString() {
            return "ElementAttribute(key=" + this.key + ", value=" + this.value + ")";
        }
    }

    /* compiled from: LodgingInstallmentPlan.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lpx/a$b;", "", "", "__typename", "Lpx/a$c;", "onAffirmInstallmentPlanDetails", "<init>", "(Ljava/lang/String;Lpx/a$c;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lpx/a$c;", "()Lpx/a$c;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: px.a$b, reason: from toString */
    public static final /* data */ class InstallmentPlanDetails {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final OnAffirmInstallmentPlanDetails onAffirmInstallmentPlanDetails;

        public InstallmentPlanDetails(@NotNull String __typename, OnAffirmInstallmentPlanDetails onAffirmInstallmentPlanDetails) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.onAffirmInstallmentPlanDetails = onAffirmInstallmentPlanDetails;
        }

        /* renamed from: a, reason: from getter */
        public final OnAffirmInstallmentPlanDetails getOnAffirmInstallmentPlanDetails() {
            return this.onAffirmInstallmentPlanDetails;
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
            if (!(other instanceof InstallmentPlanDetails)) {
                return false;
            }
            InstallmentPlanDetails installmentPlanDetails = (InstallmentPlanDetails) other;
            return Intrinsics.m123810e(this.__typename, installmentPlanDetails.__typename) && Intrinsics.m123810e(this.onAffirmInstallmentPlanDetails, installmentPlanDetails.onAffirmInstallmentPlanDetails);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            OnAffirmInstallmentPlanDetails onAffirmInstallmentPlanDetails = this.onAffirmInstallmentPlanDetails;
            return iHashCode + (onAffirmInstallmentPlanDetails == null ? 0 : onAffirmInstallmentPlanDetails.hashCode());
        }

        @NotNull
        public String toString() {
            return "InstallmentPlanDetails(__typename=" + this.__typename + ", onAffirmInstallmentPlanDetails=" + this.onAffirmInstallmentPlanDetails + ")";
        }
    }

    /* compiled from: LodgingInstallmentPlan.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\nR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lpx/a$c;", "", "", "apiKey", "", "Lpx/a$a;", "elementAttributes", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ljava/util/List;", "()Ljava/util/List;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: px.a$c, reason: from toString */
    public static final /* data */ class OnAffirmInstallmentPlanDetails {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String apiKey;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<ElementAttribute> elementAttributes;

        public OnAffirmInstallmentPlanDetails(@NotNull String apiKey, @NotNull List<ElementAttribute> elementAttributes) {
            Intrinsics.checkNotNullParameter(apiKey, "apiKey");
            Intrinsics.checkNotNullParameter(elementAttributes, "elementAttributes");
            this.apiKey = apiKey;
            this.elementAttributes = elementAttributes;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getApiKey() {
            return this.apiKey;
        }

        @NotNull
        /* renamed from: b */
        public final List<ElementAttribute> m192141b() {
            return this.elementAttributes;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnAffirmInstallmentPlanDetails)) {
                return false;
            }
            OnAffirmInstallmentPlanDetails onAffirmInstallmentPlanDetails = (OnAffirmInstallmentPlanDetails) other;
            return Intrinsics.m123810e(this.apiKey, onAffirmInstallmentPlanDetails.apiKey) && Intrinsics.m123810e(this.elementAttributes, onAffirmInstallmentPlanDetails.elementAttributes);
        }

        public int hashCode() {
            return (this.apiKey.hashCode() * 31) + this.elementAttributes.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnAffirmInstallmentPlanDetails(apiKey=" + this.apiKey + ", elementAttributes=" + this.elementAttributes + ")";
        }
    }

    public LodgingInstallmentPlan(@NotNull InstallmentPlanDetails installmentPlanDetails) {
        Intrinsics.checkNotNullParameter(installmentPlanDetails, "installmentPlanDetails");
        this.installmentPlanDetails = installmentPlanDetails;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final InstallmentPlanDetails getInstallmentPlanDetails() {
        return this.installmentPlanDetails;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof LodgingInstallmentPlan) && Intrinsics.m123810e(this.installmentPlanDetails, ((LodgingInstallmentPlan) other).installmentPlanDetails);
    }

    public int hashCode() {
        return this.installmentPlanDetails.hashCode();
    }

    @NotNull
    public String toString() {
        return "LodgingInstallmentPlan(installmentPlanDetails=" + this.installmentPlanDetails + ")";
    }
}
