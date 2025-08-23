package com.p063eg.shareduicomponents.checkout.common.composable;

import android.content.Context;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3089q;
import androidx.compose.p019ui.layout.AbstractC3298c1;
import androidx.compose.p019ui.layout.C3303e0;
import androidx.compose.p019ui.layout.InterfaceC3318j0;
import androidx.compose.p019ui.layout.InterfaceC3324l0;
import androidx.compose.p019ui.layout.InterfaceC3327m0;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.google.android.libraries.places.api.model.PlaceTypes;
import com.p063eg.shareduicomponents.checkout.common.composable.C9058u;
import kotlin.C53512x1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;
import p275h1.AbstractC31158c;
import p396l2.C42753b;

/* compiled from: LoyaltyMarkWithTint.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0003\u001a7\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\t\u0010\n\u001a\u0013\u0010\u000b\u001a\u00020\u0002*\u00020\u0002H\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a\u000f\u0010\u000e\u001a\u00020\rH\u0001¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lh1/c;", PlaceTypes.PAINTER, "Landroidx/compose/ui/Modifier;", "modifier", "", "contentDescription", "Landroidx/compose/ui/graphics/Color;", "tint", "", "b", "(Lh1/c;Landroidx/compose/ui/Modifier;Ljava/lang/String;JLandroidx/compose/runtime/a;II)V", "e", "(Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;", "", "d", "(Landroidx/compose/runtime/a;I)F", "checkout_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: com.eg.shareduicomponents.checkout.common.composable.u */
/* loaded from: classes18.dex */
public final class C9058u {

    /* compiled from: LoyaltyMarkWithTint.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.eg.shareduicomponents.checkout.common.composable.u$a */
    public static final class a implements Function3<Modifier, InterfaceC3048a, Integer, Modifier> {

        /* renamed from: d */
        public static final a f44696d = new a();

        /* renamed from: i */
        public static final InterfaceC3324l0 m35780i(float f14, InterfaceC3327m0 layout, InterfaceC3318j0 measurable, C42753b c42753b) {
            Intrinsics.checkNotNullParameter(layout, "$this$layout");
            Intrinsics.checkNotNullParameter(measurable, "measurable");
            final AbstractC3298c1 abstractC3298c1Mo14089Y0 = measurable.mo14089Y0(c42753b.getValue());
            float f15 = abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String() * f14;
            float f16 = abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String() * f14;
            float f17 = 2;
            final int i14 = (int) ((f15 - abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String()) / f17);
            final int i15 = (int) ((f16 - abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String()) / f17);
            return InterfaceC3327m0.m14130T0(layout, (int) f15, (int) f16, null, new Function1() { // from class: com.eg.shareduicomponents.checkout.common.composable.t
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C9058u.a.m35781k(abstractC3298c1Mo14089Y0, i14, i15, (AbstractC3298c1.a) obj);
                }
            }, 4, null);
        }

        /* renamed from: k */
        public static final Unit m35781k(AbstractC3298c1 abstractC3298c1, int i14, int i15, AbstractC3298c1.a layout) {
            Intrinsics.checkNotNullParameter(layout, "$this$layout");
            AbstractC3298c1.a.m14006m(layout, abstractC3298c1, i14, i15, 0.0f, 4, null);
            return Unit.f159932a;
        }

        /* renamed from: h */
        public final Modifier m35782h(Modifier composed, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(composed, "$this$composed");
            interfaceC3048a.mo12271u(-1610487156);
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1610487156, i14, -1, "com.eg.shareduicomponents.checkout.common.composable.scaleProportionatelyWithFontScale.<anonymous> (LoyaltyMarkWithTint.kt:30)");
            }
            final float fM35776d = C9058u.m35776d(interfaceC3048a, 0);
            Modifier modifierM12869a = C3089q.m12869a(composed, fM35776d);
            interfaceC3048a.mo12271u(-610794611);
            boolean zMo12277w = interfaceC3048a.mo12277w(fM35776d);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12277w || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function3() { // from class: com.eg.shareduicomponents.checkout.common.composable.s
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return C9058u.a.m35780i(fM35776d, (InterfaceC3327m0) obj, (InterfaceC3318j0) obj2, (C42753b) obj3);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM14041a = C3303e0.m14041a(modifierM12869a, (Function3) objMo12199O);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return modifierM14041a;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier, InterfaceC3048a interfaceC3048a, Integer num) {
            return m35782h(modifier, interfaceC3048a, num.intValue());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:70:? A[RETURN, SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m35774b(@org.jetbrains.annotations.NotNull final p275h1.AbstractC31158c r14, androidx.compose.p019ui.Modifier r15, java.lang.String r16, long r17, androidx.compose.runtime.InterfaceC3048a r19, final int r20, final int r21) {
        /*
            Method dump skipped, instructions count: 231
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p063eg.shareduicomponents.checkout.common.composable.C9058u.m35774b(h1.c, androidx.compose.ui.Modifier, java.lang.String, long, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: c */
    public static final Unit m35775c(AbstractC31158c abstractC31158c, Modifier modifier, String str, long j14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m35774b(abstractC31158c, modifier, str, j14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: d */
    public static final float m35776d(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(344102182);
        if (C3049b.m12463J()) {
            C3049b.m12472S(344102182, i14, -1, "com.eg.shareduicomponents.checkout.common.composable.getSystemFontScale (LoyaltyMarkWithTint.kt:52)");
        }
        float fM123968f = 1.0f;
        try {
            fM123968f = C41123b.m123968f(((Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g())).getResources().getConfiguration().fontScale, 1.0f);
        } catch (Exception unused) {
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fM123968f;
    }

    @NotNull
    /* renamed from: e */
    public static final Modifier m35777e(@NotNull Modifier modifier) {
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        return C3093f.m12880c(modifier, null, a.f44696d, 1, null);
    }
}
