package com.expedia.bookings.androidcommon.filters.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.filters.viewmodel.FilterAnalytics;
import com.expedia.bookings.androidcommon.filters.viewmodel.SelectedSuggestion;
import com.expedia.bookings.androidcommon.filters.viewmodel.TextInputFilterViewModel;
import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.util.NotNullObservableProperty;
import com.expedia.util.Optional;
import com.expediagroup.egds.tokens.C18515R;
import com.p063eg.android.p064ui.components.C8877R;
import com.p063eg.android.p064ui.components.input.UDSFormField;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import zs3.InterfaceC88517g;

/* compiled from: TextInputFilter.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0019\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0014¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R+\u0010\u001c\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\t8V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/filters/widget/TextInputFilter;", "Landroid/widget/LinearLayout;", "Lcom/expedia/bookings/androidcommon/filters/widget/FilterSection;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/TextInputFilterViewModel;", "vm", "Lcom/eg/android/ui/components/input/UDSFormField;", "textInput", "", "handleClick", "(Lcom/expedia/bookings/androidcommon/filters/viewmodel/TextInputFilterViewModel;Lcom/eg/android/ui/components/input/UDSFormField;)V", "onDetachedFromWindow", "()V", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "<set-?>", "viewModel$delegate", "Lkotlin/properties/ReadWriteProperty;", "getViewModel", "()Lcom/expedia/bookings/androidcommon/filters/viewmodel/TextInputFilterViewModel;", "setViewModel", "(Lcom/expedia/bookings/androidcommon/filters/viewmodel/TextInputFilterViewModel;)V", "viewModel", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class TextInputFilter extends LinearLayout implements FilterSection {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123844h(new MutablePropertyReference1Impl(TextInputFilter.class, "viewModel", "getViewModel()Lcom/expedia/bookings/androidcommon/filters/viewmodel/TextInputFilterViewModel;", 0))};
    public static final int $stable = 8;

    @NotNull
    private final C83961b compositeDisposable;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty viewModel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextInputFilter(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        View.inflate(context, C10001R.layout.text_input_filter_section, this);
        this.compositeDisposable = new C83961b();
        this.viewModel = new NotNullObservableProperty<TextInputFilterViewModel>() { // from class: com.expedia.bookings.androidcommon.filters.widget.TextInputFilter$special$$inlined$notNullAndObservable$1
            @Override // com.expedia.util.NotNullObservableProperty
            public void afterChange(TextInputFilterViewModel newValue) {
                Intrinsics.checkNotNullParameter(newValue, "newValue");
                final TextInputFilterViewModel textInputFilterViewModel = newValue;
                final UDSFormField uDSFormField = (UDSFormField) this.this$0.findViewById(C10001R.id.text_input);
                uDSFormField.setLabel(textInputFilterViewModel.getOptions().getPlaceholder());
                final TextInputFilter textInputFilter = this.this$0;
                uDSFormField.addTextWatcher(new TextWatcher() { // from class: com.expedia.bookings.androidcommon.filters.widget.TextInputFilter$viewModel$2$1
                    @Override // android.text.TextWatcher
                    public void afterTextChanged(Editable editable) {
                        Intrinsics.checkNotNullParameter(editable, "editable");
                    }

                    @Override // android.text.TextWatcher
                    public void beforeTextChanged(CharSequence charSequence, int i14, int i15, int i24) {
                        Intrinsics.checkNotNullParameter(charSequence, "charSequence");
                    }

                    @Override // android.text.TextWatcher
                    public void onTextChanged(CharSequence charSequence, int i14, int i15, int i24) {
                        Intrinsics.checkNotNullParameter(charSequence, "charSequence");
                        textInputFilter.getViewModel().getCurrentText().onNext(charSequence.toString());
                        if (StringsKt.m130339n0(charSequence)) {
                            uDSFormField.setRightDrawable((Drawable) null);
                            uDSFormField.setRightImageClickListener(null);
                        } else {
                            uDSFormField.setRightDrawable(C18515R.drawable.icon__close);
                            ((ImageView) uDSFormField.findViewById(C8877R.id.udsFormFieldRightDrawable)).setContentDescription(textInputFilter.getResources().getString(C10001R.string.sort_and_filter_clear));
                            final UDSFormField uDSFormField2 = uDSFormField;
                            uDSFormField2.setRightImageClickListener(new View.OnClickListener() { // from class: com.expedia.bookings.androidcommon.filters.widget.TextInputFilter$viewModel$2$1$onTextChanged$1
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    uDSFormField2.setText("");
                                }
                            });
                        }
                    }
                });
                final TextInputFilter textInputFilter2 = this.this$0;
                uDSFormField.setOnClickListener(new View.OnClickListener() { // from class: com.expedia.bookings.androidcommon.filters.widget.TextInputFilter$viewModel$2$2
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        TextInputFilter textInputFilter3 = textInputFilter2;
                        TextInputFilterViewModel textInputFilterViewModel2 = textInputFilterViewModel;
                        UDSFormField uDSFormField2 = uDSFormField;
                        Intrinsics.m123812g(uDSFormField2);
                        textInputFilter3.handleClick(textInputFilterViewModel2, uDSFormField2);
                    }
                });
                InterfaceC83962c interfaceC83962cSubscribe = textInputFilterViewModel.getSearchSuggestion().subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.androidcommon.filters.widget.TextInputFilter$viewModel$2$3
                    @Override // zs3.InterfaceC88517g
                    public final void accept(SelectedSuggestion selectedSuggestion) {
                        if (Intrinsics.m123810e(selectedSuggestion.getFilterOptions(), textInputFilterViewModel.getOptions())) {
                            uDSFormField.setText(selectedSuggestion.getValue());
                            textInputFilterViewModel.trackSuggestionInteraction(selectedSuggestion.getValue());
                        }
                    }
                });
                Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
                DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, this.this$0.compositeDisposable);
                C78332b<Unit> setSelections = textInputFilterViewModel.getSetSelections();
                final TextInputFilter textInputFilter3 = this.this$0;
                InterfaceC83962c interfaceC83962cSubscribe2 = setSelections.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.androidcommon.filters.widget.TextInputFilter$viewModel$2$4
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Unit unit) {
                        uDSFormField.setText(textInputFilter3.getViewModel().getOptions().getValue());
                    }
                });
                Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe2, "subscribe(...)");
                DisposableExtensionsKt.addTo(interfaceC83962cSubscribe2, this.this$0.compositeDisposable);
                InterfaceC83962c interfaceC83962cSubscribe3 = textInputFilterViewModel.getClearFilter().subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.androidcommon.filters.widget.TextInputFilter$viewModel$2$5
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Optional<? extends FilterAnalytics> optional) {
                        uDSFormField.setText("");
                    }
                });
                Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe3, "subscribe(...)");
                DisposableExtensionsKt.addTo(interfaceC83962cSubscribe3, this.this$0.compositeDisposable);
                uDSFormField.setText(textInputFilterViewModel.getOptions().getValue());
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleClick(TextInputFilterViewModel vm4, UDSFormField textInput) {
        if (vm4.getOptions().getAction() != null) {
            textInput.setFocusable(false);
            textInput.isFieldEditable(false);
            vm4.getFilterFieldClick().onNext(vm4.getOptions());
        } else {
            textInput.isFieldEditable(true);
            Object systemService = getContext().getSystemService("input_method");
            Intrinsics.m123813h(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            ((InputMethodManager) systemService).showSoftInput(textInput, 1);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewModel().dispose();
        this.compositeDisposable.dispose();
    }

    public void setViewModel(@NotNull TextInputFilterViewModel textInputFilterViewModel) {
        Intrinsics.checkNotNullParameter(textInputFilterViewModel, "<set-?>");
        this.viewModel.setValue(this, $$delegatedProperties[0], textInputFilterViewModel);
    }

    @Override // com.expedia.bookings.androidcommon.filters.widget.FilterSection
    @NotNull
    public TextInputFilterViewModel getViewModel() {
        return (TextInputFilterViewModel) this.viewModel.getValue(this, $$delegatedProperties[0]);
    }
}
