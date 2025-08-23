package com.expedia.legacy.results.noChangeFeeCard;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.expedia.android.design.component.UDSMessagingCard;
import com.expedia.legacy.results.noChangeFeeCard.NoChangeFeeViewHolder;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;

/* compiled from: NoChangeFeeViewHolder.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\t\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/legacy/results/noChangeFeeCard/NoChangeFeeViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$e0;", "Lcom/expedia/android/design/component/UDSMessagingCard;", "noChangeFeeCard", "<init>", "(Lcom/expedia/android/design/component/UDSMessagingCard;)V", "Lvt3/b;", "", "noChangeFeeBannerFilterClicked", "bind", "(Lvt3/b;)V", "Lcom/expedia/android/design/component/UDSMessagingCard;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class NoChangeFeeViewHolder extends RecyclerView.AbstractC4667e0 {
    public static final int $stable = 8;

    @NotNull
    private final UDSMessagingCard noChangeFeeCard;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NoChangeFeeViewHolder(@NotNull UDSMessagingCard noChangeFeeCard) {
        super(noChangeFeeCard);
        Intrinsics.checkNotNullParameter(noChangeFeeCard, "noChangeFeeCard");
        this.noChangeFeeCard = noChangeFeeCard;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bind$lambda$0(C78332b c78332b, View view) {
        c78332b.onNext(Unit.f159932a);
    }

    public final void bind(@NotNull final C78332b<Unit> noChangeFeeBannerFilterClicked) {
        Intrinsics.checkNotNullParameter(noChangeFeeBannerFilterClicked, "noChangeFeeBannerFilterClicked");
        this.noChangeFeeCard.setBottomLinkClickListener(new View.OnClickListener() { // from class: b83.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NoChangeFeeViewHolder.bind$lambda$0(noChangeFeeBannerFilterClicked, view);
            }
        });
    }
}
