package nn3;

/* compiled from: DeliveryMechanism.java */
/* renamed from: nn3.g0 */
/* loaded from: classes10.dex */
public enum EnumC55695g0 {
    DEVELOPER(1),
    USER_SIDELOAD(2),
    TEST_DISTRIBUTION(3),
    APP_STORE(4);


    /* renamed from: d */
    public final int f220763d;

    EnumC55695g0(int i14) {
        this.f220763d = i14;
    }

    /* renamed from: b */
    public static EnumC55695g0 m173718b(String str) {
        return str != null ? APP_STORE : DEVELOPER;
    }

    /* renamed from: i */
    public int m173719i() {
        return this.f220763d;
    }

    @Override // java.lang.Enum
    public String toString() {
        return Integer.toString(this.f220763d);
    }
}
