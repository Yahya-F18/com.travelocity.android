package com.expedia.bookings.launch.mojo;

import com.expedia.bookings.androidcommon.action.MojoAction;
import com.expedia.bookings.androidcommon.action.StorefrontAction;
import com.expedia.bookings.launch.mojo.MojoActionHandler;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: MojoActionHandler.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J,\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00030\u0007H¦@¢\u0006\u0002\u0010\t¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/launch/mojo/MojoActionHandler;", "", "handleMojoAction", "", "action", "Lcom/expedia/bookings/androidcommon/action/MojoAction;", "handleAction", "Lkotlin/Function1;", "Lcom/expedia/bookings/androidcommon/action/StorefrontAction;", "(Lcom/expedia/bookings/androidcommon/action/MojoAction;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface MojoActionHandler {

    /* compiled from: MojoActionHandler.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Object handleMojoAction$default(MojoActionHandler mojoActionHandler, MojoAction mojoAction, Function1 function1, Continuation continuation, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: handleMojoAction");
            }
            if ((i14 & 2) != 0) {
                function1 = new Function1() { // from class: com.expedia.bookings.launch.mojo.a
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return MojoActionHandler.DefaultImpls.handleMojoAction$lambda$0((StorefrontAction) obj2);
                    }
                };
            }
            return mojoActionHandler.handleMojoAction(mojoAction, function1, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static Unit handleMojoAction$lambda$0(StorefrontAction it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return Unit.f159932a;
        }
    }

    Object handleMojoAction(@NotNull MojoAction mojoAction, @NotNull Function1<? super StorefrontAction, Unit> function1, @NotNull Continuation<? super Unit> continuation);
}
