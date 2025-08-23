package p424m4;

import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;
import androidx.annotation.NonNull;
import p397l3.C42826i;

/* compiled from: EmojiEditTextHelper.java */
/* renamed from: m4.a */
/* loaded from: classes.dex */
public final class C46155a {

    /* renamed from: a */
    public final b f185320a;

    /* renamed from: b */
    public int f185321b = Integer.MAX_VALUE;

    /* renamed from: c */
    public int f185322c = 0;

    /* compiled from: EmojiEditTextHelper.java */
    /* renamed from: m4.a$a */
    public static class a extends b {

        /* renamed from: a */
        public final EditText f185323a;

        /* renamed from: b */
        public final C46161g f185324b;

        public a(@NonNull EditText editText, boolean z14) {
            this.f185323a = editText;
            C46161g c46161g = new C46161g(editText, z14);
            this.f185324b = c46161g;
            editText.addTextChangedListener(c46161g);
            editText.setEditableFactory(C46156b.getInstance());
        }

        @Override // p424m4.C46155a.b
        /* renamed from: a */
        public KeyListener mo145560a(KeyListener keyListener) {
            if (keyListener instanceof C46159e) {
                return keyListener;
            }
            if (keyListener == null) {
                return null;
            }
            return keyListener instanceof NumberKeyListener ? keyListener : new C46159e(keyListener);
        }

        @Override // p424m4.C46155a.b
        /* renamed from: b */
        public boolean mo145561b() {
            return this.f185324b.m145592b();
        }

        @Override // p424m4.C46155a.b
        /* renamed from: c */
        public InputConnection mo145562c(@NonNull InputConnection inputConnection, @NonNull EditorInfo editorInfo) {
            return inputConnection instanceof C46157c ? inputConnection : new C46157c(this.f185323a, inputConnection, editorInfo);
        }

        @Override // p424m4.C46155a.b
        /* renamed from: d */
        public void mo145563d(boolean z14) {
            this.f185324b.m145593d(z14);
        }
    }

    /* compiled from: EmojiEditTextHelper.java */
    /* renamed from: m4.a$b */
    public static class b {
        /* renamed from: a */
        public KeyListener mo145560a(KeyListener keyListener) {
            throw null;
        }

        /* renamed from: b */
        public boolean mo145561b() {
            throw null;
        }

        /* renamed from: c */
        public InputConnection mo145562c(@NonNull InputConnection inputConnection, @NonNull EditorInfo editorInfo) {
            throw null;
        }

        /* renamed from: d */
        public void mo145563d(boolean z14) {
            throw null;
        }
    }

    public C46155a(@NonNull EditText editText, boolean z14) {
        C42826i.m135061h(editText, "editText cannot be null");
        this.f185320a = new a(editText, z14);
    }

    /* renamed from: a */
    public KeyListener m145556a(KeyListener keyListener) {
        return this.f185320a.mo145560a(keyListener);
    }

    /* renamed from: b */
    public boolean m145557b() {
        return this.f185320a.mo145561b();
    }

    /* renamed from: c */
    public InputConnection m145558c(InputConnection inputConnection, @NonNull EditorInfo editorInfo) {
        if (inputConnection == null) {
            return null;
        }
        return this.f185320a.mo145562c(inputConnection, editorInfo);
    }

    /* renamed from: d */
    public void m145559d(boolean z14) {
        this.f185320a.mo145563d(z14);
    }
}
