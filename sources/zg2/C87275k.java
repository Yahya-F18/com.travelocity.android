package zg2;

import android.content.Context;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.androidcommon.mojo.adapters.extension.share.MJExtensionShareKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.shareduicomponents.lodging.C9324R;
import io.ably.lib.transport.Defaults;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Iterator;
import java.util.List;
import jr3.C37921a;
import kotlin.C20486m1;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import kotlin.ranges.IntRange;
import md0.DateRangeInput;
import md0.PropertySearchCriteriaInput;
import org.jetbrains.annotations.NotNull;
import p685vy.PropertyPriceSummaryQuery;
import rz2.C66903q;
import sb3.EnumC68177b;
import tz2.C74592x;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;

/* compiled from: ExperimentalDiscountUpsellBanner.kt */
@Metadata(m122959d1 = {"\u0000h\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\u001ak\u0010\u0010\u001a\u00020\f2\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00002\b\u0010\u0004\u001a\u0004\u0018\u00010\u000326\u0010\r\u001a2\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u0010\u0010\u0011\u001aW\u0010\u0014\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u001226\u0010\r\u001a2\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\u0005H\u0003¢\u0006\u0004\b\u0014\u0010\u0015\u001a]\u0010\u001c\u001a\u00020\f*\u0004\u0018\u00010\u001226\u0010\u0019\u001a2\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u0016\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u0018\u0012\u0004\u0012\u00020\f0\u00052\u000e\b\u0002\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\f0\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u0015\u0010\u001e\u001a\u00020\u0006*\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u001f\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020!0 *\u00020\u0012H\u0002¢\u0006\u0004\b\"\u0010#\u001a\u001b\u0010$\u001a\u00020\u0017*\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000H\u0002¢\u0006\u0004\b$\u0010%\u001a\u001f\u0010)\u001a\u00020\n2\u0006\u0010'\u001a\u00020&2\u0006\u0010(\u001a\u00020\u0006H\u0002¢\u0006\u0004\b)\u0010*\u001a\u001f\u0010+\u001a\u00020\n2\u0006\u0010'\u001a\u00020&2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b+\u0010,\u001a\u001f\u0010-\u001a\u00020\n2\u0006\u0010'\u001a\u00020&2\u0006\u0010(\u001a\u00020\u0006H\u0002¢\u0006\u0004\b-\u0010*\u001a\u001f\u0010.\u001a\u00020\n2\u0006\u0010'\u001a\u00020&2\u0006\u0010(\u001a\u00020\u0006H\u0002¢\u0006\u0004\b.\u0010*\"\u001a\u00104\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\f\n\u0004\b0\u00101\u0012\u0004\b2\u00103\"\u001a\u00107\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\f\n\u0004\b5\u00101\u0012\u0004\b6\u00103¨\u00068"}, m122960d2 = {"", "Lvy/b$u;", "tnlFields", "Lmd0/w23;", "propertySearchCriteriaInput", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "daysToAdd", "", "toastMessage", "", "onUpsellLinkClicked", "Landroidx/compose/ui/Modifier;", "modifier", "i", "(Ljava/util/List;Lmd0/w23;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "Lmd0/lc0;", "dateRangeInput", "h", "(Landroidx/compose/ui/Modifier;Lmd0/lc0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V", "dayBetween", "", "weekly", "onValidRange", "Lkotlin/Function0;", "onInvalidRange", "r", "(Lmd0/lc0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;)V", "q", "(Lmd0/lc0;)I", "Lkotlin/Pair;", "Ljava/time/LocalDate;", "t", "(Lmd0/lc0;)Lkotlin/Pair;", "s", "(Ljava/util/List;)Z", "Landroid/content/Context;", "context", "numNightsToAdd", "u", "(Landroid/content/Context;I)Ljava/lang/String;", "w", "(Landroid/content/Context;Z)Ljava/lang/String;", Defaults.ABLY_VERSION_PARAM, "x", "Lkotlin/ranges/IntRange;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lkotlin/ranges/IntRange;", "getWEEKLY_UPSELL_RANGE$annotations", "()V", "WEEKLY_UPSELL_RANGE", "b", "getMONTHLY_UPSELL_RANGE$annotations", "MONTHLY_UPSELL_RANGE", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: zg2.k */
/* loaded from: classes19.dex */
public final class C87275k {

    /* renamed from: a */
    @NotNull
    public static final IntRange f361276a = C41123b.m123966D(5, 7);

    /* renamed from: b */
    @NotNull
    public static final IntRange f361277b = C41123b.m123966D(21, 28);

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: h */
    public static final void m274116h(final Modifier modifier, final DateRangeInput dateRangeInput, final Function2<? super Integer, ? super String, Unit> function2, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1750718309);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(dateRangeInput) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function2) ? 256 : 128;
        }
        int i16 = i15;
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1750718309, i16, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertypricesummary.ExperimentalDiscountUpsellBanner (ExperimentalDiscountUpsellBanner.kt:58)");
            }
            final InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            final Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.f160328d = "";
            final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            objectRef2.f160328d = "";
            final Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
            objectRef3.f160328d = "";
            final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            final Ref.IntRef intRef = new Ref.IntRef();
            Function2 function22 = new Function2() { // from class: zg2.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C87275k.m274120l(intRef, objectRef, context, objectRef2, objectRef3, booleanRef, ((Integer) obj).intValue(), ((Boolean) obj2).booleanValue());
                }
            };
            interfaceC3048aMo12172C.mo12271u(674979145);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: zg2.g
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C87275k.m274121m();
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            m274126r(dateRangeInput, function22, (Function0) objMo12199O);
            if (((CharSequence) objectRef.f160328d).length() == 0 && ((CharSequence) objectRef2.f160328d).length() == 0) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: zg2.h
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C87275k.m274122n(modifier, dateRangeInput, function2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            String str = (String) objectRef.f160328d;
            String str2 = (String) objectRef2.f160328d;
            T t14 = objectRef3.f160328d;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C20486m1.m59757z(modifier, str, str2, null, null, false, (String) t14, null, null, new Function0() { // from class: zg2.i
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C87275k.m274123o(booleanRef, interfaceC74590vM234673a, function2, intRef, context);
                }
            }, null, null, "https://a.travel-assets.com/travel-assets-manager/pictogram-vrbo/dark__calendar_clock.svg", null, (String) t14, null, null, EnumC68177b.f272722n, false, interfaceC3048a2, (i16 & 14) | 224256, 12583296, 372096);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: zg2.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C87275k.m274124p(modifier, dateRangeInput, function2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: i */
    public static final void m274117i(final List<PropertyPriceSummaryQuery.TnlField> list, final PropertySearchCriteriaInput propertySearchCriteriaInput, @NotNull final Function2<? super Integer, ? super String, Unit> onUpsellLinkClicked, Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        final Modifier modifier2;
        Intrinsics.checkNotNullParameter(onUpsellLinkClicked, "onUpsellLinkClicked");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-966167410);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(propertySearchCriteriaInput) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onUpsellLinkClicked) ? 256 : 128;
        }
        int i17 = i15 & 8;
        if (i17 != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier2 = modifier;
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            modifier2 = modifier;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-966167410, i16, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertypricesummary.ExperimentalDiscountUpsellBanner (ExperimentalDiscountUpsellBanner.kt:40)");
            }
            DateRangeInput dateRangeInputM274244q0 = propertySearchCriteriaInput != null ? C87297p1.m274244q0(propertySearchCriteriaInput) : null;
            if (dateRangeInputM274244q0 == null || !m274127s(list)) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: zg2.d
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C87275k.m274118j(list, propertySearchCriteriaInput, onUpsellLinkClicked, modifier2, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            m274116h(C3519q2.m15206a(modifier2, "ExperimentalDiscountTestTag"), dateRangeInputM274244q0, onUpsellLinkClicked, interfaceC3048aMo12172C, i16 & 896);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: zg2.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C87275k.m274119k(list, propertySearchCriteriaInput, onUpsellLinkClicked, modifier2, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: j */
    public static final Unit m274118j(List list, PropertySearchCriteriaInput propertySearchCriteriaInput, Function2 function2, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m274117i(list, propertySearchCriteriaInput, function2, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m274119k(List list, PropertySearchCriteriaInput propertySearchCriteriaInput, Function2 function2, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m274117i(list, propertySearchCriteriaInput, function2, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v2, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v3, types: [T, java.lang.String] */
    /* renamed from: l */
    public static final Unit m274120l(Ref.IntRef intRef, Ref.ObjectRef objectRef, Context context, Ref.ObjectRef objectRef2, Ref.ObjectRef objectRef3, Ref.BooleanRef booleanRef, int i14, boolean z14) {
        int i15 = (z14 ? 7 : 28) - i14;
        intRef.f160326d = i15;
        objectRef.f160328d = m274129u(context, i15);
        objectRef2.f160328d = m274131w(context, z14);
        objectRef3.f160328d = m274130v(context, i15);
        booleanRef.f160321d = z14;
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m274121m() {
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m274122n(Modifier modifier, DateRangeInput dateRangeInput, Function2 function2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m274116h(modifier, dateRangeInput, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m274123o(Ref.BooleanRef booleanRef, InterfaceC74590v interfaceC74590v, Function2 function2, Ref.IntRef intRef, Context context) {
        InterfaceC74590v.a.m234672f(interfaceC74590v, booleanRef.f160321d ? "HOT.HIS.AlmostLongStayBanner.Weekly.Clicked" : "HOT.HIS.AlmostLongStayBanner.Monthly.Clicked", "Banner Open Calendar CTA", MJExtensionShareKt.SHARE_TRIP_EVENT_CLICK, null, 8, null);
        function2.invoke(Integer.valueOf(intRef.f160326d), m274132x(context, intRef.f160326d));
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m274124p(Modifier modifier, DateRangeInput dateRangeInput, Function2 function2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m274116h(modifier, dateRangeInput, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final int m274125q(DateRangeInput dateRangeInput) {
        if (dateRangeInput == null) {
            return -1;
        }
        Pair<LocalDate, LocalDate> pairM274128t = m274128t(dateRangeInput);
        return (int) ChronoUnit.DAYS.between(pairM274128t.m122970e(), pairM274128t.m122971f());
    }

    /* renamed from: r */
    public static final void m274126r(DateRangeInput dateRangeInput, Function2<? super Integer, ? super Boolean, Unit> function2, Function0<Unit> function0) {
        int iM274125q = m274125q(dateRangeInput);
        IntRange intRange = f361276a;
        int first = intRange.getFirst();
        if (iM274125q <= intRange.getLast() && first <= iM274125q) {
            function2.invoke(Integer.valueOf(iM274125q), Boolean.TRUE);
            return;
        }
        IntRange intRange2 = f361277b;
        int first2 = intRange2.getFirst();
        if (iM274125q > intRange2.getLast() || first2 > iM274125q) {
            function0.invoke();
        } else {
            function2.invoke(Integer.valueOf(iM274125q), Boolean.FALSE);
        }
    }

    /* renamed from: s */
    public static final boolean m274127s(List<PropertyPriceSummaryQuery.TnlField> list) {
        Object obj = null;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (Intrinsics.m123810e(((PropertyPriceSummaryQuery.TnlField) next).getKey(), "EXPERIMENTAL_UPSELL_DISCOUNT_SIGNAL")) {
                    obj = next;
                    break;
                }
            }
            obj = (PropertyPriceSummaryQuery.TnlField) obj;
        }
        return obj != null;
    }

    /* renamed from: t */
    public static final Pair<LocalDate, LocalDate> m274128t(DateRangeInput dateRangeInput) {
        return TuplesKt.m122991a(LocalDate.of(dateRangeInput.getStart().getYear(), dateRangeInput.getStart().getMonth(), dateRangeInput.getStart().getDay()), LocalDate.of(dateRangeInput.getEnd().getYear(), dateRangeInput.getEnd().getMonth(), dateRangeInput.getEnd().getDay()));
    }

    /* renamed from: u */
    public static final String m274129u(Context context, int i14) {
        return C37921a.m113654f(context, C9324R.plurals.upsell_banner_header, i14).m113661k("num_nights_to_add", i14).m113657b().toString();
    }

    /* renamed from: v */
    public static final String m274130v(Context context, int i14) {
        return C37921a.m113654f(context, C9324R.plurals.upsell_banner_link, i14).m113661k("num_nights_to_add", i14).m113657b().toString();
    }

    /* renamed from: w */
    public static final String m274131w(Context context, boolean z14) {
        String string = context.getString(z14 ? C9324R.string.upsell_banner_message_weekly : C9324R.string.upsell_banner_message_monthly);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    /* renamed from: x */
    public static final String m274132x(Context context, int i14) {
        return C37921a.m113654f(context, C9324R.plurals.upsell_banner_toast, i14).m113661k("num_nights_to_add", i14).m113657b().toString();
    }
}
