package androidx.compose.material3.internal;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;

/* compiled from: AnchoredDraggable.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001J!\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\bÀ\u0006\u0001"}, m122960d2 = {"Landroidx/compose/material3/internal/c;", "", "", "newOffset", "lastKnownVelocity", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(FF)V", "material3_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.material3.internal.c */
/* loaded from: classes.dex */
public interface InterfaceC2952c {
    /* renamed from: b */
    static /* synthetic */ void m11795b(InterfaceC2952c interfaceC2952c, float f14, float f15, int i14, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: dragTo");
        }
        if ((i14 & 2) != 0) {
            f15 = 0.0f;
        }
        interfaceC2952c.mo11796a(f14, f15);
    }

    /* renamed from: a */
    void mo11796a(float newOffset, float lastKnownVelocity);
}
