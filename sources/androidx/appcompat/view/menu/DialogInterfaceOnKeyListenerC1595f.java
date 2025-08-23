package androidx.appcompat.view.menu;

import android.content.DialogInterface;
import android.os.IBinder;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import androidx.appcompat.C1533R;
import androidx.appcompat.app.DialogInterfaceC1561c;
import androidx.appcompat.view.menu.InterfaceC1598i;

/* compiled from: MenuDialogHelper.java */
/* renamed from: androidx.appcompat.view.menu.f */
/* loaded from: classes.dex */
public class DialogInterfaceOnKeyListenerC1595f implements DialogInterface.OnKeyListener, DialogInterface.OnClickListener, DialogInterface.OnDismissListener, InterfaceC1598i.a {

    /* renamed from: d */
    public C1594e f7790d;

    /* renamed from: e */
    public DialogInterfaceC1561c f7791e;

    /* renamed from: f */
    public C1592c f7792f;

    /* renamed from: g */
    public InterfaceC1598i.a f7793g;

    public DialogInterfaceOnKeyListenerC1595f(C1594e c1594e) {
        this.f7790d = c1594e;
    }

    /* renamed from: a */
    public void m5281a() {
        DialogInterfaceC1561c dialogInterfaceC1561c = this.f7791e;
        if (dialogInterfaceC1561c != null) {
            dialogInterfaceC1561c.dismiss();
        }
    }

    @Override // androidx.appcompat.view.menu.InterfaceC1598i.a
    /* renamed from: b */
    public void mo4981b(@NonNull C1594e c1594e, boolean z14) {
        if (z14 || c1594e == this.f7790d) {
            m5281a();
        }
        InterfaceC1598i.a aVar = this.f7793g;
        if (aVar != null) {
            aVar.mo4981b(c1594e, z14);
        }
    }

    @Override // androidx.appcompat.view.menu.InterfaceC1598i.a
    /* renamed from: c */
    public boolean mo4982c(@NonNull C1594e c1594e) {
        InterfaceC1598i.a aVar = this.f7793g;
        if (aVar != null) {
            return aVar.mo4982c(c1594e);
        }
        return false;
    }

    /* renamed from: d */
    public void m5282d(IBinder iBinder) {
        C1594e c1594e = this.f7790d;
        DialogInterfaceC1561c.a aVar = new DialogInterfaceC1561c.a(c1594e.m5275u());
        C1592c c1592c = new C1592c(aVar.getContext(), C1533R.layout.abc_list_menu_item_layout);
        this.f7792f = c1592c;
        c1592c.mo5184i(this);
        this.f7790d.m5253b(this.f7792f);
        aVar.setAdapter(this.f7792f.m5216a(), this);
        View viewM5279y = c1594e.m5279y();
        if (viewM5279y != null) {
            aVar.setCustomTitle(viewM5279y);
        } else {
            aVar.setIcon(c1594e.m5277w()).setTitle(c1594e.m5278x());
        }
        aVar.setOnKeyListener(this);
        DialogInterfaceC1561c dialogInterfaceC1561cCreate = aVar.create();
        this.f7791e = dialogInterfaceC1561cCreate;
        dialogInterfaceC1561cCreate.setOnDismissListener(this);
        WindowManager.LayoutParams attributes = this.f7791e.getWindow().getAttributes();
        attributes.type = 1003;
        if (iBinder != null) {
            attributes.token = iBinder;
        }
        attributes.flags |= 131072;
        this.f7791e.show();
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i14) {
        this.f7790d.m5237M((C1596g) this.f7792f.m5216a().getItem(i14), 0);
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        this.f7792f.mo5178b(this.f7790d, true);
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public boolean onKey(DialogInterface dialogInterface, int i14, KeyEvent keyEvent) {
        Window window;
        View decorView;
        KeyEvent.DispatcherState keyDispatcherState;
        View decorView2;
        KeyEvent.DispatcherState keyDispatcherState2;
        if (i14 == 82 || i14 == 4) {
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                Window window2 = this.f7791e.getWindow();
                if (window2 != null && (decorView2 = window2.getDecorView()) != null && (keyDispatcherState2 = decorView2.getKeyDispatcherState()) != null) {
                    keyDispatcherState2.startTracking(keyEvent, this);
                    return true;
                }
            } else if (keyEvent.getAction() == 1 && !keyEvent.isCanceled() && (window = this.f7791e.getWindow()) != null && (decorView = window.getDecorView()) != null && (keyDispatcherState = decorView.getKeyDispatcherState()) != null && keyDispatcherState.isTracking(keyEvent)) {
                this.f7790d.m5259e(true);
                dialogInterface.dismiss();
                return true;
            }
        }
        return this.f7790d.performShortcut(i14, keyEvent, 0);
    }
}
