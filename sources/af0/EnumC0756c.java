package af0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: DatadogSite.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0014\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006B\u0011\b\u0012\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0007R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\tR\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\t\u001a\u0004\b\u000e\u0010\u000bj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\nj\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015¨\u0006\u0016"}, m122960d2 = {"Laf0/c;", "", "", "siteName", "intakeHostName", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "i", "()Ljava/lang/String;", "e", PhoneLaunchActivity.TAG, "b", "intakeEndpoint", "g", "h", "j", "k", "l", "m", "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: af0.c */
/* loaded from: classes17.dex */
public enum EnumC0756c {
    US1("us1", "browser-intake-datadoghq.com"),
    US3("us3"),
    US5("us5"),
    EU1("eu1", "browser-intake-datadoghq.eu"),
    AP1("ap1"),
    US1_FED("us1_fed", "browser-intake-ddog-gov.com"),
    STAGING("staging", "browser-intake-datad0g.com");


    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String siteName;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final String intakeHostName;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final String intakeEndpoint;

    EnumC0756c(String str, String str2) {
        this.siteName = str;
        this.intakeHostName = str2;
        this.intakeEndpoint = Constants.HTTPS_PREFIX + str2;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getIntakeEndpoint() {
        return this.intakeEndpoint;
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final String getSiteName() {
        return this.siteName;
    }

    EnumC0756c(String str) {
        this(str, "browser-intake-" + str + "-datadoghq.com");
    }
}
