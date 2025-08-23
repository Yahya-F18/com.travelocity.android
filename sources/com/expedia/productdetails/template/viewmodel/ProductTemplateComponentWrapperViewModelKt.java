package com.expedia.productdetails.template.viewmodel;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.AbstractC4086d1;
import androidx.view.InterfaceC4101i1;
import androidx.view.InterfaceC4121o;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.InterfaceC46510y0;
import org.jetbrains.annotations.NotNull;
import p692w4.AbstractC78835a;
import p727x4.C81550a;
import p727x4.C81552c;
import r72.C63812a;
import xv3.AbstractC84087k0;
import xv3.C84060e1;

/* compiled from: ProductTemplateComponentWrapperViewModel.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a1\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b*\"\u0010\n\"\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\t2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\t*6\u0010\f\"\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u0002`\u000b0\t2 \u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\tj\u0002`\u000b0\t¨\u0006\r"}, m122960d2 = {"Lma/y0$a;", "R", "", Element.JSON_PROPERTY_KEY, "Lxv3/k0;", "dispatcher", "Lcom/expedia/productdetails/template/viewmodel/ProductTemplateComponentWrapperViewModel;", "createTemplateComponentWrapperViewModel", "(Ljava/lang/String;Lxv3/k0;Landroidx/compose/runtime/a;II)Lcom/expedia/productdetails/template/viewmodel/ProductTemplateComponentWrapperViewModel;", "", "AliasMap", "Lcom/expedia/productdetails/template/viewmodel/AliasMap;", "FieldAliasMap", "product-details_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class ProductTemplateComponentWrapperViewModelKt {
    @NotNull
    public static final <R extends InterfaceC46510y0.a> ProductTemplateComponentWrapperViewModel<R> createTemplateComponentWrapperViewModel(@NotNull String key, final AbstractC84087k0 abstractC84087k0, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        Intrinsics.checkNotNullParameter(key, "key");
        interfaceC3048a.mo12271u(1605141136);
        if ((i15 & 2) != 0) {
            abstractC84087k0 = C84060e1.m264495b();
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(1605141136, i14, -1, "com.expedia.productdetails.template.viewmodel.createTemplateComponentWrapperViewModel (ProductTemplateComponentWrapperViewModel.kt:170)");
        }
        interfaceC3048a.mo12271u(-442919112);
        boolean zMo12203Q = interfaceC3048a.mo12203Q(abstractC84087k0);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new Function0() { // from class: com.expedia.productdetails.template.viewmodel.a
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ProductTemplateComponentWrapperViewModelKt.createTemplateComponentWrapperViewModel$lambda$1$lambda$0(abstractC84087k0);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12271u(1820531104);
        C63812a c63812a = new C63812a((Function0) objMo12199O);
        int i16 = ((i14 & 14) << 3) & 112;
        interfaceC3048a.mo12197N(1729797275);
        InterfaceC4101i1 interfaceC4101i1M258235a = C81550a.f337110a.m258235a(interfaceC3048a, 6);
        if (interfaceC4101i1M258235a == null) {
            throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
        }
        AbstractC4086d1 abstractC4086d1M258242e = C81552c.m258242e(Reflection.m123839c(ProductTemplateComponentWrapperViewModel.class), interfaceC4101i1M258235a, key, c63812a, interfaceC4101i1M258235a instanceof InterfaceC4121o ? ((InterfaceC4121o) interfaceC4101i1M258235a).getDefaultViewModelCreationExtras() : AbstractC78835a.a.f323498b, interfaceC3048a, (i16 << 3) & 896, 0);
        interfaceC3048a.mo12221Z();
        interfaceC3048a.mo12262r();
        ProductTemplateComponentWrapperViewModel<R> productTemplateComponentWrapperViewModel = (ProductTemplateComponentWrapperViewModel) abstractC4086d1M258242e;
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return productTemplateComponentWrapperViewModel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AbstractC4086d1 createTemplateComponentWrapperViewModel$lambda$1$lambda$0(AbstractC84087k0 abstractC84087k0) {
        return new ProductTemplateComponentWrapperViewModel(abstractC84087k0);
    }
}
