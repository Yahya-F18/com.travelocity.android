package com.expedia.productsearchresults.template;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.productsearchresults.presentation.ProductSearchResultsAction;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionArgument;
import com.p063eg.android.core.template.models.TemplateComponent;
import com.p063eg.android.core.template.models.TemplateComponentMetadata;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41077t;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SearchResultsComponent.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J;\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nH'¢\u0006\u0004\b\u000e\u0010\u000fR.\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R$\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR(\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u0014\u0010*\u001a\u00020'8&X¦\u0004¢\u0006\u0006\u001a\u0004\b(\u0010)R\u0014\u0010+\u001a\u00020\b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b+\u0010,¨\u0006-"}, m122960d2 = {"Lcom/expedia/productsearchresults/template/SearchResultsComponent;", "", "<init>", "()V", "Landroidx/compose/ui/Modifier;", "modifier", "Lcom/expedia/productsearchresults/template/ProductSearchResultsParams;", "stateParams", "", "choreographyEnabled", "Lkotlin/Function1;", "Lcom/expedia/productsearchresults/presentation/ProductSearchResultsAction;", "", "onAction", "ComponentView", "(Landroidx/compose/ui/Modifier;Lcom/expedia/productsearchresults/template/ProductSearchResultsParams;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "", "", "templateConfig", "Ljava/util/Map;", "getTemplateConfig", "()Ljava/util/Map;", "setTemplateConfig", "(Ljava/util/Map;)V", "Lcom/eg/android/core/template/models/TemplateComponentMetadata;", "templateMetadata", "Lcom/eg/android/core/template/models/TemplateComponentMetadata;", "getTemplateMetadata", "()Lcom/eg/android/core/template/models/TemplateComponentMetadata;", "setTemplateMetadata", "(Lcom/eg/android/core/template/models/TemplateComponentMetadata;)V", "", "Lcom/eg/android/core/template/models/TemplateComponent;", "childComponents", "Ljava/util/List;", "getChildComponents", "()Ljava/util/List;", "setChildComponents", "(Ljava/util/List;)V", "Lcom/expedia/productsearchresults/template/SearchResultsComponentId;", "getIdentifier", "()Lcom/expedia/productsearchresults/template/SearchResultsComponentId;", ConditionArgument.JSON_PROPERTY_IDENTIFIER, "isEnabled", "()Z", "product-search-results_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public abstract class SearchResultsComponent {
    public static final int $stable = 8;
    private TemplateComponentMetadata templateMetadata;

    @NotNull
    private Map<String, String> templateConfig = C41077t.m123590j();

    @NotNull
    private List<TemplateComponent> childComponents = C41063f.m123527n();

    public abstract void ComponentView(@NotNull Modifier modifier, @NotNull ProductSearchResultsParams productSearchResultsParams, boolean z14, @NotNull Function1<? super ProductSearchResultsAction, Unit> function1, InterfaceC3048a interfaceC3048a, int i14);

    @NotNull
    public final List<TemplateComponent> getChildComponents() {
        return this.childComponents;
    }

    @NotNull
    public abstract SearchResultsComponentId getIdentifier();

    @NotNull
    public final Map<String, String> getTemplateConfig() {
        return this.templateConfig;
    }

    public final TemplateComponentMetadata getTemplateMetadata() {
        return this.templateMetadata;
    }

    public abstract boolean isEnabled();

    public final void setChildComponents(@NotNull List<TemplateComponent> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.childComponents = list;
    }

    public final void setTemplateConfig(@NotNull Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.templateConfig = map;
    }

    public final void setTemplateMetadata(TemplateComponentMetadata templateComponentMetadata) {
        this.templateMetadata = templateComponentMetadata;
    }
}
