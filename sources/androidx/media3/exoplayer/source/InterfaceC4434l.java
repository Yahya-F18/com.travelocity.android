package androidx.media3.exoplayer.source;

import android.os.Handler;
import androidx.media3.exoplayer.drm.InterfaceC4327b;
import androidx.media3.exoplayer.upstream.InterfaceC4462b;
import java.io.IOException;
import p200e5.AbstractC23998b0;
import p200e5.C24023t;
import p336j5.InterfaceC36146o;
import p425m5.C46288v3;
import p440n5.InterfaceC53706q;
import p664v6.InterfaceC77309r;
import p765y5.C84844e;
import p765y5.InterfaceC84841b;

/* compiled from: MediaSource.java */
/* renamed from: androidx.media3.exoplayer.source.l */
/* loaded from: classes.dex */
public interface InterfaceC4434l {

    /* compiled from: MediaSource.java */
    /* renamed from: androidx.media3.exoplayer.source.l$b */
    public static final class b {

        /* renamed from: a */
        public final Object f24597a;

        /* renamed from: b */
        public final int f24598b;

        /* renamed from: c */
        public final int f24599c;

        /* renamed from: d */
        public final long f24600d;

        /* renamed from: e */
        public final int f24601e;

        public b(Object obj) {
            this(obj, -1L);
        }

        /* renamed from: a */
        public b m21154a(Object obj) {
            return this.f24597a.equals(obj) ? this : new b(obj, this.f24598b, this.f24599c, this.f24600d, this.f24601e);
        }

        /* renamed from: b */
        public boolean m21155b() {
            return this.f24598b != -1;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f24597a.equals(bVar.f24597a) && this.f24598b == bVar.f24598b && this.f24599c == bVar.f24599c && this.f24600d == bVar.f24600d && this.f24601e == bVar.f24601e;
        }

        public int hashCode() {
            return ((((((((527 + this.f24597a.hashCode()) * 31) + this.f24598b) * 31) + this.f24599c) * 31) + ((int) this.f24600d)) * 31) + this.f24601e;
        }

        public b(Object obj, long j14) {
            this(obj, -1, -1, j14, -1);
        }

        public b(Object obj, long j14, int i14) {
            this(obj, -1, -1, j14, i14);
        }

        public b(Object obj, int i14, int i15, long j14) {
            this(obj, i14, i15, j14, -1);
        }

        public b(Object obj, int i14, int i15, long j14, int i16) {
            this.f24597a = obj;
            this.f24598b = i14;
            this.f24599c = i15;
            this.f24600d = j14;
            this.f24601e = i16;
        }
    }

    /* compiled from: MediaSource.java */
    /* renamed from: androidx.media3.exoplayer.source.l$c */
    public interface c {
        /* renamed from: a */
        void mo20867a(InterfaceC4434l interfaceC4434l, AbstractC23998b0 abstractC23998b0);
    }

    /* renamed from: a */
    void mo21048a(Handler handler, InterfaceC4435m interfaceC4435m);

    /* renamed from: b */
    C24023t mo20404b();

    /* renamed from: c */
    void mo21049c(Handler handler, InterfaceC4327b interfaceC4327b);

    /* renamed from: d */
    void mo20405d(InterfaceC4433k interfaceC4433k);

    /* renamed from: e */
    void mo21050e(c cVar);

    /* renamed from: f */
    void mo20406f() throws IOException;

    /* renamed from: g */
    default AbstractC23998b0 mo21152g() {
        return null;
    }

    /* renamed from: h */
    void mo21051h(c cVar, InterfaceC36146o interfaceC36146o, C46288v3 c46288v3);

    /* renamed from: i */
    void mo21052i(InterfaceC4435m interfaceC4435m);

    /* renamed from: l */
    void mo21053l(InterfaceC4327b interfaceC4327b);

    /* renamed from: m */
    void mo21054m(c cVar);

    /* renamed from: n */
    void mo21055n(c cVar);

    /* renamed from: p */
    default boolean mo21153p() {
        return true;
    }

    /* renamed from: q */
    InterfaceC4433k mo20409q(b bVar, InterfaceC84841b interfaceC84841b, long j14);

    /* compiled from: MediaSource.java */
    /* renamed from: androidx.media3.exoplayer.source.l$a */
    public interface a {

        /* renamed from: a */
        public static final a f24596a = InterfaceC4436n.f24607b;

        /* renamed from: c */
        a mo20413c(InterfaceC4462b interfaceC4462b);

        /* renamed from: d */
        InterfaceC4434l mo20414d(C24023t c24023t);

        /* renamed from: f */
        a mo20416f(InterfaceC53706q interfaceC53706q);

        /* renamed from: a */
        default a mo20411a(InterfaceC77309r.a aVar) {
            return this;
        }

        /* renamed from: b */
        default a mo20412b(boolean z14) {
            return this;
        }

        /* renamed from: e */
        default a mo20415e(C84844e.a aVar) {
            return this;
        }
    }

    /* renamed from: k */
    default void mo20408k(C24023t c24023t) {
    }
}
