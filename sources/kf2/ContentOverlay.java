package kf2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p825zx.ShoppingOverlayContainer;
import sy.AboutTheHostContentContainer;

/* compiled from: AboutTheHost.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lkf2/n0;", "", "Lzx/d0$a;", "overlay", "Lsy/a;", "contentFragment", "<init>", "(Lzx/d0$a;Lsy/a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lzx/d0$a;", "b", "()Lzx/d0$a;", "Lsy/a;", "()Lsy/a;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kf2.n0, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class ContentOverlay {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ShoppingOverlayContainer.Overlay overlay;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AboutTheHostContentContainer contentFragment;

    public ContentOverlay(@NotNull ShoppingOverlayContainer.Overlay overlay, @NotNull AboutTheHostContentContainer contentFragment) {
        Intrinsics.checkNotNullParameter(overlay, "overlay");
        Intrinsics.checkNotNullParameter(contentFragment, "contentFragment");
        this.overlay = overlay;
        this.contentFragment = contentFragment;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final AboutTheHostContentContainer getContentFragment() {
        return this.contentFragment;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final ShoppingOverlayContainer.Overlay getOverlay() {
        return this.overlay;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ContentOverlay)) {
            return false;
        }
        ContentOverlay contentOverlay = (ContentOverlay) other;
        return Intrinsics.m123810e(this.overlay, contentOverlay.overlay) && Intrinsics.m123810e(this.contentFragment, contentOverlay.contentFragment);
    }

    public int hashCode() {
        return (this.overlay.hashCode() * 31) + this.contentFragment.hashCode();
    }

    @NotNull
    public String toString() {
        return "ContentOverlay(overlay=" + this.overlay + ", contentFragment=" + this.contentFragment + ")";
    }
}
