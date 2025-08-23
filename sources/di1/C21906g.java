package di1;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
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
import ci1.DateRange;
import ci1.Dates;
import ci1.LXOfferComponentResult;
import ci1.LXOfferInputDataHelper;
import ci1.OfferDate;
import ci1.Offers;
import com.expedia.flights.fdo.presentation.FlightDetailSideSheetViewModelImpl;
import com.expediagroup.egds.tokens.C18518c;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import du3.C23268a;
import fi1.AbstractC27318b;
import ge.EgdsHeading;
import gi1.C30151a;
import gi1.C30152b;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.format.TextStyle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kc3.EGDSDateRangeAttributes;
import kc3.EnumC40110b;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.ContextInput;
import md0.DateInput;
import md0.jc3;
import md0.um0;
import md0.zl0;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import pa3.C59820b;
import pq1.C60875j;
import qq1.C62931l;
import rz2.C66903q;
import s72.C68042r;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uz2.AbstractC76863d;
import xv3.InterfaceC84103o0;

/* compiled from: ActivityOfferListComponent.kt */
@Metadata(m122959d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001al\u0010\u0011\u001a\u00020\r2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062!\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\b2\u0014\u0010\u0010\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0012\u0004\u0012\u00020\r0\bH\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001a]\u0010\u001d\u001a\u00020\r2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0014\u0010\u0016\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u00140\u00132\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u000e\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u00142\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\r0\bH\u0001¢\u0006\u0004\b\u001d\u0010\u001e\u001a9\u0010%\u001a\u00020\r2\u0006\u0010 \u001a\u00020\u001f2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0!2\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\r0\bH\u0001¢\u0006\u0004\b%\u0010&\u001a\u0019\u0010(\u001a\b\u0012\u0004\u0012\u00020\"0!*\u00020'H\u0002¢\u0006\u0004\b(\u0010)\u001a\u0013\u0010+\u001a\u00020\"*\u00020*H\u0002¢\u0006\u0004\b+\u0010,\u001a\u0013\u0010.\u001a\u00020-*\u00020*H\u0002¢\u0006\u0004\b.\u0010/\u001a\u0013\u00101\u001a\u00020\t*\u000200H\u0002¢\u0006\u0004\b1\u00102\u001a\u0015\u00105\u001a\u000204*\u0004\u0018\u000103H\u0002¢\u0006\u0004\b5\u00106¨\u00067²\u0006\u0014\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u00148\nX\u008a\u0084\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lci1/i;", "lxOfferInputDataHelper", "Lgi1/b;", "offerViewModelFactory", "Lmd0/u40;", "context", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "createTrip", "", "onResult", "Lci1/o;", "onTripActions", "m", "(Landroidx/compose/ui/Modifier;Lci1/i;Lgi1/b;Lmd0/u40;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Ln0/d3;", "Luz2/d;", "Lci1/h;", "offerState", "Lmd0/jc3;", "shoppingPathType", "Lci1/p;", "lazyOfferState", "Lfi1/b;", "onOfferCardInteractions", "j", "(Landroidx/compose/ui/Modifier;Ln0/d3;Lmd0/jc3;Luz2/d;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "", FlightDetailSideSheetViewModelImpl.FLIGHT_DETAIL_SELECTED_INDEX, "", "Lkc3/a;", "data", "dateItemClicked", "g", "(ILjava/util/List;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lci1/e;", "u", "(Lci1/e;)Ljava/util/List;", "Lci1/f;", "t", "(Lci1/f;)Lkc3/a;", "Lmd0/fc0;", "s", "(Lci1/f;)Lmd0/fc0;", "Lci1/n;", "q", "(Lci1/n;)Ljava/lang/String;", "Lmd0/zl0;", "Lkc3/b;", "r", "(Lmd0/zl0;)Lkc3/b;", "activities_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: di1.g */
/* loaded from: classes18.dex */
public final class C21906g {

    /* compiled from: ActivityOfferListComponent.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.activities.lx.pdp.offerComponent.presentation.ActivityOfferListComponentKt$ActivityOfferListComponent$2$1", m123675f = "ActivityOfferListComponent.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: di1.g$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f75795d;

        /* renamed from: e */
        public final /* synthetic */ C30151a f75796e;

        /* renamed from: f */
        public final /* synthetic */ ContextInput f75797f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C30151a c30151a, ContextInput contextInput, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f75796e = c30151a;
            this.f75797f = contextInput;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f75796e, this.f75797f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f75795d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f75796e.m89977w3(this.f75797f, false);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ActivityOfferListComponent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: di1.g$b */
    public /* synthetic */ class b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f75798a;

        static {
            int[] iArr = new int[zl0.values().length];
            try {
                iArr[zl0.f207701h.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f75798a = iArr;
        }
    }

    /* renamed from: g */
    public static final void m64303g(final int i14, @NotNull final List<EGDSDateRangeAttributes> data, @NotNull final Function1<? super Integer, Unit> dateItemClicked, InterfaceC3048a interfaceC3048a, final int i15) {
        int i16;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(dateItemClicked, "dateItemClicked");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1212247790);
        if ((i15 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12283y(i14) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(data) ? 32 : 16;
        }
        if ((i15 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(dateItemClicked) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1212247790, i16, -1, "com.eg.shareduicomponents.activities.lx.pdp.offerComponent.presentation.ActivityDateRangeList (ActivityOfferListComponent.kt:205)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7348k = C1998d1.m7348k(C3519q2.m15206a(companion, "ActivityDateScroller"), C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b));
            Modifier modifierM15206a = C3519q2.m15206a(companion, "ActivityDate");
            interfaceC3048aMo12172C.mo12271u(222018107);
            boolean z14 = (i16 & 896) == 256;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: di1.e
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C21906g.m64304h(dateItemClicked, ((Integer) obj).intValue());
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C59820b.m186998e(data, false, modifierM7348k, modifierM15206a, null, i14, null, 0, (Function1) objMo12199O, interfaceC3048aMo12172C, ((i16 >> 3) & 14) | 3120 | ((i16 << 15) & 458752), OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_BACKWARD_COMPATIBILITY);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: di1.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C21906g.m64305i(i14, data, dateItemClicked, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: h */
    public static final Unit m64304h(Function1 function1, int i14) {
        function1.invoke(Integer.valueOf(i14));
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m64305i(int i14, List list, Function1 function1, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m64303g(i14, list, function1, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final void m64306j(Modifier modifier, @NotNull final InterfaceC53426d3<? extends AbstractC76863d<LXOfferComponentResult>> offerState, final jc3 jc3Var, @NotNull final AbstractC76863d<Offers> abstractC76863d, @NotNull final Function1<? super AbstractC27318b, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        jc3 jc3Var2;
        final Modifier modifier3;
        Object next;
        Object next2;
        int i17;
        Modifier.Companion companion;
        boolean z14;
        int i18;
        C18518c c18518c;
        List<Offers> list;
        DateRange dateRange;
        List<Dates> listM33641a;
        AbstractC76863d<Offers> lazyOfferState = abstractC76863d;
        final Function1<? super AbstractC27318b, Unit> onOfferCardInteractions = function1;
        Intrinsics.checkNotNullParameter(offerState, "offerState");
        Intrinsics.checkNotNullParameter(lazyOfferState, "lazyOfferState");
        Intrinsics.checkNotNullParameter(onOfferCardInteractions, "onOfferCardInteractions");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2070805994);
        int i19 = i15 & 1;
        if (i19 != 0) {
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
            i16 |= interfaceC3048aMo12172C.mo12268t(offerState) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
            jc3Var2 = jc3Var;
        } else {
            jc3Var2 = jc3Var;
            if ((i14 & 384) == 0) {
                i16 |= interfaceC3048aMo12172C.mo12268t(jc3Var2) ? 256 : 128;
            }
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= (i14 & 4096) == 0 ? interfaceC3048aMo12172C.mo12268t(lazyOfferState) : interfaceC3048aMo12172C.mo12203Q(lazyOfferState) ? 2048 : 1024;
        }
        if ((i15 & 16) != 0) {
            i16 |= 24576;
        } else if ((i14 & 24576) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onOfferCardInteractions) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        int i24 = i16;
        if ((i24 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
        } else {
            Modifier modifier4 = i19 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2070805994, i24, -1, "com.eg.shareduicomponents.activities.lx.pdp.offerComponent.presentation.ActivityDateScroller (ActivityOfferListComponent.kt:124)");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            AbstractC76863d<LXOfferComponentResult> value = offerState.getValue();
            if (value instanceof AbstractC76863d.Success) {
                interfaceC3048aMo12172C.mo12271u(-1009742778);
                int i25 = i24 & 14;
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
                int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifier4);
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
                LXOfferComponentResult lXOfferComponentResultMo240752a = offerState.getValue().mo240752a();
                final DateRange dateRange2 = lXOfferComponentResultMo240752a != null ? lXOfferComponentResultMo240752a.getDateRange() : null;
                interfaceC3048aMo12172C.mo12271u(192590467);
                if (dateRange2 == null) {
                    i17 = 0;
                } else {
                    interfaceC3048aMo12172C.mo12271u(-2093826938);
                    Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                    if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = m64317u(dateRange2);
                        interfaceC3048aMo12172C.mo12187I(objMo12199O);
                    }
                    List list2 = (List) objMo12199O;
                    interfaceC3048aMo12172C.mo12262r();
                    Iterator<T> it = dateRange2.m33641a().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (Intrinsics.m123810e(((Dates) next).getSelected(), Boolean.TRUE)) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    Dates dates = (Dates) next;
                    onOfferCardInteractions.invoke(new AbstractC27318b.a(dates != null ? m64315s(dates) : null));
                    Iterator<T> it4 = dateRange2.m33641a().iterator();
                    while (true) {
                        if (it4.hasNext()) {
                            next2 = it4.next();
                            if (Intrinsics.m123810e(((Dates) next2).getSelected(), Boolean.TRUE)) {
                                break;
                            }
                        } else {
                            next2 = null;
                            break;
                        }
                    }
                    Dates dates2 = (Dates) next2;
                    int iZ0 = CollectionsKt.m123369z0(list2, dates2 != null ? m64316t(dates2) : null);
                    interfaceC3048aMo12172C.mo12271u(-2093805437);
                    boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(dateRange2) | interfaceC3048aMo12172C.mo12203Q(tracking) | ((i24 & 57344) == 16384);
                    Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O2 = new Function1() { // from class: di1.c
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C21906g.m64307k(dateRange2, tracking, onOfferCardInteractions, ((Integer) obj).intValue());
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    i17 = 0;
                    m64303g(iZ0, list2, (Function1) objMo12199O2, interfaceC3048aMo12172C, 0);
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
                Modifier.Companion companion3 = Modifier.INSTANCE;
                C18518c c18518c2 = C18518c.f60317a;
                int i26 = C18518c.f60318b;
                C2049t1.m7612a(C1998d1.m7348k(companion3, c18518c2.m48112A5(interfaceC3048aMo12172C, i26)), interfaceC3048aMo12172C, i17);
                LXOfferComponentResult lXOfferComponentResultMo240752a2 = offerState.getValue().mo240752a();
                String offerMessage = lXOfferComponentResultMo240752a2 != null ? lXOfferComponentResultMo240752a2.getOfferMessage() : null;
                interfaceC3048aMo12172C.mo12271u(192638193);
                if (offerMessage == null) {
                    companion = companion3;
                    c18518c = c18518c2;
                    z14 = true;
                    i18 = i26;
                    list = null;
                } else {
                    companion = companion3;
                    z14 = true;
                    i18 = i26;
                    c18518c = c18518c2;
                    list = null;
                    C62931l.m195906b(C2043r1.m7573h(C1998d1.m7348k(modifier4, c18518c2.m48112A5(interfaceC3048aMo12172C, i26)), 0.0f, 1, null), new EgdsHeading(offerMessage, um0.f202305l), null, null, 0, interfaceC3048aMo12172C, 0, 28);
                    Unit unit2 = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
                C2049t1.m7612a(C1998d1.m7348k(companion, c18518c.m48112A5(interfaceC3048aMo12172C, i18)), interfaceC3048aMo12172C, 0);
                LXOfferComponentResult lXOfferComponentResultMo240752a3 = offerState.getValue().mo240752a();
                List<Offers> listM33654e = lXOfferComponentResultMo240752a3 != null ? lXOfferComponentResultMo240752a3.m33654e() : list;
                interfaceC3048aMo12172C.mo12271u(192654551);
                if (listM33654e == null) {
                    modifier3 = modifier4;
                } else {
                    for (Offers offers : listM33654e) {
                        interfaceC3048aMo12172C.mo12271u(192655711);
                        LXOfferComponentResult lXOfferComponentResultMo240752a4 = offerState.getValue().mo240752a();
                        if ((lXOfferComponentResultMo240752a4 == null || (dateRange = lXOfferComponentResultMo240752a4.getDateRange()) == null || (listM33641a = dateRange.m33641a()) == null || listM33641a.isEmpty()) ? false : z14) {
                            C21945t.m64439m(modifier4, offers, lazyOfferState, jc3Var2, onOfferCardInteractions, interfaceC3048aMo12172C, i25 | (AbstractC76863d.f311893d << 6) | ((i24 >> 3) & 896) | ((i24 << 3) & 7168) | (i24 & 57344), 0);
                        }
                        interfaceC3048aMo12172C.mo12262r();
                        jc3Var2 = jc3Var;
                        lazyOfferState = abstractC76863d;
                        onOfferCardInteractions = function1;
                        modifier4 = modifier4;
                    }
                    modifier3 = modifier4;
                    Unit unit3 = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12244l();
                interfaceC3048aMo12172C.mo12262r();
            } else {
                modifier3 = modifier4;
                if (value instanceof AbstractC76863d.Loading) {
                    interfaceC3048aMo12172C.mo12271u(-1007135430);
                    List listM123527n = C41063f.m123527n();
                    Modifier.Companion companion4 = Modifier.INSTANCE;
                    C59820b.m186998e(listM123527n, true, C3519q2.m15206a(companion4, "ActivityDateLoading"), null, null, 0, null, 7, null, interfaceC3048aMo12172C, 12583350, 376);
                    interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                    C2049t1.m7612a(C1998d1.m7348k(companion4, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
                    C60875j.m190236l(C2043r1.m7574i(companion4, C42759h.m134762p(300)), null, null, null, 0.0f, 0.0f, false, null, interfaceC3048aMo12172C, 6, 254);
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    interfaceC3048aMo12172C.mo12271u(-1006727377);
                    interfaceC3048aMo12172C.mo12262r();
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: di1.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C21906g.m64308l(modifier3, offerState, jc3Var, abstractC76863d, function1, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: k */
    public static final Unit m64307k(DateRange dateRange, InterfaceC74590v interfaceC74590v, Function1 function1, int i14) {
        Dates dates = dateRange.m33641a().get(i14);
        OfferDate date = dates.getDate();
        C68042r.m213549l(interfaceC74590v, dates.getClientSideAnalytics());
        function1.invoke(new AbstractC27318b.b(TuplesKt.m122991a(new DateInput(date.getDay(), date.getMonth(), date.getYear()), Integer.valueOf(i14))));
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m64308l(Modifier modifier, InterfaceC53426d3 interfaceC53426d3, jc3 jc3Var, AbstractC76863d abstractC76863d, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m64306j(modifier, interfaceC53426d3, jc3Var, abstractC76863d, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x012a  */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m64309m(androidx.compose.p019ui.Modifier r27, @org.jetbrains.annotations.NotNull final ci1.LXOfferInputDataHelper r28, @org.jetbrains.annotations.NotNull final gi1.C30152b r29, md0.ContextInput r30, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r31, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super ci1.OfferTripAction, kotlin.Unit> r32, androidx.compose.runtime.InterfaceC3048a r33, final int r34, final int r35) {
        /*
            Method dump skipped, instructions count: 588
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: di1.C21906g.m64309m(androidx.compose.ui.Modifier, ci1.i, gi1.b, md0.u40, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: n */
    public static final AbstractC76863d<Offers> m64310n(InterfaceC53426d3<? extends AbstractC76863d<Offers>> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: o */
    public static final Unit m64311o(Function1 function1, C30151a c30151a, ContextInput contextInput, Function1 function12, AbstractC27318b it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof AbstractC27318b.d) {
            function1.invoke(((AbstractC27318b.d) it).getCreateTrip());
        } else if (it instanceof AbstractC27318b.b) {
            AbstractC27318b.b bVar = (AbstractC27318b.b) it;
            c30151a.m89975D3(bVar.m81220a().m122971f().intValue());
            c30151a.m89974C3(bVar.m81220a().m122970e());
            c30151a.m89977w3(contextInput, true);
        } else if (it instanceof AbstractC27318b.c) {
            AbstractC27318b.c cVar = (AbstractC27318b.c) it;
            c30151a.m89978x3(contextInput, cVar.m81221a().m122971f(), cVar.m81221a().m122970e());
        } else if (it instanceof AbstractC27318b.a) {
            c30151a.m89974C3(((AbstractC27318b.a) it).getOnDateSelected());
        } else {
            if (!(it instanceof AbstractC27318b.e)) {
                throw new NoWhenBranchMatchedException();
            }
            function12.invoke(((AbstractC27318b.e) it).m81223a().m122971f());
        }
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m64312p(Modifier modifier, LXOfferInputDataHelper lXOfferInputDataHelper, C30152b c30152b, ContextInput contextInput, Function1 function1, Function1 function12, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m64309m(modifier, lXOfferInputDataHelper, c30152b, contextInput, function1, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final String m64313q(OfferDate offerDate) {
        LocalDate localDateOf = LocalDate.of(offerDate.getYear(), offerDate.getMonth(), offerDate.getDay());
        Intrinsics.checkNotNullExpressionValue(localDateOf, "of(...)");
        DayOfWeek dayOfWeek = localDateOf.getDayOfWeek();
        TextStyle textStyle = TextStyle.SHORT;
        return dayOfWeek.getDisplayName(textStyle, Locale.getDefault()) + " , " + localDateOf.getMonth().getDisplayName(textStyle, Locale.getDefault()) + " " + offerDate.getDay();
    }

    /* renamed from: r */
    public static final EnumC40110b m64314r(zl0 zl0Var) {
        return (zl0Var == null ? -1 : b.f75798a[zl0Var.ordinal()]) == 1 ? EnumC40110b.f156052e : EnumC40110b.f156051d;
    }

    /* renamed from: s */
    public static final DateInput m64315s(Dates dates) {
        return new DateInput(dates.getDate().getDay(), dates.getDate().getMonth(), dates.getDate().getYear());
    }

    /* renamed from: t */
    public static final EGDSDateRangeAttributes m64316t(Dates dates) {
        String label = dates.getLabel();
        String strM64313q = m64313q(dates.getDate());
        zl0 theme = dates.getTheme();
        EnumC40110b enumC40110bM64314r = theme != null ? m64314r(theme) : null;
        String accessibility = dates.getAccessibility();
        if (accessibility == null) {
            accessibility = "";
        }
        return new EGDSDateRangeAttributes(enumC40110bM64314r, label, strM64313q, accessibility);
    }

    /* renamed from: u */
    public static final List<EGDSDateRangeAttributes> m64317u(DateRange dateRange) {
        List<Dates> listM33641a = dateRange.m33641a();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM33641a, 10));
        for (Dates dates : listM33641a) {
            String label = dates.getLabel();
            String strM64313q = m64313q(dates.getDate());
            zl0 theme = dates.getTheme();
            EnumC40110b enumC40110bM64314r = theme != null ? m64314r(theme) : null;
            String accessibility = dates.getAccessibility();
            if (accessibility == null) {
                accessibility = "";
            }
            arrayList.add(new EGDSDateRangeAttributes(enumC40110bM64314r, label, strM64313q, accessibility));
        }
        return arrayList;
    }
}
