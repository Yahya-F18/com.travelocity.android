package com.expediagroup.egds.components.core.composables;

import android.content.Context;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.material.C2801r1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.C18376R;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.egds.tokens.C18522g;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import db3.C21585p;
import db3.EGDSColorTheme;
import jr3.C37921a;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import ob3.C57260b;
import org.jetbrains.annotations.NotNull;
import p275h1.AbstractC31158c;
import p396l2.C42759h;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;

/* compiled from: EGDSRating.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\u001a7\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\t\u0010\n\u001aB\u0010\r\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\f\u001a\u00020\u000bH\u0001ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a\"\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000bH\u0003ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a\"\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000bH\u0003ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0011\u001a\u000f\u0010\u0013\u001a\u00020\u000bH\u0001¢\u0006\u0004\b\u0013\u0010\u0014\u001a1\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u00002\b\u0010\u0018\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0013\u0010\u001b\u001a\u00020\u0000*\u00020\u0000H\u0002¢\u0006\u0004\b\u001b\u0010\u001c\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001d"}, m122960d2 = {"", "rating", "Landroidx/compose/ui/Modifier;", "modifier", "", "useAlternateIcon", "", "contentDescriptionTemplate", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(FLandroidx/compose/ui/Modifier;ZLjava/lang/String;Landroidx/compose/runtime/a;II)V", "Landroidx/compose/ui/graphics/Color;", "color", "d", "(FLandroidx/compose/ui/Modifier;Ljava/lang/String;ZJLandroidx/compose/runtime/a;II)V", OTUXParamsKeys.OT_UX_ICON_COLOR, "b", "(ZJLandroidx/compose/runtime/a;I)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "i", "(Landroidx/compose/runtime/a;I)J", "Landroid/content/Context;", "context", "maxRating", "template", "h", "(Landroid/content/Context;FFLjava/lang/String;)Ljava/lang/String;", "j", "(F)F", "core_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: com.expediagroup.egds.components.core.composables.n0 */
/* loaded from: classes7.dex */
public final class C18445n0 {

    /* compiled from: EGDSRating.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.n0$a */
    public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ float f57569d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f57570e;

        /* renamed from: f */
        public final /* synthetic */ boolean f57571f;

        /* renamed from: g */
        public final /* synthetic */ String f57572g;

        /* renamed from: h */
        public final /* synthetic */ int f57573h;

        /* renamed from: i */
        public final /* synthetic */ int f57574i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(float f14, Modifier modifier, boolean z14, String str, int i14, int i15) {
            super(2);
            this.f57569d = f14;
            this.f57570e = modifier;
            this.f57571f = z14;
            this.f57572g = str;
            this.f57573h = i14;
            this.f57574i = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18445n0.m46170a(this.f57569d, this.f57570e, this.f57571f, this.f57572g, interfaceC3048a, C53512x1.m167679a(this.f57573h | 1), this.f57574i);
        }
    }

    /* compiled from: EGDSRating.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.n0$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f57575d;

        /* renamed from: e */
        public final /* synthetic */ long f57576e;

        /* renamed from: f */
        public final /* synthetic */ int f57577f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(boolean z14, long j14, int i14) {
            super(2);
            this.f57575d = z14;
            this.f57576e = j14;
            this.f57577f = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18445n0.m46171b(this.f57575d, this.f57576e, interfaceC3048a, C53512x1.m167679a(this.f57577f | 1));
        }
    }

    /* compiled from: EGDSRating.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.n0$c */
    public static final class c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f57578d;

        /* renamed from: e */
        public final /* synthetic */ long f57579e;

        /* renamed from: f */
        public final /* synthetic */ int f57580f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(boolean z14, long j14, int i14) {
            super(2);
            this.f57578d = z14;
            this.f57579e = j14;
            this.f57580f = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18445n0.m46172c(this.f57578d, this.f57579e, interfaceC3048a, C53512x1.m167679a(this.f57580f | 1));
        }
    }

    /* compiled from: EGDSRating.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.n0$d */
    public static final class d extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Context f57581d;

        /* renamed from: e */
        public final /* synthetic */ float f57582e;

        /* renamed from: f */
        public final /* synthetic */ float f57583f;

        /* renamed from: g */
        public final /* synthetic */ String f57584g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Context context, float f14, float f15, String str) {
            super(1);
            this.f57581d = context;
            this.f57582e = f14;
            this.f57583f = f15;
            this.f57584g = str;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241666u0(semantics, "EGDSRating");
            C77035t.m241632d0(semantics, C18445n0.m46177h(this.f57581d, this.f57582e, this.f57583f, this.f57584g));
        }
    }

    /* compiled from: EGDSRating.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.n0$e */
    public static final class e extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ float f57585d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f57586e;

        /* renamed from: f */
        public final /* synthetic */ String f57587f;

        /* renamed from: g */
        public final /* synthetic */ boolean f57588g;

        /* renamed from: h */
        public final /* synthetic */ long f57589h;

        /* renamed from: i */
        public final /* synthetic */ int f57590i;

        /* renamed from: j */
        public final /* synthetic */ int f57591j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(float f14, Modifier modifier, String str, boolean z14, long j14, int i14, int i15) {
            super(2);
            this.f57585d = f14;
            this.f57586e = modifier;
            this.f57587f = str;
            this.f57588g = z14;
            this.f57589h = j14;
            this.f57590i = i14;
            this.f57591j = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18445n0.m46173d(this.f57585d, this.f57586e, this.f57587f, this.f57588g, this.f57589h, interfaceC3048a, C53512x1.m167679a(this.f57590i | 1), this.f57591j);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:72:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m46170a(float r15, androidx.compose.p019ui.Modifier r16, boolean r17, java.lang.String r18, androidx.compose.runtime.InterfaceC3048a r19, int r20, int r21) {
        /*
            Method dump skipped, instructions count: 215
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expediagroup.egds.components.core.composables.C18445n0.m46170a(float, androidx.compose.ui.Modifier, boolean, java.lang.String, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: b */
    public static final void m46171b(boolean z14, long j14, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        AbstractC31158c abstractC31158cM48544M;
        long j15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1183190831);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12274v(z14) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12286z(j14) ? 32 : 16;
        }
        if ((i15 & 91) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            j15 = j14;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1183190831, i15, -1, "com.expediagroup.egds.components.core.composables.FullIcon (EGDSRating.kt:66)");
            }
            if (z14) {
                interfaceC3048aMo12172C.mo12271u(-299305123);
                abstractC31158cM48544M = C18522g.f60324a.m48562j(interfaceC3048aMo12172C, C18522g.f60325b);
            } else {
                interfaceC3048aMo12172C.mo12271u(-299304138);
                abstractC31158cM48544M = C18522g.f60324a.m48544M(interfaceC3048aMo12172C, C18522g.f60325b);
            }
            interfaceC3048aMo12172C.mo12262r();
            j15 = j14;
            C2801r1.m11139a(abstractC31158cM48544M, "", C2043r1.m7587v(Modifier.INSTANCE, C42759h.m134762p(C18518c.f60317a.m48174I3(interfaceC3048aMo12172C, C18518c.f60318b) * C57260b.m178530c(interfaceC3048aMo12172C, 0))), j15, interfaceC3048aMo12172C, ((i15 << 6) & 7168) | 56, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new b(z14, j15, i14));
        }
    }

    /* renamed from: c */
    public static final void m46172c(boolean z14, long j14, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        AbstractC31158c abstractC31158cM48545N;
        long j15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(851967187);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12274v(z14) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12286z(j14) ? 32 : 16;
        }
        if ((i15 & 91) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            j15 = j14;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(851967187, i15, -1, "com.expediagroup.egds.components.core.composables.HalfIcon (EGDSRating.kt:76)");
            }
            if (z14) {
                interfaceC3048aMo12172C.mo12271u(66974661);
                abstractC31158cM48545N = C18522g.f60324a.m48563k(interfaceC3048aMo12172C, C18522g.f60325b);
            } else {
                interfaceC3048aMo12172C.mo12271u(66975774);
                abstractC31158cM48545N = C18522g.f60324a.m48545N(interfaceC3048aMo12172C, C18522g.f60325b);
            }
            interfaceC3048aMo12172C.mo12262r();
            j15 = j14;
            C2801r1.m11139a(abstractC31158cM48545N, "", C2043r1.m7587v(Modifier.INSTANCE, C42759h.m134762p(C18518c.f60317a.m48174I3(interfaceC3048aMo12172C, C18518c.f60318b) * C57260b.m178530c(interfaceC3048aMo12172C, 0))), j15, interfaceC3048aMo12172C, ((i15 << 6) & 7168) | 56, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new c(z14, j15, i14));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x018d A[LOOP:0: B:101:0x018d->B:103:0x0196, LOOP_START, PHI: r2
  0x018d: PHI (r2v6 int) = (r2v5 int), (r2v7 int) binds: [B:100:0x018b, B:103:0x0196] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:115:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x016c  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m46173d(float r17, @org.jetbrains.annotations.NotNull androidx.compose.p019ui.Modifier r18, java.lang.String r19, boolean r20, long r21, androidx.compose.runtime.InterfaceC3048a r23, int r24, int r25) {
        /*
            Method dump skipped, instructions count: 472
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expediagroup.egds.components.core.composables.C18445n0.m46173d(float, androidx.compose.ui.Modifier, java.lang.String, boolean, long, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: h */
    public static final String m46177h(Context context, float f14, float f15, String str) {
        C37921a c37921aM113651c;
        if (str == null || (c37921aM113651c = C37921a.m113653e(str)) == null) {
            c37921aM113651c = C37921a.m113651c(context, C18376R.string.rating_bar_cont_desc_TEMPLATE);
        }
        return c37921aM113651c.m113662l("rating", String.valueOf(f14)).m113662l("total", String.valueOf(f15)).m113657b().toString();
    }

    /* renamed from: i */
    public static final long m46178i(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-1667442772);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1667442772, i14, -1, "com.expediagroup.egds.components.core.composables.ratingIconColor (EGDSRating.kt:87)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        Color colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getTertiary()) : null;
        long jM46783Bm = colorM13116j == null ? C18516a.f60310a.m46783Bm(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM46783Bm;
    }

    /* renamed from: j */
    public static final float m46179j(float f14) {
        return (float) (((float) Math.rint(f14 * 2)) / 2.0d);
    }
}
