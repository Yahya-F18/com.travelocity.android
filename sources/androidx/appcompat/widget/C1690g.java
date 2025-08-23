package androidx.appcompat.widget;

import android.view.View;
import android.view.ViewParent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;

/* compiled from: AppCompatHintHelper.java */
/* renamed from: androidx.appcompat.widget.g */
/* loaded from: classes.dex */
public class C1690g {
    /* renamed from: a */
    public static InputConnection m5679a(InputConnection inputConnection, EditorInfo editorInfo, View view) {
        if (inputConnection != null && editorInfo.hintText == null) {
            for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
                if (parent instanceof InterfaceC1705n0) {
                    editorInfo.hintText = ((InterfaceC1705n0) parent).m5793a();
                    return inputConnection;
                }
            }
        }
        return inputConnection;
    }
}
