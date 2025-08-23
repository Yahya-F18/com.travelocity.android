package iu2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import pt2.InterfaceC60972b;
import t50.TripsFloatingButton;

/* compiled from: ImageGalleryViewModel.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Liu2/l;", "", "Lt50/y;", "button", "Lpt2/b;", "action", "<init>", "(Lt50/y;Lpt2/b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lt50/y;", "b", "()Lt50/y;", "Lpt2/b;", "()Lpt2/b;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: iu2.l, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class ImageGalleryFloatingButton {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final TripsFloatingButton button;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final InterfaceC60972b action;

    public ImageGalleryFloatingButton(@NotNull TripsFloatingButton button, InterfaceC60972b interfaceC60972b) {
        Intrinsics.checkNotNullParameter(button, "button");
        this.button = button;
        this.action = interfaceC60972b;
    }

    /* renamed from: a, reason: from getter */
    public final InterfaceC60972b getAction() {
        return this.action;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final TripsFloatingButton getButton() {
        return this.button;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ImageGalleryFloatingButton)) {
            return false;
        }
        ImageGalleryFloatingButton imageGalleryFloatingButton = (ImageGalleryFloatingButton) other;
        return Intrinsics.m123810e(this.button, imageGalleryFloatingButton.button) && Intrinsics.m123810e(this.action, imageGalleryFloatingButton.action);
    }

    public int hashCode() {
        int iHashCode = this.button.hashCode() * 31;
        InterfaceC60972b interfaceC60972b = this.action;
        return iHashCode + (interfaceC60972b == null ? 0 : interfaceC60972b.hashCode());
    }

    @NotNull
    public String toString() {
        return "ImageGalleryFloatingButton(button=" + this.button + ", action=" + this.action + ")";
    }
}
