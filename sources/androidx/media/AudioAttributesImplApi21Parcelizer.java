package androidx.media;

import android.media.AudioAttributes;
import androidx.versionedparcelable.VersionedParcel;

/* loaded from: classes.dex */
public class AudioAttributesImplApi21Parcelizer {
    public static AudioAttributesImplApi21 read(VersionedParcel versionedParcel) {
        AudioAttributesImplApi21 audioAttributesImplApi21 = new AudioAttributesImplApi21();
        audioAttributesImplApi21.f22678a = (AudioAttributes) versionedParcel.m23146r(audioAttributesImplApi21.f22678a, 1);
        audioAttributesImplApi21.f22679b = versionedParcel.m23144p(audioAttributesImplApi21.f22679b, 2);
        return audioAttributesImplApi21;
    }

    public static void write(AudioAttributesImplApi21 audioAttributesImplApi21, VersionedParcel versionedParcel) {
        versionedParcel.m23152x(false, false);
        versionedParcel.m23122H(audioAttributesImplApi21.f22678a, 1);
        versionedParcel.m23120F(audioAttributesImplApi21.f22679b, 2);
    }
}
