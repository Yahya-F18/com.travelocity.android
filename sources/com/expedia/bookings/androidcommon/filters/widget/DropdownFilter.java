package com.expedia.bookings.androidcommon.filters.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.expedia.android.design.extensions.TextViewExtensionsKt;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.filters.viewmodel.DropdownFilterViewModel;
import com.expedia.bookings.androidcommon.filters.viewmodel.FilterAnalytics;
import com.expedia.bookings.androidcommon.filters.viewmodel.Option;
import com.expedia.bookings.androidcommon.filters.viewmodel.OptionState;
import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.util.NotNullObservableProperty;
import com.expedia.util.Optional;
import com.p063eg.android.p064ui.components.input.UDSSelect;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import zs3.InterfaceC88517g;

/* compiled from: DropdownFilter.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0019\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR+\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f8V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/filters/widget/DropdownFilter;", "Landroid/widget/LinearLayout;", "Lcom/expedia/bookings/androidcommon/filters/widget/FilterSection;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "onDetachedFromWindow", "()V", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/DropdownFilterViewModel;", "<set-?>", "viewModel$delegate", "Lkotlin/properties/ReadWriteProperty;", "getViewModel", "()Lcom/expedia/bookings/androidcommon/filters/viewmodel/DropdownFilterViewModel;", "setViewModel", "(Lcom/expedia/bookings/androidcommon/filters/viewmodel/DropdownFilterViewModel;)V", "viewModel", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class DropdownFilter extends LinearLayout implements FilterSection {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123844h(new MutablePropertyReference1Impl(DropdownFilter.class, "viewModel", "getViewModel()Lcom/expedia/bookings/androidcommon/filters/viewmodel/DropdownFilterViewModel;", 0))};
    public static final int $stable = 8;

    @NotNull
    private final C83961b compositeDisposable;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty viewModel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DropdownFilter(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        View.inflate(context, C10001R.layout.dropdown_filter_section, this);
        this.compositeDisposable = new C83961b();
        this.viewModel = new NotNullObservableProperty<DropdownFilterViewModel>() { // from class: com.expedia.bookings.androidcommon.filters.widget.DropdownFilter$special$$inlined$notNullAndObservable$1
            /* JADX WARN: Type inference failed for: r6v9, types: [T, java.lang.String] */
            @Override // com.expedia.util.NotNullObservableProperty
            public void afterChange(DropdownFilterViewModel newValue) {
                Intrinsics.checkNotNullParameter(newValue, "newValue");
                DropdownFilterViewModel dropdownFilterViewModel = newValue;
                View viewFindViewById = this.this$0.findViewById(C10001R.id.dropdown);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                final UDSSelect uDSSelect = (UDSSelect) viewFindViewById;
                ArrayList arrayList = new ArrayList();
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                booleanRef.f160321d = true;
                View viewFindViewById2 = this.this$0.findViewById(C10001R.id.dropdown_title);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
                TextViewExtensionsKt.setTextAndVisibility((TextView) viewFindViewById2, dropdownFilterViewModel.getOptions().getTitle());
                C78332b<Optional<? extends FilterAnalytics>> clearFilter = dropdownFilterViewModel.getClearFilter();
                final DropdownFilter dropdownFilter = this.this$0;
                InterfaceC83962c interfaceC83962cSubscribe = clearFilter.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.androidcommon.filters.widget.DropdownFilter$viewModel$2$1
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Optional<? extends FilterAnalytics> optional) {
                        T next;
                        Iterator<T> it = dropdownFilter.getViewModel().getOptions().getFilterOptions().iterator();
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
                        Option option = next;
                        if (option != null) {
                            Ref.BooleanRef booleanRef2 = booleanRef;
                            UDSSelect uDSSelect2 = uDSSelect;
                            booleanRef2.f160321d = false;
                            uDSSelect2.m35553h(option.getLabel());
                        }
                    }
                });
                Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
                DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, this.this$0.compositeDisposable);
                final DropdownFilter dropdownFilter2 = this.this$0;
                uDSSelect.setValueChangeListener(new UDSSelect.InterfaceC8895a() { // from class: com.expedia.bookings.androidcommon.filters.widget.DropdownFilter$viewModel$2$2
                    @Override // com.p063eg.android.p064ui.components.input.UDSSelect.InterfaceC8895a
                    public void onValueChange(UDSSelect.Option option) {
                        Object next;
                        Intrinsics.checkNotNullParameter(option, "option");
                        Iterator<T> it = dropdownFilter2.getViewModel().getOptions().getFilterOptions().iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                next = null;
                                break;
                            } else {
                                next = it.next();
                                if (Intrinsics.m123810e(((Option) next).getLabel(), option.getLabel())) {
                                    break;
                                }
                            }
                        }
                        Option option2 = (Option) next;
                        if (option2 != null) {
                            DropdownFilter dropdownFilter3 = dropdownFilter2;
                            Ref.BooleanRef booleanRef2 = booleanRef;
                            dropdownFilter3.getViewModel().getCurrentSelect().onNext(new OptionState(option2, booleanRef2.f160321d));
                            booleanRef2.f160321d = true;
                        }
                    }
                });
                for (Option option : dropdownFilterViewModel.getOptions().getFilterOptions()) {
                    arrayList.add(new UDSSelect.Option(option.getLabel(), option.getLabel()));
                    if (option.isChecked()) {
                        objectRef.f160328d = option.getLabel();
                    }
                }
                UDSSelect.m35551j(uDSSelect, arrayList, 0, 2, null);
                InterfaceC83962c interfaceC83962cSubscribe2 = dropdownFilterViewModel.getSetSelections().subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.androidcommon.filters.widget.DropdownFilter$viewModel$2$4
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Unit unit) {
                        String str = objectRef.f160328d;
                        if (str != null) {
                            Ref.BooleanRef booleanRef2 = booleanRef;
                            UDSSelect uDSSelect2 = uDSSelect;
                            booleanRef2.f160321d = false;
                            uDSSelect2.m35553h(str);
                        }
                    }
                });
                Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe2, "subscribe(...)");
                DisposableExtensionsKt.addTo(interfaceC83962cSubscribe2, this.this$0.compositeDisposable);
            }
        };
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewModel().dispose();
        this.compositeDisposable.dispose();
    }

    public void setViewModel(@NotNull DropdownFilterViewModel dropdownFilterViewModel) {
        Intrinsics.checkNotNullParameter(dropdownFilterViewModel, "<set-?>");
        this.viewModel.setValue(this, $$delegatedProperties[0], dropdownFilterViewModel);
    }

    @Override // com.expedia.bookings.androidcommon.filters.widget.FilterSection
    @NotNull
    public DropdownFilterViewModel getViewModel() {
        return (DropdownFilterViewModel) this.viewModel.getValue(this, $$delegatedProperties[0]);
    }
}
