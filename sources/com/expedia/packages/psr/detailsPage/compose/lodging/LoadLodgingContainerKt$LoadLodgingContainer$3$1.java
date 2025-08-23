package com.expedia.packages.psr.detailsPage.compose.lodging;

import android.content.Context;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.packages.psr.detailsPage.p131vm.PackageDetailsPageEvent;
import com.expedia.packages.shared.data.PropertyNaturalKey;
import com.expedia.packages.utils.PackagesPropertyNaturalKeyInputUtilsKt;
import kotlin.C20520z;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.PropertyNaturalKeyInput;
import md0.PropertySearchCriteriaInput;
import md0.SearchOfferInput;
import md0.ShoppingContextInput;
import mk.LodgingProductCardQuery;
import p658v0.C76975c;
import p658v0.InterfaceC76973a;
import tz2.InterfaceC74590v;
import zh2.AbstractC87369h;
import zh2.AbstractC87370i;
import zh2.C87379r;

/* compiled from: LoadLodgingContainer.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class LoadLodgingContainerKt$LoadLodgingContainer$3$1 implements Function2<InterfaceC3048a, Integer, Unit> {
    final /* synthetic */ Function1<PackageDetailsPageEvent, Unit> $action;
    final /* synthetic */ Context $context;
    final /* synthetic */ InterfaceC53449i1<PropertySearchCriteriaInput> $criteriaInput$delegate;
    final /* synthetic */ C20520z $dialogHelper;
    final /* synthetic */ boolean $isDarkMode;
    final /* synthetic */ PropertyNaturalKey $propertyNaturalKey;
    final /* synthetic */ SearchOfferInput $searchOfferInput;
    final /* synthetic */ ShoppingContextInput $shoppingContextInput;
    final /* synthetic */ InterfaceC74590v $tracking;

    /* JADX WARN: Multi-variable type inference failed */
    public LoadLodgingContainerKt$LoadLodgingContainer$3$1(PropertyNaturalKey propertyNaturalKey, ShoppingContextInput shoppingContextInput, SearchOfferInput searchOfferInput, Context context, boolean z14, C20520z c20520z, InterfaceC74590v interfaceC74590v, Function1<? super PackageDetailsPageEvent, Unit> function1, InterfaceC53449i1<PropertySearchCriteriaInput> interfaceC53449i1) {
        this.$propertyNaturalKey = propertyNaturalKey;
        this.$shoppingContextInput = shoppingContextInput;
        this.$searchOfferInput = searchOfferInput;
        this.$context = context;
        this.$isDarkMode = z14;
        this.$dialogHelper = c20520z;
        this.$tracking = interfaceC74590v;
        this.$action = function1;
        this.$criteriaInput$delegate = interfaceC53449i1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(Context context, AbstractC87369h it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (!(it instanceof AbstractC87369h.a)) {
            throw new NoWhenBranchMatchedException();
        }
        LoadLodgingContainerKt.launchURL(context, ((AbstractC87369h.a) it).getUrl());
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$3$lambda$2(String str, LodgingProductCardQuery.PropertyInfo propertyInfo) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(propertyInfo, "<unused var>");
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$5$lambda$4(boolean z14, C20520z c20520z, InterfaceC74590v interfaceC74590v, Function1 function1, AbstractC87370i it) {
        Intrinsics.checkNotNullParameter(it, "it");
        LoadLodgingContainerKt.handleCardInteractions(z14, it, c20520z, interfaceC74590v, function1);
        return Unit.f159932a;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
        invoke(interfaceC3048a, num.intValue());
        return Unit.f159932a;
    }

    public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
        if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
            interfaceC3048a.mo12256p();
            return;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(1395261856, i14, -1, "com.expedia.packages.psr.detailsPage.compose.lodging.LoadLodgingContainer.<anonymous>.<anonymous> (LoadLodgingContainer.kt:183)");
        }
        PropertyNaturalKey propertyNaturalKey = this.$propertyNaturalKey;
        String propertyId = propertyNaturalKey != null ? propertyNaturalKey.getPropertyId() : null;
        if (propertyId == null) {
            propertyId = "";
        }
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        AbstractC46506w0.Present presentM146518b = companion.m146518b(this.$shoppingContextInput);
        PropertySearchCriteriaInput propertySearchCriteriaInputLoadLodgingContainer$lambda$1 = LoadLodgingContainerKt.LoadLodgingContainer$lambda$1(this.$criteriaInput$delegate);
        Modifier.Companion companion2 = Modifier.INSTANCE;
        AbstractC46506w0.Present presentM146518b2 = companion.m146518b(Boolean.FALSE);
        PropertyNaturalKeyInput dummyKeyInfo = PackagesPropertyNaturalKeyInputUtilsKt.getDummyKeyInfo();
        String str = propertyId;
        SearchOfferInput searchOfferInput = this.$searchOfferInput;
        final Function1<PackageDetailsPageEvent, Unit> function1 = this.$action;
        InterfaceC76973a interfaceC76973aM241308e = C76975c.m241308e(1471867139, true, new Function3<Throwable, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.packages.psr.detailsPage.compose.lodging.LoadLodgingContainerKt$LoadLodgingContainer$3$1.1
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th4, InterfaceC3048a interfaceC3048a2, Integer num) {
                invoke(th4, interfaceC3048a2, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(Throwable it, InterfaceC3048a interfaceC3048a2, int i15) {
                Intrinsics.checkNotNullParameter(it, "it");
                if (C3049b.m12463J()) {
                    C3049b.m12472S(1471867139, i15, -1, "com.expedia.packages.psr.detailsPage.compose.lodging.LoadLodgingContainer.<anonymous>.<anonymous>.<anonymous> (LoadLodgingContainer.kt:198)");
                }
                function1.invoke(new PackageDetailsPageEvent.ModuleRenderingFailed(it));
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }, interfaceC3048a, 54);
        interfaceC3048a.mo12271u(-1522907261);
        boolean zMo12203Q = interfaceC3048a.mo12203Q(this.$context);
        final Context context = this.$context;
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new Function1() { // from class: com.expedia.packages.psr.detailsPage.compose.lodging.o
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return LoadLodgingContainerKt$LoadLodgingContainer$3$1.invoke$lambda$1$lambda$0(context, (AbstractC87369h) obj);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        Function1 function12 = (Function1) objMo12199O;
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12271u(-1522896680);
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        InterfaceC3048a.Companion companion3 = InterfaceC3048a.INSTANCE;
        if (objMo12199O2 == companion3.m12453a()) {
            objMo12199O2 = new Function2() { // from class: com.expedia.packages.psr.detailsPage.compose.lodging.p
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return LoadLodgingContainerKt$LoadLodgingContainer$3$1.invoke$lambda$3$lambda$2((String) obj, (LodgingProductCardQuery.PropertyInfo) obj2);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        Function2 function2 = (Function2) objMo12199O2;
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12271u(-1522891749);
        boolean zMo12274v = interfaceC3048a.mo12274v(this.$isDarkMode) | interfaceC3048a.mo12203Q(this.$dialogHelper) | interfaceC3048a.mo12203Q(this.$tracking) | interfaceC3048a.mo12268t(this.$action);
        final boolean z14 = this.$isDarkMode;
        final C20520z c20520z = this.$dialogHelper;
        final InterfaceC74590v interfaceC74590v = this.$tracking;
        final Function1<PackageDetailsPageEvent, Unit> function13 = this.$action;
        Object objMo12199O3 = interfaceC3048a.mo12199O();
        if (zMo12274v || objMo12199O3 == companion3.m12453a()) {
            objMo12199O3 = new Function1() { // from class: com.expedia.packages.psr.detailsPage.compose.lodging.q
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return LoadLodgingContainerKt$LoadLodgingContainer$3$1.invoke$lambda$5$lambda$4(z14, c20520z, interfaceC74590v, function13, (AbstractC87370i) obj);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O3);
        }
        interfaceC3048a.mo12262r();
        C87379r.m274444b(null, str, propertySearchCriteriaInputLoadLodgingContainer$lambda$1, presentM146518b, searchOfferInput, presentM146518b2, dummyKeyInfo, null, null, null, false, interfaceC76973aM241308e, null, null, companion2, function12, function2, (Function1) objMo12199O3, interfaceC3048a, 0, 1597488, 14209);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
    }
}
