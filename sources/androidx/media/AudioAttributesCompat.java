package androidx.media;

import android.media.AudioAttributes;
import android.util.SparseIntArray;
import androidx.annotation.NonNull;
import p233f8.InterfaceC26513c;

/* loaded from: classes.dex */
public class AudioAttributesCompat implements InterfaceC26513c {

    /* renamed from: b */
    public static final SparseIntArray f22674b;

    /* renamed from: c */
    public static boolean f22675c;

    /* renamed from: d */
    public static final int[] f22676d;

    /* renamed from: a */
    public AudioAttributesImpl f22677a;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f22674b = sparseIntArray;
        sparseIntArray.put(5, 1);
        sparseIntArray.put(6, 2);
        sparseIntArray.put(7, 2);
        sparseIntArray.put(8, 1);
        sparseIntArray.put(9, 1);
        sparseIntArray.put(10, 1);
        f22676d = new int[]{0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 16};
    }

    public AudioAttributesCompat() {
    }

    /* renamed from: a */
    public static int m18817a(boolean z14, int i14, int i15) {
        if ((i14 & 1) == 1) {
            return z14 ? 1 : 7;
        }
        if ((i14 & 4) == 4) {
            return z14 ? 0 : 6;
        }
        switch (i15) {
            case 0:
            case 1:
            case 12:
            case 14:
            case 16:
                return 3;
            case 2:
                return 0;
            case 3:
                return z14 ? 0 : 8;
            case 4:
                return 4;
            case 5:
            case 7:
            case 8:
            case 9:
            case 10:
                return 5;
            case 6:
                return 2;
            case 11:
                return 10;
            case 13:
                return 1;
            case 15:
            default:
                if (!z14) {
                    return 3;
                }
                throw new IllegalArgumentException("Unknown usage value " + i15 + " in audio attributes");
        }
    }

    /* renamed from: b */
    public static String m18818b(int i14) {
        switch (i14) {
            case 0:
                return "USAGE_UNKNOWN";
            case 1:
                return "USAGE_MEDIA";
            case 2:
                return "USAGE_VOICE_COMMUNICATION";
            case 3:
                return "USAGE_VOICE_COMMUNICATION_SIGNALLING";
            case 4:
                return "USAGE_ALARM";
            case 5:
                return "USAGE_NOTIFICATION";
            case 6:
                return "USAGE_NOTIFICATION_RINGTONE";
            case 7:
                return "USAGE_NOTIFICATION_COMMUNICATION_REQUEST";
            case 8:
                return "USAGE_NOTIFICATION_COMMUNICATION_INSTANT";
            case 9:
                return "USAGE_NOTIFICATION_COMMUNICATION_DELAYED";
            case 10:
                return "USAGE_NOTIFICATION_EVENT";
            case 11:
                return "USAGE_ASSISTANCE_ACCESSIBILITY";
            case 12:
                return "USAGE_ASSISTANCE_NAVIGATION_GUIDANCE";
            case 13:
                return "USAGE_ASSISTANCE_SONIFICATION";
            case 14:
                return "USAGE_GAME";
            case 15:
            default:
                return "unknown usage " + i14;
            case 16:
                return "USAGE_ASSISTANT";
        }
    }

    /* renamed from: c */
    public static AudioAttributesCompat m18819c(@NonNull Object obj) {
        if (f22675c) {
            return null;
        }
        return new AudioAttributesCompat(new AudioAttributesImplApi26((AudioAttributes) obj));
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AudioAttributesCompat)) {
            return false;
        }
        AudioAttributesCompat audioAttributesCompat = (AudioAttributesCompat) obj;
        AudioAttributesImpl audioAttributesImpl = this.f22677a;
        return audioAttributesImpl == null ? audioAttributesCompat.f22677a == null : audioAttributesImpl.equals(audioAttributesCompat.f22677a);
    }

    public int hashCode() {
        return this.f22677a.hashCode();
    }

    public String toString() {
        return this.f22677a.toString();
    }

    public AudioAttributesCompat(AudioAttributesImpl audioAttributesImpl) {
        this.f22677a = audioAttributesImpl;
    }
}
