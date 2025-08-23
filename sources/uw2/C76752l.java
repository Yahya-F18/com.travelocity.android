package uw2;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import io.ably.lib.transport.Defaults;
import iz2.InterfaceC35841c;
import k50.TripsUIClickstreamAnalytics;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma0.SharedUIAndroid_TripLiteEntryQuery;
import md0.uh1;
import oa0.TripsUITripLiteEntryLinkActionResponse;
import org.jetbrains.annotations.NotNull;
import p415lq.UIGraphicFragment;
import tp0.Event;
import tp0.TripsIconPresented;
import tv2.AbstractC74249l0;
import tv2.C74245j0;
import tz2.AbstractC74583o;
import tz2.InterfaceC74590v;
import up0.TripsIconSelected;
import uz2.EnumC76865f;
import wt2.InterfaceC80868c;
import xb3.EnumC82438h;

/* compiled from: TripLiteEntryPointView.kt */
@Metadata(m122959d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a5\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0007¢\u0006\u0004\b\b\u0010\t\u001aK\u0010\u0010\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0012\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\n2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0001¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0015\u0010\u0014\u001a\u00020\u0013*\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u001d\u0010\u0018\u001a\u00020\u0016*\u0004\u0018\u00010\f2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0013\u0010\u001c\u001a\u00020\u001b*\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u0013\u0010\u001f\u001a\u00020\u001e*\u00020\u001aH\u0002¢\u0006\u0004\b\u001f\u0010 \"\u001c\u0010$\u001a\u0004\u0018\u00010!*\u0004\u0018\u00010\f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010#\"\u001c\u0010'\u001a\u0004\u0018\u00010\u001a*\u0004\u0018\u00010\f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b%\u0010&\"\u001c\u0010*\u001a\u0004\u0018\u00010\u0016*\u0004\u0018\u00010\f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b(\u0010)\"\u001c\u0010,\u001a\u0004\u0018\u00010\u001a*\u0004\u0018\u00010\f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b+\u0010&\"\u001c\u0010.\u001a\u0004\u0018\u00010\u0016*\u0004\u0018\u00010\f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b-\u0010)\"\u001a\u00100\u001a\u00020\u0016*\u0004\u0018\u00010\f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b/\u0010)\"\u001c\u00103\u001a\u0004\u0018\u00010\u0012*\u0004\u0018\u00010\f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b1\u00102¨\u00067²\u0006\f\u00104\u001a\u00020\u000e8\nX\u008a\u0084\u0002²\u0006\u000e\u00106\u001a\u0002058\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Luw2/f;", "searchContext", "Lkotlin/Function1;", "Lwt2/c;", "", "onClick", PhoneLaunchActivity.TAG, "(Landroidx/compose/ui/Modifier;Luw2/f;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Ln0/d3;", "Luz2/d;", "Lma0/a$b;", "state", "Liz2/c;", "forceRefresh", "e", "(Landroidx/compose/ui/Modifier;Ln0/d3;Liz2/c;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", "Lxb3/h;", "u", "(Lcom/bex/graphqlmodels/egds/fragment/Icon;)Lxb3/h;", "", "baseUrl", "x", "(Lma0/a$b;Ljava/lang/String;)Ljava/lang/String;", "Lk50/c;", "Lup0/b;", "w", "(Lk50/c;)Lup0/b;", "Ltp0/b;", Defaults.ABLY_VERSION_PARAM, "(Lk50/c;)Ltp0/b;", "Loa0/c;", "t", "(Lma0/a$b;)Loa0/c;", "tripsUITripLiteEntryLinkActionResponse", "p", "(Lma0/a$b;)Lk50/c;", "impressionAnalytics", "q", "(Lma0/a$b;)Ljava/lang/String;", "impressionPayload", "r", "linkClickstreamAnalytics", "s", "linkClickstreamAnalyticsPayLoad", "n", Constants.HOTEL_FILTER_ACCESSIBILITY, "o", "(Lma0/a$b;)Lcom/bex/graphqlmodels/egds/fragment/Icon;", IconElement.JSON_PROPERTY_ICON, "currentOnRefresh", "", "displayBadgeNotification", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: uw2.l */
/* loaded from: classes2.dex */
public final class C76752l {

    /* compiled from: TripLiteEntryPointView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: uw2.l$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f311392a;

        static {
            int[] iArr = new int[uh1.values().length];
            try {
                iArr[uh1.MEDIUM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[uh1.LARGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f311392a = iArr;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x02f2  */
    /* JADX WARN: Removed duplicated region for block: B:118:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0259  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m240460e(androidx.compose.p019ui.Modifier r31, @org.jetbrains.annotations.NotNull final kotlin.InterfaceC53426d3<? extends uz2.AbstractC76863d<ma0.SharedUIAndroid_TripLiteEntryQuery.Data>> r32, iz2.InterfaceC35841c r33, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super wt2.InterfaceC80868c, kotlin.Unit> r34, androidx.compose.runtime.InterfaceC3048a r35, final int r36, final int r37) {
        /*
            Method dump skipped, instructions count: 771
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: uw2.C76752l.m240460e(androidx.compose.ui.Modifier, n0.d3, iz2.c, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: f */
    public static final void m240461f(Modifier modifier, @NotNull final InterfaceC76746f searchContext, @NotNull final Function1<? super InterfaceC80868c, Unit> onClick, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        final Modifier modifier3;
        Intrinsics.checkNotNullParameter(searchContext, "searchContext");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1522426569);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
            modifier2 = modifier;
        } else if ((i14 & 6) == 0) {
            modifier2 = modifier;
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier2) ? 4 : 2) | i14;
        } else {
            modifier2 = modifier;
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(searchContext) : interfaceC3048aMo12172C.mo12203Q(searchContext) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onClick) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
        } else {
            Modifier modifier4 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1522426569, i16, -1, "com.eg.shareduicomponents.trips.tripLite.TripLiteEntryPointView (TripLiteEntryPointView.kt:73)");
            }
            C76743c.m240447b(null, searchContext.mo240453a(), null, null, null, false, null, null, null, modifier4, onClick, interfaceC3048aMo12172C, (i16 << 27) & 1879048192, (i16 >> 6) & 14, 509);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier3 = modifier4;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: uw2.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C76752l.m240462g(modifier3, searchContext, onClick, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: g */
    public static final Unit m240462g(Modifier modifier, InterfaceC76746f interfaceC76746f, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m240461f(modifier, interfaceC76746f, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final InterfaceC35841c m240463h(InterfaceC53426d3<? extends InterfaceC35841c> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: i */
    public static final Unit m240464i(SharedUIAndroid_TripLiteEntryQuery.Data data, String str, Function1 function1, InterfaceC74590v interfaceC74590v, InterfaceC53449i1 interfaceC53449i1) {
        TripsUIClickstreamAnalytics tripsUIClickstreamAnalyticsM240473r = m240473r(data);
        if (tripsUIClickstreamAnalyticsM240473r != null) {
            interfaceC74590v.track(m240478w(tripsUIClickstreamAnalyticsM240473r), m240474s(data));
        }
        String strM240479x = m240479x(data, str);
        m240467l(interfaceC53449i1, false);
        function1.invoke(new InterfaceC80868c.e(strM240479x, false, true, true, false, 18, null));
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m240465j(Modifier modifier, InterfaceC53426d3 interfaceC53426d3, InterfaceC35841c interfaceC35841c, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m240460e(modifier, interfaceC53426d3, interfaceC35841c, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final boolean m240466k(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: l */
    public static final void m240467l(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: m */
    public static final Unit m240468m(AbstractC74583o abstractC74583o, InterfaceC53426d3 interfaceC53426d3, InterfaceC53449i1 interfaceC53449i1, AbstractC74249l0 signal) {
        Intrinsics.checkNotNullParameter(signal, "signal");
        m240463h(interfaceC53426d3).invoke(EnumC76865f.f311916h);
        m240467l(interfaceC53449i1, C76747g.f311371a.m240455b(((C74245j0) signal).getPayload().getToggleState(), abstractC74583o));
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final String m240469n(SharedUIAndroid_TripLiteEntryQuery.Data data) {
        TripsUITripLiteEntryLinkActionResponse tripsUITripLiteEntryLinkActionResponseM240475t = m240475t(data);
        String accessibility = tripsUITripLiteEntryLinkActionResponseM240475t != null ? tripsUITripLiteEntryLinkActionResponseM240475t.getTripsUILink().getTripsUiLinkAction().getAccessibility() : null;
        return accessibility == null ? "" : accessibility;
    }

    /* renamed from: o */
    public static final Icon m240470o(SharedUIAndroid_TripLiteEntryQuery.Data data) {
        UIGraphicFragment.OnIcon onIcon;
        TripsUITripLiteEntryLinkActionResponse tripsUITripLiteEntryLinkActionResponseM240475t = m240475t(data);
        if (tripsUITripLiteEntryLinkActionResponseM240475t == null || (onIcon = tripsUITripLiteEntryLinkActionResponseM240475t.getIcon().getUIGraphicFragment().getOnIcon()) == null) {
            return null;
        }
        return onIcon.getIcon();
    }

    /* renamed from: p */
    public static final TripsUIClickstreamAnalytics m240471p(SharedUIAndroid_TripLiteEntryQuery.Data data) {
        TripsUITripLiteEntryLinkActionResponse tripsUITripLiteEntryLinkActionResponseM240475t = m240475t(data);
        if (tripsUITripLiteEntryLinkActionResponseM240475t != null) {
            return tripsUITripLiteEntryLinkActionResponseM240475t.getClickstreamAnalytics().getTripsUIClickstreamAnalytics();
        }
        return null;
    }

    /* renamed from: q */
    public static final String m240472q(SharedUIAndroid_TripLiteEntryQuery.Data data) {
        TripsUITripLiteEntryLinkActionResponse tripsUITripLiteEntryLinkActionResponseM240475t = m240475t(data);
        if (tripsUITripLiteEntryLinkActionResponseM240475t != null) {
            return tripsUITripLiteEntryLinkActionResponseM240475t.getClickstreamAnalytics().getTripsUIClickstreamAnalytics().getPayload();
        }
        return null;
    }

    /* renamed from: r */
    public static final TripsUIClickstreamAnalytics m240473r(SharedUIAndroid_TripLiteEntryQuery.Data data) {
        TripsUITripLiteEntryLinkActionResponse tripsUITripLiteEntryLinkActionResponseM240475t = m240475t(data);
        if (tripsUITripLiteEntryLinkActionResponseM240475t != null) {
            return tripsUITripLiteEntryLinkActionResponseM240475t.getTripsUILink().getTripsUiLinkAction().getAnalytics().getTripsUIClickstreamAnalytics();
        }
        return null;
    }

    /* renamed from: s */
    public static final String m240474s(SharedUIAndroid_TripLiteEntryQuery.Data data) {
        TripsUITripLiteEntryLinkActionResponse tripsUITripLiteEntryLinkActionResponseM240475t = m240475t(data);
        if (tripsUITripLiteEntryLinkActionResponseM240475t != null) {
            return tripsUITripLiteEntryLinkActionResponseM240475t.getTripsUILink().getTripsUiLinkAction().getAnalytics().getTripsUIClickstreamAnalytics().getPayload();
        }
        return null;
    }

    /* renamed from: t */
    public static final TripsUITripLiteEntryLinkActionResponse m240475t(SharedUIAndroid_TripLiteEntryQuery.Data data) {
        if (data != null) {
            return data.getTripLiteEntryPoint().getTripLiteEntryPointResponse().getTripsUITripLiteEntryLinkActionResponse();
        }
        return null;
    }

    /* renamed from: u */
    public static final EnumC82438h m240476u(Icon icon) {
        uh1 size;
        if (icon != null && (size = icon.getSize()) != null) {
            int i14 = a.f311392a[size.ordinal()];
            EnumC82438h enumC82438h = i14 != 1 ? i14 != 2 ? EnumC82438h.f340252f : EnumC82438h.f340254h : EnumC82438h.f340253g;
            if (enumC82438h != null) {
                return enumC82438h;
            }
        }
        return EnumC82438h.f340252f;
    }

    /* renamed from: v */
    public static final TripsIconPresented m240477v(TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics) {
        return new TripsIconPresented(new Event(tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent().getEventType(), tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent().getEventCategory(), tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent().getEventName(), tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent().getEventVersion(), tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent().getActionLocation(), tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent().getActionReason(), null, null, 192, null));
    }

    /* renamed from: w */
    public static final TripsIconSelected m240478w(TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics) {
        return new TripsIconSelected(new up0.Event(tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent().getEventType(), tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent().getEventCategory(), tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent().getEventName(), tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent().getEventVersion(), tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent().getActionLocation(), tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent().getActionReason(), null, null, 192, null));
    }

    /* renamed from: x */
    public static final String m240479x(SharedUIAndroid_TripLiteEntryQuery.Data data, String str) {
        String value;
        TripsUITripLiteEntryLinkActionResponse tripsUITripLiteEntryLinkActionResponseM240475t = m240475t(data);
        if (tripsUITripLiteEntryLinkActionResponseM240475t != null && (value = tripsUITripLiteEntryLinkActionResponseM240475t.getTripsUILink().getTripsUiLinkAction().getResource().getUri().getValue()) != null) {
            return value;
        }
        return str + "/trips";
    }
}
