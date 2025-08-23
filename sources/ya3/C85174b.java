package ya3;

import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.material.C2711a4;
import androidx.compose.material.C2801r1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cb3.C7835a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import kotlin.C53512x1;
import kotlin.C72522f;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import nb3.C53928d;
import nb3.C53929e;
import ob3.C57260b;
import org.jetbrains.annotations.NotNull;
import p275h1.AbstractC31158c;
import p307i2.C33519j;
import p396l2.C42759h;
import p607t1.C71326e;
import p659v1.C77028m;
import p659v1.InterfaceC77038w;
import p724x1.TextStyle;

/* compiled from: EGDSSeatMapButton.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\u001a\u0081\u0001\u0010\u0011\u001a\u00020\u000f2\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\t2\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u00072\u0014\u0010\u0010\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0000\u0012\u0004\u0012\u00020\u000f0\u000eH\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0017\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u001f\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0003¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"", "id", "Lya3/d;", "contentState", "contentDescription", "Landroidx/compose/ui/Modifier;", "modifier", "", "seatSpan", "", "confirmed", "disabled", "checked", IconElement.JSON_PROPERTY_ICON, "Lkotlin/Function1;", "", "onClick", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Lya3/d;Ljava/lang/String;Landroidx/compose/ui/Modifier;Ljava/lang/Integer;ZZZLjava/lang/Integer;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "b", "(ILandroidx/compose/runtime/a;I)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lya3/d;ZLandroidx/compose/runtime/a;I)V", "core_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ya3.b */
/* loaded from: classes7.dex */
public final class C85174b {

    /* compiled from: EGDSSeatMapButton.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ya3.b$a */
    public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f350594d;

        /* renamed from: e */
        public final /* synthetic */ SeatContent f350595e;

        /* renamed from: f */
        public final /* synthetic */ String f350596f;

        /* renamed from: g */
        public final /* synthetic */ Modifier f350597g;

        /* renamed from: h */
        public final /* synthetic */ Integer f350598h;

        /* renamed from: i */
        public final /* synthetic */ boolean f350599i;

        /* renamed from: j */
        public final /* synthetic */ boolean f350600j;

        /* renamed from: k */
        public final /* synthetic */ boolean f350601k;

        /* renamed from: l */
        public final /* synthetic */ Integer f350602l;

        /* renamed from: m */
        public final /* synthetic */ Function1<String, Unit> f350603m;

        /* renamed from: n */
        public final /* synthetic */ int f350604n;

        /* renamed from: o */
        public final /* synthetic */ int f350605o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(String str, SeatContent seatContent, String str2, Modifier modifier, Integer num, boolean z14, boolean z15, boolean z16, Integer num2, Function1<? super String, Unit> function1, int i14, int i15) {
            super(2);
            this.f350594d = str;
            this.f350595e = seatContent;
            this.f350596f = str2;
            this.f350597g = modifier;
            this.f350598h = num;
            this.f350599i = z14;
            this.f350600j = z15;
            this.f350601k = z16;
            this.f350602l = num2;
            this.f350603m = function1;
            this.f350604n = i14;
            this.f350605o = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C85174b.m267772a(this.f350594d, this.f350595e, this.f350596f, this.f350597g, this.f350598h, this.f350599i, this.f350600j, this.f350601k, this.f350602l, this.f350603m, interfaceC3048a, C53512x1.m167679a(this.f350604n | 1), this.f350605o);
        }
    }

    /* compiled from: EGDSSeatMapButton.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: ya3.b$b */
    public static final class b extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f350606d;

        /* renamed from: e */
        public final /* synthetic */ long f350607e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(int i14, long j14) {
            super(1);
            this.f350606d = i14;
            this.f350607e = j14;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C53929e.f216213a.m168949b(semantics, this.f350606d);
            C53928d.f216208a.m168947a(semantics, this.f350607e);
        }
    }

    /* compiled from: EGDSSeatMapButton.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ya3.b$c */
    public static final class c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f350608d;

        /* renamed from: e */
        public final /* synthetic */ int f350609e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(int i14, int i15) {
            super(2);
            this.f350608d = i14;
            this.f350609e = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C85174b.m267773b(this.f350608d, interfaceC3048a, C53512x1.m167679a(this.f350609e | 1));
        }
    }

    /* compiled from: EGDSSeatMapButton.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ya3.b$d */
    public static final class d extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ SeatContent f350610d;

        /* renamed from: e */
        public final /* synthetic */ boolean f350611e;

        /* renamed from: f */
        public final /* synthetic */ int f350612f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(SeatContent seatContent, boolean z14, int i14) {
            super(2);
            this.f350610d = seatContent;
            this.f350611e = z14;
            this.f350612f = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C85174b.m267774c(this.f350610d, this.f350611e, interfaceC3048a, C53512x1.m167679a(this.f350612f | 1));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0258  */
    /* JADX WARN: Removed duplicated region for block: B:160:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x010e  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m267772a(java.lang.String r20, @org.jetbrains.annotations.NotNull ya3.SeatContent r21, java.lang.String r22, androidx.compose.p019ui.Modifier r23, java.lang.Integer r24, boolean r25, boolean r26, boolean r27, java.lang.Integer r28, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r29, androidx.compose.runtime.InterfaceC3048a r30, int r31, int r32) {
        /*
            Method dump skipped, instructions count: 615
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ya3.C85174b.m267772a(java.lang.String, ya3.d, java.lang.String, androidx.compose.ui.Modifier, java.lang.Integer, boolean, boolean, boolean, java.lang.Integer, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: b */
    public static final void m267773b(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(303900796);
        if ((i15 & 14) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12283y(i14) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i16 & 11) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(303900796, i16, -1, "com.expediagroup.egds.components.core.composables.seatmap.SeatIcon (EGDSSeatMapButton.kt:56)");
            }
            long jM267770c = C85173a.f350593a.m267770c(interfaceC3048aMo12172C, 6);
            int i17 = i16 & 14;
            AbstractC31158c abstractC31158cM223049c = C71326e.m223049c(i14, interfaceC3048aMo12172C, i17);
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7587v(Modifier.INSTANCE, C42759h.m134762p(C18518c.f60317a.m48362g2(interfaceC3048aMo12172C, C18518c.f60318b) * C57260b.m178530c(interfaceC3048aMo12172C, 0))), "SeatIcon");
            interfaceC3048aMo12172C.mo12271u(2042327389);
            boolean zMo12286z = (i17 == 4) | interfaceC3048aMo12172C.mo12286z(jM267770c);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12286z || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new b(i14, jM267770c);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C2801r1.m11139a(abstractC31158cM223049c, null, C77028m.m241498f(modifierM15206a, false, (Function1) objMo12199O, 1, null), jM267770c, interfaceC3048aMo12172C, 56, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new c(i14, i15));
        }
    }

    /* renamed from: c */
    public static final void m267774c(SeatContent seatContent, boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        TextStyle textStyleM228450F;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(642026342);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(seatContent) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i15 & 91) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(642026342, i15, -1, "com.expediagroup.egds.components.core.composables.seatmap.SeatLabel (EGDSSeatMapButton.kt:73)");
            }
            if (seatContent.getSeatContentType() == EnumC85177e.f350632e) {
                interfaceC3048aMo12172C.mo12271u(1478586589);
                textStyleM228450F = C72522f.f292892a.m228448E(interfaceC3048aMo12172C, C72522f.f292893b);
            } else {
                interfaceC3048aMo12172C.mo12271u(1478587615);
                textStyleM228450F = C72522f.f292892a.m228450F(interfaceC3048aMo12172C, C72522f.f292893b);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "SeatText");
            String buttonText = seatContent.getButtonText();
            if (buttonText == null) {
                buttonText = "";
            }
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C2711a4.m10603b(buttonText, modifierM15206a, C85173a.f350593a.m267771d(z14, interfaceC3048aMo12172C, ((i15 >> 3) & 14) | 48), 0L, null, null, null, 0L, null, C33519j.m99518h(C33519j.INSTANCE.m99525a()), 0L, 0, false, 0, 0, null, C7835a.m32277c(textStyleM228450F, interfaceC3048aMo12172C, 0), interfaceC3048a2, 48, 0, 65016);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new d(seatContent, z14, i14));
        }
    }
}
