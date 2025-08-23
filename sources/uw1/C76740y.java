package uw1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.C88646c;
import kotlin.InterfaceC88685p;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import tm.UniversalProfileAdditionalTravelerCreateAction;
import tm.UniversalProfileBasicInformationFormAction;
import tm.UniversalProfileButton;
import tm.UniversalProfileContactInformationFormAction;
import uw1.InterfaceC76717b;

/* compiled from: TravelerInfoProfileButtonOnClickProvider.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\f¨\u0006\r"}, m122960d2 = {"Luw1/y;", "Lzv1/p;", "Luw1/c;", "actionHandler", "<init>", "(Luw1/c;)V", "Ltm/g3$a;", "fragments", "Lkotlin/Function0;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ltm/g3$a;)Lkotlin/jvm/functions/Function0;", "Luw1/c;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: uw1.y */
/* loaded from: classes18.dex */
public final class C76740y implements InterfaceC88685p {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC76718c actionHandler;

    public C76740y(@NotNull InterfaceC76718c actionHandler) {
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        this.actionHandler = actionHandler;
    }

    /* renamed from: e */
    public static final Unit m240440e(C76740y c76740y) {
        c76740y.actionHandler.handle(InterfaceC76717b.c.f311229a);
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final Unit m240441f(C76740y c76740y) {
        c76740y.actionHandler.handle(InterfaceC76717b.b.f311227a);
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m240442g(C76740y c76740y, InterfaceC46486m0 interfaceC46486m0) {
        c76740y.actionHandler.handle(new InterfaceC76717b.Redirect(((UniversalProfileAdditionalTravelerCreateAction) interfaceC46486m0).getRedirectUrl()));
        return Unit.f159932a;
    }

    @Override // kotlin.InterfaceC88685p
    /* renamed from: a */
    public Function0<Unit> mo234083a(@NotNull UniversalProfileButton.Action fragments) {
        Intrinsics.checkNotNullParameter(fragments, "fragments");
        final InterfaceC46486m0 interfaceC46486m0 = (InterfaceC46486m0) C88646c.m278535a(fragments.getUniversalProfileContactInformationFormAction(), fragments.getUniversalProfileBasicInformationFormAction(), fragments.getUniversalProfileAdditionalTravelerCreateAction());
        if (interfaceC46486m0 instanceof UniversalProfileContactInformationFormAction) {
            return new Function0() { // from class: uw1.v
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C76740y.m240440e(this.f311325d);
                }
            };
        }
        if (interfaceC46486m0 instanceof UniversalProfileBasicInformationFormAction) {
            return new Function0() { // from class: uw1.w
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C76740y.m240441f(this.f311326d);
                }
            };
        }
        if (interfaceC46486m0 instanceof UniversalProfileAdditionalTravelerCreateAction) {
            return new Function0() { // from class: uw1.x
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C76740y.m240442g(this.f311327d, interfaceC46486m0);
                }
            };
        }
        return null;
    }
}
