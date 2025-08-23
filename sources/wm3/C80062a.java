package wm3;

import android.content.Context;
import android.util.Log;
import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.ProviderException;
import sm3.C69386b;
import sm3.C69391g;
import sm3.C69393i;
import sm3.C69394j;
import sm3.InterfaceC69385a;
import sm3.InterfaceC69395k;
import sm3.InterfaceC69396l;
import wm3.C80064c;

/* compiled from: AndroidKeysetManager.java */
/* renamed from: wm3.a */
/* loaded from: classes10.dex */
public final class C80062a {

    /* renamed from: d */
    public static final String f330727d = "a";

    /* renamed from: a */
    public final InterfaceC69396l f330728a;

    /* renamed from: b */
    public final InterfaceC69385a f330729b;

    /* renamed from: c */
    public C69394j f330730c;

    /* compiled from: AndroidKeysetManager.java */
    /* renamed from: wm3.a$b */
    public static final class b {

        /* renamed from: a */
        public InterfaceC69395k f330731a = null;

        /* renamed from: b */
        public InterfaceC69396l f330732b = null;

        /* renamed from: c */
        public String f330733c = null;

        /* renamed from: d */
        public InterfaceC69385a f330734d = null;

        /* renamed from: e */
        public boolean f330735e = true;

        /* renamed from: f */
        public C69391g f330736f = null;

        /* renamed from: g */
        public KeyStore f330737g = null;

        /* renamed from: h */
        public C69394j f330738h;

        /* renamed from: d */
        public synchronized C80062a m252867d() throws GeneralSecurityException, IOException {
            try {
                if (this.f330733c != null) {
                    this.f330734d = m252870g();
                }
                this.f330738h = m252869f();
            } catch (Throwable th4) {
                throw th4;
            }
            return new C80062a(this);
        }

        /* renamed from: e */
        public final C69394j m252868e() throws GeneralSecurityException, IOException {
            InterfaceC69385a interfaceC69385a = this.f330734d;
            if (interfaceC69385a != null) {
                try {
                    return C69394j.m216716j(C69393i.m216708j(this.f330731a, interfaceC69385a));
                } catch (InvalidProtocolBufferException | GeneralSecurityException e14) {
                    Log.w(C80062a.f330727d, "cannot decrypt keyset: ", e14);
                }
            }
            return C69394j.m216716j(C69386b.m216673a(this.f330731a));
        }

        /* renamed from: f */
        public final C69394j m252869f() throws GeneralSecurityException, IOException {
            try {
                return m252868e();
            } catch (FileNotFoundException e14) {
                Log.w(C80062a.f330727d, "keyset not found, will generate a new one", e14);
                if (this.f330736f == null) {
                    throw new GeneralSecurityException("cannot read or generate keyset");
                }
                C69394j c69394jM216717a = C69394j.m216715i().m216717a(this.f330736f);
                C69394j c69394jM216723h = c69394jM216717a.m216723h(c69394jM216717a.m216719c().m216710g().m276875H(0).m276888H());
                if (this.f330734d != null) {
                    c69394jM216723h.m216719c().m216713k(this.f330732b, this.f330734d);
                } else {
                    C69386b.m216674b(c69394jM216723h.m216719c(), this.f330732b);
                }
                return c69394jM216723h;
            }
        }

        /* renamed from: g */
        public final InterfaceC69385a m252870g() throws GeneralSecurityException {
            if (!C80062a.m252862d()) {
                Log.w(C80062a.f330727d, "Android Keystore requires at least Android M");
                return null;
            }
            C80064c c80064cM252882a = this.f330737g != null ? new C80064c.b().m252883b(this.f330737g).m252882a() : new C80064c();
            boolean zM252881e = c80064cM252882a.m252881e(this.f330733c);
            if (!zM252881e) {
                try {
                    C80064c.m252878d(this.f330733c);
                } catch (GeneralSecurityException | ProviderException e14) {
                    Log.w(C80062a.f330727d, "cannot use Android Keystore, it'll be disabled", e14);
                    return null;
                }
            }
            try {
                return c80064cM252882a.mo216728b(this.f330733c);
            } catch (GeneralSecurityException | ProviderException e15) {
                if (zM252881e) {
                    throw new KeyStoreException(String.format("the master key %s exists but is unusable", this.f330733c), e15);
                }
                Log.w(C80062a.f330727d, "cannot use Android Keystore, it'll be disabled", e15);
                return null;
            }
        }

        /* renamed from: h */
        public b m252871h(C69391g c69391g) {
            this.f330736f = c69391g;
            return this;
        }

        /* renamed from: i */
        public b m252872i(String str) {
            if (!str.startsWith("android-keystore://")) {
                throw new IllegalArgumentException("key URI must start with android-keystore://");
            }
            if (!this.f330735e) {
                throw new IllegalArgumentException("cannot call withMasterKeyUri() after calling doNotUseKeystore()");
            }
            this.f330733c = str;
            return this;
        }

        /* renamed from: j */
        public b m252873j(Context context, String str, String str2) throws IOException {
            if (context == null) {
                throw new IllegalArgumentException("need an Android context");
            }
            if (str == null) {
                throw new IllegalArgumentException("need a keyset name");
            }
            this.f330731a = new C80065d(context, str, str2);
            this.f330732b = new C80066e(context, str, str2);
            return this;
        }
    }

    /* renamed from: d */
    public static boolean m252862d() {
        return true;
    }

    /* renamed from: c */
    public synchronized C69393i m252863c() throws GeneralSecurityException {
        return this.f330730c.m216719c();
    }

    public C80062a(b bVar) throws GeneralSecurityException, IOException {
        this.f330728a = bVar.f330732b;
        this.f330729b = bVar.f330734d;
        this.f330730c = bVar.f330738h;
    }
}
