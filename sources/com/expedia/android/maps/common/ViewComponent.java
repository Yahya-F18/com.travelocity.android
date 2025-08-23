package com.expedia.android.maps.common;

import com.expedia.android.maps.BuildConfig;
import com.expedia.android.maps.common.Action;
import kotlin.Metadata;

/* compiled from: ViewComponent.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b`\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003R \u0010\u0004\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0005X¦\u000e¢\u0006\f\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lcom/expedia/android/maps/common/ViewComponent;", "A", "Lcom/expedia/android/maps/common/Action;", "", "actionHandler", "Lcom/expedia/android/maps/common/ActionHandler;", "getActionHandler", "()Lcom/expedia/android/maps/common/ActionHandler;", "setActionHandler", "(Lcom/expedia/android/maps/common/ActionHandler;)V", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface ViewComponent<A extends Action> {
    ActionHandler<A> getActionHandler();

    void setActionHandler(ActionHandler<A> actionHandler);
}
