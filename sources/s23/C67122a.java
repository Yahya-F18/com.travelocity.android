package s23;

import android.content.res.Resources;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.views.EGDSCheckBoxGroupView;
import j23.AbstractC36073o;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import sb3.EGDSCheckBoxGroupViewModel;

/* compiled from: EGCheckBoxGroupViewHolder.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Ls23/a;", "Lj23/o;", "Lsb3/f;", "Lcom/expediagroup/egds/components/core/views/EGDSCheckBoxGroupView;", "checkBoxGroupView", "<init>", "(Lcom/expediagroup/egds/components/core/views/EGDSCheckBoxGroupView;)V", "viewModel", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lsb3/f;)V", "d", "Lcom/expediagroup/egds/components/core/views/EGDSCheckBoxGroupView;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: s23.a */
/* loaded from: classes3.dex */
public final class C67122a extends AbstractC36073o<EGDSCheckBoxGroupViewModel> {

    /* renamed from: e */
    public static final int f268770e = EGDSCheckBoxGroupView.f58743j;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final EGDSCheckBoxGroupView checkBoxGroupView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C67122a(@NotNull EGDSCheckBoxGroupView checkBoxGroupView) {
        super(checkBoxGroupView);
        Intrinsics.checkNotNullParameter(checkBoxGroupView, "checkBoxGroupView");
        this.checkBoxGroupView = checkBoxGroupView;
    }

    @Override // j23.AbstractC36073o
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public void mo616b(@NotNull EGDSCheckBoxGroupViewModel viewModel) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.checkBoxGroupView.setViewModel(viewModel);
    }
}
