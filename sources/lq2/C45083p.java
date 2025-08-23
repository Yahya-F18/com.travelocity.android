package lq2;

import androidx.view.AbstractC4086d1;
import ap2.C5046a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.Navigation;
import com.expedia.flights.fdo.presentation.FlightDetailSideSheetViewModelImpl;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.RegionNames;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.SuggestionV4;
import e20.PackagesSearchFormFragment;
import e20.PackagesSearchFormSelectionItem;
import j10.EGDSDateRangePickerFragment;
import j10.EGDSOpenDatePickerActionFragment;
import j10.EgdsSearchFormDatePickerField;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import jq2.C37811a;
import ke.Date;
import kotlin.C53513x2;
import kotlin.C73823s;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kq2.C41551a;
import kq2.C41552b;
import kq2.C41553c;
import kq2.C41554d;
import kq2.C41555e;
import lq2.InterfaceC45078k;
import lq2.InterfaceC45079l;
import md0.ProductShoppingCriteriaInput;
import md0.ak2;
import md0.kl0;
import md0.t11;
import mq2.EnumC53046f1;
import n10.EgdsSearchFormLocationField;
import org.jetbrains.annotations.NotNull;
import q10.EGDSBasicCheckBoxFragment;
import q10.EGDSBasicTravelerSelectorFragment;
import q10.EGDSRoomsTravelerSelectorFragment;
import q10.EgdsSearchFormTravelersField;
import ro2.C65770d;
import sb3.Option;
import tz2.AbstractC74583o;
import tz2.InterfaceC74590v;
import w12.EnumC78671a;
import wo2.C80118j;
import yp2.C85879h;

/* compiled from: PackagesSearchFormViewModel.kt */
@Metadata(m122959d1 = {"\u0000æ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001BS\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020\u00192\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0019H\u0002¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u0019H\u0002¢\u0006\u0004\b&\u0010%J\u000f\u0010'\u001a\u00020\u0019H\u0002¢\u0006\u0004\b'\u0010%J\u000f\u0010(\u001a\u00020\u0019H\u0002¢\u0006\u0004\b(\u0010%J!\u0010,\u001a\u00020\u00192\b\u0010*\u001a\u0004\u0018\u00010)2\u0006\u0010+\u001a\u00020\u0014H\u0002¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\u0019H\u0002¢\u0006\u0004\b.\u0010%J!\u00100\u001a\u00020\u00192\b\u0010/\u001a\u0004\u0018\u00010)2\u0006\u0010+\u001a\u00020\u0014H\u0002¢\u0006\u0004\b0\u0010-J\u000f\u00101\u001a\u00020\u0019H\u0002¢\u0006\u0004\b1\u0010%J\u000f\u00102\u001a\u00020\u0019H\u0002¢\u0006\u0004\b2\u0010%J\u0019\u00105\u001a\u00020\u00192\b\u00104\u001a\u0004\u0018\u000103H\u0002¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u00020\u0019H\u0002¢\u0006\u0004\b7\u0010%J\u000f\u00108\u001a\u00020\u0019H\u0002¢\u0006\u0004\b8\u0010%J\u0017\u0010;\u001a\u00020\u00192\u0006\u0010:\u001a\u000209H\u0002¢\u0006\u0004\b;\u0010<J\u0019\u0010=\u001a\u00020\u00192\b\u0010:\u001a\u0004\u0018\u000109H\u0002¢\u0006\u0004\b=\u0010<J\u001f\u0010@\u001a\u00020\u00192\u0006\u0010:\u001a\u00020>2\u0006\u0010?\u001a\u00020\u0014H\u0002¢\u0006\u0004\b@\u0010AJ!\u0010B\u001a\u00020\u00192\b\u0010:\u001a\u0004\u0018\u00010>2\u0006\u0010?\u001a\u00020\u0014H\u0002¢\u0006\u0004\bB\u0010AJ\u0017\u0010D\u001a\u00020\u00192\u0006\u0010C\u001a\u00020\u0014H\u0002¢\u0006\u0004\bD\u0010EJ\u000f\u0010F\u001a\u00020\u0019H\u0002¢\u0006\u0004\bF\u0010%J\u000f\u0010G\u001a\u00020\u0019H\u0002¢\u0006\u0004\bG\u0010%J\u0019\u0010H\u001a\u00020\u00192\b\u00104\u001a\u0004\u0018\u000103H\u0002¢\u0006\u0004\bH\u00106J\u000f\u0010I\u001a\u00020\u0019H\u0002¢\u0006\u0004\bI\u0010%J\u0017\u0010L\u001a\u00020J2\u0006\u0010K\u001a\u00020JH\u0002¢\u0006\u0004\bL\u0010MJ\u0017\u0010P\u001a\u00020N2\u0006\u0010O\u001a\u00020NH\u0002¢\u0006\u0004\bP\u0010QJ\u0017\u0010T\u001a\u00020R2\u0006\u0010S\u001a\u00020RH\u0002¢\u0006\u0004\bT\u0010UJ\u0017\u0010X\u001a\u00020V2\u0006\u0010W\u001a\u00020VH\u0002¢\u0006\u0004\bX\u0010YJ\u0017\u0010\\\u001a\u00020Z2\u0006\u0010[\u001a\u00020ZH\u0002¢\u0006\u0004\b\\\u0010]J\u0017\u0010_\u001a\u00020N2\u0006\u0010^\u001a\u00020NH\u0002¢\u0006\u0004\b_\u0010QJ\u0017\u0010c\u001a\u00020b2\u0006\u0010a\u001a\u00020`H\u0002¢\u0006\u0004\bc\u0010dJ\u000f\u0010e\u001a\u00020\u0014H\u0002¢\u0006\u0004\be\u0010\u0016J\u000f\u0010f\u001a\u00020\u0019H\u0002¢\u0006\u0004\bf\u0010%J\u000f\u0010g\u001a\u00020\u0019H\u0002¢\u0006\u0004\bg\u0010%J%\u0010l\u001a\u00020R2\f\u0010j\u001a\b\u0012\u0004\u0012\u00020i0h2\u0006\u0010k\u001a\u00020RH\u0002¢\u0006\u0004\bl\u0010mJ%\u0010o\u001a\u00020V2\f\u0010j\u001a\b\u0012\u0004\u0012\u00020i0h2\u0006\u0010n\u001a\u00020VH\u0002¢\u0006\u0004\bo\u0010pJ%\u0010q\u001a\u00020N2\f\u0010j\u001a\b\u0012\u0004\u0012\u00020i0h2\u0006\u0010O\u001a\u00020NH\u0002¢\u0006\u0004\bq\u0010rJ\u0017\u0010t\u001a\u00020V2\u0006\u0010s\u001a\u00020VH\u0002¢\u0006\u0004\bt\u0010YJ!\u0010x\u001a\u00020\u00192\u0012\u0010w\u001a\u000e\u0012\u0004\u0012\u00020v\u0012\u0004\u0012\u00020\u00190u¢\u0006\u0004\bx\u0010yJ\u0015\u0010{\u001a\u00020\u00192\u0006\u0010z\u001a\u00020\u0010¢\u0006\u0004\b{\u0010|J\u0017\u0010}\u001a\u00020\u00142\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b}\u0010~J\u0017\u0010\u007f\u001a\u00020\u00192\b\u0010z\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u007f\u0010|J\u0019\u0010\u0081\u0001\u001a\u00020\u00192\u0007\u0010w\u001a\u00030\u0080\u0001¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001R\u001a\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0083\u0001\u0010\u0084\u0001R\u0016\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0085\u0001\u0010\u0086\u0001R\u0016\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0087\u0001\u0010\u0088\u0001R\u0016\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0089\u0001\u0010\u008a\u0001R\u0016\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008b\u0001\u0010\u008c\u0001R\u0016\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008d\u0001\u0010\u008e\u0001R\u001e\u0010\u0092\u0001\u001a\t\u0012\u0004\u0012\u00020`0\u008f\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0090\u0001\u0010\u0091\u0001R%\u0010\u0095\u0001\u001a\u000e\u0012\u0004\u0012\u00020v\u0012\u0004\u0012\u00020\u00190u8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0093\u0001\u0010\u0094\u0001R\"\u0010a\u001a\t\u0012\u0004\u0012\u00020`0\u0096\u00018\u0006¢\u0006\u0010\n\u0006\b\u0097\u0001\u0010\u0098\u0001\u001a\u0006\b\u0099\u0001\u0010\u009a\u0001¨\u0006\u009b\u0001"}, m122960d2 = {"Llq2/p;", "Landroidx/lifecycle/d1;", "Lmd0/ty2;", "packageShoppingCriteria", "Ltz2/v;", "tracking", "Ltz2/o;", "experimentProvider", "Lkq2/b;", "mapper", "Lkq2/a;", "cacheManger", "Lkq2/e;", "validator", "Lkq2/c;", "tracker", "Llq2/m;", "initialParams", "<init>", "(Lmd0/ty2;Ltz2/v;Ltz2/o;Lkq2/b;Lkq2/a;Lkq2/e;Lkq2/c;Llq2/m;)V", "", "t3", "()Z", "Le20/a;", "formFragment", "", "G3", "(Le20/a;)V", "", FlightDetailSideSheetViewModelImpl.FLIGHT_DETAIL_SELECTED_INDEX, "K3", "(I)V", "Lsb3/t;", "selectedOption", "x3", "(Lsb3/t;)V", "I3", "()V", "D3", "Q3", "E3", "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;", "destinationSuggestion", "isSmallScreen", "C3", "(Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;Z)V", "J3", "originSuggestion", "H3", "z3", "A3", "Lj10/q$b;", "datePicker", "B3", "(Lj10/q$b;)V", "R3", "S3", "Lq10/i;", "travelerSelector", "w3", "(Lq10/i;)V", "v3", "Lq10/s;", "exitAnimationInProgress", "F3", "(Lq10/s;Z)V", "y3", "isChecked", "L3", "(Z)V", "M3", "N3", "O3", "P3", "Llq2/a;", "newCabinClassState", "V3", "(Llq2/a;)Llq2/a;", "Llq2/s;", "partialStayState", "Z3", "(Llq2/s;)Llq2/s;", "Llq2/d;", "newLocationState", "X3", "(Llq2/d;)Llq2/d;", "Llq2/c;", "newDatePickerState", "W3", "(Llq2/c;)Llq2/c;", "Llq2/t;", "newTravelerSelectorState", "a4", "(Llq2/t;)Llq2/t;", "newPartialStayState", "Y3", "Llq2/n;", "state", "Llq2/q;", "q3", "(Llq2/n;)Llq2/q;", "u3", "g4", "c4", "", "Llq2/i;", "errors", "oldLocation", "e4", "(Ljava/util/List;Llq2/d;)Llq2/d;", "oldDatePicker", "d4", "(Ljava/util/List;Llq2/c;)Llq2/c;", "f4", "(Ljava/util/List;Llq2/s;)Llq2/s;", "dateState", "p3", "Lkotlin/Function1;", "Llq2/k;", "action", "i4", "(Lkotlin/jvm/functions/Function1;)V", Navigation.CAR_SEARCH_PARAMS, "h4", "(Llq2/m;)V", "b4", "(Lmd0/ty2;)Z", "U3", "Llq2/l;", "s3", "(Llq2/l;)V", "d", "Lmd0/ty2;", "e", "Ltz2/o;", PhoneLaunchActivity.TAG, "Lkq2/b;", "g", "Lkq2/a;", "h", "Lkq2/e;", "i", "Lkq2/c;", "Ln0/i1;", "j", "Ln0/i1;", "_state", "k", "Lkotlin/jvm/functions/Function1;", "publicAction", "Ln0/d3;", "l", "Ln0/d3;", "r3", "()Ln0/d3;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: lq2.p */
/* loaded from: classes2.dex */
public final class C45083p extends AbstractC4086d1 {

    /* renamed from: d, reason: from kotlin metadata */
    public ProductShoppingCriteriaInput packageShoppingCriteria;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final AbstractC74583o experimentProvider;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final C41552b mapper;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final C41551a cacheManger;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final C41555e validator;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final C41553c tracker;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<PackagesSearchFormUIState> _state;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public Function1<? super InterfaceC45078k, Unit> publicAction;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53426d3<PackagesSearchFormUIState> state;

    public /* synthetic */ C45083p(ProductShoppingCriteriaInput productShoppingCriteriaInput, InterfaceC74590v interfaceC74590v, AbstractC74583o abstractC74583o, C41552b c41552b, C41551a c41551a, C41555e c41555e, C41553c c41553c, PackagesSearchFormParams packagesSearchFormParams, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        InterfaceC74590v interfaceC74590v2;
        C41553c c41553c2;
        C41552b c41552b2 = (i14 & 8) != 0 ? new C41552b() : c41552b;
        C41551a c41551a2 = (i14 & 16) != 0 ? new C41551a() : c41551a;
        C41555e c41555e2 = (i14 & 32) != 0 ? new C41555e(null, 1, null) : c41555e;
        if ((i14 & 64) != 0) {
            interfaceC74590v2 = interfaceC74590v;
            c41553c2 = new C41553c(interfaceC74590v2);
        } else {
            interfaceC74590v2 = interfaceC74590v;
            c41553c2 = c41553c;
        }
        this(productShoppingCriteriaInput, interfaceC74590v2, abstractC74583o, c41552b2, c41551a2, c41555e2, c41553c2, (i14 & 128) != 0 ? new PackagesSearchFormParams(null, false, null, false, null, null, 63, null) : packagesSearchFormParams);
    }

    /* renamed from: A3 */
    private final void m142267A3() {
        InterfaceC53449i1<PackagesSearchFormUIState> interfaceC53449i1 = this._state;
        interfaceC53449i1.setValue(PackagesSearchFormUIState.m142249b(interfaceC53449i1.getValue(), false, EnumC53046f1.f212769d, null, false, null, null, false, null, null, null, null, false, null, null, false, null, null, 131069, null));
    }

    /* renamed from: B3 */
    private final void m142268B3(EGDSOpenDatePickerActionFragment.DatePicker datePicker) {
        if (datePicker == null) {
            InterfaceC53449i1<PackagesSearchFormUIState> interfaceC53449i1 = this._state;
            interfaceC53449i1.setValue(PackagesSearchFormUIState.m142249b(interfaceC53449i1.getValue(), false, EnumC53046f1.f212769d, null, false, null, null, false, null, null, null, null, false, null, null, false, null, null, 131069, null));
        } else {
            InterfaceC53449i1<PackagesSearchFormUIState> interfaceC53449i12 = this._state;
            interfaceC53449i12.setValue(PackagesSearchFormUIState.m142249b(interfaceC53449i12.getValue(), false, m142280t3() ? this._state.getValue().getScreenMode() : EnumC53046f1.f212769d, null, false, null, null, false, null, DatePickerState.m142183b(this._state.getValue().getDatePicker(), C5046a.m23849E(this._state.getValue().getDatePicker().getDatePickerField(), datePicker), false, null, 6, null), null, null, false, null, null, false, null, null, 130813, null));
            m142278g4();
        }
    }

    /* renamed from: C3 */
    private final void m142269C3(SuggestionV4 destinationSuggestion, boolean isSmallScreen) {
        EgdsSearchFormLocationField egdsSearchFormLocationFieldM167774b;
        String primaryDisplayName;
        RegionNames regionNames;
        this.tracker.m130941b(this._state.getValue().getLocation().getDestination());
        InterfaceC53449i1<PackagesSearchFormUIState> interfaceC53449i1 = this._state;
        PackagesSearchFormUIState value = interfaceC53449i1.getValue();
        EnumC53046f1 screenMode = (m142280t3() && isSmallScreen) ? this._state.getValue().getScreenMode() : EnumC53046f1.f212769d;
        LocationState location = this._state.getValue().getLocation();
        EgdsSearchFormLocationField destination = this._state.getValue().getLocation().getDestination();
        if (destination != null) {
            if (destinationSuggestion == null || (regionNames = destinationSuggestion.getRegionNames()) == null || (primaryDisplayName = regionNames.getPrimaryDisplayName()) == null) {
                primaryDisplayName = "";
            }
            egdsSearchFormLocationFieldM167774b = EgdsSearchFormLocationField.m167774b(destination, null, null, null, null, null, null, null, null, null, null, null, null, null, null, primaryDisplayName, null, null, null, null, null, 1032191, null);
        } else {
            egdsSearchFormLocationFieldM167774b = null;
        }
        interfaceC53449i1.setValue(PackagesSearchFormUIState.m142249b(value, false, screenMode, null, false, null, null, false, LocationState.m142188b(location, null, egdsSearchFormLocationFieldM167774b, null, false, null, null, null, destinationSuggestion, null, null, 893, null), null, null, null, false, null, null, false, null, null, 130941, null));
        m142278g4();
    }

    /* renamed from: D3 */
    private final void m142270D3() {
        this.tracker.m130944e(this._state.getValue().getLocation().getDestination());
        InterfaceC53449i1<PackagesSearchFormUIState> interfaceC53449i1 = this._state;
        interfaceC53449i1.setValue(PackagesSearchFormUIState.m142249b(interfaceC53449i1.getValue(), false, EnumC53046f1.f212771f, null, false, null, null, false, null, null, null, null, false, null, null, false, null, null, 131069, null));
    }

    /* renamed from: E3 */
    private final void m142271E3() {
        this.tracker.m130943d(this._state.getValue().getLocation().getDestination());
        InterfaceC53449i1<PackagesSearchFormUIState> interfaceC53449i1 = this._state;
        interfaceC53449i1.setValue(PackagesSearchFormUIState.m142249b(interfaceC53449i1.getValue(), false, EnumC53046f1.f212769d, null, false, null, null, false, null, null, null, null, false, null, null, false, null, null, 131069, null));
    }

    /* renamed from: F3 */
    private final void m142272F3(EGDSRoomsTravelerSelectorFragment travelerSelector, boolean exitAnimationInProgress) {
        InterfaceC53449i1<PackagesSearchFormUIState> interfaceC53449i1 = this._state;
        interfaceC53449i1.setValue(PackagesSearchFormUIState.m142249b(interfaceC53449i1.getValue(), false, exitAnimationInProgress ? this._state.getValue().getScreenMode() : EnumC53046f1.f212769d, null, false, null, null, false, null, null, this._state.getValue().getTravelerSelector().m142341a(C85879h.m269646R(this._state.getValue().getTravelerSelector().getTravelerSelectorField(), travelerSelector, null)), null, false, null, null, false, null, null, 130557, null));
    }

    /* renamed from: P3 */
    private final void m142273P3() {
        this.tracker.m130947h(this.state.getValue().getSearchButton());
        if (m142281u3()) {
            this.publicAction.invoke(new InterfaceC45078k.c(m142310q3(this.state.getValue())));
        }
        m142277c4();
    }

    /* renamed from: R3 */
    private final void m142274R3() {
        this.tracker.m130945f(this._state.getValue().getTravelerSelector().getTravelerSelectorField());
        InterfaceC53449i1<PackagesSearchFormUIState> interfaceC53449i1 = this._state;
        interfaceC53449i1.setValue(PackagesSearchFormUIState.m142249b(interfaceC53449i1.getValue(), false, EnumC53046f1.f212773h, null, false, null, null, false, null, null, null, null, false, null, null, false, null, null, 131069, null));
    }

    /* renamed from: S3 */
    private final void m142275S3() {
        InterfaceC53449i1<PackagesSearchFormUIState> interfaceC53449i1 = this._state;
        interfaceC53449i1.setValue(PackagesSearchFormUIState.m142249b(interfaceC53449i1.getValue(), false, EnumC53046f1.f212769d, null, false, null, null, false, null, null, null, null, false, null, null, false, null, null, 131069, null));
    }

    /* renamed from: T3 */
    public static final Unit m142276T3(InterfaceC45078k it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: c4 */
    private final void m142277c4() {
        List<EnumC45076i> listM130959d = this.validator.m130959d(this.mapper.m130939h(this._state.getValue()));
        if (listM130959d.isEmpty()) {
            InterfaceC53449i1<PackagesSearchFormUIState> interfaceC53449i1 = this._state;
            interfaceC53449i1.setValue(PackagesSearchFormUIState.m142249b(interfaceC53449i1.getValue(), false, null, null, false, null, null, false, LocationState.m142188b(this._state.getValue().getLocation(), null, null, null, false, null, null, null, null, null, null, 1015, null), DatePickerState.m142183b(this._state.getValue().getDatePicker(), null, false, null, 5, null), null, null, false, null, PartialStayState.m142333b(this._state.getValue().getPartialStay(), null, null, null, null, false, null, 47, null), false, null, null, 120447, null));
            return;
        }
        PackagesSearchFormFragment packagesSearchFormFragmentM130929a = this.cacheManger.m130929a(C41554d.m130954e(this._state.getValue().getPackageTypesSection().m142212d()));
        PackagesSearchFormFragment.ErrorSummary errorSummary = packagesSearchFormFragmentM130929a != null ? packagesSearchFormFragmentM130929a.getErrorSummary() : null;
        if (!this._state.getValue().getShowError()) {
            this.tracker.m130948i(errorSummary);
        }
        InterfaceC53449i1<PackagesSearchFormUIState> interfaceC53449i12 = this._state;
        interfaceC53449i12.setValue(PackagesSearchFormUIState.m142249b(interfaceC53449i12.getValue(), false, null, null, false, null, null, false, m142305e4(listM130959d, this._state.getValue().getLocation()), m142304d4(listM130959d, this._state.getValue().getDatePicker()), null, null, true, this.validator.m130957b(listM130959d, errorSummary), m142306f4(listM130959d, this._state.getValue().getPartialStay()), false, null, null, 116351, null));
    }

    /* renamed from: g4 */
    private final void m142278g4() {
        if (this._state.getValue().getShowError()) {
            m142277c4();
        }
    }

    /* renamed from: t3 */
    private final boolean m142280t3() {
        return this.experimentProvider.resolveExperimentAndLog(EnumC78671a.f322525i.getId()).isVariant1();
    }

    /* renamed from: u3 */
    private final boolean m142281u3() {
        return this.validator.m130959d(this.mapper.m130939h(this._state.getValue())).isEmpty();
    }

    /* renamed from: v3 */
    private final void m142282v3(EGDSBasicTravelerSelectorFragment travelerSelector) {
        if (travelerSelector != null) {
            m142283w3(travelerSelector);
        }
    }

    /* renamed from: w3 */
    private final void m142283w3(EGDSBasicTravelerSelectorFragment travelerSelector) {
        InterfaceC53449i1<PackagesSearchFormUIState> interfaceC53449i1 = this._state;
        interfaceC53449i1.setValue(PackagesSearchFormUIState.m142249b(interfaceC53449i1.getValue(), false, m142280t3() ? this._state.getValue().getScreenMode() : EnumC53046f1.f212769d, null, false, null, null, false, null, null, this._state.getValue().getTravelerSelector().m142341a(C85879h.m269646R(this._state.getValue().getTravelerSelector().getTravelerSelectorField(), null, travelerSelector)), null, false, null, null, false, null, null, 130557, null));
    }

    /* renamed from: y3 */
    private final void m142284y3(EGDSRoomsTravelerSelectorFragment travelerSelector, boolean exitAnimationInProgress) {
        if (travelerSelector != null) {
            m142272F3(travelerSelector, exitAnimationInProgress);
        }
    }

    /* renamed from: z3 */
    private final void m142285z3() {
        InterfaceC53449i1<PackagesSearchFormUIState> interfaceC53449i1 = this._state;
        interfaceC53449i1.setValue(PackagesSearchFormUIState.m142249b(interfaceC53449i1.getValue(), false, EnumC53046f1.f212772g, null, false, null, null, false, null, null, null, null, false, null, null, false, null, null, 131069, null));
    }

    /* renamed from: G3 */
    public final void m142286G3(PackagesSearchFormFragment formFragment) {
        PackageTypeSectionState packageTypeSectionStateM130936e = this.mapper.m130936e(formFragment);
        ak2 ak2VarM130954e = C41554d.m130954e(packageTypeSectionStateM130936e.m142212d());
        this.cacheManger.m130931c(ak2VarM130954e, formFragment);
        this.publicAction.invoke(new InterfaceC45078k.OnPackageTypeChanged(ak2VarM130954e));
        InterfaceC53449i1<PackagesSearchFormUIState> interfaceC53449i1 = this._state;
        PackagesSearchFormUIState value = interfaceC53449i1.getValue();
        CabinClassState cabinClassStateM142297V3 = m142297V3(this.mapper.m130932a(formFragment));
        LocationState locationStateM142299X3 = m142299X3(this.mapper.m130935d(formFragment));
        DatePickerState datePickerStateM142298W3 = m142298W3(this.mapper.m130933b(formFragment));
        TravelerSelectorState travelerSelectorStateM142302a4 = m142302a4(this.mapper.m130938g(formFragment));
        PackagesSearchFormFragment.Search search = formFragment.getSearch();
        interfaceC53449i1.setValue(PackagesSearchFormUIState.m142249b(value, false, null, null, false, packageTypeSectionStateM130936e, cabinClassStateM142297V3, false, locationStateM142299X3, datePickerStateM142298W3, travelerSelectorStateM142302a4, search != null ? search.getEGDSSearchFormButtonFragment() : null, false, null, m142301Z3(this.mapper.m130937f(formFragment)), false, null, null, 118862, null));
    }

    /* renamed from: H3 */
    public final void m142287H3(SuggestionV4 originSuggestion, boolean isSmallScreen) {
        EgdsSearchFormLocationField egdsSearchFormLocationFieldM167774b;
        String primaryDisplayName;
        RegionNames regionNames;
        this.tracker.m130941b(this._state.getValue().getLocation().getOrigin());
        InterfaceC53449i1<PackagesSearchFormUIState> interfaceC53449i1 = this._state;
        PackagesSearchFormUIState value = interfaceC53449i1.getValue();
        EnumC53046f1 screenMode = (m142280t3() && isSmallScreen) ? this._state.getValue().getScreenMode() : EnumC53046f1.f212769d;
        LocationState location = this._state.getValue().getLocation();
        EgdsSearchFormLocationField origin = this._state.getValue().getLocation().getOrigin();
        if (origin != null) {
            if (originSuggestion == null || (regionNames = originSuggestion.getRegionNames()) == null || (primaryDisplayName = regionNames.getPrimaryDisplayName()) == null) {
                primaryDisplayName = "";
            }
            egdsSearchFormLocationFieldM167774b = EgdsSearchFormLocationField.m167774b(origin, null, null, null, null, null, null, null, null, null, null, null, null, null, null, primaryDisplayName, null, null, null, null, null, 1032191, null);
        } else {
            egdsSearchFormLocationFieldM167774b = null;
        }
        interfaceC53449i1.setValue(PackagesSearchFormUIState.m142249b(value, false, screenMode, null, false, null, null, false, LocationState.m142188b(location, egdsSearchFormLocationFieldM167774b, null, null, false, null, null, originSuggestion, null, null, null, 958, null), null, null, null, false, null, null, false, null, null, 130941, null));
        m142278g4();
    }

    /* renamed from: I3 */
    public final void m142288I3() {
        this.tracker.m130944e(this._state.getValue().getLocation().getOrigin());
        InterfaceC53449i1<PackagesSearchFormUIState> interfaceC53449i1 = this._state;
        interfaceC53449i1.setValue(PackagesSearchFormUIState.m142249b(interfaceC53449i1.getValue(), false, EnumC53046f1.f212770e, null, false, null, null, false, null, null, null, null, false, null, null, false, null, null, 131069, null));
    }

    /* renamed from: J3 */
    public final void m142289J3() {
        this.tracker.m130943d(this._state.getValue().getLocation().getOrigin());
        InterfaceC53449i1<PackagesSearchFormUIState> interfaceC53449i1 = this._state;
        interfaceC53449i1.setValue(PackagesSearchFormUIState.m142249b(interfaceC53449i1.getValue(), false, EnumC53046f1.f212769d, null, false, null, null, false, null, null, null, null, false, null, null, false, null, null, 131069, null));
    }

    /* renamed from: K3 */
    public final void m142290K3(int selectedIndex) {
        if (selectedIndex < 0) {
            return;
        }
        List listT1 = CollectionsKt.m123358t1(this._state.getValue().getPackageTypesSection().m142212d());
        int i14 = 0;
        for (Object obj : listT1) {
            int i15 = i14 + 1;
            if (i14 < 0) {
                C41063f.m123537x();
            }
            listT1.set(i14, PackagesSearchFormSelectionItem.m70200b((PackagesSearchFormSelectionItem) obj, null, null, null, i14 == selectedIndex, null, null, null, 119, null));
            i14 = i15;
        }
        PackagesSearchFormSelectionItem packagesSearchFormSelectionItem = (PackagesSearchFormSelectionItem) CollectionsKt.m123365x0(listT1, selectedIndex);
        if (packagesSearchFormSelectionItem == null) {
            return;
        }
        this.tracker.m130942c(packagesSearchFormSelectionItem);
        ak2 ak2VarM130954e = C41554d.m130954e(listT1);
        PackagesSearchFormFragment packagesSearchFormFragmentM130929a = this.cacheManger.m130929a(ak2VarM130954e);
        this.publicAction.invoke(new InterfaceC45078k.OnPackageTypeChanged(ak2VarM130954e));
        InterfaceC53449i1<PackagesSearchFormUIState> interfaceC53449i1 = this._state;
        interfaceC53449i1.setValue(packagesSearchFormFragmentM130929a == null ? PackagesSearchFormUIState.m142249b(this.state.getValue(), true, null, null, false, PackageTypeSectionState.m142209b(this._state.getValue().getPackageTypesSection(), false, listT1, 1, null), CabinClassState.m142177b(this._state.getValue().getCabinClass(), C41554d.m130951b(ak2VarM130954e), null, null, 6, null), false, null, null, null, null, false, null, null, false, null, null, 128974, null) : PackagesSearchFormUIState.m142249b(interfaceC53449i1.getValue(), false, null, null, false, this.mapper.m130936e(packagesSearchFormFragmentM130929a), m142297V3(this.mapper.m130932a(packagesSearchFormFragmentM130929a)), false, m142299X3(this.mapper.m130935d(packagesSearchFormFragmentM130929a)), m142298W3(this.mapper.m130933b(packagesSearchFormFragmentM130929a)), m142302a4(this.mapper.m130938g(packagesSearchFormFragmentM130929a)), null, false, null, m142301Z3(this.mapper.m130937f(packagesSearchFormFragmentM130929a)), false, null, null, 119886, null));
    }

    /* renamed from: L3 */
    public final void m142291L3(boolean isChecked) {
        this.tracker.m130946g(this.state.getValue().getPartialStay().getPartialStayCheckBox());
        kl0 kl0Var = isChecked ? kl0.f194392g : kl0.f194394i;
        if (C41554d.m130953d(C41554d.m130954e(this._state.getValue().getPackageTypesSection().m142212d()))) {
            InterfaceC53449i1<PackagesSearchFormUIState> interfaceC53449i1 = this._state;
            PackagesSearchFormUIState value = interfaceC53449i1.getValue();
            PartialStayState partialStay = this._state.getValue().getPartialStay();
            boolean z14 = kl0Var == kl0.f194392g;
            EGDSBasicCheckBoxFragment partialStayCheckBox = this._state.getValue().getPartialStay().getPartialStayCheckBox();
            interfaceC53449i1.setValue(PackagesSearchFormUIState.m142249b(value, false, null, null, false, null, null, false, null, null, null, null, false, null, PartialStayState.m142333b(partialStay, null, partialStayCheckBox != null ? EGDSBasicCheckBoxFragment.m192582b(partialStayCheckBox, null, false, null, null, kl0Var, false, null, null, null, 495, null) : null, null, Boolean.valueOf(z14), false, null, 53, null), false, null, null, 122879, null));
            m142278g4();
        }
    }

    /* renamed from: M3 */
    public final void m142292M3() {
        InterfaceC53449i1<PackagesSearchFormUIState> interfaceC53449i1 = this._state;
        interfaceC53449i1.setValue(PackagesSearchFormUIState.m142249b(interfaceC53449i1.getValue(), false, EnumC53046f1.f212774i, null, false, null, null, false, null, null, null, null, false, null, null, false, null, null, 131069, null));
    }

    /* renamed from: N3 */
    public final void m142293N3() {
        InterfaceC53449i1<PackagesSearchFormUIState> interfaceC53449i1 = this._state;
        interfaceC53449i1.setValue(PackagesSearchFormUIState.m142249b(interfaceC53449i1.getValue(), false, EnumC53046f1.f212769d, null, false, null, null, false, null, null, null, null, false, null, null, false, null, null, 131069, null));
    }

    /* renamed from: O3 */
    public final void m142294O3(EGDSOpenDatePickerActionFragment.DatePicker datePicker) {
        if (datePicker == null) {
            InterfaceC53449i1<PackagesSearchFormUIState> interfaceC53449i1 = this._state;
            interfaceC53449i1.setValue(PackagesSearchFormUIState.m142249b(interfaceC53449i1.getValue(), false, EnumC53046f1.f212769d, null, false, null, null, false, null, null, null, null, false, null, null, false, null, null, 131069, null));
        } else {
            InterfaceC53449i1<PackagesSearchFormUIState> interfaceC53449i12 = this._state;
            interfaceC53449i12.setValue(PackagesSearchFormUIState.m142249b(interfaceC53449i12.getValue(), false, m142280t3() ? this._state.getValue().getScreenMode() : EnumC53046f1.f212769d, null, false, null, null, false, null, null, null, null, false, null, PartialStayState.m142333b(this._state.getValue().getPartialStay(), C5046a.m23849E(this._state.getValue().getPartialStay().getDatePickerField(), datePicker), null, null, null, false, null, 62, null), false, null, null, 122877, null));
            m142278g4();
        }
    }

    /* renamed from: Q3 */
    public final void m142295Q3() {
        EgdsSearchFormLocationField egdsSearchFormLocationFieldM167774b;
        RegionNames regionNames;
        String primaryDisplayName;
        RegionNames regionNames2;
        String primaryDisplayName2;
        this.tracker.m130949j(this._state.getValue().getLocation().getVerticalSwapper());
        SuggestionV4 destinationSuggestion = this._state.getValue().getLocation().getDestinationSuggestion();
        EgdsSearchFormLocationField egdsSearchFormLocationFieldM167774b2 = null;
        SuggestionV4 suggestionV4Copy$default = destinationSuggestion != null ? SuggestionV4.copy$default(destinationSuggestion, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 131071, null) : null;
        SuggestionV4 originSuggestion = this._state.getValue().getLocation().getOriginSuggestion();
        SuggestionV4 suggestionV4Copy$default2 = originSuggestion != null ? SuggestionV4.copy$default(originSuggestion, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 131071, null) : null;
        EgdsSearchFormLocationField origin = this._state.getValue().getLocation().getOrigin();
        if (origin != null) {
            egdsSearchFormLocationFieldM167774b = EgdsSearchFormLocationField.m167774b(origin, null, null, null, null, null, null, null, null, null, null, null, null, null, null, (suggestionV4Copy$default == null || (regionNames2 = suggestionV4Copy$default.getRegionNames()) == null || (primaryDisplayName2 = regionNames2.getPrimaryDisplayName()) == null) ? "" : primaryDisplayName2, null, null, null, null, null, 1032191, null);
        } else {
            egdsSearchFormLocationFieldM167774b = null;
        }
        EgdsSearchFormLocationField destination = this._state.getValue().getLocation().getDestination();
        if (destination != null) {
            egdsSearchFormLocationFieldM167774b2 = EgdsSearchFormLocationField.m167774b(destination, null, null, null, null, null, null, null, null, null, null, null, null, null, null, (suggestionV4Copy$default2 == null || (regionNames = suggestionV4Copy$default2.getRegionNames()) == null || (primaryDisplayName = regionNames.getPrimaryDisplayName()) == null) ? "" : primaryDisplayName, null, null, null, null, null, 1032191, null);
        }
        EgdsSearchFormLocationField egdsSearchFormLocationField = egdsSearchFormLocationFieldM167774b2;
        InterfaceC53449i1<PackagesSearchFormUIState> interfaceC53449i1 = this._state;
        interfaceC53449i1.setValue(PackagesSearchFormUIState.m142249b(interfaceC53449i1.getValue(), false, null, null, false, null, null, false, LocationState.m142188b(this._state.getValue().getLocation(), egdsSearchFormLocationFieldM167774b, egdsSearchFormLocationField, null, false, null, null, suggestionV4Copy$default, suggestionV4Copy$default2, null, null, 828, null), null, null, null, false, null, null, false, null, null, 130943, null));
        m142278g4();
    }

    /* renamed from: U3 */
    public final void m142296U3(PackagesSearchFormParams params) {
        this.cacheManger.m130930b();
        this._state.setValue(new PackagesSearchFormUIState(false, null, null, false, null, null, false, null, null, null, null, false, null, null, false, null, null, 131071, null));
        if (params != null) {
            m142307h4(params);
        }
    }

    /* renamed from: V3 */
    public final CabinClassState m142297V3(CabinClassState newCabinClassState) {
        Option selectedCabinClass = this._state.getValue().getCabinClass().getSelectedCabinClass();
        return !Intrinsics.m123810e(selectedCabinClass, C45069b.m142182a()) ? CabinClassState.m142177b(newCabinClassState, false, selectedCabinClass, null, 5, null) : newCabinClassState;
    }

    /* renamed from: W3 */
    public final DatePickerState m142298W3(DatePickerState newDatePickerState) {
        EgdsSearchFormDatePickerField datePickerField = this._state.getValue().getDatePicker().getDatePickerField();
        EGDSDateRangePickerFragment eGDSDateRangePickerFragmentM23859c = C5046a.m23859c(datePickerField);
        EGDSOpenDatePickerActionFragment.DatePicker datePickerM23857a = C5046a.m23857a(newDatePickerState.getDatePickerField());
        EGDSDateRangePickerFragment eGDSDateRangePickerFragmentM23859c2 = C5046a.m23859c(newDatePickerState.getDatePickerField());
        if (datePickerField == null || eGDSDateRangePickerFragmentM23859c == null || datePickerM23857a == null || eGDSDateRangePickerFragmentM23859c2 == null) {
            return newDatePickerState;
        }
        EgdsSearchFormDatePickerField egdsSearchFormDatePickerFieldM23849E = C5046a.m23849E(datePickerField, EGDSOpenDatePickerActionFragment.DatePicker.m107548b(datePickerM23857a, null, EGDSDateRangePickerFragment.m107403b(eGDSDateRangePickerFragmentM23859c2, null, null, null, null, null, null, null, null, null, false, eGDSDateRangePickerFragmentM23859c.getSelectedEndDate(), eGDSDateRangePickerFragmentM23859c.getSelectedStartDate(), null, null, null, null, null, null, null, null, null, null, null, 8385535, null), null, 5, null));
        EgdsSearchFormDatePickerField egdsSearchFormDatePickerFieldM107483b = null;
        if (egdsSearchFormDatePickerFieldM23849E != null) {
            EgdsSearchFormDatePickerField datePickerField2 = newDatePickerState.getDatePickerField();
            String label = datePickerField2 != null ? datePickerField2.getLabel() : null;
            EgdsSearchFormDatePickerField datePickerField3 = newDatePickerState.getDatePickerField();
            egdsSearchFormDatePickerFieldM107483b = EgdsSearchFormDatePickerField.m107483b(egdsSearchFormDatePickerFieldM23849E, null, null, null, null, label, null, null, datePickerField3 != null ? datePickerField3.getPlaceholder() : null, null, null, null, null, 3951, null);
        }
        return m142309p3(DatePickerState.m142183b(newDatePickerState, egdsSearchFormDatePickerFieldM107483b, false, null, 6, null));
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0030 A[PHI: r4
  0x0030: PHI (r4v7 java.lang.String) = (r4v1 java.lang.String), (r4v9 java.lang.String) binds: [B:20:0x003c, B:14:0x002d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0062  */
    /* renamed from: X3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final lq2.LocationState m142299X3(lq2.LocationState r45) {
        /*
            Method dump skipped, instructions count: 303
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: lq2.C45083p.m142299X3(lq2.d):lq2.d");
    }

    /* renamed from: Y3 */
    public final PartialStayState m142300Y3(PartialStayState newPartialStayState) {
        EgdsSearchFormDatePickerField datePickerField = newPartialStayState.getDatePickerField();
        EgdsSearchFormDatePickerField datePickerField2 = this._state.getValue().getPartialStay().getDatePickerField();
        EGDSDateRangePickerFragment eGDSDateRangePickerFragmentM23859c = C5046a.m23859c(datePickerField2);
        EGDSOpenDatePickerActionFragment.DatePicker datePickerM23857a = C5046a.m23857a(datePickerField);
        EGDSDateRangePickerFragment eGDSDateRangePickerFragmentM23859c2 = C5046a.m23859c(datePickerField);
        if (datePickerField2 == null || eGDSDateRangePickerFragmentM23859c == null || datePickerM23857a == null || eGDSDateRangePickerFragmentM23859c2 == null) {
            return newPartialStayState;
        }
        return PartialStayState.m142333b(newPartialStayState, C5046a.m23849E(datePickerField2, EGDSOpenDatePickerActionFragment.DatePicker.m107548b(datePickerM23857a, null, EGDSDateRangePickerFragment.m107403b(eGDSDateRangePickerFragmentM23859c2, null, null, null, null, null, null, null, null, null, false, eGDSDateRangePickerFragmentM23859c.getSelectedEndDate(), eGDSDateRangePickerFragmentM23859c.getSelectedStartDate(), null, null, null, null, null, null, null, null, null, null, null, 8385535, null), null, 5, null)), null, null, null, false, null, 62, null);
    }

    /* renamed from: Z3 */
    public final PartialStayState m142301Z3(PartialStayState partialStayState) {
        EGDSBasicCheckBoxFragment partialStayCheckBox = this._state.getValue().getPartialStay().getPartialStayCheckBox();
        if (partialStayCheckBox == null) {
            partialStayCheckBox = partialStayState.getPartialStayCheckBox();
        }
        EGDSBasicCheckBoxFragment eGDSBasicCheckBoxFragment = partialStayCheckBox;
        Boolean isPartialStayChecked = this._state.getValue().getPartialStay().getIsPartialStayChecked();
        if (isPartialStayChecked == null) {
            isPartialStayChecked = partialStayState.getIsPartialStayChecked();
        }
        if (C41554d.m130952c(C41554d.m130954e(this._state.getValue().getPackageTypesSection().m142212d()))) {
            Boolean bool = Boolean.TRUE;
            if (Intrinsics.m123810e(isPartialStayChecked, bool)) {
                return PartialStayState.m142333b(partialStayState, m142300Y3(partialStayState).getDatePickerField(), eGDSBasicCheckBoxFragment != null ? EGDSBasicCheckBoxFragment.m192582b(eGDSBasicCheckBoxFragment, null, false, null, null, kl0.f194392g, false, null, null, null, 495, null) : null, null, bool, false, null, 52, null);
            }
        }
        return partialStayState;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00e6  */
    /* renamed from: a4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final lq2.TravelerSelectorState m142302a4(lq2.TravelerSelectorState r20) {
        /*
            Method dump skipped, instructions count: 240
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: lq2.C45083p.m142302a4(lq2.t):lq2.t");
    }

    /* renamed from: b4 */
    public final boolean m142303b4(ProductShoppingCriteriaInput packageShoppingCriteria) {
        if (Intrinsics.m123810e(this.packageShoppingCriteria, packageShoppingCriteria)) {
            return false;
        }
        this.packageShoppingCriteria = packageShoppingCriteria;
        return true;
    }

    /* renamed from: d4 */
    public final DatePickerState m142304d4(List<? extends EnumC45076i> errors, DatePickerState oldDatePicker) {
        EnumC45076i enumC45076iM142221a = C45077j.m142221a(errors);
        return DatePickerState.m142183b(oldDatePicker, null, enumC45076iM142221a != null, this.validator.m130956a(this.mapper.m130934c(enumC45076iM142221a, this._state.getValue())), 1, null);
    }

    /* renamed from: e4 */
    public final LocationState m142305e4(List<? extends EnumC45076i> errors, LocationState oldLocation) {
        EnumC45076i enumC45076iM142223c = C45077j.m142223c(errors);
        EnumC45076i enumC45076iM142222b = C45077j.m142222b(errors);
        return LocationState.m142188b(oldLocation, null, null, null, (enumC45076iM142223c == null && enumC45076iM142222b == null) ? false : true, this.validator.m130956a(this.mapper.m130934c(enumC45076iM142223c, this._state.getValue())), this.validator.m130956a(this.mapper.m130934c(enumC45076iM142222b, this._state.getValue())), null, null, null, null, 967, null);
    }

    /* renamed from: f4 */
    public final PartialStayState m142306f4(List<? extends EnumC45076i> errors, PartialStayState partialStayState) {
        EnumC45076i enumC45076iM142224d = C45077j.m142224d(errors);
        return PartialStayState.m142333b(partialStayState, null, null, null, null, enumC45076iM142224d != null, this.validator.m130956a(this.mapper.m130934c(enumC45076iM142224d, this._state.getValue())), 15, null);
    }

    /* renamed from: h4 */
    public final void m142307h4(@NotNull PackagesSearchFormParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (C41554d.m130954e(this._state.getValue().getPackageTypesSection().m142212d()) != params.getPackageType()) {
            Iterator<PackagesSearchFormSelectionItem> it = this._state.getValue().getPackageTypesSection().m142212d().iterator();
            int i14 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i14 = -1;
                    break;
                } else if (C41554d.m130955f(it.next()) == params.getPackageType()) {
                    break;
                } else {
                    i14++;
                }
            }
            m142290K3(i14);
        }
        InterfaceC53449i1<PackagesSearchFormUIState> interfaceC53449i1 = this._state;
        interfaceC53449i1.setValue(PackagesSearchFormUIState.m142249b(interfaceC53449i1.getValue(), false, null, params.getTitle(), params.getFullScreenMode(), null, null, false, null, null, null, null, false, null, null, params.getUseSearchLocationBFF(), params.getPageLocation(), params.getPaddings(), 16371, null));
    }

    /* renamed from: i4 */
    public final void m142308i4(@NotNull Function1<? super InterfaceC45078k, Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.publicAction = action;
    }

    /* renamed from: p3 */
    public final DatePickerState m142309p3(DatePickerState dateState) {
        EGDSDateRangePickerFragment.SelectedEndDate selectedEndDate;
        EGDSDateRangePickerFragment.SelectedStartDate selectedStartDate;
        EGDSDateRangePickerFragment.ValidDaysUpperBoundInclusive validDaysUpperBoundInclusive;
        EgdsSearchFormDatePickerField datePickerField = dateState.getDatePickerField();
        EGDSDateRangePickerFragment eGDSDateRangePickerFragmentM23859c = C5046a.m23859c(datePickerField);
        EGDSDateRangePickerFragment eGDSDateRangePickerFragmentM107403b = null;
        Date date = (eGDSDateRangePickerFragmentM23859c == null || (validDaysUpperBoundInclusive = eGDSDateRangePickerFragmentM23859c.getValidDaysUpperBoundInclusive()) == null) ? null : validDaysUpperBoundInclusive.getDate();
        EGDSDateRangePickerFragment eGDSDateRangePickerFragmentM23859c2 = C5046a.m23859c(datePickerField);
        Date date2 = (eGDSDateRangePickerFragmentM23859c2 == null || (selectedStartDate = eGDSDateRangePickerFragmentM23859c2.getSelectedStartDate()) == null) ? null : selectedStartDate.getDate();
        EGDSDateRangePickerFragment eGDSDateRangePickerFragmentM23859c3 = C5046a.m23859c(datePickerField);
        Date date3 = (eGDSDateRangePickerFragmentM23859c3 == null || (selectedEndDate = eGDSDateRangePickerFragmentM23859c3.getSelectedEndDate()) == null) ? null : selectedEndDate.getDate();
        EGDSOpenDatePickerActionFragment.DatePicker datePickerM23857a = C5046a.m23857a(datePickerField);
        if (date != null && date2 != null && date3 != null && datePickerM23857a != null) {
            C73823s c73823s = C73823s.f298277a;
            if (!c73823s.m232866f(date2, date) || c73823s.m232865e(date3, date)) {
                EGDSDateRangePickerFragment eGDSDateRangePickerFragmentM23859c4 = C5046a.m23859c(this.mapper.m130933b(C80118j.f330975a.m253094m(C41554d.m130954e(this._state.getValue().getPackageTypesSection().m142212d()))).getDatePickerField());
                EGDSDateRangePickerFragment eGDSDateRangePickerFragment = datePickerM23857a.getEGDSDateRangePickerFragment();
                if (eGDSDateRangePickerFragment != null) {
                    eGDSDateRangePickerFragmentM107403b = EGDSDateRangePickerFragment.m107403b(eGDSDateRangePickerFragment, null, null, null, null, null, null, null, null, null, false, eGDSDateRangePickerFragmentM23859c4 != null ? eGDSDateRangePickerFragmentM23859c4.getSelectedEndDate() : null, eGDSDateRangePickerFragmentM23859c4 != null ? eGDSDateRangePickerFragmentM23859c4.getSelectedStartDate() : null, null, null, null, null, null, null, null, null, null, null, null, 8385535, null);
                }
                return DatePickerState.m142183b(dateState, C5046a.m23849E(datePickerField, EGDSOpenDatePickerActionFragment.DatePicker.m107548b(datePickerM23857a, null, eGDSDateRangePickerFragmentM107403b, null, 5, null)), false, null, 6, null);
            }
        }
        return dateState;
    }

    /* renamed from: q3 */
    public final PackagesSearchParams m142310q3(PackagesSearchFormUIState state) {
        Date date;
        Date date2;
        EGDSDateRangePickerFragment.SelectedEndDate selectedEndDate;
        EGDSDateRangePickerFragment.SelectedStartDate selectedStartDate;
        EGDSDateRangePickerFragment.SelectedEndDate selectedEndDate2;
        EGDSDateRangePickerFragment.SelectedStartDate selectedStartDate2;
        EGDSDateRangePickerFragment eGDSDateRangePickerFragmentM23859c = C5046a.m23859c(state.getDatePicker().getDatePickerField());
        PartialStayState partialStay = state.getPartialStay();
        EGDSDateRangePickerFragment eGDSDateRangePickerFragmentM23859c2 = C5046a.m23859c(partialStay.getDatePickerField());
        EgdsSearchFormTravelersField travelerSelectorField = state.getTravelerSelector().getTravelerSelectorField();
        ak2 ak2VarM130954e = C41554d.m130954e(state.getPackageTypesSection().m142212d());
        ak2 ak2VarM113219a = ak2VarM130954e == null ? C37811a.m113219a() : ak2VarM130954e;
        SuggestionV4 originSuggestion = state.getLocation().getOriginSuggestion();
        SuggestionV4 destinationSuggestion = state.getLocation().getDestinationSuggestion();
        Date date3 = (eGDSDateRangePickerFragmentM23859c == null || (selectedStartDate2 = eGDSDateRangePickerFragmentM23859c.getSelectedStartDate()) == null) ? null : selectedStartDate2.getDate();
        Date date4 = (eGDSDateRangePickerFragmentM23859c == null || (selectedEndDate2 = eGDSDateRangePickerFragmentM23859c.getSelectedEndDate()) == null) ? null : selectedEndDate2.getDate();
        boolean z14 = C85879h.m269640L(travelerSelectorField) != null;
        Map<Integer, Integer> mapM269635G = C85879h.m269635G(travelerSelectorField);
        Map<Integer, List<Integer>> mapM269636H = C85879h.m269636H(travelerSelectorField);
        Map<Integer, List<Integer>> mapM269637I = C85879h.m269637I(travelerSelectorField);
        Map<Integer, List<Integer>> mapM269638J = C85879h.m269638J(travelerSelectorField);
        t11 t11VarM206378a = state.getCabinClass().getShowCabinClass() ? C65770d.m206378a(state.getCabinClass().getSelectedCabinClass().getIdentifier()) : null;
        Date date5 = (!C41554d.m130952c(ak2VarM130954e) || !Intrinsics.m123810e(partialStay.getIsPartialStayChecked(), Boolean.TRUE) || eGDSDateRangePickerFragmentM23859c2 == null || (selectedStartDate = eGDSDateRangePickerFragmentM23859c2.getSelectedStartDate()) == null) ? null : selectedStartDate.getDate();
        if (!C41554d.m130952c(ak2VarM130954e) || !Intrinsics.m123810e(partialStay.getIsPartialStayChecked(), Boolean.TRUE) || eGDSDateRangePickerFragmentM23859c2 == null || (selectedEndDate = eGDSDateRangePickerFragmentM23859c2.getSelectedEndDate()) == null) {
            date = date3;
            date2 = null;
        } else {
            date2 = selectedEndDate.getDate();
            date = date3;
        }
        return new PackagesSearchParams(ak2VarM113219a, originSuggestion, destinationSuggestion, date, date4, z14, mapM269635G, mapM269636H, mapM269637I, mapM269638J, t11VarM206378a, date5, date2);
    }

    @NotNull
    /* renamed from: r3 */
    public final InterfaceC53426d3<PackagesSearchFormUIState> m142311r3() {
        return this.state;
    }

    /* renamed from: s3 */
    public final void m142312s3(@NotNull InterfaceC45079l action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (action instanceof InterfaceC45079l.l) {
            m142286G3(((InterfaceC45079l.l) action).getFormFragment());
            return;
        }
        if (action instanceof InterfaceC45079l.p) {
            m142290K3(((InterfaceC45079l.p) action).getSelectedIndex());
            return;
        }
        if (action instanceof InterfaceC45079l.c) {
            m142313x3(((InterfaceC45079l.c) action).getSelectedOption());
            return;
        }
        if (Intrinsics.m123810e(action, InterfaceC45079l.n.f181091a)) {
            m142288I3();
            return;
        }
        if (Intrinsics.m123810e(action, InterfaceC45079l.i.f181084a)) {
            m142270D3();
            return;
        }
        if (Intrinsics.m123810e(action, InterfaceC45079l.v.f181099a)) {
            m142295Q3();
            return;
        }
        if (Intrinsics.m123810e(action, InterfaceC45079l.e.f181079a)) {
            m142285z3();
            return;
        }
        if (Intrinsics.m123810e(action, InterfaceC45079l.f.f181080a)) {
            m142267A3();
            return;
        }
        if (action instanceof InterfaceC45079l.g) {
            m142268B3(((InterfaceC45079l.g) action).getDatePicker());
            return;
        }
        if (Intrinsics.m123810e(action, InterfaceC45079l.w.f181100a)) {
            m142274R3();
            return;
        }
        if (Intrinsics.m123810e(action, InterfaceC45079l.x.f181101a)) {
            m142275S3();
            return;
        }
        if (action instanceof InterfaceC45079l.b) {
            m142283w3(((InterfaceC45079l.b) action).getSelector());
            return;
        }
        if (action instanceof InterfaceC45079l.a) {
            m142282v3(((InterfaceC45079l.a) action).getSelector());
            return;
        }
        if (action instanceof InterfaceC45079l.k) {
            InterfaceC45079l.k kVar = (InterfaceC45079l.k) action;
            m142272F3(kVar.getSelector(), kVar.getExitAnimationInProgress());
            return;
        }
        if (action instanceof InterfaceC45079l.d) {
            InterfaceC45079l.d dVar = (InterfaceC45079l.d) action;
            m142284y3(dVar.getSelector(), dVar.getExitAnimationInProgress());
            return;
        }
        if (action instanceof InterfaceC45079l.m) {
            InterfaceC45079l.m mVar = (InterfaceC45079l.m) action;
            m142287H3(mVar.getOrigin(), mVar.getIsSmallScreen());
            return;
        }
        if (action instanceof InterfaceC45079l.h) {
            InterfaceC45079l.h hVar = (InterfaceC45079l.h) action;
            m142269C3(hVar.getDestination(), hVar.getIsSmallScreen());
            return;
        }
        if (Intrinsics.m123810e(action, InterfaceC45079l.o.f181092a)) {
            m142289J3();
            return;
        }
        if (Intrinsics.m123810e(action, InterfaceC45079l.j.f181085a)) {
            m142271E3();
            return;
        }
        if (Intrinsics.m123810e(action, InterfaceC45079l.u.f181098a)) {
            m142273P3();
            return;
        }
        if (action instanceof InterfaceC45079l.q) {
            m142291L3(((InterfaceC45079l.q) action).getIsChecked());
            return;
        }
        if (Intrinsics.m123810e(action, InterfaceC45079l.r.f181095a)) {
            m142292M3();
        } else if (Intrinsics.m123810e(action, InterfaceC45079l.s.f181096a)) {
            m142293N3();
        } else {
            if (!(action instanceof InterfaceC45079l.t)) {
                throw new NoWhenBranchMatchedException();
            }
            m142294O3(((InterfaceC45079l.t) action).getDatePicker());
        }
    }

    /* renamed from: x3 */
    public final void m142313x3(Option selectedOption) {
        this.tracker.m130940a(selectedOption.getIdentifier(), this._state.getValue().getCabinClass().getCabinClassField());
        InterfaceC53449i1<PackagesSearchFormUIState> interfaceC53449i1 = this._state;
        interfaceC53449i1.setValue(PackagesSearchFormUIState.m142249b(interfaceC53449i1.getValue(), false, null, null, false, null, CabinClassState.m142177b(this._state.getValue().getCabinClass(), false, selectedOption, null, 5, null), false, null, null, null, null, false, null, null, false, null, null, 131039, null));
    }

    public C45083p(ProductShoppingCriteriaInput productShoppingCriteriaInput, @NotNull InterfaceC74590v tracking, @NotNull AbstractC74583o experimentProvider, @NotNull C41552b mapper, @NotNull C41551a cacheManger, @NotNull C41555e validator, @NotNull C41553c tracker, @NotNull PackagesSearchFormParams initialParams) {
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(experimentProvider, "experimentProvider");
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        Intrinsics.checkNotNullParameter(cacheManger, "cacheManger");
        Intrinsics.checkNotNullParameter(validator, "validator");
        Intrinsics.checkNotNullParameter(tracker, "tracker");
        Intrinsics.checkNotNullParameter(initialParams, "initialParams");
        this.packageShoppingCriteria = productShoppingCriteriaInput;
        this.experimentProvider = experimentProvider;
        this.mapper = mapper;
        this.cacheManger = cacheManger;
        this.validator = validator;
        this.tracker = tracker;
        InterfaceC53449i1<PackagesSearchFormUIState> interfaceC53449i1M167685f = C53513x2.m167685f(new PackagesSearchFormUIState(false, null, null, false, null, null, false, null, null, null, null, false, null, null, false, null, null, 131071, null), null, 2, null);
        this._state = interfaceC53449i1M167685f;
        this.publicAction = new Function1() { // from class: lq2.o
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C45083p.m142276T3((InterfaceC45078k) obj);
            }
        };
        this.state = interfaceC53449i1M167685f;
        interfaceC53449i1M167685f.setValue(PackagesSearchFormUIState.m142249b(interfaceC53449i1M167685f.getValue(), false, null, initialParams.getTitle(), initialParams.getFullScreenMode(), null, null, false, null, null, null, null, false, null, null, initialParams.getUseSearchLocationBFF(), initialParams.getPageLocation(), initialParams.getPaddings(), 16371, null));
    }
}
