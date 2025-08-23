package androidx.compose.material3;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1987a2;
import androidx.compose.foundation.layout.C1999d2;
import androidx.compose.foundation.layout.C2007f2;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.InterfaceC2064y1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.graphics.InterfaceC3172f2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.C53512x1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p394l0.C42551l;
import p394l0.C42555p;
import p396l2.C42759h;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;

/* compiled from: SheetDefaults.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JD\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000bH\u0007ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000fR\u001d\u0010\u0014\u001a\u00020\u00068\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0016\u001a\u00020\u00068\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0015\u0010\u0013R\u001d\u0010\u0019\u001a\u00020\u00068\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0017\u0010\u0011\u001a\u0004\b\u0018\u0010\u0013R\u0011\u0010\u001b\u001a\u00020\t8G¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u001aR\u0017\u0010\u001d\u001a\u00020\u000b8Gø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u001cR\u0017\u0010\u001f\u001a\u00020\u000b8Gø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001cR\u0011\u0010#\u001a\u00020 8G¢\u0006\u0006\u001a\u0004\b!\u0010\"\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006$"}, m122960d2 = {"Landroidx/compose/material3/c;", "", "<init>", "()V", "Landroidx/compose/ui/Modifier;", "modifier", "Ll2/h;", OTUXParamsKeys.OT_UX_WIDTH, OTUXParamsKeys.OT_UX_HEIGHT, "Landroidx/compose/ui/graphics/f2;", "shape", "Landroidx/compose/ui/graphics/Color;", "color", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;FFLandroidx/compose/ui/graphics/f2;JLandroidx/compose/runtime/a;II)V", "b", "F", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()F", "Elevation", "g", "SheetPeekHeight", "d", PhoneLaunchActivity.TAG, "SheetMaxWidth", "(Landroidx/compose/runtime/a;I)Landroidx/compose/ui/graphics/f2;", "ExpandedShape", "(Landroidx/compose/runtime/a;I)J", "ContainerColor", "e", "ScrimColor", "Landroidx/compose/foundation/layout/y1;", "h", "(Landroidx/compose/runtime/a;I)Landroidx/compose/foundation/layout/y1;", "windowInsets", "material3_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.material3.c */
/* loaded from: classes.dex */
public final class C2928c {

    /* renamed from: a */
    @NotNull
    public static final C2928c f16582a = new C2928c();

    /* renamed from: b, reason: from kotlin metadata */
    public static final float Elevation = C42555p.f169388a.m134028f();

    /* renamed from: c, reason: from kotlin metadata */
    public static final float SheetPeekHeight = C42759h.m134762p(56);

    /* renamed from: d, reason: from kotlin metadata */
    public static final float SheetMaxWidth = C42759h.m134762p(640);

    /* compiled from: SheetDefaults.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material3.c$a */
    public static final class a extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f16586d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str) {
            super(1);
            this.f16586d = str;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w interfaceC77038w) {
            C77035t.m241632d0(interfaceC77038w, this.f16586d);
        }
    }

    /* compiled from: SheetDefaults.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material3.c$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ float f16587d;

        /* renamed from: e */
        public final /* synthetic */ float f16588e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(float f14, float f15) {
            super(2);
            this.f16587d = f14;
            this.f16588e = f15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1039573072, i14, -1, "androidx.compose.material3.BottomSheetDefaults.DragHandle.<anonymous> (SheetDefaults.kt:336)");
            }
            BoxKt.m7200a(C2043r1.m7589x(Modifier.INSTANCE, this.f16587d, this.f16588e), interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: SheetDefaults.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material3.c$c */
    public static final class c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: e */
        public final /* synthetic */ Modifier f16590e;

        /* renamed from: f */
        public final /* synthetic */ float f16591f;

        /* renamed from: g */
        public final /* synthetic */ float f16592g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC3172f2 f16593h;

        /* renamed from: i */
        public final /* synthetic */ long f16594i;

        /* renamed from: j */
        public final /* synthetic */ int f16595j;

        /* renamed from: k */
        public final /* synthetic */ int f16596k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Modifier modifier, float f14, float f15, InterfaceC3172f2 interfaceC3172f2, long j14, int i14, int i15) {
            super(2);
            this.f16590e = modifier;
            this.f16591f = f14;
            this.f16592g = f15;
            this.f16593h = interfaceC3172f2;
            this.f16594i = j14;
            this.f16595j = i14;
            this.f16596k = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C2928c.this.m11590a(this.f16590e, this.f16591f, this.f16592g, this.f16593h, this.f16594i, interfaceC3048a, C53512x1.m167679a(this.f16595j | 1), this.f16596k);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:106:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0145  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m11590a(androidx.compose.p019ui.Modifier r23, float r24, float r25, androidx.compose.p019ui.graphics.InterfaceC3172f2 r26, long r27, androidx.compose.runtime.InterfaceC3048a r29, int r30, int r31) {
        /*
            Method dump skipped, instructions count: 409
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.C2928c.m11590a(androidx.compose.ui.Modifier, float, float, androidx.compose.ui.graphics.f2, long, androidx.compose.runtime.a, int, int):void");
    }

    @JvmName
    /* renamed from: b */
    public final long m11591b(InterfaceC3048a interfaceC3048a, int i14) {
        if (C3049b.m12463J()) {
            C3049b.m12472S(433375448, i14, -1, "androidx.compose.material3.BottomSheetDefaults.<get-ContainerColor> (SheetDefaults.kt:299)");
        }
        long jM11708f = C2937f.m11708f(C42555p.f169388a.m134023a(), interfaceC3048a, 6);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return jM11708f;
    }

    /* renamed from: c */
    public final float m11592c() {
        return Elevation;
    }

    @JvmName
    @NotNull
    /* renamed from: d */
    public final InterfaceC3172f2 m11593d(InterfaceC3048a interfaceC3048a, int i14) {
        if (C3049b.m12463J()) {
            C3049b.m12472S(1683783414, i14, -1, "androidx.compose.material3.BottomSheetDefaults.<get-ExpandedShape> (SheetDefaults.kt:295)");
        }
        InterfaceC3172f2 interfaceC3172f2M12110d = C3012x0.m12110d(C42555p.f169388a.m134024b(), interfaceC3048a, 6);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return interfaceC3172f2M12110d;
    }

    @JvmName
    /* renamed from: e */
    public final long m11594e(InterfaceC3048a interfaceC3048a, int i14) {
        if (C3049b.m12463J()) {
            C3049b.m12472S(-2040719176, i14, -1, "androidx.compose.material3.BottomSheetDefaults.<get-ScrimColor> (SheetDefaults.kt:306)");
        }
        long jM13120n = Color.m13120n(C2937f.m11708f(C42551l.f169346a.m134015a(), interfaceC3048a, 6), 0.32f, 0.0f, 0.0f, 0.0f, 14, null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return jM13120n;
    }

    /* renamed from: f */
    public final float m11595f() {
        return SheetMaxWidth;
    }

    /* renamed from: g */
    public final float m11596g() {
        return SheetPeekHeight;
    }

    @JvmName
    @NotNull
    /* renamed from: h */
    public final InterfaceC2064y1 m11597h(InterfaceC3048a interfaceC3048a, int i14) {
        if (C3049b.m12463J()) {
            C3049b.m12472S(-511309409, i14, -1, "androidx.compose.material3.BottomSheetDefaults.<get-windowInsets> (SheetDefaults.kt:316)");
        }
        InterfaceC2064y1 interfaceC2064y1M7260i = C1987a2.m7260i(C2007f2.m7416d(InterfaceC2064y1.INSTANCE, interfaceC3048a, 6), C1999d2.INSTANCE.m7371e());
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return interfaceC2064y1M7260i;
    }
}
