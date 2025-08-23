package fz1;

import android.content.res.Resources;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.tokens.C18518c;
import ez1.DestinationContent;
import ez1.DestinationWishList;
import ez1.PersonalWishlist;
import ez1.WishListCards;
import fz1.C28570h1;
import hz1.C33411b;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p709wm.DeleteDestinationFromWishlistMutation;
import tz2.InterfaceC74590v;
import uz2.AbstractC76863d;

/* compiled from: WishlistDestinationEntryPointFullSheet.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001am\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00072\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u00072\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u0007H\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\u0010²\u0006\u0016\u0010\u000f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\r8\nX\u008a\u0084\u0002"}, m122960d2 = {"Lez1/b;", "data", "Lkotlin/Function1;", "", "", "onClickAddDestination", "onClickCard", "Lkotlin/Function0;", "onBackButton", "onRefresh", "onFinish", "d", "(Lez1/b;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Luz2/d;", "Lwm/b$b;", "mutationState", "destination_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: fz1.h1 */
/* loaded from: classes18.dex */
public final class C28570h1 {

    /* compiled from: WishlistDestinationEntryPointFullSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: fz1.h1$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ DestinationWishList f106071d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f106072e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f106073f;

        /* renamed from: g */
        public final /* synthetic */ Function1<String, Unit> f106074g;

        /* renamed from: h */
        public final /* synthetic */ Function0<Unit> f106075h;

        /* renamed from: i */
        public final /* synthetic */ C33411b f106076i;

        /* renamed from: j */
        public final /* synthetic */ Function1<String, Unit> f106077j;

        /* renamed from: k */
        public final /* synthetic */ Function0<Unit> f106078k;

        /* renamed from: l */
        public final /* synthetic */ InterfaceC53426d3<AbstractC76863d<DeleteDestinationFromWishlistMutation.Data>> f106079l;

        /* JADX WARN: Multi-variable type inference failed */
        public a(DestinationWishList destinationWishList, InterfaceC74590v interfaceC74590v, Function0<Unit> function0, Function1<? super String, Unit> function1, Function0<Unit> function02, C33411b c33411b, Function1<? super String, Unit> function12, Function0<Unit> function03, InterfaceC53426d3<? extends AbstractC76863d<DeleteDestinationFromWishlistMutation.Data>> interfaceC53426d3) {
            this.f106071d = destinationWishList;
            this.f106072e = interfaceC74590v;
            this.f106073f = function0;
            this.f106074g = function1;
            this.f106075h = function02;
            this.f106076i = c33411b;
            this.f106077j = function12;
            this.f106078k = function03;
            this.f106079l = interfaceC53426d3;
        }

        /* renamed from: h */
        public static final Unit m85134h(Function0 function0) {
            function0.invoke();
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m85135g(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            Modifier.Companion companion;
            int i15;
            C18518c c18518c;
            Function0<Unit> function0;
            Unit unit;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-575748994, i14, -1, "com.eg.shareduicomponents.destination.wishlist.entrypoint.WishlistDestinationEntryPointFullSheet.<anonymous> (WishlistDestinationEntryPointFullSheet.kt:41)");
            }
            Modifier.Companion companion2 = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7571f(companion2, 0.0f, 1, null), "WishlistEntryPointFullScreen");
            DestinationWishList destinationWishList = this.f106071d;
            InterfaceC74590v interfaceC74590v = this.f106072e;
            Function0<Unit> function02 = this.f106073f;
            Function1<String, Unit> function1 = this.f106074g;
            Function0<Unit> function03 = this.f106075h;
            C33411b c33411b = this.f106076i;
            Function1<String, Unit> function12 = this.f106077j;
            Function0<Unit> function04 = this.f106078k;
            InterfaceC53426d3<AbstractC76863d<DeleteDestinationFromWishlistMutation.Data>> interfaceC53426d3 = this.f106079l;
            InterfaceC3070c.Companion companion3 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion3.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM15206a);
            InterfaceC3377c.Companion companion4 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion4.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion4.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion4.m14362f());
            C2024l c2024l = C2024l.f10204a;
            Modifier modifierM7571f = C2043r1.m7571f(companion2, 0.0f, 1, null);
            C18518c c18518c2 = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(modifierM7571f, 0.0f, 0.0f, 0.0f, c18518c2.m48152F5(interfaceC3048a, i16), 7, null);
            C2008g c2008g = C2008g.f10113a;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7427h(), companion3.m12808k(), interfaceC3048a, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, modifierM7352o);
            Function0<InterfaceC3377c> function0M14357a2 = companion4.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a2);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion4.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion4.m14362f());
            C2044s c2044s = C2044s.f10280a;
            PersonalWishlist personalWishlist = destinationWishList.getWishlistHeading().getPersonalWishlist();
            C28549a1.m85024A0(personalWishlist != null ? personalWishlist.getPersonalLink() : null, interfaceC74590v, function02, function1, interfaceC3048a, 0);
            InterfaceC3048a interfaceC3048a2 = interfaceC3048a;
            Modifier modifierM7352o2 = C1998d1.m7352o(companion2, c18518c2.m48144E5(interfaceC3048a2, i16), 0.0f, 0.0f, c18518c2.m48128C5(interfaceC3048a2, i16), 6, null);
            PersonalWishlist personalWishlist2 = destinationWishList.getWishlistHeading().getPersonalWishlist();
            String title = personalWishlist2 != null ? personalWishlist2.getTitle() : null;
            if (title == null) {
                title = "";
            }
            C28549a1.m85058U(modifierM7352o2, title, interfaceC3048a2, 0);
            DestinationContent destinationContent = destinationWishList.getWishlistContent().getDestinationContent();
            List<WishListCards> listM77438b = destinationContent != null ? destinationContent.m77438b() : null;
            interfaceC3048a2.mo12271u(62515295);
            if (listM77438b == null) {
                function0 = function04;
                c18518c = c18518c2;
                companion = companion2;
                unit = null;
                i15 = i16;
            } else {
                companion = companion2;
                i15 = i16;
                c18518c = c18518c2;
                function0 = function04;
                C28549a1.m85097q0(ScrollKt.m6667f(C1998d1.m7350m(companion2, c18518c2.m48144E5(interfaceC3048a2, i16), 0.0f, 2, null), ScrollKt.m6664c(0, interfaceC3048a2, 0, 1), false, null, false, 14, null), listM77438b, null, c33411b, null, function12, null, null, interfaceC3048a2, 24576, 196);
                interfaceC3048a2 = interfaceC3048a2;
                unit = Unit.f159932a;
            }
            interfaceC3048a2.mo12262r();
            if (unit == null) {
                function03.invoke();
            }
            interfaceC3048a2.mo12244l();
            final Function0<Unit> function05 = function0;
            Modifier modifierMo7508d = c2024l.mo7508d(C1998d1.m7352o(companion, 0.0f, 0.0f, 0.0f, c18518c.m48152F5(interfaceC3048a2, i15), 7, null), companion3.m12799b());
            InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7427h(), companion3.m12808k(), interfaceC3048a2, 0);
            int iM167445a3 = C53447i.m167445a(interfaceC3048a2, 0);
            InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048a2.mo12239i();
            Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048a2, modifierMo7508d);
            Function0<InterfaceC3377c> function0M14357a3 = companion4.m14357a();
            if (interfaceC3048a2.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a2.mo12250n();
            if (interfaceC3048a2.getInserting()) {
                interfaceC3048a2.mo12213V(function0M14357a3);
            } else {
                interfaceC3048a2.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a3 = C53451i3.m167455a(interfaceC3048a2);
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7539a2, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion4.m14358b();
            if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
            }
            C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion4.m14362f());
            AbstractC76863d abstractC76863dM85130g = C28570h1.m85130g(interfaceC53426d3);
            interfaceC3048a2.mo12271u(62545404);
            boolean zMo12268t = interfaceC3048a2.mo12268t(function05);
            Object objMo12199O = interfaceC3048a2.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: fz1.g1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C28570h1.a.m85134h(function05);
                    }
                };
                interfaceC3048a2.mo12187I(objMo12199O);
            }
            interfaceC3048a2.mo12262r();
            C28549a1.m85060W(abstractC76863dM85130g, interfaceC74590v, (Function0) objMo12199O, interfaceC3048a2, AbstractC76863d.f311893d, 0);
            interfaceC3048a.mo12244l();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m85135g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:95:? A[RETURN, SYNTHETIC] */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m85127d(@org.jetbrains.annotations.NotNull final ez1.DestinationWishList r17, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r18, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r19, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r20, kotlin.jvm.functions.Function0<kotlin.Unit> r21, kotlin.jvm.functions.Function0<kotlin.Unit> r22, androidx.compose.runtime.InterfaceC3048a r23, final int r24, final int r25) {
        /*
            Method dump skipped, instructions count: 418
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: fz1.C28570h1.m85127d(ez1.b, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: e */
    public static final Unit m85128e() {
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final Unit m85129f() {
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final AbstractC76863d<DeleteDestinationFromWishlistMutation.Data> m85130g(InterfaceC53426d3<? extends AbstractC76863d<DeleteDestinationFromWishlistMutation.Data>> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: h */
    public static final Unit m85131h(DestinationWishList destinationWishList, Function1 function1, Function1 function12, Function0 function0, Function0 function02, Function0 function03, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m85127d(destinationWishList, function1, function12, function0, function02, function03, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
