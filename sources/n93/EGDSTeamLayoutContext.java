package n93;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import p396l2.C42762k;
import p420m0.C45725d;

/* compiled from: EGDSTeamLayoutContextProvider.kt */
@Deprecated
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0003\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\rR\u001d\u0010\u0005\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0018"}, m122960d2 = {"Ln93/b;", "", "Lm0/d;", "windowWidthSizeClass", "Ll2/k;", "size", "<init>", "(IJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "b", "J", "getSize-MYxV2XQ", "()J", "app-shell_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: n93.b, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class EGDSTeamLayoutContext {

    /* renamed from: c */
    public static final int f215942c = 0;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final int windowWidthSizeClass;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final long size;

    public /* synthetic */ EGDSTeamLayoutContext(int i14, long j14, DefaultConstructorMarker defaultConstructorMarker) {
        this(i14, j14);
    }

    /* renamed from: a, reason: from getter */
    public final int getWindowWidthSizeClass() {
        return this.windowWidthSizeClass;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGDSTeamLayoutContext)) {
            return false;
        }
        EGDSTeamLayoutContext eGDSTeamLayoutContext = (EGDSTeamLayoutContext) other;
        return C45725d.m144061t(this.windowWidthSizeClass, eGDSTeamLayoutContext.windowWidthSizeClass) && C42762k.m134791h(this.size, eGDSTeamLayoutContext.size);
    }

    public int hashCode() {
        return (C45725d.m144062u(this.windowWidthSizeClass) * 31) + C42762k.m134794k(this.size);
    }

    @NotNull
    public String toString() {
        return "EGDSTeamLayoutContext(windowWidthSizeClass=" + C45725d.m144063v(this.windowWidthSizeClass) + ", size=" + C42762k.m134795l(this.size) + ")";
    }

    public EGDSTeamLayoutContext(int i14, long j14) {
        this.windowWidthSizeClass = i14;
        this.size = j14;
    }
}
