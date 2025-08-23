package com.p063eg.shareduicomponents.common.typeahead.viewmodel;

import android.content.res.Resources;
import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import com.expedia.android.maps.api.Bounds;
import com.p063eg.shareduicomponents.common.typeahead.TypeAheadUtilsKt;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadAction;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadData;
import com.p063eg.shareduicomponents.common.typeahead.googleplacesservice.GooglePlacesRepository;
import com.p063eg.shareduicomponents.common.typeahead.googleplacesservice.GooglePrediction;
import com.p063eg.shareduicomponents.common.typeahead.typeaheadservice.Coordinates;
import com.p063eg.shareduicomponents.common.typeahead.typeaheadservice.SuggestionV4;
import du3.C23268a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.C53493s2;
import kotlin.C53513x2;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import me3.EGDSTypeheadMultiselectWithClearAttributes;
import od3.EGDSTypeaheadList;
import od3.InterfaceC57374c;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p760y0.SnapshotStateList;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: TypeaheadViewModel.kt */
@Metadata(m122959d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0001\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ+\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u000b0\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001b\u0010\u0019\u001a\u00020\u0018*\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ5\u0010 \u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u00162\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\b \u0010!J\u0015\u0010#\u001a\u00020\u000b2\u0006\u0010\"\u001a\u00020\u001e¢\u0006\u0004\b#\u0010$J!\u0010%\u001a\u00020\u000b2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u000b0\u0010¢\u0006\u0004\b%\u0010&J1\u0010(\u001a\u00020\u000b2\u0006\u0010'\u001a\u00020\u00152\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u000b0\u00102\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b(\u0010)J#\u0010+\u001a\u0004\u0018\u00010*2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u000b0\u0010¢\u0006\u0004\b+\u0010,J3\u0010.\u001a\u00020\u000b2\u0006\u0010'\u001a\u00020\u00152\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u000b0\u00102\u0006\u0010\u0017\u001a\u00020\u0016H\u0000¢\u0006\u0004\b-\u0010)R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010/\u001a\u0004\b0\u00101R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u00102R\u001b\u00106\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b3\u00102\u001a\u0004\b4\u00105R\u001d\u00108\u001a\b\u0012\u0004\u0012\u00020\u001e078\u0006¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R#\u0010>\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020=0<078\u0006¢\u0006\f\n\u0004\b>\u00109\u001a\u0004\b?\u0010;R\u001d\u0010@\u001a\b\u0012\u0004\u0012\u00020\u000e078\u0006¢\u0006\f\n\u0004\b@\u00109\u001a\u0004\b@\u0010;R\u001a\u0010A\u001a\b\u0012\u0004\u0012\u00020\u000e078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u00109R\u001d\u0010C\u001a\b\u0012\u0004\u0012\u00020\u00180B8\u0006¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bE\u0010FR!\u0010K\u001a\b\u0012\u0004\u0012\u00020\u00150<8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bG\u0010H\u001a\u0004\bI\u0010JR\u001a\u0010M\u001a\u00020L8\u0000X\u0081\u0004¢\u0006\f\n\u0004\bM\u0010N\u001a\u0004\bO\u0010PR\"\u0010S\u001a\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0006\u0012\u0004\u0018\u00010R0Q8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010TR\u0016\u0010U\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010VR\u001b\u0010W\u001a\u00020\u000e8FX\u0086\u0084\u0002¢\u0006\f\u001a\u0004\bW\u0010X*\u0004\bY\u0010Z¨\u0006["}, m122960d2 = {"Lcom/eg/shareduicomponents/common/typeahead/viewmodel/TypeaheadViewModel;", "Landroidx/lifecycle/d1;", "Lcom/eg/shareduicomponents/common/typeahead/TypeaheadData;", "typeaheadData", "Lkotlin/Lazy;", "Lcom/eg/shareduicomponents/common/typeahead/googleplacesservice/GooglePlacesRepository;", "googlePlacesRepository", "Lcom/eg/shareduicomponents/common/typeahead/viewmodel/SuggestionManagerV4;", "suggestionManagerV4", "<init>", "(Lcom/eg/shareduicomponents/common/typeahead/TypeaheadData;Lkotlin/Lazy;Lkotlin/Lazy;)V", "", "clearInput", "()V", "", "onDismiss", "Lkotlin/Function1;", "Lcom/eg/shareduicomponents/common/typeahead/TypeaheadAction;", "eventHandler", "sendMultiItemSelected", "(ZLkotlin/jvm/functions/Function1;)V", "Lod3/c;", "Landroid/content/res/Resources;", "resources", "Lcom/eg/shareduicomponents/common/typeahead/typeaheadservice/SuggestionV4;", "toSuggestion", "(Lod3/c;Landroid/content/res/Resources;)Lcom/eg/shareduicomponents/common/typeahead/typeaheadservice/SuggestionV4;", "firstCall", "Lcom/expedia/android/maps/api/Bounds;", "visibleBounds", "", "regionId", "getSuggestions", "(ZLandroid/content/res/Resources;Lcom/expedia/android/maps/api/Bounds;Ljava/lang/String;)V", "inputText", "onInputChanged", "(Ljava/lang/String;)V", "onDismissRequest", "(Lkotlin/jvm/functions/Function1;)V", "typeaheadItem", "onItemClick", "(Lod3/c;Lkotlin/jvm/functions/Function1;Landroid/content/res/Resources;)V", "Lme3/c;", "getMultiSelectAttributes", "(Lkotlin/jvm/functions/Function1;)Lme3/c;", "fetchLocationOnMultiSelectionItemClick$common_productionRelease", "fetchLocationOnMultiSelectionItemClick", "Lcom/eg/shareduicomponents/common/typeahead/TypeaheadData;", "getTypeaheadData", "()Lcom/eg/shareduicomponents/common/typeahead/TypeaheadData;", "Lkotlin/Lazy;", "suggestionManager$delegate", "getSuggestionManager", "()Lcom/eg/shareduicomponents/common/typeahead/viewmodel/SuggestionManagerV4;", "suggestionManager", "Ln0/i1;", "inputValue", "Ln0/i1;", "getInputValue", "()Ln0/i1;", "", "Lod3/d;", "defaultItems", "getDefaultItems", "isGoogle", "_isLoading", "Ly0/v;", "selections", "Ly0/v;", "getSelections", "()Ly0/v;", "selectionsAsItems$delegate", "Ln0/d3;", "getSelectionsAsItems", "()Ljava/util/List;", "selectionsAsItems", "Ljava/util/concurrent/atomic/AtomicInteger;", "pendingLatLongResolutions", "Ljava/util/concurrent/atomic/AtomicInteger;", "getPendingLatLongResolutions$common_productionRelease", "()Ljava/util/concurrent/atomic/AtomicInteger;", "Ljava/util/concurrent/ConcurrentHashMap;", "Lcom/eg/shareduicomponents/common/typeahead/typeaheadservice/Coordinates;", "prefilledSelectedItemsLocations", "Ljava/util/concurrent/ConcurrentHashMap;", "doneClickPending", "Z", "isLoading", "()Z", "isLoading$delegate", "(Lcom/eg/shareduicomponents/common/typeahead/viewmodel/TypeaheadViewModel;)Ljava/lang/Object;", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes18.dex */
public final class TypeaheadViewModel extends AbstractC4086d1 {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC53449i1<Boolean> _isLoading;

    @NotNull
    private final InterfaceC53449i1<List<EGDSTypeaheadList>> defaultItems;
    private boolean doneClickPending;

    @NotNull
    private final Lazy<GooglePlacesRepository> googlePlacesRepository;

    @NotNull
    private final InterfaceC53449i1<String> inputValue;

    @NotNull
    private final InterfaceC53449i1<Boolean> isGoogle;

    @NotNull
    private final AtomicInteger pendingLatLongResolutions;

    @NotNull
    private final ConcurrentHashMap<InterfaceC57374c, Coordinates> prefilledSelectedItemsLocations;

    @NotNull
    private final SnapshotStateList<SuggestionV4> selections;

    /* renamed from: selectionsAsItems$delegate, reason: from kotlin metadata */
    @NotNull
    private final InterfaceC53426d3 selectionsAsItems;

    /* renamed from: suggestionManager$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy suggestionManager;

    @NotNull
    private final TypeaheadData typeaheadData;

    /* compiled from: TypeaheadViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.common.typeahead.viewmodel.TypeaheadViewModel$onItemClick$1", m123675f = "TypeaheadViewModel.kt", m123676l = {118}, m123677m = "invokeSuspend")
    /* renamed from: com.eg.shareduicomponents.common.typeahead.viewmodel.TypeaheadViewModel$onItemClick$1 */
    public static final class C91181 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $googlePlacesId;
        final /* synthetic */ Ref.ObjectRef<Coordinates> $location;
        Object L$0;
        int label;
        final /* synthetic */ TypeaheadViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C91181(Ref.ObjectRef<Coordinates> objectRef, TypeaheadViewModel typeaheadViewModel, String str, Continuation<? super C91181> continuation) {
            super(2, continuation);
            this.$location = objectRef;
            this.this$0 = typeaheadViewModel;
            this.$googlePlacesId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C91181(this.$location, this.this$0, this.$googlePlacesId, continuation);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            T t14;
            Ref.ObjectRef<Coordinates> objectRef;
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                Ref.ObjectRef<Coordinates> objectRef2 = this.$location;
                GooglePlacesRepository googlePlacesRepository = (GooglePlacesRepository) this.this$0.googlePlacesRepository.getValue();
                String str = this.$googlePlacesId;
                this.L$0 = objectRef2;
                this.label = 1;
                Object autocompleteLocation = googlePlacesRepository.getAutocompleteLocation(str, this);
                if (autocompleteLocation == objM68194g) {
                    return objM68194g;
                }
                t14 = autocompleteLocation;
                objectRef = objectRef2;
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                objectRef = (Ref.ObjectRef) this.L$0;
                ResultKt.m122984b(obj);
                t14 = obj;
            }
            objectRef.f160328d = t14;
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C91181) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public TypeaheadViewModel(@NotNull TypeaheadData typeaheadData, @NotNull Lazy<GooglePlacesRepository> googlePlacesRepository, @NotNull Lazy<SuggestionManagerV4> suggestionManagerV4) {
        Intrinsics.checkNotNullParameter(typeaheadData, "typeaheadData");
        Intrinsics.checkNotNullParameter(googlePlacesRepository, "googlePlacesRepository");
        Intrinsics.checkNotNullParameter(suggestionManagerV4, "suggestionManagerV4");
        this.typeaheadData = typeaheadData;
        this.googlePlacesRepository = googlePlacesRepository;
        this.suggestionManager = suggestionManagerV4;
        this.inputValue = C53513x2.m167685f(typeaheadData.getInputValue(), null, 2, null);
        this.defaultItems = C53513x2.m167685f(typeaheadData.getDefaultItems(), null, 2, null);
        Boolean bool = Boolean.FALSE;
        this.isGoogle = C53513x2.m167685f(bool, null, 2, null);
        this._isLoading = C53513x2.m167685f(bool, null, 2, null);
        this.selections = C53493s2.m167634u(typeaheadData.getSelections());
        this.selectionsAsItems = C53493s2.m167617d(new Function0() { // from class: com.eg.shareduicomponents.common.typeahead.viewmodel.f
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TypeaheadViewModel.selectionsAsItems_delegate$lambda$1(this.f44901d);
            }
        });
        this.pendingLatLongResolutions = new AtomicInteger(0);
        this.prefilledSelectedItemsLocations = new ConcurrentHashMap<>();
    }

    private final void clearInput() {
        this.inputValue.setValue("");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit fetchLocationOnMultiSelectionItemClick$lambda$7(TypeaheadViewModel typeaheadViewModel, Function1 function1, Throwable th4) {
        if (typeaheadViewModel.doneClickPending && typeaheadViewModel.pendingLatLongResolutions.get() == 0) {
            typeaheadViewModel.sendMultiItemSelected(false, function1);
            typeaheadViewModel.doneClickPending = false;
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getMultiSelectAttributes$lambda$4(TypeaheadViewModel typeaheadViewModel, Function1 function1) {
        if (typeaheadViewModel.pendingLatLongResolutions.get() == 0) {
            typeaheadViewModel.sendMultiItemSelected(false, function1);
        } else {
            typeaheadViewModel.doneClickPending = true;
        }
        typeaheadViewModel.clearInput();
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getMultiSelectAttributes$lambda$5(TypeaheadViewModel typeaheadViewModel) {
        typeaheadViewModel.selections.clear();
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getMultiSelectAttributes$lambda$6(TypeaheadViewModel typeaheadViewModel, InterfaceC57374c it) {
        Intrinsics.checkNotNullParameter(it, "it");
        typeaheadViewModel.selections.remove(typeaheadViewModel.getSelectionsAsItems().indexOf(it));
        return Unit.f159932a;
    }

    private final SuggestionManagerV4 getSuggestionManager() {
        return (SuggestionManagerV4) this.suggestionManager.getValue();
    }

    public static /* synthetic */ void getSuggestions$default(TypeaheadViewModel typeaheadViewModel, boolean z14, Resources resources, Bounds bounds, String str, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            bounds = null;
        }
        if ((i14 & 8) != 0) {
            str = null;
        }
        typeaheadViewModel.getSuggestions(z14, resources, bounds, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getSuggestions$lambda$2(TypeaheadViewModel typeaheadViewModel) {
        typeaheadViewModel._isLoading.setValue(Boolean.FALSE);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit onItemClick$lambda$3(Function1 function1, SuggestionV4 suggestionV4, Ref.ObjectRef objectRef, Throwable th4) {
        function1.invoke(new TypeaheadAction.ItemClicked(suggestionV4.copy((63487 & 1) != 0 ? suggestionV4.gaiaId : null, (63487 & 2) != 0 ? suggestionV4.category : null, (63487 & 4) != 0 ? suggestionV4.type : null, (63487 & 8) != 0 ? suggestionV4.imageUrl : null, (63487 & 16) != 0 ? suggestionV4.regionNames : null, (63487 & 32) != 0 ? suggestionV4.essId : null, (63487 & 64) != 0 ? suggestionV4.coordinates : (Coordinates) objectRef.f160328d, (63487 & 128) != 0 ? suggestionV4.hierarchyInfo : null, (63487 & 256) != 0 ? suggestionV4.isMinorAirport : null, (63487 & 512) != 0 ? suggestionV4.hotelId : null, (63487 & 1024) != 0 ? suggestionV4.cityId : null, (63487 & 2048) != 0 ? suggestionV4.searchDetail : null, (63487 & 4096) != 0 ? suggestionV4.filterRefinements : null, (63487 & Segment.SIZE) != 0 ? suggestionV4.listingProps : null, (63487 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? suggestionV4.googlePrediction : null, (63487 & 32768) != 0 ? suggestionV4.filterValue : null)));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List selectionsAsItems_delegate$lambda$1(TypeaheadViewModel typeaheadViewModel) {
        SnapshotStateList<SuggestionV4> snapshotStateList = typeaheadViewModel.selections;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(snapshotStateList, 10));
        Iterator<SuggestionV4> it = snapshotStateList.iterator();
        while (it.hasNext()) {
            arrayList.add(TypeAheadUtilsKt.toEGDSTypeAheadItem$default(it.next(), null, 1, null));
        }
        return arrayList;
    }

    private final void sendMultiItemSelected(boolean onDismiss, Function1<? super TypeaheadAction, Unit> eventHandler) {
        SnapshotStateList<SuggestionV4> snapshotStateList = this.selections;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(snapshotStateList, 10));
        int i14 = 0;
        for (SuggestionV4 suggestionV4 : snapshotStateList) {
            int i15 = i14 + 1;
            if (i14 < 0) {
                C41063f.m123537x();
            }
            SuggestionV4 suggestionV42 = suggestionV4;
            Coordinates coordinates = suggestionV42.getCoordinates();
            if (coordinates == null) {
                coordinates = this.prefilledSelectedItemsLocations.get(getSelectionsAsItems().get(i14));
            }
            arrayList.add(suggestionV42.copy((63487 & 1) != 0 ? suggestionV42.gaiaId : null, (63487 & 2) != 0 ? suggestionV42.category : null, (63487 & 4) != 0 ? suggestionV42.type : null, (63487 & 8) != 0 ? suggestionV42.imageUrl : null, (63487 & 16) != 0 ? suggestionV42.regionNames : null, (63487 & 32) != 0 ? suggestionV42.essId : null, (63487 & 64) != 0 ? suggestionV42.coordinates : coordinates, (63487 & 128) != 0 ? suggestionV42.hierarchyInfo : null, (63487 & 256) != 0 ? suggestionV42.isMinorAirport : null, (63487 & 512) != 0 ? suggestionV42.hotelId : null, (63487 & 1024) != 0 ? suggestionV42.cityId : null, (63487 & 2048) != 0 ? suggestionV42.searchDetail : null, (63487 & 4096) != 0 ? suggestionV42.filterRefinements : null, (63487 & Segment.SIZE) != 0 ? suggestionV42.listingProps : null, (63487 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? suggestionV42.googlePrediction : null, (63487 & 32768) != 0 ? suggestionV42.filterValue : null));
            i14 = i15;
        }
        eventHandler.invoke(new TypeaheadAction.MultiItemSelected(onDismiss, arrayList));
    }

    private final SuggestionV4 toSuggestion(InterfaceC57374c interfaceC57374c, Resources resources) {
        return getSuggestionManager().findSelectedSuggestionsV4(interfaceC57374c, this.typeaheadData.getDateFormat(), resources);
    }

    public final void fetchLocationOnMultiSelectionItemClick$common_productionRelease(@NotNull InterfaceC57374c typeaheadItem, @NotNull final Function1<? super TypeaheadAction, Unit> eventHandler, @NotNull Resources resources) {
        Intrinsics.checkNotNullParameter(typeaheadItem, "typeaheadItem");
        Intrinsics.checkNotNullParameter(eventHandler, "eventHandler");
        Intrinsics.checkNotNullParameter(resources, "resources");
        GooglePrediction googlePrediction = toSuggestion(typeaheadItem, resources).getGooglePrediction();
        String placeId = googlePrediction != null ? googlePrediction.getPlaceId() : null;
        if (!this.typeaheadData.getIncludeLocationForGooglePlaceResults() || placeId == null) {
            return;
        }
        this.pendingLatLongResolutions.incrementAndGet();
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new TypeaheadViewModel$fetchLocationOnMultiSelectionItemClick$1(this, placeId, typeaheadItem, null), 3, null).mo264438x(new Function1() { // from class: com.eg.shareduicomponents.common.typeahead.viewmodel.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TypeaheadViewModel.fetchLocationOnMultiSelectionItemClick$lambda$7(this.f44894d, eventHandler, (Throwable) obj);
            }
        });
    }

    @NotNull
    public final InterfaceC53449i1<List<EGDSTypeaheadList>> getDefaultItems() {
        return this.defaultItems;
    }

    @NotNull
    public final InterfaceC53449i1<String> getInputValue() {
        return this.inputValue;
    }

    public final EGDSTypeheadMultiselectWithClearAttributes getMultiSelectAttributes(@NotNull final Function1<? super TypeaheadAction, Unit> eventHandler) {
        Intrinsics.checkNotNullParameter(eventHandler, "eventHandler");
        if (!this.typeaheadData.getMultiSelect()) {
            return null;
        }
        return new EGDSTypeheadMultiselectWithClearAttributes(getSelectionsAsItems(), this.typeaheadData.getSelectedItemsTitle(), new Function0() { // from class: com.eg.shareduicomponents.common.typeahead.viewmodel.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TypeaheadViewModel.getMultiSelectAttributes$lambda$4(this.f44896d, eventHandler);
            }
        }, new Function0() { // from class: com.eg.shareduicomponents.common.typeahead.viewmodel.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TypeaheadViewModel.getMultiSelectAttributes$lambda$5(this.f44898d);
            }
        }, new Function1() { // from class: com.eg.shareduicomponents.common.typeahead.viewmodel.d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TypeaheadViewModel.getMultiSelectAttributes$lambda$6(this.f44899d, (InterfaceC57374c) obj);
            }
        }, this.typeaheadData.getEnableDoneButtonOnMultiselect());
    }

    @NotNull
    /* renamed from: getPendingLatLongResolutions$common_productionRelease, reason: from getter */
    public final AtomicInteger getPendingLatLongResolutions() {
        return this.pendingLatLongResolutions;
    }

    @NotNull
    public final SnapshotStateList<SuggestionV4> getSelections() {
        return this.selections;
    }

    @NotNull
    public final List<InterfaceC57374c> getSelectionsAsItems() {
        return (List) this.selectionsAsItems.getValue();
    }

    public final void getSuggestions(boolean firstCall, @NotNull Resources resources, Bounds visibleBounds, String regionId) {
        Intrinsics.checkNotNullParameter(resources, "resources");
        this._isLoading.setValue(Boolean.valueOf(this.typeaheadData.getShowLoadingSkeleton()));
        getSuggestionManager().getSuggestionsV4(this.inputValue.getValue(), this.typeaheadData, this.defaultItems, C4089e1.m18680a(this), this.isGoogle, this.googlePlacesRepository, this.typeaheadData.getSupportPlayback(), firstCall, resources, regionId, visibleBounds, new Function0() { // from class: com.eg.shareduicomponents.common.typeahead.viewmodel.e
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TypeaheadViewModel.getSuggestions$lambda$2(this.f44900d);
            }
        });
    }

    @NotNull
    public final TypeaheadData getTypeaheadData() {
        return this.typeaheadData;
    }

    @NotNull
    public final InterfaceC53449i1<Boolean> isGoogle() {
        return this.isGoogle;
    }

    public final boolean isLoading() {
        return this._isLoading.getValue().booleanValue();
    }

    public final void onDismissRequest(@NotNull Function1<? super TypeaheadAction, Unit> eventHandler) {
        Intrinsics.checkNotNullParameter(eventHandler, "eventHandler");
        if (this.typeaheadData.getMultiSelect()) {
            sendMultiItemSelected(true, eventHandler);
        }
        clearInput();
    }

    public final void onInputChanged(@NotNull String inputText) {
        Intrinsics.checkNotNullParameter(inputText, "inputText");
        this.inputValue.setValue(inputText);
    }

    public final void onItemClick(@NotNull InterfaceC57374c typeaheadItem, @NotNull final Function1<? super TypeaheadAction, Unit> eventHandler, @NotNull Resources resources) {
        Intrinsics.checkNotNullParameter(typeaheadItem, "typeaheadItem");
        Intrinsics.checkNotNullParameter(eventHandler, "eventHandler");
        Intrinsics.checkNotNullParameter(resources, "resources");
        if (this.typeaheadData.getMultiSelect()) {
            if (getSelectionsAsItems().contains(typeaheadItem)) {
                return;
            }
            int size = this.selections.size();
            Integer maxSelections = this.typeaheadData.getMaxSelections();
            if (size >= (maxSelections != null ? maxSelections.intValue() : Integer.MAX_VALUE)) {
                this.selections.remove(0);
            }
            this.selections.add(toSuggestion(typeaheadItem, resources));
            fetchLocationOnMultiSelectionItemClick$common_productionRelease(typeaheadItem, eventHandler, resources);
            return;
        }
        SuggestionV4 suggestion = toSuggestion(typeaheadItem, resources);
        final SuggestionV4 suggestionV4Copy = suggestion.copy((63487 & 1) != 0 ? suggestion.gaiaId : null, (63487 & 2) != 0 ? suggestion.category : null, (63487 & 4) != 0 ? suggestion.type : null, (63487 & 8) != 0 ? suggestion.imageUrl : null, (63487 & 16) != 0 ? suggestion.regionNames : null, (63487 & 32) != 0 ? suggestion.essId : null, (63487 & 64) != 0 ? suggestion.coordinates : null, (63487 & 128) != 0 ? suggestion.hierarchyInfo : null, (63487 & 256) != 0 ? suggestion.isMinorAirport : null, (63487 & 512) != 0 ? suggestion.hotelId : null, (63487 & 1024) != 0 ? suggestion.cityId : null, (63487 & 2048) != 0 ? suggestion.searchDetail : null, (63487 & 4096) != 0 ? suggestion.filterRefinements : null, (63487 & Segment.SIZE) != 0 ? suggestion.listingProps : null, (63487 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? suggestion.googlePrediction : null, (63487 & 32768) != 0 ? suggestion.filterValue : getSuggestionManager().findPopularFilter(suggestion, typeaheadItem));
        GooglePrediction googlePrediction = suggestionV4Copy.getGooglePrediction();
        String placeId = googlePrediction != null ? googlePrediction.getPlaceId() : null;
        if (!this.typeaheadData.getIncludeLocationForGooglePlaceResults() || placeId == null) {
            eventHandler.invoke(new TypeaheadAction.ItemClicked(suggestionV4Copy));
        } else {
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            C84086k.m264625d(C4089e1.m18680a(this), null, null, new C91181(objectRef, this, placeId, null), 3, null).mo264438x(new Function1() { // from class: com.eg.shareduicomponents.common.typeahead.viewmodel.g
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return TypeaheadViewModel.onItemClick$lambda$3(eventHandler, suggestionV4Copy, objectRef, (Throwable) obj);
                }
            });
        }
    }
}
