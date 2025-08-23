package kotlin.reflect.jvm.internal.impl.incremental.components;

import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: LookupLocation.kt */
/* loaded from: classes11.dex */
public final class Position implements Serializable {

    /* renamed from: f */
    @NotNull
    public static final Companion f161488f = new Companion(null);

    /* renamed from: g */
    @NotNull
    public static final Position f161489g = new Position(-1, -1);

    /* renamed from: d */
    public final int f161490d;

    /* renamed from: e */
    public final int f161491e;

    /* compiled from: LookupLocation.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final Position m125470a() {
            return Position.f161489g;
        }

        private Companion() {
        }
    }

    public Position(int i14, int i15) {
        this.f161490d = i14;
        this.f161491e = i15;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Position)) {
            return false;
        }
        Position position = (Position) obj;
        return this.f161490d == position.f161490d && this.f161491e == position.f161491e;
    }

    public int hashCode() {
        return (Integer.hashCode(this.f161490d) * 31) + Integer.hashCode(this.f161491e);
    }

    @NotNull
    public String toString() {
        return "Position(line=" + this.f161490d + ", column=" + this.f161491e + ')';
    }
}
