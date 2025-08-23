package z12;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p485oo.ExperimentalAccessibilityNode;
import y12.AccessibilityNode;

/* compiled from: AccessibilityNodeFocusMapper.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Loo/c;", "Ly12/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Loo/c;)Ly12/a;", "fast-track_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: z12.a */
/* loaded from: classes19.dex */
public final class C86504a {
    @NotNull
    /* renamed from: a */
    public static final AccessibilityNode m271454a(@NotNull ExperimentalAccessibilityNode experimentalAccessibilityNode) {
        Intrinsics.checkNotNullParameter(experimentalAccessibilityNode, "<this>");
        return new AccessibilityNode(experimentalAccessibilityNode.getDescription(), experimentalAccessibilityNode.getRole(), experimentalAccessibilityNode.getImportantForAccessibility(), experimentalAccessibilityNode.getMergeDescendants());
    }
}
