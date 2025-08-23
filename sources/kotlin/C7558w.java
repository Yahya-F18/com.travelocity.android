package kotlin;

import androidx.recyclerview.widget.C4702h;
import com.expedia.bookings.data.DrawableResource;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ResIdHolderDiffUtil.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\n\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lc53/w;", "Landroidx/recyclerview/widget/h$f;", "Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;", "<init>", "()V", "oldItem", "newItem", "", "b", "(Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: c53.w */
/* loaded from: classes3.dex */
public final class C7558w extends C4702h.f<DrawableResource.ResIdHolder> {

    /* renamed from: a */
    @NotNull
    public static final C7558w f38882a = new C7558w();

    @Override // androidx.recyclerview.widget.C4702h.f
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public boolean areContentsTheSame(@NotNull DrawableResource.ResIdHolder oldItem, @NotNull DrawableResource.ResIdHolder newItem) {
        Intrinsics.checkNotNullParameter(oldItem, "oldItem");
        Intrinsics.checkNotNullParameter(newItem, "newItem");
        return true;
    }

    @Override // androidx.recyclerview.widget.C4702h.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public boolean areItemsTheSame(@NotNull DrawableResource.ResIdHolder oldItem, @NotNull DrawableResource.ResIdHolder newItem) {
        Intrinsics.checkNotNullParameter(oldItem, "oldItem");
        Intrinsics.checkNotNullParameter(newItem, "newItem");
        return Intrinsics.m123810e(oldItem, newItem);
    }
}
