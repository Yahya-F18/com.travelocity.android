package androidx.media;

import android.media.AudioAttributes;
import androidx.versionedparcelable.VersionedParcel;

/* loaded from: classes.dex */
public class AudioAttributesImplApi26Parcelizer {
    public static AudioAttributesImplApi26 read(VersionedParcel versionedParcel) {
        AudioAttributesImplApi26 audioAttributesImplApi26 = new AudioAttributesImplApi26();
        audioAttributesImplApi26.f22678a = (AudioAttributes) versionedParcel.m23146r(audioAttributesImplApi26.f22678a, 1);
        audioAttributesImplApi26.f22679b = versionedParcel.m23144p(audioAttributesImplApi26.f22679b, 2);
        return audioAttributesImplApi26;
    }

    public static void write(AudioAttributesImplApi26 audioAttributesImplApi26, VersionedParcel versionedParcel) {
        versionedParcel.m23152x(false, false);
        versionedParcel.m23122H(audioAttributesImplApi26.f22678a, 1);
        versionedParcel.m23120F(audioAttributesImplApi26.f22679b, 2);
    }
}
