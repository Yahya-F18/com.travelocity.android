package com.expedia.profile.settings.language;

import ad3.EGDSRadioButtonAttributes;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import du3.C23268a;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;

/* compiled from: LanguageSelectDialogViewModel.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m122960d2 = {"", "isVisible", "", "Lad3/a;", UrlParamsAndKeys.optionsParam, "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "Lcom/expedia/profile/settings/language/LanguageSelectDialogState;", "<anonymous>", "(ZLjava/util/List;I)Lcom/expedia/profile/settings/language/LanguageSelectDialogState;"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.profile.settings.language.LanguageSelectDialogViewModelDelegate$state$1", m123675f = "LanguageSelectDialogViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
/* loaded from: classes6.dex */
public final class LanguageSelectDialogViewModelDelegate$state$1 extends SuspendLambda implements Function4<Boolean, List<? extends EGDSRadioButtonAttributes>, Integer, Continuation<? super LanguageSelectDialogState>, Object> {
    /* synthetic */ int I$0;
    /* synthetic */ Object L$0;
    /* synthetic */ boolean Z$0;
    int label;

    public LanguageSelectDialogViewModelDelegate$state$1(Continuation<? super LanguageSelectDialogViewModelDelegate$state$1> continuation) {
        super(4, continuation);
    }

    @Override // kotlin.jvm.functions.Function4
    public /* bridge */ /* synthetic */ Object invoke(Boolean bool, List<? extends EGDSRadioButtonAttributes> list, Integer num, Continuation<? super LanguageSelectDialogState> continuation) {
        return invoke(bool.booleanValue(), (List<EGDSRadioButtonAttributes>) list, num.intValue(), continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C23268a.m68194g();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m122984b(obj);
        return new LanguageSelectDialogState(this.Z$0, this.I$0, (List) this.L$0);
    }

    public final Object invoke(boolean z14, List<EGDSRadioButtonAttributes> list, int i14, Continuation<? super LanguageSelectDialogState> continuation) {
        LanguageSelectDialogViewModelDelegate$state$1 languageSelectDialogViewModelDelegate$state$1 = new LanguageSelectDialogViewModelDelegate$state$1(continuation);
        languageSelectDialogViewModelDelegate$state$1.Z$0 = z14;
        languageSelectDialogViewModelDelegate$state$1.L$0 = list;
        languageSelectDialogViewModelDelegate$state$1.I$0 = i14;
        return languageSelectDialogViewModelDelegate$state$1.invokeSuspend(Unit.f159932a);
    }
}
