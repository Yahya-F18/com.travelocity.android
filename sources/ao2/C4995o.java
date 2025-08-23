package ao2;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.InterfaceC2021k;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import ao2.AbstractC4997p;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expediagroup.egds.components.core.composables.C18409b0;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18518c;
import com.salesforce.marketingcloud.notifications.NotificationMessage;
import java.util.List;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kw.OffersRecommendationCarousel;
import kw.OffersRecommendationStandardLink;
import md3.AbstractC52077e;
import p396l2.C42759h;
import p659v1.InterfaceC77038w;
import qr1.C62963h;
import tc3.AbstractC72106j;
import tc3.EnumC72099c;
import tc3.EnumC72105i;

/* compiled from: OffersRecommendationContainer.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a7\u0010\b\u001a\u00020\u00062\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0007¢\u0006\u0004\b\b\u0010\t\u001a!\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\fH\u0003¢\u0006\u0004\b\u000e\u0010\u000f\u001a!\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\fH\u0003¢\u0006\u0004\b\u0011\u0010\u000f\u001a+\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0003¢\u0006\u0004\b\u0012\u0010\u0013*\n\u0010\u0015\"\u00020\u00142\u00020\u0014*\n\u0010\u0017\"\u00020\u00162\u00020\u0016¨\u0006\u0018"}, m122960d2 = {"Lkw/h0;", "carousel", "", "showStarIconInCards", "Lkotlin/Function1;", "Lao2/p;", "", "interaction", "t", "(Lkw/h0;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "", "title", "Landroidx/compose/ui/Modifier;", "modifier", "q", "(Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", NotificationMessage.NOTIF_KEY_SUB_TITLE, "o", "k", "(Lkw/h0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lao2/p$d;", "CarouselShow", "Lao2/p$e;", "MoreOffersClick", "recommendations_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ao2.o */
/* loaded from: classes2.dex */
public final class C4995o {

    /* compiled from: OffersRecommendationContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ao2.o$a */
    public static final class a implements Function5<InterfaceC2021k, Integer, C42759h, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<OffersRecommendationCarousel.Card> f27199d;

        /* renamed from: e */
        public final /* synthetic */ boolean f27200e;

        /* renamed from: f */
        public final /* synthetic */ Function1<AbstractC4997p, Unit> f27201f;

        /* JADX WARN: Multi-variable type inference failed */
        public a(List<OffersRecommendationCarousel.Card> list, boolean z14, Function1<? super AbstractC4997p, Unit> function1) {
            this.f27199d = list;
            this.f27200e = z14;
            this.f27201f = function1;
        }

        /* renamed from: a */
        public final void m23651a(InterfaceC2021k AdaptiveHeightScrollable, int i14, float f14, InterfaceC3048a interfaceC3048a, int i15) {
            int i16;
            Intrinsics.checkNotNullParameter(AdaptiveHeightScrollable, "$this$AdaptiveHeightScrollable");
            if ((i15 & 48) == 0) {
                i16 = (interfaceC3048a.mo12283y(i14) ? 32 : 16) | i15;
            } else {
                i16 = i15;
            }
            if ((i15 & 384) == 0) {
                i16 |= interfaceC3048a.mo12277w(f14) ? 256 : 128;
            }
            if ((i16 & 1169) == 1168 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1134421348, i16, -1, "com.eg.shareduicomponents.recommendations.productoffers.persoffersrecommendations.OffersRecommendationViewContainer.<anonymous>.<anonymous> (OffersRecommendationContainer.kt:120)");
            }
            OffersRecommendationCarousel.Card card = (OffersRecommendationCarousel.Card) CollectionsKt.m123365x0(this.f27199d, i14);
            if (card != null) {
                C4998p0.m23680W(card, this.f27200e, i14, f14, this.f27201f, interfaceC3048a, (i16 << 3) & 8064, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function5
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2021k interfaceC2021k, Integer num, C42759h c42759h, InterfaceC3048a interfaceC3048a, Integer num2) {
            m23651a(interfaceC2021k, num.intValue(), c42759h.m134769v(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: k */
    public static final void m23637k(final OffersRecommendationCarousel offersRecommendationCarousel, final Function1<? super AbstractC4997p, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Icon icon;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-540652034);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(offersRecommendationCarousel) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-540652034, i15, -1, "com.eg.shareduicomponents.recommendations.productoffers.persoffersrecommendations.MoreOffersRecommendationLink (OffersRecommendationContainer.kt:172)");
            }
            OffersRecommendationCarousel.MoreOffers moreOffers = offersRecommendationCarousel.getMoreOffers();
            if (moreOffers == null) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ao2.i
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C4995o.m23638l(offersRecommendationCarousel, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            final OffersRecommendationStandardLink offersRecommendationStandardLink = moreOffers.getOffersRecommendationStandardLink();
            String text = offersRecommendationStandardLink.getText();
            OffersRecommendationStandardLink.Icon icon2 = offersRecommendationStandardLink.getIcon();
            String token = (icon2 == null || (icon = icon2.getIcon()) == null) ? null : icon.getToken();
            interfaceC3048aMo12172C.mo12271u(-163190971);
            Integer numM195972m = token != null ? C62963h.m195972m(token, "icon__", interfaceC3048aMo12172C, 48, 0) : null;
            interfaceC3048aMo12172C.mo12262r();
            int iIntValue = numM195972m != null ? numM195972m.intValue() : C18515R.drawable.icon__arrow_forward;
            if (!StringsKt.m130339n0(text)) {
                AbstractC72106j.d dVar = new AbstractC72106j.d(text, EnumC72105i.valueOf(offersRecommendationStandardLink.getSize().name()), false, false, iIntValue, null, EnumC72099c.f289051e, 44, null);
                Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null), "Offers Recommendation Container MoreOffers Link");
                interfaceC3048aMo12172C.mo12271u(-163171015);
                boolean zMo12203Q = ((i15 & 112) == 32) | interfaceC3048aMo12172C.mo12203Q(offersRecommendationStandardLink);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: ao2.j
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C4995o.m23639m(function1, offersRecommendationStandardLink);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C18409b0.m45711a(dVar, modifierM15206a, (Function0) objMo12199O, false, interfaceC3048aMo12172C, AbstractC72106j.d.f289106l, 8);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: ao2.k
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C4995o.m23640n(offersRecommendationCarousel, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: l */
    public static final Unit m23638l(OffersRecommendationCarousel offersRecommendationCarousel, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m23637k(offersRecommendationCarousel, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m23639m(Function1 function1, OffersRecommendationStandardLink offersRecommendationStandardLink) {
        function1.invoke(new AbstractC4997p.e(offersRecommendationStandardLink.getAction()));
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m23640n(OffersRecommendationCarousel offersRecommendationCarousel, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m23637k(offersRecommendationCarousel, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:43:? A[RETURN, SYNTHETIC] */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m23641o(final java.lang.String r18, androidx.compose.p019ui.Modifier r19, androidx.compose.runtime.InterfaceC3048a r20, final int r21, final int r22) {
        /*
            r0 = r18
            r9 = r21
            r10 = r22
            r1 = -109459338(0xfffffffff979c876, float:-8.1059234E34)
            r2 = r20
            androidx.compose.runtime.a r6 = r2.mo12172C(r1)
            r2 = r10 & 1
            if (r2 == 0) goto L16
            r2 = r9 | 6
            goto L26
        L16:
            r2 = r9 & 6
            if (r2 != 0) goto L25
            boolean r2 = r6.mo12268t(r0)
            if (r2 == 0) goto L22
            r2 = 4
            goto L23
        L22:
            r2 = 2
        L23:
            r2 = r2 | r9
            goto L26
        L25:
            r2 = r9
        L26:
            r3 = r10 & 2
            if (r3 == 0) goto L2f
            r2 = r2 | 48
        L2c:
            r4 = r19
            goto L41
        L2f:
            r4 = r9 & 48
            if (r4 != 0) goto L2c
            r4 = r19
            boolean r5 = r6.mo12268t(r4)
            if (r5 == 0) goto L3e
            r5 = 32
            goto L40
        L3e:
            r5 = 16
        L40:
            r2 = r2 | r5
        L41:
            r5 = r2 & 19
            r7 = 18
            if (r5 != r7) goto L53
            boolean r5 = r6.mo12229d()
            if (r5 != 0) goto L4e
            goto L53
        L4e:
            r6.mo12256p()
            r2 = r4
            goto L94
        L53:
            if (r3 == 0) goto L58
            androidx.compose.ui.Modifier$Companion r3 = androidx.compose.p019ui.Modifier.INSTANCE
            goto L59
        L58:
            r3 = r4
        L59:
            boolean r4 = androidx.compose.runtime.C3049b.m12463J()
            if (r4 == 0) goto L65
            r4 = -1
            java.lang.String r5 = "com.eg.shareduicomponents.recommendations.productoffers.persoffersrecommendations.OffersRecommendationSubtitle (OffersRecommendationContainer.kt:157)"
            androidx.compose.runtime.C3049b.m12472S(r1, r2, r4, r5)
        L65:
            md3.a$c r11 = new md3.a$c
            md3.d r12 = md3.EnumC52076d.f208148e
            md3.c r13 = md3.EnumC52075c.f208135f
            r16 = 12
            r17 = 0
            r14 = 0
            r15 = 0
            r11.<init>(r12, r13, r14, r15, r16, r17)
            r1 = r2 & 14
            int r4 = md3.AbstractC52073a.c.f208127f
            int r4 = r4 << 3
            r1 = r1 | r4
            int r2 = r2 << 3
            r2 = r2 & 896(0x380, float:1.256E-42)
            r7 = r1 | r2
            r8 = 56
            r2 = r3
            r3 = 0
            r4 = 0
            r5 = 0
            r1 = r11
            com.expediagroup.egds.components.core.composables.C18465v0.m46468a(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            boolean r1 = androidx.compose.runtime.C3049b.m12463J()
            if (r1 == 0) goto L94
            androidx.compose.runtime.C3049b.m12471R()
        L94:
            n0.i2 r1 = r6.mo12181F()
            if (r1 == 0) goto La2
            ao2.n r3 = new ao2.n
            r3.<init>()
            r1.mo12535a(r3)
        La2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ao2.C4995o.m23641o(java.lang.String, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: p */
    public static final Unit m23642p(String str, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m23641o(str, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:46:? A[RETURN, SYNTHETIC] */
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m23643q(final java.lang.String r19, androidx.compose.p019ui.Modifier r20, androidx.compose.runtime.InterfaceC3048a r21, final int r22, final int r23) {
        /*
            r0 = r19
            r9 = r22
            r10 = r23
            r1 = 1498312690(0x594e6ff2, float:3.63168315E15)
            r2 = r21
            androidx.compose.runtime.a r6 = r2.mo12172C(r1)
            r2 = r10 & 1
            if (r2 == 0) goto L16
            r2 = r9 | 6
            goto L26
        L16:
            r2 = r9 & 6
            if (r2 != 0) goto L25
            boolean r2 = r6.mo12268t(r0)
            if (r2 == 0) goto L22
            r2 = 4
            goto L23
        L22:
            r2 = 2
        L23:
            r2 = r2 | r9
            goto L26
        L25:
            r2 = r9
        L26:
            r3 = r10 & 2
            if (r3 == 0) goto L2f
            r2 = r2 | 48
        L2c:
            r4 = r20
            goto L41
        L2f:
            r4 = r9 & 48
            if (r4 != 0) goto L2c
            r4 = r20
            boolean r5 = r6.mo12268t(r4)
            if (r5 == 0) goto L3e
            r5 = 32
            goto L40
        L3e:
            r5 = 16
        L40:
            r2 = r2 | r5
        L41:
            r5 = r2 & 19
            r7 = 18
            if (r5 != r7) goto L53
            boolean r5 = r6.mo12229d()
            if (r5 != 0) goto L4e
            goto L53
        L4e:
            r6.mo12256p()
            r11 = r4
            goto Lb6
        L53:
            if (r3 == 0) goto L59
            androidx.compose.ui.Modifier$Companion r3 = androidx.compose.p019ui.Modifier.INSTANCE
            r11 = r3
            goto L5a
        L59:
            r11 = r4
        L5a:
            boolean r3 = androidx.compose.runtime.C3049b.m12463J()
            if (r3 == 0) goto L66
            r3 = -1
            java.lang.String r4 = "com.eg.shareduicomponents.recommendations.productoffers.persoffersrecommendations.OffersRecommendationTitle (OffersRecommendationContainer.kt:142)"
            androidx.compose.runtime.C3049b.m12472S(r1, r2, r3, r4)
        L66:
            md3.a$e r12 = new md3.a$e
            md3.d r13 = md3.EnumC52076d.f208149f
            md3.c r14 = md3.EnumC52075c.f208135f
            r17 = 12
            r18 = 0
            r15 = 0
            r16 = 0
            r12.<init>(r13, r14, r15, r16, r17, r18)
            r1 = 673921477(0x282b39c5, float:9.504934E-15)
            r6.mo12271u(r1)
            java.lang.Object r1 = r6.mo12199O()
            androidx.compose.runtime.a$a r3 = androidx.compose.runtime.InterfaceC3048a.INSTANCE
            java.lang.Object r3 = r3.m12453a()
            if (r1 != r3) goto L90
            ao2.l r1 = new ao2.l
            r1.<init>()
            r6.mo12187I(r1)
        L90:
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            r6.mo12262r()
            r3 = 0
            r4 = 0
            r5 = 1
            androidx.compose.ui.Modifier r1 = p659v1.C77028m.m241498f(r11, r4, r1, r5, r3)
            r2 = r2 & 14
            int r3 = md3.AbstractC52073a.e.f208129f
            int r3 = r3 << 3
            r7 = r2 | r3
            r8 = 56
            r3 = 0
            r5 = 0
            r2 = r1
            r1 = r12
            com.expediagroup.egds.components.core.composables.C18465v0.m46468a(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            boolean r1 = androidx.compose.runtime.C3049b.m12463J()
            if (r1 == 0) goto Lb6
            androidx.compose.runtime.C3049b.m12471R()
        Lb6:
            n0.i2 r1 = r6.mo12181F()
            if (r1 == 0) goto Lc4
            ao2.m r2 = new ao2.m
            r2.<init>()
            r1.mo12535a(r2)
        Lc4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ao2.C4995o.m23643q(java.lang.String, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: r */
    public static final Unit m23644r(String str, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m23643q(str, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final Unit m23645s(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        AbstractC52077e.e eVar = AbstractC52077e.e.f208193b;
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0309  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0312  */
    /* JADX WARN: Removed duplicated region for block: B:119:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:120:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007b  */
    /* renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m23646t(final kw.OffersRecommendationCarousel r29, boolean r30, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super ao2.AbstractC4997p, kotlin.Unit> r31, androidx.compose.runtime.InterfaceC3048a r32, final int r33, final int r34) {
        /*
            Method dump skipped, instructions count: 805
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ao2.C4995o.m23646t(kw.h0, boolean, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: u */
    public static final Unit m23647u(OffersRecommendationCarousel offersRecommendationCarousel, boolean z14, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m23646t(offersRecommendationCarousel, z14, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final Unit m23648v(OffersRecommendationCarousel offersRecommendationCarousel, boolean z14, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m23646t(offersRecommendationCarousel, z14, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final Unit m23649w(OffersRecommendationCarousel offersRecommendationCarousel, Function1 function1) {
        OffersRecommendationCarousel.Impression impression = offersRecommendationCarousel.getImpression();
        if (impression != null) {
            function1.invoke(new AbstractC4997p.d(impression.getOffersRecommendationClientSideAnalytics()));
        }
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final Unit m23650x(OffersRecommendationCarousel offersRecommendationCarousel, boolean z14, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m23646t(offersRecommendationCarousel, z14, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
