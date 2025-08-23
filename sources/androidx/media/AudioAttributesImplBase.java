package androidx.media;

import androidx.annotation.NonNull;
import java.util.Arrays;

/* loaded from: classes.dex */
public class AudioAttributesImplBase implements AudioAttributesImpl {

    /* renamed from: a */
    public int f22680a = 0;

    /* renamed from: b */
    public int f22681b = 0;

    /* renamed from: c */
    public int f22682c = 0;

    /* renamed from: d */
    public int f22683d = -1;

    /* renamed from: a */
    public int m18820a() {
        return this.f22681b;
    }

    /* renamed from: b */
    public int m18821b() {
        int i14 = this.f22682c;
        int iM18822c = m18822c();
        if (iM18822c == 6) {
            i14 |= 4;
        } else if (iM18822c == 7) {
            i14 |= 1;
        }
        return i14 & 273;
    }

    /* renamed from: c */
    public int m18822c() {
        int i14 = this.f22683d;
        return i14 != -1 ? i14 : AudioAttributesCompat.m18817a(false, this.f22682c, this.f22680a);
    }

    /* renamed from: d */
    public int m18823d() {
        return this.f22680a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AudioAttributesImplBase)) {
            return false;
        }
        AudioAttributesImplBase audioAttributesImplBase = (AudioAttributesImplBase) obj;
        return this.f22681b == audioAttributesImplBase.m18820a() && this.f22682c == audioAttributesImplBase.m18821b() && this.f22680a == audioAttributesImplBase.m18823d() && this.f22683d == audioAttributesImplBase.f22683d;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f22681b), Integer.valueOf(this.f22682c), Integer.valueOf(this.f22680a), Integer.valueOf(this.f22683d)});
    }

    @NonNull
    public String toString() {
        StringBuilder sb4 = new StringBuilder("AudioAttributesCompat:");
        if (this.f22683d != -1) {
            sb4.append(" stream=");
            sb4.append(this.f22683d);
            sb4.append(" derived");
        }
        sb4.append(" usage=");
        sb4.append(AudioAttributesCompat.m18818b(this.f22680a));
        sb4.append(" content=");
        sb4.append(this.f22681b);
        sb4.append(" flags=0x");
        sb4.append(Integer.toHexString(this.f22682c).toUpperCase());
        return sb4.toString();
    }
}
