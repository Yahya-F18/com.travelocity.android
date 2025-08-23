package androidx.compose.foundation.text.selection;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LayoutFlexElement;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p165d1.C21062h;
import p307i2.EnumC33518i;
import p396l2.C42759h;
import p659v1.C77037v;

/* compiled from: SelectionHandles.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u001a\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a'\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u001f\u0010\f\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\f\u0010\r\"\u001a\u0010\u0012\u001a\u00020\u000e8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0002\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u001a\u0010\u0014\u001a\u00020\u000e8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u000f\u001a\u0004\b\u0013\u0010\u0011\" \u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001b"}, m122960d2 = {"Ld1/g;", "position", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(J)J", "", "isStartHandle", "Li2/i;", LayoutFlexElement.JSON_PROPERTY_DIRECTION, "handlesCrossed", PhoneLaunchActivity.TAG, "(ZLi2/i;Z)Z", "areHandlesCrossed", "e", "(Li2/i;Z)Z", "Ll2/h;", "F", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()F", "HandleWidth", "b", "HandleHeight", "Lv1/v;", "Landroidx/compose/foundation/text/selection/b0;", "Lv1/v;", "d", "()Lv1/v;", "SelectionHandleInfoKey", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.text.selection.c0 */
/* loaded from: classes.dex */
public final class C2597c0 {

    /* renamed from: a */
    public static final float f13333a;

    /* renamed from: b */
    public static final float f13334b;

    /* renamed from: c */
    @NotNull
    public static final C77037v<SelectionHandleInfo> f13335c = new C77037v<>("SelectionHandleInfo", null, 2, null);

    static {
        float f14 = 25;
        f13333a = C42759h.m134762p(f14);
        f13334b = C42759h.m134762p(f14);
    }

    /* renamed from: a */
    public static final long m9981a(long j14) {
        return C21062h.m61909a(C21061g.m61896m(j14), C21061g.m61897n(j14) - 1.0f);
    }

    /* renamed from: b */
    public static final float m9982b() {
        return f13334b;
    }

    /* renamed from: c */
    public static final float m9983c() {
        return f13333a;
    }

    @NotNull
    /* renamed from: d */
    public static final C77037v<SelectionHandleInfo> m9984d() {
        return f13335c;
    }

    /* renamed from: e */
    public static final boolean m9985e(@NotNull EnumC33518i enumC33518i, boolean z14) {
        if (enumC33518i != EnumC33518i.Ltr || z14) {
            return enumC33518i == EnumC33518i.Rtl && z14;
        }
        return true;
    }

    /* renamed from: f */
    public static final boolean m9986f(boolean z14, @NotNull EnumC33518i enumC33518i, boolean z15) {
        return z14 ? m9985e(enumC33518i, z15) : !m9985e(enumC33518i, z15);
    }
}
