package com.expedia.bookings.launch.profilecompleteness;

import a03.C0083j;
import com.expedia.profile.dashboard.UniversalProfileContextProvider;
import cy.UniversalProfileCompletenessMutation;
import ge.EgdsToast;
import java.util.Map;
import ke.UiBanner;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41077t;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.UniversalProfileAccountTakeOverWidgetRequestInput;
import md0.UniversalProfileContextInput;
import md0.ku4;
import md0.zt4;
import org.jetbrains.annotations.NotNull;
import tm.UniversalProfileErrorResponse;
import tm.UniversalProfileErrorSummary;
import tm.UniversalProfileSuccessResponse;
import tz2.InterfaceC74589u;
import uz2.AbstractC76863d;
import yz2.EnumC86408b;
import yz2.SystemEvent;

/* compiled from: ProfileCompletenessMutationService.kt */
@kotlin.Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ#\u0010\u0012\u001a\u00020\u00112\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J=\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00142\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00110\u00162\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00110\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001cR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001dR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001eR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001f¨\u0006 "}, m122960d2 = {"Lcom/expedia/bookings/launch/profilecompleteness/ProfileCompletenessMutationService;", "", "La03/j;", "viewModel", "Lmd0/u40;", "contextInput", "Lcom/expedia/profile/dashboard/UniversalProfileContextProvider;", "upContextProvider", "Ltz2/u;", "telemetryProvider", "Lcom/expedia/bookings/launch/profilecompleteness/ProfileCompletenessDialogViewModel;", "profileCompletenessDialogViewModel", "<init>", "(La03/j;Lmd0/u40;Lcom/expedia/profile/dashboard/UniversalProfileContextProvider;Ltz2/u;Lcom/expedia/bookings/launch/profilecompleteness/ProfileCompletenessDialogViewModel;)V", "", "", "data", "", "logError", "(Ljava/util/Map;)V", "Lmd0/cs4;", "accountTakeOverWidgetRequestInput", "Lkotlin/Function1;", "onError", "onSuccess", "submitOperation", "(Lmd0/cs4;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "La03/j;", "Lmd0/u40;", "Lcom/expedia/profile/dashboard/UniversalProfileContextProvider;", "Ltz2/u;", "Lcom/expedia/bookings/launch/profilecompleteness/ProfileCompletenessDialogViewModel;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class ProfileCompletenessMutationService {
    public static final int $stable = 8;

    @NotNull
    private final ContextInput contextInput;

    @NotNull
    private final ProfileCompletenessDialogViewModel profileCompletenessDialogViewModel;

    @NotNull
    private final InterfaceC74589u telemetryProvider;

    @NotNull
    private final UniversalProfileContextProvider upContextProvider;

    @NotNull
    private final C0083j viewModel;

    public ProfileCompletenessMutationService(@NotNull C0083j viewModel, @NotNull ContextInput contextInput, @NotNull UniversalProfileContextProvider upContextProvider, @NotNull InterfaceC74589u telemetryProvider, @NotNull ProfileCompletenessDialogViewModel profileCompletenessDialogViewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(contextInput, "contextInput");
        Intrinsics.checkNotNullParameter(upContextProvider, "upContextProvider");
        Intrinsics.checkNotNullParameter(telemetryProvider, "telemetryProvider");
        Intrinsics.checkNotNullParameter(profileCompletenessDialogViewModel, "profileCompletenessDialogViewModel");
        this.viewModel = viewModel;
        this.contextInput = contextInput;
        this.upContextProvider = upContextProvider;
        this.telemetryProvider = telemetryProvider;
        this.profileCompletenessDialogViewModel = profileCompletenessDialogViewModel;
    }

    private final void logError(Map<String, String> data) {
        InterfaceC74589u.a.m234666c(this.telemetryProvider, new SystemEvent("ProfileCompletenessMutation", EnumC86408b.f356602g), data, null, null, 12, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit submitOperation$lambda$0(ProfileCompletenessMutationService profileCompletenessMutationService, Function1 function1, Function1 function12, AbstractC76863d response) {
        UniversalProfileSuccessResponse.Message message;
        UniversalProfileSuccessResponse.Toast toast;
        EgdsToast egdsToast;
        String text;
        UniversalProfileErrorResponse.ErrorSummary errorSummary;
        UniversalProfileErrorSummary universalProfileErrorSummary;
        UniversalProfileErrorSummary.Summary summary;
        UiBanner uiBanner;
        String message2;
        Intrinsics.checkNotNullParameter(response, "response");
        String str = "";
        if (response instanceof AbstractC76863d.Error) {
            profileCompletenessMutationService.logError(C41077t.m123594n(TuplesKt.m122991a("egResult", "error"), TuplesKt.m122991a("errorMessage", "UniversalProfileCompletenessMutation error")));
            function1.invoke("");
            profileCompletenessMutationService.profileCompletenessDialogViewModel.trackFailedMutation();
        } else if (!(response instanceof AbstractC76863d.Loading)) {
            if (!(response instanceof AbstractC76863d.Success)) {
                throw new NoWhenBranchMatchedException();
            }
            UniversalProfileCompletenessMutation.CompletenessModule completenessModule = ((UniversalProfileCompletenessMutation.Data) ((AbstractC76863d.Success) response).mo240752a()).getEditUniversalProfile().getCompletenessModule();
            if (completenessModule.getUniversalProfileErrorResponse() != null) {
                UniversalProfileErrorResponse universalProfileErrorResponse = completenessModule.getUniversalProfileErrorResponse();
                if (universalProfileErrorResponse != null && (errorSummary = universalProfileErrorResponse.getErrorSummary()) != null && (universalProfileErrorSummary = errorSummary.getUniversalProfileErrorSummary()) != null && (summary = universalProfileErrorSummary.getSummary()) != null && (uiBanner = summary.getUiBanner()) != null && (message2 = uiBanner.getMessage()) != null) {
                    str = message2;
                }
                profileCompletenessMutationService.logError(C41077t.m123594n(TuplesKt.m122991a("egResult", "error"), TuplesKt.m122991a("errorMessage", str)));
                function1.invoke(str);
                profileCompletenessMutationService.profileCompletenessDialogViewModel.trackFailedMutation();
            } else if (completenessModule.getUniversalProfileSuccessResponse() != null) {
                UniversalProfileSuccessResponse universalProfileSuccessResponse = completenessModule.getUniversalProfileSuccessResponse();
                if (universalProfileSuccessResponse != null && (message = universalProfileSuccessResponse.getMessage()) != null && (toast = message.getToast()) != null && (egdsToast = toast.getEgdsToast()) != null && (text = egdsToast.getText()) != null) {
                    str = text;
                }
                function12.invoke(str);
                profileCompletenessMutationService.profileCompletenessDialogViewModel.trackSuccessfulMutation();
            }
        }
        return Unit.f159932a;
    }

    public final void submitOperation(@NotNull UniversalProfileAccountTakeOverWidgetRequestInput accountTakeOverWidgetRequestInput, @NotNull final Function1<? super String, Unit> onError, @NotNull final Function1<? super String, Unit> onSuccess) {
        Intrinsics.checkNotNullParameter(accountTakeOverWidgetRequestInput, "accountTakeOverWidgetRequestInput");
        Intrinsics.checkNotNullParameter(onError, "onError");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        UniversalProfileContextInput contextInput = this.upContextProvider.getContextInput();
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        C0083j.m233s3(this.viewModel, new UniversalProfileCompletenessMutation(this.contextInput, UniversalProfileContextInput.m156402b(contextInput, companion.m146518b(C41062e.m123518e(accountTakeOverWidgetRequestInput)), null, null, null, companion.m146518b(zt4.f207876h), null, companion.m146518b(ku4.f194607i), null, null, null, null, null, null, 8110, null), this.upContextProvider.getClientInfoInput()), null, new Function1() { // from class: com.expedia.bookings.launch.profilecompleteness.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ProfileCompletenessMutationService.submitOperation$lambda$0(this.f48698d, onError, onSuccess, (AbstractC76863d) obj);
            }
        }, 2, null);
    }
}
