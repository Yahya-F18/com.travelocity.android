package io.ably.lib.types;

import com.google.gson.C19435m;
import java.io.IOException;
import java.util.Map;
import java.util.Objects;
import px3.C61562v;
import px3.InterfaceC61561u;

/* loaded from: classes11.dex */
public final class DeltaExtras {
    private static final String FORMAT = "format";
    public static final String FORMAT_VCDIFF = "vcdiff";
    private static final String FROM = "from";
    private static final String TAG = "io.ably.lib.types.DeltaExtras";
    private final String format;
    private final String from;

    private DeltaExtras(String str, String str2) {
        if (str == null) {
            throw new IllegalArgumentException("format cannot be null.");
        }
        if (str2 == null) {
            throw new IllegalArgumentException("from cannot be null.");
        }
        this.format = str;
        this.from = str2;
    }

    public static DeltaExtras read(Map<InterfaceC61561u, InterfaceC61561u> map) throws IOException {
        return new DeltaExtras(map.get(C61562v.m192266j(FORMAT)).mo192238B().mo192235k(), map.get(C61562v.m192266j("from")).mo192238B().mo192235k());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && DeltaExtras.class == obj.getClass()) {
            DeltaExtras deltaExtras = (DeltaExtras) obj;
            if (this.format.equals(deltaExtras.format) && this.from.equals(deltaExtras.from)) {
                return true;
            }
        }
        return false;
    }

    public String getFormat() {
        return this.format;
    }

    public String getFrom() {
        return this.from;
    }

    public int hashCode() {
        return Objects.hash(this.format, this.from);
    }

    public static DeltaExtras read(C19435m c19435m) {
        return new DeltaExtras(c19435m.m53965D(FORMAT).mo53949o(), c19435m.m53965D("from").mo53949o());
    }
}
