package androidx.compose.material3;

import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.material3.internal.C2968s;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.layout.AbstractC3298c1;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import cu3.C20692c;
import ju3.C38171b;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import p396l2.C42753b;
import p396l2.C42759h;
import p396l2.C42765n;
import p437n2.C53612b;

/* compiled from: TextField.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u001b\u0010\u0002\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0002\u0010\u0003\u001aR\u0010\r\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u000bH\u0002ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000e\u001ar\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u001aH\u0002ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001d\u001a¡\u0001\u00100\u001a\u00020/*\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u00002\u0006\u0010 \u001a\u00020\u00002\u0006\u0010\"\u001a\u00020!2\b\u0010#\u001a\u0004\u0018\u00010!2\b\u0010$\u001a\u0004\u0018\u00010!2\b\u0010%\u001a\u0004\u0018\u00010!2\b\u0010&\u001a\u0004\u0018\u00010!2\b\u0010'\u001a\u0004\u0018\u00010!2\b\u0010(\u001a\u0004\u0018\u00010!2\u0006\u0010)\u001a\u00020!2\b\u0010*\u001a\u0004\u0018\u00010!2\u0006\u0010,\u001a\u00020+2\u0006\u0010-\u001a\u00020\u00002\u0006\u0010.\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0017H\u0002¢\u0006\u0004\b0\u00101\u001a\u0087\u0001\u00103\u001a\u00020/*\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u00002\u0006\u0010 \u001a\u00020\u00002\u0006\u00102\u001a\u00020!2\b\u0010$\u001a\u0004\u0018\u00010!2\b\u0010%\u001a\u0004\u0018\u00010!2\b\u0010&\u001a\u0004\u0018\u00010!2\b\u0010'\u001a\u0004\u0018\u00010!2\b\u0010(\u001a\u0004\u0018\u00010!2\u0006\u0010)\u001a\u00020!2\b\u0010*\u001a\u0004\u0018\u00010!2\u0006\u0010,\u001a\u00020+2\u0006\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b3\u00104\"\u001a\u0010:\u001a\u0002058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006;"}, m122960d2 = {"", UrlParamsAndKeys.originKey, "k", "(II)I", "leadingWidth", "trailingWidth", "prefixWidth", "suffixWidth", "textFieldWidth", "labelWidth", "placeholderWidth", "Ll2/b;", "constraints", "g", "(IIIIIIIJ)I", "textFieldHeight", "labelHeight", "leadingHeight", "trailingHeight", "prefixHeight", "suffixHeight", "placeholderHeight", "supportingHeight", "", "animationProgress", "density", "Landroidx/compose/foundation/layout/f1;", "paddingValues", PhoneLaunchActivity.TAG, "(IIIIIIIIFJFLandroidx/compose/foundation/layout/f1;)I", "Landroidx/compose/ui/layout/c1$a;", OTUXParamsKeys.OT_UX_WIDTH, "totalHeight", "Landroidx/compose/ui/layout/c1;", "textfieldPlaceable", "labelPlaceable", "placeholderPlaceable", "leadingPlaceable", "trailingPlaceable", "prefixPlaceable", "suffixPlaceable", "containerPlaceable", "supportingPlaceable", "", "singleLine", "labelEndPosition", "textPosition", "", "h", "(Landroidx/compose/ui/layout/c1$a;IILandroidx/compose/ui/layout/c1;Landroidx/compose/ui/layout/c1;Landroidx/compose/ui/layout/c1;Landroidx/compose/ui/layout/c1;Landroidx/compose/ui/layout/c1;Landroidx/compose/ui/layout/c1;Landroidx/compose/ui/layout/c1;Landroidx/compose/ui/layout/c1;Landroidx/compose/ui/layout/c1;ZIIFF)V", "textPlaceable", "i", "(Landroidx/compose/ui/layout/c1$a;IILandroidx/compose/ui/layout/c1;Landroidx/compose/ui/layout/c1;Landroidx/compose/ui/layout/c1;Landroidx/compose/ui/layout/c1;Landroidx/compose/ui/layout/c1;Landroidx/compose/ui/layout/c1;Landroidx/compose/ui/layout/c1;Landroidx/compose/ui/layout/c1;ZFLandroidx/compose/foundation/layout/f1;)V", "Ll2/h;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "F", "getTextFieldWithLabelVerticalPadding", "()F", "TextFieldWithLabelVerticalPadding", "material3_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.material3.q1 */
/* loaded from: classes.dex */
public final class C2992q1 {

    /* renamed from: a */
    public static final float f17387a = C42759h.m134762p(8);

    /* renamed from: f */
    public static final int m12015f(int i14, int i15, int i16, int i17, int i18, int i19, int i24, int i25, float f14, long j14, float f15, InterfaceC2006f1 interfaceC2006f1) {
        boolean z14 = i15 > 0;
        float fM134762p = C42759h.m134762p(interfaceC2006f1.getTop() + interfaceC2006f1.getBottom()) * f15;
        if (z14) {
            fM134762p = C53612b.m168073b(C42759h.m134762p(C2968s.m11882c() * 2) * f15, fM134762p, f14);
        }
        return Math.max(C42753b.m134728m(j14), Math.max(i16, Math.max(i17, C38171b.m114355d(fM134762p + C53612b.m168074c(0, i15, f14) + C20692c.m60636i(i14, i24, i18, i19, C53612b.m168074c(i15, 0, f14))))) + i25);
    }

    /* renamed from: g */
    public static final int m12016g(int i14, int i15, int i16, int i17, int i18, int i19, int i24, long j14) {
        int i25 = i16 + i17;
        return Math.max(i14 + Math.max(i18 + i25, Math.max(i24 + i25, i19)) + i15, C42753b.m134729n(j14));
    }

    /* renamed from: h */
    public static final void m12017h(AbstractC3298c1.a aVar, int i14, int i15, AbstractC3298c1 abstractC3298c1, AbstractC3298c1 abstractC3298c12, AbstractC3298c1 abstractC3298c13, AbstractC3298c1 abstractC3298c14, AbstractC3298c1 abstractC3298c15, AbstractC3298c1 abstractC3298c16, AbstractC3298c1 abstractC3298c17, AbstractC3298c1 abstractC3298c18, AbstractC3298c1 abstractC3298c19, boolean z14, int i16, int i17, float f14, float f15) {
        AbstractC3298c1.a.m14005k(aVar, abstractC3298c18, C42765n.INSTANCE.m134818a(), 0.0f, 2, null);
        int iM11884e = i15 - C2968s.m11884e(abstractC3298c19);
        if (abstractC3298c14 != null) {
            AbstractC3298c1.a.m14006m(aVar, abstractC3298c14, 0, InterfaceC3070c.INSTANCE.m12806i().mo12814a(abstractC3298c14.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), iM11884e), 0.0f, 4, null);
        }
        if (abstractC3298c12 != null) {
            AbstractC3298c1.a.m14006m(aVar, abstractC3298c12, C2968s.m11885f(abstractC3298c14), (z14 ? InterfaceC3070c.INSTANCE.m12806i().mo12814a(abstractC3298c12.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), iM11884e) : C38171b.m114355d(C2968s.m11882c() * f15)) - C38171b.m114355d((r1 - i16) * f14), 0.0f, 4, null);
        }
        if (abstractC3298c16 != null) {
            AbstractC3298c1.a.m14006m(aVar, abstractC3298c16, C2968s.m11885f(abstractC3298c14), i17, 0.0f, 4, null);
        }
        int iM11885f = C2968s.m11885f(abstractC3298c14) + C2968s.m11885f(abstractC3298c16);
        AbstractC3298c1.a.m14006m(aVar, abstractC3298c1, iM11885f, i17, 0.0f, 4, null);
        if (abstractC3298c13 != null) {
            AbstractC3298c1.a.m14006m(aVar, abstractC3298c13, iM11885f, i17, 0.0f, 4, null);
        }
        if (abstractC3298c17 != null) {
            AbstractC3298c1.a.m14006m(aVar, abstractC3298c17, (i14 - C2968s.m11885f(abstractC3298c15)) - abstractC3298c17.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), i17, 0.0f, 4, null);
        }
        if (abstractC3298c15 != null) {
            AbstractC3298c1.a.m14006m(aVar, abstractC3298c15, i14 - abstractC3298c15.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), InterfaceC3070c.INSTANCE.m12806i().mo12814a(abstractC3298c15.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), iM11884e), 0.0f, 4, null);
        }
        if (abstractC3298c19 != null) {
            AbstractC3298c1.a.m14006m(aVar, abstractC3298c19, 0, iM11884e, 0.0f, 4, null);
        }
    }

    /* renamed from: i */
    public static final void m12018i(AbstractC3298c1.a aVar, int i14, int i15, AbstractC3298c1 abstractC3298c1, AbstractC3298c1 abstractC3298c12, AbstractC3298c1 abstractC3298c13, AbstractC3298c1 abstractC3298c14, AbstractC3298c1 abstractC3298c15, AbstractC3298c1 abstractC3298c16, AbstractC3298c1 abstractC3298c17, AbstractC3298c1 abstractC3298c18, boolean z14, float f14, InterfaceC2006f1 interfaceC2006f1) {
        AbstractC3298c1.a.m14005k(aVar, abstractC3298c17, C42765n.INSTANCE.m134818a(), 0.0f, 2, null);
        int iM11884e = i15 - C2968s.m11884e(abstractC3298c18);
        int iM114355d = C38171b.m114355d(interfaceC2006f1.getTop() * f14);
        if (abstractC3298c13 != null) {
            AbstractC3298c1.a.m14006m(aVar, abstractC3298c13, 0, InterfaceC3070c.INSTANCE.m12806i().mo12814a(abstractC3298c13.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), iM11884e), 0.0f, 4, null);
        }
        if (abstractC3298c15 != null) {
            AbstractC3298c1.a.m14006m(aVar, abstractC3298c15, C2968s.m11885f(abstractC3298c13), m12019j(z14, iM11884e, iM114355d, abstractC3298c15), 0.0f, 4, null);
        }
        int iM11885f = C2968s.m11885f(abstractC3298c15) + C2968s.m11885f(abstractC3298c13);
        AbstractC3298c1.a.m14006m(aVar, abstractC3298c1, iM11885f, m12019j(z14, iM11884e, iM114355d, abstractC3298c1), 0.0f, 4, null);
        if (abstractC3298c12 != null) {
            AbstractC3298c1.a.m14006m(aVar, abstractC3298c12, iM11885f, m12019j(z14, iM11884e, iM114355d, abstractC3298c12), 0.0f, 4, null);
        }
        if (abstractC3298c16 != null) {
            AbstractC3298c1.a.m14006m(aVar, abstractC3298c16, (i14 - C2968s.m11885f(abstractC3298c14)) - abstractC3298c16.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), m12019j(z14, iM11884e, iM114355d, abstractC3298c16), 0.0f, 4, null);
        }
        if (abstractC3298c14 != null) {
            AbstractC3298c1.a.m14006m(aVar, abstractC3298c14, i14 - abstractC3298c14.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), InterfaceC3070c.INSTANCE.m12806i().mo12814a(abstractC3298c14.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), iM11884e), 0.0f, 4, null);
        }
        if (abstractC3298c18 != null) {
            AbstractC3298c1.a.m14006m(aVar, abstractC3298c18, 0, iM11884e, 0.0f, 4, null);
        }
    }

    /* renamed from: j */
    public static final int m12019j(boolean z14, int i14, int i15, AbstractC3298c1 abstractC3298c1) {
        return z14 ? InterfaceC3070c.INSTANCE.m12806i().mo12814a(abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), i14) : i15;
    }

    /* renamed from: k */
    public static final int m12020k(int i14, int i15) {
        return i14 == Integer.MAX_VALUE ? i14 : i14 - i15;
    }
}
