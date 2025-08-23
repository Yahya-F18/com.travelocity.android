package com.expedia.productdetails.template.domain;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductTemplateFailureEvent.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, m122960d2 = {"Lcom/expedia/productdetails/template/domain/ProductTemplateFailureEventMessages;", "", "<init>", "()V", ProductTemplateFailureEventTypes.API_FAILURE, "", ProductTemplateFailureEventTypes.PARSING_FAILURE, ProductTemplateFailureEventTypes.COMPONENT_PARSING_FAILURE, "UNKNOWN_ERROR", "product-details_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class ProductTemplateFailureEventMessages {
    public static final int $stable = 0;

    @NotNull
    public static final String API_FAILURE = "Page Layout API returned null or empty template";

    @NotNull
    public static final String COMPONENT_PARSING_FAILURE = "Parsing failed for the template component {componentName} with error: {errorMessage}";

    @NotNull
    public static final ProductTemplateFailureEventMessages INSTANCE = new ProductTemplateFailureEventMessages();

    @NotNull
    public static final String PARSING_FAILURE = "Parsing failed for the template response";

    @NotNull
    public static final String UNKNOWN_ERROR = "Unknown error occurred while processing the template response";

    private ProductTemplateFailureEventMessages() {
    }
}
