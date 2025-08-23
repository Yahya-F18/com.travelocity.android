package com.expedia.profile.transformer;

import android.view.View;
import com.expedia.bookings.androidcommon.utils.coroutines.CoroutineHelper;
import com.expedia.bookings.data.sdui.element.SDUIElement;
import com.expedia.bookings.data.sdui.profile.SDUIProfileElement;
import com.expedia.profile.flightpreferences.AirportTypeaheadFragmentLauncher;
import com.expedia.profile.flightpreferences.TypeaheadViewModelImpl;
import com.expedia.profile.utils.InputHolder;
import com.expedia.profile.utils.TypeaheadFlowProvider;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleResponse;
import j23.AbstractC36062d;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import sb3.EGDSTextInputViewModel;
import sb3.EnumC68191p;
import xv3.AbstractC84087k0;
import xv3.C84086k;

/* compiled from: TypeaheadToEGCTransformer.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B3\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\b\u0001\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0012\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00110\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0015R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0016R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0017R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/profile/transformer/TypeaheadToEGCTransformer;", "Lcom/expedia/profile/transformer/SDUIElementTransformer;", "Lcom/expedia/profile/utils/TypeaheadFlowProvider;", "typeaheadFlowProvider", "Lcom/expedia/profile/flightpreferences/AirportTypeaheadFragmentLauncher;", "launcher", "Lcom/expedia/profile/utils/InputHolder;", "inputHolder", "Lcom/expedia/bookings/androidcommon/utils/coroutines/CoroutineHelper;", "coroutineHelper", "Lxv3/k0;", "ioCoroutineDispatcher", "<init>", "(Lcom/expedia/profile/utils/TypeaheadFlowProvider;Lcom/expedia/profile/flightpreferences/AirportTypeaheadFragmentLauncher;Lcom/expedia/profile/utils/InputHolder;Lcom/expedia/bookings/androidcommon/utils/coroutines/CoroutineHelper;Lxv3/k0;)V", "Lcom/expedia/bookings/data/sdui/element/SDUIElement;", ModuleResponse.JSON_PROPERTY_ELEMENT, "", "Lj23/d;", "transform", "(Lcom/expedia/bookings/data/sdui/element/SDUIElement;)Ljava/util/List;", "Lcom/expedia/profile/utils/TypeaheadFlowProvider;", "Lcom/expedia/profile/flightpreferences/AirportTypeaheadFragmentLauncher;", "Lcom/expedia/profile/utils/InputHolder;", "Lcom/expedia/bookings/androidcommon/utils/coroutines/CoroutineHelper;", "Lxv3/k0;", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class TypeaheadToEGCTransformer implements SDUIElementTransformer {
    public static final int $stable = 8;

    @NotNull
    private final CoroutineHelper coroutineHelper;

    @NotNull
    private final InputHolder inputHolder;

    @NotNull
    private final AbstractC84087k0 ioCoroutineDispatcher;

    @NotNull
    private final AirportTypeaheadFragmentLauncher launcher;

    @NotNull
    private final TypeaheadFlowProvider typeaheadFlowProvider;

    public TypeaheadToEGCTransformer(@NotNull TypeaheadFlowProvider typeaheadFlowProvider, @NotNull AirportTypeaheadFragmentLauncher launcher, @NotNull InputHolder inputHolder, @NotNull CoroutineHelper coroutineHelper, @NotNull AbstractC84087k0 ioCoroutineDispatcher) {
        Intrinsics.checkNotNullParameter(typeaheadFlowProvider, "typeaheadFlowProvider");
        Intrinsics.checkNotNullParameter(launcher, "launcher");
        Intrinsics.checkNotNullParameter(inputHolder, "inputHolder");
        Intrinsics.checkNotNullParameter(coroutineHelper, "coroutineHelper");
        Intrinsics.checkNotNullParameter(ioCoroutineDispatcher, "ioCoroutineDispatcher");
        this.typeaheadFlowProvider = typeaheadFlowProvider;
        this.launcher = launcher;
        this.inputHolder = inputHolder;
        this.coroutineHelper = coroutineHelper;
        this.ioCoroutineDispatcher = ioCoroutineDispatcher;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void transform$lambda$1$lambda$0(TypeaheadToEGCTransformer typeaheadToEGCTransformer, SDUIProfileElement.TypeaheadInput typeaheadInput, View view) {
        typeaheadToEGCTransformer.launcher.launch(typeaheadInput.getTypeaheadPlaceholder());
    }

    @Override // com.expedia.profile.transformer.SDUIElementTransformer
    @NotNull
    public List<AbstractC36062d<?>> transform(@NotNull SDUIElement element) {
        Intrinsics.checkNotNullParameter(element, "element");
        final SDUIProfileElement.TypeaheadInput typeaheadInput = element instanceof SDUIProfileElement.TypeaheadInput ? (SDUIProfileElement.TypeaheadInput) element : null;
        if (typeaheadInput != null) {
            String label = typeaheadInput.getLabel();
            String errorMessage = typeaheadInput.getErrorMessage();
            TypeaheadViewModelImpl typeaheadViewModelImpl = new TypeaheadViewModelImpl(this.typeaheadFlowProvider, new EGDSTextInputViewModel(label, typeaheadInput.getValue(), null, false, errorMessage == null ? "" : errorMessage, null, null, EnumC68191p.f272825m, null, null, null, new View.OnClickListener() { // from class: com.expedia.profile.transformer.j
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    TypeaheadToEGCTransformer.transform$lambda$1$lambda$0(this.f54907d, typeaheadInput, view);
                }
            }, 1900, null));
            String egdsElementId = typeaheadInput.getEgdsElementId();
            if (egdsElementId != null) {
                InputHolder inputHolder = this.inputHolder;
                String value = typeaheadInput.getValue();
                if (value == null) {
                    value = "";
                }
                inputHolder.addInput(egdsElementId, value);
                C84086k.m264625d(CoroutineHelper.DefaultImpls.getCoroutineScope$default(this.coroutineHelper, this.ioCoroutineDispatcher, null, 2, null), null, null, new TypeaheadToEGCTransformer$transform$1$1(this, egdsElementId, null), 3, null);
            }
            List<AbstractC36062d<?>> listM123518e = C41062e.m123518e(new AbstractC36062d.Typeahead(typeaheadViewModelImpl));
            if (listM123518e != null) {
                return listM123518e;
            }
        }
        return C41063f.m123527n();
    }
}
