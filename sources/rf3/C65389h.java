package rf3;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextPaint;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.C3157c;
import androidx.compose.p019ui.graphics.ColorKt;
import androidx.compose.p019ui.layout.AbstractC3298c1;
import androidx.compose.p019ui.layout.C3303e0;
import androidx.compose.p019ui.layout.InterfaceC3318j0;
import androidx.compose.p019ui.layout.InterfaceC3324l0;
import androidx.compose.p019ui.layout.InterfaceC3327m0;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import ca3.C7810a;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.components.core.C18376R;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.C53512x1;
import kotlin.InterfaceC53429e1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21056b;
import p165d1.C21062h;
import p165d1.C21067m;
import p165d1.C21068n;
import p226f1.InterfaceC26244f;
import p396l2.C42753b;
import p396l2.C42769r;
import p396l2.C42773v;
import p396l2.InterfaceC42755d;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import vb3.AbstractC77610d;
import vb3.EnumC77608b;
import vb3.EnumC77615i;

/* compiled from: EGDSTeamRangeIndicator.kt */
@Metadata(m122959d1 = {"\u0000Z\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aU\u0010\r\u001a\u00020\f2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\tH\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a5\u0010\u0016\u001a\u00020\f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00002\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u0014H\u0001¢\u0006\u0004\b\u0016\u0010\u0017\u001a-\u0010\u001a\u001a\u00020\u00142\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u001a\u0010\u001b\u001a=\u0010 \u001a\u0004\u0018\u00010\u00142\u0006\u0010\u001d\u001a\u00020\u001c2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00002\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00140\u00002\u0006\u0010\u001f\u001a\u00020\u0014H\u0000¢\u0006\u0004\b \u0010!\u001a'\u0010$\u001a\u00020\u00142\u0006\u0010\"\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\u0014H\u0002¢\u0006\u0004\b$\u0010%\u001a!\u0010*\u001a\u00020)2\u0006\u0010'\u001a\u00020&2\b\b\u0001\u0010(\u001a\u00020\u001cH\u0002¢\u0006\u0004\b*\u0010+¨\u0006,²\u0006\u000e\u0010\u0015\u001a\u00020\u00148\n@\nX\u008a\u008e\u0002²\u0006\u0014\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00140\u00008\n@\nX\u008a\u008e\u0002²\u0006\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00008\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"", "Lrf3/m;", "segments", "Lrf3/i;", "milestones", "Landroidx/compose/ui/Modifier;", "modifier", "", "contentDescription", "Ll2/h;", "thumbSize", "outlineThickness", "", "h", "(Ljava/util/List;Ljava/util/List;Landroidx/compose/ui/Modifier;Ljava/lang/String;FFLandroidx/compose/runtime/a;II)V", "Lrf3/k;", "pinPositions", "Ll2/d;", "density", "pinsPadding", "", "totalWidth", "s", "(Ljava/util/List;Ll2/d;FFLandroidx/compose/runtime/a;I)V", "availableWidth", "segment", "x", "(Ljava/util/List;FLrf3/m;)F", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "segmentPositions", "segmentGapPx", "w", "(ILjava/util/List;Ljava/util/List;F)Ljava/lang/Float;", TextNodeElement.JSON_PROPERTY_TEXT, OTUXParamsKeys.OT_UX_FONT_SIZE, "z", "(Ljava/lang/String;FF)F", "Landroid/content/Context;", "context", "colorResId", "Landroidx/compose/ui/graphics/Color;", "y", "(Landroid/content/Context;I)J", "lodging_travelocityRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: rf3.h */
/* loaded from: classes6.dex */
public final class C65389h {
    /* JADX WARN: Removed duplicated region for block: B:101:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x02af  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x030b  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0314  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x031b  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0349  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0359  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x03ae  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x03be  */
    /* JADX WARN: Removed duplicated region for block: B:169:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x011a  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m204566h(@org.jetbrains.annotations.NotNull final java.util.List<rf3.Segment> r33, @org.jetbrains.annotations.NotNull final java.util.List<rf3.Milestone> r34, androidx.compose.p019ui.Modifier r35, java.lang.String r36, float r37, float r38, androidx.compose.runtime.InterfaceC3048a r39, final int r40, final int r41) {
        /*
            Method dump skipped, instructions count: 975
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: rf3.C65389h.m204566h(java.util.List, java.util.List, androidx.compose.ui.Modifier, java.lang.String, float, float, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: i */
    public static final List<PinPosition> m204567i(InterfaceC53449i1<List<PinPosition>> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: j */
    public static final void m204568j(InterfaceC53449i1<List<PinPosition>> interfaceC53449i1, List<PinPosition> list) {
        interfaceC53449i1.setValue(list);
    }

    /* renamed from: k */
    public static final Unit m204569k(InterfaceC53429e1 interfaceC53429e1, C42769r c42769r) {
        m204572n(interfaceC53429e1, C42769r.m134846g(c42769r.getPackedValue()));
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m204570l(float f14, List list, List list2, InterfaceC53429e1 interfaceC53429e1, Context context, float f15, float f16, float f17, float f18, float f19, InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, float f24, long j14, InterfaceC42755d interfaceC42755d, float f25, InterfaceC26244f interfaceC26244f) {
        int i14;
        List list3 = list;
        float f26 = f17;
        InterfaceC26244f Canvas = interfaceC26244f;
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        float fM204571m = m204571m(interfaceC53429e1) - (Canvas.mo6765w1(f14) * (list3.size() - 1));
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = list3.iterator();
        float fMo6765w1 = 0.0f;
        while (true) {
            i14 = 2;
            if (!it.hasNext()) {
                break;
            }
            Segment segment = (Segment) it.next();
            float fM204582x = m204582x(list3, fM204571m, segment);
            float f27 = 2;
            float f28 = fM204571m;
            ArrayList arrayList3 = arrayList;
            float f29 = fMo6765w1;
            ArrayList arrayList4 = arrayList2;
            InterfaceC26244f.m77881P(Canvas, m204583y(context, segment.getRangeIndicatorTheme().getSegmentTheme()), C21062h.m61909a(fMo6765w1, (C21067m.m61966g(Canvas.mo77893d()) - f15) / f27), C21068n.m61976a(fM204582x, f16), C21056b.m61868a(Canvas.mo6765w1(f26), Canvas.mo6765w1(f26)), null, 0.0f, null, 0, 240, null);
            for (Pin pin : segment.m204593b()) {
                float fMo6765w12 = Canvas.mo6765w1(f18) / f27;
                float fMo6765w13 = fMo6765w12 + Canvas.mo6765w1(f19);
                float percentage = f29 + ((fM204582x * pin.getPercentage()) / 100);
                arrayList4.add(new PinPosition(pin.getLabel(), percentage));
                InterfaceC26244f.m77887a1(Canvas, m204583y(context, C18376R.color.range_indicator__dot__border_color), fMo6765w13, C21062h.m61909a(percentage, C21067m.m61966g(Canvas.mo77893d()) / f27), 0.0f, null, null, 0, Constants.SWIPE_MIN_DISTANCE, null);
                Canvas = interfaceC26244f;
                InterfaceC26244f.m77887a1(Canvas, m204583y(context, C18376R.color.range_indicator__dot__background_color), fMo6765w12, C21062h.m61909a(percentage, C21067m.m61966g(interfaceC26244f.mo77893d()) / f27), 0.0f, null, null, 0, Constants.SWIPE_MIN_DISTANCE, null);
            }
            arrayList3.add(Float.valueOf(f29 + fM204582x));
            fMo6765w1 = f29 + fM204582x + Canvas.mo6765w1(f14);
            fM204571m = f28;
            arrayList = arrayList3;
            arrayList2 = arrayList4;
            list3 = list;
            f26 = f17;
        }
        m204574p(interfaceC53449i1, arrayList);
        m204568j(interfaceC53449i12, arrayList2);
        int i15 = 0;
        for (Object obj : list2) {
            int i16 = i15 + 1;
            if (i15 < 0) {
                C41063f.m123537x();
            }
            Milestone milestone = (Milestone) obj;
            Float fM204581w = m204581w(i15, list2, m204573o(interfaceC53449i1), f24);
            if (fM204581w != null) {
                float f34 = i14;
                float fFloatValue = fM204581w.floatValue() - (m204584z(milestone.getLabel(), C42773v.m134866h(j14), interfaceC42755d.getDensity()) / f34);
                float fM61966g = (C21067m.m61966g(Canvas.mo77893d()) / f34) + Canvas.mo6758X0(j14) + Canvas.mo6765w1(f25);
                Canvas canvasM13233d = C3157c.m13233d(Canvas.getDrawContext().mo77857b());
                String label = milestone.getLabel();
                Paint paint = new Paint();
                paint.setTextSize(Canvas.mo6758X0(j14));
                paint.setColor(context.getColor(C18376R.color.text_standard));
                Unit unit = Unit.f159932a;
                canvasM13233d.drawText(label, fFloatValue, fM61966g, paint);
            }
            i15 = i16;
            i14 = 2;
        }
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final float m204571m(InterfaceC53429e1 interfaceC53429e1) {
        return interfaceC53429e1.mo12771a();
    }

    /* renamed from: n */
    public static final void m204572n(InterfaceC53429e1 interfaceC53429e1, float f14) {
        interfaceC53429e1.mo12772k(f14);
    }

    /* renamed from: o */
    public static final List<Float> m204573o(InterfaceC53449i1<List<Float>> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: p */
    public static final void m204574p(InterfaceC53449i1<List<Float>> interfaceC53449i1, List<Float> list) {
        interfaceC53449i1.setValue(list);
    }

    /* renamed from: q */
    public static final Unit m204575q(List list, List list2, Modifier modifier, String str, float f14, float f15, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m204566h(list, list2, modifier, str, f14, f15, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m204576r(String str, InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241666u0(clearAndSetSemantics, "EGDSTeamRangeIndicator");
        if (str != null) {
            C77035t.m241632d0(clearAndSetSemantics, str);
        }
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final void m204577s(@NotNull final List<PinPosition> pinPositions, @NotNull final InterfaceC42755d density, final float f14, final float f15, InterfaceC3048a interfaceC3048a, final int i14) {
        Intrinsics.checkNotNullParameter(pinPositions, "pinPositions");
        Intrinsics.checkNotNullParameter(density, "density");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1497135012);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(pinPositions) ? 4 : 2) | i14 : i14;
        int i16 = 32;
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(density) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12277w(f14) ? 256 : 128;
        }
        int i17 = 2048;
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12277w(f15) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1497135012, i15, -1, "com.expediagroup.egds.patterns.lodging.composables.rangeIndicator.RangeIndicatorPinBadge (EGDSTeamRangeIndicator.kt:182)");
            }
            for (PinPosition pinPosition : pinPositions) {
                String label = pinPosition.getLabel();
                final float positionPx = pinPosition.getPositionPx();
                AbstractC77610d.Standard standard = new AbstractC77610d.Standard(EnumC77615i.f316545f, EnumC77608b.f316457k);
                Modifier modifierM7352o = C1998d1.m7352o(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48158G3(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null);
                interfaceC3048aMo12172C.mo12271u(306236141);
                boolean zMo12277w = ((i15 & 112) == i16) | ((i15 & 896) == 256) | interfaceC3048aMo12172C.mo12277w(positionPx) | ((i15 & 7168) == i17);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12277w || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function3() { // from class: rf3.e
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return C65389h.m204578t(density, f14, positionPx, f15, (InterfaceC3327m0) obj, (InterfaceC3318j0) obj2, (C42753b) obj3);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C7810a.m32195a(standard, C3303e0.m14041a(modifierM7352o, (Function3) objMo12199O), label, null, null, interfaceC3048aMo12172C, AbstractC77610d.Standard.f316509e, 24);
                i17 = i17;
                i15 = i15;
                i16 = 32;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: rf3.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C65389h.m204580v(pinPositions, density, f14, f15, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: t */
    public static final InterfaceC3324l0 m204578t(InterfaceC42755d interfaceC42755d, float f14, final float f15, final float f16, InterfaceC3327m0 layout, InterfaceC3318j0 measurable, C42753b c42753b) {
        Intrinsics.checkNotNullParameter(layout, "$this$layout");
        Intrinsics.checkNotNullParameter(measurable, "measurable");
        final AbstractC3298c1 abstractC3298c1Mo14089Y0 = measurable.mo14089Y0(c42753b.getValue());
        interfaceC42755d.getDensity();
        final int i14 = -((int) (abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String() + layout.mo6765w1(f14)));
        return InterfaceC3327m0.m14130T0(layout, abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), null, new Function1() { // from class: rf3.g
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C65389h.m204579u(abstractC3298c1Mo14089Y0, f15, f16, i14, (AbstractC3298c1.a) obj);
            }
        }, 4, null);
    }

    /* renamed from: u */
    public static final Unit m204579u(AbstractC3298c1 abstractC3298c1, float f14, float f15, int i14, AbstractC3298c1.a layout) {
        Intrinsics.checkNotNullParameter(layout, "$this$layout");
        int i15 = (int) (f14 - (abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String() / 2));
        if (abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String() + i15 > f15) {
            i15 = ((int) f15) - abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String();
        }
        if (i15 < 0) {
            i15 = 0;
        }
        AbstractC3298c1.a.m14004i(layout, abstractC3298c1, i15, i14, 0.0f, 4, null);
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final Unit m204580v(List list, InterfaceC42755d interfaceC42755d, float f14, float f15, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m204577s(list, interfaceC42755d, f14, f15, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final Float m204581w(int i14, @NotNull List<Milestone> milestones, @NotNull List<Float> segmentPositions, float f14) {
        Intrinsics.checkNotNullParameter(milestones, "milestones");
        Intrinsics.checkNotNullParameter(segmentPositions, "segmentPositions");
        if (i14 == 0 || i14 == C41063f.m123529p(milestones)) {
            Float f15 = (Float) CollectionsKt.m123365x0(segmentPositions, i14);
            if (f15 != null) {
                return Float.valueOf(f15.floatValue() + (f14 / 2));
            }
            return null;
        }
        Float f16 = (Float) CollectionsKt.m123365x0(segmentPositions, i14);
        if (f16 != null) {
            return Float.valueOf(f16.floatValue() + (f14 / 2));
        }
        return null;
    }

    /* renamed from: x */
    public static final float m204582x(@NotNull List<Segment> segments, float f14, @NotNull Segment segment) {
        Intrinsics.checkNotNullParameter(segments, "segments");
        Intrinsics.checkNotNullParameter(segment, "segment");
        List<Segment> list = segments;
        int i14 = 0;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (((Segment) it.next()).getEmphasis() && (i14 = i14 + 1) < 0) {
                    C41063f.m123536w();
                }
            }
        }
        int size = segments.size();
        if (segment.getEmphasis()) {
            f14 *= 2.0f;
        }
        return f14 / (size + i14);
    }

    /* renamed from: y */
    public static final long m204583y(Context context, int i14) {
        return ColorKt.Color(context.getColor(i14));
    }

    /* renamed from: z */
    public static final float m204584z(String str, float f14, float f15) {
        TextPaint textPaint = new TextPaint();
        textPaint.setTextSize(f14 * f15);
        return textPaint.measureText(str);
    }
}
