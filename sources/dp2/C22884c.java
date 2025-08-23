package dp2;

import androidx.compose.foundation.layout.InterfaceC2021k;
import androidx.compose.runtime.InterfaceC3048a;
import ap2.C5046a;
import ap2.C5049d;
import ap2.C5050e;
import ap2.C5051f;
import ap2.C5052g;
import ap2.C5054i;
import au3.C5429d;
import aw3.C5608k;
import aw3.C5609k0;
import aw3.InterfaceC5595d0;
import aw3.InterfaceC5604i;
import bp2.DatePickerData;
import bp2.DatePickerPricingInsightsData;
import bp2.DateSelectorAttributes;
import bp2.DateSelectorInternalData;
import bp2.MonthlyPriceInsights;
import cc3.EnumC7844b;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.hotels.searchresults.helpers.TripsIconAnimationConstants;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.p063eg.shareduicomponents.searchtools.forms.internal.fields.dateselector.state.FlexibleDatesContentState;
import cp2.C20425f;
import cp2.CalendarFlexDateState;
import cp2.DateSelectorFeatures;
import cp2.DateSelectorState;
import cp2.EnumC20422c;
import cp2.LegalTextState;
import du3.C23268a;
import ec3.InterfaceC24583d;
import ec3.Selection;
import fc3.DayState;
import ge.EgdsBasicTab;
import ge.EgdsBasicTabs;
import h10.EGDSDatePickerFlexibilityCalendarContentFragment;
import h10.EGDSDatePickerFlexibilityContentFragment;
import h10.EGDSDatePickerFlexibilityDatesContentFragment;
import io.ably.lib.transport.Defaults;
import j10.EGDSDateRangePickerFragment;
import j10.EGDSOpenDatePickerActionFragment;
import j10.EGDSSingleDatePickerFragment;
import java.time.Duration;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import ke.ClientSideAnalytics;
import ke.Date;
import kotlin.C53513x2;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import tz2.InterfaceC74590v;
import x10.SearchFormPriceInsightsQuery;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import z10.TriggerAction;
import zo2.InterfaceC88094a;
import zo2.InterfaceC88095b;
import zo2.InterfaceC88096c;
import zo2.ShowLegalTextBottomSheet;
import zo2.ShowLegalTextPopover;

/* compiled from: DateSelectorViewModel.kt */
@Metadata(m122959d1 = {"\u0000 \u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ!\u0010\u001f\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J1\u0010#\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\"\u0012\u0006\u0012\u0004\u0018\u00010\"0!2\u0006\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0013H\u0002¢\u0006\u0004\b%\u0010&J\u0017\u0010(\u001a\u00020\u00132\u0006\u0010'\u001a\u00020\u0011H\u0002¢\u0006\u0004\b(\u0010\u0015J\u0017\u0010+\u001a\u00020\u00132\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\b+\u0010,J\u0017\u0010-\u001a\u00020\u00132\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\b-\u0010,J\u0017\u00100\u001a\u00020\u00132\u0006\u0010/\u001a\u00020.H\u0002¢\u0006\u0004\b0\u00101J\u000f\u00103\u001a\u000202H\u0002¢\u0006\u0004\b3\u00104J\u001f\u00105\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\"\u0012\u0006\u0012\u0004\u0018\u00010\"0!H\u0002¢\u0006\u0004\b5\u00106J'\u0010<\u001a\u0002072\u0006\u00108\u001a\u0002072\u0006\u00109\u001a\u00020\u00112\u0006\u0010;\u001a\u00020:H\u0002¢\u0006\u0004\b<\u0010=J\u0017\u0010>\u001a\u00020\u00132\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\b>\u0010,J\u0017\u0010@\u001a\u00020\u00132\u0006\u0010?\u001a\u00020\u0016H\u0002¢\u0006\u0004\b@\u0010AJ\u000f\u0010B\u001a\u00020\u0013H\u0002¢\u0006\u0004\bB\u0010&J\u0017\u0010E\u001a\u00020\u00132\u0006\u0010D\u001a\u00020CH\u0002¢\u0006\u0004\bE\u0010FJ\"\u0010I\u001a\b\u0012\u0004\u0012\u00020\"0H*\u00020\"2\u0006\u0010G\u001a\u00020\"H\u0082\u0004¢\u0006\u0004\bI\u0010JJ#\u0010M\u001a\u00020\u00162\b\u0010K\u001a\u0004\u0018\u00010\"2\b\u0010L\u001a\u0004\u0018\u00010\"H\u0002¢\u0006\u0004\bM\u0010NJ\u001b\u0010P\u001a\u0004\u0018\u00010O2\b\u0010G\u001a\u0004\u0018\u00010\"H\u0002¢\u0006\u0004\bP\u0010QJ\u0019\u0010U\u001a\u0004\u0018\u00010T2\u0006\u0010S\u001a\u00020RH\u0002¢\u0006\u0004\bU\u0010VJ\r\u0010X\u001a\u00020W¢\u0006\u0004\bX\u0010YJ\u0015\u0010[\u001a\u00020\u00132\u0006\u0010Z\u001a\u00020W¢\u0006\u0004\b[\u0010\\J\u0015\u0010_\u001a\u00020\u00132\u0006\u0010^\u001a\u00020]¢\u0006\u0004\b_\u0010`J\u0015\u0010b\u001a\u00020\u00132\u0006\u0010/\u001a\u00020a¢\u0006\u0004\bb\u0010cJh\u0010q\u001a\u00020p2\u0006\u0010d\u001a\u00020)2A\u0010m\u001a=\u0012\u0004\u0012\u00020f\u0012\u0013\u0012\u00110g¢\u0006\f\bh\u0012\b\bi\u0012\u0004\b\b(j\u0012\u0013\u0012\u00110)¢\u0006\f\bh\u0012\b\bi\u0012\u0004\b\b(k\u0012\u0004\u0012\u00020\u00130e¢\u0006\u0002\bl2\u000e\u0010o\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010n¢\u0006\u0004\bq\u0010rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bs\u0010tR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bu\u0010vR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bb\u0010wR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010xR\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010yR\u001a\u0010|\u001a\b\u0012\u0004\u0012\u00020C0z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bq\u0010{R\u001b\u0010\u0080\u0001\u001a\b\u0012\u0004\u0012\u0002020}8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b~\u0010\u007fR\u0017\u0010\u0083\u0001\u001a\u00030\u0081\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bP\u0010\u0082\u0001R\u0017\u0010\u0086\u0001\u001a\u00030\u0084\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bI\u0010\u0085\u0001R\u0018\u0010\u0088\u0001\u001a\u00020O8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bE\u0010\u0087\u0001R\"\u0010D\u001a\t\u0012\u0004\u0012\u00020C0\u0089\u00018\u0006¢\u0006\u0010\n\u0006\b\u008a\u0001\u0010\u008b\u0001\u001a\u0006\b\u008a\u0001\u0010\u008c\u0001R\"\u0010\u0091\u0001\u001a\t\u0012\u0004\u0012\u0002020\u008d\u00018\u0006¢\u0006\u000f\n\u0005\bU\u0010\u008e\u0001\u001a\u0006\b\u008f\u0001\u0010\u0090\u0001¨\u0006\u0092\u0001"}, m122960d2 = {"Ldp2/c;", "", "Lbp2/d;", "data", "Lcp2/d;", "features", "Ltz2/v;", "tracking", "Lap2/f;", "tracker", "Lxv3/o0;", "coroutineScope", "Lkotlin/Lazy;", "Lap2/i;", "flexibleDatesHelper", "<init>", "(Lbp2/d;Lcp2/d;Ltz2/v;Lap2/f;Lxv3/o0;Lkotlin/Lazy;)V", "", "curIndex", "", "B", "(I)V", "Lec3/c;", "oldSelection", "newSelection", "w", "(Lec3/c;Lec3/c;)V", "Lec3/d;", "selectionState", "Lke/z;", "upperBound", "t", "(Lec3/d;Lke/z;)V", "Lkotlin/Pair;", "Ljava/time/LocalDate;", "p", "(Lec3/d;Lke/z;)Lkotlin/Pair;", "d", "()V", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, Defaults.ABLY_VERSION_PARAM, "", "show", "x", "(Z)V", "y", "Lzo2/c;", "action", "u", "(Lzo2/c;)V", "Lcp2/e;", "s", "()Lcp2/e;", "m", "()Lkotlin/Pair;", "Lcp2/h;", "oldLegalTextState", "tabIndex", "Lbp2/f;", "monthlyPriceInsights", "r", "(Lcp2/h;ILbp2/f;)Lcp2/h;", "A", "selection", "C", "(Lec3/c;)V", "e", "Lzo2/b;", "effect", "j", "(Lzo2/b;)V", "date", "", "i", "(Ljava/time/LocalDate;Ljava/time/LocalDate;)Ljava/util/List;", "startDate", "endDate", "o", "(Ljava/time/LocalDate;Ljava/time/LocalDate;)Lec3/c;", "", "h", "(Ljava/time/LocalDate;)Ljava/lang/String;", "Lj10/q$b;", "datePicker", "Lh10/e;", "l", "(Lj10/q$b;)Lh10/e;", "Ldp2/a;", "n", "()Ldp2/a;", "savableState", "z", "(Ldp2/a;)V", "Lbp2/b;", "pricingInsightsData", "D", "(Lbp2/b;)V", "Lzo2/a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lzo2/a;)V", "isSmallScreen", "Lkotlin/Function3;", "Landroidx/compose/foundation/layout/k;", "Lfc3/b;", "Lkotlin/ParameterName;", "name", "dayState", "isValidDate", "Lkotlin/ExtensionFunctionType;", "dayContent", "Lkotlin/Function0;", "selectorAlertContent", "Lbp2/c;", PhoneLaunchActivity.TAG, "(ZLkotlin/jvm/functions/Function5;Lkotlin/jvm/functions/Function2;)Lbp2/c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lbp2/d;", "b", "Lcp2/d;", "Lap2/f;", "Lxv3/o0;", "Lkotlin/Lazy;", "Law3/d0;", "Law3/d0;", "_effect", "Ln0/i1;", "g", "Ln0/i1;", "_state", "Lap2/g;", "Lap2/g;", "dateUtils", "Lap2/d;", "Lap2/d;", "dateSelectorAttributesFactory", "Ljava/lang/String;", "dateFormat", "Law3/i;", "k", "Law3/i;", "()Law3/i;", "Ln0/d3;", "Ln0/d3;", "q", "()Ln0/d3;", "state", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: dp2.c */
/* loaded from: classes2.dex */
public final class C22884c {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final DateSelectorInternalData data;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final DateSelectorFeatures features;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final C5051f tracker;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC84103o0 coroutineScope;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Lazy<C5054i> flexibleDatesHelper;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5595d0<InterfaceC88095b> _effect;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<DateSelectorState> _state;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final C5052g dateUtils;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final C5049d dateSelectorAttributesFactory;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public String dateFormat;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5604i<InterfaceC88095b> effect;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53426d3<DateSelectorState> state;

    /* compiled from: DateSelectorViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dp2.c$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f79242a;

        static {
            int[] iArr = new int[EnumC20422c.values().length];
            try {
                iArr[EnumC20422c.f70165g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f79242a = iArr;
        }
    }

    /* compiled from: DateSelectorViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.searchtools.forms.internal.fields.dateselector.viewmodel.DateSelectorViewModel$emitEffect$1", m123675f = "DateSelectorViewModel.kt", m123676l = {Defaults.TLS_PORT}, m123677m = "invokeSuspend")
    /* renamed from: dp2.c$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f79243d;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC88095b f79245f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC88095b interfaceC88095b, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f79245f = interfaceC88095b;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C22884c.this.new b(this.f79245f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f79243d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5595d0 interfaceC5595d0 = C22884c.this._effect;
                InterfaceC88095b interfaceC88095b = this.f79245f;
                this.f79243d = 1;
                if (interfaceC5595d0.emit(interfaceC88095b, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C22884c(@NotNull DateSelectorInternalData data, @NotNull DateSelectorFeatures features, @NotNull InterfaceC74590v tracking, @NotNull C5051f tracker, @NotNull InterfaceC84103o0 coroutineScope, @NotNull Lazy<? extends C5054i> flexibleDatesHelper) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(features, "features");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(tracker, "tracker");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        Intrinsics.checkNotNullParameter(flexibleDatesHelper, "flexibleDatesHelper");
        this.data = data;
        this.features = features;
        this.tracker = tracker;
        this.coroutineScope = coroutineScope;
        this.flexibleDatesHelper = flexibleDatesHelper;
        InterfaceC5595d0<InterfaceC88095b> interfaceC5595d0M25715b = C5609k0.m25715b(0, 0, null, 7, null);
        this._effect = interfaceC5595d0M25715b;
        InterfaceC53449i1<DateSelectorState> interfaceC53449i1M167685f = C53513x2.m167685f(m67036s(), null, 2, null);
        this._state = interfaceC53449i1M167685f;
        this.dateUtils = new C5052g();
        this.dateSelectorAttributesFactory = new C5049d();
        this.dateFormat = "MMM d";
        this.effect = C5608k.m25676a(interfaceC5595d0M25715b);
        this.state = interfaceC53449i1M167685f;
    }

    /* renamed from: g */
    public static final Unit m67016g(C22884c c22884c) {
        c22884c.m67021c(InterfaceC88094a.a.f364491a);
        return Unit.f159932a;
    }

    /* renamed from: A */
    public final void m67017A(boolean show) {
        if (show) {
            this._state.getValue().getBottomSheetState().m33442h();
        } else {
            this._state.getValue().getBottomSheetState().m33440f();
        }
    }

    /* renamed from: B */
    public final void m67018B(int curIndex) {
        this._state.setValue(DateSelectorState.m59370b(this.state.getValue(), null, null, null, null, 0, null, null, null, CalendarFlexDateState.m59356b(this.state.getValue().getCalendarFlexDateState(), curIndex, null, 2, null), null, null, 1791, null));
        this.tracker.m23915h(curIndex);
    }

    /* renamed from: C */
    public final void m67019C(Selection selection) {
        InterfaceC53449i1<DateSelectorState> interfaceC53449i1 = this._state;
        interfaceC53449i1.setValue(DateSelectorState.m59370b(interfaceC53449i1.getValue(), null, null, null, null, 0, selection, null, null, null, null, null, 2015, null));
    }

    /* renamed from: D */
    public final void m67020D(@NotNull DatePickerPricingInsightsData pricingInsightsData) {
        Intrinsics.checkNotNullParameter(pricingInsightsData, "pricingInsightsData");
        this.tracker.m23921n(pricingInsightsData);
        this._state.setValue(DateSelectorState.m59370b(this.state.getValue(), null, null, null, null, 0, null, null, pricingInsightsData.getMonthlyPriceInsights(), null, null, m67035r(this.state.getValue().getLegalTextState(), this.state.getValue().getSelectedTabIndex(), pricingInsightsData.getMonthlyPriceInsights()), 895, null));
    }

    /* renamed from: c */
    public final void m67021c(@NotNull InterfaceC88094a action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (action instanceof InterfaceC88094a.UpdateBottomSheet) {
            m67017A(((InterfaceC88094a.UpdateBottomSheet) action).getShow());
            return;
        }
        if (action instanceof InterfaceC88094a.UpdateDates) {
            m67019C(((InterfaceC88094a.UpdateDates) action).getSelection());
            return;
        }
        if (action instanceof InterfaceC88094a.UpdateCalendarFlexSelectedOption) {
            m67018B(((InterfaceC88094a.UpdateCalendarFlexSelectedOption) action).getIndex());
            return;
        }
        if (action instanceof InterfaceC88094a.OnSelectionChanged) {
            InterfaceC88094a.OnSelectionChanged onSelectionChanged = (InterfaceC88094a.OnSelectionChanged) action;
            m67040w(onSelectionChanged.getOldSelection(), onSelectionChanged.getNewSelection());
            return;
        }
        if (action instanceof InterfaceC88094a.OnDoneButtonClicked) {
            InterfaceC88094a.OnDoneButtonClicked onDoneButtonClicked = (InterfaceC88094a.OnDoneButtonClicked) action;
            m67037t(onDoneButtonClicked.getSelectionState(), onDoneButtonClicked.getUpperBound());
            return;
        }
        if (Intrinsics.m123810e(action, InterfaceC88094a.a.f364491a)) {
            m67022d();
            return;
        }
        if (action instanceof InterfaceC88094a.OnSelectedTab) {
            m67039v(((InterfaceC88094a.OnSelectedTab) action).getIndex());
            return;
        }
        if (action instanceof ShowLegalTextBottomSheet) {
            m67041x(((ShowLegalTextBottomSheet) action).getShow());
        } else if (action instanceof ShowLegalTextPopover) {
            m67042y(((ShowLegalTextPopover) action).getShow());
        } else {
            if (!(action instanceof InterfaceC88096c)) {
                throw new NoWhenBranchMatchedException();
            }
            m67038u((InterfaceC88096c) action);
        }
    }

    /* renamed from: d */
    public final void m67022d() {
        this.tracker.m23910c();
        if (this.features.getFlexibleCalendarDatesEnabled() && this.state.getValue().getCalendarFlexDateState().getSelectedIndex() != 0) {
            m67018B(0);
        }
        m67023e();
    }

    /* renamed from: e */
    public final void m67023e() {
        InterfaceC53449i1<DateSelectorState> interfaceC53449i1 = this._state;
        interfaceC53449i1.setValue(DateSelectorState.m59370b(interfaceC53449i1.getValue(), null, null, null, null, 0, new Selection(null, false, 3, null), null, null, null, null, null, 2015, null));
    }

    @NotNull
    /* renamed from: f */
    public final DateSelectorAttributes m67024f(boolean isSmallScreen, @NotNull Function5<? super InterfaceC2021k, ? super DayState, ? super Boolean, ? super InterfaceC3048a, ? super Integer, Unit> dayContent, Function2<? super InterfaceC3048a, ? super Integer, Unit> selectorAlertContent) {
        Intrinsics.checkNotNullParameter(dayContent, "dayContent");
        return this.dateSelectorAttributesFactory.m23888d(this.data, this.features, isSmallScreen, dayContent, selectorAlertContent, new Function0() { // from class: dp2.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C22884c.m67016g(this.f79229d);
            }
        });
    }

    /* renamed from: h */
    public final String m67025h(LocalDate date) {
        return this.dateUtils.m23922a(date, this.dateFormat);
    }

    /* renamed from: i */
    public final List<LocalDate> m67026i(LocalDate localDate, LocalDate localDate2) {
        if (Intrinsics.m123810e(localDate, localDate2)) {
            return C41062e.m123518e(localDate2);
        }
        if (localDate.isAfter(localDate2)) {
            return C41063f.m123527n();
        }
        int days = ((int) Duration.between(localDate.atStartOfDay(), localDate2.atStartOfDay()).toDays()) + 1;
        ArrayList arrayList = new ArrayList(days);
        for (int i14 = 0; i14 < days; i14++) {
            arrayList.add(localDate.plusDays(i14));
        }
        return arrayList;
    }

    /* renamed from: j */
    public final void m67027j(InterfaceC88095b effect) {
        C84086k.m264625d(this.coroutineScope, null, null, new b(effect, null), 3, null);
    }

    @NotNull
    /* renamed from: k */
    public final InterfaceC5604i<InterfaceC88095b> m67028k() {
        return this.effect;
    }

    /* renamed from: l */
    public final EGDSDatePickerFlexibilityContentFragment m67029l(EGDSOpenDatePickerActionFragment.DatePicker datePicker) {
        if (this.features.getIsSingle()) {
            return null;
        }
        return C5046a.m23865i(datePicker);
    }

    /* renamed from: m */
    public final Pair<LocalDate, LocalDate> m67030m() {
        LocalDate localDateOf;
        String dateFormat;
        LocalDate localDate;
        String dateFormat2;
        LocalDate localDateOf2 = null;
        if (this.features.getIsSingle()) {
            EGDSSingleDatePickerFragment eGDSSingleDatePickerFragment = this.data.getDatePicker().getEGDSSingleDatePickerFragment();
            EGDSSingleDatePickerFragment.SelectedStartDate selectedStartDate = eGDSSingleDatePickerFragment != null ? eGDSSingleDatePickerFragment.getSelectedStartDate() : null;
            EGDSSingleDatePickerFragment eGDSSingleDatePickerFragment2 = this.data.getDatePicker().getEGDSSingleDatePickerFragment();
            if (eGDSSingleDatePickerFragment2 != null && (dateFormat2 = eGDSSingleDatePickerFragment2.getDateFormat()) != null) {
                this.dateFormat = dateFormat2;
            }
            if (selectedStartDate == null) {
                localDate = null;
                return TuplesKt.m122991a(localDateOf2, localDate);
            }
            localDateOf = LocalDate.of(selectedStartDate.getDate().getYear(), selectedStartDate.getDate().getMonth(), selectedStartDate.getDate().getDay());
        } else {
            EGDSDateRangePickerFragment eGDSDateRangePickerFragment = this.data.getDatePicker().getEGDSDateRangePickerFragment();
            EGDSDateRangePickerFragment.SelectedStartDate selectedStartDate2 = eGDSDateRangePickerFragment != null ? eGDSDateRangePickerFragment.getSelectedStartDate() : null;
            EGDSDateRangePickerFragment eGDSDateRangePickerFragment2 = this.data.getDatePicker().getEGDSDateRangePickerFragment();
            EGDSDateRangePickerFragment.SelectedEndDate selectedEndDate = eGDSDateRangePickerFragment2 != null ? eGDSDateRangePickerFragment2.getSelectedEndDate() : null;
            EGDSDateRangePickerFragment eGDSDateRangePickerFragment3 = this.data.getDatePicker().getEGDSDateRangePickerFragment();
            if (eGDSDateRangePickerFragment3 != null && (dateFormat = eGDSDateRangePickerFragment3.getDateFormat()) != null) {
                this.dateFormat = dateFormat;
            }
            localDateOf = selectedStartDate2 != null ? LocalDate.of(selectedStartDate2.getDate().getYear(), selectedStartDate2.getDate().getMonth(), selectedStartDate2.getDate().getDay()) : null;
            if (selectedEndDate != null) {
                localDateOf2 = LocalDate.of(selectedEndDate.getDate().getYear(), selectedEndDate.getDate().getMonth(), selectedEndDate.getDate().getDay());
            }
        }
        LocalDate localDate2 = localDateOf2;
        localDateOf2 = localDateOf;
        localDate = localDate2;
        return TuplesKt.m122991a(localDateOf2, localDate);
    }

    @NotNull
    /* renamed from: n */
    public final DateSelectorVMSavableState m67031n() {
        DateSelectorState value = this.state.getValue();
        return new DateSelectorVMSavableState(value.getFlexibleDatesContentState(), value.getCalendarFlexDateState().getSelectedIndex(), value.getSelectedTabIndex(), value.getLegalTextState().getShowLegalTextPopover(), value.getLegalTextState().getShowLegalTextBottomSheet());
    }

    /* renamed from: o */
    public final Selection m67032o(LocalDate startDate, LocalDate endDate) {
        List arrayList = new ArrayList();
        if (startDate != null) {
            arrayList.add(startDate);
            if (endDate != null) {
                arrayList = CollectionsKt.m123358t1(m67026i(startDate, endDate));
            }
        }
        return new Selection(arrayList, Intrinsics.m123810e(startDate, endDate));
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00c0  */
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final kotlin.Pair<java.time.LocalDate, java.time.LocalDate> m67033p(ec3.InterfaceC24583d r6, ke.Date r7) {
        /*
            r5 = this;
            ec3.c r0 = r6.getSelection()
            java.util.List r0 = r0.m72622b()
            boolean r0 = r0.isEmpty()
            r1 = 0
            if (r0 == 0) goto L11
            r0 = r1
            goto L1f
        L11:
            ec3.c r0 = r6.getSelection()
            java.util.List r0 = r0.m72622b()
            java.lang.Object r0 = kotlin.collections.CollectionsKt.m123361v0(r0)
            java.time.LocalDate r0 = (java.time.LocalDate) r0
        L1f:
            cp2.d r2 = r5.features
            boolean r2 = r2.getIsSingle()
            if (r2 != 0) goto Lc1
            ec3.c r2 = r6.getSelection()
            java.util.List r2 = r2.m72622b()
            java.util.Collection r2 = (java.util.Collection) r2
            boolean r2 = r2.isEmpty()
            if (r2 != 0) goto Lc1
            ec3.c r1 = r6.getSelection()
            java.util.List r1 = r1.m72622b()
            java.lang.Object r1 = kotlin.collections.CollectionsKt.m123361v0(r1)
            java.time.LocalDate r1 = (java.time.LocalDate) r1
            ec3.c r2 = r6.getSelection()
            java.util.List r2 = r2.m72622b()
            java.lang.Object r2 = kotlin.collections.CollectionsKt.m123304G0(r2)
            java.time.LocalDate r2 = (java.time.LocalDate) r2
            ec3.c r3 = r6.getSelection()
            java.util.List r3 = r3.m72622b()
            java.lang.Object r3 = kotlin.collections.CollectionsKt.m123304G0(r3)
            java.time.LocalDate r3 = (java.time.LocalDate) r3
            if (r7 == 0) goto L73
            int r3 = r7.getYear()
            int r4 = r7.getMonth()
            int r7 = r7.getDay()
            java.time.LocalDate r3 = java.time.LocalDate.of(r3, r4, r7)
        L73:
            boolean r7 = kotlin.jvm.internal.Intrinsics.m123810e(r1, r2)
            if (r7 == 0) goto Lc0
            boolean r7 = kotlin.jvm.internal.Intrinsics.m123810e(r1, r3)
            if (r7 != 0) goto Lc0
            cp2.d r7 = r5.features
            boolean r7 = r7.getAllowSameDateSelection()
            r1 = 1
            if (r7 == 0) goto L8a
            r7 = r1
            goto L92
        L8a:
            ec3.c r7 = r6.getSelection()
            boolean r7 = r7.getStartEndRangeSameDate()
        L92:
            bp2.d r5 = r5.data
            j10.q$b r5 = r5.getDatePicker()
            j10.a r5 = r5.getEGDSDateRangePickerFragment()
            r3 = 0
            if (r5 == 0) goto La6
            boolean r5 = r5.getSameDaySelectionAllowed()
            if (r5 != 0) goto La6
            goto La7
        La6:
            r1 = r3
        La7:
            if (r7 == 0) goto Lab
            if (r1 == 0) goto Lc0
        Lab:
            ec3.c r5 = r6.getSelection()
            java.util.List r5 = r5.m72622b()
            java.lang.Object r5 = kotlin.collections.CollectionsKt.m123304G0(r5)
            java.time.LocalDate r5 = (java.time.LocalDate) r5
            r6 = 1
            java.time.LocalDate r1 = r5.plusDays(r6)
            goto Lc1
        Lc0:
            r1 = r2
        Lc1:
            kotlin.Pair r5 = kotlin.TuplesKt.m122991a(r0, r1)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: dp2.C22884c.m67033p(ec3.d, ke.z):kotlin.Pair");
    }

    @NotNull
    /* renamed from: q */
    public final InterfaceC53426d3<DateSelectorState> m67034q() {
        return this.state;
    }

    /* renamed from: r */
    public final LegalTextState m67035r(LegalTextState oldLegalTextState, int tabIndex, MonthlyPriceInsights monthlyPriceInsights) {
        TriggerAction.Sheet sheet;
        TriggerAction.Sheet sheet2;
        TriggerAction.CloseAnalytics closeAnalytics;
        TriggerAction.Analytics analytics;
        SearchFormPriceInsightsQuery.TriggerAction triggerAction;
        SearchFormPriceInsightsQuery.SearchFormPriceInsights searchFormPriceInsights;
        SearchFormPriceInsightsQuery.FlexibleDatesMonthly flexibleDatesMonthly;
        if (a.f79242a[EnumC20422c.INSTANCE.m59364b(tabIndex).ordinal()] != 1) {
            return new LegalTextState(false, false, null, null, null, null, null, 127, null);
        }
        SearchFormPriceInsightsQuery.Data monthlyPrices = monthlyPriceInsights.getMonthlyPrices();
        SearchFormPriceInsightsQuery.ExplainabilityText explainabilityText = (monthlyPrices == null || (searchFormPriceInsights = monthlyPrices.getSearchFormPriceInsights()) == null || (flexibleDatesMonthly = searchFormPriceInsights.getFlexibleDatesMonthly()) == null) ? null : flexibleDatesMonthly.getExplainabilityText();
        TriggerAction triggerAction2 = (explainabilityText == null || (triggerAction = explainabilityText.getTriggerAction()) == null) ? null : triggerAction.getTriggerAction();
        String text = explainabilityText != null ? explainabilityText.getText() : null;
        String str = text == null ? "" : text;
        ClientSideAnalytics clientSideAnalytics = (triggerAction2 == null || (analytics = triggerAction2.getAnalytics()) == null) ? null : analytics.getClientSideAnalytics();
        ClientSideAnalytics clientSideAnalytics2 = (triggerAction2 == null || (sheet2 = triggerAction2.getSheet()) == null || (closeAnalytics = sheet2.getCloseAnalytics()) == null) ? null : closeAnalytics.getClientSideAnalytics();
        String closeAccessibility = (triggerAction2 == null || (sheet = triggerAction2.getSheet()) == null) ? null : sheet.getCloseAccessibility();
        String text2 = triggerAction2 != null ? triggerAction2.getText() : null;
        return LegalTextState.m59385b(oldLegalTextState, false, false, str, text2 == null ? "" : text2, clientSideAnalytics, clientSideAnalytics2, closeAccessibility, 3, null);
    }

    /* renamed from: s */
    public final DateSelectorState m67036s() {
        Pair<LocalDate, LocalDate> pairM67030m = m67030m();
        LocalDate localDateM122967a = pairM67030m.m122967a();
        LocalDate localDateM122968b = pairM67030m.m122968b();
        int position = EnumC20422c.INSTANCE.m59363a(this.data.getModeSelected()).getPosition();
        EGDSOpenDatePickerActionFragment.DatePicker datePicker = this.data.getDatePicker();
        DateSelectorFeatures dateSelectorFeatures = this.features;
        EGDSDatePickerFlexibilityContentFragment eGDSDatePickerFlexibilityContentFragmentM67029l = m67029l(this.data.getDatePicker());
        Selection selectionM67032o = m67032o(localDateM122967a, localDateM122968b);
        EnumC7844b enumC7844b = this.features.getIsSingle() ? EnumC7844b.f40263e : EnumC7844b.f40264f;
        EGDSDatePickerFlexibilityCalendarContentFragment eGDSDatePickerFlexibilityCalendarContentFragmentM23864h = C5046a.m23864h(this.data.getDatePicker());
        return new DateSelectorState(datePicker, dateSelectorFeatures, eGDSDatePickerFlexibilityContentFragmentM67029l, null, position, selectionM67032o, enumC7844b, null, C5050e.m23906g(eGDSDatePickerFlexibilityCalendarContentFragmentM23864h != null ? eGDSDatePickerFlexibilityCalendarContentFragmentM23864h.m92912a() : null), C5050e.m23907h(this.data.getDatePicker(), this.data.getFlexibleDatesIncludeWeekendExtData(), this.features.getIsSingle()), null, 1160, null);
    }

    /* renamed from: t */
    public final void m67037t(InterfaceC24583d selectionState, Date upperBound) {
        EGDSDatePickerFlexibilityContentFragment.FlexibleDatesContent flexibleDatesContent;
        List<EGDSDatePickerFlexibilityCalendarContentFragment.FlexibleDateOption> listM92912a;
        this.tracker.m23920m();
        Pair<LocalDate, LocalDate> pairM67033p = m67033p(selectionState, upperBound);
        LocalDate localDateM122967a = pairM67033p.m122967a();
        LocalDate localDateM122968b = pairM67033p.m122968b();
        String strM67025h = m67025h(localDateM122967a);
        String strM67025h2 = m67025h(localDateM122968b);
        DateSelectorState value = this.state.getValue();
        EGDSOpenDatePickerActionFragment.DatePicker initialDatePicker = value.getInitialDatePicker();
        EGDSDatePickerFlexibilityCalendarContentFragment eGDSDatePickerFlexibilityCalendarContentFragmentM23864h = C5046a.m23864h(this.data.getDatePicker());
        EGDSDatePickerFlexibilityDatesContentFragment eGDSDatePickerFlexibilityDatesContentFragment = null;
        EGDSOpenDatePickerActionFragment.DatePicker datePickerM23846B = C5046a.m23846B(localDateM122967a, localDateM122968b, initialDatePicker, (eGDSDatePickerFlexibilityCalendarContentFragmentM23864h == null || (listM92912a = eGDSDatePickerFlexibilityCalendarContentFragmentM23864h.m92912a()) == null) ? null : C5046a.m23856L(listM92912a, value.getCalendarFlexDateState().getSelectedIndex()));
        EGDSDatePickerFlexibilityContentFragment eGDSDatePickerFlexibilityContentFragmentM67029l = m67029l(datePickerM23846B);
        if (eGDSDatePickerFlexibilityContentFragmentM67029l != null && (flexibleDatesContent = eGDSDatePickerFlexibilityContentFragmentM67029l.getFlexibleDatesContent()) != null) {
            eGDSDatePickerFlexibilityDatesContentFragment = flexibleDatesContent.getEGDSDatePickerFlexibilityDatesContentFragment();
        }
        if (!this.features.getFlexibleDatesEnabled() || eGDSDatePickerFlexibilityDatesContentFragment == null) {
            m67027j(new InterfaceC88095b.a(strM67025h, strM67025h2, new DatePickerData(datePickerM23846B, null, null, 6, null)));
        } else if (value.getFlexibleDatesContentState().getSelectedNight() == null) {
            m67027j(new InterfaceC88095b.a(strM67025h, strM67025h2, new DatePickerData(datePickerM23846B, this.data.getFlexibleDatesIncludeWeekendExtData(), null, 4, null)));
        } else {
            m67027j(new InterfaceC88095b.a(strM67025h, strM67025h2, new DatePickerData(C5046a.m23845A(C5050e.m23902c(value.getFlexibleDatesContentState(), eGDSDatePickerFlexibilityDatesContentFragment), datePickerM23846B), C20425f.m59383a(value.getFlexibleDatesContentState()), null, 4, null)));
        }
    }

    /* renamed from: u */
    public final void m67038u(InterfaceC88096c action) {
        EGDSDatePickerFlexibilityContentFragment.FlexibleDatesContent flexibleDatesContent;
        List<EGDSDatePickerFlexibilityCalendarContentFragment.FlexibleDateOption> listM92912a;
        this._state.setValue(DateSelectorState.m59370b(this.state.getValue(), null, null, null, null, 0, null, null, null, null, this.flexibleDatesHelper.getValue().m23931a(this._state.getValue().getFlexibleDatesContentState(), action), null, 1535, null));
        if (action instanceof InterfaceC88096c.a) {
            DateSelectorState value = this.state.getValue();
            LocalDate localDate = (LocalDate) CollectionsKt.firstOrNull(value.getDateSelection().m72622b());
            LocalDate localDate2 = (LocalDate) CollectionsKt.m123306I0(value.getDateSelection().m72622b());
            EGDSOpenDatePickerActionFragment.DatePicker initialDatePicker = value.getInitialDatePicker();
            EGDSDatePickerFlexibilityCalendarContentFragment eGDSDatePickerFlexibilityCalendarContentFragmentM23864h = C5046a.m23864h(this.data.getDatePicker());
            EGDSDatePickerFlexibilityDatesContentFragment eGDSDatePickerFlexibilityDatesContentFragment = null;
            EGDSOpenDatePickerActionFragment.DatePicker datePickerM23846B = C5046a.m23846B(localDate, localDate2, initialDatePicker, (eGDSDatePickerFlexibilityCalendarContentFragmentM23864h == null || (listM92912a = eGDSDatePickerFlexibilityCalendarContentFragmentM23864h.m92912a()) == null) ? null : C5046a.m23856L(listM92912a, value.getCalendarFlexDateState().getSelectedIndex()));
            EGDSDatePickerFlexibilityContentFragment dateSelectorFlexibility = value.getDateSelectorFlexibility();
            if (dateSelectorFlexibility != null && (flexibleDatesContent = dateSelectorFlexibility.getFlexibleDatesContent()) != null) {
                eGDSDatePickerFlexibilityDatesContentFragment = flexibleDatesContent.getEGDSDatePickerFlexibilityDatesContentFragment();
            }
            if (eGDSDatePickerFlexibilityDatesContentFragment == null) {
                m67027j(new InterfaceC88095b.b(new DatePickerData(datePickerM23846B, null, null, 6, null)));
            } else {
                m67027j(new InterfaceC88095b.b(new DatePickerData(C5046a.m23845A(C5050e.m23902c(value.getFlexibleDatesContentState(), eGDSDatePickerFlexibilityDatesContentFragment), datePickerM23846B), C20425f.m59383a(value.getFlexibleDatesContentState()), null, 4, null)));
            }
        }
    }

    /* renamed from: v */
    public final void m67039v(int index) {
        EgdsBasicTabs.Tab tab;
        EgdsBasicTab egdsBasicTab;
        EgdsBasicTab.ClickAnalytics clickAnalytics;
        this._state.setValue(DateSelectorState.m59370b(this.state.getValue(), null, null, null, null, index, null, null, null, null, null, m67035r(this.state.getValue().getLegalTextState(), index, this.state.getValue().getMonthlyPriceInsights()), 1007, null));
        List<EgdsBasicTabs.Tab> listM23882z = C5046a.m23882z(this.state.getValue().getDateSelectorFlexibility());
        this.tracker.m23908a((listM23882z == null || (tab = listM23882z.get(index)) == null || (egdsBasicTab = tab.getEgdsBasicTab()) == null || (clickAnalytics = egdsBasicTab.getClickAnalytics()) == null) ? null : clickAnalytics.getClientSideAnalytics());
        if (index != 0) {
            m67019C(this.state.getValue().getDateSelection());
        }
    }

    /* renamed from: w */
    public final void m67040w(Selection oldSelection, Selection newSelection) {
        if (newSelection.m72622b().isEmpty()) {
            return;
        }
        if (oldSelection.m72622b().isEmpty() || !Intrinsics.m123810e(CollectionsKt.m123361v0(oldSelection.m72622b()), CollectionsKt.m123361v0(newSelection.m72622b()))) {
            this.tracker.m23918k();
            m67021c(new InterfaceC88094a.UpdateDates(newSelection));
        } else {
            if (Intrinsics.m123810e(CollectionsKt.m123304G0(oldSelection.m72622b()), CollectionsKt.m123304G0(newSelection.m72622b()))) {
                return;
            }
            this.tracker.m23911d();
            m67021c(new InterfaceC88094a.UpdateDates(newSelection));
        }
    }

    /* renamed from: x */
    public final void m67041x(boolean show) {
        this._state.setValue(DateSelectorState.m59370b(this.state.getValue(), null, null, null, null, 0, null, null, null, null, null, LegalTextState.m59385b(this.state.getValue().getLegalTextState(), false, show, null, null, null, null, null, TripsIconAnimationConstants.RingAnimation.ANIMATION_ROTATION_DURATION, null), 1023, null));
        this.tracker.m23913f(show, this.state.getValue().getLegalTextState());
    }

    /* renamed from: y */
    public final void m67042y(boolean show) {
        this._state.setValue(DateSelectorState.m59370b(this.state.getValue(), null, null, null, null, 0, null, null, null, null, null, LegalTextState.m59385b(this.state.getValue().getLegalTextState(), show, false, null, null, null, null, null, WebSocketProtocol.PAYLOAD_SHORT, null), 1023, null));
        this.tracker.m23913f(show, this.state.getValue().getLegalTextState());
    }

    /* renamed from: z */
    public final void m67043z(@NotNull DateSelectorVMSavableState savableState) {
        Intrinsics.checkNotNullParameter(savableState, "savableState");
        InterfaceC53449i1<DateSelectorState> interfaceC53449i1 = this._state;
        DateSelectorState value = this.state.getValue();
        FlexibleDatesContentState flexibleDatesContentState = savableState.getFlexibleDatesContentState();
        interfaceC53449i1.setValue(DateSelectorState.m59370b(value, null, null, null, null, savableState.getSelectedTabIndex(), null, null, null, CalendarFlexDateState.m59356b(this.state.getValue().getCalendarFlexDateState(), savableState.getSelectedCalendarFlexDateIndex(), null, 2, null), flexibleDatesContentState, m67035r(LegalTextState.m59385b(this.state.getValue().getLegalTextState(), savableState.getShowLegalTextPopover(), savableState.getShowLegalTextBottomSheet(), null, null, null, null, null, 124, null), savableState.getSelectedTabIndex(), this.state.getValue().getMonthlyPriceInsights()), 239, null));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C22884c(DateSelectorInternalData dateSelectorInternalData, DateSelectorFeatures dateSelectorFeatures, InterfaceC74590v interfaceC74590v, C5051f c5051f, InterfaceC84103o0 interfaceC84103o0, Lazy lazy, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        C5051f c5051f2 = (i14 & 8) != 0 ? new C5051f(dateSelectorInternalData.getDatePicker(), dateSelectorFeatures, interfaceC74590v) : c5051f;
        this(dateSelectorInternalData, dateSelectorFeatures, interfaceC74590v, c5051f2, interfaceC84103o0, (i14 & 32) != 0 ? C5429d.m25160c(new C5054i(c5051f2)) : lazy);
    }
}
