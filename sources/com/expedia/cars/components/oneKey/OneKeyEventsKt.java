package com.expedia.cars.components.oneKey;

import android.content.Context;
import com.expedia.bookings.androidcommon.signin.AccountTab;
import com.expedia.cars.components.oneKey.OneKeyEvents;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: OneKeyEvents.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\u001a8\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0018\u0010\u0003\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u00042\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010\b¨\u0006\n"}, m122960d2 = {"handleAction", "", "Lcom/expedia/cars/components/oneKey/OneKeyEvents;", "navigateToLogin", "Lkotlin/Function2;", "Landroid/content/Context;", "Lcom/expedia/bookings/androidcommon/signin/AccountTab;", "updateState", "Lkotlin/Function1;", "", "cars_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class OneKeyEventsKt {
    public static final void handleAction(@NotNull OneKeyEvents oneKeyEvents, @NotNull Function2<? super Context, ? super AccountTab, Unit> navigateToLogin, @NotNull Function1<? super Boolean, Unit> updateState) {
        Intrinsics.checkNotNullParameter(oneKeyEvents, "<this>");
        Intrinsics.checkNotNullParameter(navigateToLogin, "navigateToLogin");
        Intrinsics.checkNotNullParameter(updateState, "updateState");
        if (!(oneKeyEvents instanceof OneKeyEvents.OneKeyAction)) {
            if (!(oneKeyEvents instanceof OneKeyEvents.UpdateOneKeyStatus)) {
                throw new NoWhenBranchMatchedException();
            }
            updateState.invoke(Boolean.valueOf(((OneKeyEvents.UpdateOneKeyStatus) oneKeyEvents).getShowOneKey()));
            return;
        }
        OneKeyEvents.OneKeyAction oneKeyAction = (OneKeyEvents.OneKeyAction) oneKeyEvents;
        String value = oneKeyAction.getLinkAction().getResource().getValue();
        AccountTab accountTab = null;
        if (StringsKt.m130301U(value, "/signin", false, 2, null) || StringsKt.m130301U(value, "/login", false, 2, null)) {
            accountTab = AccountTab.SIGN_IN;
        } else if (StringsKt.m130301U(value, "/signup", false, 2, null) || StringsKt.m130301U(value, "/createaccount", false, 2, null)) {
            accountTab = AccountTab.CREATE_ACCOUNT;
        }
        Context context = oneKeyAction.getContext();
        if (context == null || accountTab == null) {
            return;
        }
        navigateToLogin.invoke(context, accountTab);
    }
}
