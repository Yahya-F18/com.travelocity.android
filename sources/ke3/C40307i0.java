package ke3;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Paint;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.C1962k;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2066z0;
import androidx.compose.foundation.shape.C2327c;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.material.C2711a4;
import androidx.compose.material.C2774l3;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3082j;
import androidx.compose.p019ui.graphics.AbstractC3179h1;
import androidx.compose.p019ui.graphics.C3183i1;
import androidx.compose.p019ui.graphics.C3186j0;
import androidx.compose.p019ui.graphics.C3189k;
import androidx.compose.p019ui.graphics.C3213q;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.graphics.ColorKt;
import androidx.compose.p019ui.graphics.InterfaceC3162d0;
import androidx.compose.p019ui.graphics.InterfaceC3187j1;
import androidx.compose.p019ui.graphics.InterfaceC3195l1;
import androidx.compose.p019ui.graphics.Shadow;
import androidx.compose.p019ui.layout.AbstractC3298c1;
import androidx.compose.p019ui.layout.InterfaceC3318j0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3324l0;
import androidx.compose.p019ui.layout.InterfaceC3327m0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cb3.C7835a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.maps.C18502R;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import db3.C21585p;
import db3.EGDSColorTheme;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C72522f;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import le3.AbstractC43729c;
import le3.C43730d;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p165d1.C21062h;
import p165d1.C21067m;
import p226f1.C26248j;
import p226f1.InterfaceC26244f;
import p226f1.Stroke;
import p275h1.AbstractC31158c;
import p396l2.C42753b;
import p396l2.C42754c;
import p396l2.C42759h;
import p396l2.EnumC42771t;
import p396l2.InterfaceC42755d;
import p607t1.C71326e;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p724x1.TextStyle;

/* compiled from: EGDSTeamMapPinEvolution.kt */
@Metadata(m122959d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u001au\u0010\u0010\u001a\u00020\u000e2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u000e0\rH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001aq\u0010\u0012\u001a\u00020\u000e2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\n2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u000e0\rH\u0003¢\u0006\u0004\b\u0012\u0010\u0011\u001aG\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\n2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u000e0\rH\u0003¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u001f\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u0015H\u0003¢\u0006\u0004\b\u0017\u0010\u0018\u001a/\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u001f\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u001dH\u0003¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u001f\u0010 \u001a\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0005H\u0003¢\u0006\u0004\b \u0010!\u001a'\u0010\"\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\"\u0010#\u001a7\u0010&\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020\n2\u0006\u0010%\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u0007H\u0003¢\u0006\u0004\b&\u0010'\u001a/\u0010)\u001a\u00020\u000e2\u0006\u0010(\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u0007H\u0003¢\u0006\u0004\b)\u0010*\u001a'\u0010+\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b+\u0010,\u001a+\u00101\u001a\u00020\u000e2\b\b\u0001\u0010.\u001a\u00020-2\u0006\u00100\u001a\u00020/2\b\b\u0002\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b1\u00102\u001a\u0017\u00103\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0007H\u0003¢\u0006\u0004\b3\u00104\u001a\u001f\u00106\u001a\u00020\u0000*\u00020\u00002\n\b\u0002\u00105\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b6\u00107\"\u0014\u0010;\u001a\u0002088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:\"\u0014\u0010?\u001a\u00020<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>\"\u0018\u0010B\u001a\u00020\u0015*\u00020\u00058CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b@\u0010A\"\u0014\u0010E\u001a\u00020\u00158CX\u0082\u0004¢\u0006\u0006\u001a\u0004\bC\u0010D¨\u0006F"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "", "pinText", "pinSubText", "Lle3/c;", "pinType", "", "selected", "saved", "", "contentDescription", "onClickLabel", "Lkotlin/Function1;", "", "onClick", "B", "(Landroidx/compose/ui/Modifier;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Lle3/c;ZZLjava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "D", "J", "(Landroidx/compose/ui/Modifier;Lle3/c;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Ll2/h;", "ringRadius", "N", "(Landroidx/compose/ui/Modifier;FLandroidx/compose/runtime/a;I)V", TextNodeElement.JSON_PROPERTY_TEXT, "T", "(Lle3/c;Ljava/lang/String;ZZLandroidx/compose/runtime/a;I)V", "isSelected", "Lle3/c$a;", "Q", "(ZLle3/c$a;Landroidx/compose/runtime/a;I)V", "c0", "(Landroidx/compose/ui/Modifier;Lle3/c;Landroidx/compose/runtime/a;I)V", "W", "(Ljava/lang/String;ZLle3/c;Landroidx/compose/runtime/a;I)V", PillElement.JSON_PROPERTY_LABEL, "subLabel", "k0", "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/Modifier;Lle3/c;ZLandroidx/compose/runtime/a;I)V", "isLabel", "i0", "(ZLjava/lang/String;Lle3/c;ZLandroidx/compose/runtime/a;I)V", "e0", "(ZLle3/c;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "", IconElement.JSON_PROPERTY_ICON, "Landroidx/compose/ui/graphics/Color;", OTUXParamsKeys.OT_UX_ICON_COLOR, "Z", "(IJLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "o0", "(ZLandroidx/compose/runtime/a;I)Ljava/lang/String;", "cornersRadius", "r0", "(Landroidx/compose/ui/Modifier;Ll2/h;)Landroidx/compose/ui/Modifier;", "Landroidx/compose/foundation/shape/c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/compose/foundation/shape/c;", "mapPinTailShape", "Landroidx/compose/ui/graphics/d2;", "b", "Landroidx/compose/ui/graphics/d2;", "mapPinShadow", "q0", "(Lle3/c;Landroidx/compose/runtime/a;I)F", "labelOffset", "p0", "(Landroidx/compose/runtime/a;I)F", "defaultRingDiameter", "maps_travelocityRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ke3.i0 */
/* loaded from: classes8.dex */
public final class C40307i0 {

    /* renamed from: a */
    @NotNull
    public static final C2327c f156776a = new C2327c(new Function3() { // from class: ke3.s
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return C40307i0.m121102u0((InterfaceC3195l1) obj, (C21067m) obj2, (EnumC42771t) obj3);
        }
    });

    /* renamed from: b */
    @NotNull
    public static final Shadow f156777b = new Shadow(ColorKt.Color(856690704), C21062h.m61909a(0.0f, 2.0f), 4.0f, null);

    /* compiled from: EGDSTeamMapPinEvolution.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ke3.i0$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC43729c f156778d;

        /* renamed from: e */
        public final /* synthetic */ boolean f156779e;

        /* renamed from: f */
        public final /* synthetic */ String f156780f;

        public a(AbstractC43729c abstractC43729c, boolean z14, String str) {
            this.f156778d = abstractC43729c;
            this.f156779e = z14;
            this.f156780f = str;
        }

        /* renamed from: a */
        public final void m121108a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(266759738, i14, -1, "com.expediagroup.egds.components.maps.composables.PinIconWithSaved.<anonymous>.<anonymous> (EGDSTeamMapPinEvolution.kt:309)");
            }
            AbstractC43729c abstractC43729c = this.f156778d;
            if (abstractC43729c instanceof AbstractC43729c.a) {
                interfaceC3048a.mo12271u(1609010841);
                C40307i0.m121051Q(this.f156779e, (AbstractC43729c.a) this.f156778d, interfaceC3048a, 0);
                interfaceC3048a.mo12262r();
            } else if (abstractC43729c instanceof AbstractC43729c.p) {
                interfaceC3048a.mo12271u(1609013152);
                C40307i0.m121057W(this.f156780f, this.f156779e, this.f156778d, interfaceC3048a, 0);
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(1609014979);
                interfaceC3048a.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m121108a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:152:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0123  */
    /* renamed from: B */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m121036B(androidx.compose.p019ui.Modifier r20, java.lang.CharSequence r21, java.lang.CharSequence r22, @org.jetbrains.annotations.NotNull final le3.AbstractC43729c r23, boolean r24, boolean r25, java.lang.String r26, java.lang.String r27, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r28, androidx.compose.runtime.InterfaceC3048a r29, final int r30, final int r31) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 521
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ke3.C40307i0.m121036B(androidx.compose.ui.Modifier, java.lang.CharSequence, java.lang.CharSequence, le3.c, boolean, boolean, java.lang.String, java.lang.String, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: C */
    public static final Unit m121037C(Modifier modifier, CharSequence charSequence, CharSequence charSequence2, AbstractC43729c abstractC43729c, boolean z14, boolean z15, String str, String str2, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m121036B(modifier, charSequence, charSequence2, abstractC43729c, z14, z15, str, str2, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x02b9  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x02f8  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0319  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0363  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x03e9  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x03fd  */
    /* JADX WARN: Removed duplicated region for block: B:201:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x011a  */
    /* renamed from: D */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m121038D(androidx.compose.p019ui.Modifier r31, java.lang.CharSequence r32, java.lang.CharSequence r33, final le3.AbstractC43729c r34, boolean r35, boolean r36, java.lang.String r37, final java.lang.String r38, final kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r39, androidx.compose.runtime.InterfaceC3048a r40, final int r41, final int r42) {
        /*
            Method dump skipped, instructions count: 1032
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ke3.C40307i0.m121038D(androidx.compose.ui.Modifier, java.lang.CharSequence, java.lang.CharSequence, le3.c, boolean, boolean, java.lang.String, java.lang.String, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: E */
    public static final InterfaceC3324l0 m121039E(final float f14, final InterfaceC3327m0 layout, InterfaceC3318j0 measurable, C42753b c42753b) {
        Intrinsics.checkNotNullParameter(layout, "$this$layout");
        Intrinsics.checkNotNullParameter(measurable, "measurable");
        final AbstractC3298c1 abstractC3298c1Mo14089Y0 = measurable.mo14089Y0(C42754c.m134754p(c42753b.getValue(), layout.mo6757S0(C42759h.m134762p(-f14)), 0, 2, null));
        return InterfaceC3327m0.m14130T0(layout, abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String() + layout.mo6757S0(f14), abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), null, new Function1() { // from class: ke3.h0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C40307i0.m121040F(abstractC3298c1Mo14089Y0, layout, f14, (AbstractC3298c1.a) obj);
            }
        }, 4, null);
    }

    /* renamed from: F */
    public static final Unit m121040F(AbstractC3298c1 abstractC3298c1, InterfaceC3327m0 interfaceC3327m0, float f14, AbstractC3298c1.a layout) {
        Intrinsics.checkNotNullParameter(layout, "$this$layout");
        AbstractC3298c1.a.m14004i(layout, abstractC3298c1, interfaceC3327m0.mo6757S0(f14), 0, 0.0f, 4, null);
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final Unit m121041G(Modifier modifier, CharSequence charSequence, CharSequence charSequence2, AbstractC43729c abstractC43729c, boolean z14, boolean z15, String str, String str2, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m121038D(modifier, charSequence, charSequence2, abstractC43729c, z14, z15, str, str2, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final Unit m121042H(String str, boolean z14, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, str);
        C77035t.m241656p0(semantics, z14);
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final Unit m121043I(Function1 function1, boolean z14) {
        function1.invoke(Boolean.valueOf(!z14));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:96:? A[RETURN, SYNTHETIC] */
    /* renamed from: J */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m121044J(final androidx.compose.p019ui.Modifier r26, final le3.AbstractC43729c r27, java.lang.String r28, final java.lang.String r29, final kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r30, androidx.compose.runtime.InterfaceC3048a r31, final int r32, final int r33) {
        /*
            Method dump skipped, instructions count: 482
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ke3.C40307i0.m121044J(androidx.compose.ui.Modifier, le3.c, java.lang.String, java.lang.String, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: K */
    public static final Unit m121045K(long j14, long j15, float f14, String str, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C43730d c43730d = C43730d.f175110a;
        c43730d.m137306c(semantics, j14);
        c43730d.m137304a(semantics, j15);
        c43730d.m137305b(semantics, f14);
        C77035t.m241632d0(semantics, str);
        return Unit.f159932a;
    }

    /* renamed from: L */
    public static final Unit m121046L(Function1 function1) {
        function1.invoke(Boolean.FALSE);
        return Unit.f159932a;
    }

    /* renamed from: M */
    public static final Unit m121047M(Modifier modifier, AbstractC43729c abstractC43729c, String str, String str2, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m121044J(modifier, abstractC43729c, str, str2, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: N */
    public static final void m121048N(final Modifier modifier, final float f14, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1463999850);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12277w(f14) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1463999850, i15, -1, "com.expediagroup.egds.components.maps.composables.ObfuscatedArea (EGDSTeamMapPinEvolution.kt:248)");
            }
            final long inverseSurface = ((EGDSColorTheme) interfaceC3048aMo12172C.mo12231e(C21585p.m63423d())).getInverseSurface();
            final long jM13120n = Color.m13120n(inverseSurface, 0.2f, 0.0f, 0.0f, 0.0f, 14, null);
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            RoundedCornerShape roundedCornerShapeM8720d = C2329e.m8720d(c18518c.m48205M2(interfaceC3048aMo12172C, i16));
            interfaceC3048aMo12172C.mo12271u(-1002609944);
            float fM121092p0 = C42759h.m134764r(f14, C42759h.INSTANCE.m134772c()) ? m121092p0(interfaceC3048aMo12172C, 0) : C42759h.m134762p(2 * f14);
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM7348k = C1998d1.m7348k(C1882e.m6777c(BorderKt.m6643e(C2043r1.m7587v(modifier, fM121092p0), C1962k.m7183a(c18518c.m48221O2(interfaceC3048aMo12172C, i16), inverseSurface), roundedCornerShapeM8720d), jM13120n, roundedCornerShapeM8720d), c18518c.m48128C5(interfaceC3048aMo12172C, i16));
            interfaceC3048aMo12172C.mo12271u(-1002593839);
            boolean zMo12286z = interfaceC3048aMo12172C.mo12286z(inverseSurface) | interfaceC3048aMo12172C.mo12286z(jM13120n);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12286z || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: ke3.k
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C40307i0.m121049O(inverseSurface, jM13120n, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            BoxKt.m7200a(C77028m.m241498f(modifierM7348k, false, (Function1) objMo12199O, 1, null), interfaceC3048aMo12172C, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ke3.l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C40307i0.m121050P(modifier, f14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: O */
    public static final Unit m121049O(long j14, long j15, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C43730d c43730d = C43730d.f175110a;
        c43730d.m137310g(semantics, j14);
        c43730d.m137309f(semantics, j15);
        return Unit.f159932a;
    }

    /* renamed from: P */
    public static final Unit m121050P(Modifier modifier, float f14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m121048N(modifier, f14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: Q */
    public static final void m121051Q(final boolean z14, final AbstractC43729c.a aVar, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        long jMo137296c;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1195537102);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12274v(z14) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(aVar) : interfaceC3048aMo12172C.mo12203Q(aVar) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1195537102, i15, -1, "com.expediagroup.egds.components.maps.composables.PinIcon (EGDSTeamMapPinEvolution.kt:334)");
            }
            if (z14) {
                interfaceC3048aMo12172C.mo12271u(1131619793);
                jMo137296c = aVar.mo137295a(interfaceC3048aMo12172C, (i15 >> 3) & 14);
            } else {
                interfaceC3048aMo12172C.mo12271u(1131620777);
                jMo137296c = aVar.mo137296c(interfaceC3048aMo12172C, (i15 >> 3) & 14);
            }
            interfaceC3048aMo12172C.mo12262r();
            final long j14 = jMo137296c;
            AbstractC31158c abstractC31158cM223049c = C71326e.m223049c(aVar.getIcon(), interfaceC3048aMo12172C, 0);
            C3186j0 c3186j0M13415c = C3186j0.Companion.m13415c(C3186j0.INSTANCE, j14, 0, 2, null);
            Modifier modifierM7580o = C2043r1.m7580o(C3519q2.m15206a(Modifier.INSTANCE, "mapPinIcon"), C18518c.f60317a.m48362g2(interfaceC3048aMo12172C, C18518c.f60318b));
            interfaceC3048aMo12172C.mo12271u(1131630492);
            boolean zMo12286z = interfaceC3048aMo12172C.mo12286z(j14);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12286z || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: ke3.u
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C40307i0.m121052R(j14, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            ImageKt.m6659a(abstractC31158cM223049c, null, C77028m.m241498f(modifierM7580o, false, (Function1) objMo12199O, 1, null), null, null, 0.0f, c3186j0M13415c, interfaceC3048aMo12172C, 48, 56);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ke3.v
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C40307i0.m121053S(z14, aVar, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: R */
    public static final Unit m121052R(long j14, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C43730d.f175110a.m137307d(semantics, j14);
        return Unit.f159932a;
    }

    /* renamed from: S */
    public static final Unit m121053S(boolean z14, AbstractC43729c.a aVar, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m121051Q(z14, aVar, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: T */
    public static final void m121054T(final AbstractC43729c abstractC43729c, final String str, final boolean z14, final boolean z15, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        long jMo137280f;
        long jMo137287m;
        float fMo137288n;
        int i16;
        float fM134762p;
        final long j14;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(411912440);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(abstractC43729c) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z15) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(411912440, i15, -1, "com.expediagroup.egds.components.maps.composables.PinIconWithSaved (EGDSTeamMapPinEvolution.kt:279)");
            }
            if (z15) {
                interfaceC3048aMo12172C.mo12271u(1010293752);
                jMo137280f = abstractC43729c.mo137291q(interfaceC3048aMo12172C, i15 & 14);
            } else {
                interfaceC3048aMo12172C.mo12271u(1010294928);
                jMo137280f = abstractC43729c.mo137280f(interfaceC3048aMo12172C, i15 & 14);
            }
            interfaceC3048aMo12172C.mo12262r();
            if (z15) {
                interfaceC3048aMo12172C.mo12271u(1010296858);
                jMo137287m = abstractC43729c.mo137293s(interfaceC3048aMo12172C, i15 & 14);
            } else {
                interfaceC3048aMo12172C.mo12271u(1010298098);
                jMo137287m = abstractC43729c.mo137287m(interfaceC3048aMo12172C, i15 & 14);
            }
            interfaceC3048aMo12172C.mo12262r();
            if (z15) {
                interfaceC3048aMo12172C.mo12271u(1010300090);
                fMo137288n = abstractC43729c.mo137294t(interfaceC3048aMo12172C, i15 & 14);
            } else {
                interfaceC3048aMo12172C.mo12271u(1010301330);
                fMo137288n = abstractC43729c.mo137288n(interfaceC3048aMo12172C, i15 & 14);
            }
            interfaceC3048aMo12172C.mo12262r();
            int i17 = (!z14 || abstractC43729c.mo137289o()) ? 0 : 2;
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7352o = C1998d1.m7352o(companion, 0.0f, 0.0f, C42759h.m134762p(i17), 0.0f, 11, null);
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2024l c2024l = C2024l.f10204a;
            C18518c c18518c = C18518c.f60317a;
            int i18 = C18518c.f60318b;
            RoundedCornerShape roundedCornerShapeM8720d = C2329e.m8720d(c18518c.m48205M2(interfaceC3048aMo12172C, i18));
            BorderStroke borderStrokeM7183a = C1962k.m7183a(fMo137288n, jMo137287m);
            interfaceC3048aMo12172C.mo12271u(909226880);
            if (abstractC43729c.getHasTail()) {
                fM134762p = c18518c.m48300Y2(interfaceC3048aMo12172C, i18);
                i16 = i15;
            } else {
                i16 = i15;
                fM134762p = C42759h.m134762p(0);
            }
            float f14 = fM134762p;
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7352o(companion, 0.0f, 0.0f, 0.0f, f14, 7, null), "mapPinBackground");
            interfaceC3048aMo12172C.mo12271u(909231740);
            boolean zMo12286z = interfaceC3048aMo12172C.mo12286z(jMo137280f) | interfaceC3048aMo12172C.mo12286z(jMo137287m) | interfaceC3048aMo12172C.mo12277w(fMo137288n);
            final float f15 = fMo137288n;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12286z || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                j14 = jMo137280f;
                final long j15 = jMo137287m;
                objMo12199O = new Function1() { // from class: ke3.i
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C40307i0.m121055U(j14, j15, f15, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            } else {
                j14 = jMo137280f;
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241498f = C77028m.m241498f(modifierM15206a, false, (Function1) objMo12199O, 1, null);
            int i19 = i16 & 14;
            C2774l3.m10993a(m121096r0(C2043r1.m7566a(modifierM241498f, abstractC43729c.mo137290p(interfaceC3048aMo12172C, i19), abstractC43729c.mo137290p(interfaceC3048aMo12172C, i19)), C42759h.m134760k(c18518c.m48205M2(interfaceC3048aMo12172C, i18))), roundedCornerShapeM8720d, j14, 0L, borderStrokeM7183a, 0.0f, C76975c.m241308e(266759738, true, new a(abstractC43729c, z15, str), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 1572864, 40);
            interfaceC3048aMo12172C.mo12271u(909251162);
            if (abstractC43729c.mo137281g() && z14) {
                m121066c0(c2024l.mo7508d(C2043r1.m7587v(companion, c18518c.m48293X2(interfaceC3048aMo12172C, i18)), companion2.m12811n()), abstractC43729c, interfaceC3048aMo12172C, (i16 << 3) & 112);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(909259384);
            if (abstractC43729c.getHasTail()) {
                m121070e0(z15, abstractC43729c, c2024l.mo7508d(companion, companion2.m12799b()), interfaceC3048aMo12172C, ((i16 >> 9) & 14) | ((i16 << 3) & 112));
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ke3.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C40307i0.m121056V(abstractC43729c, str, z14, z15, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: U */
    public static final Unit m121055U(long j14, long j15, float f14, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C43730d c43730d = C43730d.f175110a;
        c43730d.m137306c(semantics, j14);
        c43730d.m137304a(semantics, j15);
        c43730d.m137305b(semantics, f14);
        return Unit.f159932a;
    }

    /* renamed from: V */
    public static final Unit m121056V(AbstractC43729c abstractC43729c, String str, boolean z14, boolean z15, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m121054T(abstractC43729c, str, z14, z15, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0155  */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* renamed from: W */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m121057W(final java.lang.String r26, final boolean r27, final le3.AbstractC43729c r28, androidx.compose.runtime.InterfaceC3048a r29, final int r30) {
        /*
            Method dump skipped, instructions count: 480
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ke3.C40307i0.m121057W(java.lang.String, boolean, le3.c, androidx.compose.runtime.a, int):void");
    }

    /* renamed from: X */
    public static final Unit m121058X(String str, boolean z14, AbstractC43729c abstractC43729c, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m121057W(str, z14, abstractC43729c, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: Y */
    public static final Unit m121059Y(String str, boolean z14, AbstractC43729c abstractC43729c, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m121057W(str, z14, abstractC43729c, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:64:? A[RETURN, SYNTHETIC] */
    /* renamed from: Z */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m121060Z(final int r16, long r17, androidx.compose.p019ui.Modifier r19, androidx.compose.runtime.InterfaceC3048a r20, final int r21, final int r22) {
        /*
            Method dump skipped, instructions count: 251
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ke3.C40307i0.m121060Z(int, long, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: a0 */
    public static final Unit m121062a0(long j14, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C43730d.f175110a.m137308e(semantics, j14);
        return Unit.f159932a;
    }

    /* renamed from: b0 */
    public static final Unit m121064b0(int i14, long j14, Modifier modifier, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m121060Z(i14, j14, modifier, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: c0 */
    public static final void m121066c0(Modifier modifier, final AbstractC43729c abstractC43729c, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final Modifier modifier2 = modifier;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-777307592);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier2) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(abstractC43729c) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-777307592, i15, -1, "com.expediagroup.egds.components.maps.composables.PinSavedIcon (EGDSTeamMapPinEvolution.kt:351)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(!abstractC43729c.mo137289o() ? C2066z0.m7643d(modifier2, C42759h.m134762p(3), C42759h.m134762p(-2)) : modifier2, "pinSavedIcon");
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2024l c2024l = C2024l.f10204a;
            C40359z1 c40359z1 = C40359z1.f157036a;
            AbstractC31158c abstractC31158cM121250a = c40359z1.m121250a(interfaceC3048aMo12172C, 0);
            C3186j0.Companion companion2 = C3186j0.INSTANCE;
            C18516a c18516a = C18516a.f60310a;
            int i16 = C18516a.f60311b;
            int i17 = ((i15 << 6) & 896) | 48;
            ImageKt.m6659a(abstractC31158cM121250a, null, modifier2, null, null, 0.0f, C3186j0.Companion.m13415c(companion2, c18516a.m47724li(interfaceC3048aMo12172C, i16), 0, 2, null), interfaceC3048aMo12172C, i17, 56);
            modifier2 = modifier;
            ImageKt.m6659a(c40359z1.m121251b(interfaceC3048aMo12172C, 0), null, modifier2, null, null, 0.0f, C3186j0.Companion.m13415c(companion2, c18516a.m47697ki(interfaceC3048aMo12172C, i16), 0, 2, null), interfaceC3048aMo12172C, i17, 56);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ke3.w
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C40307i0.m121068d0(modifier2, abstractC43729c, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d0 */
    public static final Unit m121068d0(Modifier modifier, AbstractC43729c abstractC43729c, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m121066c0(modifier, abstractC43729c, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: e0 */
    public static final void m121070e0(final boolean z14, final AbstractC43729c abstractC43729c, final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final long jMo137287m;
        long jMo137280f;
        float fMo137288n;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(536347832);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12274v(z14) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(abstractC43729c) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(536347832, i15, -1, "com.expediagroup.egds.components.maps.composables.PinTail (EGDSTeamMapPinEvolution.kt:471)");
            }
            if (z14) {
                interfaceC3048aMo12172C.mo12271u(1444656208);
                jMo137287m = abstractC43729c.mo137293s(interfaceC3048aMo12172C, (i15 >> 3) & 14);
            } else {
                interfaceC3048aMo12172C.mo12271u(1444657448);
                jMo137287m = abstractC43729c.mo137287m(interfaceC3048aMo12172C, (i15 >> 3) & 14);
            }
            interfaceC3048aMo12172C.mo12262r();
            if (z14) {
                interfaceC3048aMo12172C.mo12271u(1444659854);
                jMo137280f = abstractC43729c.mo137291q(interfaceC3048aMo12172C, (i15 >> 3) & 14);
            } else {
                interfaceC3048aMo12172C.mo12271u(1444661030);
                jMo137280f = abstractC43729c.mo137280f(interfaceC3048aMo12172C, (i15 >> 3) & 14);
            }
            interfaceC3048aMo12172C.mo12262r();
            if (z14) {
                interfaceC3048aMo12172C.mo12271u(1444663024);
                fMo137288n = abstractC43729c.mo137294t(interfaceC3048aMo12172C, (i15 >> 3) & 14);
            } else {
                interfaceC3048aMo12172C.mo12271u(1444664264);
                fMo137288n = abstractC43729c.mo137288n(interfaceC3048aMo12172C, (i15 >> 3) & 14);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM7644e = C2066z0.m7644e(modifier, 0.0f, C42759h.m134762p(-1.0f), 1, null);
            InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
            final long j14 = jMo137280f;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7644e);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2024l c2024l = C2024l.f10204a;
            C2327c c2327c = f156776a;
            Modifier.Companion companion3 = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(companion3, "pinTailShadow");
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM121098s0 = m121098s0(C2043r1.m7557A(C2043r1.m7574i(modifierM15206a, c18518c.m48300Y2(interfaceC3048aMo12172C, i16)), c18518c.m48307Z2(interfaceC3048aMo12172C, i16)), null, 1, null);
            interfaceC3048aMo12172C.mo12271u(-404533058);
            boolean zMo12286z = interfaceC3048aMo12172C.mo12286z(jMo137287m);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12286z || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: ke3.q
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C40307i0.m121072f0(jMo137287m, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241498f = C77028m.m241498f(modifierM121098s0, false, (Function1) objMo12199O, 1, null);
            C40282a c40282a = C40282a.f156704a;
            C2774l3.m10993a(modifierM241498f, c2327c, jMo137287m, 0L, null, 0.0f, c40282a.m121015b(), interfaceC3048aMo12172C, 1572912, 56);
            Modifier modifierM7644e2 = C2066z0.m7644e(C2043r1.m7557A(C2043r1.m7574i(c2024l.mo7508d(C3519q2.m15206a(companion3, "pinTail"), companion.m12810m()), c18518c.m48300Y2(interfaceC3048aMo12172C, i16)), c18518c.m48307Z2(interfaceC3048aMo12172C, i16)), 0.0f, C42759h.m134762p(C42759h.m134762p(-fMo137288n) * 2), 1, null);
            interfaceC3048aMo12172C.mo12271u(-404515694);
            boolean zMo12286z2 = interfaceC3048aMo12172C.mo12286z(j14);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12286z2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: ke3.r
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C40307i0.m121074g0(j14, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C2774l3.m10993a(C77028m.m241498f(modifierM7644e2, false, (Function1) objMo12199O2, 1, null), c2327c, j14, 0L, null, 0.0f, c40282a.m121016c(), interfaceC3048aMo12172C, 1572912, 56);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ke3.t
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C40307i0.m121076h0(z14, abstractC43729c, modifier, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: f0 */
    public static final Unit m121072f0(long j14, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C43730d.f175110a.m137312i(semantics, j14);
        return Unit.f159932a;
    }

    /* renamed from: g0 */
    public static final Unit m121074g0(long j14, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C43730d.f175110a.m137311h(semantics, j14);
        return Unit.f159932a;
    }

    /* renamed from: h0 */
    public static final Unit m121076h0(boolean z14, AbstractC43729c abstractC43729c, Modifier modifier, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m121070e0(z14, abstractC43729c, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: i0 */
    public static final void m121078i0(final boolean z14, final String str, final AbstractC43729c abstractC43729c, final boolean z15, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        long jM47563fi;
        TextStyle textStyleM228507l0;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(280014726);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12274v(z14) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(abstractC43729c) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z15) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(280014726, i15, -1, "com.expediagroup.egds.components.maps.composables.ProductLabelsText (EGDSTeamMapPinEvolution.kt:435)");
            }
            if (z14) {
                interfaceC3048aMo12172C.mo12271u(1574285751);
                if (z15) {
                    interfaceC3048aMo12172C.mo12271u(1574286467);
                    jM47563fi = abstractC43729c.mo137292r(interfaceC3048aMo12172C, (i15 >> 6) & 14);
                } else {
                    interfaceC3048aMo12172C.mo12271u(1574287611);
                    jM47563fi = abstractC43729c.mo137286l(interfaceC3048aMo12172C, (i15 >> 6) & 14);
                }
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(1574288880);
                jM47563fi = C18516a.f60310a.m47563fi(interfaceC3048aMo12172C, C18516a.f60311b);
                interfaceC3048aMo12172C.mo12262r();
            }
            long j14 = jM47563fi;
            String str2 = z14 ? "mapFocalLabel" : "mapFocalSubLabel";
            if (z14) {
                interfaceC3048aMo12172C.mo12271u(1574294198);
                textStyleM228507l0 = abstractC43729c.mo137285k(interfaceC3048aMo12172C, (i15 >> 6) & 14);
            } else {
                interfaceC3048aMo12172C.mo12271u(1574295179);
                textStyleM228507l0 = C72522f.f292892a.m228507l0(interfaceC3048aMo12172C, C72522f.f292893b);
            }
            interfaceC3048aMo12172C.mo12262r();
            TextStyle textStyleM257796c = TextStyle.m257796c(textStyleM228507l0, j14, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, C26248j.f95199a, 0, 0, 0L, null, C7835a.m32276b(), null, 0, 0, null, 16236542, null);
            interfaceC3048aMo12172C.mo12271u(1574301332);
            float fMo6765w1 = ((InterfaceC42755d) interfaceC3048aMo12172C.mo12231e(C3448c1.m14926g())).mo6765w1(C18518c.f60317a.m48213N2(interfaceC3048aMo12172C, C18518c.f60318b));
            interfaceC3048aMo12172C.mo12262r();
            float f14 = fMo6765w1 * 2;
            Modifier modifierM7352o = C1998d1.m7352o(C3519q2.m15206a(Modifier.INSTANCE, str2), 0.0f, 0.0f, C42759h.m134762p(5), 0.0f, 11, null);
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2024l c2024l = C2024l.f10204a;
            int i16 = (i15 >> 3) & 14;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C2711a4.m10603b(str, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, TextStyle.m257796c(textStyleM257796c, C18516a.f60310a.m47012Kh(interfaceC3048aMo12172C, C18516a.f60311b), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, f156777b, new Stroke(f14, 0.0f, 0, 0, null, 30, null), 0, 0, 0L, null, C7835a.m32276b(), null, 0, 0, null, 16228350, null), interfaceC3048a2, i16, 0, 65534);
            C2711a4.m10603b(str, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, textStyleM257796c, interfaceC3048a2, i16, 0, 65534);
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ke3.x
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C40307i0.m121080j0(z14, str, abstractC43729c, z15, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: j0 */
    public static final Unit m121080j0(boolean z14, String str, AbstractC43729c abstractC43729c, boolean z15, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m121078i0(z14, str, abstractC43729c, z15, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: k0 */
    public static final void m121082k0(final String str, final String str2, final Modifier modifier, final AbstractC43729c abstractC43729c, final boolean z14, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1066765859);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(abstractC43729c) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i15 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1066765859, i15, -1, "com.expediagroup.egds.components.maps.composables.TextLabelAndSubLabel (EGDSTeamMapPinEvolution.kt:408)");
            }
            if (abstractC43729c.mo137282h()) {
                Modifier modifierM7644e = C2066z0.m7644e(modifier, C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 2, null);
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
                int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7644e);
                InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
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
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
                C2044s c2044s = C2044s.f10280a;
                int i16 = i15 >> 3;
                int i17 = i16 & 896;
                int i18 = i16 & 7168;
                m121078i0(true, str, abstractC43729c, z14, interfaceC3048aMo12172C, ((i15 << 3) & 112) | 6 | i17 | i18);
                interfaceC3048aMo12172C.mo12271u(-1270516156);
                if (abstractC43729c.mo137283i() && str2.length() > 0) {
                    m121078i0(false, str2, abstractC43729c, z14, interfaceC3048aMo12172C, (i15 & 112) | 6 | i17 | i18);
                }
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12244l();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ke3.n
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C40307i0.m121084l0(str, str2, modifier, abstractC43729c, z14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: l0 */
    public static final Unit m121084l0(String str, String str2, Modifier modifier, AbstractC43729c abstractC43729c, boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m121082k0(str, str2, modifier, abstractC43729c, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: o0 */
    public static final String m121090o0(boolean z14, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
        interfaceC3048a.mo12271u(120243795);
        if (C3049b.m12463J()) {
            C3049b.m12472S(120243795, i14, -1, "com.expediagroup.egds.components.maps.composables.getDefaultContentDescription (EGDSTeamMapPinEvolution.kt:520)");
        }
        String string = ((Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g())).getResources().getString(z14 ? C18502R.string.accessibility_cont_desc_role_map_pin_saved_description : C18502R.string.accessibility_cont_desc_role_map_pin_description);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return string;
    }

    @JvmName
    /* renamed from: p0 */
    public static final float m121092p0(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-611799009);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-611799009, i14, -1, "com.expediagroup.egds.components.maps.composables.<get-defaultRingDiameter> (EGDSTeamMapPinEvolution.kt:600)");
        }
        float fM48484v4 = C18518c.f60317a.m48484v4(interfaceC3048a, C18518c.f60318b);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fM48484v4;
    }

    @JvmName
    /* renamed from: q0 */
    public static final float m121094q0(AbstractC43729c abstractC43729c, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1205068465);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1205068465, i14, -1, "com.expediagroup.egds.components.maps.composables.<get-labelOffset> (EGDSTeamMapPinEvolution.kt:527)");
        }
        C42759h c42759hM134760k = null;
        AbstractC43729c.h hVar = abstractC43729c instanceof AbstractC43729c.h ? (AbstractC43729c.h) abstractC43729c : null;
        if (hVar != null) {
            interfaceC3048a.mo12271u(-1545964757);
            float fM134762p = C42759h.m134764r(hVar.getRingRadius(), C42759h.INSTANCE.m134772c()) ? C42759h.m134762p(m121092p0(interfaceC3048a, 0) / 2) : hVar.getRingRadius();
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(-1545961951);
            float f14 = 2;
            float fM134762p2 = C42759h.m134761m(fM134762p, C42759h.m134762p(hVar.mo137290p(interfaceC3048a, 0) / f14)) < 0 ? C42759h.m134762p(0) : C42759h.m134762p(-C42759h.m134762p(fM134762p - C42759h.m134762p(hVar.mo137290p(interfaceC3048a, 0) / f14)));
            interfaceC3048a.mo12262r();
            c42759hM134760k = C42759h.m134760k(fM134762p2);
        }
        float fM134769v = c42759hM134760k != null ? c42759hM134760k.m134769v() : C42759h.m134762p(0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fM134769v;
    }

    /* renamed from: r0 */
    public static final Modifier m121096r0(Modifier modifier, final C42759h c42759h) {
        return C3082j.m12847b(modifier, new Function1() { // from class: ke3.m
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C40307i0.m121100t0(c42759h, (InterfaceC26244f) obj);
            }
        });
    }

    /* renamed from: s0 */
    public static /* synthetic */ Modifier m121098s0(Modifier modifier, C42759h c42759h, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            c42759h = null;
        }
        return m121096r0(modifier, c42759h);
    }

    /* renamed from: t0 */
    public static final Unit m121100t0(C42759h c42759h, InterfaceC26244f drawBehind) {
        Intrinsics.checkNotNullParameter(drawBehind, "$this$drawBehind");
        InterfaceC3162d0 interfaceC3162d0Mo77857b = drawBehind.getDrawContext().mo77857b();
        InterfaceC3187j1 interfaceC3187j1M13418a = C3189k.m13418a();
        Paint internalPaint = interfaceC3187j1M13418a.getInternalPaint();
        internalPaint.setColor(ColorKt.m279789toArgb8_81llA(Color.INSTANCE.m13137g()));
        Shadow shadow = f156777b;
        internalPaint.setShadowLayer(drawBehind.mo6765w1(C42759h.m134762p(shadow.getBlurRadius())), drawBehind.mo6765w1(C42759h.m134762p(C21061g.m61896m(shadow.getOffset()))), drawBehind.mo6765w1(C42759h.m134762p(C21061g.m61897n(shadow.getOffset()))), ColorKt.m279789toArgb8_81llA(shadow.getColor()));
        if (c42759h != null) {
            interfaceC3162d0Mo77857b.mo13215z(0.0f, 0.0f, C21067m.m61968i(drawBehind.mo77893d()), C21067m.m61966g(drawBehind.mo77893d()), drawBehind.mo6765w1(c42759h.m134769v()), drawBehind.mo6765w1(c42759h.m134769v()), interfaceC3187j1M13418a);
        } else {
            InterfaceC3195l1 interfaceC3195l1M13537a = C3213q.m13537a();
            interfaceC3195l1M13537a.mo13465b(C21067m.m61968i(drawBehind.mo77893d()), 0.0f);
            interfaceC3195l1M13537a.mo13465b(C21067m.m61968i(drawBehind.mo77893d()) / 2.0f, C21067m.m61966g(drawBehind.mo77893d()));
            interfaceC3195l1M13537a.mo13465b(0.0f, 0.0f);
            interfaceC3195l1M13537a.close();
            C3183i1.m13371b(interfaceC3162d0Mo77857b, new AbstractC3179h1.a(interfaceC3195l1M13537a), interfaceC3187j1M13418a);
        }
        return Unit.f159932a;
    }

    /* renamed from: u0 */
    public static final Unit m121102u0(InterfaceC3195l1 GenericShape, C21067m c21067m, EnumC42771t enumC42771t) {
        Intrinsics.checkNotNullParameter(GenericShape, "$this$GenericShape");
        Intrinsics.checkNotNullParameter(enumC42771t, "<unused var>");
        GenericShape.mo13465b(C21067m.m61968i(c21067m.getPackedValue()), 0.0f);
        GenericShape.mo13465b(C21067m.m61968i(c21067m.getPackedValue()) / 2.0f, C21067m.m61966g(c21067m.getPackedValue()));
        return Unit.f159932a;
    }
}
