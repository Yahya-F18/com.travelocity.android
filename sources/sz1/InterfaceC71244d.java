package sz1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import md0.DirectFeedbackValuesInput;
import org.jetbrains.annotations.NotNull;
import sz1.InterfaceC71244d;
import tn.DirectFeedbackSubmitMutation;
import uz2.EGError;

/* compiled from: DirectFeedbackService.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b`\u0018\u00002\u00020\u0001Jr\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042#\b\u0002\u0010\f\u001a\u001d\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u00062\u001c\b\u0002\u0010\u000f\u001a\u0016\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r\u0012\u0004\u0012\u00020\u000b0\u00062\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0010H&¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lsz1/d;", "", "", "promptId", "Lmd0/dh0;", "feedback", "Lkotlin/Function1;", "Ltn/b$b;", "Lkotlin/ParameterName;", "name", "data", "", "onSuccess", "", "Luz2/b;", "onError", "Lkotlin/Function0;", "onLoading", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Lmd0/dh0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "direct-feedback_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sz1.d */
/* loaded from: classes18.dex */
public interface InterfaceC71244d {

    /* compiled from: DirectFeedbackService.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sz1.d$a */
    public static final class a {
        /* renamed from: d */
        public static /* synthetic */ void m222895d(InterfaceC71244d interfaceC71244d, String str, DirectFeedbackValuesInput directFeedbackValuesInput, Function1 function1, Function1 function12, Function0 function0, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: submitFeedback");
            }
            if ((i14 & 4) != 0) {
                function1 = new Function1() { // from class: sz1.a
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return InterfaceC71244d.a.m222896e((DirectFeedbackSubmitMutation.Data) obj2);
                    }
                };
            }
            Function1 function13 = function1;
            if ((i14 & 8) != 0) {
                function12 = new Function1() { // from class: sz1.b
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return InterfaceC71244d.a.m222897f((List) obj2);
                    }
                };
            }
            Function1 function14 = function12;
            if ((i14 & 16) != 0) {
                function0 = new Function0() { // from class: sz1.c
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return InterfaceC71244d.a.m222898g();
                    }
                };
            }
            interfaceC71244d.mo222891a(str, directFeedbackValuesInput, function13, function14, function0);
        }

        /* renamed from: e */
        public static Unit m222896e(DirectFeedbackSubmitMutation.Data d14) {
            Intrinsics.checkNotNullParameter(d14, "d");
            return Unit.f159932a;
        }

        /* renamed from: f */
        public static Unit m222897f(List list) {
            return Unit.f159932a;
        }

        /* renamed from: g */
        public static Unit m222898g() {
            return Unit.f159932a;
        }
    }

    /* renamed from: a */
    void mo222891a(@NotNull String promptId, @NotNull DirectFeedbackValuesInput feedback, @NotNull Function1<? super DirectFeedbackSubmitMutation.Data, Unit> onSuccess, @NotNull Function1<? super List<EGError>, Unit> onError, @NotNull Function0<Unit> onLoading);
}
