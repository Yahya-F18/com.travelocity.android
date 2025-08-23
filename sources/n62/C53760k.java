package n62;

import android.content.res.Resources;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cd3.AbstractC7990d;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.C18422e0;
import ge.EgdsParagraph;
import hr.FlightsMerchandisingBookMutation;
import java.util.Iterator;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.io0;
import org.jetbrains.annotations.NotNull;
import p356jr.FlightsMerchHubAncillaryAvailSuccess;
import p356jr.FlightsMerchandisingBookFailureFragment;
import p62.MerchHubFooterModel;
import p658v0.C76975c;
import qq1.C62940u;
import uz2.AbstractC76863d;
import za3.C87005e;

/* compiled from: MutationComponents.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u001a1\u0010\b\u001a\u00020\u00072\u0010\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0001¢\u0006\u0004\b\b\u0010\t\u001a\u0017\u0010\n\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0001¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Luz2/d;", "Lhr/e$b;", "mutationState", "Lp62/a;", "merchHubFooterModel", "Ln62/w0;", "postAncillaryViewModel", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Luz2/d;Lp62/a;Ln62/w0;Landroidx/compose/runtime/a;I)V", "e", "(Ln62/w0;Landroidx/compose/runtime/a;I)V", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: n62.k */
/* loaded from: classes19.dex */
public final class C53760k {

    /* compiled from: MutationComponents.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: n62.k$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C53785w0 f215441d;

        public a(C53785w0 c53785w0) {
            this.f215441d = c53785w0;
        }

        /* renamed from: a */
        public final void m168488a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(844502641, i14, -1, "com.eg.shareduicomponents.flights.postancillary.PostMerchHubMutationLoader.<anonymous> (MutationComponents.kt:50)");
            }
            C53785w0 c53785w0 = this.f215441d;
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, companion);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            C18422e0.m45865a(null, null, true, null, interfaceC3048a, 384, 11);
            List<FlightsMerchHubAncillaryAvailSuccess.Content> listM168576w3 = c53785w0.m168576w3();
            interfaceC3048a.mo12271u(-648007477);
            if (listM168576w3 != null) {
                Iterator<T> it = listM168576w3.iterator();
                while (it.hasNext()) {
                    FlightsMerchHubAncillaryAvailSuccess.OnEGDSParagraph onEGDSParagraph = ((FlightsMerchHubAncillaryAvailSuccess.Content) it.next()).getOnEGDSParagraph();
                    String text = onEGDSParagraph != null ? onEGDSParagraph.getText() : null;
                    if (text == null) {
                        text = "";
                    }
                    C62940u.m195924b(null, null, false, null, null, 0, new EgdsParagraph(text, io0.f193082h), interfaceC3048a, 0, 63);
                }
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m168488a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: c */
    public static final void m168484c(final AbstractC76863d<FlightsMerchandisingBookMutation.Data> abstractC76863d, @NotNull final MerchHubFooterModel merchHubFooterModel, @NotNull final C53785w0 postAncillaryViewModel, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        FlightsMerchandisingBookMutation.FlightsMerchandisingBook flightsMerchandisingBook;
        FlightsMerchandisingBookFailureFragment flightsMerchandisingBookFailureFragment;
        FlightsMerchandisingBookFailureFragment.Action action;
        Intrinsics.checkNotNullParameter(merchHubFooterModel, "merchHubFooterModel");
        Intrinsics.checkNotNullParameter(postAncillaryViewModel, "postAncillaryViewModel");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1558958533);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(abstractC76863d) : interfaceC3048aMo12172C.mo12203Q(abstractC76863d) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(merchHubFooterModel) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(postAncillaryViewModel) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1558958533, i15, -1, "com.eg.shareduicomponents.flights.postancillary.MutationQueryResult (MutationComponents.kt:21)");
            }
            if (abstractC76863d instanceof AbstractC76863d.Error) {
                interfaceC3048aMo12172C.mo12271u(-1254493000);
                C53763l0.m168500l(((AbstractC76863d.Error) abstractC76863d).getThrowable(), merchHubFooterModel.m186538b(), null, merchHubFooterModel.m186542f(), null, interfaceC3048aMo12172C, 0, 20);
                interfaceC3048aMo12172C.mo12262r();
            } else if (abstractC76863d instanceof AbstractC76863d.Loading) {
                interfaceC3048aMo12172C.mo12271u(-1254194656);
                m168486e(postAncillaryViewModel, interfaceC3048aMo12172C, (i15 >> 6) & 14);
                interfaceC3048aMo12172C.mo12262r();
            } else if (abstractC76863d instanceof AbstractC76863d.Success) {
                interfaceC3048aMo12172C.mo12271u(-1254083211);
                interfaceC3048aMo12172C.mo12262r();
                FlightsMerchandisingBookMutation.Data data = (FlightsMerchandisingBookMutation.Data) ((AbstractC76863d.Success) abstractC76863d).mo240752a();
                if (data != null && (flightsMerchandisingBook = data.getFlightsMerchandisingBook()) != null && (flightsMerchandisingBookFailureFragment = flightsMerchandisingBook.getFlightsMerchandisingBookFailureFragment()) != null && (action = flightsMerchandisingBookFailureFragment.getAction()) != null && action.getOnFlightsRefreshAction() != null) {
                    merchHubFooterModel.m186540d().invoke();
                }
            } else {
                interfaceC3048aMo12172C.mo12271u(-1253800088);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: n62.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C53760k.m168485d(abstractC76863d, merchHubFooterModel, postAncillaryViewModel, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d */
    public static final Unit m168485d(AbstractC76863d abstractC76863d, MerchHubFooterModel merchHubFooterModel, C53785w0 c53785w0, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m168484c(abstractC76863d, merchHubFooterModel, c53785w0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final void m168486e(@NotNull final C53785w0 postAncillaryViewModel, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(postAncillaryViewModel, "postAncillaryViewModel");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2145372922);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(postAncillaryViewModel) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2145372922, i15, -1, "com.eg.shareduicomponents.flights.postancillary.PostMerchHubMutationLoader (MutationComponents.kt:46)");
            }
            C87005e.m273034b(new AbstractC7990d.c(false, C76975c.m241308e(844502641, true, new a(postAncillaryViewModel), interfaceC3048aMo12172C, 54), 1, null), C3519q2.m15206a(Modifier.INSTANCE, "PostMerchHubMutationLoaderTag"), false, null, interfaceC3048aMo12172C, AbstractC7990d.c.f41033d | 432, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: n62.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C53760k.m168487f(postAncillaryViewModel, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: f */
    public static final Unit m168487f(C53785w0 c53785w0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m168486e(c53785w0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
