package com.google.android.libraries.places.internal;

import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import java.io.Serializable;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41405k;
import org.jetbrains.annotations.NotNull;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
@Metadata(m122959d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0010\u0005\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0016\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002:\u0001vB\u0011\b\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0017\u0010\u0011J\r\u0010\u0018\u001a\u00020\u0000¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\u0000¢\u0006\u0004\b\u001a\u0010\u0019J\r\u0010\u001b\u001a\u00020\u0000¢\u0006\u0004\b\u001b\u0010\u0019J\r\u0010\u001c\u001a\u00020\u0000¢\u0006\u0004\b\u001c\u0010\u0019J\u0017\u0010 \u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u000fH\u0010¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020\u00002\u0006\u0010!\u001a\u00020\u0000H\u0016¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u00020\u00002\u0006\u0010!\u001a\u00020\u0000H\u0016¢\u0006\u0004\b$\u0010#J\u0017\u0010%\u001a\u00020\u00002\u0006\u0010!\u001a\u00020\u0000H\u0016¢\u0006\u0004\b%\u0010#J\u001f\u0010(\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u000f2\u0006\u0010!\u001a\u00020\u0000H\u0010¢\u0006\u0004\b&\u0010'J\u000f\u0010)\u001a\u00020\u000fH\u0016¢\u0006\u0004\b)\u0010\u0011J\u000f\u0010*\u001a\u00020\u000fH\u0016¢\u0006\u0004\b*\u0010\u0011J\u000f\u0010+\u001a\u00020\u0000H\u0016¢\u0006\u0004\b+\u0010\u0019J\u000f\u0010,\u001a\u00020\u0000H\u0016¢\u0006\u0004\b,\u0010\u0019J#\u0010/\u001a\u00020\u00002\b\b\u0002\u0010-\u001a\u00020\f2\b\b\u0002\u0010.\u001a\u00020\fH\u0017¢\u0006\u0004\b/\u00100J\u0017\u00105\u001a\u0002022\u0006\u00101\u001a\u00020\fH\u0010¢\u0006\u0004\b3\u00104J\u0018\u00108\u001a\u0002022\u0006\u00106\u001a\u00020\fH\u0087\u0002¢\u0006\u0004\b7\u00104J\u000f\u0010:\u001a\u00020\fH\u0010¢\u0006\u0004\b9\u0010\u000eJ\u000f\u0010;\u001a\u00020\u0003H\u0016¢\u0006\u0004\b;\u0010<J\u000f\u0010>\u001a\u00020\u0003H\u0010¢\u0006\u0004\b=\u0010<J\u000f\u0010@\u001a\u00020?H\u0016¢\u0006\u0004\b@\u0010AJ\u0017\u0010E\u001a\u00020D2\u0006\u0010C\u001a\u00020BH\u0016¢\u0006\u0004\bE\u0010FJ'\u0010E\u001a\u00020D2\u0006\u0010H\u001a\u00020G2\u0006\u0010I\u001a\u00020\f2\u0006\u0010J\u001a\u00020\fH\u0010¢\u0006\u0004\bK\u0010LJ/\u0010N\u001a\u00020\t2\u0006\u0010I\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u00002\u0006\u0010M\u001a\u00020\f2\u0006\u0010J\u001a\u00020\fH\u0016¢\u0006\u0004\bN\u0010OJ/\u0010N\u001a\u00020\t2\u0006\u0010I\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010M\u001a\u00020\f2\u0006\u0010J\u001a\u00020\fH\u0016¢\u0006\u0004\bN\u0010PJ3\u0010S\u001a\u00020D2\b\b\u0002\u0010I\u001a\u00020\f2\u0006\u0010Q\u001a\u00020\u00032\b\b\u0002\u0010R\u001a\u00020\f2\u0006\u0010J\u001a\u00020\fH\u0016¢\u0006\u0004\bS\u0010TJ\u0015\u0010V\u001a\u00020\t2\u0006\u0010U\u001a\u00020\u0000¢\u0006\u0004\bV\u0010WJ\u0015\u0010V\u001a\u00020\t2\u0006\u0010U\u001a\u00020\u0003¢\u0006\u0004\bV\u0010XJ\u0015\u0010Z\u001a\u00020\t2\u0006\u0010Y\u001a\u00020\u0000¢\u0006\u0004\bZ\u0010WJ\u0015\u0010Z\u001a\u00020\t2\u0006\u0010Y\u001a\u00020\u0003¢\u0006\u0004\bZ\u0010XJ!\u0010\\\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010[\u001a\u00020\fH\u0007¢\u0006\u0004\b\\\u0010]J!\u0010\\\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010[\u001a\u00020\fH\u0017¢\u0006\u0004\b\\\u0010^J!\u0010_\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010[\u001a\u00020\fH\u0007¢\u0006\u0004\b_\u0010]J!\u0010_\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010[\u001a\u00020\fH\u0017¢\u0006\u0004\b_\u0010^J\u0018\u0010`\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u0000H\u0096\u0002¢\u0006\u0004\b`\u0010aJ\u0017\u0010d\u001a\u00020D2\u0006\u0010c\u001a\u00020bH\u0002¢\u0006\u0004\bd\u0010eJ\u0017\u0010g\u001a\u00020D2\u0006\u0010C\u001a\u00020fH\u0002¢\u0006\u0004\bg\u0010hJ\u0017\u00107\u001a\u0002022\u0006\u00106\u001a\u00020\fH\u0007¢\u0006\u0004\bi\u00104J\u000f\u0010k\u001a\u00020\fH\u0007¢\u0006\u0004\bj\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u00038\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0004\u0010l\u001a\u0004\bm\u0010<R\"\u0010\r\u001a\u00020\f8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\r\u0010n\u001a\u0004\bo\u0010\u000e\"\u0004\bp\u0010qR$\u0010\u0012\u001a\u0004\u0018\u00010\u000f8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010r\u001a\u0004\bs\u0010\u0011\"\u0004\bt\u0010uR\u0011\u0010k\u001a\u00020\f8G¢\u0006\u0006\u001a\u0004\bk\u0010\u000e¨\u0006w"}, m122960d2 = {"Lokio/ByteString;", "Ljava/io/Serializable;", "", "", "data", "<init>", "([B)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "utf8", "Ljava/nio/charset/Charset;", "charset", "string", "(Ljava/nio/charset/Charset;)Ljava/lang/String;", "base64", "md5", "()Lokio/ByteString;", "sha1", "sha256", "sha512", "algorithm", "digest$third_party_java_src_okio_okio_jvm", "(Ljava/lang/String;)Lokio/ByteString;", "digest", Element.JSON_PROPERTY_KEY, "hmacSha1", "(Lokio/ByteString;)Lokio/ByteString;", "hmacSha256", "hmacSha512", "hmac$third_party_java_src_okio_okio_jvm", "(Ljava/lang/String;Lokio/ByteString;)Lokio/ByteString;", "hmac", "base64Url", "hex", "toAsciiLowercase", "toAsciiUppercase", "beginIndex", "endIndex", "substring", "(II)Lokio/ByteString;", "pos", "", "internalGet$third_party_java_src_okio_okio_jvm", "(I)B", "internalGet", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "getByte", "get", "getSize$third_party_java_src_okio_okio_jvm", "getSize", "toByteArray", "()[B", "internalArray$third_party_java_src_okio_okio_jvm", "internalArray", "Ljava/nio/ByteBuffer;", "asByteBuffer", "()Ljava/nio/ByteBuffer;", "Ljava/io/OutputStream;", "out", "", "write", "(Ljava/io/OutputStream;)V", "Lokio/Buffer;", "buffer", "offset", "byteCount", "write$third_party_java_src_okio_okio_jvm", "(Lokio/Buffer;II)V", "otherOffset", "rangeEquals", "(ILokio/ByteString;II)Z", "(I[BII)Z", "target", "targetOffset", "copyInto", "(I[BII)V", "prefix", "startsWith", "(Lokio/ByteString;)Z", "([B)Z", "suffix", "endsWith", "fromIndex", "indexOf", "(Lokio/ByteString;I)I", "([BI)I", "lastIndexOf", "compareTo", "(Lokio/ByteString;)I", "Ljava/io/ObjectInputStream;", "in", "readObject", "(Ljava/io/ObjectInputStream;)V", "Ljava/io/ObjectOutputStream;", "writeObject", "(Ljava/io/ObjectOutputStream;)V", "-deprecated_getByte", "-deprecated_size", "size", "[B", "getData$third_party_java_src_okio_okio_jvm", "I", "getHashCode$third_party_java_src_okio_okio_jvm", "setHashCode$third_party_java_src_okio_okio_jvm", "(I)V", "Ljava/lang/String;", "getUtf8$third_party_java_src_okio_okio_jvm", "setUtf8$third_party_java_src_okio_okio_jvm", "(Ljava/lang/String;)V", "Companion", "third_party.java_src.okio_okio-jvm"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes10.dex */
public class zzboz implements Serializable, Comparable {

    @JvmField
    @NotNull
    public static final zzboz zza = new zzboz(new byte[0]);

    @NotNull
    private final byte[] zzb;
    private transient int zzc;
    private transient String zzd;

    public zzboz(@NotNull byte[] data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.zzb = data;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        zzboz other = (zzboz) obj;
        Intrinsics.checkNotNullParameter(other, "other");
        int iZzj = zzj();
        int iZzj2 = other.zzj();
        int iMin = Math.min(iZzj, iZzj2);
        for (int i14 = 0; i14 < iMin; i14++) {
            int iZzi = zzi(i14) & 255;
            int iZzi2 = other.zzi(i14) & 255;
            if (iZzi != iZzi2) {
                return iZzi >= iZzi2 ? 1 : -1;
            }
        }
        if (iZzj == iZzj2) {
            return 0;
        }
        return iZzj >= iZzj2 ? 1 : -1;
    }

    public boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        if (other instanceof zzboz) {
            zzboz zzbozVar = (zzboz) other;
            int iZzj = zzbozVar.zzj();
            byte[] bArr = this.zzb;
            int length = bArr.length;
            return iZzj == length && zzbozVar.zzo(0, bArr, 0, length);
        }
        return false;
    }

    public int hashCode() {
        int i14 = this.zzc;
        if (i14 != 0) {
            return i14;
        }
        int iHashCode = Arrays.hashCode(this.zzb);
        this.zzc = iHashCode;
        return iHashCode;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x002a, code lost:
    
        r6 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x00a6, code lost:
    
        r6 = -1;
     */
    @org.jetbrains.annotations.NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String toString() {
        /*
            Method dump skipped, instructions count: 624
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.libraries.places.internal.zzboz.toString():java.lang.String");
    }

    @NotNull
    /* renamed from: zza, reason: from getter */
    public final byte[] getZzb() {
        return this.zzb;
    }

    /* renamed from: zzb, reason: from getter */
    public final int getZzc() {
        return this.zzc;
    }

    public final void zzc(int i14) {
        this.zzc = i14;
    }

    public final void zzd(String str) {
        this.zzd = str;
    }

    @NotNull
    public final String zze() {
        String str = this.zzd;
        if (str != null) {
            return str;
        }
        String strZza = zzbpo.zza(zzl());
        this.zzd = strZza;
        return strZza;
    }

    @NotNull
    public final String zzf() {
        return zzboq.zza(this.zzb, null, 1, null);
    }

    @NotNull
    public String zzg() {
        byte[] bArr = this.zzb;
        int length = bArr.length;
        char[] cArr = new char[length + length];
        int i14 = 0;
        for (byte b14 : bArr) {
            cArr[i14] = zzbpq.zza()[(b14 >> 4) & 15];
            cArr[i14 + 1] = zzbpq.zza()[b14 & 15];
            i14 += 2;
        }
        return C41405k.m130414s(cArr);
    }

    @NotNull
    public zzboz zzh() {
        int i14 = 0;
        while (true) {
            byte[] bArr = this.zzb;
            int length = bArr.length;
            if (i14 >= length) {
                return this;
            }
            int i15 = i14 + 1;
            byte b14 = bArr[i14];
            if (b14 >= 65 && b14 <= 90) {
                byte[] bArrCopyOf = Arrays.copyOf(bArr, length);
                Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
                bArrCopyOf[i14] = (byte) (b14 + 32);
                while (i15 < bArrCopyOf.length) {
                    int i16 = i15 + 1;
                    byte b15 = bArrCopyOf[i15];
                    if (b15 >= 65 && b15 <= 90) {
                        bArrCopyOf[i15] = (byte) (b15 + 32);
                    }
                    i15 = i16;
                }
                return new zzboz(bArrCopyOf);
            }
            i14 = i15;
        }
    }

    public byte zzi(int i14) {
        return this.zzb[i14];
    }

    public int zzj() {
        return this.zzb.length;
    }

    @NotNull
    public byte[] zzk() {
        byte[] bArr = this.zzb;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
        return bArrCopyOf;
    }

    @NotNull
    public byte[] zzl() {
        return this.zzb;
    }

    public void zzm(@NotNull zzbov buffer, int i14, int i15) {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        int i16 = zzbpq.zza;
        Intrinsics.checkNotNullParameter(this, "<this>");
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        buffer.zzz(this.zzb, 0, i15);
    }

    public boolean zzn(int i14, @NotNull zzboz other, int i15, int i16) {
        Intrinsics.checkNotNullParameter(other, "other");
        return other.zzo(0, this.zzb, 0, i16);
    }

    public boolean zzo(int i14, @NotNull byte[] other, int i15, int i16) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (i14 < 0) {
            return false;
        }
        byte[] bArr = this.zzb;
        return i14 <= bArr.length - i16 && i15 >= 0 && i15 <= other.length - i16 && zzbor.zzb(bArr, i14, other, i15, i16);
    }

    public final boolean zzp(@NotNull zzboz prefix) {
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        return zzn(0, prefix, 0, prefix.zzb.length);
    }
}
