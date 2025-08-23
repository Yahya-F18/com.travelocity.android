package mu1;

import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kt1.C41793d;
import org.jetbrains.annotations.NotNull;
import pt1.InterfaceC60959b;
import pt1.InterfaceC60961d;
import sb3.EnumC68191p;
import zt1.AbstractC88545a;

/* compiled from: TextInputFieldProperties.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b`\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0004R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0016\u0010\r\u001a\u0004\u0018\u00010\b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\nR\u0014\u0010\u0011\u001a\u00020\u000e8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0015\u001a\u0004\u0018\u00010\u00128&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0019\u001a\u0004\u0018\u00010\u00168&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001d\u001a\u00020\u001a8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010!\u001a\u00020\u001e8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 R\u0016\u0010#\u001a\u0004\u0018\u00010\u00128&X¦\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010\u0014¨\u0006$"}, m122960d2 = {"Lmu1/d;", "Lmu1/b;", "", "getEnabled", "()Z", "enabled", "b", "readOnly", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", "m", "()Lcom/bex/graphqlmodels/egds/fragment/Icon;", "trailingIcon", "p", "leadingIcon", "Lsb3/p;", "getInputType", "()Lsb3/p;", "inputType", "", "getInstructions", "()Ljava/lang/String;", "instructions", "Lzt1/a;", "e", "()Lzt1/a;", "visualTransformation", "Lpt1/b;", "o", "()Lpt1/b;", "constraintHandler", "Lpt1/d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lpt1/d;", "fieldValidationHandler", "getPlaceholder", "placeholder", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mu1.d */
/* loaded from: classes18.dex */
public interface InterfaceC53210d extends InterfaceC53208b {

    /* compiled from: TextInputFieldProperties.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mu1.d$a */
    public static final class a {
        @NotNull
        /* renamed from: a */
        public static String m166932a(@NotNull InterfaceC53210d interfaceC53210d, @NotNull String receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            return interfaceC53210d.mo114299o().mo190394b(receiver, interfaceC53210d.getInputType());
        }

        @NotNull
        /* renamed from: b */
        public static String m166933b(@NotNull InterfaceC53210d interfaceC53210d, @NotNull String receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            InterfaceC60959b interfaceC60959bMo114299o = interfaceC53210d.mo114299o();
            Integer numM131620e = C41793d.m131620e(interfaceC53210d.m166928a().mo190399e());
            AbstractC88545a abstractC88545aMo114296e = interfaceC53210d.mo114296e();
            return interfaceC60959bMo114299o.mo190393a(receiver, numM131620e, abstractC88545aMo114296e != null ? Integer.valueOf(abstractC88545aMo114296e.m278427d()) : null);
        }
    }

    @NotNull
    /* renamed from: a */
    InterfaceC60961d m166928a();

    /* renamed from: b */
    boolean mo166929b();

    /* renamed from: e */
    AbstractC88545a mo114296e();

    boolean getEnabled();

    @NotNull
    EnumC68191p getInputType();

    String getInstructions();

    String getPlaceholder();

    /* renamed from: m */
    Icon mo166930m();

    @NotNull
    /* renamed from: o */
    InterfaceC60959b mo114299o();

    /* renamed from: p */
    Icon mo166931p();
}
