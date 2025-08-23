package gh2;

import ah1.ChoreographyConfig;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw3.InterfaceC5625s0;
import b22.AbstractC5880b;
import b22.C5886h;
import b22.InterfaceC5881c;
import ch2.C8199a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.tokens.C18518c;
import kotlin.C20520z;
import kotlin.C53512x1;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.ContextInput;
import md0.PropertySearchCriteriaInput;
import mo.RandomAccessOneQuery;
import uz2.AbstractC76863d;

/* compiled from: ReviewsOverview.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a^\u0010\u0010\u001a\u00020\u000e2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2!\u0010\u000f\u001a\u001d\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000e0\nH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001ax\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042!\u0010\u000f\u001a\u001d\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000e0\n2\u0006\u0010\u0007\u001a\u00020\u00062\u000e\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u00122\u0006\u0010\u0016\u001a\u00020\u00152\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0001¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lmd0/u40;", "context", "", "propertyId", "Lmd0/w23;", "searchCriteria", "Lah1/d;", "choreographyConfig", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "url", "", "launchUrl", "j", "(Landroidx/compose/ui/Modifier;Lmd0/u40;Ljava/lang/String;Lmd0/w23;Lah1/d;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Ln0/i1;", "Lb22/b;", "actionState", "", "shouldHandleClick", "Lkotlin/Function0;", "onDismiss", "Lcq1/z;", "dialogHelper", PhoneLaunchActivity.TAG, "(Lmd0/u40;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lmd0/w23;Ln0/i1;ZLkotlin/jvm/functions/Function0;Lcq1/z;Landroidx/compose/runtime/a;I)V", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: gh2.r4 */
/* loaded from: classes19.dex */
public final class C30079r4 {

    /* compiled from: ReviewsOverview.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gh2.r4$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ContextInput f112218d;

        /* renamed from: e */
        public final /* synthetic */ String f112219e;

        /* renamed from: f */
        public final /* synthetic */ PropertySearchCriteriaInput f112220f;

        /* renamed from: g */
        public final /* synthetic */ Function1<String, Unit> f112221g;

        /* renamed from: h */
        public final /* synthetic */ String f112222h;

        /* JADX WARN: Multi-variable type inference failed */
        public a(ContextInput contextInput, String str, PropertySearchCriteriaInput propertySearchCriteriaInput, Function1<? super String, Unit> function1, String str2) {
            this.f112218d = contextInput;
            this.f112219e = str;
            this.f112220f = propertySearchCriteriaInput;
            this.f112221g = function1;
            this.f112222h = str2;
        }

        /* renamed from: a */
        public final void m89676a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(662224977, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.reviews.HandleClickAction.<anonymous> (ReviewsOverview.kt:121)");
            }
            C30108w3.m89780g0(this.f112218d, this.f112219e, this.f112220f, C1998d1.m7350m(Modifier.INSTANCE, C18518c.f60317a.m48112A5(interfaceC3048a, C18518c.f60318b), 0.0f, 2, null), this.f112221g, null, null, this.f112222h, interfaceC3048a, 0, 96);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m89676a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ReviewsOverview.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gh2.r4$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, InterfaceC5625s0<? extends AbstractC76863d<? extends RandomAccessOneQuery.Data>>> {

        /* renamed from: d */
        public final /* synthetic */ PropertySearchCriteriaInput f112223d;

        /* renamed from: e */
        public final /* synthetic */ String f112224e;

        public b(PropertySearchCriteriaInput propertySearchCriteriaInput, String str) {
            this.f112223d = propertySearchCriteriaInput;
            this.f112224e = str;
        }

        /* renamed from: a */
        public final InterfaceC5625s0<AbstractC76863d<RandomAccessOneQuery.Data>> m89677a(InterfaceC3048a interfaceC3048a, int i14) {
            interfaceC3048a.mo12271u(1119566307);
            if (C3049b.m12463J()) {
                C3049b.m12472S(1119566307, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.reviews.ReviewsOverview.<anonymous> (ReviewsOverview.kt:56)");
            }
            InterfaceC5625s0<AbstractC76863d<RandomAccessOneQuery.Data>> interfaceC5625s0M26543g = C5886h.m26543g("vision_reviews", null, C8199a.m33559a(this.f112223d, this.f112224e), null, false, null, null, interfaceC3048a, 6, 122);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return interfaceC5625s0M26543g;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ InterfaceC5625s0<? extends AbstractC76863d<? extends RandomAccessOneQuery.Data>> invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            return m89677a(interfaceC3048a, num.intValue());
        }
    }

    /* compiled from: ReviewsOverview.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gh2.r4$c */
    public static final class c implements Function3<AbstractC76863d<? extends RandomAccessOneQuery.Data>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f112225d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<AbstractC5880b> f112226e;

        /* compiled from: ReviewsOverview.kt */
        @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"gh2/r4$c$a", "Lb22/c;", "Lb22/b;", "action", "", "onAction", "(Lb22/b;)V", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: gh2.r4$c$a */
        public static final class a implements InterfaceC5881c {

            /* renamed from: a */
            public final /* synthetic */ InterfaceC53449i1<AbstractC5880b> f112227a;

            public a(InterfaceC53449i1<AbstractC5880b> interfaceC53449i1) {
                this.f112227a = interfaceC53449i1;
            }

            @Override // b22.InterfaceC5881c
            public void onAction(AbstractC5880b action) {
                Intrinsics.checkNotNullParameter(action, "action");
                this.f112227a.setValue(action);
            }
        }

        public c(Modifier modifier, InterfaceC53449i1<AbstractC5880b> interfaceC53449i1) {
            this.f112225d = modifier;
            this.f112226e = interfaceC53449i1;
        }

        /* renamed from: a */
        public final void m89678a(AbstractC76863d<RandomAccessOneQuery.Data> result, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(result, "result");
            if ((i14 & 6) == 0) {
                i14 |= (i14 & 8) == 0 ? interfaceC3048a.mo12268t(result) : interfaceC3048a.mo12203Q(result) ? 4 : 2;
            }
            if ((i14 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1559690847, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.reviews.ReviewsOverview.<anonymous> (ReviewsOverview.kt:63)");
            }
            C5886h.m26540d(this.f112225d, null, result, new a(this.f112226e), interfaceC3048a, (AbstractC76863d.f311893d << 6) | ((i14 << 6) & 896), 2);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC76863d<? extends RandomAccessOneQuery.Data> abstractC76863d, InterfaceC3048a interfaceC3048a, Integer num) {
            m89678a(abstractC76863d, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:130:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0126  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m89669f(@org.jetbrains.annotations.NotNull final md0.ContextInput r15, @org.jetbrains.annotations.NotNull final java.lang.String r16, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r17, @org.jetbrains.annotations.NotNull final md0.PropertySearchCriteriaInput r18, @org.jetbrains.annotations.NotNull final kotlin.InterfaceC53449i1<b22.AbstractC5880b> r19, final boolean r20, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r21, @org.jetbrains.annotations.NotNull final kotlin.C20520z r22, androidx.compose.runtime.InterfaceC3048a r23, final int r24) {
        /*
            Method dump skipped, instructions count: 524
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gh2.C30079r4.m89669f(md0.u40, java.lang.String, kotlin.jvm.functions.Function1, md0.w23, n0.i1, boolean, kotlin.jvm.functions.Function0, cq1.z, androidx.compose.runtime.a, int):void");
    }

    /* renamed from: g */
    public static final Unit m89670g(ContextInput contextInput, String str, Function1 function1, PropertySearchCriteriaInput propertySearchCriteriaInput, InterfaceC53449i1 interfaceC53449i1, boolean z14, Function0 function0, C20520z c20520z, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m89669f(contextInput, str, function1, propertySearchCriteriaInput, interfaceC53449i1, z14, function0, c20520z, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m89671h(ContextInput contextInput, String str, Function1 function1, PropertySearchCriteriaInput propertySearchCriteriaInput, InterfaceC53449i1 interfaceC53449i1, boolean z14, Function0 function0, C20520z c20520z, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m89669f(contextInput, str, function1, propertySearchCriteriaInput, interfaceC53449i1, z14, function0, c20520z, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m89672i(ContextInput contextInput, String str, Function1 function1, PropertySearchCriteriaInput propertySearchCriteriaInput, InterfaceC53449i1 interfaceC53449i1, boolean z14, Function0 function0, C20520z c20520z, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m89669f(contextInput, str, function1, propertySearchCriteriaInput, interfaceC53449i1, z14, function0, c20520z, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x016c  */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m89673j(androidx.compose.p019ui.Modifier r21, @org.jetbrains.annotations.NotNull final md0.ContextInput r22, @org.jetbrains.annotations.NotNull final java.lang.String r23, @org.jetbrains.annotations.NotNull final md0.PropertySearchCriteriaInput r24, ah1.ChoreographyConfig r25, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r26, androidx.compose.runtime.InterfaceC3048a r27, final int r28, final int r29) {
        /*
            Method dump skipped, instructions count: 486
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gh2.C30079r4.m89673j(androidx.compose.ui.Modifier, md0.u40, java.lang.String, md0.w23, ah1.d, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: k */
    public static final Unit m89674k(InterfaceC53449i1 interfaceC53449i1) {
        interfaceC53449i1.setValue(null);
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m89675l(Modifier modifier, ContextInput contextInput, String str, PropertySearchCriteriaInput propertySearchCriteriaInput, ChoreographyConfig choreographyConfig, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m89673j(modifier, contextInput, str, propertySearchCriteriaInput, choreographyConfig, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
