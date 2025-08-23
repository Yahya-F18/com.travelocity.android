package nj3;

import ak3.C1263h;
import bj3.AbstractC6657h;
import bj3.EnumC6659j;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.exc.InvalidFormatException;
import hj3.C32273q;
import ij3.AbstractC34818g;
import ij3.AbstractC34821j;
import java.io.File;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.Currency;
import java.util.IllformedLocaleException;
import java.util.Locale;
import java.util.TimeZone;
import java.util.regex.Pattern;
import kj3.EnumC40596b;
import kj3.EnumC40599e;
import zj3.EnumC87919f;

/* compiled from: FromStringDeserializer.java */
/* renamed from: nj3.o */
/* loaded from: classes10.dex */
public abstract class AbstractC55340o<T> extends AbstractC55323f0<T> {

    /* compiled from: FromStringDeserializer.java */
    /* renamed from: nj3.o$a */
    public static class a extends AbstractC55340o<Object> {
        private static final long serialVersionUID = 1;

        /* renamed from: h */
        public final int f219119h;

        public a(Class<?> cls, int i14) {
            super(cls);
            this.f219119h = i14;
        }

        /* renamed from: B0 */
        public final Locale m172323B0(String str, int i14, String str2, String str3, int i15) {
            String strSubstring = "";
            if (i15 > 0 && i15 > i14) {
                try {
                    strSubstring = str.substring(i14 + 1, i15);
                } catch (IllformedLocaleException unused) {
                    return new Locale(str2, str3, "");
                }
            }
            String strSubstring2 = str.substring(i15 + 2);
            if (strSubstring2.indexOf(95) < 0 && strSubstring2.indexOf(45) < 0) {
                return new Locale.Builder().setLanguage(str2).setRegion(str3).setVariant(strSubstring).setScript(strSubstring2).build();
            }
            if (strSubstring2.indexOf(95) < 0) {
                return new Locale.Builder().setLanguage(str2).setRegion(str3).setVariant(strSubstring).setExtension(strSubstring2.charAt(0), strSubstring2.substring(strSubstring2.indexOf(45) + 1)).build();
            }
            int iIndexOf = strSubstring2.indexOf(95);
            return new Locale.Builder().setLanguage(str2).setRegion(str3).setVariant(strSubstring).setScript(strSubstring2.substring(0, iIndexOf)).setExtension(strSubstring2.charAt(iIndexOf + 1), strSubstring2.substring(iIndexOf + 3)).build();
        }

        /* renamed from: C0 */
        public final Locale m172324C0(String str, AbstractC34818g abstractC34818g) throws IOException {
            int iM172325D0 = m172325D0(str);
            if (iM172325D0 < 0) {
                return new Locale(str);
            }
            String strSubstring = str.substring(0, iM172325D0);
            String strSubstring2 = str.substring(iM172325D0 + 1);
            int iM172325D02 = m172325D0(strSubstring2);
            if (iM172325D02 < 0) {
                return new Locale(strSubstring, strSubstring2);
            }
            String strSubstring3 = strSubstring2.substring(0, iM172325D02);
            int iIndexOf = strSubstring2.indexOf("_#");
            return iIndexOf < 0 ? new Locale(strSubstring, strSubstring3, strSubstring2.substring(iM172325D02 + 1)) : m172323B0(strSubstring2, iM172325D02, strSubstring, strSubstring3, iIndexOf);
        }

        /* renamed from: D0 */
        public int m172325D0(String str) {
            int length = str.length();
            for (int i14 = 0; i14 < length; i14++) {
                char cCharAt = str.charAt(i14);
                if (cCharAt == '_' || cCharAt == '-') {
                    return i14;
                }
            }
            return -1;
        }

        @Override // ij3.AbstractC34822k
        public Object getEmptyValue(AbstractC34818g abstractC34818g) throws JsonMappingException {
            int i14 = this.f219119h;
            return i14 != 3 ? i14 != 8 ? super.getEmptyValue(abstractC34818g) : Locale.ROOT : URI.create("");
        }

        @Override // nj3.AbstractC55340o
        /* renamed from: t0 */
        public Object mo172296t0(String str, AbstractC34818g abstractC34818g) throws IOException {
            switch (this.f219119h) {
                case 1:
                    return new File(str);
                case 2:
                    return new URL(str);
                case 3:
                    return URI.create(str);
                case 4:
                    try {
                        return abstractC34818g.m103944F(str);
                    } catch (Exception e14) {
                        return abstractC34818g.m103983b0(this.f219015d, str, C1263h.m3859F(e14));
                    }
                case 5:
                    return abstractC34818g.mo103763m().m276585B(str);
                case 6:
                    return Currency.getInstance(str);
                case 7:
                    return Pattern.compile(str);
                case 8:
                    return m172324C0(str, abstractC34818g);
                case 9:
                    return Charset.forName(str);
                case 10:
                    return TimeZone.getTimeZone(str);
                case 11:
                    return InetAddress.getByName(str);
                case 12:
                    if (str.startsWith("[")) {
                        int iLastIndexOf = str.lastIndexOf(93);
                        if (iLastIndexOf == -1) {
                            throw new InvalidFormatException(abstractC34818g.m103980Y(), "Bracketed IPv6 address must contain closing bracket", str, InetSocketAddress.class);
                        }
                        int iIndexOf = str.indexOf(58, iLastIndexOf);
                        return new InetSocketAddress(str.substring(0, iLastIndexOf + 1), iIndexOf > -1 ? Integer.parseInt(str.substring(iIndexOf + 1)) : 0);
                    }
                    int iIndexOf2 = str.indexOf(58);
                    if (iIndexOf2 >= 0) {
                        int i14 = iIndexOf2 + 1;
                        if (str.indexOf(58, i14) < 0) {
                            return new InetSocketAddress(str.substring(0, iIndexOf2), Integer.parseInt(str.substring(i14)));
                        }
                    }
                    return new InetSocketAddress(str, 0);
                default:
                    C32273q.m95602c();
                    return null;
            }
        }

        @Override // nj3.AbstractC55340o
        /* renamed from: w0 */
        public Object mo172320w0(AbstractC34818g abstractC34818g) throws IOException {
            return getEmptyValue(abstractC34818g);
        }

        @Override // nj3.AbstractC55340o
        /* renamed from: y0 */
        public boolean mo172322y0() {
            return this.f219119h != 7;
        }
    }

    /* compiled from: FromStringDeserializer.java */
    /* renamed from: nj3.o$b */
    public static class b extends AbstractC55340o<Object> {
        public b() {
            super(StringBuilder.class);
        }

        @Override // nj3.AbstractC55340o, ij3.AbstractC34822k
        public Object deserialize(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
            String strMo28918N0 = abstractC6657h.mo28918N0();
            return strMo28918N0 != null ? mo172296t0(strMo28918N0, abstractC34818g) : super.deserialize(abstractC6657h, abstractC34818g);
        }

        @Override // ij3.AbstractC34822k
        public Object getEmptyValue(AbstractC34818g abstractC34818g) throws JsonMappingException {
            return new StringBuilder();
        }

        @Override // nj3.AbstractC55340o, nj3.AbstractC55323f0, ij3.AbstractC34822k
        public EnumC87919f logicalType() {
            return EnumC87919f.Textual;
        }

        @Override // nj3.AbstractC55340o
        /* renamed from: t0 */
        public Object mo172296t0(String str, AbstractC34818g abstractC34818g) throws IOException {
            return new StringBuilder(str);
        }
    }

    public AbstractC55340o(Class<?> cls) {
        super(cls);
    }

    /* renamed from: A0 */
    public static Class<?>[] m172317A0() {
        return new Class[]{File.class, URL.class, URI.class, Class.class, AbstractC34821j.class, Currency.class, Pattern.class, Locale.class, Charset.class, TimeZone.class, InetAddress.class, InetSocketAddress.class, StringBuilder.class};
    }

    /* renamed from: z0 */
    public static AbstractC55340o<?> m172318z0(Class<?> cls) {
        int i14;
        if (cls == File.class) {
            i14 = 1;
        } else if (cls == URL.class) {
            i14 = 2;
        } else if (cls == URI.class) {
            i14 = 3;
        } else if (cls == Class.class) {
            i14 = 4;
        } else if (cls == AbstractC34821j.class) {
            i14 = 5;
        } else if (cls == Currency.class) {
            i14 = 6;
        } else if (cls == Pattern.class) {
            i14 = 7;
        } else if (cls == Locale.class) {
            i14 = 8;
        } else if (cls == Charset.class) {
            i14 = 9;
        } else if (cls == TimeZone.class) {
            i14 = 10;
        } else if (cls == InetAddress.class) {
            i14 = 11;
        } else {
            if (cls != InetSocketAddress.class) {
                if (cls == StringBuilder.class) {
                    return new b();
                }
                return null;
            }
            i14 = 12;
        }
        return new a(cls, i14);
    }

    @Override // ij3.AbstractC34822k
    public T deserialize(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
        String strMo28918N0 = abstractC6657h.mo28918N0();
        if (strMo28918N0 == null) {
            EnumC6659j enumC6659jMo28929g = abstractC6657h.mo28929g();
            if (enumC6659jMo28929g != EnumC6659j.START_OBJECT) {
                return (T) m172321x0(abstractC6657h, abstractC34818g, enumC6659jMo28929g);
            }
            strMo28918N0 = abstractC34818g.m103942E(abstractC6657h, this, this.f219015d);
        }
        if (strMo28918N0.isEmpty()) {
            return (T) m172319v0(abstractC34818g);
        }
        if (mo172322y0()) {
            String strTrim = strMo28918N0.trim();
            if (strTrim != strMo28918N0 && strTrim.isEmpty()) {
                return (T) m172319v0(abstractC34818g);
            }
            strMo28918N0 = strTrim;
        }
        try {
            return mo172296t0(strMo28918N0, abstractC34818g);
        } catch (IllegalArgumentException | MalformedURLException e14) {
            String message = e14.getMessage();
            String str = "not a valid textual representation";
            if (message != null) {
                str = "not a valid textual representation, problem: " + message;
            }
            throw abstractC34818g.m103973T0(strMo28918N0, this.f219015d, str).m49486q(e14);
        }
    }

    @Override // nj3.AbstractC55323f0, ij3.AbstractC34822k
    public EnumC87919f logicalType() {
        return EnumC87919f.OtherScalar;
    }

    /* renamed from: t0 */
    public abstract T mo172296t0(String str, AbstractC34818g abstractC34818g) throws IOException;

    /* renamed from: u0 */
    public T mo172297u0(Object obj, AbstractC34818g abstractC34818g) throws IOException {
        abstractC34818g.m103947G0(this, "Don't know how to convert embedded Object of type %s into %s", obj.getClass().getName(), this.f219015d.getName());
        return null;
    }

    /* renamed from: v0 */
    public Object m172319v0(AbstractC34818g abstractC34818g) throws IOException {
        EnumC40596b enumC40596bM103946G = abstractC34818g.m103946G(logicalType(), this.f219015d, EnumC40599e.EmptyString);
        if (enumC40596bM103946G == EnumC40596b.Fail) {
            abstractC34818g.m103947G0(this, "Cannot coerce empty String (\"\") to %s (but could if enabling coercion using `CoercionConfig`)", m172167n());
        }
        return enumC40596bM103946G == EnumC40596b.AsNull ? getNullValue(abstractC34818g) : enumC40596bM103946G == EnumC40596b.AsEmpty ? getEmptyValue(abstractC34818g) : mo172320w0(abstractC34818g);
    }

    /* renamed from: w0 */
    public Object mo172320w0(AbstractC34818g abstractC34818g) throws IOException {
        return getNullValue(abstractC34818g);
    }

    /* renamed from: x0 */
    public Object m172321x0(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, EnumC6659j enumC6659j) throws IOException {
        if (enumC6659j == EnumC6659j.START_ARRAY) {
            return mo138753o(abstractC6657h, abstractC34818g);
        }
        if (enumC6659j != EnumC6659j.VALUE_EMBEDDED_OBJECT) {
            return abstractC34818g.m103990i0(this.f219015d, abstractC6657h);
        }
        Object objMo4107O = abstractC6657h.mo4107O();
        if (objMo4107O == null) {
            return null;
        }
        return this.f219015d.isAssignableFrom(objMo4107O.getClass()) ? objMo4107O : mo172297u0(objMo4107O, abstractC34818g);
    }

    /* renamed from: y0 */
    public boolean mo172322y0() {
        return true;
    }
}
