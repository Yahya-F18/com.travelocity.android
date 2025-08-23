package lf0;

import af0.EnumC0756c;
import cf0.DatadogContext;
import cf0.DeviceInfo;
import cf0.EnumC8118c;
import cf0.NetworkInfo;
import cf0.ProcessInfo;
import cf0.TimeInfo;
import cf0.UserInfo;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import yg0.EnumC85379a;

/* compiled from: NoOpContextProvider.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bJ%\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\b\u001a\u00020\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Llf0/k;", "Llf0/a;", "<init>", "()V", "", "feature", "", "", "context", "", "b", "(Ljava/lang/String;Ljava/util/Map;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Ljava/util/Map;", "Lcf0/a;", "getContext", "()Lcf0/a;", "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: lf0.k */
/* loaded from: classes17.dex */
public final class C43742k implements InterfaceC43732a {
    @Override // lf0.InterfaceC43732a
    @NotNull
    /* renamed from: a */
    public Map<String, Object> mo137314a(@NotNull String feature) {
        Intrinsics.checkNotNullParameter(feature, "feature");
        return C41077t.m123590j();
    }

    @Override // lf0.InterfaceC43732a
    /* renamed from: b */
    public void mo137315b(@NotNull String feature, @NotNull Map<String, ? extends Object> context) {
        Intrinsics.checkNotNullParameter(feature, "feature");
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // lf0.InterfaceC43732a
    @NotNull
    public DatadogContext getContext() {
        return new DatadogContext(EnumC0756c.US1, "", "", "", "", "", "", "", new TimeInfo(0L, 0L, 0L, 0L), new ProcessInfo(true), new NetworkInfo(NetworkInfo.b.NETWORK_OTHER, null, null, null, null, null, null), new DeviceInfo("", "", "", EnumC8118c.OTHER, "", "", "", "", "", null), new UserInfo(null, null, null, null, C41077t.m123590j()), EnumC85379a.NOT_GRANTED, null, C41077t.m123590j());
    }
}
