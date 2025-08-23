package pq1;

import androidx.compose.foundation.layout.InterfaceC2030n;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18449p0;
import dd3.AbstractC21638a;
import dd3.AbstractC21640c;
import dd3.AbstractC21644g;
import dd3.EnumC21639b;
import dd3.EnumC21643f;
import io.ably.lib.transport.Defaults;
import kotlin.C53512x1;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p396l2.C42759h;

/* compiled from: Skeletons.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\t\u001aY\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001aa\u0010\u0017\u001a\u00020\r2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0010\u001a\u00020\t2\b\b\u0002\u0010\u0011\u001a\u00020\t2\b\b\u0002\u0010\u0012\u001a\u00020\t2\n\b\u0003\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u0017\u0010\u0018\u001aA\u0010\u001b\u001a\u00020\r2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u001b\u0010\u001c\u001a_\u0010\u001d\u001a\u00020\r2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0003\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0011\u001a\u00020\t2\b\b\u0002\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u001d\u0010\u001e\u001a!\u0010!\u001a\u00020\r2\u0006\u0010 \u001a\u00020\u001f2\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b!\u0010\"\u001a#\u0010#\u001a\u00020\r2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b#\u0010$\u001a!\u0010&\u001a\u00020\r2\u0006\u0010%\u001a\u00020\u001f2\b\b\u0002\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b&\u0010'¨\u0006("}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Ldd3/f;", "lineOne", "lineTwo", "Ldd3/b;", "corners", "", "testTag", "Ll2/h;", "verticalSpacing", "Landroidx/compose/ui/c$b;", "horizontalAlignment", "", "r", "(Landroidx/compose/ui/Modifier;Ldd3/f;Ldd3/f;Ldd3/b;Ljava/lang/String;FLandroidx/compose/ui/c$b;Landroidx/compose/runtime/a;II)V", "cornersRadius", "blockHeight", "blockWidth", "", "blockWidthPercentage", "", "fixSubcomposeIntrisics", "i", "(Landroidx/compose/ui/Modifier;Ldd3/b;FFFLjava/lang/Float;ZLjava/lang/String;Landroidx/compose/runtime/a;II)V", "Ldd3/a$b;", "blockSize", "j", "(Ldd3/f;Ldd3/f;Ldd3/b;Ldd3/a$b;Ljava/lang/String;Landroidx/compose/runtime/a;II)V", "l", "(Landroidx/compose/ui/Modifier;Ldd3/f;Ldd3/f;Ldd3/b;FFZLjava/lang/String;Landroidx/compose/runtime/a;II)V", "", "numberOfCards", "t", "(ILjava/lang/String;Landroidx/compose/runtime/a;II)V", Defaults.ABLY_VERSION_PARAM, "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Landroidx/compose/runtime/a;II)V", "numberOfRows", "p", "(ILandroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "common_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: pq1.j */
/* loaded from: classes18.dex */
public final class C60875j {

    /* compiled from: Skeletons.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: pq1.j$a */
    public static final class a implements Function3<InterfaceC2030n, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EnumC21639b f242396d;

        /* renamed from: e */
        public final /* synthetic */ float f242397e;

        /* renamed from: f */
        public final /* synthetic */ Float f242398f;

        /* renamed from: g */
        public final /* synthetic */ float f242399g;

        /* renamed from: h */
        public final /* synthetic */ float f242400h;

        /* compiled from: Skeletons.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: pq1.j$a$a, reason: collision with other inner class name */
        public /* synthetic */ class C90048a {

            /* renamed from: a */
            public static final /* synthetic */ int[] f242401a;

            static {
                int[] iArr = new int[EnumC21639b.values().length];
                try {
                    iArr[EnumC21639b.f74831e.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC21639b.f74830d.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f242401a = iArr;
            }
        }

        public a(EnumC21639b enumC21639b, float f14, Float f15, float f16, float f17) {
            this.f242396d = enumC21639b;
            this.f242397e = f14;
            this.f242398f = f15;
            this.f242399g = f16;
            this.f242400h = f17;
        }

        /* renamed from: a */
        public final void m190248a(InterfaceC2030n BoxWithConstraints, InterfaceC3048a interfaceC3048a, int i14) {
            int i15;
            AbstractC21640c rounded;
            Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
            if ((i14 & 6) == 0) {
                i15 = i14 | (interfaceC3048a.mo12268t(BoxWithConstraints) ? 4 : 2);
            } else {
                i15 = i14;
            }
            if ((i15 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(654756481, i15, -1, "com.eg.shareduicomponents.common.composable.egds.skeleton.SkeletonBlock.<anonymous> (Skeletons.kt:110)");
            }
            AbstractC21644g.a aVar = AbstractC21644g.a.f74852b;
            int i16 = C90048a.f242401a[this.f242396d.ordinal()];
            if (i16 == 1) {
                rounded = new AbstractC21640c.Rounded(this.f242397e, null);
            } else {
                if (i16 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                rounded = AbstractC21640c.b.f74837b;
            }
            AbstractC21640c abstractC21640c = rounded;
            Float f14 = this.f242398f;
            C18449p0.m46232b(false, aVar, null, 0, false, null, abstractC21640c, f14 != null ? new AbstractC21638a.SizeValue(this.f242399g, C42759h.m134762p(BoxWithConstraints.mo7530f() * f14.floatValue()), null) : new AbstractC21638a.SizeValue(this.f242399g, this.f242400h, null), C60866a.f242329a.m190218b(), interfaceC3048a, (AbstractC21644g.a.f74853c << 3) | 100663302 | (AbstractC21640c.f74834a << 18) | (AbstractC21638a.SizeValue.f74827c << 21), 60);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2030n interfaceC2030n, InterfaceC3048a interfaceC3048a, Integer num) {
            m190248a(interfaceC2030n, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: Skeletons.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pq1.j$b */
    public /* synthetic */ class b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f242402a;

        static {
            int[] iArr = new int[EnumC21639b.values().length];
            try {
                iArr[EnumC21639b.f74831e.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC21639b.f74830d.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f242402a = iArr;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x02ae  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0307  */
    /* JADX WARN: Removed duplicated region for block: B:174:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0114  */
    @android.annotation.SuppressLint({"UnusedBoxWithConstraintsScope"})
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m190233i(androidx.compose.p019ui.Modifier r24, dd3.EnumC21639b r25, float r26, float r27, float r28, java.lang.Float r29, boolean r30, java.lang.String r31, androidx.compose.runtime.InterfaceC3048a r32, final int r33, final int r34) {
        /*
            Method dump skipped, instructions count: 788
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: pq1.C60875j.m190233i(androidx.compose.ui.Modifier, dd3.b, float, float, float, java.lang.Float, boolean, java.lang.String, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:111:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0151  */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m190234j(dd3.EnumC21643f r18, dd3.EnumC21643f r19, dd3.EnumC21639b r20, dd3.AbstractC21638a.SizeValue r21, java.lang.String r22, androidx.compose.runtime.InterfaceC3048a r23, final int r24, final int r25) {
        /*
            Method dump skipped, instructions count: 480
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: pq1.C60875j.m190234j(dd3.f, dd3.f, dd3.b, dd3.a$b, java.lang.String, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: k */
    public static final Unit m190235k(EnumC21643f enumC21643f, EnumC21643f enumC21643f2, EnumC21639b enumC21639b, AbstractC21638a.SizeValue sizeValue, String str, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m190234j(enumC21643f, enumC21643f2, enumC21639b, sizeValue, str, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0319  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x032d  */
    /* JADX WARN: Removed duplicated region for block: B:166:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0118  */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m190236l(androidx.compose.p019ui.Modifier r22, dd3.EnumC21643f r23, dd3.EnumC21643f r24, dd3.EnumC21639b r25, float r26, float r27, boolean r28, java.lang.String r29, androidx.compose.runtime.InterfaceC3048a r30, final int r31, final int r32) {
        /*
            Method dump skipped, instructions count: 822
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: pq1.C60875j.m190236l(androidx.compose.ui.Modifier, dd3.f, dd3.f, dd3.b, float, float, boolean, java.lang.String, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: m */
    public static final Unit m190237m(Modifier modifier, EnumC21643f enumC21643f, EnumC21643f enumC21643f2, EnumC21639b enumC21639b, float f14, float f15, boolean z14, String str, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m190236l(modifier, enumC21643f, enumC21643f2, enumC21639b, f14, f15, z14, str, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m190238n(Modifier modifier, EnumC21639b enumC21639b, float f14, float f15, float f16, Float f17, boolean z14, String str, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m190233i(modifier, enumC21639b, f14, f15, f16, f17, z14, str, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m190239o(Modifier modifier, EnumC21639b enumC21639b, float f14, float f15, float f16, Float f17, boolean z14, String str, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m190233i(modifier, enumC21639b, f14, f15, f16, f17, z14, str, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x029e  */
    /* JADX WARN: Removed duplicated region for block: B:90:? A[RETURN, SYNTHETIC] */
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m190240p(final int r24, androidx.compose.p019ui.Modifier r25, androidx.compose.runtime.InterfaceC3048a r26, final int r27, final int r28) {
        /*
            Method dump skipped, instructions count: 679
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: pq1.C60875j.m190240p(int, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: q */
    public static final Unit m190241q(int i14, Modifier modifier, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m190240p(i14, modifier, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:142:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0115  */
    /* renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m190242r(androidx.compose.p019ui.Modifier r18, dd3.EnumC21643f r19, dd3.EnumC21643f r20, dd3.EnumC21639b r21, java.lang.String r22, float r23, androidx.compose.p019ui.InterfaceC3070c.b r24, androidx.compose.runtime.InterfaceC3048a r25, final int r26, final int r27) {
        /*
            Method dump skipped, instructions count: 579
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: pq1.C60875j.m190242r(androidx.compose.ui.Modifier, dd3.f, dd3.f, dd3.b, java.lang.String, float, androidx.compose.ui.c$b, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: s */
    public static final Unit m190243s(Modifier modifier, EnumC21643f enumC21643f, EnumC21643f enumC21643f2, EnumC21639b enumC21639b, String str, float f14, InterfaceC3070c.b bVar, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m190242r(modifier, enumC21643f, enumC21643f2, enumC21639b, str, f14, bVar, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0149 A[LOOP:0: B:54:0x0147->B:55:0x0149, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:64:? A[RETURN, SYNTHETIC] */
    /* renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m190244t(final int r20, java.lang.String r21, androidx.compose.runtime.InterfaceC3048a r22, final int r23, final int r24) {
        /*
            Method dump skipped, instructions count: 367
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: pq1.C60875j.m190244t(int, java.lang.String, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: u */
    public static final Unit m190245u(int i14, String str, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m190244t(i14, str, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:47:? A[RETURN, SYNTHETIC] */
    /* renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m190246v(androidx.compose.p019ui.Modifier r20, java.lang.String r21, androidx.compose.runtime.InterfaceC3048a r22, final int r23, final int r24) {
        /*
            r0 = r23
            r1 = r24
            r2 = 961755711(0x39533a3f, float:2.0144226E-4)
            r3 = r22
            androidx.compose.runtime.a r14 = r3.mo12172C(r2)
            r3 = r1 & 1
            if (r3 == 0) goto L17
            r4 = r0 | 6
            r5 = r4
            r4 = r20
            goto L2b
        L17:
            r4 = r0 & 6
            if (r4 != 0) goto L28
            r4 = r20
            boolean r5 = r14.mo12268t(r4)
            if (r5 == 0) goto L25
            r5 = 4
            goto L26
        L25:
            r5 = 2
        L26:
            r5 = r5 | r0
            goto L2b
        L28:
            r4 = r20
            r5 = r0
        L2b:
            r6 = r1 & 2
            if (r6 == 0) goto L34
            r5 = r5 | 48
        L31:
            r7 = r21
            goto L46
        L34:
            r7 = r0 & 48
            if (r7 != 0) goto L31
            r7 = r21
            boolean r8 = r14.mo12268t(r7)
            if (r8 == 0) goto L43
            r8 = 32
            goto L45
        L43:
            r8 = 16
        L45:
            r5 = r5 | r8
        L46:
            r8 = r5 & 19
            r9 = 18
            if (r8 != r9) goto L58
            boolean r8 = r14.mo12229d()
            if (r8 != 0) goto L53
            goto L58
        L53:
            r14.mo12256p()
            r2 = r7
            goto Lb3
        L58:
            if (r3 == 0) goto L5d
            androidx.compose.ui.Modifier$Companion r3 = androidx.compose.p019ui.Modifier.INSTANCE
            goto L5e
        L5d:
            r3 = r4
        L5e:
            if (r6 == 0) goto L63
            java.lang.String r4 = "SkeletonVerticalListCard"
            goto L64
        L63:
            r4 = r7
        L64:
            boolean r6 = androidx.compose.runtime.C3049b.m12463J()
            if (r6 == 0) goto L70
            r6 = -1
            java.lang.String r7 = "com.eg.shareduicomponents.common.composable.egds.skeleton.SkeletonVerticalListCard (Skeletons.kt:279)"
            androidx.compose.runtime.C3049b.m12472S(r2, r5, r6, r7)
        L70:
            sb3.b r6 = sb3.EnumC68177b.f272713e
            sb3.c r7 = sb3.EnumC68178c.f272728e
            com.expediagroup.egds.tokens.c r2 = com.expediagroup.egds.tokens.C18518c.f60317a
            int r5 = com.expediagroup.egds.tokens.C18518c.f60318b
            float r2 = r2.m48199L4(r14, r5)
            androidx.compose.ui.Modifier r2 = androidx.compose.foundation.layout.C2043r1.m7574i(r3, r2)
            androidx.compose.ui.Modifier r2 = androidx.compose.p019ui.platform.C3519q2.m15206a(r2, r4)
            pq1.a r5 = pq1.C60866a.f242329a
            kotlin.jvm.functions.Function3 r13 = r5.m190219c()
            r16 = 6
            r17 = 996(0x3e4, float:1.396E-42)
            r5 = r3
            r3 = 0
            r8 = r5
            r5 = 0
            r9 = r8
            r8 = 0
            r10 = r9
            r9 = 0
            r11 = r10
            r10 = 0
            r12 = r11
            r11 = 0
            r15 = r12
            r12 = 0
            r18 = r15
            r15 = 27654(0x6c06, float:3.8752E-41)
            r19 = r4
            r4 = r2
            r2 = r19
            com.expediagroup.egds.components.core.composables.C18436j.m46020j(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            boolean r3 = androidx.compose.runtime.C3049b.m12463J()
            if (r3 == 0) goto Lb1
            androidx.compose.runtime.C3049b.m12471R()
        Lb1:
            r4 = r18
        Lb3:
            n0.i2 r3 = r14.mo12181F()
            if (r3 == 0) goto Lc1
            pq1.g r5 = new pq1.g
            r5.<init>()
            r3.mo12535a(r5)
        Lc1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: pq1.C60875j.m190246v(androidx.compose.ui.Modifier, java.lang.String, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: w */
    public static final Unit m190247w(Modifier modifier, String str, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m190246v(modifier, str, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
