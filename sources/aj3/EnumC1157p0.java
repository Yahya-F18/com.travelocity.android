package aj3;

/* compiled from: OptBoolean.java */
/* renamed from: aj3.p0 */
/* loaded from: classes3.dex */
public enum EnumC1157p0 {
    TRUE,
    FALSE,
    DEFAULT;

    /* renamed from: b */
    public static boolean m3694b(Boolean bool, Boolean bool2) {
        return bool == null ? bool2 == null : bool.equals(bool2);
    }

    /* renamed from: a */
    public Boolean m3695a() {
        if (this == DEFAULT) {
            return null;
        }
        return this == TRUE ? Boolean.TRUE : Boolean.FALSE;
    }
}
