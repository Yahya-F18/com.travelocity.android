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

/* compiled from: SingleSelectFilterViewModel.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\t\u001a\u0004\b\n\u0010\u000bR=\u0010\u0011\u001a(\u0012$\u0012\"\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f \u0010*\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f\u0018\u00010\r0\r0\f8\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/filters/viewmodel/SingleSelectFilterViewModel;", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterSectionViewModel;", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/SingleSelectOptions;", UrlParamsAndKeys.optionsParam, "<init>", "(Lcom/expedia/bookings/androidcommon/filters/viewmodel/SingleSelectOptions;)V", "", "dispose", "()V", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/SingleSelectOptions;", "getOptions", "()Lcom/expedia/bookings/androidcommon/filters/viewmodel/SingleSelectOptions;", "Lvt3/b;", "Lkotlin/Pair;", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/Option;", "", "kotlin.jvm.PlatformType", "currentSelect", "Lvt3/b;", "getCurrentSelect", "()Lvt3/b;", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class SingleSelectFilterViewModel extends FilterSectionViewModel {
    public static final int $stable = 8;

    @NotNull
    private final C83961b compositeDisposable;

    @NotNull
    private final C78332b<Pair<Option, Boolean>> currentSelect;

    @NotNull
    private final SingleSelectOptions options;

    public SingleSelectFilterViewModel(@NotNull SingleSelectOptions options) {
        Intrinsics.checkNotNullParameter(options, "options");
        this.options = options;
        C78332b<Pair<Option, Boolean>> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.currentSelect = c78332bM246056c;
        C83961b c83961b = new C83961b();
        this.compositeDisposable = c83961b;
        InterfaceC83962c interfaceC83962cSubscribe = c78332bM246056c.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.androidcommon.filters.viewmodel.SingleSelectFilterViewModel.1
            @Override // zs3.InterfaceC88517g
            public final void accept(Pair<Option, Boolean> pair) {
                Option optionM122967a = pair.m122967a();
                boolean zBooleanValue = pair.m122968b().booleanValue();
                if (zBooleanValue) {
                    SingleSelectFilterViewModel.this.getFilterSectionState().onNext(new Pair<>(Integer.valueOf(SingleSelectFilterViewModel.this.getSectionId()), C41062e.m123518e(new SelectedOptionDetails(SingleSelectFilterViewModel.this.getOptions().getId(), optionM122967a.getValue(), optionM122967a.getAnalytics(), optionM122967a.getDefault(), false, 16, null))));
                }
                SingleSelectFilterViewModel.this.getFilterStateChange().onNext(new FilterState(C41062e.m123518e(Integer.valueOf(SingleSelectFilterViewModel.this.getSectionId())), optionM122967a, zBooleanValue));
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, c83961b);
    }

    public final void dispose() {
        this.compositeDisposable.dispose();
    }

    @NotNull
    public final C78332b<Pair<Option, Boolean>> getCurrentSelect() {
        return this.currentSelect;
    }

    @NotNull
    public final SingleSelectOptions getOptions() {
        return this.options;
    }
}
