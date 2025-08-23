package com.expedia.bookings.androidcommon.action;

import android.content.Context;
import com.expedia.bookings.androidcommon.extensions.BoolExtensionsKt;
import java.util.Map;
import kotlin.C33747p;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGActionHandler.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\"\b\u0007\u0012\u0017\u0010\u0005\u001a\u0013\u0012\u0004\u0012\u00020\u0003\u0012\t\u0012\u00070\u0001¢\u0006\u0002\b\u00040\u0002¢\u0006\u0004\b\u0006\u0010\u0007J5\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R%\u0010\u0005\u001a\u0013\u0012\u0004\u0012\u00020\u0003\u0012\t\u0012\u00070\u0001¢\u0006\u0002\b\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/action/EGActionHandlerImpl;", "Lcom/expedia/bookings/androidcommon/action/EGActionHandler;", "", "", "Lkotlin/jvm/JvmSuppressWildcards;", "stringMap", "<init>", "(Ljava/util/Map;)V", "", "action", "Landroid/content/Context;", "context", "Li7/p;", "navController", "additionalContext", "", "handleAction", "(Ljava/lang/Object;Landroid/content/Context;Li7/p;Ljava/lang/Object;)Z", "Ljava/util/Map;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class EGActionHandlerImpl implements EGActionHandler {
    public static final int $stable = 8;

    @NotNull
    private final Map<String, EGActionHandler> stringMap;

    public EGActionHandlerImpl(@NotNull Map<String, EGActionHandler> stringMap) {
        Intrinsics.checkNotNullParameter(stringMap, "stringMap");
        this.stringMap = stringMap;
    }

    @Override // com.expedia.bookings.androidcommon.action.EGActionHandler
    public boolean handleAction(@NotNull Object action, Context context, C33747p navController, Object additionalContext) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (!(action instanceof EGAction)) {
            return false;
        }
        EGActionHandler eGActionHandler = this.stringMap.get(((EGAction) action).getActionTypeId());
        return BoolExtensionsKt.orFalse(eGActionHandler != null ? Boolean.valueOf(eGActionHandler.handleAction(action, context, navController, additionalContext)) : null);
    }
}
