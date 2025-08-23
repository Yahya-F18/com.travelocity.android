package cw1;

import a03.C0083j;
import androidx.view.AbstractC4086d1;
import aw1.C5473a;
import aw1.C5474b;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookingservicing.search.reshop.tracking.TelemetryTags;
import ew1.InterfaceC25851a;
import ew1.InterfaceC25852b;
import hm.EditContactInformationPhoneNumberMutation;
import hm.UpdateChannelsInfoMutation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jm.CommunicationPreferencesChannelSelectionForm;
import jm.UniversalProfileCategoryChannelsResponse;
import jm.UniversalProfileCommPrefSaveAction;
import jm.UniversalProfileCommunicationPreferencesCheckBoxComponent;
import ke.UiBanner;
import kotlin.C53513x2;
import kotlin.C88643b;
import kotlin.C88696s1;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.UniversalProfileAccountTakeOverWidgetRequestInput;
import md0.ds4;
import md0.ey4;
import md0.m30;
import org.jetbrains.annotations.NotNull;
import p689w1.EnumC78664a;
import sb3.Option;
import tm.UniversalProfileAccountTakeOverCsrfWidgetFragment;
import tm.UniversalProfileAccountTakeOverWidget;
import tm.UniversalProfileErrorField;
import tm.UniversalProfileErrorResponse;
import tm.UniversalProfileErrorSummary;
import tm.UniversalProfileNumberInputField;
import tm.UniversalProfileSuccessResponse;
import tm.UniversalProfileValidationRule;
import tz2.AbstractC74587s;
import tz2.C74588t;
import tz2.InterfaceC74589u;
import tz2.InterfaceC74590v;
import uz2.AbstractC76863d;
import uz2.EGError;

/* compiled from: CommunicationPreferencesCategoryFormViewModel.kt */
@Metadata(m122959d1 = {"\u0000Ê\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0089\u0001\u0010&\u001a\u00020\u00102!\u0010\u001f\u001a\u001d\u0012\u0013\u0012\u00110\u001b¢\u0006\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\b(\u001e\u0012\u0004\u0012\u00020\u00100\u001a2U\u0010%\u001aQ\u0012\u0015\u0012\u0013\u0018\u00010\u001b¢\u0006\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\b(\u001e\u0012\u001b\u0012\u0019\u0012\u0004\u0012\u00020!\u0018\u00010\u0016¢\u0006\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\b(\"\u0012\u0013\u0012\u00110#¢\u0006\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\b($\u0012\u0004\u0012\u00020\u00100 H\u0002¢\u0006\u0004\b&\u0010'J\u0089\u0001\u0010)\u001a\u00020\u00102!\u0010\u001f\u001a\u001d\u0012\u0013\u0012\u00110(¢\u0006\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\b(\u001e\u0012\u0004\u0012\u00020\u00100\u001a2U\u0010%\u001aQ\u0012\u0015\u0012\u0013\u0018\u00010(¢\u0006\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\b(\u001e\u0012\u001b\u0012\u0019\u0012\u0004\u0012\u00020!\u0018\u00010\u0016¢\u0006\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\b(\"\u0012\u0013\u0012\u00110#¢\u0006\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\b($\u0012\u0004\u0012\u00020\u00100 H\u0002¢\u0006\u0004\b)\u0010'J\u000f\u0010*\u001a\u00020\u0013H\u0002¢\u0006\u0004\b*\u0010\u0015J\u001f\u0010+\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020(2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b+\u0010,J\u001b\u0010/\u001a\u00020\u00102\f\u0010.\u001a\b\u0012\u0004\u0012\u00020-0\u0016¢\u0006\u0004\b/\u00100J\u0015\u00103\u001a\u00020\u00102\u0006\u00102\u001a\u000201¢\u0006\u0004\b3\u00104J\u0013\u00107\u001a\b\u0012\u0004\u0012\u00020605¢\u0006\u0004\b7\u0010\u0019J\r\u00108\u001a\u00020\u0010¢\u0006\u0004\b8\u00109J\u000f\u0010:\u001a\u00020\u0010H\u0007¢\u0006\u0004\b:\u00109J\r\u0010;\u001a\u00020\u0010¢\u0006\u0004\b;\u00109J\u001d\u0010@\u001a\u00020\u00102\u0006\u0010=\u001a\u00020<2\u0006\u0010?\u001a\u00020>¢\u0006\u0004\b@\u0010AR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bD\u0010ER\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bF\u0010G\u001a\u0004\bH\u0010IR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010MR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\bN\u0010O\u001a\u0004\bP\u0010QR\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\bR\u0010S\u001a\u0004\bT\u0010UR(\u0010^\u001a\b\u0012\u0004\u0012\u00020W0V8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]R(\u0010b\u001a\b\u0012\u0004\u0012\u00020\u000e0V8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b_\u0010Y\u001a\u0004\b`\u0010[\"\u0004\ba\u0010]R(\u0010f\u001a\b\u0012\u0004\u0012\u00020\u000e0V8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bc\u0010Y\u001a\u0004\bd\u0010[\"\u0004\be\u0010]R*\u0010k\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010g0V8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bh\u0010Y\u001a\u0004\bi\u0010[\"\u0004\bj\u0010]R(\u0010o\u001a\b\u0012\u0004\u0012\u00020\u00130V8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bl\u0010Y\u001a\u0004\bm\u0010[\"\u0004\bn\u0010]R(\u0010t\u001a\b\u0012\u0004\u0012\u00020-0\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bp\u0010q\u001a\u0004\br\u0010\u0019\"\u0004\bs\u00100R\"\u00102\u001a\u0002018\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bu\u0010v\u001a\u0004\bw\u0010x\"\u0004\by\u00104R$\u0010\u0081\u0001\u001a\u00020z8\u0006@\u0006X\u0086\u000e¢\u0006\u0013\n\u0004\b{\u0010|\u001a\u0004\b}\u0010~\"\u0005\b\u007f\u0010\u0080\u0001R\u0018\u0010\u0085\u0001\u001a\u00030\u0082\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0083\u0001\u0010\u0084\u0001R'\u0010\u000f\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b\u0086\u0001\u0010\u0087\u0001\u001a\u0006\b\u0088\u0001\u0010\u0089\u0001\"\u0005\b\u008a\u0001\u0010\u0012R*\u0010\u0092\u0001\u001a\u00030\u008b\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u008c\u0001\u0010\u008d\u0001\u001a\u0006\b\u008e\u0001\u0010\u008f\u0001\"\u0006\b\u0090\u0001\u0010\u0091\u0001¨\u0006\u0093\u0001"}, m122960d2 = {"Lcw1/f0;", "Landroidx/lifecycle/d1;", "Lmd0/u40;", "context", "Lew1/b;", "actionHandler", "La03/j;", "sharedUIMutationsViewModel", "Ltz2/u;", "telemetry", "Ltz2/v;", "tracking", "<init>", "(Lmd0/u40;Lew1/b;La03/j;Ltz2/u;Ltz2/v;)V", "", "token", "", "U3", "(Ljava/lang/String;)V", "", "C3", "()Z", "", "Ltm/se;", "y3", "()Ljava/util/List;", "Lkotlin/Function1;", "Lhm/b$b;", "Lkotlin/ParameterName;", "name", "data", "onSuccess", "Lkotlin/Function3;", "Luz2/b;", "errors", "", "throwable", "onError", "S3", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;)V", "Lhm/e$b;", "K3", "D3", "H3", "(Lhm/e$b;Ltz2/v;)V", "Lcw1/a;", "channelDataList", "J3", "(Ljava/util/List;)V", "Ljm/t0;", "universalProfileCategoryChannelsResponse", "V3", "(Ljm/t0;)V", "", "Lmd0/cs4;", "B3", "P3", "()V", "M3", "I3", "Lw1/a;", "state", "Ljm/l$a;", "channelOption", "E3", "(Lw1/a;Ljm/l$a;)V", "d", "Lmd0/u40;", "getContext", "()Lmd0/u40;", "e", "Lew1/b;", "getActionHandler", "()Lew1/b;", PhoneLaunchActivity.TAG, "La03/j;", "getSharedUIMutationsViewModel", "()La03/j;", "g", "Ltz2/u;", "getTelemetry", "()Ltz2/u;", "h", "Ltz2/v;", "getTracking", "()Ltz2/v;", "Ln0/i1;", "Lsb3/t;", "i", "Ln0/i1;", "u3", "()Ln0/i1;", "setCountryCode", "(Ln0/i1;)V", "countryCode", "j", "w3", "setPhoneNumber", "phoneNumber", "k", "x3", "setPhoneNumberErrorState", "phoneNumberErrorState", "Lke/h3;", "l", "v3", "setErrorState", TelemetryTags.FLIGHT_LISTINGS_ERROR_STATE_FIELD, "m", "z3", "setShowLoading", "showLoading", "n", "Ljava/util/List;", "getSelectedChannelDataList", "setSelectedChannelDataList", "selectedChannelDataList", "o", "Ljm/t0;", "A3", "()Ljm/t0;", "G3", "Lmd0/ey4;", "p", "Lmd0/ey4;", "getSubExperienceType", "()Lmd0/ey4;", "F3", "(Lmd0/ey4;)V", "subExperienceType", "Lzv1/s1;", "q", "Lzv1/s1;", "universalProfileValidationEngine", "r", "Ljava/lang/String;", "getToken", "()Ljava/lang/String;", "setToken", "Law1/a;", "s", "Law1/a;", "getCommPrefErrorHandler", "()Law1/a;", "setCommPrefErrorHandler", "(Law1/a;)V", "commPrefErrorHandler", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: cw1.f0 */
/* loaded from: classes18.dex */
public final class C20805f0 extends AbstractC4086d1 {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final ContextInput context;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC25852b actionHandler;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final C0083j sharedUIMutationsViewModel;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC74589u telemetry;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC74590v tracking;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public InterfaceC53449i1<Option> countryCode;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public InterfaceC53449i1<String> phoneNumber;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public InterfaceC53449i1<String> phoneNumberErrorState;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public InterfaceC53449i1<UiBanner> errorState;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public InterfaceC53449i1<Boolean> showLoading;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public List<ChannelData> selectedChannelDataList;

    /* renamed from: o, reason: from kotlin metadata */
    public UniversalProfileCategoryChannelsResponse universalProfileCategoryChannelsResponse;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public ey4 subExperienceType;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final C88696s1 universalProfileValidationEngine;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public String token;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public C5473a commPrefErrorHandler;

    public C20805f0(@NotNull ContextInput context, @NotNull InterfaceC25852b actionHandler, @NotNull C0083j sharedUIMutationsViewModel, @NotNull InterfaceC74589u telemetry, @NotNull InterfaceC74590v tracking) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        Intrinsics.checkNotNullParameter(sharedUIMutationsViewModel, "sharedUIMutationsViewModel");
        Intrinsics.checkNotNullParameter(telemetry, "telemetry");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        this.context = context;
        this.actionHandler = actionHandler;
        this.sharedUIMutationsViewModel = sharedUIMutationsViewModel;
        this.telemetry = telemetry;
        this.tracking = tracking;
        this.countryCode = C53513x2.m167685f(new Option("", ""), null, 2, null);
        this.phoneNumber = C53513x2.m167685f("", null, 2, null);
        this.phoneNumberErrorState = C53513x2.m167685f("", null, 2, null);
        this.errorState = C53513x2.m167685f(null, null, 2, null);
        this.showLoading = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
        this.selectedChannelDataList = C41063f.m123527n();
        this.subExperienceType = ey4.f190719g;
        this.universalProfileValidationEngine = new C88696s1();
        this.token = "";
        this.commPrefErrorHandler = new C5473a();
    }

    /* renamed from: L3 */
    public static final Unit m60815L3(C20805f0 c20805f0, Function1 function1, Function3 function3, AbstractC76863d response) {
        Intrinsics.checkNotNullParameter(response, "response");
        if (response instanceof AbstractC76863d.Loading) {
            c20805f0.showLoading.setValue(Boolean.TRUE);
        } else {
            c20805f0.showLoading.setValue(Boolean.FALSE);
            if (response instanceof AbstractC76863d.Success) {
                function1.invoke(((AbstractC76863d.Success) response).mo240752a());
            } else if (response instanceof AbstractC76863d.Error) {
                AbstractC76863d.Error error = (AbstractC76863d.Error) response;
                function3.invoke(error.mo240752a(), error.m240754c(), error.getThrowable());
            }
        }
        return Unit.f159932a;
    }

    /* renamed from: N3 */
    public static final Unit m60816N3(C20805f0 c20805f0, UpdateChannelsInfoMutation.Data data) {
        UniversalProfileErrorResponse.ErrorSummary errorSummary;
        UniversalProfileErrorSummary universalProfileErrorSummary;
        UniversalProfileErrorSummary.Summary summary;
        Intrinsics.checkNotNullParameter(data, "data");
        UiBanner uiBanner = null;
        if (C5473a.m25230d(c20805f0.commPrefErrorHandler, data, false, 2, null)) {
            c20805f0.errorState.setValue(null);
            UniversalProfileSuccessResponse universalProfileSuccessResponse = data.getEditUniversalProfile().getEditCommunicationPreference().getUniversalProfileSuccessResponse();
            if (universalProfileSuccessResponse != null) {
                c20805f0.actionHandler.handle(new InterfaceC25851a.ShowSnackBar(universalProfileSuccessResponse.getMessage().getToast().getEgdsToast().getText()));
            }
            c20805f0.m60834H3(data, c20805f0.tracking);
        } else if (c20805f0.commPrefErrorHandler.m25232c(data, true)) {
            InterfaceC53449i1<UiBanner> interfaceC53449i1 = c20805f0.errorState;
            UniversalProfileErrorResponse universalProfileErrorResponse = data.getEditUniversalProfile().getEditCommunicationPreference().getUniversalProfileErrorResponse();
            if (universalProfileErrorResponse != null && (errorSummary = universalProfileErrorResponse.getErrorSummary()) != null && (universalProfileErrorSummary = errorSummary.getUniversalProfileErrorSummary()) != null && (summary = universalProfileErrorSummary.getSummary()) != null) {
                uiBanner = summary.getUiBanner();
            }
            interfaceC53449i1.setValue(uiBanner);
        }
        return Unit.f159932a;
    }

    /* renamed from: O3 */
    public static final Unit m60817O3(C20805f0 c20805f0, UpdateChannelsInfoMutation.Data data, List list, Throwable throwable) {
        EGError eGError;
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        C74588t.m234663a(c20805f0.telemetry, new AbstractC74587s.Error("CommunicationPref: Update Channel Mutation", String.valueOf((list == null || (eGError = (EGError) CollectionsKt.firstOrNull(list)) == null) ? null : eGError.getMessage()), null, 4, null));
        return Unit.f159932a;
    }

    /* renamed from: Q3 */
    public static final Unit m60818Q3(C20805f0 c20805f0, EditContactInformationPhoneNumberMutation.Data data) {
        String content;
        UniversalProfileErrorResponse.ErrorSummary errorSummary;
        UniversalProfileErrorSummary universalProfileErrorSummary;
        UniversalProfileErrorSummary.Summary summary;
        List<UniversalProfileErrorResponse.ErrorField> listM231790d;
        UniversalProfileErrorResponse.ErrorField errorField;
        UniversalProfileErrorField universalProfileErrorField;
        String errorMessage;
        List<UniversalProfileErrorResponse.AccountTakeOverWidget> listM231787a;
        UniversalProfileErrorResponse.AccountTakeOverWidget accountTakeOverWidget;
        UniversalProfileAccountTakeOverWidget universalProfileAccountTakeOverWidget;
        UniversalProfileAccountTakeOverWidget.OnUniversalProfileAccountTakeOverCsrfWidget onUniversalProfileAccountTakeOverCsrfWidget;
        Intrinsics.checkNotNullParameter(data, "data");
        UiBanner uiBanner = null;
        if (C5473a.m25229b(c20805f0.commPrefErrorHandler, data, false, 2, null)) {
            c20805f0.errorState.setValue(null);
            c20805f0.m60838M3();
        } else if (c20805f0.commPrefErrorHandler.m25231a(data, true)) {
            UniversalProfileErrorResponse universalProfileErrorResponse = data.getEditUniversalProfile().getEditContactInformationPhoneNumber().getUniversalProfileErrorResponse();
            String str = "";
            if (universalProfileErrorResponse == null || (listM231787a = universalProfileErrorResponse.m231787a()) == null || (accountTakeOverWidget = (UniversalProfileErrorResponse.AccountTakeOverWidget) CollectionsKt.m123365x0(listM231787a, 0)) == null || (universalProfileAccountTakeOverWidget = accountTakeOverWidget.getUniversalProfileAccountTakeOverWidget()) == null || (onUniversalProfileAccountTakeOverCsrfWidget = universalProfileAccountTakeOverWidget.getOnUniversalProfileAccountTakeOverCsrfWidget()) == null || (content = onUniversalProfileAccountTakeOverCsrfWidget.getContent()) == null) {
                content = "";
            }
            c20805f0.m60841U3(content);
            InterfaceC53449i1<String> interfaceC53449i1 = c20805f0.phoneNumberErrorState;
            if (universalProfileErrorResponse != null && (listM231790d = universalProfileErrorResponse.m231790d()) != null && (errorField = (UniversalProfileErrorResponse.ErrorField) CollectionsKt.m123365x0(listM231790d, 0)) != null && (universalProfileErrorField = errorField.getUniversalProfileErrorField()) != null && (errorMessage = universalProfileErrorField.getErrorMessage()) != null) {
                str = errorMessage;
            }
            interfaceC53449i1.setValue(str);
            InterfaceC53449i1<UiBanner> interfaceC53449i12 = c20805f0.errorState;
            UniversalProfileErrorResponse universalProfileErrorResponse2 = data.getEditUniversalProfile().getEditContactInformationPhoneNumber().getUniversalProfileErrorResponse();
            if (universalProfileErrorResponse2 != null && (errorSummary = universalProfileErrorResponse2.getErrorSummary()) != null && (universalProfileErrorSummary = errorSummary.getUniversalProfileErrorSummary()) != null && (summary = universalProfileErrorSummary.getSummary()) != null) {
                uiBanner = summary.getUiBanner();
            }
            interfaceC53449i12.setValue(uiBanner);
        }
        return Unit.f159932a;
    }

    /* renamed from: R3 */
    public static final Unit m60819R3(C20805f0 c20805f0, EditContactInformationPhoneNumberMutation.Data data, List list, Throwable throwable) {
        EGError eGError;
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        C74588t.m234663a(c20805f0.telemetry, new AbstractC74587s.Error("CommunicationPref: Update Phone Number Mutation", String.valueOf((list == null || (eGError = (EGError) CollectionsKt.firstOrNull(list)) == null) ? null : eGError.getMessage()), null, 4, null));
        return Unit.f159932a;
    }

    /* renamed from: T3 */
    public static final Unit m60820T3(C20805f0 c20805f0, Function1 function1, Function3 function3, AbstractC76863d response) {
        Intrinsics.checkNotNullParameter(response, "response");
        if (response instanceof AbstractC76863d.Loading) {
            c20805f0.showLoading.setValue(Boolean.TRUE);
        } else {
            c20805f0.showLoading.setValue(Boolean.FALSE);
            if (response instanceof AbstractC76863d.Success) {
                function1.invoke(((AbstractC76863d.Success) response).mo240752a());
            } else if (response instanceof AbstractC76863d.Error) {
                AbstractC76863d.Error error = (AbstractC76863d.Error) response;
                function3.invoke(error.mo240752a(), error.m240754c(), error.getThrowable());
            }
        }
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: A3 */
    public final UniversalProfileCategoryChannelsResponse m60827A3() {
        UniversalProfileCategoryChannelsResponse universalProfileCategoryChannelsResponse = this.universalProfileCategoryChannelsResponse;
        if (universalProfileCategoryChannelsResponse != null) {
            return universalProfileCategoryChannelsResponse;
        }
        Intrinsics.m123828w("universalProfileCategoryChannelsResponse");
        return null;
    }

    @NotNull
    /* renamed from: B3 */
    public final List<UniversalProfileAccountTakeOverWidgetRequestInput> m60828B3() {
        ArrayList arrayList = new ArrayList();
        UniversalProfileCommPrefSaveAction universalProfileCommPrefSaveAction = m60827A3().getUpdateButton().getUniversalProfileCategoryChannelButton().getAction().getUniversalProfileCommPrefSaveAction();
        List<UniversalProfileCommPrefSaveAction.AccountTakeOverWidget> listM111062a = universalProfileCommPrefSaveAction != null ? universalProfileCommPrefSaveAction.m111062a() : null;
        if (listM111062a != null) {
            Iterator<T> it = listM111062a.iterator();
            while (it.hasNext()) {
                UniversalProfileAccountTakeOverCsrfWidgetFragment universalProfileAccountTakeOverCsrfWidgetFragment = ((UniversalProfileCommPrefSaveAction.AccountTakeOverWidget) it.next()).getUniversalProfileAccountTakeOverCsrfWidgetFragment();
                arrayList.add(new UniversalProfileAccountTakeOverWidgetRequestInput(AbstractC46506w0.INSTANCE.m146518b(universalProfileAccountTakeOverCsrfWidgetFragment != null ? universalProfileAccountTakeOverCsrfWidgetFragment.getContent() : null), ds4.f190022h));
            }
        }
        return arrayList;
    }

    /* renamed from: C3 */
    public final boolean m60829C3() {
        String strM278642a = this.universalProfileValidationEngine.m278642a(m60847y3(), this.phoneNumber.getValue());
        if (strM278642a.length() <= 0 || !m60830D3()) {
            this.phoneNumberErrorState.setValue("");
            return true;
        }
        this.phoneNumberErrorState.setValue(strM278642a);
        return false;
    }

    /* renamed from: D3 */
    public final boolean m60830D3() {
        ArrayList arrayList;
        CommunicationPreferencesChannelSelectionForm.ChannelOption channelOption;
        UniversalProfileCommunicationPreferencesCheckBoxComponent universalProfileCommunicationPreferencesCheckBoxComponent;
        CommunicationPreferencesChannelSelectionForm communicationPreferencesChannelSelectionForm;
        List<CommunicationPreferencesChannelSelectionForm.ChannelOption> listM111171a;
        UniversalProfileCategoryChannelsResponse.CategoryChannel categoryChannel = (UniversalProfileCategoryChannelsResponse.CategoryChannel) CollectionsKt.m123365x0(m60827A3().m111259a(), 0);
        UniversalProfileCommunicationPreferencesCheckBoxComponent.CommPrefsSMSContactInfo commPrefsSMSContactInfo = null;
        if (categoryChannel == null || (communicationPreferencesChannelSelectionForm = categoryChannel.getCommunicationPreferencesChannelSelectionForm()) == null || (listM111171a = communicationPreferencesChannelSelectionForm.m111171a()) == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            for (Object obj : listM111171a) {
                if (((CommunicationPreferencesChannelSelectionForm.ChannelOption) obj).getUniversalProfileCommunicationPreferencesCheckBoxComponent().getChannelType() == m30.f195468i) {
                    arrayList.add(obj);
                }
            }
        }
        if (arrayList != null && (channelOption = (CommunicationPreferencesChannelSelectionForm.ChannelOption) CollectionsKt.m123365x0(arrayList, 0)) != null && (universalProfileCommunicationPreferencesCheckBoxComponent = channelOption.getUniversalProfileCommunicationPreferencesCheckBoxComponent()) != null) {
            commPrefsSMSContactInfo = universalProfileCommunicationPreferencesCheckBoxComponent.getCommPrefsSMSContactInfo();
        }
        return commPrefsSMSContactInfo != null;
    }

    /* renamed from: E3 */
    public final void m60831E3(@NotNull EnumC78664a state, @NotNull CommunicationPreferencesChannelSelectionForm.ChannelOption channelOption) {
        List<m30> listM60814b;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(channelOption, "channelOption");
        UniversalProfileCommunicationPreferencesCheckBoxComponent universalProfileCommunicationPreferencesCheckBoxComponent = channelOption.getUniversalProfileCommunicationPreferencesCheckBoxComponent();
        m30 channelType = universalProfileCommunicationPreferencesCheckBoxComponent.getChannelType();
        if (channelType != null) {
            List<ChannelData> list = this.selectedChannelDataList;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (((ChannelData) obj).getCategory() == universalProfileCommunicationPreferencesCheckBoxComponent.getCategoryType()) {
                    arrayList.add(obj);
                }
            }
            ChannelData channelData = (ChannelData) CollectionsKt.m123365x0(arrayList, 0);
            if (channelData == null || (listM60814b = channelData.m60814b()) == null) {
                return;
            }
            if (state == EnumC78664a.On) {
                listM60814b.add(channelType);
            } else {
                listM60814b.remove(channelType);
            }
        }
    }

    /* renamed from: F3 */
    public final void m60832F3(@NotNull ey4 ey4Var) {
        Intrinsics.checkNotNullParameter(ey4Var, "<set-?>");
        this.subExperienceType = ey4Var;
    }

    /* renamed from: G3 */
    public final void m60833G3(@NotNull UniversalProfileCategoryChannelsResponse universalProfileCategoryChannelsResponse) {
        Intrinsics.checkNotNullParameter(universalProfileCategoryChannelsResponse, "<set-?>");
        this.universalProfileCategoryChannelsResponse = universalProfileCategoryChannelsResponse;
    }

    /* renamed from: H3 */
    public final void m60834H3(UpdateChannelsInfoMutation.Data data, InterfaceC74590v tracking) {
        UniversalProfileSuccessResponse universalProfileSuccessResponse = data.getEditUniversalProfile().getEditCommunicationPreference().getUniversalProfileSuccessResponse();
        List<UniversalProfileSuccessResponse.ClickstreamAnalytic> listM231405b = universalProfileSuccessResponse != null ? universalProfileSuccessResponse.m231405b() : null;
        if (listM231405b != null) {
            Iterator<T> it = listM231405b.iterator();
            while (it.hasNext()) {
                C88643b.m278525a(((UniversalProfileSuccessResponse.ClickstreamAnalytic) it.next()).getUniversalProfileAnalyticEvent(), tracking);
            }
        }
    }

    /* renamed from: I3 */
    public final void m60835I3() {
        List<m30> listM60814b;
        ChannelData channelData = (ChannelData) CollectionsKt.m123365x0(this.selectedChannelDataList, 0);
        if (channelData == null || (listM60814b = channelData.m60814b()) == null || !listM60814b.contains(m30.f195468i) || !m60830D3()) {
            m60838M3();
        } else if (m60829C3()) {
            m60839P3();
        }
    }

    /* renamed from: J3 */
    public final void m60836J3(@NotNull List<ChannelData> channelDataList) {
        Intrinsics.checkNotNullParameter(channelDataList, "channelDataList");
        this.selectedChannelDataList = channelDataList;
    }

    /* renamed from: K3 */
    public final void m60837K3(final Function1<? super UpdateChannelsInfoMutation.Data, Unit> onSuccess, final Function3<? super UpdateChannelsInfoMutation.Data, ? super List<EGError>, ? super Throwable, Unit> onError) {
        C0083j.m233s3(this.sharedUIMutationsViewModel, C5474b.f29427a.m25233a(this.context, this.subExperienceType, this.selectedChannelDataList, m60828B3()), null, new Function1() { // from class: cw1.d0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C20805f0.m60815L3(this.f71661d, onSuccess, onError, (AbstractC76863d) obj);
            }
        }, 2, null);
    }

    /* renamed from: M3 */
    public final void m60838M3() {
        m60837K3(new Function1() { // from class: cw1.b0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C20805f0.m60816N3(this.f71649d, (UpdateChannelsInfoMutation.Data) obj);
            }
        }, new Function3() { // from class: cw1.c0
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return C20805f0.m60817O3(this.f71660d, (UpdateChannelsInfoMutation.Data) obj, (List) obj2, (Throwable) obj3);
            }
        });
    }

    /* renamed from: P3 */
    public final void m60839P3() {
        m60840S3(new Function1() { // from class: cw1.z
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C20805f0.m60818Q3(this.f71808d, (EditContactInformationPhoneNumberMutation.Data) obj);
            }
        }, new Function3() { // from class: cw1.a0
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return C20805f0.m60819R3(this.f71646d, (EditContactInformationPhoneNumberMutation.Data) obj, (List) obj2, (Throwable) obj3);
            }
        });
    }

    /* renamed from: S3 */
    public final void m60840S3(final Function1<? super EditContactInformationPhoneNumberMutation.Data, Unit> onSuccess, final Function3<? super EditContactInformationPhoneNumberMutation.Data, ? super List<EGError>, ? super Throwable, Unit> onError) {
        C0083j c0083j = this.sharedUIMutationsViewModel;
        C5474b c5474b = C5474b.f29427a;
        ContextInput contextInput = this.context;
        ey4 ey4Var = this.subExperienceType;
        ChannelData channelData = (ChannelData) CollectionsKt.m123365x0(this.selectedChannelDataList, 0);
        C0083j.m233s3(c0083j, c5474b.m25234b(contextInput, ey4Var, channelData != null ? channelData.getCategory() : null, c5474b.m25236d(this.token), this.countryCode.getValue().getIdentifier(), this.phoneNumber.getValue()), null, new Function1() { // from class: cw1.e0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C20805f0.m60820T3(this.f71664d, onSuccess, onError, (AbstractC76863d) obj);
            }
        }, 2, null);
    }

    /* renamed from: U3 */
    public final void m60841U3(String token) {
        this.token = token;
    }

    /* renamed from: V3 */
    public final void m60842V3(@NotNull UniversalProfileCategoryChannelsResponse universalProfileCategoryChannelsResponse) {
        Intrinsics.checkNotNullParameter(universalProfileCategoryChannelsResponse, "universalProfileCategoryChannelsResponse");
        m60833G3(universalProfileCategoryChannelsResponse);
        m60841U3(C5474b.f29427a.m25237e(universalProfileCategoryChannelsResponse));
    }

    @NotNull
    /* renamed from: u3 */
    public final InterfaceC53449i1<Option> m60843u3() {
        return this.countryCode;
    }

    @NotNull
    /* renamed from: v3 */
    public final InterfaceC53449i1<UiBanner> m60844v3() {
        return this.errorState;
    }

    @NotNull
    /* renamed from: w3 */
    public final InterfaceC53449i1<String> m60845w3() {
        return this.phoneNumber;
    }

    @NotNull
    /* renamed from: x3 */
    public final InterfaceC53449i1<String> m60846x3() {
        return this.phoneNumberErrorState;
    }

    /* renamed from: y3 */
    public final List<UniversalProfileValidationRule> m60847y3() {
        ArrayList arrayList;
        CommunicationPreferencesChannelSelectionForm.ChannelOption channelOption;
        UniversalProfileCommunicationPreferencesCheckBoxComponent.CommPrefsSMSContactInfo commPrefsSMSContactInfo;
        List<UniversalProfileNumberInputField.Validation> listM231963d;
        CommunicationPreferencesChannelSelectionForm communicationPreferencesChannelSelectionForm;
        List<CommunicationPreferencesChannelSelectionForm.ChannelOption> listM111171a;
        ArrayList arrayList2 = new ArrayList();
        UniversalProfileCategoryChannelsResponse.CategoryChannel categoryChannel = (UniversalProfileCategoryChannelsResponse.CategoryChannel) CollectionsKt.m123365x0(m60827A3().m111259a(), 0);
        if (categoryChannel == null || (communicationPreferencesChannelSelectionForm = categoryChannel.getCommunicationPreferencesChannelSelectionForm()) == null || (listM111171a = communicationPreferencesChannelSelectionForm.m111171a()) == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            for (Object obj : listM111171a) {
                if (((CommunicationPreferencesChannelSelectionForm.ChannelOption) obj).getUniversalProfileCommunicationPreferencesCheckBoxComponent().getCommPrefsSMSContactInfo() != null) {
                    arrayList.add(obj);
                }
            }
        }
        if (arrayList != null && (channelOption = (CommunicationPreferencesChannelSelectionForm.ChannelOption) CollectionsKt.m123365x0(arrayList, 0)) != null && (commPrefsSMSContactInfo = channelOption.getUniversalProfileCommunicationPreferencesCheckBoxComponent().getCommPrefsSMSContactInfo()) != null && (listM231963d = commPrefsSMSContactInfo.getUniversalProfileCommunicationPreferencesSMSContactInfoForm().getContactInfoDetails().getUniversalProfileCommPrefsSmsContactInfoDetails().getNumber().getUniversalProfileNumberInputField().m231963d()) != null) {
            Iterator<T> it = listM231963d.iterator();
            while (it.hasNext()) {
                arrayList2.add(((UniversalProfileNumberInputField.Validation) it.next()).getUniversalProfileValidationRule());
            }
        }
        return arrayList2;
    }

    @NotNull
    /* renamed from: z3 */
    public final InterfaceC53449i1<Boolean> m60848z3() {
        return this.showLoading;
    }
}
