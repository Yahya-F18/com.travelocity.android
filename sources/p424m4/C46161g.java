package p424m4;

import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.TextWatcher;
import android.widget.EditText;
import androidx.emoji2.text.C3948c;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;

/* compiled from: EmojiTextWatcher.java */
/* renamed from: m4.g */
/* loaded from: classes.dex */
public final class C46161g implements TextWatcher {

    /* renamed from: d */
    public final EditText f185341d;

    /* renamed from: e */
    public final boolean f185342e;

    /* renamed from: f */
    public C3948c.f f185343f;

    /* renamed from: g */
    public int f185344g = Integer.MAX_VALUE;

    /* renamed from: h */
    public int f185345h = 0;

    /* renamed from: i */
    public boolean f185346i = true;

    /* compiled from: EmojiTextWatcher.java */
    /* renamed from: m4.g$a */
    public static class a extends C3948c.f {

        /* renamed from: a */
        public final Reference<EditText> f185347a;

        public a(EditText editText) {
            this.f185347a = new WeakReference(editText);
        }

        @Override // androidx.emoji2.text.C3948c.f
        /* renamed from: b */
        public void mo5577b() {
            super.mo5577b();
            C46161g.m145590c(this.f185347a.get(), 1);
        }
    }

    public C46161g(EditText editText, boolean z14) {
        this.f185341d = editText;
        this.f185342e = z14;
    }

    /* renamed from: c */
    public static void m145590c(EditText editText, int i14) {
        if (i14 == 1 && editText != null && editText.isAttachedToWindow()) {
            Editable editableText = editText.getEditableText();
            int selectionStart = Selection.getSelectionStart(editableText);
            int selectionEnd = Selection.getSelectionEnd(editableText);
            C3948c.m17954c().m17969r(editableText);
            C46158d.m145567b(editableText, selectionStart, selectionEnd);
        }
    }

    /* renamed from: a */
    public final C3948c.f m145591a() {
        if (this.f185343f == null) {
            this.f185343f = new a(this.f185341d);
        }
        return this.f185343f;
    }

    /* renamed from: b */
    public boolean m145592b() {
        return this.f185346i;
    }

    /* renamed from: d */
    public void m145593d(boolean z14) {
        if (this.f185346i != z14) {
            if (this.f185343f != null) {
                C3948c.m17954c().m17974w(this.f185343f);
            }
            this.f185346i = z14;
            if (z14) {
                m145590c(this.f185341d, C3948c.m17954c().m17962g());
            }
        }
    }

    /* renamed from: e */
    public final boolean m145594e() {
        if (this.f185346i) {
            return (this.f185342e || C3948c.m17958k()) ? false : true;
        }
        return true;
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i14, int i15, int i16) {
        if (this.f185341d.isInEditMode() || m145594e() || i15 > i16 || !(charSequence instanceof Spannable)) {
            return;
        }
        int iM17962g = C3948c.m17954c().m17962g();
        if (iM17962g != 0) {
            if (iM17962g == 1) {
                C3948c.m17954c().m17972u((Spannable) charSequence, i14, i14 + i16, this.f185344g, this.f185345h);
                return;
            } else if (iM17962g != 3) {
                return;
            }
        }
        C3948c.m17954c().m17973v(m145591a());
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i14, int i15, int i16) {
    }
}
