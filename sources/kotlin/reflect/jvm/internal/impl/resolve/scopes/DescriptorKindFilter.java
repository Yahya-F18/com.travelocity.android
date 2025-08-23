package kotlin.reflect.jvm.internal.impl.resolve.scopes;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: MemberScope.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class DescriptorKindFilter {

    /* renamed from: c */
    @NotNull
    public static final Companion f163390c;

    /* renamed from: d */
    public static int f163391d;

    /* renamed from: e */
    public static final int f163392e;

    /* renamed from: f */
    public static final int f163393f;

    /* renamed from: g */
    public static final int f163394g;

    /* renamed from: h */
    public static final int f163395h;

    /* renamed from: i */
    public static final int f163396i;

    /* renamed from: j */
    public static final int f163397j;

    /* renamed from: k */
    public static final int f163398k;

    /* renamed from: l */
    public static final int f163399l;

    /* renamed from: m */
    public static final int f163400m;

    /* renamed from: n */
    public static final int f163401n;

    /* renamed from: o */
    @JvmField
    @NotNull
    public static final DescriptorKindFilter f163402o;

    /* renamed from: p */
    @JvmField
    @NotNull
    public static final DescriptorKindFilter f163403p;

    /* renamed from: q */
    @JvmField
    @NotNull
    public static final DescriptorKindFilter f163404q;

    /* renamed from: r */
    @JvmField
    @NotNull
    public static final DescriptorKindFilter f163405r;

    /* renamed from: s */
    @JvmField
    @NotNull
    public static final DescriptorKindFilter f163406s;

    /* renamed from: t */
    @JvmField
    @NotNull
    public static final DescriptorKindFilter f163407t;

    /* renamed from: u */
    @JvmField
    @NotNull
    public static final DescriptorKindFilter f163408u;

    /* renamed from: v */
    @JvmField
    @NotNull
    public static final DescriptorKindFilter f163409v;

    /* renamed from: w */
    @JvmField
    @NotNull
    public static final DescriptorKindFilter f163410w;

    /* renamed from: x */
    @JvmField
    @NotNull
    public static final DescriptorKindFilter f163411x;

    /* renamed from: y */
    @NotNull
    public static final List<Companion.C41288a> f163412y;

    /* renamed from: z */
    @NotNull
    public static final List<Companion.C41288a> f163413z;

    /* renamed from: a */
    @NotNull
    public final List<DescriptorKindExclude> f163414a;

    /* renamed from: b */
    public final int f163415b;

    /* compiled from: MemberScope.kt */
    @SourceDebugExtension
    public static final class Companion {

        /* compiled from: MemberScope.kt */
        /* renamed from: kotlin.reflect.jvm.internal.impl.resolve.scopes.DescriptorKindFilter$Companion$a */
        public static final class C41288a {

            /* renamed from: a */
            public final int f163416a;

            /* renamed from: b */
            @NotNull
            public final String f163417b;

            public C41288a(int i14, @NotNull String name) {
                Intrinsics.checkNotNullParameter(name, "name");
                this.f163416a = i14;
                this.f163417b = name;
            }

            /* renamed from: a */
            public final int m128964a() {
                return this.f163416a;
            }

            @NotNull
            /* renamed from: b */
            public final String m128965b() {
                return this.f163417b;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: b */
        public final int m128955b() {
            return DescriptorKindFilter.f163398k;
        }

        /* renamed from: c */
        public final int m128956c() {
            return DescriptorKindFilter.f163399l;
        }

        /* renamed from: d */
        public final int m128957d() {
            return DescriptorKindFilter.f163396i;
        }

        /* renamed from: e */
        public final int m128958e() {
            return DescriptorKindFilter.f163392e;
        }

        /* renamed from: f */
        public final int m128959f() {
            return DescriptorKindFilter.f163395h;
        }

        /* renamed from: g */
        public final int m128960g() {
            return DescriptorKindFilter.f163393f;
        }

        /* renamed from: h */
        public final int m128961h() {
            return DescriptorKindFilter.f163394g;
        }

        /* renamed from: i */
        public final int m128962i() {
            return DescriptorKindFilter.f163397j;
        }

        /* renamed from: j */
        public final int m128963j() {
            int i14 = DescriptorKindFilter.f163391d;
            DescriptorKindFilter.f163391d <<= 1;
            return i14;
        }

        private Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        Companion.C41288a c41288a;
        Companion.C41288a c41288a2;
        Companion companion = new Companion(null);
        f163390c = companion;
        f163391d = 1;
        int iM128963j = companion.m128963j();
        f163392e = iM128963j;
        int iM128963j2 = companion.m128963j();
        f163393f = iM128963j2;
        int iM128963j3 = companion.m128963j();
        f163394g = iM128963j3;
        int iM128963j4 = companion.m128963j();
        f163395h = iM128963j4;
        int iM128963j5 = companion.m128963j();
        f163396i = iM128963j5;
        int iM128963j6 = companion.m128963j();
        f163397j = iM128963j6;
        int iM128963j7 = companion.m128963j() - 1;
        f163398k = iM128963j7;
        int i14 = iM128963j | iM128963j2 | iM128963j3;
        f163399l = i14;
        int i15 = iM128963j2 | iM128963j5 | iM128963j6;
        f163400m = i15;
        int i16 = iM128963j5 | iM128963j6;
        f163401n = i16;
        int i17 = 2;
        f163402o = new DescriptorKindFilter(iM128963j7, 0 == true ? 1 : 0, i17, 0 == true ? 1 : 0);
        f163403p = new DescriptorKindFilter(i16, 0 == true ? 1 : 0, i17, 0 == true ? 1 : 0);
        f163404q = new DescriptorKindFilter(iM128963j, 0 == true ? 1 : 0, i17, 0 == true ? 1 : 0);
        f163405r = new DescriptorKindFilter(iM128963j2, 0 == true ? 1 : 0, i17, 0 == true ? 1 : 0);
        f163406s = new DescriptorKindFilter(iM128963j3, 0 == true ? 1 : 0, i17, 0 == true ? 1 : 0);
        f163407t = new DescriptorKindFilter(i14, 0 == true ? 1 : 0, i17, 0 == true ? 1 : 0);
        f163408u = new DescriptorKindFilter(iM128963j4, 0 == true ? 1 : 0, i17, 0 == true ? 1 : 0);
        f163409v = new DescriptorKindFilter(iM128963j5, 0 == true ? 1 : 0, i17, 0 == true ? 1 : 0);
        f163410w = new DescriptorKindFilter(iM128963j6, 0 == true ? 1 : 0, i17, 0 == true ? 1 : 0);
        f163411x = new DescriptorKindFilter(i15, 0 == true ? 1 : 0, i17, 0 == true ? 1 : 0);
        Field[] fields = DescriptorKindFilter.class.getFields();
        Intrinsics.checkNotNullExpressionValue(fields, "getFields(...)");
        ArrayList<Field> arrayList = new ArrayList();
        for (Field field : fields) {
            if (Modifier.isStatic(field.getModifiers())) {
                arrayList.add(field);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Field field2 : arrayList) {
            Object obj = field2.get(null);
            DescriptorKindFilter descriptorKindFilter = obj instanceof DescriptorKindFilter ? (DescriptorKindFilter) obj : null;
            if (descriptorKindFilter != null) {
                int i18 = descriptorKindFilter.f163415b;
                String name = field2.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                c41288a2 = new Companion.C41288a(i18, name);
            } else {
                c41288a2 = null;
            }
            if (c41288a2 != null) {
                arrayList2.add(c41288a2);
            }
        }
        f163412y = arrayList2;
        Field[] fields2 = DescriptorKindFilter.class.getFields();
        Intrinsics.checkNotNullExpressionValue(fields2, "getFields(...)");
        ArrayList arrayList3 = new ArrayList();
        for (Field field3 : fields2) {
            if (Modifier.isStatic(field3.getModifiers())) {
                arrayList3.add(field3);
            }
        }
        ArrayList<Field> arrayList4 = new ArrayList();
        for (Object obj2 : arrayList3) {
            if (Intrinsics.m123810e(((Field) obj2).getType(), Integer.TYPE)) {
                arrayList4.add(obj2);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        for (Field field4 : arrayList4) {
            Object obj3 = field4.get(null);
            Intrinsics.m123813h(obj3, "null cannot be cast to non-null type kotlin.Int");
            int iIntValue = ((Integer) obj3).intValue();
            if (iIntValue == ((-iIntValue) & iIntValue)) {
                String name2 = field4.getName();
                Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                c41288a = new Companion.C41288a(iIntValue, name2);
            } else {
                c41288a = null;
            }
            if (c41288a != null) {
                arrayList5.add(c41288a);
            }
        }
        f163413z = arrayList5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DescriptorKindFilter(int i14, @NotNull List<? extends DescriptorKindExclude> excludes) {
        Intrinsics.checkNotNullParameter(excludes, "excludes");
        this.f163414a = excludes;
        Iterator it = excludes.iterator();
        while (it.hasNext()) {
            i14 &= ~((DescriptorKindExclude) it.next()).mo128939a();
        }
        this.f163415b = i14;
    }

    /* renamed from: a */
    public final boolean m128950a(int i14) {
        return (this.f163415b & i14) != 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.m123810e(DescriptorKindFilter.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        Intrinsics.m123813h(obj, "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.scopes.DescriptorKindFilter");
        DescriptorKindFilter descriptorKindFilter = (DescriptorKindFilter) obj;
        return Intrinsics.m123810e(this.f163414a, descriptorKindFilter.f163414a) && this.f163415b == descriptorKindFilter.f163415b;
    }

    public int hashCode() {
        return (this.f163414a.hashCode() * 31) + this.f163415b;
    }

    @NotNull
    /* renamed from: l */
    public final List<DescriptorKindExclude> m128951l() {
        return this.f163414a;
    }

    /* renamed from: m */
    public final int m128952m() {
        return this.f163415b;
    }

    /* renamed from: n */
    public final DescriptorKindFilter m128953n(int i14) {
        int i15 = i14 & this.f163415b;
        if (i15 == 0) {
            return null;
        }
        return new DescriptorKindFilter(i15, this.f163414a);
    }

    @NotNull
    public String toString() {
        Object next;
        Iterator<T> it = f163412y.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((Companion.C41288a) next).m128964a() == this.f163415b) {
                break;
            }
        }
        Companion.C41288a c41288a = (Companion.C41288a) next;
        String strM128965b = c41288a != null ? c41288a.m128965b() : null;
        if (strM128965b == null) {
            List<Companion.C41288a> list = f163413z;
            ArrayList arrayList = new ArrayList();
            for (Companion.C41288a c41288a2 : list) {
                String strM128965b2 = m128950a(c41288a2.m128964a()) ? c41288a2.m128965b() : null;
                if (strM128965b2 != null) {
                    arrayList.add(strM128965b2);
                }
            }
            strM128965b = CollectionsKt.m123302E0(arrayList, " | ", null, null, 0, null, null, 62, null);
        }
        return "DescriptorKindFilter(" + strM128965b + ", " + this.f163414a + ')';
    }

    public /* synthetic */ DescriptorKindFilter(int i14, List list, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this(i14, (i15 & 2) != 0 ? C41063f.m123527n() : list);
    }
}
