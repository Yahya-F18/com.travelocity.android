package com.expedia.template;

import com.p063eg.android.core.template.models.TemplateComponent;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ShoppingTemplateProvider.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, m122960d2 = {"Lcom/expedia/template/ShoppingScreenTemplateState;", "", "<init>", "()V", "ProductDetailsTemplateState", "SearchResultsTemplateState", "DefaultScreenState", "Lcom/expedia/template/ShoppingScreenTemplateState$DefaultScreenState;", "Lcom/expedia/template/ShoppingScreenTemplateState$ProductDetailsTemplateState;", "Lcom/expedia/template/ShoppingScreenTemplateState$SearchResultsTemplateState;", "shopping-store_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public abstract class ShoppingScreenTemplateState {
    public static final int $stable = 0;

    /* compiled from: ShoppingTemplateProvider.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m122960d2 = {"Lcom/expedia/template/ShoppingScreenTemplateState$DefaultScreenState;", "Lcom/expedia/template/ShoppingScreenTemplateState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "shopping-store_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class DefaultScreenState extends ShoppingScreenTemplateState {
        public static final int $stable = 0;

        @NotNull
        public static final DefaultScreenState INSTANCE = new DefaultScreenState();

        private DefaultScreenState() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof DefaultScreenState);
        }

        public int hashCode() {
            return 1824336668;
        }

        @NotNull
        public String toString() {
            return "DefaultScreenState";
        }
    }

    /* compiled from: ShoppingTemplateProvider.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J9\u0010\u0010\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\n¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/template/ShoppingScreenTemplateState$ProductDetailsTemplateState;", "Lcom/expedia/template/ShoppingScreenTemplateState;", "defaultScreenComponents", "", "Lcom/eg/android/core/template/models/TemplateComponent;", "toolbarComponents", "overlayComponents", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getDefaultScreenComponents", "()Ljava/util/List;", "getToolbarComponents", "getOverlayComponents", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "shopping-store_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class ProductDetailsTemplateState extends ShoppingScreenTemplateState {
        public static final int $stable = 8;

        @NotNull
        private final List<TemplateComponent> defaultScreenComponents;

        @NotNull
        private final List<TemplateComponent> overlayComponents;

        @NotNull
        private final List<TemplateComponent> toolbarComponents;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ProductDetailsTemplateState(@NotNull List<TemplateComponent> defaultScreenComponents, @NotNull List<TemplateComponent> toolbarComponents, @NotNull List<TemplateComponent> overlayComponents) {
            super(null);
            Intrinsics.checkNotNullParameter(defaultScreenComponents, "defaultScreenComponents");
            Intrinsics.checkNotNullParameter(toolbarComponents, "toolbarComponents");
            Intrinsics.checkNotNullParameter(overlayComponents, "overlayComponents");
            this.defaultScreenComponents = defaultScreenComponents;
            this.toolbarComponents = toolbarComponents;
            this.overlayComponents = overlayComponents;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ProductDetailsTemplateState copy$default(ProductDetailsTemplateState productDetailsTemplateState, List list, List list2, List list3, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                list = productDetailsTemplateState.defaultScreenComponents;
            }
            if ((i14 & 2) != 0) {
                list2 = productDetailsTemplateState.toolbarComponents;
            }
            if ((i14 & 4) != 0) {
                list3 = productDetailsTemplateState.overlayComponents;
            }
            return productDetailsTemplateState.copy(list, list2, list3);
        }

        @NotNull
        public final List<TemplateComponent> component1() {
            return this.defaultScreenComponents;
        }

        @NotNull
        public final List<TemplateComponent> component2() {
            return this.toolbarComponents;
        }

        @NotNull
        public final List<TemplateComponent> component3() {
            return this.overlayComponents;
        }

        @NotNull
        public final ProductDetailsTemplateState copy(@NotNull List<TemplateComponent> defaultScreenComponents, @NotNull List<TemplateComponent> toolbarComponents, @NotNull List<TemplateComponent> overlayComponents) {
            Intrinsics.checkNotNullParameter(defaultScreenComponents, "defaultScreenComponents");
            Intrinsics.checkNotNullParameter(toolbarComponents, "toolbarComponents");
            Intrinsics.checkNotNullParameter(overlayComponents, "overlayComponents");
            return new ProductDetailsTemplateState(defaultScreenComponents, toolbarComponents, overlayComponents);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ProductDetailsTemplateState)) {
                return false;
            }
            ProductDetailsTemplateState productDetailsTemplateState = (ProductDetailsTemplateState) other;
            return Intrinsics.m123810e(this.defaultScreenComponents, productDetailsTemplateState.defaultScreenComponents) && Intrinsics.m123810e(this.toolbarComponents, productDetailsTemplateState.toolbarComponents) && Intrinsics.m123810e(this.overlayComponents, productDetailsTemplateState.overlayComponents);
        }

        @NotNull
        public final List<TemplateComponent> getDefaultScreenComponents() {
            return this.defaultScreenComponents;
        }

        @NotNull
        public final List<TemplateComponent> getOverlayComponents() {
            return this.overlayComponents;
        }

        @NotNull
        public final List<TemplateComponent> getToolbarComponents() {
            return this.toolbarComponents;
        }

        public int hashCode() {
            return (((this.defaultScreenComponents.hashCode() * 31) + this.toolbarComponents.hashCode()) * 31) + this.overlayComponents.hashCode();
        }

        @NotNull
        public String toString() {
            return "ProductDetailsTemplateState(defaultScreenComponents=" + this.defaultScreenComponents + ", toolbarComponents=" + this.toolbarComponents + ", overlayComponents=" + this.overlayComponents + ")";
        }
    }

    /* compiled from: ShoppingTemplateProvider.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0004HÆ\u0003J#\u0010\u000e\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/template/ShoppingScreenTemplateState$SearchResultsTemplateState;", "Lcom/expedia/template/ShoppingScreenTemplateState;", "toolbarComponents", "", "Lcom/eg/android/core/template/models/TemplateComponent;", "bodyLayoutSection", "<init>", "(Ljava/util/List;Lcom/eg/android/core/template/models/TemplateComponent;)V", "getToolbarComponents", "()Ljava/util/List;", "getBodyLayoutSection", "()Lcom/eg/android/core/template/models/TemplateComponent;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "shopping-store_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class SearchResultsTemplateState extends ShoppingScreenTemplateState {
        public static final int $stable = 8;

        @NotNull
        private final TemplateComponent bodyLayoutSection;

        @NotNull
        private final List<TemplateComponent> toolbarComponents;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SearchResultsTemplateState(@NotNull List<TemplateComponent> toolbarComponents, @NotNull TemplateComponent bodyLayoutSection) {
            super(null);
            Intrinsics.checkNotNullParameter(toolbarComponents, "toolbarComponents");
            Intrinsics.checkNotNullParameter(bodyLayoutSection, "bodyLayoutSection");
            this.toolbarComponents = toolbarComponents;
            this.bodyLayoutSection = bodyLayoutSection;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ SearchResultsTemplateState copy$default(SearchResultsTemplateState searchResultsTemplateState, List list, TemplateComponent templateComponent, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                list = searchResultsTemplateState.toolbarComponents;
            }
            if ((i14 & 2) != 0) {
                templateComponent = searchResultsTemplateState.bodyLayoutSection;
            }
            return searchResultsTemplateState.copy(list, templateComponent);
        }

        @NotNull
        public final List<TemplateComponent> component1() {
            return this.toolbarComponents;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final TemplateComponent getBodyLayoutSection() {
            return this.bodyLayoutSection;
        }

        @NotNull
        public final SearchResultsTemplateState copy(@NotNull List<TemplateComponent> toolbarComponents, @NotNull TemplateComponent bodyLayoutSection) {
            Intrinsics.checkNotNullParameter(toolbarComponents, "toolbarComponents");
            Intrinsics.checkNotNullParameter(bodyLayoutSection, "bodyLayoutSection");
            return new SearchResultsTemplateState(toolbarComponents, bodyLayoutSection);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SearchResultsTemplateState)) {
                return false;
            }
            SearchResultsTemplateState searchResultsTemplateState = (SearchResultsTemplateState) other;
            return Intrinsics.m123810e(this.toolbarComponents, searchResultsTemplateState.toolbarComponents) && Intrinsics.m123810e(this.bodyLayoutSection, searchResultsTemplateState.bodyLayoutSection);
        }

        @NotNull
        public final TemplateComponent getBodyLayoutSection() {
            return this.bodyLayoutSection;
        }

        @NotNull
        public final List<TemplateComponent> getToolbarComponents() {
            return this.toolbarComponents;
        }

        public int hashCode() {
            return (this.toolbarComponents.hashCode() * 31) + this.bodyLayoutSection.hashCode();
        }

        @NotNull
        public String toString() {
            return "SearchResultsTemplateState(toolbarComponents=" + this.toolbarComponents + ", bodyLayoutSection=" + this.bodyLayoutSection + ")";
        }
    }

    public /* synthetic */ ShoppingScreenTemplateState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private ShoppingScreenTemplateState() {
    }
}
