package x33;

import android.widget.ImageView;
import com.expedia.bookings.utils.EGImageLoader;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import j23.AbstractC36073o;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import n33.C53659a;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGMarkViewHolder.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lx33/a;", "Lj23/o;", "Lx33/c;", "Landroid/widget/ImageView;", "view", "<init>", "(Landroid/widget/ImageView;)V", "viewModel", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lx33/c;)V", "d", "Landroid/widget/ImageView;", "getView", "()Landroid/widget/ImageView;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: x33.a */
/* loaded from: classes3.dex */
public final class C81547a extends AbstractC36073o<InterfaceC81549c> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final ImageView view;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C81547a(@NotNull ImageView view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.view = view;
    }

    @Override // j23.AbstractC36073o
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public void mo616b(@NotNull InterfaceC81549c viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        EGImageLoader.DefaultImpls.load$default(C53659a.f214981a, this.view, viewModel.getImage(), null, null, 12, null);
    }
}
