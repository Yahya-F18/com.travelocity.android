package androidx.compose.material3;

import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.material3.internal.C2968s;
import androidx.compose.p019ui.layout.AbstractC3298c1;
import androidx.compose.p019ui.layout.C3352y;
import androidx.compose.p019ui.layout.InterfaceC3318j0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3324l0;
import androidx.compose.p019ui.layout.InterfaceC3327m0;
import androidx.compose.p019ui.layout.InterfaceC3338r;
import androidx.compose.p019ui.layout.InterfaceC3340s;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.FareFinderTestTags;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21067m;
import p165d1.C21068n;
import p396l2.C42753b;
import p396l2.C42754c;
import p437n2.C53612b;

/* compiled from: OutlinedTextField.kt */
@Metadata(m122959d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001JC\u0010\n\u001a\u00020\u0006*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0007\u001a\u00020\u00062\u0018\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJC\u0010\r\u001a\u00020\u0006*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\f\u001a\u00020\u00062\u0018\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\bH\u0002¢\u0006\u0004\b\r\u0010\u000bJ,\u0010\u0013\u001a\u00020\u0012*\u00020\u000e2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00032\u0006\u0010\u0011\u001a\u00020\u0010H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014J)\u0010\u0015\u001a\u00020\u0006*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J)\u0010\u0017\u001a\u00020\u0006*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0017\u0010\u0016J)\u0010\u0018\u001a\u00020\u0006*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0018\u0010\u0016J)\u0010\u0019\u001a\u00020\u0006*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0019\u0010\u0016R \u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001c0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010#\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010&\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010%R\u0014\u0010)\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010(\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006*"}, m122960d2 = {"Landroidx/compose/material3/OutlinedTextFieldMeasurePolicy;", "Landroidx/compose/ui/layout/k0;", "Landroidx/compose/ui/layout/s;", "", "Landroidx/compose/ui/layout/r;", "measurables", "", OTUXParamsKeys.OT_UX_HEIGHT, "Lkotlin/Function2;", "intrinsicMeasurer", "j", "(Landroidx/compose/ui/layout/s;Ljava/util/List;ILkotlin/jvm/functions/Function2;)I", OTUXParamsKeys.OT_UX_WIDTH, "i", "Landroidx/compose/ui/layout/m0;", "Landroidx/compose/ui/layout/j0;", "Ll2/b;", "constraints", "Landroidx/compose/ui/layout/l0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/layout/m0;Ljava/util/List;J)Landroidx/compose/ui/layout/l0;", PhoneLaunchActivity.TAG, "(Landroidx/compose/ui/layout/s;Ljava/util/List;I)I", "d", "h", "e", "Lkotlin/Function1;", "Ld1/m;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lkotlin/jvm/functions/Function1;", "onLabelMeasured", "", "b", "Z", "singleLine", "", "F", "animationProgress", "Landroidx/compose/foundation/layout/f1;", "Landroidx/compose/foundation/layout/f1;", "paddingValues", "material3_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes.dex */
final class OutlinedTextFieldMeasurePolicy implements InterfaceC3321k0 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Function1<C21067m, Unit> onLabelMeasured;

    /* renamed from: b, reason: from kotlin metadata */
    public final boolean singleLine;

    /* renamed from: c, reason: from kotlin metadata */
    public final float animationProgress;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC2006f1 paddingValues;

    /* compiled from: OutlinedTextField.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Landroidx/compose/ui/layout/r;", "intrinsicMeasurable", "", "w", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/r;I)Ljava/lang/Integer;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material3.OutlinedTextFieldMeasurePolicy$a */
    public static final class C2860a extends Lambda implements Function2<InterfaceC3338r, Integer, Integer> {

        /* renamed from: d */
        public static final C2860a f16081d = new C2860a();

        public C2860a() {
            super(2);
        }

        @NotNull
        /* renamed from: a */
        public final Integer m11413a(@NotNull InterfaceC3338r interfaceC3338r, int i14) {
            return Integer.valueOf(interfaceC3338r.mo14136o0(i14));
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Integer invoke(InterfaceC3338r interfaceC3338r, Integer num) {
            return m11413a(interfaceC3338r, num.intValue());
        }
    }

    /* compiled from: OutlinedTextField.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Landroidx/compose/ui/layout/r;", "intrinsicMeasurable", "", "h", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/r;I)Ljava/lang/Integer;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material3.OutlinedTextFieldMeasurePolicy$b */
    public static final class C2861b extends Lambda implements Function2<InterfaceC3338r, Integer, Integer> {

        /* renamed from: d */
        public static final C2861b f16082d = new C2861b();

        public C2861b() {
            super(2);
        }

        @NotNull
        /* renamed from: a */
        public final Integer m11414a(@NotNull InterfaceC3338r interfaceC3338r, int i14) {
            return Integer.valueOf(interfaceC3338r.mo14134W0(i14));
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Integer invoke(InterfaceC3338r interfaceC3338r, Integer num) {
            return m11414a(interfaceC3338r, num.intValue());
        }
    }

    /* compiled from: OutlinedTextField.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/layout/c1$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/c1$a;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material3.OutlinedTextFieldMeasurePolicy$c */
    public static final class C2862c extends Lambda implements Function1<AbstractC3298c1.a, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f16083d;

        /* renamed from: e */
        public final /* synthetic */ int f16084e;

        /* renamed from: f */
        public final /* synthetic */ AbstractC3298c1 f16085f;

        /* renamed from: g */
        public final /* synthetic */ AbstractC3298c1 f16086g;

        /* renamed from: h */
        public final /* synthetic */ AbstractC3298c1 f16087h;

        /* renamed from: i */
        public final /* synthetic */ AbstractC3298c1 f16088i;

        /* renamed from: j */
        public final /* synthetic */ AbstractC3298c1 f16089j;

        /* renamed from: k */
        public final /* synthetic */ AbstractC3298c1 f16090k;

        /* renamed from: l */
        public final /* synthetic */ AbstractC3298c1 f16091l;

        /* renamed from: m */
        public final /* synthetic */ AbstractC3298c1 f16092m;

        /* renamed from: n */
        public final /* synthetic */ AbstractC3298c1 f16093n;

        /* renamed from: o */
        public final /* synthetic */ OutlinedTextFieldMeasurePolicy f16094o;

        /* renamed from: p */
        public final /* synthetic */ InterfaceC3327m0 f16095p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2862c(int i14, int i15, AbstractC3298c1 abstractC3298c1, AbstractC3298c1 abstractC3298c12, AbstractC3298c1 abstractC3298c13, AbstractC3298c1 abstractC3298c14, AbstractC3298c1 abstractC3298c15, AbstractC3298c1 abstractC3298c16, AbstractC3298c1 abstractC3298c17, AbstractC3298c1 abstractC3298c18, AbstractC3298c1 abstractC3298c19, OutlinedTextFieldMeasurePolicy outlinedTextFieldMeasurePolicy, InterfaceC3327m0 interfaceC3327m0) {
            super(1);
            this.f16083d = i14;
            this.f16084e = i15;
            this.f16085f = abstractC3298c1;
            this.f16086g = abstractC3298c12;
            this.f16087h = abstractC3298c13;
            this.f16088i = abstractC3298c14;
            this.f16089j = abstractC3298c15;
            this.f16090k = abstractC3298c16;
            this.f16091l = abstractC3298c17;
            this.f16092m = abstractC3298c18;
            this.f16093n = abstractC3298c19;
            this.f16094o = outlinedTextFieldMeasurePolicy;
            this.f16095p = interfaceC3327m0;
        }

        /* renamed from: a */
        public final void m11415a(@NotNull AbstractC3298c1.a aVar) {
            C2941g0.m11767g(aVar, this.f16083d, this.f16084e, this.f16085f, this.f16086g, this.f16087h, this.f16088i, this.f16089j, this.f16090k, this.f16091l, this.f16092m, this.f16093n, this.f16094o.animationProgress, this.f16094o.singleLine, this.f16095p.getDensity(), this.f16095p.getLayoutDirection(), this.f16094o.paddingValues);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC3298c1.a aVar) {
            m11415a(aVar);
            return Unit.f159932a;
        }
    }

    /* compiled from: OutlinedTextField.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Landroidx/compose/ui/layout/r;", "intrinsicMeasurable", "", "w", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/r;I)Ljava/lang/Integer;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material3.OutlinedTextFieldMeasurePolicy$d */
    public static final class C2863d extends Lambda implements Function2<InterfaceC3338r, Integer, Integer> {

        /* renamed from: d */
        public static final C2863d f16096d = new C2863d();

        public C2863d() {
            super(2);
        }

        @NotNull
        /* renamed from: a */
        public final Integer m11416a(@NotNull InterfaceC3338r interfaceC3338r, int i14) {
            return Integer.valueOf(interfaceC3338r.mo14132I0(i14));
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Integer invoke(InterfaceC3338r interfaceC3338r, Integer num) {
            return m11416a(interfaceC3338r, num.intValue());
        }
    }

    /* compiled from: OutlinedTextField.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Landroidx/compose/ui/layout/r;", "intrinsicMeasurable", "", "h", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/r;I)Ljava/lang/Integer;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material3.OutlinedTextFieldMeasurePolicy$e */
    public static final class C2864e extends Lambda implements Function2<InterfaceC3338r, Integer, Integer> {

        /* renamed from: d */
        public static final C2864e f16097d = new C2864e();

        public C2864e() {
            super(2);
        }

        @NotNull
        /* renamed from: a */
        public final Integer m11417a(@NotNull InterfaceC3338r interfaceC3338r, int i14) {
            return Integer.valueOf(interfaceC3338r.mo14133R0(i14));
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Integer invoke(InterfaceC3338r interfaceC3338r, Integer num) {
            return m11417a(interfaceC3338r, num.intValue());
        }
    }

    /* renamed from: i */
    private final int m11411i(InterfaceC3340s interfaceC3340s, List<? extends InterfaceC3338r> list, int i14, Function2<? super InterfaceC3338r, ? super Integer, Integer> function2) {
        InterfaceC3338r interfaceC3338r;
        int iM11769i;
        int iIntValue;
        InterfaceC3338r interfaceC3338r2;
        int iIntValue2;
        InterfaceC3338r interfaceC3338r3;
        InterfaceC3338r interfaceC3338r4;
        int iIntValue3;
        InterfaceC3338r interfaceC3338r5;
        int i15;
        InterfaceC3338r interfaceC3338r6;
        InterfaceC3338r interfaceC3338r7;
        int size = list.size();
        int i16 = 0;
        while (true) {
            if (i16 >= size) {
                interfaceC3338r = null;
                break;
            }
            interfaceC3338r = list.get(i16);
            if (Intrinsics.m123810e(C2968s.m11881b(interfaceC3338r), "Leading")) {
                break;
            }
            i16++;
        }
        InterfaceC3338r interfaceC3338r8 = interfaceC3338r;
        if (interfaceC3338r8 != null) {
            iM11769i = C2941g0.m11769i(i14, interfaceC3338r8.mo14134W0(Integer.MAX_VALUE));
            iIntValue = function2.invoke(interfaceC3338r8, Integer.valueOf(i14)).intValue();
        } else {
            iM11769i = i14;
            iIntValue = 0;
        }
        int size2 = list.size();
        int i17 = 0;
        while (true) {
            if (i17 >= size2) {
                interfaceC3338r2 = null;
                break;
            }
            interfaceC3338r2 = list.get(i17);
            if (Intrinsics.m123810e(C2968s.m11881b(interfaceC3338r2), "Trailing")) {
                break;
            }
            i17++;
        }
        InterfaceC3338r interfaceC3338r9 = interfaceC3338r2;
        if (interfaceC3338r9 != null) {
            iM11769i = C2941g0.m11769i(iM11769i, interfaceC3338r9.mo14134W0(Integer.MAX_VALUE));
            iIntValue2 = function2.invoke(interfaceC3338r9, Integer.valueOf(i14)).intValue();
        } else {
            iIntValue2 = 0;
        }
        int size3 = list.size();
        int i18 = 0;
        while (true) {
            if (i18 >= size3) {
                interfaceC3338r3 = null;
                break;
            }
            interfaceC3338r3 = list.get(i18);
            if (Intrinsics.m123810e(C2968s.m11881b(interfaceC3338r3), "Label")) {
                break;
            }
            i18++;
        }
        InterfaceC3338r interfaceC3338r10 = interfaceC3338r3;
        int iIntValue4 = interfaceC3338r10 != null ? function2.invoke(interfaceC3338r10, Integer.valueOf(C53612b.m168074c(iM11769i, i14, this.animationProgress))).intValue() : 0;
        int size4 = list.size();
        int i19 = 0;
        while (true) {
            if (i19 >= size4) {
                interfaceC3338r4 = null;
                break;
            }
            interfaceC3338r4 = list.get(i19);
            if (Intrinsics.m123810e(C2968s.m11881b(interfaceC3338r4), "Prefix")) {
                break;
            }
            i19++;
        }
        InterfaceC3338r interfaceC3338r11 = interfaceC3338r4;
        if (interfaceC3338r11 != null) {
            iIntValue3 = function2.invoke(interfaceC3338r11, Integer.valueOf(iM11769i)).intValue();
            iM11769i = C2941g0.m11769i(iM11769i, interfaceC3338r11.mo14134W0(Integer.MAX_VALUE));
        } else {
            iIntValue3 = 0;
        }
        int size5 = list.size();
        int i24 = 0;
        while (true) {
            if (i24 >= size5) {
                interfaceC3338r5 = null;
                break;
            }
            interfaceC3338r5 = list.get(i24);
            if (Intrinsics.m123810e(C2968s.m11881b(interfaceC3338r5), "Suffix")) {
                break;
            }
            i24++;
        }
        InterfaceC3338r interfaceC3338r12 = interfaceC3338r5;
        if (interfaceC3338r12 != null) {
            int iIntValue5 = function2.invoke(interfaceC3338r12, Integer.valueOf(iM11769i)).intValue();
            iM11769i = C2941g0.m11769i(iM11769i, interfaceC3338r12.mo14134W0(Integer.MAX_VALUE));
            i15 = iIntValue5;
        } else {
            i15 = 0;
        }
        int size6 = list.size();
        for (int i25 = 0; i25 < size6; i25++) {
            InterfaceC3338r interfaceC3338r13 = list.get(i25);
            if (Intrinsics.m123810e(C2968s.m11881b(interfaceC3338r13), "TextField")) {
                int iIntValue6 = function2.invoke(interfaceC3338r13, Integer.valueOf(iM11769i)).intValue();
                int size7 = list.size();
                int i26 = 0;
                while (true) {
                    if (i26 >= size7) {
                        interfaceC3338r6 = null;
                        break;
                    }
                    interfaceC3338r6 = list.get(i26);
                    if (Intrinsics.m123810e(C2968s.m11881b(interfaceC3338r6), "Hint")) {
                        break;
                    }
                    i26++;
                }
                InterfaceC3338r interfaceC3338r14 = interfaceC3338r6;
                int iIntValue7 = interfaceC3338r14 != null ? function2.invoke(interfaceC3338r14, Integer.valueOf(iM11769i)).intValue() : 0;
                int size8 = list.size();
                int i27 = 0;
                while (true) {
                    if (i27 >= size8) {
                        interfaceC3338r7 = null;
                        break;
                    }
                    InterfaceC3338r interfaceC3338r15 = list.get(i27);
                    if (Intrinsics.m123810e(C2968s.m11881b(interfaceC3338r15), "Supporting")) {
                        interfaceC3338r7 = interfaceC3338r15;
                        break;
                    }
                    i27++;
                }
                InterfaceC3338r interfaceC3338r16 = interfaceC3338r7;
                return C2941g0.m11765e(iIntValue, iIntValue2, iIntValue3, i15, iIntValue6, iIntValue4, iIntValue7, interfaceC3338r16 != null ? function2.invoke(interfaceC3338r16, Integer.valueOf(i14)).intValue() : 0, this.animationProgress, C2968s.m11883d(), interfaceC3340s.getDensity(), this.paddingValues);
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    /* renamed from: j */
    private final int m11412j(InterfaceC3340s interfaceC3340s, List<? extends InterfaceC3338r> list, int i14, Function2<? super InterfaceC3338r, ? super Integer, Integer> function2) {
        InterfaceC3338r interfaceC3338r;
        InterfaceC3338r interfaceC3338r2;
        InterfaceC3338r interfaceC3338r3;
        InterfaceC3338r interfaceC3338r4;
        InterfaceC3338r interfaceC3338r5;
        InterfaceC3338r interfaceC3338r6;
        int size = list.size();
        for (int i15 = 0; i15 < size; i15++) {
            InterfaceC3338r interfaceC3338r7 = list.get(i15);
            if (Intrinsics.m123810e(C2968s.m11881b(interfaceC3338r7), "TextField")) {
                int iIntValue = function2.invoke(interfaceC3338r7, Integer.valueOf(i14)).intValue();
                int size2 = list.size();
                int i16 = 0;
                while (true) {
                    interfaceC3338r = null;
                    if (i16 >= size2) {
                        interfaceC3338r2 = null;
                        break;
                    }
                    interfaceC3338r2 = list.get(i16);
                    if (Intrinsics.m123810e(C2968s.m11881b(interfaceC3338r2), "Label")) {
                        break;
                    }
                    i16++;
                }
                InterfaceC3338r interfaceC3338r8 = interfaceC3338r2;
                int iIntValue2 = interfaceC3338r8 != null ? function2.invoke(interfaceC3338r8, Integer.valueOf(i14)).intValue() : 0;
                int size3 = list.size();
                int i17 = 0;
                while (true) {
                    if (i17 >= size3) {
                        interfaceC3338r3 = null;
                        break;
                    }
                    interfaceC3338r3 = list.get(i17);
                    if (Intrinsics.m123810e(C2968s.m11881b(interfaceC3338r3), "Trailing")) {
                        break;
                    }
                    i17++;
                }
                InterfaceC3338r interfaceC3338r9 = interfaceC3338r3;
                int iIntValue3 = interfaceC3338r9 != null ? function2.invoke(interfaceC3338r9, Integer.valueOf(i14)).intValue() : 0;
                int size4 = list.size();
                int i18 = 0;
                while (true) {
                    if (i18 >= size4) {
                        interfaceC3338r4 = null;
                        break;
                    }
                    interfaceC3338r4 = list.get(i18);
                    if (Intrinsics.m123810e(C2968s.m11881b(interfaceC3338r4), "Leading")) {
                        break;
                    }
                    i18++;
                }
                InterfaceC3338r interfaceC3338r10 = interfaceC3338r4;
                int iIntValue4 = interfaceC3338r10 != null ? function2.invoke(interfaceC3338r10, Integer.valueOf(i14)).intValue() : 0;
                int size5 = list.size();
                int i19 = 0;
                while (true) {
                    if (i19 >= size5) {
                        interfaceC3338r5 = null;
                        break;
                    }
                    interfaceC3338r5 = list.get(i19);
                    if (Intrinsics.m123810e(C2968s.m11881b(interfaceC3338r5), "Prefix")) {
                        break;
                    }
                    i19++;
                }
                InterfaceC3338r interfaceC3338r11 = interfaceC3338r5;
                int iIntValue5 = interfaceC3338r11 != null ? function2.invoke(interfaceC3338r11, Integer.valueOf(i14)).intValue() : 0;
                int size6 = list.size();
                int i24 = 0;
                while (true) {
                    if (i24 >= size6) {
                        interfaceC3338r6 = null;
                        break;
                    }
                    interfaceC3338r6 = list.get(i24);
                    if (Intrinsics.m123810e(C2968s.m11881b(interfaceC3338r6), "Suffix")) {
                        break;
                    }
                    i24++;
                }
                InterfaceC3338r interfaceC3338r12 = interfaceC3338r6;
                int iIntValue6 = interfaceC3338r12 != null ? function2.invoke(interfaceC3338r12, Integer.valueOf(i14)).intValue() : 0;
                int size7 = list.size();
                int i25 = 0;
                while (true) {
                    if (i25 >= size7) {
                        break;
                    }
                    InterfaceC3338r interfaceC3338r13 = list.get(i25);
                    if (Intrinsics.m123810e(C2968s.m11881b(interfaceC3338r13), "Hint")) {
                        interfaceC3338r = interfaceC3338r13;
                        break;
                    }
                    i25++;
                }
                InterfaceC3338r interfaceC3338r14 = interfaceC3338r;
                return C2941g0.m11766f(iIntValue4, iIntValue3, iIntValue5, iIntValue6, iIntValue, iIntValue2, interfaceC3338r14 != null ? function2.invoke(interfaceC3338r14, Integer.valueOf(i14)).intValue() : 0, this.animationProgress, C2968s.m11883d(), interfaceC3340s.getDensity(), this.paddingValues);
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3321k0
    @NotNull
    /* renamed from: c */
    public InterfaceC3324l0 mo6306c(@NotNull InterfaceC3327m0 interfaceC3327m0, @NotNull List<? extends InterfaceC3318j0> list, long j14) {
        InterfaceC3318j0 interfaceC3318j0;
        InterfaceC3318j0 interfaceC3318j02;
        InterfaceC3318j0 interfaceC3318j03;
        InterfaceC3318j0 interfaceC3318j04;
        AbstractC3298c1 abstractC3298c1;
        InterfaceC3318j0 interfaceC3318j05;
        InterfaceC3318j0 interfaceC3318j06;
        InterfaceC3318j0 interfaceC3318j07;
        OutlinedTextFieldMeasurePolicy outlinedTextFieldMeasurePolicy = this;
        InterfaceC3327m0 interfaceC3327m02 = interfaceC3327m0;
        int iMo6757S0 = interfaceC3327m02.mo6757S0(outlinedTextFieldMeasurePolicy.paddingValues.getBottom());
        long jM134719d = C42753b.m134719d(j14, 0, 0, 0, 0, 10, null);
        int size = list.size();
        int i14 = 0;
        while (true) {
            if (i14 >= size) {
                interfaceC3318j0 = null;
                break;
            }
            interfaceC3318j0 = list.get(i14);
            if (Intrinsics.m123810e(C3352y.m14164a(interfaceC3318j0), "Leading")) {
                break;
            }
            i14++;
        }
        InterfaceC3318j0 interfaceC3318j08 = interfaceC3318j0;
        AbstractC3298c1 abstractC3298c1Mo14089Y0 = interfaceC3318j08 != null ? interfaceC3318j08.mo14089Y0(jM134719d) : null;
        int iM11885f = C2968s.m11885f(abstractC3298c1Mo14089Y0);
        int iMax = Math.max(0, C2968s.m11884e(abstractC3298c1Mo14089Y0));
        int size2 = list.size();
        int i15 = 0;
        while (true) {
            if (i15 >= size2) {
                interfaceC3318j02 = null;
                break;
            }
            interfaceC3318j02 = list.get(i15);
            if (Intrinsics.m123810e(C3352y.m14164a(interfaceC3318j02), "Trailing")) {
                break;
            }
            i15++;
        }
        InterfaceC3318j0 interfaceC3318j09 = interfaceC3318j02;
        AbstractC3298c1 abstractC3298c1Mo14089Y02 = interfaceC3318j09 != null ? interfaceC3318j09.mo14089Y0(C42754c.m134754p(jM134719d, -iM11885f, 0, 2, null)) : null;
        int iM11885f2 = iM11885f + C2968s.m11885f(abstractC3298c1Mo14089Y02);
        int iMax2 = Math.max(iMax, C2968s.m11884e(abstractC3298c1Mo14089Y02));
        int size3 = list.size();
        int i16 = 0;
        while (true) {
            if (i16 >= size3) {
                interfaceC3318j03 = null;
                break;
            }
            interfaceC3318j03 = list.get(i16);
            if (Intrinsics.m123810e(C3352y.m14164a(interfaceC3318j03), "Prefix")) {
                break;
            }
            i16++;
        }
        InterfaceC3318j0 interfaceC3318j010 = interfaceC3318j03;
        AbstractC3298c1 abstractC3298c1Mo14089Y03 = interfaceC3318j010 != null ? interfaceC3318j010.mo14089Y0(C42754c.m134754p(jM134719d, -iM11885f2, 0, 2, null)) : null;
        int iM11885f3 = iM11885f2 + C2968s.m11885f(abstractC3298c1Mo14089Y03);
        int iMax3 = Math.max(iMax2, C2968s.m11884e(abstractC3298c1Mo14089Y03));
        int size4 = list.size();
        int i17 = 0;
        while (true) {
            if (i17 >= size4) {
                interfaceC3318j04 = null;
                break;
            }
            interfaceC3318j04 = list.get(i17);
            if (Intrinsics.m123810e(C3352y.m14164a(interfaceC3318j04), "Suffix")) {
                break;
            }
            i17++;
        }
        InterfaceC3318j0 interfaceC3318j011 = interfaceC3318j04;
        AbstractC3298c1 abstractC3298c1Mo14089Y04 = interfaceC3318j011 != null ? interfaceC3318j011.mo14089Y0(C42754c.m134754p(jM134719d, -iM11885f3, 0, 2, null)) : null;
        int iM11885f4 = iM11885f3 + C2968s.m11885f(abstractC3298c1Mo14089Y04);
        int iMax4 = Math.max(iMax3, C2968s.m11884e(abstractC3298c1Mo14089Y04));
        int iMo6757S02 = interfaceC3327m02.mo6757S0(outlinedTextFieldMeasurePolicy.paddingValues.mo7410b(interfaceC3327m02.getLayoutDirection())) + interfaceC3327m02.mo6757S0(outlinedTextFieldMeasurePolicy.paddingValues.mo7411c(interfaceC3327m02.getLayoutDirection()));
        int i18 = -iM11885f4;
        int i19 = -iMo6757S0;
        long jM134753o = C42754c.m134753o(jM134719d, C53612b.m168074c(i18 - iMo6757S02, -iMo6757S02, outlinedTextFieldMeasurePolicy.animationProgress), i19);
        int size5 = list.size();
        int i24 = 0;
        while (true) {
            if (i24 >= size5) {
                abstractC3298c1 = abstractC3298c1Mo14089Y0;
                interfaceC3318j05 = null;
                break;
            }
            interfaceC3318j05 = list.get(i24);
            int i25 = i24;
            abstractC3298c1 = abstractC3298c1Mo14089Y0;
            if (Intrinsics.m123810e(C3352y.m14164a(interfaceC3318j05), "Label")) {
                break;
            }
            i24 = i25 + 1;
            abstractC3298c1Mo14089Y0 = abstractC3298c1;
        }
        InterfaceC3318j0 interfaceC3318j012 = interfaceC3318j05;
        AbstractC3298c1 abstractC3298c1Mo14089Y05 = interfaceC3318j012 != null ? interfaceC3318j012.mo14089Y0(jM134753o) : null;
        outlinedTextFieldMeasurePolicy.onLabelMeasured.invoke(C21067m.m61962c(abstractC3298c1Mo14089Y05 != null ? C21068n.m61976a(abstractC3298c1Mo14089Y05.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), abstractC3298c1Mo14089Y05.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String()) : C21067m.INSTANCE.m61975b()));
        int size6 = list.size();
        int i26 = 0;
        while (true) {
            if (i26 >= size6) {
                interfaceC3318j06 = null;
                break;
            }
            interfaceC3318j06 = list.get(i26);
            int i27 = size6;
            if (Intrinsics.m123810e(C3352y.m14164a(interfaceC3318j06), "Supporting")) {
                break;
            }
            i26++;
            size6 = i27;
        }
        InterfaceC3318j0 interfaceC3318j013 = interfaceC3318j06;
        int iMo14132I0 = interfaceC3318j013 != null ? interfaceC3318j013.mo14132I0(C42753b.m134729n(j14)) : 0;
        int iMax5 = Math.max(C2968s.m11884e(abstractC3298c1Mo14089Y05) / 2, interfaceC3327m02.mo6757S0(outlinedTextFieldMeasurePolicy.paddingValues.getTop()));
        long jM134719d2 = C42753b.m134719d(C42754c.m134753o(j14, i18, (i19 - iMax5) - iMo14132I0), 0, 0, 0, 0, 11, null);
        int size7 = list.size();
        AbstractC3298c1 abstractC3298c12 = abstractC3298c1Mo14089Y03;
        int i28 = 0;
        while (i28 < size7) {
            int i29 = size7;
            InterfaceC3318j0 interfaceC3318j014 = list.get(i28);
            AbstractC3298c1 abstractC3298c13 = abstractC3298c1Mo14089Y04;
            AbstractC3298c1 abstractC3298c14 = abstractC3298c1Mo14089Y02;
            if (Intrinsics.m123810e(C3352y.m14164a(interfaceC3318j014), "TextField")) {
                AbstractC3298c1 abstractC3298c1Mo14089Y06 = interfaceC3318j014.mo14089Y0(jM134719d2);
                long jM134719d3 = C42753b.m134719d(jM134719d2, 0, 0, 0, 0, 14, null);
                int size8 = list.size();
                int i34 = 0;
                while (true) {
                    if (i34 >= size8) {
                        interfaceC3318j07 = null;
                        break;
                    }
                    interfaceC3318j07 = list.get(i34);
                    int i35 = size8;
                    int i36 = i34;
                    if (Intrinsics.m123810e(C3352y.m14164a(interfaceC3318j07), "Hint")) {
                        break;
                    }
                    i34 = i36 + 1;
                    size8 = i35;
                }
                InterfaceC3318j0 interfaceC3318j015 = interfaceC3318j07;
                AbstractC3298c1 abstractC3298c1Mo14089Y07 = interfaceC3318j015 != null ? interfaceC3318j015.mo14089Y0(jM134719d3) : null;
                int iMax6 = Math.max(iMax4, Math.max(C2968s.m11884e(abstractC3298c1Mo14089Y06), C2968s.m11884e(abstractC3298c1Mo14089Y07)) + iMax5 + iMo6757S0);
                int iM11766f = C2941g0.m11766f(C2968s.m11885f(abstractC3298c1), C2968s.m11885f(abstractC3298c14), C2968s.m11885f(abstractC3298c12), C2968s.m11885f(abstractC3298c13), abstractC3298c1Mo14089Y06.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), C2968s.m11885f(abstractC3298c1Mo14089Y05), C2968s.m11885f(abstractC3298c1Mo14089Y07), outlinedTextFieldMeasurePolicy.animationProgress, j14, interfaceC3327m02.getDensity(), outlinedTextFieldMeasurePolicy.paddingValues);
                int i37 = iM11766f;
                AbstractC3298c1 abstractC3298c1Mo14089Y08 = interfaceC3318j013 != null ? interfaceC3318j013.mo14089Y0(C42753b.m134719d(C42754c.m134754p(jM134719d, 0, -iMax6, 1, null), 0, iM11766f, 0, 0, 9, null)) : null;
                int iM11884e = C2968s.m11884e(abstractC3298c1Mo14089Y08);
                int iM11765e = C2941g0.m11765e(C2968s.m11884e(abstractC3298c1), C2968s.m11884e(abstractC3298c14), C2968s.m11884e(abstractC3298c12), C2968s.m11884e(abstractC3298c13), abstractC3298c1Mo14089Y06.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), C2968s.m11884e(abstractC3298c1Mo14089Y05), C2968s.m11884e(abstractC3298c1Mo14089Y07), C2968s.m11884e(abstractC3298c1Mo14089Y08), outlinedTextFieldMeasurePolicy.animationProgress, j14, interfaceC3327m02.getDensity(), outlinedTextFieldMeasurePolicy.paddingValues);
                int i38 = iM11765e - iM11884e;
                int size9 = list.size();
                int i39 = 0;
                while (i39 < size9) {
                    InterfaceC3318j0 interfaceC3318j016 = list.get(i39);
                    if (Intrinsics.m123810e(C3352y.m14164a(interfaceC3318j016), FareFinderTestTags.Container)) {
                        int i44 = i37;
                        return InterfaceC3327m0.m14130T0(interfaceC3327m0, i44, iM11765e, null, new C2862c(iM11765e, i44, abstractC3298c1, abstractC3298c14, abstractC3298c12, abstractC3298c13, abstractC3298c1Mo14089Y06, abstractC3298c1Mo14089Y05, abstractC3298c1Mo14089Y07, interfaceC3318j016.mo14089Y0(C42754c.m134739a(i37 != Integer.MAX_VALUE ? i37 : 0, i37, i38 != Integer.MAX_VALUE ? i38 : 0, i38)), abstractC3298c1Mo14089Y08, outlinedTextFieldMeasurePolicy, interfaceC3327m02), 4, null);
                    }
                    i39++;
                    outlinedTextFieldMeasurePolicy = this;
                    interfaceC3327m02 = interfaceC3327m0;
                    i37 = i37;
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            }
            i28++;
            outlinedTextFieldMeasurePolicy = this;
            interfaceC3327m02 = interfaceC3327m0;
            abstractC3298c1Mo14089Y02 = abstractC3298c14;
            size7 = i29;
            abstractC3298c1Mo14089Y04 = abstractC3298c13;
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3321k0
    /* renamed from: d */
    public int mo6307d(@NotNull InterfaceC3340s interfaceC3340s, @NotNull List<? extends InterfaceC3338r> list, int i14) {
        return m11411i(interfaceC3340s, list, i14, C2863d.f16096d);
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3321k0
    /* renamed from: e */
    public int mo6308e(@NotNull InterfaceC3340s interfaceC3340s, @NotNull List<? extends InterfaceC3338r> list, int i14) {
        return m11412j(interfaceC3340s, list, i14, C2864e.f16097d);
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3321k0
    /* renamed from: f */
    public int mo6309f(@NotNull InterfaceC3340s interfaceC3340s, @NotNull List<? extends InterfaceC3338r> list, int i14) {
        return m11411i(interfaceC3340s, list, i14, C2860a.f16081d);
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3321k0
    /* renamed from: h */
    public int mo6310h(@NotNull InterfaceC3340s interfaceC3340s, @NotNull List<? extends InterfaceC3338r> list, int i14) {
        return m11412j(interfaceC3340s, list, i14, C2861b.f16082d);
    }
}
