package p424m4;

import android.text.Editable;
import android.text.method.KeyListener;
import android.view.KeyEvent;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.emoji2.text.C3948c;

/* compiled from: EmojiKeyListener.java */
/* renamed from: m4.e */
/* loaded from: classes.dex */
public final class C46159e implements KeyListener {

    /* renamed from: a */
    public final KeyListener f185334a;

    /* renamed from: b */
    public final a f185335b;

    /* compiled from: EmojiKeyListener.java */
    /* renamed from: m4.e$a */
    public static class a {
        /* renamed from: a */
        public boolean m145570a(@NonNull Editable editable, int i14, @NonNull KeyEvent keyEvent) {
            return C3948c.m17956i(editable, i14, keyEvent);
        }
    }

    public C46159e(KeyListener keyListener) {
        this(keyListener, new a());
    }

    @Override // android.text.method.KeyListener
    public void clearMetaKeyState(View view, Editable editable, int i14) {
        this.f185334a.clearMetaKeyState(view, editable, i14);
    }

    @Override // android.text.method.KeyListener
    public int getInputType() {
        return this.f185334a.getInputType();
    }

    @Override // android.text.method.KeyListener
    public boolean onKeyDown(View view, Editable editable, int i14, KeyEvent keyEvent) {
        return this.f185335b.m145570a(editable, i14, keyEvent) || this.f185334a.onKeyDown(view, editable, i14, keyEvent);
    }

    @Override // android.text.method.KeyListener
    public boolean onKeyOther(View view, Editable editable, KeyEvent keyEvent) {
        return this.f185334a.onKeyOther(view, editable, keyEvent);
    }

    @Override // android.text.method.KeyListener
    public boolean onKeyUp(View view, Editable editable, int i14, KeyEvent keyEvent) {
        return this.f185334a.onKeyUp(view, editable, i14, keyEvent);
    }

    public C46159e(KeyListener keyListener, a aVar) {
        this.f185334a = keyListener;
        this.f185335b = aVar;
    }
}
