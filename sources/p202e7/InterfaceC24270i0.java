package p202e7;

import android.util.SparseArray;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.C4185e0;
import androidx.media3.common.util.C4212y;
import io.ably.lib.util.AgentHeaderCreator;
import java.util.Collections;
import java.util.List;
import p037b6.InterfaceC6095s;

/* compiled from: TsPayloadReader.java */
/* renamed from: e7.i0 */
/* loaded from: classes12.dex */
public interface InterfaceC24270i0 {

    /* compiled from: TsPayloadReader.java */
    /* renamed from: e7.i0$a */
    public static final class a {

        /* renamed from: a */
        public final String f85918a;

        /* renamed from: b */
        public final int f85919b;

        /* renamed from: c */
        public final byte[] f85920c;

        public a(String str, int i14, byte[] bArr) {
            this.f85918a = str;
            this.f85919b = i14;
            this.f85920c = bArr;
        }
    }

    /* compiled from: TsPayloadReader.java */
    /* renamed from: e7.i0$b */
    public static final class b {

        /* renamed from: a */
        public final int f85921a;

        /* renamed from: b */
        public final String f85922b;

        /* renamed from: c */
        public final int f85923c;

        /* renamed from: d */
        public final List<a> f85924d;

        /* renamed from: e */
        public final byte[] f85925e;

        public b(int i14, String str, int i15, List<a> list, byte[] bArr) {
            this.f85921a = i14;
            this.f85922b = str;
            this.f85923c = i15;
            this.f85924d = list == null ? Collections.EMPTY_LIST : Collections.unmodifiableList(list);
            this.f85925e = bArr;
        }

        /* renamed from: a */
        public int m71600a() {
            int i14 = this.f85923c;
            if (i14 != 2) {
                return i14 != 3 ? 0 : 512;
            }
            return 2048;
        }
    }

    /* compiled from: TsPayloadReader.java */
    /* renamed from: e7.i0$c */
    public interface c {
        /* renamed from: a */
        InterfaceC24270i0 mo71601a(int i14, b bVar);

        /* renamed from: b */
        SparseArray<InterfaceC24270i0> mo71602b();
    }

    /* compiled from: TsPayloadReader.java */
    /* renamed from: e7.i0$d */
    public static final class d {

        /* renamed from: a */
        public final String f85926a;

        /* renamed from: b */
        public final int f85927b;

        /* renamed from: c */
        public final int f85928c;

        /* renamed from: d */
        public int f85929d;

        /* renamed from: e */
        public String f85930e;

        public d(int i14, int i15) {
            this(Integer.MIN_VALUE, i14, i15);
        }

        /* renamed from: a */
        public void m71603a() {
            int i14 = this.f85929d;
            this.f85929d = i14 == Integer.MIN_VALUE ? this.f85927b : i14 + this.f85928c;
            this.f85930e = this.f85926a + this.f85929d;
        }

        /* renamed from: b */
        public String m71604b() {
            m71606d();
            return this.f85930e;
        }

        /* renamed from: c */
        public int m71605c() {
            m71606d();
            return this.f85929d;
        }

        /* renamed from: d */
        public final void m71606d() {
            if (this.f85929d == Integer.MIN_VALUE) {
                throw new IllegalStateException("generateNewId() must be called before retrieving ids.");
            }
        }

        public d(int i14, int i15, int i16) {
            String str;
            if (i14 != Integer.MIN_VALUE) {
                str = i14 + AgentHeaderCreator.AGENT_DIVIDER;
            } else {
                str = "";
            }
            this.f85926a = str;
            this.f85927b = i15;
            this.f85928c = i16;
            this.f85929d = Integer.MIN_VALUE;
            this.f85930e = "";
        }
    }

    /* renamed from: a */
    void mo71535a(C4212y c4212y, int i14) throws ParserException;

    /* renamed from: b */
    void mo71536b();

    /* renamed from: c */
    void mo71537c(C4185e0 c4185e0, InterfaceC6095s interfaceC6095s, d dVar);
}
