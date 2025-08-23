package ve3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSTeamVideoGestureAccessibilityData.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001b\u001a\u0004\b\u0017\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Lve3/a;", "", "Lve3/f;", "moreOptionControls", "Lve3/h;", "videoControls", "Lve3/g;", "pagingControls", "<init>", "(Lve3/f;Lve3/h;Lve3/g;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lve3/f;", "()Lve3/f;", "b", "Lve3/h;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lve3/h;", "Lve3/g;", "()Lve3/g;", "one-graph_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: ve3.a, reason: from toString */
/* loaded from: classes9.dex */
public final /* data */ class EGDSTeamVideoGestureAccessibilityData {

    /* renamed from: d */
    public static final int f317120d = 0;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final MoreOptionControls moreOptionControls;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final VideoControls videoControls;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final PagingControls pagingControls;

    public EGDSTeamVideoGestureAccessibilityData(@NotNull MoreOptionControls moreOptionControls, @NotNull VideoControls videoControls, @NotNull PagingControls pagingControls) {
        Intrinsics.checkNotNullParameter(moreOptionControls, "moreOptionControls");
        Intrinsics.checkNotNullParameter(videoControls, "videoControls");
        Intrinsics.checkNotNullParameter(pagingControls, "pagingControls");
        this.moreOptionControls = moreOptionControls;
        this.videoControls = videoControls;
        this.pagingControls = pagingControls;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final MoreOptionControls getMoreOptionControls() {
        return this.moreOptionControls;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final PagingControls getPagingControls() {
        return this.pagingControls;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final VideoControls getVideoControls() {
        return this.videoControls;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGDSTeamVideoGestureAccessibilityData)) {
            return false;
        }
        EGDSTeamVideoGestureAccessibilityData eGDSTeamVideoGestureAccessibilityData = (EGDSTeamVideoGestureAccessibilityData) other;
        return Intrinsics.m123810e(this.moreOptionControls, eGDSTeamVideoGestureAccessibilityData.moreOptionControls) && Intrinsics.m123810e(this.videoControls, eGDSTeamVideoGestureAccessibilityData.videoControls) && Intrinsics.m123810e(this.pagingControls, eGDSTeamVideoGestureAccessibilityData.pagingControls);
    }

    public int hashCode() {
        return (((this.moreOptionControls.hashCode() * 31) + this.videoControls.hashCode()) * 31) + this.pagingControls.hashCode();
    }

    @NotNull
    public String toString() {
        return "EGDSTeamVideoGestureAccessibilityData(moreOptionControls=" + this.moreOptionControls + ", videoControls=" + this.videoControls + ", pagingControls=" + this.pagingControls + ")";
    }
}
