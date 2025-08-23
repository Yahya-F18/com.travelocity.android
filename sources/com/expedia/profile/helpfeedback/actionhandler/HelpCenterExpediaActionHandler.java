package com.expedia.profile.helpfeedback.actionhandler;

import android.content.Intent;
import kotlin.C33747p;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import l72.InterfaceC43219h;
import l72.InterfaceC43220i;
import org.jetbrains.annotations.NotNull;

/* compiled from: HelpCenterExpediaActionHandler.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001R\u001e\u0010\u0007\u001a\u0004\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0003\u0010\u0004\"\u0004\b\u0005\u0010\u0006R$\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR*\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\t\u0018\u00010\u000f8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/profile/helpfeedback/actionhandler/HelpCenterExpediaActionHandler;", "Ll72/i;", "Li7/p;", "getNavController", "()Li7/p;", "setNavController", "(Li7/p;)V", "navController", "Lkotlin/Function0;", "", "getBackCallback", "()Lkotlin/jvm/functions/Function0;", "setBackCallback", "(Lkotlin/jvm/functions/Function0;)V", "backCallback", "Lkotlin/Function1;", "Landroid/content/Intent;", "getOpenIntent", "()Lkotlin/jvm/functions/Function1;", "setOpenIntent", "(Lkotlin/jvm/functions/Function1;)V", "openIntent", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public interface HelpCenterExpediaActionHandler extends InterfaceC43220i {
    Function0<Unit> getBackCallback();

    C33747p getNavController();

    Function1<Intent, Unit> getOpenIntent();

    @Override // l72.InterfaceC43220i
    /* synthetic */ void handle(@NotNull InterfaceC43219h interfaceC43219h);

    void setBackCallback(Function0<Unit> function0);

    void setNavController(C33747p c33747p);

    void setOpenIntent(Function1<? super Intent, Unit> function1);
}
