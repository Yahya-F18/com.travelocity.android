package er3;

/* compiled from: ErrorCode.java */
/* renamed from: er3.a */
/* loaded from: classes11.dex */
public enum EnumC25555a {
    NO_ERROR(0, -1, 0),
    PROTOCOL_ERROR(1, 1, 1),
    INVALID_STREAM(1, 2, -1),
    UNSUPPORTED_VERSION(1, 4, -1),
    STREAM_IN_USE(1, 8, -1),
    STREAM_ALREADY_CLOSED(1, 9, -1),
    INTERNAL_ERROR(2, 6, 2),
    FLOW_CONTROL_ERROR(3, 7, -1),
    STREAM_CLOSED(5, -1, -1),
    FRAME_TOO_LARGE(6, 11, -1),
    REFUSED_STREAM(7, 3, -1),
    CANCEL(8, 5, -1),
    COMPRESSION_ERROR(9, -1, -1),
    CONNECT_ERROR(10, -1, -1),
    ENHANCE_YOUR_CALM(11, -1, -1),
    INADEQUATE_SECURITY(12, -1, -1),
    HTTP_1_1_REQUIRED(13, -1, -1),
    INVALID_CREDENTIALS(-1, 10, -1);


    /* renamed from: d */
    public final int f92227d;

    /* renamed from: e */
    public final int f92228e;

    /* renamed from: f */
    public final int f92229f;

    EnumC25555a(int i14, int i15, int i16) {
        this.f92227d = i14;
        this.f92228e = i15;
        this.f92229f = i16;
    }

    /* renamed from: a */
    public static EnumC25555a m75833a(int i14) {
        for (EnumC25555a enumC25555a : values()) {
            if (enumC25555a.f92227d == i14) {
                return enumC25555a;
            }
        }
        return null;
    }

    /* renamed from: b */
    public static EnumC25555a m75834b(int i14) {
        for (EnumC25555a enumC25555a : values()) {
            if (enumC25555a.f92228e == i14) {
                return enumC25555a;
            }
        }
        return null;
    }

    /* renamed from: i */
    public static EnumC25555a m75835i(int i14) {
        for (EnumC25555a enumC25555a : values()) {
            if (enumC25555a.f92229f == i14) {
                return enumC25555a;
            }
        }
        return null;
    }
}
