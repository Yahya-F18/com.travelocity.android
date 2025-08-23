package ab3;

import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.C1962k;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3082j;
import androidx.compose.p019ui.graphics.C3213q;
import androidx.compose.p019ui.graphics.InterfaceC3195l1;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import jd3.CellBorder;
import jd3.EGDSTableAttributes;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import p165d1.C21067m;
import p226f1.InterfaceC26244f;
import p689w1.EnumC78664a;

/* compiled from: TableModiferExtensions.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\n\u001a6\u0010\b\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H\u0000ø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\u001a?\u0010\u0012\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u000eH\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001aL\u0010\u001d\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001a\u001a\u00020\u00032\b\b\u0002\u0010\u001b\u001a\u00020\u00032\b\b\u0002\u0010\u001c\u001a\u00020\u0003H\u0001ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001e\u001aA\u0010#\u001a\u00020\u0000*\u00020\u00002\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b#\u0010$\u001a/\u0010*\u001a\u00020)*\u00020%2\u0006\u0010&\u001a\u00020\f2\b\b\u0002\u0010'\u001a\u00020\u000e2\b\b\u0002\u0010(\u001a\u00020\u000eH\u0002¢\u0006\u0004\b*\u0010+\u001a+\u0010,\u001a\u00020)*\u00020%2\u0006\u0010&\u001a\u00020\f2\u0006\u0010'\u001a\u00020\u000e2\u0006\u0010(\u001a\u00020\u000eH\u0002¢\u0006\u0004\b,\u0010+\u001a/\u0010/\u001a\u00020)*\u00020%2\u0006\u0010&\u001a\u00020\f2\b\b\u0002\u0010-\u001a\u00020\u000e2\b\b\u0002\u0010.\u001a\u00020\u000eH\u0002¢\u0006\u0004\b/\u0010+\u001a/\u00100\u001a\u00020)*\u00020%2\u0006\u0010&\u001a\u00020\f2\b\b\u0002\u0010-\u001a\u00020\u000e2\b\b\u0002\u0010.\u001a\u00020\u000eH\u0002¢\u0006\u0004\b0\u0010+\u001a3\u00101\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u000eH\u0002¢\u0006\u0004\b1\u00102\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u00063"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "Ljd3/f$e;", "tableBorderType", "Landroidx/compose/ui/graphics/Color;", "tableBorderColor", "Ll2/h;", "tableCornerRadius", "tableBorderWidth", "j", "(Landroidx/compose/ui/Modifier;Ljd3/f$e;JFF)Landroidx/compose/ui/Modifier;", "Ljd3/f$a;", "cellBorderType", "Ljd3/a;", "cellBorderStyle", "", "lastColumn", "lastRow", "expand", "m", "(Landroidx/compose/ui/Modifier;Ljd3/f$a;Ljd3/a;ZZZ)Landroidx/compose/ui/Modifier;", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "Lw1/a;", "toggleableState", "Ljd3/f$b;", "rowBackground", "tableCellStandardBackgroundColor", "tableCellStripeBackgroundColor", "tableCellSelectedBackgroundColor", "k", "(Landroidx/compose/ui/Modifier;ILw1/a;Ljd3/f$b;JJJLandroidx/compose/runtime/a;II)Landroidx/compose/ui/Modifier;", "start", "top", "end", "bottom", "l", "(Landroidx/compose/ui/Modifier;Ljd3/a;Ljd3/a;Ljd3/a;Ljd3/a;)Landroidx/compose/ui/Modifier;", "Lf1/f;", "cellBorder", "shareStart", "shareEnd", "", "i", "(Lf1/f;Ljd3/a;ZZ)V", PhoneLaunchActivity.TAG, "shareTop", "shareBottom", "h", "g", "e", "(Landroidx/compose/ui/Modifier;ZLjd3/a;ZZ)Landroidx/compose/ui/Modifier;", "core_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: ab3.i */
/* loaded from: classes7.dex */
public final class C0438i {

    /* compiled from: TableModiferExtensions.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: ab3.i$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f2219a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f2220b;

        static {
            int[] iArr = new int[EGDSTableAttributes.e.values().length];
            try {
                iArr[EGDSTableAttributes.e.f140109f.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EGDSTableAttributes.e.f140108e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EGDSTableAttributes.e.f140107d.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f2219a = iArr;
            int[] iArr2 = new int[EGDSTableAttributes.a.values().length];
            try {
                iArr2[EGDSTableAttributes.a.f140088e.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[EGDSTableAttributes.a.f140089f.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[EGDSTableAttributes.a.f140090g.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[EGDSTableAttributes.a.f140087d.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            f2220b = iArr2;
        }
    }

    /* compiled from: TableModiferExtensions.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lf1/f;", "", "invoke", "(Lf1/f;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: ab3.i$b */
    public static final class b extends Lambda implements Function1<InterfaceC26244f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ CellBorder f2221d;

        /* renamed from: e */
        public final /* synthetic */ CellBorder f2222e;

        /* renamed from: f */
        public final /* synthetic */ CellBorder f2223f;

        /* renamed from: g */
        public final /* synthetic */ CellBorder f2224g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(CellBorder cellBorder, CellBorder cellBorder2, CellBorder cellBorder3, CellBorder cellBorder4) {
            super(1);
            this.f2221d = cellBorder;
            this.f2222e = cellBorder2;
            this.f2223f = cellBorder3;
            this.f2224g = cellBorder4;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC26244f interfaceC26244f) {
            invoke2(interfaceC26244f);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC26244f drawBehind) {
            Intrinsics.checkNotNullParameter(drawBehind, "$this$drawBehind");
            CellBorder cellBorder = this.f2221d;
            if (cellBorder != null) {
                C0438i.m1308h(drawBehind, cellBorder, this.f2222e != null, this.f2224g != null);
            }
            CellBorder cellBorder2 = this.f2222e;
            if (cellBorder2 != null) {
                C0438i.m1309i(drawBehind, cellBorder2, this.f2221d != null, this.f2223f != null);
            }
            CellBorder cellBorder3 = this.f2223f;
            if (cellBorder3 != null) {
                C0438i.m1307g(drawBehind, cellBorder3, this.f2222e != null, this.f2224g != null);
            }
            CellBorder cellBorder4 = this.f2224g;
            if (cellBorder4 != null) {
                C0438i.m1306f(drawBehind, cellBorder4, this.f2221d != null, this.f2223f != null);
            }
        }
    }

    /* renamed from: e */
    public static final Modifier m1305e(Modifier modifier, boolean z14, CellBorder cellBorder, boolean z15, boolean z16) {
        return m1314n(modifier, null, null, !z14 ? cellBorder : null, (z15 || z16) ? null : cellBorder, 3, null);
    }

    /* renamed from: f */
    public static final void m1306f(InterfaceC26244f interfaceC26244f, CellBorder cellBorder, boolean z14, boolean z15) {
        float fMo6765w1 = interfaceC26244f.mo6765w1(cellBorder.getStrokeWidth());
        if (fMo6765w1 == 0.0f) {
            return;
        }
        InterfaceC3195l1 interfaceC3195l1M13537a = C3213q.m13537a();
        float fM61968i = C21067m.m61968i(interfaceC26244f.mo77893d());
        float fM61966g = C21067m.m61966g(interfaceC26244f.mo77893d());
        interfaceC3195l1M13537a.mo13464a(0.0f, fM61966g);
        float f14 = fM61966g - fMo6765w1;
        interfaceC3195l1M13537a.mo13465b(z14 ? fMo6765w1 : 0.0f, f14);
        interfaceC3195l1M13537a.mo13465b(z15 ? fM61968i - fMo6765w1 : fM61968i, f14);
        interfaceC3195l1M13537a.mo13465b(fM61968i, fM61966g);
        interfaceC3195l1M13537a.close();
        InterfaceC26244f.m77891r1(interfaceC26244f, interfaceC3195l1M13537a, cellBorder.getColor(), 0.0f, null, null, 0, 60, null);
    }

    /* renamed from: g */
    public static final void m1307g(InterfaceC26244f interfaceC26244f, CellBorder cellBorder, boolean z14, boolean z15) {
        float fMo6765w1 = interfaceC26244f.mo6765w1(cellBorder.getStrokeWidth());
        if (fMo6765w1 == 0.0f) {
            return;
        }
        InterfaceC3195l1 interfaceC3195l1M13537a = C3213q.m13537a();
        float fM61968i = C21067m.m61968i(interfaceC26244f.mo77893d());
        float fM61966g = C21067m.m61966g(interfaceC26244f.mo77893d());
        interfaceC3195l1M13537a.mo13464a(fM61968i, 0.0f);
        float f14 = fM61968i - fMo6765w1;
        interfaceC3195l1M13537a.mo13465b(f14, z14 ? fMo6765w1 : 0.0f);
        interfaceC3195l1M13537a.mo13465b(f14, z15 ? fM61966g - fMo6765w1 : fM61966g);
        interfaceC3195l1M13537a.mo13465b(fM61968i, fM61966g);
        interfaceC3195l1M13537a.close();
        InterfaceC26244f.m77891r1(interfaceC26244f, interfaceC3195l1M13537a, cellBorder.getColor(), 0.0f, null, null, 0, 60, null);
    }

    /* renamed from: h */
    public static final void m1308h(InterfaceC26244f interfaceC26244f, CellBorder cellBorder, boolean z14, boolean z15) {
        float fMo6765w1 = interfaceC26244f.mo6765w1(cellBorder.getStrokeWidth());
        if (fMo6765w1 == 0.0f) {
            return;
        }
        InterfaceC3195l1 interfaceC3195l1M13537a = C3213q.m13537a();
        interfaceC3195l1M13537a.mo13464a(0.0f, 0.0f);
        interfaceC3195l1M13537a.mo13465b(fMo6765w1, z14 ? fMo6765w1 : 0.0f);
        float fM61966g = C21067m.m61966g(interfaceC26244f.mo77893d());
        interfaceC3195l1M13537a.mo13465b(fMo6765w1, z15 ? fM61966g - fMo6765w1 : fM61966g);
        interfaceC3195l1M13537a.mo13465b(0.0f, fM61966g);
        interfaceC3195l1M13537a.close();
        InterfaceC26244f.m77891r1(interfaceC26244f, interfaceC3195l1M13537a, cellBorder.getColor(), 0.0f, null, null, 0, 60, null);
    }

    /* renamed from: i */
    public static final void m1309i(InterfaceC26244f interfaceC26244f, CellBorder cellBorder, boolean z14, boolean z15) {
        float fMo6765w1 = interfaceC26244f.mo6765w1(cellBorder.getStrokeWidth());
        if (fMo6765w1 == 0.0f) {
            return;
        }
        InterfaceC3195l1 interfaceC3195l1M13537a = C3213q.m13537a();
        interfaceC3195l1M13537a.mo13464a(0.0f, 0.0f);
        interfaceC3195l1M13537a.mo13465b(z14 ? fMo6765w1 : 0.0f, fMo6765w1);
        float fM61968i = C21067m.m61968i(interfaceC26244f.mo77893d());
        interfaceC3195l1M13537a.mo13465b(z15 ? fM61968i - fMo6765w1 : fM61968i, fMo6765w1);
        interfaceC3195l1M13537a.mo13465b(fM61968i, 0.0f);
        interfaceC3195l1M13537a.close();
        InterfaceC26244f.m77891r1(interfaceC26244f, interfaceC3195l1M13537a, cellBorder.getColor(), 0.0f, null, null, 0, 60, null);
    }

    @NotNull
    /* renamed from: j */
    public static final Modifier m1310j(@NotNull Modifier tableBorder, @NotNull EGDSTableAttributes.e tableBorderType, long j14, float f14, float f15) {
        Intrinsics.checkNotNullParameter(tableBorder, "$this$tableBorder");
        Intrinsics.checkNotNullParameter(tableBorderType, "tableBorderType");
        int i14 = a.f2219a[tableBorderType.ordinal()];
        if (i14 == 1) {
            return BorderKt.m6643e(tableBorder, C1962k.m7183a(f15, j14), C2329e.m8720d(f14));
        }
        if (i14 == 2) {
            return BorderKt.m6644f(tableBorder, C1962k.m7183a(f15, j14), null, 2, null);
        }
        if (i14 == 3) {
            return tableBorder;
        }
        throw new NoWhenBranchMatchedException();
    }

    @NotNull
    /* renamed from: k */
    public static final Modifier m1311k(@NotNull Modifier tableCellBackground, int i14, @NotNull EnumC78664a toggleableState, @NotNull EGDSTableAttributes.b rowBackground, long j14, long j15, long j16, InterfaceC3048a interfaceC3048a, int i15, int i16) {
        Intrinsics.checkNotNullParameter(tableCellBackground, "$this$tableCellBackground");
        Intrinsics.checkNotNullParameter(toggleableState, "toggleableState");
        Intrinsics.checkNotNullParameter(rowBackground, "rowBackground");
        interfaceC3048a.mo12271u(-573655873);
        long jM1253b = (i16 & 8) != 0 ? C0433d.f2090a.m1253b(interfaceC3048a, 6) : j14;
        long jM1254c = (i16 & 16) != 0 ? C0433d.f2090a.m1254c(interfaceC3048a, 6) : j15;
        long jM1257f = (i16 & 32) != 0 ? C0433d.f2090a.m1257f(interfaceC3048a, 6) : j16;
        if (C3049b.m12463J()) {
            C3049b.m12472S(-573655873, i15, -1, "com.expediagroup.egds.components.core.composables.table.tableCellBackground (TableModiferExtensions.kt:74)");
        }
        Modifier modifierM6778d = toggleableState == EnumC78664a.On ? C1882e.m6778d(tableCellBackground, jM1257f, null, 2, null) : (rowBackground == EGDSTableAttributes.b.f140094e && i14 % 2 == 0) ? C1882e.m6778d(tableCellBackground, jM1254c, null, 2, null) : C1882e.m6778d(tableCellBackground, jM1253b, null, 2, null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return modifierM6778d;
    }

    @NotNull
    /* renamed from: l */
    public static final Modifier m1312l(@NotNull Modifier modifier, CellBorder cellBorder, CellBorder cellBorder2, CellBorder cellBorder3, CellBorder cellBorder4) {
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        return C3082j.m12847b(modifier, new b(cellBorder, cellBorder2, cellBorder3, cellBorder4));
    }

    @NotNull
    /* renamed from: m */
    public static final Modifier m1313m(@NotNull Modifier modifier, @NotNull EGDSTableAttributes.a cellBorderType, @NotNull CellBorder cellBorderStyle, boolean z14, boolean z15, boolean z16) {
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        Intrinsics.checkNotNullParameter(cellBorderType, "cellBorderType");
        Intrinsics.checkNotNullParameter(cellBorderStyle, "cellBorderStyle");
        int i14 = a.f2220b[cellBorderType.ordinal()];
        if (i14 == 1) {
            return (z15 || z16) ? modifier : m1314n(modifier, null, null, null, cellBorderStyle, 7, null);
        }
        if (i14 != 2) {
            if (i14 == 3) {
                return m1305e(modifier, z14, cellBorderStyle, z15, z16);
            }
            if (i14 != 4) {
                throw new NoWhenBranchMatchedException();
            }
        } else if (!z14) {
            return m1314n(modifier, null, null, cellBorderStyle, null, 11, null);
        }
        return modifier;
    }

    /* renamed from: n */
    public static /* synthetic */ Modifier m1314n(Modifier modifier, CellBorder cellBorder, CellBorder cellBorder2, CellBorder cellBorder3, CellBorder cellBorder4, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            cellBorder = null;
        }
        if ((i14 & 2) != 0) {
            cellBorder2 = null;
        }
        if ((i14 & 4) != 0) {
            cellBorder3 = null;
        }
        if ((i14 & 8) != 0) {
            cellBorder4 = null;
        }
        return m1312l(modifier, cellBorder, cellBorder2, cellBorder3, cellBorder4);
    }

    /* renamed from: o */
    public static /* synthetic */ Modifier m1315o(Modifier modifier, EGDSTableAttributes.a aVar, CellBorder cellBorder, boolean z14, boolean z15, boolean z16, int i14, Object obj) {
        if ((i14 & 8) != 0) {
            z15 = false;
        }
        if ((i14 & 16) != 0) {
            z16 = false;
        }
        return m1313m(modifier, aVar, cellBorder, z14, z15, z16);
    }
}
