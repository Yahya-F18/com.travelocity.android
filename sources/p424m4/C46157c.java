package p424m4;

import android.text.Editable;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.emoji2.text.C3948c;

/* compiled from: EmojiInputConnection.java */
/* renamed from: m4.c */
/* loaded from: classes.dex */
public final class C46157c extends InputConnectionWrapper {

    /* renamed from: a */
    public final TextView f185328a;

    /* renamed from: b */
    public final a f185329b;

    /* compiled from: EmojiInputConnection.java */
    /* renamed from: m4.c$a */
    public static class a {
        /* renamed from: a */
        public boolean m145565a(@NonNull InputConnection inputConnection, @NonNull Editable editable, int i14, int i15, boolean z14) {
            return C3948c.m17955h(inputConnection, editable, i14, i15, z14);
        }

        /* renamed from: b */
        public void m145566b(@NonNull EditorInfo editorInfo) {
            if (C3948c.m17958k()) {
                C3948c.m17954c().m17975x(editorInfo);
            }
        }
    }

    public C46157c(@NonNull TextView textView, @NonNull InputConnection inputConnection, @NonNull EditorInfo editorInfo) {
        this(textView, inputConnection, editorInfo, new a());
    }

    /* renamed from: b */
    public final Editable m145564b() {
        return this.f185328a.getEditableText();
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public boolean deleteSurroundingText(int i14, int i15) {
        return this.f185329b.m145565a(this, m145564b(), i14, i15, false) || super.deleteSurroundingText(i14, i15);
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public boolean deleteSurroundingTextInCodePoints(int i14, int i15) {
        return this.f185329b.m145565a(this, m145564b(), i14, i15, true) || super.deleteSurroundingTextInCodePoints(i14, i15);
    }

    public C46157c(@NonNull TextView textView, @NonNull InputConnection inputConnection, @NonNull EditorInfo editorInfo, @NonNull a aVar) {
        super(inputConnection, false);
        this.f185328a = textView;
        this.f185329b = aVar;
        aVar.m145566b(editorInfo);
    }
}
