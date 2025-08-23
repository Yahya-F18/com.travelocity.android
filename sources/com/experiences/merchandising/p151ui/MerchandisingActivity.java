package com.experiences.merchandising.p151ui;

import android.os.Bundle;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.AbstractC1524s;
import androidx.view.C1525t;
import androidx.view.C4092f1;
import androidx.view.C4095g1;
import androidx.view.C4098h1;
import androidx.view.ComponentActivity;
import bh3.MerchandisingScreenState;
import ch3.C8214n;
import com.expedia.bookings.androidcommon.template.block.composer.BlockComposer;
import com.expedia.bookings.utils.navigation.INavUtilsWrapper;
import com.experiences.merchandising.p151ui.MerchandisingActivity;
import gh3.C30138k;
import gh3.InterfaceC30128a;
import kotlin.C53493s2;
import kotlin.InterfaceC53426d3;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KFunction;
import org.jetbrains.annotations.NotNull;
import p163d.C21021e;
import p658v0.C76975c;
import p692w4.AbstractC78835a;
import ug3.C75623d;
import ug3.InterfaceC75622c;

/* compiled from: MerchandisingActivity.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\b\u0010\tR\u001b\u0010\u000f\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\"\u0010\u0011\u001a\u00020\u00108\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R(\u0010\u0018\u001a\u00020\u00178\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b\u0018\u0010\u0019\u0012\u0004\b\u001e\u0010\u0003\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\"\u0010 \u001a\u00020\u001f8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%¨\u0006(²\u0006\f\u0010'\u001a\u00020&8\nX\u008a\u0084\u0002"}, m122960d2 = {"Lcom/experiences/merchandising/ui/MerchandisingActivity;", "Lcom/expedia/bookings/androidcommon/ui/AbstractAppCompatActivity;", "<init>", "()V", "", "addOnBackPressedCallback", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Lgh3/a;", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lgh3/a;", "viewModel", "Lug3/d;", "merchandisingActionHandler", "Lug3/d;", "getMerchandisingActionHandler", "()Lug3/d;", "setMerchandisingActionHandler", "(Lug3/d;)V", "Lcom/expedia/bookings/utils/navigation/INavUtilsWrapper;", "navUtils", "Lcom/expedia/bookings/utils/navigation/INavUtilsWrapper;", "getNavUtils", "()Lcom/expedia/bookings/utils/navigation/INavUtilsWrapper;", "setNavUtils", "(Lcom/expedia/bookings/utils/navigation/INavUtilsWrapper;)V", "getNavUtils$annotations", "Lcom/expedia/bookings/androidcommon/template/block/composer/BlockComposer;", "blockComposer", "Lcom/expedia/bookings/androidcommon/template/block/composer/BlockComposer;", "getBlockComposer", "()Lcom/expedia/bookings/androidcommon/template/block/composer/BlockComposer;", "setBlockComposer", "(Lcom/expedia/bookings/androidcommon/template/block/composer/BlockComposer;)V", "Lbh3/a;", "state", "merchandising_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class MerchandisingActivity extends Hilt_MerchandisingActivity {
    public static final int $stable = 8;
    public BlockComposer blockComposer;
    public C75623d merchandisingActionHandler;
    public INavUtilsWrapper navUtils;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel = new C4092f1(Reflection.m123839c(C30138k.class), new C18539d(this), new C18538c(this), new C18540e(null, this));

    /* compiled from: MerchandisingActivity.kt */
    @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"com/experiences/merchandising/ui/MerchandisingActivity$a", "Landroidx/activity/s;", "", "handleOnBackPressed", "()V", "merchandising_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.experiences.merchandising.ui.MerchandisingActivity$a */
    public static final class C18536a extends AbstractC1524s {
        public C18536a() {
            super(true);
        }

        @Override // androidx.view.AbstractC1524s
        public void handleOnBackPressed() {
            MerchandisingActivity.this.getNavUtils().goToLaunchScreen(MerchandisingActivity.this, false);
        }
    }

    /* compiled from: MerchandisingActivity.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.experiences.merchandising.ui.MerchandisingActivity$b */
    public static final class C18537b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* compiled from: MerchandisingActivity.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: com.experiences.merchandising.ui.MerchandisingActivity$b$a */
        public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ MerchandisingActivity f60347d;

            /* compiled from: MerchandisingActivity.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            /* renamed from: com.experiences.merchandising.ui.MerchandisingActivity$b$a$a, reason: collision with other inner class name */
            public /* synthetic */ class C89589a extends FunctionReferenceImpl implements Function0<Unit> {
                public C89589a(Object obj) {
                    super(0, obj, C1525t.class, "onBackPressed", "onBackPressed()V", 0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f159932a;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    ((C1525t) this.receiver).m4808l();
                }
            }

            public a(MerchandisingActivity merchandisingActivity) {
                this.f60347d = merchandisingActivity;
            }

            /* renamed from: h */
            public static final MerchandisingScreenState m48621h(InterfaceC53426d3<MerchandisingScreenState> interfaceC53426d3) {
                return interfaceC53426d3.getValue();
            }

            /* renamed from: i */
            public static final Unit m48622i(MerchandisingActivity merchandisingActivity, InterfaceC75622c action) {
                Intrinsics.checkNotNullParameter(action, "action");
                if (action instanceof InterfaceC75622c.j) {
                    merchandisingActivity.getViewModel().mo89876I1(action);
                } else {
                    merchandisingActivity.getMerchandisingActionHandler().m236952b(merchandisingActivity, action);
                }
                return Unit.f159932a;
            }

            /* renamed from: g */
            public final void m48623g(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-95641386, i14, -1, "com.experiences.merchandising.ui.MerchandisingActivity.onCreate.<anonymous>.<anonymous> (MerchandisingActivity.kt:45)");
                }
                MerchandisingScreenState merchandisingScreenStateM48621h = m48621h(C53493s2.m167615b(this.f60347d.getViewModel().getState(), null, interfaceC3048a, 0, 1));
                BlockComposer blockComposer = this.f60347d.getBlockComposer();
                C1525t onBackPressedDispatcher = this.f60347d.getOnBackPressedDispatcher();
                interfaceC3048a.mo12271u(881759320);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(onBackPressedDispatcher);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new C89589a(onBackPressedDispatcher);
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                Function0 function0 = (Function0) ((KFunction) objMo12199O);
                interfaceC3048a.mo12271u(881761860);
                boolean zMo12203Q2 = interfaceC3048a.mo12203Q(this.f60347d);
                final MerchandisingActivity merchandisingActivity = this.f60347d;
                Object objMo12199O2 = interfaceC3048a.mo12199O();
                if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: ch3.b
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return MerchandisingActivity.C18537b.a.m48622i(merchandisingActivity, (InterfaceC75622c) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O2);
                }
                interfaceC3048a.mo12262r();
                C8214n.m33594v(merchandisingScreenStateM48621h, blockComposer, function0, (Function1) objMo12199O2, interfaceC3048a, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m48623g(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        public C18537b() {
        }

        /* renamed from: a */
        public final void m48619a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-948297412, i14, -1, "com.experiences.merchandising.ui.MerchandisingActivity.onCreate.<anonymous> (MerchandisingActivity.kt:44)");
            }
            kotlin.Function0.m31516e(C76975c.m241308e(-95641386, true, new a(MerchandisingActivity.this), interfaceC3048a, 54), interfaceC3048a, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m48619a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ActivityViewModelLazy.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/lifecycle/d1;", "VM", "Landroidx/lifecycle/g1$c;", "invoke", "()Landroidx/lifecycle/g1$c;", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
    /* renamed from: com.experiences.merchandising.ui.MerchandisingActivity$c */
    public static final class C18538c extends Lambda implements Function0<C4095g1.c> {

        /* renamed from: d */
        public final /* synthetic */ ComponentActivity f60348d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C18538c(ComponentActivity componentActivity) {
            super(0);
            this.f60348d = componentActivity;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final C4095g1.c invoke() {
            return this.f60348d.getDefaultViewModelProviderFactory();
        }
    }

    /* compiled from: ActivityViewModelLazy.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/lifecycle/d1;", "VM", "Landroidx/lifecycle/h1;", "invoke", "()Landroidx/lifecycle/h1;", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
    /* renamed from: com.experiences.merchandising.ui.MerchandisingActivity$d */
    public static final class C18539d extends Lambda implements Function0<C4098h1> {

        /* renamed from: d */
        public final /* synthetic */ ComponentActivity f60349d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C18539d(ComponentActivity componentActivity) {
            super(0);
            this.f60349d = componentActivity;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final C4098h1 invoke() {
            return this.f60349d.getViewModelStore();
        }
    }

    /* compiled from: ActivityViewModelLazy.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/lifecycle/d1;", "VM", "Lw4/a;", "invoke", "()Lw4/a;", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
    /* renamed from: com.experiences.merchandising.ui.MerchandisingActivity$e */
    public static final class C18540e extends Lambda implements Function0<AbstractC78835a> {

        /* renamed from: d */
        public final /* synthetic */ Function0 f60350d;

        /* renamed from: e */
        public final /* synthetic */ ComponentActivity f60351e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C18540e(Function0 function0, ComponentActivity componentActivity) {
            super(0);
            this.f60350d = function0;
            this.f60351e = componentActivity;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final AbstractC78835a invoke() {
            AbstractC78835a abstractC78835a;
            Function0 function0 = this.f60350d;
            return (function0 == null || (abstractC78835a = (AbstractC78835a) function0.invoke()) == null) ? this.f60351e.getDefaultViewModelCreationExtras() : abstractC78835a;
        }
    }

    private final void addOnBackPressedCallback() {
        getOnBackPressedDispatcher().m4805i(this, new C18536a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final InterfaceC30128a getViewModel() {
        return (InterfaceC30128a) this.viewModel.getValue();
    }

    @NotNull
    public final BlockComposer getBlockComposer() {
        BlockComposer blockComposer = this.blockComposer;
        if (blockComposer != null) {
            return blockComposer;
        }
        Intrinsics.m123828w("blockComposer");
        return null;
    }

    @NotNull
    public final C75623d getMerchandisingActionHandler() {
        C75623d c75623d = this.merchandisingActionHandler;
        if (c75623d != null) {
            return c75623d;
        }
        Intrinsics.m123828w("merchandisingActionHandler");
        return null;
    }

    @NotNull
    public final INavUtilsWrapper getNavUtils() {
        INavUtilsWrapper iNavUtilsWrapper = this.navUtils;
        if (iNavUtilsWrapper != null) {
            return iNavUtilsWrapper;
        }
        Intrinsics.m123828w("navUtils");
        return null;
    }

    @Override // com.experiences.merchandising.p151ui.Hilt_MerchandisingActivity, com.expedia.bookings.androidcommon.p071ui.AbstractAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getIntent().getBooleanExtra("navigateToHomeScreenOnBack", true)) {
            addOnBackPressedCallback();
        }
        C21021e.m61612b(this, null, C76975c.m241306c(-948297412, true, new C18537b()), 1, null);
    }

    public final void setBlockComposer(@NotNull BlockComposer blockComposer) {
        Intrinsics.checkNotNullParameter(blockComposer, "<set-?>");
        this.blockComposer = blockComposer;
    }

    public final void setMerchandisingActionHandler(@NotNull C75623d c75623d) {
        Intrinsics.checkNotNullParameter(c75623d, "<set-?>");
        this.merchandisingActionHandler = c75623d;
    }

    public final void setNavUtils(@NotNull INavUtilsWrapper iNavUtilsWrapper) {
        Intrinsics.checkNotNullParameter(iNavUtilsWrapper, "<set-?>");
        this.navUtils = iNavUtilsWrapper;
    }

    public static /* synthetic */ void getNavUtils$annotations() {
    }
}
