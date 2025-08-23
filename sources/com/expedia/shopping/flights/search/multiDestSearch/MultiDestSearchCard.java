package com.expedia.shopping.flights.search.multiDestSearch;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.androidcommon.calendar.CalendarViewModel;
import com.expedia.bookings.androidcommon.calendar.CalendarWidgetV2;
import com.expedia.bookings.androidcommon.extensions.ObservableViewExtensionsKt;
import com.expedia.bookings.data.SuggestionV4;
import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.shopping.flights.search.p146vm.MultiDestSearchCardViewModel;
import com.expedia.shopping.flights.search.view.FlightSearchFragmentDirections;
import com.expedia.util.NotNullObservableProperty;
import com.p063eg.android.p064ui.components.input.UDSFormField;
import kotlin.C33745n0;
import kotlin.C33747p;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;
import vt3.C78333c;
import ws3.AbstractC80849q;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import zs3.InterfaceC88517g;
import zs3.InterfaceC88527q;

/* compiled from: MultiDestSearchCard.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0014¢\u0006\u0004\b\f\u0010\u000bR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0005\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0013\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R+\u0010\u001f\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00178F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006 "}, m122960d2 = {"Lcom/expedia/shopping/flights/search/multiDestSearch/MultiDestSearchCard;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Li7/p;", "navController", "<init>", "(Landroid/content/Context;Li7/p;)V", "(Landroid/content/Context;)V", "", "initializeNavController", "()V", "onAttachedToWindow", "Li7/p;", "getNavController", "()Li7/p;", "setNavController", "(Li7/p;)V", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "getCompositeDisposable", "()Lxs3/b;", "Lcom/expedia/shopping/flights/search/vm/MultiDestSearchCardViewModel;", "<set-?>", "viewModel$delegate", "Lkotlin/properties/ReadWriteProperty;", "getViewModel", "()Lcom/expedia/shopping/flights/search/vm/MultiDestSearchCardViewModel;", "setViewModel", "(Lcom/expedia/shopping/flights/search/vm/MultiDestSearchCardViewModel;)V", "viewModel", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class MultiDestSearchCard extends LinearLayout {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123844h(new MutablePropertyReference1Impl(MultiDestSearchCard.class, "viewModel", "getViewModel()Lcom/expedia/shopping/flights/search/vm/MultiDestSearchCardViewModel;", 0))};
    public static final int $stable = 8;

    @NotNull
    private final C83961b compositeDisposable;
    public C33747p navController;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty viewModel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiDestSearchCard(@NotNull Context context, C33747p c33747p) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.compositeDisposable = new C83961b();
        View.inflate(getContext(), C9869R.layout.multi_dest_search_card, this);
        this.viewModel = new NotNullObservableProperty<MultiDestSearchCardViewModel>() { // from class: com.expedia.shopping.flights.search.multiDestSearch.MultiDestSearchCard$special$$inlined$notNullAndObservable$1
            @Override // com.expedia.util.NotNullObservableProperty
            public void afterChange(MultiDestSearchCardViewModel newValue) {
                SuggestionV4 suggestionV4;
                Intrinsics.checkNotNullParameter(newValue, "newValue");
                final int position = this.this$0.getViewModel().getPosition();
                int i14 = position + 1;
                ((TextView) this.this$0.findViewById(C9869R.id.flight_number)).setText(this.this$0.getViewModel().getDependencySource().getStringSource().template(C9869R.string.flight_number_TEMPLATE).put("number", i14).format().toString());
                final UDSFormField uDSFormField = (UDSFormField) this.this$0.findViewById(C9869R.id.origin_multi_dest);
                final UDSFormField uDSFormField2 = (UDSFormField) this.this$0.findViewById(C9869R.id.destination_multi_dest);
                if (position >= 2 && (suggestionV4 = (SuggestionV4) ArraysKt___ArraysKt.m123255f0(this.this$0.getViewModel().getDependencySource().getMultiDestSearchMapper().getArrayOfDestinations(), position - 1)) != null) {
                    uDSFormField.setText(this.this$0.getViewModel().formatSuggestion(suggestionV4));
                    uDSFormField.setErrorVisibility(false);
                }
                View viewFindViewById = this.this$0.findViewById(C9869R.id.md_add_flight);
                final MultiDestSearchCard multiDestSearchCard = this.this$0;
                viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.expedia.shopping.flights.search.multiDestSearch.MultiDestSearchCard$viewModel$2$2
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        multiDestSearchCard.getViewModel().getDependencySource().getMultiDestSearchMapper().getCountOfOriginDestinationCards().onNext(Integer.valueOf(position + 2));
                    }
                });
                View viewFindViewById2 = this.this$0.findViewById(C9869R.id.md_cross_flight);
                final MultiDestSearchCard multiDestSearchCard2 = this.this$0;
                viewFindViewById2.setOnClickListener(new View.OnClickListener() { // from class: com.expedia.shopping.flights.search.multiDestSearch.MultiDestSearchCard$viewModel$2$3
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        multiDestSearchCard2.getViewModel().getDependencySource().getMultiDestSearchMapper().getCountOfOriginDestinationCards().onNext(Integer.valueOf(position));
                        multiDestSearchCard2.getViewModel().modifyMdMapperValuesOnCrossButtonClick();
                    }
                });
                viewFindViewById2.setContentDescription(this.this$0.getViewModel().getDependencySource().getStringSource().template(C9869R.string.remove_flight_number_cont_desc_TEMPLATE).put("number", i14).format().toString());
                ObservableViewExtensionsKt.subscribeVisibility(this.this$0.getViewModel().getShouldShowAddFlightButton(), viewFindViewById);
                ObservableViewExtensionsKt.subscribeVisibility(this.this$0.getViewModel().getShouldShowCrossButton(), viewFindViewById2);
                this.this$0.getViewModel().setupSubscriptions();
                final MultiDestSearchCard multiDestSearchCard3 = this.this$0;
                uDSFormField.setOnClickListener(new View.OnClickListener() { // from class: com.expedia.shopping.flights.search.multiDestSearch.MultiDestSearchCard$viewModel$2$4
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        multiDestSearchCard3.getNavController().m100277Y(FlightSearchFragmentDirections.INSTANCE.actionFlightSearchFragmentToSuggestionFragment(true, position));
                    }
                });
                final MultiDestSearchCard multiDestSearchCard4 = this.this$0;
                uDSFormField2.setOnClickListener(new View.OnClickListener() { // from class: com.expedia.shopping.flights.search.multiDestSearch.MultiDestSearchCard$viewModel$2$5
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        multiDestSearchCard4.getNavController().m100277Y(FlightSearchFragmentDirections.INSTANCE.actionFlightSearchFragmentToSuggestionFragment(false, position));
                    }
                });
                final CalendarWidgetV2 calendarWidgetV2 = (CalendarWidgetV2) this.this$0.findViewById(C9869R.id.calendar_card);
                calendarWidgetV2.setViewModel(this.this$0.getViewModel().getCalendarViewModel());
                calendarWidgetV2.setOnClickListener(new View.OnClickListener() { // from class: com.expedia.shopping.flights.search.multiDestSearch.MultiDestSearchCard$viewModel$2$6
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        calendarWidgetV2.showCalendarDialog();
                        calendarWidgetV2.setErrorVisibility(false);
                    }
                });
                C78332b<Pair<Integer, Boolean>> refreshCards = this.this$0.getViewModel().getDependencySource().getMultiDestSearchMapper().getRefreshCards();
                final MultiDestSearchCard multiDestSearchCard5 = this.this$0;
                AbstractC80849q<Pair<Integer, Boolean>> abstractC80849qFilter = refreshCards.filter(new InterfaceC88527q() { // from class: com.expedia.shopping.flights.search.multiDestSearch.MultiDestSearchCard$viewModel$2$7
                    @Override // zs3.InterfaceC88527q
                    public final boolean test(Pair<Integer, Boolean> pair) {
                        return pair.m122970e().intValue() == multiDestSearchCard5.getViewModel().getPosition();
                    }
                }).filter(new InterfaceC88527q() { // from class: com.expedia.shopping.flights.search.multiDestSearch.MultiDestSearchCard$viewModel$2$8
                    @Override // zs3.InterfaceC88527q
                    public final boolean test(Pair<Integer, Boolean> pair) {
                        return !pair.m122971f().booleanValue();
                    }
                });
                final MultiDestSearchCard multiDestSearchCard6 = this.this$0;
                abstractC80849qFilter.subscribe(new InterfaceC88517g() { // from class: com.expedia.shopping.flights.search.multiDestSearch.MultiDestSearchCard$viewModel$2$9
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Pair<Integer, Boolean> pair) {
                        uDSFormField2.setText(multiDestSearchCard6.getViewModel().formatSuggestion(multiDestSearchCard6.getViewModel().getDependencySource().getMultiDestSearchMapper().getArrayOfDestinations()[position]));
                        uDSFormField2.setErrorVisibility(false);
                    }
                });
                C78332b<Pair<Integer, Boolean>> refreshCards2 = this.this$0.getViewModel().getDependencySource().getMultiDestSearchMapper().getRefreshCards();
                final MultiDestSearchCard multiDestSearchCard7 = this.this$0;
                AbstractC80849q<Pair<Integer, Boolean>> abstractC80849qFilter2 = refreshCards2.filter(new InterfaceC88527q() { // from class: com.expedia.shopping.flights.search.multiDestSearch.MultiDestSearchCard$viewModel$2$10
                    @Override // zs3.InterfaceC88527q
                    public final boolean test(Pair<Integer, Boolean> pair) {
                        return pair.m122970e().intValue() == multiDestSearchCard7.getViewModel().getPosition();
                    }
                }).filter(new InterfaceC88527q() { // from class: com.expedia.shopping.flights.search.multiDestSearch.MultiDestSearchCard$viewModel$2$11
                    @Override // zs3.InterfaceC88527q
                    public final boolean test(Pair<Integer, Boolean> pair) {
                        return pair.m122971f().booleanValue();
                    }
                });
                final MultiDestSearchCard multiDestSearchCard8 = this.this$0;
                abstractC80849qFilter2.subscribe(new InterfaceC88517g() { // from class: com.expedia.shopping.flights.search.multiDestSearch.MultiDestSearchCard$viewModel$2$12
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Pair<Integer, Boolean> pair) {
                        uDSFormField.setText(multiDestSearchCard8.getViewModel().formatSuggestion(multiDestSearchCard8.getViewModel().getDependencySource().getMultiDestSearchMapper().getArrayOfOrigins()[position]));
                        uDSFormField.setErrorVisibility(false);
                    }
                });
                C78333c<Integer> updateCard = this.this$0.getViewModel().getDependencySource().getMultiDestSearchMapper().getUpdateCard();
                final MultiDestSearchCard multiDestSearchCard9 = this.this$0;
                AbstractC80849q<Integer> abstractC80849qFilter3 = updateCard.filter(new InterfaceC88527q() { // from class: com.expedia.shopping.flights.search.multiDestSearch.MultiDestSearchCard$viewModel$2$13
                    @Override // zs3.InterfaceC88527q
                    public final boolean test(Integer num) {
                        return num != null && num.intValue() == multiDestSearchCard9.getViewModel().getPosition();
                    }
                });
                final MultiDestSearchCard multiDestSearchCard10 = this.this$0;
                InterfaceC83962c interfaceC83962cSubscribe = abstractC80849qFilter3.subscribe(new InterfaceC88517g() { // from class: com.expedia.shopping.flights.search.multiDestSearch.MultiDestSearchCard$viewModel$2$14
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Integer num) {
                        calendarWidgetV2.getViewModel().getDatesUpdated().onNext(new CalendarViewModel.TripDates(multiDestSearchCard10.getViewModel().getDependencySource().getMultiDestSearchMapper().getArrayOfLocalDates()[position], null));
                        uDSFormField.setText(multiDestSearchCard10.getViewModel().formatSuggestion(multiDestSearchCard10.getViewModel().getDependencySource().getMultiDestSearchMapper().getArrayOfOrigins()[position]));
                        uDSFormField.setErrorVisibility(false);
                        uDSFormField2.setText(multiDestSearchCard10.getViewModel().formatSuggestion(multiDestSearchCard10.getViewModel().getDependencySource().getMultiDestSearchMapper().getArrayOfDestinations()[position]));
                        uDSFormField2.setErrorVisibility(false);
                    }
                });
                Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
                DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, this.this$0.getCompositeDisposable());
            }
        };
        if (c33747p != null) {
            setNavController(c33747p);
        }
    }

    private final void initializeNavController() {
        if (this.navController == null) {
            setNavController(C33745n0.m100229a(this));
        }
    }

    @NotNull
    public final C83961b getCompositeDisposable() {
        return this.compositeDisposable;
    }

    @NotNull
    public final C33747p getNavController() {
        C33747p c33747p = this.navController;
        if (c33747p != null) {
            return c33747p;
        }
        Intrinsics.m123828w("navController");
        return null;
    }

    @NotNull
    public final MultiDestSearchCardViewModel getViewModel() {
        return (MultiDestSearchCardViewModel) this.viewModel.getValue(this, $$delegatedProperties[0]);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        initializeNavController();
        getLayoutParams().width = -1;
    }

    public final void setNavController(@NotNull C33747p c33747p) {
        Intrinsics.checkNotNullParameter(c33747p, "<set-?>");
        this.navController = c33747p;
    }

    public final void setViewModel(@NotNull MultiDestSearchCardViewModel multiDestSearchCardViewModel) {
        Intrinsics.checkNotNullParameter(multiDestSearchCardViewModel, "<set-?>");
        this.viewModel.setValue(this, $$delegatedProperties[0], multiDestSearchCardViewModel);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MultiDestSearchCard(@NotNull Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
