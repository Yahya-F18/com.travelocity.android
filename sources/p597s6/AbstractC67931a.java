package p597s6;

import androidx.media3.common.util.C4212y;
import com.expedia.bookings.data.SuggestionResultType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: Atom.java */
/* renamed from: s6.a */
/* loaded from: classes12.dex */
public abstract class AbstractC67931a {

    /* renamed from: a */
    public final int f271561a;

    /* compiled from: Atom.java */
    /* renamed from: s6.a$a */
    public static final class a extends AbstractC67931a {

        /* renamed from: b */
        public final long f271562b;

        /* renamed from: c */
        public final List<b> f271563c;

        /* renamed from: d */
        public final List<a> f271564d;

        public a(int i14, long j14) {
            super(i14);
            this.f271562b = j14;
            this.f271563c = new ArrayList();
            this.f271564d = new ArrayList();
        }

        /* renamed from: d */
        public void m213211d(a aVar) {
            this.f271564d.add(aVar);
        }

        /* renamed from: e */
        public void m213212e(b bVar) {
            this.f271563c.add(bVar);
        }

        /* renamed from: f */
        public a m213213f(int i14) {
            int size = this.f271564d.size();
            for (int i15 = 0; i15 < size; i15++) {
                a aVar = this.f271564d.get(i15);
                if (aVar.f271561a == i14) {
                    return aVar;
                }
            }
            return null;
        }

        /* renamed from: g */
        public b m213214g(int i14) {
            int size = this.f271563c.size();
            for (int i15 = 0; i15 < size; i15++) {
                b bVar = this.f271563c.get(i15);
                if (bVar.f271561a == i14) {
                    return bVar;
                }
            }
            return null;
        }

        @Override // p597s6.AbstractC67931a
        public String toString() {
            return AbstractC67931a.m213208a(this.f271561a) + " leaves: " + Arrays.toString(this.f271563c.toArray()) + " containers: " + Arrays.toString(this.f271564d.toArray());
        }
    }

    /* compiled from: Atom.java */
    /* renamed from: s6.a$b */
    public static final class b extends AbstractC67931a {

        /* renamed from: b */
        public final C4212y f271565b;

        public b(int i14, C4212y c4212y) {
            super(i14);
            this.f271565b = c4212y;
        }
    }

    public AbstractC67931a(int i14) {
        this.f271561a = i14;
    }

    /* renamed from: a */
    public static String m213208a(int i14) {
        return "" + ((char) ((i14 >> 24) & SuggestionResultType.REGION)) + ((char) ((i14 >> 16) & SuggestionResultType.REGION)) + ((char) ((i14 >> 8) & SuggestionResultType.REGION)) + ((char) (i14 & SuggestionResultType.REGION));
    }

    /* renamed from: b */
    public static int m213209b(int i14) {
        return i14 & 16777215;
    }

    /* renamed from: c */
    public static int m213210c(int i14) {
        return (i14 >> 24) & SuggestionResultType.REGION;
    }

    public String toString() {
        return m213208a(this.f271561a);
    }
}
