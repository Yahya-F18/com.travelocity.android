package pp3;

import com.google.gson.AbstractC19444v;
import com.google.gson.InterfaceC19445w;
import com.google.gson.JsonSyntaxException;
import java.io.IOException;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import op3.C58188e;
import op3.C58193j;
import qp3.C62893a;
import up3.C76131a;
import up3.C76133c;
import up3.EnumC76132b;

/* compiled from: DefaultDateTypeAdapter.java */
/* renamed from: pp3.d */
/* loaded from: classes10.dex */
public final class C60788d<T extends Date> extends AbstractC19444v<T> {

    /* renamed from: a */
    public final b<T> f241888a;

    /* renamed from: b */
    public final List<DateFormat> f241889b;

    /* renamed from: a */
    private Date m189846a(C76131a c76131a) throws IOException {
        String strNextString = c76131a.nextString();
        synchronized (this.f241889b) {
            try {
                Iterator<DateFormat> it = this.f241889b.iterator();
                while (it.hasNext()) {
                    try {
                        return it.next().parse(strNextString);
                    } catch (ParseException unused) {
                    }
                }
                try {
                    return C62893a.m195818c(strNextString, new ParsePosition(0));
                } catch (ParseException e14) {
                    throw new JsonSyntaxException("Failed parsing '" + strNextString + "' as Date; at path " + c76131a.mo189861m(), e14);
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    @Override // com.google.gson.AbstractC19444v
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public T read(C76131a c76131a) throws IOException {
        if (c76131a.mo189855I() == EnumC76132b.NULL) {
            c76131a.mo189867y();
            return null;
        }
        return (T) this.f241888a.mo189852d(m189846a(c76131a));
    }

    @Override // com.google.gson.AbstractC19444v
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public void write(C76133c c76133c, Date date) throws IOException {
        String str;
        if (date == null) {
            c76133c.mo189884x();
            return;
        }
        DateFormat dateFormat = this.f241889b.get(0);
        synchronized (this.f241889b) {
            str = dateFormat.format(date);
        }
        c76133c.mo189878m0(str);
    }

    public String toString() {
        DateFormat dateFormat = this.f241889b.get(0);
        if (dateFormat instanceof SimpleDateFormat) {
            return "DefaultDateTypeAdapter(" + ((SimpleDateFormat) dateFormat).toPattern() + ')';
        }
        return "DefaultDateTypeAdapter(" + dateFormat.getClass().getSimpleName() + ')';
    }

    public C60788d(b<T> bVar, String str) {
        ArrayList arrayList = new ArrayList();
        this.f241889b = arrayList;
        Objects.requireNonNull(bVar);
        this.f241888a = bVar;
        Locale locale = Locale.US;
        arrayList.add(new SimpleDateFormat(str, locale));
        if (Locale.getDefault().equals(locale)) {
            return;
        }
        arrayList.add(new SimpleDateFormat(str));
    }

    public C60788d(b<T> bVar, int i14, int i15) {
        ArrayList arrayList = new ArrayList();
        this.f241889b = arrayList;
        Objects.requireNonNull(bVar);
        this.f241888a = bVar;
        Locale locale = Locale.US;
        arrayList.add(DateFormat.getDateTimeInstance(i14, i15, locale));
        if (!Locale.getDefault().equals(locale)) {
            arrayList.add(DateFormat.getDateTimeInstance(i14, i15));
        }
        if (C58188e.m182050d()) {
            arrayList.add(C58193j.m182070c(i14, i15));
        }
    }

    /* compiled from: DefaultDateTypeAdapter.java */
    /* renamed from: pp3.d$b */
    public static abstract class b<T extends Date> {

        /* renamed from: b */
        public static final b<Date> f241890b = new a(Date.class);

        /* renamed from: a */
        public final Class<T> f241891a;

        public b(Class<T> cls) {
            this.f241891a = cls;
        }

        /* renamed from: a */
        public final InterfaceC19445w m189849a(int i14, int i15) {
            return m189851c(new C60788d<>(this, i14, i15));
        }

        /* renamed from: b */
        public final InterfaceC19445w m189850b(String str) {
            return m189851c(new C60788d<>(this, str));
        }

        /* renamed from: c */
        public final InterfaceC19445w m189851c(C60788d<T> c60788d) {
            return C60799o.m189917a(this.f241891a, c60788d);
        }

        /* renamed from: d */
        public abstract T mo189852d(Date date);

        /* compiled from: DefaultDateTypeAdapter.java */
        /* renamed from: pp3.d$b$a */
        public class a extends b<Date> {
            public a(Class cls) {
                super(cls);
            }

            @Override // pp3.C60788d.b
            /* renamed from: d */
            public Date mo189852d(Date date) {
                return date;
            }
        }
    }
}
