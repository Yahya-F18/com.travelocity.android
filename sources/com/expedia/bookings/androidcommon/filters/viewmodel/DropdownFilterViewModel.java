package com.expedia.bookings.androidcommon.filters.viewmodel;

import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.C41062e;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import zs3.InterfaceC88517g;

/* compiled from: DropdownFilterViewModel.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR%\u0010\u0012\u001a\u0010\u0012\f\u0012\n \u0011*\u0004\u0018\u00010\u00100\u00100\u000f8\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/filters/viewmodel/DropdownFilterViewModel;", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterSectionViewModel;", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/DropdownOptions;", UrlParamsAndKeys.optionsParam, "<init>", "(Lcom/expedia/bookings/androidcommon/filters/viewmodel/DropdownOptions;)V", "", "dispose", "()V", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/DropdownOptions;", "getOptions", "()Lcom/expedia/bookings/androidcommon/filters/viewmodel/DropdownOptions;", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "Lvt3/b;", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/OptionState;", "kotlin.jvm.PlatformType", "currentSelect", "Lvt3/b;", "getCurrentSelect", "()Lvt3/b;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class DropdownFilterViewModel extends FilterSectionViewModel {
    public static final int $stable = 8;

    @NotNull
    private final C83961b compositeDisposable;

    @NotNull
    private final C78332b<OptionState> currentSelect;

    @NotNull
    private final DropdownOptions options;

    public DropdownFilterViewModel(@NotNull DropdownOptions options) {
        Intrinsics.checkNotNullParameter(options, "options");
        this.options = options;
        C83961b c83961b = new C83961b();
        this.compositeDisposable = c83961b;
        C78332b<OptionState> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.currentSelect = c78332bM246056c;
        InterfaceC83962c interfaceC83962cSubscribe = c78332bM246056c.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.androidcommon.filters.viewmodel.DropdownFilterViewModel.1
            @Override // zs3.InterfaceC88517g
            public final void accept(OptionState optionState) {
                DropdownFilterViewModel.this.getFilterSectionState().onNext(new Pair<>(Integer.valueOf(DropdownFilterViewModel.this.hashCode()), C41062e.m123518e(new SelectedOptionDetails(DropdownFilterViewModel.this.getOptions().getId(), optionState.getOption().getValue(), optionState.getOption().getAnalytics(), optionState.getOption().getDefault(), false, 16, null))));
                DropdownFilterViewModel.this.getFilterStateChange().onNext(new FilterState(C41062e.m123518e(Integer.valueOf(DropdownFilterViewModel.this.getSectionId())), optionState.getOption(), true));
                if (!optionState.isClickEvent() || optionState.getOption().getAnalytics() == null) {
                    return;
                }
                DropdownFilterViewModel.this.getAnalyticsSubject().onNext(optionState.getOption().getAnalytics());
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, c83961b);
    }

    public final void dispose() {
        this.compositeDisposable.dispose();
    }

    @NotNull
    public final C78332b<OptionState> getCurrentSelect() {
        return this.currentSelect;
    }

    @NotNull
    public final DropdownOptions getOptions() {
        return this.options;
    }
}
