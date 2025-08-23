package zj3;

import ak3.C1263h;
import ij3.AbstractC34821j;
import java.io.Serializable;
import java.lang.reflect.TypeVariable;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* compiled from: TypeBindings.java */
/* renamed from: zj3.n */
/* loaded from: classes10.dex */
public class C87927n implements Serializable {

    /* renamed from: h */
    public static final String[] f363902h;

    /* renamed from: i */
    public static final AbstractC34821j[] f363903i;

    /* renamed from: j */
    public static final C87927n f363904j;
    private static final long serialVersionUID = 1;

    /* renamed from: d */
    public final String[] f363905d;

    /* renamed from: e */
    public final AbstractC34821j[] f363906e;

    /* renamed from: f */
    public final String[] f363907f;

    /* renamed from: g */
    public final int f363908g;

    /* compiled from: TypeBindings.java */
    /* renamed from: zj3.n$a */
    public static final class a {

        /* renamed from: a */
        public final Class<?> f363909a;

        /* renamed from: b */
        public final AbstractC34821j[] f363910b;

        /* renamed from: c */
        public final int f363911c;

        public a(Class<?> cls, AbstractC34821j[] abstractC34821jArr, int i14) {
            this.f363909a = cls;
            this.f363910b = abstractC34821jArr;
            this.f363911c = i14;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (obj == null || obj.getClass() != a.class) {
                return false;
            }
            a aVar = (a) obj;
            if (this.f363911c == aVar.f363911c && this.f363909a == aVar.f363909a) {
                AbstractC34821j[] abstractC34821jArr = aVar.f363910b;
                int length = this.f363910b.length;
                if (length == abstractC34821jArr.length) {
                    for (int i14 = 0; i14 < length; i14++) {
                        if (!this.f363910b[i14].equals(abstractC34821jArr[i14])) {
                            return false;
                        }
                    }
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return this.f363911c;
        }

        public String toString() {
            return this.f363909a.getName() + "<>";
        }
    }

    /* compiled from: TypeBindings.java */
    /* renamed from: zj3.n$b */
    public static class b {

        /* renamed from: a */
        public static final TypeVariable<?>[] f363912a = AbstractList.class.getTypeParameters();

        /* renamed from: b */
        public static final TypeVariable<?>[] f363913b = Collection.class.getTypeParameters();

        /* renamed from: c */
        public static final TypeVariable<?>[] f363914c = Iterable.class.getTypeParameters();

        /* renamed from: d */
        public static final TypeVariable<?>[] f363915d = List.class.getTypeParameters();

        /* renamed from: e */
        public static final TypeVariable<?>[] f363916e = ArrayList.class.getTypeParameters();

        /* renamed from: f */
        public static final TypeVariable<?>[] f363917f = Map.class.getTypeParameters();

        /* renamed from: g */
        public static final TypeVariable<?>[] f363918g = HashMap.class.getTypeParameters();

        /* renamed from: h */
        public static final TypeVariable<?>[] f363919h = LinkedHashMap.class.getTypeParameters();

        /* renamed from: a */
        public static TypeVariable<?>[] m276580a(Class<?> cls) {
            return cls == Collection.class ? f363913b : cls == List.class ? f363915d : cls == ArrayList.class ? f363916e : cls == AbstractList.class ? f363912a : cls == Iterable.class ? f363914c : cls.getTypeParameters();
        }

        /* renamed from: b */
        public static TypeVariable<?>[] m276581b(Class<?> cls) {
            return cls == Map.class ? f363917f : cls == HashMap.class ? f363918g : cls == LinkedHashMap.class ? f363919h : cls.getTypeParameters();
        }
    }

    static {
        String[] strArr = new String[0];
        f363902h = strArr;
        AbstractC34821j[] abstractC34821jArr = new AbstractC34821j[0];
        f363903i = abstractC34821jArr;
        f363904j = new C87927n(strArr, abstractC34821jArr, null);
    }

    public C87927n(String[] strArr, AbstractC34821j[] abstractC34821jArr, String[] strArr2) {
        strArr = strArr == null ? f363902h : strArr;
        this.f363905d = strArr;
        abstractC34821jArr = abstractC34821jArr == null ? f363903i : abstractC34821jArr;
        this.f363906e = abstractC34821jArr;
        if (strArr.length != abstractC34821jArr.length) {
            throw new IllegalArgumentException("Mismatching names (" + strArr.length + "), types (" + abstractC34821jArr.length + ")");
        }
        int length = abstractC34821jArr.length;
        int iHashCode = 1;
        for (int i14 = 0; i14 < length; i14++) {
            iHashCode += this.f363906e[i14].hashCode();
        }
        this.f363907f = strArr2;
        this.f363908g = iHashCode;
    }

    /* renamed from: b */
    public static C87927n m276563b(Class<?> cls, AbstractC34821j abstractC34821j) {
        TypeVariable<?>[] typeVariableArrM276580a = b.m276580a(cls);
        int length = typeVariableArrM276580a == null ? 0 : typeVariableArrM276580a.length;
        if (length == 1) {
            return new C87927n(new String[]{typeVariableArrM276580a[0].getName()}, new AbstractC34821j[]{abstractC34821j}, null);
        }
        throw new IllegalArgumentException("Cannot create TypeBindings for class " + cls.getName() + " with 1 type parameter: class expects " + length);
    }

    /* renamed from: c */
    public static C87927n m276564c(Class<?> cls, AbstractC34821j abstractC34821j, AbstractC34821j abstractC34821j2) {
        TypeVariable<?>[] typeVariableArrM276581b = b.m276581b(cls);
        int length = typeVariableArrM276581b == null ? 0 : typeVariableArrM276581b.length;
        if (length == 2) {
            return new C87927n(new String[]{typeVariableArrM276581b[0].getName(), typeVariableArrM276581b[1].getName()}, new AbstractC34821j[]{abstractC34821j, abstractC34821j2}, null);
        }
        throw new IllegalArgumentException("Cannot create TypeBindings for class " + cls.getName() + " with 2 type parameters: class expects " + length);
    }

    /* renamed from: d */
    public static C87927n m276565d(Class<?> cls, List<AbstractC34821j> list) {
        return m276566e(cls, (list == null || list.isEmpty()) ? f363903i : (AbstractC34821j[]) list.toArray(f363903i));
    }

    /* renamed from: e */
    public static C87927n m276566e(Class<?> cls, AbstractC34821j[] abstractC34821jArr) {
        String[] strArr;
        if (abstractC34821jArr == null) {
            abstractC34821jArr = f363903i;
        } else {
            int length = abstractC34821jArr.length;
            if (length == 1) {
                return m276563b(cls, abstractC34821jArr[0]);
            }
            if (length == 2) {
                return m276564c(cls, abstractC34821jArr[0], abstractC34821jArr[1]);
            }
        }
        TypeVariable<Class<?>>[] typeParameters = cls.getTypeParameters();
        if (typeParameters == null || typeParameters.length == 0) {
            strArr = f363902h;
        } else {
            int length2 = typeParameters.length;
            strArr = new String[length2];
            for (int i14 = 0; i14 < length2; i14++) {
                strArr[i14] = typeParameters[i14].getName();
            }
        }
        if (strArr.length == abstractC34821jArr.length) {
            return new C87927n(strArr, abstractC34821jArr, null);
        }
        StringBuilder sb4 = new StringBuilder();
        sb4.append("Cannot create TypeBindings for class ");
        sb4.append(cls.getName());
        sb4.append(" with ");
        sb4.append(abstractC34821jArr.length);
        sb4.append(" type parameter");
        sb4.append(abstractC34821jArr.length == 1 ? "" : "s");
        sb4.append(": class expects ");
        sb4.append(strArr.length);
        throw new IllegalArgumentException(sb4.toString());
    }

    /* renamed from: f */
    public static C87927n m276567f(List<String> list, List<AbstractC34821j> list2) {
        return (list == null || list.isEmpty() || list2 == null || list2.isEmpty()) ? f363904j : new C87927n((String[]) list.toArray(f363902h), (AbstractC34821j[]) list2.toArray(f363903i), null);
    }

    /* renamed from: g */
    public static C87927n m276568g(Class<?> cls, AbstractC34821j abstractC34821j) {
        TypeVariable<Class<?>>[] typeParameters = cls.getTypeParameters();
        int length = typeParameters == null ? 0 : typeParameters.length;
        if (length == 0) {
            return f363904j;
        }
        if (length == 1) {
            return new C87927n(new String[]{typeParameters[0].getName()}, new AbstractC34821j[]{abstractC34821j}, null);
        }
        throw new IllegalArgumentException("Cannot create TypeBindings for class " + cls.getName() + " with 1 type parameter: class expects " + length);
    }

    /* renamed from: h */
    public static C87927n m276569h(Class<?> cls, AbstractC34821j[] abstractC34821jArr) {
        TypeVariable<Class<?>>[] typeParameters = cls.getTypeParameters();
        if (typeParameters == null || typeParameters.length == 0) {
            return f363904j;
        }
        if (abstractC34821jArr == null) {
            abstractC34821jArr = f363903i;
        }
        int length = typeParameters.length;
        String[] strArr = new String[length];
        for (int i14 = 0; i14 < length; i14++) {
            strArr[i14] = typeParameters[i14].getName();
        }
        if (length == abstractC34821jArr.length) {
            return new C87927n(strArr, abstractC34821jArr, null);
        }
        StringBuilder sb4 = new StringBuilder();
        sb4.append("Cannot create TypeBindings for class ");
        sb4.append(cls.getName());
        sb4.append(" with ");
        sb4.append(abstractC34821jArr.length);
        sb4.append(" type parameter");
        sb4.append(abstractC34821jArr.length == 1 ? "" : "s");
        sb4.append(": class expects ");
        sb4.append(length);
        throw new IllegalArgumentException(sb4.toString());
    }

    /* renamed from: i */
    public static C87927n m276570i() {
        return f363904j;
    }

    /* renamed from: a */
    public Object m276571a(Class<?> cls) {
        return new a(cls, this.f363906e, this.f363908g);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!C1263h.m3861H(obj, getClass())) {
            return false;
        }
        C87927n c87927n = (C87927n) obj;
        int length = this.f363906e.length;
        if (length != c87927n.m276577p()) {
            return false;
        }
        AbstractC34821j[] abstractC34821jArr = c87927n.f363906e;
        for (int i14 = 0; i14 < length; i14++) {
            if (!abstractC34821jArr[i14].equals(this.f363906e[i14])) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        return this.f363908g;
    }

    /* renamed from: j */
    public AbstractC34821j m276572j(String str) {
        AbstractC34821j abstractC34821jM276558c0;
        int length = this.f363905d.length;
        for (int i14 = 0; i14 < length; i14++) {
            if (str.equals(this.f363905d[i14])) {
                AbstractC34821j abstractC34821j = this.f363906e[i14];
                return (!(abstractC34821j instanceof C87924k) || (abstractC34821jM276558c0 = ((C87924k) abstractC34821j).m276558c0()) == null) ? abstractC34821j : abstractC34821jM276558c0;
            }
        }
        return null;
    }

    /* renamed from: l */
    public AbstractC34821j m276573l(int i14) {
        if (i14 < 0) {
            return null;
        }
        AbstractC34821j[] abstractC34821jArr = this.f363906e;
        if (i14 >= abstractC34821jArr.length) {
            return null;
        }
        return abstractC34821jArr[i14];
    }

    /* renamed from: m */
    public List<AbstractC34821j> m276574m() {
        AbstractC34821j[] abstractC34821jArr = this.f363906e;
        return abstractC34821jArr.length == 0 ? Collections.EMPTY_LIST : Arrays.asList(abstractC34821jArr);
    }

    /* renamed from: n */
    public boolean m276575n(String str) {
        String[] strArr = this.f363907f;
        if (strArr == null) {
            return false;
        }
        int length = strArr.length;
        do {
            length--;
            if (length < 0) {
                return false;
            }
        } while (!str.equals(this.f363907f[length]));
        return true;
    }

    /* renamed from: o */
    public boolean m276576o() {
        return this.f363906e.length == 0;
    }

    /* renamed from: p */
    public int m276577p() {
        return this.f363906e.length;
    }

    /* renamed from: q */
    public AbstractC34821j[] m276578q() {
        return this.f363906e;
    }

    /* renamed from: r */
    public C87927n m276579r(String str) {
        String[] strArr = this.f363907f;
        int length = strArr == null ? 0 : strArr.length;
        String[] strArr2 = length == 0 ? new String[1] : (String[]) Arrays.copyOf(strArr, length + 1);
        strArr2[length] = str;
        return new C87927n(this.f363905d, this.f363906e, strArr2);
    }

    public Object readResolve() {
        String[] strArr = this.f363905d;
        return (strArr == null || strArr.length == 0) ? f363904j : this;
    }

    public String toString() {
        if (this.f363906e.length == 0) {
            return "<>";
        }
        StringBuilder sb4 = new StringBuilder();
        sb4.append('<');
        int length = this.f363906e.length;
        for (int i14 = 0; i14 < length; i14++) {
            if (i14 > 0) {
                sb4.append(',');
            }
            sb4.append(this.f363906e[i14].m104050n());
        }
        sb4.append('>');
        return sb4.toString();
    }
}
