package x92;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18409b0;
import com.expediagroup.egds.components.core.composables.C18452r;
import com.expediagroup.egds.tokens.C18518c;
import ge.EgdsStandardLink;
import java.util.List;
import ke.HttpURI;
import kotlin.C20520z;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KFunction;
import p390ku.InsurancePricePresentation;
import p390ku.InsurtechInfoSectionFragment;
import p390ku.InsurtechModuleHeading;
import p390ku.InsurtechStandardLinkListFragment;
import p390ku.UpfunnelInsurtechSpannableText;
import p716wu.InsurtechShoppingStaticCard;
import s92.C68096f;
import tc3.AbstractC72106j;
import tc3.EnumC72105i;
import y92.C85120d;

/* compiled from: InsurtechShoppingOffersStaticCard.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a!\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a!\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\b\u0010\u0006\u001a#\u0010\r\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0001¢\u0006\u0004\b\r\u0010\u000e\u001a\u001d\u0010\u0012\u001a\u00020\u00042\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0003¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u001d\u0010\u0016\u001a\u00020\u00042\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u000fH\u0003¢\u0006\u0004\b\u0016\u0010\u0013\u001a#\u0010\u001b\u001a\u00020\u00042\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0001¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001f²\u0006\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lwu/h0;", "data", "Landroidx/compose/ui/Modifier;", "modifier", "", "h", "(Lwu/h0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "carouselData", "n", "Lku/x3;", "insurtechModuleHeading", "Lku/e;", "pricePresentation", "l", "(Lku/x3;Lku/e;Landroidx/compose/runtime/a;II)V", "", "Lwu/h0$c;", "contentList", "p", "(Ljava/util/List;Landroidx/compose/runtime/a;I)V", "Lwu/h0$d;", "staticCardFooter", "j", "Lku/hc;", "upfunnelInsurtechSpannableText", "Lku/l9;", "insurtechStandardLinkListFragment", "r", "(Lku/hc;Lku/l9;Landroidx/compose/runtime/a;I)V", "", "webViewUrl", "insurtech_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: x92.v */
/* loaded from: classes19.dex */
public final class C81892v {

    /* compiled from: InsurtechShoppingOffersStaticCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: x92.v$a */
    public static final class a implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InsurtechShoppingStaticCard f338712d;

        public a(InsurtechShoppingStaticCard insurtechShoppingStaticCard) {
            this.f338712d = insurtechShoppingStaticCard;
        }

        /* renamed from: a */
        public final void m259355a(InterfaceC2006f1 paddingValues, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(paddingValues, "paddingValues");
            if ((i14 & 6) == 0) {
                i14 |= interfaceC3048a.mo12268t(paddingValues) ? 4 : 2;
            }
            if ((i14 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1319424300, i14, -1, "com.eg.shareduicomponents.insurtech.internal.insurtechShoppingOffers.InsurtechShoppingOffersStaticCard.<anonymous> (InsurtechShoppingOffersStaticCard.kt:68)");
            }
            C81892v.m259342n(this.f338712d, C1998d1.m7347j(Modifier.INSTANCE, paddingValues), interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m259355a(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: InsurtechShoppingOffersStaticCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: x92.v$b */
    public /* synthetic */ class b extends FunctionReferenceImpl implements Function1<String, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<String> f338713d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC53449i1<String> interfaceC53449i1) {
            super(1, Intrinsics.Kotlin.class, "openWebView", "ShoppingOffersStaticCardSpannableComponent$openWebView(Landroidx/compose/runtime/MutableState;Ljava/lang/String;)V", 0);
            this.f338713d = interfaceC53449i1;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            invoke2(str);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(String p04) {
            Intrinsics.checkNotNullParameter(p04, "p0");
            C81892v.m259352x(this.f338713d, p04);
        }
    }

    /* compiled from: InsurtechShoppingOffersStaticCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: x92.v$c */
    public /* synthetic */ class c extends FunctionReferenceImpl implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<String> f338714d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(InterfaceC53449i1<String> interfaceC53449i1) {
            super(0, Intrinsics.Kotlin.class, "closeWebView", "ShoppingOffersStaticCardSpannableComponent$closeWebView(Landroidx/compose/runtime/MutableState;)V", 0);
            this.f338714d = interfaceC53449i1;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            C81892v.m259347s(this.f338714d);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:43:? A[RETURN, SYNTHETIC] */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m259336h(@org.jetbrains.annotations.NotNull final p716wu.InsurtechShoppingStaticCard r20, androidx.compose.p019ui.Modifier r21, androidx.compose.runtime.InterfaceC3048a r22, final int r23, final int r24) {
        /*
            r0 = r20
            r1 = r23
            r2 = r24
            java.lang.String r3 = "data"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r3)
            r3 = -1695801298(0xffffffff9aec202e, float:-9.76593E-23)
            r4 = r22
            androidx.compose.runtime.a r15 = r4.mo12172C(r3)
            r4 = r2 & 1
            if (r4 == 0) goto L1b
            r4 = r1 | 6
            goto L2b
        L1b:
            r4 = r1 & 6
            if (r4 != 0) goto L2a
            boolean r4 = r15.mo12203Q(r0)
            if (r4 == 0) goto L27
            r4 = 4
            goto L28
        L27:
            r4 = 2
        L28:
            r4 = r4 | r1
            goto L2b
        L2a:
            r4 = r1
        L2b:
            r5 = r2 & 2
            if (r5 == 0) goto L34
            r4 = r4 | 48
        L31:
            r6 = r21
            goto L46
        L34:
            r6 = r1 & 48
            if (r6 != 0) goto L31
            r6 = r21
            boolean r7 = r15.mo12268t(r6)
            if (r7 == 0) goto L43
            r7 = 32
            goto L45
        L43:
            r7 = 16
        L45:
            r4 = r4 | r7
        L46:
            r7 = r4 & 19
            r8 = 18
            if (r7 != r8) goto L58
            boolean r7 = r15.mo12229d()
            if (r7 != 0) goto L53
            goto L58
        L53:
            r15.mo12256p()
            r3 = r6
            goto La5
        L58:
            if (r5 == 0) goto L5d
            androidx.compose.ui.Modifier$Companion r5 = androidx.compose.p019ui.Modifier.INSTANCE
            goto L5e
        L5d:
            r5 = r6
        L5e:
            boolean r6 = androidx.compose.runtime.C3049b.m12463J()
            if (r6 == 0) goto L6a
            r6 = -1
            java.lang.String r7 = "com.eg.shareduicomponents.insurtech.internal.insurtechShoppingOffers.InsurtechShoppingOffersStaticCard (InsurtechShoppingOffersStaticCard.kt:61)"
            androidx.compose.runtime.C3049b.m12472S(r3, r4, r6, r7)
        L6a:
            java.lang.String r3 = "InsurtechShoppingOffersStaticCard"
            androidx.compose.ui.Modifier r3 = androidx.compose.p019ui.platform.C3519q2.m15206a(r5, r3)
            r4 = 0
            r6 = 0
            r7 = 1
            androidx.compose.ui.Modifier r3 = androidx.compose.foundation.layout.C2043r1.m7571f(r3, r4, r7, r6)
            x92.v$a r4 = new x92.v$a
            r4.<init>(r0)
            r6 = 54
            r8 = 1319424300(0x4ea4d12c, float:1.38258586E9)
            v0.a r14 = p658v0.C76975c.m241308e(r8, r7, r4, r15, r6)
            r17 = 6
            r18 = 1020(0x3fc, float:1.43E-42)
            r4 = 1
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r16 = 6
            r19 = r5
            r5 = r3
            r3 = r19
            com.expediagroup.egds.components.core.composables.C18436j.m46020j(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            boolean r4 = androidx.compose.runtime.C3049b.m12463J()
            if (r4 == 0) goto La5
            androidx.compose.runtime.C3049b.m12471R()
        La5:
            n0.i2 r4 = r15.mo12181F()
            if (r4 == 0) goto Lb3
            x92.q r5 = new x92.q
            r5.<init>()
            r4.mo12535a(r5)
        Lb3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: x92.C81892v.m259336h(wu.h0, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: i */
    public static final Unit m259337i(InsurtechShoppingStaticCard insurtechShoppingStaticCard, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m259336h(insurtechShoppingStaticCard, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final void m259338j(final List<InsurtechShoppingStaticCard.StaticCardFooter> list, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(986771477);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(986771477, i15, -1, "com.eg.shareduicomponents.insurtech.internal.insurtechShoppingOffers.InsurtechShoppingOffersStaticCardFooter (InsurtechShoppingOffersStaticCard.kt:147)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(companion, "InsurtechShoppingOffersStaticCardFooter");
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            Modifier modifierM7573h = C2043r1.m7573h(C2043r1.m7561E(modifierM15206a, companion2.m12798a(), false, 2, null), 0.0f, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), companion2.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7573h);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            C18452r.m46347a(C1998d1.m7352o(companion, 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b), 7, null), interfaceC3048aMo12172C, 0);
            InsurtechShoppingStaticCard.StaticCardFooter staticCardFooter = (InsurtechShoppingStaticCard.StaticCardFooter) CollectionsKt.firstOrNull(list);
            InsurtechInfoSectionFragment insurtechInfoSectionFragment = staticCardFooter != null ? staticCardFooter.getInsurtechInfoSectionFragment() : null;
            interfaceC3048aMo12172C.mo12271u(-1359126188);
            if (insurtechInfoSectionFragment != null) {
                UpfunnelInsurtechSpannableText upfunnelInsurtechSpannableText = insurtechInfoSectionFragment.getText().getUpfunnelInsurtechSpannableText();
                InsurtechInfoSectionFragment.Links links = insurtechInfoSectionFragment.getLinks();
                m259346r(upfunnelInsurtechSpannableText, links != null ? links.getInsurtechStandardLinkListFragment() : null, interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: x92.u
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C81892v.m259339k(list, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: k */
    public static final Unit m259339k(List list, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m259338j(list, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:72:? A[RETURN, SYNTHETIC] */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m259340l(@org.jetbrains.annotations.NotNull final p390ku.InsurtechModuleHeading r23, p390ku.InsurancePricePresentation r24, androidx.compose.runtime.InterfaceC3048a r25, final int r26, final int r27) {
        /*
            Method dump skipped, instructions count: 535
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: x92.C81892v.m259340l(ku.x3, ku.e, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: m */
    public static final Unit m259341m(InsurtechModuleHeading insurtechModuleHeading, InsurancePricePresentation insurancePricePresentation, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m259340l(insurtechModuleHeading, insurancePricePresentation, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final void m259342n(final InsurtechShoppingStaticCard insurtechShoppingStaticCard, final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1234988592);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(insurtechShoppingStaticCard) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1234988592, i16, -1, "com.eg.shareduicomponents.insurtech.internal.insurtechShoppingOffers.ShoppingOffersStaticCardContent (InsurtechShoppingOffersStaticCard.kt:79)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(modifier, "InsurtechShoppingOffersStaticCardContent");
            C18518c c18518c = C18518c.f60317a;
            int i18 = C18518c.f60318b;
            Modifier modifierM7348k = C1998d1.m7348k(modifierM15206a, c18518c.m48517z5(interfaceC3048aMo12172C, i18));
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7348k);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            InsurtechShoppingStaticCard.StaticCardHeading staticCardHeading = insurtechShoppingStaticCard.getStaticCardHeading();
            InsurtechModuleHeading insurtechModuleHeading = staticCardHeading != null ? staticCardHeading.getInsurtechModuleHeading() : null;
            interfaceC3048aMo12172C.mo12271u(-683409258);
            if (insurtechModuleHeading != null) {
                InsurtechShoppingStaticCard.Price price = insurtechShoppingStaticCard.getPrice();
                m259340l(insurtechModuleHeading, price != null ? price.getInsurancePricePresentation() : null, interfaceC3048aMo12172C, 0, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, c18518c.m48144E5(interfaceC3048aMo12172C, i18)), interfaceC3048aMo12172C, 0);
            List<InsurtechShoppingStaticCard.StaticCardContent> listM255940d = insurtechShoppingStaticCard.m255940d();
            interfaceC3048aMo12172C.mo12271u(-683399461);
            if (listM255940d != null) {
                m259344p(listM255940d, interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            List<InsurtechShoppingStaticCard.StaticCardFooter> listM255941e = insurtechShoppingStaticCard.m255941e();
            interfaceC3048aMo12172C.mo12271u(-683396533);
            if (listM255941e != null) {
                m259338j(insurtechShoppingStaticCard.m255941e(), interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: x92.r
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C81892v.m259343o(insurtechShoppingStaticCard, modifier, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: o */
    public static final Unit m259343o(InsurtechShoppingStaticCard insurtechShoppingStaticCard, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m259342n(insurtechShoppingStaticCard, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final void m259344p(final List<InsurtechShoppingStaticCard.StaticCardContent> list, InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1317714921);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i14 : i14;
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1317714921, i15, -1, "com.eg.shareduicomponents.insurtech.internal.insurtechShoppingOffers.ShoppingOffersStaticCardContentSection (InsurtechShoppingOffersStaticCard.kt:132)");
            }
            if (!list.isEmpty()) {
                for (InsurtechShoppingStaticCard.StaticCardContent staticCardContent : list) {
                    interfaceC3048aMo12172C.mo12271u(1034228143);
                    C81883m.m259292F(staticCardContent.getInsurtechBenefitSection(), false, interfaceC3048aMo12172C, 0, 2);
                    interfaceC3048aMo12172C.mo12262r();
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: x92.s
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C81892v.m259345q(list, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: q */
    public static final Unit m259345q(List list, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m259344p(list, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final void m259346r(UpfunnelInsurtechSpannableText upfunnelInsurtechSpannableText, final InsurtechStandardLinkListFragment insurtechStandardLinkListFragment, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        int i16;
        C20520z c20520z;
        InterfaceC53449i1 interfaceC53449i1;
        List<InsurtechStandardLinkListFragment.Link> listM132283a;
        InsurtechStandardLinkListFragment.Link link;
        final UpfunnelInsurtechSpannableText upfunnelInsurtechSpannableText2 = upfunnelInsurtechSpannableText;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(179763853);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(upfunnelInsurtechSpannableText2) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(insurtechStandardLinkListFragment) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(179763853, i15, -1, "com.eg.shareduicomponents.insurtech.internal.insurtechShoppingOffers.ShoppingOffersStaticCardSpannableComponent (InsurtechShoppingOffersStaticCard.kt:168)");
            }
            final Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            interfaceC3048aMo12172C.mo12271u(-906322225);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(null, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-906319616);
            C20520z c20520z2 = new C20520z();
            int i17 = C20520z.f70476c;
            c20520z2.m59846d(interfaceC3048aMo12172C, i17);
            interfaceC3048aMo12172C.mo12262r();
            InterfaceC3070c.b bVarM12808k = InterfaceC3070c.INSTANCE.m12808k();
            Modifier.Companion companion2 = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), bVarM12808k, interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion2);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            interfaceC3048aMo12172C.mo12271u(-1403108226);
            if (upfunnelInsurtechSpannableText == null) {
                upfunnelInsurtechSpannableText2 = upfunnelInsurtechSpannableText;
            } else {
                int i18 = i15;
                EnumC72105i enumC72105i = EnumC72105i.f289076g;
                interfaceC3048aMo12172C.mo12271u(501961625);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O2 == companion.m12453a()) {
                    objMo12199O2 = new b(interfaceC53449i12);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                int i19 = (i18 & 14) | 3456;
                upfunnelInsurtechSpannableText2 = upfunnelInsurtechSpannableText;
                C85120d.m267624d(upfunnelInsurtechSpannableText2, null, enumC72105i, (Function1) ((KFunction) objMo12199O2), interfaceC3048aMo12172C, i19, 2);
            }
            interfaceC3048aMo12172C.mo12262r();
            final EgdsStandardLink egdsStandardLink = (insurtechStandardLinkListFragment == null || (listM132283a = insurtechStandardLinkListFragment.m132283a()) == null || (link = (InsurtechStandardLinkListFragment.Link) CollectionsKt.firstOrNull(listM132283a)) == null) ? null : link.getEgdsStandardLink();
            interfaceC3048aMo12172C.mo12271u(-1403097376);
            if (egdsStandardLink == null) {
                interfaceC53449i1 = interfaceC53449i12;
                c20520z = c20520z2;
                i16 = i17;
            } else {
                Modifier modifierM7352o = C1998d1.m7352o(C3519q2.m15206a(companion2, "shopping offer standard link"), 0.0f, C18518c.f60317a.m48469t5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null);
                AbstractC72106j.c cVar = new AbstractC72106j.c(egdsStandardLink.getText(), EnumC72105i.f289076g, false, true, 0.0f, 0, null, 116, null);
                interfaceC3048aMo12172C.mo12271u(501978582);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(egdsStandardLink) | interfaceC3048aMo12172C.mo12203Q(context);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O3 == companion.m12453a()) {
                    objMo12199O3 = new Function0() { // from class: x92.o
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C81892v.m259350v(egdsStandardLink, context);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                interfaceC3048aMo12172C.mo12262r();
                i16 = i17;
                c20520z = c20520z2;
                interfaceC53449i1 = interfaceC53449i12;
                C18409b0.m45711a(cVar, modifierM7352o, (Function0) objMo12199O3, false, interfaceC3048aMo12172C, AbstractC72106j.c.f289105k, 8);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            String strM259348t = m259348t(interfaceC53449i1);
            if (strM259348t != null) {
                interfaceC3048aMo12172C.mo12271u(-1403071493);
                Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O4 == companion.m12453a()) {
                    objMo12199O4 = new c(interfaceC53449i1);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O4);
                }
                interfaceC3048aMo12172C.mo12262r();
                C68096f.m213731o(strM259348t, c20520z, (Function0) ((KFunction) objMo12199O4), interfaceC3048aMo12172C, (i16 << 3) | 384);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: x92.p
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C81892v.m259351w(upfunnelInsurtechSpannableText2, insurtechStandardLinkListFragment, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: s */
    public static final void m259347s(InterfaceC53449i1<String> interfaceC53449i1) {
        m259349u(interfaceC53449i1, null);
    }

    /* renamed from: t */
    public static final String m259348t(InterfaceC53449i1<String> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: u */
    public static final void m259349u(InterfaceC53449i1<String> interfaceC53449i1, String str) {
        interfaceC53449i1.setValue(str);
    }

    /* renamed from: v */
    public static final Unit m259350v(EgdsStandardLink egdsStandardLink, Context context) {
        String value;
        HttpURI httpURI = egdsStandardLink.getLinkAction().getUiLinkAction().getResource().getUri().getHttpURI();
        if (httpURI != null && (value = httpURI.getValue()) != null) {
            context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(value)));
        }
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final Unit m259351w(UpfunnelInsurtechSpannableText upfunnelInsurtechSpannableText, InsurtechStandardLinkListFragment insurtechStandardLinkListFragment, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m259346r(upfunnelInsurtechSpannableText, insurtechStandardLinkListFragment, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final void m259352x(InterfaceC53449i1<String> interfaceC53449i1, String str) {
        m259349u(interfaceC53449i1, str);
    }
}
