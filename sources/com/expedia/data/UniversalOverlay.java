package com.expedia.data;

import cd2.C7896f;
import cd2.C7908h1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: UniversalOverlay.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\u000b¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/data/UniversalOverlay;", "", "Lcd2/f;", "content", "Lcd2/h1;", "overlayData", "<init>", "(Lcd2/f;Lcd2/h1;)V", "component1", "()Lcd2/f;", "component2", "()Lcd2/h1;", "copy", "(Lcd2/f;Lcd2/h1;)Lcom/expedia/data/UniversalOverlay;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcd2/f;", "getContent", "Lcd2/h1;", "getOverlayData", "shopping-store_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class UniversalOverlay {
    public static final int $stable = C7908h1.f40518a | C7896f.f40481a;

    @NotNull
    private final C7896f content;

    @NotNull
    private final C7908h1 overlayData;

    public UniversalOverlay(@NotNull C7896f content, @NotNull C7908h1 overlayData) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(overlayData, "overlayData");
    }

    public static /* synthetic */ UniversalOverlay copy$default(UniversalOverlay universalOverlay, C7896f c7896f, C7908h1 c7908h1, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            universalOverlay.getClass();
            c7896f = null;
        }
        if ((i14 & 2) != 0) {
            universalOverlay.getClass();
            c7908h1 = null;
        }
        return universalOverlay.copy(c7896f, c7908h1);
    }

    @NotNull
    public final C7896f component1() {
        return null;
    }

    @NotNull
    public final C7908h1 component2() {
        return null;
    }

    @NotNull
    public final UniversalOverlay copy(@NotNull C7896f content, @NotNull C7908h1 overlayData) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(overlayData, "overlayData");
        return new UniversalOverlay(content, overlayData);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UniversalOverlay)) {
            return false;
        }
        ((UniversalOverlay) other).getClass();
        return Intrinsics.m123810e(null, null) && Intrinsics.m123810e(null, null);
    }

    @NotNull
    public final C7896f getContent() {
        return null;
    }

    @NotNull
    public final C7908h1 getOverlayData() {
        return null;
    }

    public int hashCode() {
        throw null;
    }

    @NotNull
    public String toString() {
        return "UniversalOverlay(content=" + ((Object) null) + ", overlayData=" + ((Object) null) + ")";
    }
}
