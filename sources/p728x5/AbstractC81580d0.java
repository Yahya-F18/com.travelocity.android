package p728x5;

import androidx.media3.common.util.C4176a;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.InterfaceC4366i2;
import androidx.media3.exoplayer.InterfaceC4370j2;
import androidx.media3.exoplayer.source.InterfaceC4434l;
import p200e5.AbstractC23998b0;
import p200e5.C24001d;
import p200e5.C24004e0;
import p632u5.C74788i0;
import p765y5.InterfaceC84843d;

/* compiled from: TrackSelector.java */
/* renamed from: x5.d0 */
/* loaded from: classes.dex */
public abstract class AbstractC81580d0 {

    /* renamed from: a */
    public a f337213a;

    /* renamed from: b */
    public InterfaceC84843d f337214b;

    /* renamed from: a */
    public final InterfaceC84843d m258311a() {
        return (InterfaceC84843d) C4176a.m19078i(this.f337214b);
    }

    /* renamed from: c */
    public C24004e0 mo258312c() {
        return C24004e0.f84374C;
    }

    /* renamed from: d */
    public InterfaceC4370j2.a mo258313d() {
        return null;
    }

    /* renamed from: e */
    public void m258314e(a aVar, InterfaceC84843d interfaceC84843d) {
        this.f337213a = aVar;
        this.f337214b = interfaceC84843d;
    }

    /* renamed from: f */
    public final void m258315f() {
        a aVar = this.f337213a;
        if (aVar != null) {
            aVar.mo20281c();
        }
    }

    /* renamed from: g */
    public final void m258316g(InterfaceC4366i2 interfaceC4366i2) {
        a aVar = this.f337213a;
        if (aVar != null) {
            aVar.mo20278b(interfaceC4366i2);
        }
    }

    /* renamed from: h */
    public boolean mo258317h() {
        return false;
    }

    /* renamed from: i */
    public abstract void mo258295i(Object obj);

    /* renamed from: j */
    public void mo258318j() {
        this.f337213a = null;
        this.f337214b = null;
    }

    /* renamed from: k */
    public abstract C81582e0 mo258296k(InterfaceC4370j2[] interfaceC4370j2Arr, C74788i0 c74788i0, InterfaceC4434l.b bVar, AbstractC23998b0 abstractC23998b0) throws ExoPlaybackException;

    /* compiled from: TrackSelector.java */
    /* renamed from: x5.d0$a */
    public interface a {
        /* renamed from: c */
        void mo20281c();

        /* renamed from: b */
        default void mo20278b(InterfaceC4366i2 interfaceC4366i2) {
        }
    }

    /* renamed from: l */
    public void mo258319l(C24001d c24001d) {
    }

    /* renamed from: m */
    public void mo258320m(C24004e0 c24004e0) {
    }
}
