package androidx.media3.exoplayer;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import androidx.media3.common.util.C4203p;
import androidx.media3.exoplayer.audio.AudioSink;
import androidx.media3.exoplayer.audio.C4282k0;
import androidx.media3.exoplayer.audio.DefaultAudioSink;
import androidx.media3.exoplayer.audio.InterfaceC4297v;
import androidx.media3.exoplayer.mediacodec.C4392b;
import androidx.media3.exoplayer.mediacodec.InterfaceC4393c;
import androidx.media3.exoplayer.mediacodec.InterfaceC4395e;
import androidx.media3.exoplayer.video.C4472b;
import androidx.media3.exoplayer.video.InterfaceC4475e;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import p008a6.C0277b;
import p528q5.C61959f;
import p528q5.InterfaceC61956c;
import p596s5.C67916c;
import p596s5.InterfaceC67915b;
import p693w5.C78880i;
import p693w5.InterfaceC78879h;

/* compiled from: DefaultRenderersFactory.java */
/* renamed from: androidx.media3.exoplayer.j */
/* loaded from: classes.dex */
public class C4367j implements InterfaceC4378l2 {

    /* renamed from: a */
    public final Context f24132a;

    /* renamed from: e */
    public boolean f24136e;

    /* renamed from: g */
    public boolean f24138g;

    /* renamed from: h */
    public boolean f24139h;

    /* renamed from: b */
    public final C4392b f24133b = new C4392b();

    /* renamed from: c */
    public int f24134c = 0;

    /* renamed from: d */
    public long f24135d = 5000;

    /* renamed from: f */
    public InterfaceC4395e f24137f = InterfaceC4395e.f24322a;

    public C4367j(Context context) {
        this.f24132a = context;
    }

    @Override // androidx.media3.exoplayer.InterfaceC4378l2
    /* renamed from: a */
    public InterfaceC4366i2[] mo20551a(Handler handler, InterfaceC4475e interfaceC4475e, InterfaceC4297v interfaceC4297v, InterfaceC78879h interfaceC78879h, InterfaceC67915b interfaceC67915b) throws NoSuchMethodException, SecurityException {
        Handler handler2;
        ArrayList<InterfaceC4366i2> arrayList = new ArrayList<>();
        m20559i(this.f24132a, this.f24134c, this.f24137f, this.f24136e, handler, interfaceC4475e, this.f24135d, arrayList);
        AudioSink audioSinkM20553c = m20553c(this.f24132a, this.f24138g, this.f24139h);
        if (audioSinkM20553c != null) {
            handler2 = handler;
            m20552b(this.f24132a, this.f24134c, this.f24137f, this.f24136e, audioSinkM20553c, handler2, interfaceC4297v, arrayList);
        } else {
            handler2 = handler;
        }
        m20558h(this.f24132a, interfaceC78879h, handler2.getLooper(), this.f24134c, arrayList);
        m20556f(this.f24132a, interfaceC67915b, handler2.getLooper(), this.f24134c, arrayList);
        m20554d(this.f24132a, this.f24134c, arrayList);
        m20555e(arrayList);
        m20557g(this.f24132a, handler2, this.f24134c, arrayList);
        return (InterfaceC4366i2[]) arrayList.toArray(new InterfaceC4366i2[0]);
    }

    /* renamed from: b */
    public void m20552b(Context context, int i14, InterfaceC4395e interfaceC4395e, boolean z14, AudioSink audioSink, Handler handler, InterfaceC4297v interfaceC4297v, ArrayList<InterfaceC4366i2> arrayList) {
        int i15;
        int i16;
        arrayList.add(new C4282k0(context, m20561k(), interfaceC4395e, z14, handler, interfaceC4297v, audioSink));
        if (i14 == 0) {
            return;
        }
        int size = arrayList.size();
        if (i14 == 2) {
            size--;
        }
        try {
            try {
                i15 = size + 1;
                try {
                    arrayList.add(size, (InterfaceC4366i2) Class.forName("androidx.media3.decoder.midi.MidiRenderer").getConstructor(Context.class).newInstance(context));
                    C4203p.m19340f("DefaultRenderersFactory", "Loaded MidiRenderer.");
                } catch (ClassNotFoundException unused) {
                    size = i15;
                    i15 = size;
                    try {
                        i16 = i15 + 1;
                        try {
                            arrayList.add(i15, (InterfaceC4366i2) Class.forName("androidx.media3.decoder.opus.LibopusAudioRenderer").getConstructor(Handler.class, InterfaceC4297v.class, AudioSink.class).newInstance(handler, interfaceC4297v, audioSink));
                            C4203p.m19340f("DefaultRenderersFactory", "Loaded LibopusAudioRenderer.");
                        } catch (ClassNotFoundException unused2) {
                            i15 = i16;
                            i16 = i15;
                            int i17 = i16 + 1;
                            try {
                                arrayList.add(i16, (InterfaceC4366i2) Class.forName("androidx.media3.decoder.flac.LibflacAudioRenderer").getConstructor(Handler.class, InterfaceC4297v.class, AudioSink.class).newInstance(handler, interfaceC4297v, audioSink));
                                C4203p.m19340f("DefaultRenderersFactory", "Loaded LibflacAudioRenderer.");
                            } catch (ClassNotFoundException unused3) {
                                i16 = i17;
                                i17 = i16;
                                arrayList.add(i17, (InterfaceC4366i2) Class.forName("androidx.media3.decoder.ffmpeg.FfmpegAudioRenderer").getConstructor(Handler.class, InterfaceC4297v.class, AudioSink.class).newInstance(handler, interfaceC4297v, audioSink));
                                C4203p.m19340f("DefaultRenderersFactory", "Loaded FfmpegAudioRenderer.");
                            }
                            arrayList.add(i17, (InterfaceC4366i2) Class.forName("androidx.media3.decoder.ffmpeg.FfmpegAudioRenderer").getConstructor(Handler.class, InterfaceC4297v.class, AudioSink.class).newInstance(handler, interfaceC4297v, audioSink));
                            C4203p.m19340f("DefaultRenderersFactory", "Loaded FfmpegAudioRenderer.");
                        }
                        try {
                            int i172 = i16 + 1;
                            arrayList.add(i16, (InterfaceC4366i2) Class.forName("androidx.media3.decoder.flac.LibflacAudioRenderer").getConstructor(Handler.class, InterfaceC4297v.class, AudioSink.class).newInstance(handler, interfaceC4297v, audioSink));
                            C4203p.m19340f("DefaultRenderersFactory", "Loaded LibflacAudioRenderer.");
                            arrayList.add(i172, (InterfaceC4366i2) Class.forName("androidx.media3.decoder.ffmpeg.FfmpegAudioRenderer").getConstructor(Handler.class, InterfaceC4297v.class, AudioSink.class).newInstance(handler, interfaceC4297v, audioSink));
                            C4203p.m19340f("DefaultRenderersFactory", "Loaded FfmpegAudioRenderer.");
                        } catch (Exception e14) {
                            throw new RuntimeException("Error instantiating FLAC extension", e14);
                        }
                    } catch (Exception e15) {
                        throw new RuntimeException("Error instantiating Opus extension", e15);
                    }
                }
            } catch (Exception e16) {
                throw new RuntimeException("Error instantiating MIDI extension", e16);
            }
        } catch (ClassNotFoundException unused4) {
        }
        try {
            i16 = i15 + 1;
            arrayList.add(i15, (InterfaceC4366i2) Class.forName("androidx.media3.decoder.opus.LibopusAudioRenderer").getConstructor(Handler.class, InterfaceC4297v.class, AudioSink.class).newInstance(handler, interfaceC4297v, audioSink));
            C4203p.m19340f("DefaultRenderersFactory", "Loaded LibopusAudioRenderer.");
        } catch (ClassNotFoundException unused5) {
        }
        try {
            int i1722 = i16 + 1;
            arrayList.add(i16, (InterfaceC4366i2) Class.forName("androidx.media3.decoder.flac.LibflacAudioRenderer").getConstructor(Handler.class, InterfaceC4297v.class, AudioSink.class).newInstance(handler, interfaceC4297v, audioSink));
            C4203p.m19340f("DefaultRenderersFactory", "Loaded LibflacAudioRenderer.");
        } catch (ClassNotFoundException unused6) {
        }
        try {
            arrayList.add(i1722, (InterfaceC4366i2) Class.forName("androidx.media3.decoder.ffmpeg.FfmpegAudioRenderer").getConstructor(Handler.class, InterfaceC4297v.class, AudioSink.class).newInstance(handler, interfaceC4297v, audioSink));
            C4203p.m19340f("DefaultRenderersFactory", "Loaded FfmpegAudioRenderer.");
        } catch (ClassNotFoundException unused7) {
        } catch (Exception e17) {
            throw new RuntimeException("Error instantiating FFmpeg extension", e17);
        }
    }

    /* renamed from: c */
    public AudioSink m20553c(Context context, boolean z14, boolean z15) {
        return new DefaultAudioSink.C4253f(context).m19695k(z14).m19694j(z15).m19693i();
    }

    /* renamed from: d */
    public void m20554d(Context context, int i14, ArrayList<InterfaceC4366i2> arrayList) {
        arrayList.add(new C0277b());
    }

    /* renamed from: e */
    public void m20555e(ArrayList<InterfaceC4366i2> arrayList) {
        arrayList.add(new C61959f(InterfaceC61956c.a.f246301a, null));
    }

    /* renamed from: f */
    public void m20556f(Context context, InterfaceC67915b interfaceC67915b, Looper looper, int i14, ArrayList<InterfaceC4366i2> arrayList) {
        arrayList.add(new C67916c(interfaceC67915b, looper));
    }

    /* renamed from: h */
    public void m20558h(Context context, InterfaceC78879h interfaceC78879h, Looper looper, int i14, ArrayList<InterfaceC4366i2> arrayList) {
        arrayList.add(new C78880i(interfaceC78879h, looper));
    }

    /* renamed from: i */
    public void m20559i(Context context, int i14, InterfaceC4395e interfaceC4395e, boolean z14, Handler handler, InterfaceC4475e interfaceC4475e, long j14, ArrayList<InterfaceC4366i2> arrayList) throws NoSuchMethodException, SecurityException {
        String str;
        Integer num;
        int i15;
        int i16;
        Class cls = Integer.TYPE;
        Class cls2 = Long.TYPE;
        arrayList.add(new C4472b(context, m20561k(), interfaceC4395e, j14, z14, handler, interfaceC4475e, 50));
        if (i14 == 0) {
            return;
        }
        int size = arrayList.size();
        if (i14 == 2) {
            size--;
        }
        try {
            try {
                Constructor<?> constructor = Class.forName("androidx.media3.decoder.vp9.LibvpxVideoRenderer").getConstructor(cls2, Handler.class, InterfaceC4475e.class, cls);
                num = 50;
                try {
                    i15 = size + 1;
                    try {
                        arrayList.add(size, (InterfaceC4366i2) constructor.newInstance(Long.valueOf(j14), handler, interfaceC4475e, 50));
                        str = "DefaultRenderersFactory";
                        try {
                            C4203p.m19340f(str, "Loaded LibvpxVideoRenderer.");
                        } catch (ClassNotFoundException unused) {
                            size = i15;
                            i15 = size;
                            try {
                                i16 = i15 + 1;
                                arrayList.add(i15, (InterfaceC4366i2) Class.forName("androidx.media3.decoder.av1.Libgav1VideoRenderer").getConstructor(cls2, Handler.class, InterfaceC4475e.class, cls).newInstance(Long.valueOf(j14), handler, interfaceC4475e, num));
                                C4203p.m19340f(str, "Loaded Libgav1VideoRenderer.");
                            } catch (ClassNotFoundException unused2) {
                            }
                            arrayList.add(i16, (InterfaceC4366i2) Class.forName("androidx.media3.decoder.ffmpeg.ExperimentalFfmpegVideoRenderer").getConstructor(cls2, Handler.class, InterfaceC4475e.class, cls).newInstance(Long.valueOf(j14), handler, interfaceC4475e, num));
                            C4203p.m19340f(str, "Loaded FfmpegVideoRenderer.");
                        }
                    } catch (ClassNotFoundException unused3) {
                        str = "DefaultRenderersFactory";
                    }
                } catch (ClassNotFoundException unused4) {
                    str = "DefaultRenderersFactory";
                }
            } catch (ClassNotFoundException unused5) {
                str = "DefaultRenderersFactory";
                num = 50;
            }
            try {
                i16 = i15 + 1;
                try {
                    arrayList.add(i15, (InterfaceC4366i2) Class.forName("androidx.media3.decoder.av1.Libgav1VideoRenderer").getConstructor(cls2, Handler.class, InterfaceC4475e.class, cls).newInstance(Long.valueOf(j14), handler, interfaceC4475e, num));
                    C4203p.m19340f(str, "Loaded Libgav1VideoRenderer.");
                } catch (ClassNotFoundException unused6) {
                    i15 = i16;
                    i16 = i15;
                    arrayList.add(i16, (InterfaceC4366i2) Class.forName("androidx.media3.decoder.ffmpeg.ExperimentalFfmpegVideoRenderer").getConstructor(cls2, Handler.class, InterfaceC4475e.class, cls).newInstance(Long.valueOf(j14), handler, interfaceC4475e, num));
                    C4203p.m19340f(str, "Loaded FfmpegVideoRenderer.");
                }
                try {
                    arrayList.add(i16, (InterfaceC4366i2) Class.forName("androidx.media3.decoder.ffmpeg.ExperimentalFfmpegVideoRenderer").getConstructor(cls2, Handler.class, InterfaceC4475e.class, cls).newInstance(Long.valueOf(j14), handler, interfaceC4475e, num));
                    C4203p.m19340f(str, "Loaded FfmpegVideoRenderer.");
                } catch (ClassNotFoundException unused7) {
                } catch (Exception e14) {
                    throw new RuntimeException("Error instantiating FFmpeg extension", e14);
                }
            } catch (Exception e15) {
                throw new RuntimeException("Error instantiating AV1 extension", e15);
            }
        } catch (Exception e16) {
            throw new RuntimeException("Error instantiating VP9 extension", e16);
        }
    }

    /* renamed from: j */
    public final C4367j m20560j() {
        this.f24133b.m20778b();
        return this;
    }

    /* renamed from: k */
    public InterfaceC4393c.b m20561k() {
        return this.f24133b;
    }

    /* renamed from: g */
    public void m20557g(Context context, Handler handler, int i14, ArrayList<InterfaceC4366i2> arrayList) {
    }
}
