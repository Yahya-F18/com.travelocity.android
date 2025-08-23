package androidx.media;

import androidx.versionedparcelable.VersionedParcel;

/* loaded from: classes.dex */
public class AudioAttributesImplBaseParcelizer {
    public static AudioAttributesImplBase read(VersionedParcel versionedParcel) {
        AudioAttributesImplBase audioAttributesImplBase = new AudioAttributesImplBase();
        audioAttributesImplBase.f22680a = versionedParcel.m23144p(audioAttributesImplBase.f22680a, 1);
        audioAttributesImplBase.f22681b = versionedParcel.m23144p(audioAttributesImplBase.f22681b, 2);
        audioAttributesImplBase.f22682c = versionedParcel.m23144p(audioAttributesImplBase.f22682c, 3);
        audioAttributesImplBase.f22683d = versionedParcel.m23144p(audioAttributesImplBase.f22683d, 4);
        return audioAttributesImplBase;
    }

    public static void write(AudioAttributesImplBase audioAttributesImplBase, VersionedParcel versionedParcel) {
        versionedParcel.m23152x(false, false);
        versionedParcel.m23120F(audioAttributesImplBase.f22680a, 1);
        versionedParcel.m23120F(audioAttributesImplBase.f22681b, 2);
        versionedParcel.m23120F(audioAttributesImplBase.f22682c, 3);
        versionedParcel.m23120F(audioAttributesImplBase.f22683d, 4);
    }
}
