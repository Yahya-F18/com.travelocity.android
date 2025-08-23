package androidx.compose.material;

import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.graphics.ColorKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;

/* compiled from: Chip.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JN\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\u0004H\u0007ø\u0001\u0000¢\u0006\u0004\b\f\u0010\rR\u001d\u0010\u0012\u001a\u00020\u000e8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011R\u001d\u0010\u0015\u001a\u00020\u000e8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0013\u0010\u0010\u001a\u0004\b\u0014\u0010\u0011R\u001d\u0010\u0018\u001a\u00020\u000e8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0016\u0010\u0010\u001a\u0004\b\u0017\u0010\u0011R\u001d\u0010\u001b\u001a\u00020\u000e8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0019\u0010\u0010\u001a\u0004\b\u001a\u0010\u0011\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u001c"}, m122960d2 = {"Landroidx/compose/material/v;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/Color;", "backgroundColor", "contentColor", "leadingIconContentColor", "disabledBackgroundColor", "disabledContentColor", "disabledLeadingIconContentColor", "Landroidx/compose/material/u;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(JJJJJJLandroidx/compose/runtime/a;II)Landroidx/compose/material/u;", "Ll2/h;", "b", "F", "()F", "MinHeight", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "getOutlinedBorderSize-D9Ej5fM", "OutlinedBorderSize", "d", "getLeadingIconSize-D9Ej5fM", "LeadingIconSize", "e", "getSelectedIconSize-D9Ej5fM", "SelectedIconSize", "material_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.material.v */
/* loaded from: classes.dex */
public final class C2823v {

    /* renamed from: a */
    @NotNull
    public static final C2823v f15659a = new C2823v();

    /* renamed from: b, reason: from kotlin metadata */
    public static final float MinHeight = C42759h.m134762p(32);

    /* renamed from: c, reason: from kotlin metadata */
    public static final float OutlinedBorderSize = C42759h.m134762p(1);

    /* renamed from: d, reason: from kotlin metadata */
    public static final float LeadingIconSize = C42759h.m134762p(20);

    /* renamed from: e, reason: from kotlin metadata */
    public static final float SelectedIconSize = C42759h.m134762p(18);

    /* renamed from: f */
    public static final int f15664f = 0;

    @NotNull
    /* renamed from: a */
    public final InterfaceC2818u m11231a(long j14, long j15, long j16, long j17, long j18, long j19, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        long jM279780compositeOverOWjLjI;
        long jM279780compositeOverOWjLjI2;
        long j24;
        long jM13120n;
        if ((i15 & 1) != 0) {
            C2835x1 c2835x1 = C2835x1.f15803a;
            jM279780compositeOverOWjLjI = ColorKt.m279780compositeOverOWjLjI(Color.m13120n(c2835x1.m11305a(interfaceC3048a, 6).m11283i(), 0.12f, 0.0f, 0.0f, 0.0f, 14, null), c2835x1.m11305a(interfaceC3048a, 6).m11288n());
        } else {
            jM279780compositeOverOWjLjI = j14;
        }
        long jM13120n2 = (i15 & 2) != 0 ? Color.m13120n(C2835x1.f15803a.m11305a(interfaceC3048a, 6).m11283i(), 0.87f, 0.0f, 0.0f, 0.0f, 14, null) : j15;
        long jM13120n3 = (i15 & 4) != 0 ? Color.m13120n(jM13120n2, 0.54f, 0.0f, 0.0f, 0.0f, 14, null) : j16;
        if ((i15 & 8) != 0) {
            C2835x1 c2835x12 = C2835x1.f15803a;
            jM279780compositeOverOWjLjI2 = ColorKt.m279780compositeOverOWjLjI(Color.m13120n(c2835x12.m11305a(interfaceC3048a, 6).m11283i(), C2736f0.f14579a.m10792b(interfaceC3048a, 6) * 0.12f, 0.0f, 0.0f, 0.0f, 14, null), c2835x12.m11305a(interfaceC3048a, 6).m11288n());
        } else {
            jM279780compositeOverOWjLjI2 = j17;
        }
        if ((i15 & 16) != 0) {
            long j25 = jM13120n2;
            jM13120n = Color.m13120n(j25, C2736f0.f14579a.m10792b(interfaceC3048a, 6) * 0.87f, 0.0f, 0.0f, 0.0f, 14, null);
            j24 = j25;
        } else {
            j24 = jM13120n2;
            jM13120n = j18;
        }
        long jM13120n4 = (i15 & 32) != 0 ? Color.m13120n(jM13120n3, C2736f0.f14579a.m10792b(interfaceC3048a, 6) * 0.54f, 0.0f, 0.0f, 0.0f, 14, null) : j19;
        if (C3049b.m12463J()) {
            C3049b.m12472S(1838505436, i14, -1, "androidx.compose.material.ChipDefaults.chipColors (Chip.kt:404)");
        }
        C2766k0 c2766k0 = new C2766k0(jM279780compositeOverOWjLjI, j24, jM13120n3, jM279780compositeOverOWjLjI2, jM13120n, jM13120n4, null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return c2766k0;
    }

    /* renamed from: b */
    public final float m11232b() {
        return MinHeight;
    }
}
