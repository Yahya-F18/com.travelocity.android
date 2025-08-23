package mo2;

import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import ap2.C5046a;
import ap2.C5053h;
import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.cars.utils.Navigation;
import com.p063eg.shareduicomponents.searchtools.forms.activity.state.ActivityFocusTriggerRequester;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.RegionNames;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.SuggestionV4;
import du3.C23268a;
import j10.EGDSDateRangePickerFragment;
import j10.EGDSOpenDatePickerActionFragment;
import java.time.LocalDate;
import java.util.List;
import ke.Date;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import l10.EGDSErrorSummaryFragment;
import lo2.C44482a;
import lo2.C44483b;
import lo2.C44484c;
import md0.ActivitiySearchCriteriaInput;
import mo2.InterfaceC52671d;
import mo2.InterfaceC52672e;
import n10.EgdsSearchFormLocationField;
import no2.EnumC55768h0;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import s00.ActivitySearchFormFragment;
import tz2.AbstractC74583o;
import tz2.InterfaceC74590v;
import w12.EnumC78671a;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: ActivitySearchFormViewModel.kt */
@Metadata(m122959d1 = {"\u0000®\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u0001BI\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u0019\u001a\u00020\u00142\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00140\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u000e¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u001e2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\u00142\b\u0010\u001b\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b!\u0010\u001dJ\u000f\u0010\"\u001a\u00020\u001eH\u0002¢\u0006\u0004\b\"\u0010#J\u0017\u0010&\u001a\u00020\u00142\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u0014H\u0002¢\u0006\u0004\b(\u0010)J#\u0010-\u001a\u00020\u00142\b\u0010+\u001a\u0004\u0018\u00010*2\b\b\u0002\u0010,\u001a\u00020\u001eH\u0002¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\u0014H\u0002¢\u0006\u0004\b/\u0010)J\u000f\u00100\u001a\u00020\u0014H\u0002¢\u0006\u0004\b0\u0010)J\u0019\u00103\u001a\u00020\u00142\b\u00102\u001a\u0004\u0018\u000101H\u0002¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\u0014H\u0002¢\u0006\u0004\b5\u0010)J\u000f\u00106\u001a\u00020\u0014H\u0002¢\u0006\u0004\b6\u0010)J\u0019\u00108\u001a\u00020\u00142\b\u00107\u001a\u0004\u0018\u00010*H\u0002¢\u0006\u0004\b8\u00109J\u000f\u0010:\u001a\u00020\u001eH\u0002¢\u0006\u0004\b:\u0010#J\u000f\u0010;\u001a\u00020\u0014H\u0002¢\u0006\u0004\b;\u0010)J\u000f\u0010<\u001a\u00020\u0014H\u0002¢\u0006\u0004\b<\u0010)J%\u0010B\u001a\u00020@2\f\u0010?\u001a\b\u0012\u0004\u0012\u00020>0=2\u0006\u0010A\u001a\u00020@H\u0002¢\u0006\u0004\bB\u0010CJ%\u0010F\u001a\u00020D2\f\u0010?\u001a\b\u0012\u0004\u0012\u00020>0=2\u0006\u0010E\u001a\u00020DH\u0002¢\u0006\u0004\bF\u0010GJ\u0017\u0010J\u001a\u00020\u00142\u0006\u0010I\u001a\u00020HH\u0002¢\u0006\u0004\bJ\u0010KJ\u0017\u0010O\u001a\u00020N2\u0006\u0010M\u001a\u00020LH\u0002¢\u0006\u0004\bO\u0010PR\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010RR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010TR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010VR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010XR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010ZR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010\\R\u001a\u0010`\u001a\b\u0012\u0004\u0012\u00020L0]8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b^\u0010_R\u001d\u0010M\u001a\b\u0012\u0004\u0012\u00020L0a8\u0006¢\u0006\f\n\u0004\bb\u0010c\u001a\u0004\bd\u0010eR\"\u0010h\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00140\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010g¨\u0006i"}, m122960d2 = {"Lmo2/j;", "Landroidx/lifecycle/d1;", "Lmd0/v;", "activitySearchCriteria", "Llo2/a;", "mapper", "Llo2/c;", "validator", "Ltz2/v;", "tracking", "Ltz2/o;", "experimentProvider", "Llo2/b;", "tracker", "Lmo2/g;", "initialParams", "<init>", "(Lmd0/v;Llo2/a;Llo2/c;Ltz2/v;Ltz2/o;Llo2/b;Lmo2/g;)V", "Lmo2/e;", "action", "", "x3", "(Lmo2/e;)V", "Lkotlin/Function1;", "Lmo2/d;", "S3", "(Lkotlin/jvm/functions/Function1;)V", Navigation.CAR_SEARCH_PARAMS, "R3", "(Lmo2/g;)V", "", "M3", "(Lmd0/v;)Z", "K3", "y3", "()Z", "Ls00/a;", "formFragment", "H3", "(Ls00/a;)V", "E3", "()V", "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;", "destinationSuggestion", "isSmallScreen", "D3", "(Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;Z)V", "F3", "A3", "Lj10/q$b;", "datePicker", "C3", "(Lj10/q$b;)V", "B3", "I3", "suggestion", "G3", "(Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;)V", "z3", "Q3", "N3", "", "Lmo2/b;", "errors", "Lmo2/n;", "previousLocationState", "P3", "(Ljava/util/List;Lmo2/n;)Lmo2/n;", "Lmo2/m;", "previousDateSelectorState", "O3", "(Ljava/util/List;Lmo2/m;)Lmo2/m;", "Lno2/h0;", "screenMode", "L3", "(Lno2/h0;)V", "Lmo2/h;", "state", "Lmo2/k;", "w3", "(Lmo2/h;)Lmo2/k;", "d", "Lmd0/v;", "e", "Llo2/a;", PhoneLaunchActivity.TAG, "Llo2/c;", "g", "Ltz2/v;", "h", "Ltz2/o;", "i", "Llo2/b;", "Law3/e0;", "j", "Law3/e0;", "_state", "Law3/s0;", "k", "Law3/s0;", "getState", "()Law3/s0;", "l", "Lkotlin/jvm/functions/Function1;", "publicAction", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: mo2.j */
/* loaded from: classes2.dex */
public final class C52677j extends AbstractC4086d1 {

    /* renamed from: d, reason: from kotlin metadata */
    public ActivitiySearchCriteriaInput activitySearchCriteria;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final C44482a mapper;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final C44484c validator;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC74590v tracking;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final AbstractC74583o experimentProvider;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final C44483b tracker;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<ActivitySearchFormUIState> _state;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<ActivitySearchFormUIState> state;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public Function1<? super InterfaceC52671d, Unit> publicAction;

    /* compiled from: ActivitySearchFormViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.searchtools.forms.activity.state.ActivitySearchFormViewModel$onDatePickerDone$1", m123675f = "ActivitySearchFormViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: mo2.j$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f210854d;

        /* renamed from: f */
        public final /* synthetic */ EGDSOpenDatePickerActionFragment.DatePicker f210856f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(EGDSOpenDatePickerActionFragment.DatePicker datePicker, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f210856f = datePicker;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C52677j.this.new a(this.f210856f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object value;
            ActivitySearchFormUIState activitySearchFormUIState;
            C23268a.m68194g();
            if (this.f210854d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC5597e0 interfaceC5597e0 = C52677j.this._state;
            C52677j c52677j = C52677j.this;
            EGDSOpenDatePickerActionFragment.DatePicker datePicker = this.f210856f;
            do {
                value = interfaceC5597e0.getValue();
                activitySearchFormUIState = (ActivitySearchFormUIState) value;
            } while (!interfaceC5597e0.compareAndSet(value, activitySearchFormUIState.m165465a((16349 & 1) != 0 ? activitySearchFormUIState.shouldLoadForm : false, (16349 & 2) != 0 ? activitySearchFormUIState.screenMode : c52677j.m165489y3() ? activitySearchFormUIState.getScreenMode() : EnumC55768h0.f221048d, (16349 & 4) != 0 ? activitySearchFormUIState.title : null, (16349 & 8) != 0 ? activitySearchFormUIState.fullScreenMode : false, (16349 & 16) != 0 ? activitySearchFormUIState.location : null, (16349 & 32) != 0 ? activitySearchFormUIState.dateSelector : DateSelectorState.m165515b(((ActivitySearchFormUIState) c52677j._state.getValue()).getDateSelector(), C5046a.m23849E(((ActivitySearchFormUIState) c52677j._state.getValue()).getDateSelector().getDatePickerField(), datePicker), false, null, 6, null), (16349 & 64) != 0 ? activitySearchFormUIState.searchButton : null, (16349 & 128) != 0 ? activitySearchFormUIState.focusTriggerRequester : null, (16349 & 256) != 0 ? activitySearchFormUIState.showError : false, (16349 & 512) != 0 ? activitySearchFormUIState.errorMessage : null, (16349 & 1024) != 0 ? activitySearchFormUIState.errorSummary : null, (16349 & 2048) != 0 ? activitySearchFormUIState.useSearchLocationBFF : false, (16349 & 4096) != 0 ? activitySearchFormUIState.pageLocation : null, (16349 & Segment.SIZE) != 0 ? activitySearchFormUIState.paddings : null)));
            C52677j.this.m165505Q3();
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ActivitySearchFormViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.searchtools.forms.activity.state.ActivitySearchFormViewModel$onDestinationLocationChanged$1", m123675f = "ActivitySearchFormViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: mo2.j$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f210857d;

        /* renamed from: f */
        public final /* synthetic */ boolean f210859f;

        /* renamed from: g */
        public final /* synthetic */ SuggestionV4 f210860g;

        /* renamed from: h */
        public final /* synthetic */ String f210861h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(boolean z14, SuggestionV4 suggestionV4, String str, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f210859f = z14;
            this.f210860g = suggestionV4;
            this.f210861h = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C52677j.this.new b(this.f210859f, this.f210860g, this.f210861h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String str;
            C23268a.m68194g();
            if (this.f210857d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC5597e0 interfaceC5597e0 = C52677j.this._state;
            C52677j c52677j = C52677j.this;
            boolean z14 = this.f210859f;
            SuggestionV4 suggestionV4 = this.f210860g;
            String str2 = this.f210861h;
            while (true) {
                Object value = interfaceC5597e0.getValue();
                ActivitySearchFormUIState activitySearchFormUIState = (ActivitySearchFormUIState) value;
                EnumC55768h0 screenMode = (c52677j.m165489y3() && z14) ? activitySearchFormUIState.getScreenMode() : EnumC55768h0.f221048d;
                LocationState location = ((ActivitySearchFormUIState) c52677j._state.getValue()).getLocation();
                EgdsSearchFormLocationField locationField = ((ActivitySearchFormUIState) c52677j._state.getValue()).getLocation().getLocationField();
                EgdsSearchFormLocationField egdsSearchFormLocationFieldM167774b = null;
                if (locationField != null) {
                    String str3 = str2;
                    egdsSearchFormLocationFieldM167774b = EgdsSearchFormLocationField.m167774b(locationField, null, null, null, null, null, null, null, null, null, null, null, null, null, suggestionV4 != null ? suggestionV4.getGaiaId() : null, str3, null, null, null, null, null, 1023999, null);
                    str = str3;
                } else {
                    str = str2;
                }
                if (interfaceC5597e0.compareAndSet(value, activitySearchFormUIState.m165465a((16349 & 1) != 0 ? activitySearchFormUIState.shouldLoadForm : false, (16349 & 2) != 0 ? activitySearchFormUIState.screenMode : screenMode, (16349 & 4) != 0 ? activitySearchFormUIState.title : null, (16349 & 8) != 0 ? activitySearchFormUIState.fullScreenMode : false, (16349 & 16) != 0 ? activitySearchFormUIState.location : LocationState.m165520b(location, egdsSearchFormLocationFieldM167774b, false, null, suggestionV4, null, null, 54, null), (16349 & 32) != 0 ? activitySearchFormUIState.dateSelector : null, (16349 & 64) != 0 ? activitySearchFormUIState.searchButton : null, (16349 & 128) != 0 ? activitySearchFormUIState.focusTriggerRequester : null, (16349 & 256) != 0 ? activitySearchFormUIState.showError : false, (16349 & 512) != 0 ? activitySearchFormUIState.errorMessage : null, (16349 & 1024) != 0 ? activitySearchFormUIState.errorSummary : null, (16349 & 2048) != 0 ? activitySearchFormUIState.useSearchLocationBFF : false, (16349 & 4096) != 0 ? activitySearchFormUIState.pageLocation : null, (16349 & Segment.SIZE) != 0 ? activitySearchFormUIState.paddings : null))) {
                    C52677j.this.m165505Q3();
                    return Unit.f159932a;
                }
                str2 = str;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ActivitySearchFormViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.searchtools.forms.activity.state.ActivitySearchFormViewModel$onDeviceLocationChanged$1", m123675f = "ActivitySearchFormViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: mo2.j$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f210862d;

        /* renamed from: f */
        public final /* synthetic */ SuggestionV4 f210864f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(SuggestionV4 suggestionV4, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f210864f = suggestionV4;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C52677j.this.new c(this.f210864f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object value;
            ActivitySearchFormUIState activitySearchFormUIState;
            C23268a.m68194g();
            if (this.f210862d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC5597e0 interfaceC5597e0 = C52677j.this._state;
            C52677j c52677j = C52677j.this;
            SuggestionV4 suggestionV4 = this.f210864f;
            do {
                value = interfaceC5597e0.getValue();
                activitySearchFormUIState = (ActivitySearchFormUIState) value;
            } while (!interfaceC5597e0.compareAndSet(value, activitySearchFormUIState.m165465a((16349 & 1) != 0 ? activitySearchFormUIState.shouldLoadForm : false, (16349 & 2) != 0 ? activitySearchFormUIState.screenMode : null, (16349 & 4) != 0 ? activitySearchFormUIState.title : null, (16349 & 8) != 0 ? activitySearchFormUIState.fullScreenMode : false, (16349 & 16) != 0 ? activitySearchFormUIState.location : LocationState.m165520b(((ActivitySearchFormUIState) c52677j._state.getValue()).getLocation(), null, false, null, null, null, suggestionV4, 31, null), (16349 & 32) != 0 ? activitySearchFormUIState.dateSelector : null, (16349 & 64) != 0 ? activitySearchFormUIState.searchButton : null, (16349 & 128) != 0 ? activitySearchFormUIState.focusTriggerRequester : null, (16349 & 256) != 0 ? activitySearchFormUIState.showError : false, (16349 & 512) != 0 ? activitySearchFormUIState.errorMessage : null, (16349 & 1024) != 0 ? activitySearchFormUIState.errorSummary : null, (16349 & 2048) != 0 ? activitySearchFormUIState.useSearchLocationBFF : false, (16349 & 4096) != 0 ? activitySearchFormUIState.pageLocation : null, (16349 & Segment.SIZE) != 0 ? activitySearchFormUIState.paddings : null)));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ActivitySearchFormViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.searchtools.forms.activity.state.ActivitySearchFormViewModel$onLoaded$1", m123675f = "ActivitySearchFormViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: mo2.j$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f210865d;

        /* renamed from: f */
        public final /* synthetic */ ActivitySearchFormFragment f210867f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(ActivitySearchFormFragment activitySearchFormFragment, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f210867f = activitySearchFormFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C52677j.this.new d(this.f210867f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object value;
            ActivitySearchFormUIState activitySearchFormUIState;
            LocationState locationStateM139982d;
            DateSelectorState dateSelectorStateM139979a;
            ActivitySearchFormFragment.Search search;
            C23268a.m68194g();
            if (this.f210865d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC5597e0 interfaceC5597e0 = C52677j.this._state;
            C52677j c52677j = C52677j.this;
            ActivitySearchFormFragment activitySearchFormFragment = this.f210867f;
            do {
                value = interfaceC5597e0.getValue();
                activitySearchFormUIState = (ActivitySearchFormUIState) value;
                locationStateM139982d = c52677j.mapper.m139982d(activitySearchFormFragment);
                dateSelectorStateM139979a = c52677j.mapper.m139979a(activitySearchFormFragment);
                search = activitySearchFormFragment.getSearch();
            } while (!interfaceC5597e0.compareAndSet(value, activitySearchFormUIState.m165465a((16349 & 1) != 0 ? activitySearchFormUIState.shouldLoadForm : false, (16349 & 2) != 0 ? activitySearchFormUIState.screenMode : EnumC55768h0.f221048d, (16349 & 4) != 0 ? activitySearchFormUIState.title : null, (16349 & 8) != 0 ? activitySearchFormUIState.fullScreenMode : false, (16349 & 16) != 0 ? activitySearchFormUIState.location : locationStateM139982d, (16349 & 32) != 0 ? activitySearchFormUIState.dateSelector : dateSelectorStateM139979a, (16349 & 64) != 0 ? activitySearchFormUIState.searchButton : search != null ? search.getEGDSSearchFormButtonFragment() : null, (16349 & 128) != 0 ? activitySearchFormUIState.focusTriggerRequester : null, (16349 & 256) != 0 ? activitySearchFormUIState.showError : false, (16349 & 512) != 0 ? activitySearchFormUIState.errorMessage : null, (16349 & 1024) != 0 ? activitySearchFormUIState.errorSummary : c52677j.mapper.m139981c(activitySearchFormFragment), (16349 & 2048) != 0 ? activitySearchFormUIState.useSearchLocationBFF : false, (16349 & 4096) != 0 ? activitySearchFormUIState.pageLocation : null, (16349 & Segment.SIZE) != 0 ? activitySearchFormUIState.paddings : null)));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ActivitySearchFormViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.searchtools.forms.activity.state.ActivitySearchFormViewModel$showScreen$1", m123675f = "ActivitySearchFormViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: mo2.j$e */
    public static final class e extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f210868d;

        /* renamed from: f */
        public final /* synthetic */ EnumC55768h0 f210870f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(EnumC55768h0 enumC55768h0, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f210870f = enumC55768h0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C52677j.this.new e(this.f210870f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object value;
            ActivitySearchFormUIState activitySearchFormUIState;
            C23268a.m68194g();
            if (this.f210868d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC5597e0 interfaceC5597e0 = C52677j.this._state;
            EnumC55768h0 enumC55768h0 = this.f210870f;
            do {
                value = interfaceC5597e0.getValue();
                activitySearchFormUIState = (ActivitySearchFormUIState) value;
            } while (!interfaceC5597e0.compareAndSet(value, activitySearchFormUIState.m165465a((16349 & 1) != 0 ? activitySearchFormUIState.shouldLoadForm : false, (16349 & 2) != 0 ? activitySearchFormUIState.screenMode : enumC55768h0, (16349 & 4) != 0 ? activitySearchFormUIState.title : null, (16349 & 8) != 0 ? activitySearchFormUIState.fullScreenMode : false, (16349 & 16) != 0 ? activitySearchFormUIState.location : null, (16349 & 32) != 0 ? activitySearchFormUIState.dateSelector : null, (16349 & 64) != 0 ? activitySearchFormUIState.searchButton : null, (16349 & 128) != 0 ? activitySearchFormUIState.focusTriggerRequester : null, (16349 & 256) != 0 ? activitySearchFormUIState.showError : false, (16349 & 512) != 0 ? activitySearchFormUIState.errorMessage : null, (16349 & 1024) != 0 ? activitySearchFormUIState.errorSummary : null, (16349 & 2048) != 0 ? activitySearchFormUIState.useSearchLocationBFF : false, (16349 & 4096) != 0 ? activitySearchFormUIState.pageLocation : null, (16349 & Segment.SIZE) != 0 ? activitySearchFormUIState.paddings : null)));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((e) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ActivitySearchFormViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.searchtools.forms.activity.state.ActivitySearchFormViewModel$updateErrorState$1", m123675f = "ActivitySearchFormViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: mo2.j$f */
    public static final class f extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f210871d;

        public f(Continuation<? super f> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C52677j.this.new f(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object value;
            ActivitySearchFormUIState activitySearchFormUIState;
            C23268a.m68194g();
            if (this.f210871d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC5597e0 interfaceC5597e0 = C52677j.this._state;
            C52677j c52677j = C52677j.this;
            do {
                value = interfaceC5597e0.getValue();
                activitySearchFormUIState = (ActivitySearchFormUIState) value;
            } while (!interfaceC5597e0.compareAndSet(value, activitySearchFormUIState.m165465a((16349 & 1) != 0 ? activitySearchFormUIState.shouldLoadForm : false, (16349 & 2) != 0 ? activitySearchFormUIState.screenMode : null, (16349 & 4) != 0 ? activitySearchFormUIState.title : null, (16349 & 8) != 0 ? activitySearchFormUIState.fullScreenMode : false, (16349 & 16) != 0 ? activitySearchFormUIState.location : LocationState.m165520b(((ActivitySearchFormUIState) c52677j._state.getValue()).getLocation(), null, false, null, null, null, null, 61, null), (16349 & 32) != 0 ? activitySearchFormUIState.dateSelector : DateSelectorState.m165515b(((ActivitySearchFormUIState) c52677j._state.getValue()).getDateSelector(), null, false, null, 5, null), (16349 & 64) != 0 ? activitySearchFormUIState.searchButton : null, (16349 & 128) != 0 ? activitySearchFormUIState.focusTriggerRequester : new ActivityFocusTriggerRequester(false, 0L, 2, null), (16349 & 256) != 0 ? activitySearchFormUIState.showError : false, (16349 & 512) != 0 ? activitySearchFormUIState.errorMessage : "", (16349 & 1024) != 0 ? activitySearchFormUIState.errorSummary : null, (16349 & 2048) != 0 ? activitySearchFormUIState.useSearchLocationBFF : false, (16349 & 4096) != 0 ? activitySearchFormUIState.pageLocation : null, (16349 & Segment.SIZE) != 0 ? activitySearchFormUIState.paddings : null)));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((f) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ActivitySearchFormViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.searchtools.forms.activity.state.ActivitySearchFormViewModel$updateErrorState$2", m123675f = "ActivitySearchFormViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: mo2.j$g */
    public static final class g extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f210873d;

        /* renamed from: f */
        public final /* synthetic */ List<EnumC52669b> f210875f;

        /* renamed from: g */
        public final /* synthetic */ EGDSErrorSummaryFragment f210876g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public g(List<? extends EnumC52669b> list, EGDSErrorSummaryFragment eGDSErrorSummaryFragment, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f210875f = list;
            this.f210876g = eGDSErrorSummaryFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C52677j.this.new g(this.f210875f, this.f210876g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object value;
            ActivitySearchFormUIState activitySearchFormUIState;
            C23268a.m68194g();
            if (this.f210873d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC5597e0 interfaceC5597e0 = C52677j.this._state;
            C52677j c52677j = C52677j.this;
            List<EnumC52669b> list = this.f210875f;
            EGDSErrorSummaryFragment eGDSErrorSummaryFragment = this.f210876g;
            do {
                value = interfaceC5597e0.getValue();
                activitySearchFormUIState = (ActivitySearchFormUIState) value;
            } while (!interfaceC5597e0.compareAndSet(value, activitySearchFormUIState.m165465a((16349 & 1) != 0 ? activitySearchFormUIState.shouldLoadForm : false, (16349 & 2) != 0 ? activitySearchFormUIState.screenMode : null, (16349 & 4) != 0 ? activitySearchFormUIState.title : null, (16349 & 8) != 0 ? activitySearchFormUIState.fullScreenMode : false, (16349 & 16) != 0 ? activitySearchFormUIState.location : c52677j.m165504P3(list, ((ActivitySearchFormUIState) c52677j._state.getValue()).getLocation()), (16349 & 32) != 0 ? activitySearchFormUIState.dateSelector : c52677j.m165503O3(list, ((ActivitySearchFormUIState) c52677j._state.getValue()).getDateSelector()), (16349 & 64) != 0 ? activitySearchFormUIState.searchButton : null, (16349 & 128) != 0 ? activitySearchFormUIState.focusTriggerRequester : new ActivityFocusTriggerRequester(true, 0L, 2, null), (16349 & 256) != 0 ? activitySearchFormUIState.showError : true, (16349 & 512) != 0 ? activitySearchFormUIState.errorMessage : c52677j.validator.m139987b(list, eGDSErrorSummaryFragment), (16349 & 1024) != 0 ? activitySearchFormUIState.errorSummary : null, (16349 & 2048) != 0 ? activitySearchFormUIState.useSearchLocationBFF : false, (16349 & 4096) != 0 ? activitySearchFormUIState.pageLocation : null, (16349 & Segment.SIZE) != 0 ? activitySearchFormUIState.paddings : null)));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((g) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ActivitySearchFormViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.searchtools.forms.activity.state.ActivitySearchFormViewModel$updateParams$1", m123675f = "ActivitySearchFormViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: mo2.j$h */
    public static final class h extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f210877d;

        /* renamed from: f */
        public final /* synthetic */ ActivitySearchFormParams f210879f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(ActivitySearchFormParams activitySearchFormParams, Continuation<? super h> continuation) {
            super(2, continuation);
            this.f210879f = activitySearchFormParams;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C52677j.this.new h(this.f210879f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object value;
            ActivitySearchFormUIState activitySearchFormUIState;
            C23268a.m68194g();
            if (this.f210877d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC5597e0 interfaceC5597e0 = C52677j.this._state;
            ActivitySearchFormParams activitySearchFormParams = this.f210879f;
            do {
                value = interfaceC5597e0.getValue();
                activitySearchFormUIState = (ActivitySearchFormUIState) value;
            } while (!interfaceC5597e0.compareAndSet(value, activitySearchFormUIState.m165465a((16349 & 1) != 0 ? activitySearchFormUIState.shouldLoadForm : false, (16349 & 2) != 0 ? activitySearchFormUIState.screenMode : null, (16349 & 4) != 0 ? activitySearchFormUIState.title : activitySearchFormParams.getTitle(), (16349 & 8) != 0 ? activitySearchFormUIState.fullScreenMode : activitySearchFormParams.getFullScreenMode(), (16349 & 16) != 0 ? activitySearchFormUIState.location : null, (16349 & 32) != 0 ? activitySearchFormUIState.dateSelector : null, (16349 & 64) != 0 ? activitySearchFormUIState.searchButton : null, (16349 & 128) != 0 ? activitySearchFormUIState.focusTriggerRequester : null, (16349 & 256) != 0 ? activitySearchFormUIState.showError : false, (16349 & 512) != 0 ? activitySearchFormUIState.errorMessage : null, (16349 & 1024) != 0 ? activitySearchFormUIState.errorSummary : null, (16349 & 2048) != 0 ? activitySearchFormUIState.useSearchLocationBFF : false, (16349 & 4096) != 0 ? activitySearchFormUIState.pageLocation : activitySearchFormParams.getPageLocation(), (16349 & Segment.SIZE) != 0 ? activitySearchFormUIState.paddings : activitySearchFormParams.getPaddings())));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((h) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public /* synthetic */ C52677j(ActivitiySearchCriteriaInput activitiySearchCriteriaInput, C44482a c44482a, C44484c c44484c, InterfaceC74590v interfaceC74590v, AbstractC74583o abstractC74583o, C44483b c44483b, ActivitySearchFormParams activitySearchFormParams, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        InterfaceC74590v interfaceC74590v2;
        C44483b c44483b2;
        C44482a c44482a2 = (i14 & 2) != 0 ? new C44482a() : c44482a;
        C44484c c44484c2 = (i14 & 4) != 0 ? new C44484c(null, 1, null) : c44484c;
        if ((i14 & 32) != 0) {
            interfaceC74590v2 = interfaceC74590v;
            c44483b2 = new C44483b(interfaceC74590v2);
        } else {
            interfaceC74590v2 = interfaceC74590v;
            c44483b2 = c44483b;
        }
        this(activitiySearchCriteriaInput, c44482a2, c44484c2, interfaceC74590v2, abstractC74583o, c44483b2, (i14 & 64) != 0 ? new ActivitySearchFormParams(null, false, null, null, 15, null) : activitySearchFormParams);
    }

    /* renamed from: I3 */
    private final void m165479I3() {
        this.tracker.m139984a(this.state.getValue().getSearchButton());
        if (m165490z3()) {
            this.publicAction.invoke(new InterfaceC52671d.OnNewSearchParams(m165508w3(this.state.getValue())));
        }
        m165502N3();
    }

    /* renamed from: J3 */
    public static final Unit m165480J3(InterfaceC52671d it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: y3 */
    public final boolean m165489y3() {
        return this.experimentProvider.resolveExperimentAndLog(EnumC78671a.f322525i.getId()).isVariant1();
    }

    /* renamed from: z3 */
    private final boolean m165490z3() {
        return this.validator.m139989d(this.mapper.m139983e(this._state.getValue())).isEmpty();
    }

    /* renamed from: A3 */
    public final void m165491A3() {
        m165500L3(EnumC55768h0.f221050f);
    }

    /* renamed from: B3 */
    public final void m165492B3() {
        m165500L3(EnumC55768h0.f221048d);
    }

    /* renamed from: C3 */
    public final void m165493C3(EGDSOpenDatePickerActionFragment.DatePicker datePicker) {
        if (datePicker == null) {
            m165500L3(EnumC55768h0.f221048d);
        } else {
            C84086k.m264625d(C4089e1.m18680a(this), null, null, new a(datePicker, null), 3, null);
        }
    }

    /* renamed from: D3 */
    public final void m165494D3(SuggestionV4 destinationSuggestion, boolean isSmallScreen) {
        String str;
        RegionNames regionNames;
        RegionNames regionNames2;
        String anyDetailedRegionName = null;
        String type = destinationSuggestion != null ? destinationSuggestion.getType() : null;
        SuggestionV4 suggestionV4Copy$default = (type == null || type.length() == 0) ? destinationSuggestion != null ? SuggestionV4.copy$default(destinationSuggestion, null, null, Constants.RAW_TEXT_SEARCH, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 131067, null) : null : destinationSuggestion;
        if (suggestionV4Copy$default == null || (regionNames2 = suggestionV4Copy$default.getRegionNames()) == null || (primaryDisplayName = regionNames2.getPrimaryDisplayName()) == null) {
            if (suggestionV4Copy$default != null && (regionNames = suggestionV4Copy$default.getRegionNames()) != null) {
                anyDetailedRegionName = regionNames.getAnyDetailedRegionName();
            }
            if (anyDetailedRegionName == null) {
                String primaryDisplayName = "";
                str = primaryDisplayName;
            } else {
                str = anyDetailedRegionName;
            }
        } else {
            str = primaryDisplayName;
        }
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new b(isSmallScreen, suggestionV4Copy$default, str, null), 3, null);
    }

    /* renamed from: E3 */
    public final void m165495E3() {
        m165500L3(EnumC55768h0.f221049e);
    }

    /* renamed from: F3 */
    public final void m165496F3() {
        m165500L3(EnumC55768h0.f221048d);
    }

    /* renamed from: G3 */
    public final void m165497G3(SuggestionV4 suggestion) {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new c(suggestion, null), 3, null);
    }

    /* renamed from: H3 */
    public final void m165498H3(ActivitySearchFormFragment formFragment) {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new d(formFragment, null), 3, null);
    }

    /* renamed from: K3 */
    public final void m165499K3(ActivitySearchFormParams params) {
        this._state.setValue(new ActivitySearchFormUIState(false, null, null, false, null, null, null, null, false, null, null, false, null, null, 16383, null));
        if (params != null) {
            m165506R3(params);
        }
    }

    /* renamed from: L3 */
    public final void m165500L3(EnumC55768h0 screenMode) {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new e(screenMode, null), 3, null);
    }

    /* renamed from: M3 */
    public final boolean m165501M3(ActivitiySearchCriteriaInput activitySearchCriteria) {
        if (Intrinsics.m123810e(this.activitySearchCriteria, activitySearchCriteria)) {
            return false;
        }
        this.activitySearchCriteria = activitySearchCriteria;
        return true;
    }

    /* renamed from: N3 */
    public final void m165502N3() {
        List<EnumC52669b> listM139989d = this.validator.m139989d(this.mapper.m139983e(this._state.getValue()));
        if (listM139989d.isEmpty()) {
            C84086k.m264625d(C4089e1.m18680a(this), null, null, new f(null), 3, null);
            return;
        }
        EGDSErrorSummaryFragment errorSummary = this._state.getValue().getErrorSummary();
        if (!this._state.getValue().getShowError()) {
            this.tracker.m139985b(errorSummary);
        }
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new g(listM139989d, errorSummary, null), 3, null);
    }

    /* renamed from: O3 */
    public final DateSelectorState m165503O3(List<? extends EnumC52669b> errors, DateSelectorState previousDateSelectorState) {
        EnumC52669b enumC52669bM165448a = C52670c.m165448a(errors);
        return DateSelectorState.m165515b(previousDateSelectorState, null, enumC52669bM165448a != null, this.validator.m139986a(this.mapper.m139980b(enumC52669bM165448a, this._state.getValue())), 1, null);
    }

    /* renamed from: P3 */
    public final LocationState m165504P3(List<? extends EnumC52669b> errors, LocationState previousLocationState) {
        EnumC52669b enumC52669bM165449b = C52670c.m165449b(errors);
        return LocationState.m165520b(previousLocationState, null, enumC52669bM165449b != null, this.validator.m139986a(this.mapper.m139980b(enumC52669bM165449b, this._state.getValue())), null, null, null, 57, null);
    }

    /* renamed from: Q3 */
    public final void m165505Q3() {
        if (this._state.getValue().getShowError()) {
            m165502N3();
        }
    }

    /* renamed from: R3 */
    public final void m165506R3(@NotNull ActivitySearchFormParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new h(params, null), 3, null);
    }

    /* renamed from: S3 */
    public final void m165507S3(@NotNull Function1<? super InterfaceC52671d, Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.publicAction = action;
    }

    @NotNull
    public final InterfaceC5625s0<ActivitySearchFormUIState> getState() {
        return this.state;
    }

    /* renamed from: w3 */
    public final ActivitySearchParams m165508w3(ActivitySearchFormUIState state) {
        EGDSDateRangePickerFragment.SelectedEndDate selectedEndDate;
        EGDSDateRangePickerFragment.SelectedStartDate selectedStartDate;
        SuggestionV4 suggestion = state.getLocation().getSuggestion();
        EGDSOpenDatePickerActionFragment.DatePicker datePickerM23857a = C5046a.m23857a(state.getDateSelector().getDatePickerField());
        Date date = null;
        EGDSDateRangePickerFragment eGDSDateRangePickerFragment = datePickerM23857a != null ? datePickerM23857a.getEGDSDateRangePickerFragment() : null;
        LocalDate localDateM23928a = C5053h.m23928a((eGDSDateRangePickerFragment == null || (selectedStartDate = eGDSDateRangePickerFragment.getSelectedStartDate()) == null) ? null : selectedStartDate.getDate());
        if (eGDSDateRangePickerFragment != null && (selectedEndDate = eGDSDateRangePickerFragment.getSelectedEndDate()) != null) {
            date = selectedEndDate.getDate();
        }
        return new ActivitySearchParams(suggestion, localDateM23928a, C5053h.m23928a(date));
    }

    /* renamed from: x3 */
    public final void m165509x3(@NotNull InterfaceC52672e action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (action instanceof InterfaceC52672e.h) {
            m165498H3(((InterfaceC52672e.h) action).getFormFragment());
            return;
        }
        if (Intrinsics.m123810e(action, InterfaceC52672e.e.f210817a)) {
            m165495E3();
            return;
        }
        if (action instanceof InterfaceC52672e.d) {
            InterfaceC52672e.d dVar = (InterfaceC52672e.d) action;
            m165494D3(dVar.getSuggestion(), dVar.getIsSmallScreen());
            return;
        }
        if (Intrinsics.m123810e(action, InterfaceC52672e.f.f210818a)) {
            m165496F3();
            return;
        }
        if (Intrinsics.m123810e(action, InterfaceC52672e.a.f210812a)) {
            m165491A3();
            return;
        }
        if (action instanceof InterfaceC52672e.c) {
            m165493C3(((InterfaceC52672e.c) action).getDatePicker());
            return;
        }
        if (Intrinsics.m123810e(action, InterfaceC52672e.b.f210813a)) {
            m165492B3();
        } else if (action instanceof InterfaceC52672e.i) {
            m165479I3();
        } else {
            if (!(action instanceof InterfaceC52672e.g)) {
                throw new NoWhenBranchMatchedException();
            }
            m165497G3(((InterfaceC52672e.g) action).getSuggestion());
        }
    }

    public C52677j(ActivitiySearchCriteriaInput activitiySearchCriteriaInput, @NotNull C44482a mapper, @NotNull C44484c validator, @NotNull InterfaceC74590v tracking, @NotNull AbstractC74583o experimentProvider, @NotNull C44483b tracker, @NotNull ActivitySearchFormParams initialParams) {
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        Intrinsics.checkNotNullParameter(validator, "validator");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(experimentProvider, "experimentProvider");
        Intrinsics.checkNotNullParameter(tracker, "tracker");
        Intrinsics.checkNotNullParameter(initialParams, "initialParams");
        this.activitySearchCriteria = activitiySearchCriteriaInput;
        this.mapper = mapper;
        this.validator = validator;
        this.tracking = tracking;
        this.experimentProvider = experimentProvider;
        this.tracker = tracker;
        InterfaceC5597e0<ActivitySearchFormUIState> interfaceC5597e0M25784a = C5629u0.m25784a(new ActivitySearchFormUIState(false, null, null, false, null, null, null, null, false, null, null, false, null, null, 16383, null));
        this._state = interfaceC5597e0M25784a;
        this.state = C5608k.m25678b(interfaceC5597e0M25784a);
        this.publicAction = new Function1() { // from class: mo2.i
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C52677j.m165480J3((InterfaceC52671d) obj);
            }
        };
        m165506R3(initialParams);
    }
}
