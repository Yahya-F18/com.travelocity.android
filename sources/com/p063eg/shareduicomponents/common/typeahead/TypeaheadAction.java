package com.p063eg.shareduicomponents.common.typeahead;

import com.p063eg.shareduicomponents.common.typeahead.typeaheadservice.SuggestionV4;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TypeaheadAction.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, m122960d2 = {"Lcom/eg/shareduicomponents/common/typeahead/TypeaheadAction;", "", "<init>", "()V", "ItemClicked", "MyLocationSelected", "RequestDismiss", "MultiItemSelected", "Lcom/eg/shareduicomponents/common/typeahead/TypeaheadAction$ItemClicked;", "Lcom/eg/shareduicomponents/common/typeahead/TypeaheadAction$MultiItemSelected;", "Lcom/eg/shareduicomponents/common/typeahead/TypeaheadAction$MyLocationSelected;", "Lcom/eg/shareduicomponents/common/typeahead/TypeaheadAction$RequestDismiss;", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes18.dex */
public abstract class TypeaheadAction {
    public static final int $stable = 0;

    /* compiled from: TypeaheadAction.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/eg/shareduicomponents/common/typeahead/TypeaheadAction$ItemClicked;", "Lcom/eg/shareduicomponents/common/typeahead/TypeaheadAction;", "selectedSuggestions", "Lcom/eg/shareduicomponents/common/typeahead/typeaheadservice/SuggestionV4;", "<init>", "(Lcom/eg/shareduicomponents/common/typeahead/typeaheadservice/SuggestionV4;)V", "getSelectedSuggestions", "()Lcom/eg/shareduicomponents/common/typeahead/typeaheadservice/SuggestionV4;", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class ItemClicked extends TypeaheadAction {
        public static final int $stable = 8;
        private final SuggestionV4 selectedSuggestions;

        public ItemClicked(SuggestionV4 suggestionV4) {
            super(null);
            this.selectedSuggestions = suggestionV4;
        }

        public final SuggestionV4 getSelectedSuggestions() {
            return this.selectedSuggestions;
        }
    }

    /* compiled from: TypeaheadAction.kt */
    @Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lcom/eg/shareduicomponents/common/typeahead/TypeaheadAction$MultiItemSelected;", "Lcom/eg/shareduicomponents/common/typeahead/TypeaheadAction;", "onDismiss", "", "destinations", "", "Lcom/eg/shareduicomponents/common/typeahead/typeaheadservice/SuggestionV4;", "<init>", "(ZLjava/util/List;)V", "getOnDismiss", "()Z", "getDestinations", "()Ljava/util/List;", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class MultiItemSelected extends TypeaheadAction {
        public static final int $stable = 8;

        @NotNull
        private final List<SuggestionV4> destinations;
        private final boolean onDismiss;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MultiItemSelected(boolean z14, @NotNull List<SuggestionV4> destinations) {
            super(null);
            Intrinsics.checkNotNullParameter(destinations, "destinations");
            this.onDismiss = z14;
            this.destinations = destinations;
        }

        @NotNull
        public final List<SuggestionV4> getDestinations() {
            return this.destinations;
        }

        public final boolean getOnDismiss() {
            return this.onDismiss;
        }
    }

    /* compiled from: TypeaheadAction.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m122960d2 = {"Lcom/eg/shareduicomponents/common/typeahead/TypeaheadAction$MyLocationSelected;", "Lcom/eg/shareduicomponents/common/typeahead/TypeaheadAction;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class MyLocationSelected extends TypeaheadAction {
        public static final int $stable = 0;

        @NotNull
        public static final MyLocationSelected INSTANCE = new MyLocationSelected();

        private MyLocationSelected() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof MyLocationSelected);
        }

        public int hashCode() {
            return -1265901417;
        }

        @NotNull
        public String toString() {
            return "MyLocationSelected";
        }
    }

    /* compiled from: TypeaheadAction.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Lcom/eg/shareduicomponents/common/typeahead/TypeaheadAction$RequestDismiss;", "Lcom/eg/shareduicomponents/common/typeahead/TypeaheadAction;", "isQueryEmpty", "", "<init>", "(Z)V", "()Z", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class RequestDismiss extends TypeaheadAction {
        public static final int $stable = 0;
        private final boolean isQueryEmpty;

        public RequestDismiss(boolean z14) {
            super(null);
            this.isQueryEmpty = z14;
        }

        /* renamed from: isQueryEmpty, reason: from getter */
        public final boolean getIsQueryEmpty() {
            return this.isQueryEmpty;
        }
    }

    public /* synthetic */ TypeaheadAction(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private TypeaheadAction() {
    }
}
