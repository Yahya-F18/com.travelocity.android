package com.expedia.bookings.androidcommon.filters.viewmodel;

import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.C41062e;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import zs3.InterfaceC88517g;

/* compiled from: TextInputFilterViewModel.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\r\u001a\u0004\b\u000e\u0010\u000fR%\u0010\u0012\u001a\u0010\u0012\f\u0012\n \u0011*\u0004\u0018\u00010\t0\t0\u00108\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0017\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/filters/viewmodel/TextInputFilterViewModel;", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterSectionViewModel;", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/TextInputFilterOptions;", UrlParamsAndKeys.optionsParam, "<init>", "(Lcom/expedia/bookings/androidcommon/filters/viewmodel/TextInputFilterOptions;)V", "", "dispose", "()V", "", "keyword", "trackSuggestionInteraction", "(Ljava/lang/String;)V", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/TextInputFilterOptions;", "getOptions", "()Lcom/expedia/bookings/androidcommon/filters/viewmodel/TextInputFilterOptions;", "Lvt3/b;", "kotlin.jvm.PlatformType", "currentText", "Lvt3/b;", "getCurrentText", "()Lvt3/b;", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "getCompositeDisposable", "()Lxs3/b;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class TextInputFilterViewModel extends FilterSectionViewModel {
    public static final int $stable = 8;

    @NotNull
    private final C83961b compositeDisposable;

    @NotNull
    private final C78332b<String> currentText;

    @NotNull
    private final TextInputFilterOptions options;

    public TextInputFilterViewModel(@NotNull TextInputFilterOptions options) {
        Intrinsics.checkNotNullParameter(options, "options");
        this.options = options;
        C78332b<String> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.currentText = c78332bM246056c;
        C83961b c83961b = new C83961b();
        this.compositeDisposable = c83961b;
        InterfaceC83962c interfaceC83962cSubscribe = c78332bM246056c.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.androidcommon.filters.viewmodel.TextInputFilterViewModel.1
            @Override // zs3.InterfaceC88517g
            public final void accept(String str) {
                C78332b<Pair<Integer, List<SelectedOptionDetails>>> filterSectionState = TextInputFilterViewModel.this.getFilterSectionState();
                Integer numValueOf = Integer.valueOf(TextInputFilterViewModel.this.getSectionId());
                String id4 = TextInputFilterViewModel.this.getOptions().getId();
                String id5 = TextInputFilterViewModel.this.getOptions().getId();
                Intrinsics.m123812g(str);
                filterSectionState.onNext(new Pair<>(numValueOf, C41062e.m123518e(new SelectedOptionDetails(id4, new ShoppingSortAndFilterValue(id5, str), TextInputFilterViewModel.this.getOptions().getAnalytics().copy(TextInputFilterViewModel.this.getOptions().getAnalytics().getLinkName(), TextInputFilterViewModel.this.getOptions().getAnalytics().getReferrerId()), false, !Intrinsics.m123810e(StringsKt.m130352t1(str).toString(), StringsKt.m130352t1(TextInputFilterViewModel.this.getOptions().getValue()).toString()), 8, null))));
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, c83961b);
    }

    public final void dispose() {
        this.compositeDisposable.dispose();
    }

    @NotNull
    public final C83961b getCompositeDisposable() {
        return this.compositeDisposable;
    }

    @NotNull
    public final C78332b<String> getCurrentText() {
        return this.currentText;
    }

    @NotNull
    public final TextInputFilterOptions getOptions() {
        return this.options;
    }

    public final void trackSuggestionInteraction(@NotNull String keyword) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        if (StringsKt.m130339n0(keyword) || Intrinsics.m123810e(keyword, this.options.getValue())) {
            return;
        }
        getAnalyticsSubject().onNext(this.options.getAnalytics().copy(this.options.getAnalytics().getLinkName() + keyword, this.options.getAnalytics().getReferrerId() + keyword));
    }
}
