package androidx.compose.animation;

import androidx.compose.p019ui.graphics.InterfaceC3195l1;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: SharedTransitionScope.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001R/\u0010\n\u001a\u0004\u0018\u00010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u00028@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u0013\u0010\r\u001a\u0004\u0018\u00010\u000b8F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\fR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u00008F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0007¨\u0006\u0013"}, m122960d2 = {"Landroidx/compose/animation/n0;", "", "Landroidx/compose/animation/k0;", "<set-?>", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ln0/i1;", "b", "()Landroidx/compose/animation/k0;", "setInternalState$animation_release", "(Landroidx/compose/animation/k0;)V", "internalState", "Landroidx/compose/ui/graphics/l1;", "()Landroidx/compose/ui/graphics/l1;", "clipPathInOverlay", "d", "()Landroidx/compose/animation/n0;", "parentSharedContentState", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "nonNullInternalState", "animation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.animation.n0 */
/* loaded from: classes.dex */
public final class C1828n0 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 internalState;

    /* renamed from: a */
    public final InterfaceC3195l1 m6469a() {
        return m6471c().getClipPathInOverlay();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public final C1822k0 m6470b() {
        return (C1822k0) this.internalState.getValue();
    }

    /* renamed from: c */
    public final C1822k0 m6471c() {
        C1822k0 c1822k0M6470b = m6470b();
        if (c1822k0M6470b != null) {
            return c1822k0M6470b;
        }
        throw new IllegalArgumentException("Error: SharedContentState has not been added to a sharedElement/sharedBoundsmodifier yet. Therefore the internal state has not bee initialized.");
    }

    /* renamed from: d */
    public final C1828n0 m6472d() {
        C1822k0 parentState = m6471c().getParentState();
        if (parentState != null) {
            return parentState.m6449r();
        }
        return null;
    }
}
