package com.expedia.profile.typeahead;

import com.expedia.bookings.androidcommon.typeahead.TypeAheadFragmentViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: NoOpTypeAheadFragmentViewModel.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u000bH\u0016J\b\u0010\f\u001a\u00020\tH\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\r"}, m122960d2 = {"Lcom/expedia/profile/typeahead/NoOpTypeAheadFragmentViewModel;", "Lcom/expedia/bookings/androidcommon/typeahead/TypeAheadFragmentViewModel;", "adapter", "Lcom/expedia/profile/typeahead/FlightPreferenceSuggestionAdapter;", "<init>", "(Lcom/expedia/profile/typeahead/FlightPreferenceSuggestionAdapter;)V", "getAdapter", "()Lcom/expedia/profile/typeahead/FlightPreferenceSuggestionAdapter;", "setSubmitCompletion", "", "completion", "Lkotlin/Function0;", "onDestroy", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class NoOpTypeAheadFragmentViewModel implements TypeAheadFragmentViewModel {
    public static final int $stable = 8;

    @NotNull
    private final FlightPreferenceSuggestionAdapter adapter;

    public NoOpTypeAheadFragmentViewModel(@NotNull FlightPreferenceSuggestionAdapter adapter) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        this.adapter = adapter;
    }

    @Override // com.expedia.bookings.androidcommon.typeahead.TypeAheadFragmentViewModel
    public void setSubmitCompletion(@NotNull Function0<Unit> completion) {
        Intrinsics.checkNotNullParameter(completion, "completion");
    }

    @Override // com.expedia.bookings.androidcommon.typeahead.TypeAheadFragmentViewModel
    @NotNull
    public FlightPreferenceSuggestionAdapter getAdapter() {
        return this.adapter;
    }

    @Override // com.expedia.bookings.androidcommon.typeahead.TypeAheadFragmentViewModel
    public void onDestroy() {
    }
}
