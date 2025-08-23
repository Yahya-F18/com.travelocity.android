package androidx.compose.material;

import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.p019ui.layout.AbstractC3298c1;
import androidx.compose.p019ui.layout.C3293b;
import androidx.compose.p019ui.layout.C3352y;
import androidx.compose.p019ui.layout.InterfaceC3318j0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3324l0;
import androidx.compose.p019ui.layout.InterfaceC3327m0;
import androidx.compose.p019ui.layout.InterfaceC3338r;
import androidx.compose.p019ui.layout.InterfaceC3340s;
import com.expedia.bookings.launch.PhoneLaunchActivity;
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
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;
import p396l2.C42753b;
import p396l2.C42754c;

/* compiled from: TextField.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJC\u0010\u0012\u001a\u00020\u000e*\u00020\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0018\u0010\u0011\u001a\u0014\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J,\u0010\u0019\u001a\u00020\u0018*\u00020\u00142\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00150\u000b2\u0006\u0010\u0017\u001a\u00020\u0016H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u001aJ)\u0010\u001b\u001a\u00020\u000e*\u00020\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ)\u0010\u001d\u001a\u00020\u000e*\u00020\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001d\u0010\u001cJ)\u0010\u001f\u001a\u00020\u000e*\u00020\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u001e\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001f\u0010\u001cJ)\u0010 \u001a\u00020\u000e*\u00020\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u001e\u001a\u00020\u000eH\u0016¢\u0006\u0004\b \u0010\u001cJ?\u0010!\u001a\u00020\u000e2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u001e\u001a\u00020\u000e2\u0018\u0010\u0011\u001a\u0014\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\u0010H\u0002¢\u0006\u0004\b!\u0010\"R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010'\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006("}, m122960d2 = {"Landroidx/compose/material/TextFieldMeasurePolicy;", "Landroidx/compose/ui/layout/k0;", "", "singleLine", "", "animationProgress", "Landroidx/compose/foundation/layout/f1;", "paddingValues", "<init>", "(ZFLandroidx/compose/foundation/layout/f1;)V", "Landroidx/compose/ui/layout/s;", "", "Landroidx/compose/ui/layout/r;", "measurables", "", OTUXParamsKeys.OT_UX_WIDTH, "Lkotlin/Function2;", "intrinsicMeasurer", "i", "(Landroidx/compose/ui/layout/s;Ljava/util/List;ILkotlin/jvm/functions/Function2;)I", "Landroidx/compose/ui/layout/m0;", "Landroidx/compose/ui/layout/j0;", "Ll2/b;", "constraints", "Landroidx/compose/ui/layout/l0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/layout/m0;Ljava/util/List;J)Landroidx/compose/ui/layout/l0;", PhoneLaunchActivity.TAG, "(Landroidx/compose/ui/layout/s;Ljava/util/List;I)I", "d", OTUXParamsKeys.OT_UX_HEIGHT, "h", "e", "j", "(Ljava/util/List;ILkotlin/jvm/functions/Function2;)I", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Z", "b", "F", "Landroidx/compose/foundation/layout/f1;", "material_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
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
    /* renamed from: androidx.compose.material.TextFieldMeasurePolicy$a */
    public static final class C2701a extends Lambda implements Function2<InterfaceC3338r, Integer, Integer> {

        /* renamed from: d */
        public static final C2701a f13997d = new C2701a();

        public C2701a() {
            super(2);
        }

        @NotNull
        /* renamed from: a */
        public final Integer m10588a(@NotNull InterfaceC3338r interfaceC3338r, int i14) {
            return Integer.valueOf(interfaceC3338r.mo14136o0(i14));
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Integer invoke(InterfaceC3338r interfaceC3338r, Integer num) {
            return m10588a(interfaceC3338r, num.intValue());
        }
    }

    /* compiled from: TextField.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Landroidx/compose/ui/layout/r;", "intrinsicMeasurable", "", "h", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/r;I)Ljava/lang/Integer;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material.TextFieldMeasurePolicy$b */
    public static final class C2702b extends Lambda implements Function2<InterfaceC3338r, Integer, Integer> {

        /* renamed from: d */
        public static final C2702b f13998d = new C2702b();

        public C2702b() {
            super(2);
        }

        @NotNull
        /* renamed from: a */
        public final Integer m10589a(@NotNull InterfaceC3338r interfaceC3338r, int i14) {
            return Integer.valueOf(interfaceC3338r.mo14134W0(i14));
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Integer invoke(InterfaceC3338r interfaceC3338r, Integer num) {
            return m10589a(interfaceC3338r, num.intValue());
        }
    }

    /* compiled from: TextField.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/layout/c1$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/c1$a;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material.TextFieldMeasurePolicy$c */
    public static final class C2703c extends Lambda implements Function1<AbstractC3298c1.a, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC3298c1 f13999d;

        /* renamed from: e */
        public final /* synthetic */ int f14000e;

        /* renamed from: f */
        public final /* synthetic */ int f14001f;

        /* renamed from: g */
        public final /* synthetic */ int f14002g;

        /* renamed from: h */
        public final /* synthetic */ int f14003h;

        /* renamed from: i */
        public final /* synthetic */ AbstractC3298c1 f14004i;

        /* renamed from: j */
        public final /* synthetic */ AbstractC3298c1 f14005j;

        /* renamed from: k */
        public final /* synthetic */ AbstractC3298c1 f14006k;

        /* renamed from: l */
        public final /* synthetic */ AbstractC3298c1 f14007l;

        /* renamed from: m */
        public final /* synthetic */ TextFieldMeasurePolicy f14008m;

        /* renamed from: n */
        public final /* synthetic */ int f14009n;

        /* renamed from: o */
        public final /* synthetic */ int f14010o;

        /* renamed from: p */
        public final /* synthetic */ InterfaceC3327m0 f14011p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2703c(AbstractC3298c1 abstractC3298c1, int i14, int i15, int i16, int i17, AbstractC3298c1 abstractC3298c12, AbstractC3298c1 abstractC3298c13, AbstractC3298c1 abstractC3298c14, AbstractC3298c1 abstractC3298c15, TextFieldMeasurePolicy textFieldMeasurePolicy, int i18, int i19, InterfaceC3327m0 interfaceC3327m0) {
            super(1);
            this.f13999d = abstractC3298c1;
            this.f14000e = i14;
            this.f14001f = i15;
            this.f14002g = i16;
            this.f14003h = i17;
            this.f14004i = abstractC3298c12;
            this.f14005j = abstractC3298c13;
            this.f14006k = abstractC3298c14;
            this.f14007l = abstractC3298c15;
            this.f14008m = textFieldMeasurePolicy;
            this.f14009n = i18;
            this.f14010o = i19;
            this.f14011p = interfaceC3327m0;
        }

        /* renamed from: a */
        public final void m10590a(@NotNull AbstractC3298c1.a aVar) {
            if (this.f13999d == null) {
                C2837x3.m11326p(aVar, this.f14002g, this.f14003h, this.f14004i, this.f14005j, this.f14006k, this.f14007l, this.f14008m.singleLine, this.f14011p.getDensity(), this.f14008m.paddingValues);
            } else {
                C2837x3.m11325o(aVar, this.f14002g, this.f14003h, this.f14004i, this.f13999d, this.f14005j, this.f14006k, this.f14007l, this.f14008m.singleLine, C41123b.m123969g(this.f14000e - this.f14001f, 0), this.f14009n + this.f14010o, this.f14008m.animationProgress, this.f14011p.getDensity());
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC3298c1.a aVar) {
            m10590a(aVar);
            return Unit.f159932a;
        }
    }

    /* compiled from: TextField.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Landroidx/compose/ui/layout/r;", "intrinsicMeasurable", "", "w", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/r;I)Ljava/lang/Integer;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material.TextFieldMeasurePolicy$d */
    public static final class C2704d extends Lambda implements Function2<InterfaceC3338r, Integer, Integer> {

        /* renamed from: d */
        public static final C2704d f14012d = new C2704d();

        public C2704d() {
            super(2);
        }

        @NotNull
        /* renamed from: a */
        public final Integer m10591a(@NotNull InterfaceC3338r interfaceC3338r, int i14) {
            return Integer.valueOf(interfaceC3338r.mo14132I0(i14));
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Integer invoke(InterfaceC3338r interfaceC3338r, Integer num) {
            return m10591a(interfaceC3338r, num.intValue());
        }
    }

    /* compiled from: TextField.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Landroidx/compose/ui/layout/r;", "intrinsicMeasurable", "", "h", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/r;I)Ljava/lang/Integer;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material.TextFieldMeasurePolicy$e */
    public static final class C2705e extends Lambda implements Function2<InterfaceC3338r, Integer, Integer> {

        /* renamed from: d */
        public static final C2705e f14013d = new C2705e();

        public C2705e() {
            super(2);
        }

        @NotNull
        /* renamed from: a */
        public final Integer m10592a(@NotNull InterfaceC3338r interfaceC3338r, int i14) {
            return Integer.valueOf(interfaceC3338r.mo14133R0(i14));
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Integer invoke(InterfaceC3338r interfaceC3338r, Integer num) {
            return m10592a(interfaceC3338r, num.intValue());
        }
    }

    public TextFieldMeasurePolicy(boolean z14, float f14, @NotNull InterfaceC2006f1 interfaceC2006f1) {
        this.singleLine = z14;
        this.animationProgress = f14;
        this.paddingValues = interfaceC2006f1;
    }

    /* renamed from: i */
    private final int m10586i(InterfaceC3340s interfaceC3340s, List<? extends InterfaceC3338r> list, int i14, Function2<? super InterfaceC3338r, ? super Integer, Integer> function2) {
        InterfaceC3338r interfaceC3338r;
        InterfaceC3338r interfaceC3338r2;
        int i15;
        int iIntValue;
        int iM11327q;
        InterfaceC3338r interfaceC3338r3;
        int iIntValue2;
        InterfaceC3338r interfaceC3338r4;
        int size = list.size();
        int i16 = 0;
        while (true) {
            interfaceC3338r = null;
            if (i16 >= size) {
                interfaceC3338r2 = null;
                break;
            }
            interfaceC3338r2 = list.get(i16);
            if (Intrinsics.m123810e(C2832w3.m11264f(interfaceC3338r2), "Leading")) {
                break;
            }
            i16++;
        }
        InterfaceC3338r interfaceC3338r5 = interfaceC3338r2;
        if (interfaceC3338r5 != null) {
            i15 = i14;
            iM11327q = C2837x3.m11327q(i15, interfaceC3338r5.mo14134W0(Integer.MAX_VALUE));
            iIntValue = function2.invoke(interfaceC3338r5, Integer.valueOf(i15)).intValue();
        } else {
            i15 = i14;
            iIntValue = 0;
            iM11327q = i15;
        }
        int size2 = list.size();
        int i17 = 0;
        while (true) {
            if (i17 >= size2) {
                interfaceC3338r3 = null;
                break;
            }
            interfaceC3338r3 = list.get(i17);
            if (Intrinsics.m123810e(C2832w3.m11264f(interfaceC3338r3), "Trailing")) {
                break;
            }
            i17++;
        }
        InterfaceC3338r interfaceC3338r6 = interfaceC3338r3;
        if (interfaceC3338r6 != null) {
            iM11327q = C2837x3.m11327q(iM11327q, interfaceC3338r6.mo14134W0(Integer.MAX_VALUE));
            iIntValue2 = function2.invoke(interfaceC3338r6, Integer.valueOf(i15)).intValue();
        } else {
            iIntValue2 = 0;
        }
        int size3 = list.size();
        int i18 = 0;
        while (true) {
            if (i18 >= size3) {
                interfaceC3338r4 = null;
                break;
            }
            interfaceC3338r4 = list.get(i18);
            if (Intrinsics.m123810e(C2832w3.m11264f(interfaceC3338r4), "Label")) {
                break;
            }
            i18++;
        }
        InterfaceC3338r interfaceC3338r7 = interfaceC3338r4;
        int iIntValue3 = interfaceC3338r7 != null ? function2.invoke(interfaceC3338r7, Integer.valueOf(iM11327q)).intValue() : 0;
        int size4 = list.size();
        for (int i19 = 0; i19 < size4; i19++) {
            InterfaceC3338r interfaceC3338r8 = list.get(i19);
            if (Intrinsics.m123810e(C2832w3.m11264f(interfaceC3338r8), "TextField")) {
                int iIntValue4 = function2.invoke(interfaceC3338r8, Integer.valueOf(iM11327q)).intValue();
                int size5 = list.size();
                int i24 = 0;
                while (true) {
                    if (i24 >= size5) {
                        break;
                    }
                    InterfaceC3338r interfaceC3338r9 = list.get(i24);
                    if (Intrinsics.m123810e(C2832w3.m11264f(interfaceC3338r9), "Hint")) {
                        interfaceC3338r = interfaceC3338r9;
                        break;
                    }
                    i24++;
                }
                InterfaceC3338r interfaceC3338r10 = interfaceC3338r;
                return C2837x3.m11319i(iIntValue4, iIntValue3 > 0, iIntValue3, iIntValue, iIntValue2, interfaceC3338r10 != null ? function2.invoke(interfaceC3338r10, Integer.valueOf(iM11327q)).intValue() : 0, C2832w3.m11266h(), interfaceC3340s.getDensity(), this.paddingValues);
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
        int iMo14137Z0;
        InterfaceC3318j0 interfaceC3318j04;
        TextFieldMeasurePolicy textFieldMeasurePolicy = this;
        InterfaceC3327m0 interfaceC3327m02 = interfaceC3327m0;
        List<? extends InterfaceC3318j0> list2 = list;
        int iMo6757S0 = interfaceC3327m02.mo6757S0(textFieldMeasurePolicy.paddingValues.getTop());
        int iMo6757S02 = interfaceC3327m02.mo6757S0(textFieldMeasurePolicy.paddingValues.getBottom());
        int iMo6757S03 = interfaceC3327m02.mo6757S0(C2837x3.m11324n());
        long jM134719d = C42753b.m134719d(j14, 0, 0, 0, 0, 10, null);
        int size = list2.size();
        int i14 = 0;
        while (true) {
            if (i14 >= size) {
                interfaceC3318j0 = null;
                break;
            }
            interfaceC3318j0 = list2.get(i14);
            if (Intrinsics.m123810e(C3352y.m14164a(interfaceC3318j0), "Leading")) {
                break;
            }
            i14++;
        }
        InterfaceC3318j0 interfaceC3318j05 = interfaceC3318j0;
        AbstractC3298c1 abstractC3298c1Mo14089Y0 = interfaceC3318j05 != null ? interfaceC3318j05.mo14089Y0(jM134719d) : null;
        int iM11268j = C2832w3.m11268j(abstractC3298c1Mo14089Y0);
        int size2 = list2.size();
        int i15 = 0;
        while (true) {
            if (i15 >= size2) {
                interfaceC3318j02 = null;
                break;
            }
            interfaceC3318j02 = list2.get(i15);
            if (Intrinsics.m123810e(C3352y.m14164a(interfaceC3318j02), "Trailing")) {
                break;
            }
            i15++;
        }
        InterfaceC3318j0 interfaceC3318j06 = interfaceC3318j02;
        AbstractC3298c1 abstractC3298c1Mo14089Y02 = interfaceC3318j06 != null ? interfaceC3318j06.mo14089Y0(C42754c.m134754p(jM134719d, -iM11268j, 0, 2, null)) : null;
        int i16 = -iMo6757S02;
        int i17 = -(iM11268j + C2832w3.m11268j(abstractC3298c1Mo14089Y02));
        long jM134753o = C42754c.m134753o(jM134719d, i17, i16);
        int size3 = list2.size();
        int i18 = 0;
        while (true) {
            if (i18 >= size3) {
                interfaceC3318j03 = null;
                break;
            }
            interfaceC3318j03 = list2.get(i18);
            if (Intrinsics.m123810e(C3352y.m14164a(interfaceC3318j03), "Label")) {
                break;
            }
            i18++;
        }
        InterfaceC3318j0 interfaceC3318j07 = interfaceC3318j03;
        AbstractC3298c1 abstractC3298c1Mo14089Y03 = interfaceC3318j07 != null ? interfaceC3318j07.mo14089Y0(jM134753o) : null;
        if (abstractC3298c1Mo14089Y03 != null) {
            iMo14137Z0 = abstractC3298c1Mo14089Y03.mo14137Z0(C3293b.m13970b());
            if (iMo14137Z0 == Integer.MIN_VALUE) {
                iMo14137Z0 = abstractC3298c1Mo14089Y03.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String();
            }
        } else {
            iMo14137Z0 = 0;
        }
        int iMax = Math.max(iMo14137Z0, iMo6757S0);
        long jM134753o2 = C42754c.m134753o(C42753b.m134719d(j14, 0, 0, 0, 0, 11, null), i17, abstractC3298c1Mo14089Y03 != null ? (i16 - iMo6757S03) - iMax : (-iMo6757S0) - iMo6757S02);
        int size4 = list2.size();
        int i19 = 0;
        while (i19 < size4) {
            InterfaceC3318j0 interfaceC3318j08 = list2.get(i19);
            if (Intrinsics.m123810e(C3352y.m14164a(interfaceC3318j08), "TextField")) {
                AbstractC3298c1 abstractC3298c1Mo14089Y04 = interfaceC3318j08.mo14089Y0(jM134753o2);
                long jM134719d2 = C42753b.m134719d(jM134753o2, 0, 0, 0, 0, 14, null);
                int size5 = list2.size();
                int i24 = 0;
                while (true) {
                    if (i24 >= size5) {
                        interfaceC3318j04 = null;
                        break;
                    }
                    interfaceC3318j04 = list2.get(i24);
                    if (Intrinsics.m123810e(C3352y.m14164a(interfaceC3318j04), "Hint")) {
                        break;
                    }
                    i24++;
                    list2 = list;
                }
                InterfaceC3318j0 interfaceC3318j09 = interfaceC3318j04;
                AbstractC3298c1 abstractC3298c1Mo14089Y05 = interfaceC3318j09 != null ? interfaceC3318j09.mo14089Y0(jM134719d2) : null;
                int iM11320j = C2837x3.m11320j(C2832w3.m11268j(abstractC3298c1Mo14089Y0), C2832w3.m11268j(abstractC3298c1Mo14089Y02), abstractC3298c1Mo14089Y04.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), C2832w3.m11268j(abstractC3298c1Mo14089Y03), C2832w3.m11268j(abstractC3298c1Mo14089Y05), j14);
                int iM11319i = C2837x3.m11319i(abstractC3298c1Mo14089Y04.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), abstractC3298c1Mo14089Y03 != null, iMax, C2832w3.m11267i(abstractC3298c1Mo14089Y0), C2832w3.m11267i(abstractC3298c1Mo14089Y02), C2832w3.m11267i(abstractC3298c1Mo14089Y05), j14, interfaceC3327m02.getDensity(), textFieldMeasurePolicy.paddingValues);
                return InterfaceC3327m0.m14130T0(interfaceC3327m0, iM11320j, iM11319i, null, new C2703c(abstractC3298c1Mo14089Y03, iMo6757S0, iMo14137Z0, iM11320j, iM11319i, abstractC3298c1Mo14089Y04, abstractC3298c1Mo14089Y05, abstractC3298c1Mo14089Y0, abstractC3298c1Mo14089Y02, textFieldMeasurePolicy, iMax, iMo6757S03, interfaceC3327m02), 4, null);
            }
            i19++;
            textFieldMeasurePolicy = this;
            interfaceC3327m02 = interfaceC3327m0;
            list2 = list;
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3321k0
    /* renamed from: d */
    public int mo6307d(@NotNull InterfaceC3340s interfaceC3340s, @NotNull List<? extends InterfaceC3338r> list, int i14) {
        return m10586i(interfaceC3340s, list, i14, C2704d.f14012d);
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3321k0
    /* renamed from: e */
    public int mo6308e(@NotNull InterfaceC3340s interfaceC3340s, @NotNull List<? extends InterfaceC3338r> list, int i14) {
        return m10587j(list, i14, C2705e.f14013d);
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3321k0
    /* renamed from: f */
    public int mo6309f(@NotNull InterfaceC3340s interfaceC3340s, @NotNull List<? extends InterfaceC3338r> list, int i14) {
        return m10586i(interfaceC3340s, list, i14, C2701a.f13997d);
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3321k0
    /* renamed from: h */
    public int mo6310h(@NotNull InterfaceC3340s interfaceC3340s, @NotNull List<? extends InterfaceC3338r> list, int i14) {
        return m10587j(list, i14, C2702b.f13998d);
    }

    /* renamed from: j */
    public final int m10587j(List<? extends InterfaceC3338r> measurables, int height, Function2<? super InterfaceC3338r, ? super Integer, Integer> intrinsicMeasurer) {
        InterfaceC3338r interfaceC3338r;
        InterfaceC3338r interfaceC3338r2;
        InterfaceC3338r interfaceC3338r3;
        InterfaceC3338r interfaceC3338r4;
        int size = measurables.size();
        for (int i14 = 0; i14 < size; i14++) {
            InterfaceC3338r interfaceC3338r5 = measurables.get(i14);
            if (Intrinsics.m123810e(C2832w3.m11264f(interfaceC3338r5), "TextField")) {
                int iIntValue = intrinsicMeasurer.invoke(interfaceC3338r5, Integer.valueOf(height)).intValue();
                int size2 = measurables.size();
                int i15 = 0;
                while (true) {
                    interfaceC3338r = null;
                    if (i15 >= size2) {
                        interfaceC3338r2 = null;
                        break;
                    }
                    interfaceC3338r2 = measurables.get(i15);
                    if (Intrinsics.m123810e(C2832w3.m11264f(interfaceC3338r2), "Label")) {
                        break;
                    }
                    i15++;
                }
                InterfaceC3338r interfaceC3338r6 = interfaceC3338r2;
                int iIntValue2 = interfaceC3338r6 != null ? intrinsicMeasurer.invoke(interfaceC3338r6, Integer.valueOf(height)).intValue() : 0;
                int size3 = measurables.size();
                int i16 = 0;
                while (true) {
                    if (i16 >= size3) {
                        interfaceC3338r3 = null;
                        break;
                    }
                    interfaceC3338r3 = measurables.get(i16);
                    if (Intrinsics.m123810e(C2832w3.m11264f(interfaceC3338r3), "Trailing")) {
                        break;
                    }
                    i16++;
                }
                InterfaceC3338r interfaceC3338r7 = interfaceC3338r3;
                int iIntValue3 = interfaceC3338r7 != null ? intrinsicMeasurer.invoke(interfaceC3338r7, Integer.valueOf(height)).intValue() : 0;
                int size4 = measurables.size();
                int i17 = 0;
                while (true) {
                    if (i17 >= size4) {
                        interfaceC3338r4 = null;
                        break;
                    }
                    interfaceC3338r4 = measurables.get(i17);
                    if (Intrinsics.m123810e(C2832w3.m11264f(interfaceC3338r4), "Leading")) {
                        break;
                    }
                    i17++;
                }
                InterfaceC3338r interfaceC3338r8 = interfaceC3338r4;
                int iIntValue4 = interfaceC3338r8 != null ? intrinsicMeasurer.invoke(interfaceC3338r8, Integer.valueOf(height)).intValue() : 0;
                int size5 = measurables.size();
                int i18 = 0;
                while (true) {
                    if (i18 >= size5) {
                        break;
                    }
                    InterfaceC3338r interfaceC3338r9 = measurables.get(i18);
                    if (Intrinsics.m123810e(C2832w3.m11264f(interfaceC3338r9), "Hint")) {
                        interfaceC3338r = interfaceC3338r9;
                        break;
                    }
                    i18++;
                }
                InterfaceC3338r interfaceC3338r10 = interfaceC3338r;
                return C2837x3.m11320j(iIntValue4, iIntValue3, iIntValue, iIntValue2, interfaceC3338r10 != null ? intrinsicMeasurer.invoke(interfaceC3338r10, Integer.valueOf(height)).intValue() : 0, C2832w3.m11266h());
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }
}
