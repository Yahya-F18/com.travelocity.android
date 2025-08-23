package qn1;

import a03.C0083j;
import androidx.view.C4095g1;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.p125lx.common.MapConstants;
import hz2.C33416e;
import jm1.C37210b1;
import jm1.C37276t1;
import jm1.C37290y0;
import jm1.C37293z0;
import jm1.EnumC37215c2;
import jm1.EnumC37216d;
import jm1.EnumC37291y1;
import jm1.ServerSideSignalPayload;
import jm1.ValidationSignalPayload;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41076s;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41404j;
import ma.AbstractC46506w0;
import md0.ContextInput;
import nn1.AbstractC55554a;
import org.jetbrains.annotations.NotNull;
import p320ii.OneKeyCashBurnToggleMutation;
import p692w4.AbstractC78835a;
import p692w4.C78837c;
import uz2.AbstractC76863d;
import vj0.InterfaceC77835d;

/* compiled from: LoyaltyPartialBurnViewModel.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0006\n\u0002\b\f\b\u0007\u0018\u0000 '2\u00020\u0001:\u0001(B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ?\u0010\u0016\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\b2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013¢\u0006\u0004\b\u0016\u0010\u0017J1\u0010\u001b\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u00142\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\b0\u00132\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013¢\u0006\u0004\b\u001b\u0010\u001cJA\u0010!\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u001d2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\b0\u0013¢\u0006\u0004\b!\u0010\"J)\u0010#\u001a\u00020\u00142\b\u0010\u0019\u001a\u0004\u0018\u00010\b2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u001dH\u0002¢\u0006\u0004\b#\u0010$R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006)"}, m122960d2 = {"Lqn1/l;", "Lnn1/a;", "Lvj0/d;", "signalProvider", "<init>", "(Lvj0/d;)V", "Ljm1/d;", "signal", "", "moduleMessage", "", "o3", "(Ljm1/d;Ljava/lang/String;)V", "La03/j;", "mutationViewModel", "Lmd0/u40;", "context", "checkoutSessionId", "appliedAmount", "Ln0/i1;", "", "isInputFieldEnabled", "x3", "(La03/j;Lmd0/u40;Ljava/lang/String;Ljava/lang/String;Ln0/i1;)V", "hasFocus", "inputValue", "isSwitchChecked", "v3", "(ZLn0/i1;Ln0/i1;)V", "", "minValue", "maxValue", "shouldShowErrorMessage", "u3", "(ZDDLn0/i1;Ln0/i1;)V", "w3", "(Ljava/lang/String;DD)Z", "d", "Lvj0/d;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: qn1.l */
/* loaded from: classes18.dex */
public final class C62675l extends AbstractC55554a {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: f */
    public static final int f249583f = 8;

    /* renamed from: g */
    @NotNull
    public static final C4095g1.c f249584g;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC77835d signalProvider;

    /* compiled from: LoyaltyPartialBurnViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lqn1/l$a;", "", "<init>", "()V", "Landroidx/lifecycle/g1$c;", "Factory", "Landroidx/lifecycle/g1$c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Landroidx/lifecycle/g1$c;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qn1.l$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C4095g1.c m195034a() {
            return C62675l.f249584g;
        }

        public Companion() {
        }
    }

    static {
        C78837c c78837c = new C78837c();
        c78837c.m247559a(Reflection.m123839c(C62675l.class), new Function1() { // from class: qn1.k
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C62675l.m195027s3((AbstractC78835a) obj);
            }
        });
        f249584g = c78837c.m247560b();
    }

    public C62675l(@NotNull InterfaceC77835d signalProvider) {
        Intrinsics.checkNotNullParameter(signalProvider, "signalProvider");
        this.signalProvider = signalProvider;
    }

    /* renamed from: s3 */
    public static final C62675l m195027s3(AbstractC78835a initializer) {
        Intrinsics.checkNotNullParameter(initializer, "$this$initializer");
        return new C62675l(C33416e.f126056a.m99023f());
    }

    /* renamed from: y3 */
    public static final Unit m195029y3(InterfaceC53449i1 interfaceC53449i1, C62675l c62675l, AbstractC76863d response) {
        Intrinsics.checkNotNullParameter(response, "response");
        if (response instanceof AbstractC76863d.Error) {
            interfaceC53449i1.setValue(Boolean.TRUE);
            c62675l.mo173311o3(EnumC37216d.f143033s, "OKC_ADD_FAILED_MESSAGE");
            c62675l.signalProvider.publish(new C37290y0("LOYALTY_PARTIAL_BURN_MODULE", new ValidationSignalPayload(null, EnumC37215c2.f143012d, EnumC37291y1.f143205d, null, "Uninitialized", 9, null)));
        } else if (response instanceof AbstractC76863d.Loading) {
            interfaceC53449i1.setValue(Boolean.FALSE);
            c62675l.signalProvider.publish(new C37293z0("LOYALTY_PARTIAL_BURN_MODULE", new ValidationSignalPayload(null, EnumC37215c2.f143012d, EnumC37291y1.f143205d, null, "Uninitialized", 9, null)));
        } else {
            if (!(response instanceof AbstractC76863d.Success)) {
                throw new NoWhenBranchMatchedException();
            }
            interfaceC53449i1.setValue(Boolean.TRUE);
            AbstractC55554a.m173310p3(c62675l, EnumC37216d.f143029o, null, 2, null);
            c62675l.signalProvider.publish(new C37210b1("LOYALTY_PARTIAL_BURN_MODULE", new ValidationSignalPayload(null, EnumC37215c2.f143012d, EnumC37291y1.f143205d, null, "Uninitialized", 9, null)));
        }
        return Unit.f159932a;
    }

    @Override // nn1.AbstractC55554a
    /* renamed from: o3 */
    public void mo173311o3(@NotNull EnumC37216d signal, String moduleMessage) {
        Intrinsics.checkNotNullParameter(signal, "signal");
        this.signalProvider.publish(new C37276t1("LOYALTY_PARTIAL_BURN_MODULE", new ServerSideSignalPayload(signal, C41076s.m123584f(TuplesKt.m122991a("optionalModuleMessage", moduleMessage)))));
    }

    /* renamed from: u3 */
    public final void m195030u3(boolean hasFocus, double minValue, double maxValue, @NotNull InterfaceC53449i1<Boolean> shouldShowErrorMessage, @NotNull InterfaceC53449i1<String> inputValue) {
        C62675l c62675l;
        double d14;
        double d15;
        Intrinsics.checkNotNullParameter(shouldShowErrorMessage, "shouldShowErrorMessage");
        Intrinsics.checkNotNullParameter(inputValue, "inputValue");
        if (hasFocus) {
            c62675l = this;
            d14 = minValue;
            d15 = maxValue;
        } else {
            c62675l = this;
            d14 = minValue;
            d15 = maxValue;
            if (m195032w3(inputValue.getValue(), minValue, maxValue)) {
                shouldShowErrorMessage.setValue(Boolean.TRUE);
                return;
            }
        }
        if (hasFocus || c62675l.m195032w3(inputValue.getValue(), d14, d15)) {
            return;
        }
        shouldShowErrorMessage.setValue(Boolean.FALSE);
    }

    /* renamed from: v3 */
    public final void m195031v3(boolean hasFocus, @NotNull InterfaceC53449i1<String> inputValue, @NotNull InterfaceC53449i1<Boolean> isSwitchChecked) {
        Intrinsics.checkNotNullParameter(inputValue, "inputValue");
        Intrinsics.checkNotNullParameter(isSwitchChecked, "isSwitchChecked");
        if (hasFocus) {
            return;
        }
        String value = inputValue.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-value>(...)");
        if (!Intrinsics.m123807b(C41404j.m130396m(value), MapConstants.DEFAULT_COORDINATE)) {
            String value2 = inputValue.getValue();
            Intrinsics.checkNotNullExpressionValue(value2, "<get-value>(...)");
            if (value2.length() != 0) {
                return;
            }
        }
        isSwitchChecked.setValue(Boolean.FALSE);
        inputValue.setValue("0");
    }

    /* renamed from: w3 */
    public final boolean m195032w3(String inputValue, double minValue, double maxValue) {
        Double dM130396m;
        Boolean boolValueOf = null;
        boolean z14 = (inputValue != null ? C41404j.m130396m(inputValue) : null) != null;
        if (inputValue != null && (dM130396m = C41404j.m130396m(inputValue)) != null) {
            double dDoubleValue = dM130396m.doubleValue();
            boolValueOf = Boolean.valueOf(minValue <= dDoubleValue && dDoubleValue <= maxValue);
        }
        return ((inputValue == null || inputValue.length() == 0 || !Intrinsics.m123810e(boolValueOf, Boolean.FALSE)) && (inputValue == null || inputValue.length() == 0 || z14)) ? false : true;
    }

    /* renamed from: x3 */
    public final void m195033x3(@NotNull C0083j mutationViewModel, @NotNull ContextInput context, String checkoutSessionId, String appliedAmount, @NotNull final InterfaceC53449i1<Boolean> isInputFieldEnabled) {
        Intrinsics.checkNotNullParameter(mutationViewModel, "mutationViewModel");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(isInputFieldEnabled, "isInputFieldEnabled");
        if (checkoutSessionId == null) {
            checkoutSessionId = "";
        }
        C0083j.m233s3(mutationViewModel, new OneKeyCashBurnToggleMutation(context, checkoutSessionId, AbstractC46506w0.INSTANCE.m146518b(appliedAmount)), null, new Function1() { // from class: qn1.j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C62675l.m195029y3(isInputFieldEnabled, this, (AbstractC76863d) obj);
            }
        }, 2, null);
    }
}
