package p331j0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p374k8.C38857b;

/* compiled from: WindowAdaptiveInfo.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lj0/e;", "", "Lk8/b;", "windowSizeClass", "Lj0/d;", "windowPosture", "<init>", "(Lk8/b;Lj0/d;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lk8/b;", "()Lk8/b;", "b", "Lj0/d;", "getWindowPosture", "()Lj0/d;", "adaptive_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: j0.e, reason: from toString */
/* loaded from: classes.dex */
public final class WindowAdaptiveInfo {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final C38857b windowSizeClass;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final Posture windowPosture;

    public WindowAdaptiveInfo(@NotNull C38857b c38857b, @NotNull Posture posture) {
        this.windowSizeClass = c38857b;
        this.windowPosture = posture;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final C38857b getWindowSizeClass() {
        return this.windowSizeClass;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WindowAdaptiveInfo)) {
            return false;
        }
        WindowAdaptiveInfo windowAdaptiveInfo = (WindowAdaptiveInfo) other;
        return Intrinsics.m123810e(this.windowSizeClass, windowAdaptiveInfo.windowSizeClass) && Intrinsics.m123810e(this.windowPosture, windowAdaptiveInfo.windowPosture);
    }

    public int hashCode() {
        return (this.windowSizeClass.hashCode() * 31) + this.windowPosture.hashCode();
    }

    @NotNull
    public String toString() {
        return "WindowAdaptiveInfo(windowSizeClass=" + this.windowSizeClass + ", windowPosture=" + this.windowPosture + ')';
    }
}
