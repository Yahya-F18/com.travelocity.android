package cf;

import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TabsElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: InsurancePrimingProduct.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0016\b\u0087\b\u0018\u00002\u00020\u0001:\u0006 \u001e\")\u001c\u001aBK\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\b\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00022\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\u001a\u0010$R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b\u001e\u0010'R\u001f\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b(\u0010&\u001a\u0004\b)\u0010'R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b\"\u0010\u0012¨\u0006,"}, m122960d2 = {"Lcf/m;", "Lma/m0;", "", TabsElement.JSON_PROPERTY_DIVIDER, "Lcf/m$c;", "header", "Lcf/m$e;", AppsFlyerConstants.PRICE, "", "Lcf/m$f;", "solicitations", "Lcf/m$a;", "additionalInfo", "", "__typename", "<init>", "(Ljava/lang/Boolean;Lcf/m$c;Lcf/m$e;Ljava/util/List;Ljava/util/List;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/Boolean;", "b", "()Ljava/lang/Boolean;", "e", "Lcf/m$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lcf/m$c;", PhoneLaunchActivity.TAG, "Lcf/m$e;", "()Lcf/m$e;", "g", "Ljava/util/List;", "()Ljava/util/List;", "h", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "i", "Ljava/lang/String;", "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: cf.m, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class InsurancePrimingProduct implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final Boolean divider;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final Header header;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final Price price;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Solicitation> solicitations;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final List<AdditionalInfo> additionalInfo;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* compiled from: InsurancePrimingProduct.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\t¨\u0006\u0016"}, m122960d2 = {"Lcf/m$a;", "", "Lcf/m$d;", "infoDialog", "", "__typename", "<init>", "(Lcf/m$d;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lcf/m$d;", "()Lcf/m$d;", "b", "Ljava/lang/String;", "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cf.m$a, reason: from toString */
    public static final /* data */ class AdditionalInfo {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final InfoDialog infoDialog;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        public AdditionalInfo(InfoDialog infoDialog, @NotNull String __typename) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.infoDialog = infoDialog;
            this.__typename = __typename;
        }

        /* renamed from: a, reason: from getter */
        public final InfoDialog getInfoDialog() {
            return this.infoDialog;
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
            if (!(other instanceof AdditionalInfo)) {
                return false;
            }
            AdditionalInfo additionalInfo = (AdditionalInfo) other;
            return Intrinsics.m123810e(this.infoDialog, additionalInfo.infoDialog) && Intrinsics.m123810e(this.__typename, additionalInfo.__typename);
        }

        public int hashCode() {
            InfoDialog infoDialog = this.infoDialog;
            return ((infoDialog == null ? 0 : infoDialog.hashCode()) * 31) + this.__typename.hashCode();
        }

        @NotNull
        public String toString() {
            return "AdditionalInfo(infoDialog=" + this.infoDialog + ", __typename=" + this.__typename + ")";
        }
    }

    /* compiled from: InsurancePrimingProduct.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lcf/m$b;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, "__typename", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cf.m$b, reason: from toString */
    public static final /* data */ class Badge {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String text;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        public Badge(String str, @NotNull String __typename) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.text = str;
            this.__typename = __typename;
        }

        /* renamed from: a, reason: from getter */
        public final String getText() {
            return this.text;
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
            if (!(other instanceof Badge)) {
                return false;
            }
            Badge badge = (Badge) other;
            return Intrinsics.m123810e(this.text, badge.text) && Intrinsics.m123810e(this.__typename, badge.__typename);
        }

        public int hashCode() {
            String str = this.text;
            return ((str == null ? 0 : str.hashCode()) * 31) + this.__typename.hashCode();
        }

        @NotNull
        public String toString() {
            return "Badge(text=" + this.text + ", __typename=" + this.__typename + ")";
        }
    }

    /* compiled from: InsurancePrimingProduct.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0016\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lcf/m$c;", "", "", "__typename", "Lcf/m$b;", "badge", "Lcf/c;", "insuranceHeader", "<init>", "(Ljava/lang/String;Lcf/m$b;Lcf/c;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lcf/m$b;", "()Lcf/m$b;", "Lcf/c;", "()Lcf/c;", "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cf.m$c, reason: from toString */
    public static final /* data */ class Header {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final Badge badge;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final InsuranceHeader insuranceHeader;

        public Header(@NotNull String __typename, Badge badge, @NotNull InsuranceHeader insuranceHeader) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(insuranceHeader, "insuranceHeader");
            this.__typename = __typename;
            this.badge = badge;
            this.insuranceHeader = insuranceHeader;
        }

        /* renamed from: a, reason: from getter */
        public final Badge getBadge() {
            return this.badge;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final InsuranceHeader getInsuranceHeader() {
            return this.insuranceHeader;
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
            if (!(other instanceof Header)) {
                return false;
            }
            Header header = (Header) other;
            return Intrinsics.m123810e(this.__typename, header.__typename) && Intrinsics.m123810e(this.badge, header.badge) && Intrinsics.m123810e(this.insuranceHeader, header.insuranceHeader);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            Badge badge = this.badge;
            return ((iHashCode + (badge == null ? 0 : badge.hashCode())) * 31) + this.insuranceHeader.hashCode();
        }

        @NotNull
        public String toString() {
            return "Header(__typename=" + this.__typename + ", badge=" + this.badge + ", insuranceHeader=" + this.insuranceHeader + ")";
        }
    }

    /* compiled from: InsurancePrimingProduct.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lcf/m$d;", "", "", "__typename", "Lcf/f;", "insuranceInfoDialog", "<init>", "(Ljava/lang/String;Lcf/f;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lcf/f;", "()Lcf/f;", "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cf.m$d, reason: from toString */
    public static final /* data */ class InfoDialog {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final InsuranceInfoDialog insuranceInfoDialog;

        public InfoDialog(@NotNull String __typename, @NotNull InsuranceInfoDialog insuranceInfoDialog) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(insuranceInfoDialog, "insuranceInfoDialog");
            this.__typename = __typename;
            this.insuranceInfoDialog = insuranceInfoDialog;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final InsuranceInfoDialog getInsuranceInfoDialog() {
            return this.insuranceInfoDialog;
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
            if (!(other instanceof InfoDialog)) {
                return false;
            }
            InfoDialog infoDialog = (InfoDialog) other;
            return Intrinsics.m123810e(this.__typename, infoDialog.__typename) && Intrinsics.m123810e(this.insuranceInfoDialog, infoDialog.insuranceInfoDialog);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.insuranceInfoDialog.hashCode();
        }

        @NotNull
        public String toString() {
            return "InfoDialog(__typename=" + this.__typename + ", insuranceInfoDialog=" + this.insuranceInfoDialog + ")";
        }
    }

    /* compiled from: InsurancePrimingProduct.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0011\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0014\u0010\t¨\u0006\u0015"}, m122960d2 = {"Lcf/m$e;", "", "", "value", "subtextFirst", "__typename", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cf.m$e, reason: from toString */
    public static final /* data */ class Price {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String value;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String subtextFirst;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        public Price(@NotNull String value, String str, @NotNull String __typename) {
            Intrinsics.checkNotNullParameter(value, "value");
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.value = value;
            this.subtextFirst = str;
            this.__typename = __typename;
        }

        /* renamed from: a, reason: from getter */
        public final String getSubtextFirst() {
            return this.subtextFirst;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getValue() {
            return this.value;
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
            if (!(other instanceof Price)) {
                return false;
            }
            Price price = (Price) other;
            return Intrinsics.m123810e(this.value, price.value) && Intrinsics.m123810e(this.subtextFirst, price.subtextFirst) && Intrinsics.m123810e(this.__typename, price.__typename);
        }

        public int hashCode() {
            int iHashCode = this.value.hashCode() * 31;
            String str = this.subtextFirst;
            return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.__typename.hashCode();
        }

        @NotNull
        public String toString() {
            return "Price(value=" + this.value + ", subtextFirst=" + this.subtextFirst + ", __typename=" + this.__typename + ")";
        }
    }

    /* compiled from: InsurancePrimingProduct.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lcf/m$f;", "", "", "sentence", "__typename", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cf.m$f, reason: from toString */
    public static final /* data */ class Solicitation {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String sentence;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        public Solicitation(@NotNull String sentence, @NotNull String __typename) {
            Intrinsics.checkNotNullParameter(sentence, "sentence");
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.sentence = sentence;
            this.__typename = __typename;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getSentence() {
            return this.sentence;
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
            if (!(other instanceof Solicitation)) {
                return false;
            }
            Solicitation solicitation = (Solicitation) other;
            return Intrinsics.m123810e(this.sentence, solicitation.sentence) && Intrinsics.m123810e(this.__typename, solicitation.__typename);
        }

        public int hashCode() {
            return (this.sentence.hashCode() * 31) + this.__typename.hashCode();
        }

        @NotNull
        public String toString() {
            return "Solicitation(sentence=" + this.sentence + ", __typename=" + this.__typename + ")";
        }
    }

    public InsurancePrimingProduct(Boolean bool, Header header, Price price, @NotNull List<Solicitation> solicitations, List<AdditionalInfo> list, @NotNull String __typename) {
        Intrinsics.checkNotNullParameter(solicitations, "solicitations");
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.divider = bool;
        this.header = header;
        this.price = price;
        this.solicitations = solicitations;
        this.additionalInfo = list;
        this.__typename = __typename;
    }

    /* renamed from: a */
    public final List<AdditionalInfo> m33239a() {
        return this.additionalInfo;
    }

    /* renamed from: b, reason: from getter */
    public final Boolean getDivider() {
        return this.divider;
    }

    /* renamed from: c, reason: from getter */
    public final Header getHeader() {
        return this.header;
    }

    /* renamed from: d, reason: from getter */
    public final Price getPrice() {
        return this.price;
    }

    @NotNull
    /* renamed from: e */
    public final List<Solicitation> m33243e() {
        return this.solicitations;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InsurancePrimingProduct)) {
            return false;
        }
        InsurancePrimingProduct insurancePrimingProduct = (InsurancePrimingProduct) other;
        return Intrinsics.m123810e(this.divider, insurancePrimingProduct.divider) && Intrinsics.m123810e(this.header, insurancePrimingProduct.header) && Intrinsics.m123810e(this.price, insurancePrimingProduct.price) && Intrinsics.m123810e(this.solicitations, insurancePrimingProduct.solicitations) && Intrinsics.m123810e(this.additionalInfo, insurancePrimingProduct.additionalInfo) && Intrinsics.m123810e(this.__typename, insurancePrimingProduct.__typename);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    public int hashCode() {
        Boolean bool = this.divider;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Header header = this.header;
        int iHashCode2 = (iHashCode + (header == null ? 0 : header.hashCode())) * 31;
        Price price = this.price;
        int iHashCode3 = (((iHashCode2 + (price == null ? 0 : price.hashCode())) * 31) + this.solicitations.hashCode()) * 31;
        List<AdditionalInfo> list = this.additionalInfo;
        return ((iHashCode3 + (list != null ? list.hashCode() : 0)) * 31) + this.__typename.hashCode();
    }

    @NotNull
    public String toString() {
        return "InsurancePrimingProduct(divider=" + this.divider + ", header=" + this.header + ", price=" + this.price + ", solicitations=" + this.solicitations + ", additionalInfo=" + this.additionalInfo + ", __typename=" + this.__typename + ")";
    }
}
