package hn2;

import android.content.res.Resources;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.cars.utils.Navigation;
import com.expediagroup.egds.components.core.composables.C18462u;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import f00.ReviewSectionFragment;
import ge.EgdsExpandoPeekFragment;
import java.util.ArrayList;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import md0.bm0;
import oc3.ExpandoPeekLink;
import okhttp3.internal.p482ws.WebSocketProtocol;
import p658v0.C76975c;
import p658v0.InterfaceC76973a;
import p723x0.C81225c;
import rz2.C66903q;
import sb1.SeeLessSelected;
import tc3.EnumC72105i;
import tz2.C74592x;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import ub1.Event;
import ub1.Experience;
import ub1.SeeMoreSelected;
import ye3.C85325a;
import ze3.EnumC87178c;
import ze3.SearchHighlightData;
import ze3.SearchHighlightDataItem;

/* compiled from: ProductReviewItemText.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a5\u0010\t\u001a\u00020\b2\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0001¢\u0006\u0004\b\t\u0010\n\u001a)\u0010\u000f\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0000H\u0002¢\u0006\u0004\b\u000f\u0010\u0010\u001a1\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0011H\u0003¢\u0006\u0004\b\u0013\u0010\u0014\u001a!\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0012\u001a\u00020\u0011H\u0003¢\u0006\u0004\b\u0015\u0010\u0016\u001a#\u0010\u0019\u001a\u00020\u00042\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0013\u0010\u001c\u001a\u00020\u001b*\u00020\u0006H\u0002¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"", TextNodeElement.JSON_PROPERTY_TEXT, "Lf00/a1;", Navigation.NAV_CUSTOMER_RECOMMENDATION, "", "showTranslation", "Lf00/a1$b;", "highlightedText", "", "i", "(Ljava/lang/String;Lf00/a1;ZLf00/a1$b;Landroidx/compose/runtime/a;I)V", "expanded", "Ltz2/v;", "tracking", "payload", "t", "(ZLtz2/v;Ljava/lang/String;)V", "", "maxLines", "g", "(ZLf00/a1$b;Ljava/lang/String;ILandroidx/compose/runtime/a;I)V", "o", "(Ljava/lang/String;ILandroidx/compose/runtime/a;II)V", "Lge/m3;", "expando", "s", "(Ljava/lang/String;Lge/m3;)Z", "Lze3/a;", "r", "(Lf00/a1$b;)Lze3/a;", "product_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: hn2.v */
/* loaded from: classes2.dex */
public final class C32488v {

    /* compiled from: ProductReviewItemText.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hn2.v$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f122137d;

        /* renamed from: e */
        public final /* synthetic */ ReviewSectionFragment.HighlightedText f122138e;

        /* renamed from: f */
        public final /* synthetic */ String f122139f;

        public a(boolean z14, ReviewSectionFragment.HighlightedText highlightedText, String str) {
            this.f122137d = z14;
            this.f122138e = highlightedText;
            this.f122139f = str;
        }

        /* renamed from: a */
        public final void m96162a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1632154736, i14, -1, "com.eg.shareduicomponents.product.reviewDetails.reviewslist.views.ProductReviewItemText.<anonymous> (ProductReviewItemText.kt:77)");
            }
            C32488v.m96151j(this.f122137d, this.f122138e, this.f122139f, 3, interfaceC3048a, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m96162a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ProductReviewItemText.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hn2.v$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f122140d;

        /* renamed from: e */
        public final /* synthetic */ ReviewSectionFragment.HighlightedText f122141e;

        /* renamed from: f */
        public final /* synthetic */ String f122142f;

        public b(boolean z14, ReviewSectionFragment.HighlightedText highlightedText, String str) {
            this.f122140d = z14;
            this.f122141e = highlightedText;
            this.f122142f = str;
        }

        /* renamed from: a */
        public final void m96163a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-161314158, i14, -1, "com.eg.shareduicomponents.product.reviewDetails.reviewslist.views.ProductReviewItemText.<anonymous> (ProductReviewItemText.kt:79)");
            }
            C32488v.m96151j(this.f122140d, this.f122141e, this.f122142f, Integer.MAX_VALUE, interfaceC3048a, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m96163a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: g */
    public static final void m96148g(final boolean z14, final ReviewSectionFragment.HighlightedText highlightedText, final String str, int i14, InterfaceC3048a interfaceC3048a, final int i15) {
        int i16;
        int i17;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-774344493);
        if ((i15 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12274v(z14) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(highlightedText) ? 32 : 16;
        }
        if ((i15 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(str) ? 256 : 128;
        }
        if ((i15 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12283y(i14) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            i17 = i14;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-774344493, i16, -1, "com.eg.shareduicomponents.product.reviewDetails.reviewslist.views.ProductReviewHighlightedOrPlainText (ProductReviewItemText.kt:112)");
            }
            if (z14 || highlightedText == null) {
                i17 = i14;
                interfaceC3048aMo12172C.mo12271u(-162856598);
                m96156o(str, i17, interfaceC3048aMo12172C, (i16 >> 6) & WebSocketProtocol.PAYLOAD_SHORT, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-163016620);
                i17 = i14;
                C85325a.m268122a(m96159r(highlightedText), null, i17, interfaceC3048aMo12172C, SearchHighlightData.f360858b | ((i16 >> 3) & 896), 2);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            final int i18 = i17;
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hn2.u
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C32488v.m96149h(z14, highlightedText, str, i18, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: h */
    public static final Unit m96149h(boolean z14, ReviewSectionFragment.HighlightedText highlightedText, String str, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m96148g(z14, highlightedText, str, i14, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final void m96150i(final String str, final ReviewSectionFragment reviewSectionFragment, final boolean z14, final ReviewSectionFragment.HighlightedText highlightedText, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        EgdsExpandoPeekFragment egdsExpandoPeekFragment;
        EgdsExpandoPeekFragment egdsExpandoPeekFragment2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(249623876);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(reviewSectionFragment) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(highlightedText) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(249623876, i15, -1, "com.eg.shareduicomponents.product.reviewDetails.reviewslist.views.ProductReviewItemText (ProductReviewItemText.kt:36)");
            }
            if (str == null || StringsKt.m130339n0(str)) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hn2.q
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C32488v.m96152k(str, reviewSectionFragment, z14, highlightedText, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            ReviewSectionFragment.Expando expando = reviewSectionFragment != null ? reviewSectionFragment.getExpando() : null;
            boolean zM96160s = m96160s(str, expando != null ? expando.getEgdsExpandoPeekFragment() : null);
            Object[] objArr = new Object[0];
            interfaceC3048aMo12172C.mo12271u(-1574721592);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new Function0() { // from class: hn2.r
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C32488v.m96153l();
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) C81225c.m256795d(objArr, null, null, (Function0) objMo12199O, interfaceC3048aMo12172C, 3072, 6);
            final InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            boolean zBooleanValue = ((Boolean) interfaceC53449i1.getValue()).booleanValue();
            EnumC72105i enumC72105i = EnumC72105i.f289076g;
            String expandedLabel = (expando == null || (egdsExpandoPeekFragment2 = expando.getEgdsExpandoPeekFragment()) == null) ? null : egdsExpandoPeekFragment2.getExpandedLabel();
            String str2 = expandedLabel == null ? "" : expandedLabel;
            String collapsedLabel = (expando == null || (egdsExpandoPeekFragment = expando.getEgdsExpandoPeekFragment()) == null) ? null : egdsExpandoPeekFragment.getCollapsedLabel();
            ExpandoPeekLink expandoPeekLink = new ExpandoPeekLink(enumC72105i, str2, collapsedLabel == null ? "" : collapsedLabel, null, null, 24, null);
            interfaceC3048aMo12172C.mo12271u(-1574685562);
            InterfaceC76973a interfaceC76973aM241308e = zM96160s ? C76975c.m241308e(-1632154736, true, new a(z14, highlightedText, str), interfaceC3048aMo12172C, 54) : null;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1574698752);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(interfaceC53449i1) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a) | interfaceC3048aMo12172C.mo12203Q(reviewSectionFragment);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function1() { // from class: hn2.s
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C32488v.m96154m(interfaceC53449i1, interfaceC74590vM234673a, reviewSectionFragment, ((Boolean) obj).booleanValue());
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18462u.m46436c(zBooleanValue, (Function1) objMo12199O2, expandoPeekLink, false, true, interfaceC76973aM241308e, C76975c.m241308e(-161314158, true, new b(z14, highlightedText, str), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, (ExpandoPeekLink.f227343f << 6) | 1600512, 0);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            if (!zM96160s) {
                C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: hn2.t
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C32488v.m96155n(str, reviewSectionFragment, z14, highlightedText, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: j */
    public static final void m96151j(boolean z14, ReviewSectionFragment.HighlightedText highlightedText, String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        interfaceC3048a.mo12271u(357941392);
        if (C3049b.m12463J()) {
            C3049b.m12472S(357941392, i15, -1, "com.eg.shareduicomponents.product.reviewDetails.reviewslist.views.ProductReviewItemText.Content (ProductReviewItemText.kt:47)");
        }
        m96148g(z14, highlightedText, str, i14, interfaceC3048a, (i15 << 9) & 7168);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }

    /* renamed from: k */
    public static final Unit m96152k(String str, ReviewSectionFragment reviewSectionFragment, boolean z14, ReviewSectionFragment.HighlightedText highlightedText, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m96150i(str, reviewSectionFragment, z14, highlightedText, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final InterfaceC53449i1 m96153l() {
        return C53513x2.m167685f(Boolean.FALSE, null, 2, null);
    }

    /* renamed from: m */
    public static final Unit m96154m(InterfaceC53449i1 interfaceC53449i1, InterfaceC74590v interfaceC74590v, ReviewSectionFragment reviewSectionFragment, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
        String collapseAnalytics = null;
        if (z14) {
            if (reviewSectionFragment != null) {
                collapseAnalytics = reviewSectionFragment.getExpandAnalytics();
            }
        } else if (reviewSectionFragment != null) {
            collapseAnalytics = reviewSectionFragment.getCollapseAnalytics();
        }
        m96161t(z14, interfaceC74590v, collapseAnalytics);
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m96155n(String str, ReviewSectionFragment reviewSectionFragment, boolean z14, ReviewSectionFragment.HighlightedText highlightedText, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m96150i(str, reviewSectionFragment, z14, highlightedText, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:42:? A[RETURN, SYNTHETIC] */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m96156o(final java.lang.String r18, int r19, androidx.compose.runtime.InterfaceC3048a r20, final int r21, final int r22) {
        /*
            r0 = r18
            r9 = r21
            r10 = r22
            r1 = 1101048525(0x41a0aacd, float:20.083399)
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
            boolean r5 = r6.mo12283y(r4)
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
            if (r5 != r7) goto L52
            boolean r5 = r6.mo12229d()
            if (r5 != 0) goto L4e
            goto L52
        L4e:
            r6.mo12256p()
            goto La1
        L52:
            if (r3 == 0) goto L58
            r3 = 2147483647(0x7fffffff, float:NaN)
            r4 = r3
        L58:
            boolean r3 = androidx.compose.runtime.C3049b.m12463J()
            if (r3 == 0) goto L64
            r3 = -1
            java.lang.String r5 = "com.eg.shareduicomponents.product.reviewDetails.reviewslist.views.ProductReviewTextPlain (ProductReviewItemText.kt:127)"
            androidx.compose.runtime.C3049b.m12472S(r1, r2, r3, r5)
        L64:
            md3.a$c r11 = new md3.a$c
            r16 = 15
            r17 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r11.<init>(r12, r13, r14, r15, r16, r17)
            androidx.compose.ui.Modifier$Companion r1 = androidx.compose.p019ui.Modifier.INSTANCE
            java.lang.String r3 = "REVIEW_TEXT_PLAIN"
            androidx.compose.ui.Modifier r1 = androidx.compose.p019ui.platform.C3519q2.m15206a(r1, r3)
            i2.t$a r3 = p307i2.C33529t.INSTANCE
            int r3 = r3.m99604b()
            r5 = r2 & 14
            r5 = r5 | 3456(0xd80, float:4.843E-42)
            int r7 = md3.AbstractC52073a.c.f208127f
            int r7 = r7 << 3
            r5 = r5 | r7
            int r2 = r2 << 9
            r7 = 57344(0xe000, float:8.0356E-41)
            r2 = r2 & r7
            r7 = r5 | r2
            r8 = 32
            r5 = 0
            r2 = r1
            r1 = r11
            com.expediagroup.egds.components.core.composables.C18465v0.m46468a(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            boolean r1 = androidx.compose.runtime.C3049b.m12463J()
            if (r1 == 0) goto La1
            androidx.compose.runtime.C3049b.m12471R()
        La1:
            n0.i2 r1 = r6.mo12181F()
            if (r1 == 0) goto Laf
            hn2.p r2 = new hn2.p
            r2.<init>()
            r1.mo12535a(r2)
        Laf:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: hn2.C32488v.m96156o(java.lang.String, int, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: p */
    public static final Unit m96157p(String str, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m96156o(str, i14, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final SearchHighlightData m96159r(ReviewSectionFragment.HighlightedText highlightedText) {
        String text;
        ArrayList arrayList = new ArrayList();
        for (ReviewSectionFragment.InlineContent inlineContent : highlightedText.m77522a()) {
            ReviewSectionFragment.OnEGDSPlainText onEGDSPlainText = inlineContent.getOnEGDSPlainText();
            ReviewSectionFragment.OnEGDSStylizedText onEGDSStylizedText = null;
            if (onEGDSPlainText != null && (text = onEGDSPlainText.getText()) != null) {
                if (StringsKt.m130339n0(text)) {
                    text = null;
                }
                if (text != null) {
                    arrayList.add(new SearchHighlightDataItem(text, null, 2, null));
                }
            }
            ReviewSectionFragment.OnEGDSStylizedText onEGDSStylizedText2 = inlineContent.getOnEGDSStylizedText();
            if (onEGDSStylizedText2 != null) {
                if (!StringsKt.m130339n0(onEGDSStylizedText2.getText()) && onEGDSStylizedText2.getDecorative() == bm0.f188608g) {
                    onEGDSStylizedText = onEGDSStylizedText2;
                }
                if (onEGDSStylizedText != null) {
                    arrayList.add(new SearchHighlightDataItem(onEGDSStylizedText.getText(), EnumC87178c.f360863e));
                }
            }
        }
        return new SearchHighlightData(arrayList);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x003a  */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean m96160s(java.lang.String r6, ge.EgdsExpandoPeekFragment r7) {
        /*
            r0 = 200(0xc8, float:2.8E-43)
            float r0 = (float) r0
            r1 = 0
            if (r6 == 0) goto Lf
            int r6 = r6.length()
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            goto L10
        Lf:
            r6 = r1
        L10:
            int r6 = mn2.C52638a.m165377e(r6)
            float r6 = (float) r6
            float r0 = r0 / r6
            if (r7 == 0) goto L1d
            java.lang.String r6 = r7.getCollapsedLabel()
            goto L1e
        L1d:
            r6 = r1
        L1e:
            r2 = 0
            r3 = 1
            if (r6 == 0) goto L3a
            int r6 = r6.length()
            if (r6 != 0) goto L29
            goto L3a
        L29:
            if (r7 == 0) goto L2f
            java.lang.String r1 = r7.getExpandedLabel()
        L2f:
            if (r1 == 0) goto L3a
            int r6 = r1.length()
            if (r6 != 0) goto L38
            goto L3a
        L38:
            r6 = r3
            goto L3b
        L3a:
            r6 = r2
        L3b:
            double r0 = (double) r0
            r4 = 4605831338911806259(0x3feb333333333333, double:0.85)
            int r7 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r7 >= 0) goto L48
            if (r6 == 0) goto L48
            return r3
        L48:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: hn2.C32488v.m96160s(java.lang.String, ge.m3):boolean");
    }

    /* renamed from: t */
    public static final void m96161t(boolean z14, InterfaceC74590v interfaceC74590v, String str) {
        interfaceC74590v.track(z14 ? SeeMoreSelected.INSTANCE.m236534a(new Event(null, null, null, null, 15, null), new Experience("Product Details")).m236533a() : SeeLessSelected.INSTANCE.m213868a(new sb1.Event(null, null, null, null, 15, null), new sb1.Experience("Product Details")).m213867a(), str);
    }
}
