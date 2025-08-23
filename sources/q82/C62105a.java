package q82;

import bw.IdentityAddPhoneSendOTPSubmitMutation;
import bw.IdentitySendOTPSubmitMutation;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import ma.InterfaceC46494q0;
import md0.ContextInput;
import md0.IdentityAccountTakeOverInput;
import md0.IdentityAddPhoneSendOTPSubmitRequestInput;
import md0.IdentityClientInfoInput;
import md0.IdentitySendOTPAuthenticationRequestInput;
import org.jetbrains.annotations.NotNull;

/* compiled from: SmsOtpMutationBuilder.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JE\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0010\u0010\u0011J5\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u000e2\u0006\u0010\u0012\u001a\u00020\u00042\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0015\u0010\u0016J5\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00140\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0017\u0010\u0016¨\u0006\u0018"}, m122960d2 = {"Lq82/a;", "", "<init>", "()V", "Lmd0/u40;", "context", "Lmd0/sj1;", "identityClientInfoInput", "", "phoneNumber", "", "Lmd0/yh1;", "atoInputs", "otpContext", "Lma/q0;", "Lbw/f$b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lmd0/u40;Lmd0/sj1;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)Lma/q0;", "contextInput", "sendOTPContext", "Lbw/k$b;", "b", "(Lmd0/u40;Ljava/util/List;Ljava/lang/String;)Lma/q0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: q82.a */
/* loaded from: classes19.dex */
public final class C62105a {

    /* renamed from: a */
    @NotNull
    public static final C62105a f246947a = new C62105a();

    @NotNull
    /* renamed from: a */
    public final InterfaceC46494q0<IdentitySendOTPSubmitMutation.Data> m193519a(@NotNull ContextInput context, @NotNull List<IdentityAccountTakeOverInput> atoInputs, String otpContext) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(atoInputs, "atoInputs");
        return new IdentitySendOTPSubmitMutation(context, new IdentitySendOTPAuthenticationRequestInput(atoInputs, null, null, null, AbstractC46506w0.INSTANCE.m146518b(otpContext), 14, null));
    }

    @NotNull
    /* renamed from: b */
    public final InterfaceC46494q0<IdentitySendOTPSubmitMutation.Data> m193520b(@NotNull ContextInput contextInput, @NotNull List<IdentityAccountTakeOverInput> atoInputs, String sendOTPContext) {
        AbstractC46506w0 abstractC46506w0M146517a;
        Intrinsics.checkNotNullParameter(contextInput, "contextInput");
        Intrinsics.checkNotNullParameter(atoInputs, "atoInputs");
        if (sendOTPContext == null || (abstractC46506w0M146517a = AbstractC46506w0.INSTANCE.m146518b(sendOTPContext)) == null) {
            abstractC46506w0M146517a = AbstractC46506w0.INSTANCE.m146517a();
        }
        return new IdentitySendOTPSubmitMutation(contextInput, new IdentitySendOTPAuthenticationRequestInput(atoInputs, null, null, null, abstractC46506w0M146517a, 14, null));
    }

    @NotNull
    /* renamed from: c */
    public final InterfaceC46494q0<IdentityAddPhoneSendOTPSubmitMutation.Data> m193521c(@NotNull ContextInput context, @NotNull IdentityClientInfoInput identityClientInfoInput, @NotNull String phoneNumber, @NotNull List<IdentityAccountTakeOverInput> atoInputs, String otpContext) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(identityClientInfoInput, "identityClientInfoInput");
        Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
        Intrinsics.checkNotNullParameter(atoInputs, "atoInputs");
        return new IdentityAddPhoneSendOTPSubmitMutation(context, identityClientInfoInput, new IdentityAddPhoneSendOTPSubmitRequestInput(atoInputs, phoneNumber, AbstractC46506w0.INSTANCE.m146518b(otpContext)));
    }
}
