package fg0;

import cf0.UserInfo;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: NoOpMutableUserInfoProvider.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003JC\u0010\f\u001a\u00020\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00042\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\t0\bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000e\u001a\u00020\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lfg0/c;", "Lfg0/b;", "<init>", "()V", "", "id", "name", "email", "", "", "extraInfo", "", "j", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "b", "(Ljava/lang/String;)V", "Lcf0/g;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcf0/g;", "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: fg0.c */
/* loaded from: classes17.dex */
public final class C27223c implements InterfaceC27222b {
    @Override // fg0.InterfaceC27225e
    @NotNull
    /* renamed from: a */
    public UserInfo mo80689a() {
        return new UserInfo(null, null, null, null, null, 31, null);
    }

    @Override // fg0.InterfaceC27222b
    /* renamed from: j */
    public void mo80692j(String id4, String name, String email, @NotNull Map<String, ? extends Object> extraInfo) {
        Intrinsics.checkNotNullParameter(extraInfo, "extraInfo");
    }

    @Override // fg0.InterfaceC27222b
    /* renamed from: b */
    public void mo80690b(String id4) {
    }
}
