package com.expedia.bookings.itin.confirmation.productdescription;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductTitleViewModelImpl.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u0011\u001a\u00020\fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR&\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\f0\u000bX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/bookings/itin/confirmation/productdescription/ProductTitleViewModelImpl;", "Lcom/expedia/bookings/itin/confirmation/productdescription/ProductTitleViewModel;", "title", "", "titleTextSize", "", "<init>", "(Ljava/lang/String;I)V", "getTitleTextSize", "()I", "setTitle", "Lkotlin/Function1;", "", "getSetTitle", "()Lkotlin/jvm/functions/Function1;", "setSetTitle", "(Lkotlin/jvm/functions/Function1;)V", "bindView", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class ProductTitleViewModelImpl implements ProductTitleViewModel {
    public static final int $stable = 8;

    @NotNull
    private Function1<? super String, Unit> setTitle;

    @NotNull
    private final String title;
    private final int titleTextSize;

    public ProductTitleViewModelImpl(@NotNull String title, int i14) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.title = title;
        this.titleTextSize = i14;
        this.setTitle = new Function1() { // from class: com.expedia.bookings.itin.confirmation.productdescription.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ProductTitleViewModelImpl.setTitle$lambda$0((String) obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setTitle$lambda$0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    @Override // com.expedia.bookings.itin.confirmation.productdescription.ProductTitleViewModel
    public void bindView() {
        getSetTitle().invoke(this.title);
    }

    @Override // com.expedia.bookings.itin.confirmation.productdescription.ProductTitleViewModel
    @NotNull
    public Function1<String, Unit> getSetTitle() {
        return this.setTitle;
    }

    @Override // com.expedia.bookings.itin.confirmation.productdescription.ProductTitleViewModel
    public int getTitleTextSize() {
        return this.titleTextSize;
    }

    @Override // com.expedia.bookings.itin.confirmation.productdescription.ProductTitleViewModel
    public void setSetTitle(@NotNull Function1<? super String, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.setTitle = function1;
    }
}
