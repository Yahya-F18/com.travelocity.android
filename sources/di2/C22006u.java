package di2;

import af2.C0801u0;
import af2.GuestRating;
import af2.LodgingCardPhrase;
import af2.LodgingCardPhraseIcon;
import af2.LodgingCardPhraseLink;
import af2.LodgingCardPhraseParts;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.C18409b0;
import di2.C22006u;
import ke.ClientSideAnalytics;
import kotlin.C53512x1;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p497oy.LodgingCard;
import rz2.C66903q;
import s72.C68042r;
import tc3.AbstractC72106j;
import tc3.EGDSInlineLinkModel;
import tc3.EGDSInlineLinks;
import tc3.EnumC72099c;
import tc3.EnumC72105i;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import zh2.AbstractC87370i;

/* compiled from: LodgingProductSummaryGuestRatingSection.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aH\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022#\b\u0002\u0010\n\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u0004H\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a)\u0010\u0011\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0012\u0006\u0012\u0004\u0018\u00010\r0\u000f*\u00020\u00022\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0011\u0010\u0012\u001a)\u0010\u0013\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0012\u0006\u0012\u0004\u0018\u00010\r0\u000f*\u00020\u00022\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0013\u0010\u0012¨\u0006\u0014"}, m122960d2 = {"Laf2/g;", "guestRating", "Loy/c1$u0;", "shoppingJoinListContainer", "Lkotlin/Function1;", "Lzh2/i;", "Lkotlin/ParameterName;", "name", "interaction", "", "lodgingProductCardInteractions", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Laf2/g;Loy/c1$u0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "", "actionId", "Lkotlin/Pair;", "Lke/l;", "g", "(Loy/c1$u0;Ljava/lang/String;)Lkotlin/Pair;", PhoneLaunchActivity.TAG, "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: di2.u */
/* loaded from: classes19.dex */
public final class C22006u {

    /* compiled from: LodgingProductSummaryGuestRatingSection.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: di2.u$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ GuestRating f76091d;

        /* renamed from: e */
        public final /* synthetic */ LodgingCard.ShoppingJoinListContainer f76092e;

        /* renamed from: f */
        public final /* synthetic */ Function1<AbstractC87370i, Unit> f76093f;

        /* JADX WARN: Multi-variable type inference failed */
        public a(GuestRating guestRating, LodgingCard.ShoppingJoinListContainer shoppingJoinListContainer, Function1<? super AbstractC87370i, Unit> function1) {
            this.f76091d = guestRating;
            this.f76092e = shoppingJoinListContainer;
            this.f76093f = function1;
        }

        /* renamed from: h */
        public static final Unit m64586h(InterfaceC74590v interfaceC74590v, Pair pair, Pair pair2, Function1 function1) {
            ClientSideAnalytics clientSideAnalytics;
            C68042r.m213549l(interfaceC74590v, pair != null ? (ClientSideAnalytics) pair.m122970e() : null);
            if (pair2 != null && (clientSideAnalytics = (ClientSideAnalytics) pair2.m122970e()) != null) {
                function1.invoke(new AbstractC87370i.c(clientSideAnalytics, (String) pair2.m122971f()));
            }
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m64587g(InterfaceC3048a interfaceC3048a, int i14) {
            InterfaceC3048a interfaceC3048a2 = interfaceC3048a;
            if ((i14 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                interfaceC3048a2.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1077694622, i14, -1, "com.eg.shareduicomponents.lodgingProductCard.summary.LodgingProductSummaryGuestRatingContainer.<anonymous> (LodgingProductSummaryGuestRatingSection.kt:35)");
            }
            Object objMo12231e = interfaceC3048a2.mo12231e(C66903q.m209722U());
            if (objMo12231e == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) objMo12231e).getTracking();
            if (!this.f76091d.m2524a().isEmpty()) {
                for (LodgingCardPhraseParts lodgingCardPhraseParts : this.f76091d.m2524a()) {
                    LodgingCardPhraseIcon lodgingCardPhraseIcon = lodgingCardPhraseParts.getLodgingCardPhraseIcon();
                    interfaceC3048a2.mo12271u(485216720);
                    if (lodgingCardPhraseIcon != null) {
                        C0801u0.m2568G(lodgingCardPhraseIcon, interfaceC3048a2, 0);
                        Unit unit = Unit.f159932a;
                    }
                    interfaceC3048a2.mo12262r();
                    LodgingCardPhrase lodgingCardPhraseText = lodgingCardPhraseParts.getLodgingCardPhraseText();
                    interfaceC3048a2.mo12271u(485220770);
                    if (lodgingCardPhraseText != null) {
                        String accessibility = lodgingCardPhraseText.getAccessibility();
                        if (accessibility == null) {
                            accessibility = lodgingCardPhraseText.getText();
                        }
                        C0801u0.m2601z(lodgingCardPhraseText, true, accessibility, interfaceC3048a2, 48, 0);
                        Unit unit2 = Unit.f159932a;
                    }
                    interfaceC3048a2.mo12262r();
                    LodgingCardPhraseLink lodgingCardPhraseLink = lodgingCardPhraseParts.getLodgingCardPhraseLink();
                    interfaceC3048a2.mo12271u(485231908);
                    if (lodgingCardPhraseLink != null) {
                        LodgingCard.ShoppingJoinListContainer shoppingJoinListContainer = this.f76092e;
                        final Function1<AbstractC87370i, Unit> function1 = this.f76093f;
                        final Pair<ClientSideAnalytics, String> pairM64584g = shoppingJoinListContainer != null ? C22006u.m64584g(shoppingJoinListContainer, lodgingCardPhraseLink.getActionId()) : null;
                        final Pair<ClientSideAnalytics, String> pairM64583f = shoppingJoinListContainer != null ? C22006u.m64583f(shoppingJoinListContainer, lodgingCardPhraseLink.getActionId()) : null;
                        Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "LodgingProductCardReviewLink");
                        String text = lodgingCardPhraseLink.getText();
                        interfaceC3048a2.mo12271u(1376661857);
                        boolean zMo12203Q = interfaceC3048a2.mo12203Q(tracking) | interfaceC3048a2.mo12203Q(pairM64584g) | interfaceC3048a2.mo12203Q(pairM64583f) | interfaceC3048a2.mo12268t(function1);
                        Object objMo12199O = interfaceC3048a2.mo12199O();
                        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O = new Function0() { // from class: di2.t
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return C22006u.a.m64586h(tracking, pairM64584g, pairM64583f, function1);
                                }
                            };
                            interfaceC3048a2.mo12187I(objMo12199O);
                        }
                        interfaceC3048a2.mo12262r();
                        C18409b0.m45711a(new AbstractC72106j.a(new EGDSInlineLinks("", "", C41062e.m123518e(new EGDSInlineLinkModel(text, (Function0) objMo12199O))), 0, EnumC72105i.f289076g, false, true, pairM64584g != null ? pairM64584g.m122971f() : null, EnumC72099c.f289051e, 10, null), modifierM15206a, null, false, interfaceC3048a, AbstractC72106j.a.f289092m | 48, 12);
                        Unit unit3 = Unit.f159932a;
                    }
                    interfaceC3048a.mo12262r();
                    interfaceC3048a2 = interfaceC3048a;
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m64587g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:61:? A[RETURN, SYNTHETIC] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m64580c(@org.jetbrains.annotations.NotNull final af2.GuestRating r16, p497oy.LodgingCard.ShoppingJoinListContainer r17, kotlin.jvm.functions.Function1<? super zh2.AbstractC87370i, kotlin.Unit> r18, androidx.compose.runtime.InterfaceC3048a r19, final int r20, final int r21) {
        /*
            Method dump skipped, instructions count: 234
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: di2.C22006u.m64580c(af2.g, oy.c1$u0, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: d */
    public static final Unit m64581d(AbstractC87370i it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final Unit m64582e(GuestRating guestRating, LodgingCard.ShoppingJoinListContainer shoppingJoinListContainer, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m64580c(guestRating, shoppingJoinListContainer, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0088  */
    @org.jetbrains.annotations.NotNull
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Pair<ke.ClientSideAnalytics, java.lang.String> m64583f(@org.jetbrains.annotations.NotNull p497oy.LodgingCard.ShoppingJoinListContainer r4, @org.jetbrains.annotations.NotNull java.lang.String r5) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = "actionId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.util.List r0 = r4.m183125a()
            r1 = 0
            if (r0 == 0) goto L47
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
        L17:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L37
            java.lang.Object r2 = r0.next()
            r3 = r2
            oy.c1$a r3 = (p497oy.LodgingCard.Action) r3
            oy.c1$i0 r3 = r3.getOnShoppingNavigateToOverlay()
            if (r3 == 0) goto L2f
            java.lang.String r3 = r3.getActionId()
            goto L30
        L2f:
            r3 = r1
        L30:
            boolean r3 = kotlin.jvm.internal.Intrinsics.m123810e(r3, r5)
            if (r3 == 0) goto L17
            goto L38
        L37:
            r2 = r1
        L38:
            oy.c1$a r2 = (p497oy.LodgingCard.Action) r2
            if (r2 == 0) goto L47
            oy.c1$i0 r5 = r2.getOnShoppingNavigateToOverlay()
            if (r5 == 0) goto L47
            java.lang.String r5 = r5.getOverlayId()
            goto L48
        L47:
            r5 = r1
        L48:
            if (r5 == 0) goto L88
            java.util.List r4 = r4.m183126b()
            if (r4 == 0) goto L88
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.Iterator r4 = r4.iterator()
        L56:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L72
            java.lang.Object r0 = r4.next()
            r2 = r0
            oy.c1$m0 r2 = (p497oy.LodgingCard.Overlay) r2
            oy.wa r2 = r2.getProductCardOverLay()
            java.lang.String r2 = r2.getOverlayId()
            boolean r2 = kotlin.jvm.internal.Intrinsics.m123810e(r2, r5)
            if (r2 == 0) goto L56
            goto L73
        L72:
            r0 = r1
        L73:
            oy.c1$m0 r0 = (p497oy.LodgingCard.Overlay) r0
            if (r0 == 0) goto L88
            oy.wa r4 = r0.getProductCardOverLay()
            if (r4 == 0) goto L88
            oy.wa$a r4 = r4.getOverlay()
            if (r4 == 0) goto L88
            oy.me r4 = r4.getShoppingProductCardSheet()
            goto L89
        L88:
            r4 = r1
        L89:
            if (r4 == 0) goto La1
            oy.me$a r5 = r4.getCloseAnalytics()
            if (r5 == 0) goto La1
            ke.l r0 = new ke.l
            java.lang.String r2 = r5.getLinkName()
            java.lang.String r5 = r5.getReferrerId()
            md0.vr0 r3 = md0.vr0.f205000g
            r0.<init>(r2, r5, r3)
            goto La2
        La1:
            r0 = r1
        La2:
            if (r4 == 0) goto La8
            java.lang.String r1 = r4.getCloseText()
        La8:
            kotlin.Pair r4 = new kotlin.Pair
            r4.<init>(r0, r1)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: di2.C22006u.m64583f(oy.c1$u0, java.lang.String):kotlin.Pair");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0041  */
    @org.jetbrains.annotations.NotNull
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Pair<ke.ClientSideAnalytics, java.lang.String> m64584g(@org.jetbrains.annotations.NotNull p497oy.LodgingCard.ShoppingJoinListContainer r4, @org.jetbrains.annotations.NotNull java.lang.String r5) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = "actionId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.util.List r4 = r4.m183125a()
            r0 = 0
            if (r4 == 0) goto L41
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.Iterator r4 = r4.iterator()
        L17:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L37
            java.lang.Object r1 = r4.next()
            r2 = r1
            oy.c1$a r2 = (p497oy.LodgingCard.Action) r2
            oy.c1$i0 r2 = r2.getOnShoppingNavigateToOverlay()
            if (r2 == 0) goto L2f
            java.lang.String r2 = r2.getActionId()
            goto L30
        L2f:
            r2 = r0
        L30:
            boolean r2 = kotlin.jvm.internal.Intrinsics.m123810e(r2, r5)
            if (r2 == 0) goto L17
            goto L38
        L37:
            r1 = r0
        L38:
            oy.c1$a r1 = (p497oy.LodgingCard.Action) r1
            if (r1 == 0) goto L41
            oy.c1$i0 r4 = r1.getOnShoppingNavigateToOverlay()
            goto L42
        L41:
            r4 = r0
        L42:
            if (r4 == 0) goto L62
            oy.c1$d r5 = r4.getAnalytics()
            if (r5 == 0) goto L62
            ke.l r1 = new ke.l
            ke.l r2 = r5.getClientSideAnalytics()
            java.lang.String r2 = r2.getLinkName()
            ke.l r5 = r5.getClientSideAnalytics()
            java.lang.String r5 = r5.getReferrerId()
            md0.vr0 r3 = md0.vr0.f205000g
            r1.<init>(r2, r5, r3)
            goto L63
        L62:
            r1 = r0
        L63:
            if (r4 == 0) goto L69
            java.lang.String r0 = r4.getAccessibility()
        L69:
            kotlin.Pair r4 = new kotlin.Pair
            r4.<init>(r1, r0)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: di2.C22006u.m64584g(oy.c1$u0, java.lang.String):kotlin.Pair");
    }
}
