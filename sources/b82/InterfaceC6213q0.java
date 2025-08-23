package b82;

import aw3.InterfaceC5625s0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import md0.ml1;
import org.jetbrains.annotations.NotNull;
import p191dw.IdentitySocialAuthButton;
import p191dw.IdentitySocialAuthButtonAction;
import p251fw.IdentityAccountTakeOverWidgetAction;

/* compiled from: SocialButtonProvider.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0011\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u0011\u0010\u0006\u001a\u0004\u0018\u00010\u0005H&¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\b\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\b\u0010\u0004J\u000f\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH&¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\f0\u0011H&¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014H&¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H&¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0014H&¢\u0006\u0004\b\u001c\u0010\u0017¨\u0006\u001d"}, m122960d2 = {"Lb82/q0;", "", "", "getIdentifier", "()Ljava/lang/String;", "Ldw/i4$b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ldw/i4$b;", "d", "Lmd0/ml1;", "h", "()Lmd0/ml1;", "Lb82/s0;", "state", "", "g", "(Lb82/s0;)V", "Law3/s0;", PhoneLaunchActivity.TAG, "()Law3/s0;", "", "Lfw/s0;", "b", "()Ljava/util/List;", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Z", "Ldw/j4$b;", "e", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: b82.q0 */
/* loaded from: classes19.dex */
public interface InterfaceC6213q0 {
    /* renamed from: a */
    IdentitySocialAuthButton.Mark mo27419a();

    /* renamed from: b */
    List<IdentityAccountTakeOverWidgetAction> mo27420b();

    /* renamed from: c */
    boolean mo27421c();

    /* renamed from: d */
    String mo27422d();

    @NotNull
    /* renamed from: e */
    List<IdentitySocialAuthButtonAction.InteractionAnalytic> mo27423e();

    @NotNull
    /* renamed from: f */
    InterfaceC5625s0<SocialButtonState> mo27424f();

    /* renamed from: g */
    void mo27425g(@NotNull SocialButtonState state);

    String getIdentifier();

    @NotNull
    /* renamed from: h */
    ml1 mo27426h();
}
