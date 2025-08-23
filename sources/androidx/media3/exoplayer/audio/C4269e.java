package androidx.media3.exoplayer.audio;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioDeviceInfo;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.AudioProfile;
import android.media.AudioTrack;
import android.net.Uri;
import android.provider.Settings;
import android.util.Pair;
import android.util.SparseArray;
import androidx.media3.common.C4165a;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4197k0;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import nm3.AbstractC55477b2;
import nm3.AbstractC55507l0;
import nm3.AbstractC55510m0;
import nm3.AbstractC55519p0;
import p200e5.C24001d;
import p200e5.C24025v;
import qm3.C62655e;

/* compiled from: AudioCapabilities.java */
/* renamed from: androidx.media3.exoplayer.audio.e */
/* loaded from: classes.dex */
public final class C4269e {

    /* renamed from: c */
    public static final C4269e f23412c = new C4269e(AbstractC55507l0.m172889B(e.f23417d));

    /* renamed from: d */
    @SuppressLint({"InlinedApi"})
    public static final AbstractC55507l0<Integer> f23413d = AbstractC55507l0.m172891D(2, 5, 6);

    /* renamed from: e */
    public static final AbstractC55510m0<Integer, Integer> f23414e = new AbstractC55510m0.a().m172937f(5, 6).m172937f(17, 6).m172937f(7, 6).m172937f(30, 10).m172937f(18, 6).m172937f(6, 8).m172937f(8, 8).m172937f(14, 8).m172934c();

    /* renamed from: a */
    public final SparseArray<e> f23415a;

    /* renamed from: b */
    public final int f23416b;

    /* compiled from: AudioCapabilities.java */
    /* renamed from: androidx.media3.exoplayer.audio.e$b */
    public static final class b {
        /* renamed from: a */
        private static AbstractC55519p0<Integer> m19743a() {
            AbstractC55519p0.a aVarMo172987i = new AbstractC55519p0.a().mo172987i(8, 7);
            int i14 = C4197k0.f23020a;
            if (i14 >= 31) {
                aVarMo172987i.mo172987i(26, 27);
            }
            if (i14 >= 33) {
                aVarMo172987i.mo172869a(30);
            }
            return aVarMo172987i.mo172990l();
        }

        /* renamed from: b */
        public static boolean m19744b(AudioManager audioManager, C4275h c4275h) {
            AudioDeviceInfo[] devices = c4275h == null ? ((AudioManager) C4176a.m19074e(audioManager)).getDevices(2) : new AudioDeviceInfo[]{c4275h.f23423a};
            AbstractC55519p0<Integer> abstractC55519p0M19743a = m19743a();
            for (AudioDeviceInfo audioDeviceInfo : devices) {
                if (abstractC55519p0M19743a.contains(Integer.valueOf(audioDeviceInfo.getType()))) {
                    return true;
                }
            }
            return false;
        }
    }

    /* compiled from: AudioCapabilities.java */
    /* renamed from: androidx.media3.exoplayer.audio.e$c */
    public static final class c {
        /* renamed from: a */
        public static AbstractC55507l0<Integer> m19745a(C24001d c24001d) {
            AbstractC55507l0.a aVarM172898s = AbstractC55507l0.m172898s();
            AbstractC55477b2<Integer> it = C4269e.f23414e.keySet().iterator();
            while (it.hasNext()) {
                Integer next = it.next();
                int iIntValue = next.intValue();
                if (C4197k0.f23020a >= C4197k0.m19204K(iIntValue) && AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setChannelMask(12).setEncoding(iIntValue).setSampleRate(48000).build(), c24001d.m70550a().f84363a)) {
                    aVarM172898s.mo172869a(next);
                }
            }
            aVarM172898s.mo172869a(2);
            return aVarM172898s.m172910k();
        }

        /* renamed from: b */
        public static int m19746b(int i14, int i15, C24001d c24001d) {
            for (int i16 = 10; i16 > 0; i16--) {
                int iM19208M = C4197k0.m19208M(i16);
                if (iM19208M != 0 && AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setEncoding(i14).setSampleRate(i15).setChannelMask(iM19208M).build(), c24001d.m70550a().f84363a)) {
                    return i16;
                }
            }
            return 0;
        }
    }

    /* compiled from: AudioCapabilities.java */
    /* renamed from: androidx.media3.exoplayer.audio.e$d */
    public static final class d {
        /* renamed from: a */
        public static C4269e m19747a(AudioManager audioManager, C24001d c24001d) {
            return new C4269e(C4269e.m19733c(audioManager.getDirectProfilesForAttributes(c24001d.m70550a().f84363a)));
        }

        /* renamed from: b */
        public static C4275h m19748b(AudioManager audioManager, C24001d c24001d) {
            try {
                List audioDevicesForAttributes = ((AudioManager) C4176a.m19074e(audioManager)).getAudioDevicesForAttributes(c24001d.m70550a().f84363a);
                if (audioDevicesForAttributes.isEmpty()) {
                    return null;
                }
                return new C4275h((AudioDeviceInfo) audioDevicesForAttributes.get(0));
            } catch (RuntimeException unused) {
                return null;
            }
        }
    }

    /* renamed from: b */
    public static boolean m19732b() {
        if (C4197k0.f23020a < 17) {
            return false;
        }
        String str = C4197k0.f23022c;
        return "Amazon".equals(str) || "Xiaomi".equals(str);
    }

    @SuppressLint({"WrongConstant"})
    /* renamed from: c */
    public static AbstractC55507l0<e> m19733c(List<AudioProfile> list) {
        HashMap map = new HashMap();
        map.put(2, new HashSet(C62655e.m194979c(12)));
        for (int i14 = 0; i14 < list.size(); i14++) {
            AudioProfile audioProfileM19726a = C4261a.m19726a(list.get(i14));
            if (audioProfileM19726a.getEncapsulationType() != 1) {
                int format = audioProfileM19726a.getFormat();
                if (C4197k0.m19201I0(format) || f23414e.containsKey(Integer.valueOf(format))) {
                    if (map.containsKey(Integer.valueOf(format))) {
                        ((Set) C4176a.m19074e((Set) map.get(Integer.valueOf(format)))).addAll(C62655e.m194979c(audioProfileM19726a.getChannelMasks()));
                    } else {
                        map.put(Integer.valueOf(format), new HashSet(C62655e.m194979c(audioProfileM19726a.getChannelMasks())));
                    }
                }
            }
        }
        AbstractC55507l0.a aVarM172898s = AbstractC55507l0.m172898s();
        for (Map.Entry entry : map.entrySet()) {
            aVarM172898s.mo172869a(new e(((Integer) entry.getKey()).intValue(), (Set<Integer>) entry.getValue()));
        }
        return aVarM172898s.m172910k();
    }

    /* renamed from: d */
    public static AbstractC55507l0<e> m19734d(int[] iArr, int i14) {
        AbstractC55507l0.a aVarM172898s = AbstractC55507l0.m172898s();
        if (iArr == null) {
            iArr = new int[0];
        }
        for (int i15 : iArr) {
            aVarM172898s.mo172869a(new e(i15, i14));
        }
        return aVarM172898s.m172910k();
    }

    /* renamed from: e */
    public static C4269e m19735e(Context context, C24001d c24001d, AudioDeviceInfo audioDeviceInfo) {
        return m19737g(context, c24001d, (C4197k0.f23020a < 23 || audioDeviceInfo == null) ? null : new C4275h(audioDeviceInfo));
    }

    @SuppressLint({"InlinedApi"})
    /* renamed from: f */
    public static C4269e m19736f(Context context, Intent intent, C24001d c24001d, C4275h c4275h) {
        AudioManager audioManager = (AudioManager) C4176a.m19074e(context.getSystemService("audio"));
        if (c4275h == null) {
            c4275h = C4197k0.f23020a >= 33 ? d.m19748b(audioManager, c24001d) : null;
        }
        int i14 = C4197k0.f23020a;
        if (i14 >= 33 && (C4197k0.m19209M0(context) || C4197k0.m19195F0(context))) {
            return d.m19747a(audioManager, c24001d);
        }
        if (i14 >= 23 && b.m19744b(audioManager, c4275h)) {
            return f23412c;
        }
        AbstractC55519p0.a aVar = new AbstractC55519p0.a();
        aVar.mo172869a(2);
        if (m19732b() && Settings.Global.getInt(context.getContentResolver(), "external_surround_sound_enabled", 0) == 1) {
            aVar.mo172988j(f23413d);
        }
        if (i14 >= 29 && (C4197k0.m19209M0(context) || C4197k0.m19195F0(context))) {
            aVar.mo172988j(c.m19745a(c24001d));
            return new C4269e(m19734d(C62655e.m194987k(aVar.mo172990l()), 10));
        }
        if (intent == null || intent.getIntExtra("android.media.extra.AUDIO_PLUG_STATE", 0) != 1) {
            return new C4269e(m19734d(C62655e.m194987k(aVar.mo172990l()), 10));
        }
        int[] intArrayExtra = intent.getIntArrayExtra("android.media.extra.ENCODINGS");
        if (intArrayExtra != null) {
            aVar.mo172988j(C62655e.m194979c(intArrayExtra));
        }
        return new C4269e(m19734d(C62655e.m194987k(aVar.mo172990l()), intent.getIntExtra("android.media.extra.MAX_CHANNEL_COUNT", 10)));
    }

    @SuppressLint({"UnprotectedReceiver"})
    /* renamed from: g */
    public static C4269e m19737g(Context context, C24001d c24001d, C4275h c4275h) {
        return m19736f(context, context.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), c24001d, c4275h);
    }

    /* renamed from: h */
    public static int m19738h(int i14) {
        int i15 = C4197k0.f23020a;
        if (i15 <= 28) {
            if (i14 == 7) {
                i14 = 8;
            } else if (i14 == 3 || i14 == 4 || i14 == 5) {
                i14 = 6;
            }
        }
        if (i15 <= 26 && "fugu".equals(C4197k0.f23021b) && i14 == 1) {
            i14 = 2;
        }
        return C4197k0.m19208M(i14);
    }

    /* renamed from: j */
    public static Uri m19739j() {
        if (m19732b()) {
            return Settings.Global.getUriFor("external_surround_sound_enabled");
        }
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4269e)) {
            return false;
        }
        C4269e c4269e = (C4269e) obj;
        return C4197k0.m19293t(this.f23415a, c4269e.f23415a) && this.f23416b == c4269e.f23416b;
    }

    public int hashCode() {
        return this.f23416b + (C4197k0.m19296u(this.f23415a) * 31);
    }

    /* renamed from: i */
    public Pair<Integer, Integer> m19740i(C4165a c4165a, C24001d c24001d) {
        int iM70754f = C24025v.m70754f((String) C4176a.m19074e(c4165a.f22776l), c4165a.f22773i);
        if (!f23414e.containsKey(Integer.valueOf(iM70754f))) {
            return null;
        }
        if (iM70754f == 18 && !m19742l(18)) {
            iM70754f = 6;
        } else if ((iM70754f == 8 && !m19742l(8)) || (iM70754f == 30 && !m19742l(30))) {
            iM70754f = 7;
        }
        if (!m19742l(iM70754f)) {
            return null;
        }
        e eVar = (e) C4176a.m19074e(this.f23415a.get(iM70754f));
        int iM19750b = c4165a.f22789y;
        if (iM19750b == -1 || iM70754f == 18) {
            int i14 = c4165a.f22790z;
            if (i14 == -1) {
                i14 = 48000;
            }
            iM19750b = eVar.m19750b(i14, c24001d);
        } else if (!c4165a.f22776l.equals("audio/vnd.dts.uhd;profile=p2") || C4197k0.f23020a >= 33) {
            if (!eVar.m19751c(iM19750b)) {
                return null;
            }
        } else if (iM19750b > 10) {
            return null;
        }
        int iM19738h = m19738h(iM19750b);
        if (iM19738h == 0) {
            return null;
        }
        return Pair.create(Integer.valueOf(iM70754f), Integer.valueOf(iM19738h));
    }

    /* renamed from: k */
    public boolean m19741k(C4165a c4165a, C24001d c24001d) {
        return m19740i(c4165a, c24001d) != null;
    }

    /* renamed from: l */
    public boolean m19742l(int i14) {
        return C4197k0.m19287r(this.f23415a, i14);
    }

    public String toString() {
        return "AudioCapabilities[maxChannelCount=" + this.f23416b + ", audioProfiles=" + this.f23415a + "]";
    }

    public C4269e(List<e> list) {
        this.f23415a = new SparseArray<>();
        for (int i14 = 0; i14 < list.size(); i14++) {
            e eVar = list.get(i14);
            this.f23415a.put(eVar.f23418a, eVar);
        }
        int iMax = 0;
        for (int i15 = 0; i15 < this.f23415a.size(); i15++) {
            iMax = Math.max(iMax, this.f23415a.valueAt(i15).f23419b);
        }
        this.f23416b = iMax;
    }

    /* compiled from: AudioCapabilities.java */
    /* renamed from: androidx.media3.exoplayer.audio.e$e */
    public static final class e {

        /* renamed from: d */
        public static final e f23417d;

        /* renamed from: a */
        public final int f23418a;

        /* renamed from: b */
        public final int f23419b;

        /* renamed from: c */
        public final AbstractC55519p0<Integer> f23420c;

        static {
            f23417d = C4197k0.f23020a >= 33 ? new e(2, m19749a(10)) : new e(2, 10);
        }

        public e(int i14, Set<Integer> set) {
            this.f23418a = i14;
            AbstractC55519p0<Integer> abstractC55519p0M172983w = AbstractC55519p0.m172983w(set);
            this.f23420c = abstractC55519p0M172983w;
            AbstractC55477b2<Integer> it = abstractC55519p0M172983w.iterator();
            int iMax = 0;
            while (it.hasNext()) {
                iMax = Math.max(iMax, Integer.bitCount(it.next().intValue()));
            }
            this.f23419b = iMax;
        }

        /* renamed from: a */
        public static AbstractC55519p0<Integer> m19749a(int i14) {
            AbstractC55519p0.a aVar = new AbstractC55519p0.a();
            for (int i15 = 1; i15 <= i14; i15++) {
                aVar.mo172869a(Integer.valueOf(C4197k0.m19208M(i15)));
            }
            return aVar.mo172990l();
        }

        /* renamed from: b */
        public int m19750b(int i14, C24001d c24001d) {
            return this.f23420c != null ? this.f23419b : C4197k0.f23020a >= 29 ? c.m19746b(this.f23418a, i14, c24001d) : ((Integer) C4176a.m19074e(C4269e.f23414e.getOrDefault(Integer.valueOf(this.f23418a), 0))).intValue();
        }

        /* renamed from: c */
        public boolean m19751c(int i14) {
            if (this.f23420c == null) {
                return i14 <= this.f23419b;
            }
            int iM19208M = C4197k0.m19208M(i14);
            if (iM19208M == 0) {
                return false;
            }
            return this.f23420c.contains(Integer.valueOf(iM19208M));
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof e)) {
                return false;
            }
            e eVar = (e) obj;
            return this.f23418a == eVar.f23418a && this.f23419b == eVar.f23419b && C4197k0.m19242c(this.f23420c, eVar.f23420c);
        }

        public int hashCode() {
            int i14 = ((this.f23418a * 31) + this.f23419b) * 31;
            AbstractC55519p0<Integer> abstractC55519p0 = this.f23420c;
            return i14 + (abstractC55519p0 == null ? 0 : abstractC55519p0.hashCode());
        }

        public String toString() {
            return "AudioProfile[format=" + this.f23418a + ", maxChannelCount=" + this.f23419b + ", channelMasks=" + this.f23420c + "]";
        }

        public e(int i14, int i15) {
            this.f23418a = i14;
            this.f23419b = i15;
            this.f23420c = null;
        }
    }
}
