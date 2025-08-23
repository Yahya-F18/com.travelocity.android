package com.expedia.profile.action.handlers;

import aw3.InterfaceC5604i;
import com.expedia.account.presenter.Presenter;
import com.expedia.bookings.apollographql.type.GraphQLPairInput;
import com.expedia.bookings.data.sdui.SDUIAction;
import com.expedia.bookings.data.sdui.SDUIAnalytics;
import com.expedia.bookings.data.sdui.profile.SDUIProfileActions;
import com.expedia.bookings.data.sdui.transformer.ActionHandler;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.profile.analytics.ProfileAnalyticsLogger;
import com.expedia.profile.personalinfo.GQLFragmentCollector;
import com.expedia.profile.personalinfo.GQLFragmentSubmitSource;
import com.expedia.profile.utils.AnalyticsHolder;
import com.expedia.profile.utils.InputHolder;
import du3.C23268a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: FormSubmitActionHandler.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0010\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0013H\u0002J\u001c\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u0015H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/profile/action/handlers/FormSubmitActionHandler;", "Lcom/expedia/bookings/data/sdui/transformer/ActionHandler;", "inputHolder", "Lcom/expedia/profile/utils/InputHolder;", "fragmentCollector", "Lcom/expedia/profile/personalinfo/GQLFragmentCollector;", "fragmentSource", "Lcom/expedia/profile/personalinfo/GQLFragmentSubmitSource;", "analyticsHolder", "Lcom/expedia/profile/utils/AnalyticsHolder;", "analyticsLogger", "Lcom/expedia/profile/analytics/ProfileAnalyticsLogger;", "<init>", "(Lcom/expedia/profile/utils/InputHolder;Lcom/expedia/profile/personalinfo/GQLFragmentCollector;Lcom/expedia/profile/personalinfo/GQLFragmentSubmitSource;Lcom/expedia/profile/utils/AnalyticsHolder;Lcom/expedia/profile/analytics/ProfileAnalyticsLogger;)V", "handle", "", "action", "Lcom/expedia/bookings/data/sdui/SDUIAction;", "handleFormSubmit", "Lcom/expedia/bookings/data/sdui/profile/SDUIProfileActions$SDUIProfileFormSubmitAction;", "getInputs", "", "Lcom/expedia/bookings/apollographql/type/GraphQLPairInput;", "inputIds", "", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class FormSubmitActionHandler implements ActionHandler {
    public static final int $stable = 8;

    @NotNull
    private final AnalyticsHolder analyticsHolder;

    @NotNull
    private final ProfileAnalyticsLogger analyticsLogger;

    @NotNull
    private final GQLFragmentCollector fragmentCollector;

    @NotNull
    private final GQLFragmentSubmitSource fragmentSource;

    @NotNull
    private final InputHolder inputHolder;

    /* compiled from: FormSubmitActionHandler.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Law3/i;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Lma/m0;", "<anonymous>", "()Law3/i;"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.profile.action.handlers.FormSubmitActionHandler$handleFormSubmit$2", m123675f = "FormSubmitActionHandler.kt", m123676l = {Presenter.FLAG_SKIP_ANIMATION_TIME}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.profile.action.handlers.FormSubmitActionHandler$handleFormSubmit$2 */
    public static final class C175172 extends SuspendLambda implements Function1<Continuation<? super InterfaceC5604i<? extends EGResult<? extends InterfaceC46486m0>>>, Object> {
        final /* synthetic */ SDUIProfileActions.SDUIProfileFormSubmitAction $action;
        final /* synthetic */ List<GraphQLPairInput> $graphQLPairInputs;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C175172(SDUIProfileActions.SDUIProfileFormSubmitAction sDUIProfileFormSubmitAction, List<GraphQLPairInput> list, Continuation<? super C175172> continuation) {
            super(1, continuation);
            this.$action = sDUIProfileFormSubmitAction;
            this.$graphQLPairInputs = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return FormSubmitActionHandler.this.new C175172(this.$action, this.$graphQLPairInputs, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 != 0) {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                return obj;
            }
            ResultKt.m122984b(obj);
            GQLFragmentSubmitSource gQLFragmentSubmitSource = FormSubmitActionHandler.this.fragmentSource;
            String actionContext = this.$action.getActionContext();
            List<GraphQLPairInput> list = this.$graphQLPairInputs;
            this.label = 1;
            Object objPerformSubmitAndGetComponent = gQLFragmentSubmitSource.performSubmitAndGetComponent(actionContext, list, this);
            return objPerformSubmitAndGetComponent == objM68194g ? objM68194g : objPerformSubmitAndGetComponent;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super InterfaceC5604i<? extends EGResult<? extends InterfaceC46486m0>>> continuation) {
            return ((C175172) create(continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public FormSubmitActionHandler(@NotNull InputHolder inputHolder, @NotNull GQLFragmentCollector fragmentCollector, @NotNull GQLFragmentSubmitSource fragmentSource, @NotNull AnalyticsHolder analyticsHolder, @NotNull ProfileAnalyticsLogger analyticsLogger) {
        Intrinsics.checkNotNullParameter(inputHolder, "inputHolder");
        Intrinsics.checkNotNullParameter(fragmentCollector, "fragmentCollector");
        Intrinsics.checkNotNullParameter(fragmentSource, "fragmentSource");
        Intrinsics.checkNotNullParameter(analyticsHolder, "analyticsHolder");
        Intrinsics.checkNotNullParameter(analyticsLogger, "analyticsLogger");
        this.inputHolder = inputHolder;
        this.fragmentCollector = fragmentCollector;
        this.fragmentSource = fragmentSource;
        this.analyticsHolder = analyticsHolder;
        this.analyticsLogger = analyticsLogger;
    }

    private final List<GraphQLPairInput> getInputs(List<String> inputIds) {
        ArrayList arrayList = new ArrayList();
        for (String str : inputIds) {
            String input = this.inputHolder.getInput(str);
            if (input != null) {
                arrayList.add(new GraphQLPairInput(str, input));
            }
        }
        return arrayList;
    }

    private final void handleFormSubmit(SDUIProfileActions.SDUIProfileFormSubmitAction action) {
        Iterator<T> it = this.analyticsHolder.getAnalytics().iterator();
        while (it.hasNext()) {
            this.analyticsLogger.logEvent((SDUIAnalytics) it.next());
        }
        this.fragmentCollector.collect(new C175172(action, getInputs(action.getInputIds()), null));
    }

    @Override // com.expedia.bookings.data.sdui.transformer.ActionHandler
    public void handle(@NotNull SDUIAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (action instanceof SDUIProfileActions.SDUIProfileFormSubmitAction) {
            handleFormSubmit((SDUIProfileActions.SDUIProfileFormSubmitAction) action);
        }
    }
}
