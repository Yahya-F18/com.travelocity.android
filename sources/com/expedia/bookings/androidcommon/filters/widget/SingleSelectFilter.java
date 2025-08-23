package com.expedia.bookings.androidcommon.filters.widget;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import com.expedia.android.design.component.UDSExpandoPeek;
import com.expedia.android.design.component.UDSRadioButton;
import com.expedia.android.design.extensions.TextViewExtensionsKt;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.filters.viewmodel.FilterAnalytics;
import com.expedia.bookings.androidcommon.filters.viewmodel.FilterState;
import com.expedia.bookings.androidcommon.filters.viewmodel.Option;
import com.expedia.bookings.androidcommon.filters.viewmodel.SingleSelectFilterViewModel;
import com.expedia.bookings.androidcommon.utils.DeviceUtils;
import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.util.NotNullObservableProperty;
import com.expedia.util.Optional;
import com.expediagroup.egds.tokens.C18515R;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;
import ws3.AbstractC80849q;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import zs3.InterfaceC88517g;
import zs3.InterfaceC88527q;

/* compiled from: SingleSelectFilter.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0019\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u0015\u0010\u000fR\u001c\u0010\u0018\u001a\n \u0017*\u0004\u0018\u00010\u00160\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001e\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR+\u0010(\u001a\u00020 2\u0006\u0010!\u001a\u00020 8V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'¨\u0006)"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/filters/widget/SingleSelectFilter;", "Landroid/widget/LinearLayout;", "Lcom/expedia/bookings/androidcommon/filters/widget/FilterSection;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterState;", "updatedOption", "", "updateSelections", "(Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterState;)V", "checkDefaultOption", "()V", "setSelections", "", "contentDescLabel", "setExpandoPeek", "(Ljava/lang/String;)V", "onDetachedFromWindow", "Landroid/widget/RadioGroup;", "kotlin.jvm.PlatformType", "radioGroup", "Landroid/widget/RadioGroup;", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/Option;", "lastSelectedOption", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/Option;", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/SingleSelectFilterViewModel;", "<set-?>", "viewModel$delegate", "Lkotlin/properties/ReadWriteProperty;", "getViewModel", "()Lcom/expedia/bookings/androidcommon/filters/viewmodel/SingleSelectFilterViewModel;", "setViewModel", "(Lcom/expedia/bookings/androidcommon/filters/viewmodel/SingleSelectFilterViewModel;)V", "viewModel", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class SingleSelectFilter extends LinearLayout implements FilterSection {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123844h(new MutablePropertyReference1Impl(SingleSelectFilter.class, "viewModel", "getViewModel()Lcom/expedia/bookings/androidcommon/filters/viewmodel/SingleSelectFilterViewModel;", 0))};
    public static final int $stable = 8;

    @NotNull
    private final C83961b compositeDisposable;
    private Option lastSelectedOption;
    private final RadioGroup radioGroup;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty viewModel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleSelectFilter(@NotNull final Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        View.inflate(context, C10001R.layout.single_select_filter_section, this);
        this.radioGroup = (RadioGroup) findViewById(C10001R.id.radio_group);
        this.compositeDisposable = new C83961b();
        this.viewModel = new NotNullObservableProperty<SingleSelectFilterViewModel>() { // from class: com.expedia.bookings.androidcommon.filters.widget.SingleSelectFilter$special$$inlined$notNullAndObservable$1
            @Override // com.expedia.util.NotNullObservableProperty
            public void afterChange(SingleSelectFilterViewModel newValue) throws Resources.NotFoundException {
                Intrinsics.checkNotNullParameter(newValue, "newValue");
                SingleSelectFilterViewModel singleSelectFilterViewModel = newValue;
                View viewFindViewById = this.this$0.findViewById(C10001R.id.single_select_group_title);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                TextViewExtensionsKt.setTextAndVisibility((TextView) viewFindViewById, singleSelectFilterViewModel.getOptions().getTitle());
                this.this$0.radioGroup.removeAllViews();
                for (final Option option : singleSelectFilterViewModel.getOptions().getFilterOptions()) {
                    RadioGroup radioGroup = this.this$0.radioGroup;
                    UDSRadioButton uDSRadioButton = new UDSRadioButton(context, null, 2, null);
                    uDSRadioButton.setTag(option.getValue());
                    uDSRadioButton.setText(option.getLabel());
                    int dimensionPixelSize = context.getResources().getDimensionPixelSize(C18515R.dimen.spacing__1x);
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
                    layoutParams.setMargins(-DeviceUtils.dpToPx(context, 5), dimensionPixelSize, 0, dimensionPixelSize);
                    uDSRadioButton.setLayoutParams(layoutParams);
                    final SingleSelectFilter singleSelectFilter = this.this$0;
                    uDSRadioButton.setOnClickListener(new View.OnClickListener() { // from class: com.expedia.bookings.androidcommon.filters.widget.SingleSelectFilter$viewModel$2$1$1$1
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            Intrinsics.m123813h(view, "null cannot be cast to non-null type com.expedia.android.design.component.UDSRadioButton");
                            FilterAnalytics analytics = !((UDSRadioButton) view).isSelected() ? option.getAnalytics() : option.getDeselectAnalytics();
                            if (analytics != null) {
                                singleSelectFilter.getViewModel().getAnalyticsSubject().onNext(analytics);
                            }
                        }
                    });
                    radioGroup.addView(uDSRadioButton);
                }
                this.this$0.setExpandoPeek(singleSelectFilterViewModel.getOptions().getContentDescLabel());
                RadioGroup radioGroup2 = this.this$0.radioGroup;
                final SingleSelectFilter singleSelectFilter2 = this.this$0;
                radioGroup2.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: com.expedia.bookings.androidcommon.filters.widget.SingleSelectFilter$viewModel$2$2
                    @Override // android.widget.RadioGroup.OnCheckedChangeListener
                    public final void onCheckedChanged(RadioGroup radioGroup3, int i14) {
                        Object obj;
                        UDSRadioButton uDSRadioButton2 = (UDSRadioButton) radioGroup3.findViewById(radioGroup3.getCheckedRadioButtonId());
                        Iterator<T> it = singleSelectFilter2.getViewModel().getOptions().getFilterOptions().iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            Object next = it.next();
                            if (Intrinsics.m123810e(((Option) next).getValue(), uDSRadioButton2 != null ? uDSRadioButton2.getTag() : null)) {
                                obj = next;
                                break;
                            }
                        }
                        Option option2 = (Option) obj;
                        if (option2 != null) {
                            singleSelectFilter2.getViewModel().getCurrentSelect().onNext(new Pair<>(option2, Boolean.TRUE));
                        }
                        Option option3 = singleSelectFilter2.lastSelectedOption;
                        if (option3 != null) {
                            singleSelectFilter2.getViewModel().getCurrentSelect().onNext(new Pair<>(option3, Boolean.FALSE));
                        }
                        singleSelectFilter2.lastSelectedOption = option2;
                    }
                });
                C78332b<Optional<? extends FilterAnalytics>> clearFilter = singleSelectFilterViewModel.getClearFilter();
                final SingleSelectFilter singleSelectFilter3 = this.this$0;
                InterfaceC83962c interfaceC83962cSubscribe = clearFilter.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.androidcommon.filters.widget.SingleSelectFilter$viewModel$2$3
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Optional<? extends FilterAnalytics> optional) {
                        T next;
                        Iterator<T> it = singleSelectFilter3.getViewModel().getOptions().getFilterOptions().iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                next = (T) null;
                                break;
                            } else {
                                next = it.next();
                                if (((Option) next).getDefault()) {
                                    break;
                                }
                            }
                        }
                        Option option2 = next;
                        if (option2 == null) {
                            singleSelectFilter3.radioGroup.clearCheck();
                        } else {
                            singleSelectFilter3.radioGroup.check(((RadioButton) singleSelectFilter3.radioGroup.findViewWithTag(option2.getValue())).getId());
                        }
                    }
                });
                Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
                DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, this.this$0.compositeDisposable);
                C78332b<FilterState> otherFilterStateChange = singleSelectFilterViewModel.getOtherFilterStateChange();
                final SingleSelectFilter singleSelectFilter4 = this.this$0;
                AbstractC80849q<FilterState> abstractC80849qFilter = otherFilterStateChange.filter(new InterfaceC88527q() { // from class: com.expedia.bookings.androidcommon.filters.widget.SingleSelectFilter$viewModel$2$4
                    @Override // zs3.InterfaceC88527q
                    public final boolean test(FilterState filterState) {
                        return !filterState.getSectionsPassedThrough().contains(Integer.valueOf(singleSelectFilter4.getViewModel().getSectionId()));
                    }
                });
                final SingleSelectFilter singleSelectFilter5 = this.this$0;
                InterfaceC83962c interfaceC83962cSubscribe2 = abstractC80849qFilter.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.androidcommon.filters.widget.SingleSelectFilter$viewModel$2$5
                    @Override // zs3.InterfaceC88517g
                    public final void accept(FilterState filterState) {
                        SingleSelectFilter singleSelectFilter6 = singleSelectFilter5;
                        Intrinsics.m123812g(filterState);
                        singleSelectFilter6.updateSelections(filterState);
                    }
                });
                Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe2, "subscribe(...)");
                DisposableExtensionsKt.addTo(interfaceC83962cSubscribe2, this.this$0.compositeDisposable);
                C78332b<Unit> setSelections = singleSelectFilterViewModel.getSetSelections();
                final SingleSelectFilter singleSelectFilter6 = this.this$0;
                InterfaceC83962c interfaceC83962cSubscribe3 = setSelections.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.androidcommon.filters.widget.SingleSelectFilter$viewModel$2$6
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Unit unit) {
                        singleSelectFilter6.setSelections();
                    }
                });
                Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe3, "subscribe(...)");
                DisposableExtensionsKt.addTo(interfaceC83962cSubscribe3, this.this$0.compositeDisposable);
            }
        };
    }

    private final void checkDefaultOption() {
        Object next;
        Iterator<T> it = getViewModel().getOptions().getFilterOptions().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((Option) next).getDefault()) {
                    break;
                }
            }
        }
        Option option = (Option) next;
        if (option != null) {
            ((RadioButton) this.radioGroup.findViewWithTag(option.getValue())).setChecked(true);
        } else {
            this.radioGroup.clearCheck();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setExpandoPeek(String contentDescLabel) {
        Integer collapsedItemCount;
        RadioGroup radioGroup = (RadioGroup) findViewById(C10001R.id.radio_group);
        UDSExpandoPeek uDSExpandoPeek = (UDSExpandoPeek) findViewById(C10001R.id.single_select_expando_peek);
        if (radioGroup.getChildCount() > 0 && (collapsedItemCount = getViewModel().getOptions().getCollapsedItemCount()) != null) {
            uDSExpandoPeek.setUpdatedCollapsedHeight(collapsedItemCount.intValue() * (uDSExpandoPeek.getMeasuredContentHeight() / radioGroup.getChildCount()));
        }
        uDSExpandoPeek.setContentDescription(uDSExpandoPeek.getExpandedText() + contentDescLabel, uDSExpandoPeek.getCollapsedText() + contentDescLabel);
        uDSExpandoPeek.setupTextSwitcherA11y();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setSelections() {
        Object next;
        Iterator<T> it = getViewModel().getOptions().getFilterOptions().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((Option) next).isChecked()) {
                    break;
                }
            }
        }
        Option option = (Option) next;
        if (option != null) {
            ((RadioButton) ((RadioGroup) findViewById(C10001R.id.radio_group)).findViewWithTag(option.getValue())).toggle();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateSelections(FilterState updatedOption) {
        RadioButton radioButton = (RadioButton) ((RadioGroup) findViewById(C10001R.id.radio_group)).findViewWithTag(updatedOption.getFilter().getValue());
        if (radioButton != null) {
            boolean zIsChecked = radioButton.isChecked();
            boolean state = updatedOption.getState();
            if (state != zIsChecked) {
                if (state) {
                    radioButton.setChecked(true);
                } else {
                    checkDefaultOption();
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewModel().dispose();
        this.compositeDisposable.dispose();
    }

    public void setViewModel(@NotNull SingleSelectFilterViewModel singleSelectFilterViewModel) {
        Intrinsics.checkNotNullParameter(singleSelectFilterViewModel, "<set-?>");
        this.viewModel.setValue(this, $$delegatedProperties[0], singleSelectFilterViewModel);
    }

    @Override // com.expedia.bookings.androidcommon.filters.widget.FilterSection
    @NotNull
    public SingleSelectFilterViewModel getViewModel() {
        return (SingleSelectFilterViewModel) this.viewModel.getValue(this, $$delegatedProperties[0]);
    }
}
