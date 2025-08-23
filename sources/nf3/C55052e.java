package nf3;

import android.content.Context;
import android.view.View;
import androidx.compose.animation.C1802b;
import androidx.compose.animation.C1827n;
import androidx.compose.animation.C1836s;
import androidx.compose.animation.InterfaceC1804c;
import androidx.compose.animation.InterfaceC1809e;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.material.C2801r1;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.layout.C3297c0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.egds.tokens.C18522g;
import db3.C21585p;
import db3.EGDSColorTheme;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53460k2;
import kotlin.C53512x1;
import kotlin.C76914j;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p275h1.AbstractC31158c;
import p396l2.C42759h;
import p658v0.C76975c;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;

/* compiled from: EGDSTeamFavorite.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0003\u001ag\u0010\r\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a\u0012\u0010\u0010\u001a\u00020\u000fH\u0001ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a'\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\u0012\u0010\u0013\u001a7\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u0019\u0010\u001a\u001a*\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0002H\u0001ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u000f\u0010\u001e\u001a\u00020\u001dH\u0001¢\u0006\u0004\b\u001e\u0010\u001f\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006 "}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "", "selected", "Lkotlin/Function1;", "", "onSelectionChanged", "", "selectedContentDescription", "unSelectedContentDescription", "onSelectClickLabel", "onUnSelectClickLabel", "heartColored", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function1;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLandroidx/compose/runtime/a;II)V", "Landroidx/compose/ui/graphics/Color;", "g", "(Landroidx/compose/runtime/a;I)J", "b", "(ZLjava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "pressed", "onHeartSelected", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(ZZLjava/lang/String;Ljava/lang/String;ZLandroidx/compose/runtime/a;I)V", "Lh1/c;", "h", "(ZLandroidx/compose/runtime/a;I)Lh1/c;", "i", "(ZZZLandroidx/compose/runtime/a;I)J", "", "j", "(Landroidx/compose/runtime/a;I)F", "trips_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: nf3.e */
/* loaded from: classes6.dex */
public final class C55052e {

    /* compiled from: EGDSTeamFavorite.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/animation/e;", "", "Landroidx/compose/animation/n;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/animation/e;)Landroidx/compose/animation/n;"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: nf3.e$a */
    public static final class a extends Lambda implements Function1<InterfaceC1809e<Boolean>, C1827n> {

        /* renamed from: d */
        public static final a f217793d = new a();

        public a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C1827n invoke(@NotNull InterfaceC1809e<Boolean> AnimatedContent) {
            Intrinsics.checkNotNullParameter(AnimatedContent, "$this$AnimatedContent");
            return new C1827n(C1836s.m6526s(C76914j.m240972l(0.3f, 170.0f, null, 4, null), 0.8f, 0L, 4, null), C1836s.m6528u(C76914j.m240970j(0, 1, null), 0.0f, 0L, 6, null), 0.0f, null, 12, null);
        }
    }

    /* compiled from: EGDSTeamFavorite.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u000b¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Landroidx/compose/animation/c;", "", "selectedState", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/animation/c;ZLandroidx/compose/runtime/a;I)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: nf3.e$b */
    public static final class b extends Lambda implements Function4<InterfaceC1804c, Boolean, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f217794d;

        /* renamed from: e */
        public final /* synthetic */ String f217795e;

        /* renamed from: f */
        public final /* synthetic */ boolean f217796f;

        /* renamed from: g */
        public final /* synthetic */ boolean f217797g;

        /* renamed from: h */
        public final /* synthetic */ int f217798h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, String str2, boolean z14, boolean z15, int i14) {
            super(4);
            this.f217794d = str;
            this.f217795e = str2;
            this.f217796f = z14;
            this.f217797g = z15;
            this.f217798h = i14;
        }

        /* renamed from: a */
        public final void m171300a(@NotNull InterfaceC1804c AnimatedContent, boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(AnimatedContent, "$this$AnimatedContent");
            if (C3049b.m12463J()) {
                C3049b.m12472S(629597496, i14, -1, "com.expediagroup.egds.components.trips.composables.AnimatedFavoriteIcon.<anonymous> (EGDSTeamFavorite.kt:144)");
            }
            int i15 = (i14 >> 3) & 14;
            AbstractC31158c abstractC31158cM171296h = C55052e.m171296h(z14, interfaceC3048a, i15);
            String str = z14 ? this.f217794d : this.f217795e;
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7580o(Modifier.INSTANCE, C42759h.m134762p(C18518c.f60317a.m48212N1(interfaceC3048a, C18518c.f60318b) * C55052e.m171298j(interfaceC3048a, 0))), "EGDSTeamFavoriteIcon");
            boolean z15 = this.f217796f;
            boolean z16 = this.f217797g;
            int i16 = this.f217798h;
            C2801r1.m11139a(abstractC31158cM171296h, str, modifierM15206a, C55052e.m171297i(z14, z15, z16, interfaceC3048a, ((i16 >> 6) & 896) | i15 | (i16 & 112)), interfaceC3048a, 8, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1804c interfaceC1804c, Boolean bool, InterfaceC3048a interfaceC3048a, Integer num) {
            m171300a(interfaceC1804c, bool.booleanValue(), interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSTeamFavorite.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: nf3.e$c */
    public static final class c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f217799d;

        /* renamed from: e */
        public final /* synthetic */ boolean f217800e;

        /* renamed from: f */
        public final /* synthetic */ String f217801f;

        /* renamed from: g */
        public final /* synthetic */ String f217802g;

        /* renamed from: h */
        public final /* synthetic */ boolean f217803h;

        /* renamed from: i */
        public final /* synthetic */ int f217804i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(boolean z14, boolean z15, String str, String str2, boolean z16, int i14) {
            super(2);
            this.f217799d = z14;
            this.f217800e = z15;
            this.f217801f = str;
            this.f217802g = str2;
            this.f217803h = z16;
            this.f217804i = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C55052e.m171289a(this.f217799d, this.f217800e, this.f217801f, this.f217802g, this.f217803h, interfaceC3048a, C53512x1.m167679a(this.f217804i | 1));
        }
    }

    /* compiled from: EGDSTeamFavorite.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: nf3.e$d */
    public static final class d extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f217805d;

        /* renamed from: e */
        public final /* synthetic */ String f217806e;

        /* renamed from: f */
        public final /* synthetic */ String f217807f;

        /* renamed from: g */
        public final /* synthetic */ int f217808g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(boolean z14, String str, String str2, int i14) {
            super(2);
            this.f217805d = z14;
            this.f217806e = str;
            this.f217807f = str2;
            this.f217808g = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C55052e.m171290b(this.f217805d, this.f217806e, this.f217807f, interfaceC3048a, C53512x1.m167679a(this.f217808g | 1));
        }
    }

    /* compiled from: EGDSTeamFavorite.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: nf3.e$e */
    public static final class e extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f217809d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(boolean z14) {
            super(1);
            this.f217809d = z14;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241656p0(semantics, this.f217809d);
        }
    }

    /* compiled from: EGDSTeamFavorite.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: nf3.e$f */
    public static final class f extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function1<Boolean, Unit> f217810d;

        /* renamed from: e */
        public final /* synthetic */ boolean f217811e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public f(Function1<? super Boolean, Unit> function1, boolean z14) {
            super(0);
            this.f217810d = function1;
            this.f217811e = z14;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f217810d.invoke(Boolean.valueOf(!this.f217811e));
        }
    }

    /* compiled from: EGDSTeamFavorite.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: nf3.e$g */
    public static final class g extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f217812d;

        /* renamed from: e */
        public final /* synthetic */ boolean f217813e;

        /* renamed from: f */
        public final /* synthetic */ String f217814f;

        /* renamed from: g */
        public final /* synthetic */ String f217815g;

        /* renamed from: h */
        public final /* synthetic */ boolean f217816h;

        /* renamed from: i */
        public final /* synthetic */ int f217817i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(boolean z14, boolean z15, String str, String str2, boolean z16, int i14) {
            super(2);
            this.f217812d = z14;
            this.f217813e = z15;
            this.f217814f = str;
            this.f217815g = str2;
            this.f217816h = z16;
            this.f217817i = i14;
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
                C3049b.m12472S(-245296501, i14, -1, "com.expediagroup.egds.components.trips.composables.EGDSTeamFavorite.<anonymous> (EGDSTeamFavorite.kt:84)");
            }
            InterfaceC3070c interfaceC3070cM12802e = InterfaceC3070c.INSTANCE.m12802e();
            Modifier.Companion companion = Modifier.INSTANCE;
            long jM171295g = C55052e.m171295g(interfaceC3048a, 0);
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            Modifier modifierM7580o = C2043r1.m7580o(C1882e.m6777c(companion, jM171295g, C2329e.m8720d(c18518c.m48196L1(interfaceC3048a, i15))), C42759h.m134762p(c18518c.m48204M1(interfaceC3048a, i15) * C55052e.m171298j(interfaceC3048a, 0)));
            boolean z14 = this.f217812d;
            boolean z15 = this.f217813e;
            String str = this.f217814f;
            String str2 = this.f217815g;
            boolean z16 = this.f217816h;
            int i16 = this.f217817i;
            interfaceC3048a.mo12197N(733328855);
            InterfaceC3321k0 interfaceC3321k0M7209j = BoxKt.m7209j(interfaceC3070cM12802e, false, interfaceC3048a, 6);
            interfaceC3048a.mo12197N(-1323940314);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
            Function3<C53460k2<InterfaceC3377c>, InterfaceC3048a, Integer, Unit> function3M13981d = C3297c0.m13981d(modifierM7580o);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7209j, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            function3M13981d.invoke(C53460k2.m167471a(C53460k2.m167472b(interfaceC3048a)), interfaceC3048a, 0);
            interfaceC3048a.mo12197N(2058660585);
            C2024l c2024l = C2024l.f10204a;
            C55052e.m171289a(z14, z15, str, str2, z16, interfaceC3048a, ((i16 >> 3) & 8078) | ((i16 >> 9) & 57344));
            interfaceC3048a.mo12221Z();
            interfaceC3048a.mo12244l();
            interfaceC3048a.mo12221Z();
            interfaceC3048a.mo12221Z();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: EGDSTeamFavorite.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: nf3.e$h */
    public static final class h extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f217818d;

        /* renamed from: e */
        public final /* synthetic */ boolean f217819e;

        /* renamed from: f */
        public final /* synthetic */ Function1<Boolean, Unit> f217820f;

        /* renamed from: g */
        public final /* synthetic */ String f217821g;

        /* renamed from: h */
        public final /* synthetic */ String f217822h;

        /* renamed from: i */
        public final /* synthetic */ String f217823i;

        /* renamed from: j */
        public final /* synthetic */ String f217824j;

        /* renamed from: k */
        public final /* synthetic */ boolean f217825k;

        /* renamed from: l */
        public final /* synthetic */ int f217826l;

        /* renamed from: m */
        public final /* synthetic */ int f217827m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public h(Modifier modifier, boolean z14, Function1<? super Boolean, Unit> function1, String str, String str2, String str3, String str4, boolean z15, int i14, int i15) {
            super(2);
            this.f217818d = modifier;
            this.f217819e = z14;
            this.f217820f = function1;
            this.f217821g = str;
            this.f217822h = str2;
            this.f217823i = str3;
            this.f217824j = str4;
            this.f217825k = z15;
            this.f217826l = i14;
            this.f217827m = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C55052e.m171291c(this.f217818d, this.f217819e, this.f217820f, this.f217821g, this.f217822h, this.f217823i, this.f217824j, this.f217825k, interfaceC3048a, C53512x1.m167679a(this.f217826l | 1), this.f217827m);
        }
    }

    /* renamed from: a */
    public static final void m171289a(boolean z14, boolean z15, String str, String str2, boolean z16, InterfaceC3048a interfaceC3048a, int i14) {
        boolean z17;
        int i15;
        String str3;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2024828341);
        if ((i14 & 14) == 0) {
            z17 = z14;
            i15 = (interfaceC3048aMo12172C.mo12274v(z17) ? 4 : 2) | i14;
        } else {
            z17 = z14;
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z15) ? 32 : 16;
        }
        if ((i14 & 896) == 0) {
            str3 = str;
            i15 |= interfaceC3048aMo12172C.mo12268t(str3) ? 256 : 128;
        } else {
            str3 = str;
        }
        if ((i14 & 7168) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? 2048 : 1024;
        }
        if ((57344 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z16) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        int i16 = i15;
        if ((46811 & i16) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(2024828341, i16, -1, "com.expediagroup.egds.components.trips.composables.AnimatedFavoriteIcon (EGDSTeamFavorite.kt:131)");
            }
            C1802b.m6341a(Boolean.valueOf(z17), null, a.f217793d, null, null, null, C76975c.m241305b(interfaceC3048aMo12172C, 629597496, true, new b(str3, str2, z15, z16, i16)), interfaceC3048aMo12172C, (i16 & 14) | 1573248, 58);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F == null) {
            return;
        }
        interfaceC53450i2Mo12181F.mo12535a(new c(z17, z15, str, str2, z16, i14));
    }

    /* renamed from: b */
    public static final void m171290b(boolean z14, String str, String str2, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(56360855);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12274v(z14) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        if ((i14 & 896) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? 256 : 128;
        }
        if ((i15 & 731) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(56360855, i15, -1, "com.expediagroup.egds.components.trips.composables.AnnounceForAccessibility (EGDSTeamFavorite.kt:116)");
            }
            ((View) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14824k())).getRootView().announceForAccessibility(z14 ? str : str2);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F == null) {
            return;
        }
        interfaceC53450i2Mo12181F.mo12535a(new d(z14, str, str2, i14));
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0233 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0122  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m171291c(androidx.compose.p019ui.Modifier r25, boolean r26, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r27, java.lang.String r28, java.lang.String r29, java.lang.String r30, java.lang.String r31, boolean r32, androidx.compose.runtime.InterfaceC3048a r33, int r34, int r35) {
        /*
            Method dump skipped, instructions count: 575
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: nf3.C55052e.m171291c(androidx.compose.ui.Modifier, boolean, kotlin.jvm.functions.Function1, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: g */
    public static final long m171295g(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(-296242307);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-296242307, i14, -1, "com.expediagroup.egds.components.trips.composables.favoriteBackgroundColor (EGDSTeamFavorite.kt:106)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        Color colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getSurfaceLowElevation()) : null;
        long jM47287V6 = colorM13116j == null ? C18516a.f60310a.m47287V6(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return jM47287V6;
    }

    /* renamed from: h */
    public static final AbstractC31158c m171296h(boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
        AbstractC31158c abstractC31158cM48578z;
        interfaceC3048a.mo12197N(1135754763);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1135754763, i14, -1, "com.expediagroup.egds.components.trips.composables.favoriteIcon (EGDSTeamFavorite.kt:157)");
        }
        if (z14) {
            interfaceC3048a.mo12197N(443633819);
            abstractC31158cM48578z = C18522g.f60324a.m48577y(interfaceC3048a, C18522g.f60325b);
            interfaceC3048a.mo12221Z();
        } else {
            interfaceC3048a.mo12197N(443633851);
            abstractC31158cM48578z = C18522g.f60324a.m48578z(interfaceC3048a, C18522g.f60325b);
            interfaceC3048a.mo12221Z();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return abstractC31158cM48578z;
    }

    /* renamed from: i */
    public static final long m171297i(boolean z14, boolean z15, boolean z16, InterfaceC3048a interfaceC3048a, int i14) {
        Color colorM13116j;
        long jM47313W6;
        interfaceC3048a.mo12197N(-1649700360);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1649700360, i14, -1, "com.expediagroup.egds.components.trips.composables.favoriteIconColor (EGDSTeamFavorite.kt:164)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        if (z15 || z14) {
            interfaceC3048a.mo12197N(2109120120);
            colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getCritical()) : null;
            jM47313W6 = colorM13116j == null ? C18516a.f60310a.m47313W6(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
            interfaceC3048a.mo12221Z();
        } else if (z16) {
            interfaceC3048a.mo12197N(2109120210);
            colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getCritical()) : null;
            jM47313W6 = colorM13116j == null ? C18516a.f60310a.m47313W6(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
            interfaceC3048a.mo12221Z();
        } else {
            interfaceC3048a.mo12197N(2109120279);
            colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getOnSurface()) : null;
            jM47313W6 = colorM13116j == null ? C18516a.f60310a.m47261U6(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
            interfaceC3048a.mo12221Z();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return jM47313W6;
    }

    /* renamed from: j */
    public static final float m171298j(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(-1495232003);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1495232003, i14, -1, "com.expediagroup.egds.components.trips.composables.getSystemFontScale (EGDSTeamFavorite.kt:220)");
        }
        float fM123968f = 1.0f;
        try {
            fM123968f = C41123b.m123968f(((Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g())).getResources().getConfiguration().fontScale, 1.0f);
        } catch (Exception unused) {
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return fM123968f;
    }
}
