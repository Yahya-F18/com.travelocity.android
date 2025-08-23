package androidx.compose.foundation.layout;

import androidx.compose.p019ui.layout.AbstractC3298c1;
import androidx.compose.p019ui.layout.InterfaceC3338r;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextElement;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: RowColumnImpl.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\"\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u0001*\u00020\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0003\"\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u0001*\u00020\u00058@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007\"\u001a\u0010\u000b\u001a\u00020\b*\u0004\u0018\u00010\u00018@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\n\"\u001a\u0010\u000f\u001a\u00020\f*\u0004\u0018\u00010\u00018@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e\"\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0010*\u0004\u0018\u00010\u00018@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012\"\u001a\u0010\u0015\u001a\u00020\f*\u0004\u0018\u00010\u00018@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u000e¨\u0006\u0016"}, m122960d2 = {"Landroidx/compose/ui/layout/r;", "Landroidx/compose/foundation/layout/m1;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/layout/r;)Landroidx/compose/foundation/layout/m1;", "rowColumnParentData", "Landroidx/compose/ui/layout/c1;", "d", "(Landroidx/compose/ui/layout/c1;)Landroidx/compose/foundation/layout/m1;", "", "e", "(Landroidx/compose/foundation/layout/m1;)F", TextElement.JSON_PROPERTY_WEIGHT, "", "b", "(Landroidx/compose/foundation/layout/m1;)Z", "fill", "Landroidx/compose/foundation/layout/u;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/layout/m1;)Landroidx/compose/foundation/layout/u;", "crossAxisAlignment", PhoneLaunchActivity.TAG, "isRelative", "foundation-layout_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.layout.j1 */
/* loaded from: classes.dex */
public final class C2020j1 {
    /* renamed from: a */
    public static final AbstractC2050u m7502a(RowColumnParentData rowColumnParentData) {
        if (rowColumnParentData != null) {
            return rowColumnParentData.getCrossAxisAlignment();
        }
        return null;
    }

    /* renamed from: b */
    public static final boolean m7503b(RowColumnParentData rowColumnParentData) {
        if (rowColumnParentData != null) {
            return rowColumnParentData.getFill();
        }
        return true;
    }

    /* renamed from: c */
    public static final RowColumnParentData m7504c(@NotNull InterfaceC3338r interfaceC3338r) {
        Object objMo14135a = interfaceC3338r.mo14135a();
        if (objMo14135a instanceof RowColumnParentData) {
            return (RowColumnParentData) objMo14135a;
        }
        return null;
    }

    /* renamed from: d */
    public static final RowColumnParentData m7505d(@NotNull AbstractC3298c1 abstractC3298c1) {
        Object objMo14135a = abstractC3298c1.mo14135a();
        if (objMo14135a instanceof RowColumnParentData) {
            return (RowColumnParentData) objMo14135a;
        }
        return null;
    }

    /* renamed from: e */
    public static final float m7506e(RowColumnParentData rowColumnParentData) {
        if (rowColumnParentData != null) {
            return rowColumnParentData.getWeight();
        }
        return 0.0f;
    }

    /* renamed from: f */
    public static final boolean m7507f(RowColumnParentData rowColumnParentData) {
        AbstractC2050u abstractC2050uM7502a = m7502a(rowColumnParentData);
        if (abstractC2050uM7502a != null) {
            return abstractC2050uM7502a.mo7615c();
        }
        return false;
    }
}
