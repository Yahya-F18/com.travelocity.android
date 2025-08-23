package f82;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p191dw.IdentityButtonsSheet;
import p191dw.IdentitySendEmailOTPAction;
import p251fw.IdentityLoadVerifyPasswordAction;
import p251fw.IdentitySendSMSOTPAction;

/* compiled from: Extensions.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0004*\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007*\u00020\u0000¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Ldw/t2$a;", "Ldw/p3;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ldw/t2$a;)Ldw/p3;", "Lfw/s3;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ldw/t2$a;)Lfw/s3;", "Lfw/w5;", "b", "(Ldw/t2$a;)Lfw/w5;", "identity_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: f82.a */
/* loaded from: classes19.dex */
public final class C26586a {
    /* renamed from: a */
    public static final IdentitySendEmailOTPAction m78902a(@NotNull IdentityButtonsSheet.Button button) {
        Intrinsics.checkNotNullParameter(button, "<this>");
        return button.getIdentitySecondaryButton().getAction().getIdentitySendEmailOTPAction();
    }

    /* renamed from: b */
    public static final IdentitySendSMSOTPAction m78903b(@NotNull IdentityButtonsSheet.Button button) {
        Intrinsics.checkNotNullParameter(button, "<this>");
        return button.getIdentitySecondaryButton().getAction().getIdentitySendSMSOTPAction();
    }

    /* renamed from: c */
    public static final IdentityLoadVerifyPasswordAction m78904c(@NotNull IdentityButtonsSheet.Button button) {
        Intrinsics.checkNotNullParameter(button, "<this>");
        return button.getIdentitySecondaryButton().getAction().getIdentityLoadVerifyPasswordAction();
    }
}
