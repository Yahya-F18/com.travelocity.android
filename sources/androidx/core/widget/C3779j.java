package androidx.core.widget;

import android.content.ClipData;
import android.content.Context;
import android.text.Editable;
import android.text.Selection;
import android.text.Spanned;
import android.util.Log;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import p423m3.C46025d;
import p423m3.InterfaceC46054k0;

/* compiled from: TextViewOnReceiveContentListener.java */
/* renamed from: androidx.core.widget.j */
/* loaded from: classes.dex */
public final class C3779j implements InterfaceC46054k0 {
    /* renamed from: b */
    public static CharSequence m16663b(@NonNull Context context, @NonNull ClipData.Item item, int i14) {
        if ((i14 & 1) == 0) {
            return item.coerceToStyledText(context);
        }
        CharSequence charSequenceCoerceToText = item.coerceToText(context);
        return charSequenceCoerceToText instanceof Spanned ? charSequenceCoerceToText.toString() : charSequenceCoerceToText;
    }

    /* renamed from: c */
    public static void m16664c(@NonNull Editable editable, @NonNull CharSequence charSequence) {
        int selectionStart = Selection.getSelectionStart(editable);
        int selectionEnd = Selection.getSelectionEnd(editable);
        int iMax = Math.max(0, Math.min(selectionStart, selectionEnd));
        int iMax2 = Math.max(0, Math.max(selectionStart, selectionEnd));
        Selection.setSelection(editable, iMax2);
        editable.replace(iMax, iMax2, charSequence);
    }

    @Override // p423m3.InterfaceC46054k0
    /* renamed from: a */
    public C46025d mo16665a(@NonNull View view, @NonNull C46025d c46025d) {
        if (Log.isLoggable("ReceiveContent", 3)) {
            Log.d("ReceiveContent", "onReceive: " + c46025d);
        }
        if (c46025d.m145155d() == 2) {
            return c46025d;
        }
        ClipData clipDataM145153b = c46025d.m145153b();
        int iM145154c = c46025d.m145154c();
        TextView textView = (TextView) view;
        Editable editable = (Editable) textView.getText();
        Context context = textView.getContext();
        boolean z14 = false;
        for (int i14 = 0; i14 < clipDataM145153b.getItemCount(); i14++) {
            CharSequence charSequenceM16663b = m16663b(context, clipDataM145153b.getItemAt(i14), iM145154c);
            if (charSequenceM16663b != null) {
                if (z14) {
                    editable.insert(Selection.getSelectionEnd(editable), "\n");
                    editable.insert(Selection.getSelectionEnd(editable), charSequenceM16663b);
                } else {
                    m16664c(editable, charSequenceM16663b);
                    z14 = true;
                }
            }
        }
        return null;
    }
}
