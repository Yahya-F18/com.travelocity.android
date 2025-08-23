package androidx.compose.foundation.text.input.internal;

import androidx.compose.p019ui.graphics.AbstractC3154b0;
import androidx.compose.p019ui.graphics.SolidColor;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import p165d1.C21063i;
import p396l2.C42759h;
import p396l2.InterfaceC42755d;

/* compiled from: TextFieldCoreModifier.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a+\u0010\u0007\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\b\u001a\u0013\u0010\n\u001a\u00020\t*\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000b\"\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e\"\u0018\u0010\u0013\u001a\u00020\u0003*\u00020\u00108BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, m122960d2 = {"Ll2/d;", "Ld1/i;", "cursorRect", "", "rtl", "", "textLayoutSize", "d", "(Ll2/d;Ld1/i;ZI)Ld1/i;", "", PhoneLaunchActivity.TAG, "(F)F", "Ll2/h;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "F", "DefaultCursorThickness", "Landroidx/compose/ui/graphics/b0;", "e", "(Landroidx/compose/ui/graphics/b0;)Z", "isSpecified", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.text.input.internal.c3 */
/* loaded from: classes.dex */
public final class C2426c3 {

    /* renamed from: a */
    public static final float f12568a = C42759h.m134762p(2);

    /* renamed from: d */
    public static final C21063i m9235d(InterfaceC42755d interfaceC42755d, C21063i c21063i, boolean z14, int i14) {
        return C21063i.m61915h(c21063i, z14 ? i14 - c21063i.m61931p() : c21063i.m61930o(), 0.0f, (z14 ? i14 - c21063i.m61931p() : c21063i.m61930o()) + interfaceC42755d.mo6757S0(f12568a), 0.0f, 10, null);
    }

    /* renamed from: e */
    public static final boolean m9236e(AbstractC3154b0 abstractC3154b0) {
        return ((abstractC3154b0 instanceof SolidColor) && ((SolidColor) abstractC3154b0).getValue() == 16) ? false : true;
    }

    /* renamed from: f */
    public static final float m9237f(float f14) {
        if (Float.isNaN(f14) || Float.isInfinite(f14)) {
            return f14;
        }
        return (float) (f14 > 0.0f ? Math.ceil(f14) : Math.floor(f14));
    }
}
