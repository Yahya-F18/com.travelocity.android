package e43;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.egcomponents.C9494R;
import com.egcomponents.badge.BadgeWidget;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import j23.C36079u;
import kotlin.C7538e;
import kotlin.InterfaceC7546k;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PriceTableRowViewHolderFactory.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Le43/s0;", "Le43/r0;", "<init>", "()V", "Landroid/view/ViewGroup;", LocalState.JSON_PROPERTY_PARENT, "Le43/o0;", "type", "Le43/q0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/view/ViewGroup;Le43/o0;)Le43/q0;", "", "resId", "Le43/j0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroid/view/ViewGroup;I)Le43/j0;", "Le43/y0;", "d", "(Landroid/view/ViewGroup;I)Le43/y0;", "Le43/h0;", "b", "(Landroid/view/ViewGroup;I)Le43/h0;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: e43.s0 */
/* loaded from: classes3.dex */
public final class C23981s0 implements InterfaceC23979r0 {

    /* renamed from: a */
    @NotNull
    public static final C23981s0 f84223a = new C23981s0();

    /* compiled from: PriceTableRowViewHolderFactory.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: e43.s0$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f84224a;

        static {
            int[] iArr = new int[EnumC23973o0.values().length];
            try {
                iArr[EnumC23973o0.f84205e.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC23973o0.f84208h.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC23973o0.f84209i.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC23973o0.f84206f.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC23973o0.f84207g.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EnumC23973o0.f84211k.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[EnumC23973o0.f84210j.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            f84224a = iArr;
        }
    }

    @Override // e43.InterfaceC23979r0
    @NotNull
    /* renamed from: a */
    public AbstractC23977q0 mo70418a(@NotNull ViewGroup parent, @NotNull EnumC23973o0 type) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(type, "type");
        switch (a.f84224a[type.ordinal()]) {
            case 1:
                return m70480d(parent, C9494R.layout.price_table_header);
            case 2:
                return m70478b(parent, C9494R.layout.price_table_line_item_row);
            case 3:
                return m70479c(parent, C9494R.layout.divider);
            case 4:
                return m70478b(parent, C9494R.layout.price_table_section_header_row);
            case 5:
                return m70478b(parent, C9494R.layout.price_table_subsection_header_row);
            case 6:
                return m70479c(parent, C9494R.layout.spacing_subsection);
            case 7:
                return m70480d(parent, C9494R.layout.price_table_footer);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* renamed from: b */
    public final C23959h0 m70478b(ViewGroup parent, int resId) {
        View viewM31531a = InterfaceC7546k.a.m31531a(C7538e.f38854a, resId, parent, false, 4, null);
        C36079u c36079u = new C36079u(C9494R.layout.price_table_secondary_line_item);
        ((RecyclerView) viewM31531a.findViewById(C9494R.id.nameSecondaryMessagesRecyclerView)).setAdapter(c36079u);
        C36079u c36079u2 = new C36079u(C9494R.layout.price_table_secondary_enriched_value);
        ((RecyclerView) viewM31531a.findViewById(C9494R.id.enrichedValueSecondaryMessagesRecyclerView)).setAdapter(c36079u2);
        ImageView imageView = (ImageView) viewM31531a.findViewById(C9494R.id.leading_graphic);
        View viewFindViewById = viewM31531a.findViewById(C9494R.id.nameTextView);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById;
        View viewFindViewById2 = viewM31531a.findViewById(C9494R.id.info_icon);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        ImageView imageView2 = (ImageView) viewFindViewById2;
        View viewFindViewById3 = viewM31531a.findViewById(C9494R.id.enrichedValueTextView);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        TextView textView2 = (TextView) viewFindViewById3;
        View viewFindViewById4 = viewM31531a.findViewById(C9494R.id.saving_badge);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        return new C23959h0(viewM31531a, imageView, textView, c36079u, imageView2, textView2, c36079u2, (BadgeWidget) viewFindViewById4);
    }

    /* renamed from: c */
    public final C23963j0 m70479c(ViewGroup parent, int resId) {
        return new C23963j0(InterfaceC7546k.a.m31531a(C7538e.f38854a, resId, parent, false, 4, null));
    }

    /* renamed from: d */
    public final C23993y0 m70480d(ViewGroup parent, int resId) {
        View viewM31531a = InterfaceC7546k.a.m31531a(C7538e.f38854a, resId, parent, false, 4, null);
        Intrinsics.m123813h(viewM31531a, "null cannot be cast to non-null type android.widget.TextView");
        return new C23993y0((TextView) viewM31531a);
    }
}
