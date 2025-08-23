package com.expedia.bookings.androidcommon.cleanlinessPractices;

import com.expedia.bookings.androidcommon.cleanlinessPractices.recyclerview.CleanlinessAndSafetyAdapter;
import com.expedia.bookings.data.hotels.CleanlinessAndSafetyPractices;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: CleanlinessAndSafetyActivityVM.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/cleanlinessPractices/CleanlinessAndSafetyActivityVM;", "", "adapter", "Lcom/expedia/bookings/androidcommon/cleanlinessPractices/recyclerview/CleanlinessAndSafetyAdapter;", "getAdapter", "()Lcom/expedia/bookings/androidcommon/cleanlinessPractices/recyclerview/CleanlinessAndSafetyAdapter;", "toolbarTitle", "", "getToolbarTitle", "()Ljava/lang/String;", "setCleanlinessAndSafetyData", "", "cleanlinessAndSafetyData", "Lcom/expedia/bookings/data/hotels/CleanlinessAndSafetyPractices;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface CleanlinessAndSafetyActivityVM {
    @NotNull
    CleanlinessAndSafetyAdapter getAdapter();

    @NotNull
    String getToolbarTitle();

    void setCleanlinessAndSafetyData(CleanlinessAndSafetyPractices cleanlinessAndSafetyData);
}
