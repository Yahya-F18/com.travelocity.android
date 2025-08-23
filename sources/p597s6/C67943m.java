package p597s6;

import androidx.media3.common.Metadata;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.C4212y;
import androidx.media3.extractor.metadata.mp4.SlowMotionData;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import mm3.C52613u;
import p037b6.C6076i0;
import p037b6.InterfaceC6093r;

/* compiled from: SefReader.java */
/* renamed from: s6.m */
/* loaded from: classes12.dex */
public final class C67943m {

    /* renamed from: d */
    public static final C52613u f271696d = C52613u.m165314e(':');

    /* renamed from: e */
    public static final C52613u f271697e = C52613u.m165314e('*');

    /* renamed from: a */
    public final List<a> f271698a = new ArrayList();

    /* renamed from: b */
    public int f271699b = 0;

    /* renamed from: c */
    public int f271700c;

    /* compiled from: SefReader.java */
    /* renamed from: s6.m$a */
    public static final class a {

        /* renamed from: a */
        public final int f271701a;

        /* renamed from: b */
        public final long f271702b;

        /* renamed from: c */
        public final int f271703c;

        public a(int i14, long j14, int i15) {
            this.f271701a = i14;
            this.f271702b = j14;
            this.f271703c = i15;
        }
    }

    /* renamed from: b */
    public static int m213351b(String str) throws ParserException {
        str.getClass();
        switch (str) {
            case "SlowMotion_Data":
                return 2192;
            case "Super_SlowMotion_Edit_Data":
                return 2819;
            case "Super_SlowMotion_Data":
                return 2816;
            case "Super_SlowMotion_Deflickering_On":
                return 2820;
            case "Super_SlowMotion_BGM":
                return 2817;
            default:
                throw ParserException.m18851a("Invalid SEF name", null);
        }
    }

    /* renamed from: f */
    public static SlowMotionData m213352f(C4212y c4212y, int i14) throws ParserException {
        ArrayList arrayList = new ArrayList();
        List<String> listM165317h = f271697e.m165317h(c4212y.m19385E(i14));
        for (int i15 = 0; i15 < listM165317h.size(); i15++) {
            List<String> listM165317h2 = f271696d.m165317h(listM165317h.get(i15));
            if (listM165317h2.size() != 3) {
                throw ParserException.m18851a(null, null);
            }
            try {
                arrayList.add(new SlowMotionData.Segment(Long.parseLong(listM165317h2.get(0)), Long.parseLong(listM165317h2.get(1)), 1 << (Integer.parseInt(listM165317h2.get(2)) - 1)));
            } catch (NumberFormatException e14) {
                throw ParserException.m18851a(null, e14);
            }
        }
        return new SlowMotionData(arrayList);
    }

    /* renamed from: a */
    public final void m213353a(InterfaceC6093r interfaceC6093r, C6076i0 c6076i0) throws IOException {
        C4212y c4212y = new C4212y(8);
        interfaceC6093r.readFully(c4212y.m19408e(), 0, 8);
        this.f271700c = c4212y.m19424u() + 8;
        if (c4212y.m19420q() != 1397048916) {
            c6076i0.f31821a = 0L;
        } else {
            c6076i0.f31821a = interfaceC6093r.getPosition() - (this.f271700c - 12);
            this.f271699b = 2;
        }
    }

    /* renamed from: c */
    public int m213354c(InterfaceC6093r interfaceC6093r, C6076i0 c6076i0, List<Metadata.Entry> list) throws IOException {
        int i14 = this.f271699b;
        long j14 = 0;
        if (i14 == 0) {
            long length = interfaceC6093r.getLength();
            if (length != -1 && length >= 8) {
                j14 = length - 8;
            }
            c6076i0.f31821a = j14;
            this.f271699b = 1;
        } else if (i14 == 1) {
            m213353a(interfaceC6093r, c6076i0);
        } else if (i14 == 2) {
            m213355d(interfaceC6093r, c6076i0);
        } else {
            if (i14 != 3) {
                throw new IllegalStateException();
            }
            m213356e(interfaceC6093r, list);
            c6076i0.f31821a = 0L;
        }
        return 1;
    }

    /* renamed from: d */
    public final void m213355d(InterfaceC6093r interfaceC6093r, C6076i0 c6076i0) throws IOException {
        long length = interfaceC6093r.getLength();
        int i14 = this.f271700c - 20;
        C4212y c4212y = new C4212y(i14);
        interfaceC6093r.readFully(c4212y.m19408e(), 0, i14);
        for (int i15 = 0; i15 < i14 / 12; i15++) {
            c4212y.m19402V(2);
            short sM19426w = c4212y.m19426w();
            if (sM19426w == 2192 || sM19426w == 2816 || sM19426w == 2817 || sM19426w == 2819 || sM19426w == 2820) {
                this.f271698a.add(new a(sM19426w, (length - this.f271700c) - c4212y.m19424u(), c4212y.m19424u()));
            } else {
                c4212y.m19402V(8);
            }
        }
        if (this.f271698a.isEmpty()) {
            c6076i0.f31821a = 0L;
        } else {
            this.f271699b = 3;
            c6076i0.f31821a = this.f271698a.get(0).f271702b;
        }
    }

    /* renamed from: e */
    public final void m213356e(InterfaceC6093r interfaceC6093r, List<Metadata.Entry> list) throws IOException {
        long position = interfaceC6093r.getPosition();
        int length = (int) ((interfaceC6093r.getLength() - interfaceC6093r.getPosition()) - this.f271700c);
        C4212y c4212y = new C4212y(length);
        interfaceC6093r.readFully(c4212y.m19408e(), 0, length);
        for (int i14 = 0; i14 < this.f271698a.size(); i14++) {
            a aVar = this.f271698a.get(i14);
            c4212y.m19401U((int) (aVar.f271702b - position));
            c4212y.m19402V(4);
            int iM19424u = c4212y.m19424u();
            int iM213351b = m213351b(c4212y.m19385E(iM19424u));
            int i15 = aVar.f271703c - (iM19424u + 8);
            if (iM213351b == 2192) {
                list.add(m213352f(c4212y, i15));
            } else if (iM213351b != 2816 && iM213351b != 2817 && iM213351b != 2819 && iM213351b != 2820) {
                throw new IllegalStateException();
            }
        }
    }

    /* renamed from: g */
    public void m213357g() {
        this.f271698a.clear();
        this.f271699b = 0;
    }
}
