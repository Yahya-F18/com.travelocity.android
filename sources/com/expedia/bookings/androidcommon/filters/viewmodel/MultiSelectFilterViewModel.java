package com.expedia.bookings.androidcommon.filters.viewmodel;

import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.util.Optional;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import zs3.InterfaceC88517g;
import zs3.InterfaceC88527q;

/* compiled from: MultiSelectFilterViewModel.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R=\u0010\u0016\u001a(\u0012$\u0012\"\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0014 \u0015*\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00120\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R \u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001c0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010 \u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R+\u0010%\u001a\u00020\u00142\u0006\u0010\"\u001a\u00020\u00148F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(¨\u0006)"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/filters/viewmodel/MultiSelectFilterViewModel;", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterSectionViewModel;", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/MultiSelectOptions;", UrlParamsAndKeys.optionsParam, "<init>", "(Lcom/expedia/bookings/androidcommon/filters/viewmodel/MultiSelectOptions;)V", "", "clearFilters", "()V", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterState;", "updatedOption", "updateSelections", "(Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterState;)V", "dispose", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/MultiSelectOptions;", "getOptions", "()Lcom/expedia/bookings/androidcommon/filters/viewmodel/MultiSelectOptions;", "Lvt3/b;", "Lkotlin/Pair;", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/Option;", "", "kotlin.jvm.PlatformType", "checkboxState", "Lvt3/b;", "getCheckboxState", "()Lvt3/b;", "", "", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/SelectedOptionDetails;", "currentSelection", "Ljava/util/Map;", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "<set-?>", "isExpanded$delegate", "Ln0/i1;", "isExpanded", "()Z", "setExpanded", "(Z)V", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class MultiSelectFilterViewModel extends FilterSectionViewModel {
    public static final int $stable = 8;

    @NotNull
    private final C78332b<Pair<Option, Boolean>> checkboxState;

    @NotNull
    private final C83961b compositeDisposable;

    @NotNull
    private final Map<String, SelectedOptionDetails> currentSelection;

    /* renamed from: isExpanded$delegate, reason: from kotlin metadata */
    @NotNull
    private final InterfaceC53449i1 isExpanded;

    @NotNull
    private final MultiSelectOptions options;

    public MultiSelectFilterViewModel(@NotNull MultiSelectOptions options) {
        Intrinsics.checkNotNullParameter(options, "options");
        this.options = options;
        C78332b<Pair<Option, Boolean>> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.checkboxState = c78332bM246056c;
        this.currentSelection = new LinkedHashMap();
        C83961b c83961b = new C83961b();
        this.compositeDisposable = c83961b;
        this.isExpanded = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
        InterfaceC83962c interfaceC83962cSubscribe = c78332bM246056c.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.androidcommon.filters.viewmodel.MultiSelectFilterViewModel.1
            @Override // zs3.InterfaceC88517g
            public final void accept(Pair<Option, Boolean> pair) {
                Option optionM122967a = pair.m122967a();
                boolean zBooleanValue = pair.m122968b().booleanValue();
                String string = optionM122967a.getValue().toString();
                if (zBooleanValue) {
                    if (MultiSelectFilterViewModel.this.currentSelection.containsKey(string)) {
                        return;
                    } else {
                        MultiSelectFilterViewModel.this.currentSelection.put(string, new SelectedOptionDetails(MultiSelectFilterViewModel.this.getOptions().getId(), optionM122967a.getValue(), optionM122967a.getAnalytics(), false, false, 24, null));
                    }
                } else if (!MultiSelectFilterViewModel.this.currentSelection.containsKey(string)) {
                    return;
                } else {
                    MultiSelectFilterViewModel.this.currentSelection.remove(string);
                }
                C78332b<Pair<Integer, List<SelectedOptionDetails>>> filterSectionState = MultiSelectFilterViewModel.this.getFilterSectionState();
                Integer numValueOf = Integer.valueOf(MultiSelectFilterViewModel.this.getSectionId());
                Map map = MultiSelectFilterViewModel.this.currentSelection;
                ArrayList arrayList = new ArrayList(map.size());
                Iterator it = map.entrySet().iterator();
                while (it.hasNext()) {
                    arrayList.add((SelectedOptionDetails) ((Map.Entry) it.next()).getValue());
                }
                filterSectionState.onNext(new Pair<>(numValueOf, arrayList));
                MultiSelectFilterViewModel.this.getFilterStateChange().onNext(new FilterState(C41062e.m123518e(Integer.valueOf(MultiSelectFilterViewModel.this.getSectionId())), optionM122967a, zBooleanValue));
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, c83961b);
        getOtherFilterStateChange().filter(new InterfaceC88527q() { // from class: com.expedia.bookings.androidcommon.filters.viewmodel.MultiSelectFilterViewModel.2
            @Override // zs3.InterfaceC88527q
            public final boolean test(FilterState filterState) {
                return !filterState.getSectionsPassedThrough().contains(Integer.valueOf(MultiSelectFilterViewModel.this.getSectionId()));
            }
        }).subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.androidcommon.filters.viewmodel.MultiSelectFilterViewModel.3
            @Override // zs3.InterfaceC88517g
            public final void accept(FilterState filterState) {
                MultiSelectFilterViewModel multiSelectFilterViewModel = MultiSelectFilterViewModel.this;
                Intrinsics.m123812g(filterState);
                multiSelectFilterViewModel.updateSelections(filterState);
            }
        });
        InterfaceC83962c interfaceC83962cSubscribe2 = getClearFilter().subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.androidcommon.filters.viewmodel.MultiSelectFilterViewModel.4
            @Override // zs3.InterfaceC88517g
            public final void accept(Optional<? extends FilterAnalytics> optional) {
                MultiSelectFilterViewModel.this.clearFilters();
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe2, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe2, c83961b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void clearFilters() {
        for (Option option : this.options.getFilterOptions()) {
            option.setChecked(option.getDefault());
        }
        getSetSelections().onNext(Unit.f159932a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateSelections(FilterState updatedOption) {
        for (Option option : this.options.getFilterOptions()) {
            if (Intrinsics.m123810e(updatedOption.getFilter().getValue(), option.getValue()) && updatedOption.getState() != option.isChecked()) {
                option.setChecked(updatedOption.getState());
                getSetSelections().onNext(Unit.f159932a);
            }
        }
    }

    public final void dispose() {
        this.compositeDisposable.dispose();
    }

    @NotNull
    public final C78332b<Pair<Option, Boolean>> getCheckboxState() {
        return this.checkboxState;
    }

    @NotNull
    public final MultiSelectOptions getOptions() {
        return this.options;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean isExpanded() {
        return ((Boolean) this.isExpanded.getValue()).booleanValue();
    }

    public final void setExpanded(boolean z14) {
        this.isExpanded.setValue(Boolean.valueOf(z14));
    }
}
