package com.expedia.bookings.androidcommon.search;

import android.content.Context;
import android.util.AttributeSet;
import com.expedia.bookings.androidcommon.search.suggestion.adapter.BaseSuggestionAdapterViewModel;
import com.expedia.bookings.androidcommon.utils.C10637Ui;
import com.expedia.bookings.androidcommon.utils.suggestion.SearchSuggestion;
import com.expedia.bookings.data.SuggestionV4;
import com.expedia.util.NotNullObservableProperty;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import ut3.C76443a;
import vs3.C78305b;
import ws3.AbstractC80849q;
import ws3.InterfaceC80856x;
import zs3.InterfaceC88517g;
import zs3.InterfaceC88527q;

/* compiled from: BaseTwoLocationSearchPresenter.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000e\b'\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ)\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\b0\u000e2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0004¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0013\u001a\u00020\u00128\u0016X\u0096D¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0017\u001a\u00020\u00128\u0016X\u0096D¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016R+\u0010!\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00198D@DX\u0084\u008e\u0002¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R1\u0010&\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00198V@VX\u0097\u008e\u0002¢\u0006\u0018\n\u0004\b\"\u0010\u001c\u0012\u0004\b%\u0010\n\u001a\u0004\b#\u0010\u001e\"\u0004\b$\u0010 ¨\u0006'"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/search/BaseTwoLocationSearchPresenter;", "Lcom/expedia/bookings/androidcommon/search/BaseSearchPresenter;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "performNextStep", "()V", "Lws3/x;", "Lcom/expedia/bookings/data/SuggestionV4;", "observer", "Lkotlin/Function1;", "Lcom/expedia/bookings/androidcommon/utils/suggestion/SearchSuggestion;", "suggestionSelectedObserver", "(Lws3/x;)Lkotlin/jvm/functions/Function1;", "", "delayBeforeShowingDestinationSuggestions", "J", "getDelayBeforeShowingDestinationSuggestions", "()J", "waitForOtherSuggestionListeners", "getWaitForOtherSuggestionListeners", "Lcom/expedia/bookings/androidcommon/search/suggestion/adapter/BaseSuggestionAdapterViewModel;", "<set-?>", "destinationSuggestionViewModel$delegate", "Lkotlin/properties/ReadWriteProperty;", "getDestinationSuggestionViewModel", "()Lcom/expedia/bookings/androidcommon/search/suggestion/adapter/BaseSuggestionAdapterViewModel;", "setDestinationSuggestionViewModel", "(Lcom/expedia/bookings/androidcommon/search/suggestion/adapter/BaseSuggestionAdapterViewModel;)V", "destinationSuggestionViewModel", "originSuggestionViewModel$delegate", "getOriginSuggestionViewModel", "setOriginSuggestionViewModel", "getOriginSuggestionViewModel$annotations", "originSuggestionViewModel", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public abstract class BaseTwoLocationSearchPresenter extends BaseSearchPresenter {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123844h(new MutablePropertyReference1Impl(BaseTwoLocationSearchPresenter.class, "destinationSuggestionViewModel", "getDestinationSuggestionViewModel()Lcom/expedia/bookings/androidcommon/search/suggestion/adapter/BaseSuggestionAdapterViewModel;", 0)), Reflection.m123844h(new MutablePropertyReference1Impl(BaseTwoLocationSearchPresenter.class, "originSuggestionViewModel", "getOriginSuggestionViewModel()Lcom/expedia/bookings/androidcommon/search/suggestion/adapter/BaseSuggestionAdapterViewModel;", 0))};
    public static final int $stable = 8;
    private final long delayBeforeShowingDestinationSuggestions;

    /* renamed from: destinationSuggestionViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty destinationSuggestionViewModel;

    /* renamed from: originSuggestionViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty originSuggestionViewModel;
    private final long waitForOtherSuggestionListeners;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseTwoLocationSearchPresenter(@NotNull Context context, @NotNull AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.delayBeforeShowingDestinationSuggestions = 325L;
        this.waitForOtherSuggestionListeners = 350L;
        this.destinationSuggestionViewModel = new NotNullObservableProperty<BaseSuggestionAdapterViewModel>() { // from class: com.expedia.bookings.androidcommon.search.BaseTwoLocationSearchPresenter$special$$inlined$notNullAndObservable$1
            @Override // com.expedia.util.NotNullObservableProperty
            public void afterChange(BaseSuggestionAdapterViewModel newValue) {
                Intrinsics.checkNotNullParameter(newValue, "newValue");
                BaseTwoLocationSearchPresenter baseTwoLocationSearchPresenter = this.this$0;
                AbstractC80849q<SearchSuggestion> abstractC80849qDoOnNext = newValue.getSuggestionSelectedSubject().doOnNext(new C10487x8c050c3a(baseTwoLocationSearchPresenter.suggestionSelectedObserver(baseTwoLocationSearchPresenter.getSearchViewModel().getDestinationLocationObserver())));
                final BaseTwoLocationSearchPresenter baseTwoLocationSearchPresenter2 = this.this$0;
                abstractC80849qDoOnNext.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.androidcommon.search.BaseTwoLocationSearchPresenter$destinationSuggestionViewModel$2$1
                    @Override // zs3.InterfaceC88517g
                    public final void accept(SearchSuggestion searchSuggestion) {
                        baseTwoLocationSearchPresenter2.requestA11yFocus(false);
                    }
                });
                AbstractC80849q<String> abstractC80849qDebounce = this.this$0.getSearchViewModel().getFormattedDestinationObservable().debounce(this.this$0.getSuggestionTransitionDuration() + 100, TimeUnit.MILLISECONDS);
                final BaseTwoLocationSearchPresenter baseTwoLocationSearchPresenter3 = this.this$0;
                abstractC80849qDebounce.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.androidcommon.search.BaseTwoLocationSearchPresenter$destinationSuggestionViewModel$2$2
                    @Override // zs3.InterfaceC88517g
                    public final void accept(String str) {
                        baseTwoLocationSearchPresenter3.setTransitioningFromOriginToDestination(false);
                    }
                });
            }
        };
        this.originSuggestionViewModel = new NotNullObservableProperty<BaseSuggestionAdapterViewModel>() { // from class: com.expedia.bookings.androidcommon.search.BaseTwoLocationSearchPresenter$special$$inlined$notNullAndObservable$2
            @Override // com.expedia.util.NotNullObservableProperty
            public void afterChange(BaseSuggestionAdapterViewModel newValue) {
                Intrinsics.checkNotNullParameter(newValue, "newValue");
                BaseSuggestionAdapterViewModel baseSuggestionAdapterViewModel = newValue;
                BaseTwoLocationSearchPresenter baseTwoLocationSearchPresenter = this.this$0;
                AbstractC80849q<SearchSuggestion> abstractC80849qObserveOn = baseSuggestionAdapterViewModel.getSuggestionSelectedSubject().doOnNext(new C10487x8c050c3a(baseTwoLocationSearchPresenter.suggestionSelectedObserver(baseTwoLocationSearchPresenter.getSearchViewModel().getOriginLocationObserver()))).debounce(this.this$0.getWaitForOtherSuggestionListeners() + this.this$0.getDelayBeforeShowingDestinationSuggestions(), TimeUnit.MILLISECONDS).observeOn(baseSuggestionAdapterViewModel.getAppTestingStateSource().isRobolectric() ? C76443a.m239502f() : C78305b.m245982b());
                final BaseTwoLocationSearchPresenter baseTwoLocationSearchPresenter2 = this.this$0;
                AbstractC80849q<SearchSuggestion> abstractC80849qFilter = abstractC80849qObserveOn.filter(new InterfaceC88527q() { // from class: com.expedia.bookings.androidcommon.search.BaseTwoLocationSearchPresenter$originSuggestionViewModel$2$1
                    @Override // zs3.InterfaceC88527q
                    public final boolean test(SearchSuggestion searchSuggestion) {
                        return Intrinsics.m123810e(baseTwoLocationSearchPresenter2.getDestinationCardView().getLabel(), baseTwoLocationSearchPresenter2.getSearchBoxLabelText(false));
                    }
                });
                final BaseTwoLocationSearchPresenter baseTwoLocationSearchPresenter3 = this.this$0;
                abstractC80849qFilter.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.androidcommon.search.BaseTwoLocationSearchPresenter$originSuggestionViewModel$2$2
                    @Override // zs3.InterfaceC88517g
                    public final void accept(SearchSuggestion searchSuggestion) {
                        baseTwoLocationSearchPresenter3.performNextStep();
                    }
                });
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit suggestionSelectedObserver$lambda$2(BaseTwoLocationSearchPresenter baseTwoLocationSearchPresenter, InterfaceC80856x interfaceC80856x, SearchSuggestion searchSuggestion) {
        Intrinsics.checkNotNullParameter(searchSuggestion, "searchSuggestion");
        C10637Ui.hideKeyboard(baseTwoLocationSearchPresenter);
        interfaceC80856x.onNext(searchSuggestion.getSuggestionV4());
        baseTwoLocationSearchPresenter.setFirstLaunch(false);
        baseTwoLocationSearchPresenter.showDefault();
        return Unit.f159932a;
    }

    public long getDelayBeforeShowingDestinationSuggestions() {
        return this.delayBeforeShowingDestinationSuggestions;
    }

    @NotNull
    public final BaseSuggestionAdapterViewModel getDestinationSuggestionViewModel() {
        return (BaseSuggestionAdapterViewModel) this.destinationSuggestionViewModel.getValue(this, $$delegatedProperties[0]);
    }

    @NotNull
    public BaseSuggestionAdapterViewModel getOriginSuggestionViewModel() {
        return (BaseSuggestionAdapterViewModel) this.originSuggestionViewModel.getValue(this, $$delegatedProperties[1]);
    }

    public long getWaitForOtherSuggestionListeners() {
        return this.waitForOtherSuggestionListeners;
    }

    public void performNextStep() {
        showSuggestionState(false);
    }

    public final void setDestinationSuggestionViewModel(@NotNull BaseSuggestionAdapterViewModel baseSuggestionAdapterViewModel) {
        Intrinsics.checkNotNullParameter(baseSuggestionAdapterViewModel, "<set-?>");
        this.destinationSuggestionViewModel.setValue(this, $$delegatedProperties[0], baseSuggestionAdapterViewModel);
    }

    public void setOriginSuggestionViewModel(@NotNull BaseSuggestionAdapterViewModel baseSuggestionAdapterViewModel) {
        Intrinsics.checkNotNullParameter(baseSuggestionAdapterViewModel, "<set-?>");
        this.originSuggestionViewModel.setValue(this, $$delegatedProperties[1], baseSuggestionAdapterViewModel);
    }

    @NotNull
    public final Function1<SearchSuggestion, Unit> suggestionSelectedObserver(@NotNull final InterfaceC80856x<SuggestionV4> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        return new Function1() { // from class: com.expedia.bookings.androidcommon.search.l
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BaseTwoLocationSearchPresenter.suggestionSelectedObserver$lambda$2(this.f47883d, observer, (SearchSuggestion) obj);
            }
        };
    }

    public static /* synthetic */ void getOriginSuggestionViewModel$annotations() {
    }
}
