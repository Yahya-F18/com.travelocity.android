package com.expedia.productdetails.template.repository;

import aw3.InterfaceC5604i;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionArgument;
import com.p063eg.android.core.template.models.TemplateState;
import kotlin.Metadata;
import md0.ProductIdentifierInput;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductDetailsTemplateRepository.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00042\u0006\u0010\b\u001a\u00020\u0002H&¢\u0006\u0004\b\n\u0010\u0007¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/productdetails/template/repository/ProductDetailsTemplateRepository;", "", "Lmd0/jx2;", ConditionArgument.JSON_PROPERTY_IDENTIFIER, "Law3/i;", "Lcom/expedia/productdetails/template/repository/PageLayoutResponse;", "getLocalStaticTemplateId", "(Lmd0/jx2;)Law3/i;", "productIdentifierInput", "Lcom/eg/android/core/template/models/TemplateState;", "getRemoteTemplateState", "product-details_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public interface ProductDetailsTemplateRepository {
    @NotNull
    InterfaceC5604i<PageLayoutResponse> getLocalStaticTemplateId(@NotNull ProductIdentifierInput identifier);

    @NotNull
    InterfaceC5604i<TemplateState> getRemoteTemplateState(@NotNull ProductIdentifierInput productIdentifierInput);
}
