package com.expedia.profile.action.handlers;

import android.annotation.SuppressLint;
import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import com.expedia.bookings.androidcommon.utils.coroutines.CoroutineHelper;
import com.expedia.bookings.data.sdui.SDUIAction;
import com.expedia.bookings.data.sdui.profile.SDUIProfileActions;
import com.expedia.bookings.data.sdui.profile.SDUIProfileLinkTarget;
import com.expedia.bookings.data.sdui.transformer.ActionHandler;
import com.expedia.profile.navigation.SDUIProfileUriIntentFactory;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xv3.AbstractC84087k0;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: LinkActionHandler.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B+\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0001\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0015R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0016R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/profile/action/handlers/LinkActionHandler;", "Lcom/expedia/bookings/data/sdui/transformer/ActionHandler;", "Lcom/expedia/profile/navigation/SDUIProfileUriIntentFactory;", "uriIntentFactory", "Landroidx/appcompat/app/AppCompatActivity;", "activity", "Lcom/expedia/bookings/androidcommon/utils/coroutines/CoroutineHelper;", "coroutineHelper", "Lxv3/k0;", "mainCoroutineDispatcher", "<init>", "(Lcom/expedia/profile/navigation/SDUIProfileUriIntentFactory;Landroidx/appcompat/app/AppCompatActivity;Lcom/expedia/bookings/androidcommon/utils/coroutines/CoroutineHelper;Lxv3/k0;)V", "Lcom/expedia/bookings/data/sdui/profile/SDUIProfileActions$SDUIProfileLinkAction;", "action", "", "handleLinkAction", "(Lcom/expedia/bookings/data/sdui/profile/SDUIProfileActions$SDUIProfileLinkAction;)V", "Lcom/expedia/bookings/data/sdui/SDUIAction;", "handle", "(Lcom/expedia/bookings/data/sdui/SDUIAction;)V", "Lcom/expedia/profile/navigation/SDUIProfileUriIntentFactory;", "Landroidx/appcompat/app/AppCompatActivity;", "Lcom/expedia/bookings/androidcommon/utils/coroutines/CoroutineHelper;", "Lxv3/k0;", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class LinkActionHandler implements ActionHandler {
    public static final int $stable = 8;

    @NotNull
    private final AppCompatActivity activity;

    @NotNull
    private final CoroutineHelper coroutineHelper;

    @NotNull
    private final AbstractC84087k0 mainCoroutineDispatcher;

    @NotNull
    private final SDUIProfileUriIntentFactory uriIntentFactory;

    /* compiled from: LinkActionHandler.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.profile.action.handlers.LinkActionHandler$handleLinkAction$1", m123675f = "LinkActionHandler.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.profile.action.handlers.LinkActionHandler$handleLinkAction$1 */
    public static final class C175181 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Intent $intent;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C175181(Intent intent, Continuation<? super C175181> continuation) {
            super(2, continuation);
            this.$intent = intent;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LinkActionHandler.this.new C175181(this.$intent, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            LinkActionHandler.this.activity.startActivity(this.$intent);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C175181) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public LinkActionHandler(@NotNull SDUIProfileUriIntentFactory uriIntentFactory, @NotNull AppCompatActivity activity, @NotNull CoroutineHelper coroutineHelper, @NotNull AbstractC84087k0 mainCoroutineDispatcher) {
        Intrinsics.checkNotNullParameter(uriIntentFactory, "uriIntentFactory");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(coroutineHelper, "coroutineHelper");
        Intrinsics.checkNotNullParameter(mainCoroutineDispatcher, "mainCoroutineDispatcher");
        this.uriIntentFactory = uriIntentFactory;
        this.activity = activity;
        this.coroutineHelper = coroutineHelper;
        this.mainCoroutineDispatcher = mainCoroutineDispatcher;
    }

    @SuppressLint({"QueryPermissionsNeeded"})
    private final void handleLinkAction(SDUIProfileActions.SDUIProfileLinkAction action) {
        Intent intentCreate = this.uriIntentFactory.create(action.getResource(), action.getTarget() == SDUIProfileLinkTarget.EXTERNAL);
        if ((intentCreate != null ? intentCreate.resolveActivity(this.activity.getPackageManager()) : null) != null) {
            C84086k.m264625d(CoroutineHelper.DefaultImpls.getCoroutineScope$default(this.coroutineHelper, this.mainCoroutineDispatcher, null, 2, null), null, null, new C175181(intentCreate, null), 3, null);
        }
    }

    @Override // com.expedia.bookings.data.sdui.transformer.ActionHandler
    public void handle(@NotNull SDUIAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (action instanceof SDUIProfileActions.SDUIProfileLinkAction) {
            handleLinkAction((SDUIProfileActions.SDUIProfileLinkAction) action);
        }
    }
}
