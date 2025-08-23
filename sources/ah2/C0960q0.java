package ah2;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.components.core.composables.C18432h;
import ge.EgdsStandardMessagingCard;
import java.util.ArrayList;
import java.util.List;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p556qy.PropertySummaryBannerQuery;
import qr1.C62963h;
import sy.PropertySummaryBanner;
import uz2.AbstractC76863d;
import wb3.AbstractC79138a;
import wb3.AbstractC79142e;
import wb3.EGDSBannerLink;
import wb3.EnumC79139b;
import wb3.EnumC79141d;

/* compiled from: LodgingPropertySummaryBanner.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u001aJ\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022!\u0010\u000b\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0005H\u0007¢\u0006\u0004\b\f\u0010\r\u001aF\u0010\u0010\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2!\u0010\u000b\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0005H\u0001¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u001b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u000f\u001a\u0004\u0018\u00010\u0012H\u0003¢\u0006\u0004\b\u0014\u0010\u0015\u001aD\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00162!\u0010\u000b\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0005H\u0002¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001d²\u0006\f\u0010\u001c\u001a\u00020\u001b8\nX\u008a\u0084\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Luz2/d;", "Lqy/q$b;", "state", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "url", "", "onLinkClick", "g", "(Landroidx/compose/ui/Modifier;Luz2/d;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lsy/no$a;", "data", PhoneLaunchActivity.TAG, "(Landroidx/compose/ui/Modifier;Lsy/no$a;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lge/b8$g;", "", "o", "(Lge/b8$g;Landroidx/compose/runtime/a;I)Ljava/lang/Integer;", "", "Lge/b8$i;", "Lwb3/a;", "m", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;)Lwb3/a;", "", "isVisible", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ah2.q0 */
/* loaded from: classes19.dex */
public final class C0960q0 {
    /* renamed from: f */
    public static final void m2926f(Modifier modifier, final PropertySummaryBanner.BannerMessageCard bannerMessageCard, @NotNull final Function1<? super String, Unit> onLinkClick, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        final Modifier modifier2;
        Intrinsics.checkNotNullParameter(onLinkClick, "onLinkClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(111417589);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(bannerMessageCard) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onLinkClick) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier2 = modifier;
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(111417589, i16, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertysummary.PropertySummaryBanner (LodgingPropertySummaryBanner.kt:53)");
            }
            if (bannerMessageCard == null) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    final Modifier modifier3 = modifier;
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ah2.m0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C0960q0.m2929i(modifier3, bannerMessageCard, onLinkClick, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            interfaceC3048aMo12172C.mo12271u(-997005202);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.TRUE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            if (!m2930j((InterfaceC53449i1) objMo12199O)) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F2 != null) {
                    final Modifier modifier4 = modifier;
                    interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: ah2.n0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C0960q0.m2931k(modifier4, bannerMessageCard, onLinkClick, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            Modifier modifier5 = modifier;
            EgdsStandardMessagingCard egdsStandardMessagingCard = bannerMessageCard.getEgdsStandardMessagingCard();
            C18432h.m45947j(modifier5.then(C3519q2.m15206a(Modifier.INSTANCE, "propertySummaryBanner")), new AbstractC79142e.b(EnumC79139b.f325966e), egdsStandardMessagingCard.getHeading(), egdsStandardMessagingCard.getMessage(), m2935o(egdsStandardMessagingCard.getGraphic(), interfaceC3048aMo12172C, 0), m2933m(egdsStandardMessagingCard.m87340g(), onLinkClick), EnumC79141d.f325972e, interfaceC3048aMo12172C, 1572864 | (AbstractC79142e.b.f325980c << 3), 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier2 = modifier5;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F3 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F3 != null) {
            interfaceC53450i2Mo12181F3.mo12535a(new Function2() { // from class: ah2.o0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C0960q0.m2932l(modifier2, bannerMessageCard, onLinkClick, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: g */
    public static final void m2927g(Modifier modifier, @NotNull final AbstractC76863d<PropertySummaryBannerQuery.Data> state, @NotNull final Function1<? super String, Unit> onLinkClick, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Modifier modifier2;
        final Modifier modifier3;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(onLinkClick, "onLinkClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1685805761);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(state) : interfaceC3048aMo12172C.mo12203Q(state) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onLinkClick) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier;
        } else {
            Modifier modifier4 = i17 != 0 ? Modifier.INSTANCE : modifier;
            if (C3049b.m12463J()) {
                C3049b.m12472S(1685805761, i16, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertysummary.PropertySummaryBanner (LodgingPropertySummaryBanner.kt:36)");
            }
            if (state instanceof AbstractC76863d.Success) {
                PropertySummaryBanner.Summary summary = ((PropertySummaryBannerQuery.Data) ((AbstractC76863d.Success) state).mo240752a()).getPropertyInfo().getPropertySummaryBanner().getSummary();
                modifier2 = modifier4;
                m2926f(modifier2, summary != null ? summary.getBannerMessageCard() : null, onLinkClick, interfaceC3048aMo12172C, i16 & 910, 0);
            } else {
                modifier2 = modifier4;
                if (!(state instanceof AbstractC76863d.Loading) && !(state instanceof AbstractC76863d.Error)) {
                    throw new NoWhenBranchMatchedException();
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier3 = modifier2;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ah2.l0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C0960q0.m2928h(modifier3, state, onLinkClick, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: h */
    public static final Unit m2928h(Modifier modifier, AbstractC76863d abstractC76863d, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m2927g(modifier, abstractC76863d, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m2929i(Modifier modifier, PropertySummaryBanner.BannerMessageCard bannerMessageCard, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m2926f(modifier, bannerMessageCard, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final boolean m2930j(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: k */
    public static final Unit m2931k(Modifier modifier, PropertySummaryBanner.BannerMessageCard bannerMessageCard, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m2926f(modifier, bannerMessageCard, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m2932l(Modifier modifier, PropertySummaryBanner.BannerMessageCard bannerMessageCard, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m2926f(modifier, bannerMessageCard, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final AbstractC79138a m2933m(List<EgdsStandardMessagingCard.Link> list, final Function1<? super String, Unit> function1) {
        if (list == null) {
            return null;
        }
        ArrayList<EgdsStandardMessagingCard.Link> arrayList = new ArrayList();
        for (Object obj : list) {
            if (((EgdsStandardMessagingCard.Link) obj).getText().length() > 0) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(C41064g.m123540y(arrayList, 10));
        for (final EgdsStandardMessagingCard.Link link : arrayList) {
            arrayList2.add(new EGDSBannerLink(link.getText(), new Function0() { // from class: ah2.p0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C0960q0.m2934n(function1, link);
                }
            }));
        }
        int size = arrayList2.size();
        if (size == 1) {
            return new AbstractC79138a.Link((EGDSBannerLink) CollectionsKt.m123361v0(arrayList2));
        }
        if (size != 2) {
            return null;
        }
        return new AbstractC79138a.HorizontalLinks((EGDSBannerLink) arrayList2.get(0), (EGDSBannerLink) arrayList2.get(1));
    }

    /* renamed from: n */
    public static final Unit m2934n(Function1 function1, EgdsStandardMessagingCard.Link link) {
        function1.invoke(link.getAction().getResource().getValue());
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Integer m2935o(EgdsStandardMessagingCard.Graphic graphic, InterfaceC3048a interfaceC3048a, int i14) {
        Icon icon;
        interfaceC3048a.mo12271u(-1182589901);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1182589901, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertysummary.getBannerIcon (LodgingPropertySummaryBanner.kt:75)");
        }
        Integer numM195972m = null;
        if (graphic == null) {
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return null;
        }
        EgdsStandardMessagingCard.OnMark onMark = graphic.getOnMark();
        String token = onMark != null ? onMark.getToken() : null;
        interfaceC3048a.mo12271u(-496900711);
        Integer numM195972m2 = token == null ? null : C62963h.m195972m(token, null, interfaceC3048a, 0, 1);
        interfaceC3048a.mo12262r();
        if (numM195972m2 == null) {
            EgdsStandardMessagingCard.OnIcon onIcon = graphic.getOnIcon();
            String token2 = (onIcon == null || (icon = onIcon.getIcon()) == null) ? null : icon.getToken();
            if (token2 != null) {
                numM195972m = C62963h.m195972m(token2, null, interfaceC3048a, 0, 1);
            }
        } else {
            numM195972m = numM195972m2;
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return numM195972m;
    }
}
