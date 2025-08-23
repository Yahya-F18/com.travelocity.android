package b82;

import aw3.InterfaceC5625s0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import org.jetbrains.annotations.NotNull;
import p251fw.IdentityAccountTakeOverWidgetAction;
import p251fw.LoginAnalyticsInteractionEvent;
import xb3.EGDSButtonAttributes;

/* compiled from: ButtonProvider.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\t\u001a\u0004\u0018\u00010\bH&¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bH&¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH&¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0014H&¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0018\u001a\u00020\u00112\u000e\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0016¢\u0006\u0004\b\u001a\u0010\u000e¨\u0006\u001b"}, m122960d2 = {"Lb82/c;", "", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/lang/String;", "Lxb3/a;", C20314k.a.f69536h, "()Lxb3/a;", "Lfw/v7;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lfw/v7;", "", "Lfw/s0;", "h", "()Ljava/util/List;", "Lb82/d;", "state", "", "d", "(Lb82/d;)V", "Law3/s0;", "g", "()Law3/s0;", "atos", PhoneLaunchActivity.TAG, "(Ljava/util/List;)V", "e", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: b82.c */
/* loaded from: classes19.dex */
public interface InterfaceC6184c {
    /* renamed from: a */
    LoginAnalyticsInteractionEvent mo27345a();

    @NotNull
    EGDSButtonAttributes attributes();

    @NotNull
    /* renamed from: c */
    String mo27346c();

    /* renamed from: d */
    void mo27347d(@NotNull ButtonState state);

    @NotNull
    /* renamed from: e */
    List<IdentityAccountTakeOverWidgetAction> mo27348e();

    /* renamed from: f */
    void mo27349f(List<IdentityAccountTakeOverWidgetAction> atos);

    @NotNull
    /* renamed from: g */
    InterfaceC5625s0<ButtonState> mo27350g();

    /* renamed from: h */
    List<IdentityAccountTakeOverWidgetAction> mo27351h();

    /* compiled from: ButtonProvider.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: b82.c$a */
    public static final class a {
        @NotNull
        /* renamed from: a */
        public static List<IdentityAccountTakeOverWidgetAction> m27352a(@NotNull InterfaceC6184c interfaceC6184c) {
            return C41063f.m123527n();
        }

        /* renamed from: b */
        public static void m27353b(@NotNull InterfaceC6184c interfaceC6184c, List<IdentityAccountTakeOverWidgetAction> list) {
        }
    }
}
