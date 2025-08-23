package com.expedia.bookings.androidcommon.travelerselector.utils;

import com.expedia.bookings.androidcommon.travelerselector.datamodels.TravelerSelectionInfo;
import com.expedia.bookings.androidcommon.travelerselector.eventListeners.DoneButtonClickListener;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TravelerSelectorFactory.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: com.expedia.bookings.androidcommon.travelerselector.utils.TravelerSelectorFactoryImpl$sam$com_expedia_bookings_androidcommon_travelerselector_eventListeners_DoneButtonClickListener$0 */
/* loaded from: classes3.dex */
public final class C10624xde38b777 implements DoneButtonClickListener, FunctionAdapter {
    private final /* synthetic */ Function1 function;

    public C10624xde38b777(Function1 function) {
        Intrinsics.checkNotNullParameter(function, "function");
        this.function = function;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof DoneButtonClickListener) && (obj instanceof FunctionAdapter)) {
            return Intrinsics.m123810e(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
        }
        return false;
    }

    @Override // kotlin.jvm.internal.FunctionAdapter
    @NotNull
    public final Function<?> getFunctionDelegate() {
        return this.function;
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }

    @Override // com.expedia.bookings.androidcommon.travelerselector.eventListeners.DoneButtonClickListener
    public final /* synthetic */ void onDoneClick(TravelerSelectionInfo travelerSelectionInfo) {
        this.function.invoke(travelerSelectionInfo);
    }
}
