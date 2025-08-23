package com.expedia.profile.helpfeedback.actionhandler;

import kotlin.C33747p;
import kotlin.InterfaceC88686p0;
import kotlin.InterfaceC88689q0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* compiled from: HelpFeedbackActionHandler.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\f\bf\u0018\u00002\u00020\u0001R\u001e\u0010\u0007\u001a\u0004\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0003\u0010\u0004\"\u0004\b\u0005\u0010\u0006R$\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR$\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u000f\u0010\u000b\"\u0004\b\u0010\u0010\rR*\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\t\u0018\u00010\u00128&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R*\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\t\u0018\u00010\u00128&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0019\u0010\u0015\"\u0004\b\u001a\u0010\u0017R*\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\t\u0018\u00010\u00128&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u001c\u0010\u0015\"\u0004\b\u001d\u0010\u0017¨\u0006\u001f"}, m122960d2 = {"Lcom/expedia/profile/helpfeedback/actionhandler/HelpFeedbackActionHandler;", "Lzv1/q0;", "Li7/p;", "getNavController", "()Li7/p;", "setNavController", "(Li7/p;)V", "navController", "Lkotlin/Function0;", "", "getBackCallback", "()Lkotlin/jvm/functions/Function0;", "setBackCallback", "(Lkotlin/jvm/functions/Function0;)V", "backCallback", "getOpenPlayStore", "setOpenPlayStore", "openPlayStore", "Lkotlin/Function1;", "", "getOpenCallIntent", "()Lkotlin/jvm/functions/Function1;", "setOpenCallIntent", "(Lkotlin/jvm/functions/Function1;)V", "openCallIntent", "getOpenVacIntent", "setOpenVacIntent", "openVacIntent", "getOpenWebView", "setOpenWebView", "openWebView", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public interface HelpFeedbackActionHandler extends InterfaceC88689q0 {
    Function0<Unit> getBackCallback();

    C33747p getNavController();

    Function1<String, Unit> getOpenCallIntent();

    Function0<Unit> getOpenPlayStore();

    Function1<String, Unit> getOpenVacIntent();

    Function1<String, Unit> getOpenWebView();

    @Override // kotlin.InterfaceC88689q0
    /* synthetic */ void handle(@NotNull InterfaceC88686p0 interfaceC88686p0);

    void setBackCallback(Function0<Unit> function0);

    void setNavController(C33747p c33747p);

    void setOpenCallIntent(Function1<? super String, Unit> function1);

    void setOpenPlayStore(Function0<Unit> function0);

    void setOpenVacIntent(Function1<? super String, Unit> function1);

    void setOpenWebView(Function1<? super String, Unit> function1);
}
