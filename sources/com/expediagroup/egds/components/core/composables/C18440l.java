package com.expediagroup.egds.components.core.composables;

import androidx.compose.p019ui.graphics.InterfaceC3247z0;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p437n2.C53612b;

/* compiled from: EGDSCarouselAnim.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a&\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\b"}, m122960d2 = {"Landroidx/compose/ui/graphics/z0;", "", "pageOffset", "Ll2/h;", "pageWidth", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/graphics/z0;FF)V", "core_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: com.expediagroup.egds.components.core.composables.l */
/* loaded from: classes7.dex */
public final class C18440l {
    /* renamed from: a */
    public static final void m46063a(@NotNull InterfaceC3247z0 cardStack, float f14, float f15) {
        Intrinsics.checkNotNullParameter(cardStack, "$this$cardStack");
        float fMo6765w1 = cardStack.mo6765w1(f15) - cardStack.mo6765w1(C42759h.m134762p(20));
        boolean z14 = f14 > 0.0f;
        float fM123978p = C41123b.m123978p(Math.abs(f14), 0.0f, 1.0f);
        if (z14) {
            cardStack.mo13176m(C53612b.m168073b(0.0f, fMo6765w1, fM123978p));
            cardStack.mo13162c(C53612b.m168073b(0.1f, 1.0f, 1.0f - fM123978p));
        } else {
            cardStack.mo13176m(0.0f);
            cardStack.mo13162c(1.0f);
        }
    }
}
