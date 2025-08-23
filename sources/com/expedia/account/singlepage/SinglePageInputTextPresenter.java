package com.expedia.account.singlepage;

import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.View;
import com.expedia.account.C9510R;
import com.expedia.account.input.BaseInputTextPresenter;
import com.expedia.account.input.InputValidator;
import com.expedia.account.util.StatusObservableWrapper;
import com.expedia.account.util.Utils;
import com.p063eg.android.p064ui.components.input.UDSFormField;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SinglePageInputTextPresenter.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0017\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000bJ\b\u0010\u000e\u001a\u00020\tH\u0014J\b\u0010\u000f\u001a\u00020\tH\u0014J\b\u0010\u0010\u001a\u00020\tH\u0014J\b\u0010\u0011\u001a\u00020\tH\u0014J\u0012\u0010\u0012\u001a\u00020\t2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016J\u000e\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u0017J\u0006\u0010\u0018\u001a\u00020\t¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/account/singlepage/SinglePageInputTextPresenter;", "Lcom/expedia/account/input/BaseInputTextPresenter;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "brandIt", "", "brand", "", "setHintText", "hint", "showError", "showGood", "showWaiting", "showProgress", "setOnClickListener", "l", "Landroid/view/View$OnClickListener;", "isPasswordVisibilityToggleEnabled", "enabled", "", "doneCheck", "AccountLib_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public class SinglePageInputTextPresenter extends BaseInputTextPresenter {
    public static final int $stable = 0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SinglePageInputTextPresenter(@NotNull Context context, @NotNull AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        View.inflate(context, C9510R.layout.acct__widget_singlepage_text_input, this);
        UDSFormField uDSFormField = (UDSFormField) findViewById(C9510R.id.single_page_text_field);
        this.editText = uDSFormField;
        String str = this.hintText;
        uDSFormField.setLabel(str == null ? "" : str);
        this.editText.setInputType(this.inputType);
        this.editText.setIMEOptions(this.imeOptions);
        this.editText.addTextWatcher(new TextWatcher() { // from class: com.expedia.account.singlepage.SinglePageInputTextPresenter.1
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
                if (((BaseInputTextPresenter) SinglePageInputTextPresenter.this).mValidator != null) {
                    SinglePageInputTextPresenter singlePageInputTextPresenter = SinglePageInputTextPresenter.this;
                    singlePageInputTextPresenter.showInternal(((BaseInputTextPresenter) singlePageInputTextPresenter).mValidator.onNewText(charSequence.toString()));
                }
            }
        });
        this.editText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.expedia.account.singlepage.k
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z14) {
                SinglePageInputTextPresenter._init_$lambda$0(this.f46656d, view, z14);
            }
        });
        this.editText.setOnClickListener(new View.OnClickListener() { // from class: com.expedia.account.singlepage.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SinglePageInputTextPresenter._init_$lambda$1(this.f46657d, view);
            }
        });
        createAndAddTransitions();
        this.mStatusObservable = new StatusObservableWrapper(new StatusObservableWrapper.StatusEmitter() { // from class: com.expedia.account.singlepage.m
            @Override // com.expedia.account.util.StatusObservableWrapper.StatusEmitter
            public final boolean isGood() {
                return this.f46658a.isGood();
            }
        });
        show(BaseInputTextPresenter.STATE_WAITING);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$0(SinglePageInputTextPresenter singlePageInputTextPresenter, View view, boolean z14) {
        InputValidator inputValidator = singlePageInputTextPresenter.mValidator;
        if (inputValidator != null) {
            singlePageInputTextPresenter.showInternal(inputValidator.onFocusChanged(String.valueOf(singlePageInputTextPresenter.editText.getText()), z14));
        }
        if (z14) {
            Utils.showKeyboard(view, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$1(SinglePageInputTextPresenter singlePageInputTextPresenter, View view) {
        singlePageInputTextPresenter.editText.requestFocus();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void doneCheck$lambda$3(SinglePageInputTextPresenter singlePageInputTextPresenter) {
        singlePageInputTextPresenter.editText.clearFocus();
    }

    public final void brandIt(@NotNull String brand) {
        Intrinsics.checkNotNullParameter(brand, "brand");
        Utils.brandHint(this.editText, brand);
    }

    public final void doneCheck() {
        InputValidator inputValidator = this.mValidator;
        if (inputValidator != null) {
            showInternal(inputValidator.onFocusChanged(String.valueOf(this.editText.getText()), false));
        }
        postDelayed(new Runnable() { // from class: com.expedia.account.singlepage.n
            @Override // java.lang.Runnable
            public final void run() {
                SinglePageInputTextPresenter.doneCheck$lambda$3(this.f46659d);
            }
        }, 50L);
    }

    public final void isPasswordVisibilityToggleEnabled(boolean enabled) {
        this.editText.setPasswordVisibilityToggleEnabled(enabled);
    }

    public final void setHintText(@NotNull String hint) {
        Intrinsics.checkNotNullParameter(hint, "hint");
        this.hintText = hint;
        UDSFormField uDSFormField = this.editText;
        if (hint == null) {
            hint = "";
        }
        uDSFormField.setLabel(hint);
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener l14) {
        this.editText.setOnClickListener(l14);
    }

    @Override // com.expedia.account.input.BaseInputTextPresenter
    public void showError() {
        this.mStatusObservable.emit(false);
        this.editText.setError(true, this.errorText);
    }

    @Override // com.expedia.account.input.BaseInputTextPresenter
    public void showGood() {
        this.mStatusObservable.emit(true);
        this.editText.setError(false, null);
    }

    @Override // com.expedia.account.input.BaseInputTextPresenter
    public void showProgress() {
        this.mStatusObservable.emit(false);
        this.editText.setError(false, null);
    }

    @Override // com.expedia.account.input.BaseInputTextPresenter
    public void showWaiting() {
        this.mStatusObservable.emit(false);
        this.editText.setError(false, null);
    }
}
