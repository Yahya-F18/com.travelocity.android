package p420m0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import p396l2.C42762k;

/* compiled from: WindowSizeClass.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0007\u0018\u0000 \u00162\u00020\u0001:\u0001\u0012B\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0003\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u000eR\u001d\u0010\u0005\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0015\u0010\u000e\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0017"}, m122960d2 = {"Lm0/c;", "", "Lm0/d;", "widthSizeClass", "Lm0/b;", "heightSizeClass", "<init>", "(II)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "b", "getHeightSizeClass-Pt018CI", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "material3-window-size-class_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: m0.c, reason: from toString */
/* loaded from: classes.dex */
public final class WindowSizeClass {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata */
    public final int widthSizeClass;

    /* renamed from: b, reason: from kotlin metadata */
    public final int heightSizeClass;

    /* compiled from: WindowSizeClass.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J:\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0006H\u0007ø\u0001\u0000¢\u0006\u0004\b\f\u0010\r\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u000e"}, m122960d2 = {"Lm0/c$a;", "", "<init>", "()V", "Ll2/k;", "size", "", "Lm0/d;", "supportedWidthSizeClasses", "Lm0/b;", "supportedHeightSizeClasses", "Lm0/c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(JLjava/util/Set;Ljava/util/Set;)Lm0/c;", "material3-window-size-class_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: m0.c$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: b */
        public static /* synthetic */ WindowSizeClass m144050b(Companion companion, long j14, Set set, Set set2, int i14, Object obj) {
            if ((i14 & 2) != 0) {
                set = C45725d.INSTANCE.m144070e();
            }
            if ((i14 & 4) != 0) {
                set2 = C45723b.INSTANCE.m144046d();
            }
            return companion.m144051a(j14, set, set2);
        }

        @NotNull
        /* renamed from: a */
        public final WindowSizeClass m144051a(long size, @NotNull Set<C45725d> supportedWidthSizeClasses, @NotNull Set<C45723b> supportedHeightSizeClasses) {
            return new WindowSizeClass(C45725d.INSTANCE.m144068c(C42762k.m134793j(size), supportedWidthSizeClasses), C45723b.INSTANCE.m144045c(C42762k.m134792i(size), supportedHeightSizeClasses), null);
        }

        public Companion() {
        }
    }

    public /* synthetic */ WindowSizeClass(int i14, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this(i14, i15);
    }

    /* renamed from: a, reason: from getter */
    public final int getWidthSizeClass() {
        return this.widthSizeClass;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || WindowSizeClass.class != other.getClass()) {
            return false;
        }
        WindowSizeClass windowSizeClass = (WindowSizeClass) other;
        return C45725d.m144061t(this.widthSizeClass, windowSizeClass.widthSizeClass) && C45723b.m144038s(this.heightSizeClass, windowSizeClass.heightSizeClass);
    }

    public int hashCode() {
        return (C45725d.m144062u(this.widthSizeClass) * 31) + C45723b.m144039t(this.heightSizeClass);
    }

    @NotNull
    public String toString() {
        return "WindowSizeClass(" + ((Object) C45725d.m144063v(this.widthSizeClass)) + ", " + ((Object) C45723b.m144040u(this.heightSizeClass)) + ')';
    }

    public WindowSizeClass(int i14, int i15) {
        this.widthSizeClass = i14;
        this.heightSizeClass = i15;
    }
}
