package ho3;

import android.util.Base64;
import androidx.annotation.NonNull;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.UUID;

/* compiled from: RandomFidGenerator.java */
/* renamed from: ho3.l */
/* loaded from: classes10.dex */
public class C32563l {

    /* renamed from: a */
    public static final byte f122380a = Byte.parseByte("01110000", 2);

    /* renamed from: b */
    public static final byte f122381b = Byte.parseByte("00001111", 2);

    /* renamed from: b */
    public static String m96412b(byte[] bArr) {
        return new String(Base64.encode(bArr, 11), Charset.defaultCharset()).substring(0, 22);
    }

    /* renamed from: c */
    public static byte[] m96413c(UUID uuid, byte[] bArr) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        byteBufferWrap.putLong(uuid.getMostSignificantBits());
        byteBufferWrap.putLong(uuid.getLeastSignificantBits());
        return byteBufferWrap.array();
    }

    @NonNull
    /* renamed from: a */
    public String m96414a() {
        byte[] bArrM96413c = m96413c(UUID.randomUUID(), new byte[17]);
        byte b14 = bArrM96413c[0];
        bArrM96413c[16] = b14;
        bArrM96413c[0] = (byte) ((b14 & f122381b) | f122380a);
        return m96412b(bArrM96413c);
    }
}
