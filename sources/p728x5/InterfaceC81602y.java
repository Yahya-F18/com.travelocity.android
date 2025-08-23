package p728x5;

import androidx.media3.common.C4165a;
import androidx.media3.common.util.C4203p;
import androidx.media3.exoplayer.source.InterfaceC4434l;
import java.util.List;
import p200e5.AbstractC23998b0;
import p200e5.C24000c0;
import p663v5.AbstractC77264b;
import p663v5.AbstractC77266d;
import p663v5.InterfaceC77267e;
import p765y5.InterfaceC84843d;

/* compiled from: ExoTrackSelection.java */
/* renamed from: x5.y */
/* loaded from: classes.dex */
public interface InterfaceC81602y extends InterfaceC81576b0 {

    /* compiled from: ExoTrackSelection.java */
    /* renamed from: x5.y$a */
    public static final class a {

        /* renamed from: a */
        public final C24000c0 f337358a;

        /* renamed from: b */
        public final int[] f337359b;

        /* renamed from: c */
        public final int f337360c;

        public a(C24000c0 c24000c0, int... iArr) {
            this(c24000c0, iArr, 0);
        }

        public a(C24000c0 c24000c0, int[] iArr, int i14) {
            if (iArr.length == 0) {
                C4203p.m19338d("ETSDefinition", "Empty tracks are not allowed", new IllegalArgumentException());
            }
            this.f337358a = c24000c0;
            this.f337359b = iArr;
            this.f337360c = i14;
        }
    }

    /* compiled from: ExoTrackSelection.java */
    /* renamed from: x5.y$b */
    public interface b {
        /* renamed from: a */
        InterfaceC81602y[] mo258290a(a[] aVarArr, InterfaceC84843d interfaceC84843d, InterfaceC4434l.b bVar, AbstractC23998b0 abstractC23998b0);
    }

    /* renamed from: a */
    boolean mo21186a(int i14, long j14);

    /* renamed from: b */
    int mo21187b();

    /* renamed from: c */
    void mo21188c();

    /* renamed from: e */
    boolean mo21190e(int i14, long j14);

    /* renamed from: i */
    void mo21194i();

    /* renamed from: j */
    int mo21195j(long j14, List<? extends AbstractC77266d> list);

    /* renamed from: k */
    int mo21196k();

    /* renamed from: l */
    C4165a mo21197l();

    /* renamed from: m */
    default boolean mo21198m(long j14, AbstractC77264b abstractC77264b, List<? extends AbstractC77266d> list) {
        return false;
    }

    /* renamed from: p */
    void mo21201p(long j14, long j15, long j16, List<? extends AbstractC77266d> list, InterfaceC77267e[] interfaceC77267eArr);

    /* renamed from: q */
    void mo21202q(float f14);

    /* renamed from: r */
    Object mo21203r();

    /* renamed from: t */
    int mo21205t();

    /* renamed from: f */
    default void mo21191f() {
    }

    /* renamed from: n */
    default void mo21199n() {
    }

    /* renamed from: s */
    default void mo21204s(boolean z14) {
    }
}
