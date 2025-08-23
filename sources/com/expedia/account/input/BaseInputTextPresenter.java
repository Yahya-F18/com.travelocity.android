package com.expedia.account.input;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import android.view.animation.Interpolator;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.expedia.account.C9510R;
import com.expedia.account.presenter.BufferedPresenter;
import com.expedia.account.presenter.Presenter;
import com.expedia.account.util.StatusObservableWrapper;
import com.expedia.account.util.Utils;
import com.p063eg.android.p064ui.components.input.UDSFormField;

/* loaded from: classes3.dex */
public class BaseInputTextPresenter extends BufferedPresenter {
    public static final int BAD = 3;
    public static final int GOOD = 2;
    public static final int NO_CHANGE = -1;
    public static final int PROGRESS = 1;
    public static final String STATE_BAD = "STATE_BAD";
    public static final String STATE_GOOD = "STATE_GOOD";
    public static final String STATE_PROGRESS = "STATE_PROGRESS";
    public static final String STATE_WAITING = "STATE_WAITING";
    public static final int WAITING = 0;
    public UDSFormField editText;
    protected String errorText;
    protected String hintText;
    protected int imeOptions;
    protected int inputType;
    protected StatusObservableWrapper mStatusObservable;
    protected InputValidator mValidator;

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.ClassLoaderCreator<SavedState> CREATOR = new Parcelable.ClassLoaderCreator<SavedState>() { // from class: com.expedia.account.input.BaseInputTextPresenter.SavedState.1
            @Override // android.os.Parcelable.Creator
            public SavedState createFromParcel(@NonNull Parcel parcel) {
                return null;
            }

            @Override // android.os.Parcelable.Creator
            @NonNull
            public SavedState[] newArray(int i14) {
                return new SavedState[i14];
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.ClassLoaderCreator
            @NonNull
            public SavedState createFromParcel(@NonNull Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }
        };
        SparseArray childrenStates;

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(@NonNull Parcel parcel, int i14) {
            super.writeToParcel(parcel, i14);
            parcel.writeSparseArray((SparseArray) BaseInputTextPresenter.cast(this.childrenStates));
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        private SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel);
            this.childrenStates = parcel.readSparseArray(classLoader);
        }
    }

    @SuppressLint({"CustomViewStyleable"})
    public BaseInputTextPresenter(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.errorText = "";
        this.hintText = "";
        this.inputType = 1;
        this.imeOptions = 0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C9510R.styleable.acct__ErrorableInputText, 0, 0);
        try {
            if (typedArrayObtainStyledAttributes.hasValue(C9510R.styleable.acct__ErrorableInputText_acct__eit_errorString)) {
                this.errorText = typedArrayObtainStyledAttributes.getString(C9510R.styleable.acct__ErrorableInputText_acct__eit_errorString);
            } else if (typedArrayObtainStyledAttributes.hasValue(C9510R.styleable.acct__ErrorableInputText_acct__eit_errorStringPassword)) {
                this.errorText = Utils.obtainPasswordErrorMessage(context, typedArrayObtainStyledAttributes.getResourceId(C9510R.styleable.acct__ErrorableInputText_acct__eit_errorStringPassword, -1)).toString();
            }
            this.hintText = typedArrayObtainStyledAttributes.getString(C9510R.styleable.acct__ErrorableInputText_android_hint);
            this.inputType = typedArrayObtainStyledAttributes.getInt(C9510R.styleable.acct__ErrorableInputText_android_inputType, this.inputType);
            this.imeOptions = typedArrayObtainStyledAttributes.getInt(C9510R.styleable.acct__ErrorableInputText_android_imeOptions, this.imeOptions);
            typedArrayObtainStyledAttributes.recycle();
        } catch (Throwable th4) {
            typedArrayObtainStyledAttributes.recycle();
            throw th4;
        }
    }

    public static boolean isPasswordInputType(int i14) {
        int i15 = i14 & 4095;
        return i15 == 129 || i15 == 225 || i15 == 18;
    }

    public void addTextChangedListener(TextWatcher textWatcher) {
        this.editText.addTextWatcher(textWatcher);
    }

    public void createAndAddTransitions() {
        String str = STATE_WAITING;
        addDefaultTransition(new Presenter.DefaultTransition(str) { // from class: com.expedia.account.input.BaseInputTextPresenter.1
            @Override // com.expedia.account.presenter.Presenter.Transition
            public void finalizeTransition(boolean z14) {
                super.finalizeTransition(z14);
                BaseInputTextPresenter.this.showWaiting();
            }
        });
        String str2 = STATE_PROGRESS;
        addTransition(new Presenter.Transition(str, str2) { // from class: com.expedia.account.input.BaseInputTextPresenter.2
            @Override // com.expedia.account.presenter.Presenter.Transition
            public void startTransition(boolean z14) {
                if (z14) {
                    BaseInputTextPresenter.this.showProgress();
                } else {
                    BaseInputTextPresenter.this.showWaiting();
                }
            }
        });
        addTransition(new Presenter.Transition(str2, STATE_GOOD) { // from class: com.expedia.account.input.BaseInputTextPresenter.3
            @Override // com.expedia.account.presenter.Presenter.Transition
            public void startTransition(boolean z14) {
                if (z14) {
                    BaseInputTextPresenter.this.showGood();
                } else {
                    BaseInputTextPresenter.this.showProgress();
                }
            }
        });
        addTransition(new Presenter.Transition(str2, STATE_BAD) { // from class: com.expedia.account.input.BaseInputTextPresenter.4
            @Override // com.expedia.account.presenter.Presenter.Transition
            public void startTransition(boolean z14) {
                if (z14) {
                    BaseInputTextPresenter.this.showError();
                } else {
                    BaseInputTextPresenter.this.showProgress();
                }
            }
        });
        addTransition(new Presenter.Transition(STATE_WAITING, STATE_GOOD, null, 0) { // from class: com.expedia.account.input.BaseInputTextPresenter.5
            @Override // com.expedia.account.presenter.Presenter.Transition
            public void startTransition(boolean z14) {
                if (z14) {
                    BaseInputTextPresenter.this.showGood();
                } else {
                    BaseInputTextPresenter.this.showWaiting();
                }
            }
        });
        Interpolator interpolator = null;
        int i14 = 0;
        addTransition(new Presenter.Transition(STATE_GOOD, STATE_BAD, interpolator, i14) { // from class: com.expedia.account.input.BaseInputTextPresenter.6
            @Override // com.expedia.account.presenter.Presenter.Transition
            public void startTransition(boolean z14) {
                if (z14) {
                    BaseInputTextPresenter.this.showError();
                } else {
                    BaseInputTextPresenter.this.showGood();
                }
            }
        });
        addTransition(new Presenter.Transition(STATE_WAITING, STATE_BAD, interpolator, i14) { // from class: com.expedia.account.input.BaseInputTextPresenter.7
            @Override // com.expedia.account.presenter.Presenter.Transition
            public void startTransition(boolean z14) {
                if (z14) {
                    BaseInputTextPresenter.this.showError();
                } else {
                    BaseInputTextPresenter.this.showWaiting();
                }
            }
        });
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchRestoreInstanceState(@NonNull SparseArray<Parcelable> sparseArray) {
        dispatchThawSelfOnly(sparseArray);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchSaveInstanceState(@NonNull SparseArray<Parcelable> sparseArray) {
        dispatchFreezeSelfOnly(sparseArray);
    }

    public void forceCheckWithFocus(boolean z14) {
        showInternal(this.mValidator.onFocusChanged(this.editText.getText().toString(), z14));
    }

    public String getErrorText() {
        return this.errorText;
    }

    public StatusObservableWrapper getStatusObservable() {
        return this.mStatusObservable;
    }

    public String getText() {
        return this.editText.getText().toString();
    }

    public boolean isGood() {
        String currentState = getCurrentState();
        return currentState != null && currentState.equals(STATE_GOOD);
    }

    public boolean isTextValid() {
        return this.mValidator.onNewText(this.editText.getText().toString()) == 2;
    }

    public void moveCursorToEnd() {
        UDSFormField uDSFormField = this.editText;
        uDSFormField.setSelection(uDSFormField.getText().length());
    }

    @Override // com.expedia.account.presenter.Presenter, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        for (int i14 = 0; i14 < getChildCount(); i14++) {
            getChildAt(i14).restoreHierarchyState((SparseArray) cast(savedState.childrenStates));
        }
    }

    @Override // com.expedia.account.presenter.Presenter, android.view.View
    @NonNull
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.childrenStates = new SparseArray();
        for (int i14 = 0; i14 < getChildCount(); i14++) {
            getChildAt(i14).saveHierarchyState((SparseArray) cast(savedState.childrenStates));
        }
        return savedState;
    }

    public void requestFocus(boolean z14) {
        this.editText.requestFocus();
    }

    public void setEditTextContentDescription(String str) {
        this.editText.setContentDescription(str);
    }

    @Override // android.view.View
    public void setEnabled(boolean z14) {
        super.setEnabled(z14);
        this.editText.setEnabled(z14);
    }

    public void setOnEditorActionListener(TextView.OnEditorActionListener onEditorActionListener) {
        this.editText.setOnEditorActionListener(onEditorActionListener);
    }

    public void setText(CharSequence charSequence) {
        this.editText.setText(charSequence);
    }

    public void setValidator(InputRule inputRule) {
        this.mValidator = new InputValidator(inputRule);
    }

    public void showInternal(int i14) {
        if (i14 == 0) {
            show(STATE_WAITING);
            return;
        }
        if (i14 == 1) {
            show(STATE_PROGRESS);
        } else if (i14 == 2) {
            show(STATE_GOOD);
        } else {
            if (i14 != 3) {
                return;
            }
            show(STATE_BAD);
        }
    }

    public void suppressIfEmpty() {
        if (this.editText.getText().length() == 0) {
            show(STATE_WAITING);
        }
    }

    public void setValidator(InputValidator inputValidator) {
        this.mValidator = inputValidator;
    }

    public void showError() {
    }

    public void showGood() {
    }

    public void showProgress() {
    }

    public void showWaiting() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static <T> T cast(Object obj) {
        return obj;
    }
}
