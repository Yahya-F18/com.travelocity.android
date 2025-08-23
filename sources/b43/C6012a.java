package b43;

import com.expedia.android.design.component.UDSPill;
import com.expedia.bookings.data.DrawableResource;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import j23.AbstractC36073o;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGPillViewHolder.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lb43/a;", "Lj23/o;", "Lb43/c;", "Lcom/expedia/android/design/component/UDSPill;", "pill", "<init>", "(Lcom/expedia/android/design/component/UDSPill;)V", "viewModel", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lb43/c;)V", "d", "Lcom/expedia/android/design/component/UDSPill;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: b43.a */
/* loaded from: classes3.dex */
public final class C6012a extends AbstractC36073o<InterfaceC6014c> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final UDSPill pill;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6012a(@NotNull UDSPill pill) {
        super(pill);
        Intrinsics.checkNotNullParameter(pill, "pill");
        this.pill = pill;
    }

    @Override // j23.AbstractC36073o
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public void mo616b(@NotNull InterfaceC6014c viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        UDSPill uDSPill = this.pill;
        DrawableResource.ResIdHolder icon = viewModel.getIcon();
        uDSPill.setLeftIconResId(icon != null ? Integer.valueOf(icon.getId()) : null);
        this.pill.setText(viewModel.getText());
        this.pill.setPillSelected(viewModel.getSelected());
        this.pill.setOnClickListener(viewModel);
    }
}
