package androidx.appcompat.app;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.appcompat.C1533R;
import androidx.view.C90392z;
import androidx.view.C90393j1;
import androidx.view.C90395a;
import androidx.view.DialogC1512k;
import p330j.AbstractC35845b;
import p423m3.C46093u;

/* compiled from: AppCompatDialog.java */
/* renamed from: androidx.appcompat.app.p */
/* loaded from: classes.dex */
public class DialogC1574p extends DialogC1512k implements InterfaceC1562d {
    private AbstractC1565g mDelegate;
    private final C46093u.a mKeyDispatcher;

    public DialogC1574p(@NonNull Context context) {
        this(context, 0);
    }

    private static int getThemeResId(Context context, int i14) {
        if (i14 != 0) {
            return i14;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(C1533R.attr.dialogTheme, typedValue, true);
        return typedValue.resourceId;
    }

    private void initViewTreeOwners() {
        C90393j1.m18708b(getWindow().getDecorView(), this);
        C90395a.m22834b(getWindow().getDecorView(), this);
        C90392z.m4834b(getWindow().getDecorView(), this);
    }

    @Override // androidx.view.DialogC1512k, android.app.Dialog
    public void addContentView(@NonNull View view, ViewGroup.LayoutParams layoutParams) {
        getDelegate().mo4924f(view, layoutParams);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        getDelegate().mo4876F();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return C46093u.m145451b(this.mKeyDispatcher, getWindow().getDecorView(), this, keyEvent);
    }

    @Override // android.app.Dialog
    public <T extends View> T findViewById(int i14) {
        return (T) getDelegate().mo4947p(i14);
    }

    @NonNull
    public AbstractC1565g getDelegate() {
        if (this.mDelegate == null) {
            this.mDelegate = AbstractC1565g.m5048o(this, this);
        }
        return this.mDelegate;
    }

    public AbstractC1559a getSupportActionBar() {
        return getDelegate().mo4961z();
    }

    @Override // android.app.Dialog
    public void invalidateOptionsMenu() {
        getDelegate().mo4869B();
    }

    @Override // androidx.view.DialogC1512k, android.app.Dialog
    public void onCreate(Bundle bundle) {
        getDelegate().mo4867A();
        super.onCreate(bundle);
        getDelegate().mo4874E(bundle);
    }

    @Override // androidx.view.DialogC1512k, android.app.Dialog
    public void onStop() {
        super.onStop();
        getDelegate().mo4886K();
    }

    @Override // androidx.appcompat.app.InterfaceC1562d
    public AbstractC35845b onWindowStartingSupportActionMode(AbstractC35845b.a aVar) {
        return null;
    }

    @Override // androidx.view.DialogC1512k, android.app.Dialog
    public void setContentView(int i14) {
        initViewTreeOwners();
        getDelegate().mo4893P(i14);
    }

    @Override // android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        getDelegate().mo4906W(charSequence);
    }

    public boolean superDispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    public boolean supportRequestWindowFeature(int i14) {
        return getDelegate().mo4890N(i14);
    }

    public DialogC1574p(@NonNull Context context, int i14) {
        super(context, getThemeResId(context, i14));
        this.mKeyDispatcher = new C46093u.a() { // from class: androidx.appcompat.app.o
            @Override // p423m3.C46093u.a
            public final boolean superDispatchKeyEvent(KeyEvent keyEvent) {
                return this.f7564d.superDispatchKeyEvent(keyEvent);
            }
        };
        AbstractC1565g delegate = getDelegate();
        delegate.mo4904V(getThemeResId(context, i14));
        delegate.mo4874E(null);
    }

    @Override // androidx.view.DialogC1512k, android.app.Dialog
    public void setContentView(@NonNull View view) {
        initViewTreeOwners();
        getDelegate().mo4895Q(view);
    }

    @Override // android.app.Dialog
    public void setTitle(int i14) {
        super.setTitle(i14);
        getDelegate().mo4906W(getContext().getString(i14));
    }

    @Override // androidx.view.DialogC1512k, android.app.Dialog
    public void setContentView(@NonNull View view, ViewGroup.LayoutParams layoutParams) {
        initViewTreeOwners();
        getDelegate().mo4897R(view, layoutParams);
    }

    public DialogC1574p(@NonNull Context context, boolean z14, DialogInterface.OnCancelListener onCancelListener) {
        super(context);
        this.mKeyDispatcher = new C46093u.a() { // from class: androidx.appcompat.app.o
            @Override // p423m3.C46093u.a
            public final boolean superDispatchKeyEvent(KeyEvent keyEvent) {
                return this.f7564d.superDispatchKeyEvent(keyEvent);
            }
        };
        setCancelable(z14);
        setOnCancelListener(onCancelListener);
    }

    @Override // androidx.appcompat.app.InterfaceC1562d
    public void onSupportActionModeFinished(AbstractC35845b abstractC35845b) {
    }

    @Override // androidx.appcompat.app.InterfaceC1562d
    public void onSupportActionModeStarted(AbstractC35845b abstractC35845b) {
    }
}
