package com.p063eg.shareduicomponents.common.typeahead.viewmodel;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadData;
import com.p063eg.shareduicomponents.common.typeahead.googleplacesservice.GooglePlacesApi;
import com.p063eg.shareduicomponents.common.typeahead.googleplacesservice.GooglePlacesRemoteDataSource;
import com.p063eg.shareduicomponents.common.typeahead.googleplacesservice.GooglePlacesRepository;
import com.p063eg.shareduicomponents.common.typeahead.typeaheadservice.TypeAheadRepository;
import com.p063eg.shareduicomponents.common.typeahead.viewmodel.TypeaheadViewModelFactory;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p723x0.C81225c;
import rz2.C66903q;
import tz2.InterfaceC74571c;
import tz2.InterfaceC74584p;

/* compiled from: TypeaheadViewModelFactory.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0001\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m122960d2 = {"Lcom/eg/shareduicomponents/common/typeahead/viewmodel/TypeaheadViewModelFactory;", "", "<init>", "()V", "Companion", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes18.dex */
public final class TypeaheadViewModelFactory {
    public static final int $stable = 0;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* compiled from: TypeaheadViewModelFactory.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b¨\u0006\n"}, m122960d2 = {"Lcom/eg/shareduicomponents/common/typeahead/viewmodel/TypeaheadViewModelFactory$Companion;", "", "<init>", "()V", "Lcom/eg/shareduicomponents/common/typeahead/TypeaheadData;", "typeaheadData", "Lcom/eg/shareduicomponents/common/typeahead/viewmodel/TypeaheadViewModel;", "createSaveableVM$common_productionRelease", "(Lcom/eg/shareduicomponents/common/typeahead/TypeaheadData;Landroidx/compose/runtime/a;I)Lcom/eg/shareduicomponents/common/typeahead/viewmodel/TypeaheadViewModel;", "createSaveableVM", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final GooglePlacesRepository createSaveableVM$lambda$1$lambda$0() {
            return new GooglePlacesRepository(new GooglePlacesRemoteDataSource(GooglePlacesApi.INSTANCE.getClient()));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final SuggestionManagerV4 createSaveableVM$lambda$3$lambda$2(TypeaheadData typeaheadData, TypeAheadRepository typeAheadRepository) {
            return new SuggestionManagerV4(new TypeaheadConfigurationV4(typeaheadData.getTypeaheadInfoFragment$common_productionRelease(), typeaheadData.isBasicTravelerSelector(), typeaheadData.getDebounceRate(), typeaheadData.isPopularFilterOn(), typeaheadData.isAlternativeDestinationOn(), typeaheadData.isPopularDestinationsOn(), typeaheadData.isGooglePlacesAsFallbackOn(), typeaheadData.isRecentSearchesOn()), typeAheadRepository);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final TypeaheadViewModel createSaveableVM$lambda$5$lambda$4(TypeaheadData typeaheadData, Lazy lazy, Lazy lazy2) {
            return new TypeaheadViewModel(typeaheadData, lazy, lazy2);
        }

        @NotNull
        public final TypeaheadViewModel createSaveableVM$common_productionRelease(@NotNull final TypeaheadData typeaheadData, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(typeaheadData, "typeaheadData");
            interfaceC3048a.mo12271u(-1677811328);
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1677811328, i14, -1, "com.eg.shareduicomponents.common.typeahead.viewmodel.TypeaheadViewModelFactory.Companion.createSaveableVM (TypeaheadViewModelFactory.kt:18)");
            }
            final TypeAheadRepository typeAheadRepository = new TypeAheadRepository((InterfaceC74571c) interfaceC3048a.mo12231e(C66903q.m209710I()), InterfaceC74584p.a.m234658a((InterfaceC74584p) interfaceC3048a.mo12231e(C66903q.m209715N()), null, 1, null));
            interfaceC3048a.mo12271u(697926454);
            Object objMo12199O = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new Function0() { // from class: com.eg.shareduicomponents.common.typeahead.viewmodel.h
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TypeaheadViewModelFactory.Companion.createSaveableVM$lambda$1$lambda$0();
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            final Lazy lazyM122956b = LazyKt__LazyJVMKt.m122956b((Function0) objMo12199O);
            interfaceC3048a.mo12271u(697932303);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(typeaheadData) | interfaceC3048a.mo12203Q(typeAheadRepository);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function0() { // from class: com.eg.shareduicomponents.common.typeahead.viewmodel.i
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TypeaheadViewModelFactory.Companion.createSaveableVM$lambda$3$lambda$2(typeaheadData, typeAheadRepository);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            final Lazy lazyM122956b2 = LazyKt__LazyJVMKt.m122956b((Function0) objMo12199O2);
            Object[] objArr = {typeaheadData.getTypeaheadInfoFragment(), typeaheadData.getSelections()};
            TypeaheadViewModelSaver typeaheadViewModelSaver = new TypeaheadViewModelSaver(typeaheadData, lazyM122956b, lazyM122956b2);
            interfaceC3048a.mo12271u(697971982);
            boolean zMo12203Q2 = interfaceC3048a.mo12203Q(typeaheadData) | interfaceC3048a.mo12203Q(lazyM122956b) | interfaceC3048a.mo12203Q(lazyM122956b2);
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (zMo12203Q2 || objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function0() { // from class: com.eg.shareduicomponents.common.typeahead.viewmodel.j
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TypeaheadViewModelFactory.Companion.createSaveableVM$lambda$5$lambda$4(typeaheadData, lazyM122956b, lazyM122956b2);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O3);
            }
            interfaceC3048a.mo12262r();
            TypeaheadViewModel typeaheadViewModel = (TypeaheadViewModel) C81225c.m256795d(objArr, typeaheadViewModelSaver, null, (Function0) objMo12199O3, interfaceC3048a, 0, 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return typeaheadViewModel;
        }

        private Companion() {
        }
    }
}
