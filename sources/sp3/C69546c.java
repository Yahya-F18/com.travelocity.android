package sp3;

import com.google.gson.AbstractC19444v;
import com.google.gson.C19427e;
import com.google.gson.InterfaceC19445w;
import java.io.IOException;
import java.sql.Timestamp;
import java.util.Date;
import tp3.C73923a;
import up3.C76131a;
import up3.C76133c;

/* compiled from: SqlTimestampTypeAdapter.java */
/* renamed from: sp3.c */
/* loaded from: classes10.dex */
public class C69546c extends AbstractC19444v<Timestamp> {

    /* renamed from: b */
    public static final InterfaceC19445w f278726b = new a();

    /* renamed from: a */
    public final AbstractC19444v<Date> f278727a;

    /* compiled from: SqlTimestampTypeAdapter.java */
    /* renamed from: sp3.c$a */
    public class a implements InterfaceC19445w {
        @Override // com.google.gson.InterfaceC19445w
        public <T> AbstractC19444v<T> create(C19427e c19427e, C73923a<T> c73923a) {
            a aVar = null;
            if (c73923a.getRawType() == Timestamp.class) {
                return new C69546c(c19427e.m53911q(Date.class), aVar);
            }
            return null;
        }
    }

    public /* synthetic */ C69546c(AbstractC19444v abstractC19444v, a aVar) {
        this(abstractC19444v);
    }

    @Override // com.google.gson.AbstractC19444v
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public Timestamp read(C76131a c76131a) throws IOException {
        Date date = this.f278727a.read(c76131a);
        if (date != null) {
            return new Timestamp(date.getTime());
        }
        return null;
    }

    @Override // com.google.gson.AbstractC19444v
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void write(C76133c c76133c, Timestamp timestamp) throws IOException {
        this.f278727a.write(c76133c, timestamp);
    }

    public C69546c(AbstractC19444v<Date> abstractC19444v) {
        this.f278727a = abstractC19444v;
    }
}
