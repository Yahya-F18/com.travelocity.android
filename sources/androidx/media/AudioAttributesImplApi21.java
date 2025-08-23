package androidx.media;

import android.media.AudioAttributes;
import androidx.annotation.NonNull;

/* loaded from: classes.dex */
public class AudioAttributesImplApi21 implements AudioAttributesImpl {

    /* renamed from: a */
    public AudioAttributes f22678a;

    /* renamed from: b */
    public int f22679b;

    public AudioAttributesImplApi21() {
        this.f22679b = -1;
    }

    public boolean equals(Object obj) {
        if (obj instanceof AudioAttributesImplApi21) {
            return this.f22678a.equals(((AudioAttributesImplApi21) obj).f22678a);
        }
        return false;
    }

    public int hashCode() {
        return this.f22678a.hashCode();
    }

    @NonNull
    public String toString() {
        return "AudioAttributesCompat: audioattributes=" + this.f22678a;
    }

    public AudioAttributesImplApi21(AudioAttributes audioAttributes, int i14) {
        this.f22678a = audioAttributes;
        this.f22679b = i14;
    }
}
