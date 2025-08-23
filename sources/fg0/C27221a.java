package fg0;

import cf0.UserInfo;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import uf0.InterfaceC75584i;

/* compiled from: DatadogUserInfoProvider.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000f\b\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006JC\u0010\u000f\u001a\u00020\u000e2\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\u00072\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0011\u001a\u00020\u000e2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R$\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u00038\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b\u0011\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, m122960d2 = {"Lfg0/a;", "Lfg0/b;", "Luf0/i;", "Lcf0/g;", "dataWriter", "<init>", "(Luf0/i;)V", "", "id", "name", "email", "", "", "extraInfo", "", "j", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "b", "(Ljava/lang/String;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcf0/g;", "Luf0/i;", "getDataWriter$dd_sdk_android_core_release", "()Luf0/i;", "value", "Lcf0/g;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lcf0/g;)V", "internalUserInfo", "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: fg0.a */
/* loaded from: classes17.dex */
public final class C27221a implements InterfaceC27222b {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC75584i<UserInfo> dataWriter;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public UserInfo internalUserInfo;

    public C27221a(@NotNull InterfaceC75584i<UserInfo> dataWriter) {
        Intrinsics.checkNotNullParameter(dataWriter, "dataWriter");
        this.dataWriter = dataWriter;
        this.internalUserInfo = new UserInfo(null, null, null, null, null, 31, null);
    }

    @Override // fg0.InterfaceC27225e
    @NotNull
    /* renamed from: a, reason: from getter */
    public UserInfo getInternalUserInfo() {
        return this.internalUserInfo;
    }

    @Override // fg0.InterfaceC27222b
    /* renamed from: b */
    public void mo80690b(String id4) {
        m80691c(UserInfo.m33382c(this.internalUserInfo, id4, null, null, null, null, 30, null));
    }

    /* renamed from: c */
    public final void m80691c(UserInfo userInfo) {
        this.internalUserInfo = userInfo;
        this.dataWriter.mo236870a(userInfo);
    }

    @Override // fg0.InterfaceC27222b
    /* renamed from: j */
    public void mo80692j(String id4, String name, String email, @NotNull Map<String, ? extends Object> extraInfo) {
        Intrinsics.checkNotNullParameter(extraInfo, "extraInfo");
        m80691c(UserInfo.m33382c(this.internalUserInfo, null, id4, name, email, C41077t.m123604x(extraInfo), 1, null));
    }
}
