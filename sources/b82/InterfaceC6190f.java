package b82;

import aw3.InterfaceC5625s0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p251fw.LoginAnalyticsInteractionEvent;

/* compiled from: CheckBoxProvider.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u0011\u0010\u0005\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0005\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0004J\u0011\u0010\b\u001a\u0004\u0018\u00010\u0007H&¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\n0\u000fH&¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H&¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0012H&¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0012H&¢\u0006\u0004\b\u0018\u0010\u0014¨\u0006\u0019"}, m122960d2 = {"Lb82/f;", "", "", "b", "()Ljava/lang/String;", "description", PhoneLaunchActivity.TAG, "Lfw/v7;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lfw/v7;", "Lb82/h;", "state", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lb82/h;)V", "Law3/s0;", "e", "()Law3/s0;", "", "validate", "()Z", "enabled", "setEnabled", "(Z)V", "required", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: b82.f */
/* loaded from: classes19.dex */
public interface InterfaceC6190f {
    /* renamed from: a */
    LoginAnalyticsInteractionEvent mo27362a();

    @NotNull
    /* renamed from: b */
    String mo27363b();

    /* renamed from: c */
    void mo27364c(@NotNull CheckboxState state);

    String description();

    @NotNull
    /* renamed from: e */
    InterfaceC5625s0<CheckboxState> mo27365e();

    @NotNull
    /* renamed from: f */
    String mo27366f();

    boolean required();

    void setEnabled(boolean enabled);

    boolean validate();
}
