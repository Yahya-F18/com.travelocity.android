package nm3;

/* compiled from: RegularImmutableSet.java */
/* renamed from: nm3.p1 */
/* loaded from: classes10.dex */
public final class C55520p1<E> extends AbstractC55519p0<E> {

    /* renamed from: k */
    public static final Object[] f219789k;

    /* renamed from: l */
    public static final C55520p1<Object> f219790l;

    /* renamed from: f */
    public final transient Object[] f219791f;

    /* renamed from: g */
    public final transient int f219792g;

    /* renamed from: h */
    public final transient Object[] f219793h;

    /* renamed from: i */
    public final transient int f219794i;

    /* renamed from: j */
    public final transient int f219795j;

    static {
        Object[] objArr = new Object[0];
        f219789k = objArr;
        f219790l = new C55520p1<>(objArr, 0, objArr, 0, 0);
    }

    public C55520p1(Object[] objArr, int i14, Object[] objArr2, int i15, int i16) {
        this.f219791f = objArr;
        this.f219792g = i14;
        this.f219793h = objArr2;
        this.f219794i = i15;
        this.f219795j = i16;
    }

    @Override // nm3.AbstractC55519p0
    /* renamed from: A */
    public AbstractC55507l0<E> mo172967A() {
        return AbstractC55507l0.m172897q(this.f219791f, this.f219795j);
    }

    @Override // nm3.AbstractC55519p0
    /* renamed from: B */
    public boolean mo172985B() {
        return true;
    }

    @Override // nm3.AbstractC55501j0, java.util.AbstractCollection, java.util.Collection
    public boolean contains(Object obj) {
        Object[] objArr = this.f219793h;
        if (obj == null || objArr.length == 0) {
            return false;
        }
        int iM172855c = C55498i0.m172855c(obj);
        while (true) {
            int i14 = iM172855c & this.f219794i;
            Object obj2 = objArr[i14];
            if (obj2 == null) {
                return false;
            }
            if (obj2.equals(obj)) {
                return true;
            }
            iM172855c = i14 + 1;
        }
    }

    @Override // nm3.AbstractC55519p0, java.util.Collection, java.util.Set
    public int hashCode() {
        return this.f219792g;
    }

    @Override // nm3.AbstractC55501j0
    /* renamed from: i */
    public int mo172857i(Object[] objArr, int i14) {
        System.arraycopy(this.f219791f, 0, objArr, i14, this.f219795j);
        return i14 + this.f219795j;
    }

    @Override // nm3.AbstractC55501j0
    /* renamed from: j */
    public Object[] mo172858j() {
        return this.f219791f;
    }

    @Override // nm3.AbstractC55501j0
    /* renamed from: l */
    public int mo172859l() {
        return this.f219795j;
    }

    @Override // nm3.AbstractC55501j0
    /* renamed from: m */
    public int mo172860m() {
        return 0;
    }

    @Override // nm3.AbstractC55501j0
    /* renamed from: n */
    public boolean mo172861n() {
        return false;
    }

    @Override // nm3.AbstractC55519p0, nm3.AbstractC55501j0, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    /* renamed from: o */
    public AbstractC55477b2<E> iterator() {
        return mo172856b().iterator();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.f219795j;
    }

    @Override // nm3.AbstractC55519p0, nm3.AbstractC55501j0
    public Object writeReplace() {
        return super.writeReplace();
    }
}
