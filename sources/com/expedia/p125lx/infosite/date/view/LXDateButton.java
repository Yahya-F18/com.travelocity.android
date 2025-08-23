package com.expedia.p125lx.infosite.date.view;

import android.content.Context;
import android.text.style.TextAppearanceSpan;
import android.util.AttributeSet;
import android.view.View;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.utils.stringFetcher.SpannableStringBuilderProvider;
import com.expedia.p125lx.C16007R;
import com.expedia.p125lx.infosite.date.viewmodel.LXDateButtonViewModel;
import com.expedia.util.NotNullObservableProperty;
import com.expediagroup.egds.tokens.C18515R;
import com.p063eg.android.p064ui.components.TextView;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;
import p005a3.C0149a;
import vt3.C78332b;
import zs3.InterfaceC88517g;

/* compiled from: LXDateButton.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J\u000e\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014R+\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/lx/infosite/date/view/LXDateButton;", "Lcom/eg/android/ui/components/TextView;", "context", "Landroid/content/Context;", "attributeSet", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "<set-?>", "Lcom/expedia/lx/infosite/date/viewmodel/LXDateButtonViewModel;", "viewModel", "getViewModel", "()Lcom/expedia/lx/infosite/date/viewmodel/LXDateButtonViewModel;", "setViewModel", "(Lcom/expedia/lx/infosite/date/viewmodel/LXDateButtonViewModel;)V", "viewModel$delegate", "Lkotlin/properties/ReadWriteProperty;", "setButtonText", "", "isButtonSelected", "", "setButtonSelected", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class LXDateButton extends TextView {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123844h(new MutablePropertyReference1Impl(LXDateButton.class, "viewModel", "getViewModel()Lcom/expedia/lx/infosite/date/viewmodel/LXDateButtonViewModel;", 0))};
    public static final int $stable = 8;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty viewModel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LXDateButton(@NotNull final Context context, @NotNull AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributeSet, "attributeSet");
        this.viewModel = new NotNullObservableProperty<LXDateButtonViewModel>() { // from class: com.expedia.lx.infosite.date.view.LXDateButton$special$$inlined$notNullAndObservable$1
            @Override // com.expedia.util.NotNullObservableProperty
            public void afterChange(LXDateButtonViewModel newValue) {
                Intrinsics.checkNotNullParameter(newValue, "newValue");
                final LXDateButtonViewModel lXDateButtonViewModel = newValue;
                C78332b<Pair<LocalDate, Boolean>> dateInfoStream = lXDateButtonViewModel.getDateInfoStream();
                final LXDateButton lXDateButton = this.this$0;
                final Context context2 = context;
                dateInfoStream.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.infosite.date.view.LXDateButton$viewModel$2$1
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Pair<LocalDate, Boolean> pair) {
                        LocalDate localDateM122967a = pair.m122967a();
                        boolean zBooleanValue = pair.m122968b().booleanValue();
                        lXDateButtonViewModel.setDate(localDateM122967a);
                        lXDateButton.setButtonText(false);
                        if (!zBooleanValue) {
                            lXDateButton.setEnabled(false);
                            lXDateButton.setBackgroundColor(C0149a.getColor(context2, C16007R.color.lx_date_disabled_background_color));
                            lXDateButton.setTextColor(C0149a.getColor(context2, C16007R.color.lx_dates_disabled_text_color));
                        }
                        LXDateButton lXDateButton2 = lXDateButton;
                        final LXDateButtonViewModel lXDateButtonViewModel2 = lXDateButtonViewModel;
                        lXDateButton2.setOnClickListener(new View.OnClickListener() { // from class: com.expedia.lx.infosite.date.view.LXDateButton$viewModel$2$1.1
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                lXDateButtonViewModel2.getSelectedDateStream().onNext(lXDateButtonViewModel2.getDate());
                            }
                        });
                    }
                });
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setButtonText(boolean isButtonSelected) {
        if (isEnabled()) {
            setTextColor(C0149a.getColor(getContext(), isButtonSelected ? C18515R.color.button_toggle__default_selected__text_color : C18515R.color.button_toggle__default__text_color));
        }
        TextAppearanceSpan textAppearanceSpan = new TextAppearanceSpan(getContext(), C16007R.style.LXOfferDayTextView);
        TextAppearanceSpan textAppearanceSpan2 = new TextAppearanceSpan(getContext(), C16007R.style.LXOfferDateTextView);
        SpannableStringBuilderProvider spannableStringBuilderProvider = new SpannableStringBuilderProvider();
        String asShortText = getViewModel().getDate().dayOfWeek().getAsShortText();
        Intrinsics.checkNotNullExpressionValue(asShortText, "getAsShortText(...)");
        spannableStringBuilderProvider.append(asShortText, textAppearanceSpan);
        spannableStringBuilderProvider.append("\n");
        String asText = getViewModel().getDate().dayOfMonth().getAsText();
        Intrinsics.checkNotNullExpressionValue(asText, "getAsText(...)");
        spannableStringBuilderProvider.append(asText, textAppearanceSpan2);
        spannableStringBuilderProvider.append("\n");
        String str = "";
        String asShortText2 = isButtonSelected ? getViewModel().getDate().monthOfYear().getAsShortText() : "";
        Intrinsics.m123812g(asShortText2);
        spannableStringBuilderProvider.append(asShortText2, textAppearanceSpan);
        String asText2 = getViewModel().getDate().dayOfWeek().getAsText();
        String asText3 = getViewModel().getDate().dayOfMonth().getAsText();
        if (isButtonSelected) {
            str = getViewModel().getDate().monthOfYear().getAsText() + " ";
        }
        String string = getContext().getString(C10001R.string.accessibility_cont_desc_role_button);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        setText(spannableStringBuilderProvider.build());
        setContentDescription(asText2 + " " + asText3 + " " + str + string);
    }

    @NotNull
    public final LXDateButtonViewModel getViewModel() {
        return (LXDateButtonViewModel) this.viewModel.getValue(this, $$delegatedProperties[0]);
    }

    public final void setButtonSelected(boolean isButtonSelected) {
        setSelected(isButtonSelected);
        setButtonText(isButtonSelected);
    }

    public final void setViewModel(@NotNull LXDateButtonViewModel lXDateButtonViewModel) {
        Intrinsics.checkNotNullParameter(lXDateButtonViewModel, "<set-?>");
        this.viewModel.setValue(this, $$delegatedProperties[0], lXDateButtonViewModel);
    }
}
