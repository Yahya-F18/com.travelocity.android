package h43;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.views.EGDSRadioGroupView;
import j23.AbstractC36073o;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import sb3.EGDSRadioGroupViewModel;

/* compiled from: EGRadioButtonGroupViewHolder.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lh43/e;", "Lj23/o;", "Lsb3/m;", "Lcom/expediagroup/egds/components/core/views/EGDSRadioGroupView;", "radioGroupView", "<init>", "(Lcom/expediagroup/egds/components/core/views/EGDSRadioGroupView;)V", "viewModel", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lsb3/m;)V", "d", "Lcom/expediagroup/egds/components/core/views/EGDSRadioGroupView;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: h43.e */
/* loaded from: classes3.dex */
public final class C31359e extends AbstractC36073o<EGDSRadioGroupViewModel> {

    /* renamed from: e */
    public static final int f117451e = EGDSRadioGroupView.f58829e;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final EGDSRadioGroupView radioGroupView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C31359e(@NotNull EGDSRadioGroupView radioGroupView) {
        super(radioGroupView);
        Intrinsics.checkNotNullParameter(radioGroupView, "radioGroupView");
        this.radioGroupView = radioGroupView;
    }

    @Override // j23.AbstractC36073o
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public void mo616b(@NotNull EGDSRadioGroupViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.radioGroupView.setViewModel(viewModel);
    }
}
