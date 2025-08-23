package com.expedia.productdetails.presentation.components;

import b22.AbstractC5880b;
import b22.InterfaceC5881c;
import com.expedia.productdetails.presentation.ProductDetailsAction;
import com.expedia.productdetails.template.ProductDetailsComponentId;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CheckInCheckOutComponent.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bR \u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\f¨\u0006\r"}, m122960d2 = {"Lcom/expedia/productdetails/presentation/components/CheckInCheckOutActionHandler;", "Lb22/c;", "Lkotlin/Function1;", "Lcom/expedia/productdetails/presentation/ProductDetailsAction;", "", "productActionHandler", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "Lb22/b;", "action", "onAction", "(Lb22/b;)V", "Lkotlin/jvm/functions/Function1;", "product-details_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class CheckInCheckOutActionHandler implements InterfaceC5881c {
    public static final int $stable = 0;

    @NotNull
    private final Function1<ProductDetailsAction, Unit> productActionHandler;

    /* JADX WARN: Multi-variable type inference failed */
    public CheckInCheckOutActionHandler(@NotNull Function1<? super ProductDetailsAction, Unit> productActionHandler) {
        Intrinsics.checkNotNullParameter(productActionHandler, "productActionHandler");
        this.productActionHandler = productActionHandler;
    }

    @Override // b22.InterfaceC5881c
    public void onAction(@NotNull AbstractC5880b action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.productActionHandler.invoke(new ProductDetailsAction.ScrollToComponent(ProductDetailsComponentId.PRODUCT_CONTENT.getIdentifier()));
    }
}
