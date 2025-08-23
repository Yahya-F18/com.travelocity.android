package a82;

import a03.C0083j;
import androidx.view.AbstractC4086d1;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import bw.AddPhoneDeletePhoneNumberMutation;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookingservicing.search.reshop.tracking.TelemetryTags;
import com.expedia.cars.utils.ReqResponseLog;
import com.p063eg.shareduicomponents.identity.common.C9318y0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.UiBanner;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.UniversalProfileAccountTakeOverWidgetRequestInput;
import md0.UniversalProfileClientInfoInput;
import md0.UniversalProfileContextInput;
import md0.UniversalProfileDeleteVerifiedPhoneRequestInput;
import md0.ds4;
import md0.ot4;
import md0.pw4;
import md0.qv4;
import md0.uy4;
import org.jetbrains.annotations.NotNull;
import p251fw.DeletePhoneNumberAccountTakeOverWidget;
import p251fw.DeletePhoneNumberErrorResponse;
import p251fw.DeletePhoneNumberSuccessResponse;
import p251fw.IdentityCSRFAtoAction;
import p251fw.IdentityCancelAction;
import p251fw.IdentityDeleteAction;
import p251fw.IdentityDeleteDialog;
import p251fw.LoginAnalyticsImpressionEvent;
import p251fw.LoginAnalyticsInteractionEvent;
import tz2.InterfaceC74590v;
import uz2.AbstractC76863d;

/* compiled from: DeletePhoneNumberDialogViewModel.kt */
@Metadata(m122959d1 = {"\u0000®\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ<\u0010\u0018\u001a\u00020\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102!\u0010\u0017\u001a\u001d\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\r0\u0012H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001b\u001a\u00020\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001f\u0010\u001eJ'\u0010$\u001a\u00020#2\u000e\u0010\"\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010 2\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b$\u0010%J@\u0010)\u001a\u00020\r2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020'0&2!\u0010\u0017\u001a\u001d\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\r0\u0012H\u0002¢\u0006\u0004\b)\u0010*J\u0017\u0010-\u001a\u00020\r2\u0006\u0010,\u001a\u00020+H\u0002¢\u0006\u0004\b-\u0010.J\u0017\u00100\u001a\u00020\r2\u0006\u0010,\u001a\u00020/H\u0002¢\u0006\u0004\b0\u00101R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R*\u0010?\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b8\u00109\u0012\u0004\b>\u0010\u001e\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\u0014\u0010C\u001a\u00020@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u001c\u0010G\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR \u0010N\u001a\b\u0012\u0004\u0012\u00020I0H8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010MR*\u0010T\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010O0H8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bP\u0010K\u001a\u0004\bQ\u0010M\"\u0004\bR\u0010SR*\u0010Y\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010U0H8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bV\u0010K\u001a\u0004\bW\u0010M\"\u0004\bX\u0010SR\u001c\u0010]\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0Z8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b[\u0010\\¨\u0006^"}, m122960d2 = {"La82/c;", "La82/a;", "Landroidx/lifecycle/d1;", "La03/j;", "mutationsViewModel", "Lmd0/u40;", "contextInput", "Ltz2/v;", "tracking", "<init>", "(La03/j;Lmd0/u40;Ltz2/v;)V", "Lfw/i2;", "dialog", "", "v3", "(Lfw/i2;)V", "Lfw/e2;", "action", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "toast", "onSuccessDelete", "D1", "(Lfw/e2;Lkotlin/jvm/functions/Function1;)V", "Lfw/n1;", "I", "(Lfw/n1;)V", "B", "()V", "t3", "", "Lfw/e2$a;", "accountTakeOverWidgets", "Lbw/a;", "p3", "(Ljava/util/List;Lmd0/u40;)Lbw/a;", "Luz2/d;", "Lbw/a$b;", "result", "s3", "(Luz2/d;Lkotlin/jvm/functions/Function1;)V", "Lfw/z;", ReqResponseLog.KEY_RESPONSE, "x3", "(Lfw/z;)V", "Lfw/p;", "w3", "(Lfw/p;)V", "d", "La03/j;", "e", "Lmd0/u40;", PhoneLaunchActivity.TAG, "Ltz2/v;", "g", "Ljava/lang/String;", "getDeletePhoneCsrf", "()Ljava/lang/String;", "setDeletePhoneCsrf", "(Ljava/lang/String;)V", "getDeletePhoneCsrf$annotations", "deletePhoneCsrf", "Lmd0/pw4;", "h", "Lmd0/pw4;", "informationFormType", "Law3/e0;", "i", "Law3/e0;", "_dialogState", "Ln0/i1;", "", "j", "Ln0/i1;", "O0", "()Ln0/i1;", "showDeletePhoneLoading", "Lke/h3;", "k", "q3", "setErrorState", "(Ln0/i1;)V", TelemetryTags.FLIGHT_LISTINGS_ERROR_STATE_FIELD, "", "l", "r3", "setExceptionState", "exceptionState", "Law3/s0;", "T1", "()Law3/s0;", "deletePhoneNumberDialogState", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: a82.c */
/* loaded from: classes19.dex */
public final class C0341c extends AbstractC4086d1 implements InterfaceC0339a {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C0083j mutationsViewModel;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final ContextInput contextInput;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC74590v tracking;

    /* renamed from: g, reason: from kotlin metadata */
    public String deletePhoneCsrf;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final pw4 informationFormType;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<IdentityDeleteDialog> _dialogState;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<Boolean> showDeletePhoneLoading;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public InterfaceC53449i1<UiBanner> errorState;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public InterfaceC53449i1<Throwable> exceptionState;

    public C0341c(@NotNull C0083j mutationsViewModel, @NotNull ContextInput contextInput, @NotNull InterfaceC74590v tracking) {
        Intrinsics.checkNotNullParameter(mutationsViewModel, "mutationsViewModel");
        Intrinsics.checkNotNullParameter(contextInput, "contextInput");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        this.mutationsViewModel = mutationsViewModel;
        this.contextInput = contextInput;
        this.tracking = tracking;
        this.informationFormType = pw4.f198007k;
        this._dialogState = C5629u0.m25784a(null);
        this.showDeletePhoneLoading = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
        this.errorState = C53513x2.m167685f(null, null, 2, null);
        this.exceptionState = C53513x2.m167685f(null, null, 2, null);
    }

    /* renamed from: u3 */
    public static final Unit m942u3(C0341c c0341c, Function1 function1, AbstractC76863d result) {
        Intrinsics.checkNotNullParameter(result, "result");
        c0341c.m946s3(result, function1);
        return Unit.f159932a;
    }

    @Override // a82.InterfaceC0339a
    /* renamed from: B */
    public void mo936B() {
        m947t3();
    }

    @Override // a82.InterfaceC0339a
    /* renamed from: D1 */
    public void mo937D1(IdentityDeleteAction action, @NotNull final Function1<? super String, Unit> onSuccessDelete) {
        List<IdentityDeleteAction.Analytic> listM83787b;
        IdentityDeleteAction.Analytic analytic;
        LoginAnalyticsInteractionEvent loginAnalyticsInteractionEvent;
        Intrinsics.checkNotNullParameter(onSuccessDelete, "onSuccessDelete");
        m947t3();
        if (action != null && (listM83787b = action.m83787b()) != null && (analytic = (IdentityDeleteAction.Analytic) CollectionsKt.firstOrNull(listM83787b)) != null && (loginAnalyticsInteractionEvent = analytic.getLoginAnalyticsInteractionEvent()) != null) {
            C9318y0.m36584d(loginAnalyticsInteractionEvent, this.tracking);
        }
        mo939O0().setValue(Boolean.TRUE);
        C0083j.m233s3(this.mutationsViewModel, m943p3(action != null ? action.m83786a() : null, this.contextInput), null, new Function1() { // from class: a82.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C0341c.m942u3(this.f1592d, onSuccessDelete, (AbstractC76863d) obj);
            }
        }, 2, null);
    }

    @Override // a82.InterfaceC0339a
    /* renamed from: I */
    public void mo938I(IdentityCancelAction action) {
        List<IdentityCancelAction.Analytic> listM84126a;
        IdentityCancelAction.Analytic analytic;
        LoginAnalyticsInteractionEvent loginAnalyticsInteractionEvent;
        if (action != null && (listM84126a = action.m84126a()) != null && (analytic = (IdentityCancelAction.Analytic) CollectionsKt.firstOrNull(listM84126a)) != null && (loginAnalyticsInteractionEvent = analytic.getLoginAnalyticsInteractionEvent()) != null) {
            C9318y0.m36584d(loginAnalyticsInteractionEvent, this.tracking);
        }
        m947t3();
    }

    @Override // a82.InterfaceC0339a
    @NotNull
    /* renamed from: O0 */
    public InterfaceC53449i1<Boolean> mo939O0() {
        return this.showDeletePhoneLoading;
    }

    @Override // a82.InterfaceC0339a
    @NotNull
    /* renamed from: T1 */
    public InterfaceC5625s0<IdentityDeleteDialog> mo940T1() {
        return this._dialogState;
    }

    /* renamed from: p3 */
    public final AddPhoneDeletePhoneNumberMutation m943p3(List<IdentityDeleteAction.AccountTakeOverWidget> accountTakeOverWidgets, ContextInput contextInput) {
        ArrayList arrayList;
        UniversalProfileAccountTakeOverWidgetRequestInput universalProfileAccountTakeOverWidgetRequestInput;
        if (accountTakeOverWidgets != null) {
            arrayList = new ArrayList();
            Iterator<T> it = accountTakeOverWidgets.iterator();
            while (it.hasNext()) {
                IdentityCSRFAtoAction identityCSRFAtoAction = ((IdentityDeleteAction.AccountTakeOverWidget) it.next()).getIdentityAccountTakeOverWidgetAction().getIdentityCSRFAtoAction();
                if (identityCSRFAtoAction != null) {
                    AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
                    String token = this.deletePhoneCsrf;
                    if (token == null) {
                        token = identityCSRFAtoAction.getToken();
                    }
                    universalProfileAccountTakeOverWidgetRequestInput = new UniversalProfileAccountTakeOverWidgetRequestInput(companion.m146518b(token), ds4.f190022h);
                } else {
                    universalProfileAccountTakeOverWidgetRequestInput = null;
                }
                if (universalProfileAccountTakeOverWidgetRequestInput != null) {
                    arrayList.add(universalProfileAccountTakeOverWidgetRequestInput);
                }
            }
        } else {
            arrayList = null;
        }
        UniversalProfileContextInput universalProfileContextInput = new UniversalProfileContextInput(null, null, null, null, null, null, null, null, null, null, null, null, null, 8191, null);
        AbstractC46506w0.Companion companion2 = AbstractC46506w0.INSTANCE;
        return new AddPhoneDeletePhoneNumberMutation(contextInput, new UniversalProfileDeleteVerifiedPhoneRequestInput(null, companion2.m146518b(uy4.f202539g), 1, null), UniversalProfileContextInput.m156402b(universalProfileContextInput, companion2.m146518b(arrayList), null, null, null, null, null, null, companion2.m146518b(qv4.f198664m), companion2.m146518b(this.informationFormType), null, null, null, null, 7806, null), companion2.m146518b(new UniversalProfileClientInfoInput(null, ot4.f197256g, 1, null)));
    }

    @NotNull
    /* renamed from: q3 */
    public InterfaceC53449i1<UiBanner> m944q3() {
        return this.errorState;
    }

    @NotNull
    /* renamed from: r3 */
    public InterfaceC53449i1<Throwable> m945r3() {
        return this.exceptionState;
    }

    /* renamed from: s3 */
    public final void m946s3(AbstractC76863d<AddPhoneDeletePhoneNumberMutation.Data> result, Function1<? super String, Unit> onSuccessDelete) {
        String content;
        DeletePhoneNumberErrorResponse deletePhoneNumberErrorResponse;
        AddPhoneDeletePhoneNumberMutation.EditUniversalProfile editUniversalProfile;
        AddPhoneDeletePhoneNumberMutation.Data dataMo240752a = result.mo240752a();
        DeletePhoneNumberErrorResponse.ErrorSummary errorSummary = null;
        AddPhoneDeletePhoneNumberMutation.DeleteVerifiedPhoneNumber deleteVerifiedPhoneNumber = (dataMo240752a == null || (editUniversalProfile = dataMo240752a.getEditUniversalProfile()) == null) ? null : editUniversalProfile.getDeleteVerifiedPhoneNumber();
        if (result instanceof AbstractC76863d.Loading) {
            mo939O0().setValue(Boolean.TRUE);
            return;
        }
        if ((deleteVerifiedPhoneNumber != null ? deleteVerifiedPhoneNumber.getDeletePhoneNumberSuccessResponse() : null) != null) {
            String text = deleteVerifiedPhoneNumber.getDeletePhoneNumberSuccessResponse().getMessage().getToast().getEgdsToast().getText();
            mo939O0().setValue(Boolean.FALSE);
            m950x3(deleteVerifiedPhoneNumber.getDeletePhoneNumberSuccessResponse());
            onSuccessDelete.invoke(text);
            return;
        }
        if (deleteVerifiedPhoneNumber != null && (deletePhoneNumberErrorResponse = deleteVerifiedPhoneNumber.getDeletePhoneNumberErrorResponse()) != null) {
            errorSummary = deletePhoneNumberErrorResponse.getErrorSummary();
        }
        if (errorSummary == null) {
            if (result instanceof AbstractC76863d.Error) {
                mo939O0().setValue(Boolean.FALSE);
                m945r3().setValue(((AbstractC76863d.Error) result).getThrowable());
                return;
            }
            return;
        }
        UiBanner uiBanner = deleteVerifiedPhoneNumber.getDeletePhoneNumberErrorResponse().getErrorSummary().getDeletePhoneNumberErrorSummary().getSummary().getUiBanner();
        mo939O0().setValue(Boolean.FALSE);
        m949w3(deleteVerifiedPhoneNumber.getDeletePhoneNumberErrorResponse());
        m944q3().setValue(uiBanner);
        List<DeletePhoneNumberErrorResponse.AccountTakeOverWidget> listM84187a = deleteVerifiedPhoneNumber.getDeletePhoneNumberErrorResponse().m84187a();
        if (listM84187a != null) {
            Iterator<T> it = listM84187a.iterator();
            while (it.hasNext()) {
                DeletePhoneNumberAccountTakeOverWidget.OnUniversalProfileAccountTakeOverCsrfWidget onUniversalProfileAccountTakeOverCsrfWidget = ((DeletePhoneNumberErrorResponse.AccountTakeOverWidget) it.next()).getDeletePhoneNumberAccountTakeOverWidget().getOnUniversalProfileAccountTakeOverCsrfWidget();
                if (onUniversalProfileAccountTakeOverCsrfWidget != null && (content = onUniversalProfileAccountTakeOverCsrfWidget.getContent()) != null) {
                    this.deletePhoneCsrf = content;
                }
            }
        }
    }

    /* renamed from: t3 */
    public final void m947t3() {
        this._dialogState.setValue(null);
    }

    /* renamed from: v3 */
    public void m948v3(@NotNull IdentityDeleteDialog dialog) {
        IdentityDeleteDialog.Analytic analytic;
        LoginAnalyticsImpressionEvent loginAnalyticsImpressionEvent;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        List<IdentityDeleteDialog.Analytic> listM83937a = dialog.m83937a();
        if (listM83937a != null && (analytic = (IdentityDeleteDialog.Analytic) CollectionsKt.firstOrNull(listM83937a)) != null && (loginAnalyticsImpressionEvent = analytic.getLoginAnalyticsImpressionEvent()) != null) {
            C9318y0.m36583c(loginAnalyticsImpressionEvent, this.tracking);
        }
        this._dialogState.setValue(dialog);
    }

    /* renamed from: w3 */
    public final void m949w3(DeletePhoneNumberErrorResponse response) {
        Iterator<T> it = response.m84189c().iterator();
        while (it.hasNext()) {
            C9318y0.m36581a(((DeletePhoneNumberErrorResponse.ClickstreamAnalytic) it.next()).getDeletePhoneNumberAnalyticEvent(), this.tracking);
        }
    }

    /* renamed from: x3 */
    public final void m950x3(DeletePhoneNumberSuccessResponse response) {
        Iterator<T> it = response.m84591b().iterator();
        while (it.hasNext()) {
            C9318y0.m36581a(((DeletePhoneNumberSuccessResponse.ClickstreamAnalytic) it.next()).getDeletePhoneNumberAnalyticEvent(), this.tracking);
        }
    }
}
