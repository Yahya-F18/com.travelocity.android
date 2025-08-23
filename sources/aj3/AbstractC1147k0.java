package aj3;

import com.expedia.bookings.reviews.ReviewsScreenConstantsKt;
import java.io.Serializable;

/* compiled from: ObjectIdGenerator.java */
/* renamed from: aj3.k0 */
/* loaded from: classes3.dex */
public abstract class AbstractC1147k0<T> implements Serializable {

    /* compiled from: ObjectIdGenerator.java */
    /* renamed from: aj3.k0$a */
    public static final class a implements Serializable {
        private static final long serialVersionUID = 1;

        /* renamed from: d */
        public final Class<?> f5922d;

        /* renamed from: e */
        public final Class<?> f5923e;

        /* renamed from: f */
        public final Object f5924f;

        /* renamed from: g */
        public final int f5925g;

        public a(Class<?> cls, Class<?> cls2, Object obj) {
            if (obj == null) {
                throw new IllegalArgumentException("Can not construct IdKey for null key");
            }
            this.f5922d = cls;
            this.f5923e = cls2;
            this.f5924f = obj;
            int iHashCode = obj.hashCode() + cls.getName().hashCode();
            this.f5925g = cls2 != null ? iHashCode ^ cls2.getName().hashCode() : iHashCode;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (obj == null || obj.getClass() != a.class) {
                return false;
            }
            a aVar = (a) obj;
            return aVar.f5924f.equals(this.f5924f) && aVar.f5922d == this.f5922d && aVar.f5923e == this.f5923e;
        }

        public int hashCode() {
            return this.f5925g;
        }

        public String toString() {
            Object obj = this.f5924f;
            Class<?> cls = this.f5922d;
            String name = ReviewsScreenConstantsKt.DEFAULT_HOTEL_GALLERY_CODE;
            String name2 = cls == null ? ReviewsScreenConstantsKt.DEFAULT_HOTEL_GALLERY_CODE : cls.getName();
            Class<?> cls2 = this.f5923e;
            if (cls2 != null) {
                name = cls2.getName();
            }
            return String.format("[ObjectId: key=%s, type=%s, scope=%s]", obj, name2, name);
        }
    }

    /* renamed from: a */
    public abstract boolean mo3670a(AbstractC1147k0<?> abstractC1147k0);

    /* renamed from: b */
    public abstract AbstractC1147k0<T> mo3671b(Class<?> cls);

    /* renamed from: c */
    public abstract T mo3672c(Object obj);

    /* renamed from: d */
    public abstract Class<?> mo3673d();

    /* renamed from: e */
    public boolean m3674e(String str, Object obj) {
        return false;
    }

    /* renamed from: f */
    public abstract a mo3675f(Object obj);

    /* renamed from: g */
    public boolean m3676g() {
        return false;
    }

    /* renamed from: h */
    public abstract AbstractC1147k0<T> mo3677h(Object obj);
}
