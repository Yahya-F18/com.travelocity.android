package androidx.compose.foundation.text;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.text.selection.C2592a;
import androidx.compose.foundation.text.selection.C2597c0;
import androidx.compose.foundation.text.selection.C2633u0;
import androidx.compose.foundation.text.selection.EnumC2593a0;
import androidx.compose.foundation.text.selection.InterfaceC2618n;
import androidx.compose.foundation.text.selection.SelectionColors;
import androidx.compose.foundation.text.selection.SelectionHandleInfo;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3079g;
import androidx.compose.p019ui.draw.C3082j;
import androidx.compose.p019ui.draw.C3083k;
import androidx.compose.p019ui.graphics.C3186j0;
import androidx.compose.p019ui.graphics.InterfaceC3155b1;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p165d1.C21067m;
import p226f1.InterfaceC26241c;
import p226f1.InterfaceC26242d;
import p226f1.InterfaceC26244f;
import p226f1.InterfaceC26246h;
import p396l2.C42759h;
import p396l2.C42762k;
import p659v1.InterfaceC77038w;

/* compiled from: AndroidCursorHandle.android.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a,\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0001ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u0019\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\t\u0010\n\u001a\u0013\u0010\u000b\u001a\u00020\u0002*\u00020\u0002H\u0002¢\u0006\u0004\b\u000b\u0010\f\"\u001a\u0010\u0011\u001a\u00020\r8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u001a\u0010\u0013\u001a\u00020\r8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\t\u0010\u000e\u001a\u0004\b\u0012\u0010\u0010\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0014"}, m122960d2 = {"Landroidx/compose/foundation/text/selection/n;", "offsetProvider", "Landroidx/compose/ui/Modifier;", "modifier", "Ll2/k;", "minTouchTargetSize", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/text/selection/n;Landroidx/compose/ui/Modifier;JLandroidx/compose/runtime/a;II)V", "b", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "d", "(Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;", "Ll2/h;", "F", "getCursorHandleHeight", "()F", "CursorHandleHeight", "getCursorHandleWidth", "CursorHandleWidth", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.text.a */
/* loaded from: classes.dex */
public final class C2364a {

    /* renamed from: a */
    public static final float f12022a;

    /* renamed from: b */
    public static final float f12023b;

    /* compiled from: AndroidCursorHandle.android.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.text.a$a */
    public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ long f12024d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f12025e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(long j14, Modifier modifier) {
            super(2);
            this.f12024d = j14;
            this.f12025e = modifier;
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
                C3049b.m12472S(-1653527038, i14, -1, "androidx.compose.foundation.text.CursorHandle.<anonymous> (AndroidCursorHandle.android.kt:64)");
            }
            if (this.f12024d != 9205357640488583168L) {
                interfaceC3048a.mo12271u(1828881000);
                Modifier modifierM7583r = C2043r1.m7583r(this.f12025e, C42762k.m134793j(this.f12024d), C42762k.m134792i(this.f12024d), 0.0f, 0.0f, 12, null);
                InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12810m(), false);
                int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7583r);
                InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
                if (interfaceC3048a.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048a.mo12250n();
                if (interfaceC3048a.getInserting()) {
                    interfaceC3048a.mo12213V(function0M14357a);
                } else {
                    interfaceC3048a.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
                C2024l c2024l = C2024l.f10204a;
                C2364a.m8848b(null, interfaceC3048a, 0, 1);
                interfaceC3048a.mo12244l();
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(1829217412);
                C2364a.m8848b(this.f12025e, interfaceC3048a, 0, 0);
                interfaceC3048a.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: AndroidCursorHandle.android.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.text.a$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC2618n f12026d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f12027e;

        /* renamed from: f */
        public final /* synthetic */ long f12028f;

        /* renamed from: g */
        public final /* synthetic */ int f12029g;

        /* renamed from: h */
        public final /* synthetic */ int f12030h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC2618n interfaceC2618n, Modifier modifier, long j14, int i14, int i15) {
            super(2);
            this.f12026d = interfaceC2618n;
            this.f12027e = modifier;
            this.f12028f = j14;
            this.f12029g = i14;
            this.f12030h = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C2364a.m8847a(this.f12026d, this.f12027e, this.f12028f, interfaceC3048a, C53512x1.m167679a(this.f12029g | 1), this.f12030h);
        }
    }

    /* compiled from: AndroidCursorHandle.android.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.a$c */
    public static final class c extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC2618n f12031d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(InterfaceC2618n interfaceC2618n) {
            super(1);
            this.f12031d = interfaceC2618n;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w interfaceC77038w) {
            interfaceC77038w.mo241479b(C2597c0.m9984d(), new SelectionHandleInfo(EnumC2569k.Cursor, this.f12031d.mo8796a(), EnumC2593a0.Middle, true, null));
        }
    }

    /* compiled from: AndroidCursorHandle.android.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.text.a$d */
    public static final class d extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f12032d;

        /* renamed from: e */
        public final /* synthetic */ int f12033e;

        /* renamed from: f */
        public final /* synthetic */ int f12034f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Modifier modifier, int i14, int i15) {
            super(2);
            this.f12032d = modifier;
            this.f12033e = i14;
            this.f12034f = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C2364a.m8848b(this.f12032d, interfaceC3048a, C53512x1.m167679a(this.f12033e | 1), this.f12034f);
        }
    }

    /* compiled from: AndroidCursorHandle.android.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)Landroidx/compose/ui/Modifier;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.text.a$e */
    public static final class e extends Lambda implements Function3<Modifier, InterfaceC3048a, Integer, Modifier> {

        /* renamed from: d */
        public static final e f12035d = new e();

        /* compiled from: AndroidCursorHandle.android.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/draw/g;", "Landroidx/compose/ui/draw/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/draw/g;)Landroidx/compose/ui/draw/k;"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.foundation.text.a$e$a */
        public static final class a extends Lambda implements Function1<C3079g, C3083k> {

            /* renamed from: d */
            public final /* synthetic */ long f12036d;

            /* compiled from: AndroidCursorHandle.android.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lf1/c;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lf1/c;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
            @SourceDebugExtension
            /* renamed from: androidx.compose.foundation.text.a$e$a$a, reason: collision with other inner class name */
            public static final class C89112a extends Lambda implements Function1<InterfaceC26241c, Unit> {

                /* renamed from: d */
                public final /* synthetic */ float f12037d;

                /* renamed from: e */
                public final /* synthetic */ InterfaceC3155b1 f12038e;

                /* renamed from: f */
                public final /* synthetic */ C3186j0 f12039f;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C89112a(float f14, InterfaceC3155b1 interfaceC3155b1, C3186j0 c3186j0) {
                    super(1);
                    this.f12037d = f14;
                    this.f12038e = interfaceC3155b1;
                    this.f12039f = c3186j0;
                }

                /* renamed from: a */
                public final void m8853a(@NotNull InterfaceC26241c interfaceC26241c) {
                    interfaceC26241c.mo77875z0();
                    float f14 = this.f12037d;
                    InterfaceC3155b1 interfaceC3155b1 = this.f12038e;
                    C3186j0 c3186j0 = this.f12039f;
                    InterfaceC26242d drawContext = interfaceC26241c.getDrawContext();
                    long jMo77859d = drawContext.mo77859d();
                    drawContext.mo77857b().mo13211v();
                    try {
                        InterfaceC26246h transform = drawContext.getTransform();
                        InterfaceC26246h.m77899h(transform, f14, 0.0f, 2, null);
                        transform.mo77872f(45.0f, C21061g.INSTANCE.m61908c());
                        InterfaceC26244f.m77877E0(interfaceC26241c, interfaceC3155b1, 0L, 0.0f, null, c3186j0, 0, 46, null);
                    } finally {
                        drawContext.mo77857b().mo13207n();
                        drawContext.mo77860e(jMo77859d);
                    }
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC26241c interfaceC26241c) {
                    m8853a(interfaceC26241c);
                    return Unit.f159932a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(long j14) {
                super(1);
                this.f12036d = j14;
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final C3083k invoke(@NotNull C3079g c3079g) {
                float fM61968i = C21067m.m61968i(c3079g.m12840d()) / 2.0f;
                return c3079g.m12841r(new C89112a(fM61968i, C2592a.m9924d(c3079g, fM61968i), C3186j0.Companion.m13415c(C3186j0.INSTANCE, this.f12036d, 0, 2, null)));
            }
        }

        public e() {
            super(3);
        }

        @NotNull
        /* renamed from: a */
        public final Modifier m8851a(@NotNull Modifier modifier, InterfaceC3048a interfaceC3048a, int i14) {
            interfaceC3048a.mo12271u(-2126899193);
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2126899193, i14, -1, "androidx.compose.foundation.text.drawCursorHandle.<anonymous> (AndroidCursorHandle.android.kt:87)");
            }
            long selectionHandleColor = ((SelectionColors) interfaceC3048a.mo12231e(C2633u0.m10327b())).getSelectionHandleColor();
            Modifier.Companion companion = Modifier.INSTANCE;
            boolean zMo12286z = interfaceC3048a.mo12286z(selectionHandleColor);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12286z || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new a(selectionHandleColor);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            Modifier modifierThen = modifier.then(C3082j.m12848c(companion, (Function1) objMo12199O));
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return modifierThen;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier, InterfaceC3048a interfaceC3048a, Integer num) {
            return m8851a(modifier, interfaceC3048a, num.intValue());
        }
    }

    static {
        float fM134762p = C42759h.m134762p(25);
        f12022a = fM134762p;
        f12023b = C42759h.m134762p(C42759h.m134762p(fM134762p * 2.0f) / 2.4142137f);
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00e8  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m8847a(@org.jetbrains.annotations.NotNull androidx.compose.foundation.text.selection.InterfaceC2618n r8, @org.jetbrains.annotations.NotNull androidx.compose.p019ui.Modifier r9, long r10, androidx.compose.runtime.InterfaceC3048a r12, int r13, int r14) {
        /*
            Method dump skipped, instructions count: 256
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.C2364a.m8847a(androidx.compose.foundation.text.selection.n, androidx.compose.ui.Modifier, long, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: b */
    public static final void m8848b(Modifier modifier, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(694251107);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i16 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(694251107, i16, -1, "androidx.compose.foundation.text.DefaultCursorHandle (AndroidCursorHandle.android.kt:82)");
            }
            C2049t1.m7612a(m8850d(C2043r1.m7589x(modifier, f12023b, f12022a)), interfaceC3048aMo12172C, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new d(modifier, i14, i15));
        }
    }

    /* renamed from: d */
    public static final Modifier m8850d(Modifier modifier) {
        return C3093f.m12880c(modifier, null, e.f12035d, 1, null);
    }
}
