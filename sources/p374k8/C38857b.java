package p374k8;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: WindowSizeClass.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\u0018\u0000 \u00192\u00020\u0001:\u0001\u0012B\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, m122960d2 = {"Lk8/b;", "", "Lk8/c;", "windowWidthSizeClass", "Lk8/a;", "windowHeightSizeClass", "<init>", "(Lk8/c;Lk8/a;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lk8/c;", "()Lk8/c;", "b", "Lk8/a;", "getWindowHeightSizeClass", "()Lk8/a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "window-core_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: k8.b */
/* loaded from: classes12.dex */
public final class C38857b {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C38858c windowWidthSizeClass;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final C38856a windowHeightSizeClass;

    /* compiled from: WindowSizeClass.kt */
    @Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lk8/b$a;", "", "<init>", "()V", "", "dpWidth", "dpHeight", "Lk8/b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(FF)Lk8/b;", "window-core_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: k8.b$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        /* renamed from: a */
        public final C38857b m116118a(float dpWidth, float dpHeight) {
            return new C38857b(C38858c.INSTANCE.m116119a(dpWidth), C38856a.INSTANCE.m116116a(dpHeight), null);
        }

        public Companion() {
        }
    }

    public /* synthetic */ C38857b(C38858c c38858c, C38856a c38856a, DefaultConstructorMarker defaultConstructorMarker) {
        this(c38858c, c38856a);
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final C38858c getWindowWidthSizeClass() {
        return this.windowWidthSizeClass;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.m123810e(C38857b.class, other != null ? other.getClass() : null)) {
            return false;
        }
        Intrinsics.m123813h(other, "null cannot be cast to non-null type androidx.window.core.layout.WindowSizeClass");
        C38857b c38857b = (C38857b) other;
        return Intrinsics.m123810e(this.windowWidthSizeClass, c38857b.windowWidthSizeClass) && Intrinsics.m123810e(this.windowHeightSizeClass, c38857b.windowHeightSizeClass);
    }

    public int hashCode() {
        return (this.windowWidthSizeClass.getRawValue() * 31) + this.windowHeightSizeClass.getRawValue();
    }

    @NotNull
    public String toString() {
        return "WindowSizeClass {windowWidthSizeClass=" + this.windowWidthSizeClass + ", windowHeightSizeClass=" + this.windowHeightSizeClass + " }";
    }

    public C38857b(C38858c c38858c, C38856a c38856a) {
        this.windowWidthSizeClass = c38858c;
        this.windowHeightSizeClass = c38856a;
    }
}
