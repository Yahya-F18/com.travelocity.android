package androidx.compose.material;

import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.p019ui.layout.AbstractC3298c1;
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
import org.jetbrains.annotations.NotNull;
import p165d1.C21067m;
import p165d1.C21068n;
import p396l2.C42753b;
import p396l2.C42754c;
import p437n2.C53612b;

/* compiled from: OutlinedTextField.kt */
@Metadata(m122959d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0002\u0018\u00002\u00020\u0001B3\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ,\u0010\u0015\u001a\u00020\u0014*\u00020\u000e2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016J)\u0010\u001b\u001a\u00020\u0019*\u00020\u00172\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00180\u000f2\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ)\u0010\u001d\u001a\u00020\u0019*\u00020\u00172\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00180\u000f2\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001d\u0010\u001cJ)\u0010\u001f\u001a\u00020\u0019*\u00020\u00172\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00180\u000f2\u0006\u0010\u001e\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001f\u0010\u001cJ)\u0010 \u001a\u00020\u0019*\u00020\u00172\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00180\u000f2\u0006\u0010\u001e\u001a\u00020\u0019H\u0016¢\u0006\u0004\b \u0010\u001cJC\u0010#\u001a\u00020\u0019*\u00020\u00172\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00180\u000f2\u0006\u0010\u001e\u001a\u00020\u00192\u0018\u0010\"\u001a\u0014\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00190!H\u0002¢\u0006\u0004\b#\u0010$JC\u0010%\u001a\u00020\u0019*\u00020\u00172\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00180\u000f2\u0006\u0010\u001a\u001a\u00020\u00192\u0018\u0010\"\u001a\u0014\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00190!H\u0002¢\u0006\u0004\b%\u0010$R \u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010*R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010+\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006,"}, m122960d2 = {"Landroidx/compose/material/OutlinedTextFieldMeasurePolicy;", "Landroidx/compose/ui/layout/k0;", "Lkotlin/Function1;", "Ld1/m;", "", "onLabelMeasured", "", "singleLine", "", "animationProgress", "Landroidx/compose/foundation/layout/f1;", "paddingValues", "<init>", "(Lkotlin/jvm/functions/Function1;ZFLandroidx/compose/foundation/layout/f1;)V", "Landroidx/compose/ui/layout/m0;", "", "Landroidx/compose/ui/layout/j0;", "measurables", "Ll2/b;", "constraints", "Landroidx/compose/ui/layout/l0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/layout/m0;Ljava/util/List;J)Landroidx/compose/ui/layout/l0;", "Landroidx/compose/ui/layout/s;", "Landroidx/compose/ui/layout/r;", "", OTUXParamsKeys.OT_UX_WIDTH, PhoneLaunchActivity.TAG, "(Landroidx/compose/ui/layout/s;Ljava/util/List;I)I", "d", OTUXParamsKeys.OT_UX_HEIGHT, "h", "e", "Lkotlin/Function2;", "intrinsicMeasurer", "j", "(Landroidx/compose/ui/layout/s;Ljava/util/List;ILkotlin/jvm/functions/Function2;)I", "i", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lkotlin/jvm/functions/Function1;", "b", "Z", "F", "Landroidx/compose/foundation/layout/f1;", "material_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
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
    /* renamed from: androidx.compose.material.OutlinedTextFieldMeasurePolicy$a */
    public static final class C2676a extends Lambda implements Function2<InterfaceC3338r, Integer, Integer> {

        /* renamed from: d */
        public static final C2676a f13862d = new C2676a();

        public C2676a() {
            super(2);
        }

        @NotNull
        /* renamed from: a */
        public final Integer m10549a(@NotNull InterfaceC3338r interfaceC3338r, int i14) {
            return Integer.valueOf(interfaceC3338r.mo14136o0(i14));
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Integer invoke(InterfaceC3338r interfaceC3338r, Integer num) {
            return m10549a(interfaceC3338r, num.intValue());
        }
    }

    /* compiled from: OutlinedTextField.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Landroidx/compose/ui/layout/r;", "intrinsicMeasurable", "", "h", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/r;I)Ljava/lang/Integer;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material.OutlinedTextFieldMeasurePolicy$b */
    public static final class C2677b extends Lambda implements Function2<InterfaceC3338r, Integer, Integer> {

        /* renamed from: d */
        public static final C2677b f13863d = new C2677b();

        public C2677b() {
            super(2);
        }

        @NotNull
        /* renamed from: a */
        public final Integer m10550a(@NotNull InterfaceC3338r interfaceC3338r, int i14) {
            return Integer.valueOf(interfaceC3338r.mo14134W0(i14));
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Integer invoke(InterfaceC3338r interfaceC3338r, Integer num) {
            return m10550a(interfaceC3338r, num.intValue());
        }
    }

    /* compiled from: OutlinedTextField.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/layout/c1$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/c1$a;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material.OutlinedTextFieldMeasurePolicy$c */
    public static final class C2678c extends Lambda implements Function1<AbstractC3298c1.a, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f13864d;

        /* renamed from: e */
        public final /* synthetic */ int f13865e;

        /* renamed from: f */
        public final /* synthetic */ AbstractC3298c1 f13866f;

        /* renamed from: g */
        public final /* synthetic */ AbstractC3298c1 f13867g;

        /* renamed from: h */
        public final /* synthetic */ AbstractC3298c1 f13868h;

        /* renamed from: i */
        public final /* synthetic */ AbstractC3298c1 f13869i;

        /* renamed from: j */
        public final /* synthetic */ AbstractC3298c1 f13870j;

        /* renamed from: k */
        public final /* synthetic */ AbstractC3298c1 f13871k;

        /* renamed from: l */
        public final /* synthetic */ OutlinedTextFieldMeasurePolicy f13872l;

        /* renamed from: m */
        public final /* synthetic */ InterfaceC3327m0 f13873m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2678c(int i14, int i15, AbstractC3298c1 abstractC3298c1, AbstractC3298c1 abstractC3298c12, AbstractC3298c1 abstractC3298c13, AbstractC3298c1 abstractC3298c14, AbstractC3298c1 abstractC3298c15, AbstractC3298c1 abstractC3298c16, OutlinedTextFieldMeasurePolicy outlinedTextFieldMeasurePolicy, InterfaceC3327m0 interfaceC3327m0) {
            super(1);
            this.f13864d = i14;
            this.f13865e = i15;
            this.f13866f = abstractC3298c1;
            this.f13867g = abstractC3298c12;
            this.f13868h = abstractC3298c13;
            this.f13869i = abstractC3298c14;
            this.f13870j = abstractC3298c15;
            this.f13871k = abstractC3298c16;
            this.f13872l = outlinedTextFieldMeasurePolicy;
            this.f13873m = interfaceC3327m0;
        }

        /* renamed from: a */
        public final void m10551a(@NotNull AbstractC3298c1.a aVar) {
            C2763j2.m10906j(aVar, this.f13864d, this.f13865e, this.f13866f, this.f13867g, this.f13868h, this.f13869i, this.f13870j, this.f13871k, this.f13872l.animationProgress, this.f13872l.singleLine, this.f13873m.getDensity(), this.f13873m.getLayoutDirection(), this.f13872l.paddingValues);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC3298c1.a aVar) {
            m10551a(aVar);
            return Unit.f159932a;
        }
    }

    /* compiled from: OutlinedTextField.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Landroidx/compose/ui/layout/r;", "intrinsicMeasurable", "", "w", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/r;I)Ljava/lang/Integer;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material.OutlinedTextFieldMeasurePolicy$d */
    public static final class C2679d extends Lambda implements Function2<InterfaceC3338r, Integer, Integer> {

        /* renamed from: d */
        public static final C2679d f13874d = new C2679d();

        public C2679d() {
            super(2);
        }

        @NotNull
        /* renamed from: a */
        public final Integer m10552a(@NotNull InterfaceC3338r interfaceC3338r, int i14) {
            return Integer.valueOf(interfaceC3338r.mo14132I0(i14));
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Integer invoke(InterfaceC3338r interfaceC3338r, Integer num) {
            return m10552a(interfaceC3338r, num.intValue());
        }
    }

    /* compiled from: OutlinedTextField.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Landroidx/compose/ui/layout/r;", "intrinsicMeasurable", "", "h", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/r;I)Ljava/lang/Integer;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material.OutlinedTextFieldMeasurePolicy$e */
    public static final class C2680e extends Lambda implements Function2<InterfaceC3338r, Integer, Integer> {

        /* renamed from: d */
        public static final C2680e f13875d = new C2680e();

        public C2680e() {
            super(2);
        }

        @NotNull
        /* renamed from: a */
        public final Integer m10553a(@NotNull InterfaceC3338r interfaceC3338r, int i14) {
            return Integer.valueOf(interfaceC3338r.mo14133R0(i14));
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Integer invoke(InterfaceC3338r interfaceC3338r, Integer num) {
            return m10553a(interfaceC3338r, num.intValue());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public OutlinedTextFieldMeasurePolicy(@NotNull Function1<? super C21067m, Unit> function1, boolean z14, float f14, @NotNull InterfaceC2006f1 interfaceC2006f1) {
        this.onLabelMeasured = function1;
        this.singleLine = z14;
        this.animationProgress = f14;
        this.paddingValues = interfaceC2006f1;
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3321k0
    @NotNull
    /* renamed from: c */
    public InterfaceC3324l0 mo6306c(@NotNull InterfaceC3327m0 interfaceC3327m0, @NotNull List<? extends InterfaceC3318j0> list, long j14) {
        InterfaceC3318j0 interfaceC3318j0;
        InterfaceC3318j0 interfaceC3318j02;
        InterfaceC3318j0 interfaceC3318j03;
        InterfaceC3318j0 interfaceC3318j04;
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
        InterfaceC3318j0 interfaceC3318j05 = interfaceC3318j0;
        AbstractC3298c1 abstractC3298c1Mo14089Y0 = interfaceC3318j05 != null ? interfaceC3318j05.mo14089Y0(jM134719d) : null;
        int iM11268j = C2832w3.m11268j(abstractC3298c1Mo14089Y0);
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
        InterfaceC3318j0 interfaceC3318j06 = interfaceC3318j02;
        AbstractC3298c1 abstractC3298c1Mo14089Y02 = interfaceC3318j06 != null ? interfaceC3318j06.mo14089Y0(C42754c.m134754p(jM134719d, -iM11268j, 0, 2, null)) : null;
        int iM11268j2 = iM11268j + C2832w3.m11268j(abstractC3298c1Mo14089Y02);
        int iMo6757S02 = interfaceC3327m02.mo6757S0(outlinedTextFieldMeasurePolicy.paddingValues.mo7410b(interfaceC3327m02.getLayoutDirection())) + interfaceC3327m02.mo6757S0(outlinedTextFieldMeasurePolicy.paddingValues.mo7411c(interfaceC3327m02.getLayoutDirection()));
        int i16 = -iM11268j2;
        int i17 = -iMo6757S0;
        long jM134753o = C42754c.m134753o(jM134719d, C53612b.m168074c(i16 - iMo6757S02, -iMo6757S02, outlinedTextFieldMeasurePolicy.animationProgress), i17);
        int size3 = list.size();
        int i18 = 0;
        while (true) {
            if (i18 >= size3) {
                interfaceC3318j03 = null;
                break;
            }
            interfaceC3318j03 = list.get(i18);
            if (Intrinsics.m123810e(C3352y.m14164a(interfaceC3318j03), "Label")) {
                break;
            }
            i18++;
        }
        InterfaceC3318j0 interfaceC3318j07 = interfaceC3318j03;
        AbstractC3298c1 abstractC3298c1Mo14089Y03 = interfaceC3318j07 != null ? interfaceC3318j07.mo14089Y0(jM134753o) : null;
        outlinedTextFieldMeasurePolicy.onLabelMeasured.invoke(C21067m.m61962c(abstractC3298c1Mo14089Y03 != null ? C21068n.m61976a(abstractC3298c1Mo14089Y03.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), abstractC3298c1Mo14089Y03.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String()) : C21067m.INSTANCE.m61975b()));
        long j15 = j14;
        long jM134719d2 = C42753b.m134719d(C42754c.m134753o(j15, i16, i17 - Math.max(C2832w3.m11267i(abstractC3298c1Mo14089Y03) / 2, interfaceC3327m02.mo6757S0(outlinedTextFieldMeasurePolicy.paddingValues.getTop()))), 0, 0, 0, 0, 11, null);
        int size4 = list.size();
        int i19 = 0;
        while (i19 < size4) {
            InterfaceC3318j0 interfaceC3318j08 = list.get(i19);
            if (Intrinsics.m123810e(C3352y.m14164a(interfaceC3318j08), "TextField")) {
                AbstractC3298c1 abstractC3298c1Mo14089Y04 = interfaceC3318j08.mo14089Y0(jM134719d2);
                long jM134719d3 = C42753b.m134719d(jM134719d2, 0, 0, 0, 0, 14, null);
                int size5 = list.size();
                int i24 = 0;
                while (true) {
                    if (i24 >= size5) {
                        interfaceC3318j04 = null;
                        break;
                    }
                    interfaceC3318j04 = list.get(i24);
                    if (Intrinsics.m123810e(C3352y.m14164a(interfaceC3318j04), "Hint")) {
                        break;
                    }
                    i24++;
                }
                InterfaceC3318j0 interfaceC3318j09 = interfaceC3318j04;
                AbstractC3298c1 abstractC3298c1Mo14089Y05 = interfaceC3318j09 != null ? interfaceC3318j09.mo14089Y0(jM134719d3) : null;
                int iM10904h = C2763j2.m10904h(C2832w3.m11268j(abstractC3298c1Mo14089Y0), C2832w3.m11268j(abstractC3298c1Mo14089Y02), abstractC3298c1Mo14089Y04.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), C2832w3.m11268j(abstractC3298c1Mo14089Y03), C2832w3.m11268j(abstractC3298c1Mo14089Y05), outlinedTextFieldMeasurePolicy.animationProgress, j15, interfaceC3327m02.getDensity(), outlinedTextFieldMeasurePolicy.paddingValues);
                int iM10903g = C2763j2.m10903g(C2832w3.m11267i(abstractC3298c1Mo14089Y0), C2832w3.m11267i(abstractC3298c1Mo14089Y02), abstractC3298c1Mo14089Y04.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), C2832w3.m11267i(abstractC3298c1Mo14089Y03), C2832w3.m11267i(abstractC3298c1Mo14089Y05), outlinedTextFieldMeasurePolicy.animationProgress, j14, interfaceC3327m0.getDensity(), outlinedTextFieldMeasurePolicy.paddingValues);
                int size6 = list.size();
                int i25 = 0;
                while (i25 < size6) {
                    InterfaceC3318j0 interfaceC3318j010 = list.get(i25);
                    if (Intrinsics.m123810e(C3352y.m14164a(interfaceC3318j010), "border")) {
                        AbstractC3298c1 abstractC3298c1 = abstractC3298c1Mo14089Y04;
                        int i26 = iM10904h;
                        int i27 = iM10903g;
                        return InterfaceC3327m0.m14130T0(interfaceC3327m0, i26, i27, null, new C2678c(i27, i26, abstractC3298c1Mo14089Y0, abstractC3298c1Mo14089Y02, abstractC3298c1, abstractC3298c1Mo14089Y03, abstractC3298c1Mo14089Y05, interfaceC3318j010.mo14089Y0(C42754c.m134739a(iM10904h != Integer.MAX_VALUE ? iM10904h : 0, iM10904h, iM10903g != Integer.MAX_VALUE ? iM10903g : 0, iM10903g)), outlinedTextFieldMeasurePolicy, interfaceC3327m0), 4, null);
                    }
                    i25++;
                    abstractC3298c1Mo14089Y04 = abstractC3298c1Mo14089Y04;
                    iM10904h = iM10904h;
                    abstractC3298c1Mo14089Y0 = abstractC3298c1Mo14089Y0;
                    iM10903g = iM10903g;
                    outlinedTextFieldMeasurePolicy = this;
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            }
            i19++;
            outlinedTextFieldMeasurePolicy = this;
            interfaceC3327m02 = interfaceC3327m0;
            j15 = j14;
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3321k0
    /* renamed from: d */
    public int mo6307d(@NotNull InterfaceC3340s interfaceC3340s, @NotNull List<? extends InterfaceC3338r> list, int i14) {
        return m10547i(interfaceC3340s, list, i14, C2679d.f13874d);
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3321k0
    /* renamed from: e */
    public int mo6308e(@NotNull InterfaceC3340s interfaceC3340s, @NotNull List<? extends InterfaceC3338r> list, int i14) {
        return m10548j(interfaceC3340s, list, i14, C2680e.f13875d);
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3321k0
    /* renamed from: f */
    public int mo6309f(@NotNull InterfaceC3340s interfaceC3340s, @NotNull List<? extends InterfaceC3338r> list, int i14) {
        return m10547i(interfaceC3340s, list, i14, C2676a.f13862d);
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3321k0
    /* renamed from: h */
    public int mo6310h(@NotNull InterfaceC3340s interfaceC3340s, @NotNull List<? extends InterfaceC3338r> list, int i14) {
        return m10548j(interfaceC3340s, list, i14, C2677b.f13863d);
    }

    /* renamed from: i */
    public final int m10547i(InterfaceC3340s interfaceC3340s, List<? extends InterfaceC3338r> list, int i14, Function2<? super InterfaceC3338r, ? super Integer, Integer> function2) {
        InterfaceC3338r interfaceC3338r;
        InterfaceC3338r interfaceC3338r2;
        int iM10907k;
        int iIntValue;
        InterfaceC3338r interfaceC3338r3;
        int iIntValue2;
        InterfaceC3338r interfaceC3338r4;
        int size = list.size();
        int i15 = 0;
        while (true) {
            interfaceC3338r = null;
            if (i15 >= size) {
                interfaceC3338r2 = null;
                break;
            }
            interfaceC3338r2 = list.get(i15);
            if (Intrinsics.m123810e(C2832w3.m11264f(interfaceC3338r2), "Leading")) {
                break;
            }
            i15++;
        }
        InterfaceC3338r interfaceC3338r5 = interfaceC3338r2;
        if (interfaceC3338r5 != null) {
            iM10907k = C2763j2.m10907k(i14, interfaceC3338r5.mo14134W0(Integer.MAX_VALUE));
            iIntValue = function2.invoke(interfaceC3338r5, Integer.valueOf(i14)).intValue();
        } else {
            iM10907k = i14;
            iIntValue = 0;
        }
        int size2 = list.size();
        int i16 = 0;
        while (true) {
            if (i16 >= size2) {
                interfaceC3338r3 = null;
                break;
            }
            interfaceC3338r3 = list.get(i16);
            if (Intrinsics.m123810e(C2832w3.m11264f(interfaceC3338r3), "Trailing")) {
                break;
            }
            i16++;
        }
        InterfaceC3338r interfaceC3338r6 = interfaceC3338r3;
        if (interfaceC3338r6 != null) {
            iM10907k = C2763j2.m10907k(iM10907k, interfaceC3338r6.mo14134W0(Integer.MAX_VALUE));
            iIntValue2 = function2.invoke(interfaceC3338r6, Integer.valueOf(i14)).intValue();
        } else {
            iIntValue2 = 0;
        }
        int size3 = list.size();
        int i17 = 0;
        while (true) {
            if (i17 >= size3) {
                interfaceC3338r4 = null;
                break;
            }
            interfaceC3338r4 = list.get(i17);
            if (Intrinsics.m123810e(C2832w3.m11264f(interfaceC3338r4), "Label")) {
                break;
            }
            i17++;
        }
        InterfaceC3338r interfaceC3338r7 = interfaceC3338r4;
        int iIntValue3 = interfaceC3338r7 != null ? function2.invoke(interfaceC3338r7, Integer.valueOf(C53612b.m168074c(iM10907k, i14, this.animationProgress))).intValue() : 0;
        int size4 = list.size();
        for (int i18 = 0; i18 < size4; i18++) {
            InterfaceC3338r interfaceC3338r8 = list.get(i18);
            if (Intrinsics.m123810e(C2832w3.m11264f(interfaceC3338r8), "TextField")) {
                int iIntValue4 = function2.invoke(interfaceC3338r8, Integer.valueOf(iM10907k)).intValue();
                int size5 = list.size();
                int i19 = 0;
                while (true) {
                    if (i19 >= size5) {
                        break;
                    }
                    InterfaceC3338r interfaceC3338r9 = list.get(i19);
                    if (Intrinsics.m123810e(C2832w3.m11264f(interfaceC3338r9), "Hint")) {
                        interfaceC3338r = interfaceC3338r9;
                        break;
                    }
                    i19++;
                }
                InterfaceC3338r interfaceC3338r10 = interfaceC3338r;
                return C2763j2.m10903g(iIntValue, iIntValue2, iIntValue4, iIntValue3, interfaceC3338r10 != null ? function2.invoke(interfaceC3338r10, Integer.valueOf(iM10907k)).intValue() : 0, this.animationProgress, C2832w3.m11266h(), interfaceC3340s.getDensity(), this.paddingValues);
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    /* renamed from: j */
    public final int m10548j(InterfaceC3340s interfaceC3340s, List<? extends InterfaceC3338r> list, int i14, Function2<? super InterfaceC3338r, ? super Integer, Integer> function2) {
        InterfaceC3338r interfaceC3338r;
        InterfaceC3338r interfaceC3338r2;
        InterfaceC3338r interfaceC3338r3;
        InterfaceC3338r interfaceC3338r4;
        int size = list.size();
        for (int i15 = 0; i15 < size; i15++) {
            InterfaceC3338r interfaceC3338r5 = list.get(i15);
            if (Intrinsics.m123810e(C2832w3.m11264f(interfaceC3338r5), "TextField")) {
                int iIntValue = function2.invoke(interfaceC3338r5, Integer.valueOf(i14)).intValue();
                int size2 = list.size();
                int i16 = 0;
                while (true) {
                    interfaceC3338r = null;
                    if (i16 >= size2) {
                        interfaceC3338r2 = null;
                        break;
                    }
                    interfaceC3338r2 = list.get(i16);
                    if (Intrinsics.m123810e(C2832w3.m11264f(interfaceC3338r2), "Label")) {
                        break;
                    }
                    i16++;
                }
                InterfaceC3338r interfaceC3338r6 = interfaceC3338r2;
                int iIntValue2 = interfaceC3338r6 != null ? function2.invoke(interfaceC3338r6, Integer.valueOf(i14)).intValue() : 0;
                int size3 = list.size();
                int i17 = 0;
                while (true) {
                    if (i17 >= size3) {
                        interfaceC3338r3 = null;
                        break;
                    }
                    interfaceC3338r3 = list.get(i17);
                    if (Intrinsics.m123810e(C2832w3.m11264f(interfaceC3338r3), "Trailing")) {
                        break;
                    }
                    i17++;
                }
                InterfaceC3338r interfaceC3338r7 = interfaceC3338r3;
                int iIntValue3 = interfaceC3338r7 != null ? function2.invoke(interfaceC3338r7, Integer.valueOf(i14)).intValue() : 0;
                int size4 = list.size();
                int i18 = 0;
                while (true) {
                    if (i18 >= size4) {
                        interfaceC3338r4 = null;
                        break;
                    }
                    interfaceC3338r4 = list.get(i18);
                    if (Intrinsics.m123810e(C2832w3.m11264f(interfaceC3338r4), "Leading")) {
                        break;
                    }
                    i18++;
                }
                InterfaceC3338r interfaceC3338r8 = interfaceC3338r4;
                int iIntValue4 = interfaceC3338r8 != null ? function2.invoke(interfaceC3338r8, Integer.valueOf(i14)).intValue() : 0;
                int size5 = list.size();
                int i19 = 0;
                while (true) {
                    if (i19 >= size5) {
                        break;
                    }
                    InterfaceC3338r interfaceC3338r9 = list.get(i19);
                    if (Intrinsics.m123810e(C2832w3.m11264f(interfaceC3338r9), "Hint")) {
                        interfaceC3338r = interfaceC3338r9;
                        break;
                    }
                    i19++;
                }
                InterfaceC3338r interfaceC3338r10 = interfaceC3338r;
                return C2763j2.m10904h(iIntValue4, iIntValue3, iIntValue, iIntValue2, interfaceC3338r10 != null ? function2.invoke(interfaceC3338r10, Integer.valueOf(i14)).intValue() : 0, this.animationProgress, C2832w3.m11266h(), interfaceC3340s.getDensity(), this.paddingValues);
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }
}
