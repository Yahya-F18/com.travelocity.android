package com.expedia.bookings.apollographql;

import com.expedia.bookings.apollographql.adapter.HideSearchHistoryMutation_ResponseAdapter;
import com.expedia.bookings.apollographql.adapter.HideSearchHistoryMutation_VariablesAdapter;
import com.expedia.bookings.apollographql.selections.HideSearchHistoryMutationSelections;
import com.expedia.bookings.apollographql.type.ContextInput;
import com.expedia.bookings.apollographql.type.HistoryType;
import com.expedia.bookings.apollographql.type.Mutation;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46494q0;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62145g;

/* compiled from: HideSearchHistoryMutation.kt */
@Metadata(m122959d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\f\b\u0086\b\u0018\u0000 42\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003564B9\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0016\b\u0002\u0010\b\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00060\u0005\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0005¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u000eJ'\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b \u0010!J\u001e\u0010\"\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00060\u0005HÆ\u0003¢\u0006\u0004\b\"\u0010#J\u0018\u0010$\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0005HÆ\u0003¢\u0006\u0004\b$\u0010#JD\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0016\b\u0002\u0010\b\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00060\u00052\u0010\b\u0002\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0005HÆ\u0001¢\u0006\u0004\b%\u0010&J\u0010\u0010'\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b'\u0010\u000eJ\u0010\u0010)\u001a\u00020(HÖ\u0001¢\u0006\u0004\b)\u0010*J\u001a\u0010-\u001a\u00020\u00152\b\u0010,\u001a\u0004\u0018\u00010+HÖ\u0003¢\u0006\u0004\b-\u0010.R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010/\u001a\u0004\b0\u0010!R%\u0010\b\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00060\u00058\u0006¢\u0006\f\n\u0004\b\b\u00101\u001a\u0004\b2\u0010#R\u001f\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00058\u0006¢\u0006\f\n\u0004\b\n\u00101\u001a\u0004\b3\u0010#¨\u00067"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/HideSearchHistoryMutation;", "Lma/q0;", "Lcom/expedia/bookings/apollographql/HideSearchHistoryMutation$Data;", "Lcom/expedia/bookings/apollographql/type/ContextInput;", "context", "Lma/w0;", "", "Lcom/expedia/bookings/apollographql/type/HistoryType;", "historyTypes", "", "interactionId", "<init>", "(Lcom/expedia/bookings/apollographql/type/ContextInput;Lma/w0;Lma/w0;)V", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "component1", "()Lcom/expedia/bookings/apollographql/type/ContextInput;", "component2", "()Lma/w0;", "component3", "copy", "(Lcom/expedia/bookings/apollographql/type/ContextInput;Lma/w0;Lma/w0;)Lcom/expedia/bookings/apollographql/HideSearchHistoryMutation;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/expedia/bookings/apollographql/type/ContextInput;", "getContext", "Lma/w0;", "getHistoryTypes", "getInteractionId", "Companion", "Data", "HideSearchHistory", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class HideSearchHistoryMutation implements InterfaceC46494q0<Data> {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String OPERATION_ID = "059ea5c7caaf3e28c4c755e46ece57550c9d13a324c95397e38ef19619de5748";

    @NotNull
    public static final String OPERATION_NAME = "hideSearchHistory";

    @NotNull
    private final ContextInput context;

    @NotNull
    private final AbstractC46506w0<List<HistoryType>> historyTypes;

    @NotNull
    private final AbstractC46506w0<String> interactionId;

    /* compiled from: HideSearchHistoryMutation.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/HideSearchHistoryMutation$Companion;", "", "<init>", "()V", "OPERATION_ID", "", "OPERATION_DOCUMENT", "getOPERATION_DOCUMENT", "()Ljava/lang/String;", "OPERATION_NAME", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final String getOPERATION_DOCUMENT() {
            return "mutation hideSearchHistory($context: ContextInput!, $historyTypes: [HistoryType!], $interactionId: String) { hideSearchHistory(context: $context, historyTypes: $historyTypes, interactionId: $interactionId) { message } }";
        }

        private Companion() {
        }
    }

    /* compiled from: HideSearchHistoryMutation.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/HideSearchHistoryMutation$HideSearchHistory;", "", GrowthMobileProviderImpl.MESSAGE, "", "<init>", "(Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class HideSearchHistory {
        private final String message;

        public HideSearchHistory(String str) {
            this.message = str;
        }

        public static /* synthetic */ HideSearchHistory copy$default(HideSearchHistory hideSearchHistory, String str, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = hideSearchHistory.message;
            }
            return hideSearchHistory.copy(str);
        }

        /* renamed from: component1, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        @NotNull
        public final HideSearchHistory copy(String message) {
            return new HideSearchHistory(message);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof HideSearchHistory) && Intrinsics.m123810e(this.message, ((HideSearchHistory) other).message);
        }

        public final String getMessage() {
            return this.message;
        }

        public int hashCode() {
            String str = this.message;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        @NotNull
        public String toString() {
            return "HideSearchHistory(message=" + this.message + ")";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public HideSearchHistoryMutation(@NotNull ContextInput context, @NotNull AbstractC46506w0<? extends List<? extends HistoryType>> historyTypes, @NotNull AbstractC46506w0<String> interactionId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(historyTypes, "historyTypes");
        Intrinsics.checkNotNullParameter(interactionId, "interactionId");
        this.context = context;
        this.historyTypes = historyTypes;
        this.interactionId = interactionId;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ HideSearchHistoryMutation copy$default(HideSearchHistoryMutation hideSearchHistoryMutation, ContextInput contextInput, AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            contextInput = hideSearchHistoryMutation.context;
        }
        if ((i14 & 2) != 0) {
            abstractC46506w0 = hideSearchHistoryMutation.historyTypes;
        }
        if ((i14 & 4) != 0) {
            abstractC46506w02 = hideSearchHistoryMutation.interactionId;
        }
        return hideSearchHistoryMutation.copy(contextInput, abstractC46506w0, abstractC46506w02);
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(HideSearchHistoryMutation_ResponseAdapter.Data.INSTANCE, false, 1, null);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @NotNull
    public final AbstractC46506w0<List<HistoryType>> component2() {
        return this.historyTypes;
    }

    @NotNull
    public final AbstractC46506w0<String> component3() {
        return this.interactionId;
    }

    @NotNull
    public final HideSearchHistoryMutation copy(@NotNull ContextInput context, @NotNull AbstractC46506w0<? extends List<? extends HistoryType>> historyTypes, @NotNull AbstractC46506w0<String> interactionId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(historyTypes, "historyTypes");
        Intrinsics.checkNotNullParameter(interactionId, "interactionId");
        return new HideSearchHistoryMutation(context, historyTypes, interactionId);
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.getOPERATION_DOCUMENT();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HideSearchHistoryMutation)) {
            return false;
        }
        HideSearchHistoryMutation hideSearchHistoryMutation = (HideSearchHistoryMutation) other;
        return Intrinsics.m123810e(this.context, hideSearchHistoryMutation.context) && Intrinsics.m123810e(this.historyTypes, hideSearchHistoryMutation.historyTypes) && Intrinsics.m123810e(this.interactionId, hideSearchHistoryMutation.interactionId);
    }

    @NotNull
    public final ContextInput getContext() {
        return this.context;
    }

    @NotNull
    public final AbstractC46506w0<List<HistoryType>> getHistoryTypes() {
        return this.historyTypes;
    }

    @NotNull
    public final AbstractC46506w0<String> getInteractionId() {
        return this.interactionId;
    }

    public int hashCode() {
        return (((this.context.hashCode() * 31) + this.historyTypes.hashCode()) * 31) + this.interactionId.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return OPERATION_ID;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return OPERATION_NAME;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", Mutation.INSTANCE.getType()).m146486e(HideSearchHistoryMutationSelections.INSTANCE.get__root()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        HideSearchHistoryMutation_VariablesAdapter.INSTANCE.serializeVariables(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "HideSearchHistoryMutation(context=" + this.context + ", historyTypes=" + this.historyTypes + ", interactionId=" + this.interactionId + ")";
    }

    public /* synthetic */ HideSearchHistoryMutation(ContextInput contextInput, AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(contextInput, (i14 & 2) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, (i14 & 4) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w02);
    }

    /* compiled from: HideSearchHistoryMutation.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001c\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\"\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010\u0015\u0012\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0016\u0010\u0007¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/HideSearchHistoryMutation$Data;", "Lma/q0$a;", "Lcom/expedia/bookings/apollographql/HideSearchHistoryMutation$HideSearchHistory;", HideSearchHistoryMutation.OPERATION_NAME, "<init>", "(Lcom/expedia/bookings/apollographql/HideSearchHistoryMutation$HideSearchHistory;)V", "component1", "()Lcom/expedia/bookings/apollographql/HideSearchHistoryMutation$HideSearchHistory;", "copy", "(Lcom/expedia/bookings/apollographql/HideSearchHistoryMutation$HideSearchHistory;)Lcom/expedia/bookings/apollographql/HideSearchHistoryMutation$Data;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/expedia/bookings/apollographql/HideSearchHistoryMutation$HideSearchHistory;", "getHideSearchHistory", "getHideSearchHistory$annotations", "()V", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Data implements InterfaceC46494q0.a {
        private final HideSearchHistory hideSearchHistory;

        public Data(HideSearchHistory hideSearchHistory) {
            this.hideSearchHistory = hideSearchHistory;
        }

        public static /* synthetic */ Data copy$default(Data data, HideSearchHistory hideSearchHistory, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                hideSearchHistory = data.hideSearchHistory;
            }
            return data.copy(hideSearchHistory);
        }

        /* renamed from: component1, reason: from getter */
        public final HideSearchHistory getHideSearchHistory() {
            return this.hideSearchHistory;
        }

        @NotNull
        public final Data copy(HideSearchHistory hideSearchHistory) {
            return new Data(hideSearchHistory);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.hideSearchHistory, ((Data) other).hideSearchHistory);
        }

        public final HideSearchHistory getHideSearchHistory() {
            return this.hideSearchHistory;
        }

        public int hashCode() {
            HideSearchHistory hideSearchHistory = this.hideSearchHistory;
            if (hideSearchHistory == null) {
                return 0;
            }
            return hideSearchHistory.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(hideSearchHistory=" + this.hideSearchHistory + ")";
        }

        @Deprecated
        public static /* synthetic */ void getHideSearchHistory$annotations() {
        }
    }
}
