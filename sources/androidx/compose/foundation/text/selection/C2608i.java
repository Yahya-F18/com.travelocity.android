package androidx.compose.foundation.text.selection;

import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.window.InterfaceC3639m;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p165d1.C21062h;
import p396l2.C42765n;
import p396l2.C42766o;
import p396l2.C42767p;
import p396l2.C42769r;
import p396l2.EnumC42771t;

/* compiled from: SelectionHandles.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J2\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\nH\u0016ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0018\u001a\u00020\u00158\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0019"}, m122960d2 = {"Landroidx/compose/foundation/text/selection/i;", "Landroidx/compose/ui/window/m;", "Landroidx/compose/ui/c;", "handleReferencePoint", "Landroidx/compose/foundation/text/selection/n;", "positionProvider", "<init>", "(Landroidx/compose/ui/c;Landroidx/compose/foundation/text/selection/n;)V", "Ll2/p;", "anchorBounds", "Ll2/r;", "windowSize", "Ll2/t;", "layoutDirection", "popupContentSize", "Ll2/n;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ll2/p;JLl2/t;J)J", "Landroidx/compose/ui/c;", "b", "Landroidx/compose/foundation/text/selection/n;", "Ld1/g;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "J", "prevPosition", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.text.selection.i */
/* loaded from: classes.dex */
public final class C2608i implements InterfaceC3639m {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC3070c handleReferencePoint;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC2618n positionProvider;

    /* renamed from: c, reason: from kotlin metadata */
    public long prevPosition = C21061g.INSTANCE.m61908c();

    public C2608i(@NotNull InterfaceC3070c interfaceC3070c, @NotNull InterfaceC2618n interfaceC2618n) {
        this.handleReferencePoint = interfaceC3070c;
        this.positionProvider = interfaceC2618n;
    }

    @Override // androidx.compose.p019ui.window.InterfaceC3639m
    /* renamed from: a */
    public long mo10126a(@NotNull C42767p anchorBounds, long windowSize, @NotNull EnumC42771t layoutDirection, long popupContentSize) {
        long jMo8796a = this.positionProvider.mo8796a();
        if (!C21062h.m61911c(jMo8796a)) {
            jMo8796a = this.prevPosition;
        }
        this.prevPosition = jMo8796a;
        return C42765n.m134814n(C42765n.m134814n(anchorBounds.m134833k(), C42766o.m134822d(jMo8796a)), this.handleReferencePoint.mo12797a(popupContentSize, C42769r.INSTANCE.m134850a(), layoutDirection));
    }
}
