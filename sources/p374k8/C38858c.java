package p374k8;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: WindowWidthSizeClass.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u0000 \u00112\u00020\u0001:\u0001\u000fB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, m122960d2 = {"Lk8/c;", "", "", "rawValue", "<init>", "(I)V", "", "toString", "()Ljava/lang/String;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "b", "window-core_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: k8.c */
/* loaded from: classes12.dex */
public final class C38858c {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: c */
    @JvmField
    @NotNull
    public static final C38858c f150329c = new C38858c(0);

    /* renamed from: d */
    @JvmField
    @NotNull
    public static final C38858c f150330d = new C38858c(1);

    /* renamed from: e */
    @JvmField
    @NotNull
    public static final C38858c f150331e = new C38858c(2);

    /* renamed from: a, reason: from kotlin metadata */
    public final int rawValue;

    /* compiled from: WindowWidthSizeClass.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\nR\u0014\u0010\f\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\f\u0010\n¨\u0006\r"}, m122960d2 = {"Lk8/c$a;", "", "<init>", "()V", "", "dpWidth", "Lk8/c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(F)Lk8/c;", "COMPACT", "Lk8/c;", "EXPANDED", "MEDIUM", "window-core_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: k8.c$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C38858c m116119a(float dpWidth) {
            if (dpWidth >= 0.0f) {
                return dpWidth < 600.0f ? C38858c.f150329c : dpWidth < 840.0f ? C38858c.f150330d : C38858c.f150331e;
            }
            throw new IllegalArgumentException(("Width must be positive, received " + dpWidth).toString());
        }

        public Companion() {
        }
    }

    public C38858c(int i14) {
        this.rawValue = i14;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return other != null && C38858c.class == other.getClass() && this.rawValue == ((C38858c) other).rawValue;
    }

    /* renamed from: hashCode, reason: from getter */
    public int getRawValue() {
        return this.rawValue;
    }

    @NotNull
    public String toString() {
        return "WindowWidthSizeClass: " + (Intrinsics.m123810e(this, f150329c) ? "COMPACT" : Intrinsics.m123810e(this, f150330d) ? "MEDIUM" : Intrinsics.m123810e(this, f150331e) ? "EXPANDED" : "UNKNOWN");
    }
}
