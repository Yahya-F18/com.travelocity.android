package p777yi;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46487n;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import p741xi.ProductSummaryQuery;
import p812zi.C87389b0;
import p812zi.C87390c;
import p812zi.C87398g;
import p812zi.C87401h0;
import p812zi.C87414o;
import p812zi.C87423s0;
import p812zi.ProductAmenitiesSection;
import p812zi.ProductAttributesSection;
import p812zi.ProductBenefitsSection;
import p812zi.ProductPoliciesSection;
import p812zi.ProductSupplierSection;
import p812zi.ProductTravelScheduleSection;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: ProductSummaryQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lyi/c;", "Lma/a;", "Lxi/a$d;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lxi/a$d;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lxi/a$d;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: yi.c */
/* loaded from: classes13.dex */
public final class C85486c implements InterfaceC46460a<ProductSummaryQuery.Element> {

    /* renamed from: a */
    @NotNull
    public static final C85486c f352823a = new C85486c();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41062e.m123518e("__typename");

    /* renamed from: c */
    public static final int f352825c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public ProductSummaryQuery.Element fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        ProductAmenitiesSection productAmenitiesSectionM274495a;
        ProductAttributesSection productAttributesSectionFromJson;
        ProductBenefitsSection productBenefitsSectionM274578a;
        ProductPoliciesSection productPoliciesSectionFromJson;
        ProductSupplierSection productSupplierSectionFromJson;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        ProductTravelScheduleSection productTravelScheduleSectionM274626a = null;
        String strFromJson = null;
        while (reader.selectName(RESPONSE_NAMES) == 0) {
            strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
        }
        if (strFromJson == null) {
            throw new IllegalStateException("__typename was not found");
        }
        if (C46487n.m146445c(C46487n.m146453k("ProductAmenitiesSection"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            productAmenitiesSectionM274495a = C87390c.f361828a.fromJson(reader, customScalarAdapters);
        } else {
            productAmenitiesSectionM274495a = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("ProductAttributesSection"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            productAttributesSectionFromJson = C87398g.f361857a.fromJson(reader, customScalarAdapters);
        } else {
            productAttributesSectionFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("ProductBenefitsSection"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            productBenefitsSectionM274578a = C87414o.f361929a.fromJson(reader, customScalarAdapters);
        } else {
            productBenefitsSectionM274578a = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("ProductPoliciesSection"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            productPoliciesSectionFromJson = C87389b0.f361825a.fromJson(reader, customScalarAdapters);
        } else {
            productPoliciesSectionFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("ProductSupplierSection"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            productSupplierSectionFromJson = C87401h0.f361870a.fromJson(reader, customScalarAdapters);
        } else {
            productSupplierSectionFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("ProductTravelScheduleSection"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            productTravelScheduleSectionM274626a = C87423s0.f361984a.fromJson(reader, customScalarAdapters);
        }
        return new ProductSummaryQuery.Element(strFromJson, productAmenitiesSectionM274495a, productAttributesSectionFromJson, productBenefitsSectionM274578a, productPoliciesSectionFromJson, productSupplierSectionFromJson, productTravelScheduleSectionM274626a);
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull ProductSummaryQuery.Element value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        if (value.getProductAmenitiesSection() != null) {
            C87390c.f361828a.toJson(writer, customScalarAdapters, value.getProductAmenitiesSection());
        }
        if (value.getProductAttributesSection() != null) {
            C87398g.f361857a.toJson(writer, customScalarAdapters, value.getProductAttributesSection());
        }
        if (value.getProductBenefitsSection() != null) {
            C87414o.f361929a.toJson(writer, customScalarAdapters, value.getProductBenefitsSection());
        }
        if (value.getProductPoliciesSection() != null) {
            C87389b0.f361825a.toJson(writer, customScalarAdapters, value.getProductPoliciesSection());
        }
        if (value.getProductSupplierSection() != null) {
            C87401h0.f361870a.toJson(writer, customScalarAdapters, value.getProductSupplierSection());
        }
        if (value.getProductTravelScheduleSection() != null) {
            C87423s0.f361984a.toJson(writer, customScalarAdapters, value.getProductTravelScheduleSection());
        }
    }
}
