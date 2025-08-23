package pk3;

import androidx.annotation.NonNull;
import java.util.Arrays;
import mk3.C52410c;

/* compiled from: EncodedPayload.java */
/* renamed from: pk3.h */
/* loaded from: classes10.dex */
public final class C60504h {

    /* renamed from: a */
    public final C52410c f240611a;

    /* renamed from: b */
    public final byte[] f240612b;

    public C60504h(@NonNull C52410c c52410c, @NonNull byte[] bArr) {
        if (c52410c == null) {
            throw new NullPointerException("encoding is null");
        }
        if (bArr == null) {
            throw new NullPointerException("bytes is null");
        }
        this.f240611a = c52410c;
        this.f240612b = bArr;
    }

    /* renamed from: a */
    public byte[] m189033a() {
        return this.f240612b;
    }

    /* renamed from: b */
    public C52410c m189034b() {
        return this.f240611a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C60504h)) {
            return false;
        }
        C60504h c60504h = (C60504h) obj;
        if (this.f240611a.equals(c60504h.f240611a)) {
            return Arrays.equals(this.f240612b, c60504h.f240612b);
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(this.f240612b) ^ ((this.f240611a.hashCode() ^ 1000003) * 1000003);
    }

    public String toString() {
        return "EncodedPayload{encoding=" + this.f240611a + ", bytes=[...]}";
    }
}
