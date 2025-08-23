package hw1;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionArgument;
import java.util.List;
import kotlin.C53513x2;
import kotlin.C88696s1;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import tm.UniversalProfileValidationRule;

/* compiled from: UniversalProfileField.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0015\b!\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u0002¢\u0006\u0004\b\u0012\u0010\u000eJ\u0015\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u000f¢\u0006\u0004\b\u0016\u0010\u0011J\u001f\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u0018H'¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u000eR(\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\"\u0010\b\u001a\u00020\u00078\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\"\u0010\t\u001a\u00020\u00078\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010%\u001a\u0004\b*\u0010'\"\u0004\b+\u0010)R\"\u0010\n\u001a\u00020\u00078\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b,\u0010%\u001a\u0004\b-\u0010'\"\u0004\b.\u0010)R\u0014\u00102\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R.\u00109\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000f038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R+\u0010@\u001a\u00020\u00022\u0006\u0010:\u001a\u00020\u00028D@DX\u0084\u008e\u0002¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010\u000e\"\u0004\b>\u0010?R+\u0010B\u001a\u00020\u00022\u0006\u0010:\u001a\u00020\u00028D@DX\u0084\u008e\u0002¢\u0006\u0012\n\u0004\b=\u0010<\u001a\u0004\b,\u0010\u000e\"\u0004\bA\u0010?R,\u0010E\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000f038\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\bC\u00104\u0012\u0004\bD\u0010\u0011\u001a\u0004\bC\u00106R\u0014\u0010F\u001a\u00020\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b;\u0010\u000eR\u0014\u0010G\u001a\u00020\u00078@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b0\u0010'¨\u0006H"}, m122960d2 = {"Lhw1/e;", "", "", ConditionArgument.JSON_PROPERTY_IDENTIFIER, "", "Ltm/se;", "validations", "", "isRequired", "shouldValidateInput", "showErrorMsg", "<init>", "(Ljava/lang/String;Ljava/util/List;ZZZ)V", "t", "()Ljava/lang/String;", "", "k", "()V", "u", "error", "m", "(Ljava/lang/String;)Ljava/lang/String;", "d", "enabled", "Landroidx/compose/ui/Modifier;", "modifier", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(ZLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "g", "b", "Ljava/util/List;", "getValidations$customer_profile_productionRelease", "()Ljava/util/List;", "setValidations$customer_profile_productionRelease", "(Ljava/util/List;)V", "Z", "isRequired$customer_profile_productionRelease", "()Z", "p", "(Z)V", "getShouldValidateInput$customer_profile_productionRelease", "q", "e", "getShowErrorMsg$customer_profile_productionRelease", "r", "Lzv1/s1;", PhoneLaunchActivity.TAG, "Lzv1/s1;", "validationEngine", "Lkotlin/Function1;", "Lkotlin/jvm/functions/Function1;", "getOnValueChange", "()Lkotlin/jvm/functions/Function1;", "o", "(Lkotlin/jvm/functions/Function1;)V", "onValueChange", "<set-?>", "h", "Ln0/i1;", "i", "s", "(Ljava/lang/String;)V", "value", "n", "errorMessage", "j", "getValueChangeListener$customer_profile_productionRelease$annotations", "valueChangeListener", "input", "hasError", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: hw1.e */
/* loaded from: classes18.dex */
public abstract class AbstractC33191e {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String identifier;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public List<UniversalProfileValidationRule> validations;

    /* renamed from: c, reason: from kotlin metadata */
    public boolean isRequired;

    /* renamed from: d, reason: from kotlin metadata */
    public boolean shouldValidateInput;

    /* renamed from: e, reason: from kotlin metadata */
    public boolean showErrorMsg;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final C88696s1 validationEngine;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public Function1<? super String, Unit> onValueChange;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 value;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 errorMessage;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final Function1<String, Unit> valueChangeListener;

    public AbstractC33191e(@NotNull String identifier, @NotNull List<UniversalProfileValidationRule> validations, boolean z14, boolean z15, boolean z16) {
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        Intrinsics.checkNotNullParameter(validations, "validations");
        this.identifier = identifier;
        this.validations = validations;
        this.isRequired = z14;
        this.shouldValidateInput = z15;
        this.showErrorMsg = z16;
        this.validationEngine = new C88696s1();
        this.onValueChange = new Function1() { // from class: hw1.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AbstractC33191e.m98315l((String) obj);
            }
        };
        this.value = C53513x2.m167685f("", null, 2, null);
        this.errorMessage = C53513x2.m167685f("", null, 2, null);
        this.valueChangeListener = new Function1() { // from class: hw1.d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AbstractC33191e.m98316v(this.f125074d, (String) obj);
            }
        };
    }

    /* renamed from: l */
    public static final Unit m98315l(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final Unit m98316v(AbstractC33191e abstractC33191e, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        abstractC33191e.m98331s(it);
        abstractC33191e.m98317d();
        abstractC33191e.onValueChange.invoke(it);
        return Unit.f159932a;
    }

    /* renamed from: c */
    public abstract void mo98311c(boolean z14, @NotNull Modifier modifier, InterfaceC3048a interfaceC3048a, int i14);

    /* renamed from: d */
    public final void m98317d() {
        m98326n("");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    /* renamed from: e */
    public final String m98318e() {
        return (String) this.errorMessage.getValue();
    }

    /* renamed from: f */
    public final boolean m98319f() {
        return m98318e().length() > 0;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final String getIdentifier() {
        return this.identifier;
    }

    @NotNull
    /* renamed from: h */
    public final String m98321h() {
        return m98322i();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    /* renamed from: i */
    public final String m98322i() {
        return (String) this.value.getValue();
    }

    @NotNull
    /* renamed from: j */
    public final Function1<String, Unit> m98323j() {
        return this.valueChangeListener;
    }

    /* renamed from: k */
    public final void m98324k() {
        m98326n(" ");
    }

    @NotNull
    /* renamed from: m */
    public final String m98325m(@NotNull String error) {
        Intrinsics.checkNotNullParameter(error, "error");
        if (!this.showErrorMsg) {
            return error;
        }
        m98326n(error);
        return "";
    }

    /* renamed from: n */
    public final void m98326n(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.errorMessage.setValue(str);
    }

    /* renamed from: o */
    public final void m98327o(@NotNull Function1<? super String, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.onValueChange = function1;
    }

    /* renamed from: p */
    public final void m98328p(boolean z14) {
        this.isRequired = z14;
    }

    /* renamed from: q */
    public final void m98329q(boolean z14) {
        this.shouldValidateInput = z14;
    }

    /* renamed from: r */
    public final void m98330r(boolean z14) {
        this.showErrorMsg = z14;
    }

    /* renamed from: s */
    public final void m98331s(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.value.setValue(str);
    }

    /* renamed from: t */
    public final String m98332t() {
        return !this.shouldValidateInput ? "" : (!StringsKt.m130339n0(m98321h()) || this.isRequired) ? this.validationEngine.m278642a(this.validations, m98321h()) : "";
    }

    @NotNull
    /* renamed from: u */
    public final String m98333u() {
        return m98325m(m98332t());
    }
}
