package gh2;

import android.content.res.Resources;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.InterfaceC2021k;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import az.RecentReviewsComponentQuery;
import com.expediagroup.egds.tokens.C18518c;
import io.ably.lib.transport.Defaults;
import java.util.List;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.ContextInput;
import md0.PropertySearchCriteriaInput;
import md0.vr0;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import p658v0.InterfaceC76973a;
import sl2.C69277r;
import tz2.InterfaceC74590v;
import uz2.AbstractC76863d;

/* compiled from: RecentReviews.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a^\u0010\u0010\u001a\u00020\u000e2\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2!\u0010\u000f\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000e0\nH\u0001¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0013\u0010\u0012\u001a\u00020\b*\u00020\bH\u0001¢\u0006\u0004\b\u0012\u0010\u0013\u001a<\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00022#\u0010\u0016\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0006¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u00020\u000e0\nH\u0003¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u001b²\u0006\u000e\u0010\u001a\u001a\u00020\u00198\n@\nX\u008a\u008e\u0002²\u0006\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u00068\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Ln0/d3;", "Luz2/d;", "Laz/b$c;", "state", "Lmd0/u40;", "context", "", "propertyId", "Lmd0/w23;", "searchCriteria", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "url", "", "launchUrl", "i", "(Ln0/d3;Lmd0/u40;Ljava/lang/String;Lmd0/w23;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", Defaults.ABLY_VERSION_PARAM, "(Lmd0/w23;)Lmd0/w23;", "data", "selectedId", "launchShowAllReviews", "h", "(Laz/b$c;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "", "shouldShowReviewsDialog", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: gh2.m */
/* loaded from: classes19.dex */
public final class C30044m {

    /* compiled from: RecentReviews.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gh2.m$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ContextInput f112082d;

        /* renamed from: e */
        public final /* synthetic */ String f112083e;

        /* renamed from: f */
        public final /* synthetic */ PropertySearchCriteriaInput f112084f;

        /* renamed from: g */
        public final /* synthetic */ Function1<String, Unit> f112085g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53449i1<String> f112086h;

        /* JADX WARN: Multi-variable type inference failed */
        public a(ContextInput contextInput, String str, PropertySearchCriteriaInput propertySearchCriteriaInput, Function1<? super String, Unit> function1, InterfaceC53449i1<String> interfaceC53449i1) {
            this.f112082d = contextInput;
            this.f112083e = str;
            this.f112084f = propertySearchCriteriaInput;
            this.f112085g = function1;
            this.f112086h = interfaceC53449i1;
        }

        /* renamed from: a */
        public final void m89658a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-278324468, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.reviews.RecentReviews.<anonymous> (RecentReviews.kt:61)");
            }
            C30108w3.m89780g0(this.f112082d, this.f112083e, C30044m.m89657v(this.f112084f), C1998d1.m7350m(Modifier.INSTANCE, C18518c.f60317a.m48112A5(interfaceC3048a, C18518c.f60318b), 0.0f, 2, null), this.f112085g, null, null, C30044m.m89652q(this.f112086h), interfaceC3048a, 0, 96);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m89658a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: RecentReviews.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gh2.m$b */
    public static final class b implements Function4<InterfaceC2021k, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<List<RecentReviewsComponentQuery.Review>> f112087d;

        /* renamed from: e */
        public final /* synthetic */ Function1<String, Unit> f112088e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f112089f;

        /* JADX WARN: Multi-variable type inference failed */
        public b(InterfaceC53449i1<List<RecentReviewsComponentQuery.Review>> interfaceC53449i1, Function1<? super String, Unit> function1, InterfaceC74590v interfaceC74590v) {
            this.f112087d = interfaceC53449i1;
            this.f112088e = function1;
            this.f112089f = interfaceC74590v;
        }

        /* renamed from: a */
        public final void m89659a(InterfaceC2021k EGDSCarousel, int i14, InterfaceC3048a interfaceC3048a, int i15) {
            Intrinsics.checkNotNullParameter(EGDSCarousel, "$this$EGDSCarousel");
            if ((i15 & 48) == 0) {
                i15 |= interfaceC3048a.mo12283y(i14) ? 32 : 16;
            }
            if ((i15 & 145) == 144 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1456083196, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.reviews.RecentReviews.<anonymous>.<anonymous>.<anonymous> (RecentReviews.kt:161)");
            }
            RecentReviewsComponentQuery.Review review = (RecentReviewsComponentQuery.Review) CollectionsKt.m123365x0(this.f112087d.getValue(), i14);
            if (review != null) {
                C29981c2.m89479W(review, this.f112088e, this.f112089f, interfaceC3048a, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2021k interfaceC2021k, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            m89659a(interfaceC2021k, num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00c7  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m89643h(az.RecentReviewsComponentQuery.Data r36, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r37, androidx.compose.runtime.InterfaceC3048a r38, final int r39) {
        /*
            Method dump skipped, instructions count: 806
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gh2.C30044m.m89643h(az.b$c, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int):void");
    }

    /* renamed from: i */
    public static final void m89644i(@NotNull final InterfaceC53426d3<? extends AbstractC76863d<RecentReviewsComponentQuery.Data>> state, @NotNull final ContextInput context, @NotNull final String propertyId, @NotNull final PropertySearchCriteriaInput searchCriteria, @NotNull final Function1<? super String, Unit> launchUrl, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        final InterfaceC53449i1 interfaceC53449i1;
        final InterfaceC53449i1 interfaceC53449i12;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(propertyId, "propertyId");
        Intrinsics.checkNotNullParameter(searchCriteria, "searchCriteria");
        Intrinsics.checkNotNullParameter(launchUrl, "launchUrl");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-527994498);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(state) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(context) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(propertyId) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(searchCriteria) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(launchUrl) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i15 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-527994498, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.reviews.RecentReviews (RecentReviews.kt:51)");
            }
            AbstractC76863d<RecentReviewsComponentQuery.Data> value = state.getValue();
            if (!(value instanceof AbstractC76863d.Error) && !(value instanceof AbstractC76863d.Loading)) {
                if (!(value instanceof AbstractC76863d.Success)) {
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048aMo12172C.mo12271u(-586486148);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
                if (objMo12199O == companion.m12453a()) {
                    objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                final InterfaceC53449i1 interfaceC53449i13 = (InterfaceC53449i1) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12271u(-586484060);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O2 == companion.m12453a()) {
                    objMo12199O2 = C53513x2.m167685f(null, null, 2, null);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                InterfaceC53449i1 interfaceC53449i14 = (InterfaceC53449i1) objMo12199O2;
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12271u(-586481648);
                if (m89645j(interfaceC53449i13)) {
                    interfaceC53449i1 = interfaceC53449i14;
                    InterfaceC76973a interfaceC76973aM241308e = C76975c.m241308e(-278324468, true, new a(context, propertyId, searchCriteria, launchUrl, interfaceC53449i14), interfaceC3048aMo12172C, 54);
                    interfaceC3048aMo12172C.mo12271u(-586462783);
                    Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                    if (objMo12199O3 == companion.m12453a()) {
                        objMo12199O3 = new Function0() { // from class: gh2.f
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C30044m.m89654s(interfaceC53449i13);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                    }
                    Function0 function0 = (Function0) objMo12199O3;
                    interfaceC3048aMo12172C.mo12262r();
                    interfaceC53449i12 = interfaceC53449i13;
                    C69277r.m216373d(null, null, interfaceC76973aM241308e, null, function0, interfaceC3048aMo12172C, 24960, 11);
                } else {
                    interfaceC53449i1 = interfaceC53449i14;
                    interfaceC53449i12 = interfaceC53449i13;
                }
                interfaceC3048aMo12172C.mo12262r();
                RecentReviewsComponentQuery.Data data = (RecentReviewsComponentQuery.Data) ((AbstractC76863d.Success) value).mo240752a();
                interfaceC3048aMo12172C.mo12271u(-586456694);
                Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O4 == companion.m12453a()) {
                    objMo12199O4 = new Function1() { // from class: gh2.g
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C30044m.m89655t(interfaceC53449i1, interfaceC53449i12, (String) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O4);
                }
                interfaceC3048aMo12172C.mo12262r();
                m89643h(data, (Function1) objMo12199O4, interfaceC3048aMo12172C, 48);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: gh2.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C30044m.m89646k(state, context, propertyId, searchCriteria, launchUrl, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: j */
    public static final boolean m89645j(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: k */
    public static final Unit m89646k(InterfaceC53426d3 interfaceC53426d3, ContextInput contextInput, String str, PropertySearchCriteriaInput propertySearchCriteriaInput, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m89644i(interfaceC53426d3, contextInput, str, propertySearchCriteriaInput, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final void m89647l(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: m */
    public static final Unit m89648m(RecentReviewsComponentQuery.Data data, InterfaceC74590v interfaceC74590v) {
        RecentReviewsComponentQuery.ImpressionAnalytics impressionAnalytics = data.getPropertyReviewInfo().getSummary().getImpressionAnalytics();
        if (impressionAnalytics != null) {
            InterfaceC74590v.a.m234672f(interfaceC74590v, impressionAnalytics.getReferrerId(), impressionAnalytics.getEvent(), vr0.f205001h.toString(), null, 8, null);
        }
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m89649n(RecentReviewsComponentQuery.Data data, InterfaceC74590v interfaceC74590v, Integer num) {
        RecentReviewsComponentQuery.InteractionAnalytics interactionAnalytics = data.getPropertyReviewInfo().getSummary().getInteractionAnalytics();
        if (interactionAnalytics != null) {
            InterfaceC74590v.a.m234672f(interfaceC74590v, interactionAnalytics.getReferrerId(), interactionAnalytics.getLinkName(), null, null, 12, null);
        }
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m89650o(Function1 function1, RecentReviewsComponentQuery.Data data, InterfaceC74590v interfaceC74590v) {
        RecentReviewsComponentQuery.Trigger trigger;
        RecentReviewsComponentQuery.ClientSideAnalytics clientSideAnalytics;
        function1.invoke(null);
        RecentReviewsComponentQuery.SeeAllAction seeAllAction = data.getPropertyReviewInfo().getSummary().getSeeAllAction();
        if (seeAllAction != null && (trigger = seeAllAction.getTrigger()) != null && (clientSideAnalytics = trigger.getClientSideAnalytics()) != null) {
            InterfaceC74590v.a.m234672f(interfaceC74590v, clientSideAnalytics.getReferrerId(), clientSideAnalytics.getLinkName(), vr0.f205000g.toString(), null, 8, null);
        }
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m89651p(RecentReviewsComponentQuery.Data data, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m89643h(data, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final String m89652q(InterfaceC53449i1<String> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: r */
    public static final void m89653r(InterfaceC53449i1<String> interfaceC53449i1, String str) {
        interfaceC53449i1.setValue(str);
    }

    /* renamed from: s */
    public static final Unit m89654s(InterfaceC53449i1 interfaceC53449i1) {
        m89647l(interfaceC53449i1, false);
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final Unit m89655t(InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, String str) {
        m89653r(interfaceC53449i1, str);
        m89647l(interfaceC53449i12, true);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004e  */
    @org.jetbrains.annotations.NotNull
    /* renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final md0.PropertySearchCriteriaInput m89657v(@org.jetbrains.annotations.NotNull md0.PropertySearchCriteriaInput r12) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            ma.w0 r0 = r12.m161537d()
            java.lang.Object r0 = r0.m146515a()
            md0.ge3 r0 = (md0.ShoppingSearchCriteriaInput) r0
            r1 = 0
            if (r0 == 0) goto L4e
            ma.w0 r0 = r0.m150478c()
            if (r0 == 0) goto L4e
            java.lang.Object r0 = r0.m146515a()
            java.util.List r0 = (java.util.List) r0
            if (r0 == 0) goto L4e
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Iterator r0 = r0.iterator()
        L2b:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L48
            java.lang.Object r3 = r0.next()
            r4 = r3
            md0.fu r4 = (md0.BooleanValueInput) r4
            java.lang.String r4 = r4.getId()
            java.lang.String r5 = "isRecentReviews"
            boolean r4 = kotlin.jvm.internal.Intrinsics.m123810e(r4, r5)
            if (r4 != 0) goto L2b
            r2.add(r3)
            goto L2b
        L48:
            boolean r0 = r2.isEmpty()
            if (r0 == 0) goto L4f
        L4e:
            r2 = r1
        L4f:
            ma.w0$b r0 = ma.AbstractC46506w0.INSTANCE
            ma.w0 r3 = r12.m161537d()
            java.lang.Object r3 = r3.m146515a()
            r4 = r3
            md0.ge3 r4 = (md0.ShoppingSearchCriteriaInput) r4
            if (r4 == 0) goto L6e
            ma.w0 r5 = r0.m146519c(r2)
            r10 = 30
            r11 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            md0.ge3 r2 = md0.ShoppingSearchCriteriaInput.m150476b(r4, r5, r6, r7, r8, r9, r10, r11)
            goto L6f
        L6e:
            r2 = r1
        L6f:
            ma.w0 r0 = r0.m146519c(r2)
            r2 = 1
            md0.w23 r12 = md0.PropertySearchCriteriaInput.m161534b(r12, r1, r0, r2, r1)
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: gh2.C30044m.m89657v(md0.w23):md0.w23");
    }
}
