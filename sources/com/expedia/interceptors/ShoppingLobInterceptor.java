package com.expedia.interceptors;

import aw3.InterfaceC5604i;
import bb.InterfaceC6282a;
import bb.InterfaceC6283b;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.Constants;
import com.expedia.cars.utils.ReqResponseLog;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46467d;
import ma.C46469e;
import ma.InterfaceC46502u0;
import md0.PrimaryProductShoppingCriteriaInput;
import md0.ProductShoppingCriteriaInput;
import md0.xx1;
import org.jetbrains.annotations.NotNull;
import p325iv.PropertySearchMapQuery;
import p325iv.PropertySearchQuery;
import p325iv.PropertySearchUniversalFiltersQuery;
import v00.CarSearchFormQuery;

/* compiled from: ShoppingLobInterceptor.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J)\u0010\u000b\u001a\u0004\u0018\u00010\n\"\b\b\u0000\u0010\u0007*\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000b\u001a\u0004\u0018\u00010\n2\u000e\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\rH\u0002¢\u0006\u0004\b\u000b\u0010\u0010J;\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00160\u0015\"\b\b\u0000\u0010\u0007*\u00020\u00062\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J/\u0010\u001c\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0019\"\b\b\u0000\u0010\u0007*\u00020\u00062\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011H\u0001¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Lcom/expedia/interceptors/ShoppingLobInterceptor;", "Lbb/a;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "<init>", "(Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "Lma/u0$a;", "D", "Lma/u0;", "operation", "", "getProductLine", "(Lma/u0;)Ljava/lang/String;", "Lma/w0;", "Lmd0/ty2;", "input", "(Lma/w0;)Ljava/lang/String;", "Lma/d;", ReqResponseLog.KEY_REQUEST, "Lbb/b;", Constants.HOTEL_FILTER_CHAIN, "Law3/i;", "Lma/e;", "intercept", "(Lma/d;Lbb/b;)Law3/i;", "Lma/d$a;", "handleProductLine$shopping_store_release", "(Lma/d;)Lma/d$a;", "handleProductLine", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "shopping-store_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class ShoppingLobInterceptor implements InterfaceC6282a {
    public static final int $stable = 8;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    public ShoppingLobInterceptor(@NotNull TnLEvaluator tnLEvaluator) {
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        this.tnLEvaluator = tnLEvaluator;
    }

    private final <D extends InterfaceC46502u0.a> String getProductLine(InterfaceC46502u0<D> operation) {
        if (operation instanceof CarSearchFormQuery) {
            if (!TnLEvaluator.DefaultImpls.isVariant$default(this.tnLEvaluator, TnLMVTValue.NATIVE_CARS_EXPERIENCE_CONTAINER, false, 2, null)) {
                return null;
            }
            String lowerCase = xx1.f206404h.toString().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            return lowerCase;
        }
        if (operation instanceof PropertySearchMapQuery) {
            return getProductLine(((PropertySearchMapQuery) operation).m106464i());
        }
        if (operation instanceof PropertySearchQuery) {
            return getProductLine(((PropertySearchQuery) operation).m106511j());
        }
        if (operation instanceof PropertySearchUniversalFiltersQuery) {
            return getProductLine(((PropertySearchUniversalFiltersQuery) operation).m106639j());
        }
        return null;
    }

    public final <D extends InterfaceC46502u0.a> C46467d.a<D> handleProductLine$shopping_store_release(@NotNull C46467d<D> request) {
        Intrinsics.checkNotNullParameter(request, "request");
        String productLine = getProductLine(request.m146376g());
        if (productLine == null) {
            return null;
        }
        C46467d.a<D> aVarM146381l = request.m146381l();
        aVarM146381l.m146384c("x-shopping-product-line", productLine);
        return aVarM146381l;
    }

    @Override // bb.InterfaceC6282a
    @NotNull
    public <D extends InterfaceC46502u0.a> InterfaceC5604i<C46469e<D>> intercept(@NotNull C46467d<D> request, @NotNull InterfaceC6283b chain) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(chain, "chain");
        C46467d.a<D> aVarHandleProductLine$shopping_store_release = handleProductLine$shopping_store_release(request);
        return aVarHandleProductLine$shopping_store_release != null ? chain.mo27580a(aVarHandleProductLine$shopping_store_release.m146385d()) : chain.mo27580a(request);
    }

    private final String getProductLine(AbstractC46506w0<ProductShoppingCriteriaInput> input) {
        PrimaryProductShoppingCriteriaInput primarySearchCriteria;
        ProductShoppingCriteriaInput productShoppingCriteriaInputM146515a = input.m146515a();
        if (productShoppingCriteriaInputM146515a == null || (primarySearchCriteria = productShoppingCriteriaInputM146515a.getPrimarySearchCriteria()) == null || primarySearchCriteria.m152375a().m146515a() == null || !TnLEvaluator.DefaultImpls.isVariant$default(this.tnLEvaluator, TnLMVTValue.NATIVE_CARS_EXPERIENCE_CONTAINER, false, 2, null)) {
            return null;
        }
        String lowerCase = xx1.f206404h.toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }
}
