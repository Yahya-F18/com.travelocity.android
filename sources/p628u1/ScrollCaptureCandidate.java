package p628u1;

import androidx.compose.p019ui.layout.InterfaceC3348w;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p396l2.C42767p;
import p659v1.C77029n;

/* compiled from: ScrollCapture.android.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0002\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0019\u001a\u0004\b\u000f\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lu1/l;", "", "Lv1/n;", "node", "", "depth", "Ll2/p;", "viewportBoundsInWindow", "Landroidx/compose/ui/layout/w;", "coordinates", "<init>", "(Lv1/n;ILl2/p;Landroidx/compose/ui/layout/w;)V", "", "toString", "()Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lv1/n;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lv1/n;", "b", "I", "()I", "Ll2/p;", "d", "()Ll2/p;", "Landroidx/compose/ui/layout/w;", "()Landroidx/compose/ui/layout/w;", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: u1.l, reason: from toString */
/* loaded from: classes.dex */
public final class ScrollCaptureCandidate {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final C77029n node;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final int depth;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final C42767p viewportBoundsInWindow;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final InterfaceC3348w coordinates;

    public ScrollCaptureCandidate(@NotNull C77029n c77029n, int i14, @NotNull C42767p c42767p, @NotNull InterfaceC3348w interfaceC3348w) {
        this.node = c77029n;
        this.depth = i14;
        this.viewportBoundsInWindow = c42767p;
        this.coordinates = interfaceC3348w;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final InterfaceC3348w getCoordinates() {
        return this.coordinates;
    }

    /* renamed from: b, reason: from getter */
    public final int getDepth() {
        return this.depth;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final C77029n getNode() {
        return this.node;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final C42767p getViewportBoundsInWindow() {
        return this.viewportBoundsInWindow;
    }

    @NotNull
    public String toString() {
        return "ScrollCaptureCandidate(node=" + this.node + ", depth=" + this.depth + ", viewportBoundsInWindow=" + this.viewportBoundsInWindow + ", coordinates=" + this.coordinates + ')';
    }
}
