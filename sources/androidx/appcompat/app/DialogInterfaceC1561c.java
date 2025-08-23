package androidx.appcompat.app;

import android.content.Context;
import android.content.DialogInterface;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ListAdapter;
import android.widget.ListView;
import androidx.annotation.NonNull;
import androidx.appcompat.C1533R;
import androidx.appcompat.app.AlertController;
import com.expedia.bookings.data.SuggestionResultType;

/* compiled from: AlertDialog.java */
/* renamed from: androidx.appcompat.app.c */
/* loaded from: classes.dex */
public class DialogInterfaceC1561c extends DialogC1574p implements DialogInterface {

    /* renamed from: d */
    public final AlertController f7544d;

    /* compiled from: AlertDialog.java */
    /* renamed from: androidx.appcompat.app.c$a */
    public static class a {

        /* renamed from: P */
        private final AlertController.C1535b f7545P;
        private final int mTheme;

        public a(@NonNull Context context) {
            this(context, DialogInterfaceC1561c.m5031d(context, 0));
        }

        @NonNull
        public DialogInterfaceC1561c create() {
            DialogInterfaceC1561c dialogInterfaceC1561c = new DialogInterfaceC1561c(this.f7545P.f7400a, this.mTheme);
            this.f7545P.m4864a(dialogInterfaceC1561c.f7544d);
            dialogInterfaceC1561c.setCancelable(this.f7545P.f7417r);
            if (this.f7545P.f7417r) {
                dialogInterfaceC1561c.setCanceledOnTouchOutside(true);
            }
            dialogInterfaceC1561c.setOnCancelListener(this.f7545P.f7418s);
            dialogInterfaceC1561c.setOnDismissListener(this.f7545P.f7419t);
            DialogInterface.OnKeyListener onKeyListener = this.f7545P.f7420u;
            if (onKeyListener != null) {
                dialogInterfaceC1561c.setOnKeyListener(onKeyListener);
            }
            return dialogInterfaceC1561c;
        }

        @NonNull
        public Context getContext() {
            return this.f7545P.f7400a;
        }

        public a setAdapter(ListAdapter listAdapter, DialogInterface.OnClickListener onClickListener) {
            AlertController.C1535b c1535b = this.f7545P;
            c1535b.f7422w = listAdapter;
            c1535b.f7423x = onClickListener;
            return this;
        }

        public a setCancelable(boolean z14) {
            this.f7545P.f7417r = z14;
            return this;
        }

        public a setCursor(Cursor cursor, DialogInterface.OnClickListener onClickListener, String str) {
            AlertController.C1535b c1535b = this.f7545P;
            c1535b.f7394K = cursor;
            c1535b.f7395L = str;
            c1535b.f7423x = onClickListener;
            return this;
        }

        public a setCustomTitle(View view) {
            this.f7545P.f7406g = view;
            return this;
        }

        public a setIcon(int i14) {
            this.f7545P.f7402c = i14;
            return this;
        }

        public a setIconAttribute(int i14) {
            TypedValue typedValue = new TypedValue();
            this.f7545P.f7400a.getTheme().resolveAttribute(i14, typedValue, true);
            this.f7545P.f7402c = typedValue.resourceId;
            return this;
        }

        @Deprecated
        public a setInverseBackgroundForced(boolean z14) {
            this.f7545P.f7397N = z14;
            return this;
        }

        public a setItems(int i14, DialogInterface.OnClickListener onClickListener) {
            AlertController.C1535b c1535b = this.f7545P;
            c1535b.f7421v = c1535b.f7400a.getResources().getTextArray(i14);
            this.f7545P.f7423x = onClickListener;
            return this;
        }

        public a setMessage(int i14) {
            AlertController.C1535b c1535b = this.f7545P;
            c1535b.f7407h = c1535b.f7400a.getText(i14);
            return this;
        }

        public a setMultiChoiceItems(int i14, boolean[] zArr, DialogInterface.OnMultiChoiceClickListener onMultiChoiceClickListener) {
            AlertController.C1535b c1535b = this.f7545P;
            c1535b.f7421v = c1535b.f7400a.getResources().getTextArray(i14);
            AlertController.C1535b c1535b2 = this.f7545P;
            c1535b2.f7393J = onMultiChoiceClickListener;
            c1535b2.f7389F = zArr;
            c1535b2.f7390G = true;
            return this;
        }

        public a setNegativeButton(int i14, DialogInterface.OnClickListener onClickListener) {
            AlertController.C1535b c1535b = this.f7545P;
            c1535b.f7411l = c1535b.f7400a.getText(i14);
            this.f7545P.f7413n = onClickListener;
            return this;
        }

        public a setNegativeButtonIcon(Drawable drawable) {
            this.f7545P.f7412m = drawable;
            return this;
        }

        public a setNeutralButton(int i14, DialogInterface.OnClickListener onClickListener) {
            AlertController.C1535b c1535b = this.f7545P;
            c1535b.f7414o = c1535b.f7400a.getText(i14);
            this.f7545P.f7416q = onClickListener;
            return this;
        }

        public a setNeutralButtonIcon(Drawable drawable) {
            this.f7545P.f7415p = drawable;
            return this;
        }

        public a setOnCancelListener(DialogInterface.OnCancelListener onCancelListener) {
            this.f7545P.f7418s = onCancelListener;
            return this;
        }

        public a setOnDismissListener(DialogInterface.OnDismissListener onDismissListener) {
            this.f7545P.f7419t = onDismissListener;
            return this;
        }

        public a setOnItemSelectedListener(AdapterView.OnItemSelectedListener onItemSelectedListener) {
            this.f7545P.f7398O = onItemSelectedListener;
            return this;
        }

        public a setOnKeyListener(DialogInterface.OnKeyListener onKeyListener) {
            this.f7545P.f7420u = onKeyListener;
            return this;
        }

        public a setPositiveButton(int i14, DialogInterface.OnClickListener onClickListener) {
            AlertController.C1535b c1535b = this.f7545P;
            c1535b.f7408i = c1535b.f7400a.getText(i14);
            this.f7545P.f7410k = onClickListener;
            return this;
        }

        public a setPositiveButtonIcon(Drawable drawable) {
            this.f7545P.f7409j = drawable;
            return this;
        }

        public a setRecycleOnMeasureEnabled(boolean z14) {
            this.f7545P.f7399P = z14;
            return this;
        }

        public a setSingleChoiceItems(int i14, int i15, DialogInterface.OnClickListener onClickListener) {
            AlertController.C1535b c1535b = this.f7545P;
            c1535b.f7421v = c1535b.f7400a.getResources().getTextArray(i14);
            AlertController.C1535b c1535b2 = this.f7545P;
            c1535b2.f7423x = onClickListener;
            c1535b2.f7392I = i15;
            c1535b2.f7391H = true;
            return this;
        }

        public a setTitle(int i14) {
            AlertController.C1535b c1535b = this.f7545P;
            c1535b.f7405f = c1535b.f7400a.getText(i14);
            return this;
        }

        public a setView(int i14) {
            AlertController.C1535b c1535b = this.f7545P;
            c1535b.f7425z = null;
            c1535b.f7424y = i14;
            c1535b.f7388E = false;
            return this;
        }

        public DialogInterfaceC1561c show() {
            DialogInterfaceC1561c dialogInterfaceC1561cCreate = create();
            dialogInterfaceC1561cCreate.show();
            return dialogInterfaceC1561cCreate;
        }

        public a(@NonNull Context context, int i14) {
            this.f7545P = new AlertController.C1535b(new ContextThemeWrapper(context, DialogInterfaceC1561c.m5031d(context, i14)));
            this.mTheme = i14;
        }

        public a setIcon(Drawable drawable) {
            this.f7545P.f7403d = drawable;
            return this;
        }

        public a setMessage(CharSequence charSequence) {
            this.f7545P.f7407h = charSequence;
            return this;
        }

        public a setTitle(CharSequence charSequence) {
            this.f7545P.f7405f = charSequence;
            return this;
        }

        public a setItems(CharSequence[] charSequenceArr, DialogInterface.OnClickListener onClickListener) {
            AlertController.C1535b c1535b = this.f7545P;
            c1535b.f7421v = charSequenceArr;
            c1535b.f7423x = onClickListener;
            return this;
        }

        public a setNegativeButton(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
            AlertController.C1535b c1535b = this.f7545P;
            c1535b.f7411l = charSequence;
            c1535b.f7413n = onClickListener;
            return this;
        }

        public a setNeutralButton(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
            AlertController.C1535b c1535b = this.f7545P;
            c1535b.f7414o = charSequence;
            c1535b.f7416q = onClickListener;
            return this;
        }

        public a setPositiveButton(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
            AlertController.C1535b c1535b = this.f7545P;
            c1535b.f7408i = charSequence;
            c1535b.f7410k = onClickListener;
            return this;
        }

        public a setView(View view) {
            AlertController.C1535b c1535b = this.f7545P;
            c1535b.f7425z = view;
            c1535b.f7424y = 0;
            c1535b.f7388E = false;
            return this;
        }

        public a setMultiChoiceItems(CharSequence[] charSequenceArr, boolean[] zArr, DialogInterface.OnMultiChoiceClickListener onMultiChoiceClickListener) {
            AlertController.C1535b c1535b = this.f7545P;
            c1535b.f7421v = charSequenceArr;
            c1535b.f7393J = onMultiChoiceClickListener;
            c1535b.f7389F = zArr;
            c1535b.f7390G = true;
            return this;
        }

        public a setSingleChoiceItems(Cursor cursor, int i14, String str, DialogInterface.OnClickListener onClickListener) {
            AlertController.C1535b c1535b = this.f7545P;
            c1535b.f7394K = cursor;
            c1535b.f7423x = onClickListener;
            c1535b.f7392I = i14;
            c1535b.f7395L = str;
            c1535b.f7391H = true;
            return this;
        }

        @Deprecated
        public a setView(View view, int i14, int i15, int i16, int i17) {
            AlertController.C1535b c1535b = this.f7545P;
            c1535b.f7425z = view;
            c1535b.f7424y = 0;
            c1535b.f7388E = true;
            c1535b.f7384A = i14;
            c1535b.f7385B = i15;
            c1535b.f7386C = i16;
            c1535b.f7387D = i17;
            return this;
        }

        public a setMultiChoiceItems(Cursor cursor, String str, String str2, DialogInterface.OnMultiChoiceClickListener onMultiChoiceClickListener) {
            AlertController.C1535b c1535b = this.f7545P;
            c1535b.f7394K = cursor;
            c1535b.f7393J = onMultiChoiceClickListener;
            c1535b.f7396M = str;
            c1535b.f7395L = str2;
            c1535b.f7390G = true;
            return this;
        }

        public a setSingleChoiceItems(CharSequence[] charSequenceArr, int i14, DialogInterface.OnClickListener onClickListener) {
            AlertController.C1535b c1535b = this.f7545P;
            c1535b.f7421v = charSequenceArr;
            c1535b.f7423x = onClickListener;
            c1535b.f7392I = i14;
            c1535b.f7391H = true;
            return this;
        }

        public a setSingleChoiceItems(ListAdapter listAdapter, int i14, DialogInterface.OnClickListener onClickListener) {
            AlertController.C1535b c1535b = this.f7545P;
            c1535b.f7422w = listAdapter;
            c1535b.f7423x = onClickListener;
            c1535b.f7392I = i14;
            c1535b.f7391H = true;
            return this;
        }
    }

    public DialogInterfaceC1561c(@NonNull Context context, int i14) {
        super(context, m5031d(context, i14));
        this.f7544d = new AlertController(getContext(), this, getWindow());
    }

    /* renamed from: d */
    public static int m5031d(@NonNull Context context, int i14) {
        if (((i14 >>> 24) & SuggestionResultType.REGION) >= 1) {
            return i14;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(C1533R.attr.alertDialogTheme, typedValue, true);
        return typedValue.resourceId;
    }

    /* renamed from: b */
    public Button m5032b(int i14) {
        return this.f7544d.m4840c(i14);
    }

    /* renamed from: c */
    public ListView m5033c() {
        return this.f7544d.m4842e();
    }

    /* renamed from: e */
    public void m5034e(View view) {
        this.f7544d.m4856s(view);
    }

    @Override // androidx.appcompat.app.DialogC1574p, androidx.view.DialogC1512k, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f7544d.m4843f();
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i14, KeyEvent keyEvent) {
        if (this.f7544d.m4844g(i14, keyEvent)) {
            return true;
        }
        return super.onKeyDown(i14, keyEvent);
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i14, KeyEvent keyEvent) {
        if (this.f7544d.m4845h(i14, keyEvent)) {
            return true;
        }
        return super.onKeyUp(i14, keyEvent);
    }

    @Override // androidx.appcompat.app.DialogC1574p, android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        this.f7544d.m4854q(charSequence);
    }
}
