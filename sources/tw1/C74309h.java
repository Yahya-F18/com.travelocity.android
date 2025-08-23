package tw1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.InterfaceC88685p;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tm.UniversalProfileButton;
import tw1.InterfaceC74302a;

/* compiled from: SignInOnClickProvider.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\f¨\u0006\r"}, m122960d2 = {"Ltw1/h;", "Lzv1/p;", "Ltw1/b;", "signInActionHandler", "<init>", "(Ltw1/b;)V", "Ltm/g3$a;", "fragments", "Lkotlin/Function0;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ltm/g3$a;)Lkotlin/jvm/functions/Function0;", "Ltw1/b;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tw1.h */
/* loaded from: classes18.dex */
public final class C74309h implements InterfaceC88685p {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC74303b signInActionHandler;

    public C74309h(@NotNull InterfaceC74303b signInActionHandler) {
        Intrinsics.checkNotNullParameter(signInActionHandler, "signInActionHandler");
        this.signInActionHandler = signInActionHandler;
    }

    /* renamed from: c */
    public static final Unit m234082c(C74309h c74309h, UniversalProfileButton.Action action) {
        c74309h.signInActionHandler.handle(new InterfaceC74302a.Redirect(action.getUniversalProfileRedirectAction().getLink()));
        return Unit.f159932a;
    }

    @Override // kotlin.InterfaceC88685p
    /* renamed from: a */
    public Function0<Unit> mo234083a(@NotNull final UniversalProfileButton.Action fragments) {
        Intrinsics.checkNotNullParameter(fragments, "fragments");
        if (fragments.getUniversalProfileRedirectAction() != null) {
            return new Function0() { // from class: tw1.g
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C74309h.m234082c(this.f300221d, fragments);
                }
            };
        }
        return null;
    }
}
