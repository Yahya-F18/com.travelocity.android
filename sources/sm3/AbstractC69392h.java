package sm3;

import com.google.crypto.tink.shaded.protobuf.AbstractC19241i;
import com.google.crypto.tink.shaded.protobuf.InterfaceC19266q0;
import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import zm3.C88047y;

/* compiled from: KeyTypeManager.java */
/* renamed from: sm3.h */
/* loaded from: classes10.dex */
public abstract class AbstractC69392h<KeyProtoT extends InterfaceC19266q0> {

    /* renamed from: a */
    public final Class<KeyProtoT> f278116a;

    /* renamed from: b */
    public final Map<Class<?>, b<?, KeyProtoT>> f278117b;

    /* renamed from: c */
    public final Class<?> f278118c;

    /* compiled from: KeyTypeManager.java */
    /* renamed from: sm3.h$a */
    public static abstract class a<KeyFormatProtoT extends InterfaceC19266q0, KeyT> {

        /* renamed from: a */
        public final Class<KeyFormatProtoT> f278119a;

        public a(Class<KeyFormatProtoT> cls) {
            this.f278119a = cls;
        }

        /* renamed from: a */
        public abstract KeyT mo216697a(KeyFormatProtoT keyformatprotot) throws GeneralSecurityException;

        /* renamed from: b */
        public final Class<KeyFormatProtoT> m216698b() {
            return this.f278119a;
        }

        /* renamed from: c */
        public abstract KeyFormatProtoT mo216699c(AbstractC19241i abstractC19241i) throws InvalidProtocolBufferException;

        /* renamed from: d */
        public abstract void mo216700d(KeyFormatProtoT keyformatprotot) throws GeneralSecurityException;
    }

    /* compiled from: KeyTypeManager.java */
    /* renamed from: sm3.h$b */
    public static abstract class b<PrimitiveT, KeyT> {

        /* renamed from: a */
        public final Class<PrimitiveT> f278120a;

        public b(Class<PrimitiveT> cls) {
            this.f278120a = cls;
        }

        /* renamed from: a */
        public abstract PrimitiveT mo216701a(KeyT keyt) throws GeneralSecurityException;

        /* renamed from: b */
        public final Class<PrimitiveT> m216702b() {
            return this.f278120a;
        }
    }

    @SafeVarargs
    public AbstractC69392h(Class<KeyProtoT> cls, b<?, KeyProtoT>... bVarArr) {
        this.f278116a = cls;
        HashMap map = new HashMap();
        for (b<?, KeyProtoT> bVar : bVarArr) {
            if (map.containsKey(bVar.m216702b())) {
                throw new IllegalArgumentException("KeyTypeManager constructed with duplicate factories for primitive " + bVar.m216702b().getCanonicalName());
            }
            map.put(bVar.m216702b(), bVar);
        }
        if (bVarArr.length > 0) {
            this.f278118c = bVarArr[0].m216702b();
        } else {
            this.f278118c = Void.class;
        }
        this.f278117b = Collections.unmodifiableMap(map);
    }

    /* renamed from: a */
    public final Class<?> m216688a() {
        return this.f278118c;
    }

    /* renamed from: b */
    public final Class<KeyProtoT> m216689b() {
        return this.f278116a;
    }

    /* renamed from: c */
    public abstract String mo216690c();

    /* renamed from: d */
    public final <P> P m216691d(KeyProtoT keyprotot, Class<P> cls) throws GeneralSecurityException {
        b<?, KeyProtoT> bVar = this.f278117b.get(cls);
        if (bVar != null) {
            return (P) bVar.mo216701a(keyprotot);
        }
        throw new IllegalArgumentException("Requested primitive class " + cls.getCanonicalName() + " not supported.");
    }

    /* renamed from: e */
    public abstract a<?, KeyProtoT> mo216692e();

    /* renamed from: f */
    public abstract C88047y.c mo216693f();

    /* renamed from: g */
    public abstract KeyProtoT mo216694g(AbstractC19241i abstractC19241i) throws InvalidProtocolBufferException;

    /* renamed from: h */
    public final Set<Class<?>> m216695h() {
        return this.f278117b.keySet();
    }

    /* renamed from: i */
    public abstract void mo216696i(KeyProtoT keyprotot) throws GeneralSecurityException;
}
