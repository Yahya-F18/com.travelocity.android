package com.expedia.productdetails.template.viewmodel;

import androidx.view.AbstractC4086d1;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import com.expedia.productdetails.template.adapter.AliasResponseReader;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.C41077t;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.InterfaceC46460a;
import ma.InterfaceC46510y0;
import ma.InterfaceC46510y0.a;
import okio.Buffer;
import org.jetbrains.annotations.NotNull;
import qa.C62142d;
import uz2.AbstractC76863d;
import xv3.AbstractC84087k0;
import xv3.C84060e1;
import xv3.C84086k;
import xv3.C84107p0;
import xv3.InterfaceC84103o0;

/* compiled from: ProductTemplateComponentWrapperViewModel.kt */
@Metadata(m122959d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003:\u00019B\u0011\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007JA\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2(\u0010\r\u001a$\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\nj\u0002`\u000b0\nj\u0002`\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010JQ\u0010\u001d\u001a\u00020\u000e\"\b\b\u0001\u0010\u0012*\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00112\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00010\u00172\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00000\u0019H\u0000¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u001e\u0010\u001fJK\u0010#\u001a$\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\nj\u0002`\u000b0\nj\u0002`\f2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\bH\u0001¢\u0006\u0004\b!\u0010\"R\u0014\u0010%\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u001c\u0010)\u001a\b\u0012\u0004\u0012\u00020(0'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\"\u0010,\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000+0'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010*R\u0016\u0010.\u001a\u00020-8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00101\u001a\u0002008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0017\u00106\u001a\b\u0012\u0004\u0012\u00020(038F¢\u0006\u0006\u001a\u0004\b4\u00105R\u001d\u00108\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000+038F¢\u0006\u0006\u001a\u0004\b7\u00105¨\u0006:"}, m122960d2 = {"Lcom/expedia/productdetails/template/viewmodel/ProductTemplateComponentWrapperViewModel;", "Lma/y0$a;", "R", "Landroidx/lifecycle/d1;", "Lxv3/k0;", "dispatcher", "<init>", "(Lxv3/k0;)V", "", "templateResult", "", "Lcom/expedia/productdetails/template/viewmodel/AliasMap;", "Lcom/expedia/productdetails/template/viewmodel/FieldAliasMap;", "aliasMap", "", "setupAliasReader", "(Ljava/lang/String;Ljava/util/Map;)V", "", "T", "prefetchedData", "", "Lma/z;", "selections", "Lma/a;", "delegate", "Lkotlin/Function1;", "dataMapper", "processTemplateResponse$product_details_release", "(Ljava/lang/Object;Ljava/util/List;Lma/a;Lkotlin/jvm/functions/Function1;)V", "processTemplateResponse", "onCleared", "()V", "parentFieldName", "collectAliasMap$product_details_release", "(Ljava/util/List;Ljava/lang/String;)Ljava/util/Map;", "collectAliasMap", "Lxv3/o0;", "ioScope", "Lxv3/o0;", "Law3/e0;", "Lcom/expedia/productdetails/template/viewmodel/ProductTemplateComponentWrapperViewModel$ProductComponentTemplateState;", "_templateComponentState", "Law3/e0;", "Luz2/d;", "_templateComponentDataState", "Lcom/expedia/productdetails/template/adapter/AliasResponseReader;", "aliasResponseReader", "Lcom/expedia/productdetails/template/adapter/AliasResponseReader;", "", "didRunProcessing", "Z", "Law3/s0;", "getTemplateComponentState", "()Law3/s0;", "templateComponentState", "getTemplateComponentDataState", "templateComponentDataState", "ProductComponentTemplateState", "product-details_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class ProductTemplateComponentWrapperViewModel<R extends InterfaceC46510y0.a> extends AbstractC4086d1 {
    public static final int $stable = 8;

    @NotNull
    private InterfaceC5597e0<AbstractC76863d<R>> _templateComponentDataState;

    @NotNull
    private InterfaceC5597e0<ProductComponentTemplateState> _templateComponentState;
    private AliasResponseReader aliasResponseReader;
    private boolean didRunProcessing;

    @NotNull
    private final InterfaceC84103o0 ioScope;

    /* compiled from: ProductTemplateComponentWrapperViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/productdetails/template/viewmodel/ProductTemplateComponentWrapperViewModel$ProductComponentTemplateState;", "", "<init>", "()V", "PrefetchedData", "Default", "Lcom/expedia/productdetails/template/viewmodel/ProductTemplateComponentWrapperViewModel$ProductComponentTemplateState$Default;", "Lcom/expedia/productdetails/template/viewmodel/ProductTemplateComponentWrapperViewModel$ProductComponentTemplateState$PrefetchedData;", "product-details_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static abstract class ProductComponentTemplateState {
        public static final int $stable = 0;

        /* compiled from: ProductTemplateComponentWrapperViewModel.kt */
        @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m122960d2 = {"Lcom/expedia/productdetails/template/viewmodel/ProductTemplateComponentWrapperViewModel$ProductComponentTemplateState$Default;", "Lcom/expedia/productdetails/template/viewmodel/ProductTemplateComponentWrapperViewModel$ProductComponentTemplateState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "product-details_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        public static final /* data */ class Default extends ProductComponentTemplateState {
            public static final int $stable = 0;

            @NotNull
            public static final Default INSTANCE = new Default();

            private Default() {
                super(null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof Default);
            }

            public int hashCode() {
                return -1617892483;
            }

            @NotNull
            public String toString() {
                return "Default";
            }
        }

        /* compiled from: ProductTemplateComponentWrapperViewModel.kt */
        @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m122960d2 = {"Lcom/expedia/productdetails/template/viewmodel/ProductTemplateComponentWrapperViewModel$ProductComponentTemplateState$PrefetchedData;", "Lcom/expedia/productdetails/template/viewmodel/ProductTemplateComponentWrapperViewModel$ProductComponentTemplateState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "product-details_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        public static final /* data */ class PrefetchedData extends ProductComponentTemplateState {
            public static final int $stable = 0;

            @NotNull
            public static final PrefetchedData INSTANCE = new PrefetchedData();

            private PrefetchedData() {
                super(null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof PrefetchedData);
            }

            public int hashCode() {
                return 1719780580;
            }

            @NotNull
            public String toString() {
                return "PrefetchedData";
            }
        }

        public /* synthetic */ ProductComponentTemplateState(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private ProductComponentTemplateState() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ProductTemplateComponentWrapperViewModel() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    private static final void collectAliasMap$collect(Map<String, Map<String, String>> map, List<? extends AbstractC46511z> list, String str) {
        for (AbstractC46511z abstractC46511z : list) {
            if (abstractC46511z instanceof C46499t) {
                C46499t c46499t = (C46499t) abstractC46511z;
                String alias = c46499t.getAlias();
                if (alias != null) {
                    Map<String, String> linkedHashMap = map.get(str);
                    if (linkedHashMap == null) {
                        linkedHashMap = new LinkedHashMap<>();
                        map.put(str, linkedHashMap);
                    }
                    C41077t.m123589B(linkedHashMap).put(c46499t.getName(), alias);
                }
                String name = c46499t.getType().mo146334a().getName();
                if (!c46499t.m146478h().isEmpty()) {
                    collectAliasMap$collect(map, c46499t.m146478h(), name);
                }
            } else {
                if (!(abstractC46511z instanceof C46501u)) {
                    throw new NoWhenBranchMatchedException();
                }
                C46501u c46501u = (C46501u) abstractC46511z;
                if (!c46501u.m146492c().isEmpty()) {
                    collectAliasMap$collect(map, c46501u.m146492c(), c46501u.getTypeCondition());
                }
            }
        }
    }

    public static /* synthetic */ Map collectAliasMap$product_details_release$default(ProductTemplateComponentWrapperViewModel productTemplateComponentWrapperViewModel, List list, String str, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            str = null;
        }
        return productTemplateComponentWrapperViewModel.collectAliasMap$product_details_release(list, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setupAliasReader(String templateResult, Map<String, ? extends Map<String, String>> aliasMap) {
        if (this.aliasResponseReader == null) {
            this.aliasResponseReader = new AliasResponseReader(new C62142d(new Buffer().writeUtf8(templateResult)), aliasMap);
        }
    }

    @NotNull
    public final Map<String, Map<String, String>> collectAliasMap$product_details_release(@NotNull List<? extends AbstractC46511z> selections, String parentFieldName) {
        Intrinsics.checkNotNullParameter(selections, "selections");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        collectAliasMap$collect(linkedHashMap, selections, parentFieldName);
        return linkedHashMap;
    }

    @NotNull
    public final InterfaceC5625s0<AbstractC76863d<R>> getTemplateComponentDataState() {
        return this._templateComponentDataState;
    }

    @NotNull
    public final InterfaceC5625s0<ProductComponentTemplateState> getTemplateComponentState() {
        return this._templateComponentState;
    }

    @Override // androidx.view.AbstractC4086d1
    public void onCleared() {
        super.onCleared();
        C84107p0.m264717d(this.ioScope, null, 1, null);
    }

    public final <T> void processTemplateResponse$product_details_release(@NotNull Object prefetchedData, @NotNull List<? extends AbstractC46511z> selections, @NotNull InterfaceC46460a<T> delegate, @NotNull Function1<? super T, ? extends R> dataMapper) {
        Intrinsics.checkNotNullParameter(prefetchedData, "prefetchedData");
        Intrinsics.checkNotNullParameter(selections, "selections");
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Intrinsics.checkNotNullParameter(dataMapper, "dataMapper");
        if (this.didRunProcessing) {
            return;
        }
        this.didRunProcessing = true;
        C84086k.m264625d(this.ioScope, null, null, new C17412xa590b678(prefetchedData, this, selections, dataMapper, delegate, null), 3, null);
    }

    public /* synthetic */ ProductTemplateComponentWrapperViewModel(AbstractC84087k0 abstractC84087k0, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? C84060e1.m264495b() : abstractC84087k0);
    }

    public ProductTemplateComponentWrapperViewModel(@NotNull AbstractC84087k0 dispatcher) {
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        this.ioScope = C84107p0.m264714a(dispatcher);
        this._templateComponentState = C5629u0.m25784a(ProductComponentTemplateState.PrefetchedData.INSTANCE);
        this._templateComponentDataState = C5629u0.m25784a(new AbstractC76863d.Loading(null, null, 2, null));
    }
}
