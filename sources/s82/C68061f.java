package s82;

import android.content.Context;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import g82.AbstractC29130b;
import java.util.List;
import ke.UiBanner;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import md0.IdentityAccountTakeOverInput;
import org.jetbrains.annotations.NotNull;
import p251fw.IdentityResendOTPAction;
import p251fw.IdentityVerifyOTPAction;
import tz2.InterfaceC74590v;

/* compiled from: VerifyOTPActionHandler.kt */
@Metadata(m122959d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001Ba\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012<\b\u0002\u0010\r\u001a6\u0012\u0015\u0012\u0013\u0018\u00010\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0015\u0012\u0013\u0018\u00010\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0014\u0010\u0013J\u0015\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\b¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\u0005¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\u0005¢\u0006\u0004\b\u001a\u0010\u0019J\r\u0010\u001b\u001a\u00020\u0005¢\u0006\u0004\b\u001b\u0010\u0019J\r\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u0004\u0018\u00010\u001f¢\u0006\u0004\b \u0010!J\u0015\u0010$\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\"¢\u0006\u0004\b$\u0010%J\u001d\u0010)\u001a\u00020\u00052\u000e\u0010(\u001a\n\u0012\u0004\u0012\u00020'\u0018\u00010&¢\u0006\u0004\b)\u0010*J\u001b\u0010-\u001a\u00020\u00052\f\u0010,\u001a\b\u0012\u0004\u0012\u00020+0&¢\u0006\u0004\b-\u0010*J\u0015\u0010/\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010.¢\u0006\u0004\b/\u00100J\u001d\u00102\u001a\u00020\u00052\u000e\u0010,\u001a\n\u0012\u0004\u0012\u000201\u0018\u00010&¢\u0006\u0004\b2\u0010*J\u001b\u00103\u001a\u00020\u00052\f\u0010,\u001a\b\u0012\u0004\u0012\u00020+0&¢\u0006\u0004\b3\u0010*J\u0015\u00104\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010.¢\u0006\u0004\b4\u00100J\u0015\u00106\u001a\u00020\u00052\u0006\u00105\u001a\u00020\b¢\u0006\u0004\b6\u0010\u0017J\u000f\u00107\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b7\u00108R\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<RH\u0010\r\u001a6\u0012\u0015\u0012\u0013\u0018\u00010\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0015\u0012\u0013\u0018\u00010\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\u00050\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010=¨\u0006>"}, m122960d2 = {"Ls82/f;", "", "Ls82/d0;", "viewModel", "Lkotlin/Function0;", "", "onBackClicked", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "redirectContext", "toast", "onPageCompleted", "<init>", "(Ls82/d0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;)V", "Landroid/content/Context;", "context", "l", "(Landroid/content/Context;)V", "n", "otpInput", "i", "(Ljava/lang/String;)V", "k", "()V", "h", "j", "", "u", "()Z", "Lke/h3;", "t", "()Lke/h3;", "Ltz2/v;", "tracking", "r", "(Ltz2/v;)V", "", "Lfw/h7$a;", "accountTakeOverWidgets", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/util/List;)V", "Lmd0/yh1;", "identityAccountTakeOverInputs", "s", "", "g", "()Ljava/util/List;", "Lfw/g5$a;", "d", "q", PhoneLaunchActivity.TAG, "value", "p", "e", "()Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ls82/d0;", "b", "Lkotlin/jvm/functions/Function0;", "Lkotlin/jvm/functions/Function2;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: s82.f */
/* loaded from: classes19.dex */
public final class C68061f {

    /* renamed from: a, reason: from kotlin metadata */
    public final C68059d0 viewModel;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Function0<Unit> onBackClicked;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Function2<String, String, Unit> onPageCompleted;

    /* JADX WARN: Multi-variable type inference failed */
    public C68061f(C68059d0 c68059d0, @NotNull Function0<Unit> onBackClicked, @NotNull Function2<? super String, ? super String, Unit> onPageCompleted) {
        Intrinsics.checkNotNullParameter(onBackClicked, "onBackClicked");
        Intrinsics.checkNotNullParameter(onPageCompleted, "onPageCompleted");
        this.viewModel = c68059d0;
        this.onBackClicked = onBackClicked;
        this.onPageCompleted = onPageCompleted;
    }

    /* renamed from: m */
    public static final Unit m213634m(C68061f c68061f, List it) {
        Intrinsics.checkNotNullParameter(it, "it");
        c68061f.m213650s(it);
        c68061f.m213641h();
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m213635o(C68061f c68061f, List it) {
        Intrinsics.checkNotNullParameter(it, "it");
        c68061f.m213648q(it);
        c68061f.m213643j();
        return Unit.f159932a;
    }

    /* renamed from: c */
    public final void m213636c(List<IdentityVerifyOTPAction.AccountTakeOverWidget> accountTakeOverWidgets) {
        C68059d0 c68059d0 = this.viewModel;
        if (c68059d0 != null) {
            c68059d0.m213605B3(accountTakeOverWidgets);
        }
    }

    /* renamed from: d */
    public final void m213637d(List<IdentityResendOTPAction.AccountTakeOverWidget> identityAccountTakeOverInputs) {
        C68059d0 c68059d0 = this.viewModel;
        if (c68059d0 != null) {
            if (identityAccountTakeOverInputs == null) {
                identityAccountTakeOverInputs = C41063f.m123527n();
            }
            c68059d0.m213606C3(identityAccountTakeOverInputs);
        }
    }

    /* renamed from: e */
    public final String m213638e() {
        InterfaceC53449i1<String> interfaceC53449i1M213612I3;
        C68059d0 c68059d0 = this.viewModel;
        if (c68059d0 == null || (interfaceC53449i1M213612I3 = c68059d0.m213612I3()) == null) {
            return null;
        }
        return interfaceC53449i1M213612I3.getValue();
    }

    /* renamed from: f */
    public final List<Object> m213639f() {
        C68059d0 c68059d0 = this.viewModel;
        if (c68059d0 != null) {
            return c68059d0.m213616M3();
        }
        return null;
    }

    /* renamed from: g */
    public final List<Object> m213640g() {
        C68059d0 c68059d0 = this.viewModel;
        if (c68059d0 != null) {
            return c68059d0.m213617N3();
        }
        return null;
    }

    /* renamed from: h */
    public final void m213641h() {
        C68059d0 c68059d0 = this.viewModel;
        if (c68059d0 != null) {
            c68059d0.m213618O3(this.onPageCompleted);
        }
    }

    /* renamed from: i */
    public final void m213642i(@NotNull String otpInput) {
        Intrinsics.checkNotNullParameter(otpInput, "otpInput");
        C68059d0 c68059d0 = this.viewModel;
        if (c68059d0 != null) {
            c68059d0.m213619P3(otpInput);
        }
    }

    /* renamed from: j */
    public final void m213643j() {
        C68059d0 c68059d0 = this.viewModel;
        if (c68059d0 != null) {
            c68059d0.m213620Q3();
        }
    }

    /* renamed from: k */
    public final void m213644k() {
        this.onBackClicked.invoke();
    }

    /* renamed from: l */
    public final void m213645l(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C68059d0 c68059d0 = this.viewModel;
        if (c68059d0 != null) {
            List<Object> listM213640g = m213640g();
            if (listM213640g == null) {
                listM213640g = C41063f.m123527n();
            }
            AbstractC29130b.m86703r3(c68059d0, listM213640g, context, new Function1() { // from class: s82.d
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C68061f.m213634m(this.f272160d, (List) obj);
                }
            }, null, 8, null);
        }
    }

    /* renamed from: n */
    public final void m213646n(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C68059d0 c68059d0 = this.viewModel;
        if (c68059d0 != null) {
            List<Object> listM213639f = m213639f();
            if (listM213639f == null) {
                listM213639f = C41063f.m123527n();
            }
            AbstractC29130b.m86703r3(c68059d0, listM213639f, context, new Function1() { // from class: s82.e
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C68061f.m213635o(this.f272195d, (List) obj);
                }
            }, null, 8, null);
        }
    }

    /* renamed from: p */
    public final void m213647p(@NotNull String value) {
        InterfaceC53449i1<String> interfaceC53449i1M213612I3;
        Intrinsics.checkNotNullParameter(value, "value");
        C68059d0 c68059d0 = this.viewModel;
        if (c68059d0 == null || (interfaceC53449i1M213612I3 = c68059d0.m213612I3()) == null) {
            return;
        }
        interfaceC53449i1M213612I3.setValue(value);
    }

    /* renamed from: q */
    public final void m213648q(@NotNull List<IdentityAccountTakeOverInput> identityAccountTakeOverInputs) {
        Intrinsics.checkNotNullParameter(identityAccountTakeOverInputs, "identityAccountTakeOverInputs");
        C68059d0 c68059d0 = this.viewModel;
        if (c68059d0 != null) {
            c68059d0.m213623V3(identityAccountTakeOverInputs);
        }
    }

    /* renamed from: r */
    public final void m213649r(@NotNull InterfaceC74590v tracking) {
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        C68059d0 c68059d0 = this.viewModel;
        if (c68059d0 != null) {
            c68059d0.m213625X3(tracking);
        }
    }

    /* renamed from: s */
    public final void m213650s(@NotNull List<IdentityAccountTakeOverInput> identityAccountTakeOverInputs) {
        Intrinsics.checkNotNullParameter(identityAccountTakeOverInputs, "identityAccountTakeOverInputs");
        C68059d0 c68059d0 = this.viewModel;
        if (c68059d0 != null) {
            c68059d0.m213626Y3(identityAccountTakeOverInputs);
        }
    }

    /* renamed from: t */
    public final UiBanner m213651t() {
        InterfaceC53449i1<UiBanner> interfaceC53449i1M213609F3;
        C68059d0 c68059d0 = this.viewModel;
        if (c68059d0 == null || (interfaceC53449i1M213609F3 = c68059d0.m213609F3()) == null) {
            return null;
        }
        return interfaceC53449i1M213609F3.getValue();
    }

    /* renamed from: u */
    public final boolean m213652u() {
        InterfaceC53449i1<Boolean> interfaceC53449i1M213608E3;
        C68059d0 c68059d0 = this.viewModel;
        if (c68059d0 == null || (interfaceC53449i1M213608E3 = c68059d0.m213608E3()) == null) {
            return false;
        }
        return interfaceC53449i1M213608E3.getValue().booleanValue();
    }
}
