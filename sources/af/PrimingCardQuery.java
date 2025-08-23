package af;

import bf.C6441d;
import bf.C6447j;
import cf.InsuranceHeader;
import cf.InsurancePrimingProduct;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import java.io.IOException;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46510y0;
import md0.ContextInput;
import md0.InsuranceDetailPrimingRequestInput;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p208ef.C24674b;
import qa.InterfaceC62145g;

/* compiled from: PrimingCardQuery.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000f\b\u0087\b\u0018\u0000 +2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0007(,+-./%B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000bJ'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u000bJ\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010#\u001a\u00020\u00122\b\u0010\"\u001a\u0004\u0018\u00010!HÖ\u0003¢\u0006\u0004\b#\u0010$R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b%\u0010'R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b(\u0010*¨\u00060"}, m122960d2 = {"Laf/b;", "Lma/y0;", "Laf/b$b;", "Lmd0/u40;", "context", "Lmd0/kq1;", "insuranceDetailPrimingRequest", "<init>", "(Lmd0/u40;Lmd0/kq1;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Lmd0/kq1;", "()Lmd0/kq1;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PhoneLaunchActivity.TAG, "e", "d", "g", "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: af.b, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class PrimingCardQuery implements InterfaceC46510y0<Data> {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: d */
    public static final int f3820d = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final InsuranceDetailPrimingRequestInput insuranceDetailPrimingRequest;

    /* compiled from: PrimingCardQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Laf/b$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: af.b$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m2472a() {
            return "query PrimingCardQuery($context: ContextInput!, $insuranceDetailPrimingRequest: InsuranceDetailPrimingRequestInput!) { insuranceDetailPriming(context: $context, insuranceDetailPrimingRequest: $insuranceDetailPrimingRequest) { displayAnalytics { __typename ...clientSideAnalytics } header { __typename ...insuranceHeader } footer { text __typename } products { __typename ...insurancePrimingProduct } __typename } }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment illustration on Illustration { url id description egdsElementId }  fragment insuranceHeader on InsuranceHeader { text illustration { __typename ...illustration } __typename }  fragment insuranceInfoDialog on InsuranceInfoDialog { toggle { toggleText analytics { __typename ...clientSideAnalytics } __typename } dialog { id header { text __typename } texts buttonPrimary { text __typename } __typename } __typename }  fragment insurancePrimingProduct on InsurancePrimingProduct { divider header { __typename ...insuranceHeader badge { text __typename } } price { value subtextFirst __typename } solicitations { sentence __typename } additionalInfo { infoDialog { __typename ...insuranceInfoDialog } __typename } __typename }";
        }

        public Companion() {
        }
    }

    /* compiled from: PrimingCardQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Laf/b$b;", "Lma/y0$a;", "Laf/b$f;", "insuranceDetailPriming", "<init>", "(Laf/b$f;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Laf/b$f;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Laf/b$f;", "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: af.b$b, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final InsuranceDetailPriming insuranceDetailPriming;

        public Data(InsuranceDetailPriming insuranceDetailPriming) {
            this.insuranceDetailPriming = insuranceDetailPriming;
        }

        /* renamed from: a, reason: from getter */
        public final InsuranceDetailPriming getInsuranceDetailPriming() {
            return this.insuranceDetailPriming;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.insuranceDetailPriming, ((Data) other).insuranceDetailPriming);
        }

        public int hashCode() {
            InsuranceDetailPriming insuranceDetailPriming = this.insuranceDetailPriming;
            if (insuranceDetailPriming == null) {
                return 0;
            }
            return insuranceDetailPriming.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(insuranceDetailPriming=" + this.insuranceDetailPriming + ")";
        }
    }

    /* compiled from: PrimingCardQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Laf/b$c;", "", "", "__typename", "Lke/l;", "clientSideAnalytics", "<init>", "(Ljava/lang/String;Lke/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/l;", "()Lke/l;", "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: af.b$c, reason: from toString */
    public static final /* data */ class DisplayAnalytic {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideAnalytics clientSideAnalytics;

        public DisplayAnalytic(@NotNull String __typename, @NotNull ClientSideAnalytics clientSideAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(clientSideAnalytics, "clientSideAnalytics");
            this.__typename = __typename;
            this.clientSideAnalytics = clientSideAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ClientSideAnalytics getClientSideAnalytics() {
            return this.clientSideAnalytics;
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
            if (!(other instanceof DisplayAnalytic)) {
                return false;
            }
            DisplayAnalytic displayAnalytic = (DisplayAnalytic) other;
            return Intrinsics.m123810e(this.__typename, displayAnalytic.__typename) && Intrinsics.m123810e(this.clientSideAnalytics, displayAnalytic.clientSideAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clientSideAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "DisplayAnalytic(__typename=" + this.__typename + ", clientSideAnalytics=" + this.clientSideAnalytics + ")";
        }
    }

    /* compiled from: PrimingCardQuery.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, m122960d2 = {"Laf/b$d;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, "__typename", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: af.b$d, reason: from toString */
    public static final /* data */ class Footer {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String text;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        public Footer(@NotNull String text, @NotNull String __typename) {
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.text = text;
            this.__typename = __typename;
        }

        @NotNull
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
            if (!(other instanceof Footer)) {
                return false;
            }
            Footer footer = (Footer) other;
            return Intrinsics.m123810e(this.text, footer.text) && Intrinsics.m123810e(this.__typename, footer.__typename);
        }

        public int hashCode() {
            return (this.text.hashCode() * 31) + this.__typename.hashCode();
        }

        @NotNull
        public String toString() {
            return "Footer(text=" + this.text + ", __typename=" + this.__typename + ")";
        }
    }

    /* compiled from: PrimingCardQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Laf/b$e;", "", "", "__typename", "Lcf/c;", "insuranceHeader", "<init>", "(Ljava/lang/String;Lcf/c;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lcf/c;", "()Lcf/c;", "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: af.b$e, reason: from toString */
    public static final /* data */ class Header {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final InsuranceHeader insuranceHeader;

        public Header(@NotNull String __typename, @NotNull InsuranceHeader insuranceHeader) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(insuranceHeader, "insuranceHeader");
            this.__typename = __typename;
            this.insuranceHeader = insuranceHeader;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final InsuranceHeader getInsuranceHeader() {
            return this.insuranceHeader;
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
            return Intrinsics.m123810e(this.__typename, header.__typename) && Intrinsics.m123810e(this.insuranceHeader, header.insuranceHeader);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.insuranceHeader.hashCode();
        }

        @NotNull
        public String toString() {
            return "Header(__typename=" + this.__typename + ", insuranceHeader=" + this.insuranceHeader + ")";
        }
    }

    /* compiled from: PrimingCardQuery.kt */
    @Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001BA\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0002\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001f\u001a\u0004\b\u001b\u0010 R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u0019\u001a\u0004\b!\u0010\u001aR\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\"\u0010\u0010¨\u0006$"}, m122960d2 = {"Laf/b$f;", "", "", "Laf/b$c;", "displayAnalytics", "Laf/b$e;", "header", "Laf/b$d;", "footer", "Laf/b$g;", "products", "", "__typename", "<init>", "(Ljava/util/List;Laf/b$e;Laf/b$d;Ljava/util/List;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "b", "Laf/b$e;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Laf/b$e;", "Laf/b$d;", "()Laf/b$d;", "d", "e", "Ljava/lang/String;", "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: af.b$f, reason: from toString */
    public static final /* data */ class InsuranceDetailPriming {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final List<DisplayAnalytic> displayAnalytics;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final Header header;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final Footer footer;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Product> products;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        public InsuranceDetailPriming(List<DisplayAnalytic> list, Header header, Footer footer, @NotNull List<Product> products, @NotNull String __typename) {
            Intrinsics.checkNotNullParameter(products, "products");
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.displayAnalytics = list;
            this.header = header;
            this.footer = footer;
            this.products = products;
            this.__typename = __typename;
        }

        /* renamed from: a */
        public final List<DisplayAnalytic> m2480a() {
            return this.displayAnalytics;
        }

        /* renamed from: b, reason: from getter */
        public final Footer getFooter() {
            return this.footer;
        }

        /* renamed from: c, reason: from getter */
        public final Header getHeader() {
            return this.header;
        }

        @NotNull
        /* renamed from: d */
        public final List<Product> m2483d() {
            return this.products;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof InsuranceDetailPriming)) {
                return false;
            }
            InsuranceDetailPriming insuranceDetailPriming = (InsuranceDetailPriming) other;
            return Intrinsics.m123810e(this.displayAnalytics, insuranceDetailPriming.displayAnalytics) && Intrinsics.m123810e(this.header, insuranceDetailPriming.header) && Intrinsics.m123810e(this.footer, insuranceDetailPriming.footer) && Intrinsics.m123810e(this.products, insuranceDetailPriming.products) && Intrinsics.m123810e(this.__typename, insuranceDetailPriming.__typename);
        }

        public int hashCode() {
            List<DisplayAnalytic> list = this.displayAnalytics;
            int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
            Header header = this.header;
            int iHashCode2 = (iHashCode + (header == null ? 0 : header.hashCode())) * 31;
            Footer footer = this.footer;
            return ((((iHashCode2 + (footer != null ? footer.hashCode() : 0)) * 31) + this.products.hashCode()) * 31) + this.__typename.hashCode();
        }

        @NotNull
        public String toString() {
            return "InsuranceDetailPriming(displayAnalytics=" + this.displayAnalytics + ", header=" + this.header + ", footer=" + this.footer + ", products=" + this.products + ", __typename=" + this.__typename + ")";
        }
    }

    /* compiled from: PrimingCardQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Laf/b$g;", "", "", "__typename", "Lcf/m;", "insurancePrimingProduct", "<init>", "(Ljava/lang/String;Lcf/m;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lcf/m;", "()Lcf/m;", "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: af.b$g, reason: from toString */
    public static final /* data */ class Product {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final InsurancePrimingProduct insurancePrimingProduct;

        public Product(@NotNull String __typename, @NotNull InsurancePrimingProduct insurancePrimingProduct) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(insurancePrimingProduct, "insurancePrimingProduct");
            this.__typename = __typename;
            this.insurancePrimingProduct = insurancePrimingProduct;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final InsurancePrimingProduct getInsurancePrimingProduct() {
            return this.insurancePrimingProduct;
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
            if (!(other instanceof Product)) {
                return false;
            }
            Product product = (Product) other;
            return Intrinsics.m123810e(this.__typename, product.__typename) && Intrinsics.m123810e(this.insurancePrimingProduct, product.insurancePrimingProduct);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.insurancePrimingProduct.hashCode();
        }

        @NotNull
        public String toString() {
            return "Product(__typename=" + this.__typename + ", insurancePrimingProduct=" + this.insurancePrimingProduct + ")";
        }
    }

    public PrimingCardQuery(@NotNull ContextInput context, @NotNull InsuranceDetailPrimingRequestInput insuranceDetailPrimingRequest) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(insuranceDetailPrimingRequest, "insuranceDetailPrimingRequest");
        this.context = context;
        this.insuranceDetailPrimingRequest = insuranceDetailPrimingRequest;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C6441d.f33541a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final InsuranceDetailPrimingRequestInput getInsuranceDetailPrimingRequest() {
        return this.insuranceDetailPrimingRequest;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m2472a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PrimingCardQuery)) {
            return false;
        }
        PrimingCardQuery primingCardQuery = (PrimingCardQuery) other;
        return Intrinsics.m123810e(this.context, primingCardQuery.context) && Intrinsics.m123810e(this.insuranceDetailPrimingRequest, primingCardQuery.insuranceDetailPrimingRequest);
    }

    public int hashCode() {
        return (this.context.hashCode() * 31) + this.insuranceDetailPrimingRequest.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "1cbfff78cebbb0509aa01996ac74314c2951dd47f303d3f733418f9a6d917b04";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "PrimingCardQuery";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C24674b.f88080a.m72973a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C6447j.f33559a.m28018a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "PrimingCardQuery(context=" + this.context + ", insuranceDetailPrimingRequest=" + this.insuranceDetailPrimingRequest + ")";
    }
}
