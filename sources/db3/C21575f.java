package db3;

import android.content.Context;
import androidx.compose.foundation.C2654u;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.material.C2711a4;
import androidx.compose.material.C2746h0;
import androidx.compose.material.C2835x1;
import androidx.compose.material.Colors;
import androidx.compose.material.Shapes;
import androidx.compose.material.Typography;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.graphics.Shadow;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cb3.C7835a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.C18376R;
import com.expediagroup.egds.components.core.composables.C18423e1;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import hb3.C31805b;
import jb3.C36378g;
import kotlin.AbstractC53500u1;
import kotlin.AbstractC72524h;
import kotlin.AbstractC7402n;
import kotlin.C53482q;
import kotlin.C53504v1;
import kotlin.C53512x1;
import kotlin.C7423y;
import kotlin.C7424z;
import kotlin.C90444j;
import kotlin.Deprecated;
import kotlin.FontWeight;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52077e;
import org.jetbrains.annotations.NotNull;
import p197e2.LocaleList;
import p226f1.AbstractC26245g;
import p265g9.InterfaceC29139e;
import p307i2.C33510a;
import p307i2.C33520k;
import p307i2.C33528s;
import p307i2.LineHeightStyle;
import p307i2.TextGeometricTransform;
import p307i2.TextIndent;
import p396l2.C42774w;
import p396l2.InterfaceC42755d;
import p607t1.C71323b;
import p607t1.C71327f;
import p658v0.C76975c;
import p724x1.TextStyle;

/* compiled from: EGDSTheme.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a1\u0010\u0006\u001a\u00020\u00042\b\b\u0003\u0010\u0001\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00002\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a;\u0010\n\u001a\u00020\u00042\b\b\u0003\u0010\u0001\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00002\b\b\u0002\u0010\t\u001a\u00020\b2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a\u000f\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a'\u0010\u0010\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\f2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001a'\u0010\u0012\u001a\u00020\u00042\b\b\u0002\u0010\u000f\u001a\u00020\f2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u000f\u0010\u0015\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001a#\u0010\u0018\u001a\u00020\u00172\b\b\u0001\u0010\u0001\u001a\u00020\u00002\b\b\u0001\u0010\u0002\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u000f\u0010\u001b\u001a\u00020\u001aH\u0007¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u0017\u0010 \u001a\u00020\u001f2\u0006\u0010\u001e\u001a\u00020\u001dH\u0003¢\u0006\u0004\b \u0010!¨\u0006\""}, m122960d2 = {"", "primaryColor", "secondaryColor", "Lkotlin/Function0;", "", "content", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(IILkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "Ltf3/h;", "spacingTheme", "b", "(IILtf3/h;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "Ldb3/c;", "e", "(Landroidx/compose/runtime/a;I)Ldb3/c;", "colorTheme", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ldb3/c;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V", "d", "(Ldb3/c;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "Landroidx/compose/material/c4;", "h", "(Landroidx/compose/runtime/a;I)Landroidx/compose/material/c4;", "Landroidx/compose/material/x;", PhoneLaunchActivity.TAG, "(IILandroidx/compose/runtime/a;I)Landroidx/compose/material/x;", "Landroidx/compose/material/y2;", "g", "(Landroidx/compose/runtime/a;I)Landroidx/compose/material/y2;", "Lmd3/e;", "typographyStyle", "Lx1/v0;", "i", "(Lmd3/e;Landroidx/compose/runtime/a;I)Lx1/v0;", "core_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: db3.f */
/* loaded from: classes7.dex */
public final class C21575f {

    /* compiled from: EGDSTheme.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: db3.f$a */
    public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f74569d;

        /* renamed from: e */
        public final /* synthetic */ int f74570e;

        /* renamed from: f */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f74571f;

        /* renamed from: g */
        public final /* synthetic */ int f74572g;

        /* renamed from: h */
        public final /* synthetic */ int f74573h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(int i14, int i15, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, int i16, int i17) {
            super(2);
            this.f74569d = i14;
            this.f74570e = i15;
            this.f74571f = function2;
            this.f74572g = i16;
            this.f74573h = i17;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C21575f.m63402a(this.f74569d, this.f74570e, this.f74571f, interfaceC3048a, C53512x1.m167679a(this.f74572g | 1), this.f74573h);
        }
    }

    /* compiled from: EGDSTheme.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: db3.f$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC72524h f74574d;

        /* renamed from: e */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f74575e;

        /* compiled from: EGDSTheme.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
        @SourceDebugExtension
        /* renamed from: db3.f$b$a */
        public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ AbstractC72524h f74576d;

            /* renamed from: e */
            public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f74577e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(AbstractC72524h abstractC72524h, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2) {
                super(2);
                this.f74576d = abstractC72524h;
                this.f74577e = function2;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 11) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-1349001805, i14, -1, "com.expediagroup.egds.components.core.composables.theme.EGDSTheme.<anonymous>.<anonymous> (EGDSTheme.kt:61)");
                }
                C53504v1<Color> c53504v1M167645d = C2746h0.m10846a().m167645d(Color.m13116j(C31805b.m94379a(interfaceC3048a, 0)));
                AbstractC53500u1<Colors> abstractC53500u1M63421b = C21585p.m63421b();
                C2835x1 c2835x1 = C2835x1.f15803a;
                int i15 = C2835x1.f15804b;
                C53504v1<Colors> c53504v1M167645d2 = abstractC53500u1M63421b.m167645d(c2835x1.m11305a(interfaceC3048a, i15));
                C53504v1<AbstractC72524h> c53504v1M167645d3 = C21585p.m63425f().m167645d(this.f74576d);
                C53504v1<Typography> c53504v1M167645d4 = C21585p.m63434o().m167645d(c2835x1.m11307c(interfaceC3048a, i15));
                C53504v1<Shapes> c53504v1M167645d5 = C21585p.m63430k().m167645d(c2835x1.m11306b(interfaceC3048a, i15));
                AbstractC53500u1<InterfaceC29139e> abstractC53500u1M63429j = C21585p.m63429j();
                C18423e1 c18423e1 = C18423e1.f56659c;
                Context applicationContext = ((Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g())).getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                C53482q.m167586b(new C53504v1[]{c53504v1M167645d, c53504v1M167645d2, c53504v1M167645d3, c53504v1M167645d4, c53504v1M167645d5, abstractC53500u1M63429j.m167645d(c18423e1.m193761a(applicationContext)), C21585p.m63423d().m167645d(C21575f.m63406e(interfaceC3048a, 0)), C2711a4.m10606e().m167645d(C7835a.m32275a(interfaceC3048a, 0))}, this.f74577e, interfaceC3048a, C53504v1.f214261i);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(AbstractC72524h abstractC72524h, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2) {
            super(2);
            this.f74574d = abstractC72524h;
            this.f74575e = function2;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 11) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(521282618, i14, -1, "com.expediagroup.egds.components.core.composables.theme.EGDSTheme.<anonymous> (EGDSTheme.kt:60)");
            }
            C90444j.m228549a(C76975c.m241308e(-1349001805, true, new a(this.f74574d, this.f74575e), interfaceC3048a, 54), interfaceC3048a, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: EGDSTheme.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: db3.f$c */
    public static final class c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f74578d;

        /* renamed from: e */
        public final /* synthetic */ int f74579e;

        /* renamed from: f */
        public final /* synthetic */ AbstractC72524h f74580f;

        /* renamed from: g */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f74581g;

        /* renamed from: h */
        public final /* synthetic */ int f74582h;

        /* renamed from: i */
        public final /* synthetic */ int f74583i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(int i14, int i15, AbstractC72524h abstractC72524h, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, int i16, int i17) {
            super(2);
            this.f74578d = i14;
            this.f74579e = i15;
            this.f74580f = abstractC72524h;
            this.f74581g = function2;
            this.f74582h = i16;
            this.f74583i = i17;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C21575f.m63403b(this.f74578d, this.f74579e, this.f74580f, this.f74581g, interfaceC3048a, C53512x1.m167679a(this.f74582h | 1), this.f74583i);
        }
    }

    /* compiled from: EGDSTheme.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: db3.f$d */
    public static final class d extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EGDSColorTheme f74584d;

        /* renamed from: e */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f74585e;

        /* renamed from: f */
        public final /* synthetic */ int f74586f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(EGDSColorTheme eGDSColorTheme, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, int i14) {
            super(2);
            this.f74584d = eGDSColorTheme;
            this.f74585e = function2;
            this.f74586f = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C21575f.m63404c(this.f74584d, this.f74585e, interfaceC3048a, C53512x1.m167679a(this.f74586f | 1));
        }
    }

    /* compiled from: EGDSTheme.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: db3.f$e */
    public static final class e extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EGDSColorTheme f74587d;

        /* renamed from: e */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f74588e;

        /* renamed from: f */
        public final /* synthetic */ int f74589f;

        /* renamed from: g */
        public final /* synthetic */ int f74590g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public e(EGDSColorTheme eGDSColorTheme, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, int i14, int i15) {
            super(2);
            this.f74587d = eGDSColorTheme;
            this.f74588e = function2;
            this.f74589f = i14;
            this.f74590g = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C21575f.m63405d(this.f74587d, this.f74588e, interfaceC3048a, C53512x1.m167679a(this.f74589f | 1), this.f74590g);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00b8  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m63402a(int r8, int r9, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r10, androidx.compose.runtime.InterfaceC3048a r11, int r12, int r13) {
        /*
            Method dump skipped, instructions count: 204
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: db3.C21575f.m63402a(int, int, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00f0  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m63403b(int r13, int r14, kotlin.AbstractC72524h r15, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r16, androidx.compose.runtime.InterfaceC3048a r17, int r18, int r19) {
        /*
            Method dump skipped, instructions count: 262
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: db3.C21575f.m63403b(int, int, tf3.h, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int):void");
    }

    @Deprecated
    /* renamed from: c */
    public static final void m63404c(EGDSColorTheme eGDSColorTheme, @NotNull Function2<? super InterfaceC3048a, ? super Integer, Unit> content, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(content, "content");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1761595552);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(eGDSColorTheme) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(content) ? 32 : 16;
        }
        if ((i15 & 91) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1761595552, i15, -1, "com.expediagroup.egds.components.core.composables.theme.ProvideEGDSColorTheme (EGDSTheme.kt:121)");
            }
            AbstractC53500u1<EGDSColorTheme> abstractC53500u1M63423d = C21585p.m63423d();
            interfaceC3048aMo12172C.mo12271u(691452814);
            EGDSColorTheme eGDSColorThemeM63406e = eGDSColorTheme == null ? m63406e(interfaceC3048aMo12172C, 0) : eGDSColorTheme;
            interfaceC3048aMo12172C.mo12262r();
            C53482q.m167585a(abstractC53500u1M63423d.m167645d(eGDSColorThemeM63406e), content, interfaceC3048aMo12172C, (i15 & 112) | C53504v1.f214261i);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new d(eGDSColorTheme, content, i14));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x008f  */
    @kotlin.jvm.JvmName
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m63405d(db3.EGDSColorTheme r4, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r5, androidx.compose.runtime.InterfaceC3048a r6, int r7, int r8) {
        /*
            java.lang.String r0 = "content"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            r0 = -1761595552(0xffffffff97002f60, float:-4.1418826E-25)
            androidx.compose.runtime.a r6 = r6.mo12172C(r0)
            r1 = r7 & 14
            if (r1 != 0) goto L1f
            r1 = r8 & 1
            if (r1 != 0) goto L1c
            boolean r1 = r6.mo12268t(r4)
            if (r1 == 0) goto L1c
            r1 = 4
            goto L1d
        L1c:
            r1 = 2
        L1d:
            r1 = r1 | r7
            goto L20
        L1f:
            r1 = r7
        L20:
            r2 = r8 & 2
            if (r2 == 0) goto L27
            r1 = r1 | 48
            goto L37
        L27:
            r2 = r7 & 112(0x70, float:1.57E-43)
            if (r2 != 0) goto L37
            boolean r2 = r6.mo12203Q(r5)
            if (r2 == 0) goto L34
            r2 = 32
            goto L36
        L34:
            r2 = 16
        L36:
            r1 = r1 | r2
        L37:
            r2 = r1 & 91
            r3 = 18
            if (r2 != r3) goto L48
            boolean r2 = r6.mo12229d()
            if (r2 != 0) goto L44
            goto L48
        L44:
            r6.mo12256p()
            goto L92
        L48:
            r6.mo12207S()
            r2 = r7 & 1
            if (r2 == 0) goto L60
            boolean r2 = r6.mo12259q()
            if (r2 == 0) goto L56
            goto L60
        L56:
            r6.mo12256p()
            r2 = r8 & 1
            if (r2 == 0) goto L6a
        L5d:
            r1 = r1 & (-15)
            goto L6a
        L60:
            r2 = r8 & 1
            if (r2 == 0) goto L6a
            r4 = 0
            db3.c r4 = m63406e(r6, r4)
            goto L5d
        L6a:
            r6.mo12189J()
            boolean r2 = androidx.compose.runtime.C3049b.m12463J()
            if (r2 == 0) goto L79
            r2 = -1
            java.lang.String r3 = "com.expediagroup.egds.components.core.composables.theme.ProvideEGDSColorTheme (EGDSTheme.kt:130)"
            androidx.compose.runtime.C3049b.m12472S(r0, r1, r2, r3)
        L79:
            n0.u1 r0 = db3.C21585p.m63423d()
            n0.v1 r0 = r0.m167645d(r4)
            int r2 = kotlin.C53504v1.f214261i
            r1 = r1 & 112(0x70, float:1.57E-43)
            r1 = r1 | r2
            kotlin.C53482q.m167585a(r0, r5, r6, r1)
            boolean r0 = androidx.compose.runtime.C3049b.m12463J()
            if (r0 == 0) goto L92
            androidx.compose.runtime.C3049b.m12471R()
        L92:
            n0.i2 r6 = r6.mo12181F()
            if (r6 == 0) goto La0
            db3.f$e r0 = new db3.f$e
            r0.<init>(r4, r5, r7, r8)
            r6.mo12535a(r0)
        La0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: db3.C21575f.m63405d(db3.c, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int):void");
    }

    @NotNull
    /* renamed from: e */
    public static final EGDSColorTheme m63406e(InterfaceC3048a interfaceC3048a, int i14) {
        EGDSColorTheme eGDSColorThemeM63419a;
        interfaceC3048a.mo12271u(-1112499611);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1112499611, i14, -1, "com.expediagroup.egds.components.core.composables.theme.defaultColorTheme (EGDSTheme.kt:79)");
        }
        if (C2654u.m10476a(interfaceC3048a, 0)) {
            interfaceC3048a.mo12271u(1749172269);
            eGDSColorThemeM63419a = C21571b.m63344a(interfaceC3048a, 0);
        } else {
            interfaceC3048a.mo12271u(1749173006);
            eGDSColorThemeM63419a = C21584o.m63419a(interfaceC3048a, 0);
        }
        interfaceC3048a.mo12262r();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return eGDSColorThemeM63419a;
    }

    @NotNull
    /* renamed from: f */
    public static final Colors m63407f(int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        interfaceC3048a.mo12271u(-1945103287);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1945103287, i16, -1, "com.expediagroup.egds.components.core.composables.theme.egdsThemeColors (EGDSTheme.kt:164)");
        }
        long jM223039a = C71323b.m223039a(i14, interfaceC3048a, i16 & 14);
        C18516a c18516a = C18516a.f60310a;
        int i17 = C18516a.f60311b;
        Colors c2833x = new Colors(jM223039a, c18516a.m46839E0(interfaceC3048a, i17), C71323b.m223039a(i15, interfaceC3048a, (i16 >> 3) & 14), c18516a.m47433am(interfaceC3048a, i17), c18516a.m46865F0(interfaceC3048a, i17), c18516a.m47200Rn(interfaceC3048a, i17), c18516a.m46995K0(interfaceC3048a, i17), c18516a.m47445b7(interfaceC3048a, i17), c18516a.m47339X6(interfaceC3048a, i17), c18516a.m46993Jo(interfaceC3048a, i17), c18516a.m47391Z6(interfaceC3048a, i17), c18516a.m46837Do(interfaceC3048a, i17), !C2654u.m10476a(interfaceC3048a, 0), null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return c2833x;
    }

    @NotNull
    /* renamed from: g */
    public static final Shapes m63408g(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1864844323);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1864844323, i14, -1, "com.expediagroup.egds.components.core.composables.theme.egdsThemeShapes (EGDSTheme.kt:181)");
        }
        C18518c c18518c = C18518c.f60317a;
        int i15 = C18518c.f60318b;
        Shapes c2841y2 = new Shapes(C2329e.m8720d(c18518c.m48242R(interfaceC3048a, i15)), C2329e.m8720d(c18518c.m48115B0(interfaceC3048a, i15)), C2329e.m8720d(c18518c.m48321b1(interfaceC3048a, i15)));
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return c2841y2;
    }

    @NotNull
    /* renamed from: h */
    public static final Typography m63409h(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(79075357);
        if (C3049b.m12463J()) {
            C3049b.m12472S(79075357, i14, -1, "com.expediagroup.egds.components.core.composables.theme.egdsThemeTypography (EGDSTheme.kt:140)");
        }
        AbstractC7402n abstractC7402nM63398a = C21573d.m63398a();
        TextStyle textStyleM63410i = m63410i(AbstractC52077e.c.f208175b, interfaceC3048a, 6);
        TextStyle textStyleM63410i2 = m63410i(AbstractC52077e.d.f208184b, interfaceC3048a, 6);
        TextStyle textStyleM63410i3 = m63410i(AbstractC52077e.e.f208193b, interfaceC3048a, 6);
        TextStyle textStyleM63410i4 = m63410i(AbstractC52077e.f.f208203b, interfaceC3048a, 6);
        TextStyle textStyleM63410i5 = m63410i(AbstractC52077e.g.f208213b, interfaceC3048a, 6);
        TextStyle textStyleM63410i6 = m63410i(AbstractC52077e.h.f208223b, interfaceC3048a, 6);
        AbstractC52077e.u uVar = AbstractC52077e.u.f208350b;
        TextStyle textStyleM63410i7 = m63410i(uVar, interfaceC3048a, 6);
        TextStyle textStyleM63410i8 = m63410i(uVar, interfaceC3048a, 6);
        TextStyle textStyleM63410i9 = m63410i(AbstractC52077e.o.f208290b, interfaceC3048a, 6);
        TextStyle textStyleM63410i10 = m63410i(AbstractC52077e.p.f208300b, interfaceC3048a, 6);
        long jM47101O2 = C18516a.f60310a.m47101O2(interfaceC3048a, C18516a.f60311b);
        C18518c c18518c = C18518c.f60317a;
        int i15 = C18518c.f60318b;
        TextStyle textStyle = null;
        TextStyle textStyle2 = null;
        Typography c2723c4 = new Typography(abstractC7402nM63398a, textStyleM63410i, textStyleM63410i2, textStyleM63410i3, textStyleM63410i4, textStyleM63410i5, textStyleM63410i6, textStyleM63410i7, textStyleM63410i8, textStyleM63410i9, textStyleM63410i10, new TextStyle(jM47101O2, C36378g.m108776c(c18518c.m48320b0(interfaceC3048a, i15), (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g())), new FontWeight(Math.abs(C71327f.m223052c(C18376R.integer.button__label__font_weight, interfaceC3048a, 0))), (C7423y) null, (C7424z) null, (AbstractC7402n) null, (String) null, 0L, (C33510a) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (C33520k) null, (Shadow) null, (AbstractC26245g) null, 0, 0, C36378g.m108776c(c18518c.m48312a0(interfaceC3048a, i15), (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g())), (TextIndent) null, C7835a.m32276b(), (LineHeightStyle) null, 0, 0, (C33528s) null, 16121848, (DefaultConstructorMarker) null), textStyle, textStyle2, 12288, null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return c2723c4;
    }

    /* renamed from: i */
    public static final TextStyle m63410i(AbstractC52077e abstractC52077e, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1899346638);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1899346638, i14, -1, "com.expediagroup.egds.components.core.composables.theme.egdsTypographyTextStyle (EGDSTheme.kt:189)");
        }
        C7423y c7423y = null;
        C7424z c7424z = null;
        String str = null;
        long j14 = 0;
        C33510a c33510a = null;
        TextGeometricTransform textGeometricTransform = null;
        LocaleList localeList = null;
        long j15 = 0;
        C33520k c33520k = null;
        Shadow shadow = null;
        AbstractC26245g abstractC26245g = null;
        int i15 = 0;
        int i16 = 0;
        TextStyle textStyle = new TextStyle(C71323b.m223039a(abstractC52077e.mo163789a(), interfaceC3048a, 0), C42774w.m134875e(C71327f.m223050a(abstractC52077e.mo163791c(), interfaceC3048a, 0)), new FontWeight(Math.abs(C71327f.m223052c(abstractC52077e.mo163792d(), interfaceC3048a, 0))), c7423y, c7424z, C21573d.m63398a(), str, j14, c33510a, textGeometricTransform, localeList, j15, c33520k, shadow, abstractC26245g, i15, i16, C42774w.m134875e(C71327f.m223050a(abstractC52077e.mo163794f(), interfaceC3048a, 0)), (TextIndent) null, C7835a.m32276b(), (LineHeightStyle) null, 0, 0, (C33528s) null, 16121816, (DefaultConstructorMarker) null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return textStyle;
    }
}
