package k33;

import android.view.View;
import androidx.viewpager2.widget.ViewPager2;
import com.expedia.android.design.extensions.ViewExtensionsKt;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.components.core.views.EGDSButton;
import j23.AbstractC36062d;
import j23.AbstractC36073o;
import j23.C36070l;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGGalleryCarouselViewHolder.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\r\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0018R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u000b\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001a¨\u0006\u001c"}, m122960d2 = {"Lk33/c;", "Lj23/o;", "Lk33/e;", "Landroid/view/View;", "view", "Landroidx/viewpager2/widget/ViewPager2;", "viewPager", "Lj23/l;", "adapter", "Lcom/expediagroup/egds/components/core/views/EGDSButton;", "defaultPrevButton", "defaultNextButton", "<init>", "(Landroid/view/View;Landroidx/viewpager2/widget/ViewPager2;Lj23/l;Lcom/expediagroup/egds/components/core/views/EGDSButton;Lcom/expediagroup/egds/components/core/views/EGDSButton;)V", "viewModel", "", PhoneLaunchActivity.TAG, "(Lk33/e;)V", "d", "Landroid/view/View;", "getView", "()Landroid/view/View;", "e", "Landroidx/viewpager2/widget/ViewPager2;", "Lj23/l;", "g", "Lcom/expediagroup/egds/components/core/views/EGDSButton;", "h", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: k33.c */
/* loaded from: classes3.dex */
public final class C38665c extends AbstractC36073o<InterfaceC38667e> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final View view;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final ViewPager2 viewPager;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final C36070l adapter;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final EGDSButton defaultPrevButton;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final EGDSButton defaultNextButton;

    /* compiled from: EGGalleryCarouselViewHolder.kt */
    @Metadata(m122959d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J'\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"k33/c$a", "Landroidx/viewpager2/widget/ViewPager2$i;", "", "position", "", "positionOffset", "positionOffsetPixels", "", "onPageScrolled", "(IFI)V", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: k33.c$a */
    public static final class a extends ViewPager2.AbstractC4859i {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC38667e f149563a;

        public a(InterfaceC38667e interfaceC38667e) {
            this.f149563a = interfaceC38667e;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC4859i
        public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
            super.onPageScrolled(position, positionOffset, positionOffsetPixels);
            InterfaceC38668f onScrollListener = this.f149563a.getOnScrollListener();
            if (onScrollListener != null) {
                onScrollListener.onPageScrolled(position);
            }
        }
    }

    /* compiled from: EGGalleryCarouselViewHolder.kt */
    @Metadata(m122959d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J'\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"k33/c$b", "Landroidx/viewpager2/widget/ViewPager2$i;", "", "position", "", "positionOffset", "positionOffsetPixels", "", "onPageScrolled", "(IFI)V", "state", "onPageScrollStateChanged", "(I)V", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: k33.c$b */
    public static final class b extends ViewPager2.AbstractC4859i {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC38667e f149564a;

        /* renamed from: b */
        public final /* synthetic */ C38665c f149565b;

        /* renamed from: c */
        public final /* synthetic */ List<AbstractC36062d.Image> f149566c;

        public b(InterfaceC38667e interfaceC38667e, C38665c c38665c, List<AbstractC36062d.Image> list) {
            this.f149564a = interfaceC38667e;
            this.f149565b = c38665c;
            this.f149566c = list;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC4859i
        public void onPageScrollStateChanged(int state) {
            super.onPageScrollStateChanged(state);
            if (state == 0 || state == 1) {
                int currentItem = this.f149565b.viewPager.getCurrentItem();
                if (currentItem == C41063f.m123529p(this.f149566c)) {
                    this.f149565b.viewPager.m23192j(1, false);
                } else if (currentItem == 0) {
                    this.f149565b.viewPager.m23192j(C41063f.m123529p(this.f149566c) - 1, false);
                }
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC4859i
        public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
            super.onPageScrolled(position, positionOffset, positionOffsetPixels);
            InterfaceC38668f onScrollListener = this.f149564a.getOnScrollListener();
            if (onScrollListener != null) {
                onScrollListener.onPageScrolled(position);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C38665c(@NotNull View view, @NotNull ViewPager2 viewPager, @NotNull C36070l adapter, @NotNull EGDSButton defaultPrevButton, @NotNull EGDSButton defaultNextButton) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(viewPager, "viewPager");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(defaultPrevButton, "defaultPrevButton");
        Intrinsics.checkNotNullParameter(defaultNextButton, "defaultNextButton");
        this.view = view;
        this.viewPager = viewPager;
        this.adapter = adapter;
        this.defaultPrevButton = defaultPrevButton;
        this.defaultNextButton = defaultNextButton;
    }

    /* renamed from: g */
    public static final void m115591g(C38665c c38665c, List list, View view) {
        ViewPager2 viewPager2 = c38665c.viewPager;
        viewPager2.m23192j((viewPager2.getCurrentItem() + 1) % list.size(), true);
    }

    /* renamed from: h */
    public static final void m115592h(C38665c c38665c, List list, View view) {
        ViewPager2 viewPager2 = c38665c.viewPager;
        viewPager2.m23192j((viewPager2.getCurrentItem() - 1) % list.size(), true);
    }

    @Override // j23.AbstractC36073o
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public void mo616b(@NotNull InterfaceC38667e viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Integer height = viewModel.getHeight();
        if (height != null) {
            ViewExtensionsKt.changeHeight(this.viewPager, height.intValue());
        }
        EGDSButton prevButton = viewModel.getPrevButton();
        if (prevButton == null) {
            prevButton = this.defaultPrevButton;
        }
        EGDSButton nextButton = viewModel.getNextButton();
        if (nextButton == null) {
            nextButton = this.defaultNextButton;
        }
        String prevButtonAccessibilityText = viewModel.getPrevButtonAccessibilityText();
        if (prevButtonAccessibilityText != null) {
            prevButton.setContentDescription(prevButtonAccessibilityText);
        }
        String nextButtonAccessibilityText = viewModel.getNextButtonAccessibilityText();
        if (nextButtonAccessibilityText != null) {
            nextButton.setContentDescription(nextButtonAccessibilityText);
        }
        int size = viewModel.getItems().size();
        if (size == 0) {
            this.viewPager.setVisibility(8);
            prevButton.setVisibility(8);
            nextButton.setVisibility(8);
            return;
        }
        if (size == 1) {
            this.viewPager.setVisibility(0);
            prevButton.setVisibility(8);
            nextButton.setVisibility(8);
            this.adapter.submitList(viewModel.getItems());
            this.viewPager.m23189g(new a(viewModel));
            return;
        }
        this.viewPager.setVisibility(0);
        final List listV0 = CollectionsKt.m123319V0(CollectionsKt.m123319V0(C41062e.m123518e(CollectionsKt.m123304G0(viewModel.getItems())), viewModel.getItems()), C41062e.m123518e(CollectionsKt.m123361v0(viewModel.getItems())));
        this.adapter.submitList(listV0);
        this.viewPager.m23189g(new b(viewModel, this, listV0));
        this.viewPager.m23192j(viewModel.getStartIndex() + 1, false);
        nextButton.setVisibility(0);
        nextButton.setOnClickListener(new View.OnClickListener() { // from class: k33.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C38665c.m115591g(this.f149554d, listV0, view);
            }
        });
        prevButton.setVisibility(0);
        prevButton.setOnClickListener(new View.OnClickListener() { // from class: k33.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C38665c.m115592h(this.f149556d, listV0, view);
            }
        });
    }
}
