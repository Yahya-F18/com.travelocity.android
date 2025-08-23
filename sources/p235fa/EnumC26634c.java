package p235fa;

/* compiled from: FileExtension.java */
/* renamed from: fa.c */
/* loaded from: classes12.dex */
public enum EnumC26634c {
    JSON(".json"),
    ZIP(".zip");


    /* renamed from: d */
    public final String f97157d;

    EnumC26634c(String str) {
        this.f97157d = str;
    }

    /* renamed from: b */
    public String m78988b() {
        return ".temp" + this.f97157d;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.f97157d;
    }
}
