package p374k8;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: WindowHeightSizeClass.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u0000 \u00112\u00020\u0001:\u0001\u000fB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, m122960d2 = {"Lk8/a;", "", "", "rawValue", "<init>", "(I)V", "", "toString", "()Ljava/lang/String;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "b", "window-core_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: k8.a */
/* loaded from: classes12.dex */
public final class C38856a {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: c */
    @JvmField
    @NotNull
    public static final C38856a f150321c = new C38856a(0);

    /* renamed from: d */
    @JvmField
    @NotNull
    public static final C38856a f150322d = new C38856a(1);

    /* renamed from: e */
    @JvmField
    @NotNull
    public static final C38856a f150323e = new C38856a(2);

    /* renamed from: a, reason: from kotlin metadata */
    public final int rawValue;

    /* compiled from: WindowHeightSizeClass.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\nR\u0014\u0010\f\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\f\u0010\n¨\u0006\r"}, m122960d2 = {"Lk8/a$a;", "", "<init>", "()V", "", "dpHeight", "Lk8/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(F)Lk8/a;", "COMPACT", "Lk8/a;", "EXPANDED", "MEDIUM", "window-core_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: k8.a$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C38856a m116116a(float dpHeight) {
            if (dpHeight >= 0.0f) {
                return dpHeight < 480.0f ? C38856a.f150321c : dpHeight < 900.0f ? C38856a.f150322d : C38856a.f150323e;
            }
            throw new IllegalArgumentException(("Height must be positive, received " + dpHeight).toString());
        }

        public Companion() {
        }
    }

    public C38856a(int i14) {
        this.rawValue = i14;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return other != null && C38856a.class == other.getClass() && this.rawValue == ((C38856a) other).rawValue;
    }

    /* renamed from: hashCode, reason: from getter */
    public int getRawValue() {
        return this.rawValue;
    }

    @NotNull
    public String toString() {
        return "WindowHeightSizeClass: " + (Intrinsics.m123810e(this, f150321c) ? "COMPACT" : Intrinsics.m123810e(this, f150322d) ? "MEDIUM" : Intrinsics.m123810e(this, f150323e) ? "EXPANDED" : "UNKNOWN");
    }
}
