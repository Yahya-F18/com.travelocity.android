package p664v6;

import androidx.media3.common.C4165a;
import androidx.media3.common.util.InterfaceC4190h;
import java.util.Objects;
import nm3.AbstractC55507l0;

/* compiled from: SubtitleParser.java */
/* renamed from: v6.r */
/* loaded from: classes12.dex */
public interface InterfaceC77309r {

    /* compiled from: SubtitleParser.java */
    /* renamed from: v6.r$a */
    public interface a {

        /* renamed from: a */
        public static final a f314111a = new C90218a();

        /* compiled from: SubtitleParser.java */
        /* renamed from: v6.r$a$a, reason: collision with other inner class name */
        public class C90218a implements a {
            @Override // p664v6.InterfaceC77309r.a
            /* renamed from: a */
            public boolean mo242584a(C4165a c4165a) {
                return false;
            }

            @Override // p664v6.InterfaceC77309r.a
            /* renamed from: b */
            public int mo242585b(C4165a c4165a) {
                return 1;
            }

            @Override // p664v6.InterfaceC77309r.a
            /* renamed from: c */
            public InterfaceC77309r mo242586c(C4165a c4165a) {
                throw new IllegalStateException("This SubtitleParser.Factory doesn't support any formats.");
            }
        }

        /* renamed from: a */
        boolean mo242584a(C4165a c4165a);

        /* renamed from: b */
        int mo242585b(C4165a c4165a);

        /* renamed from: c */
        InterfaceC77309r mo242586c(C4165a c4165a);
    }

    /* compiled from: SubtitleParser.java */
    /* renamed from: v6.r$b */
    public static class b {

        /* renamed from: c */
        public static final b f314112c = new b(-9223372036854775807L, false);

        /* renamed from: a */
        public final long f314113a;

        /* renamed from: b */
        public final boolean f314114b;

        public b(long j14, boolean z14) {
            this.f314113a = j14;
            this.f314114b = z14;
        }

        /* renamed from: b */
        public static b m242609b() {
            return f314112c;
        }

        /* renamed from: c */
        public static b m242610c(long j14) {
            return new b(j14, true);
        }
    }

    /* renamed from: a */
    void mo881a(byte[] bArr, int i14, int i15, b bVar, InterfaceC4190h<C77296e> interfaceC4190h);

    /* renamed from: b */
    int mo882b();

    /* renamed from: c */
    default InterfaceC77302k mo27144c(byte[] bArr, int i14, int i15) {
        final AbstractC55507l0.a aVarM172898s = AbstractC55507l0.m172898s();
        b bVar = b.f314112c;
        Objects.requireNonNull(aVarM172898s);
        mo881a(bArr, i14, i15, bVar, new InterfaceC4190h() { // from class: v6.q
            @Override // androidx.media3.common.util.InterfaceC4190h
            public final void accept(Object obj) {
                aVarM172898s.mo172869a((C77296e) obj);
            }
        });
        return new C77298g(aVarM172898s.m172910k());
    }

    /* renamed from: d */
    default void m242607d(byte[] bArr, b bVar, InterfaceC4190h<C77296e> interfaceC4190h) {
        mo881a(bArr, 0, bArr.length, bVar, interfaceC4190h);
    }

    default void reset() {
    }
}
