package an3;

import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.KeyPairGenerator;
import java.security.MessageDigest;
import java.security.Provider;
import java.security.Signature;
import javax.crypto.Cipher;
import javax.crypto.KeyAgreement;
import javax.crypto.Mac;

/* compiled from: EngineWrapper.java */
/* renamed from: an3.n */
/* loaded from: classes10.dex */
public interface InterfaceC1439n<T> {

    /* compiled from: EngineWrapper.java */
    /* renamed from: an3.n$a */
    public static class a implements InterfaceC1439n<Cipher> {
        @Override // an3.InterfaceC1439n
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Cipher mo4561a(String str, Provider provider) throws GeneralSecurityException {
            return provider == null ? Cipher.getInstance(str) : Cipher.getInstance(str, provider);
        }
    }

    /* compiled from: EngineWrapper.java */
    /* renamed from: an3.n$b */
    public static class b implements InterfaceC1439n<KeyAgreement> {
        @Override // an3.InterfaceC1439n
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public KeyAgreement mo4561a(String str, Provider provider) throws GeneralSecurityException {
            return provider == null ? KeyAgreement.getInstance(str) : KeyAgreement.getInstance(str, provider);
        }
    }

    /* compiled from: EngineWrapper.java */
    /* renamed from: an3.n$c */
    public static class c implements InterfaceC1439n<KeyFactory> {
        @Override // an3.InterfaceC1439n
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public KeyFactory mo4561a(String str, Provider provider) throws GeneralSecurityException {
            return provider == null ? KeyFactory.getInstance(str) : KeyFactory.getInstance(str, provider);
        }
    }

    /* compiled from: EngineWrapper.java */
    /* renamed from: an3.n$d */
    public static class d implements InterfaceC1439n<KeyPairGenerator> {
        @Override // an3.InterfaceC1439n
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public KeyPairGenerator mo4561a(String str, Provider provider) throws GeneralSecurityException {
            return provider == null ? KeyPairGenerator.getInstance(str) : KeyPairGenerator.getInstance(str, provider);
        }
    }

    /* compiled from: EngineWrapper.java */
    /* renamed from: an3.n$e */
    public static class e implements InterfaceC1439n<Mac> {
        @Override // an3.InterfaceC1439n
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Mac mo4561a(String str, Provider provider) throws GeneralSecurityException {
            return provider == null ? Mac.getInstance(str) : Mac.getInstance(str, provider);
        }
    }

    /* compiled from: EngineWrapper.java */
    /* renamed from: an3.n$f */
    public static class f implements InterfaceC1439n<MessageDigest> {
        @Override // an3.InterfaceC1439n
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public MessageDigest mo4561a(String str, Provider provider) throws GeneralSecurityException {
            return provider == null ? MessageDigest.getInstance(str) : MessageDigest.getInstance(str, provider);
        }
    }

    /* compiled from: EngineWrapper.java */
    /* renamed from: an3.n$g */
    public static class g implements InterfaceC1439n<Signature> {
        @Override // an3.InterfaceC1439n
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Signature mo4561a(String str, Provider provider) throws GeneralSecurityException {
            return provider == null ? Signature.getInstance(str) : Signature.getInstance(str, provider);
        }
    }

    /* renamed from: a */
    T mo4561a(String str, Provider provider) throws GeneralSecurityException;
}
