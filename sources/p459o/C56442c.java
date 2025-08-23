package p459o;

import android.security.identity.IdentityCredential;
import androidx.annotation.NonNull;
import java.security.Signature;
import javax.crypto.Cipher;
import javax.crypto.Mac;

/* compiled from: BiometricPrompt.java */
/* renamed from: o.c */
/* loaded from: classes.dex */
public class C56442c {

    /* renamed from: b */
    public final Cipher f223680b;

    /* renamed from: a */
    public final Signature f223679a = null;

    /* renamed from: c */
    public final Mac f223681c = null;

    /* renamed from: d */
    public final IdentityCredential f223682d = null;

    public C56442c(@NonNull Cipher cipher) {
        this.f223680b = cipher;
    }

    /* renamed from: a */
    public Cipher m175797a() {
        return this.f223680b;
    }

    /* renamed from: b */
    public IdentityCredential m175798b() {
        return this.f223682d;
    }

    /* renamed from: c */
    public Mac m175799c() {
        return this.f223681c;
    }

    /* renamed from: d */
    public Signature m175800d() {
        return this.f223679a;
    }
}
