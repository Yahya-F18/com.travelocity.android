package co2;

import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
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
import co2.C8464p;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expediagroup.egds.tokens.C18518c;
import f00.ReviewCollectionCard;
import f00.ReviewCollectionCardItem;
import ge.EgdsStandardLink;
import java.util.List;
import ke.HttpURI;
import ke.Image;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p002a0.C0015k;
import p002a0.InterfaceC0016l;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import qr1.C62959d;
import qr1.C62963h;

/* compiled from: RecentTripReviewCardWithStars.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a5\u0010\b\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0007¢\u0006\u0004\b\b\u0010\t\u001a!\u0010\n\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a)\u0010\u0010\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001a!\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00122\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001a1\u0010\u0017\u001a\u00020\u00062\f\u0010\u0001\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0007¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u001d\u0010\u001b\u001a\u00020\u00062\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00060\u0019H\u0001¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Lf00/s0;", "data", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function1;", "", "", "openReviewForm", "m", "(Lf00/s0;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "k", "(Lf00/s0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "Lf00/k0$b;", "title", "Lf00/k0$a;", "description", "q", "(Lf00/k0$b;Lf00/k0$a;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "Lke/c2;", "o", "(Lke/c2;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "", "Lf00/k0$e;", "i", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lkotlin/Function0;", "content", "g", "(Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V", "reviews_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: co2.p */
/* loaded from: classes2.dex */
public final class C8464p {

    /* compiled from: RecentTripReviewCardWithStars.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: co2.p$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<ReviewCollectionCard.RatingLink> f43127d;

        /* renamed from: e */
        public final /* synthetic */ Function1<String, Unit> f43128e;

        /* compiled from: RecentTripReviewCardWithStars.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: co2.p$a$a, reason: collision with other inner class name */
        public static final class C89361a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ int f43129d;

            /* renamed from: e */
            public final /* synthetic */ ReviewCollectionCard.RatingLink f43130e;

            /* renamed from: f */
            public final /* synthetic */ Icon f43131f;

            public C89361a(int i14, ReviewCollectionCard.RatingLink ratingLink, Icon icon) {
                this.f43129d = i14;
                this.f43130e = ratingLink;
                this.f43131f = icon;
            }

            /* renamed from: h */
            public static final Unit m34434h(ReviewCollectionCard.RatingLink ratingLink, InterfaceC77038w semantics) {
                Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                String accessibility = ratingLink.getEgdsStandardLink().getLinkAction().getUiLinkAction().getAccessibility();
                if (accessibility != null) {
                    C77035t.m241632d0(semantics, accessibility);
                }
                return Unit.f159932a;
            }

            /* renamed from: g */
            public final void m34435g(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(2049216964, i14, -1, "com.eg.shareduicomponents.reviews.collectioncarousal.RecentTripReviewActionRatingsLinks.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (RecentTripReviewCardWithStars.kt:218)");
                }
                Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "ReviewStarIcon-" + this.f43129d);
                interfaceC3048a.mo12271u(-2024058766);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f43130e);
                final ReviewCollectionCard.RatingLink ratingLink = this.f43130e;
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: co2.o
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C8464p.a.C89361a.m34434h(ratingLink, (InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                C62963h.m195963d(C77028m.m241498f(modifierM15206a, false, (Function1) objMo12199O, 1, null), C62963h.m195969j(this.f43131f, null, null, 3, null), null, null, null, null, interfaceC3048a, C62959d.f251130g << 3, 60);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m34435g(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a(List<ReviewCollectionCard.RatingLink> list, Function1<? super String, Unit> function1) {
            this.f43127d = list;
            this.f43128e = function1;
        }

        /* renamed from: h */
        public static final Unit m34431h(Function1 function1, ReviewCollectionCard.RatingLink ratingLink) {
            HttpURI httpURI = ratingLink.getEgdsStandardLink().getLinkAction().getUiLinkAction().getResource().getUri().getHttpURI();
            String value = httpURI != null ? httpURI.getValue() : null;
            if (value == null) {
                value = "";
            }
            function1.invoke(value);
            return Unit.f159932a;
        }

        /* JADX WARN: Type inference failed for: r5v4 */
        /* JADX WARN: Type inference failed for: r5v5, types: [boolean, int] */
        /* JADX WARN: Type inference failed for: r5v6 */
        /* renamed from: g */
        public final void m34432g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-188340972, i14, -1, "com.eg.shareduicomponents.reviews.collectioncarousal.RecentTripReviewActionRatingsLinks.<anonymous> (RecentTripReviewCardWithStars.kt:178)");
            }
            C2008g.e eVarM7426g = C2008g.f10113a.m7426g();
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(companion, c18518c.m48112A5(interfaceC3048a, i15), 0.0f, c18518c.m48112A5(interfaceC3048a, i15), c18518c.m48517z5(interfaceC3048a, i15), 2, null);
            List<ReviewCollectionCard.RatingLink> list = this.f43127d;
            final Function1<String, Unit> function1 = this.f43128e;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(eVarM7426g, InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048a, 6);
            ?? r54 = 0;
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7352o);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            interfaceC3048a.mo12271u(1505804112);
            interfaceC3048a.mo12271u(1505805617);
            int i16 = 0;
            for (Object obj : list) {
                int i17 = i16 + 1;
                if (i16 < 0) {
                    C41063f.m123537x();
                }
                final ReviewCollectionCard.RatingLink ratingLink = (ReviewCollectionCard.RatingLink) obj;
                EgdsStandardLink.LinkIcon linkIcon = ratingLink.getEgdsStandardLink().getLinkIcon();
                Icon icon = linkIcon != null ? linkIcon.getIcon() : null;
                interfaceC3048a.mo12271u(1505808761);
                if (icon != null) {
                    Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7587v(Modifier.INSTANCE, C18518c.f60317a.m48428o4(interfaceC3048a, C18518c.f60318b)), "ReviewStarIconContainer-" + i16);
                    boolean disabled = ratingLink.getEgdsStandardLink().getDisabled() ^ true;
                    interfaceC3048a.mo12271u(-1761278836);
                    Object objMo12199O = interfaceC3048a.mo12199O();
                    InterfaceC3048a.Companion companion3 = InterfaceC3048a.INSTANCE;
                    if (objMo12199O == companion3.m12453a()) {
                        objMo12199O = C0015k.m16a();
                        interfaceC3048a.mo12187I(objMo12199O);
                    }
                    InterfaceC0016l interfaceC0016l = (InterfaceC0016l) objMo12199O;
                    interfaceC3048a.mo12262r();
                    interfaceC3048a.mo12271u(-1761292930);
                    boolean zMo12268t = interfaceC3048a.mo12268t(function1) | interfaceC3048a.mo12203Q(ratingLink);
                    Object objMo12199O2 = interfaceC3048a.mo12199O();
                    if (zMo12268t || objMo12199O2 == companion3.m12453a()) {
                        objMo12199O2 = new Function0() { // from class: co2.n
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C8464p.a.m34431h(function1, ratingLink);
                            }
                        };
                        interfaceC3048a.mo12187I(objMo12199O2);
                    }
                    interfaceC3048a.mo12262r();
                    Modifier modifierM8469b = C2258n.m8469b(modifierM15206a, interfaceC0016l, null, disabled, null, null, (Function0) objMo12199O2, 8, null);
                    InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), r54);
                    int iM167445a2 = C53447i.m167445a(interfaceC3048a, r54);
                    InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
                    Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, modifierM8469b);
                    InterfaceC3377c.Companion companion4 = InterfaceC3377c.INSTANCE;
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
                    C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7207h, companion4.m14361e());
                    C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion4.m14363g());
                    Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion4.m14358b();
                    if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                        interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                        interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                    }
                    C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion4.m14362f());
                    C2024l c2024l = C2024l.f10204a;
                    C8464p.m34418g(C76975c.m241308e(2049216964, true, new C89361a(i16, ratingLink, icon), interfaceC3048a, 54), interfaceC3048a, 6);
                    interfaceC3048a.mo12244l();
                }
                interfaceC3048a.mo12262r();
                i16 = i17;
                r54 = 0;
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m34432g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: RecentTripReviewCardWithStars.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: co2.p$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ReviewCollectionCardItem f43132d;

        public b(ReviewCollectionCardItem reviewCollectionCardItem) {
            this.f43132d = reviewCollectionCardItem;
        }

        /* renamed from: a */
        public final void m34436a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(956474192, i14, -1, "com.eg.shareduicomponents.reviews.collectioncarousal.RecentTripReviewCardWithStars.<anonymous> (RecentTripReviewCardWithStars.kt:69)");
            }
            C8464p.m34422k(this.f43132d, null, interfaceC3048a, 0, 2);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m34436a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: RecentTripReviewCardWithStars.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: co2.p$c */
    public static final class c implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<ReviewCollectionCard.RatingLink> f43133d;

        /* renamed from: e */
        public final /* synthetic */ Function1<String, Unit> f43134e;

        /* JADX WARN: Multi-variable type inference failed */
        public c(List<ReviewCollectionCard.RatingLink> list, Function1<? super String, Unit> function1) {
            this.f43133d = list;
            this.f43134e = function1;
        }

        /* renamed from: a */
        public final void m34437a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(875508320, i14, -1, "com.eg.shareduicomponents.reviews.collectioncarousal.RecentTripReviewCardWithStars.<anonymous>.<anonymous> (RecentTripReviewCardWithStars.kt:78)");
            }
            C8464p.m34420i(this.f43133d, this.f43134e, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m34437a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: g */
    public static final void m34418g(@NotNull final Function2<? super InterfaceC3048a, ? super Integer, Unit> content, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(content, "content");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-418638268);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(content) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-418638268, i15, -1, "com.eg.shareduicomponents.reviews.collectioncarousal.Center (RecentTripReviewCardWithStars.kt:239)");
            }
            InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
            InterfaceC3070c.c cVarM12806i = companion.m12806i();
            Modifier.Companion companion2 = Modifier.INSTANCE;
            Modifier modifierM7569d = C2043r1.m7569d(companion2, 0.0f, 1, null);
            C2008g c2008g = C2008g.f10113a;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7426g(), cVarM12806i, interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7569d);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            InterfaceC3070c.b bVarM12804g = companion.m12804g();
            Modifier modifierM7573h = C2043r1.m7573h(companion2, 0.0f, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7427h(), bVarM12804g, interfaceC3048aMo12172C, 48);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7573h);
            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a2);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            content.invoke(interfaceC3048aMo12172C, Integer.valueOf(i15 & 14));
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: co2.k
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C8464p.m34419h(content, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: h */
    public static final Unit m34419h(Function2 function2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m34418g(function2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final void m34420i(@NotNull final List<ReviewCollectionCard.RatingLink> data, @NotNull final Function1<? super String, Unit> openReviewForm, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(openReviewForm, "openReviewForm");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1556053170);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(openReviewForm) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1556053170, i15, -1, "com.eg.shareduicomponents.reviews.collectioncarousal.RecentTripReviewActionRatingsLinks (RecentTripReviewCardWithStars.kt:176)");
            }
            m34418g(C76975c.m241308e(-188340972, true, new a(data, openReviewForm), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: co2.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C8464p.m34421j(data, openReviewForm, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: j */
    public static final Unit m34421j(List list, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m34420i(list, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:56:? A[RETURN, SYNTHETIC] */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m34422k(@org.jetbrains.annotations.NotNull final f00.ReviewCollectionCardItem r19, androidx.compose.p019ui.Modifier r20, androidx.compose.runtime.InterfaceC3048a r21, final int r22, final int r23) {
        /*
            Method dump skipped, instructions count: 357
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: co2.C8464p.m34422k(f00.s0, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: l */
    public static final Unit m34423l(ReviewCollectionCardItem reviewCollectionCardItem, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m34422k(reviewCollectionCardItem, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:58:? A[RETURN, SYNTHETIC] */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m34424m(@org.jetbrains.annotations.NotNull final f00.ReviewCollectionCardItem r24, androidx.compose.p019ui.Modifier r25, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r26, androidx.compose.runtime.InterfaceC3048a r27, final int r28, final int r29) {
        /*
            Method dump skipped, instructions count: 288
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: co2.C8464p.m34424m(f00.s0, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: n */
    public static final Unit m34425n(ReviewCollectionCardItem reviewCollectionCardItem, Modifier modifier, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m34424m(reviewCollectionCardItem, modifier, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:43:? A[RETURN, SYNTHETIC] */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m34426o(@org.jetbrains.annotations.NotNull final ke.Image r22, androidx.compose.p019ui.Modifier r23, androidx.compose.runtime.InterfaceC3048a r24, final int r25, final int r26) {
        /*
            r0 = r22
            r1 = r25
            r2 = r26
            java.lang.String r3 = "data"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r3)
            r3 = -57773223(0xfffffffffc8e7359, float:-5.9171655E36)
            r4 = r24
            androidx.compose.runtime.a r4 = r4.mo12172C(r3)
            r5 = r2 & 1
            if (r5 == 0) goto L1b
            r5 = r1 | 6
            goto L2b
        L1b:
            r5 = r1 & 6
            if (r5 != 0) goto L2a
            boolean r5 = r4.mo12203Q(r0)
            if (r5 == 0) goto L27
            r5 = 4
            goto L28
        L27:
            r5 = 2
        L28:
            r5 = r5 | r1
            goto L2b
        L2a:
            r5 = r1
        L2b:
            r6 = r2 & 2
            if (r6 == 0) goto L34
            r5 = r5 | 48
        L31:
            r7 = r23
            goto L46
        L34:
            r7 = r1 & 48
            if (r7 != 0) goto L31
            r7 = r23
            boolean r8 = r4.mo12268t(r7)
            if (r8 == 0) goto L43
            r8 = 32
            goto L45
        L43:
            r8 = 16
        L45:
            r5 = r5 | r8
        L46:
            r8 = r5 & 19
            r9 = 18
            if (r8 != r9) goto L5a
            boolean r8 = r4.mo12229d()
            if (r8 != 0) goto L53
            goto L5a
        L53:
            r4.mo12256p()
            r17 = r4
            r3 = r7
            goto Lbe
        L5a:
            if (r6 == 0) goto L5f
            androidx.compose.ui.Modifier$Companion r6 = androidx.compose.p019ui.Modifier.INSTANCE
            goto L60
        L5f:
            r6 = r7
        L60:
            boolean r7 = androidx.compose.runtime.C3049b.m12463J()
            if (r7 == 0) goto L6c
            r7 = -1
            java.lang.String r8 = "com.eg.shareduicomponents.reviews.collectioncarousal.RecentTripReviewImage (RecentTripReviewCardWithStars.kt:156)"
            androidx.compose.runtime.C3049b.m12472S(r3, r5, r7, r8)
        L6c:
            qc3.h$b r9 = new qc3.h$b
            java.lang.String r10 = r0.m120543g()
            r14 = 12
            r15 = 0
            r11 = 1
            r12 = 0
            r13 = 0
            r9.<init>(r10, r11, r12, r13, r14, r15)
            java.lang.String r3 = r0.m120541e()
            qc3.c r10 = qc3.EnumC62201c.f247587e
            qc3.g$c r7 = new qc3.g$c
            r5 = 0
            r8 = 0
            r7.<init>(r5, r11, r8)
            qc3.a r8 = qc3.EnumC62199a.f247576m
            r17 = r4
            r4 = r9
            qc3.f r9 = new qc3.f
            qc3.e r5 = qc3.EnumC62203e.f247605f
            qc3.d r11 = qc3.EnumC62202d.f247600k
            java.util.List r11 = kotlin.collections.C41062e.m123518e(r11)
            r9.<init>(r5, r11)
            java.lang.String r5 = "RecentTripReviewImage"
            androidx.compose.ui.Modifier r5 = androidx.compose.p019ui.platform.C3519q2.m15206a(r6, r5)
            r19 = 0
            r20 = 8064(0x1f80, float:1.13E-41)
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r16 = 0
            r18 = 1794048(0x1b6000, float:2.513997E-39)
            r21 = r6
            r6 = r3
            r3 = r21
            com.expediagroup.egds.components.core.composables.C18399a0.m45666b(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20)
            boolean r4 = androidx.compose.runtime.C3049b.m12463J()
            if (r4 == 0) goto Lbe
            androidx.compose.runtime.C3049b.m12471R()
        Lbe:
            n0.i2 r4 = r17.mo12181F()
            if (r4 == 0) goto Lcc
            co2.m r5 = new co2.m
            r5.<init>()
            r4.mo12535a(r5)
        Lcc:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: co2.C8464p.m34426o(ke.c2, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: p */
    public static final Unit m34427p(Image image, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m34426o(image, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:78:? A[RETURN, SYNTHETIC] */
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m34428q(@org.jetbrains.annotations.NotNull final f00.ReviewCollectionCard.Heading r24, @org.jetbrains.annotations.NotNull final f00.ReviewCollectionCard.Description r25, androidx.compose.p019ui.Modifier r26, androidx.compose.runtime.InterfaceC3048a r27, final int r28, final int r29) {
        /*
            Method dump skipped, instructions count: 554
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: co2.C8464p.m34428q(f00.k0$b, f00.k0$a, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: r */
    public static final Unit m34429r(ReviewCollectionCard.Heading heading, ReviewCollectionCard.Description description, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m34428q(heading, description, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
