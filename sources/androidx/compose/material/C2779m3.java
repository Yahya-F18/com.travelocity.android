package androidx.compose.material;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.hotels.searchresults.helpers.TripsIconAnimationConstants;
import java.util.Set;
import kotlin.C76936o1;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;

/* compiled from: Swipeable.kt */
@Deprecated
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\n\u001a\u0004\u0018\u00010\t2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bR\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0015\u001a\u00020\u00128\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\n\u0010\u0013\u001a\u0004\b\r\u0010\u0014\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0016"}, m122960d2 = {"Landroidx/compose/material/m3;", "", "<init>", "()V", "", "", "anchors", "factorAtMin", "factorAtMax", "Landroidx/compose/material/p2;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/util/Set;FF)Landroidx/compose/material/p2;", "Lv/o1;", "b", "Lv/o1;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lv/o1;", "AnimationSpec", "Ll2/h;", "F", "()F", "VelocityThreshold", "material_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.material.m3 */
/* loaded from: classes.dex */
public final class C2779m3 {

    /* renamed from: a */
    @NotNull
    public static final C2779m3 f15098a = new C2779m3();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final C76936o1<Float> AnimationSpec = new C76936o1<>(0.0f, 0.0f, null, 7, null);

    /* renamed from: c, reason: from kotlin metadata */
    public static final float VelocityThreshold = C42759h.m134762p(TripsIconAnimationConstants.RingAnimation.ANIMATION_ROTATION_DURATION);

    /* renamed from: d */
    public static /* synthetic */ ResistanceConfig m11017d(C2779m3 c2779m3, Set set, float f14, float f15, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            f14 = 10.0f;
        }
        if ((i14 & 4) != 0) {
            f15 = 10.0f;
        }
        return c2779m3.m11020c(set, f14, f15);
    }

    @NotNull
    /* renamed from: a */
    public final C76936o1<Float> m11018a() {
        return AnimationSpec;
    }

    /* renamed from: b */
    public final float m11019b() {
        return VelocityThreshold;
    }

    /* renamed from: c */
    public final ResistanceConfig m11020c(@NotNull Set<Float> anchors, float factorAtMin, float factorAtMax) {
        if (anchors.size() <= 1) {
            return null;
        }
        Set<Float> set = anchors;
        Float fL0 = CollectionsKt.m123309L0(set);
        Intrinsics.m123812g(fL0);
        float fFloatValue = fL0.floatValue();
        Float fP0 = CollectionsKt.m123313P0(set);
        Intrinsics.m123812g(fP0);
        return new ResistanceConfig(fFloatValue - fP0.floatValue(), factorAtMin, factorAtMax);
    }
}
