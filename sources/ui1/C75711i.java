package ui1;

import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import ge.EgdsStylizedText;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lh1.C43999q;
import org.jetbrains.annotations.NotNull;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p707wk.ActivityDisclaimerDialogObject;
import p707wk.ActivityLinkDialogTrigger;
import ph1.AbstractC60047a;
import qq1.C62919e0;
import ri1.ReviewRating;
import s72.C68042r;
import tz2.InterfaceC74590v;

/* compiled from: ReviewRatingView.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a)\u0010\t\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u0007H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\r²\u0006\u000e\u0010\f\u001a\u00020\u000b8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lri1/f;", "reviewRating", "", "i", "(Lri1/f;Landroidx/compose/runtime/a;I)V", "Lwk/n3;", "trigger", "Lkotlin/Function0;", "onClick", "p", "(Lwk/n3;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "", "showRatingDialog", "activities_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ui1.i */
/* loaded from: classes18.dex */
public final class C75711i {
    /* renamed from: i */
    public static final void m237201i(@NotNull final ReviewRating reviewRating, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        ActivityDisclaimerDialogObject.Trigger trigger;
        Intrinsics.checkNotNullParameter(reviewRating, "reviewRating");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1163322392);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(reviewRating) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1163322392, i15, -1, "com.eg.shareduicomponents.activities.lx.pdp.reviews.presentation.rating.ReviewRatingView (ReviewRatingView.kt:26)");
            }
            interfaceC3048aMo12172C.mo12271u(1615029599);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            ActivityLinkDialogTrigger activityLinkDialogTrigger = null;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1615031020);
            if (m237202j(interfaceC53449i1)) {
                ActivityDisclaimerDialogObject disclaimer = reviewRating.getDisclaimer();
                interfaceC3048aMo12172C.mo12271u(1615034239);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O2 == companion.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: ui1.a
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C75711i.m237206n((AbstractC60047a) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                Function1 function1 = (Function1) objMo12199O2;
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12271u(1615035189);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O3 == companion.m12453a()) {
                    objMo12199O3 = new Function0() { // from class: ui1.b
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C75711i.m237207o(interfaceC53449i1);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                interfaceC3048aMo12172C.mo12262r();
                C43999q.m138333C(disclaimer, function1, (Function0) objMo12199O3, interfaceC3048aMo12172C, 432);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier.Companion companion2 = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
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
            EgdsStylizedText rating = reviewRating.getRating();
            interfaceC3048aMo12172C.mo12271u(-1125873603);
            if (rating != null) {
                C62919e0.m195855b(null, rating, 0, 0, 0, interfaceC3048aMo12172C, 0, 29);
            }
            interfaceC3048aMo12172C.mo12262r();
            EgdsStylizedText superlative = reviewRating.getSuperlative();
            interfaceC3048aMo12172C.mo12271u(-1125869379);
            if (superlative != null) {
                C62919e0.m195855b(null, superlative, 0, 0, 0, interfaceC3048aMo12172C, 0, 29);
            }
            interfaceC3048aMo12172C.mo12262r();
            ActivityDisclaimerDialogObject disclaimer2 = reviewRating.getDisclaimer();
            if (disclaimer2 != null && (trigger = disclaimer2.getTrigger()) != null) {
                activityLinkDialogTrigger = trigger.getActivityLinkDialogTrigger();
            }
            interfaceC3048aMo12172C.mo12271u(-1125862965);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = new Function0() { // from class: ui1.c
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C75711i.m237203k(interfaceC53449i1);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            interfaceC3048aMo12172C.mo12262r();
            m237208p(activityLinkDialogTrigger, (Function0) objMo12199O4, interfaceC3048aMo12172C, 48, 0);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ui1.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C75711i.m237204l(reviewRating, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: j */
    public static final boolean m237202j(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: k */
    public static final Unit m237203k(InterfaceC53449i1 interfaceC53449i1) {
        m237205m(interfaceC53449i1, true);
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m237204l(ReviewRating reviewRating, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m237201i(reviewRating, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final void m237205m(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: n */
    public static final Unit m237206n(AbstractC60047a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m237207o(InterfaceC53449i1 interfaceC53449i1) {
        m237205m(interfaceC53449i1, false);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:82:? A[RETURN, SYNTHETIC] */
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m237208p(final p707wk.ActivityLinkDialogTrigger r22, kotlin.jvm.functions.Function0<kotlin.Unit> r23, androidx.compose.runtime.InterfaceC3048a r24, final int r25, final int r26) {
        /*
            Method dump skipped, instructions count: 354
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ui1.C75711i.m237208p(wk.n3, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: q */
    public static final Unit m237209q() {
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m237210r(ActivityLinkDialogTrigger activityLinkDialogTrigger, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        String accessibility = activityLinkDialogTrigger != null ? activityLinkDialogTrigger.getAccessibility() : null;
        if (accessibility == null) {
            accessibility = "";
        }
        C77035t.m241632d0(semantics, accessibility);
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final Unit m237211s(InterfaceC74590v interfaceC74590v, ActivityLinkDialogTrigger activityLinkDialogTrigger, Function0 function0) {
        ActivityLinkDialogTrigger.Analytics analytics;
        C68042r.m213549l(interfaceC74590v, (activityLinkDialogTrigger == null || (analytics = activityLinkDialogTrigger.getAnalytics()) == null) ? null : analytics.getClientSideAnalytics());
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final Unit m237212t(ActivityLinkDialogTrigger activityLinkDialogTrigger, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m237208p(activityLinkDialogTrigger, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
