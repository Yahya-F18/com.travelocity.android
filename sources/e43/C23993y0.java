package e43;

import android.widget.TextView;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.InterfaceC7539e0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PriceTableRowViewHolder.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Le43/y0;", "Le43/q0;", "Landroid/widget/TextView;", "textView", "<init>", "(Landroid/widget/TextView;)V", "Lc53/e0;", "item", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lc53/e0;)V", "d", "Landroid/widget/TextView;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: e43.y0 */
/* loaded from: classes3.dex */
public final class C23993y0 extends AbstractC23977q0 {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final TextView textView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C23993y0(@NotNull TextView textView) {
        super(textView, null);
        Intrinsics.checkNotNullParameter(textView, "textView");
        this.textView = textView;
    }

    /* renamed from: a */
    public final void m70493a(@NotNull InterfaceC7539e0 item) {
        Intrinsics.checkNotNullParameter(item, "item");
        this.textView.setText(item.getText());
    }
}
