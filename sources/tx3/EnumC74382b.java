package tx3;

/* compiled from: Level.java */
/* renamed from: tx3.b */
/* loaded from: classes11.dex */
public enum EnumC74382b {
    ERROR(40, "ERROR"),
    WARN(30, "WARN"),
    INFO(20, "INFO"),
    DEBUG(10, "DEBUG"),
    TRACE(0, "TRACE");


    /* renamed from: d */
    public int f300462d;

    /* renamed from: e */
    public String f300463e;

    EnumC74382b(int i14, String str) {
        this.f300462d = i14;
        this.f300463e = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.f300463e;
    }
}
