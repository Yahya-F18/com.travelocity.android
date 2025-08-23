package bf0;

import cf0.TimeInfo;
import com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import yg0.EnumC85379a;

/* compiled from: SdkCore.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0005\u0010\u0006JK\u0010\r\u001a\u00020\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00072\u0016\b\u0002\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000bH'¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\t\u001a\u00020\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00118&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0010¨\u0006\u0017"}, m122960d2 = {"Lbf0/b;", "", "Lyg0/a;", OTVendorUtils.CONSENT_TYPE, "", "w", "(Lyg0/a;)V", "", "id", "name", "email", "", "extraInfo", "j", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "getName", "()Ljava/lang/String;", "Lcf0/f;", "i", "()Lcf0/f;", "time", "k", "service", "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: bf0.b */
/* loaded from: classes17.dex */
public interface InterfaceC6449b {
    @NotNull
    String getName();

    @NotNull
    /* renamed from: i */
    TimeInfo mo28031i();

    /* renamed from: j */
    void mo28032j(String id4, String name, String email, @NotNull Map<String, ? extends Object> extraInfo);

    @NotNull
    /* renamed from: k */
    String mo28033k();

    /* renamed from: w */
    void mo28034w(@NotNull EnumC85379a consent);
}
