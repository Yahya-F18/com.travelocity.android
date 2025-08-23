package l13;

import android.content.res.Resources;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.C3297c0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import c23.C7437d;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.universal_login.p068ui.C9492R;
import f23.InterfaceC26302c;
import java.util.Iterator;
import java.util.List;
import kotlin.C45950b;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53460k2;
import kotlin.C53512x1;
import kotlin.C90421h;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import o03.Section;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p607t1.C71327f;
import v13.AbstractC77121m;
import x03.EnumC81297g2;

/* compiled from: ListSectionBlock.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a+\u0010\u0007\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a=\u0010\u0010\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\t2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\tH\u0003¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"", "Lo03/t8$a;", "Lf23/c;", "viewModel", "Lo03/t8$b;", "layoutSpace", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/util/List;Lf23/c;Lo03/t8$b;Landroidx/compose/runtime/a;I)V", "Lkotlin/Function0;", "onButtonRetryClick", "", "isRetry", "Lc23/d;", "navigationViewModel", "onCloseToolbarClick", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkotlin/jvm/functions/Function0;ZLc23/d;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "ui_release"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: l13.e */
/* loaded from: classes3.dex */
public final class C42746e {

    /* compiled from: ListSectionBlock.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: l13.e$a */
    public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function0<Unit> f170391d;

        /* renamed from: e */
        public final /* synthetic */ boolean f170392e;

        /* renamed from: f */
        public final /* synthetic */ C7437d f170393f;

        /* renamed from: g */
        public final /* synthetic */ Function0<Unit> f170394g;

        /* renamed from: h */
        public final /* synthetic */ int f170395h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Function0<Unit> function0, boolean z14, C7437d c7437d, Function0<Unit> function02, int i14) {
            super(2);
            this.f170391d = function0;
            this.f170392e = z14;
            this.f170393f = c7437d;
            this.f170394g = function02;
            this.f170395h = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            C42746e.m134698a(this.f170391d, this.f170392e, this.f170393f, this.f170394g, interfaceC3048a, C53512x1.m167679a(this.f170395h | 1));
        }
    }

    /* compiled from: ListSectionBlock.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: l13.e$b */
    public static final class b extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC26302c f170396d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC26302c interfaceC26302c) {
            super(0);
            this.f170396d = interfaceC26302c;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f170396d.mo78080k1();
        }
    }

    /* compiled from: ListSectionBlock.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: l13.e$c */
    public static final class c extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC26302c f170397d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(InterfaceC26302c interfaceC26302c) {
            super(0);
            this.f170397d = interfaceC26302c;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f170397d.mo78187j0(AbstractC77121m.a.f313229a);
        }
    }

    /* compiled from: ListSectionBlock.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: l13.e$d */
    public static final class d extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC26302c f170398d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(InterfaceC26302c interfaceC26302c) {
            super(0);
            this.f170398d = interfaceC26302c;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f170398d.mo78187j0(AbstractC77121m.a.f313229a);
        }
    }

    /* compiled from: ListSectionBlock.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: l13.e$e */
    public static final class e extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC26302c f170399d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(InterfaceC26302c interfaceC26302c) {
            super(0);
            this.f170399d = interfaceC26302c;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f170399d.mo78187j0(AbstractC77121m.a.f313229a);
        }
    }

    /* compiled from: ListSectionBlock.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: l13.e$f */
    public static final class f extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<Section.Block> f170400d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC26302c f170401e;

        /* renamed from: f */
        public final /* synthetic */ Section.LayoutSpace f170402f;

        /* renamed from: g */
        public final /* synthetic */ int f170403g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(List<Section.Block> list, InterfaceC26302c interfaceC26302c, Section.LayoutSpace layoutSpace, int i14) {
            super(2);
            this.f170400d = list;
            this.f170401e = interfaceC26302c;
            this.f170402f = layoutSpace;
            this.f170403g = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            C42746e.m134700c(this.f170400d, this.f170401e, this.f170402f, interfaceC3048a, C53512x1.m167679a(this.f170403g | 1));
        }
    }

    /* renamed from: a */
    public static final void m134698a(Function0<Unit> function0, boolean z14, C7437d c7437d, Function0<Unit> function02, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(653917644);
        if (C3049b.m12463J()) {
            C3049b.m12472S(653917644, i14, -1, "com.eg.universal_login.ui.common.component.composition.ShowErrorPage (ListSectionBlock.kt:83)");
        }
        C90421h.m144728a(function0, z14, c7437d, function02, interfaceC3048aMo12172C, (i14 & 14) | 512 | (i14 & 112) | (i14 & 7168), 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new a(function0, z14, c7437d, function02, i14));
        }
    }

    /* renamed from: c */
    public static final void m134700c(@NotNull List<Section.Block> list, @NotNull InterfaceC26302c viewModel, Section.LayoutSpace layoutSpace, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1970868828);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1970868828, i14, -1, "com.eg.universal_login.ui.common.component.composition.toView (ListSectionBlock.kt:24)");
        }
        ScrollState scrollStateM6664c = ScrollKt.m6664c(0, interfaceC3048aMo12172C, 0, 1);
        if (list.isEmpty()) {
            interfaceC3048aMo12172C.mo12197N(649935803);
            m134698a(new b(viewModel), true, viewModel.getNavigationViewModel(), new c(viewModel), interfaceC3048aMo12172C, 560);
            interfaceC3048aMo12172C.mo12221Z();
        } else if (viewModel.getPageState().m241893e().getValue().booleanValue()) {
            interfaceC3048aMo12172C.mo12197N(649936206);
            m134698a(new d(viewModel), false, viewModel.getNavigationViewModel(), new e(viewModel), interfaceC3048aMo12172C, 560);
            interfaceC3048aMo12172C.mo12221Z();
        } else {
            interfaceC3048aMo12172C.mo12197N(649936634);
            Modifier.Companion companion = Modifier.INSTANCE;
            EnumC81297g2 maxWidth = layoutSpace != null ? layoutSpace.getMaxWidth() : null;
            interfaceC3048aMo12172C.mo12197N(649936750);
            C42759h c42759hM134760k = maxWidth == null ? null : C42759h.m134760k(C45950b.m144706b(maxWidth, interfaceC3048aMo12172C, 0));
            interfaceC3048aMo12172C.mo12221Z();
            Modifier modifierM6667f = ScrollKt.m6667f(C2043r1.m7571f(C2043r1.m7559C(companion, 0.0f, c42759hM134760k != null ? c42759hM134760k.m134769v() : C42759h.INSTANCE.m134772c(), 1, null), 0.0f, 1, null), scrollStateM6664c, false, null, false, 14, null);
            EnumC81297g2 leftSpace = layoutSpace != null ? layoutSpace.getLeftSpace() : null;
            interfaceC3048aMo12172C.mo12197N(649936946);
            C42759h c42759hM134760k2 = leftSpace == null ? null : C42759h.m134760k(C45950b.m144706b(leftSpace, interfaceC3048aMo12172C, 0));
            interfaceC3048aMo12172C.mo12221Z();
            interfaceC3048aMo12172C.mo12197N(649936922);
            float fM223050a = c42759hM134760k2 == null ? C71327f.m223050a(C9492R.dimen.spacing__6x, interfaceC3048aMo12172C, 0) : c42759hM134760k2.m134769v();
            interfaceC3048aMo12172C.mo12221Z();
            EnumC81297g2 rightSpace = layoutSpace != null ? layoutSpace.getRightSpace() : null;
            interfaceC3048aMo12172C.mo12197N(649937084);
            C42759h c42759hM134760k3 = rightSpace == null ? null : C42759h.m134760k(C45950b.m144706b(rightSpace, interfaceC3048aMo12172C, 0));
            interfaceC3048aMo12172C.mo12221Z();
            interfaceC3048aMo12172C.mo12197N(649937059);
            float fM223050a2 = c42759hM134760k3 == null ? C71327f.m223050a(C9492R.dimen.spacing__6x, interfaceC3048aMo12172C, 0) : c42759hM134760k3.m134769v();
            interfaceC3048aMo12172C.mo12221Z();
            EnumC81297g2 bottomSpace = layoutSpace != null ? layoutSpace.getBottomSpace() : null;
            interfaceC3048aMo12172C.mo12197N(649937226);
            C42759h c42759hM134760k4 = bottomSpace != null ? C42759h.m134760k(C45950b.m144706b(bottomSpace, interfaceC3048aMo12172C, 0)) : null;
            interfaceC3048aMo12172C.mo12221Z();
            interfaceC3048aMo12172C.mo12197N(649937200);
            float fM223050a3 = c42759hM134760k4 == null ? C71327f.m223050a(C9492R.dimen.spacing__6x, interfaceC3048aMo12172C, 0) : c42759hM134760k4.m134769v();
            interfaceC3048aMo12172C.mo12221Z();
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7352o(modifierM6667f, fM223050a, 0.0f, fM223050a2, fM223050a3, 2, null), "SUCCESS_PAGE_LOADING");
            interfaceC3048aMo12172C.mo12197N(-483455358);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12197N(-1323940314);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
            Function3<C53460k2<InterfaceC3377c>, InterfaceC3048a, Integer, Unit> function3M13981d = C3297c0.m13981d(modifierM15206a);
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            function3M13981d.invoke(C53460k2.m167471a(C53460k2.m167472b(interfaceC3048aMo12172C)), interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12197N(2058660585);
            C2044s c2044s = C2044s.f10280a;
            interfaceC3048aMo12172C.mo12197N(649937433);
            Iterator<Section.Block> it = list.iterator();
            while (it.hasNext()) {
                C42751j.m134714c(it.next(), viewModel, interfaceC3048aMo12172C, (i14 & 112) | 8);
            }
            interfaceC3048aMo12172C.mo12221Z();
            interfaceC3048aMo12172C.mo12221Z();
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12221Z();
            interfaceC3048aMo12172C.mo12221Z();
            interfaceC3048aMo12172C.mo12221Z();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new f(list, viewModel, layoutSpace, i14));
        }
    }
}
