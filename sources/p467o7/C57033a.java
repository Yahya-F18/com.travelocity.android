package p467o7;

import android.os.Build;
import android.os.ext.SdkExtensions;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: AdServicesInfo.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Lo7/a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()I", "ads-adservices_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: o7.a */
/* loaded from: classes12.dex */
public final class C57033a {

    /* renamed from: a */
    @NotNull
    public static final C57033a f226039a = new C57033a();

    /* compiled from: AdServicesInfo.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\bÃ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Lo7/a$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()I", "ads-adservices_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: o7.a$a */
    public static final class a {

        /* renamed from: a */
        @NotNull
        public static final a f226040a = new a();

        /* renamed from: a */
        public final int m177849a() {
            return SdkExtensions.getExtensionVersion(1000000);
        }
    }

    /* renamed from: a */
    public final int m177848a() {
        if (Build.VERSION.SDK_INT >= 30) {
            return a.f226040a.m177849a();
        }
        return 0;
    }
}
