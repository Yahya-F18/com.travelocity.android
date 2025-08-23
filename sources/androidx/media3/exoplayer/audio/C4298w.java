package androidx.media3.exoplayer.audio;

import android.annotation.TargetApi;
import android.media.AudioTimestamp;
import android.media.AudioTrack;
import androidx.media3.common.util.C4197k0;
import com.expedia.android.foundation.remotelogger.model.ConfigurationKt;

/* compiled from: AudioTimestampPoller.java */
/* renamed from: androidx.media3.exoplayer.audio.w */
/* loaded from: classes.dex */
public final class C4298w {

    /* renamed from: a */
    public final a f23520a;

    /* renamed from: b */
    public int f23521b;

    /* renamed from: c */
    public long f23522c;

    /* renamed from: d */
    public long f23523d;

    /* renamed from: e */
    public long f23524e;

    /* renamed from: f */
    public long f23525f;

    /* compiled from: AudioTimestampPoller.java */
    /* renamed from: androidx.media3.exoplayer.audio.w$a */
    public static final class a {

        /* renamed from: a */
        public final AudioTrack f23526a;

        /* renamed from: b */
        public final AudioTimestamp f23527b = new AudioTimestamp();

        /* renamed from: c */
        public long f23528c;

        /* renamed from: d */
        public long f23529d;

        /* renamed from: e */
        public long f23530e;

        public a(AudioTrack audioTrack) {
            this.f23526a = audioTrack;
        }

        /* renamed from: a */
        public long m19892a() {
            return this.f23530e;
        }

        /* renamed from: b */
        public long m19893b() {
            return this.f23527b.nanoTime / 1000;
        }

        /* renamed from: c */
        public boolean m19894c() {
            boolean timestamp = this.f23526a.getTimestamp(this.f23527b);
            if (timestamp) {
                long j14 = this.f23527b.framePosition;
                if (this.f23529d > j14) {
                    this.f23528c++;
                }
                this.f23529d = j14;
                this.f23530e = j14 + (this.f23528c << 32);
            }
            return timestamp;
        }
    }

    public C4298w(AudioTrack audioTrack) {
        if (C4197k0.f23020a >= 19) {
            this.f23520a = new a(audioTrack);
            m19890g();
        } else {
            this.f23520a = null;
            m19891h(3);
        }
    }

    /* renamed from: a */
    public void m19884a() {
        if (this.f23521b == 4) {
            m19890g();
        }
    }

    @TargetApi(19)
    /* renamed from: b */
    public long m19885b() {
        a aVar = this.f23520a;
        if (aVar != null) {
            return aVar.m19892a();
        }
        return -1L;
    }

    @TargetApi(19)
    /* renamed from: c */
    public long m19886c() {
        a aVar = this.f23520a;
        if (aVar != null) {
            return aVar.m19893b();
        }
        return -9223372036854775807L;
    }

    /* renamed from: d */
    public boolean m19887d() {
        return this.f23521b == 2;
    }

    @TargetApi(19)
    /* renamed from: e */
    public boolean m19888e(long j14) {
        a aVar = this.f23520a;
        if (aVar == null || j14 - this.f23524e < this.f23523d) {
            return false;
        }
        this.f23524e = j14;
        boolean zM19894c = aVar.m19894c();
        int i14 = this.f23521b;
        if (i14 != 0) {
            if (i14 != 1) {
                if (i14 != 2) {
                    if (i14 != 3) {
                        if (i14 != 4) {
                            throw new IllegalStateException();
                        }
                    } else if (zM19894c) {
                        m19890g();
                        return zM19894c;
                    }
                } else if (!zM19894c) {
                    m19890g();
                    return zM19894c;
                }
            } else {
                if (!zM19894c) {
                    m19890g();
                    return zM19894c;
                }
                if (this.f23520a.m19892a() > this.f23525f) {
                    m19891h(2);
                    return zM19894c;
                }
            }
        } else {
            if (zM19894c) {
                if (this.f23520a.m19893b() < this.f23522c) {
                    return false;
                }
                this.f23525f = this.f23520a.m19892a();
                m19891h(1);
                return zM19894c;
            }
            if (j14 - this.f23522c > 500000) {
                m19891h(3);
            }
        }
        return zM19894c;
    }

    /* renamed from: f */
    public void m19889f() {
        m19891h(4);
    }

    /* renamed from: g */
    public void m19890g() {
        if (this.f23520a != null) {
            m19891h(0);
        }
    }

    /* renamed from: h */
    public final void m19891h(int i14) {
        this.f23521b = i14;
        if (i14 == 0) {
            this.f23524e = 0L;
            this.f23525f = -1L;
            this.f23522c = System.nanoTime() / 1000;
            this.f23523d = ConfigurationKt.DEFAULT_LOG_DISPATCH_DELAY;
            return;
        }
        if (i14 == 1) {
            this.f23523d = ConfigurationKt.DEFAULT_LOG_DISPATCH_DELAY;
            return;
        }
        if (i14 == 2 || i14 == 3) {
            this.f23523d = 10000000L;
        } else {
            if (i14 != 4) {
                throw new IllegalStateException();
            }
            this.f23523d = 500000L;
        }
    }
}
