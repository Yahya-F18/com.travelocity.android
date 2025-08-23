package androidx.compose.material3;

import androidx.compose.foundation.layout.C1998d1;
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
import p394l0.C42560u;
import p396l2.C42753b;
import p396l2.C42759h;
import p396l2.C42765n;
import p396l2.C42773v;
import p396l2.C42774w;
import p396l2.EnumC42771t;
import p437n2.C53612b;

/* compiled from: OutlinedTextField.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u001b\u0010\u0002\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0002\u0010\u0003\u001aj\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001ar\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001d\u001a¡\u0001\u00100\u001a\u00020/*\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u00002\u0006\u0010 \u001a\u00020\u00002\b\u0010\"\u001a\u0004\u0018\u00010!2\b\u0010#\u001a\u0004\u0018\u00010!2\b\u0010$\u001a\u0004\u0018\u00010!2\b\u0010%\u001a\u0004\u0018\u00010!2\u0006\u0010&\u001a\u00020!2\b\u0010'\u001a\u0004\u0018\u00010!2\b\u0010(\u001a\u0004\u0018\u00010!2\u0006\u0010)\u001a\u00020!2\b\u0010*\u001a\u0004\u0018\u00010!2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010,\u001a\u00020+2\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010.\u001a\u00020-2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b0\u00101\"\u0014\u00105\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104\"\u001a\u0010;\u001a\u0002068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006<"}, m122960d2 = {"", UrlParamsAndKeys.originKey, "i", "(II)I", "leadingPlaceableWidth", "trailingPlaceableWidth", "prefixPlaceableWidth", "suffixPlaceableWidth", "textFieldPlaceableWidth", "labelPlaceableWidth", "placeholderPlaceableWidth", "", "animationProgress", "Ll2/b;", "constraints", "density", "Landroidx/compose/foundation/layout/f1;", "paddingValues", PhoneLaunchActivity.TAG, "(IIIIIIIFJFLandroidx/compose/foundation/layout/f1;)I", "leadingHeight", "trailingHeight", "prefixHeight", "suffixHeight", "textFieldHeight", "labelHeight", "placeholderHeight", "supportingHeight", "e", "(IIIIIIIIFJFLandroidx/compose/foundation/layout/f1;)I", "Landroidx/compose/ui/layout/c1$a;", "totalHeight", OTUXParamsKeys.OT_UX_WIDTH, "Landroidx/compose/ui/layout/c1;", "leadingPlaceable", "trailingPlaceable", "prefixPlaceable", "suffixPlaceable", "textFieldPlaceable", "labelPlaceable", "placeholderPlaceable", "containerPlaceable", "supportingPlaceable", "", "singleLine", "Ll2/t;", "layoutDirection", "", "g", "(Landroidx/compose/ui/layout/c1$a;IILandroidx/compose/ui/layout/c1;Landroidx/compose/ui/layout/c1;Landroidx/compose/ui/layout/c1;Landroidx/compose/ui/layout/c1;Landroidx/compose/ui/layout/c1;Landroidx/compose/ui/layout/c1;Landroidx/compose/ui/layout/c1;Landroidx/compose/ui/layout/c1;Landroidx/compose/ui/layout/c1;FZFLl2/t;Landroidx/compose/foundation/layout/f1;)V", "Ll2/h;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "F", "OutlinedTextFieldInnerPadding", "Ll2/v;", "b", "J", "getOutlinedTextFieldTopPadding", "()J", "OutlinedTextFieldTopPadding", "material3_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.material3.g0 */
/* loaded from: classes.dex */
public final class C2941g0 {

    /* renamed from: a */
    public static final float f16878a = C42759h.m134762p(4);

    /* renamed from: b */
    public static final long f16879b;

    static {
        long jM134101l = C42560u.f169607a.m134101l();
        C42774w.m134872b(jM134101l);
        f16879b = C42774w.m134879i(C42773v.m134864f(jM134101l), C42773v.m134866h(jM134101l) / 2);
    }

    /* renamed from: e */
    public static final int m11765e(int i14, int i15, int i16, int i17, int i18, int i19, int i24, int i25, float f14, long j14, float f15, InterfaceC2006f1 interfaceC2006f1) {
        int iM60636i = C20692c.m60636i(i18, i24, i16, i17, C53612b.m168074c(i19, 0, f14));
        float top = interfaceC2006f1.getTop() * f15;
        return Math.max(C42753b.m134728m(j14), Math.max(i14, Math.max(i15, C38171b.m114355d(C53612b.m168073b(top, Math.max(top, i19 / 2.0f), f14) + iM60636i + (interfaceC2006f1.getBottom() * f15)))) + i25);
    }

    /* renamed from: f */
    public static final int m11766f(int i14, int i15, int i16, int i17, int i18, int i19, int i24, float f14, long j14, float f15, InterfaceC2006f1 interfaceC2006f1) {
        int i25 = i16 + i17;
        int iMax = i14 + Math.max(i18 + i25, Math.max(i24 + i25, C53612b.m168074c(i19, 0, f14))) + i15;
        EnumC42771t enumC42771t = EnumC42771t.Ltr;
        return Math.max(iMax, Math.max(C38171b.m114355d((i19 + (C42759h.m134762p(interfaceC2006f1.mo7410b(enumC42771t) + interfaceC2006f1.mo7411c(enumC42771t)) * f15)) * f14), C42753b.m134729n(j14)));
    }

    /* renamed from: g */
    public static final void m11767g(AbstractC3298c1.a aVar, int i14, int i15, AbstractC3298c1 abstractC3298c1, AbstractC3298c1 abstractC3298c12, AbstractC3298c1 abstractC3298c13, AbstractC3298c1 abstractC3298c14, AbstractC3298c1 abstractC3298c15, AbstractC3298c1 abstractC3298c16, AbstractC3298c1 abstractC3298c17, AbstractC3298c1 abstractC3298c18, AbstractC3298c1 abstractC3298c19, float f14, boolean z14, float f15, EnumC42771t enumC42771t, InterfaceC2006f1 interfaceC2006f1) {
        AbstractC3298c1 abstractC3298c110;
        boolean z15;
        int i16;
        int i17;
        AbstractC3298c1.a.m14005k(aVar, abstractC3298c18, C42765n.INSTANCE.m134818a(), 0.0f, 2, null);
        int iM11884e = i14 - C2968s.m11884e(abstractC3298c19);
        int iM114355d = C38171b.m114355d(interfaceC2006f1.getTop() * f15);
        int iM114355d2 = C38171b.m114355d(C1998d1.m7346i(interfaceC2006f1, enumC42771t) * f15);
        float fM11880a = C2968s.m11880a() * f15;
        if (abstractC3298c1 != null) {
            AbstractC3298c1.a.m14006m(aVar, abstractC3298c1, 0, InterfaceC3070c.INSTANCE.m12806i().mo12814a(abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), iM11884e), 0.0f, 4, null);
        }
        if (abstractC3298c16 != null) {
            abstractC3298c110 = abstractC3298c16;
            AbstractC3298c1.a.m14006m(aVar, abstractC3298c110, C38171b.m114355d(abstractC3298c1 == null ? 0.0f : (C2968s.m11885f(abstractC3298c1) - fM11880a) * (1 - f14)) + iM114355d2, C53612b.m168074c(z14 ? InterfaceC3070c.INSTANCE.m12806i().mo12814a(abstractC3298c16.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), iM11884e) : iM114355d, -(abstractC3298c16.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String() / 2), f14), 0.0f, 4, null);
        } else {
            abstractC3298c110 = abstractC3298c16;
        }
        if (abstractC3298c13 != null) {
            i17 = iM114355d;
            i16 = iM11884e;
            z15 = z14;
            AbstractC3298c1.a.m14006m(aVar, abstractC3298c13, C2968s.m11885f(abstractC3298c1), m11768h(z14, iM11884e, iM114355d, abstractC3298c110, abstractC3298c13), 0.0f, 4, null);
        } else {
            z15 = z14;
            i16 = iM11884e;
            i17 = iM114355d;
        }
        int iM11885f = C2968s.m11885f(abstractC3298c1) + C2968s.m11885f(abstractC3298c13);
        AbstractC3298c1.a.m14006m(aVar, abstractC3298c15, iM11885f, m11768h(z15, i16, i17, abstractC3298c110, abstractC3298c15), 0.0f, 4, null);
        if (abstractC3298c17 != null) {
            AbstractC3298c1.a.m14006m(aVar, abstractC3298c17, iM11885f, m11768h(z15, i16, i17, abstractC3298c110, abstractC3298c17), 0.0f, 4, null);
        }
        if (abstractC3298c14 != null) {
            AbstractC3298c1.a.m14006m(aVar, abstractC3298c14, (i15 - C2968s.m11885f(abstractC3298c12)) - abstractC3298c14.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), m11768h(z15, i16, i17, abstractC3298c110, abstractC3298c14), 0.0f, 4, null);
        }
        if (abstractC3298c12 != null) {
            AbstractC3298c1.a.m14006m(aVar, abstractC3298c12, i15 - abstractC3298c12.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), InterfaceC3070c.INSTANCE.m12806i().mo12814a(abstractC3298c12.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), i16), 0.0f, 4, null);
        }
        if (abstractC3298c19 != null) {
            AbstractC3298c1.a.m14006m(aVar, abstractC3298c19, 0, i16, 0.0f, 4, null);
        }
    }

    /* renamed from: h */
    public static final int m11768h(boolean z14, int i14, int i15, AbstractC3298c1 abstractC3298c1, AbstractC3298c1 abstractC3298c12) {
        if (z14) {
            i15 = InterfaceC3070c.INSTANCE.m12806i().mo12814a(abstractC3298c12.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), i14);
        }
        return Math.max(i15, C2968s.m11884e(abstractC3298c1) / 2);
    }

    /* renamed from: i */
    public static final int m11769i(int i14, int i15) {
        return i14 == Integer.MAX_VALUE ? i14 : i14 - i15;
    }
}
