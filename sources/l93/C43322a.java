package l93;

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
import org.jetbrains.annotations.NotNull;
import p275h1.AbstractC31158c;
import p396l2.C42759h;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import pf3.C60012a;

/* compiled from: EGDSTeamRating.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\u001aB\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bH\u0001ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a\"\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\bH\u0003ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a\"\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\bH\u0003ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u000f\u001a\u000f\u0010\u0011\u001a\u00020\bH\u0001¢\u0006\u0004\b\u0011\u0010\u0012\u001a1\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u00002\b\u0010\u0016\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0013\u0010\u0019\u001a\u00020\u0000*\u00020\u0000H\u0002¢\u0006\u0004\b\u0019\u0010\u001a\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001b"}, m122960d2 = {"", "rating", "Landroidx/compose/ui/Modifier;", "modifier", "", "contentDescriptionTemplate", "", "useAlternateIcon", "Landroidx/compose/ui/graphics/Color;", "color", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(FLandroidx/compose/ui/Modifier;Ljava/lang/String;ZJLandroidx/compose/runtime/a;II)V", OTUXParamsKeys.OT_UX_ICON_COLOR, "b", "(ZJLandroidx/compose/runtime/a;I)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "h", "(Landroidx/compose/runtime/a;I)J", "Landroid/content/Context;", "context", "maxRating", "template", "g", "(Landroid/content/Context;FFLjava/lang/String;)Ljava/lang/String;", "i", "(F)F", "app-shell_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: l93.a */
/* loaded from: classes7.dex */
public final class C43322a {

    /* compiled from: EGDSTeamRating.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: l93.a$a */
    public static final class a extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Context f173206d;

        /* renamed from: e */
        public final /* synthetic */ float f173207e;

        /* renamed from: f */
        public final /* synthetic */ float f173208f;

        /* renamed from: g */
        public final /* synthetic */ String f173209g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context, float f14, float f15, String str) {
            super(1);
            this.f173206d = context;
            this.f173207e = f14;
            this.f173208f = f15;
            this.f173209g = str;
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
            C77035t.m241632d0(semantics, C43322a.m136629g(this.f173206d, this.f173207e, this.f173208f, this.f173209g));
        }
    }

    /* compiled from: EGDSTeamRating.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: l93.a$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ float f173210d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f173211e;

        /* renamed from: f */
        public final /* synthetic */ String f173212f;

        /* renamed from: g */
        public final /* synthetic */ boolean f173213g;

        /* renamed from: h */
        public final /* synthetic */ long f173214h;

        /* renamed from: i */
        public final /* synthetic */ int f173215i;

        /* renamed from: j */
        public final /* synthetic */ int f173216j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(float f14, Modifier modifier, String str, boolean z14, long j14, int i14, int i15) {
            super(2);
            this.f173210d = f14;
            this.f173211e = modifier;
            this.f173212f = str;
            this.f173213g = z14;
            this.f173214h = j14;
            this.f173215i = i14;
            this.f173216j = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C43322a.m136623a(this.f173210d, this.f173211e, this.f173212f, this.f173213g, this.f173214h, interfaceC3048a, C53512x1.m167679a(this.f173215i | 1), this.f173216j);
        }
    }

    /* compiled from: EGDSTeamRating.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: l93.a$c */
    public static final class c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f173217d;

        /* renamed from: e */
        public final /* synthetic */ long f173218e;

        /* renamed from: f */
        public final /* synthetic */ int f173219f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(boolean z14, long j14, int i14) {
            super(2);
            this.f173217d = z14;
            this.f173218e = j14;
            this.f173219f = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C43322a.m136624b(this.f173217d, this.f173218e, interfaceC3048a, C53512x1.m167679a(this.f173219f | 1));
        }
    }

    /* compiled from: EGDSTeamRating.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: l93.a$d */
    public static final class d extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f173220d;

        /* renamed from: e */
        public final /* synthetic */ long f173221e;

        /* renamed from: f */
        public final /* synthetic */ int f173222f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(boolean z14, long j14, int i14) {
            super(2);
            this.f173220d = z14;
            this.f173221e = j14;
            this.f173222f = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C43322a.m136625c(this.f173220d, this.f173221e, interfaceC3048a, C53512x1.m167679a(this.f173222f | 1));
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
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m136623a(float r17, @org.jetbrains.annotations.NotNull androidx.compose.p019ui.Modifier r18, java.lang.String r19, boolean r20, long r21, androidx.compose.runtime.InterfaceC3048a r23, int r24, int r25) {
        /*
            Method dump skipped, instructions count: 472
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: l93.C43322a.m136623a(float, androidx.compose.ui.Modifier, java.lang.String, boolean, long, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: b */
    public static final void m136624b(boolean z14, long j14, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        AbstractC31158c abstractC31158cM48544M;
        long j15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1680999199);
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
                C3049b.m12472S(-1680999199, i15, -1, "com.expediagroup.egds.components.app_shell.composables.FullIcon (EGDSTeamRating.kt:53)");
            }
            if (z14) {
                interfaceC3048aMo12172C.mo12271u(-1964077908);
                abstractC31158cM48544M = C18522g.f60324a.m48562j(interfaceC3048aMo12172C, C18522g.f60325b);
            } else {
                interfaceC3048aMo12172C.mo12271u(-1964076923);
                abstractC31158cM48544M = C18522g.f60324a.m48544M(interfaceC3048aMo12172C, C18522g.f60325b);
            }
            interfaceC3048aMo12172C.mo12262r();
            j15 = j14;
            C2801r1.m11139a(abstractC31158cM48544M, "", C2043r1.m7587v(Modifier.INSTANCE, C42759h.m134762p(C18518c.f60317a.m48174I3(interfaceC3048aMo12172C, C18518c.f60318b) * C60012a.m187448a(interfaceC3048aMo12172C, 0))), j15, interfaceC3048aMo12172C, ((i15 << 6) & 7168) | 56, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new c(z14, j15, i14));
        }
    }

    /* renamed from: c */
    public static final void m136625c(boolean z14, long j14, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        AbstractC31158c abstractC31158cM48545N;
        long j15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1702045629);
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
                C3049b.m12472S(1702045629, i15, -1, "com.expediagroup.egds.components.app_shell.composables.HalfIcon (EGDSTeamRating.kt:63)");
            }
            if (z14) {
                interfaceC3048aMo12172C.mo12271u(-1597798124);
                abstractC31158cM48545N = C18522g.f60324a.m48563k(interfaceC3048aMo12172C, C18522g.f60325b);
            } else {
                interfaceC3048aMo12172C.mo12271u(-1597797011);
                abstractC31158cM48545N = C18522g.f60324a.m48545N(interfaceC3048aMo12172C, C18522g.f60325b);
            }
            interfaceC3048aMo12172C.mo12262r();
            j15 = j14;
            C2801r1.m11139a(abstractC31158cM48545N, "", C2043r1.m7587v(Modifier.INSTANCE, C42759h.m134762p(C18518c.f60317a.m48174I3(interfaceC3048aMo12172C, C18518c.f60318b) * C60012a.m187448a(interfaceC3048aMo12172C, 0))), j15, interfaceC3048aMo12172C, ((i15 << 6) & 7168) | 56, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new d(z14, j15, i14));
        }
    }

    /* renamed from: g */
    public static final String m136629g(Context context, float f14, float f15, String str) {
        C37921a c37921aM113651c;
        if (str == null || (c37921aM113651c = C37921a.m113653e(str)) == null) {
            c37921aM113651c = C37921a.m113651c(context, C18376R.string.rating_bar_cont_desc_TEMPLATE);
        }
        return c37921aM113651c.m113662l("rating", String.valueOf(f14)).m113662l("total", String.valueOf(f15)).m113657b().toString();
    }

    /* renamed from: h */
    public static final long m136630h(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1723101444);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1723101444, i14, -1, "com.expediagroup.egds.components.app_shell.composables.ratingIconColor (EGDSTeamRating.kt:75)");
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

    /* renamed from: i */
    public static final float m136631i(float f14) {
        return (float) (((float) Math.rint(f14 * 2)) / 2.0d);
    }
}
