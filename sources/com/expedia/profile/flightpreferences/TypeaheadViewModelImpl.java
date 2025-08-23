package com.expedia.profile.flightpreferences;

import aw3.InterfaceC5604i;
import com.expedia.profile.utils.TypeaheadFlowProvider;
import i33.InterfaceC33619x0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import sb3.EGDSTextInputViewModel;

/* compiled from: TypeaheadViewModelImpl.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\b\u001a\u0004\b\t\u0010\nR \u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/profile/flightpreferences/TypeaheadViewModelImpl;", "Li33/x0;", "Lcom/expedia/profile/utils/TypeaheadFlowProvider;", "typeaheadFlowProvider", "Lsb3/q;", "egdsTextInputViewModel", "<init>", "(Lcom/expedia/profile/utils/TypeaheadFlowProvider;Lsb3/q;)V", "Lsb3/q;", "getEgdsTextInputViewModel", "()Lsb3/q;", "Law3/i;", "", "typeAheadFlow", "Law3/i;", "getTypeAheadFlow", "()Law3/i;", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class TypeaheadViewModelImpl implements InterfaceC33619x0 {
    public static final int $stable = 8;

    @NotNull
    private final EGDSTextInputViewModel egdsTextInputViewModel;

    @NotNull
    private final InterfaceC5604i<String> typeAheadFlow;

    public TypeaheadViewModelImpl(@NotNull TypeaheadFlowProvider typeaheadFlowProvider, @NotNull EGDSTextInputViewModel egdsTextInputViewModel) {
        Intrinsics.checkNotNullParameter(typeaheadFlowProvider, "typeaheadFlowProvider");
        Intrinsics.checkNotNullParameter(egdsTextInputViewModel, "egdsTextInputViewModel");
        this.egdsTextInputViewModel = egdsTextInputViewModel;
        this.typeAheadFlow = typeaheadFlowProvider.getFlow();
    }

    @Override // i33.InterfaceC33619x0
    @NotNull
    public EGDSTextInputViewModel getEgdsTextInputViewModel() {
        return this.egdsTextInputViewModel;
    }

    @Override // i33.InterfaceC33619x0
    @NotNull
    public InterfaceC5604i<String> getTypeAheadFlow() {
        return this.typeAheadFlow;
    }
}
