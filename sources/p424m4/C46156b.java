package p424m4;

import android.annotation.SuppressLint;
import android.text.Editable;
import androidx.annotation.NonNull;
import p370k4.C38676h;

/* compiled from: EmojiEditableFactory.java */
/* renamed from: m4.b */
/* loaded from: classes.dex */
public final class C46156b extends Editable.Factory {

    /* renamed from: a */
    public static final Object f185325a = new Object();

    /* renamed from: b */
    public static volatile Editable.Factory f185326b;

    /* renamed from: c */
    public static Class<?> f185327c;

    @SuppressLint({"PrivateApi"})
    public C46156b() {
        try {
            f185327c = Class.forName("android.text.DynamicLayout$ChangeWatcher", false, C46156b.class.getClassLoader());
        } catch (Throwable unused) {
        }
    }

    public static Editable.Factory getInstance() {
        if (f185326b == null) {
            synchronized (f185325a) {
                try {
                    if (f185326b == null) {
                        f185326b = new C46156b();
                    }
                } finally {
                }
            }
        }
        return f185326b;
    }

    @Override // android.text.Editable.Factory
    public Editable newEditable(@NonNull CharSequence charSequence) {
        Class<?> cls = f185327c;
        return cls != null ? C38676h.m115612c(cls, charSequence) : super.newEditable(charSequence);
    }
}
