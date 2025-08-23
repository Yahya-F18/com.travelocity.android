package pp3;

import com.google.gson.AbstractC19444v;
import com.google.gson.C19427e;
import com.google.gson.InterfaceC19445w;
import com.google.gson.JsonSyntaxException;
import java.io.IOException;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.ParsePosition;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import op3.C58188e;
import op3.C58193j;
import qp3.C62893a;
import tp3.C73923a;
import up3.C76131a;
import up3.C76133c;
import up3.EnumC76132b;

/* compiled from: DateTypeAdapter.java */
/* renamed from: pp3.c */
/* loaded from: classes10.dex */
public final class C60787c extends AbstractC19444v<Date> {

    /* renamed from: b */
    public static final InterfaceC19445w f241886b = new a();

    /* renamed from: a */
    public final List<DateFormat> f241887a;

    /* compiled from: DateTypeAdapter.java */
    /* renamed from: pp3.c$a */
    public class a implements InterfaceC19445w {
        @Override // com.google.gson.InterfaceC19445w
        public <T> AbstractC19444v<T> create(C19427e c19427e, C73923a<T> c73923a) {
            if (c73923a.getRawType() == Date.class) {
                return new C60787c();
            }
            return null;
        }
    }

    public C60787c() {
        ArrayList arrayList = new ArrayList();
        this.f241887a = arrayList;
        Locale locale = Locale.US;
        arrayList.add(DateFormat.getDateTimeInstance(2, 2, locale));
        if (!Locale.getDefault().equals(locale)) {
            arrayList.add(DateFormat.getDateTimeInstance(2, 2));
        }
        if (C58188e.m182050d()) {
            arrayList.add(C58193j.m182070c(2, 2));
        }
    }

    /* renamed from: a */
    public final Date m189843a(C76131a c76131a) throws IOException {
        String strNextString = c76131a.nextString();
        synchronized (this.f241887a) {
            try {
                Iterator<DateFormat> it = this.f241887a.iterator();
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
    public Date read(C76131a c76131a) throws IOException {
        if (c76131a.mo189855I() != EnumC76132b.NULL) {
            return m189843a(c76131a);
        }
        c76131a.mo189867y();
        return null;
    }

    @Override // com.google.gson.AbstractC19444v
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public void write(C76133c c76133c, Date date) throws IOException {
        String str;
        if (date == null) {
            c76133c.mo189884x();
            return;
        }
        DateFormat dateFormat = this.f241887a.get(0);
        synchronized (this.f241887a) {
            str = dateFormat.format(date);
        }
        c76133c.mo189878m0(str);
    }
}
