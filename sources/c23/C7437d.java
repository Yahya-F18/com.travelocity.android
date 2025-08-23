package c23;

import a13.InterfaceC0113a;
import androidx.view.AbstractC4086d1;
import b23.AbstractC5920q0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import f23.InterfaceC26302c;
import j03.IdentityLayoutQuery;
import j03.InterfaceC35906e;
import java.util.Iterator;
import java.util.Map;
import kotlin.C33721b0;
import kotlin.C53493s2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import o03.Layout;
import org.jetbrains.annotations.NotNull;
import p760y0.SnapshotStateMap;
import r03.C63530c;
import t03.AbstractC71317s;

/* compiled from: NavigationViewModel.kt */
@Metadata(m122959d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\n¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\n¢\u0006\u0004\b\u0013\u0010\u0012R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R.\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R*\u0010/\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010(8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R.\u00109\u001a\u000e\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u000202008\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\"\u0010A\u001a\u00020:8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R$\u0010G\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010\u0010\"\u0004\bE\u0010FR$\u0010O\u001a\u0004\u0018\u00010H8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bI\u0010J\u001a\u0004\bK\u0010L\"\u0004\bM\u0010N¨\u0006P"}, m122960d2 = {"Lc23/d;", "Landroidx/lifecycle/d1;", "Li7/b0;", "navController", "La13/a;", "socialModule", "Lj03/e;", "networkingModule", "Lkotlin/Function1;", "Lb23/q0;", "", "actionHandler", "<init>", "(Li7/b0;La13/a;Lj03/e;Lkotlin/jvm/functions/Function1;)V", "Lo03/c7;", "r3", "()Lo03/c7;", "o3", "()V", "p3", "d", "Li7/b0;", "t3", "()Li7/b0;", "A3", "(Li7/b0;)V", "e", "La13/a;", "x3", "()La13/a;", PhoneLaunchActivity.TAG, "Lj03/e;", "u3", "()Lj03/e;", "g", "Lkotlin/jvm/functions/Function1;", "q3", "()Lkotlin/jvm/functions/Function1;", "y3", "(Lkotlin/jvm/functions/Function1;)V", "Lkotlin/Function0;", "h", "Lkotlin/jvm/functions/Function0;", "v3", "()Lkotlin/jvm/functions/Function0;", "B3", "(Lkotlin/jvm/functions/Function0;)V", "onSharedUIScreenFinished", "Ly0/x;", "", "Lf23/c;", "i", "Ly0/x;", "s3", "()Ly0/x;", "setListOfViewModelInstance", "(Ly0/x;)V", "listOfViewModelInstance", "", "j", "I", "w3", "()I", "D3", "(I)V", "screenCounter", "k", "Lo03/c7;", "getLayout", "z3", "(Lo03/c7;)V", "layout", "Lc23/e;", "l", "Lc23/e;", "w2", "()Lc23/e;", "C3", "(Lc23/e;)V", "screenContext", "ui_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: c23.d */
/* loaded from: classes3.dex */
public final class C7437d extends AbstractC4086d1 {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public C33721b0 navController;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC0113a socialModule;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC35906e networkingModule;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public Function1<? super AbstractC5920q0, Unit> actionHandler;

    /* renamed from: h, reason: from kotlin metadata */
    public Function0<Unit> onSharedUIScreenFinished;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public SnapshotStateMap<String, InterfaceC26302c> listOfViewModelInstance;

    /* renamed from: j, reason: from kotlin metadata */
    public int screenCounter;

    /* renamed from: k, reason: from kotlin metadata */
    public Layout layout;

    /* renamed from: l, reason: from kotlin metadata */
    public AbstractC7438e screenContext;

    public C7437d(@NotNull C33721b0 navController, @NotNull InterfaceC0113a socialModule, @NotNull InterfaceC35906e networkingModule, @NotNull Function1<? super AbstractC5920q0, Unit> actionHandler) {
        Intrinsics.checkNotNullParameter(navController, "navController");
        Intrinsics.checkNotNullParameter(socialModule, "socialModule");
        Intrinsics.checkNotNullParameter(networkingModule, "networkingModule");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        this.navController = navController;
        this.socialModule = socialModule;
        this.networkingModule = networkingModule;
        this.actionHandler = actionHandler;
        this.listOfViewModelInstance = C53493s2.m167621h();
        this.screenCounter = 1;
    }

    /* renamed from: A3 */
    public final void m31243A3(@NotNull C33721b0 c33721b0) {
        Intrinsics.checkNotNullParameter(c33721b0, "<set-?>");
        this.navController = c33721b0;
    }

    /* renamed from: B3 */
    public final void m31244B3(Function0<Unit> function0) {
        this.onSharedUIScreenFinished = function0;
    }

    /* renamed from: C3 */
    public final void m31245C3(AbstractC7438e abstractC7438e) {
        this.screenContext = abstractC7438e;
    }

    /* renamed from: D3 */
    public final void m31246D3(int i14) {
        this.screenCounter = i14;
    }

    /* renamed from: o3 */
    public final void m31247o3() {
        this.layout = null;
        this.screenContext = null;
    }

    /* renamed from: p3 */
    public final void m31248p3() {
        Iterator<Map.Entry<String, InterfaceC26302c>> it = this.listOfViewModelInstance.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().mo78076d2();
        }
        this.listOfViewModelInstance.clear();
        this.screenCounter = 1;
    }

    @NotNull
    /* renamed from: q3 */
    public final Function1<AbstractC5920q0, Unit> m31249q3() {
        return this.actionHandler;
    }

    /* renamed from: r3 */
    public final Layout m31250r3() {
        IdentityLayoutQuery.Data dataMo223021a;
        IdentityLayoutQuery.IdentityLayout identityLayout;
        Layout layout = this.layout;
        if (layout != null) {
            return layout;
        }
        AbstractC7438e abstractC7438e = this.screenContext;
        if (abstractC7438e != null) {
            InterfaceC35906e interfaceC35906e = this.networkingModule;
            Intrinsics.m123812g(abstractC7438e);
            AbstractC71317s<IdentityLayoutQuery.Data> abstractC71317sMo107336f = interfaceC35906e.mo107336f(abstractC7438e.getContext());
            if (abstractC71317sMo107336f != null && (dataMo223021a = abstractC71317sMo107336f.mo223021a()) != null && (identityLayout = dataMo223021a.getIdentityLayout()) != null) {
                return C63530c.m197842n(identityLayout);
            }
        }
        return null;
    }

    @NotNull
    /* renamed from: s3 */
    public final SnapshotStateMap<String, InterfaceC26302c> m31251s3() {
        return this.listOfViewModelInstance;
    }

    @NotNull
    /* renamed from: t3, reason: from getter */
    public final C33721b0 getNavController() {
        return this.navController;
    }

    @NotNull
    /* renamed from: u3, reason: from getter */
    public final InterfaceC35906e getNetworkingModule() {
        return this.networkingModule;
    }

    /* renamed from: v3 */
    public final Function0<Unit> m31254v3() {
        return this.onSharedUIScreenFinished;
    }

    /* renamed from: w2, reason: from getter */
    public final AbstractC7438e getScreenContext() {
        return this.screenContext;
    }

    /* renamed from: w3, reason: from getter */
    public final int getScreenCounter() {
        return this.screenCounter;
    }

    @NotNull
    /* renamed from: x3, reason: from getter */
    public final InterfaceC0113a getSocialModule() {
        return this.socialModule;
    }

    /* renamed from: y3 */
    public final void m31258y3(@NotNull Function1<? super AbstractC5920q0, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.actionHandler = function1;
    }

    /* renamed from: z3 */
    public final void m31259z3(Layout layout) {
        this.layout = layout;
    }
}
