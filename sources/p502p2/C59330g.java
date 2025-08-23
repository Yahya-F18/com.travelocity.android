package p502p2;

/* compiled from: Pools.java */
/* renamed from: p2.g */
/* loaded from: classes.dex */
public class C59330g<T> implements InterfaceC59329f<T> {

    /* renamed from: a */
    public final Object[] f235762a;

    /* renamed from: b */
    public int f235763b;

    public C59330g(int i14) {
        if (i14 <= 0) {
            throw new IllegalArgumentException("The max pool size must be > 0");
        }
        this.f235762a = new Object[i14];
    }

    @Override // p502p2.InterfaceC59329f
    /* renamed from: a */
    public T mo185629a() {
        int i14 = this.f235763b;
        if (i14 <= 0) {
            return null;
        }
        int i15 = i14 - 1;
        Object[] objArr = this.f235762a;
        T t14 = (T) objArr[i15];
        objArr[i15] = null;
        this.f235763b = i14 - 1;
        return t14;
    }

    @Override // p502p2.InterfaceC59329f
    /* renamed from: b */
    public boolean mo185630b(T t14) {
        int i14 = this.f235763b;
        Object[] objArr = this.f235762a;
        if (i14 >= objArr.length) {
            return false;
        }
        objArr[i14] = t14;
        this.f235763b = i14 + 1;
        return true;
    }

    @Override // p502p2.InterfaceC59329f
    /* renamed from: c */
    public void mo185631c(T[] tArr, int i14) {
        if (i14 > tArr.length) {
            i14 = tArr.length;
        }
        for (int i15 = 0; i15 < i14; i15++) {
            T t14 = tArr[i15];
            int i16 = this.f235763b;
            Object[] objArr = this.f235762a;
            if (i16 < objArr.length) {
                objArr[i16] = t14;
                this.f235763b = i16 + 1;
            }
        }
    }
}
