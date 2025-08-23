package p183dn;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.CarConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.qr0;
import md0.uh1;
import md0.wh1;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripCostEstimatorTypeAhead.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0016\b\u0086\b\u0018\u00002\u00020\u0001:\u0002(%B=\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00062\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u001eR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001f\u001a\u0004\b\u0018\u0010 R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010\u0010R\u0017\u0010\n\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b$\u0010\"\u001a\u0004\b%\u0010\u0010R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)¨\u0006*"}, m122960d2 = {"Ldn/c9;", "Lma/m0;", "Ldn/c9$b;", "typeaheadInfo", "Lmd0/qr0;", "renderType", "", "readOnly", "", "placeholder", PillElement.JSON_PROPERTY_LABEL, "Ldn/c9$a;", "leftIcon", "<init>", "(Ldn/c9$b;Lmd0/qr0;ZLjava/lang/String;Ljava/lang/String;Ldn/c9$a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "d", "Ldn/c9$b;", PhoneLaunchActivity.TAG, "()Ldn/c9$b;", "e", "Lmd0/qr0;", "()Lmd0/qr0;", "Z", "()Z", "g", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "h", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "i", "Ldn/c9$a;", "b", "()Ldn/c9$a;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: dn.c9, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class TripCostEstimatorTypeAhead implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final TypeaheadInfo typeaheadInfo;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final qr0 renderType;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final boolean readOnly;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final String placeholder;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final String label;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final LeftIcon leftIcon;

    /* compiled from: TripCostEstimatorTypeAhead.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0014\u0010\fR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0017\u0010\u001aR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u001b\u001a\u0004\b\u0018\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Ldn/c9$a;", "", "", "token", "id", "Lmd0/uh1;", "size", "Lmd0/wh1;", "theme", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lmd0/uh1;Lmd0/wh1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "d", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/uh1;", "()Lmd0/uh1;", "Lmd0/wh1;", "()Lmd0/wh1;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dn.c9$a, reason: from toString */
    public static final /* data */ class LeftIcon {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String token;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String id;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final uh1 size;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final wh1 theme;

        public LeftIcon(@NotNull String token, @NotNull String id4, uh1 uh1Var, wh1 wh1Var) {
            Intrinsics.checkNotNullParameter(token, "token");
            Intrinsics.checkNotNullParameter(id4, "id");
            this.token = token;
            this.id = id4;
            this.size = uh1Var;
            this.theme = wh1Var;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* renamed from: b, reason: from getter */
        public final uh1 getSize() {
            return this.size;
        }

        /* renamed from: c, reason: from getter */
        public final wh1 getTheme() {
            return this.theme;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final String getToken() {
            return this.token;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LeftIcon)) {
                return false;
            }
            LeftIcon leftIcon = (LeftIcon) other;
            return Intrinsics.m123810e(this.token, leftIcon.token) && Intrinsics.m123810e(this.id, leftIcon.id) && this.size == leftIcon.size && this.theme == leftIcon.theme;
        }

        public int hashCode() {
            int iHashCode = ((this.token.hashCode() * 31) + this.id.hashCode()) * 31;
            uh1 uh1Var = this.size;
            int iHashCode2 = (iHashCode + (uh1Var == null ? 0 : uh1Var.hashCode())) * 31;
            wh1 wh1Var = this.theme;
            return iHashCode2 + (wh1Var != null ? wh1Var.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "LeftIcon(token=" + this.token + ", id=" + this.id + ", size=" + this.size + ", theme=" + this.theme + ")";
        }
    }

    /* compiled from: TripCostEstimatorTypeAhead.kt */
    @Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b \b\u0086\b\u0018\u00002\u00020\u0001Be\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\n\u001a\u00020\u0004\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0016\u001a\u00020\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001b\u001a\u0004\b\u001f\u0010\u001dR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b \u0010\"R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0019\u001a\u0004\b\u001a\u0010\u0012R\u0017\u0010\n\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b#\u0010\u001b\u001a\u0004\b$\u0010\u001dR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b%\u0010\u0019\u001a\u0004\b&\u0010\u0012R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b$\u0010\u0019\u001a\u0004\b\u001e\u0010\u0012R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b&\u0010\u0019\u001a\u0004\b#\u0010\u0012R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001c\u0010!\u001a\u0004\b%\u0010\"¨\u0006'"}, m122960d2 = {"Ldn/c9$b;", "", "", "client", "", "isDestination", "personalize", "", "maxNumberOfResults", "domain", "trending", "typeaheadFeatures", CarConstants.KEY_LINE_OF_BUSINESS, "regionId", "regionType", "<init>", "(Ljava/lang/String;ZZLjava/lang/Integer;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Z", "j", "()Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", "d", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", PhoneLaunchActivity.TAG, "h", "g", "i", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dn.c9$b, reason: from toString */
    public static final /* data */ class TypeaheadInfo {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String client;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final boolean isDestination;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final boolean personalize;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final Integer maxNumberOfResults;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final String domain;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final boolean trending;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        public final String typeaheadFeatures;

        /* renamed from: h, reason: from kotlin metadata and from toString */
        public final String lineOfBusiness;

        /* renamed from: i, reason: from kotlin metadata and from toString */
        public final String regionId;

        /* renamed from: j, reason: from kotlin metadata and from toString */
        public final Integer regionType;

        public TypeaheadInfo(String str, boolean z14, boolean z15, Integer num, String str2, boolean z16, String str3, String str4, String str5, Integer num2) {
            this.client = str;
            this.isDestination = z14;
            this.personalize = z15;
            this.maxNumberOfResults = num;
            this.domain = str2;
            this.trending = z16;
            this.typeaheadFeatures = str3;
            this.lineOfBusiness = str4;
            this.regionId = str5;
            this.regionType = num2;
        }

        /* renamed from: a, reason: from getter */
        public final String getClient() {
            return this.client;
        }

        /* renamed from: b, reason: from getter */
        public final String getDomain() {
            return this.domain;
        }

        /* renamed from: c, reason: from getter */
        public final String getLineOfBusiness() {
            return this.lineOfBusiness;
        }

        /* renamed from: d, reason: from getter */
        public final Integer getMaxNumberOfResults() {
            return this.maxNumberOfResults;
        }

        /* renamed from: e, reason: from getter */
        public final boolean getPersonalize() {
            return this.personalize;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TypeaheadInfo)) {
                return false;
            }
            TypeaheadInfo typeaheadInfo = (TypeaheadInfo) other;
            return Intrinsics.m123810e(this.client, typeaheadInfo.client) && this.isDestination == typeaheadInfo.isDestination && this.personalize == typeaheadInfo.personalize && Intrinsics.m123810e(this.maxNumberOfResults, typeaheadInfo.maxNumberOfResults) && Intrinsics.m123810e(this.domain, typeaheadInfo.domain) && this.trending == typeaheadInfo.trending && Intrinsics.m123810e(this.typeaheadFeatures, typeaheadInfo.typeaheadFeatures) && Intrinsics.m123810e(this.lineOfBusiness, typeaheadInfo.lineOfBusiness) && Intrinsics.m123810e(this.regionId, typeaheadInfo.regionId) && Intrinsics.m123810e(this.regionType, typeaheadInfo.regionType);
        }

        /* renamed from: f, reason: from getter */
        public final String getRegionId() {
            return this.regionId;
        }

        /* renamed from: g, reason: from getter */
        public final Integer getRegionType() {
            return this.regionType;
        }

        /* renamed from: h, reason: from getter */
        public final boolean getTrending() {
            return this.trending;
        }

        public int hashCode() {
            String str = this.client;
            int iHashCode = (((((str == null ? 0 : str.hashCode()) * 31) + Boolean.hashCode(this.isDestination)) * 31) + Boolean.hashCode(this.personalize)) * 31;
            Integer num = this.maxNumberOfResults;
            int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
            String str2 = this.domain;
            int iHashCode3 = (((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + Boolean.hashCode(this.trending)) * 31;
            String str3 = this.typeaheadFeatures;
            int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.lineOfBusiness;
            int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.regionId;
            int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
            Integer num2 = this.regionType;
            return iHashCode6 + (num2 != null ? num2.hashCode() : 0);
        }

        /* renamed from: i, reason: from getter */
        public final String getTypeaheadFeatures() {
            return this.typeaheadFeatures;
        }

        /* renamed from: j, reason: from getter */
        public final boolean getIsDestination() {
            return this.isDestination;
        }

        @NotNull
        public String toString() {
            return "TypeaheadInfo(client=" + this.client + ", isDestination=" + this.isDestination + ", personalize=" + this.personalize + ", maxNumberOfResults=" + this.maxNumberOfResults + ", domain=" + this.domain + ", trending=" + this.trending + ", typeaheadFeatures=" + this.typeaheadFeatures + ", lineOfBusiness=" + this.lineOfBusiness + ", regionId=" + this.regionId + ", regionType=" + this.regionType + ")";
        }
    }

    public TripCostEstimatorTypeAhead(@NotNull TypeaheadInfo typeaheadInfo, qr0 qr0Var, boolean z14, String str, @NotNull String label, LeftIcon leftIcon) {
        Intrinsics.checkNotNullParameter(typeaheadInfo, "typeaheadInfo");
        Intrinsics.checkNotNullParameter(label, "label");
        this.typeaheadInfo = typeaheadInfo;
        this.renderType = qr0Var;
        this.readOnly = z14;
        this.placeholder = str;
        this.label = label;
        this.leftIcon = leftIcon;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* renamed from: b, reason: from getter */
    public final LeftIcon getLeftIcon() {
        return this.leftIcon;
    }

    /* renamed from: c, reason: from getter */
    public final String getPlaceholder() {
        return this.placeholder;
    }

    /* renamed from: d, reason: from getter */
    public final boolean getReadOnly() {
        return this.readOnly;
    }

    /* renamed from: e, reason: from getter */
    public final qr0 getRenderType() {
        return this.renderType;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripCostEstimatorTypeAhead)) {
            return false;
        }
        TripCostEstimatorTypeAhead tripCostEstimatorTypeAhead = (TripCostEstimatorTypeAhead) other;
        return Intrinsics.m123810e(this.typeaheadInfo, tripCostEstimatorTypeAhead.typeaheadInfo) && this.renderType == tripCostEstimatorTypeAhead.renderType && this.readOnly == tripCostEstimatorTypeAhead.readOnly && Intrinsics.m123810e(this.placeholder, tripCostEstimatorTypeAhead.placeholder) && Intrinsics.m123810e(this.label, tripCostEstimatorTypeAhead.label) && Intrinsics.m123810e(this.leftIcon, tripCostEstimatorTypeAhead.leftIcon);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final TypeaheadInfo getTypeaheadInfo() {
        return this.typeaheadInfo;
    }

    public int hashCode() {
        int iHashCode = this.typeaheadInfo.hashCode() * 31;
        qr0 qr0Var = this.renderType;
        int iHashCode2 = (((iHashCode + (qr0Var == null ? 0 : qr0Var.hashCode())) * 31) + Boolean.hashCode(this.readOnly)) * 31;
        String str = this.placeholder;
        int iHashCode3 = (((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31) + this.label.hashCode()) * 31;
        LeftIcon leftIcon = this.leftIcon;
        return iHashCode3 + (leftIcon != null ? leftIcon.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TripCostEstimatorTypeAhead(typeaheadInfo=" + this.typeaheadInfo + ", renderType=" + this.renderType + ", readOnly=" + this.readOnly + ", placeholder=" + this.placeholder + ", label=" + this.label + ", leftIcon=" + this.leftIcon + ")";
    }
}
