package p316ib;

import androidx.annotation.NonNull;
import java.io.Serializable;

/* renamed from: ib.d */
/* loaded from: classes12.dex */
public enum EnumC33978d implements Serializable {
    NETWORK_ERROR(1, "No internet connection"),
    SESSION_TIMEOUT(2, "Session Timeout"),
    ERROR(3, "Unknown error");


    /* renamed from: d */
    public final int f128911d;

    /* renamed from: e */
    public final String f128912e;

    EnumC33978d(int i14, String str) {
        this.f128911d = i14;
        this.f128912e = str;
    }

    /* renamed from: a */
    public String m101130a() {
        return this.f128912e;
    }

    @Override // java.lang.Enum
    @NonNull
    public String toString() {
        return this.f128912e;
    }
}
