package j02;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18465v0;
import jo.DiscoveryHeading;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import md3.EnumC52076d;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import p02.DiscoveryModuleProperties;
import p307i2.C33529t;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;

/* compiled from: DiscoveryHeadingModule.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0011\u001a\u0081\u0001\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u000e2\b\b\u0002\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001a1\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0003¢\u0006\u0004\b\u0019\u0010\u001a\u001a5\u0010\u001d\u001a\u00020\u00132\b\u0010\u001b\u001a\u0004\u0018\u00010\u00022\b\u0010\u001c\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0018\u001a\u00020\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u0006H\u0003¢\u0006\u0004\b\u001d\u0010\u001a\u001aE\u0010\"\u001a\u00020\u00132\b\u0010\u001e\u001a\u0004\u0018\u00010\u00022\b\u0010\u001f\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0018\u001a\u00020\u00022\b\u0010\t\u001a\u0004\u0018\u00010\u00062\u0006\u0010 \u001a\u00020\u000e2\u0006\u0010!\u001a\u00020\u0011H\u0003¢\u0006\u0004\b\"\u0010#¨\u0006$"}, m122960d2 = {"Ljo/a5;", "data", "", "singleItemsGroupIdentifier", "Landroidx/compose/ui/Modifier;", "modifier", "Lmd3/a;", "titleStyle", "subTitleStyle", "highlightStyle", "", "placeSubTitleFirst", "Lp02/c;", "moduleProperties", "Ll2/h;", "highlightBottomPadding", "verticalSpacing", "", "highlightMaxLines", "", "h", "(Ljo/a5;Ljava/lang/String;Landroidx/compose/ui/Modifier;Lmd3/a;Lmd3/a;Lmd3/a;ZLp02/c;FFILandroidx/compose/runtime/a;III)V", "title", "titleAccessibilityLabel", "singleModuleIdentifier", "p", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lmd3/a;Landroidx/compose/runtime/a;I)V", "subTitle", "subTitleAccessibilityLabel", "m", "highlight", "highlightAccessibilityLabel", "highLightBottomPadding", "maxLines", "j", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lmd3/a;FILandroidx/compose/runtime/a;I)V", "discovery_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: j02.p */
/* loaded from: classes19.dex */
public final class C35901p {

    /* compiled from: DiscoveryHeadingModule.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: j02.p$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ DiscoveryHeading f137461d;

        /* renamed from: e */
        public final /* synthetic */ String f137462e;

        /* renamed from: f */
        public final /* synthetic */ AbstractC52073a f137463f;

        public a(DiscoveryHeading discoveryHeading, String str, AbstractC52073a abstractC52073a) {
            this.f137461d = discoveryHeading;
            this.f137462e = str;
            this.f137463f = abstractC52073a;
        }

        /* renamed from: a */
        public final void m107294a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1116516617, i14, -1, "com.eg.shareduicomponents.discovery.heading.DiscoveryHeadingModule.<anonymous>.<anonymous> (DiscoveryHeadingModule.kt:59)");
            }
            C35901p.m107286m(this.f137461d.getSubTitle(), this.f137461d.getSubTitleAccessibilityLabel(), this.f137462e, this.f137463f, interfaceC3048a, AbstractC52073a.f208120e << 9);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m107294a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: DiscoveryHeadingModule.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: j02.p$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ DiscoveryHeading f137464d;

        /* renamed from: e */
        public final /* synthetic */ String f137465e;

        /* renamed from: f */
        public final /* synthetic */ AbstractC52073a f137466f;

        public b(DiscoveryHeading discoveryHeading, String str, AbstractC52073a abstractC52073a) {
            this.f137464d = discoveryHeading;
            this.f137465e = str;
            this.f137466f = abstractC52073a;
        }

        /* renamed from: a */
        public final void m107295a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-118877833, i14, -1, "com.eg.shareduicomponents.discovery.heading.DiscoveryHeadingModule.<anonymous>.<anonymous> (DiscoveryHeadingModule.kt:51)");
            }
            C35901p.m107289p(this.f137464d.getTitle(), this.f137464d.getTitleAccessibilityLabel(), this.f137465e, this.f137466f, interfaceC3048a, AbstractC52073a.f208120e << 9);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m107295a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x02a7  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x02ab  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x030e  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x031e  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0370  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0386  */
    /* JADX WARN: Removed duplicated region for block: B:211:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ba A[PHI: r18
  0x00ba: PHI (r18v12 int) = (r18v0 int), (r18v6 int), (r18v7 int) binds: [B:61:0x00b8, B:71:0x00d5, B:70:0x00d2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00fc A[PHI: r20
  0x00fc: PHI (r20v20 int) = (r20v4 int), (r20v10 int), (r20v11 int) binds: [B:83:0x00fa, B:93:0x0117, B:92:0x0114] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0120  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m107281h(@org.jetbrains.annotations.NotNull final jo.DiscoveryHeading r24, @org.jetbrains.annotations.NotNull final java.lang.String r25, androidx.compose.p019ui.Modifier r26, md3.AbstractC52073a r27, md3.AbstractC52073a r28, md3.AbstractC52073a r29, boolean r30, p02.DiscoveryModuleProperties r31, float r32, float r33, int r34, androidx.compose.runtime.InterfaceC3048a r35, final int r36, final int r37, final int r38) {
        /*
            Method dump skipped, instructions count: 915
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: j02.C35901p.m107281h(jo.a5, java.lang.String, androidx.compose.ui.Modifier, md3.a, md3.a, md3.a, boolean, p02.c, float, float, int, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: i */
    public static final Unit m107282i(DiscoveryHeading discoveryHeading, String str, Modifier modifier, AbstractC52073a abstractC52073a, AbstractC52073a abstractC52073a2, AbstractC52073a abstractC52073a3, boolean z14, DiscoveryModuleProperties discoveryModuleProperties, float f14, float f15, int i14, int i15, int i16, int i17, InterfaceC3048a interfaceC3048a, int i18) {
        m107281h(discoveryHeading, str, modifier, abstractC52073a, abstractC52073a2, abstractC52073a3, z14, discoveryModuleProperties, f14, f15, i14, interfaceC3048a, C53512x1.m167679a(i15 | 1), C53512x1.m167679a(i16), i17);
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final void m107283j(final String str, final String str2, final String str3, final AbstractC52073a abstractC52073a, final float f14, final int i14, InterfaceC3048a interfaceC3048a, final int i15) {
        int i16;
        float f15;
        int i17;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(553287319);
        if ((i15 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(str2) ? 32 : 16;
        }
        if ((i15 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(str3) ? 256 : 128;
        }
        if ((i15 & 3072) == 0) {
            i16 |= (i15 & 4096) == 0 ? interfaceC3048aMo12172C.mo12268t(abstractC52073a) : interfaceC3048aMo12172C.mo12203Q(abstractC52073a) ? 2048 : 1024;
        }
        if ((i15 & 24576) == 0) {
            f15 = f14;
            i16 |= interfaceC3048aMo12172C.mo12277w(f15) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        } else {
            f15 = f14;
        }
        if ((196608 & i15) == 0) {
            i17 = i14;
            i16 |= interfaceC3048aMo12172C.mo12283y(i17) ? 131072 : 65536;
        } else {
            i17 = i14;
        }
        if ((74899 & i16) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(553287319, i16, -1, "com.eg.shareduicomponents.discovery.heading.DiscoveryModuleHighlight (DiscoveryHeadingModule.kt:142)");
            }
            if (!(str == null || StringsKt.m130339n0(str))) {
                AbstractC52073a bVar = abstractC52073a == null ? new AbstractC52073a.b(EnumC52076d.f208148e, EnumC52075c.f208134e, 0, null, 12, null) : abstractC52073a;
                Modifier modifierM7352o = C1998d1.m7352o(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, f15, 7, null);
                interfaceC3048aMo12172C.mo12271u(2035775335);
                int i18 = i16 & 14;
                boolean z14 = (i18 == 4) | ((i16 & 112) == 32);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: j02.l
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C35901p.m107285l(str2, str, (InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C18465v0.m46468a(str, bVar, C3519q2.m15206a(C77028m.m241498f(modifierM7352o, false, (Function1) objMo12199O, 1, null), "Discovery Module highlight " + str3), C33529t.INSTANCE.m99604b(), i17, null, interfaceC3048aMo12172C, ((i16 >> 3) & 57344) | i18 | 3072 | (AbstractC52073a.f208120e << 3), 32);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: j02.m
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C35901p.m107284k(str, str2, str3, abstractC52073a, f14, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: k */
    public static final Unit m107284k(String str, String str2, String str3, AbstractC52073a abstractC52073a, float f14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m107283j(str, str2, str3, abstractC52073a, f14, i14, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m107285l(String str, String str2, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        if (str == null) {
            str = str2;
        }
        C77035t.m241632d0(semantics, str);
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final void m107286m(final String str, final String str2, final String str3, final AbstractC52073a abstractC52073a, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1325351376);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str3) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= (i14 & 4096) == 0 ? interfaceC3048aMo12172C.mo12268t(abstractC52073a) : interfaceC3048aMo12172C.mo12203Q(abstractC52073a) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1325351376, i15, -1, "com.eg.shareduicomponents.discovery.heading.DiscoveryModuleSubTitle (DiscoveryHeadingModule.kt:115)");
            }
            if (!(str == null || StringsKt.m130339n0(str))) {
                AbstractC52073a cVar = abstractC52073a == null ? new AbstractC52073a.c(EnumC52076d.f208148e, EnumC52075c.f208134e, 0, null, 12, null) : abstractC52073a;
                Modifier.Companion companion = Modifier.INSTANCE;
                interfaceC3048aMo12172C.mo12271u(-586495667);
                boolean z14 = (i15 & 112) == 32;
                int i16 = i15 & 14;
                boolean z15 = (i16 == 4) | z14;
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (z15 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: j02.n
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C35901p.m107287n(str2, str, (InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C18465v0.m46468a(str, cVar, C3519q2.m15206a(C77028m.m241498f(companion, false, (Function1) objMo12199O, 1, null), "Discovery Module subTitle " + str3), C33529t.INSTANCE.m99604b(), 2, null, interfaceC3048aMo12172C, i16 | 27648 | (AbstractC52073a.f208120e << 3), 32);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: j02.o
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C35901p.m107288o(str, str2, str3, abstractC52073a, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: n */
    public static final Unit m107287n(String str, String str2, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        if (str == null) {
            str = str2;
        }
        C77035t.m241632d0(semantics, str);
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m107288o(String str, String str2, String str3, AbstractC52073a abstractC52073a, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m107286m(str, str2, str3, abstractC52073a, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final void m107289p(final String str, final String str2, final String str3, final AbstractC52073a abstractC52073a, InterfaceC3048a interfaceC3048a, final int i14) {
        String str4;
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-842635156);
        if ((i14 & 6) == 0) {
            str4 = str;
            i15 = (interfaceC3048aMo12172C.mo12268t(str4) ? 4 : 2) | i14;
        } else {
            str4 = str;
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str3) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= (i14 & 4096) == 0 ? interfaceC3048aMo12172C.mo12268t(abstractC52073a) : interfaceC3048aMo12172C.mo12203Q(abstractC52073a) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-842635156, i15, -1, "com.eg.shareduicomponents.discovery.heading.DiscoveryModuleTitle (DiscoveryHeadingModule.kt:91)");
            }
            AbstractC52073a dVar = abstractC52073a == null ? new AbstractC52073a.d(EnumC52076d.f208149f, EnumC52075c.f208134e, 0, null, 12, null) : abstractC52073a;
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "Discovery Module title " + str3);
            interfaceC3048aMo12172C.mo12271u(-1167914772);
            boolean z14 = (i15 & 112) == 32;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: j02.j
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C35901p.m107290q(str2, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18465v0.m46468a(str4, dVar, C77028m.m241498f(modifierM15206a, false, (Function1) objMo12199O, 1, null), C33529t.INSTANCE.m99604b(), 2, null, interfaceC3048aMo12172C, (i15 & 14) | 27648 | (AbstractC52073a.f208120e << 3), 32);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: j02.k
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C35901p.m107291r(str, str2, str3, abstractC52073a, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: q */
    public static final Unit m107290q(String str, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, str);
        C77035t.m241667v(semantics);
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m107291r(String str, String str2, String str3, AbstractC52073a abstractC52073a, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m107289p(str, str2, str3, abstractC52073a, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
