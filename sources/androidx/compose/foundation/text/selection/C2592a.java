package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.text.EnumC2569k;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3079g;
import androidx.compose.p019ui.draw.C3082j;
import androidx.compose.p019ui.draw.C3083k;
import androidx.compose.p019ui.graphics.C3159c1;
import androidx.compose.p019ui.graphics.C3163d1;
import androidx.compose.p019ui.graphics.C3170f0;
import androidx.compose.p019ui.graphics.C3186j0;
import androidx.compose.p019ui.graphics.C3237w;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.graphics.ColorKt;
import androidx.compose.p019ui.graphics.InterfaceC3155b1;
import androidx.compose.p019ui.graphics.InterfaceC3162d0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.p019ui.platform.InterfaceC3450c3;
import androidx.compose.p019ui.window.AndroidPopup_androidKt;
import androidx.compose.p019ui.window.C3640n;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LayoutFlexElement;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53482q;
import kotlin.C53504v1;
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
import p165d1.C21062h;
import p165d1.C21067m;
import p165d1.C21068n;
import p226f1.C26239a;
import p226f1.InterfaceC26241c;
import p226f1.InterfaceC26242d;
import p226f1.InterfaceC26244f;
import p307i2.EnumC33518i;
import p396l2.C42762k;
import p396l2.EnumC42771t;
import p396l2.InterfaceC42755d;
import p658v0.C76975c;
import p659v1.InterfaceC77038w;

/* compiled from: AndroidSelectionHandles.android.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aD\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0001ø\u0001\u0000¢\u0006\u0004\b\f\u0010\r\u001a-\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0011\u0010\u0012\u001a)\u0010\u0013\u001a\u00020\t*\u00020\t2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u001b\u0010\u0019\u001a\u00020\u0018*\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0016H\u0000¢\u0006\u0004\b\u0019\u0010\u001a\u001a-\u0010\u001f\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u001c2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000eH\u0001¢\u0006\u0004\b\u001f\u0010 \u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006!"}, m122960d2 = {"Landroidx/compose/foundation/text/selection/n;", "offsetProvider", "", "isStartHandle", "Li2/i;", LayoutFlexElement.JSON_PROPERTY_DIRECTION, "handlesCrossed", "Ll2/k;", "minTouchTargetSize", "Landroidx/compose/ui/Modifier;", "modifier", "", "b", "(Landroidx/compose/foundation/text/selection/n;ZLi2/i;ZJLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "Lkotlin/Function0;", "iconVisible", "isLeft", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;ZLandroidx/compose/runtime/a;I)V", "e", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Z)Landroidx/compose/ui/Modifier;", "Landroidx/compose/ui/draw/g;", "", "radius", "Landroidx/compose/ui/graphics/b1;", "d", "(Landroidx/compose/ui/draw/g;F)Landroidx/compose/ui/graphics/b1;", "positionProvider", "Landroidx/compose/ui/c;", "handleReferencePoint", "content", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/text/selection/n;Landroidx/compose/ui/c;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.text.selection.a */
/* loaded from: classes.dex */
public final class C2592a {

    /* compiled from: AndroidSelectionHandles.android.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.text.selection.a$a */
    public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC2618n f13277d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC3070c f13278e;

        /* renamed from: f */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f13279f;

        /* renamed from: g */
        public final /* synthetic */ int f13280g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC2618n interfaceC2618n, InterfaceC3070c interfaceC3070c, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, int i14) {
            super(2);
            this.f13277d = interfaceC2618n;
            this.f13278e = interfaceC3070c;
            this.f13279f = function2;
            this.f13280g = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C2592a.m9921a(this.f13277d, this.f13278e, this.f13279f, interfaceC3048a, C53512x1.m167679a(this.f13280g | 1));
        }
    }

    /* compiled from: AndroidSelectionHandles.android.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.selection.a$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC3450c3 f13281d;

        /* renamed from: e */
        public final /* synthetic */ long f13282e;

        /* renamed from: f */
        public final /* synthetic */ boolean f13283f;

        /* renamed from: g */
        public final /* synthetic */ Modifier f13284g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC2618n f13285h;

        /* compiled from: AndroidSelectionHandles.android.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
        @SourceDebugExtension
        /* renamed from: androidx.compose.foundation.text.selection.a$b$a */
        public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ long f13286d;

            /* renamed from: e */
            public final /* synthetic */ boolean f13287e;

            /* renamed from: f */
            public final /* synthetic */ Modifier f13288f;

            /* renamed from: g */
            public final /* synthetic */ InterfaceC2618n f13289g;

            /* compiled from: AndroidSelectionHandles.android.kt */
            @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
            /* renamed from: androidx.compose.foundation.text.selection.a$b$a$a, reason: collision with other inner class name */
            public static final class C89140a extends Lambda implements Function0<Boolean> {

                /* renamed from: d */
                public final /* synthetic */ InterfaceC2618n f13290d;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C89140a(InterfaceC2618n interfaceC2618n) {
                    super(0);
                    this.f13290d = interfaceC2618n;
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final Boolean invoke() {
                    return Boolean.valueOf(C21062h.m61911c(this.f13290d.mo8796a()));
                }
            }

            /* compiled from: AndroidSelectionHandles.android.kt */
            @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
            /* renamed from: androidx.compose.foundation.text.selection.a$b$a$b, reason: collision with other inner class name */
            public static final class C89141b extends Lambda implements Function0<Boolean> {

                /* renamed from: d */
                public final /* synthetic */ InterfaceC2618n f13291d;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C89141b(InterfaceC2618n interfaceC2618n) {
                    super(0);
                    this.f13291d = interfaceC2618n;
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final Boolean invoke() {
                    return Boolean.valueOf(C21062h.m61911c(this.f13291d.mo8796a()));
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(long j14, boolean z14, Modifier modifier, InterfaceC2618n interfaceC2618n) {
                super(2);
                this.f13286d = j14;
                this.f13287e = z14;
                this.f13288f = modifier;
                this.f13289g = interfaceC2618n;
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
                    C3049b.m12472S(-1426434671, i14, -1, "androidx.compose.foundation.text.selection.SelectionHandle.<anonymous>.<anonymous> (AndroidSelectionHandles.android.kt:83)");
                }
                if (this.f13286d != 9205357640488583168L) {
                    interfaceC3048a.mo12271u(-837727128);
                    C2008g.e eVarM7439c = this.f13287e ? C2008g.a.f10122a.m7439c() : C2008g.a.f10122a.m7438b();
                    Modifier modifierM7583r = C2043r1.m7583r(this.f13288f, C42762k.m134793j(this.f13286d), C42762k.m134792i(this.f13286d), 0.0f, 0.0f, 12, null);
                    InterfaceC2618n interfaceC2618n = this.f13289g;
                    boolean z14 = this.f13287e;
                    InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(eVarM7439c, InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048a, 0);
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
                    C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion.m14361e());
                    C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
                    Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
                    if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                        interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                        interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                    }
                    C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
                    C2038p1 c2038p1 = C2038p1.f10238a;
                    Modifier.Companion companion2 = Modifier.INSTANCE;
                    boolean zMo12203Q = interfaceC3048a.mo12203Q(interfaceC2618n);
                    Object objMo12199O = interfaceC3048a.mo12199O();
                    if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new C89140a(interfaceC2618n);
                        interfaceC3048a.mo12187I(objMo12199O);
                    }
                    C2592a.m9923c(companion2, (Function0) objMo12199O, z14, interfaceC3048a, 6);
                    interfaceC3048a.mo12244l();
                    interfaceC3048a.mo12262r();
                } else {
                    interfaceC3048a.mo12271u(-836867312);
                    Modifier modifier = this.f13288f;
                    boolean zMo12203Q2 = interfaceC3048a.mo12203Q(this.f13289g);
                    InterfaceC2618n interfaceC2618n2 = this.f13289g;
                    Object objMo12199O2 = interfaceC3048a.mo12199O();
                    if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O2 = new C89141b(interfaceC2618n2);
                        interfaceC3048a.mo12187I(objMo12199O2);
                    }
                    C2592a.m9923c(modifier, (Function0) objMo12199O2, this.f13287e, interfaceC3048a, 0);
                    interfaceC3048a.mo12262r();
                }
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC3450c3 interfaceC3450c3, long j14, boolean z14, Modifier modifier, InterfaceC2618n interfaceC2618n) {
            super(2);
            this.f13281d = interfaceC3450c3;
            this.f13282e = j14;
            this.f13283f = z14;
            this.f13284g = modifier;
            this.f13285h = interfaceC2618n;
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
                C3049b.m12472S(280174801, i14, -1, "androidx.compose.foundation.text.selection.SelectionHandle.<anonymous> (AndroidSelectionHandles.android.kt:82)");
            }
            C53482q.m167585a(C3448c1.m14939t().m167645d(this.f13281d), C76975c.m241308e(-1426434671, true, new a(this.f13282e, this.f13283f, this.f13284g, this.f13285h), interfaceC3048a, 54), interfaceC3048a, C53504v1.f214261i | 48);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: AndroidSelectionHandles.android.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.text.selection.a$c */
    public static final class c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC2618n f13292d;

        /* renamed from: e */
        public final /* synthetic */ boolean f13293e;

        /* renamed from: f */
        public final /* synthetic */ EnumC33518i f13294f;

        /* renamed from: g */
        public final /* synthetic */ boolean f13295g;

        /* renamed from: h */
        public final /* synthetic */ long f13296h;

        /* renamed from: i */
        public final /* synthetic */ Modifier f13297i;

        /* renamed from: j */
        public final /* synthetic */ int f13298j;

        /* renamed from: k */
        public final /* synthetic */ int f13299k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(InterfaceC2618n interfaceC2618n, boolean z14, EnumC33518i enumC33518i, boolean z15, long j14, Modifier modifier, int i14, int i15) {
            super(2);
            this.f13292d = interfaceC2618n;
            this.f13293e = z14;
            this.f13294f = enumC33518i;
            this.f13295g = z15;
            this.f13296h = j14;
            this.f13297i = modifier;
            this.f13298j = i14;
            this.f13299k = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C2592a.m9922b(this.f13292d, this.f13293e, this.f13294f, this.f13295g, this.f13296h, this.f13297i, interfaceC3048a, C53512x1.m167679a(this.f13298j | 1), this.f13299k);
        }
    }

    /* compiled from: AndroidSelectionHandles.android.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.selection.a$d */
    public static final class d extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC2618n f13300d;

        /* renamed from: e */
        public final /* synthetic */ boolean f13301e;

        /* renamed from: f */
        public final /* synthetic */ boolean f13302f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(InterfaceC2618n interfaceC2618n, boolean z14, boolean z15) {
            super(1);
            this.f13300d = interfaceC2618n;
            this.f13301e = z14;
            this.f13302f = z15;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w interfaceC77038w) {
            long jMo8796a = this.f13300d.mo8796a();
            interfaceC77038w.mo241479b(C2597c0.m9984d(), new SelectionHandleInfo(this.f13301e ? EnumC2569k.SelectionStart : EnumC2569k.SelectionEnd, jMo8796a, this.f13302f ? EnumC2593a0.Left : EnumC2593a0.Right, C21062h.m61911c(jMo8796a), null));
        }
    }

    /* compiled from: AndroidSelectionHandles.android.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.text.selection.a$e */
    public static final class e extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f13303d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Boolean> f13304e;

        /* renamed from: f */
        public final /* synthetic */ boolean f13305f;

        /* renamed from: g */
        public final /* synthetic */ int f13306g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Modifier modifier, Function0<Boolean> function0, boolean z14, int i14) {
            super(2);
            this.f13303d = modifier;
            this.f13304e = function0;
            this.f13305f = z14;
            this.f13306g = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C2592a.m9923c(this.f13303d, this.f13304e, this.f13305f, interfaceC3048a, C53512x1.m167679a(this.f13306g | 1));
        }
    }

    /* compiled from: AndroidSelectionHandles.android.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)Landroidx/compose/ui/Modifier;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.text.selection.a$f */
    public static final class f extends Lambda implements Function3<Modifier, InterfaceC3048a, Integer, Modifier> {

        /* renamed from: d */
        public final /* synthetic */ Function0<Boolean> f13307d;

        /* renamed from: e */
        public final /* synthetic */ boolean f13308e;

        /* compiled from: AndroidSelectionHandles.android.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/draw/g;", "Landroidx/compose/ui/draw/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/draw/g;)Landroidx/compose/ui/draw/k;"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.foundation.text.selection.a$f$a */
        public static final class a extends Lambda implements Function1<C3079g, C3083k> {

            /* renamed from: d */
            public final /* synthetic */ long f13309d;

            /* renamed from: e */
            public final /* synthetic */ Function0<Boolean> f13310e;

            /* renamed from: f */
            public final /* synthetic */ boolean f13311f;

            /* compiled from: AndroidSelectionHandles.android.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lf1/c;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lf1/c;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
            @SourceDebugExtension
            /* renamed from: androidx.compose.foundation.text.selection.a$f$a$a, reason: collision with other inner class name */
            public static final class C89142a extends Lambda implements Function1<InterfaceC26241c, Unit> {

                /* renamed from: d */
                public final /* synthetic */ Function0<Boolean> f13312d;

                /* renamed from: e */
                public final /* synthetic */ boolean f13313e;

                /* renamed from: f */
                public final /* synthetic */ InterfaceC3155b1 f13314f;

                /* renamed from: g */
                public final /* synthetic */ C3186j0 f13315g;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C89142a(Function0<Boolean> function0, boolean z14, InterfaceC3155b1 interfaceC3155b1, C3186j0 c3186j0) {
                    super(1);
                    this.f13312d = function0;
                    this.f13313e = z14;
                    this.f13314f = interfaceC3155b1;
                    this.f13315g = c3186j0;
                }

                /* renamed from: a */
                public final void m9928a(@NotNull InterfaceC26241c interfaceC26241c) {
                    interfaceC26241c.mo77875z0();
                    if (this.f13312d.invoke().booleanValue()) {
                        if (!this.f13313e) {
                            InterfaceC26244f.m77877E0(interfaceC26241c, this.f13314f, 0L, 0.0f, null, this.f13315g, 0, 46, null);
                            return;
                        }
                        InterfaceC3155b1 interfaceC3155b1 = this.f13314f;
                        C3186j0 c3186j0 = this.f13315g;
                        long jMo77895v0 = interfaceC26241c.mo77895v0();
                        InterfaceC26242d drawContext = interfaceC26241c.getDrawContext();
                        long jMo77859d = drawContext.mo77859d();
                        drawContext.mo77857b().mo13211v();
                        try {
                            drawContext.getTransform().mo77871e(-1.0f, 1.0f, jMo77895v0);
                            InterfaceC26244f.m77877E0(interfaceC26241c, interfaceC3155b1, 0L, 0.0f, null, c3186j0, 0, 46, null);
                        } finally {
                            drawContext.mo77857b().mo13207n();
                            drawContext.mo77860e(jMo77859d);
                        }
                    }
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC26241c interfaceC26241c) {
                    m9928a(interfaceC26241c);
                    return Unit.f159932a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(long j14, Function0<Boolean> function0, boolean z14) {
                super(1);
                this.f13309d = j14;
                this.f13310e = function0;
                this.f13311f = z14;
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final C3083k invoke(@NotNull C3079g c3079g) {
                return c3079g.m12841r(new C89142a(this.f13310e, this.f13311f, C2592a.m9924d(c3079g, C21067m.m61968i(c3079g.m12840d()) / 2.0f), C3186j0.Companion.m13415c(C3186j0.INSTANCE, this.f13309d, 0, 2, null)));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Function0<Boolean> function0, boolean z14) {
            super(3);
            this.f13307d = function0;
            this.f13308e = z14;
        }

        @NotNull
        /* renamed from: a */
        public final Modifier m9926a(@NotNull Modifier modifier, InterfaceC3048a interfaceC3048a, int i14) {
            interfaceC3048a.mo12271u(-196777734);
            if (C3049b.m12463J()) {
                C3049b.m12472S(-196777734, i14, -1, "androidx.compose.foundation.text.selection.drawSelectionHandle.<anonymous> (AndroidSelectionHandles.android.kt:134)");
            }
            long selectionHandleColor = ((SelectionColors) interfaceC3048a.mo12231e(C2633u0.m10327b())).getSelectionHandleColor();
            boolean zMo12286z = interfaceC3048a.mo12286z(selectionHandleColor) | interfaceC3048a.mo12268t(this.f13307d) | interfaceC3048a.mo12274v(this.f13308e);
            Function0<Boolean> function0 = this.f13307d;
            boolean z14 = this.f13308e;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12286z || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new a(selectionHandleColor, function0, z14);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            Modifier modifierM12848c = C3082j.m12848c(modifier, (Function1) objMo12199O);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return modifierM12848c;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier, InterfaceC3048a interfaceC3048a, Integer num) {
            return m9926a(modifier, interfaceC3048a, num.intValue());
        }
    }

    /* renamed from: a */
    public static final void m9921a(@NotNull InterfaceC2618n interfaceC2618n, @NotNull InterfaceC3070c interfaceC3070c, @NotNull Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(476043083);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(interfaceC2618n) : interfaceC3048aMo12172C.mo12203Q(interfaceC2618n) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(interfaceC3070c) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function2) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(476043083, i15, -1, "androidx.compose.foundation.text.selection.HandlePopup (AndroidSelectionHandles.android.kt:247)");
            }
            boolean z14 = false;
            boolean z15 = (i15 & 112) == 32;
            if ((i15 & 14) == 4 || ((i15 & 8) != 0 && interfaceC3048aMo12172C.mo12268t(interfaceC2618n))) {
                z14 = true;
            }
            boolean z16 = z15 | z14;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z16 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new C2608i(interfaceC3070c, interfaceC2618n);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            AndroidPopup_androidKt.m15491a((C2608i) objMo12199O, null, new C3640n(false, false, false, null, true, false, 15, null), function2, interfaceC3048aMo12172C, ((i15 << 3) & 7168) | 384, 2);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new a(interfaceC2618n, interfaceC3070c, function2, i14));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x011f  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m9922b(@org.jetbrains.annotations.NotNull androidx.compose.foundation.text.selection.InterfaceC2618n r19, boolean r20, @org.jetbrains.annotations.NotNull p307i2.EnumC33518i r21, boolean r22, long r23, @org.jetbrains.annotations.NotNull androidx.compose.p019ui.Modifier r25, androidx.compose.runtime.InterfaceC3048a r26, int r27, int r28) {
        /*
            Method dump skipped, instructions count: 406
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.selection.C2592a.m9922b(androidx.compose.foundation.text.selection.n, boolean, i2.i, boolean, long, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: c */
    public static final void m9923c(@NotNull Modifier modifier, @NotNull Function0<Boolean> function0, boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2111672474);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(2111672474, i15, -1, "androidx.compose.foundation.text.selection.SelectionHandleIcon (AndroidSelectionHandles.android.kt:122)");
            }
            C2049t1.m7612a(m9925e(C2043r1.m7589x(modifier, C2597c0.m9983c(), C2597c0.m9982b()), function0, z14), interfaceC3048aMo12172C, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new e(modifier, function0, z14, i14));
        }
    }

    @NotNull
    /* renamed from: d */
    public static final InterfaceC3155b1 m9924d(@NotNull C3079g c3079g, float f14) {
        int iCeil = ((int) Math.ceil(f14)) * 2;
        C2606h c2606h = C2606h.f13385a;
        InterfaceC3155b1 interfaceC3155b1M10041c = c2606h.m10041c();
        InterfaceC3162d0 interfaceC3162d0M10039a = c2606h.m10039a();
        C26239a c26239aM10040b = c2606h.m10040b();
        if (interfaceC3155b1M10041c == null || interfaceC3162d0M10039a == null || iCeil > interfaceC3155b1M10041c.getWidth() || iCeil > interfaceC3155b1M10041c.getHeight()) {
            interfaceC3155b1M10041c = C3163d1.m13266b(iCeil, iCeil, C3159c1.INSTANCE.m13247a(), false, null, 24, null);
            c2606h.m10044f(interfaceC3155b1M10041c);
            interfaceC3162d0M10039a = C3170f0.m13279a(interfaceC3155b1M10041c);
            c2606h.m10042d(interfaceC3162d0M10039a);
        }
        InterfaceC3155b1 interfaceC3155b1 = interfaceC3155b1M10041c;
        InterfaceC3162d0 interfaceC3162d0 = interfaceC3162d0M10039a;
        if (c26239aM10040b == null) {
            c26239aM10040b = new C26239a();
            c2606h.m10043e(c26239aM10040b);
        }
        C26239a c26239a = c26239aM10040b;
        EnumC42771t layoutDirection = c3079g.getLayoutDirection();
        long jM61976a = C21068n.m61976a(interfaceC3155b1.getWidth(), interfaceC3155b1.getHeight());
        C26239a.DrawParams drawParams = c26239a.getDrawParams();
        InterfaceC42755d density = drawParams.getDensity();
        EnumC42771t layoutDirection2 = drawParams.getLayoutDirection();
        InterfaceC3162d0 canvas = drawParams.getCanvas();
        long size = drawParams.getSize();
        C26239a.DrawParams drawParams2 = c26239a.getDrawParams();
        drawParams2.m77853j(c3079g);
        drawParams2.m77854k(layoutDirection);
        drawParams2.m77852i(interfaceC3162d0);
        drawParams2.m77855l(jM61976a);
        interfaceC3162d0.mo13211v();
        InterfaceC26244f.m77888i1(c26239a, Color.INSTANCE.m13131a(), 0L, c26239a.mo77893d(), 0.0f, null, null, C3237w.INSTANCE.m13726a(), 58, null);
        InterfaceC26244f.m77888i1(c26239a, ColorKt.Color(4278190080L), C21061g.INSTANCE.m61908c(), C21068n.m61976a(f14, f14), 0.0f, null, null, 0, Constants.SWIPE_MIN_DISTANCE, null);
        InterfaceC26244f.m77887a1(c26239a, ColorKt.Color(4278190080L), f14, C21062h.m61909a(f14, f14), 0.0f, null, null, 0, Constants.SWIPE_MIN_DISTANCE, null);
        interfaceC3162d0.mo13207n();
        C26239a.DrawParams drawParams3 = c26239a.getDrawParams();
        drawParams3.m77853j(density);
        drawParams3.m77854k(layoutDirection2);
        drawParams3.m77852i(canvas);
        drawParams3.m77855l(size);
        return interfaceC3155b1;
    }

    @NotNull
    /* renamed from: e */
    public static final Modifier m9925e(@NotNull Modifier modifier, @NotNull Function0<Boolean> function0, boolean z14) {
        return C3093f.m12880c(modifier, null, new f(function0, z14), 1, null);
    }
}
