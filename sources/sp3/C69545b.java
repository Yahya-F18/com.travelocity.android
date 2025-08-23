package sp3;

import com.google.gson.AbstractC19444v;
import com.google.gson.C19427e;
import com.google.gson.InterfaceC19445w;
import com.google.gson.JsonSyntaxException;
import java.io.IOException;
import java.sql.Time;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import tp3.C73923a;
import up3.C76131a;
import up3.C76133c;
import up3.EnumC76132b;

/* compiled from: SqlTimeTypeAdapter.java */
/* renamed from: sp3.b */
/* loaded from: classes10.dex */
public final class C69545b extends AbstractC19444v<Time> {

    /* renamed from: b */
    public static final InterfaceC19445w f278724b = new a();

    /* renamed from: a */
    public final DateFormat f278725a;

    /* compiled from: SqlTimeTypeAdapter.java */
    /* renamed from: sp3.b$a */
    public class a implements InterfaceC19445w {
        @Override // com.google.gson.InterfaceC19445w
        public <T> AbstractC19444v<T> create(C19427e c19427e, C73923a<T> c73923a) {
            Class<? super T> rawType = c73923a.getRawType();
            a aVar = null;
            if (rawType == Time.class) {
                return new C69545b(aVar);
            }
            return null;
        }
    }

    public /* synthetic */ C69545b(a aVar) {
        this();
    }

    @Override // com.google.gson.AbstractC19444v
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public Time read(C76131a c76131a) throws IOException {
        Time time;
        if (c76131a.mo189855I() == EnumC76132b.NULL) {
            c76131a.mo189867y();
            return null;
        }
        String strNextString = c76131a.nextString();
        try {
            synchronized (this) {
                time = new Time(this.f278725a.parse(strNextString).getTime());
            }
            return time;
        } catch (ParseException e14) {
            throw new JsonSyntaxException("Failed parsing '" + strNextString + "' as SQL Time; at path " + c76131a.mo189861m(), e14);
        }
    }

    @Override // com.google.gson.AbstractC19444v
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void write(C76133c c76133c, Time time) throws IOException {
        String str;
        if (time == null) {
            c76133c.mo189884x();
            return;
        }
        synchronized (this) {
            str = this.f278725a.format((Date) time);
        }
        c76133c.mo189878m0(str);
    }

    public C69545b() {
        this.f278725a = new SimpleDateFormat("hh:mm:ss a");
    }
}
