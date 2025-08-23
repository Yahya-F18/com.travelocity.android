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
import p396l2.C42753b;
import p396l2.C42754c;

/* compiled from: TextField.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001J?\u0010\t\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0018\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJC\u0010\r\u001a\u00020\u0005*\u00020\u000b2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\f\u001a\u00020\u00052\u0018\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0007H\u0002¢\u0006\u0004\b\r\u0010\u000eJ,\u0010\u0014\u001a\u00020\u0013*\u00020\u000f2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00100\u00022\u0006\u0010\u0012\u001a\u00020\u0011H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015J)\u0010\u0016\u001a\u00020\u0005*\u00020\u000b2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J)\u0010\u0018\u001a\u00020\u0005*\u00020\u000b2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0018\u0010\u0017J)\u0010\u0019\u001a\u00020\u0005*\u00020\u000b2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0019\u0010\u0017J)\u0010\u001a\u001a\u00020\u0005*\u00020\u000b2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001a\u0010\u0017R\u0014\u0010\u001e\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\"\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010%\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010$\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006&"}, m122960d2 = {"Landroidx/compose/material3/TextFieldMeasurePolicy;", "Landroidx/compose/ui/layout/k0;", "", "Landroidx/compose/ui/layout/r;", "measurables", "", OTUXParamsKeys.OT_UX_HEIGHT, "Lkotlin/Function2;", "intrinsicMeasurer", "j", "(Ljava/util/List;ILkotlin/jvm/functions/Function2;)I", "Landroidx/compose/ui/layout/s;", OTUXParamsKeys.OT_UX_WIDTH, "i", "(Landroidx/compose/ui/layout/s;Ljava/util/List;ILkotlin/jvm/functions/Function2;)I", "Landroidx/compose/ui/layout/m0;", "Landroidx/compose/ui/layout/j0;", "Ll2/b;", "constraints", "Landroidx/compose/ui/layout/l0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/layout/m0;Ljava/util/List;J)Landroidx/compose/ui/layout/l0;", PhoneLaunchActivity.TAG, "(Landroidx/compose/ui/layout/s;Ljava/util/List;I)I", "d", "h", "e", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Z", "singleLine", "", "b", "F", "animationProgress", "Landroidx/compose/foundation/layout/f1;", "Landroidx/compose/foundation/layout/f1;", "paddingValues", "material3_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes.dex */
final class TextFieldMeasurePolicy implements InterfaceC3321k0 {

    /* renamed from: a, reason: from kotlin metadata */
    public final boolean singleLine;

    /* renamed from: b, reason: from kotlin metadata */
    public final float animationProgress;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC2006f1 paddingValues;

    /* compiled from: TextField.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Landroidx/compose/ui/layout/r;", "intrinsicMeasurable", "", "w", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/r;I)Ljava/lang/Integer;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material3.TextFieldMeasurePolicy$a */
    public static final class C2911a extends Lambda implements Function2<InterfaceC3338r, Integer, Integer> {

        /* renamed from: d */
        public static final C2911a f16376d = new C2911a();

        public C2911a() {
            super(2);
        }

        @NotNull
        /* renamed from: a */
        public final Integer m11511a(@NotNull InterfaceC3338r interfaceC3338r, int i14) {
            return Integer.valueOf(interfaceC3338r.mo14136o0(i14));
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Integer invoke(InterfaceC3338r interfaceC3338r, Integer num) {
            return m11511a(interfaceC3338r, num.intValue());
        }
    }

    /* compiled from: TextField.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Landroidx/compose/ui/layout/r;", "intrinsicMeasurable", "", "h", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/r;I)Ljava/lang/Integer;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material3.TextFieldMeasurePolicy$b */
    public static final class C2912b extends Lambda implements Function2<InterfaceC3338r, Integer, Integer> {

        /* renamed from: d */
        public static final C2912b f16377d = new C2912b();

        public C2912b() {
            super(2);
        }

        @NotNull
        /* renamed from: a */
        public final Integer m11512a(@NotNull InterfaceC3338r interfaceC3338r, int i14) {
            return Integer.valueOf(interfaceC3338r.mo14134W0(i14));
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Integer invoke(InterfaceC3338r interfaceC3338r, Integer num) {
            return m11512a(interfaceC3338r, num.intValue());
        }
    }

    /* compiled from: TextField.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/layout/c1$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/c1$a;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material3.TextFieldMeasurePolicy$c */
    public static final class C2913c extends Lambda implements Function1<AbstractC3298c1.a, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC3298c1 f16378d;

        /* renamed from: e */
        public final /* synthetic */ int f16379e;

        /* renamed from: f */
        public final /* synthetic */ int f16380f;

        /* renamed from: g */
        public final /* synthetic */ AbstractC3298c1 f16381g;

        /* renamed from: h */
        public final /* synthetic */ AbstractC3298c1 f16382h;

        /* renamed from: i */
        public final /* synthetic */ AbstractC3298c1 f16383i;

        /* renamed from: j */
        public final /* synthetic */ AbstractC3298c1 f16384j;

        /* renamed from: k */
        public final /* synthetic */ AbstractC3298c1 f16385k;

        /* renamed from: l */
        public final /* synthetic */ AbstractC3298c1 f16386l;

        /* renamed from: m */
        public final /* synthetic */ AbstractC3298c1 f16387m;

        /* renamed from: n */
        public final /* synthetic */ AbstractC3298c1 f16388n;

        /* renamed from: o */
        public final /* synthetic */ TextFieldMeasurePolicy f16389o;

        /* renamed from: p */
        public final /* synthetic */ int f16390p;

        /* renamed from: q */
        public final /* synthetic */ InterfaceC3327m0 f16391q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2913c(AbstractC3298c1 abstractC3298c1, int i14, int i15, AbstractC3298c1 abstractC3298c12, AbstractC3298c1 abstractC3298c13, AbstractC3298c1 abstractC3298c14, AbstractC3298c1 abstractC3298c15, AbstractC3298c1 abstractC3298c16, AbstractC3298c1 abstractC3298c17, AbstractC3298c1 abstractC3298c18, AbstractC3298c1 abstractC3298c19, TextFieldMeasurePolicy textFieldMeasurePolicy, int i16, InterfaceC3327m0 interfaceC3327m0) {
            super(1);
            this.f16378d = abstractC3298c1;
            this.f16379e = i14;
            this.f16380f = i15;
            this.f16381g = abstractC3298c12;
            this.f16382h = abstractC3298c13;
            this.f16383i = abstractC3298c14;
            this.f16384j = abstractC3298c15;
            this.f16385k = abstractC3298c16;
            this.f16386l = abstractC3298c17;
            this.f16387m = abstractC3298c18;
            this.f16388n = abstractC3298c19;
            this.f16389o = textFieldMeasurePolicy;
            this.f16390p = i16;
            this.f16391q = interfaceC3327m0;
        }

        /* renamed from: a */
        public final void m11513a(@NotNull AbstractC3298c1.a aVar) {
            AbstractC3298c1 abstractC3298c1 = this.f16378d;
            if (abstractC3298c1 == null) {
                C2992q1.m12018i(aVar, this.f16379e, this.f16380f, this.f16381g, this.f16382h, this.f16383i, this.f16384j, this.f16385k, this.f16386l, this.f16387m, this.f16388n, this.f16389o.singleLine, this.f16391q.getDensity(), this.f16389o.paddingValues);
                return;
            }
            int i14 = this.f16379e;
            int i15 = this.f16380f;
            AbstractC3298c1 abstractC3298c12 = this.f16381g;
            AbstractC3298c1 abstractC3298c13 = this.f16382h;
            AbstractC3298c1 abstractC3298c14 = this.f16383i;
            AbstractC3298c1 abstractC3298c15 = this.f16384j;
            AbstractC3298c1 abstractC3298c16 = this.f16385k;
            AbstractC3298c1 abstractC3298c17 = this.f16386l;
            AbstractC3298c1 abstractC3298c18 = this.f16387m;
            AbstractC3298c1 abstractC3298c19 = this.f16388n;
            boolean z14 = this.f16389o.singleLine;
            int i16 = this.f16390p;
            C2992q1.m12017h(aVar, i14, i15, abstractC3298c12, abstractC3298c1, abstractC3298c13, abstractC3298c14, abstractC3298c15, abstractC3298c16, abstractC3298c17, abstractC3298c18, abstractC3298c19, z14, i16, this.f16378d.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String() + i16, this.f16389o.animationProgress, this.f16391q.getDensity());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC3298c1.a aVar) {
            m11513a(aVar);
            return Unit.f159932a;
        }
    }

    /* compiled from: TextField.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Landroidx/compose/ui/layout/r;", "intrinsicMeasurable", "", "w", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/r;I)Ljava/lang/Integer;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material3.TextFieldMeasurePolicy$d */
    public static final class C2914d extends Lambda implements Function2<InterfaceC3338r, Integer, Integer> {

        /* renamed from: d */
        public static final C2914d f16392d = new C2914d();

        public C2914d() {
            super(2);
        }

        @NotNull
        /* renamed from: a */
        public final Integer m11514a(@NotNull InterfaceC3338r interfaceC3338r, int i14) {
            return Integer.valueOf(interfaceC3338r.mo14132I0(i14));
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Integer invoke(InterfaceC3338r interfaceC3338r, Integer num) {
            return m11514a(interfaceC3338r, num.intValue());
        }
    }

    /* compiled from: TextField.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Landroidx/compose/ui/layout/r;", "intrinsicMeasurable", "", "h", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/r;I)Ljava/lang/Integer;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material3.TextFieldMeasurePolicy$e */
    public static final class C2915e extends Lambda implements Function2<InterfaceC3338r, Integer, Integer> {

        /* renamed from: d */
        public static final C2915e f16393d = new C2915e();

        public C2915e() {
            super(2);
        }

        @NotNull
        /* renamed from: a */
        public final Integer m11515a(@NotNull InterfaceC3338r interfaceC3338r, int i14) {
            return Integer.valueOf(interfaceC3338r.mo14133R0(i14));
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Integer invoke(InterfaceC3338r interfaceC3338r, Integer num) {
            return m11515a(interfaceC3338r, num.intValue());
        }
    }

    /* renamed from: i */
    private final int m11509i(InterfaceC3340s interfaceC3340s, List<? extends InterfaceC3338r> list, int i14, Function2<? super InterfaceC3338r, ? super Integer, Integer> function2) {
        InterfaceC3338r interfaceC3338r;
        int i15;
        int iM12020k;
        int iIntValue;
        InterfaceC3338r interfaceC3338r2;
        int iIntValue2;
        InterfaceC3338r interfaceC3338r3;
        InterfaceC3338r interfaceC3338r4;
        int iIntValue3;
        InterfaceC3338r interfaceC3338r5;
        int i16;
        InterfaceC3338r interfaceC3338r6;
        InterfaceC3338r interfaceC3338r7;
        int size = list.size();
        int i17 = 0;
        while (true) {
            if (i17 >= size) {
                interfaceC3338r = null;
                break;
            }
            interfaceC3338r = list.get(i17);
            if (Intrinsics.m123810e(C2968s.m11881b(interfaceC3338r), "Leading")) {
                break;
            }
            i17++;
        }
        InterfaceC3338r interfaceC3338r8 = interfaceC3338r;
        if (interfaceC3338r8 != null) {
            i15 = i14;
            iM12020k = C2992q1.m12020k(i15, interfaceC3338r8.mo14134W0(Integer.MAX_VALUE));
            iIntValue = function2.invoke(interfaceC3338r8, Integer.valueOf(i15)).intValue();
        } else {
            i15 = i14;
            iM12020k = i15;
            iIntValue = 0;
        }
        int size2 = list.size();
        int i18 = 0;
        while (true) {
            if (i18 >= size2) {
                interfaceC3338r2 = null;
                break;
            }
            interfaceC3338r2 = list.get(i18);
            if (Intrinsics.m123810e(C2968s.m11881b(interfaceC3338r2), "Trailing")) {
                break;
            }
            i18++;
        }
        InterfaceC3338r interfaceC3338r9 = interfaceC3338r2;
        if (interfaceC3338r9 != null) {
            iM12020k = C2992q1.m12020k(iM12020k, interfaceC3338r9.mo14134W0(Integer.MAX_VALUE));
            iIntValue2 = function2.invoke(interfaceC3338r9, Integer.valueOf(i15)).intValue();
        } else {
            iIntValue2 = 0;
        }
        int size3 = list.size();
        int i19 = 0;
        while (true) {
            if (i19 >= size3) {
                interfaceC3338r3 = null;
                break;
            }
            interfaceC3338r3 = list.get(i19);
            if (Intrinsics.m123810e(C2968s.m11881b(interfaceC3338r3), "Label")) {
                break;
            }
            i19++;
        }
        InterfaceC3338r interfaceC3338r10 = interfaceC3338r3;
        int iIntValue4 = interfaceC3338r10 != null ? function2.invoke(interfaceC3338r10, Integer.valueOf(iM12020k)).intValue() : 0;
        int size4 = list.size();
        int i24 = 0;
        while (true) {
            if (i24 >= size4) {
                interfaceC3338r4 = null;
                break;
            }
            interfaceC3338r4 = list.get(i24);
            if (Intrinsics.m123810e(C2968s.m11881b(interfaceC3338r4), "Prefix")) {
                break;
            }
            i24++;
        }
        InterfaceC3338r interfaceC3338r11 = interfaceC3338r4;
        if (interfaceC3338r11 != null) {
            iIntValue3 = function2.invoke(interfaceC3338r11, Integer.valueOf(iM12020k)).intValue();
            iM12020k = C2992q1.m12020k(iM12020k, interfaceC3338r11.mo14134W0(Integer.MAX_VALUE));
        } else {
            iIntValue3 = 0;
        }
        int size5 = list.size();
        int i25 = 0;
        while (true) {
            if (i25 >= size5) {
                interfaceC3338r5 = null;
                break;
            }
            interfaceC3338r5 = list.get(i25);
            if (Intrinsics.m123810e(C2968s.m11881b(interfaceC3338r5), "Suffix")) {
                break;
            }
            i25++;
        }
        InterfaceC3338r interfaceC3338r12 = interfaceC3338r5;
        if (interfaceC3338r12 != null) {
            int iIntValue5 = function2.invoke(interfaceC3338r12, Integer.valueOf(iM12020k)).intValue();
            iM12020k = C2992q1.m12020k(iM12020k, interfaceC3338r12.mo14134W0(Integer.MAX_VALUE));
            i16 = iIntValue5;
        } else {
            i16 = 0;
        }
        int size6 = list.size();
        for (int i26 = 0; i26 < size6; i26++) {
            InterfaceC3338r interfaceC3338r13 = list.get(i26);
            if (Intrinsics.m123810e(C2968s.m11881b(interfaceC3338r13), "TextField")) {
                int iIntValue6 = function2.invoke(interfaceC3338r13, Integer.valueOf(iM12020k)).intValue();
                int size7 = list.size();
                int i27 = 0;
                while (true) {
                    if (i27 >= size7) {
                        interfaceC3338r6 = null;
                        break;
                    }
                    interfaceC3338r6 = list.get(i27);
                    if (Intrinsics.m123810e(C2968s.m11881b(interfaceC3338r6), "Hint")) {
                        break;
                    }
                    i27++;
                }
                InterfaceC3338r interfaceC3338r14 = interfaceC3338r6;
                int iIntValue7 = interfaceC3338r14 != null ? function2.invoke(interfaceC3338r14, Integer.valueOf(iM12020k)).intValue() : 0;
                int size8 = list.size();
                int i28 = 0;
                while (true) {
                    if (i28 >= size8) {
                        interfaceC3338r7 = null;
                        break;
                    }
                    interfaceC3338r7 = list.get(i28);
                    if (Intrinsics.m123810e(C2968s.m11881b(interfaceC3338r7), "Supporting")) {
                        break;
                    }
                    i28++;
                }
                InterfaceC3338r interfaceC3338r15 = interfaceC3338r7;
                return C2992q1.m12015f(iIntValue6, iIntValue4, iIntValue, iIntValue2, iIntValue3, i16, iIntValue7, interfaceC3338r15 != null ? function2.invoke(interfaceC3338r15, Integer.valueOf(i15)).intValue() : 0, this.animationProgress, C2968s.m11883d(), interfaceC3340s.getDensity(), this.paddingValues);
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    /* renamed from: j */
    private final int m11510j(List<? extends InterfaceC3338r> measurables, int height, Function2<? super InterfaceC3338r, ? super Integer, Integer> intrinsicMeasurer) {
        InterfaceC3338r interfaceC3338r;
        InterfaceC3338r interfaceC3338r2;
        InterfaceC3338r interfaceC3338r3;
        InterfaceC3338r interfaceC3338r4;
        InterfaceC3338r interfaceC3338r5;
        InterfaceC3338r interfaceC3338r6;
        int size = measurables.size();
        for (int i14 = 0; i14 < size; i14++) {
            InterfaceC3338r interfaceC3338r7 = measurables.get(i14);
            if (Intrinsics.m123810e(C2968s.m11881b(interfaceC3338r7), "TextField")) {
                int iIntValue = intrinsicMeasurer.invoke(interfaceC3338r7, Integer.valueOf(height)).intValue();
                int size2 = measurables.size();
                int i15 = 0;
                while (true) {
                    interfaceC3338r = null;
                    if (i15 >= size2) {
                        interfaceC3338r2 = null;
                        break;
                    }
                    interfaceC3338r2 = measurables.get(i15);
                    if (Intrinsics.m123810e(C2968s.m11881b(interfaceC3338r2), "Label")) {
                        break;
                    }
                    i15++;
                }
                InterfaceC3338r interfaceC3338r8 = interfaceC3338r2;
                int iIntValue2 = interfaceC3338r8 != null ? intrinsicMeasurer.invoke(interfaceC3338r8, Integer.valueOf(height)).intValue() : 0;
                int size3 = measurables.size();
                int i16 = 0;
                while (true) {
                    if (i16 >= size3) {
                        interfaceC3338r3 = null;
                        break;
                    }
                    interfaceC3338r3 = measurables.get(i16);
                    if (Intrinsics.m123810e(C2968s.m11881b(interfaceC3338r3), "Trailing")) {
                        break;
                    }
                    i16++;
                }
                InterfaceC3338r interfaceC3338r9 = interfaceC3338r3;
                int iIntValue3 = interfaceC3338r9 != null ? intrinsicMeasurer.invoke(interfaceC3338r9, Integer.valueOf(height)).intValue() : 0;
                int size4 = measurables.size();
                int i17 = 0;
                while (true) {
                    if (i17 >= size4) {
                        interfaceC3338r4 = null;
                        break;
                    }
                    interfaceC3338r4 = measurables.get(i17);
                    if (Intrinsics.m123810e(C2968s.m11881b(interfaceC3338r4), "Prefix")) {
                        break;
                    }
                    i17++;
                }
                InterfaceC3338r interfaceC3338r10 = interfaceC3338r4;
                int iIntValue4 = interfaceC3338r10 != null ? intrinsicMeasurer.invoke(interfaceC3338r10, Integer.valueOf(height)).intValue() : 0;
                int size5 = measurables.size();
                int i18 = 0;
                while (true) {
                    if (i18 >= size5) {
                        interfaceC3338r5 = null;
                        break;
                    }
                    interfaceC3338r5 = measurables.get(i18);
                    if (Intrinsics.m123810e(C2968s.m11881b(interfaceC3338r5), "Suffix")) {
                        break;
                    }
                    i18++;
                }
                InterfaceC3338r interfaceC3338r11 = interfaceC3338r5;
                int iIntValue5 = interfaceC3338r11 != null ? intrinsicMeasurer.invoke(interfaceC3338r11, Integer.valueOf(height)).intValue() : 0;
                int size6 = measurables.size();
                int i19 = 0;
                while (true) {
                    if (i19 >= size6) {
                        interfaceC3338r6 = null;
                        break;
                    }
                    interfaceC3338r6 = measurables.get(i19);
                    if (Intrinsics.m123810e(C2968s.m11881b(interfaceC3338r6), "Leading")) {
                        break;
                    }
                    i19++;
                }
                InterfaceC3338r interfaceC3338r12 = interfaceC3338r6;
                int iIntValue6 = interfaceC3338r12 != null ? intrinsicMeasurer.invoke(interfaceC3338r12, Integer.valueOf(height)).intValue() : 0;
                int size7 = measurables.size();
                int i24 = 0;
                while (true) {
                    if (i24 >= size7) {
                        break;
                    }
                    InterfaceC3338r interfaceC3338r13 = measurables.get(i24);
                    if (Intrinsics.m123810e(C2968s.m11881b(interfaceC3338r13), "Hint")) {
                        interfaceC3338r = interfaceC3338r13;
                        break;
                    }
                    i24++;
                }
                InterfaceC3338r interfaceC3338r14 = interfaceC3338r;
                return C2992q1.m12016g(iIntValue6, iIntValue3, iIntValue4, iIntValue5, iIntValue, iIntValue2, interfaceC3338r14 != null ? intrinsicMeasurer.invoke(interfaceC3338r14, Integer.valueOf(height)).intValue() : 0, C2968s.m11883d());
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
        long j15;
        AbstractC3298c1 abstractC3298c1Mo14089Y0;
        InterfaceC3318j0 interfaceC3318j03;
        InterfaceC3318j0 interfaceC3318j04;
        int i14;
        AbstractC3298c1 abstractC3298c1;
        AbstractC3298c1 abstractC3298c12;
        long j16;
        AbstractC3298c1 abstractC3298c1Mo14089Y02;
        AbstractC3298c1 abstractC3298c13;
        InterfaceC3318j0 interfaceC3318j05;
        AbstractC3298c1 abstractC3298c14;
        InterfaceC3318j0 interfaceC3318j06;
        AbstractC3298c1 abstractC3298c15;
        InterfaceC3318j0 interfaceC3318j07;
        TextFieldMeasurePolicy textFieldMeasurePolicy = this;
        InterfaceC3327m0 interfaceC3327m02 = interfaceC3327m0;
        List<? extends InterfaceC3318j0> list2 = list;
        int iMo6757S0 = interfaceC3327m02.mo6757S0(textFieldMeasurePolicy.paddingValues.getTop());
        int iMo6757S02 = interfaceC3327m02.mo6757S0(textFieldMeasurePolicy.paddingValues.getBottom());
        long jM134719d = C42753b.m134719d(j14, 0, 0, 0, 0, 10, null);
        int size = list2.size();
        int i15 = 0;
        while (true) {
            if (i15 >= size) {
                interfaceC3318j0 = null;
                break;
            }
            interfaceC3318j0 = list2.get(i15);
            if (Intrinsics.m123810e(C3352y.m14164a(interfaceC3318j0), "Leading")) {
                break;
            }
            i15++;
        }
        InterfaceC3318j0 interfaceC3318j08 = interfaceC3318j0;
        AbstractC3298c1 abstractC3298c1Mo14089Y03 = interfaceC3318j08 != null ? interfaceC3318j08.mo14089Y0(jM134719d) : null;
        int iM11885f = C2968s.m11885f(abstractC3298c1Mo14089Y03);
        int iMax = Math.max(0, C2968s.m11884e(abstractC3298c1Mo14089Y03));
        int size2 = list2.size();
        int i16 = 0;
        while (true) {
            if (i16 >= size2) {
                interfaceC3318j02 = null;
                break;
            }
            interfaceC3318j02 = list2.get(i16);
            if (Intrinsics.m123810e(C3352y.m14164a(interfaceC3318j02), "Trailing")) {
                break;
            }
            i16++;
        }
        InterfaceC3318j0 interfaceC3318j09 = interfaceC3318j02;
        if (interfaceC3318j09 != null) {
            j15 = jM134719d;
            abstractC3298c1Mo14089Y0 = interfaceC3318j09.mo14089Y0(C42754c.m134754p(j15, -iM11885f, 0, 2, null));
        } else {
            j15 = jM134719d;
            abstractC3298c1Mo14089Y0 = null;
        }
        int iM11885f2 = iM11885f + C2968s.m11885f(abstractC3298c1Mo14089Y0);
        int iMax2 = Math.max(iMax, C2968s.m11884e(abstractC3298c1Mo14089Y0));
        int size3 = list2.size();
        int i17 = 0;
        while (true) {
            if (i17 >= size3) {
                interfaceC3318j03 = null;
                break;
            }
            interfaceC3318j03 = list2.get(i17);
            if (Intrinsics.m123810e(C3352y.m14164a(interfaceC3318j03), "Prefix")) {
                break;
            }
            i17++;
        }
        InterfaceC3318j0 interfaceC3318j010 = interfaceC3318j03;
        AbstractC3298c1 abstractC3298c1Mo14089Y04 = interfaceC3318j010 != null ? interfaceC3318j010.mo14089Y0(C42754c.m134754p(j15, -iM11885f2, 0, 2, null)) : null;
        int iM11885f3 = iM11885f2 + C2968s.m11885f(abstractC3298c1Mo14089Y04);
        int iMax3 = Math.max(iMax2, C2968s.m11884e(abstractC3298c1Mo14089Y04));
        int size4 = list2.size();
        int i18 = 0;
        while (true) {
            if (i18 >= size4) {
                interfaceC3318j04 = null;
                break;
            }
            interfaceC3318j04 = list2.get(i18);
            if (Intrinsics.m123810e(C3352y.m14164a(interfaceC3318j04), "Suffix")) {
                break;
            }
            i18++;
        }
        InterfaceC3318j0 interfaceC3318j011 = interfaceC3318j04;
        if (interfaceC3318j011 != null) {
            abstractC3298c1 = abstractC3298c1Mo14089Y0;
            i14 = iM11885f3;
            abstractC3298c12 = abstractC3298c1Mo14089Y03;
            j16 = j15;
            abstractC3298c1Mo14089Y02 = interfaceC3318j011.mo14089Y0(C42754c.m134754p(j15, -iM11885f3, 0, 2, null));
        } else {
            i14 = iM11885f3;
            abstractC3298c1 = abstractC3298c1Mo14089Y0;
            abstractC3298c12 = abstractC3298c1Mo14089Y03;
            j16 = j15;
            abstractC3298c1Mo14089Y02 = null;
        }
        int iM11885f4 = C2968s.m11885f(abstractC3298c1Mo14089Y02) + i14;
        int iMax4 = Math.max(iMax3, C2968s.m11884e(abstractC3298c1Mo14089Y02));
        int i19 = -iM11885f4;
        long jM134753o = C42754c.m134753o(j16, i19, -iMo6757S02);
        int size5 = list2.size();
        int i24 = 0;
        while (true) {
            if (i24 >= size5) {
                abstractC3298c13 = abstractC3298c1Mo14089Y02;
                interfaceC3318j05 = null;
                break;
            }
            interfaceC3318j05 = list2.get(i24);
            int i25 = i24;
            abstractC3298c13 = abstractC3298c1Mo14089Y02;
            if (Intrinsics.m123810e(C3352y.m14164a(interfaceC3318j05), "Label")) {
                break;
            }
            i24 = i25 + 1;
            abstractC3298c1Mo14089Y02 = abstractC3298c13;
        }
        InterfaceC3318j0 interfaceC3318j012 = interfaceC3318j05;
        AbstractC3298c1 abstractC3298c1Mo14089Y05 = interfaceC3318j012 != null ? interfaceC3318j012.mo14089Y0(jM134753o) : null;
        int size6 = list2.size();
        int i26 = 0;
        while (true) {
            if (i26 >= size6) {
                abstractC3298c14 = abstractC3298c1Mo14089Y05;
                interfaceC3318j06 = null;
                break;
            }
            interfaceC3318j06 = list2.get(i26);
            abstractC3298c14 = abstractC3298c1Mo14089Y05;
            if (Intrinsics.m123810e(C3352y.m14164a(interfaceC3318j06), "Supporting")) {
                break;
            }
            i26++;
            abstractC3298c1Mo14089Y05 = abstractC3298c14;
        }
        InterfaceC3318j0 interfaceC3318j013 = interfaceC3318j06;
        int iMo14132I0 = interfaceC3318j013 != null ? interfaceC3318j013.mo14132I0(C42753b.m134729n(j14)) : 0;
        int iM11884e = C2968s.m11884e(abstractC3298c14) + iMo6757S0;
        long j17 = j16;
        long jM134753o2 = C42754c.m134753o(C42753b.m134719d(j14, 0, 0, 0, 0, 11, null), i19, ((-iM11884e) - iMo6757S02) - iMo14132I0);
        int size7 = list2.size();
        int i27 = 0;
        while (i27 < size7) {
            InterfaceC3318j0 interfaceC3318j014 = list2.get(i27);
            int i28 = size7;
            int i29 = iM11884e;
            if (Intrinsics.m123810e(C3352y.m14164a(interfaceC3318j014), "TextField")) {
                AbstractC3298c1 abstractC3298c1Mo14089Y06 = interfaceC3318j014.mo14089Y0(jM134753o2);
                long jM134719d2 = C42753b.m134719d(jM134753o2, 0, 0, 0, 0, 14, null);
                int size8 = list2.size();
                int i34 = 0;
                while (true) {
                    if (i34 >= size8) {
                        abstractC3298c15 = abstractC3298c1Mo14089Y06;
                        interfaceC3318j07 = null;
                        break;
                    }
                    interfaceC3318j07 = list2.get(i34);
                    abstractC3298c15 = abstractC3298c1Mo14089Y06;
                    int i35 = size8;
                    if (Intrinsics.m123810e(C3352y.m14164a(interfaceC3318j07), "Hint")) {
                        break;
                    }
                    i34++;
                    size8 = i35;
                    abstractC3298c1Mo14089Y06 = abstractC3298c15;
                }
                InterfaceC3318j0 interfaceC3318j015 = interfaceC3318j07;
                AbstractC3298c1 abstractC3298c1Mo14089Y07 = interfaceC3318j015 != null ? interfaceC3318j015.mo14089Y0(jM134719d2) : null;
                int iMax5 = Math.max(iMax4, Math.max(C2968s.m11884e(abstractC3298c15), C2968s.m11884e(abstractC3298c1Mo14089Y07)) + i29 + iMo6757S02);
                int iM12016g = C2992q1.m12016g(C2968s.m11885f(abstractC3298c12), C2968s.m11885f(abstractC3298c1), C2968s.m11885f(abstractC3298c1Mo14089Y04), C2968s.m11885f(abstractC3298c13), abstractC3298c15.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), C2968s.m11885f(abstractC3298c14), C2968s.m11885f(abstractC3298c1Mo14089Y07), j14);
                int i36 = iM12016g;
                AbstractC3298c1 abstractC3298c1Mo14089Y08 = interfaceC3318j013 != null ? interfaceC3318j013.mo14089Y0(C42753b.m134719d(C42754c.m134754p(j17, 0, -iMax5, 1, null), 0, iM12016g, 0, 0, 9, null)) : null;
                int iM11884e2 = C2968s.m11884e(abstractC3298c1Mo14089Y08);
                int iM12015f = C2992q1.m12015f(abstractC3298c15.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), C2968s.m11884e(abstractC3298c14), C2968s.m11884e(abstractC3298c12), C2968s.m11884e(abstractC3298c1), C2968s.m11884e(abstractC3298c1Mo14089Y04), C2968s.m11884e(abstractC3298c13), C2968s.m11884e(abstractC3298c1Mo14089Y07), C2968s.m11884e(abstractC3298c1Mo14089Y08), textFieldMeasurePolicy.animationProgress, j14, interfaceC3327m02.getDensity(), textFieldMeasurePolicy.paddingValues);
                int i37 = iM12015f - iM11884e2;
                int size9 = list2.size();
                int i38 = 0;
                while (i38 < size9) {
                    InterfaceC3318j0 interfaceC3318j016 = list2.get(i38);
                    int i39 = iM12015f;
                    if (Intrinsics.m123810e(C3352y.m14164a(interfaceC3318j016), FareFinderTestTags.Container)) {
                        int i44 = i36;
                        return InterfaceC3327m0.m14130T0(interfaceC3327m0, i44, i39, null, new C2913c(abstractC3298c14, i44, i39, abstractC3298c15, abstractC3298c1Mo14089Y07, abstractC3298c12, abstractC3298c1, abstractC3298c1Mo14089Y04, abstractC3298c13, interfaceC3318j016.mo14089Y0(C42754c.m134739a(i36 != Integer.MAX_VALUE ? i36 : 0, i36, i37 != Integer.MAX_VALUE ? i37 : 0, i37)), abstractC3298c1Mo14089Y08, textFieldMeasurePolicy, iMo6757S0, interfaceC3327m02), 4, null);
                    }
                    i38++;
                    i36 = i36;
                    iM12015f = i39;
                    textFieldMeasurePolicy = this;
                    interfaceC3327m02 = interfaceC3327m0;
                    list2 = list;
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            }
            i27++;
            textFieldMeasurePolicy = this;
            interfaceC3327m02 = interfaceC3327m0;
            iM11884e = i29;
            jM134753o2 = jM134753o2;
            size7 = i28;
            list2 = list;
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3321k0
    /* renamed from: d */
    public int mo6307d(@NotNull InterfaceC3340s interfaceC3340s, @NotNull List<? extends InterfaceC3338r> list, int i14) {
        return m11509i(interfaceC3340s, list, i14, C2914d.f16392d);
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3321k0
    /* renamed from: e */
    public int mo6308e(@NotNull InterfaceC3340s interfaceC3340s, @NotNull List<? extends InterfaceC3338r> list, int i14) {
        return m11510j(list, i14, C2915e.f16393d);
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3321k0
    /* renamed from: f */
    public int mo6309f(@NotNull InterfaceC3340s interfaceC3340s, @NotNull List<? extends InterfaceC3338r> list, int i14) {
        return m11509i(interfaceC3340s, list, i14, C2911a.f16376d);
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3321k0
    /* renamed from: h */
    public int mo6310h(@NotNull InterfaceC3340s interfaceC3340s, @NotNull List<? extends InterfaceC3338r> list, int i14) {
        return m11510j(list, i14, C2912b.f16377d);
    }
}
