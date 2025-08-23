package com.affirm.android.widget;

import android.content.Context;
import android.text.Editable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.gridlayout.widget.GridLayout;
import com.affirm.android.C8555R;
import io.ably.lib.transport.Defaults;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: NumericKeyboardView.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\rB\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fR\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, m122960d2 = {"Lcom/affirm/android/widget/NumericKeyboardView;", "Landroidx/gridlayout/widget/GridLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "clickListener", "Lcom/affirm/android/widget/NumericKeyboardView$OnClickListener;", "setTarget", "", "editText", "Landroid/widget/EditText;", "OnClickListener", "affirm_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* loaded from: classes12.dex */
public final class NumericKeyboardView extends GridLayout {

    @NotNull
    private final OnClickListener clickListener;

    /* compiled from: NumericKeyboardView.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\r"}, m122960d2 = {"Lcom/affirm/android/widget/NumericKeyboardView$OnClickListener;", "Landroid/view/View$OnClickListener;", "()V", "editText", "Landroid/widget/EditText;", "getEditText", "()Landroid/widget/EditText;", "setEditText", "(Landroid/widget/EditText;)V", "onClick", "", Defaults.ABLY_VERSION_PARAM, "Landroid/view/View;", "affirm_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    public static final class OnClickListener implements View.OnClickListener {
        private EditText editText;

        public final EditText getEditText() {
            return this.editText;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(@NotNull View v14) {
            Intrinsics.checkNotNullParameter(v14, "v");
            EditText editText = this.editText;
            if (editText == null) {
                return;
            }
            CharSequence text = v14 instanceof TextView ? ((TextView) v14).getText() : null;
            int id4 = v14.getId();
            Editable text2 = editText.getText();
            int selectionStart = editText.getSelectionStart();
            if (id4 != C8555R.id.backspace) {
                text2.insert(selectionStart, text);
            } else if (selectionStart > 0) {
                text2.delete(selectionStart - 1, selectionStart);
            }
        }

        public final void setEditText(EditText editText) {
            this.editText = editText;
        }
    }

    public NumericKeyboardView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.clickListener = new OnClickListener();
        setRowCount(4);
        setColumnCount(3);
        View.inflate(context, C8555R.layout.keyboard_layout, this);
        int[] iArr = {C8555R.id.button0, C8555R.id.button1, C8555R.id.button2, C8555R.id.button3, C8555R.id.button4, C8555R.id.button5, C8555R.id.button6, C8555R.id.button7, C8555R.id.button8, C8555R.id.button9, C8555R.id.backspace};
        int i14 = 0;
        while (i14 < 11) {
            int i15 = iArr[i14];
            i14++;
            findViewById(i15).setOnClickListener(this.clickListener);
        }
    }

    public final void setTarget(EditText editText) {
        this.clickListener.setEditText(editText);
    }

    public void _$_clearFindViewByIdCache() {
    }
}
