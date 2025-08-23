package com.p063eg.shareduicomponents.common.typeahead.viewmodel;

import android.os.Bundle;
import com.google.gson.C19427e;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadData;
import com.p063eg.shareduicomponents.common.typeahead.googleplacesservice.GooglePlacesRepository;
import com.p063eg.shareduicomponents.common.typeahead.typeaheadservice.SuggestionV4;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p308i3.C33545c;
import p723x0.InterfaceC81233k;
import p723x0.InterfaceC81235m;
import p760y0.SnapshotStateList;

/* compiled from: TypeaheadViewModelSaver.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0001\u0018\u0000 \u00152\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0015B+\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\u000f\u001a\u00020\u0003*\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0013R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0014R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0014¨\u0006\u0016"}, m122960d2 = {"Lcom/eg/shareduicomponents/common/typeahead/viewmodel/TypeaheadViewModelSaver;", "Lx0/k;", "Lcom/eg/shareduicomponents/common/typeahead/viewmodel/TypeaheadViewModel;", "Landroid/os/Bundle;", "Lcom/eg/shareduicomponents/common/typeahead/TypeaheadData;", "typeaheadData", "Lkotlin/Lazy;", "Lcom/eg/shareduicomponents/common/typeahead/googleplacesservice/GooglePlacesRepository;", "googlePlacesRepository", "Lcom/eg/shareduicomponents/common/typeahead/viewmodel/SuggestionManagerV4;", "suggestionManager", "<init>", "(Lcom/eg/shareduicomponents/common/typeahead/TypeaheadData;Lkotlin/Lazy;Lkotlin/Lazy;)V", "Lx0/m;", "value", "save", "(Lx0/m;Lcom/eg/shareduicomponents/common/typeahead/viewmodel/TypeaheadViewModel;)Landroid/os/Bundle;", "restore", "(Landroid/os/Bundle;)Lcom/eg/shareduicomponents/common/typeahead/viewmodel/TypeaheadViewModel;", "Lcom/eg/shareduicomponents/common/typeahead/TypeaheadData;", "Lkotlin/Lazy;", "Companion", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes18.dex */
public final class TypeaheadViewModelSaver implements InterfaceC81233k<TypeaheadViewModel, Bundle> {

    @NotNull
    public static final String INPUT_KEY = "input-key";

    @NotNull
    public static final String SELECTIONS_KEY = "selections-key";

    @NotNull
    private final Lazy<GooglePlacesRepository> googlePlacesRepository;

    @NotNull
    private final Lazy<SuggestionManagerV4> suggestionManager;

    @NotNull
    private final TypeaheadData typeaheadData;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: TypeaheadViewModelSaver.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087T¢\u0006\b\n\u0000\u0012\u0004\b\u0006\u0010\u0003R\u0016\u0010\u0007\u001a\u00020\u00058\u0006X\u0087T¢\u0006\b\n\u0000\u0012\u0004\b\b\u0010\u0003¨\u0006\t"}, m122960d2 = {"Lcom/eg/shareduicomponents/common/typeahead/viewmodel/TypeaheadViewModelSaver$Companion;", "", "<init>", "()V", "INPUT_KEY", "", "getINPUT_KEY$annotations", "SELECTIONS_KEY", "getSELECTIONS_KEY$annotations", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public static /* synthetic */ void getINPUT_KEY$annotations() {
        }

        public static /* synthetic */ void getSELECTIONS_KEY$annotations() {
        }
    }

    public TypeaheadViewModelSaver(@NotNull TypeaheadData typeaheadData, @NotNull Lazy<GooglePlacesRepository> googlePlacesRepository, @NotNull Lazy<SuggestionManagerV4> suggestionManager) {
        Intrinsics.checkNotNullParameter(typeaheadData, "typeaheadData");
        Intrinsics.checkNotNullParameter(googlePlacesRepository, "googlePlacesRepository");
        Intrinsics.checkNotNullParameter(suggestionManager, "suggestionManager");
        this.typeaheadData = typeaheadData;
        this.googlePlacesRepository = googlePlacesRepository;
        this.suggestionManager = suggestionManager;
    }

    @Override // p723x0.InterfaceC81233k
    @NotNull
    public TypeaheadViewModel restore(@NotNull Bundle value) {
        Intrinsics.checkNotNullParameter(value, "value");
        TypeaheadViewModel typeaheadViewModel = new TypeaheadViewModel(this.typeaheadData, this.googlePlacesRepository, this.suggestionManager);
        typeaheadViewModel.getInputValue().setValue(value.getString(INPUT_KEY, ""));
        typeaheadViewModel.getSelections().clear();
        ArrayList<String> stringArrayList = value.getStringArrayList(SELECTIONS_KEY);
        if (stringArrayList != null) {
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = stringArrayList.iterator();
            while (it.hasNext()) {
                SuggestionV4 suggestionV4 = (SuggestionV4) new C19427e().m53906l((String) it.next(), SuggestionV4.class);
                if (suggestionV4 != null) {
                    arrayList.add(suggestionV4);
                }
            }
            typeaheadViewModel.getSelections().addAll(arrayList);
        }
        return typeaheadViewModel;
    }

    @Override // p723x0.InterfaceC81233k
    @NotNull
    public Bundle save(@NotNull InterfaceC81235m interfaceC81235m, @NotNull TypeaheadViewModel value) {
        Intrinsics.checkNotNullParameter(interfaceC81235m, "<this>");
        Intrinsics.checkNotNullParameter(value, "value");
        Pair pairM122991a = TuplesKt.m122991a(INPUT_KEY, value.getInputValue().getValue());
        SnapshotStateList<SuggestionV4> selections = value.getSelections();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(selections, 10));
        Iterator<SuggestionV4> it = selections.iterator();
        while (it.hasNext()) {
            arrayList.add(new C19427e().m53917x(it.next()));
        }
        return C33545c.m99648b(pairM122991a, TuplesKt.m122991a(SELECTIONS_KEY, arrayList));
    }
}
