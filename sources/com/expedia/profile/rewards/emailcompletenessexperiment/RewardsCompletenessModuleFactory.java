package com.expedia.profile.rewards.emailcompletenessexperiment;

import a03.C0083j;
import a03.InterfaceC0087n;
import androidx.compose.animation.AbstractC1840u;
import androidx.compose.animation.C1811f;
import androidx.compose.animation.C1836s;
import androidx.compose.animation.InterfaceC1813g;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.AbstractC4086d1;
import androidx.view.InterfaceC4101i1;
import androidx.view.InterfaceC4121o;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.profile.dashboard.UniversalProfileContextProvider;
import com.expedia.profile.utils.RewardsTrackingProviderFactory;
import cy.UniversalProfileCompletenessQuery;
import java.util.UUID;
import kotlin.C53512x1;
import kotlin.C76888c1;
import kotlin.C88671k0;
import kotlin.C90423g0;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.UniversalProfileClientInfoInput;
import md0.UniversalProfileCompletenessModuleContextInput;
import md0.UniversalProfileCompletenessModuleRequestInput;
import md0.ot4;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import p662v4.C77246a;
import p692w4.AbstractC78835a;
import p692w4.C78837c;
import p723x0.C81225c;
import p727x4.C81550a;
import p727x4.C81552c;
import qw1.AbstractC63277x;
import qw1.C63276w;
import qw1.InterfaceC63254a;
import qw1.InterfaceC63274u;
import qw1.ProfileCompletenessState;
import rz2.C66892f0;
import tz2.InterfaceC74591w;
import vz2.AbstractC78634e;

/* compiled from: RewardsCompletenessModuleFactory.kt */
@Metadata(m122959d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0003¢\u0006\u0004\b\u000f\u0010\u0010J+\u0010\u0016\u001a\u00020\u000e2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0014H\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u0018\u0010\u0010J\u0019\u0010\u001b\u001a\u00020\u000e2\b\b\u0002\u0010\u001a\u001a\u00020\u0019H\u0007¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001dR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001eR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001fR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010 R\"\u0010\"\u001a\u00020!8\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R$\u0010)\u001a\u0004\u0018\u00010(8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.¨\u0006/"}, m122960d2 = {"Lcom/expedia/profile/rewards/emailcompletenessexperiment/RewardsCompletenessModuleFactory;", "", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "contextInputProvider", "Lcom/expedia/profile/utils/RewardsTrackingProviderFactory;", "trackingProvider", "Lqw1/a;", "profileCompletenessCardDismissManager", "Lcom/expedia/profile/dashboard/UniversalProfileContextProvider;", "upContextProvider", "<init>", "(Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;Lcom/expedia/profile/utils/RewardsTrackingProviderFactory;Lqw1/a;Lcom/expedia/profile/dashboard/UniversalProfileContextProvider;)V", "Lcom/expedia/profile/rewards/emailcompletenessexperiment/EmailPromptPosition;", "emailPromptPosition", "", "InitState", "(Lcom/expedia/profile/rewards/emailcompletenessexperiment/EmailPromptPosition;Landroidx/compose/runtime/a;I)V", "Lv/c1;", "", "visibleState", "Lkotlin/Function0;", "content", "AnimatedItem", "(Lv/c1;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V", "Init", "Landroidx/compose/ui/Modifier;", "modifier", "CompletenessModule", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "Lcom/expedia/profile/utils/RewardsTrackingProviderFactory;", "Lqw1/a;", "Lcom/expedia/profile/dashboard/UniversalProfileContextProvider;", "Lqw1/u;", "profileCompletenessViewModel", "Lqw1/u;", "getProfileCompletenessViewModel$profile_release", "()Lqw1/u;", "setProfileCompletenessViewModel$profile_release", "(Lqw1/u;)V", "Lcom/expedia/profile/rewards/emailcompletenessexperiment/RewardsEmailPromptViewModel;", "rewardsEmailPromptViewModel", "Lcom/expedia/profile/rewards/emailcompletenessexperiment/RewardsEmailPromptViewModel;", "getRewardsEmailPromptViewModel", "()Lcom/expedia/profile/rewards/emailcompletenessexperiment/RewardsEmailPromptViewModel;", "setRewardsEmailPromptViewModel", "(Lcom/expedia/profile/rewards/emailcompletenessexperiment/RewardsEmailPromptViewModel;)V", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class RewardsCompletenessModuleFactory {
    public static final int $stable = 8;

    @NotNull
    private final BexApiContextInputProvider contextInputProvider;

    @NotNull
    private final InterfaceC63254a profileCompletenessCardDismissManager;
    public InterfaceC63274u profileCompletenessViewModel;
    private RewardsEmailPromptViewModel rewardsEmailPromptViewModel;

    @NotNull
    private final RewardsTrackingProviderFactory trackingProvider;

    @NotNull
    private final UniversalProfileContextProvider upContextProvider;

    public RewardsCompletenessModuleFactory(@NotNull BexApiContextInputProvider contextInputProvider, @NotNull RewardsTrackingProviderFactory trackingProvider, @NotNull InterfaceC63254a profileCompletenessCardDismissManager, @NotNull UniversalProfileContextProvider upContextProvider) {
        Intrinsics.checkNotNullParameter(contextInputProvider, "contextInputProvider");
        Intrinsics.checkNotNullParameter(trackingProvider, "trackingProvider");
        Intrinsics.checkNotNullParameter(profileCompletenessCardDismissManager, "profileCompletenessCardDismissManager");
        Intrinsics.checkNotNullParameter(upContextProvider, "upContextProvider");
        this.contextInputProvider = contextInputProvider;
        this.trackingProvider = trackingProvider;
        this.profileCompletenessCardDismissManager = profileCompletenessCardDismissManager;
        this.upContextProvider = upContextProvider;
    }

    private final void AnimatedItem(final C76888c1<Boolean> c76888c1, final Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(830898190);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(c76888c1) : interfaceC3048aMo12172C.mo12203Q(c76888c1) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function2) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(830898190, i15, -1, "com.expedia.profile.rewards.emailcompletenessexperiment.RewardsCompletenessModuleFactory.AnimatedItem (RewardsCompletenessModuleFactory.kt:132)");
            }
            AbstractC1840u abstractC1840uM6522o = C1836s.m6522o(null, 0.0f, 3, null);
            InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
            C1811f.m6366f(c76888c1, null, abstractC1840uM6522o.m6605c(C1836s.m6520m(null, companion.m12809l(), false, null, 13, null)), C1836s.m6524q(null, 0.0f, 3, null).m6615c(C1836s.m6487A(null, companion.m12809l(), false, null, 13, null)), null, C76975c.m241308e(316220470, true, new Function3<InterfaceC1813g, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.profile.rewards.emailcompletenessexperiment.RewardsCompletenessModuleFactory.AnimatedItem.1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1813g interfaceC1813g, InterfaceC3048a interfaceC3048a2, Integer num) {
                    invoke(interfaceC1813g, interfaceC3048a2, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(InterfaceC1813g AnimatedVisibility, InterfaceC3048a interfaceC3048a2, int i16) {
                    Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(316220470, i16, -1, "com.expedia.profile.rewards.emailcompletenessexperiment.RewardsCompletenessModuleFactory.AnimatedItem.<anonymous> (RewardsCompletenessModuleFactory.kt:138)");
                    }
                    function2.invoke(interfaceC3048a2, 0);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }, interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 200064 | C76888c1.f312130d | (i15 & 14), 18);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.profile.rewards.emailcompletenessexperiment.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RewardsCompletenessModuleFactory.AnimatedItem$lambda$9(this.f54801d, c76888c1, function2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AnimatedItem$lambda$9(RewardsCompletenessModuleFactory rewardsCompletenessModuleFactory, C76888c1 c76888c1, Function2 function2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        rewardsCompletenessModuleFactory.AnimatedItem(c76888c1, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CompletenessModule$lambda$8(RewardsCompletenessModuleFactory rewardsCompletenessModuleFactory, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        rewardsCompletenessModuleFactory.CompletenessModule(modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Init$lambda$0(RewardsCompletenessModuleFactory rewardsCompletenessModuleFactory, EmailPromptPosition emailPromptPosition, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        rewardsCompletenessModuleFactory.Init(emailPromptPosition, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    private final void InitState(final EmailPromptPosition emailPromptPosition, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1696801619);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(emailPromptPosition) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(this) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1696801619, i15, -1, "com.expedia.profile.rewards.emailcompletenessexperiment.RewardsCompletenessModuleFactory.InitState (RewardsCompletenessModuleFactory.kt:55)");
            }
            ContextInput contextInput = this.contextInputProvider.getContextInput();
            UniversalProfileClientInfoInput universalProfileClientInfoInput = new UniversalProfileClientInfoInput(null, ot4.f197256g, 1, null);
            AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
            UniversalProfileCompletenessQuery universalProfileCompletenessQuery = new UniversalProfileCompletenessQuery(contextInput, new UniversalProfileCompletenessModuleContextInput(companion.m146518b(new UniversalProfileCompletenessModuleRequestInput(null, null, companion.m146518b("page.User.Rewards"), null, 11, null)), null, null, 6, null), universalProfileClientInfoInput);
            final InterfaceC0087n interfaceC0087nM209699x = C66892f0.m209699x(universalProfileCompletenessQuery, AbstractC78634e.b.f322201b, false, false, interfaceC3048aMo12172C, UniversalProfileCompletenessQuery.f72152e | 384 | (AbstractC78634e.b.f322202c << 3), 8);
            final C0083j c0083jM209696u = C66892f0.m209696u(interfaceC3048aMo12172C, 0);
            final InterfaceC74591w interfaceC74591wCreateRewardsProvider = this.trackingProvider.createRewardsProvider();
            final NoOpAccountActionHandler noOpAccountActionHandler = new NoOpAccountActionHandler();
            interfaceC3048aMo12172C.mo12271u(1361630534);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(interfaceC0087nM209699x) | interfaceC3048aMo12172C.mo12203Q(c0083jM209696u) | interfaceC3048aMo12172C.mo12203Q(this) | interfaceC3048aMo12172C.mo12203Q(interfaceC74591wCreateRewardsProvider) | interfaceC3048aMo12172C.mo12268t(noOpAccountActionHandler);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                i16 = i15;
                Function0 function0 = new Function0() { // from class: com.expedia.profile.rewards.emailcompletenessexperiment.d
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return RewardsCompletenessModuleFactory.InitState$lambda$2$lambda$1(interfaceC0087nM209699x, c0083jM209696u, this, interfaceC74591wCreateRewardsProvider, noOpAccountActionHandler);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(function0);
                objMo12199O = function0;
            } else {
                i16 = i15;
            }
            Function0 function02 = (Function0) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1759078852);
            Object[] objArr = new Object[0];
            interfaceC3048aMo12172C.mo12271u(1328254843);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion2 = InterfaceC3048a.INSTANCE;
            if (objMo12199O2 == companion2.m12453a()) {
                objMo12199O2 = new Function0<String>() { // from class: com.expedia.profile.rewards.emailcompletenessexperiment.RewardsCompletenessModuleFactory$InitState$$inlined$profileViewModel$1
                    @Override // kotlin.jvm.functions.Function0
                    public final String invoke() {
                        return UUID.randomUUID().toString();
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            String str = (String) C81225c.m256795d(objArr, null, null, (Function0) objMo12199O2, interfaceC3048aMo12172C, 3072, 6);
            C88671k0 c88671k0 = new C88671k0(function02);
            interfaceC3048aMo12172C.mo12197N(1729797275);
            C81550a c81550a = C81550a.f337110a;
            InterfaceC4101i1 interfaceC4101i1M258235a = c81550a.m258235a(interfaceC3048aMo12172C, 6);
            if (interfaceC4101i1M258235a == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            Object objM258242e = C81552c.m258242e(Reflection.m123839c(C63276w.class), interfaceC4101i1M258235a, str, c88671k0, interfaceC4101i1M258235a instanceof InterfaceC4121o ? ((InterfaceC4121o) interfaceC4101i1M258235a).getDefaultViewModelCreationExtras() : AbstractC78835a.a.f323498b, interfaceC3048aMo12172C, 0, 0);
            interfaceC3048aMo12172C.mo12221Z();
            interfaceC3048aMo12172C.mo12262r();
            setProfileCompletenessViewModel$profile_release((InterfaceC63274u) objM258242e);
            Unit unit = Unit.f159932a;
            interfaceC3048aMo12172C.mo12271u(1361643933);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(this) | interfaceC3048aMo12172C.mo12203Q(universalProfileCompletenessQuery);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O3 == companion2.m12453a()) {
                objMo12199O3 = new RewardsCompletenessModuleFactory$InitState$2$1(this, universalProfileCompletenessQuery, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(unit, (Function2) objMo12199O3, interfaceC3048aMo12172C, 6);
            interfaceC3048aMo12172C.mo12271u(1361648869);
            boolean zMo12203Q3 = interfaceC3048aMo12172C.mo12203Q(this) | ((i16 & 14) == 4);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q3 || objMo12199O4 == companion2.m12453a()) {
                objMo12199O4 = new Function1() { // from class: com.expedia.profile.rewards.emailcompletenessexperiment.e
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return RewardsCompletenessModuleFactory.InitState$lambda$5$lambda$4(this.f54817d, emailPromptPosition, (AbstractC78835a) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            Function1 function1 = (Function1) objMo12199O4;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12197N(419377738);
            InterfaceC4101i1 interfaceC4101i1M258235a2 = c81550a.m258235a(interfaceC3048aMo12172C, 6);
            if (interfaceC4101i1M258235a2 == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            KClass kClassM123839c = Reflection.m123839c(RewardsEmailPromptViewModelImpl.class);
            C78837c c78837c = new C78837c();
            c78837c.m247559a(Reflection.m123839c(RewardsEmailPromptViewModelImpl.class), function1);
            Object objM258242e2 = C81552c.m258242e(kClassM123839c, interfaceC4101i1M258235a2, null, c78837c.m247560b(), interfaceC4101i1M258235a2 instanceof InterfaceC4121o ? ((InterfaceC4121o) interfaceC4101i1M258235a2).getDefaultViewModelCreationExtras() : AbstractC78835a.a.f323498b, interfaceC3048aMo12172C, 0, 0);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            interfaceC3048aMo12172C.mo12221Z();
            this.rewardsEmailPromptViewModel = (RewardsEmailPromptViewModel) objM258242e2;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.profile.rewards.emailcompletenessexperiment.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RewardsCompletenessModuleFactory.InitState$lambda$6(this.f54819d, emailPromptPosition, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AbstractC4086d1 InitState$lambda$2$lambda$1(InterfaceC0087n interfaceC0087n, C0083j c0083j, RewardsCompletenessModuleFactory rewardsCompletenessModuleFactory, InterfaceC74591w interfaceC74591w, NoOpAccountActionHandler noOpAccountActionHandler) {
        return new C63276w(interfaceC0087n, c0083j, rewardsCompletenessModuleFactory.profileCompletenessCardDismissManager, interfaceC74591w, noOpAccountActionHandler);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final RewardsEmailPromptViewModelImpl InitState$lambda$5$lambda$4(RewardsCompletenessModuleFactory rewardsCompletenessModuleFactory, EmailPromptPosition emailPromptPosition, AbstractC78835a viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
        return new RewardsEmailPromptViewModelImpl(rewardsCompletenessModuleFactory.getProfileCompletenessViewModel$profile_release(), emailPromptPosition);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InitState$lambda$6(RewardsCompletenessModuleFactory rewardsCompletenessModuleFactory, EmailPromptPosition emailPromptPosition, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        rewardsCompletenessModuleFactory.InitState(emailPromptPosition, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    public final void CompletenessModule(final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1681692942);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(this) ? 32 : 16;
        }
        int i18 = i16;
        if ((i18 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1681692942, i18, -1, "com.expedia.profile.rewards.emailcompletenessexperiment.RewardsCompletenessModuleFactory.CompletenessModule (RewardsCompletenessModuleFactory.kt:106)");
            }
            ProfileCompletenessState profileCompletenessState = (ProfileCompletenessState) C77246a.m242495c(getProfileCompletenessViewModel$profile_release().getState(), null, null, null, interfaceC3048aMo12172C, 0, 7).getValue();
            AbstractC63277x prompt = profileCompletenessState != null ? profileCompletenessState.getPrompt() : null;
            if (prompt != null) {
                interfaceC3048aMo12172C.mo12271u(-480905217);
                if (prompt instanceof AbstractC63277x.ProfileCompletenessPrompt) {
                    AnimatedItem(((AbstractC63277x.ProfileCompletenessPrompt) prompt).m196770d(), C76975c.m241308e(1534426123, true, new RewardsCompletenessModuleFactory$CompletenessModule$1$1(prompt, modifier, this), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, C76888c1.f312130d | 48 | ((i18 << 3) & 896));
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.profile.rewards.emailcompletenessexperiment.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RewardsCompletenessModuleFactory.CompletenessModule$lambda$8(this.f54805d, modifier, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public final void Init(@NotNull final EmailPromptPosition emailPromptPosition, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(emailPromptPosition, "emailPromptPosition");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1512929304);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(emailPromptPosition) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(this) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1512929304, i15, -1, "com.expedia.profile.rewards.emailcompletenessexperiment.RewardsCompletenessModuleFactory.Init (RewardsCompletenessModuleFactory.kt:46)");
            }
            InitState(emailPromptPosition, interfaceC3048aMo12172C, i15 & WebSocketProtocol.PAYLOAD_SHORT);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.profile.rewards.emailcompletenessexperiment.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RewardsCompletenessModuleFactory.Init$lambda$0(this.f54809d, emailPromptPosition, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @NotNull
    public final InterfaceC63274u getProfileCompletenessViewModel$profile_release() {
        InterfaceC63274u interfaceC63274u = this.profileCompletenessViewModel;
        if (interfaceC63274u != null) {
            return interfaceC63274u;
        }
        Intrinsics.m123828w("profileCompletenessViewModel");
        return null;
    }

    public final RewardsEmailPromptViewModel getRewardsEmailPromptViewModel() {
        return this.rewardsEmailPromptViewModel;
    }

    public final void setProfileCompletenessViewModel$profile_release(@NotNull InterfaceC63274u interfaceC63274u) {
        Intrinsics.checkNotNullParameter(interfaceC63274u, "<set-?>");
        this.profileCompletenessViewModel = interfaceC63274u;
    }

    public final void setRewardsEmailPromptViewModel(RewardsEmailPromptViewModel rewardsEmailPromptViewModel) {
        this.rewardsEmailPromptViewModel = rewardsEmailPromptViewModel;
    }
}
