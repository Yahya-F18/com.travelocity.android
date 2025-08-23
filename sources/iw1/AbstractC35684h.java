package iw1;

import a03.C0083j;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.shareduicomponents.customerprofile.forms.sections.InternalValidationException;
import iw1.InterfaceC35679c;
import iw1.InterfaceC35685i;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import ke.UiBanner;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41064g;
import kotlin.collections.C41076s;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import kotlin.text.StringsKt;
import lw1.AbstractC45496f0;
import lw1.AbstractC45507q;
import ma.AbstractC46506w0;
import ma.InterfaceC46494q0;
import ma.InterfaceC46494q0.a;
import md0.ContextInput;
import md0.UniversalProfileAccountTakeOverWidgetRequestInput;
import md0.UniversalProfileClientInfoInput;
import md0.UniversalProfileContextInput;
import md0.ds4;
import md0.ot4;
import md0.pw4;
import md0.qv4;
import org.jetbrains.annotations.NotNull;
import tm.UniversalProfileAccountTakeOverWidget;
import tm.UniversalProfileErrorResponse;
import tm.UniversalProfileErrorSummary;
import tm.UniversalProfileSuccessResponse;
import uz2.AbstractC76863d;
import uz2.EGError;

/* compiled from: UniversalProfileForm.kt */
@Metadata(m122959d1 = {"\u0000´\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\b!\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0004*\u00020\u00032\u00020\u0005B-\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0014\u0010\r\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\f0\u000b0\n¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0018\u001a\u00020\u00102\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0004¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u001aH\u0004¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u001eH\u0004¢\u0006\u0004\b \u0010!J\u0091\u0001\u0010/\u001a\u00020\u00102\u0006\u0010#\u001a\u00020\"2!\u0010(\u001a\u001d\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b%\u0012\b\b&\u0012\u0004\b\b('\u0012\u0004\u0012\u00020\u00100$2U\u0010.\u001aQ\u0012\u0015\u0012\u0013\u0018\u00018\u0001¢\u0006\f\b%\u0012\b\b&\u0012\u0004\b\b('\u0012\u001b\u0012\u0019\u0012\u0004\u0012\u00020*\u0018\u00010\n¢\u0006\f\b%\u0012\b\b&\u0012\u0004\b\b(+\u0012\u0013\u0012\u00110,¢\u0006\f\b%\u0012\b\b&\u0012\u0004\b\b(-\u0012\u0004\u0012\u00020\u00100)H\u0004¢\u0006\u0004\b/\u00100J\u001f\u00104\u001a\u00020\u00102\u0006\u0010'\u001a\u0002012\u0006\u00103\u001a\u000202H\u0004¢\u0006\u0004\b4\u00105J\u0017\u00108\u001a\u00020\u00102\u0006\u00107\u001a\u000206H\u0004¢\u0006\u0004\b8\u00109J\u000f\u0010:\u001a\u00028\u0000H&¢\u0006\u0004\b:\u0010;J%\u0010>\u001a\b\u0012\u0004\u0012\u00028\u00010=2\u0006\u0010<\u001a\u00028\u00002\u0006\u0010#\u001a\u00020\"H&¢\u0006\u0004\b>\u0010?J\u001d\u0010B\u001a\u00020\u00102\f\u0010A\u001a\b\u0012\u0004\u0012\u00020@0\nH\u0002¢\u0006\u0004\bB\u0010CR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010GR%\u0010\r\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\f0\u000b0\n8\u0006¢\u0006\f\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010KR\u0018\u0010N\u001a\u0004\u0018\u00010L8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010MR\u0018\u0010P\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010OR1\u0010(\u001a\u001d\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b%\u0012\b\b&\u0012\u0004\b\b('\u0012\u0004\u0012\u00020\u00100$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010RRe\u0010.\u001aQ\u0012\u0015\u0012\u0013\u0018\u00018\u0001¢\u0006\f\b%\u0012\b\b&\u0012\u0004\b\b('\u0012\u001b\u0012\u0019\u0012\u0004\u0012\u00020*\u0018\u00010\n¢\u0006\f\b%\u0012\b\b&\u0012\u0004\b\b(+\u0012\u0013\u0012\u00110,¢\u0006\f\b%\u0012\b\b&\u0012\u0004\b\b(-\u0012\u0004\u0012\u00020\u00100)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010SR*\u0010Y\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010L0T8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bJ\u0010U\u001a\u0004\bQ\u0010V\"\u0004\bW\u0010X¨\u0006Z"}, m122960d2 = {"Liw1/h;", "Liw1/i;", "T", "Lma/q0$a;", "D", "", "Lmd0/qu4;", "universalProfileContext", "La03/j;", "sharedUIMutationsViewModel", "", "Llw1/q;", "Llw1/f0;", "sections", "<init>", "(Lmd0/qu4;La03/j;Ljava/util/List;)V", "", "s", "()V", "", "k", "()Z", "Ltm/o0;", "universalProfileAccountTakeOverWidget", "e", "(Ltm/o0;)V", "Lma/w0;", "Lmd0/nt4;", "g", "()Lma/w0;", "Lmd0/pw4;", "informationFormType", "i", "(Lmd0/pw4;)Lmd0/qu4;", "Lmd0/u40;", "context", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "data", "onSuccess", "Lkotlin/Function3;", "Luz2/b;", "errors", "", "throwable", "onError", "p", "(Lmd0/u40;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;)V", "Ltm/jd;", "Liw1/d;", "handler", "n", "(Ltm/jd;Liw1/d;)V", "Ltm/r7;", "error", "m", "(Ltm/r7;)V", "j", "()Liw1/i;", "value", "Lma/q0;", "d", "(Liw1/i;Lmd0/u40;)Lma/q0;", "Ltm/r7$d;", "errorFields", "r", "(Ljava/util/List;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/qu4;", "b", "La03/j;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/util/List;", "h", "()Ljava/util/List;", "", "Ljava/lang/String;", "csrfToken", "Lmd0/u40;", "contextInput", PhoneLaunchActivity.TAG, "Lkotlin/jvm/functions/Function1;", "Lkotlin/jvm/functions/Function3;", "Law3/e0;", "Law3/e0;", "()Law3/e0;", "setErrorMessageFlow", "(Law3/e0;)V", "errorMessageFlow", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: iw1.h */
/* loaded from: classes18.dex */
public abstract class AbstractC35684h<T extends InterfaceC35685i, D extends InterfaceC46494q0.a> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final UniversalProfileContextInput universalProfileContext;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C0083j sharedUIMutationsViewModel;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final List<AbstractC45507q<? extends AbstractC45496f0>> sections;

    /* renamed from: d, reason: from kotlin metadata */
    public String csrfToken;

    /* renamed from: e, reason: from kotlin metadata */
    public ContextInput contextInput;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public Function1<? super D, Unit> onSuccess;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public Function3<? super D, ? super List<EGError>, ? super Throwable, Unit> onError;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public InterfaceC5597e0<String> errorMessageFlow;

    /* JADX WARN: Multi-variable type inference failed */
    public AbstractC35684h(@NotNull UniversalProfileContextInput universalProfileContext, @NotNull C0083j sharedUIMutationsViewModel, @NotNull List<? extends AbstractC45507q<? extends AbstractC45496f0>> sections) {
        Intrinsics.checkNotNullParameter(universalProfileContext, "universalProfileContext");
        Intrinsics.checkNotNullParameter(sharedUIMutationsViewModel, "sharedUIMutationsViewModel");
        Intrinsics.checkNotNullParameter(sections, "sections");
        this.universalProfileContext = universalProfileContext;
        this.sharedUIMutationsViewModel = sharedUIMutationsViewModel;
        this.sections = sections;
        this.onSuccess = new Function1() { // from class: iw1.e
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AbstractC35684h.m106736o((InterfaceC46494q0.a) obj);
            }
        };
        this.onError = new Function3() { // from class: iw1.f
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return AbstractC35684h.m106735l((InterfaceC46494q0.a) obj, (List) obj2, (Throwable) obj3);
            }
        };
        this.errorMessageFlow = C5629u0.m25784a(null);
    }

    /* renamed from: l */
    public static final Unit m106735l(InterfaceC46494q0.a aVar, List list, Throwable th4) {
        Intrinsics.checkNotNullParameter(th4, "<unused var>");
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m106736o(InterfaceC46494q0.a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m106737q(Function1 function1, Function3 function3, AbstractC76863d response) {
        Intrinsics.checkNotNullParameter(response, "response");
        if (response instanceof AbstractC76863d.Success) {
            function1.invoke(((AbstractC76863d.Success) response).mo240752a());
        } else if (response instanceof AbstractC76863d.Error) {
            AbstractC76863d.Error error = (AbstractC76863d.Error) response;
            function3.invoke(error.mo240752a(), error.m240754c(), error.getThrowable());
        }
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: d */
    public abstract InterfaceC46494q0<D> mo106738d(@NotNull T value, @NotNull ContextInput context);

    /* renamed from: e */
    public final void m106739e(UniversalProfileAccountTakeOverWidget universalProfileAccountTakeOverWidget) {
        UniversalProfileAccountTakeOverWidget.OnUniversalProfileAccountTakeOverCsrfWidget onUniversalProfileAccountTakeOverCsrfWidget;
        this.csrfToken = (universalProfileAccountTakeOverWidget == null || (onUniversalProfileAccountTakeOverCsrfWidget = universalProfileAccountTakeOverWidget.getOnUniversalProfileAccountTakeOverCsrfWidget()) == null) ? null : onUniversalProfileAccountTakeOverCsrfWidget.getContent();
    }

    @NotNull
    /* renamed from: f */
    public final InterfaceC5597e0<String> m106740f() {
        return this.errorMessageFlow;
    }

    @NotNull
    /* renamed from: g */
    public final AbstractC46506w0<UniversalProfileClientInfoInput> m106741g() {
        return AbstractC46506w0.INSTANCE.m146519c(new UniversalProfileClientInfoInput(null, ot4.f197256g, 1, null));
    }

    @NotNull
    /* renamed from: h */
    public final List<AbstractC45507q<? extends AbstractC45496f0>> m106742h() {
        return this.sections;
    }

    @NotNull
    /* renamed from: i */
    public final UniversalProfileContextInput m106743i(@NotNull pw4 informationFormType) {
        Intrinsics.checkNotNullParameter(informationFormType, "informationFormType");
        UniversalProfileContextInput universalProfileContextInput = this.universalProfileContext;
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        return UniversalProfileContextInput.m156402b(universalProfileContextInput, companion.m146518b(C41062e.m123518e(new UniversalProfileAccountTakeOverWidgetRequestInput(companion.m146519c(this.csrfToken), ds4.f190022h))), null, null, null, null, null, null, companion.m146518b(qv4.f198662k), companion.m146518b(informationFormType), null, null, null, null, 7806, null);
    }

    @NotNull
    /* renamed from: j */
    public abstract T mo106744j();

    /* renamed from: k */
    public final boolean m106745k() {
        Iterator<AbstractC45507q<? extends AbstractC45496f0>> it = this.sections.iterator();
        while (it.hasNext()) {
            if (it.next().m143383h()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: m */
    public final void m106746m(@NotNull UniversalProfileErrorResponse error) {
        ContextInput contextInput;
        UniversalProfileErrorSummary universalProfileErrorSummary;
        UniversalProfileErrorSummary.Summary summary;
        UiBanner uiBanner;
        UniversalProfileErrorResponse.AccountTakeOverWidget accountTakeOverWidget;
        Intrinsics.checkNotNullParameter(error, "error");
        List<UniversalProfileErrorResponse.AccountTakeOverWidget> listM231787a = error.m231787a();
        String message = null;
        m106739e((listM231787a == null || (accountTakeOverWidget = (UniversalProfileErrorResponse.AccountTakeOverWidget) CollectionsKt.firstOrNull(listM231787a)) == null) ? null : accountTakeOverWidget.getUniversalProfileAccountTakeOverWidget());
        UniversalProfileErrorResponse.ErrorSummary errorSummary = error.getErrorSummary();
        if (errorSummary != null && (universalProfileErrorSummary = errorSummary.getUniversalProfileErrorSummary()) != null && (summary = universalProfileErrorSummary.getSummary()) != null && (uiBanner = summary.getUiBanner()) != null) {
            message = uiBanner.getMessage();
        }
        if (message != null && !StringsKt.m130339n0(message)) {
            this.errorMessageFlow.setValue(message);
            return;
        }
        List<UniversalProfileErrorResponse.ErrorField> listM231790d = error.m231790d();
        if (listM231790d != null && !listM231790d.isEmpty()) {
            m106749r(error.m231790d());
        } else {
            if (error.m231787a() == null || (contextInput = this.contextInput) == null) {
                return;
            }
            m106748p(contextInput, this.onSuccess, this.onError);
        }
    }

    /* renamed from: n */
    public final void m106747n(@NotNull UniversalProfileSuccessResponse data, @NotNull InterfaceC35680d handler) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(handler, "handler");
        handler.handle(new InterfaceC35679c.SaveAction(data.getMessage().getToast().getEgdsToast().getText()));
    }

    /* renamed from: p */
    public final void m106748p(@NotNull ContextInput context, @NotNull final Function1<? super D, Unit> onSuccess, @NotNull final Function3<? super D, ? super List<EGError>, ? super Throwable, Unit> onError) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onError, "onError");
        m106750s();
        if (m106745k()) {
            onError.invoke(null, null, InternalValidationException.f45019d);
            return;
        }
        this.contextInput = context;
        this.onSuccess = onSuccess;
        this.onError = onError;
        C0083j.m233s3(this.sharedUIMutationsViewModel, mo106738d(mo106744j(), context), null, new Function1() { // from class: iw1.g
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AbstractC35684h.m106737q(onSuccess, onError, (AbstractC76863d) obj);
            }
        }, 2, null);
    }

    /* renamed from: r */
    public final void m106749r(List<UniversalProfileErrorResponse.ErrorField> errorFields) {
        List<UniversalProfileErrorResponse.ErrorField> list = errorFields;
        LinkedHashMap linkedHashMap = new LinkedHashMap(C41123b.m123969g(C41076s.m123583e(C41064g.m123540y(list, 10)), 16));
        for (UniversalProfileErrorResponse.ErrorField errorField : list) {
            String universalProfileIdentifier = errorField.getUniversalProfileErrorField().getUniversalProfileIdentifier();
            Intrinsics.m123812g(universalProfileIdentifier);
            Pair pairM122991a = TuplesKt.m122991a(universalProfileIdentifier, errorField.getUniversalProfileErrorField().getErrorMessage());
            linkedHashMap.put(pairM122991a.m122970e(), pairM122991a.m122971f());
        }
        Iterator<T> it = this.sections.iterator();
        while (it.hasNext()) {
            ((AbstractC45507q) it.next()).mo143372l(linkedHashMap);
        }
    }

    /* renamed from: s */
    public final void m106750s() {
        Iterator<AbstractC45507q<? extends AbstractC45496f0>> it = this.sections.iterator();
        while (it.hasNext()) {
            it.next().m143390r();
        }
    }
}
