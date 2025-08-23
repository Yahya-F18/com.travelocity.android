package n23;

import android.content.res.Resources;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.android.p064ui.components.UDSBadge;
import j23.AbstractC36073o;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import x23.BadgeInfo;

/* compiled from: EGBadgeViewHolder.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Ln23/c;", "Lj23/o;", "Ln23/e;", "Lcom/eg/android/ui/components/UDSBadge;", "view", "<init>", "(Lcom/eg/android/ui/components/UDSBadge;)V", "viewModel", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ln23/e;)V", "d", "Lcom/eg/android/ui/components/UDSBadge;", "getView", "()Lcom/eg/android/ui/components/UDSBadge;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: n23.c */
/* loaded from: classes3.dex */
public final class C53630c extends AbstractC36073o<InterfaceC53632e> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final UDSBadge view;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C53630c(@NotNull UDSBadge view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.view = view;
    }

    @Override // j23.AbstractC36073o
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public void mo616b(@NotNull InterfaceC53632e viewModel) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        BadgeInfo badgeInfo = viewModel.getBadgeInfo();
        UDSBadge uDSBadge = this.view;
        uDSBadge.setText(badgeInfo.getText());
        uDSBadge.setContentDescription(badgeInfo.getContentDescription());
        Integer numValueOf = Integer.valueOf(badgeInfo.getStyle());
        if (numValueOf.intValue() == 0) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            uDSBadge.updateStyle(numValueOf.intValue());
        }
    }
}
