package ht1;

import aw3.InterfaceC5604i;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46494q0;
import md0.CreditCardRemoteValidationInput;
import md0.aa0;
import mt1.C53161c;
import org.jetbrains.annotations.NotNull;
import uz2.AbstractC76863d;
import yt1.InterfaceC86102a;

/* compiled from: FormInputFieldRemoteValidationRepository.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J0\u0010\r\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0018\u00010\n2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0096@¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lht1/d;", "", "Lmt1/c;", "remoteValidationServiceFactory", "<init>", "(Lmt1/c;)V", "Lmd0/z90;", "input", "Lmd0/aa0;", "remoteValidationType", "Law3/i;", "Luz2/d;", "Lma/q0$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lmd0/z90;Lmd0/aa0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lmt1/c;", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ht1.d */
/* loaded from: classes18.dex */
public final class C32979d {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C53161c remoteValidationServiceFactory;

    public C32979d(@NotNull C53161c remoteValidationServiceFactory) {
        Intrinsics.checkNotNullParameter(remoteValidationServiceFactory, "remoteValidationServiceFactory");
        this.remoteValidationServiceFactory = remoteValidationServiceFactory;
    }

    /* renamed from: a */
    public Object m97827a(@NotNull CreditCardRemoteValidationInput creditCardRemoteValidationInput, aa0 aa0Var, @NotNull Continuation<? super InterfaceC5604i<? extends AbstractC76863d<? extends InterfaceC46494q0.a>>> continuation) {
        InterfaceC86102a<InterfaceC46494q0.a> interfaceC86102aM166819a = this.remoteValidationServiceFactory.m166819a(aa0Var);
        if (interfaceC86102aM166819a == null) {
            return null;
        }
        Object objMo264296a = interfaceC86102aM166819a.mo264296a(creditCardRemoteValidationInput, continuation);
        return objMo264296a == C23268a.m68194g() ? objMo264296a : (InterfaceC5604i) objMo264296a;
    }
}
