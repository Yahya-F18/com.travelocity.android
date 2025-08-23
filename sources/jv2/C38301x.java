package jv2;

import android.content.res.Resources;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2036p;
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
import cd3.AbstractC7990d;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.components.core.composables.C18422e0;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import nd3.EnumC54971t;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p658v0.C76975c;
import rz2.C66903q;
import s72.C68042r;
import sb3.AbstractC68185j;
import ta0.TripsUIManageParticipantButton;
import ta0.TripsUIManageParticipantsSheet;
import ta0.TripsUIManageParticipantsSheetSection;
import ta0.TripsUIOpenManageParticipantsSheetAction;
import tv2.AbstractC74249l0;
import tv2.C74228b;
import tv2.C74230c;
import tv2.C74273y;
import tv2.InterfaceC74271w0;
import tz2.C74592x;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import vj0.InterfaceC77835d;
import wt2.C80871f;
import wt2.InterfaceC80867b;
import wt2.InterfaceC80868c;
import za3.C87006f;

/* compiled from: ManageParticipantsSheet.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a/\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b\u001a\u0017\u0010\t\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\t\u0010\n\u001a\u000f\u0010\u000b\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\u000b\u0010\f\u001aa\u0010\u001a\u001a\u00020\u00052\u0010\u0010\u000f\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000e0\r2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0012\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\r0\u00102\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001b\"\u0018\u0010 \u001a\u00020\u001d*\u00020\u001c8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001f¨\u0006!"}, m122960d2 = {"Lta0/n1;", "action", "Lke/l;", "closeAnalytics", "Lkotlin/Function0;", "", "onDismiss", "j", "(Lta0/n1;Lke/l;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "h", "(Lta0/n1;Landroidx/compose/runtime/a;I)V", PhoneLaunchActivity.TAG, "(Landroidx/compose/runtime/a;I)V", "", "Ltv2/l0;", "signals", "Ln0/i1;", "", "displayLoader", "enableButtons", "Lta0/o0;", "sections", "Lvj0/d;", "egSignalProvider", "Lwt2/b;", "navigator", "q", "(Ljava/util/List;Ln0/i1;Ln0/i1;Ln0/i1;Lvj0/d;Lwt2/b;)V", "Lta0/n1$b;", "", "p", "(Lta0/n1$b;)Ljava/lang/String;", "closeAccessibility", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: jv2.x */
/* loaded from: classes2.dex */
public final class C38301x {

    /* compiled from: ManageParticipantsSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: jv2.x$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f147986d;

        /* renamed from: e */
        public final /* synthetic */ TripsUIOpenManageParticipantsSheetAction f147987e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53449i1<List<TripsUIManageParticipantsSheetSection>> f147988f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f147989g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53449i1<TripsUIManageParticipantButton.Dialog> f147990h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f147991i;

        /* renamed from: j */
        public final /* synthetic */ Function1<List<? extends AbstractC74249l0<?>>, Unit> f147992j;

        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC53449i1<Boolean> interfaceC53449i1, TripsUIOpenManageParticipantsSheetAction tripsUIOpenManageParticipantsSheetAction, InterfaceC53449i1<List<TripsUIManageParticipantsSheetSection>> interfaceC53449i12, InterfaceC53449i1<Boolean> interfaceC53449i13, InterfaceC53449i1<TripsUIManageParticipantButton.Dialog> interfaceC53449i14, InterfaceC53449i1<Boolean> interfaceC53449i15, Function1<? super List<? extends AbstractC74249l0<?>>, Unit> function1) {
            this.f147986d = interfaceC53449i1;
            this.f147987e = tripsUIOpenManageParticipantsSheetAction;
            this.f147988f = interfaceC53449i12;
            this.f147989g = interfaceC53449i13;
            this.f147990h = interfaceC53449i14;
            this.f147991i = interfaceC53449i15;
            this.f147992j = function1;
        }

        /* renamed from: a */
        public final void m114661a(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1662790750, i14, -1, "com.eg.shareduicomponents.trips.participants.ManageParticipantsSheet.<anonymous> (ManageParticipantsSheet.kt:101)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(companion, 0.0f, c18518c.m48120B5(interfaceC3048a, i15), c18518c.m48247R4(interfaceC3048a, i15), 0.0f, 9, null);
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7352o(modifierM7352o, c18518c.m48247R4(interfaceC3048a, i15), 0.0f, 0.0f, 0.0f, 14, null), "fetching-participants-success");
            TripsUIOpenManageParticipantsSheetAction tripsUIOpenManageParticipantsSheetAction = this.f147987e;
            InterfaceC53449i1<List<TripsUIManageParticipantsSheetSection>> interfaceC53449i1 = this.f147988f;
            InterfaceC53449i1<Boolean> interfaceC53449i12 = this.f147989g;
            InterfaceC53449i1<TripsUIManageParticipantButton.Dialog> interfaceC53449i13 = this.f147990h;
            InterfaceC53449i1<Boolean> interfaceC53449i14 = this.f147991i;
            Function1<List<? extends AbstractC74249l0<?>>, Unit> function1 = this.f147992j;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM15206a);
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
            C38301x.m114651h(tripsUIOpenManageParticipantsSheetAction, interfaceC3048a, 0);
            C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48517z5(interfaceC3048a, i15)), interfaceC3048a, 0);
            C38295r.m114630j(interfaceC53449i1, modifierM7352o, interfaceC53449i12, interfaceC53449i13, interfaceC53449i14, function1, interfaceC3048a, 28032);
            interfaceC3048a.mo12244l();
            if (this.f147986d.getValue().booleanValue()) {
                C38301x.m114649f(interfaceC3048a, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m114661a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: f */
    public static final void m114649f(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(840616969);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(840616969, i14, -1, "com.eg.shareduicomponents.trips.participants.LoadingIndicator (ManageParticipantsSheet.kt:143)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7352o = C1998d1.m7352o(C2043r1.m7571f(companion, 0.0f, 1, null), 0.0f, 0.0f, 0.0f, C42759h.m134762p(16), 7, null);
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C18422e0.m45866b(AbstractC68185j.b.f272771i, C2024l.f10204a.mo7508d(companion, companion2.m12799b()), null, interfaceC3048aMo12172C, AbstractC68185j.b.f272776n, 4);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: jv2.w
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C38301x.m114650g(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: g */
    public static final Unit m114650g(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m114649f(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final void m114651h(final TripsUIOpenManageParticipantsSheetAction tripsUIOpenManageParticipantsSheetAction, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(416442222);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(tripsUIOpenManageParticipantsSheetAction) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(416442222, i15, -1, "com.eg.shareduicomponents.trips.participants.ManageParticipantsHeader (ManageParticipantsSheet.kt:126)");
            }
            interfaceC3048aMo12172C.mo12271u(1707335537);
            C18465v0.m46468a(tripsUIOpenManageParticipantsSheetAction.getSheet().getTripsUIManageParticipantsSheet().getHeading(), new AbstractC52073a.g(EnumC52076d.f208149f, null, 0, null, 14, null), null, 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.g.f208131f << 3, 60);
            interfaceC3048aMo12172C.mo12262r();
            C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
            String subHeading = tripsUIOpenManageParticipantsSheetAction.getSheet().getTripsUIManageParticipantsSheet().getSubHeading();
            if (subHeading != null) {
                C18465v0.m46468a(subHeading, new AbstractC52073a.c(EnumC52076d.f208148e, null, 0, null, 14, null), null, 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.c.f208127f << 3, 60);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: jv2.v
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C38301x.m114652i(tripsUIOpenManageParticipantsSheetAction, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: i */
    public static final Unit m114652i(TripsUIOpenManageParticipantsSheetAction tripsUIOpenManageParticipantsSheetAction, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m114651h(tripsUIOpenManageParticipantsSheetAction, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final void m114653j(@NotNull final TripsUIOpenManageParticipantsSheetAction action, final ClientSideAnalytics clientSideAnalytics, @NotNull final Function0<Unit> onDismiss, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        final InterfaceC53449i1 interfaceC53449i1;
        final int i16;
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(981080198);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(action) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(clientSideAnalytics) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onDismiss) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            i16 = i14;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(981080198, i15, -1, "com.eg.shareduicomponents.trips.participants.ManageParticipantsSheet (ManageParticipantsSheet.kt:56)");
            }
            final InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            interfaceC3048aMo12172C.mo12271u(-68074258);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-68072371);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = C53513x2.m167685f(Boolean.TRUE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            final InterfaceC53449i1 interfaceC53449i13 = (InterfaceC53449i1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-68070610);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            InterfaceC53449i1 interfaceC53449i14 = (InterfaceC53449i1) objMo12199O3;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-68068139);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = C53513x2.m167685f(null, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            InterfaceC53449i1 interfaceC53449i15 = (InterfaceC53449i1) objMo12199O4;
            interfaceC3048aMo12172C.mo12262r();
            final InterfaceC77835d interfaceC77835d = (InterfaceC77835d) interfaceC3048aMo12172C.mo12231e(C66903q.m209713L());
            final InterfaceC80867b interfaceC80867b = (InterfaceC80867b) interfaceC3048aMo12172C.mo12231e(C80871f.m255875f());
            interfaceC3048aMo12172C.mo12271u(-68061388);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(action);
            Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O5 == companion.m12453a()) {
                List<TripsUIManageParticipantsSheet.Section> listM224695b = action.getSheet().getTripsUIManageParticipantsSheet().m224695b();
                ArrayList arrayList = new ArrayList(C41064g.m123540y(listM224695b, 10));
                Iterator<T> it = listM224695b.iterator();
                while (it.hasNext()) {
                    arrayList.add(((TripsUIManageParticipantsSheet.Section) it.next()).getTripsUIManageParticipantsSheetSection());
                }
                objMo12199O5 = C53513x2.m167685f(arrayList, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O5);
            }
            InterfaceC53449i1 interfaceC53449i16 = (InterfaceC53449i1) objMo12199O5;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-68054324);
            boolean zMo12268t2 = interfaceC3048aMo12172C.mo12268t(interfaceC53449i16) | interfaceC3048aMo12172C.mo12203Q(interfaceC77835d) | interfaceC3048aMo12172C.mo12203Q(interfaceC80867b);
            Object objMo12199O6 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t2 || objMo12199O6 == InterfaceC3048a.INSTANCE.m12453a()) {
                interfaceC53449i1 = interfaceC53449i16;
                objMo12199O6 = new Function1() { // from class: jv2.s
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C38301x.m114655l(interfaceC53449i12, interfaceC53449i13, interfaceC53449i1, interfaceC77835d, interfaceC80867b, (List) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O6);
            } else {
                interfaceC53449i1 = interfaceC53449i16;
            }
            Function1 function1 = (Function1) objMo12199O6;
            interfaceC3048aMo12172C.mo12262r();
            EnumC54971t enumC54971t = EnumC54971t.f217476f;
            Modifier modifierM7348k = C1998d1.m7348k(Modifier.INSTANCE, C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b));
            String strM114659p = m114659p(action.getSheet());
            interfaceC3048aMo12172C.mo12271u(-68036342);
            int i17 = i15 & 896;
            boolean zMo12203Q = (i17 == 256) | interfaceC3048aMo12172C.mo12203Q(clientSideAnalytics) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a);
            Object objMo12199O7 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O7 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O7 = new Function0() { // from class: jv2.t
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C38301x.m114656m(clientSideAnalytics, interfaceC74590vM234673a, onDismiss);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O7);
            }
            interfaceC3048aMo12172C.mo12262r();
            i16 = i14;
            C87006f.m273044b(modifierM7348k, enumC54971t, onDismiss, new AbstractC7990d.f("", (Function0) objMo12199O7, strM114659p, enumC54971t, null, null, false, C76975c.m241308e(1662790750, true, new a(interfaceC53449i12, action, interfaceC53449i1, interfaceC53449i13, interfaceC53449i15, interfaceC53449i14, function1), interfaceC3048aMo12172C, 54), 48, null), true, false, interfaceC3048aMo12172C, 221232 | i17 | (AbstractC7990d.f.f41048q << 9), 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: jv2.u
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C38301x.m114654k(action, clientSideAnalytics, onDismiss, i16, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: k */
    public static final Unit m114654k(TripsUIOpenManageParticipantsSheetAction tripsUIOpenManageParticipantsSheetAction, ClientSideAnalytics clientSideAnalytics, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m114653j(tripsUIOpenManageParticipantsSheetAction, clientSideAnalytics, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m114655l(InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, InterfaceC53449i1 interfaceC53449i13, InterfaceC77835d interfaceC77835d, InterfaceC80867b interfaceC80867b, List signals) {
        Intrinsics.checkNotNullParameter(signals, "signals");
        m114660q(signals, interfaceC53449i1, interfaceC53449i12, interfaceC53449i13, interfaceC77835d, interfaceC80867b);
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m114656m(ClientSideAnalytics clientSideAnalytics, InterfaceC74590v interfaceC74590v, Function0 function0) {
        if (clientSideAnalytics != null) {
            C68042r.m213549l(interfaceC74590v, clientSideAnalytics);
        }
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final String m114659p(TripsUIOpenManageParticipantsSheetAction.Sheet sheet) {
        return sheet.getTripsUIManageParticipantsSheet().getToolbar().getTripsUIManageParticipantsSheetToolbar().getToolbar().getTripsUISheetToolbar().getCloseAccessibility();
    }

    /* renamed from: q */
    public static final void m114660q(List<? extends AbstractC74249l0<?>> list, InterfaceC53449i1<Boolean> interfaceC53449i1, InterfaceC53449i1<Boolean> interfaceC53449i12, InterfaceC53449i1<List<TripsUIManageParticipantsSheetSection>> interfaceC53449i13, InterfaceC77835d interfaceC77835d, InterfaceC80867b interfaceC80867b) {
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            AbstractC74249l0 abstractC74249l0 = (AbstractC74249l0) it.next();
            if (abstractC74249l0 instanceof C74273y) {
                boolean z14 = ((C74273y) abstractC74249l0).getPayload() instanceof InterfaceC74271w0.c;
                interfaceC53449i1.setValue(Boolean.valueOf(z14));
                interfaceC53449i12.setValue(Boolean.valueOf(!z14));
            } else if (abstractC74249l0 instanceof C74230c) {
                interfaceC53449i13.setValue(((C74230c) abstractC74249l0).getPayload());
                interfaceC77835d.publish(abstractC74249l0);
            } else if (abstractC74249l0 instanceof C74228b) {
                String payload = ((C74228b) abstractC74249l0).getPayload();
                if (payload != null) {
                    interfaceC80867b.navigate(new InterfaceC80868c.e(payload, false, false, false, false, 30, null));
                }
            } else {
                interfaceC77835d.publish(abstractC74249l0);
            }
        }
    }
}
