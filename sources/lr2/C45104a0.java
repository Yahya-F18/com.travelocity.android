package lr2;

import android.content.Context;
import android.content.res.Resources;
import androidx.compose.material.C2722c3;
import androidx.compose.material.InterfaceC2710a3;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3073a;
import androidx.compose.p019ui.layout.C3343t0;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.C18376R;
import com.expediagroup.egds.tokens.C18525j;
import jr3.C37921a;
import ju3.C38171b;
import kotlin.C53512x1;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import kotlin.ranges.ClosedFloatingPointRange;
import lr2.C45104a0;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p396l2.C42769r;
import p396l2.InterfaceC42755d;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;

/* compiled from: TeamDualSlider.kt */
@Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u008b\u0001\u0010\u0012\u001a\u00020\u00042\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u001a\u0010\u0005\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u0000\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\r\u001a\u00020\t2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001a)\u0010\u0018\u001a\u00020\u00172\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0016\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0018\u0010\u0019\u001a;\u0010\u001a\u001a\u00020\u00172\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u00142\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0002¢\u0006\u0004\b\u001a\u0010\u001b\u001a#\u0010\u001d\u001a\u00020\u0004*\u00020\u001c2\u0006\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001d\u0010\u001e\u001a%\u0010 \u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0000¢\u0006\u0004\b \u0010!\u001a%\u0010$\u001a\u00020\"*\u00020\"2\u0006\u0010\r\u001a\u00020\t2\b\b\u0002\u0010#\u001a\u00020\u0001H\u0001¢\u0006\u0004\b$\u0010%¨\u0006'²\u0006\u000e\u0010&\u001a\u00020\u00108\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lkotlin/ranges/ClosedFloatingPointRange;", "", "valueRange", "Lkotlin/Function1;", "", "onValueRangeChange", "Lkotlin/Function0;", "onValueRangeChangeFinished", "sliderRangePosition", "", "visibleTicks", "Llr2/a;", "rangeSliderContentDescription", "enabled", "", "steps", "Ll2/h;", "minDistance", "b", "(Lkotlin/ranges/ClosedFloatingPointRange;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/ranges/ClosedFloatingPointRange;ZLlr2/a;ZIFLandroidx/compose/runtime/a;II)V", "Landroid/content/Context;", "context", "isEnabled", "", "l", "(Llr2/a;Landroid/content/Context;Z)Ljava/lang/String;", "m", "(Llr2/a;Landroid/content/Context;Lkotlin/ranges/ClosedFloatingPointRange;Lkotlin/ranges/ClosedFloatingPointRange;)Ljava/lang/String;", "Lv1/w;", "o", "(Lv1/w;ZLandroid/content/Context;)V", "value", "k", "(FLkotlin/ranges/ClosedFloatingPointRange;)I", "Landroidx/compose/ui/Modifier;", "disabledOpacity", "n", "(Landroidx/compose/ui/Modifier;ZFLandroidx/compose/runtime/a;II)Landroidx/compose/ui/Modifier;", "sliderWidth", "sort-and-filter_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: lr2.a0 */
/* loaded from: classes2.dex */
public final class C45104a0 {

    /* compiled from: TeamDualSlider.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: lr2.a0$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC42755d f181233d;

        /* renamed from: e */
        public final /* synthetic */ EGDSTeamRangeSliderContentDescription f181234e;

        /* renamed from: f */
        public final /* synthetic */ Context f181235f;

        /* renamed from: g */
        public final /* synthetic */ boolean f181236g;

        /* renamed from: h */
        public final /* synthetic */ ClosedFloatingPointRange<Float> f181237h;

        /* renamed from: i */
        public final /* synthetic */ ClosedFloatingPointRange<Float> f181238i;

        /* renamed from: j */
        public final /* synthetic */ String f181239j;

        /* renamed from: k */
        public final /* synthetic */ boolean f181240k;

        /* renamed from: l */
        public final /* synthetic */ float f181241l;

        /* renamed from: m */
        public final /* synthetic */ Function1<ClosedFloatingPointRange<Float>, Unit> f181242m;

        /* renamed from: n */
        public final /* synthetic */ int f181243n;

        /* renamed from: o */
        public final /* synthetic */ Function0<Unit> f181244o;

        /* renamed from: p */
        public final /* synthetic */ InterfaceC53449i1<C42759h> f181245p;

        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC42755d interfaceC42755d, EGDSTeamRangeSliderContentDescription eGDSTeamRangeSliderContentDescription, Context context, boolean z14, ClosedFloatingPointRange<Float> closedFloatingPointRange, ClosedFloatingPointRange<Float> closedFloatingPointRange2, String str, boolean z15, float f14, Function1<? super ClosedFloatingPointRange<Float>, Unit> function1, int i14, Function0<Unit> function0, InterfaceC53449i1<C42759h> interfaceC53449i1) {
            this.f181233d = interfaceC42755d;
            this.f181234e = eGDSTeamRangeSliderContentDescription;
            this.f181235f = context;
            this.f181236g = z14;
            this.f181237h = closedFloatingPointRange;
            this.f181238i = closedFloatingPointRange2;
            this.f181239j = str;
            this.f181240k = z15;
            this.f181241l = f14;
            this.f181242m = function1;
            this.f181243n = i14;
            this.f181244o = function0;
            this.f181245p = interfaceC53449i1;
        }

        /* renamed from: m */
        public static final Unit m142420m(InterfaceC42755d interfaceC42755d, InterfaceC53449i1 interfaceC53449i1, InterfaceC3348w coordinates) {
            Intrinsics.checkNotNullParameter(coordinates, "coordinates");
            if (C42759h.m134764r(C45104a0.m142403c(interfaceC53449i1), C42759h.m134762p(0))) {
                C45104a0.m142404d(interfaceC53449i1, interfaceC42755d.mo6764w(C42769r.m134846g(coordinates.mo14052b())));
            }
            return Unit.f159932a;
        }

        /* renamed from: n */
        public static final Unit m142421n(EGDSTeamRangeSliderContentDescription eGDSTeamRangeSliderContentDescription, boolean z14, Context context, ClosedFloatingPointRange closedFloatingPointRange, ClosedFloatingPointRange closedFloatingPointRange2, InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            if (eGDSTeamRangeSliderContentDescription != null) {
                C77035t.m241632d0(semantics, C45104a0.m142412l(eGDSTeamRangeSliderContentDescription, context, z14));
                C77035t.m241664t0(semantics, C45104a0.m142413m(eGDSTeamRangeSliderContentDescription, context, closedFloatingPointRange, closedFloatingPointRange2));
            }
            C45104a0.m142415o(semantics, z14, context);
            return Unit.f159932a;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: r */
        public static final Unit m142422r(float f14, Function1 function1, ClosedFloatingPointRange value) {
            Intrinsics.checkNotNullParameter(value, "value");
            if (((Number) value.mo123923k()).floatValue() - ((Number) value.getStart()).floatValue() >= f14 && function1 != null) {
                function1.invoke(value);
            }
            return Unit.f159932a;
        }

        /* renamed from: v */
        public static final Unit m142423v(Function0 function0) {
            if (function0 != null) {
                function0.invoke();
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m142424k(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        /* renamed from: k */
        public final void m142424k(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(2083395298, i14, -1, "com.eg.shareduicomponents.sortandfilter.teamPriceTextInput.EGDSTeamDualSlider.<anonymous>.<anonymous> (TeamDualSlider.kt:69)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            interfaceC3048a.mo12271u(1442910546);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f181233d);
            final InterfaceC42755d interfaceC42755d = this.f181233d;
            final InterfaceC53449i1<C42759h> interfaceC53449i1 = this.f181245p;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: lr2.w
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C45104a0.a.m142420m(interfaceC42755d, interfaceC53449i1, (InterfaceC3348w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM14150a = C3343t0.m14150a(companion, (Function1) objMo12199O);
            interfaceC3048a.mo12271u(1442921306);
            boolean zMo12268t2 = interfaceC3048a.mo12268t(this.f181234e) | interfaceC3048a.mo12203Q(this.f181235f) | interfaceC3048a.mo12274v(this.f181236g) | interfaceC3048a.mo12268t(this.f181237h) | interfaceC3048a.mo12268t(this.f181238i);
            final EGDSTeamRangeSliderContentDescription eGDSTeamRangeSliderContentDescription = this.f181234e;
            final boolean z14 = this.f181236g;
            final Context context = this.f181235f;
            final ClosedFloatingPointRange<Float> closedFloatingPointRange = this.f181237h;
            final ClosedFloatingPointRange<Float> closedFloatingPointRange2 = this.f181238i;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12268t2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: lr2.x
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C45104a0.a.m142421n(eGDSTeamRangeSliderContentDescription, z14, context, closedFloatingPointRange, closedFloatingPointRange2, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM15206a = C3519q2.m15206a(C77028m.m241497e(modifierM14150a, true, (Function1) objMo12199O2), this.f181239j);
            InterfaceC2710a3 interfaceC2710a3M142429e = C45105b.f181246a.m142429e(this.f181240k, interfaceC3048a, 48, 0);
            ClosedFloatingPointRange<Float> closedFloatingPointRange3 = this.f181237h;
            interfaceC3048a.mo12271u(1442948776);
            boolean zMo12277w = interfaceC3048a.mo12277w(this.f181241l) | interfaceC3048a.mo12268t(this.f181242m);
            final float f14 = this.f181241l;
            final Function1<ClosedFloatingPointRange<Float>, Unit> function1 = this.f181242m;
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (zMo12277w || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = new Function1() { // from class: lr2.y
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C45104a0.a.m142422r(f14, function1, (ClosedFloatingPointRange) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O3);
            }
            Function1 function12 = (Function1) objMo12199O3;
            interfaceC3048a.mo12262r();
            boolean z15 = this.f181236g;
            ClosedFloatingPointRange<Float> closedFloatingPointRange4 = this.f181238i;
            int i15 = this.f181243n;
            interfaceC3048a.mo12271u(1442957109);
            boolean zMo12268t3 = interfaceC3048a.mo12268t(this.f181244o);
            final Function0<Unit> function0 = this.f181244o;
            Object objMo12199O4 = interfaceC3048a.mo12199O();
            if (zMo12268t3 || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O4 = new Function0() { // from class: lr2.z
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C45104a0.a.m142423v(function0);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O4);
            }
            interfaceC3048a.mo12262r();
            C2722c3.m10698b(closedFloatingPointRange3, function12, modifierM15206a, z15, closedFloatingPointRange4, i15, (Function0) objMo12199O4, interfaceC2710a3M142429e, interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:155:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x011d  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m142402b(@org.jetbrains.annotations.NotNull final kotlin.ranges.ClosedFloatingPointRange<java.lang.Float> r24, final kotlin.jvm.functions.Function1<? super kotlin.ranges.ClosedFloatingPointRange<java.lang.Float>, kotlin.Unit> r25, final kotlin.jvm.functions.Function0<kotlin.Unit> r26, @org.jetbrains.annotations.NotNull final kotlin.ranges.ClosedFloatingPointRange<java.lang.Float> r27, boolean r28, lr2.EGDSTeamRangeSliderContentDescription r29, boolean r30, int r31, float r32, androidx.compose.runtime.InterfaceC3048a r33, final int r34, final int r35) {
        /*
            Method dump skipped, instructions count: 763
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: lr2.C45104a0.m142402b(kotlin.ranges.ClosedFloatingPointRange, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, kotlin.ranges.ClosedFloatingPointRange, boolean, lr2.a, boolean, int, float, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: c */
    public static final float m142403c(InterfaceC53449i1<C42759h> interfaceC53449i1) {
        return interfaceC53449i1.getValue().m134769v();
    }

    /* renamed from: d */
    public static final void m142404d(InterfaceC53449i1<C42759h> interfaceC53449i1, float f14) {
        interfaceC53449i1.setValue(C42759h.m134760k(f14));
    }

    /* renamed from: e */
    public static final Unit m142405e(ClosedFloatingPointRange closedFloatingPointRange, Function1 function1, Function0 function0, ClosedFloatingPointRange closedFloatingPointRange2, boolean z14, EGDSTeamRangeSliderContentDescription eGDSTeamRangeSliderContentDescription, boolean z15, int i14, float f14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m142402b(closedFloatingPointRange, function1, function0, closedFloatingPointRange2, z14, eGDSTeamRangeSliderContentDescription, z15, i14, f14, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final int m142411k(float f14, @NotNull ClosedFloatingPointRange<Float> valueRange) {
        Intrinsics.checkNotNullParameter(valueRange, "valueRange");
        float fFloatValue = valueRange.mo123923k().floatValue() - valueRange.getStart().floatValue() == 0.0f ? 0.0f : (f14 - valueRange.getStart().floatValue()) / (valueRange.mo123923k().floatValue() - valueRange.getStart().floatValue());
        float fM123978p = C41123b.m123978p(fFloatValue, 0.0f, 1.0f);
        if (fM123978p == 0.0f) {
            return 0;
        }
        if (fM123978p == 1.0f) {
            return 100;
        }
        return C41123b.m123979q(C38171b.m114355d(fFloatValue * 100), 1, 99);
    }

    /* renamed from: l */
    public static final String m142412l(EGDSTeamRangeSliderContentDescription eGDSTeamRangeSliderContentDescription, Context context, boolean z14) {
        String str;
        if (z14) {
            str = "";
        } else {
            str = ", " + C37921a.m113651c(context, C18376R.string.disabled_content_description);
        }
        return C37921a.m113651c(context, C18376R.string.range_slider_cont_desc_TEMPLATE).m113662l("slider_label", eGDSTeamRangeSliderContentDescription.getSliderLabel()).m113662l("disabled_string", str).m113657b().toString();
    }

    /* renamed from: m */
    public static final String m142413m(EGDSTeamRangeSliderContentDescription eGDSTeamRangeSliderContentDescription, Context context, ClosedFloatingPointRange<Float> closedFloatingPointRange, ClosedFloatingPointRange<Float> closedFloatingPointRange2) throws Resources.NotFoundException {
        String startValueInString = eGDSTeamRangeSliderContentDescription.getStartValueInString();
        String str = "";
        if (startValueInString == null) {
            Float startValueInFloat = eGDSTeamRangeSliderContentDescription.getStartValueInFloat();
            startValueInString = startValueInFloat != null ? startValueInFloat.toString() : null;
            if (startValueInString == null) {
                startValueInString = "";
            }
        }
        String endValueInString = eGDSTeamRangeSliderContentDescription.getEndValueInString();
        if (endValueInString == null) {
            Float endValueInFloat = eGDSTeamRangeSliderContentDescription.getEndValueInFloat();
            String string = endValueInFloat != null ? endValueInFloat.toString() : null;
            if (string != null) {
                str = string;
            }
        } else {
            str = endValueInString;
        }
        int iM142411k = m142411k(closedFloatingPointRange.getStart().floatValue(), closedFloatingPointRange2);
        int iM142411k2 = m142411k(closedFloatingPointRange.mo123923k().floatValue(), closedFloatingPointRange2);
        String string2 = context.getResources().getString(C18376R.string.template_percent, Integer.valueOf(iM142411k));
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String string3 = context.getResources().getString(C18376R.string.template_percent, Integer.valueOf(iM142411k2));
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        return C37921a.m113651c(context, C18376R.string.range_slider_state_desc_TEMPLATE).m113662l("start_percentage", string2).m113662l("start_value", startValueInString).m113662l("start_value_label", eGDSTeamRangeSliderContentDescription.getStartValueLabel()).m113662l("end_percentage", string3).m113662l("end_value", str).m113662l("end_value_label", eGDSTeamRangeSliderContentDescription.getEndValueLabel()).m113657b().toString();
    }

    @NotNull
    /* renamed from: n */
    public static final Modifier m142414n(@NotNull Modifier modifier, boolean z14, float f14, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        interfaceC3048a.mo12271u(470969426);
        if ((i15 & 2) != 0) {
            f14 = C18525j.f60330a.m48601i(interfaceC3048a, C18525j.f60331b);
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(470969426, i14, -1, "com.eg.shareduicomponents.sortandfilter.teamPriceTextInput.resolveAlpha (TeamDualSlider.kt:244)");
        }
        if (!z14) {
            modifier = C3073a.m12816a(modifier, f14);
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return modifier;
    }

    /* renamed from: o */
    public static final void m142415o(InterfaceC77038w interfaceC77038w, boolean z14, Context context) {
        if (z14) {
            return;
        }
        C77035t.m241664t0(interfaceC77038w, C37921a.m113651c(context, C18376R.string.disabled_content_description).toString());
    }
}
