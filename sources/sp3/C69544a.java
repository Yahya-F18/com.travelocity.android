package sp3;

import com.google.gson.AbstractC19444v;
import com.google.gson.C19427e;
import com.google.gson.InterfaceC19445w;
import com.google.gson.JsonSyntaxException;
import java.io.IOException;
import java.sql.Date;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import tp3.C73923a;
import up3.C76131a;
import up3.C76133c;
import up3.EnumC76132b;

/* compiled from: SqlDateTypeAdapter.java */
/* renamed from: sp3.a */
/* loaded from: classes10.dex */
public final class C69544a extends AbstractC19444v<Date> {

    /* renamed from: b */
    public static final InterfaceC19445w f278722b = new a();

    /* renamed from: a */
    public final DateFormat f278723a;

    /* compiled from: SqlDateTypeAdapter.java */
    /* renamed from: sp3.a$a */
    public class a implements InterfaceC19445w {
        @Override // com.google.gson.InterfaceC19445w
        public <T> AbstractC19444v<T> create(C19427e c19427e, C73923a<T> c73923a) {
            Class<? super T> rawType = c73923a.getRawType();
            a aVar = null;
            if (rawType == Date.class) {
                return new C69544a(aVar);
            }
            return null;
        }
    }

    public /* synthetic */ C69544a(a aVar) {
        this();
    }

    @Override // com.google.gson.AbstractC19444v
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public Date read(C76131a c76131a) throws IOException {
        java.util.Date date;
        if (c76131a.mo189855I() == EnumC76132b.NULL) {
            c76131a.mo189867y();
            return null;
        }
        String strNextString = c76131a.nextString();
        try {
            synchronized (this) {
                date = this.f278723a.parse(strNextString);
            }
            return new Date(date.getTime());
        } catch (ParseException e14) {
            throw new JsonSyntaxException("Failed parsing '" + strNextString + "' as SQL Date; at path " + c76131a.mo189861m(), e14);
        }
    }

    @Override // com.google.gson.AbstractC19444v
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void write(C76133c c76133c, Date date) throws IOException {
        String str;
        if (date == null) {
            c76133c.mo189884x();
            return;
        }
        synchronized (this) {
            str = this.f278723a.format((java.util.Date) date);
        }
        c76133c.mo189878m0(str);
    }

    public C69544a() {
        this.f278723a = new SimpleDateFormat("MMM d, yyyy");
    }
}
