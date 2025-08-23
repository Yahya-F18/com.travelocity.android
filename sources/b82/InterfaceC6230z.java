package b82;

import aw3.InterfaceC5625s0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p251fw.LoginAnalyticsInteractionEvent;
import sb3.EnumC68191p;

/* compiled from: InputTextProvider.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0002H&¢\u0006\u0004\b\b\u0010\u0004J\u0011\u0010\n\u001a\u0004\u0018\u00010\tH&¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\rH&¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0002H&¢\u0006\u0004\b\u0014\u0010\u0004J\u000f\u0010\u0016\u001a\u00020\u0015H&¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u0015H&¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u0015H&¢\u0006\u0004\b\u001b\u0010\u001aJ\u0011\u0010\u001c\u001a\u0004\u0018\u00010\u0015H&¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Lb82/z;", "", "", "b", "()Ljava/lang/String;", "Lsb3/p;", "g", "()Lsb3/p;", "h", "Lfw/v7;", "e", "()Lfw/v7;", "Law3/s0;", "Lb82/y;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Law3/s0;", "inputState", "", "d", "(Lb82/y;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "", "validate", "()Z", "enabled", "setEnabled", "(Z)V", PhoneLaunchActivity.TAG, "required", "()Ljava/lang/Boolean;", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: b82.z */
/* loaded from: classes19.dex */
public interface InterfaceC6230z {
    @NotNull
    /* renamed from: a */
    InterfaceC5625s0<InputState> mo27333a();

    @NotNull
    /* renamed from: b */
    String mo27334b();

    @NotNull
    /* renamed from: c */
    String mo27335c();

    /* renamed from: d */
    void mo27336d(@NotNull InputState inputState);

    /* renamed from: e */
    LoginAnalyticsInteractionEvent mo27337e();

    /* renamed from: f */
    void mo27338f(boolean enabled);

    @NotNull
    /* renamed from: g */
    EnumC68191p mo27339g();

    @NotNull
    /* renamed from: h */
    String mo27340h();

    Boolean required();

    void setEnabled(boolean enabled);

    boolean validate();
}
