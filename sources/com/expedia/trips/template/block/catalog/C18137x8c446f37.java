package com.expedia.trips.template.block.catalog;

import com.expedia.trips.local.itinbuilder.TripItinBuilderPreferences;
import com.expedia.trips.local.itinbuilder.TripItinBuilderUserPreferencesDataSource;
import com.expedia.trips.template.block.catalog.TripItineraryBlock;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import xv3.InterfaceC84103o0;

/* compiled from: TripItineraryBlock.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.trips.template.block.catalog.TripItineraryBlock$ItinBuilderPrefetcherViewModel$updatePreferences$1$1", m123675f = "TripItineraryBlock.kt", m123676l = {162}, m123677m = "invokeSuspend")
/* renamed from: com.expedia.trips.template.block.catalog.TripItineraryBlock$ItinBuilderPrefetcherViewModel$updatePreferences$1$1 */
/* loaded from: classes6.dex */
public final class C18137x8c446f37 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
    final /* synthetic */ TripItinBuilderPreferences $itinPreferences;
    final /* synthetic */ String $tripId;
    final /* synthetic */ String $userId;
    int label;
    final /* synthetic */ TripItineraryBlock.ItinBuilderPrefetcherViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18137x8c446f37(TripItineraryBlock.ItinBuilderPrefetcherViewModel itinBuilderPrefetcherViewModel, String str, String str2, TripItinBuilderPreferences tripItinBuilderPreferences, Continuation<? super C18137x8c446f37> continuation) {
        super(2, continuation);
        this.this$0 = itinBuilderPrefetcherViewModel;
        this.$userId = str;
        this.$tripId = str2;
        this.$itinPreferences = tripItinBuilderPreferences;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C18137x8c446f37(this.this$0, this.$userId, this.$tripId, this.$itinPreferences, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM68194g = C23268a.m68194g();
        int i14 = this.label;
        if (i14 == 0) {
            ResultKt.m122984b(obj);
            TripItinBuilderUserPreferencesDataSource tripItinBuilderUserPreferencesDataSource = this.this$0.preferences;
            String str = this.$userId;
            String str2 = this.$tripId;
            TripItinBuilderPreferences tripItinBuilderPreferences = this.$itinPreferences;
            this.label = 1;
            if (tripItinBuilderUserPreferencesDataSource.saveItinPreferences(str, str2, tripItinBuilderPreferences, this) == objM68194g) {
                return objM68194g;
            }
        } else {
            if (i14 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
        }
        return Unit.f159932a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
        return ((C18137x8c446f37) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}
