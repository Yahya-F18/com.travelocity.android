package androidx.compose.material;

import androidx.compose.p019ui.graphics.Color;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.C53512x1;
import kotlin.C76914j;
import kotlin.C76927m0;
import kotlin.C76960v1;
import kotlin.C76969y1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC76931n0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: TextFieldImpl.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J¨\u0001\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\t2\u0006\u0010\f\u001a\u00020\u000b2`\u0010\u0016\u001a\\\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0012\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0013\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\u00150\rH\u0007ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0019²\u0006\f\u0010\u0011\u001a\u00020\u000e8\nX\u008a\u0084\u0002²\u0006\f\u0010\u0014\u001a\u00020\u000e8\nX\u008a\u0084\u0002²\u0006\f\u0010\u0012\u001a\u00020\u00068\nX\u008a\u0084\u0002²\u0006\f\u0010\u0013\u001a\u00020\u00068\nX\u008a\u0084\u0002"}, m122960d2 = {"Landroidx/compose/material/y3;", "", "<init>", "()V", "Landroidx/compose/material/s1;", "inputState", "Landroidx/compose/ui/graphics/Color;", "focusedTextStyleColor", "unfocusedTextStyleColor", "Lkotlin/Function1;", "contentColor", "", "showLabel", "Lkotlin/Function4;", "", "Lkotlin/ParameterName;", "name", "labelProgress", "labelTextStyleColor", "labelContentColor", "placeholderOpacity", "", "content", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/material/s1;JJLkotlin/jvm/functions/Function3;ZLkotlin/jvm/functions/Function6;Landroidx/compose/runtime/a;I)V", "material_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.material.y3 */
/* loaded from: classes.dex */
public final class C2842y3 {

    /* renamed from: a */
    @NotNull
    public static final C2842y3 f15976a = new C2842y3();

    /* compiled from: TextFieldImpl.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material.y3$a */
    public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: e */
        public final /* synthetic */ EnumC2810s1 f15978e;

        /* renamed from: f */
        public final /* synthetic */ long f15979f;

        /* renamed from: g */
        public final /* synthetic */ long f15980g;

        /* renamed from: h */
        public final /* synthetic */ Function3<EnumC2810s1, InterfaceC3048a, Integer, Color> f15981h;

        /* renamed from: i */
        public final /* synthetic */ boolean f15982i;

        /* renamed from: j */
        public final /* synthetic */ Function6<Float, Color, Color, Float, InterfaceC3048a, Integer, Unit> f15983j;

        /* renamed from: k */
        public final /* synthetic */ int f15984k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(EnumC2810s1 enumC2810s1, long j14, long j15, Function3<? super EnumC2810s1, ? super InterfaceC3048a, ? super Integer, Color> function3, boolean z14, Function6<? super Float, ? super Color, ? super Color, ? super Float, ? super InterfaceC3048a, ? super Integer, Unit> function6, int i14) {
            super(2);
            this.f15978e = enumC2810s1;
            this.f15979f = j14;
            this.f15980g = j15;
            this.f15981h = function3;
            this.f15982i = z14;
            this.f15983j = function6;
            this.f15984k = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C2842y3.this.m11363a(this.f15978e, this.f15979f, this.f15980g, this.f15981h, this.f15982i, this.f15983j, interfaceC3048a, C53512x1.m167679a(this.f15984k | 1));
        }
    }

    /* compiled from: TextFieldImpl.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u000b¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lv/v1$b;", "Landroidx/compose/material/s1;", "Lv/n0;", "Landroidx/compose/ui/graphics/Color;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lv/v1$b;Landroidx/compose/runtime/a;I)Lv/n0;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material.y3$b */
    public static final class b extends Lambda implements Function3<C76960v1.b<EnumC2810s1>, InterfaceC3048a, Integer, InterfaceC76931n0<Color>> {

        /* renamed from: d */
        public static final b f15985d = new b();

        public b() {
            super(3);
        }

        @NotNull
        /* renamed from: a */
        public final InterfaceC76931n0<Color> m11364a(@NotNull C76960v1.b<EnumC2810s1> bVar, InterfaceC3048a interfaceC3048a, int i14) {
            interfaceC3048a.mo12271u(-32667848);
            if (C3049b.m12463J()) {
                C3049b.m12472S(-32667848, i14, -1, "androidx.compose.material.TextFieldTransitionScope.Transition.<anonymous> (TextFieldImpl.kt:328)");
            }
            C76969y1 c76969y1M240974n = C76914j.m240974n(150, 0, null, 6, null);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return c76969y1M240974n;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ InterfaceC76931n0<Color> invoke(C76960v1.b<EnumC2810s1> bVar, InterfaceC3048a interfaceC3048a, Integer num) {
            return m11364a(bVar, interfaceC3048a, num.intValue());
        }
    }

    /* compiled from: TextFieldImpl.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u000b¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lv/v1$b;", "Landroidx/compose/material/s1;", "Lv/n0;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lv/v1$b;Landroidx/compose/runtime/a;I)Lv/n0;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material.y3$c */
    public static final class c extends Lambda implements Function3<C76960v1.b<EnumC2810s1>, InterfaceC3048a, Integer, InterfaceC76931n0<Float>> {

        /* renamed from: d */
        public static final c f15986d = new c();

        public c() {
            super(3);
        }

        @NotNull
        /* renamed from: a */
        public final InterfaceC76931n0<Float> m11365a(@NotNull C76960v1.b<EnumC2810s1> bVar, InterfaceC3048a interfaceC3048a, int i14) {
            interfaceC3048a.mo12271u(-611722692);
            if (C3049b.m12463J()) {
                C3049b.m12472S(-611722692, i14, -1, "androidx.compose.material.TextFieldTransitionScope.Transition.<anonymous> (TextFieldImpl.kt:280)");
            }
            C76969y1 c76969y1M240974n = C76914j.m240974n(150, 0, null, 6, null);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return c76969y1M240974n;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ InterfaceC76931n0<Float> invoke(C76960v1.b<EnumC2810s1> bVar, InterfaceC3048a interfaceC3048a, Integer num) {
            return m11365a(bVar, interfaceC3048a, num.intValue());
        }
    }

    /* compiled from: TextFieldImpl.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u000b¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lv/v1$b;", "Landroidx/compose/material/s1;", "Lv/n0;", "Landroidx/compose/ui/graphics/Color;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lv/v1$b;Landroidx/compose/runtime/a;I)Lv/n0;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material.y3$d */
    public static final class d extends Lambda implements Function3<C76960v1.b<EnumC2810s1>, InterfaceC3048a, Integer, InterfaceC76931n0<Color>> {

        /* renamed from: d */
        public static final d f15987d = new d();

        public d() {
            super(3);
        }

        @NotNull
        /* renamed from: a */
        public final InterfaceC76931n0<Color> m11366a(@NotNull C76960v1.b<EnumC2810s1> bVar, InterfaceC3048a interfaceC3048a, int i14) {
            interfaceC3048a.mo12271u(-130058045);
            if (C3049b.m12463J()) {
                C3049b.m12472S(-130058045, i14, -1, "androidx.compose.material.TextFieldTransitionScope.Transition.<anonymous> (TextFieldImpl.kt:318)");
            }
            C76969y1 c76969y1M240974n = C76914j.m240974n(150, 0, null, 6, null);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return c76969y1M240974n;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ InterfaceC76931n0<Color> invoke(C76960v1.b<EnumC2810s1> bVar, InterfaceC3048a interfaceC3048a, Integer num) {
            return m11366a(bVar, interfaceC3048a, num.intValue());
        }
    }

    /* compiled from: TextFieldImpl.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u000b¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lv/v1$b;", "Landroidx/compose/material/s1;", "Lv/n0;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lv/v1$b;Landroidx/compose/runtime/a;I)Lv/n0;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material.y3$e */
    public static final class e extends Lambda implements Function3<C76960v1.b<EnumC2810s1>, InterfaceC3048a, Integer, InterfaceC76931n0<Float>> {

        /* renamed from: d */
        public static final e f15988d = new e();

        public e() {
            super(3);
        }

        @NotNull
        /* renamed from: a */
        public final InterfaceC76931n0<Float> m11367a(@NotNull C76960v1.b<EnumC2810s1> bVar, InterfaceC3048a interfaceC3048a, int i14) {
            interfaceC3048a.mo12271u(-1079955085);
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1079955085, i14, -1, "androidx.compose.material.TextFieldTransitionScope.Transition.<anonymous> (TextFieldImpl.kt:292)");
            }
            EnumC2810s1 enumC2810s1 = EnumC2810s1.Focused;
            EnumC2810s1 enumC2810s12 = EnumC2810s1.UnfocusedEmpty;
            InterfaceC76931n0<Float> interfaceC76931n0M240974n = bVar.m241227a(enumC2810s1, enumC2810s12) ? C76914j.m240974n(67, 0, C76927m0.m241043e(), 2, null) : (bVar.m241227a(enumC2810s12, enumC2810s1) || bVar.m241227a(EnumC2810s1.UnfocusedNotEmpty, enumC2810s12)) ? C76914j.m240973m(83, 67, C76927m0.m241043e()) : C76914j.m240972l(0.0f, 0.0f, null, 7, null);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return interfaceC76931n0M240974n;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ InterfaceC76931n0<Float> invoke(C76960v1.b<EnumC2810s1> bVar, InterfaceC3048a interfaceC3048a, Integer num) {
            return m11367a(bVar, interfaceC3048a, num.intValue());
        }
    }

    /* compiled from: TextFieldImpl.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material.y3$f */
    public /* synthetic */ class f {

        /* renamed from: a */
        public static final /* synthetic */ int[] f15989a;

        static {
            int[] iArr = new int[EnumC2810s1.values().length];
            try {
                iArr[EnumC2810s1.Focused.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC2810s1.UnfocusedEmpty.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC2810s1.UnfocusedNotEmpty.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f15989a = iArr;
        }
    }

    /* renamed from: b */
    public static final float m11359b(InterfaceC53426d3<Float> interfaceC53426d3) {
        return interfaceC53426d3.getValue().floatValue();
    }

    /* renamed from: c */
    public static final float m11360c(InterfaceC53426d3<Float> interfaceC53426d3) {
        return interfaceC53426d3.getValue().floatValue();
    }

    /* renamed from: d */
    public static final long m11361d(InterfaceC53426d3<Color> interfaceC53426d3) {
        return interfaceC53426d3.getValue().getValue();
    }

    /* renamed from: e */
    public static final long m11362e(InterfaceC53426d3<Color> interfaceC53426d3) {
        return interfaceC53426d3.getValue().getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0270  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x02b3  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x030b  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0393  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x018e  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m11363a(@org.jetbrains.annotations.NotNull androidx.compose.material.EnumC2810s1 r26, long r27, long r29, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function3<? super androidx.compose.material.EnumC2810s1, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, androidx.compose.p019ui.graphics.Color> r31, boolean r32, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function6<? super java.lang.Float, ? super androidx.compose.p019ui.graphics.Color, ? super androidx.compose.p019ui.graphics.Color, ? super java.lang.Float, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r33, androidx.compose.runtime.InterfaceC3048a r34, int r35) {
        /*
            Method dump skipped, instructions count: 945
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.C2842y3.m11363a(androidx.compose.material.s1, long, long, kotlin.jvm.functions.Function3, boolean, kotlin.jvm.functions.Function6, androidx.compose.runtime.a, int):void");
    }
}
