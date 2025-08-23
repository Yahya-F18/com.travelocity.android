package p424m4;

import android.text.InputFilter;
import android.text.Selection;
import android.text.Spannable;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.emoji2.text.C3948c;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;

/* compiled from: EmojiInputFilter.java */
/* renamed from: m4.d */
/* loaded from: classes.dex */
public final class C46158d implements InputFilter {

    /* renamed from: a */
    public final TextView f185330a;

    /* renamed from: b */
    public C3948c.f f185331b;

    /* compiled from: EmojiInputFilter.java */
    /* renamed from: m4.d$a */
    public static class a extends C3948c.f {

        /* renamed from: a */
        public final Reference<TextView> f185332a;

        /* renamed from: b */
        public final Reference<C46158d> f185333b;

        public a(TextView textView, C46158d c46158d) {
            this.f185332a = new WeakReference(textView);
            this.f185333b = new WeakReference(c46158d);
        }

        @Override // androidx.emoji2.text.C3948c.f
        /* renamed from: b */
        public void mo5577b() {
            CharSequence text;
            CharSequence charSequenceM17969r;
            super.mo5577b();
            TextView textView = this.f185332a.get();
            if (m145569c(textView, this.f185333b.get()) && textView.isAttachedToWindow() && text != (charSequenceM17969r = C3948c.m17954c().m17969r((text = textView.getText())))) {
                int selectionStart = Selection.getSelectionStart(charSequenceM17969r);
                int selectionEnd = Selection.getSelectionEnd(charSequenceM17969r);
                textView.setText(charSequenceM17969r);
                if (charSequenceM17969r instanceof Spannable) {
                    C46158d.m145567b((Spannable) charSequenceM17969r, selectionStart, selectionEnd);
                }
            }
        }

        /* renamed from: c */
        public final boolean m145569c(TextView textView, InputFilter inputFilter) {
            InputFilter[] filters;
            if (inputFilter == null || textView == null || (filters = textView.getFilters()) == null) {
                return false;
            }
            for (InputFilter inputFilter2 : filters) {
                if (inputFilter2 == inputFilter) {
                    return true;
                }
            }
            return false;
        }
    }

    public C46158d(@NonNull TextView textView) {
        this.f185330a = textView;
    }

    /* renamed from: b */
    public static void m145567b(Spannable spannable, int i14, int i15) {
        if (i14 >= 0 && i15 >= 0) {
            Selection.setSelection(spannable, i14, i15);
        } else if (i14 >= 0) {
            Selection.setSelection(spannable, i14);
        } else if (i15 >= 0) {
            Selection.setSelection(spannable, i15);
        }
    }

    /* renamed from: a */
    public final C3948c.f m145568a() {
        if (this.f185331b == null) {
            this.f185331b = new a(this.f185330a, this);
        }
        return this.f185331b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0017, code lost:
    
        if (r0 != 3) goto L27;
     */
    @Override // android.text.InputFilter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.CharSequence filter(java.lang.CharSequence r3, int r4, int r5, android.text.Spanned r6, int r7, int r8) {
        /*
            r2 = this;
            android.widget.TextView r0 = r2.f185330a
            boolean r0 = r0.isInEditMode()
            if (r0 == 0) goto L9
            goto L4a
        L9:
            androidx.emoji2.text.c r0 = androidx.emoji2.text.C3948c.m17954c()
            int r0 = r0.m17962g()
            if (r0 == 0) goto L4b
            r1 = 1
            if (r0 == r1) goto L1a
            r4 = 3
            if (r0 == r4) goto L4b
            goto L4a
        L1a:
            if (r8 != 0) goto L2d
            if (r7 != 0) goto L2d
            int r6 = r6.length()
            if (r6 != 0) goto L2d
            android.widget.TextView r2 = r2.f185330a
            java.lang.CharSequence r2 = r2.getText()
            if (r3 != r2) goto L2d
            return r3
        L2d:
            if (r3 == 0) goto L4a
            if (r4 != 0) goto L38
            int r2 = r3.length()
            if (r5 != r2) goto L38
            goto L3c
        L38:
            java.lang.CharSequence r3 = r3.subSequence(r4, r5)
        L3c:
            androidx.emoji2.text.c r2 = androidx.emoji2.text.C3948c.m17954c()
            r4 = 0
            int r5 = r3.length()
            java.lang.CharSequence r2 = r2.m17970s(r3, r4, r5)
            return r2
        L4a:
            return r3
        L4b:
            androidx.emoji2.text.c r4 = androidx.emoji2.text.C3948c.m17954c()
            androidx.emoji2.text.c$f r2 = r2.m145568a()
            r4.m17973v(r2)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: p424m4.C46158d.filter(java.lang.CharSequence, int, int, android.text.Spanned, int, int):java.lang.CharSequence");
    }
}
