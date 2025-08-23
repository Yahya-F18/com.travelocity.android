package sb;

import android.security.keystore.KeyGenParameterSpec;
import android.util.Base64;
import com.google.android.gms.stats.CodePackage;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.UnrecoverableKeyException;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.KeyGenerator;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* renamed from: sb.b */
/* loaded from: classes12.dex */
public abstract class AbstractC68138b {

    /* renamed from: a */
    public static final KeyStore f272540a;

    static {
        KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
        keyStore.load(null);
        Intrinsics.checkNotNullExpressionValue(keyStore, "apply(...)");
        f272540a = keyStore;
        if (keyStore.containsAlias("MICS_KEY_ALIAS")) {
            return;
        }
        KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", "AndroidKeyStore");
        KeyGenParameterSpec.Builder builder = new KeyGenParameterSpec.Builder("MICS_KEY_ALIAS", 3);
        builder.setBlockModes(CodePackage.GCM);
        builder.setEncryptionPaddings("NoPadding");
        KeyGenParameterSpec keyGenParameterSpecBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(keyGenParameterSpecBuild, "build(...)");
        keyGenerator.init(keyGenParameterSpecBuild);
        keyGenerator.generateKey();
    }

    /* renamed from: a */
    public static String m213838a(String str) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, UnrecoverableKeyException, InvalidKeyException, KeyStoreException, InvalidAlgorithmParameterException {
        if (str == null) {
            return null;
        }
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        byte[] bArrDecode = Base64.decode(str, 0);
        Intrinsics.m123812g(bArrDecode);
        byte[] bArrM123159q = ArraysKt___ArraysJvmKt.m123159q(bArrDecode, 0, 12);
        byte[] bArrM123159q2 = ArraysKt___ArraysJvmKt.m123159q(bArrDecode, 12, bArrDecode.length);
        Key key = f272540a.getKey("MICS_KEY_ALIAS", null);
        Intrinsics.m123813h(key, "null cannot be cast to non-null type javax.crypto.SecretKey");
        cipher.init(2, (SecretKey) key, new GCMParameterSpec(128, bArrM123159q));
        byte[] bArrDoFinal = cipher.doFinal(bArrM123159q2);
        Intrinsics.m123812g(bArrDoFinal);
        return new String(bArrDoFinal, Charsets.UTF_8);
    }
}
