package an3;

import an3.InterfaceC1439n;
import com.google.android.gms.security.ProviderInstaller;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.KeyPairGenerator;
import java.security.MessageDigest;
import java.security.Provider;
import java.security.Security;
import java.security.Signature;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.logging.Logger;
import javax.crypto.Cipher;
import javax.crypto.KeyAgreement;
import javax.crypto.Mac;

/* compiled from: EngineFactory.java */
/* renamed from: an3.m */
/* loaded from: classes10.dex */
public final class C1438m<T_WRAPPER extends InterfaceC1439n<T_ENGINE>, T_ENGINE> {

    /* renamed from: d */
    public static final Logger f7108d = Logger.getLogger(C1438m.class.getName());

    /* renamed from: e */
    public static final List<Provider> f7109e;

    /* renamed from: f */
    public static final C1438m<InterfaceC1439n.a, Cipher> f7110f;

    /* renamed from: g */
    public static final C1438m<InterfaceC1439n.e, Mac> f7111g;

    /* renamed from: h */
    public static final C1438m<InterfaceC1439n.g, Signature> f7112h;

    /* renamed from: i */
    public static final C1438m<InterfaceC1439n.f, MessageDigest> f7113i;

    /* renamed from: j */
    public static final C1438m<InterfaceC1439n.b, KeyAgreement> f7114j;

    /* renamed from: k */
    public static final C1438m<InterfaceC1439n.d, KeyPairGenerator> f7115k;

    /* renamed from: l */
    public static final C1438m<InterfaceC1439n.c, KeyFactory> f7116l;

    /* renamed from: a */
    public T_WRAPPER f7117a;

    /* renamed from: b */
    public List<Provider> f7118b = f7109e;

    /* renamed from: c */
    public boolean f7119c = true;

    static {
        if (C1447v.m4590b()) {
            f7109e = m4559b(ProviderInstaller.PROVIDER_NAME, "AndroidOpenSSL");
        } else {
            f7109e = new ArrayList();
        }
        f7110f = new C1438m<>(new InterfaceC1439n.a());
        f7111g = new C1438m<>(new InterfaceC1439n.e());
        f7112h = new C1438m<>(new InterfaceC1439n.g());
        f7113i = new C1438m<>(new InterfaceC1439n.f());
        f7114j = new C1438m<>(new InterfaceC1439n.b());
        f7115k = new C1438m<>(new InterfaceC1439n.d());
        f7116l = new C1438m<>(new InterfaceC1439n.c());
    }

    public C1438m(T_WRAPPER t_wrapper) {
        this.f7117a = t_wrapper;
    }

    /* renamed from: b */
    public static List<Provider> m4559b(String... strArr) {
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            Provider provider = Security.getProvider(str);
            if (provider != null) {
                arrayList.add(provider);
            } else {
                f7108d.info(String.format("Provider %s not available", str));
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public T_ENGINE m4560a(String str) throws GeneralSecurityException {
        Iterator<Provider> it = this.f7118b.iterator();
        Exception exc = null;
        while (it.hasNext()) {
            try {
                return (T_ENGINE) this.f7117a.mo4561a(str, it.next());
            } catch (Exception e14) {
                if (exc == null) {
                    exc = e14;
                }
            }
        }
        if (this.f7119c) {
            return (T_ENGINE) this.f7117a.mo4561a(str, null);
        }
        throw new GeneralSecurityException("No good Provider found.", exc);
    }
}
