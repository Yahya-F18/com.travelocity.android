package com.expedia.bookings.androidcommon.filters.viewmodel;

import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import ie.RangeValue;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p813zj.ShoppingRangeFilterOption;
import vt3.C78332b;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import zs3.InterfaceC88517g;

/* compiled from: RangeFilterViewModel.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0005R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R%\u0010\u001b\u001a\u0010\u0012\f\u0012\n \u001a*\u0004\u0018\u00010\u00060\u00060\u00198\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR%\u0010\u001f\u001a\u0010\u0012\f\u0012\n \u001a*\u0004\u0018\u00010\b0\b0\u00198\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001c\u001a\u0004\b \u0010\u001e¨\u0006!"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/filters/viewmodel/RangeFilterViewModel;", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterSectionViewModel;", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/RangeOptions;", UrlParamsAndKeys.optionsParam, "<init>", "(Lcom/expedia/bookings/androidcommon/filters/viewmodel/RangeOptions;)V", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/ShoppingRangeFilterValue;", "filterValue", "", "fireAnalytics", "(Lcom/expedia/bookings/androidcommon/filters/viewmodel/ShoppingRangeFilterValue;)V", "dispose", "()V", "", "value", "", "getFormattedLabel", "(I)Ljava/lang/String;", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/RangeOptions;", "getOptions", "()Lcom/expedia/bookings/androidcommon/filters/viewmodel/RangeOptions;", "setOptions", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "Lvt3/b;", "kotlin.jvm.PlatformType", "currentSelected", "Lvt3/b;", "getCurrentSelected", "()Lvt3/b;", "clearRange", "getClearRange", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class RangeFilterViewModel extends FilterSectionViewModel {
    public static final int $stable = 8;

    @NotNull
    private final C78332b<Unit> clearRange;

    @NotNull
    private final C83961b compositeDisposable;

    @NotNull
    private final C78332b<ShoppingRangeFilterValue> currentSelected;

    @NotNull
    private RangeOptions options;

    public RangeFilterViewModel(@NotNull RangeOptions options) {
        Intrinsics.checkNotNullParameter(options, "options");
        this.options = options;
        C83961b c83961b = new C83961b();
        this.compositeDisposable = c83961b;
        C78332b<ShoppingRangeFilterValue> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.currentSelected = c78332bM246056c;
        C78332b<Unit> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.clearRange = c78332bM246056c2;
        InterfaceC83962c interfaceC83962cSubscribe = c78332bM246056c.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.androidcommon.filters.viewmodel.RangeFilterViewModel.1
            @Override // zs3.InterfaceC88517g
            public final void accept(ShoppingRangeFilterValue shoppingRangeFilterValue) {
                ShoppingRangeFilterValue shoppingRangeFilterValue2;
                if (shoppingRangeFilterValue.getOption().getRangeValue().m101695g() == RangeFilterViewModel.this.getOptions().getMinValue() && shoppingRangeFilterValue.getOption().getRangeValue().m101694f() == RangeFilterViewModel.this.getOptions().getMaxValue()) {
                    RangeFilterViewModel.this.getClearRange().onNext(Unit.f159932a);
                    shoppingRangeFilterValue2 = null;
                } else {
                    shoppingRangeFilterValue2 = shoppingRangeFilterValue.getOption().getRangeValue().m101694f() == RangeFilterViewModel.this.getOptions().getMaxValue() ? new ShoppingRangeFilterValue(shoppingRangeFilterValue.getId(), new ShoppingRangeFilterOption.Selected("", new RangeValue(shoppingRangeFilterValue.getOption().getRangeValue().getId(), shoppingRangeFilterValue.getOption().getRangeValue().m101695g(), Integer.MAX_VALUE))) : new ShoppingRangeFilterValue(shoppingRangeFilterValue.getId(), new ShoppingRangeFilterOption.Selected("", new RangeValue(shoppingRangeFilterValue.getOption().getRangeValue().getId(), shoppingRangeFilterValue.getOption().getRangeValue().m101695g(), shoppingRangeFilterValue.getOption().getRangeValue().m101694f())));
                }
                ShoppingRangeFilterValue shoppingRangeFilterValue3 = shoppingRangeFilterValue2;
                if (shoppingRangeFilterValue3 != null) {
                    RangeFilterViewModel rangeFilterViewModel = RangeFilterViewModel.this;
                    rangeFilterViewModel.getFilterSectionState().onNext(new Pair<>(Integer.valueOf(rangeFilterViewModel.hashCode()), C41062e.m123518e(new SelectedOptionDetails(rangeFilterViewModel.getOptions().getId(), shoppingRangeFilterValue3, rangeFilterViewModel.getOptions().getFilterOptions().getAnalytics(), false, false, 24, null))));
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, c83961b);
        InterfaceC83962c interfaceC83962cSubscribe2 = c78332bM246056c2.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.androidcommon.filters.viewmodel.RangeFilterViewModel.2
            @Override // zs3.InterfaceC88517g
            public final void accept(Unit unit) {
                RangeFilterViewModel.this.getFilterSectionState().onNext(new Pair<>(Integer.valueOf(RangeFilterViewModel.this.hashCode()), C41063f.m123527n()));
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe2, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe2, c83961b);
    }

    public final void dispose() {
        this.compositeDisposable.dispose();
    }

    public final void fireAnalytics(@NotNull ShoppingRangeFilterValue filterValue) {
        Intrinsics.checkNotNullParameter(filterValue, "filterValue");
        FilterAnalytics analytics = this.options.getAnalytics();
        if (analytics != null) {
            String formattedLabel = getFormattedLabel(filterValue.getOption().getRangeValue().m101695g());
            String formattedLabel2 = getFormattedLabel(filterValue.getOption().getRangeValue().m101694f());
            getAnalyticsSubject().onNext(new FilterAnalytics(analytics.getLinkName() + formattedLabel + TypeaheadConstants.DOT_VALUE + formattedLabel2, analytics.getReferrerId() + formattedLabel + TypeaheadConstants.DOT_VALUE + formattedLabel2));
        }
    }

    @NotNull
    public final C78332b<Unit> getClearRange() {
        return this.clearRange;
    }

    @NotNull
    public final C78332b<ShoppingRangeFilterValue> getCurrentSelected() {
        return this.currentSelected;
    }

    @NotNull
    public final String getFormattedLabel(int value) {
        String str = this.options.getLabels().get(Integer.valueOf(value));
        return str == null ? String.valueOf(value) : str;
    }

    @NotNull
    public final RangeOptions getOptions() {
        return this.options;
    }

    public final void setOptions(@NotNull RangeOptions rangeOptions) {
        Intrinsics.checkNotNullParameter(rangeOptions, "<set-?>");
        this.options = rangeOptions;
    }
}
