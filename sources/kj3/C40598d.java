package kj3;

import ij3.C34817f;
import ij3.EnumC34819h;
import ij3.EnumC34827p;
import java.io.Serializable;
import java.util.Map;
import zj3.EnumC87919f;

/* compiled from: CoercionConfigs.java */
/* renamed from: kj3.d */
/* loaded from: classes10.dex */
public class C40598d implements Serializable {

    /* renamed from: h */
    public static final int f158027h = EnumC87919f.values().length;
    private static final long serialVersionUID = 1;

    /* renamed from: d */
    public EnumC40596b f158028d;

    /* renamed from: e */
    public final C40609o f158029e;

    /* renamed from: f */
    public C40609o[] f158030f;

    /* renamed from: g */
    public Map<Class<?>, C40609o> f158031g;

    /* compiled from: CoercionConfigs.java */
    /* renamed from: kj3.d$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f158032a;

        static {
            int[] iArr = new int[EnumC40599e.values().length];
            f158032a = iArr;
            try {
                iArr[EnumC40599e.EmptyArray.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f158032a[EnumC40599e.Float.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f158032a[EnumC40599e.Integer.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public C40598d() {
        this(EnumC40596b.TryConvert, new C40609o(), null, null);
    }

    /* renamed from: a */
    public boolean m121940a(EnumC87919f enumC87919f) {
        return enumC87919f == EnumC87919f.Float || enumC87919f == EnumC87919f.Integer || enumC87919f == EnumC87919f.Boolean || enumC87919f == EnumC87919f.DateTime;
    }

    /* renamed from: b */
    public EnumC40596b m121941b(C34817f c34817f, EnumC87919f enumC87919f, Class<?> cls, EnumC40599e enumC40599e) {
        C40609o c40609o;
        EnumC40596b enumC40596bM121938a;
        C40609o c40609o2;
        EnumC40596b enumC40596bM121938a2;
        Map<Class<?>, C40609o> map = this.f158031g;
        if (map != null && cls != null && (c40609o2 = map.get(cls)) != null && (enumC40596bM121938a2 = c40609o2.m121938a(enumC40599e)) != null) {
            return enumC40596bM121938a2;
        }
        C40609o[] c40609oArr = this.f158030f;
        if (c40609oArr != null && enumC87919f != null && (c40609o = c40609oArr[enumC87919f.ordinal()]) != null && (enumC40596bM121938a = c40609o.m121938a(enumC40599e)) != null) {
            return enumC40596bM121938a;
        }
        EnumC40596b enumC40596bM121938a3 = this.f158029e.m121938a(enumC40599e);
        if (enumC40596bM121938a3 != null) {
            return enumC40596bM121938a3;
        }
        int i14 = a.f158032a[enumC40599e.ordinal()];
        if (i14 == 1) {
            return c34817f.m103929r0(EnumC34819h.ACCEPT_EMPTY_ARRAY_AS_NULL_OBJECT) ? EnumC40596b.AsNull : EnumC40596b.Fail;
        }
        if (i14 != 2) {
            if (i14 == 3 && enumC87919f == EnumC87919f.Enum && c34817f.m103929r0(EnumC34819h.FAIL_ON_NUMBERS_FOR_ENUMS)) {
                return EnumC40596b.Fail;
            }
        } else if (enumC87919f == EnumC87919f.Integer) {
            return c34817f.m103929r0(EnumC34819h.ACCEPT_FLOAT_AS_INT) ? EnumC40596b.TryConvert : EnumC40596b.Fail;
        }
        boolean zM121940a = m121940a(enumC87919f);
        return (!zM121940a || c34817f.m121989F(EnumC34827p.ALLOW_COERCION_OF_SCALARS)) ? enumC40599e == EnumC40599e.EmptyString ? (zM121940a || c34817f.m103929r0(EnumC34819h.ACCEPT_EMPTY_STRING_AS_NULL_OBJECT)) ? EnumC40596b.AsNull : enumC87919f == EnumC87919f.OtherScalar ? EnumC40596b.TryConvert : EnumC40596b.Fail : this.f158028d : EnumC40596b.Fail;
    }

    /* renamed from: c */
    public EnumC40596b m121942c(C34817f c34817f, EnumC87919f enumC87919f, Class<?> cls, EnumC40596b enumC40596b) {
        Boolean boolM121939b;
        EnumC40596b enumC40596bM121938a;
        C40609o c40609o;
        C40609o c40609o2;
        Map<Class<?>, C40609o> map = this.f158031g;
        if (map == null || cls == null || (c40609o2 = map.get(cls)) == null) {
            boolM121939b = null;
            enumC40596bM121938a = null;
        } else {
            boolM121939b = c40609o2.m121939b();
            enumC40596bM121938a = c40609o2.m121938a(EnumC40599e.EmptyString);
        }
        C40609o[] c40609oArr = this.f158030f;
        if (c40609oArr != null && enumC87919f != null && (c40609o = c40609oArr[enumC87919f.ordinal()]) != null) {
            if (boolM121939b == null) {
                boolM121939b = c40609o.m121939b();
            }
            if (enumC40596bM121938a == null) {
                enumC40596bM121938a = c40609o.m121938a(EnumC40599e.EmptyString);
            }
        }
        if (boolM121939b == null) {
            boolM121939b = this.f158029e.m121939b();
        }
        if (enumC40596bM121938a == null) {
            enumC40596bM121938a = this.f158029e.m121938a(EnumC40599e.EmptyString);
        }
        if (!Boolean.FALSE.equals(boolM121939b)) {
            if (enumC40596bM121938a != null) {
                return enumC40596bM121938a;
            }
            if (m121940a(enumC87919f)) {
                return EnumC40596b.AsNull;
            }
            if (c34817f.m103929r0(EnumC34819h.ACCEPT_EMPTY_STRING_AS_NULL_OBJECT)) {
                return EnumC40596b.AsNull;
            }
        }
        return enumC40596b;
    }

    public C40598d(EnumC40596b enumC40596b, C40609o c40609o, C40609o[] c40609oArr, Map<Class<?>, C40609o> map) {
        this.f158029e = c40609o;
        this.f158028d = enumC40596b;
        this.f158030f = c40609oArr;
        this.f158031g = map;
    }
}
