package k33;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.C4702h;
import androidx.viewpager2.widget.ViewPager2;
import com.egcomponents.C9494R;
import com.expediagroup.egds.components.core.views.EGDSButton;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import j23.AbstractC36062d;
import j23.C36059a;
import j23.C36070l;
import j23.InterfaceC36074p;
import kotlin.C7538e;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGGalleryCarouselViewHolderFactory.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J)\u0010\n\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0010\u0010\t\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b0\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lk33/d;", "Lj23/p;", "Lk33/c;", "<init>", "()V", "Landroid/view/ViewGroup;", LocalState.JSON_PROPERTY_PARENT, "Landroidx/recyclerview/widget/h$f;", "Lj23/d;", "diffCallback", "b", "(Landroid/view/ViewGroup;Landroidx/recyclerview/widget/h$f;)Lk33/c;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: k33.d */
/* loaded from: classes3.dex */
public final class C38666d implements InterfaceC36074p<C38665c> {

    /* renamed from: a */
    @NotNull
    public static final C38666d f149567a = new C38666d();

    @Override // j23.InterfaceC36074p
    @NotNull
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C38665c mo624a(@NotNull ViewGroup parent, @NotNull C4702h.f<AbstractC36062d<?>> diffCallback) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(diffCallback, "diffCallback");
        View viewInflate = C7538e.f38854a.inflate(C9494R.layout.eg_gallery_carousel, parent, false);
        C36070l c36070lMo62390a = C36059a.f138182a.mo62390a(diffCallback);
        View viewFindViewById = viewInflate.findViewById(C9494R.id.eg_gallery_carousel_viewpager);
        ViewPager2 viewPager2 = (ViewPager2) viewFindViewById;
        viewPager2.setAdapter(c36070lMo62390a);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "apply(...)");
        View viewFindViewById2 = viewInflate.findViewById(C9494R.id.previous_button);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        EGDSButton eGDSButton = (EGDSButton) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(C9494R.id.next_button);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        return new C38665c(viewInflate, viewPager2, c36070lMo62390a, eGDSButton, (EGDSButton) viewFindViewById3);
    }
}
