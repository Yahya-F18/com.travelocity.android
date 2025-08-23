package kotlin;

import androidx.compose.animation.AbstractC1840u;
import androidx.compose.animation.AbstractC1844w;
import androidx.compose.animation.C1811f;
import androidx.compose.animation.C1836s;
import androidx.compose.animation.InterfaceC1813g;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18420d1;
import com.expediagroup.egds.tokens.C18518c;
import gb3.C29279h;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C76914j;
import kotlin.C76969y1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import nd3.AbstractC54976y;
import nd3.EGDSToolBarActionElement;
import nd3.EnumC54971t;
import nd3.EnumC54973v;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p658v0.C76975c;
import qd3.AbstractC62272a;
import qs1.AbstractC62997f;
import qs1.SupplierViewDetailsModel;
import va3.EnumC77521d;

/* compiled from: ConversationCollapsibleTopBar.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u001aE\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0001¢\u0006\u0004\b\n\u0010\u000b\u001aC\u0010\f\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0003¢\u0006\u0004\b\f\u0010\r\u001aC\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0003¢\u0006\u0004\b\u0010\u0010\u0011\u001a-\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u000e2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0003¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u000f\u0010\u0016\u001a\u00020\u0015H\u0003¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u000f\u0010\u0019\u001a\u00020\u0018H\u0003¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u000f\u0010\u001b\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u000f\u0010\u001d\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lqs1/f$b;", "model", "Landroidx/compose/foundation/lazy/LazyListState;", "listState", "Lkotlin/Function0;", "", "onViewDetailsButtonClick", "onBackClick", "h", "(Landroidx/compose/ui/Modifier;Lqs1/f$b;Landroidx/compose/foundation/lazy/LazyListState;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "j", "(Landroidx/compose/ui/Modifier;Lqs1/f$b;Landroidx/compose/foundation/lazy/LazyListState;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "", "isCollapsed", "n", "(Landroidx/compose/ui/Modifier;Lqs1/f$b;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "isExpanded", "l", "(Lqs1/f$b;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Landroidx/compose/animation/w;", "u", "(Landroidx/compose/runtime/a;I)Landroidx/compose/animation/w;", "Landroidx/compose/animation/u;", "q", "(Landroidx/compose/runtime/a;I)Landroidx/compose/animation/u;", "t", "()Landroidx/compose/animation/w;", "s", "()Landroidx/compose/animation/u;", "communication-center_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: hs1.h */
/* loaded from: classes18.dex */
public final class C32915h {

    /* compiled from: ConversationCollapsibleTopBar.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: hs1.h$a */
    public static final class a implements Function3<InterfaceC1813g, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC62997f.b f124040d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC62997f.b f124041e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f124042f;

        /* compiled from: ConversationCollapsibleTopBar.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: hs1.h$a$a, reason: collision with other inner class name */
        public static final class C89767a implements Function3<C42759h, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ AbstractC62997f.b f124043d;

            public C89767a(AbstractC62997f.b bVar) {
                this.f124043d = bVar;
            }

            /* renamed from: a */
            public final void m97667a(float f14, InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(1886568642, i14, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.conversation.Heading.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ConversationCollapsibleTopBar.kt:153)");
                }
                C32935y.m97728b(this.f124043d.getBadge(), null, interfaceC3048a, 0, 2);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(C42759h c42759h, InterfaceC3048a interfaceC3048a, Integer num) {
                m97667a(c42759h.m134769v(), interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        public a(AbstractC62997f.b bVar, AbstractC62997f.b bVar2, Function0<Unit> function0) {
            this.f124040d = bVar;
            this.f124041e = bVar2;
            this.f124042f = function0;
        }

        /* renamed from: a */
        public final void m97666a(InterfaceC1813g AnimatedVisibility, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2065299354, i14, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.conversation.Heading.<anonymous>.<anonymous> (ConversationCollapsibleTopBar.kt:139)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7352o(C1998d1.m7350m(companion, c18518c.m48144E5(interfaceC3048a, i15), 0.0f, 2, null), 0.0f, 0.0f, 0.0f, c18518c.m48128C5(interfaceC3048a, i15), 7, null), "ConversationCollapsibleViewHeading");
            AbstractC62997f.b bVar = this.f124040d;
            AbstractC62997f.b bVar2 = this.f124041e;
            Function0<Unit> function0 = this.f124042f;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM15206a);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            String title = bVar.getTitle();
            String subTitle = bVar.getSubTitle();
            SupplierViewDetailsModel viewDetailsButton = bVar2.getViewDetailsButton();
            C18420d1.m45847c(title, EnumC77521d.f316084f, null, subTitle, new AbstractC62272a.a(null, viewDetailsButton != null ? viewDetailsButton.getText() : null, null, null, false, false, false, null, function0, 253, null), null, c18518c.m48240Q5(interfaceC3048a, i15), C76975c.m241308e(1886568642, true, new C89767a(bVar2), interfaceC3048a, 54), interfaceC3048a, (AbstractC62272a.a.f247932k << 12) | 12582960, 36);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1813g interfaceC1813g, InterfaceC3048a interfaceC3048a, Integer num) {
            m97666a(interfaceC1813g, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: h */
    public static final void m97651h(Modifier modifier, @NotNull final AbstractC62997f.b model, @NotNull final LazyListState listState, @NotNull final Function0<Unit> onViewDetailsButtonClick, @NotNull final Function0<Unit> onBackClick, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        final Modifier modifier2;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(listState, "listState");
        Intrinsics.checkNotNullParameter(onViewDetailsButtonClick, "onViewDetailsButtonClick");
        Intrinsics.checkNotNullParameter(onBackClick, "onBackClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1431447263);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(model) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(listState) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onViewDetailsButtonClick) ? 2048 : 1024;
        }
        if ((i15 & 16) != 0) {
            i16 |= 24576;
        } else if ((i14 & 24576) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onBackClick) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i16 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier2 = modifier;
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1431447263, i16, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.conversation.ConversationCollapsibleTopBar (ConversationCollapsibleTopBar.kt:50)");
            }
            Modifier modifier3 = modifier;
            m97653j(modifier3, model, listState, onViewDetailsButtonClick, onBackClick, interfaceC3048aMo12172C, i16 & 65534);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier2 = modifier3;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hs1.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C32915h.m97652i(modifier2, model, listState, onViewDetailsButtonClick, onBackClick, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: i */
    public static final Unit m97652i(Modifier modifier, AbstractC62997f.b bVar, LazyListState lazyListState, Function0 function0, Function0 function02, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m97651h(modifier, bVar, lazyListState, function0, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final void m97653j(final Modifier modifier, final AbstractC62997f.b bVar, final LazyListState lazyListState, final Function0<Unit> function0, final Function0<Unit> function02, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Function0<Unit> function03;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-854598476);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(bVar) ? 32 : 16;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            function03 = function02;
            i15 |= interfaceC3048aMo12172C.mo12203Q(function03) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        } else {
            function03 = function02;
        }
        int i16 = i15;
        if ((i16 & 9235) == 9234 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-854598476, i16, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.conversation.ConversationCollapsibleTopBarContent (ConversationCollapsibleTopBar.kt:68)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            m97657n(modifier, bVar, true, function0, function03, interfaceC3048aMo12172C, i16 & 64638);
            int i17 = i16 >> 3;
            m97655l(bVar, false, function0, interfaceC3048aMo12172C, (i17 & 896) | (i17 & 14) | 48);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hs1.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C32915h.m97654k(modifier, bVar, lazyListState, function0, function02, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: k */
    public static final Unit m97654k(Modifier modifier, AbstractC62997f.b bVar, LazyListState lazyListState, Function0 function0, Function0 function02, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m97653j(modifier, bVar, lazyListState, function0, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final void m97655l(final AbstractC62997f.b bVar, boolean z14, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final boolean z15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1788564172);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(bVar) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            z15 = z14;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1788564172, i15, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.conversation.Heading (ConversationCollapsibleTopBar.kt:132)");
            }
            z15 = z14;
            C1811f.m6367g(z15, null, m97660q(interfaceC3048aMo12172C, 0).m6605c(m97662s()), m97664u(interfaceC3048aMo12172C, 0).m6615c(m97663t()), null, C76975c.m241308e(-2065299354, true, new a(bVar, bVar, function0), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, ((i15 >> 3) & 14) | 196608, 18);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hs1.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C32915h.m97656m(bVar, z15, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: m */
    public static final Unit m97656m(AbstractC62997f.b bVar, boolean z14, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m97655l(bVar, z14, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final void m97657n(final Modifier modifier, AbstractC62997f.b bVar, final boolean z14, final Function0<Unit> function0, final Function0<Unit> function02, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        AbstractC62997f.b bVar2;
        List list;
        String str;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1648183411);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            bVar2 = bVar;
            i15 |= interfaceC3048aMo12172C.mo12268t(bVar2) ? 32 : 16;
        } else {
            bVar2 = bVar;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function02) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i15 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1648183411, i15, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.conversation.TopBar (ConversationCollapsibleTopBar.kt:94)");
            }
            List listM123527n = C41063f.m123527n();
            EnumC54973v enumC54973v = EnumC54973v.f217488e;
            AbstractC54976y aVar = new AbstractC54976y.a(enumC54973v);
            if (z14) {
                String title = bVar2.getTitle();
                String subTitle = bVar2.getSubTitle();
                SupplierViewDetailsModel viewDetailsButton = bVar2.getViewDetailsButton();
                String text = viewDetailsButton != null ? viewDetailsButton.getText() : null;
                SupplierViewDetailsModel viewDetailsButton2 = bVar2.getViewDetailsButton();
                List listM123518e = C41062e.m123518e(new EGDSToolBarActionElement(null, null, text, viewDetailsButton2 != null ? viewDetailsButton2.getText() : null, null, false, null, 115, null));
                AbstractC54976y bVar3 = new AbstractC54976y.b(enumC54973v);
                str = title;
                list = listM123518e;
                str = subTitle;
                aVar = bVar3;
            } else {
                list = listM123527n;
                str = null;
            }
            EnumC54971t enumC54971t = EnumC54971t.f217475e;
            interfaceC3048aMo12172C.mo12271u(-1394178421);
            boolean z15 = (i15 & 7168) == 2048;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z15 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: hs1.d
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C32915h.m97658o(function0, (EGDSToolBarActionElement) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C29279h.m87161b(aVar, enumC54971t, function02, modifier, str, str, null, false, null, null, list, (Function1) objMo12199O, null, interfaceC3048a2, AbstractC54976y.f217504c | 48 | ((i15 >> 6) & 896) | ((i15 << 9) & 7168), 0, 5056);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            final AbstractC62997f.b bVar4 = bVar2;
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hs1.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C32915h.m97659p(modifier, bVar4, z14, function0, function02, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: o */
    public static final Unit m97658o(Function0 function0, EGDSToolBarActionElement it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m97659p(Modifier modifier, AbstractC62997f.b bVar, boolean z14, Function0 function0, Function0 function02, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m97657n(modifier, bVar, z14, function0, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final AbstractC1840u m97660q(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-1849411586);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1849411586, i14, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.conversation.shellExpandIn (ConversationCollapsibleTopBar.kt:173)");
        }
        C76969y1 c76969y1M240974n = C76914j.m240974n(300, 0, null, 6, null);
        InterfaceC3070c.c cVarM12809l = InterfaceC3070c.INSTANCE.m12809l();
        interfaceC3048a.mo12271u(2118501355);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new Function1() { // from class: hs1.f
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Integer.valueOf(C32915h.m97661r(((Integer) obj).intValue()));
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12262r();
        AbstractC1840u abstractC1840uM6520m = C1836s.m6520m(c76969y1M240974n, cVarM12809l, false, (Function1) objMo12199O, 4, null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return abstractC1840uM6520m;
    }

    /* renamed from: r */
    public static final int m97661r(int i14) {
        return 0;
    }

    /* renamed from: s */
    public static final AbstractC1840u m97662s() {
        return C1836s.m6522o(C76914j.m240974n(300, 0, null, 6, null), 0.0f, 2, null);
    }

    /* renamed from: t */
    public static final AbstractC1844w m97663t() {
        return C1836s.m6524q(C76914j.m240974n(300, 0, null, 6, null), 0.0f, 2, null);
    }

    /* renamed from: u */
    public static final AbstractC1844w m97664u(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(415227410);
        if (C3049b.m12463J()) {
            C3049b.m12472S(415227410, i14, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.conversation.shellShrinkOut (ConversationCollapsibleTopBar.kt:164)");
        }
        C76969y1 c76969y1M240974n = C76914j.m240974n(300, 0, null, 6, null);
        InterfaceC3070c.c cVarM12809l = InterfaceC3070c.INSTANCE.m12809l();
        interfaceC3048a.mo12271u(-1646571101);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new Function1() { // from class: hs1.g
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Integer.valueOf(C32915h.m97665v(((Integer) obj).intValue()));
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12262r();
        AbstractC1844w abstractC1844wM6487A = C1836s.m6487A(c76969y1M240974n, cVarM12809l, false, (Function1) objMo12199O, 4, null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return abstractC1844wM6487A;
    }

    /* renamed from: v */
    public static final int m97665v(int i14) {
        return 0;
    }
}
