package bj3;

import bj3.AbstractC6655f;
import bj3.AbstractC6657h;
import ej3.C24963d;
import ej3.C24964e;
import ej3.C24972m;
import fj3.C27358a;
import fj3.C27364g;
import fj3.C27365h;
import fj3.C27367j;
import gj3.C30203a;
import gj3.C30204b;
import hj3.C32257a;
import hj3.C32258b;
import hj3.C32261e;
import hj3.InterfaceC32264h;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Reader;
import java.io.Serializable;
import java.io.StringReader;
import java.io.Writer;

/* compiled from: JsonFactory.java */
/* renamed from: bj3.e */
/* loaded from: classes9.dex */
public class C6654e extends AbstractC6665p implements Serializable {

    /* renamed from: m */
    public static final int f34904m = a.m28878i();

    /* renamed from: n */
    public static final int f34905n = AbstractC6657h.a.m28947a();

    /* renamed from: o */
    public static final int f34906o = AbstractC6655f.b.m28907a();

    /* renamed from: p */
    public static final InterfaceC6662m f34907p = C32261e.f121269k;
    private static final long serialVersionUID = 2;

    /* renamed from: d */
    public final transient C30204b f34908d;

    /* renamed from: e */
    public final transient C30203a f34909e;

    /* renamed from: f */
    public int f34910f;

    /* renamed from: g */
    public int f34911g;

    /* renamed from: h */
    public int f34912h;

    /* renamed from: i */
    public AbstractC6660k f34913i;

    /* renamed from: j */
    public InterfaceC6662m f34914j;

    /* renamed from: k */
    public int f34915k;

    /* renamed from: l */
    public final char f34916l;

    /* compiled from: JsonFactory.java */
    /* renamed from: bj3.e$a */
    public enum a implements InterfaceC32264h {
        INTERN_FIELD_NAMES(true),
        CANONICALIZE_FIELD_NAMES(true),
        FAIL_ON_SYMBOL_HASH_OVERFLOW(true),
        USE_THREAD_LOCAL_FOR_BUFFER_RECYCLING(true);


        /* renamed from: d */
        public final boolean f34922d;

        a(boolean z14) {
            this.f34922d = z14;
        }

        /* renamed from: i */
        public static int m28878i() {
            int iMo28879a = 0;
            for (a aVar : values()) {
                if (aVar.mo28880b()) {
                    iMo28879a |= aVar.mo28879a();
                }
            }
            return iMo28879a;
        }

        @Override // hj3.InterfaceC32264h
        /* renamed from: a */
        public int mo28879a() {
            return 1 << ordinal();
        }

        @Override // hj3.InterfaceC32264h
        /* renamed from: b */
        public boolean mo28880b() {
            return this.f34922d;
        }

        /* renamed from: l */
        public boolean m28881l(int i14) {
            return (mo28879a() & i14) != 0;
        }
    }

    public C6654e() {
        this(null);
    }

    /* renamed from: a */
    public C24963d m28853a(Object obj) {
        return C24963d.m74144i(!m28867p(), obj);
    }

    /* renamed from: b */
    public C24964e m28854b(C24963d c24963d, boolean z14) {
        if (c24963d == null) {
            c24963d = C24963d.m74147r();
        }
        return new C24964e(m28866o(), c24963d, z14);
    }

    /* renamed from: c */
    public AbstractC6655f m28855c(Writer writer, C24964e c24964e) throws IOException {
        C27367j c27367j = new C27367j(c24964e, this.f34912h, this.f34913i, writer, this.f34916l);
        int i14 = this.f34915k;
        if (i14 > 0) {
            c27367j.mo28882I(i14);
        }
        InterfaceC6662m interfaceC6662m = this.f34914j;
        if (interfaceC6662m != f34907p) {
            c27367j.mo28884O(interfaceC6662m);
        }
        return c27367j;
    }

    /* renamed from: d */
    public AbstractC6657h m28856d(InputStream inputStream, C24964e c24964e) throws IOException {
        return new C27358a(c24964e, inputStream).m81318c(this.f34911g, this.f34913i, this.f34909e, this.f34908d, this.f34910f);
    }

    /* renamed from: e */
    public AbstractC6657h m28857e(Reader reader, C24964e c24964e) throws IOException {
        return new C27364g(c24964e, this.f34911g, reader, this.f34913i, this.f34908d.m90199n(this.f34910f));
    }

    /* renamed from: f */
    public AbstractC6657h m28858f(byte[] bArr, int i14, int i15, C24964e c24964e) throws IOException {
        return new C27358a(c24964e, bArr, i14, i15).m81318c(this.f34911g, this.f34913i, this.f34909e, this.f34908d, this.f34910f);
    }

    /* renamed from: g */
    public AbstractC6657h m28859g(char[] cArr, int i14, int i15, C24964e c24964e, boolean z14) throws IOException {
        return new C27364g(c24964e, this.f34911g, null, this.f34913i, this.f34908d.m90199n(this.f34910f), cArr, i14, i14 + i15, z14);
    }

    /* renamed from: h */
    public AbstractC6655f m28860h(OutputStream outputStream, C24964e c24964e) throws IOException {
        C27365h c27365h = new C27365h(c24964e, this.f34912h, this.f34913i, outputStream, this.f34916l);
        int i14 = this.f34915k;
        if (i14 > 0) {
            c27365h.mo28882I(i14);
        }
        InterfaceC6662m interfaceC6662m = this.f34914j;
        if (interfaceC6662m != f34907p) {
            c27365h.mo28884O(interfaceC6662m);
        }
        return c27365h;
    }

    /* renamed from: i */
    public Writer m28861i(OutputStream outputStream, EnumC6653d enumC6653d, C24964e c24964e) throws IOException {
        return enumC6653d == EnumC6653d.UTF8 ? new C24972m(c24964e, outputStream) : new OutputStreamWriter(outputStream, enumC6653d.m28851b());
    }

    /* renamed from: o */
    public C32257a m28866o() {
        return a.USE_THREAD_LOCAL_FOR_BUFFER_RECYCLING.m28881l(this.f34910f) ? C32258b.m95537a() : new C32257a();
    }

    /* renamed from: p */
    public boolean m28867p() {
        return false;
    }

    /* renamed from: q */
    public boolean m28868q() {
        return true;
    }

    /* renamed from: r */
    public AbstractC6655f m28869r(OutputStream outputStream, EnumC6653d enumC6653d) throws IOException {
        C24964e c24964eM28854b = m28854b(m28853a(outputStream), false);
        c24964eM28854b.m74181u(enumC6653d);
        return enumC6653d == EnumC6653d.UTF8 ? m28860h(m28863l(outputStream, c24964eM28854b), c24964eM28854b) : m28855c(m28865n(m28861i(outputStream, enumC6653d, c24964eM28854b), c24964eM28854b), c24964eM28854b);
    }

    public Object readResolve() {
        return new C6654e(this, this.f34913i);
    }

    /* renamed from: s */
    public AbstractC6655f m28870s(Writer writer) throws IOException {
        C24964e c24964eM28854b = m28854b(m28853a(writer), false);
        return m28855c(m28865n(writer, c24964eM28854b), c24964eM28854b);
    }

    /* renamed from: t */
    public AbstractC6657h m28871t(InputStream inputStream) throws IOException {
        C24964e c24964eM28854b = m28854b(m28853a(inputStream), false);
        return m28856d(m28862j(inputStream, c24964eM28854b), c24964eM28854b);
    }

    /* renamed from: u */
    public AbstractC6657h m28872u(Reader reader) throws IOException {
        C24964e c24964eM28854b = m28854b(m28853a(reader), false);
        return m28857e(m28864m(reader, c24964eM28854b), c24964eM28854b);
    }

    /* renamed from: v */
    public AbstractC6657h m28873v(String str) throws IOException {
        int length = str.length();
        if (length > 32768 || !m28868q()) {
            return m28872u(new StringReader(str));
        }
        C24964e c24964eM28854b = m28854b(m28853a(str), true);
        char[] cArrM74169i = c24964eM28854b.m74169i(length);
        str.getChars(0, length, cArrM74169i, 0);
        return m28859g(cArrM74169i, 0, length, c24964eM28854b, true);
    }

    /* renamed from: w */
    public AbstractC6657h m28874w(byte[] bArr) throws IOException {
        return m28858f(bArr, 0, bArr.length, m28854b(m28853a(bArr), true));
    }

    /* renamed from: x */
    public AbstractC6660k mo28875x() {
        return this.f34913i;
    }

    /* renamed from: y */
    public boolean m28876y() {
        return false;
    }

    /* renamed from: z */
    public C6654e m28877z(AbstractC6660k abstractC6660k) {
        this.f34913i = abstractC6660k;
        return this;
    }

    public C6654e(AbstractC6660k abstractC6660k) {
        this.f34908d = C30204b.m90187j();
        this.f34909e = C30203a.m90149u();
        this.f34910f = f34904m;
        this.f34911g = f34905n;
        this.f34912h = f34906o;
        this.f34914j = f34907p;
        this.f34913i = abstractC6660k;
        this.f34916l = '\"';
    }

    public C6654e(C6654e c6654e, AbstractC6660k abstractC6660k) {
        this.f34908d = C30204b.m90187j();
        this.f34909e = C30203a.m90149u();
        this.f34910f = f34904m;
        this.f34911g = f34905n;
        this.f34912h = f34906o;
        this.f34914j = f34907p;
        this.f34913i = abstractC6660k;
        this.f34910f = c6654e.f34910f;
        this.f34911g = c6654e.f34911g;
        this.f34912h = c6654e.f34912h;
        this.f34914j = c6654e.f34914j;
        this.f34915k = c6654e.f34915k;
        this.f34916l = c6654e.f34916l;
    }

    /* renamed from: j */
    public final InputStream m28862j(InputStream inputStream, C24964e c24964e) throws IOException {
        return inputStream;
    }

    /* renamed from: l */
    public final OutputStream m28863l(OutputStream outputStream, C24964e c24964e) throws IOException {
        return outputStream;
    }

    /* renamed from: m */
    public final Reader m28864m(Reader reader, C24964e c24964e) throws IOException {
        return reader;
    }

    /* renamed from: n */
    public final Writer m28865n(Writer writer, C24964e c24964e) throws IOException {
        return writer;
    }
}
