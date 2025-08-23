package com.expedia.trips.provider;

import aw3.InterfaceC5606j;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.androidcommon.navigation.TripsViewArgs;
import com.expedia.bookings.data.template.Template;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.common.TripsTemplateExtensionsKt;
import com.expedia.trips.template.TripsScreen;
import du3.C23268a;
import kotlin.InterfaceC53449i1;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import md0.ContextInput;
import uz2.AbstractC76863d;
import xv3.InterfaceC84103o0;

/* compiled from: TripsTemplateProvider.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.trips.provider.TripsTemplateProviderKt$ProvideTripsTemplate$1$1", m123675f = "TripsTemplateProvider.kt", m123676l = {49}, m123677m = "invokeSuspend")
/* loaded from: classes6.dex */
public final class TripsTemplateProviderKt$ProvideTripsTemplate$1$1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
    final /* synthetic */ TripsViewArgs $args;
    final /* synthetic */ ContextInput $context;
    final /* synthetic */ InterfaceC53449i1<AbstractC76863d<Template>> $result;
    final /* synthetic */ TripsScreen $screen;
    final /* synthetic */ TripsTemplateProviderViewModel $tripsTemplateProviderViewModel;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TripsTemplateProviderKt$ProvideTripsTemplate$1$1(TripsTemplateProviderViewModel tripsTemplateProviderViewModel, TripsViewArgs tripsViewArgs, ContextInput contextInput, TripsScreen tripsScreen, InterfaceC53449i1<AbstractC76863d<Template>> interfaceC53449i1, Continuation<? super TripsTemplateProviderKt$ProvideTripsTemplate$1$1> continuation) {
        super(2, continuation);
        this.$tripsTemplateProviderViewModel = tripsTemplateProviderViewModel;
        this.$args = tripsViewArgs;
        this.$context = contextInput;
        this.$screen = tripsScreen;
        this.$result = interfaceC53449i1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TripsTemplateProviderKt$ProvideTripsTemplate$1$1(this.$tripsTemplateProviderViewModel, this.$args, this.$context, this.$screen, this.$result, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM68194g = C23268a.m68194g();
        int i14 = this.label;
        if (i14 == 0) {
            ResultKt.m122984b(obj);
            this.$tripsTemplateProviderViewModel.loadTemplate(TripsTemplateExtensionsKt.buildTripsPlatformURL(this.$args, TripsTemplateProviderKt.getExpUserId(this.$context)), this.$screen.getScreenName(), TripsTemplateProviderKt.getExpUserId(this.$context));
            InterfaceC5625s0<EGResult<Template>> template = this.$tripsTemplateProviderViewModel.getTemplate();
            final InterfaceC53449i1<AbstractC76863d<Template>> interfaceC53449i1 = this.$result;
            InterfaceC5606j<? super EGResult<Template>> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.trips.provider.TripsTemplateProviderKt$ProvideTripsTemplate$1$1.1
                public final Object emit(EGResult<Template> eGResult, Continuation<? super Unit> continuation) {
                    interfaceC53449i1.setValue(TripsTemplateProviderKt.toSharedUIEGResult(eGResult));
                    return Unit.f159932a;
                }

                @Override // aw3.InterfaceC5606j
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((EGResult<Template>) obj2, (Continuation<? super Unit>) continuation);
                }
            };
            this.label = 1;
            if (template.collect(interfaceC5606j, this) == objM68194g) {
                return objM68194g;
            }
        } else {
            if (i14 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
        }
        throw new KotlinNothingValueException();
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
        return ((TripsTemplateProviderKt$ProvideTripsTemplate$1$1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}
