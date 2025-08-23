package pw2;

import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.material.C2738f2;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cd3.AbstractC7990d;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import gv2.C30777b;
import io.ably.lib.transport.Defaults;
import java.util.Iterator;
import java.util.List;
import k50.TripsUIClickstreamAnalytics;
import ke.ClientSideAnalytics;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import po0.Event;
import po0.NoteMenuSelected;
import re.IconFragment;
import re.UiGraphicFragment;
import rz2.C66903q;
import s72.C68042r;
import tv2.AbstractC74249l0;
import tv2.C74257p0;
import tv2.C74259q0;
import tv2.C74264t;
import tv2.C74266u;
import tv2.C74268v;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import u90.DeleteItineraryNote;
import u90.RefreshItineraryItem;
import u90.RemoveItineraryItem;
import u90.TripsUIItemCardMenuItemEditNote;
import u90.TripsUIItineraryCardMenu;
import u90.UnSaveItemFromItinerary;
import vu2.InterfaceC78415a;
import x50.TripsUIMenuItem;
import ya0.TripsUIUpdateTripItemTripPrimer;
import za3.C87004d;

/* compiled from: TripItineraryMenuBottomSheet.kt */
@Metadata(m122959d1 = {"\u0000l\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a`\u0010\u000e\u001a\u00020\n2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032+\u0010\u000b\u001a'\u0012\u001d\u0012\u001b\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0000¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u00052\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\fH\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001aD\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u00012+\u0010\u000b\u001a'\u0012\u001d\u0012\u001b\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0000¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0005H\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001aD\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u00132+\u0010\u000b\u001a'\u0012\u001d\u0012\u001b\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0000¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0005H\u0003¢\u0006\u0004\b\u0015\u0010\u0016\u001aD\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u00172+\u0010\u000b\u001a'\u0012\u001d\u0012\u001b\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0000¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0005H\u0003¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0082\u0001\u0010&\u001a\u00020\n2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0010\u0010\u001f\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u00002+\u0010\u000b\u001a'\u0012\u001d\u0012\u001b\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0000¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u00052\b\b\u0002\u0010!\u001a\u00020 2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\"2\b\b\u0002\u0010%\u001a\u00020$H\u0007¢\u0006\u0004\b&\u0010'\u001a\u0013\u0010*\u001a\u00020)*\u00020(H\u0002¢\u0006\u0004\b*\u0010+¨\u0006,"}, m122960d2 = {"", "Lu90/k3$a;", "menuItems", "Landroidx/compose/material/f2;", "state", "Lkotlin/Function1;", "Ltv2/l0;", "Lkotlin/ParameterName;", "name", "signals", "", "onItemClick", "Lkotlin/Function0;", "dismissMenu", "t", "(Ljava/util/List;Landroidx/compose/material/f2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "item", Defaults.ABLY_VERSION_PARAM, "(Lu90/k3$a;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lu90/a;", "deleteNoteFromItineraryItem", "k", "(Lu90/a;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lu90/x0;", "editNoteItem", "n", "(Lu90/x0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lre/kx;", IconElement.JSON_PROPERTY_ICON, "", TextNodeElement.JSON_PROPERTY_TEXT, "signalList", "Landroidx/compose/ui/Modifier;", "modifier", "Lke/l;", "analytics", "Ltz2/v;", "tracking", "q", "(Lre/kx;Ljava/lang/String;Ljava/util/List;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Lke/l;Ltz2/v;Landroidx/compose/runtime/a;II)V", "Lk50/c;", "Lpo0/b;", "z", "(Lk50/c;)Lpo0/b;", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: pw2.s1 */
/* loaded from: classes2.dex */
public final class C61466s1 {

    /* compiled from: TripItineraryMenuBottomSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: pw2.s1$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<TripsUIItineraryCardMenu.Item> f244410d;

        /* renamed from: e */
        public final /* synthetic */ Function1<List<? extends AbstractC74249l0<?>>, Unit> f244411e;

        /* JADX WARN: Multi-variable type inference failed */
        public a(List<TripsUIItineraryCardMenu.Item> list, Function1<? super List<? extends AbstractC74249l0<?>>, Unit> function1) {
            this.f244410d = list;
            this.f244411e = function1;
        }

        /* renamed from: a */
        public final void m192007a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-769827576, i14, -1, "com.eg.shareduicomponents.trips.tripItinerary.TripItineraryMenuBottomSheet.<anonymous> (TripItineraryMenuBottomSheet.kt:58)");
            }
            List<TripsUIItineraryCardMenu.Item> list = this.f244410d;
            Function1<List<? extends AbstractC74249l0<?>>, Unit> function1 = this.f244411e;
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
            interfaceC3048a.mo12271u(2032709619);
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                C61466s1.m192002v((TripsUIItineraryCardMenu.Item) it.next(), function1, interfaceC3048a, 0);
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m192007a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: k */
    public static final void m191991k(final DeleteItineraryNote deleteItineraryNote, final Function1<? super List<? extends AbstractC74249l0<?>>, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1520187063);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(deleteItineraryNote) ? 4 : 2) | i14;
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
                C3049b.m12472S(1520187063, i15, -1, "com.eg.shareduicomponents.trips.tripItinerary.DeleteNoteMenuItem (TripItineraryMenuBottomSheet.kt:141)");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            IconFragment iconFragmentM191741e = C61364d1.m191741e(deleteItineraryNote);
            String strM191748l = C61364d1.m191748l(deleteItineraryNote);
            List listM123518e = C41062e.m123518e(new C74259q0(new C74259q0.Payload(deleteItineraryNote)));
            interfaceC3048aMo12172C.mo12271u(1091458416);
            boolean zMo12203Q = ((i15 & 112) == 32) | interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(deleteItineraryNote);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: pw2.o1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C61466s1.m191992l(tracking, deleteItineraryNote, function1, (List) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            m191997q(iconFragmentM191741e, strM191748l, listM123518e, (Function1) objMo12199O, null, null, null, interfaceC3048aMo12172C, 196608, 80);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: pw2.p1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C61466s1.m191993m(deleteItineraryNote, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: l */
    public static final Unit m191992l(InterfaceC74590v interfaceC74590v, DeleteItineraryNote deleteItineraryNote, Function1 function1, List signals) {
        Intrinsics.checkNotNullParameter(signals, "signals");
        interfaceC74590v.track(m192006z(deleteItineraryNote.getClickstreamAnalytics().getTripsUIClickstreamAnalytics()), deleteItineraryNote.getClickstreamAnalytics().getTripsUIClickstreamAnalytics().getPayload());
        function1.invoke(signals);
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m191993m(DeleteItineraryNote deleteItineraryNote, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m191991k(deleteItineraryNote, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final void m191994n(final TripsUIItemCardMenuItemEditNote tripsUIItemCardMenuItemEditNote, final Function1<? super List<? extends AbstractC74249l0<?>>, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1563434441);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(tripsUIItemCardMenuItemEditNote) ? 4 : 2) | i14;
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
                C3049b.m12472S(-1563434441, i15, -1, "com.eg.shareduicomponents.trips.tripItinerary.EditNoteMenuItem (TripItineraryMenuBottomSheet.kt:165)");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            IconFragment iconFragmentM191744h = C61364d1.m191744h(tripsUIItemCardMenuItemEditNote);
            String strM191751o = C61364d1.m191751o(tripsUIItemCardMenuItemEditNote);
            List listM123518e = C41062e.m123518e(new C74257p0(new C74257p0.Payload(tripsUIItemCardMenuItemEditNote.getSheet().getTripsUINoteSheet(), true)));
            interfaceC3048aMo12172C.mo12271u(1642986705);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(tripsUIItemCardMenuItemEditNote) | ((i15 & 112) == 32);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: pw2.q1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C61466s1.m191995o(tracking, tripsUIItemCardMenuItemEditNote, function1, (List) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            m191997q(iconFragmentM191744h, strM191751o, listM123518e, (Function1) objMo12199O, null, null, null, interfaceC3048aMo12172C, 196608, 80);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: pw2.r1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C61466s1.m191996p(tripsUIItemCardMenuItemEditNote, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: o */
    public static final Unit m191995o(InterfaceC74590v interfaceC74590v, TripsUIItemCardMenuItemEditNote tripsUIItemCardMenuItemEditNote, Function1 function1, List signals) {
        Intrinsics.checkNotNullParameter(signals, "signals");
        interfaceC74590v.track(m192006z(tripsUIItemCardMenuItemEditNote.getClickstreamAnalytics().getTripsUIClickstreamAnalytics()), tripsUIItemCardMenuItemEditNote.getClickstreamAnalytics().getTripsUIClickstreamAnalytics().getPayload());
        function1.invoke(signals);
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m191996p(TripsUIItemCardMenuItemEditNote tripsUIItemCardMenuItemEditNote, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m191994n(tripsUIItemCardMenuItemEditNote, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x02a5  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:146:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x010f  */
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m191997q(final re.IconFragment r24, final java.lang.String r25, @org.jetbrains.annotations.NotNull final java.util.List<? extends tv2.AbstractC74249l0<?>> r26, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.util.List<? extends tv2.AbstractC74249l0<?>>, kotlin.Unit> r27, androidx.compose.p019ui.Modifier r28, ke.ClientSideAnalytics r29, tz2.InterfaceC74590v r30, androidx.compose.runtime.InterfaceC3048a r31, final int r32, final int r33) {
        /*
            Method dump skipped, instructions count: 706
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: pw2.C61466s1.m191997q(re.kx, java.lang.String, java.util.List, kotlin.jvm.functions.Function1, androidx.compose.ui.Modifier, ke.l, tz2.v, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: r */
    public static final Unit m191998r(InterfaceC74590v interfaceC74590v, ClientSideAnalytics clientSideAnalytics, Function1 function1, List list) {
        C68042r.m213549l(interfaceC74590v, clientSideAnalytics);
        function1.invoke(list);
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final Unit m191999s(IconFragment iconFragment, String str, List list, Function1 function1, Modifier modifier, ClientSideAnalytics clientSideAnalytics, InterfaceC74590v interfaceC74590v, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m191997q(iconFragment, str, list, function1, modifier, clientSideAnalytics, interfaceC74590v, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final void m192000t(@NotNull final List<TripsUIItineraryCardMenu.Item> menuItems, @NotNull final C2738f2 state, @NotNull final Function1<? super List<? extends AbstractC74249l0<?>>, Unit> onItemClick, @NotNull final Function0<Unit> dismissMenu, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(menuItems, "menuItems");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(onItemClick, "onItemClick");
        Intrinsics.checkNotNullParameter(dismissMenu, "dismissMenu");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(112284291);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(menuItems) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(state) : interfaceC3048aMo12172C.mo12203Q(state) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onItemClick) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(dismissMenu) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(112284291, i15, -1, "com.eg.shareduicomponents.trips.tripItinerary.TripItineraryMenuBottomSheet (TripItineraryMenuBottomSheet.kt:54)");
            }
            if (state.m10812l()) {
                C87004d.m273024e(new AbstractC7990d.c(true, C76975c.m241308e(-769827576, true, new a(menuItems, onItemClick), interfaceC3048aMo12172C, 54)), null, state, true, false, false, null, interfaceC3048aMo12172C, 224256 | AbstractC7990d.c.f41033d | (C2738f2.f14586e << 6) | ((i15 << 3) & 896), 66);
            } else {
                dismissMenu.invoke();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: pw2.i1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C61466s1.m192001u(menuItems, state, onItemClick, dismissMenu, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: u */
    public static final Unit m192001u(List list, C2738f2 c2738f2, Function1 function1, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m192000t(list, c2738f2, function1, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final void m192002v(@NotNull final TripsUIItineraryCardMenu.Item item, @NotNull final Function1<? super List<? extends AbstractC74249l0<?>>, Unit> onItemClick, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        UiGraphicFragment uiGraphicFragment;
        UiGraphicFragment.OnIcon onIcon;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(onItemClick, "onItemClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(526494625);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(item) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onItemClick) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(526494625, i15, -1, "com.eg.shareduicomponents.trips.tripItinerary.TripItineraryMenuItem (TripItineraryMenuBottomSheet.kt:75)");
            }
            RefreshItineraryItem refreshItineraryItem = item.getRefreshItineraryItem();
            RemoveItineraryItem removeItineraryItem = item.getRemoveItineraryItem();
            UnSaveItemFromItinerary unSaveItemFromItinerary = item.getUnSaveItemFromItinerary();
            TripsUIItemCardMenuItemEditNote tripsUIItemCardMenuItemEditNote = item.getTripsUIItemCardMenuItemEditNote();
            DeleteItineraryNote deleteItineraryNote = item.getDeleteItineraryNote();
            if (refreshItineraryItem != null) {
                interfaceC3048aMo12172C.mo12271u(878598920);
                m191997q(C61364d1.m191742f(refreshItineraryItem), C61364d1.m191749m(refreshItineraryItem), C41062e.m123518e(new C74264t(refreshItineraryItem.getPrimer())), onItemClick, null, refreshItineraryItem.getAnalytics().getClientSideAnalytics(), null, interfaceC3048aMo12172C, (i15 << 6) & 7168, 80);
                interfaceC3048aMo12172C.mo12262r();
            } else if (removeItineraryItem != null) {
                interfaceC3048aMo12172C.mo12271u(879061998);
                m191997q(C61364d1.m191743g(removeItineraryItem), C61364d1.m191750n(removeItineraryItem), C41062e.m123518e(new C74266u(removeItineraryItem.getPrimer())), onItemClick, null, removeItineraryItem.getAnalytics().getClientSideAnalytics(), null, interfaceC3048aMo12172C, (i15 << 6) & 7168, 80);
                interfaceC3048aMo12172C.mo12262r();
            } else if (unSaveItemFromItinerary != null) {
                interfaceC3048aMo12172C.mo12271u(879540142);
                TripsUIUpdateTripItemTripPrimer tripsUIUpdateTripItemTripPrimer = unSaveItemFromItinerary.getPrimer().getTripsUIUpdateTripItemTripPrimer();
                interfaceC3048aMo12172C.mo12271u(1552401607);
                boolean z14 = (i15 & 112) == 32;
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: pw2.j1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C61466s1.m192003w(onItemClick, (List) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                final InterfaceC78415a interfaceC78415aM91862b = C30777b.m91862b(tripsUIUpdateTripItemTripPrimer, "UnSaveTripItemTrip", (Function1) objMo12199O, interfaceC3048aMo12172C, 48);
                TripsUIMenuItem.Graphic graphic = unSaveItemFromItinerary.getItem().getTripsUIMenuItem().getGraphic();
                IconFragment iconFragment = (graphic == null || (uiGraphicFragment = graphic.getUiGraphicFragment()) == null || (onIcon = uiGraphicFragment.getOnIcon()) == null) ? null : onIcon.getIconFragment();
                String title = unSaveItemFromItinerary.getItem().getTripsUIMenuItem().getTitle();
                List listM123527n = C41063f.m123527n();
                ClientSideAnalytics clientSideAnalytics = unSaveItemFromItinerary.getAnalytics().getClientSideAnalytics();
                interfaceC3048aMo12172C.mo12271u(1552419955);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(interfaceC78415aM91862b);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: pw2.k1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C61466s1.m192004x(interfaceC78415aM91862b, (List) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                m191997q(iconFragment, title, listM123527n, (Function1) objMo12199O2, null, clientSideAnalytics, null, interfaceC3048aMo12172C, 384, 80);
                interfaceC3048aMo12172C.mo12262r();
            } else if (tripsUIItemCardMenuItemEditNote != null) {
                interfaceC3048aMo12172C.mo12271u(880502351);
                m191994n(tripsUIItemCardMenuItemEditNote, onItemClick, interfaceC3048aMo12172C, i15 & 112);
                interfaceC3048aMo12172C.mo12262r();
            } else if (deleteItineraryNote != null) {
                interfaceC3048aMo12172C.mo12271u(880617950);
                m191991k(deleteItineraryNote, onItemClick, interfaceC3048aMo12172C, i15 & 112);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(880704626);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: pw2.l1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C61466s1.m192005y(item, onItemClick, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: w */
    public static final Unit m192003w(Function1 function1, List signals) {
        Intrinsics.checkNotNullParameter(signals, "signals");
        function1.invoke(CollectionsKt.m123320W0(signals, new C74268v()));
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final Unit m192004x(InterfaceC78415a interfaceC78415a, List it) {
        Intrinsics.checkNotNullParameter(it, "it");
        interfaceC78415a.execute();
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final Unit m192005y(TripsUIItineraryCardMenu.Item item, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m192002v(item, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final NoteMenuSelected m192006z(TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics) {
        return new NoteMenuSelected(new Event(tripsUIClickstreamAnalytics.getDeprecatedEvent().getEgClickStreamEvent().getEventType(), tripsUIClickstreamAnalytics.getDeprecatedEvent().getEgClickStreamEvent().getEventCategory(), tripsUIClickstreamAnalytics.getDeprecatedEvent().getEgClickStreamEvent().getEventName(), tripsUIClickstreamAnalytics.getDeprecatedEvent().getEgClickStreamEvent().getEventVersion(), tripsUIClickstreamAnalytics.getDeprecatedEvent().getEgClickStreamEvent().getActionLocation(), null, null, null, 224, null));
    }
}
