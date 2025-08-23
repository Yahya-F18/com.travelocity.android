package f33;

import com.expedia.android.design.component.UDSFlexPillList;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import j23.AbstractC36073o;
import j23.C36070l;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGFlexPillListViewHolder.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lf33/a;", "Lj23/o;", "Lf33/c;", "Lcom/expedia/android/design/component/UDSFlexPillList;", "flexPillList", "Lj23/l;", "adapter", "<init>", "(Lcom/expedia/android/design/component/UDSFlexPillList;Lj23/l;)V", "viewModel", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lf33/c;)V", "d", "Lj23/l;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: f33.a */
/* loaded from: classes3.dex */
public final class C26331a extends AbstractC36073o<InterfaceC26333c> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C36070l adapter;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C26331a(@NotNull UDSFlexPillList flexPillList, @NotNull C36070l adapter) {
        super(flexPillList);
        Intrinsics.checkNotNullParameter(flexPillList, "flexPillList");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        this.adapter = adapter;
    }

    @Override // j23.AbstractC36073o
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public void mo616b(@NotNull InterfaceC26333c viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.adapter.submitList(viewModel.getItems());
    }
}
