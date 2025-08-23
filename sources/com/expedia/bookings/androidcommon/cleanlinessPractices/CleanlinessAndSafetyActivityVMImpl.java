package com.expedia.bookings.androidcommon.cleanlinessPractices;

import androidx.view.AbstractC4086d1;
import com.expedia.bookings.androidcommon.cleanlinessPractices.recyclerview.CleanlinessAndSafetyAdapter;
import com.expedia.bookings.data.hotels.CleanlinessAndSafetyPractices;
import com.expedia.bookings.data.hotels.CleanlinessSection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CleanlinessAndSafetyActivityVMImpl.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0018\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/cleanlinessPractices/CleanlinessAndSafetyActivityVMImpl;", "Landroidx/lifecycle/d1;", "Lcom/expedia/bookings/androidcommon/cleanlinessPractices/CleanlinessAndSafetyActivityVM;", "Lcom/expedia/bookings/androidcommon/cleanlinessPractices/recyclerview/CleanlinessAndSafetyAdapter;", "adapter", "<init>", "(Lcom/expedia/bookings/androidcommon/cleanlinessPractices/recyclerview/CleanlinessAndSafetyAdapter;)V", "Lcom/expedia/bookings/data/hotels/CleanlinessAndSafetyPractices;", "cleanlinessAndSafetyData", "", "setCleanlinessAndSafetyData", "(Lcom/expedia/bookings/data/hotels/CleanlinessAndSafetyPractices;)V", "Lcom/expedia/bookings/androidcommon/cleanlinessPractices/recyclerview/CleanlinessAndSafetyAdapter;", "getAdapter", "()Lcom/expedia/bookings/androidcommon/cleanlinessPractices/recyclerview/CleanlinessAndSafetyAdapter;", "Lcom/expedia/bookings/data/hotels/CleanlinessAndSafetyPractices;", "", "getToolbarTitle", "()Ljava/lang/String;", "toolbarTitle", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class CleanlinessAndSafetyActivityVMImpl extends AbstractC4086d1 implements CleanlinessAndSafetyActivityVM {
    public static final int $stable = 8;

    @NotNull
    private final CleanlinessAndSafetyAdapter adapter;
    private CleanlinessAndSafetyPractices cleanlinessAndSafetyData;

    public CleanlinessAndSafetyActivityVMImpl(@NotNull CleanlinessAndSafetyAdapter adapter) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        this.adapter = adapter;
    }

    @Override // com.expedia.bookings.androidcommon.cleanlinessPractices.CleanlinessAndSafetyActivityVM
    @NotNull
    public CleanlinessAndSafetyAdapter getAdapter() {
        return this.adapter;
    }

    @Override // com.expedia.bookings.androidcommon.cleanlinessPractices.CleanlinessAndSafetyActivityVM
    @NotNull
    public String getToolbarTitle() {
        CleanlinessAndSafetyPractices cleanlinessAndSafetyPractices = this.cleanlinessAndSafetyData;
        String title = cleanlinessAndSafetyPractices != null ? cleanlinessAndSafetyPractices.getTitle() : null;
        return title == null ? "" : title;
    }

    @Override // com.expedia.bookings.androidcommon.cleanlinessPractices.CleanlinessAndSafetyActivityVM
    public void setCleanlinessAndSafetyData(CleanlinessAndSafetyPractices cleanlinessAndSafetyData) {
        this.cleanlinessAndSafetyData = cleanlinessAndSafetyData;
        CleanlinessAndSafetyAdapter adapter = getAdapter();
        List<CleanlinessSection> cleanlinessSections = cleanlinessAndSafetyData != null ? cleanlinessAndSafetyData.getCleanlinessSections() : null;
        if (cleanlinessSections == null) {
            cleanlinessSections = C41063f.m123527n();
        }
        adapter.setData(cleanlinessSections);
    }
}
