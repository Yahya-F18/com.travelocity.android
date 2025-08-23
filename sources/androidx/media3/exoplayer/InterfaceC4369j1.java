package androidx.media3.exoplayer;

import androidx.media3.exoplayer.source.InterfaceC4434l;
import p200e5.AbstractC23998b0;
import p632u5.C74788i0;
import p728x5.InterfaceC81602y;
import p765y5.InterfaceC84841b;

/* compiled from: LoadControl.java */
/* renamed from: androidx.media3.exoplayer.j1 */
/* loaded from: classes.dex */
public interface InterfaceC4369j1 {

    /* renamed from: a */
    @Deprecated
    public static final InterfaceC4434l.b f24141a = new InterfaceC4434l.b(new Object());

    /* renamed from: a */
    void mo20375a();

    /* renamed from: b */
    void mo20376b();

    /* renamed from: c */
    boolean mo20377c();

    @Deprecated
    /* renamed from: d */
    default void m20562d(InterfaceC4366i2[] interfaceC4366i2Arr, C74788i0 c74788i0, InterfaceC81602y[] interfaceC81602yArr) {
        mo20383k(AbstractC23998b0.f84258a, f24141a, interfaceC4366i2Arr, c74788i0, interfaceC81602yArr);
    }

    /* renamed from: e */
    void mo20378e();

    /* renamed from: f */
    boolean mo20379f(long j14, long j15, float f14);

    /* renamed from: g */
    long mo20380g();

    /* renamed from: h */
    default boolean mo20381h(AbstractC23998b0 abstractC23998b0, InterfaceC4434l.b bVar, long j14, float f14, boolean z14, long j15) {
        return m20563i(j14, f14, z14, j15);
    }

    @Deprecated
    /* renamed from: i */
    default boolean m20563i(long j14, float f14, boolean z14, long j15) {
        return mo20381h(AbstractC23998b0.f84258a, f24141a, j14, f14, z14, j15);
    }

    /* renamed from: j */
    InterfaceC84841b mo20382j();

    /* renamed from: k */
    default void mo20383k(AbstractC23998b0 abstractC23998b0, InterfaceC4434l.b bVar, InterfaceC4366i2[] interfaceC4366i2Arr, C74788i0 c74788i0, InterfaceC81602y[] interfaceC81602yArr) {
        m20562d(interfaceC4366i2Arr, c74788i0, interfaceC81602yArr);
    }
}
