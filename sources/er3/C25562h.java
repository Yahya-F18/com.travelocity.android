package er3;

import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.cars.utils.CarSearchUrlQueryParams;
import com.qualtrics.digital.RequestInterceptor;
import io.ably.lib.util.AgentHeaderCreator;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import okio.Buffer;
import okio.BufferedSource;
import okio.ByteString;
import okio.Okio;
import okio.Source;

/* compiled from: Hpack.java */
/* renamed from: er3.h */
/* loaded from: classes11.dex */
public final class C25562h {

    /* renamed from: a */
    public static final C25560f[] f92333a;

    /* renamed from: b */
    public static final Map<ByteString, Integer> f92334b;

    /* compiled from: Hpack.java */
    /* renamed from: er3.h$a */
    public static final class a {

        /* renamed from: b */
        public final BufferedSource f92336b;

        /* renamed from: c */
        public int f92337c;

        /* renamed from: d */
        public int f92338d;

        /* renamed from: f */
        public int f92340f;

        /* renamed from: a */
        public final List<C25560f> f92335a = new ArrayList();

        /* renamed from: e */
        public C25560f[] f92339e = new C25560f[8];

        /* renamed from: g */
        public int f92341g = 0;

        /* renamed from: h */
        public int f92342h = 0;

        public a(int i14, Source source) {
            this.f92340f = r0.length - 1;
            this.f92337c = i14;
            this.f92338d = i14;
            this.f92336b = Okio.buffer(source);
        }

        /* renamed from: a */
        public final void m75952a() {
            int i14 = this.f92338d;
            int i15 = this.f92342h;
            if (i14 < i15) {
                if (i14 == 0) {
                    m75953b();
                } else {
                    m75955d(i15 - i14);
                }
            }
        }

        /* renamed from: b */
        public final void m75953b() {
            this.f92335a.clear();
            Arrays.fill(this.f92339e, (Object) null);
            this.f92340f = this.f92339e.length - 1;
            this.f92341g = 0;
            this.f92342h = 0;
        }

        /* renamed from: c */
        public final int m75954c(int i14) {
            return this.f92340f + 1 + i14;
        }

        /* renamed from: d */
        public final int m75955d(int i14) {
            int i15;
            int i16 = 0;
            if (i14 > 0) {
                int length = this.f92339e.length;
                while (true) {
                    length--;
                    i15 = this.f92340f;
                    if (length < i15 || i14 <= 0) {
                        break;
                    }
                    int i17 = this.f92339e[length].f92327c;
                    i14 -= i17;
                    this.f92342h -= i17;
                    this.f92341g--;
                    i16++;
                }
                C25560f[] c25560fArr = this.f92339e;
                System.arraycopy(c25560fArr, i15 + 1, c25560fArr, i15 + 1 + i16, this.f92341g);
                this.f92340f += i16;
            }
            return i16;
        }

        /* renamed from: e */
        public List<C25560f> m75956e() {
            ArrayList arrayList = new ArrayList(this.f92335a);
            this.f92335a.clear();
            return arrayList;
        }

        /* renamed from: f */
        public final ByteString m75957f(int i14) {
            return m75960i(i14) ? C25562h.f92333a[i14].f92325a : this.f92339e[m75954c(i14 - C25562h.f92333a.length)].f92325a;
        }

        /* renamed from: g */
        public void m75958g(int i14) {
            this.f92337c = i14;
            this.f92338d = i14;
            m75952a();
        }

        /* renamed from: h */
        public final void m75959h(int i14, C25560f c25560f) {
            this.f92335a.add(c25560f);
            int i15 = c25560f.f92327c;
            if (i14 != -1) {
                i15 -= this.f92339e[m75954c(i14)].f92327c;
            }
            int i16 = this.f92338d;
            if (i15 > i16) {
                m75953b();
                return;
            }
            int iM75955d = m75955d((this.f92342h + i15) - i16);
            if (i14 == -1) {
                int i17 = this.f92341g + 1;
                C25560f[] c25560fArr = this.f92339e;
                if (i17 > c25560fArr.length) {
                    C25560f[] c25560fArr2 = new C25560f[c25560fArr.length * 2];
                    System.arraycopy(c25560fArr, 0, c25560fArr2, c25560fArr.length, c25560fArr.length);
                    this.f92340f = this.f92339e.length - 1;
                    this.f92339e = c25560fArr2;
                }
                int i18 = this.f92340f;
                this.f92340f = i18 - 1;
                this.f92339e[i18] = c25560f;
                this.f92341g++;
            } else {
                this.f92339e[i14 + m75954c(i14) + iM75955d] = c25560f;
            }
            this.f92342h += i15;
        }

        /* renamed from: i */
        public final boolean m75960i(int i14) {
            return i14 >= 0 && i14 <= C25562h.f92333a.length - 1;
        }

        /* renamed from: j */
        public final int m75961j() throws IOException {
            return this.f92336b.readByte() & 255;
        }

        /* renamed from: k */
        public ByteString m75962k() throws IOException {
            int iM75961j = m75961j();
            boolean z14 = (iM75961j & 128) == 128;
            int iM75965n = m75965n(iM75961j, 127);
            return z14 ? ByteString.m181080of(C25564j.m76005d().m76008c(this.f92336b.readByteArray(iM75965n))) : this.f92336b.readByteString(iM75965n);
        }

        /* renamed from: l */
        public void m75963l() throws IOException {
            while (!this.f92336b.exhausted()) {
                byte b14 = this.f92336b.readByte();
                int i14 = b14 & 255;
                if (i14 == 128) {
                    throw new IOException("index == 0");
                }
                if ((b14 & 128) == 128) {
                    m75964m(m75965n(i14, 127) - 1);
                } else if (i14 == 64) {
                    m75967p();
                } else if ((b14 & 64) == 64) {
                    m75966o(m75965n(i14, 63) - 1);
                } else if ((b14 & 32) == 32) {
                    int iM75965n = m75965n(i14, 31);
                    this.f92338d = iM75965n;
                    if (iM75965n < 0 || iM75965n > this.f92337c) {
                        throw new IOException("Invalid dynamic table size update " + this.f92338d);
                    }
                    m75952a();
                } else if (i14 == 16 || i14 == 0) {
                    m75969r();
                } else {
                    m75968q(m75965n(i14, 15) - 1);
                }
            }
        }

        /* renamed from: m */
        public final void m75964m(int i14) throws IOException {
            if (m75960i(i14)) {
                this.f92335a.add(C25562h.f92333a[i14]);
                return;
            }
            int iM75954c = m75954c(i14 - C25562h.f92333a.length);
            if (iM75954c >= 0) {
                C25560f[] c25560fArr = this.f92339e;
                if (iM75954c <= c25560fArr.length - 1) {
                    this.f92335a.add(c25560fArr[iM75954c]);
                    return;
                }
            }
            throw new IOException("Header index too large " + (i14 + 1));
        }

        /* renamed from: n */
        public int m75965n(int i14, int i15) throws IOException {
            int i16 = i14 & i15;
            if (i16 < i15) {
                return i16;
            }
            int i17 = 0;
            while (true) {
                int iM75961j = m75961j();
                if ((iM75961j & 128) == 0) {
                    return i15 + (iM75961j << i17);
                }
                i15 += (iM75961j & 127) << i17;
                i17 += 7;
            }
        }

        /* renamed from: o */
        public final void m75966o(int i14) throws IOException {
            m75959h(-1, new C25560f(m75957f(i14), m75962k()));
        }

        /* renamed from: p */
        public final void m75967p() throws IOException {
            m75959h(-1, new C25560f(C25562h.m75950d(m75962k()), m75962k()));
        }

        /* renamed from: q */
        public final void m75968q(int i14) throws IOException {
            this.f92335a.add(new C25560f(m75957f(i14), m75962k()));
        }

        /* renamed from: r */
        public final void m75969r() throws IOException {
            this.f92335a.add(new C25560f(C25562h.m75950d(m75962k()), m75962k()));
        }
    }

    /* compiled from: Hpack.java */
    /* renamed from: er3.h$b */
    public static final class b {

        /* renamed from: a */
        public final Buffer f92343a;

        public b(Buffer buffer) {
            this.f92343a = buffer;
        }

        /* renamed from: a */
        public void m75970a(ByteString byteString) throws IOException {
            m75972c(byteString.size(), 127, 0);
            this.f92343a.write(byteString);
        }

        /* renamed from: b */
        public void m75971b(List<C25560f> list) throws IOException {
            int size = list.size();
            for (int i14 = 0; i14 < size; i14++) {
                ByteString asciiLowercase = list.get(i14).f92325a.toAsciiLowercase();
                Integer num = (Integer) C25562h.f92334b.get(asciiLowercase);
                if (num != null) {
                    m75972c(num.intValue() + 1, 15, 0);
                    m75970a(list.get(i14).f92326b);
                } else {
                    this.f92343a.writeByte(0);
                    m75970a(asciiLowercase);
                    m75970a(list.get(i14).f92326b);
                }
            }
        }

        /* renamed from: c */
        public void m75972c(int i14, int i15, int i16) throws IOException {
            if (i14 < i15) {
                this.f92343a.writeByte(i14 | i16);
                return;
            }
            this.f92343a.writeByte(i16 | i15);
            int i17 = i14 - i15;
            while (i17 >= 128) {
                this.f92343a.writeByte(128 | (i17 & 127));
                i17 >>>= 7;
            }
            this.f92343a.writeByte(i17);
        }
    }

    static {
        C25560f c25560f = new C25560f(C25560f.f92322h, "");
        ByteString byteString = C25560f.f92319e;
        C25560f c25560f2 = new C25560f(byteString, "GET");
        C25560f c25560f3 = new C25560f(byteString, "POST");
        ByteString byteString2 = C25560f.f92320f;
        C25560f c25560f4 = new C25560f(byteString2, AgentHeaderCreator.AGENT_DIVIDER);
        C25560f c25560f5 = new C25560f(byteString2, "/index.html");
        ByteString byteString3 = C25560f.f92321g;
        C25560f c25560f6 = new C25560f(byteString3, "http");
        C25560f c25560f7 = new C25560f(byteString3, CarSearchUrlQueryParams.SCHEME_HTTPS);
        ByteString byteString4 = C25560f.f92318d;
        f92333a = new C25560f[]{c25560f, c25560f2, c25560f3, c25560f4, c25560f5, c25560f6, c25560f7, new C25560f(byteString4, "200"), new C25560f(byteString4, "204"), new C25560f(byteString4, "206"), new C25560f(byteString4, "304"), new C25560f(byteString4, "400"), new C25560f(byteString4, "404"), new C25560f(byteString4, "500"), new C25560f("accept-charset", ""), new C25560f("accept-encoding", "gzip, deflate"), new C25560f("accept-language", ""), new C25560f("accept-ranges", ""), new C25560f("accept", ""), new C25560f("access-control-allow-origin", ""), new C25560f("age", ""), new C25560f("allow", ""), new C25560f("authorization", ""), new C25560f("cache-control", ""), new C25560f("content-disposition", ""), new C25560f("content-encoding", ""), new C25560f("content-language", ""), new C25560f(RequestInterceptor.CONTENT_LENGTH, ""), new C25560f("content-location", ""), new C25560f("content-range", ""), new C25560f(RequestInterceptor.CONTENT_TYPE, ""), new C25560f("cookie", ""), new C25560f("date", ""), new C25560f("etag", ""), new C25560f("expect", ""), new C25560f("expires", ""), new C25560f(UrlParamsAndKeys.originKey, ""), new C25560f("host", ""), new C25560f("if-match", ""), new C25560f("if-modified-since", ""), new C25560f("if-none-match", ""), new C25560f("if-range", ""), new C25560f("if-unmodified-since", ""), new C25560f("last-modified", ""), new C25560f("link", ""), new C25560f("location", ""), new C25560f("max-forwards", ""), new C25560f("proxy-authenticate", ""), new C25560f("proxy-authorization", ""), new C25560f("range", ""), new C25560f("referer", ""), new C25560f("refresh", ""), new C25560f("retry-after", ""), new C25560f("server", ""), new C25560f("set-cookie", ""), new C25560f("strict-transport-security", ""), new C25560f("transfer-encoding", ""), new C25560f("user-agent", ""), new C25560f("vary", ""), new C25560f("via", ""), new C25560f("www-authenticate", "")};
        f92334b = m75951e();
    }

    /* renamed from: d */
    public static ByteString m75950d(ByteString byteString) throws IOException {
        int size = byteString.size();
        for (int i14 = 0; i14 < size; i14++) {
            byte b14 = byteString.getByte(i14);
            if (b14 >= 65 && b14 <= 90) {
                throw new IOException("PROTOCOL_ERROR response malformed: mixed case name: " + byteString.utf8());
            }
        }
        return byteString;
    }

    /* renamed from: e */
    public static Map<ByteString, Integer> m75951e() {
        LinkedHashMap linkedHashMap = new LinkedHashMap(f92333a.length);
        int i14 = 0;
        while (true) {
            C25560f[] c25560fArr = f92333a;
            if (i14 >= c25560fArr.length) {
                return Collections.unmodifiableMap(linkedHashMap);
            }
            if (!linkedHashMap.containsKey(c25560fArr[i14].f92325a)) {
                linkedHashMap.put(c25560fArr[i14].f92325a, Integer.valueOf(i14));
            }
            i14++;
        }
    }
}
