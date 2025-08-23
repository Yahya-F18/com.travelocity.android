package com.expedia.bookings.androidcommon.filters.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.android.design.extensions.TextViewExtensionsKt;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.filters.viewmodel.MultiSelectFilterViewModel;
import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expedia.bookings.utils.theme.AppThemeKt;
import com.expedia.util.NotNullObservableProperty;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadOnlyProperty;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import vt3.C78332b;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import zs3.InterfaceC88517g;

/* compiled from: MultiSelectFilter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0019\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u001b\u0010\u0014\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R+\u0010\u001d\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00158V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/filters/widget/MultiSelectFilter;", "Landroid/widget/LinearLayout;", "Lcom/expedia/bookings/androidcommon/filters/widget/FilterSection;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "onDetachedFromWindow", "()V", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "Landroidx/compose/ui/platform/ComposeView;", "expandoContainer$delegate", "Lkotlin/properties/ReadOnlyProperty;", "getExpandoContainer", "()Landroidx/compose/ui/platform/ComposeView;", "expandoContainer", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/MultiSelectFilterViewModel;", "<set-?>", "viewModel$delegate", "Lkotlin/properties/ReadWriteProperty;", "getViewModel", "()Lcom/expedia/bookings/androidcommon/filters/viewmodel/MultiSelectFilterViewModel;", "setViewModel", "(Lcom/expedia/bookings/androidcommon/filters/viewmodel/MultiSelectFilterViewModel;)V", "viewModel", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class MultiSelectFilter extends LinearLayout implements FilterSection {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(MultiSelectFilter.class, "expandoContainer", "getExpandoContainer()Landroidx/compose/ui/platform/ComposeView;", 0)), Reflection.m123844h(new MutablePropertyReference1Impl(MultiSelectFilter.class, "viewModel", "getViewModel()Lcom/expedia/bookings/androidcommon/filters/viewmodel/MultiSelectFilterViewModel;", 0))};
    public static final int $stable = 8;

    @NotNull
    private final C83961b compositeDisposable;

    /* renamed from: expandoContainer$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty expandoContainer;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty viewModel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiSelectFilter(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.compositeDisposable = new C83961b();
        this.expandoContainer = KotterKnifeKt.bindView(this, C10001R.id.multi_select_expando_peek);
        View.inflate(context, C10001R.layout.multi_select_filter_section, this);
        this.viewModel = new NotNullObservableProperty<MultiSelectFilterViewModel>() { // from class: com.expedia.bookings.androidcommon.filters.widget.MultiSelectFilter$special$$inlined$notNullAndObservable$1
            @Override // com.expedia.util.NotNullObservableProperty
            public void afterChange(MultiSelectFilterViewModel newValue) {
                Intrinsics.checkNotNullParameter(newValue, "newValue");
                final MultiSelectFilterViewModel multiSelectFilterViewModel = newValue;
                View viewFindViewById = this.this$0.findViewById(C10001R.id.multi_select_checkbox_group_title);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                TextViewExtensionsKt.setTextAndVisibility((TextView) viewFindViewById, multiSelectFilterViewModel.getOptions().getTitle());
                View viewFindViewById2 = this.this$0.findViewById(C10001R.id.multi_select_checkbox_group_right_title);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
                TextViewExtensionsKt.setTextAndVisibility((TextView) viewFindViewById2, multiSelectFilterViewModel.getOptions().getRightTitle());
                C78332b<Unit> setSelections = multiSelectFilterViewModel.getSetSelections();
                final MultiSelectFilter multiSelectFilter = this.this$0;
                InterfaceC83962c interfaceC83962cSubscribe = setSelections.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.androidcommon.filters.widget.MultiSelectFilter$viewModel$2$1
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Unit unit) {
                        ComposeView expandoContainer = multiSelectFilter.getExpandoContainer();
                        final MultiSelectFilterViewModel multiSelectFilterViewModel2 = multiSelectFilterViewModel;
                        expandoContainer.setContent(C76975c.m241306c(1291323097, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.androidcommon.filters.widget.MultiSelectFilter$viewModel$2$1.1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                                invoke(interfaceC3048a, num.intValue());
                                return Unit.f159932a;
                            }

                            public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                                    interfaceC3048a.mo12256p();
                                    return;
                                }
                                if (C3049b.m12463J()) {
                                    C3049b.m12472S(1291323097, i14, -1, "com.expedia.bookings.androidcommon.filters.widget.MultiSelectFilter.viewModel$delegate.<anonymous>.<anonymous>.<anonymous> (MultiSelectFilter.kt:34)");
                                }
                                final MultiSelectFilterViewModel multiSelectFilterViewModel3 = multiSelectFilterViewModel2;
                                AppThemeKt.AppTheme(C76975c.m241308e(1785051396, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.androidcommon.filters.widget.MultiSelectFilter.viewModel.2.1.1.1
                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) {
                                        invoke(interfaceC3048a2, num.intValue());
                                        return Unit.f159932a;
                                    }

                                    public final void invoke(InterfaceC3048a interfaceC3048a2, int i15) {
                                        if ((i15 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                                            interfaceC3048a2.mo12256p();
                                            return;
                                        }
                                        if (C3049b.m12463J()) {
                                            C3049b.m12472S(1785051396, i15, -1, "com.expedia.bookings.androidcommon.filters.widget.MultiSelectFilter.viewModel$delegate.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MultiSelectFilter.kt:35)");
                                        }
                                        ExpandoWithCheckboxGroupKt.ExpandoWithCheckboxes(multiSelectFilterViewModel3, interfaceC3048a2, 0);
                                        if (C3049b.m12463J()) {
                                            C3049b.m12471R();
                                        }
                                    }
                                }, interfaceC3048a, 54), interfaceC3048a, 6);
                                if (C3049b.m12463J()) {
                                    C3049b.m12471R();
                                }
                            }
                        }));
                    }
                });
                Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
                DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, this.this$0.compositeDisposable);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ComposeView getExpandoContainer() {
        return (ComposeView) this.expandoContainer.getValue(this, $$delegatedProperties[0]);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        this.compositeDisposable.dispose();
        getViewModel().dispose();
        super.onDetachedFromWindow();
    }

    public void setViewModel(@NotNull MultiSelectFilterViewModel multiSelectFilterViewModel) {
        Intrinsics.checkNotNullParameter(multiSelectFilterViewModel, "<set-?>");
        this.viewModel.setValue(this, $$delegatedProperties[1], multiSelectFilterViewModel);
    }

    @Override // com.expedia.bookings.androidcommon.filters.widget.FilterSection
    @NotNull
    public MultiSelectFilterViewModel getViewModel() {
        return (MultiSelectFilterViewModel) this.viewModel.getValue(this, $$delegatedProperties[1]);
    }
}
