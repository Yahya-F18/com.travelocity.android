package e43;

import android.content.res.Resources;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import kotlin.C7545j;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PriceTableDecoration.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J/\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0013¨\u0006\u0017"}, m122960d2 = {"Le43/o;", "Landroidx/recyclerview/widget/RecyclerView$o;", "Landroid/content/res/Resources;", "resources", "<init>", "(Landroid/content/res/Resources;)V", "Landroid/graphics/Rect;", "outRect", "Landroid/view/View;", "view", "Landroidx/recyclerview/widget/RecyclerView;", LocalState.JSON_PROPERTY_PARENT, "Landroidx/recyclerview/widget/RecyclerView$a0;", "state", "", "getItemOffsets", "(Landroid/graphics/Rect;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$a0;)V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "spacing3", "b", "spacing6", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: e43.o */
/* loaded from: classes3.dex */
public final class C23972o extends RecyclerView.AbstractC4677o {

    /* renamed from: a, reason: from kotlin metadata */
    public final int spacing3;

    /* renamed from: b, reason: from kotlin metadata */
    public final int spacing6;

    /* compiled from: PriceTableDecoration.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: e43.o$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f84204a;

        static {
            int[] iArr = new int[EnumC23973o0.values().length];
            try {
                iArr[EnumC23973o0.f84205e.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC23973o0.f84211k.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC23973o0.f84209i.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC23973o0.f84210j.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC23973o0.f84206f.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EnumC23973o0.f84207g.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[EnumC23973o0.f84208h.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            f84204a = iArr;
        }
    }

    public C23972o(@NotNull Resources resources) {
        Intrinsics.checkNotNullParameter(resources, "resources");
        this.spacing3 = resources.getDimensionPixelSize(C18515R.dimen.spacing__3x);
        this.spacing6 = resources.getDimensionPixelSize(C18515R.dimen.spacing__6x);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4677o
    public void getItemOffsets(@NotNull Rect outRect, @NotNull View view, @NotNull RecyclerView parent, @NotNull RecyclerView.C4659a0 state) {
        Unit unit;
        Intrinsics.checkNotNullParameter(outRect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        int childAdapterPosition = parent.getChildAdapterPosition(view);
        RecyclerView.AbstractC4670h adapter = parent.getAdapter();
        if (adapter == null || 1 > childAdapterPosition || childAdapterPosition >= adapter.getItemCount()) {
            outRect.set(0, 0, 0, 0);
            return;
        }
        C23975p0 c23975p0 = C23975p0.f84217a;
        EnumC23973o0 enumC23973o0M70475b = c23975p0.m70475b(adapter.getItemViewType(childAdapterPosition - 1));
        if (enumC23973o0M70475b == EnumC23973o0.f84211k || enumC23973o0M70475b == EnumC23973o0.f84209i) {
            outRect.set(0, 0, 0, 0);
            return;
        }
        EnumC23973o0 enumC23973o0M70475b2 = c23975p0.m70475b(adapter.getItemViewType(childAdapterPosition));
        switch (enumC23973o0M70475b2 == null ? -1 : a.f84204a[enumC23973o0M70475b2.ordinal()]) {
            case -1:
            case 1:
            case 2:
                outRect.set(0, 0, 0, 0);
                unit = Unit.f159932a;
                break;
            case 0:
            default:
                throw new NoWhenBranchMatchedException();
            case 3:
                int i14 = this.spacing6;
                outRect.set(0, i14, 0, i14);
                unit = Unit.f159932a;
                break;
            case 4:
                outRect.set(0, this.spacing6, 0, 0);
                unit = Unit.f159932a;
                break;
            case 5:
            case 6:
            case 7:
                outRect.set(0, this.spacing3, 0, 0);
                unit = Unit.f159932a;
                break;
        }
        C7545j.m31530b(unit);
    }
}
