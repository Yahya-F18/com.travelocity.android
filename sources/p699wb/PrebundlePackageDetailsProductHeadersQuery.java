package p699wb;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46510y0;
import md0.ContextInput;
import md0.PackageUIProductHeaderPrimerInput;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p706wj.C79565z0;
import p734xb.C82269rf;
import p734xb.C82327uf;
import qa.InterfaceC62145g;
import re.PrebundlePackageDetailsProductHeadersFragment;

/* compiled from: PrebundlePackageDetailsProductHeadersQuery.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\f\b\u0087\b\u0018\u0000 +2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0004(+,%B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000bJ'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u000bJ\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010#\u001a\u00020\u00122\b\u0010\"\u001a\u0004\u0018\u00010!HÖ\u0003¢\u0006\u0004\b#\u0010$R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b%\u0010'R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b(\u0010*¨\u0006-"}, m122960d2 = {"Lwb/z0;", "Lma/y0;", "Lwb/z0$b;", "Lmd0/u40;", "contextInput", "Lmd0/kl2;", "productHeaderPrimer", "<init>", "(Lmd0/u40;Lmd0/kl2;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Lmd0/kl2;", "()Lmd0/kl2;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wb.z0, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class PrebundlePackageDetailsProductHeadersQuery implements InterfaceC46510y0<Data> {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: d */
    public static final int f325785d = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput contextInput;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final PackageUIProductHeaderPrimerInput productHeaderPrimer;

    /* compiled from: PrebundlePackageDetailsProductHeadersQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lwb/z0$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.z0$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m249398a() {
            return "query PrebundlePackageDetailsProductHeadersQuery($contextInput: ContextInput!, $productHeaderPrimer: PackageUIProductHeaderPrimerInput!) { packageDetails(context: $contextInput) { productHeader(productHeaderPrimer: $productHeaderPrimer) { __typename ...PrebundlePackageDetailsProductHeadersFragment } } }  fragment iconFragment on Icon { description id token size theme spotLight title withBackground }  fragment PrebundlePackageDetailsProductHeadersFragment on MishopUIProductHeader { icon { __typename ...iconFragment } primary { __typename text } }";
        }

        public Companion() {
        }
    }

    /* compiled from: PrebundlePackageDetailsProductHeadersQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lwb/z0$b;", "Lma/y0$a;", "Lwb/z0$c;", "packageDetails", "<init>", "(Lwb/z0$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lwb/z0$c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lwb/z0$c;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.z0$b, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final PackageDetails packageDetails;

        public Data(@NotNull PackageDetails packageDetails) {
            Intrinsics.checkNotNullParameter(packageDetails, "packageDetails");
            this.packageDetails = packageDetails;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final PackageDetails getPackageDetails() {
            return this.packageDetails;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.packageDetails, ((Data) other).packageDetails);
        }

        public int hashCode() {
            return this.packageDetails.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(packageDetails=" + this.packageDetails + ")";
        }
    }

    /* compiled from: PrebundlePackageDetailsProductHeadersQuery.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lwb/z0$c;", "", "Lwb/z0$d;", "productHeader", "<init>", "(Lwb/z0$d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lwb/z0$d;", "()Lwb/z0$d;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.z0$c, reason: from toString */
    public static final /* data */ class PackageDetails {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final ProductHeader productHeader;

        public PackageDetails(ProductHeader productHeader) {
            this.productHeader = productHeader;
        }

        /* renamed from: a, reason: from getter */
        public final ProductHeader getProductHeader() {
            return this.productHeader;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PackageDetails) && Intrinsics.m123810e(this.productHeader, ((PackageDetails) other).productHeader);
        }

        public int hashCode() {
            ProductHeader productHeader = this.productHeader;
            if (productHeader == null) {
                return 0;
            }
            return productHeader.hashCode();
        }

        @NotNull
        public String toString() {
            return "PackageDetails(productHeader=" + this.productHeader + ")";
        }
    }

    /* compiled from: PrebundlePackageDetailsProductHeadersQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwb/z0$d;", "", "", "__typename", "Lre/xa0;", "prebundlePackageDetailsProductHeadersFragment", "<init>", "(Ljava/lang/String;Lre/xa0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/xa0;", "()Lre/xa0;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.z0$d, reason: from toString */
    public static final /* data */ class ProductHeader {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final PrebundlePackageDetailsProductHeadersFragment prebundlePackageDetailsProductHeadersFragment;

        public ProductHeader(@NotNull String __typename, @NotNull PrebundlePackageDetailsProductHeadersFragment prebundlePackageDetailsProductHeadersFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(prebundlePackageDetailsProductHeadersFragment, "prebundlePackageDetailsProductHeadersFragment");
            this.__typename = __typename;
            this.prebundlePackageDetailsProductHeadersFragment = prebundlePackageDetailsProductHeadersFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final PrebundlePackageDetailsProductHeadersFragment getPrebundlePackageDetailsProductHeadersFragment() {
            return this.prebundlePackageDetailsProductHeadersFragment;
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
            if (!(other instanceof ProductHeader)) {
                return false;
            }
            ProductHeader productHeader = (ProductHeader) other;
            return Intrinsics.m123810e(this.__typename, productHeader.__typename) && Intrinsics.m123810e(this.prebundlePackageDetailsProductHeadersFragment, productHeader.prebundlePackageDetailsProductHeadersFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.prebundlePackageDetailsProductHeadersFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "ProductHeader(__typename=" + this.__typename + ", prebundlePackageDetailsProductHeadersFragment=" + this.prebundlePackageDetailsProductHeadersFragment + ")";
        }
    }

    public PrebundlePackageDetailsProductHeadersQuery(@NotNull ContextInput contextInput, @NotNull PackageUIProductHeaderPrimerInput productHeaderPrimer) {
        Intrinsics.checkNotNullParameter(contextInput, "contextInput");
        Intrinsics.checkNotNullParameter(productHeaderPrimer, "productHeaderPrimer");
        this.contextInput = contextInput;
        this.productHeaderPrimer = productHeaderPrimer;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContextInput() {
        return this.contextInput;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C82269rf.f339760a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final PackageUIProductHeaderPrimerInput getProductHeaderPrimer() {
        return this.productHeaderPrimer;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m249398a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PrebundlePackageDetailsProductHeadersQuery)) {
            return false;
        }
        PrebundlePackageDetailsProductHeadersQuery prebundlePackageDetailsProductHeadersQuery = (PrebundlePackageDetailsProductHeadersQuery) other;
        return Intrinsics.m123810e(this.contextInput, prebundlePackageDetailsProductHeadersQuery.contextInput) && Intrinsics.m123810e(this.productHeaderPrimer, prebundlePackageDetailsProductHeadersQuery.productHeaderPrimer);
    }

    public int hashCode() {
        return (this.contextInput.hashCode() * 31) + this.productHeaderPrimer.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "5d01940040db18624e04964ba90e385bbed7085d4c550b73f7a8fe8cdfa9f472";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "PrebundlePackageDetailsProductHeadersQuery";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C79565z0.f328369a.m250741a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C82327uf.f339910a.m260181a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "PrebundlePackageDetailsProductHeadersQuery(contextInput=" + this.contextInput + ", productHeaderPrimer=" + this.productHeaderPrimer + ")";
    }
}
