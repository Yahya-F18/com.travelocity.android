package p667v9;

import android.content.Context;
import android.content.res.Configuration;
import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.lazy.C2080b;
import androidx.compose.foundation.lazy.InterfaceC2082c;
import androidx.compose.foundation.lazy.InterfaceC2252x;
import androidx.compose.material.C2711a4;
import androidx.compose.material.C2801r1;
import androidx.compose.material.C2813t;
import androidx.compose.material.C2835x1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.graphics.Shadow;
import androidx.compose.p019ui.layout.C3297c0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.p019ui.platform.InterfaceC3450c3;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.airbnb.android.showkase.C8594R;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.p063eg.clickstream.serde.Key;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.AbstractC7402n;
import kotlin.C33721b0;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53460k2;
import kotlin.C53482q;
import kotlin.C53504v1;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C7423y;
import kotlin.C7424z;
import kotlin.FontWeight;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import p197e2.LocaleList;
import p225f0.C26150a;
import p256g0.C28664c;
import p256g0.C28665d;
import p306i1.C33471b;
import p307i2.C33510a;
import p307i2.C33514e;
import p307i2.C33515f;
import p307i2.C33519j;
import p307i2.C33520k;
import p307i2.C33521l;
import p307i2.LineHeightStyle;
import p307i2.TextGeometricTransform;
import p307i2.TextIndent;
import p396l2.C42757f;
import p396l2.C42759h;
import p396l2.C42774w;
import p396l2.EnumC42771t;
import p396l2.InterfaceC42755d;
import p636u9.C75082d;
import p636u9.EnumC75085g;
import p636u9.ShowkaseBrowserComponent;
import p636u9.ShowkaseBrowserScreenMetadata;
import p658v0.C76975c;
import p724x1.PlatformTextStyle;
import p724x1.TextStyle;

/* compiled from: ShowkaseComponentDetailScreen.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a?\u0010\u000b\u001a\u00020\n2\u0018\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u00002\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\t\u001a\u00020\bH\u0001¢\u0006\u0004\b\u000b\u0010\f\u001a\u0017\u0010\u000e\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\u000e\u0010\u000f\u001a+\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0017\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u0003H\u0003¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0017\u0010\u001b\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u0003H\u0003¢\u0006\u0004\b\u001b\u0010\u001a\u001a\u0017\u0010\u001c\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u0003H\u0003¢\u0006\u0004\b\u001c\u0010\u001a\u001a\u0017\u0010\u001d\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u0003H\u0003¢\u0006\u0004\b\u001d\u0010\u001a\u001a\u0017\u0010\u001e\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u0003H\u0003¢\u0006\u0004\b\u001e\u0010\u001a\u001a\u001b\u0010 \u001a\u00020\u001f*\u00020\u001f2\u0006\u0010\u0018\u001a\u00020\u0003H\u0000¢\u0006\u0004\b \u0010!\u001a%\u0010\"\u001a\u00020\n2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\"\u0010#¨\u0006$"}, m122960d2 = {"", "", "", "Lu9/b;", "groupedComponentMap", "Ln0/i1;", "Lu9/c;", "showkaseBrowserScreenMetadata", "Li7/b0;", "navController", "", "i", "(Ljava/util/Map;Ln0/i1;Li7/b0;Landroidx/compose/runtime/a;I)V", "kDoc", "d", "(Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "Landroid/content/Context;", "context", "", "showDocumentation", "Lkotlin/Pair;", "Li1/b;", "u", "(Landroid/content/Context;Z)Lkotlin/Pair;", Key.METADATA, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lu9/b;Landroidx/compose/runtime/a;I)V", "g", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "h", "b", "Landroidx/compose/ui/Modifier;", "t", "(Landroidx/compose/ui/Modifier;Lu9/b;)Landroidx/compose/ui/Modifier;", "s", "(Ln0/i1;Li7/b0;)V", "showkase_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: v9.l */
/* loaded from: classes12.dex */
public final class C77428l {

    /* compiled from: ShowkaseComponentDetailScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: v9.l$a */
    public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ShowkaseBrowserComponent f314750d;

        /* renamed from: e */
        public final /* synthetic */ int f314751e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(ShowkaseBrowserComponent showkaseBrowserComponent, int i14) {
            super(2);
            this.f314750d = showkaseBrowserComponent;
            this.f314751e = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C77428l.m242936a(this.f314750d, interfaceC3048a, C53512x1.m167679a(this.f314751e | 1));
        }
    }

    /* compiled from: ShowkaseComponentDetailScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: v9.l$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ShowkaseBrowserComponent f314752d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(ShowkaseBrowserComponent showkaseBrowserComponent) {
            super(2);
            this.f314752d = showkaseBrowserComponent;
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
                C3049b.m12472S(1087573100, i14, -1, "com.airbnb.android.showkase.ui.DarkModeComponentCard.<anonymous> (ShowkaseComponentDetailScreen.kt:187)");
            }
            C77419c.m242871a(this.f314752d, null, interfaceC3048a, 8, 2);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: ShowkaseComponentDetailScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: v9.l$c */
    public static final class c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ShowkaseBrowserComponent f314753d;

        /* renamed from: e */
        public final /* synthetic */ int f314754e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(ShowkaseBrowserComponent showkaseBrowserComponent, int i14) {
            super(2);
            this.f314753d = showkaseBrowserComponent;
            this.f314754e = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C77428l.m242937b(this.f314753d, interfaceC3048a, C53512x1.m167679a(this.f314754e | 1));
        }
    }

    /* compiled from: ShowkaseComponentDetailScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: v9.l$d */
    public static final class d extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ShowkaseBrowserComponent f314755d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(ShowkaseBrowserComponent showkaseBrowserComponent) {
            super(2);
            this.f314755d = showkaseBrowserComponent;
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
                C3049b.m12472S(-2115222189, i14, -1, "com.airbnb.android.showkase.ui.DisplayScaledComponentCard.<anonymous> (ShowkaseComponentDetailScreen.kt:163)");
            }
            C77419c.m242871a(this.f314755d, null, interfaceC3048a, 8, 2);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: ShowkaseComponentDetailScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: v9.l$e */
    public static final class e extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ShowkaseBrowserComponent f314756d;

        /* renamed from: e */
        public final /* synthetic */ int f314757e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(ShowkaseBrowserComponent showkaseBrowserComponent, int i14) {
            super(2);
            this.f314756d = showkaseBrowserComponent;
            this.f314757e = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C77428l.m242938c(this.f314756d, interfaceC3048a, C53512x1.m167679a(this.f314757e | 1));
        }
    }

    /* compiled from: ShowkaseComponentDetailScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: v9.l$f */
    public static final class f extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f314758d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(String str) {
            super(2);
            this.f314758d = str;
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
                C3049b.m12472S(-1714000762, i14, -1, "com.airbnb.android.showkase.ui.DocumentationPanel.<anonymous>.<anonymous> (ShowkaseComponentDetailScreen.kt:122)");
            }
            String buttonText = this.f314758d;
            Intrinsics.checkNotNullExpressionValue(buttonText, "buttonText");
            C2711a4.m10603b(buttonText, null, C2835x1.f15803a.m11305a(interfaceC3048a, C2835x1.f15804b).m11284j(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC3048a, 0, 0, 131066);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: ShowkaseComponentDetailScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: v9.l$g */
    public static final class g extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f314759d;

        /* renamed from: e */
        public final /* synthetic */ int f314760e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(String str, int i14) {
            super(2);
            this.f314759d = str;
            this.f314760e = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C77428l.m242939d(this.f314759d, interfaceC3048a, C53512x1.m167679a(this.f314760e | 1));
        }
    }

    /* compiled from: ShowkaseComponentDetailScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: v9.l$h */
    public static final class h extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f314761d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(InterfaceC53449i1<Boolean> interfaceC53449i1) {
            super(0);
            this.f314761d = interfaceC53449i1;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            C77428l.m242941f(this.f314761d, !C77428l.m242940e(r1));
        }
    }

    /* compiled from: ShowkaseComponentDetailScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: v9.l$i */
    public static final class i extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ShowkaseBrowserComponent f314762d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(ShowkaseBrowserComponent showkaseBrowserComponent) {
            super(2);
            this.f314762d = showkaseBrowserComponent;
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
                C3049b.m12472S(-1591381956, i14, -1, "com.airbnb.android.showkase.ui.FontScaledComponentCard.<anonymous> (ShowkaseComponentDetailScreen.kt:152)");
            }
            C77419c.m242871a(this.f314762d, null, interfaceC3048a, 8, 2);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: ShowkaseComponentDetailScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: v9.l$j */
    public static final class j extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ShowkaseBrowserComponent f314763d;

        /* renamed from: e */
        public final /* synthetic */ int f314764e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(ShowkaseBrowserComponent showkaseBrowserComponent, int i14) {
            super(2);
            this.f314763d = showkaseBrowserComponent;
            this.f314764e = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C77428l.m242942g(this.f314763d, interfaceC3048a, C53512x1.m167679a(this.f314764e | 1));
        }
    }

    /* compiled from: ShowkaseComponentDetailScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: v9.l$k */
    public static final class k extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f314765d;

        /* renamed from: e */
        public final /* synthetic */ ShowkaseBrowserComponent f314766e;

        /* compiled from: ShowkaseComponentDetailScreen.kt */
        @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: v9.l$k$a */
        public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ Modifier f314767d;

            /* renamed from: e */
            public final /* synthetic */ ShowkaseBrowserComponent f314768e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Modifier modifier, ShowkaseBrowserComponent showkaseBrowserComponent) {
                super(2);
                this.f314767d = modifier;
                this.f314768e = showkaseBrowserComponent;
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
                    C3049b.m12472S(-1301118428, i14, -1, "com.airbnb.android.showkase.ui.RTLComponentCard.<anonymous>.<anonymous> (ShowkaseComponentDetailScreen.kt:173)");
                }
                Modifier modifier = this.f314767d;
                ShowkaseBrowserComponent showkaseBrowserComponent = this.f314768e;
                interfaceC3048a.mo12197N(-483455358);
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
                interfaceC3048a.mo12197N(-1323940314);
                InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
                EnumC42771t enumC42771t = (EnumC42771t) interfaceC3048a.mo12231e(C3448c1.m14932m());
                InterfaceC3450c3 interfaceC3450c3 = (InterfaceC3450c3) interfaceC3048a.mo12231e(C3448c1.m14939t());
                InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
                Function3<C53460k2<InterfaceC3377c>, InterfaceC3048a, Integer, Unit> function3M13980c = C3297c0.m13980c(modifier);
                if (interfaceC3048a.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048a.mo12250n();
                if (interfaceC3048a.getInserting()) {
                    interfaceC3048a.mo12213V(function0M14357a);
                } else {
                    interfaceC3048a.mo12241j();
                }
                interfaceC3048a.mo12211U();
                InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC42755d, companion.m14359c());
                C53451i3.m167457c(interfaceC3048aM167455a, enumC42771t, companion.m14360d());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3450c3, companion.m14364h());
                interfaceC3048a.mo12280x();
                function3M13980c.invoke(C53460k2.m167471a(C53460k2.m167472b(interfaceC3048a)), interfaceC3048a, 0);
                interfaceC3048a.mo12197N(2058660585);
                C2044s c2044s = C2044s.f10280a;
                showkaseBrowserComponent.m235342a().invoke(interfaceC3048a, 0);
                interfaceC3048a.mo12221Z();
                interfaceC3048a.mo12244l();
                interfaceC3048a.mo12221Z();
                interfaceC3048a.mo12221Z();
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(Modifier modifier, ShowkaseBrowserComponent showkaseBrowserComponent) {
            super(2);
            this.f314765d = modifier;
            this.f314766e = showkaseBrowserComponent;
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
                C3049b.m12472S(1680166244, i14, -1, "com.airbnb.android.showkase.ui.RTLComponentCard.<anonymous> (ShowkaseComponentDetailScreen.kt:172)");
            }
            C53482q.m167586b(new C53504v1[]{C3448c1.m14932m().m167645d(EnumC42771t.Rtl)}, C76975c.m241305b(interfaceC3048a, -1301118428, true, new a(this.f314765d, this.f314766e)), interfaceC3048a, 56);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: ShowkaseComponentDetailScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: v9.l$l */
    public static final class l extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ShowkaseBrowserComponent f314769d;

        /* renamed from: e */
        public final /* synthetic */ int f314770e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(ShowkaseBrowserComponent showkaseBrowserComponent, int i14) {
            super(2);
            this.f314769d = showkaseBrowserComponent;
            this.f314770e = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C77428l.m242943h(this.f314769d, interfaceC3048a, C53512x1.m167679a(this.f314770e | 1));
        }
    }

    /* compiled from: ShowkaseComponentDetailScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: v9.l$m */
    public static final class m extends Lambda implements Function1<InterfaceC2252x, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ShowkaseBrowserComponent f314771d;

        /* compiled from: ShowkaseComponentDetailScreen.kt */
        @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: v9.l$m$a */
        public /* synthetic */ class a {

            /* renamed from: a */
            public static final /* synthetic */ int[] f314772a;

            static {
                int[] iArr = new int[EnumC77427k.values().length];
                try {
                    iArr[EnumC77427k.BASIC.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC77427k.FONT_SCALE.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[EnumC77427k.DISPLAY_SCALED.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[EnumC77427k.RTL.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[EnumC77427k.DARK_MODE.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                f314772a = iArr;
            }
        }

        /* compiled from: LazyDsl.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0002\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"T", "it", "", "invoke", "(Ljava/lang/Object;)Ljava/lang/Void;", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
        @SourceDebugExtension
        /* renamed from: v9.l$m$b */
        public static final class b extends Lambda implements Function1 {

            /* renamed from: d */
            public static final b f314773d = new b();

            public b() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke((ShowkaseBrowserComponent) obj);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Void invoke(ShowkaseBrowserComponent showkaseBrowserComponent) {
                return null;
            }
        }

        /* compiled from: LazyDsl.kt */
        @Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"T", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "invoke", "(I)Ljava/lang/Object;", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
        @SourceDebugExtension
        /* renamed from: v9.l$m$c */
        public static final class c extends Lambda implements Function1<Integer, Object> {

            /* renamed from: d */
            public final /* synthetic */ Function1 f314774d;

            /* renamed from: e */
            public final /* synthetic */ List f314775e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(Function1 function1, List list) {
                super(1);
                this.f314774d = function1;
                this.f314775e = list;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int i14) {
                return this.f314774d.invoke(this.f314775e.get(i14));
            }
        }

        /* compiled from: LazyDsl.kt */
        @Metadata(m122959d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u000b¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"T", "Landroidx/compose/foundation/lazy/c;", "", "it", "", "invoke", "(Landroidx/compose/foundation/lazy/c;ILandroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
        @SourceDebugExtension
        /* renamed from: v9.l$m$d */
        public static final class d extends Lambda implements Function4<InterfaceC2082c, Integer, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ List f314776d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(List list) {
                super(4);
                this.f314776d = list;
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
                invoke(interfaceC2082c, num.intValue(), interfaceC3048a, num2.intValue());
                return Unit.f159932a;
            }

            public final void invoke(@NotNull InterfaceC2082c items, int i14, InterfaceC3048a interfaceC3048a, int i15) {
                Intrinsics.checkNotNullParameter(items, "$this$items");
                int i16 = (i15 & 14) == 0 ? (interfaceC3048a.mo12268t(items) ? 4 : 2) | i15 : i15;
                if ((i15 & 112) == 0) {
                    i16 |= interfaceC3048a.mo12283y(i14) ? 32 : 16;
                }
                if ((i16 & 731) == 146 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-632812321, i16, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:144)");
                }
                ShowkaseBrowserComponent showkaseBrowserComponent = (ShowkaseBrowserComponent) this.f314776d.get(i14);
                for (EnumC77427k enumC77427k : EnumC77427k.values()) {
                    int i17 = a.f314772a[enumC77427k.ordinal()];
                    if (i17 == 1) {
                        interfaceC3048a.mo12197N(370277168);
                        interfaceC3048a.mo12197N(370277198);
                        if (!StringsKt.m130339n0(showkaseBrowserComponent.getComponentKDoc())) {
                            C77428l.m242939d(showkaseBrowserComponent.getComponentKDoc(), interfaceC3048a, 0);
                        }
                        interfaceC3048a.mo12221Z();
                        C77428l.m242936a(showkaseBrowserComponent, interfaceC3048a, 8);
                        interfaceC3048a.mo12221Z();
                    } else if (i17 == 2) {
                        interfaceC3048a.mo12197N(370277491);
                        C77428l.m242942g(showkaseBrowserComponent, interfaceC3048a, 8);
                        interfaceC3048a.mo12221Z();
                    } else if (i17 == 3) {
                        interfaceC3048a.mo12197N(370277593);
                        C77428l.m242938c(showkaseBrowserComponent, interfaceC3048a, 8);
                        interfaceC3048a.mo12221Z();
                    } else if (i17 == 4) {
                        interfaceC3048a.mo12197N(370277741);
                        C77428l.m242943h(showkaseBrowserComponent, interfaceC3048a, 8);
                        interfaceC3048a.mo12221Z();
                    } else if (i17 != 5) {
                        interfaceC3048a.mo12197N(370277884);
                        interfaceC3048a.mo12221Z();
                    } else {
                        interfaceC3048a.mo12197N(370277831);
                        C77428l.m242937b(showkaseBrowserComponent, interfaceC3048a, 8);
                        interfaceC3048a.mo12221Z();
                    }
                }
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(ShowkaseBrowserComponent showkaseBrowserComponent) {
            super(1);
            this.f314771d = showkaseBrowserComponent;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2252x interfaceC2252x) {
            invoke2(interfaceC2252x);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC2252x LazyColumn) {
            Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
            List listM123518e = C41062e.m123518e(this.f314771d);
            LazyColumn.mo7967j(listM123518e.size(), null, new c(b.f314773d, listM123518e), C76975c.m241306c(-632812321, true, new d(listM123518e)));
        }
    }

    /* compiled from: ShowkaseComponentDetailScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: v9.l$n */
    public static final class n extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<ShowkaseBrowserScreenMetadata> f314777d;

        /* renamed from: e */
        public final /* synthetic */ C33721b0 f314778e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(InterfaceC53449i1<ShowkaseBrowserScreenMetadata> interfaceC53449i1, C33721b0 c33721b0) {
            super(0);
            this.f314777d = interfaceC53449i1;
            this.f314778e = c33721b0;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            C77428l.m242954s(this.f314777d, this.f314778e);
        }
    }

    /* compiled from: ShowkaseComponentDetailScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: v9.l$o */
    public static final class o extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Map<String, List<ShowkaseBrowserComponent>> f314779d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<ShowkaseBrowserScreenMetadata> f314780e;

        /* renamed from: f */
        public final /* synthetic */ C33721b0 f314781f;

        /* renamed from: g */
        public final /* synthetic */ int f314782g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public o(Map<String, ? extends List<ShowkaseBrowserComponent>> map, InterfaceC53449i1<ShowkaseBrowserScreenMetadata> interfaceC53449i1, C33721b0 c33721b0, int i14) {
            super(2);
            this.f314779d = map;
            this.f314780e = interfaceC53449i1;
            this.f314781f = c33721b0;
            this.f314782g = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C77428l.m242944i(this.f314779d, this.f314780e, this.f314781f, interfaceC3048a, C53512x1.m167679a(this.f314782g | 1));
        }
    }

    /* compiled from: ShowkaseComponentDetailScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: v9.l$p */
    public static final class p extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Map<String, List<ShowkaseBrowserComponent>> f314783d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<ShowkaseBrowserScreenMetadata> f314784e;

        /* renamed from: f */
        public final /* synthetic */ C33721b0 f314785f;

        /* renamed from: g */
        public final /* synthetic */ int f314786g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public p(Map<String, ? extends List<ShowkaseBrowserComponent>> map, InterfaceC53449i1<ShowkaseBrowserScreenMetadata> interfaceC53449i1, C33721b0 c33721b0, int i14) {
            super(2);
            this.f314783d = map;
            this.f314784e = interfaceC53449i1;
            this.f314785f = c33721b0;
            this.f314786g = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C77428l.m242944i(this.f314783d, this.f314784e, this.f314785f, interfaceC3048a, C53512x1.m167679a(this.f314786g | 1));
        }
    }

    /* compiled from: ShowkaseComponentDetailScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: v9.l$q */
    public static final class q extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Map<String, List<ShowkaseBrowserComponent>> f314787d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<ShowkaseBrowserScreenMetadata> f314788e;

        /* renamed from: f */
        public final /* synthetic */ C33721b0 f314789f;

        /* renamed from: g */
        public final /* synthetic */ int f314790g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public q(Map<String, ? extends List<ShowkaseBrowserComponent>> map, InterfaceC53449i1<ShowkaseBrowserScreenMetadata> interfaceC53449i1, C33721b0 c33721b0, int i14) {
            super(2);
            this.f314787d = map;
            this.f314788e = interfaceC53449i1;
            this.f314789f = c33721b0;
            this.f314790g = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C77428l.m242944i(this.f314787d, this.f314788e, this.f314789f, interfaceC3048a, C53512x1.m167679a(this.f314790g | 1));
        }
    }

    /* compiled from: ShowkaseComponentDetailScreen.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Lu9/c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lu9/c;)Lu9/c;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: v9.l$r */
    public static final class r extends Lambda implements Function1<ShowkaseBrowserScreenMetadata, ShowkaseBrowserScreenMetadata> {

        /* renamed from: d */
        public static final r f314791d = new r();

        public r() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ShowkaseBrowserScreenMetadata invoke(@NotNull ShowkaseBrowserScreenMetadata update) {
            Intrinsics.checkNotNullParameter(update, "$this$update");
            return ShowkaseBrowserScreenMetadata.m235351b(update, null, null, null, null, false, null, 11, null);
        }
    }

    /* compiled from: ShowkaseComponentDetailScreen.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)Landroidx/compose/ui/Modifier;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: v9.l$s */
    public static final class s extends Lambda implements Function3<Modifier, InterfaceC3048a, Integer, Modifier> {

        /* renamed from: d */
        public final /* synthetic */ ShowkaseBrowserComponent f314792d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public s(ShowkaseBrowserComponent showkaseBrowserComponent) {
            super(3);
            this.f314792d = showkaseBrowserComponent;
        }

        @NotNull
        /* renamed from: a */
        public final Modifier m242958a(@NotNull Modifier composed, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(composed, "$this$composed");
            interfaceC3048a.mo12197N(-466752859);
            if (C3049b.m12463J()) {
                C3049b.m12472S(-466752859, i14, -1, "com.airbnb.android.showkase.ui.generateComposableModifier.<anonymous> (ShowkaseComponentDetailScreen.kt:192)");
            }
            Modifier modifierM7591z = C2043r1.m7591z(C1998d1.m7348k(composed, C77422f.m242884c()), 0.0f, 0.0f, 0.0f, C42759h.m134762p(((Configuration) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14819f())).screenHeightDp), 7, null);
            Modifier modifierM7574i = (this.f314792d.getHeightDp() == null || this.f314792d.getWidthDp() == null) ? this.f314792d.getHeightDp() != null ? C2043r1.m7574i(modifierM7591z, C42759h.m134762p(this.f314792d.getHeightDp().intValue())) : this.f314792d.getWidthDp() != null ? C2043r1.m7557A(modifierM7591z, C42759h.m134762p(this.f314792d.getWidthDp().intValue())) : C2043r1.m7573h(modifierM7591z, 0.0f, 1, null) : C2043r1.m7589x(modifierM7591z, C42759h.m134762p(this.f314792d.getWidthDp().intValue()), C42759h.m134762p(this.f314792d.getHeightDp().intValue()));
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12221Z();
            return modifierM7574i;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier, InterfaceC3048a interfaceC3048a, Integer num) {
            return m242958a(modifier, interfaceC3048a, num.intValue());
        }
    }

    /* renamed from: a */
    public static final void m242936a(ShowkaseBrowserComponent showkaseBrowserComponent, InterfaceC3048a interfaceC3048a, int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1109648901);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1109648901, i14, -1, "com.airbnb.android.showkase.ui.BasicComponentCard (ShowkaseComponentDetailScreen.kt:141)");
        }
        C77419c.m242872b(showkaseBrowserComponent.getComponentName() + " [Basic Example]", interfaceC3048aMo12172C, 0);
        C77419c.m242871a(showkaseBrowserComponent, null, interfaceC3048aMo12172C, 8, 2);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F == null) {
            return;
        }
        interfaceC53450i2Mo12181F.mo12535a(new a(showkaseBrowserComponent, i14));
    }

    /* renamed from: b */
    public static final void m242937b(ShowkaseBrowserComponent showkaseBrowserComponent, InterfaceC3048a interfaceC3048a, int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(207411500);
        if (C3049b.m12463J()) {
            C3049b.m12472S(207411500, i14, -1, "com.airbnb.android.showkase.ui.DarkModeComponentCard (ShowkaseComponentDetailScreen.kt:182)");
        }
        Configuration configuration = new Configuration((Configuration) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14819f()));
        configuration.uiMode = 32;
        C77419c.m242872b(showkaseBrowserComponent.getComponentName() + " [Dark Mode]", interfaceC3048aMo12172C, 0);
        C53482q.m167586b(new C53504v1[]{AndroidCompositionLocals_androidKt.m14819f().m167645d(configuration)}, C76975c.m241305b(interfaceC3048aMo12172C, 1087573100, true, new b(showkaseBrowserComponent)), interfaceC3048aMo12172C, 56);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F == null) {
            return;
        }
        interfaceC53450i2Mo12181F.mo12535a(new c(showkaseBrowserComponent, i14));
    }

    /* renamed from: c */
    public static final void m242938c(ShowkaseBrowserComponent showkaseBrowserComponent, InterfaceC3048a interfaceC3048a, int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-398167917);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-398167917, i14, -1, "com.airbnb.android.showkase.ui.DisplayScaledComponentCard (ShowkaseComponentDetailScreen.kt:158)");
        }
        InterfaceC42755d interfaceC42755dM134756b = C42757f.m134756b(((InterfaceC42755d) interfaceC3048aMo12172C.mo12231e(C3448c1.m14926g())).getDensity() * 2.0f, 0.0f, 2, null);
        C77419c.m242872b(showkaseBrowserComponent.getComponentName() + " [Display Scaled x 2]", interfaceC3048aMo12172C, 0);
        C53482q.m167586b(new C53504v1[]{C3448c1.m14926g().m167645d(interfaceC42755dM134756b)}, C76975c.m241305b(interfaceC3048aMo12172C, -2115222189, true, new d(showkaseBrowserComponent)), interfaceC3048aMo12172C, 56);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F == null) {
            return;
        }
        interfaceC53450i2Mo12181F.mo12535a(new e(showkaseBrowserComponent, i14));
    }

    /* renamed from: d */
    public static final void m242939d(String str, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        String str2;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1583735985);
        if ((i14 & 14) == 0) {
            i15 = i14 | (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2);
        } else {
            i15 = i14;
        }
        if ((i15 & 11) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1583735985, i15, -1, "com.airbnb.android.showkase.ui.DocumentationPanel (ShowkaseComponentDetailScreen.kt:98)");
            }
            interfaceC3048aMo12172C.mo12197N(-492369756);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12221Z();
            InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            Pair<String, C33471b> pairM242956u = m242956u((Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g()), m242940e(interfaceC53449i1));
            String strM122967a = pairM242956u.m122967a();
            C33471b c33471bM122968b = pairM242956u.m122968b();
            interfaceC3048aMo12172C.mo12197N(1157296644);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(interfaceC53449i1);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new h(interfaceC53449i1);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12221Z();
            Function0 function0 = (Function0) objMo12199O2;
            interfaceC3048aMo12172C.mo12197N(-270372034);
            if (m242940e(interfaceC53449i1)) {
                str2 = strM122967a;
                C2711a4.m10603b(str, C1998d1.m7352o(Modifier.INSTANCE, C77422f.m242884c(), C77422f.m242883b(), C77422f.m242884c(), 0.0f, 8, null), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(Color.INSTANCE.m13133c(), C42774w.m134876f(14), FontWeight.INSTANCE.m31079e(), (C7423y) null, (C7424z) null, AbstractC7402n.INSTANCE.m31124a(), (String) null, 0L, (C33510a) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (C33520k) null, (Shadow) null, (C33519j) null, (C33521l) null, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, (C33515f) null, (C33514e) null, 4194264, (DefaultConstructorMarker) null), interfaceC3048aMo12172C, i15 & 14, 0, 65532);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            } else {
                str2 = strM122967a;
            }
            interfaceC3048aMo12172C.mo12221Z();
            Modifier modifierM8471d = C2258n.m8471d(C2043r1.m7573h(C1998d1.m7352o(Modifier.INSTANCE, C77422f.m242884c(), C77422f.m242883b(), C77422f.m242884c(), 0.0f, 8, null), 0.0f, 1, null), false, null, null, function0, 7, null);
            C2008g.f fVarM7424e = C2008g.f10113a.m7424e();
            InterfaceC3070c.c cVarM12806i = InterfaceC3070c.INSTANCE.m12806i();
            interfaceC3048aMo12172C.mo12197N(693286680);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(fVarM7424e, cVarM12806i, interfaceC3048aMo12172C, 54);
            interfaceC3048aMo12172C.mo12197N(-1323940314);
            InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048aMo12172C.mo12231e(C3448c1.m14926g());
            EnumC42771t enumC42771t = (EnumC42771t) interfaceC3048aMo12172C.mo12231e(C3448c1.m14932m());
            InterfaceC3450c3 interfaceC3450c3 = (InterfaceC3450c3) interfaceC3048aMo12172C.mo12231e(C3448c1.m14939t());
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
            Function3<C53460k2<InterfaceC3377c>, InterfaceC3048a, Integer, Unit> function3M13980c = C3297c0.m13980c(modifierM8471d);
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            interfaceC3048aMo12172C.mo12211U();
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC42755d, companion2.m14359c());
            C53451i3.m167457c(interfaceC3048aM167455a, enumC42771t, companion2.m14360d());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3450c3, companion2.m14364h());
            interfaceC3048aMo12172C.mo12280x();
            function3M13980c.invoke(C53460k2.m167471a(C53460k2.m167472b(interfaceC3048aMo12172C)), interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12197N(2058660585);
            C2038p1 c2038p1 = C2038p1.f10238a;
            String str3 = str2;
            C2711a4.m10602a(C2835x1.f15803a.m11307c(interfaceC3048aMo12172C, C2835x1.f15804b).getButton(), C76975c.m241305b(interfaceC3048aMo12172C, -1714000762, true, new f(str3)), interfaceC3048aMo12172C, 48);
            C2801r1.m11140b(c33471bM122968b, str3, null, 0L, interfaceC3048aMo12172C, 0, 12);
            interfaceC3048a2 = interfaceC3048aMo12172C;
            interfaceC3048a2.mo12221Z();
            interfaceC3048a2.mo12244l();
            interfaceC3048a2.mo12221Z();
            interfaceC3048a2.mo12221Z();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F == null) {
            return;
        }
        interfaceC53450i2Mo12181F.mo12535a(new g(str, i14));
    }

    /* renamed from: e */
    public static final boolean m242940e(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: f */
    public static final void m242941f(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: g */
    public static final void m242942g(ShowkaseBrowserComponent showkaseBrowserComponent, InterfaceC3048a interfaceC3048a, int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1318122244);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1318122244, i14, -1, "com.airbnb.android.showkase.ui.FontScaledComponentCard (ShowkaseComponentDetailScreen.kt:147)");
        }
        InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048aMo12172C.mo12231e(C3448c1.m14926g());
        InterfaceC42755d interfaceC42755dM134755a = C42757f.m134755a(interfaceC42755d.getDensity(), interfaceC42755d.getFontScale() * 2);
        C77419c.m242872b(showkaseBrowserComponent.getComponentName() + " [Font Scaled x 2]", interfaceC3048aMo12172C, 0);
        C53482q.m167586b(new C53504v1[]{C3448c1.m14926g().m167645d(interfaceC42755dM134755a)}, C76975c.m241305b(interfaceC3048aMo12172C, -1591381956, true, new i(showkaseBrowserComponent)), interfaceC3048aMo12172C, 56);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F == null) {
            return;
        }
        interfaceC53450i2Mo12181F.mo12535a(new j(showkaseBrowserComponent, i14));
    }

    /* renamed from: h */
    public static final void m242943h(ShowkaseBrowserComponent showkaseBrowserComponent, InterfaceC3048a interfaceC3048a, int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-362242367);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-362242367, i14, -1, "com.airbnb.android.showkase.ui.RTLComponentCard (ShowkaseComponentDetailScreen.kt:169)");
        }
        C77419c.m242872b(showkaseBrowserComponent.getComponentName() + " [RTL]", interfaceC3048aMo12172C, 0);
        Modifier.Companion companion = Modifier.INSTANCE;
        C2813t.m11183a(C2043r1.m7573h(companion, 0.0f, 1, null), null, 0L, 0L, null, 0.0f, C76975c.m241305b(interfaceC3048aMo12172C, 1680166244, true, new k(m242955t(companion, showkaseBrowserComponent), showkaseBrowserComponent)), interfaceC3048aMo12172C, 1572870, 62);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F == null) {
            return;
        }
        interfaceC53450i2Mo12181F.mo12535a(new l(showkaseBrowserComponent, i14));
    }

    /* renamed from: i */
    public static final void m242944i(@NotNull Map<String, ? extends List<ShowkaseBrowserComponent>> groupedComponentMap, @NotNull InterfaceC53449i1<ShowkaseBrowserScreenMetadata> showkaseBrowserScreenMetadata, @NotNull C33721b0 navController, InterfaceC3048a interfaceC3048a, int i14) {
        Object next;
        Intrinsics.checkNotNullParameter(groupedComponentMap, "groupedComponentMap");
        Intrinsics.checkNotNullParameter(showkaseBrowserScreenMetadata, "showkaseBrowserScreenMetadata");
        Intrinsics.checkNotNullParameter(navController, "navController");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1434288519);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1434288519, i14, -1, "com.airbnb.android.showkase.ui.ShowkaseComponentDetailScreen (ShowkaseComponentDetailScreen.kt:56)");
        }
        List<ShowkaseBrowserComponent> list = groupedComponentMap.get(showkaseBrowserScreenMetadata.getValue().getCurrentGroup());
        if (list == null) {
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
            if (interfaceC53450i2Mo12181F == null) {
                return;
            }
            interfaceC53450i2Mo12181F.mo12535a(new q(groupedComponentMap, showkaseBrowserScreenMetadata, navController, i14));
            return;
        }
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (Intrinsics.m123810e(((ShowkaseBrowserComponent) next).getComponentKey(), showkaseBrowserScreenMetadata.getValue().getCurrentComponentKey())) {
                    break;
                }
            }
        }
        ShowkaseBrowserComponent showkaseBrowserComponent = (ShowkaseBrowserComponent) next;
        if (showkaseBrowserComponent == null) {
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
            if (interfaceC53450i2Mo12181F2 == null) {
                return;
            }
            interfaceC53450i2Mo12181F2.mo12535a(new p(groupedComponentMap, showkaseBrowserScreenMetadata, navController, i14));
            return;
        }
        C2080b.m7739a(C3519q2.m15206a(Modifier.INSTANCE, "ShowkaseComponentDetailList"), null, null, false, null, null, null, false, new m(showkaseBrowserComponent), interfaceC3048aMo12172C, 6, 254);
        C77417a.m242866a(new n(showkaseBrowserScreenMetadata, navController), interfaceC3048aMo12172C, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F3 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F3 == null) {
            return;
        }
        interfaceC53450i2Mo12181F3.mo12535a(new o(groupedComponentMap, showkaseBrowserScreenMetadata, navController, i14));
    }

    /* renamed from: s */
    public static final void m242954s(InterfaceC53449i1<ShowkaseBrowserScreenMetadata> interfaceC53449i1, C33721b0 c33721b0) {
        C75082d.m235362d(interfaceC53449i1, r.f314791d);
        C77424h.m242909w(c33721b0, EnumC75085g.COMPONENT_STYLES);
    }

    @NotNull
    /* renamed from: t */
    public static final Modifier m242955t(@NotNull Modifier modifier, @NotNull ShowkaseBrowserComponent metadata) {
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        return C3093f.m12880c(modifier, null, new s(metadata), 1, null);
    }

    /* renamed from: u */
    public static final Pair<String, C33471b> m242956u(Context context, boolean z14) {
        if (z14) {
            return TuplesKt.m122991a(context.getString(C8594R.string.showkase_browser_hide_documentation), C28665d.m85409a(C26150a.a.f94772a));
        }
        if (z14) {
            throw new NoWhenBranchMatchedException();
        }
        return TuplesKt.m122991a(context.getString(C8594R.string.showkase_browser_show_documentation), C28664c.m85408a(C26150a.a.f94772a));
    }
}
