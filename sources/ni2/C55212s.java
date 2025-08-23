package ni2;

import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3080h;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import md3.AbstractC52073a;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;

/* compiled from: LodgingEnrichedMessage.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0013\u001a3\u0010\b\u001a\u00020\u00072\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\b\u0010\t\u001aK\u0010\u0010\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u001d\u0010\u0014\u001a\u00020\u0003*\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0013\u0010\u0016\u001a\u00020\u000e*\u00020\u0001H\u0002¢\u0006\u0004\b\u0016\u0010\u0017\u001a!\u0010\u0019\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00012\b\b\u0002\u0010\u0018\u001a\u00020\fH\u0003¢\u0006\u0004\b\u0019\u0010\u001a\u001a3\u0010\u001c\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00012\b\b\u0002\u0010\u001b\u001a\u00020\f2\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u000eH\u0003¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u001f\u0010\u001e\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0003¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u001d\u0010!\u001a\u00020\u00072\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0003¢\u0006\u0004\b!\u0010\"\u001a\u0017\u0010#\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0001H\u0003¢\u0006\u0004\b#\u0010$¨\u0006%"}, m122960d2 = {"", "Lni2/e;", "lodgingEnrichedMessageList", "Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/ui/c$b;", "iconAlignment", "", "m", "(Ljava/util/List;Landroidx/compose/ui/Modifier;Landroidx/compose/ui/c$b;Landroidx/compose/runtime/a;II)V", "data", "secondary", "Ll2/h;", "imageSpacingAfter", "", "showBulletedListContent", "o", "(Lni2/e;Landroidx/compose/ui/Modifier;Lni2/e;FLandroidx/compose/ui/c$b;ZLandroidx/compose/runtime/a;II)V", "", "contentDesc", "G", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;)Landroidx/compose/ui/Modifier;", "F", "(Lni2/e;)Z", "spacingAfter", "r", "(Lni2/e;FLandroidx/compose/runtime/a;II)V", "spacingAfterImage", "B", "(Lni2/e;FLandroidx/compose/ui/c$b;ZLandroidx/compose/runtime/a;II)V", "z", "(Lni2/e;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "subTextList", "w", "(Ljava/util/List;Landroidx/compose/runtime/a;I)V", "t", "(Lni2/e;Landroidx/compose/runtime/a;I)V", "common_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ni2.s */
/* loaded from: classes18.dex */
public final class C55212s {

    /* compiled from: LodgingEnrichedMessage.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ni2.s$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ float f218537d;

        public a(float f14) {
            this.f218537d = f14;
        }

        /* renamed from: a */
        public final void m171818a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(364344552, i14, -1, "com.eg.shareduicomponents.messages.MessageImage.<anonymous> (LodgingEnrichedMessage.kt:113)");
            }
            C2049t1.m7612a(C2043r1.m7557A(Modifier.INSTANCE, this.f218537d), interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m171818a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: LodgingEnrichedMessage.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ni2.s$b */
    public static final class b implements Function3<String, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ LodgingEnrichedMessageData f218538d;

        /* renamed from: e */
        public final /* synthetic */ float f218539e;

        public b(LodgingEnrichedMessageData lodgingEnrichedMessageData, float f14) {
            this.f218538d = lodgingEnrichedMessageData;
            this.f218539e = f14;
        }

        /* renamed from: a */
        public final void m171819a(String it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(369908515, i14, -1, "com.eg.shareduicomponents.messages.PrimaryTextWithImage.<anonymous> (LodgingEnrichedMessage.kt:186)");
            }
            C55212s.m171809r(this.f218538d, this.f218539e, interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(String str, InterfaceC3048a interfaceC3048a, Integer num) {
            m171819a(str, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final Unit m171784A(LodgingEnrichedMessageData lodgingEnrichedMessageData, Modifier modifier, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m171817z(lodgingEnrichedMessageData, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:97:? A[RETURN, SYNTHETIC] */
    /* renamed from: B */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m171785B(final ni2.LodgingEnrichedMessageData r33, float r34, androidx.compose.p019ui.InterfaceC3070c.b r35, final boolean r36, androidx.compose.runtime.InterfaceC3048a r37, final int r38, final int r39) {
        /*
            Method dump skipped, instructions count: 600
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ni2.C55212s.m171785B(ni2.e, float, androidx.compose.ui.c$b, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: C */
    public static final Unit m171786C(LodgingEnrichedMessageData lodgingEnrichedMessageData, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, lodgingEnrichedMessageData.getValue());
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final Unit m171787D(LodgingEnrichedMessageData lodgingEnrichedMessageData, float f14, InterfaceC3070c.b bVar, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m171785B(lodgingEnrichedMessageData, f14, bVar, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final boolean m171789F(LodgingEnrichedMessageData lodgingEnrichedMessageData) {
        Object iconData = lodgingEnrichedMessageData.getIconData();
        if (iconData == null && (iconData = lodgingEnrichedMessageData.getMarkData()) == null) {
            iconData = lodgingEnrichedMessageData.getBadge();
        }
        return iconData != null;
    }

    /* renamed from: G */
    public static final Modifier m171790G(Modifier modifier, String str) {
        return (str == null || StringsKt.m130339n0(str)) ? C77028m.m241498f(modifier, false, new Function1() { // from class: ni2.i
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C55212s.m171791H((InterfaceC77038w) obj);
            }
        }, 1, null) : FocusableKt.m6657c(modifier, false, null, 3, null);
    }

    /* renamed from: H */
    public static final Unit m171791H(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241675z(semantics);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0128 A[LOOP:0: B:67:0x0122->B:69:0x0128, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:80:? A[RETURN, SYNTHETIC] */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m171804m(final java.util.List<ni2.LodgingEnrichedMessageData> r14, androidx.compose.p019ui.Modifier r15, androidx.compose.p019ui.InterfaceC3070c.b r16, androidx.compose.runtime.InterfaceC3048a r17, final int r18, final int r19) {
        /*
            Method dump skipped, instructions count: 356
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ni2.C55212s.m171804m(java.util.List, androidx.compose.ui.Modifier, androidx.compose.ui.c$b, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: n */
    public static final Unit m171805n(List list, Modifier modifier, InterfaceC3070c.b bVar, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m171804m(list, modifier, bVar, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:146:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0125  */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m171806o(@org.jetbrains.annotations.NotNull final ni2.LodgingEnrichedMessageData r17, androidx.compose.p019ui.Modifier r18, ni2.LodgingEnrichedMessageData r19, float r20, androidx.compose.p019ui.InterfaceC3070c.b r21, boolean r22, androidx.compose.runtime.InterfaceC3048a r23, final int r24, final int r25) {
        /*
            Method dump skipped, instructions count: 661
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ni2.C55212s.m171806o(ni2.e, androidx.compose.ui.Modifier, ni2.e, float, androidx.compose.ui.c$b, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: p */
    public static final Unit m171807p(LodgingEnrichedMessageData lodgingEnrichedMessageData, Modifier modifier, LodgingEnrichedMessageData lodgingEnrichedMessageData2, float f14, InterfaceC3070c.b bVar, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m171806o(lodgingEnrichedMessageData, modifier, lodgingEnrichedMessageData2, f14, bVar, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m171808q(LodgingEnrichedMessageData lodgingEnrichedMessageData, Modifier modifier, LodgingEnrichedMessageData lodgingEnrichedMessageData2, float f14, InterfaceC3070c.b bVar, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m171806o(lodgingEnrichedMessageData, modifier, lodgingEnrichedMessageData2, f14, bVar, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0124  */
    /* renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m171809r(final ni2.LodgingEnrichedMessageData r10, final float r11, androidx.compose.runtime.InterfaceC3048a r12, final int r13, final int r14) {
        /*
            Method dump skipped, instructions count: 310
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ni2.C55212s.m171809r(ni2.e, float, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: s */
    public static final Unit m171810s(LodgingEnrichedMessageData lodgingEnrichedMessageData, float f14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m171809r(lodgingEnrichedMessageData, f14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final void m171811t(final LodgingEnrichedMessageData lodgingEnrichedMessageData, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-320088626);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(lodgingEnrichedMessageData) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-320088626, i15, -1, "com.eg.shareduicomponents.messages.MessageSecondaryText (LodgingEnrichedMessage.kt:261)");
            }
            String value = lodgingEnrichedMessageData.getValue();
            AbstractC52073a textStyle = lodgingEnrichedMessageData.getTextStyle();
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "secondary");
            interfaceC3048aMo12172C.mo12271u(1260189504);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(lodgingEnrichedMessageData);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: ni2.m
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C55212s.m171812u(lodgingEnrichedMessageData, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18465v0.m46468a(value, textStyle, FocusableKt.m6657c(C77028m.m241498f(modifierM15206a, false, (Function1) objMo12199O, 1, null), false, null, 3, null), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.f208120e << 3, 56);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ni2.n
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C55212s.m171813v(lodgingEnrichedMessageData, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: u */
    public static final Unit m171812u(LodgingEnrichedMessageData lodgingEnrichedMessageData, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, lodgingEnrichedMessageData.getValue());
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final Unit m171813v(LodgingEnrichedMessageData lodgingEnrichedMessageData, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m171811t(lodgingEnrichedMessageData, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final void m171814w(final List<LodgingEnrichedMessageData> list, InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1052638642);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i14 : i14;
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1052638642, i15, -1, "com.eg.shareduicomponents.messages.PrimaryMessageSubTexts (LodgingEnrichedMessage.kt:246)");
            }
            int i16 = 0;
            for (Object obj : list) {
                int i17 = i16 + 1;
                if (i16 < 0) {
                    C41063f.m123537x();
                }
                final LodgingEnrichedMessageData lodgingEnrichedMessageData = (LodgingEnrichedMessageData) obj;
                int i18 = i16;
                String value = lodgingEnrichedMessageData.getValue();
                AbstractC52073a textStyle = lodgingEnrichedMessageData.getTextStyle();
                Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "primary subtext " + i18);
                interfaceC3048aMo12172C.mo12271u(-1668534093);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(lodgingEnrichedMessageData);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: ni2.o
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return C55212s.m171815x(lodgingEnrichedMessageData, (InterfaceC77038w) obj2);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C18465v0.m46468a(value, textStyle, FocusableKt.m6657c(C77028m.m241498f(modifierM15206a, false, (Function1) objMo12199O, 1, null), false, null, 3, null), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.f208120e << 3, 56);
                i16 = i17;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ni2.p
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return C55212s.m171816y(list, i14, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* renamed from: x */
    public static final Unit m171815x(LodgingEnrichedMessageData lodgingEnrichedMessageData, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, lodgingEnrichedMessageData.getValue());
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final Unit m171816y(List list, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m171814w(list, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final void m171817z(final LodgingEnrichedMessageData lodgingEnrichedMessageData, final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1349308548);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(lodgingEnrichedMessageData) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1349308548, i15, -1, "com.eg.shareduicomponents.messages.PrimaryTextWithBulletedContent (LodgingEnrichedMessage.kt:225)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3070c.c cVarM12806i = InterfaceC3070c.INSTANCE.m12806i();
            C2008g c2008g = C2008g.f10113a;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7434o(c18518c.m48112A5(interfaceC3048aMo12172C, i16)), cVarM12806i, interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            BoxKt.m7200a(C1882e.m6778d(C3080h.m12843a(C2043r1.m7587v(C3519q2.m15206a(companion, "itemDot"), c18518c.m48388j4(interfaceC3048aMo12172C, i16)), C2329e.m8723g()), C18516a.f60310a.m47128P3(interfaceC3048aMo12172C, C18516a.f60311b), null, 2, null), interfaceC3048aMo12172C, 0);
            C18465v0.m46468a(lodgingEnrichedMessageData.getValue(), lodgingEnrichedMessageData.getTextStyle(), modifier, 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.f208120e << 3) | ((i15 << 3) & 896), 56);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ni2.r
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C55212s.m171784A(lodgingEnrichedMessageData, modifier, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
