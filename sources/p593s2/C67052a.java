package p593s2;

/* compiled from: CLArray.java */
/* renamed from: s2.a */
/* loaded from: classes.dex */
public class C67052a extends C67053b {
    public C67052a(char[] cArr) {
        super(cArr);
    }

    /* renamed from: P */
    public static C67054c m210211P(char[] cArr) {
        return new C67052a(cArr);
    }

    @Override // p593s2.C67054c
    /* renamed from: t */
    public String mo210212t() {
        StringBuilder sb4 = new StringBuilder(m210232j() + "[");
        boolean z14 = true;
        for (int i14 = 0; i14 < this.f268437i.size(); i14++) {
            if (z14) {
                z14 = false;
            } else {
                sb4.append(", ");
            }
            sb4.append(this.f268437i.get(i14).mo210212t());
        }
        return ((Object) sb4) + "]";
    }
}
