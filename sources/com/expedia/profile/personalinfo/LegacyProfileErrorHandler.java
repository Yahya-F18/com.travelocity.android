package com.expedia.profile.personalinfo;

import android.accounts.NetworkErrorException;
import androidx.fragment.app.FragmentManager;
import aw3.InterfaceC5604i;
import com.expedia.bookings.androidcommon.utils.coroutines.CoroutineHelper;
import com.expedia.bookings.data.sdui.element.SDUIElement;
import com.expedia.bookings.data.sdui.transformer.SDUIElementConsumer;
import com.expedia.bookings.fragment.PendingPointsDialogFragment;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.bookings.utils.UDSDialogBuilder;
import com.expedia.profile.analytics.ProfileAnalyticsLogger;
import com.expedia.profile.utils.ProfileErrorHandler;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import xv3.AbstractC84087k0;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: LegacyProfileErrorHandler.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 %2\u00020\u0001:\u0001%BC\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\b\u0001\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011JG\u0010\u001c\u001a\u00020\u001b2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122(\u0010\u001a\u001a$\b\u0001\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00180\u00170\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u0015H\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001fR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010 R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010!R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\"R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010#R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010$¨\u0006&"}, m122960d2 = {"Lcom/expedia/profile/personalinfo/LegacyProfileErrorHandler;", "Lcom/expedia/profile/utils/ProfileErrorHandler;", "Lcom/expedia/bookings/utils/UDSDialogBuilder;", "dialogBuilder", "Landroidx/fragment/app/FragmentManager;", "fragmentManager", "Lcom/expedia/bookings/androidcommon/utils/coroutines/CoroutineHelper;", "coroutineHelper", "Lcom/expedia/bookings/data/sdui/transformer/SDUIElementConsumer;", "elementConsumer", "Lxv3/k0;", "ioCoroutineDispatcher", "Lcom/expedia/profile/personalinfo/ProfileErrorScreenBuilder;", "profileErrorScreenBuilder", "Lcom/expedia/profile/analytics/ProfileAnalyticsLogger;", "analyticsLogger", "<init>", "(Lcom/expedia/bookings/utils/UDSDialogBuilder;Landroidx/fragment/app/FragmentManager;Lcom/expedia/bookings/androidcommon/utils/coroutines/CoroutineHelper;Lcom/expedia/bookings/data/sdui/transformer/SDUIElementConsumer;Lxv3/k0;Lcom/expedia/profile/personalinfo/ProfileErrorScreenBuilder;Lcom/expedia/profile/analytics/ProfileAnalyticsLogger;)V", "Lcom/expedia/bookings/platformfeatures/result/EGResult$Error;", "Lma/m0;", "result", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "Law3/i;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "", "call", "", "handleError", "(Lcom/expedia/bookings/platformfeatures/result/EGResult$Error;Lkotlin/jvm/functions/Function1;)V", "Lcom/expedia/bookings/utils/UDSDialogBuilder;", "Landroidx/fragment/app/FragmentManager;", "Lcom/expedia/bookings/androidcommon/utils/coroutines/CoroutineHelper;", "Lcom/expedia/bookings/data/sdui/transformer/SDUIElementConsumer;", "Lxv3/k0;", "Lcom/expedia/profile/personalinfo/ProfileErrorScreenBuilder;", "Lcom/expedia/profile/analytics/ProfileAnalyticsLogger;", "Companion", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class LegacyProfileErrorHandler implements ProfileErrorHandler {

    @NotNull
    public static final String DIALOG_TAG = "PROFILE_DIALOG_TAG";

    @NotNull
    private final ProfileAnalyticsLogger analyticsLogger;

    @NotNull
    private final CoroutineHelper coroutineHelper;

    @NotNull
    private final UDSDialogBuilder dialogBuilder;

    @NotNull
    private final SDUIElementConsumer elementConsumer;

    @NotNull
    private final FragmentManager fragmentManager;

    @NotNull
    private final AbstractC84087k0 ioCoroutineDispatcher;

    @NotNull
    private final ProfileErrorScreenBuilder profileErrorScreenBuilder;
    public static final int $stable = 8;

    /* compiled from: LegacyProfileErrorHandler.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.profile.personalinfo.LegacyProfileErrorHandler$handleError$1", m123675f = "LegacyProfileErrorHandler.kt", m123676l = {PendingPointsDialogFragment.CRUISE_DAYS}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.profile.personalinfo.LegacyProfileErrorHandler$handleError$1 */
    public static final class C177131 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ SDUIElement $container;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C177131(SDUIElement sDUIElement, Continuation<? super C177131> continuation) {
            super(2, continuation);
            this.$container = sDUIElement;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LegacyProfileErrorHandler.this.new C177131(this.$container, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                SDUIElementConsumer sDUIElementConsumer = LegacyProfileErrorHandler.this.elementConsumer;
                SDUIElement sDUIElement = this.$container;
                this.label = 1;
                if (sDUIElementConsumer.handle(sDUIElement, this) == objM68194g) {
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
            return ((C177131) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public LegacyProfileErrorHandler(@NotNull UDSDialogBuilder dialogBuilder, @NotNull FragmentManager fragmentManager, @NotNull CoroutineHelper coroutineHelper, @NotNull SDUIElementConsumer elementConsumer, @NotNull AbstractC84087k0 ioCoroutineDispatcher, @NotNull ProfileErrorScreenBuilder profileErrorScreenBuilder, @NotNull ProfileAnalyticsLogger analyticsLogger) {
        Intrinsics.checkNotNullParameter(dialogBuilder, "dialogBuilder");
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Intrinsics.checkNotNullParameter(coroutineHelper, "coroutineHelper");
        Intrinsics.checkNotNullParameter(elementConsumer, "elementConsumer");
        Intrinsics.checkNotNullParameter(ioCoroutineDispatcher, "ioCoroutineDispatcher");
        Intrinsics.checkNotNullParameter(profileErrorScreenBuilder, "profileErrorScreenBuilder");
        Intrinsics.checkNotNullParameter(analyticsLogger, "analyticsLogger");
        this.dialogBuilder = dialogBuilder;
        this.fragmentManager = fragmentManager;
        this.coroutineHelper = coroutineHelper;
        this.elementConsumer = elementConsumer;
        this.ioCoroutineDispatcher = ioCoroutineDispatcher;
        this.profileErrorScreenBuilder = profileErrorScreenBuilder;
        this.analyticsLogger = analyticsLogger;
    }

    @Override // com.expedia.profile.utils.ProfileErrorHandler
    public void handleError(@NotNull EGResult.Error<? extends InterfaceC46486m0> result, @NotNull Function1<? super Continuation<? super InterfaceC5604i<? extends EGResult<? extends InterfaceC46486m0>>>, ? extends Object> call) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(call, "call");
        this.analyticsLogger.logClientError();
        if (result.getThrowable() instanceof NetworkErrorException) {
            this.dialogBuilder.buildUDSDialog().show(this.fragmentManager, DIALOG_TAG);
        } else {
            C84086k.m264625d(CoroutineHelper.DefaultImpls.getCoroutineScope$default(this.coroutineHelper, this.ioCoroutineDispatcher, null, 2, null), null, null, new C177131(this.profileErrorScreenBuilder.build(), null), 3, null);
        }
    }
}
