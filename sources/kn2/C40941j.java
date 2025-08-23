package kn2;

import android.content.res.Resources;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bm2.C6738a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.EGDSTypographyAttributes;
import com.expediagroup.egds.tokens.C18518c;
import du3.C23268a;
import ge.EgdsBulletedList;
import io.ably.lib.transport.Defaults;
import java.util.List;
import ke.ClientSideImpressionEventAnalytics;
import ke.Mark;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import ma.AbstractC46506w0;
import ma.InterfaceC46510y0;
import md0.ContextInput;
import md0.ProductIdentifierInput;
import md0.PropertySearchCriteriaInput;
import md0.uh1;
import md3.AbstractC52073a;
import md3.AbstractC52077e;
import n00.ProductReviewSummaryQuery;
import oq1.C58214b;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import qr1.C62959d;
import qr1.C62963h;
import qr1.C62970o;
import qr1.C62974s;
import rz2.C66892f0;
import rz2.C66903q;
import sb3.EGDSCardAttributes;
import sb3.EGDSCardContent;
import sb3.EnumC68177b;
import sb3.EnumC68178c;
import sl2.C69265n;
import tz2.AbstractC74583o;
import tz2.C74592x;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uz2.AbstractC76863d;
import vz2.AbstractC78634e;
import xv3.InterfaceC84103o0;

/* compiled from: ReviewSummary.kt */
@Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aI\u0010\f\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n\u0018\u00010\t2\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\f\u0010\r\u001a%\u0010\u0010\u001a\u00020\u000f2\u0014\u0010\u000e\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n\u0018\u00010\tH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0019\u0010\u0014\u001a\u00020\u000f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0001¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0017\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u0016H\u0003¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0015\u0010\u001c\u001a\u00020\u001b*\u0004\u0018\u00010\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u0017\u0010\u001f\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u001eH\u0007¢\u0006\u0004\b\u001f\u0010 ¨\u0006!"}, m122960d2 = {"Lma/w0;", "Lmd0/w23;", "searchCriteria", "", "propertyId", "Lmd0/u40;", "context", "Lvz2/e;", "batching", "Ln0/d3;", "Luz2/d;", "Ln00/a$c;", Defaults.ABLY_VERSION_PARAM, "(Lma/w0;Ljava/lang/String;Lmd0/u40;Lvz2/e;Landroidx/compose/runtime/a;II)Ln0/d3;", "state", "", "l", "(Ln0/d3;Landroidx/compose/runtime/a;I)V", "Ln00/a$k;", "data", "i", "(Ln00/a$k;Landroidx/compose/runtime/a;I)V", "Ln00/a$d;", "disclaimer", "n", "(Ln00/a$d;Landroidx/compose/runtime/a;I)V", "Ln00/a$b;", "", "x", "(Ln00/a$b;)Z", "Ln00/a$l;", "r", "(Ln00/a$l;Landroidx/compose/runtime/a;I)V", "product_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: kn2.j */
/* loaded from: classes2.dex */
public final class C40941j {

    /* compiled from: ReviewSummary.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: kn2.j$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ProductReviewSummaryQuery.ProductReviewSummary f159455d;

        public a(ProductReviewSummaryQuery.ProductReviewSummary productReviewSummary) {
            this.f159455d = productReviewSummary;
        }

        /* renamed from: a */
        public final void m122766a(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            ProductReviewSummaryQuery.Disclaimer disclaimer;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(689041569, i14, -1, "com.eg.shareduicomponents.product.reviewsummary.ReviewSummary.<anonymous> (ReviewSummary.kt:115)");
            }
            Modifier modifierM7348k = C1998d1.m7348k(Modifier.INSTANCE, C18518c.f60317a.m48120B5(interfaceC3048a, C18518c.f60318b));
            ProductReviewSummaryQuery.ProductReviewSummary productReviewSummary = this.f159455d;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7348k);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            ProductReviewSummaryQuery.Disclaimer disclaimer2 = null;
            List<ProductReviewSummaryQuery.Summary> listM167721b = productReviewSummary != null ? productReviewSummary.m167721b() : null;
            interfaceC3048a.mo12271u(1399745940);
            if (listM167721b != null) {
                int i15 = 0;
                for (Object obj : listM167721b) {
                    int i16 = i15 + 1;
                    if (i15 < 0) {
                        C41063f.m123537x();
                    }
                    ProductReviewSummaryQuery.Summary summary = (ProductReviewSummaryQuery.Summary) obj;
                    interfaceC3048a.mo12271u(1399747689);
                    if (i15 > 0 && C40941j.m122765x(summary.getContent())) {
                        C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, C18518c.f60317a.m48128C5(interfaceC3048a, C18518c.f60318b)), interfaceC3048a, 0);
                    }
                    interfaceC3048a.mo12262r();
                    C40941j.m122759r(summary, interfaceC3048a, 0);
                    i15 = i16;
                }
            }
            interfaceC3048a.mo12262r();
            if (productReviewSummary != null && (disclaimer = productReviewSummary.getDisclaimer()) != null && !StringsKt.m130339n0(disclaimer.getText())) {
                disclaimer2 = disclaimer;
            }
            interfaceC3048a.mo12271u(1399757481);
            if (disclaimer2 != null) {
                C40941j.m122755n(disclaimer2, interfaceC3048a, 0);
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m122766a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ReviewSummary.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.product.reviewsummary.ReviewSummaryKt$ReviewSummaryItem$2$1", m123675f = "ReviewSummary.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: kn2.j$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f159456d;

        /* renamed from: e */
        public final /* synthetic */ ProductReviewSummaryQuery.Summary f159457e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f159458f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(ProductReviewSummaryQuery.Summary summary, InterfaceC74590v interfaceC74590v, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f159457e = summary;
            this.f159458f = interfaceC74590v;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f159457e, this.f159458f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f159456d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            ProductReviewSummaryQuery.ImpressionAnalytics impressionAnalytics = this.f159457e.getImpressionAnalytics();
            ClientSideImpressionEventAnalytics clientSideImpressionEventAnalytics = impressionAnalytics != null ? impressionAnalytics.getClientSideImpressionEventAnalytics() : null;
            if (clientSideImpressionEventAnalytics != null) {
                InterfaceC74590v.a.m234672f(this.f159458f, clientSideImpressionEventAnalytics.getReferrerId(), clientSideImpressionEventAnalytics.getLinkName(), clientSideImpressionEventAnalytics.getEvent(), null, 8, null);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: i */
    public static final void m122750i(final ProductReviewSummaryQuery.ProductReviewSummary productReviewSummary, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        float fM48461s5;
        float fM48517z5;
        List<ProductReviewSummaryQuery.Summary> listM167721b;
        ProductReviewSummaryQuery.Summary summary;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(126560976);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(productReviewSummary) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(126560976, i15, -1, "com.eg.shareduicomponents.product.reviewsummary.ReviewSummary (ReviewSummary.kt:90)");
            }
            if (!m122765x((productReviewSummary == null || (listM167721b = productReviewSummary.m167721b()) == null || (summary = (ProductReviewSummaryQuery.Summary) CollectionsKt.firstOrNull(listM167721b)) == null) ? null : summary.getContent())) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: kn2.b
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C40941j.m122751j(productReviewSummary, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            boolean zM29132b = C6738a.m29132b((AbstractC74583o) interfaceC3048aMo12172C.mo12231e(C66903q.m209714M()));
            boolean zM29135e = C6738a.m29135e((AbstractC74583o) interfaceC3048aMo12172C.mo12231e(C66903q.m209714M()));
            if (zM29132b || zM29135e) {
                interfaceC3048aMo12172C.mo12271u(-512839752);
                fM48461s5 = C18518c.f60317a.m48461s5(interfaceC3048aMo12172C, C18518c.f60318b);
            } else {
                interfaceC3048aMo12172C.mo12271u(-512838920);
                fM48461s5 = C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b);
            }
            interfaceC3048aMo12172C.mo12262r();
            float f14 = fM48461s5;
            if (zM29132b) {
                interfaceC3048aMo12172C.mo12271u(-512836136);
                fM48517z5 = C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b);
                interfaceC3048aMo12172C.mo12262r();
            } else if (zM29135e) {
                interfaceC3048aMo12172C.mo12271u(-512834472);
                fM48517z5 = C18518c.f60317a.m48461s5(interfaceC3048aMo12172C, C18518c.f60318b);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-512833288);
                fM48517z5 = C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b);
                interfaceC3048aMo12172C.mo12262r();
            }
            C18436j.m46018h(new EGDSCardAttributes(new EGDSCardContent(true, null, C76975c.m241308e(689041569, true, new a(productReviewSummary), interfaceC3048aMo12172C, 54), 2, null), EnumC68177b.f272714f, null, null, EnumC68178c.f272727d, false, false, 108, null), C3519q2.m15206a(C2043r1.m7573h(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, f14, 0.0f, fM48517z5, 5, null), 0.0f, 1, null), "REVIEW_SUMMARY_CONTAINER"), null, interfaceC3048aMo12172C, EGDSCardAttributes.f272704i, 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: kn2.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C40941j.m122752k(productReviewSummary, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: j */
    public static final Unit m122751j(ProductReviewSummaryQuery.ProductReviewSummary productReviewSummary, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m122750i(productReviewSummary, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m122752k(ProductReviewSummaryQuery.ProductReviewSummary productReviewSummary, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m122750i(productReviewSummary, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final void m122753l(final InterfaceC53426d3<? extends AbstractC76863d<ProductReviewSummaryQuery.Data>> interfaceC53426d3, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1194328141);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(interfaceC53426d3) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1194328141, i15, -1, "com.eg.shareduicomponents.product.reviewsummary.ReviewSummaryContainer (ReviewSummary.kt:75)");
            }
            AbstractC76863d<ProductReviewSummaryQuery.Data> value = interfaceC53426d3 != null ? interfaceC53426d3.getValue() : null;
            if (value instanceof AbstractC76863d.Success) {
                m122750i(((ProductReviewSummaryQuery.Data) ((AbstractC76863d.Success) value).mo240752a()).getProductReviewSummary(), interfaceC3048aMo12172C, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: kn2.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C40941j.m122754m(interfaceC53426d3, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: m */
    public static final Unit m122754m(InterfaceC53426d3 interfaceC53426d3, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m122753l(interfaceC53426d3, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final void m122755n(final ProductReviewSummaryQuery.Disclaimer disclaimer, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-364172753);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(disclaimer) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-364172753, i15, -1, "com.eg.shareduicomponents.product.reviewsummary.ReviewSummaryDisclaimer (ReviewSummary.kt:132)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            interfaceC3048aMo12172C.mo12271u(-1184148691);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion2 = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion2.m12453a()) {
                objMo12199O = new Function1() { // from class: kn2.e
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C40941j.m122757p((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241497e = C77028m.m241497e(companion, true, (Function1) objMo12199O);
            interfaceC3048aMo12172C.mo12271u(-1184147341);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(disclaimer);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion2.m12453a()) {
                objMo12199O2 = new Function1() { // from class: kn2.f
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C40941j.m122758q(disclaimer, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241495c = C77028m.m241495c(modifierM241497e, (Function1) objMo12199O2);
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(modifierM241495c, 0.0f, c18518c.m48120B5(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 13, null);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7434o(c18518c.m48517z5(interfaceC3048aMo12172C, i16)), InterfaceC3070c.INSTANCE.m12806i(), interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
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
            ProductReviewSummaryQuery.OnIcon onIcon = disclaimer.getGraphic().getOnIcon();
            Icon icon = onIcon != null ? onIcon.getIcon() : null;
            interfaceC3048aMo12172C.mo12271u(4709603);
            if (icon != null) {
                C62963h.m195963d(null, new C62959d(icon.getToken(), icon.getDescription(), uh1.EXTRA_SMALL, null, null, null, 56, null), null, null, "DISCLAIMER_ICON", null, interfaceC3048aMo12172C, (C62959d.f251130g << 3) | 24576, 45);
            }
            interfaceC3048aMo12172C.mo12262r();
            ProductReviewSummaryQuery.OnMark onMark = disclaimer.getGraphic().getOnMark();
            Mark mark = onMark != null ? onMark.getMark() : null;
            interfaceC3048aMo12172C.mo12271u(4720836);
            if (mark != null) {
                C62974s.m195993d(null, C62974s.m196001l(mark, null, 1, null), null, false, "DISCLAIMER_ICON", null, interfaceC3048aMo12172C, (C62970o.f251191d << 3) | 24576, 45);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18465v0.m46468a(disclaimer.getText(), new AbstractC52073a.a(null, null, 0, null, 15, null), C3519q2.m15206a(companion, "DISCLAIMER_TEXT"), 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.a.f208125f << 3) | 384, 56);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: kn2.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C40941j.m122756o(disclaimer, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: o */
    public static final Unit m122756o(ProductReviewSummaryQuery.Disclaimer disclaimer, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m122755n(disclaimer, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m122757p(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m122758q(ProductReviewSummaryQuery.Disclaimer disclaimer, InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241632d0(clearAndSetSemantics, disclaimer.getText());
        C77035t.m241666u0(clearAndSetSemantics, "DISCLAIMER_CONTAINER");
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final void m122759r(@NotNull final ProductReviewSummaryQuery.Summary data, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        List<ProductReviewSummaryQuery.ListItem> listM167713a;
        String text;
        Intrinsics.checkNotNullParameter(data, "data");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-244086458);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-244086458, i15, -1, "com.eg.shareduicomponents.product.reviewsummary.ReviewSummaryItem (ReviewSummary.kt:178)");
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
            ProductReviewSummaryQuery.Title title = data.getContent().getTitle();
            String str = (title == null || (text = title.getText()) == null || text.length() <= 0) ? null : text;
            interfaceC3048aMo12172C.mo12271u(1265401397);
            if (str != null) {
                C18400a1.m45685a(C3519q2.m15206a(C1998d1.m7352o(companion, 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b), 7, null), "REVIEW_SUMMARY_HEADER"), new EGDSTypographyAttributes(str, null, true, null, null, 0, 58, null), AbstractC52077e.h.f208223b, interfaceC3048aMo12172C, (EGDSTypographyAttributes.f58720g << 3) | (AbstractC52077e.h.f208232k << 6), 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1265414504);
            ProductReviewSummaryQuery.List list = data.getContent().getList();
            if (list != null && (listM167713a = list.m167713a()) != null && (!listM167713a.isEmpty())) {
                EgdsBulletedList egdsBulletedListM122741b = C40932a.m122741b(data.getContent().getList());
                if (egdsBulletedListM122741b.m87755d().isEmpty()) {
                    egdsBulletedListM122741b = null;
                }
                if (egdsBulletedListM122741b != null) {
                    C58214b.m182112b(null, egdsBulletedListM122741b, interfaceC3048aMo12172C, 0, 1);
                }
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            ProductReviewSummaryQuery.ImpressionAnalytics impressionAnalytics = data.getImpressionAnalytics();
            interfaceC3048aMo12172C.mo12271u(731441036);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(data) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new b(data, interfaceC74590vM234673a, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(impressionAnalytics, (Function2) objMo12199O, interfaceC3048aMo12172C, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: kn2.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C40941j.m122760s(data, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: s */
    public static final Unit m122760s(ProductReviewSummaryQuery.Summary summary, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m122759r(summary, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final InterfaceC53426d3<AbstractC76863d<ProductReviewSummaryQuery.Data>> m122763v(@NotNull AbstractC46506w0<PropertySearchCriteriaInput> searchCriteria, @NotNull String propertyId, ContextInput contextInput, AbstractC78634e abstractC78634e, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        Intrinsics.checkNotNullParameter(searchCriteria, "searchCriteria");
        Intrinsics.checkNotNullParameter(propertyId, "propertyId");
        interfaceC3048a.mo12271u(1386573420);
        ContextInput contextInputM209675E = (i15 & 4) != 0 ? C66892f0.m209675E(interfaceC3048a, 0) : contextInput;
        AbstractC78634e abstractC78634e2 = (i15 & 8) != 0 ? AbstractC78634e.b.f322201b : abstractC78634e;
        if (C3049b.m12463J()) {
            C3049b.m12472S(1386573420, i14, -1, "com.eg.shareduicomponents.product.reviewsummary.getProductReviewSummaryStateFlow (ReviewSummary.kt:57)");
        }
        interfaceC3048a.mo12271u(-933733702);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new Function2() { // from class: kn2.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C40941j.m122764w((ProductIdentifierInput) obj, (ContextInput) obj2);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12262r();
        InterfaceC53426d3<AbstractC76863d<ProductReviewSummaryQuery.Data>> interfaceC53426d3M216369a = C69265n.m216369a(searchCriteria, propertyId, contextInputM209675E, abstractC78634e2, false, (Function2) objMo12199O, interfaceC3048a, (i14 & 14) | 196608 | (i14 & 112) | (i14 & 896) | (AbstractC78634e.f322198a << 9) | (i14 & 7168), 16);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC53426d3M216369a;
    }

    /* renamed from: w */
    public static final InterfaceC46510y0 m122764w(ProductIdentifierInput productIdentifierInput, ContextInput contextInput) {
        Intrinsics.checkNotNullParameter(productIdentifierInput, "productIdentifierInput");
        Intrinsics.checkNotNullParameter(contextInput, "contextInput");
        return new ProductReviewSummaryQuery(productIdentifierInput, contextInput);
    }

    /* renamed from: x */
    public static final boolean m122765x(ProductReviewSummaryQuery.Content content) {
        ProductReviewSummaryQuery.List list;
        List<ProductReviewSummaryQuery.ListItem> listM167713a;
        ProductReviewSummaryQuery.ListItem listItem;
        String text;
        ProductReviewSummaryQuery.Title title;
        String text2;
        return ((content == null || (title = content.getTitle()) == null || (text2 = title.getText()) == null || !(StringsKt.m130339n0(text2) ^ true)) && (content == null || (list = content.getList()) == null || (listM167713a = list.m167713a()) == null || (listItem = (ProductReviewSummaryQuery.ListItem) CollectionsKt.firstOrNull(listM167713a)) == null || (text = listItem.getText()) == null || !(StringsKt.m130339n0(text) ^ true))) ? false : true;
    }
}
